package com.google.protobuf;

import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.Message;
import com.google.protobuf.MessageReflection;
import com.google.protobuf.TextFormatParseInfoTree;
import com.google.protobuf.UnknownFieldSet;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes48.dex */
public final class TextFormat {
    public static final Logger logger = Logger.getLogger(TextFormat.class.getName());
    public static final Parser PARSER = Parser.newBuilder().build();

    /* JADX WARN: Removed duplicated region for block: B:13:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int digitValue(byte r2) {
        /*
            r1 = 48
            if (r1 > r2) goto L14
            r0 = 57
            if (r2 > r0) goto La
            int r2 = r2 - r1
            return r2
        La:
            r1 = 97
            if (r1 > r2) goto L14
            r0 = 122(0x7a, float:1.71E-43)
            if (r2 > r0) goto L14
            int r2 = r2 - r1
            goto L16
        L14:
            int r2 = r2 + (-65)
        L16:
            int r0 = r2 + 10
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.TextFormat.digitValue(byte):int");
    }

    public static boolean isHex(byte b) {
        if (48 > b) {
            return false;
        }
        if (b > 57) {
            return 97 <= b ? b <= 102 : 65 <= b && b <= 70;
        }
        return true;
    }

    public static boolean isOctal(byte b) {
        return 48 <= b && b <= 55;
    }

    /* loaded from: classes43.dex */
    public static class ParseException extends IOException {
        public static final long serialVersionUID = 3196188060225107702L;
        public final int column;
        public final int line;

        public int getColumn() {
            return this.column;
        }

        public int getLine() {
            return this.line;
        }

        public ParseException(String str) {
            this(-1, -1, str);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public ParseException(int i, int i2, String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Integer.toString(i));
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(i2);
            sb.append(": ");
            sb.append(str);
            super(StringBuilderCache.release(sb));
            this.line = i;
            this.column = i2;
        }
    }

    public static final class Tokenizer {
        public int column;
        public String currentToken;
        public int line;
        public final Matcher matcher;
        public int pos;
        public int previousColumn;
        public int previousLine;
        public final CharSequence text;
        public static final Pattern WHITESPACE = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\\s|(#.*$))++", 8);
        public static final Pattern TOKEN = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[a-zA-Z_][0-9a-zA-Z_+-]*+|[.]?[0-9+-][0-9a-zA-Z_.+-]*+|\"([^\"\n\\\\]|\\\\.)*+(\"|\\\\?$)|'([^'\n\\\\]|\\\\.)*+('|\\\\?$)", 8);
        public static final Pattern DOUBLE_INFINITY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("-?inf(inity)?", 2);
        public static final Pattern FLOAT_INFINITY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("-?inf(inity)?f?", 2);
        public static final Pattern FLOAT_NAN = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("nanf?", 2);

        public int getColumn() {
            return this.column;
        }

        public int getLine() {
            return this.line;
        }

        public int getPreviousColumn() {
            return this.previousColumn;
        }

        public int getPreviousLine() {
            return this.previousLine;
        }

        public boolean tryConsumeDouble() throws NumberFormatException {
            try {
                consumeDouble();
                return true;
            } catch (ParseException unused) {
                return false;
            }
        }

        public boolean tryConsumeFloat() throws NumberFormatException {
            try {
                consumeFloat();
                return true;
            } catch (ParseException unused) {
                return false;
            }
        }

        public boolean tryConsumeIdentifier() {
            try {
                consumeIdentifier();
                return true;
            } catch (ParseException unused) {
                return false;
            }
        }

        public boolean tryConsumeInt64() {
            try {
                consumeInt64();
                return true;
            } catch (ParseException unused) {
                return false;
            }
        }

        public boolean tryConsumeString() {
            try {
                consumeString();
                return true;
            } catch (ParseException unused) {
                return false;
            }
        }

        public boolean tryConsumeUInt64() {
            try {
                consumeUInt64();
                return true;
            } catch (ParseException unused) {
                return false;
            }
        }

        public boolean atEnd() {
            if (this.currentToken.length() == 0) {
                return true;
            }
            return false;
        }

        public int consumeInt32() throws ParseException {
            try {
                int int32 = TextFormat.parseInt32(this.currentToken);
                nextToken();
                return int32;
            } catch (NumberFormatException e) {
                throw integerParseException(e);
            }
        }

        public long consumeInt64() throws ParseException {
            try {
                long int64 = TextFormat.parseInt64(this.currentToken);
                nextToken();
                return int64;
            } catch (NumberFormatException e) {
                throw integerParseException(e);
            }
        }

        public String consumeString() {
            return consumeByteString().toStringUtf8();
        }

        public int consumeUInt32() throws ParseException {
            try {
                int uInt32 = TextFormat.parseUInt32(this.currentToken);
                nextToken();
                return uInt32;
            } catch (NumberFormatException e) {
                throw integerParseException(e);
            }
        }

        public long consumeUInt64() throws ParseException {
            try {
                long uInt64 = TextFormat.parseUInt64(this.currentToken);
                nextToken();
                return uInt64;
            } catch (NumberFormatException e) {
                throw integerParseException(e);
            }
        }

        private void skipWhitespace() {
            this.matcher.usePattern(WHITESPACE);
            if (this.matcher.lookingAt()) {
                Matcher matcher = this.matcher;
                matcher.region(matcher.end(), this.matcher.regionEnd());
            }
        }

        public ByteString consumeByteString() throws ParseException {
            ArrayList arrayList = new ArrayList();
            consumeByteString(arrayList);
            while (true) {
                if (!this.currentToken.startsWith("'") && !this.currentToken.startsWith("\"")) {
                    return ByteString.copyFrom(arrayList);
                }
                consumeByteString(arrayList);
            }
        }

        public boolean lookingAtInteger() {
            if (this.currentToken.length() == 0) {
                return false;
            }
            char cCharAt = this.currentToken.charAt(0);
            if ('0' <= cCharAt) {
                if (cCharAt <= '9') {
                    return true;
                }
            } else if (cCharAt == '-' || cCharAt == '+') {
                return true;
            }
            return false;
        }

        public boolean consumeBoolean() throws ParseException {
            if (!this.currentToken.equals("true") && !this.currentToken.equals("True") && !this.currentToken.equals("t") && !this.currentToken.equals(ProfileManager.VERSION)) {
                if (!this.currentToken.equals("false") && !this.currentToken.equals("False") && !this.currentToken.equals("f") && !this.currentToken.equals("0")) {
                    throw parseException("Expected \"true\" or \"false\".");
                }
                nextToken();
                return false;
            }
            nextToken();
            return true;
        }

        public double consumeDouble() throws ParseException, NumberFormatException {
            if (DOUBLE_INFINITY.matcher(this.currentToken).matches()) {
                boolean zStartsWith = this.currentToken.startsWith(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                nextToken();
                if (zStartsWith) {
                    return Double.NEGATIVE_INFINITY;
                }
                return Double.POSITIVE_INFINITY;
            }
            if (this.currentToken.equalsIgnoreCase("nan")) {
                nextToken();
                return Double.NaN;
            }
            try {
                double d = Double.parseDouble(this.currentToken);
                nextToken();
                return d;
            } catch (NumberFormatException e) {
                throw floatParseException(e);
            }
        }

        public float consumeFloat() throws ParseException, NumberFormatException {
            if (FLOAT_INFINITY.matcher(this.currentToken).matches()) {
                boolean zStartsWith = this.currentToken.startsWith(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                nextToken();
                if (zStartsWith) {
                    return Float.NEGATIVE_INFINITY;
                }
                return Float.POSITIVE_INFINITY;
            }
            if (FLOAT_NAN.matcher(this.currentToken).matches()) {
                nextToken();
                return Float.NaN;
            }
            try {
                float f = Float.parseFloat(this.currentToken);
                nextToken();
                return f;
            } catch (NumberFormatException e) {
                throw floatParseException(e);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.String consumeIdentifier() throws com.google.protobuf.TextFormat.ParseException {
            /*
                r3 = this;
                r2 = 0
            L1:
                java.lang.String r0 = r3.currentToken
                int r0 = r0.length()
                if (r2 >= r0) goto L4f
                java.lang.String r0 = r3.currentToken
                char r1 = r0.charAt(r2)
                r0 = 97
                if (r0 > r1) goto L33
                r0 = 122(0x7a, float:1.71E-43)
                if (r1 <= r0) goto L43
            L17:
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "Expected identifier. Found '"
                r1.append(r0)
                java.lang.String r0 = r3.currentToken
                r1.append(r0)
                java.lang.String r0 = "'"
                r1.append(r0)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                com.google.protobuf.TextFormat$ParseException r0 = r3.parseException(r0)
                throw r0
            L33:
                r0 = 65
                if (r0 > r1) goto L46
                r0 = 90
                if (r1 <= r0) goto L43
            L3b:
                r0 = 95
                if (r1 == r0) goto L43
            L3f:
                r0 = 46
                if (r1 != r0) goto L17
            L43:
                int r2 = r2 + 1
                goto L1
            L46:
                r0 = 48
                if (r0 > r1) goto L3f
                r0 = 57
                if (r1 <= r0) goto L43
                goto L3b
            L4f:
                java.lang.String r0 = r3.currentToken
                r3.nextToken()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.TextFormat.Tokenizer.consumeIdentifier():java.lang.String");
        }

        public void nextToken() {
            this.previousLine = this.line;
            this.previousColumn = this.column;
            while (this.pos < this.matcher.regionStart()) {
                if (this.text.charAt(this.pos) == '\n') {
                    this.line++;
                    this.column = 0;
                } else {
                    this.column++;
                }
                this.pos++;
            }
            if (this.matcher.regionStart() == this.matcher.regionEnd()) {
                this.currentToken = "";
                return;
            }
            this.matcher.usePattern(TOKEN);
            if (this.matcher.lookingAt()) {
                this.currentToken = this.matcher.group();
                Matcher matcher = this.matcher;
                matcher.region(matcher.end(), this.matcher.regionEnd());
            } else {
                this.currentToken = String.valueOf(this.text.charAt(this.pos));
                Matcher matcher2 = this.matcher;
                matcher2.region(this.pos + 1, matcher2.regionEnd());
            }
            skipWhitespace();
        }

        public boolean lookingAt(String str) {
            return this.currentToken.equals(str);
        }

        public ParseException parseException(String str) {
            return new ParseException(this.line + 1, this.column + 1, str);
        }

        public ParseException parseExceptionPreviousToken(String str) {
            return new ParseException(this.previousLine + 1, this.previousColumn + 1, str);
        }

        public boolean tryConsume(String str) {
            if (this.currentToken.equals(str)) {
                nextToken();
                return true;
            }
            return false;
        }

        public Tokenizer(CharSequence charSequence) {
            this.text = charSequence;
            this.matcher = WHITESPACE.matcher(charSequence);
            skipWhitespace();
            nextToken();
        }

        private ParseException floatParseException(NumberFormatException numberFormatException) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Couldn't parse number: ");
            sb.append(numberFormatException.getMessage());
            return parseException(StringBuilderCache.release(sb));
        }

        private ParseException integerParseException(NumberFormatException numberFormatException) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Couldn't parse integer: ");
            sb.append(numberFormatException.getMessage());
            return parseException(StringBuilderCache.release(sb));
        }

        public void consume(String str) throws ParseException {
            if (tryConsume(str)) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected \"");
            sb.append(str);
            sb.append("\".");
            throw parseException(StringBuilderCache.release(sb));
        }

        private void consumeByteString(List<ByteString> list) throws ParseException {
            char cCharAt;
            if (this.currentToken.length() > 0 && ((cCharAt = this.currentToken.charAt(0)) == '\"' || cCharAt == '\'')) {
                if (this.currentToken.length() >= 2) {
                    String str = this.currentToken;
                    if (str.charAt(str.length() - 1) == cCharAt) {
                        try {
                            String str2 = this.currentToken;
                            ByteString byteStringUnescapeBytes = TextFormat.unescapeBytes(str2.substring(1, str2.length() - 1));
                            nextToken();
                            list.add(byteStringUnescapeBytes);
                            return;
                        } catch (InvalidEscapeSequenceException e) {
                            throw parseException(e.getMessage());
                        }
                    }
                }
                throw parseException("String missing ending quote.");
            }
            throw parseException("Expected string.");
        }

        public /* synthetic */ Tokenizer(CharSequence charSequence, AnonymousClass1 anonymousClass1) {
            this(charSequence);
        }

        public UnknownFieldParseException unknownFieldParseExceptionPreviousToken(String str, String str2) {
            return new UnknownFieldParseException(this.previousLine + 1, this.previousColumn + 1, str, str2);
        }
    }

    /* loaded from: classes43.dex */
    public static class UnknownFieldParseException extends ParseException {
        public final String unknownField;

        public String getUnknownField() {
            return this.unknownField;
        }

        public UnknownFieldParseException(String str) {
            this(-1, -1, "", str);
        }

        public UnknownFieldParseException(int i, int i2, String str, String str2) {
            super(i, i2, str2);
            this.unknownField = str;
        }
    }

    public static Parser getParser() {
        return PARSER;
    }

    public static class Parser {
        public final boolean allowUnknownFields;
        public TextFormatParseInfoTree.Builder parseInfoTreeBuilder;
        public final SingularOverwritePolicy singularOverwritePolicy;

        /* loaded from: classes30.dex */
        public enum SingularOverwritePolicy {
            ALLOW_SINGULAR_OVERWRITES,
            FORBID_SINGULAR_OVERWRITES
        }

        public static Builder newBuilder() {
            return new Builder();
        }

        public static class Builder {
            public boolean allowUnknownFields;
            public TextFormatParseInfoTree.Builder parseInfoTreeBuilder;
            public SingularOverwritePolicy singularOverwritePolicy = SingularOverwritePolicy.ALLOW_SINGULAR_OVERWRITES;

            public Parser build() {
                return new Parser(this.allowUnknownFields, this.singularOverwritePolicy, this.parseInfoTreeBuilder, null);
            }

            public Builder setParseInfoTreeBuilder(TextFormatParseInfoTree.Builder builder) {
                this.parseInfoTreeBuilder = builder;
                return this;
            }

            public Builder setSingularOverwritePolicy(SingularOverwritePolicy singularOverwritePolicy) {
                this.singularOverwritePolicy = singularOverwritePolicy;
                return this;
            }
        }

        public static StringBuilder toStringBuilder(Readable readable) throws IOException {
            StringBuilder sb = new StringBuilder();
            CharBuffer charBufferAllocate = CharBuffer.allocate(4096);
            while (true) {
                int i = readable.read(charBufferAllocate);
                if (i == -1) {
                    return sb;
                }
                charBufferAllocate.flip();
                sb.append((CharSequence) charBufferAllocate, 0, i);
            }
        }

        private void skipFieldMessage(Tokenizer tokenizer) throws ParseException {
            String str;
            if (tokenizer.tryConsume("<")) {
                str = ">";
            } else {
                tokenizer.consume("{");
                str = "}";
            }
            while (!tokenizer.lookingAt(">") && !tokenizer.lookingAt("}")) {
                skipField(tokenizer);
            }
            tokenizer.consume(str);
        }

        private void checkUnknownFields(List<String> list) throws ParseException {
            if (list.isEmpty()) {
                return;
            }
            StringBuilder sb = new StringBuilder("Input contains unknown fields and/or extensions:");
            for (String str : list) {
                sb.append('\n');
                sb.append(str);
            }
            if (this.allowUnknownFields) {
                TextFormat.logger.warning(sb.toString());
            } else {
                String[] strArrSplit = list.get(0).split(Constants.COLON_SEPARATOR);
                throw new ParseException(Integer.valueOf(strArrSplit[0]).intValue(), Integer.valueOf(strArrSplit[1]).intValue(), sb.toString());
            }
        }

        private void skipField(Tokenizer tokenizer) throws ParseException {
            if (!tokenizer.tryConsume("[")) {
                tokenizer.consumeIdentifier();
            } else {
                do {
                    tokenizer.consumeIdentifier();
                } while (tokenizer.tryConsume("."));
                tokenizer.consume("]");
            }
            if (tokenizer.tryConsume(Constants.COLON_SEPARATOR) && !tokenizer.lookingAt("<") && !tokenizer.lookingAt("{")) {
                skipFieldValue(tokenizer);
            } else {
                skipFieldMessage(tokenizer);
            }
            if (!tokenizer.tryConsume(";")) {
                tokenizer.tryConsume(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }

        private void skipFieldValue(Tokenizer tokenizer) throws ParseException {
            if (!tokenizer.tryConsumeString()) {
                if (!tokenizer.tryConsumeIdentifier() && !tokenizer.tryConsumeInt64() && !tokenizer.tryConsumeUInt64() && !tokenizer.tryConsumeDouble() && !tokenizer.tryConsumeFloat()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Invalid field value: ");
                    sb.append(tokenizer.currentToken);
                    throw tokenizer.parseException(StringBuilderCache.release(sb));
                }
                return;
            }
            while (tokenizer.tryConsumeString()) {
            }
        }

        public void merge(Readable readable, Message.Builder builder) throws ParseException {
            merge(readable, ExtensionRegistry.getEmptyRegistry(), builder);
        }

        public void merge(CharSequence charSequence, Message.Builder builder) throws ParseException {
            merge(charSequence, ExtensionRegistry.getEmptyRegistry(), builder);
        }

        public Parser(boolean z, SingularOverwritePolicy singularOverwritePolicy, TextFormatParseInfoTree.Builder builder) {
            this.allowUnknownFields = z;
            this.singularOverwritePolicy = singularOverwritePolicy;
            this.parseInfoTreeBuilder = builder;
        }

        public void merge(Readable readable, ExtensionRegistry extensionRegistry, Message.Builder builder) throws ParseException {
            merge(toStringBuilder(readable), extensionRegistry, builder);
        }

        public void merge(CharSequence charSequence, ExtensionRegistry extensionRegistry, Message.Builder builder) throws ParseException {
            Tokenizer tokenizer = new Tokenizer(charSequence, null);
            MessageReflection.BuilderAdapter builderAdapter = new MessageReflection.BuilderAdapter(builder);
            ArrayList arrayList = new ArrayList();
            while (!tokenizer.atEnd()) {
                mergeField(tokenizer, extensionRegistry, builderAdapter, arrayList);
            }
            checkUnknownFields(arrayList);
        }

        public /* synthetic */ Parser(boolean z, SingularOverwritePolicy singularOverwritePolicy, TextFormatParseInfoTree.Builder builder, AnonymousClass1 anonymousClass1) {
            this(z, singularOverwritePolicy, builder);
        }

        private void mergeField(Tokenizer tokenizer, ExtensionRegistry extensionRegistry, MessageReflection.MergeTarget mergeTarget, List<String> list) throws ParseException {
            mergeField(tokenizer, extensionRegistry, mergeTarget, this.parseInfoTreeBuilder, list);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x00ed, code lost:
        
            if (r2 == null) goto L25;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void mergeField(com.google.protobuf.TextFormat.Tokenizer r21, com.google.protobuf.ExtensionRegistry r22, com.google.protobuf.MessageReflection.MergeTarget r23, com.google.protobuf.TextFormatParseInfoTree.Builder r24, java.util.List<java.lang.String> r25) throws com.google.protobuf.TextFormat.ParseException {
            /*
                Method dump skipped, instructions count: 404
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.TextFormat.Parser.mergeField(com.google.protobuf.TextFormat$Tokenizer, com.google.protobuf.ExtensionRegistry, com.google.protobuf.MessageReflection$MergeTarget, com.google.protobuf.TextFormatParseInfoTree$Builder, java.util.List):void");
        }

        private void consumeFieldValues(Tokenizer tokenizer, ExtensionRegistry extensionRegistry, MessageReflection.MergeTarget mergeTarget, Descriptors.FieldDescriptor fieldDescriptor, ExtensionRegistry.ExtensionInfo extensionInfo, TextFormatParseInfoTree.Builder builder, List<String> list) throws ParseException {
            if (fieldDescriptor.isRepeated() && tokenizer.tryConsume("[")) {
                if (tokenizer.tryConsume("]")) {
                    return;
                }
                while (true) {
                    consumeFieldValue(tokenizer, extensionRegistry, mergeTarget, fieldDescriptor, extensionInfo, builder, list);
                    if (!tokenizer.tryConsume("]")) {
                        tokenizer.consume(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    } else {
                        return;
                    }
                }
            } else {
                consumeFieldValue(tokenizer, extensionRegistry, mergeTarget, fieldDescriptor, extensionInfo, builder, list);
            }
        }

        private void consumeFieldValue(Tokenizer tokenizer, ExtensionRegistry extensionRegistry, MessageReflection.MergeTarget mergeTarget, Descriptors.FieldDescriptor fieldDescriptor, ExtensionRegistry.ExtensionInfo extensionInfo, TextFormatParseInfoTree.Builder builder, List<String> list) throws ParseException {
            String str;
            Object objFindValueByName = null;
            Message message = null;
            if (fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                if (tokenizer.tryConsume("<")) {
                    str = ">";
                } else {
                    tokenizer.consume("{");
                    str = "}";
                }
                if (extensionInfo != null) {
                    message = extensionInfo.defaultInstance;
                }
                MessageReflection.MergeTarget mergeTargetNewMergeTargetForField = mergeTarget.newMergeTargetForField(fieldDescriptor, message);
                while (!tokenizer.tryConsume(str)) {
                    if (!tokenizer.atEnd()) {
                        mergeField(tokenizer, extensionRegistry, mergeTargetNewMergeTargetForField, builder, list);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Expected \"");
                        sb.append(str);
                        sb.append("\".");
                        throw tokenizer.parseException(StringBuilderCache.release(sb));
                    }
                }
                objFindValueByName = mergeTargetNewMergeTargetForField.finish();
            } else {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[fieldDescriptor.getType().ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                        objFindValueByName = Integer.valueOf(tokenizer.consumeInt32());
                        break;
                    case 4:
                    case 5:
                    case 6:
                        objFindValueByName = Long.valueOf(tokenizer.consumeInt64());
                        break;
                    case 7:
                        objFindValueByName = Boolean.valueOf(tokenizer.consumeBoolean());
                        break;
                    case 8:
                        objFindValueByName = Float.valueOf(tokenizer.consumeFloat());
                        break;
                    case 9:
                        objFindValueByName = Double.valueOf(tokenizer.consumeDouble());
                        break;
                    case 10:
                    case 11:
                        objFindValueByName = Integer.valueOf(tokenizer.consumeUInt32());
                        break;
                    case 12:
                    case 13:
                        objFindValueByName = Long.valueOf(tokenizer.consumeUInt64());
                        break;
                    case 14:
                        objFindValueByName = tokenizer.consumeString();
                        break;
                    case 15:
                        objFindValueByName = tokenizer.consumeByteString();
                        break;
                    case 16:
                        Descriptors.EnumDescriptor enumType = fieldDescriptor.getEnumType();
                        if (tokenizer.lookingAtInteger()) {
                            int iConsumeInt32 = tokenizer.consumeInt32();
                            objFindValueByName = enumType.findValueByNumber(iConsumeInt32);
                            if (objFindValueByName == null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("Enum type \"");
                                sb2.append(enumType.getFullName());
                                sb2.append("\" has no value with number ");
                                sb2.append(iConsumeInt32);
                                sb2.append('.');
                                throw tokenizer.parseExceptionPreviousToken(StringBuilderCache.release(sb2));
                            }
                        } else {
                            String strConsumeIdentifier = tokenizer.consumeIdentifier();
                            objFindValueByName = enumType.findValueByName(strConsumeIdentifier);
                            if (objFindValueByName == null) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("Enum type \"");
                                sb3.append(enumType.getFullName());
                                sb3.append("\" has no value named \"");
                                sb3.append(strConsumeIdentifier);
                                sb3.append("\".");
                                throw tokenizer.parseExceptionPreviousToken(StringBuilderCache.release(sb3));
                            }
                        }
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                    case 18:
                        throw new RuntimeException("Can't get here.");
                }
            }
            if (fieldDescriptor.isRepeated()) {
                mergeTarget.addRepeatedField(fieldDescriptor, objFindValueByName);
                return;
            }
            SingularOverwritePolicy singularOverwritePolicy = this.singularOverwritePolicy;
            SingularOverwritePolicy singularOverwritePolicy2 = SingularOverwritePolicy.FORBID_SINGULAR_OVERWRITES;
            if (singularOverwritePolicy == singularOverwritePolicy2 && mergeTarget.hasField(fieldDescriptor)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Non-repeated field \"");
                sb4.append(fieldDescriptor.getFullName());
                sb4.append("\" cannot be overwritten.");
                throw tokenizer.parseExceptionPreviousToken(StringBuilderCache.release(sb4));
            }
            if (this.singularOverwritePolicy == singularOverwritePolicy2 && fieldDescriptor.getContainingOneof() != null && mergeTarget.hasOneof(fieldDescriptor.getContainingOneof())) {
                Descriptors.OneofDescriptor containingOneof = fieldDescriptor.getContainingOneof();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("Field \"");
                sb5.append(fieldDescriptor.getFullName());
                sb5.append("\" is specified along with field \"");
                sb5.append(mergeTarget.getOneofFieldDescriptor(containingOneof).getFullName());
                sb5.append("\", another member of oneof \"");
                sb5.append(containingOneof.getName());
                sb5.append("\".");
                throw tokenizer.parseExceptionPreviousToken(StringBuilderCache.release(sb5));
            }
            mergeTarget.setField(fieldDescriptor, objFindValueByName);
        }
    }

    public static final class TextGenerator {
        public boolean atStartOfLine;
        public final StringBuilder indent;
        public final Appendable output;
        public final boolean singleLineMode;

        public void indent() {
            this.indent.append("  ");
        }

        public void eol() throws IOException {
            if (!this.singleLineMode) {
                this.output.append("\n");
            }
            this.atStartOfLine = true;
        }

        public void outdent() {
            int length = this.indent.length();
            if (length != 0) {
                this.indent.setLength(length - 2);
                return;
            }
            throw new IllegalArgumentException(" Outdent() without matching Indent().");
        }

        public void print(CharSequence charSequence) throws IOException {
            CharSequence charSequence2;
            if (this.atStartOfLine) {
                this.atStartOfLine = false;
                Appendable appendable = this.output;
                if (this.singleLineMode) {
                    charSequence2 = " ";
                } else {
                    charSequence2 = this.indent;
                }
                appendable.append(charSequence2);
            }
            this.output.append(charSequence);
        }

        public TextGenerator(Appendable appendable, boolean z) {
            this.indent = new StringBuilder();
            this.atStartOfLine = false;
            this.output = appendable;
            this.singleLineMode = z;
        }

        public /* synthetic */ TextGenerator(Appendable appendable, boolean z, AnonymousClass1 anonymousClass1) {
            this(appendable, z);
        }
    }

    /* renamed from: com.google.protobuf.TextFormat$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type;

        static {
            int[] iArr = new int[Descriptors.FieldDescriptor.Type.values().length];
            $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type = iArr;
            try {
                iArr[Descriptors.FieldDescriptor.Type.INT32.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.SINT32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.SFIXED32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.INT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.SINT64.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.SFIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.BOOL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.DOUBLE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.UINT32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.FIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.UINT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.FIXED64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.STRING.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.ENUM.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.MESSAGE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.GROUP.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    public static class InvalidEscapeSequenceException extends IOException {
        public static final long serialVersionUID = -8164033650142593304L;

        public InvalidEscapeSequenceException(String str) {
            super(str);
        }
    }

    public static final class Printer {
        public static final Printer DEFAULT = new Printer(true);
        public static final Printer UNICODE = new Printer(false);
        public final boolean escapeNonAscii;

        public Printer(boolean z) {
            this.escapeNonAscii = z;
        }

        public void print(MessageOrBuilder messageOrBuilder, TextGenerator textGenerator) throws IOException {
            for (Map.Entry<Descriptors.FieldDescriptor, Object> entry : messageOrBuilder.getAllFields().entrySet()) {
                printField(entry.getKey(), entry.getValue(), textGenerator);
            }
            printUnknownFields(messageOrBuilder.getUnknownFields(), textGenerator);
        }

        public void printUnknownFields(UnknownFieldSet unknownFieldSet, TextGenerator textGenerator) throws IOException {
            for (Map.Entry<Integer, UnknownFieldSet.Field> entry : unknownFieldSet.asMap().entrySet()) {
                int iIntValue = entry.getKey().intValue();
                UnknownFieldSet.Field value = entry.getValue();
                printUnknownField(iIntValue, 0, value.getVarintList(), textGenerator);
                printUnknownField(iIntValue, 5, value.getFixed32List(), textGenerator);
                printUnknownField(iIntValue, 1, value.getFixed64List(), textGenerator);
                printUnknownField(iIntValue, 2, value.getLengthDelimitedList(), textGenerator);
                for (UnknownFieldSet unknownFieldSet2 : value.getGroupList()) {
                    textGenerator.print(entry.getKey().toString());
                    textGenerator.print(" {");
                    textGenerator.eol();
                    textGenerator.indent();
                    printUnknownFields(unknownFieldSet2, textGenerator);
                    textGenerator.outdent();
                    textGenerator.print("}");
                    textGenerator.eol();
                }
            }
        }

        public void printField(Descriptors.FieldDescriptor fieldDescriptor, Object obj, TextGenerator textGenerator) throws IOException {
            if (fieldDescriptor.isRepeated()) {
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    printSingleField(fieldDescriptor, it.next(), textGenerator);
                }
                return;
            }
            printSingleField(fieldDescriptor, obj, textGenerator);
        }

        private void printSingleField(Descriptors.FieldDescriptor fieldDescriptor, Object obj, TextGenerator textGenerator) throws IOException {
            if (fieldDescriptor.isExtension()) {
                textGenerator.print("[");
                if (fieldDescriptor.getContainingType().getOptions().getMessageSetWireFormat() && fieldDescriptor.getType() == Descriptors.FieldDescriptor.Type.MESSAGE && fieldDescriptor.isOptional() && fieldDescriptor.getExtensionScope() == fieldDescriptor.getMessageType()) {
                    textGenerator.print(fieldDescriptor.getMessageType().getFullName());
                } else {
                    textGenerator.print(fieldDescriptor.getFullName());
                }
                textGenerator.print("]");
            } else if (fieldDescriptor.getType() == Descriptors.FieldDescriptor.Type.GROUP) {
                textGenerator.print(fieldDescriptor.getMessageType().getName());
            } else {
                textGenerator.print(fieldDescriptor.getName());
            }
            Descriptors.FieldDescriptor.JavaType javaType = fieldDescriptor.getJavaType();
            Descriptors.FieldDescriptor.JavaType javaType2 = Descriptors.FieldDescriptor.JavaType.MESSAGE;
            if (javaType == javaType2) {
                textGenerator.print(" {");
                textGenerator.eol();
                textGenerator.indent();
            } else {
                textGenerator.print(": ");
            }
            printFieldValue(fieldDescriptor, obj, textGenerator);
            if (fieldDescriptor.getJavaType() == javaType2) {
                textGenerator.outdent();
                textGenerator.print("}");
            }
            textGenerator.eol();
        }

        public void printFieldValue(Descriptors.FieldDescriptor fieldDescriptor, Object obj, TextGenerator textGenerator) throws IOException {
            String strReplace;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[fieldDescriptor.getType().ordinal()]) {
                case 1:
                case 2:
                case 3:
                    textGenerator.print(((Integer) obj).toString());
                    break;
                case 4:
                case 5:
                case 6:
                    textGenerator.print(((Long) obj).toString());
                    break;
                case 7:
                    textGenerator.print(((Boolean) obj).toString());
                    break;
                case 8:
                    textGenerator.print(((Float) obj).toString());
                    break;
                case 9:
                    textGenerator.print(((Double) obj).toString());
                    break;
                case 10:
                case 11:
                    textGenerator.print(TextFormat.unsignedToString(((Integer) obj).intValue()));
                    break;
                case 12:
                case 13:
                    textGenerator.print(TextFormat.unsignedToString(((Long) obj).longValue()));
                    break;
                case 14:
                    textGenerator.print("\"");
                    if (this.escapeNonAscii) {
                        strReplace = TextFormatEscaper.escapeText((String) obj);
                    } else {
                        strReplace = TextFormat.escapeDoubleQuotesAndBackslashes((String) obj).replace("\n", "\\n");
                    }
                    textGenerator.print(strReplace);
                    textGenerator.print("\"");
                    break;
                case 15:
                    textGenerator.print("\"");
                    if (obj instanceof ByteString) {
                        textGenerator.print(TextFormat.escapeBytes((ByteString) obj));
                    } else {
                        textGenerator.print(TextFormat.escapeBytes((byte[]) obj));
                    }
                    textGenerator.print("\"");
                    break;
                case 16:
                    textGenerator.print(((Descriptors.GenericDescriptor) obj).getName());
                    break;
                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                case 18:
                    print((MessageOrBuilder) obj, textGenerator);
                    break;
            }
        }

        private void printUnknownField(int i, int i2, List<?> list, TextGenerator textGenerator) throws IOException {
            for (Object obj : list) {
                textGenerator.print(String.valueOf(i));
                textGenerator.print(": ");
                TextFormat.printUnknownFieldValue(i2, obj, textGenerator);
                textGenerator.eol();
            }
        }
    }

    public static String escapeBytes(ByteString byteString) {
        return TextFormatEscaper.escapeBytes(byteString);
    }

    public static String escapeDoubleQuotesAndBackslashes(String str) {
        return TextFormatEscaper.escapeDoubleQuotesAndBackslashes(str);
    }

    public static TextGenerator multiLineOutput(Appendable appendable) {
        return new TextGenerator(appendable, false, null);
    }

    public static int parseInt32(String str) {
        return (int) parseInteger(str, true, false);
    }

    public static long parseInt64(String str) {
        return parseInteger(str, true, true);
    }

    public static int parseUInt32(String str) {
        return (int) parseInteger(str, false, false);
    }

    public static long parseUInt64(String str) {
        return parseInteger(str, false, true);
    }

    public static TextGenerator singleLineOutput(Appendable appendable) {
        return new TextGenerator(appendable, true, null);
    }

    public static String escapeBytes(byte[] bArr) {
        return TextFormatEscaper.escapeBytes(bArr);
    }

    public static String escapeText(String str) {
        return escapeBytes(ByteString.copyFromUtf8(str));
    }

    public static String unescapeText(String str) {
        return unescapeBytes(str).toStringUtf8();
    }

    public static String printToString(UnknownFieldSet unknownFieldSet) {
        try {
            StringBuilder sb = new StringBuilder();
            print(unknownFieldSet, sb);
            return sb.toString();
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    public static String printToUnicodeString(MessageOrBuilder messageOrBuilder) {
        try {
            StringBuilder sb = new StringBuilder();
            Printer.UNICODE.print(messageOrBuilder, multiLineOutput(sb));
            return sb.toString();
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    public static String shortDebugString(UnknownFieldSet unknownFieldSet) {
        try {
            StringBuilder sb = new StringBuilder();
            Printer.DEFAULT.printUnknownFields(unknownFieldSet, singleLineOutput(sb));
            return sb.toString();
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    public static String unsignedToString(long j) {
        if (j >= 0) {
            return Long.toString(j);
        }
        return BigInteger.valueOf(j & Long.MAX_VALUE).setBit(63).toString();
    }

    public static String printToString(MessageOrBuilder messageOrBuilder) {
        try {
            StringBuilder sb = new StringBuilder();
            print(messageOrBuilder, sb);
            return sb.toString();
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    public static String printToUnicodeString(UnknownFieldSet unknownFieldSet) {
        try {
            StringBuilder sb = new StringBuilder();
            Printer.UNICODE.printUnknownFields(unknownFieldSet, multiLineOutput(sb));
            return sb.toString();
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    public static String shortDebugString(MessageOrBuilder messageOrBuilder) {
        try {
            StringBuilder sb = new StringBuilder();
            Printer.DEFAULT.print(messageOrBuilder, singleLineOutput(sb));
            return sb.toString();
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    public static String unsignedToString(int i) {
        if (i >= 0) {
            return Integer.toString(i);
        }
        return Long.toString(i & 4294967295L);
    }

    public static ByteString unescapeBytes(CharSequence charSequence) throws InvalidEscapeSequenceException {
        int i;
        int i2;
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8(charSequence.toString());
        int size = byteStringCopyFromUtf8.size();
        byte[] bArr = new byte[size];
        int i3 = 0;
        int i4 = 0;
        while (i3 < byteStringCopyFromUtf8.size()) {
            byte bByteAt = byteStringCopyFromUtf8.byteAt(i3);
            if (bByteAt == 92) {
                i3++;
                if (i3 < byteStringCopyFromUtf8.size()) {
                    byte bByteAt2 = byteStringCopyFromUtf8.byteAt(i3);
                    if (isOctal(bByteAt2)) {
                        int iDigitValue = digitValue(bByteAt2);
                        int i5 = i3 + 1;
                        if (i5 < byteStringCopyFromUtf8.size() && isOctal(byteStringCopyFromUtf8.byteAt(i5))) {
                            iDigitValue = (iDigitValue * 8) + digitValue(byteStringCopyFromUtf8.byteAt(i5));
                            i3 = i5;
                        }
                        int i6 = i3 + 1;
                        if (i6 < byteStringCopyFromUtf8.size() && isOctal(byteStringCopyFromUtf8.byteAt(i6))) {
                            iDigitValue = (iDigitValue * 8) + digitValue(byteStringCopyFromUtf8.byteAt(i6));
                            i3 = i6;
                        }
                        i = i4 + 1;
                        bArr[i4] = (byte) iDigitValue;
                    } else {
                        if (bByteAt2 != 34) {
                            if (bByteAt2 != 39) {
                                if (bByteAt2 != 92) {
                                    if (bByteAt2 != 102) {
                                        if (bByteAt2 != 110) {
                                            if (bByteAt2 != 114) {
                                                if (bByteAt2 != 116) {
                                                    if (bByteAt2 != 118) {
                                                        if (bByteAt2 != 120) {
                                                            if (bByteAt2 != 97) {
                                                                if (bByteAt2 == 98) {
                                                                    i2 = i4 + 1;
                                                                    bArr[i4] = 8;
                                                                } else {
                                                                    StringBuilder sb = StringBuilderCache.get();
                                                                    sb.append("Invalid escape sequence: '\\");
                                                                    sb.append((char) bByteAt2);
                                                                    sb.append('\'');
                                                                    throw new InvalidEscapeSequenceException(StringBuilderCache.release(sb));
                                                                }
                                                            } else {
                                                                i2 = i4 + 1;
                                                                bArr[i4] = 7;
                                                            }
                                                        } else {
                                                            i3++;
                                                            if (i3 < byteStringCopyFromUtf8.size() && isHex(byteStringCopyFromUtf8.byteAt(i3))) {
                                                                int iDigitValue2 = digitValue(byteStringCopyFromUtf8.byteAt(i3));
                                                                int i7 = i3 + 1;
                                                                if (i7 < byteStringCopyFromUtf8.size() && isHex(byteStringCopyFromUtf8.byteAt(i7))) {
                                                                    iDigitValue2 = (iDigitValue2 * 16) + digitValue(byteStringCopyFromUtf8.byteAt(i7));
                                                                    i3 = i7;
                                                                }
                                                                i = i4 + 1;
                                                                bArr[i4] = (byte) iDigitValue2;
                                                            } else {
                                                                throw new InvalidEscapeSequenceException("Invalid escape sequence: '\\x' with no digits");
                                                            }
                                                        }
                                                    } else {
                                                        i2 = i4 + 1;
                                                        bArr[i4] = 11;
                                                    }
                                                } else {
                                                    i2 = i4 + 1;
                                                    bArr[i4] = 9;
                                                }
                                            } else {
                                                i2 = i4 + 1;
                                                bArr[i4] = 13;
                                            }
                                        } else {
                                            i2 = i4 + 1;
                                            bArr[i4] = 10;
                                        }
                                    } else {
                                        i2 = i4 + 1;
                                        bArr[i4] = 12;
                                    }
                                } else {
                                    i2 = i4 + 1;
                                    bArr[i4] = 92;
                                }
                            } else {
                                i2 = i4 + 1;
                                bArr[i4] = 39;
                            }
                        } else {
                            i2 = i4 + 1;
                            bArr[i4] = 34;
                        }
                        i4 = i2;
                        i3++;
                    }
                } else {
                    throw new InvalidEscapeSequenceException("Invalid escape sequence: '\\' at end of string.");
                }
            } else {
                i = i4 + 1;
                bArr[i4] = bByteAt;
            }
            i4 = i;
            i3++;
        }
        if (size == i4) {
            return ByteString.wrap(bArr);
        }
        return ByteString.copyFrom(bArr, 0, i4);
    }

    public static void print(MessageOrBuilder messageOrBuilder, Appendable appendable) throws IOException {
        Printer.DEFAULT.print(messageOrBuilder, multiLineOutput(appendable));
    }

    public static void printUnicode(UnknownFieldSet unknownFieldSet, Appendable appendable) throws IOException {
        Printer.UNICODE.printUnknownFields(unknownFieldSet, multiLineOutput(appendable));
    }

    public static void merge(CharSequence charSequence, Message.Builder builder) throws ParseException {
        PARSER.merge(charSequence, builder);
    }

    public static void print(UnknownFieldSet unknownFieldSet, Appendable appendable) throws IOException {
        Printer.DEFAULT.printUnknownFields(unknownFieldSet, multiLineOutput(appendable));
    }

    public static String printFieldToString(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        try {
            StringBuilder sb = new StringBuilder();
            printField(fieldDescriptor, obj, sb);
            return sb.toString();
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    public static void printUnicode(MessageOrBuilder messageOrBuilder, Appendable appendable) throws IOException {
        Printer.UNICODE.print(messageOrBuilder, multiLineOutput(appendable));
    }

    public static void merge(Readable readable, Message.Builder builder) throws ParseException {
        PARSER.merge(readable, builder);
    }

    public static String shortDebugString(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        try {
            StringBuilder sb = new StringBuilder();
            Printer.DEFAULT.printField(fieldDescriptor, obj, singleLineOutput(sb));
            return sb.toString();
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    public static void merge(Readable readable, ExtensionRegistry extensionRegistry, Message.Builder builder) throws ParseException {
        PARSER.merge(readable, extensionRegistry, builder);
    }

    public static void printUnknownFieldValue(int i, Object obj, Appendable appendable) throws IOException {
        printUnknownFieldValue(i, obj, multiLineOutput(appendable));
    }

    public static void merge(CharSequence charSequence, ExtensionRegistry extensionRegistry, Message.Builder builder) throws ParseException {
        PARSER.merge(charSequence, extensionRegistry, builder);
    }

    public static void printField(Descriptors.FieldDescriptor fieldDescriptor, Object obj, Appendable appendable) throws IOException {
        Printer.DEFAULT.printField(fieldDescriptor, obj, multiLineOutput(appendable));
    }

    public static void printFieldValue(Descriptors.FieldDescriptor fieldDescriptor, Object obj, Appendable appendable) throws IOException {
        Printer.DEFAULT.printFieldValue(fieldDescriptor, obj, multiLineOutput(appendable));
    }

    public static void printUnicodeFieldValue(Descriptors.FieldDescriptor fieldDescriptor, Object obj, Appendable appendable) throws IOException {
        Printer.UNICODE.printFieldValue(fieldDescriptor, obj, multiLineOutput(appendable));
    }

    public static void printUnknownFieldValue(int i, Object obj, TextGenerator textGenerator) throws IOException {
        int tagWireType = WireFormat.getTagWireType(i);
        if (tagWireType != 0) {
            if (tagWireType != 1) {
                if (tagWireType != 2) {
                    if (tagWireType != 3) {
                        if (tagWireType == 5) {
                            textGenerator.print(String.format(null, "0x%08x", obj));
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Bad tag: ");
                        sb.append(i);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                    Printer.DEFAULT.printUnknownFields((UnknownFieldSet) obj, textGenerator);
                    return;
                }
                try {
                    UnknownFieldSet from = UnknownFieldSet.parseFrom((ByteString) obj);
                    textGenerator.print("{");
                    textGenerator.eol();
                    textGenerator.indent();
                    Printer.DEFAULT.printUnknownFields(from, textGenerator);
                    textGenerator.outdent();
                    textGenerator.print("}");
                    return;
                } catch (InvalidProtocolBufferException unused) {
                    textGenerator.print("\"");
                    textGenerator.print(escapeBytes((ByteString) obj));
                    textGenerator.print("\"");
                    return;
                }
            }
            textGenerator.print(String.format(null, "0x%016x", obj));
            return;
        }
        textGenerator.print(unsignedToString(((Long) obj).longValue()));
    }

    public static long parseInteger(String str, boolean z, boolean z2) throws NumberFormatException {
        int i;
        int i2 = 0;
        if (str.startsWith(Constants.ACCEPT_TIME_SEPARATOR_SERVER, 0)) {
            if (z) {
                i2 = 1;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Number must be positive: ");
                sb.append(str);
                throw new NumberFormatException(StringBuilderCache.release(sb));
            }
        }
        int i3 = i2;
        if (str.startsWith("0x", i2)) {
            i2 += 2;
            i = 16;
        } else if (str.startsWith("0", i2)) {
            i = 8;
        } else {
            i = 10;
        }
        String strSubstring = str.substring(i2);
        if (strSubstring.length() < 16) {
            long j = Long.parseLong(strSubstring, i);
            if (i3 != 0) {
                j = -j;
            }
            if (!z2) {
                if (z) {
                    if (j > 2147483647L || j < -2147483648L) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Number out of range for 32-bit signed integer: ");
                        sb2.append(str);
                        throw new NumberFormatException(StringBuilderCache.release(sb2));
                    }
                } else {
                    if (j < 4294967296L && j >= 0) {
                        return j;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Number out of range for 32-bit unsigned integer: ");
                    sb3.append(str);
                    throw new NumberFormatException(StringBuilderCache.release(sb3));
                }
            }
            return j;
        }
        BigInteger bigInteger = new BigInteger(strSubstring, i);
        if (i3 != 0) {
            bigInteger = bigInteger.negate();
        }
        if (!z2) {
            if (z) {
                if (bigInteger.bitLength() > 31) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Number out of range for 32-bit signed integer: ");
                    sb4.append(str);
                    throw new NumberFormatException(StringBuilderCache.release(sb4));
                }
            } else if (bigInteger.bitLength() > 32) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("Number out of range for 32-bit unsigned integer: ");
                sb5.append(str);
                throw new NumberFormatException(StringBuilderCache.release(sb5));
            }
        } else if (z) {
            if (bigInteger.bitLength() > 63) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("Number out of range for 64-bit signed integer: ");
                sb6.append(str);
                throw new NumberFormatException(StringBuilderCache.release(sb6));
            }
        } else if (bigInteger.bitLength() > 64) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("Number out of range for 64-bit unsigned integer: ");
            sb7.append(str);
            throw new NumberFormatException(StringBuilderCache.release(sb7));
        }
        return bigInteger.longValue();
    }
}
