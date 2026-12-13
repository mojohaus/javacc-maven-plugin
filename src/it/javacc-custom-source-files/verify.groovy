File parser = new File(basedir, 'target/generated-sources/javacc/org/BasicParser.java')
println "Checking for generated parser: $parser"
assert parser.isFile() : "Parser was not generated: $parser"

File file = new File(basedir, 'target/generated-sources/javacc/org/Token.java')
println "Checking for absence of customized java file: $file"
assert !file.exists() : "Customized java file was copied: $file"
