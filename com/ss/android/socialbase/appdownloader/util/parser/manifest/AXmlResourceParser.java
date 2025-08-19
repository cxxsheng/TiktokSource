package com.ss.android.socialbase.appdownloader.util.parser.manifest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.util.logging.Logger;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes41.dex */
public class AXmlResourceParser implements XmlResourceParser {
    public static final Logger LOGGER = Logger.getLogger(AXmlResourceParser.class.getName());
    public boolean isOperational;
    public int[] mAttributes;
    public int mClassIndex;
    public int mEvent;
    public int mIdIndex;
    public ExtCountingDataInput mIn;
    public int mLineNumber;
    public int mNameIndex;
    public int mNamespaceIndex;
    public final NamespaceStack mNamespaces = new NamespaceStack();
    public int[] mResourceIds;
    public StringBlock mStringBlock;
    public int mStyleIndex;
    public boolean m_decreaseDepth;

    @Override // com.ss.android.socialbase.appdownloader.util.parser.manifest.AttributeSet
    public int getAttributeListValue(int i, String[] strArr, int i2) {
        return 0;
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.manifest.AttributeSet
    public int getAttributeListValue(String str, String str2, String[] strArr, int i) {
        return 0;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getAttributeType(int i) {
        return "CDATA";
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getColumnNumber() {
        return -1;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean getFeature(String str) {
        return false;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getInputEncoding() {
        return null;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public Object getProperty(String str) {
        return null;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean isAttributeDefault(int i) {
        return false;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean isEmptyElementTag() {
        return false;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean isWhitespace() {
        return false;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getEventType() {
        return this.mEvent;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getLineNumber() {
        return this.mLineNumber;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int nextToken() {
        return next();
    }

    public AXmlResourceParser() {
        resetEventInfo();
    }

    @Override // org.xmlpull.v1.XmlPullParser, com.ss.android.socialbase.appdownloader.util.parser.manifest.AttributeSet
    public int getAttributeCount() {
        if (this.mEvent != 2) {
            return -1;
        }
        return this.mAttributes.length / 5;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getDepth() {
        return this.mNamespaces.getDepth() - 1;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getNamespace() {
        return this.mStringBlock.getString(this.mNamespaceIndex);
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getPrefix() {
        return this.mStringBlock.getString(this.mNamespaces.findPrefix(this.mNamespaceIndex));
    }

    private void resetEventInfo() {
        this.mEvent = -1;
        this.mLineNumber = -1;
        this.mNameIndex = -1;
        this.mNamespaceIndex = -1;
        this.mAttributes = null;
        this.mIdIndex = -1;
        this.mClassIndex = -1;
        this.mStyleIndex = -1;
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.manifest.XmlResourceParser
    public void close() {
        if (!this.isOperational) {
            return;
        }
        this.isOperational = false;
        this.mIn = null;
        this.mStringBlock = null;
        this.mResourceIds = null;
        this.mNamespaces.reset();
        resetEventInfo();
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.manifest.AttributeSet
    public String getClassAttribute() {
        int i = this.mClassIndex;
        if (i == -1) {
            return null;
        }
        return this.mStringBlock.getString(this.mAttributes[getAttributeOffset(i) + 2]);
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.manifest.AttributeSet
    public String getIdAttribute() {
        int i = this.mIdIndex;
        if (i == -1) {
            return null;
        }
        return this.mStringBlock.getString(this.mAttributes[getAttributeOffset(i) + 2]);
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getName() {
        int i = this.mNameIndex;
        if (i != -1) {
            int i2 = this.mEvent;
            if (i2 != 2 && i2 != 3) {
                return null;
            }
            return this.mStringBlock.getString(i);
        }
        return null;
    }

    @Override // org.xmlpull.v1.XmlPullParser, com.ss.android.socialbase.appdownloader.util.parser.manifest.AttributeSet
    public String getPositionDescription() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XML line #");
        sb.append(getLineNumber());
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.manifest.AttributeSet
    public int getStyleAttribute() {
        int i = this.mStyleIndex;
        if (i == -1) {
            return 0;
        }
        return this.mAttributes[getAttributeOffset(i) + 4];
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getText() {
        int i = this.mNameIndex;
        if (i != -1 && this.mEvent == 4) {
            return this.mStringBlock.getString(i);
        }
        return null;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int next() throws XmlPullParserException, IOException {
        if (this.mIn != null) {
            try {
                doNext();
                return this.mEvent;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.par.manifest.ax", "nex", "java/io/IOException", ProfileManager.VERSION);
                close();
                throw e;
            }
        }
        throw new XmlPullParserException("Parser is not opened.", this, null);
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int nextTag() throws XmlPullParserException, IOException {
        int next = next();
        if (next == 4) {
            if (isWhitespace()) {
                next = next();
                if (next != 2) {
                }
                return next;
            }
        } else if (next != 2 || next == 3) {
            return next;
        }
        throw new XmlPullParserException("Expected start or end tag.", this, null);
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String nextText() throws XmlPullParserException, IOException {
        if (getEventType() == 2) {
            int next = next();
            if (next == 4) {
                String text = getText();
                if (next() == 3) {
                    return text;
                }
                throw new XmlPullParserException("Event TEXT must be immediately followed by END_TAG.", this, null);
            }
            if (next == 3) {
                return "";
            }
            throw new XmlPullParserException("Parser must be on START_TAG or TEXT to read text.", this, null);
        }
        throw new XmlPullParserException("Parser must be on START_TAG to read next text.", this, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x016a, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("Invalid resource ids size (");
        r1.append(r5);
        r1.append(").");
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0184, code lost:
    
        throw new java.io.IOException(com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01b2, code lost:
    
        r11.mIn.skipBytes(r11.mIn.readInt() - 8);
        com.ss.android.socialbase.appdownloader.util.parser.manifest.AXmlResourceParser.LOGGER.warning(java.lang.String.format("Unknown chunk type at: (0x%08x) skipping...", java.lang.Integer.valueOf(r11.mIn.position())));
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01d7, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void doNext() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.appdownloader.util.parser.manifest.AXmlResourceParser.doNext():void");
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getNamespace(String str) {
        throw new RuntimeException("Method is not supported.");
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getNamespaceCount(int i) {
        return this.mNamespaces.getAccumulatedCount(i);
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void setInput(Reader reader) throws XmlPullParserException {
        throw new XmlPullParserException("Method is not supported.");
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.manifest.AttributeSet
    public int getAttributeValueData(int i) {
        return this.mAttributes[getAttributeOffset(i) + 4];
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.manifest.AttributeSet
    public int getAttributeValueType(int i) {
        return this.mAttributes[getAttributeOffset(i) + 3];
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getNamespacePrefix(int i) {
        return this.mStringBlock.getString(this.mNamespaces.getPrefix(i));
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getNamespaceUri(int i) {
        return this.mStringBlock.getString(this.mNamespaces.getUri(i));
    }

    private String escapeXmlChars(String str) {
        return str.replace("&", "&amp;").replace("<", "&lt;");
    }

    private String getNonDefaultNamespaceUri(int i) {
        if (this.mStringBlock.getString(this.mNamespaces.getPrefix(i)) != null) {
            return this.mStringBlock.getString(this.mNamespaces.getUri(i));
        }
        return "http://schemas.android.com/apk/res-auto";
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.manifest.AttributeSet
    public int getAttributeNameResource(int i) {
        int i2 = this.mAttributes[getAttributeOffset(i) + 1];
        int[] iArr = this.mResourceIds;
        if (iArr != null && i2 >= 0 && i2 < iArr.length) {
            return iArr[i2];
        }
        return 0;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getAttributePrefix(int i) {
        int iFindPrefix = this.mNamespaces.findPrefix(this.mAttributes[getAttributeOffset(i)]);
        if (iFindPrefix == -1) {
            return "";
        }
        return this.mStringBlock.getString(iFindPrefix);
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.manifest.AttributeSet
    public int getIdAttributeResourceValue(int i) {
        int i2 = this.mIdIndex;
        if (i2 == -1) {
            return i;
        }
        int attributeOffset = getAttributeOffset(i2);
        int[] iArr = this.mAttributes;
        if (iArr[attributeOffset + 3] != 1) {
            return i;
        }
        return iArr[attributeOffset + 4];
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public char[] getTextCharacters(int[] iArr) {
        String text = getText();
        if (text == null) {
            return null;
        }
        iArr[0] = 0;
        iArr[1] = text.length();
        char[] cArr = new char[text.length()];
        text.getChars(0, text.length(), cArr, 0);
        return cArr;
    }

    public void open(InputStream inputStream) {
        close();
        if (inputStream != null) {
            this.mIn = new ExtCountingDataInput(new LittleEndianDataInputStream(inputStream));
        }
    }

    private int getAttributeOffset(int i) {
        if (this.mEvent == 2) {
            int i2 = i * 5;
            if (i2 < this.mAttributes.length) {
                return i2;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid attribute index (");
            sb.append(i);
            sb.append(").");
            throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
        }
        throw new IndexOutOfBoundsException("Current event is not START_TAG.");
    }

    @Override // org.xmlpull.v1.XmlPullParser, com.ss.android.socialbase.appdownloader.util.parser.manifest.AttributeSet
    public String getAttributeName(int i) {
        int i2 = this.mAttributes[getAttributeOffset(i) + 1];
        if (i2 == -1) {
            return "";
        }
        String string = this.mStringBlock.getString(i2);
        int attributeNameResource = getAttributeNameResource(i);
        if (string != null) {
            return string;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("APKTOOL_MISSING_");
        sb.append(Integer.toHexString(attributeNameResource));
        return StringBuilderCache.release(sb);
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getAttributeNamespace(int i) {
        int attributeOffset = getAttributeOffset(i);
        int i2 = this.mAttributes[attributeOffset];
        ResID resID = new ResID(getAttributeNameResource(i));
        if (i2 == -1) {
            if (resID.pkgId == 1) {
                return "http://schemas.android.com/apk/res/android";
            }
            return "";
        }
        if (i2 != -1) {
            String string = this.mStringBlock.getString(i2);
            if (string != null && !string.isEmpty()) {
                return string;
            }
            if (resID.pkgId != 127) {
                return "http://schemas.android.com/apk/res/android";
            }
            return getNonDefaultNamespaceUri(attributeOffset);
        }
        return "";
    }

    @Override // org.xmlpull.v1.XmlPullParser, com.ss.android.socialbase.appdownloader.util.parser.manifest.AttributeSet
    public String getAttributeValue(int i) {
        int attributeOffset = getAttributeOffset(i);
        int[] iArr = this.mAttributes;
        int i2 = iArr[attributeOffset + 3];
        int i3 = iArr[attributeOffset + 4];
        int i4 = iArr[attributeOffset + 2];
        if (i2 == 3) {
            return escapeXmlChars(this.mStringBlock.getString(i4));
        }
        if (i2 >= 16 && i2 <= 31) {
            return Integer.toString(i3);
        }
        return TypedValue.coerceToString(i2, i3);
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void setInput(InputStream inputStream, String str) {
        open(inputStream);
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void defineEntityReplacementText(String str, String str2) throws XmlPullParserException {
        throw new XmlPullParserException("Method is not supported.");
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.manifest.AttributeSet
    public int getAttributeUnsignedIntValue(int i, int i2) {
        return getAttributeIntValue(i, i2);
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void setFeature(String str, boolean z) throws XmlPullParserException {
        throw new XmlPullParserException("Method is not supported.");
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void setProperty(String str, Object obj) throws XmlPullParserException {
        throw new XmlPullParserException("Method is not supported.");
    }

    @Override // org.xmlpull.v1.XmlPullParser, com.ss.android.socialbase.appdownloader.util.parser.manifest.AttributeSet
    public String getAttributeValue(String str, String str2) {
        int iFindAttribute = findAttribute(str, str2);
        if (iFindAttribute == -1) {
            return "";
        }
        return getAttributeValue(iFindAttribute);
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.manifest.AttributeSet
    public boolean getAttributeBooleanValue(int i, boolean z) {
        if (getAttributeIntValue(i, z ? 1 : 0) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.manifest.AttributeSet
    public float getAttributeFloatValue(int i, float f) {
        int attributeOffset = getAttributeOffset(i);
        int[] iArr = this.mAttributes;
        if (iArr[attributeOffset + 3] == 4) {
            return Float.intBitsToFloat(iArr[attributeOffset + 4]);
        }
        return f;
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.manifest.AttributeSet
    public int getAttributeIntValue(int i, int i2) {
        int attributeOffset = getAttributeOffset(i);
        int[] iArr = this.mAttributes;
        int i3 = iArr[attributeOffset + 3];
        if (i3 >= 16 && i3 <= 31) {
            return iArr[attributeOffset + 4];
        }
        return i2;
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.manifest.AttributeSet
    public int getAttributeResourceValue(int i, int i2) {
        int attributeOffset = getAttributeOffset(i);
        int[] iArr = this.mAttributes;
        if (iArr[attributeOffset + 3] == 1) {
            return iArr[attributeOffset + 4];
        }
        return i2;
    }

    private int findAttribute(String str, String str2) {
        int iFind;
        int iFind2;
        StringBlock stringBlock = this.mStringBlock;
        if (stringBlock == null || str2 == null || (iFind = stringBlock.find(str2)) == -1) {
            return -1;
        }
        if (str != null) {
            iFind2 = this.mStringBlock.find(str);
        } else {
            iFind2 = -1;
        }
        int i = 0;
        while (true) {
            int[] iArr = this.mAttributes;
            if (i == iArr.length) {
                break;
            }
            if (iFind == iArr[i + 1] && (iFind2 == -1 || iFind2 == iArr[i])) {
                break;
            }
            i += 5;
        }
        return i / 5;
    }

    public static String getPreferredString(String str, String str2) {
        if (str != null && str2 != null) {
            int iLastIndexOf = str.lastIndexOf("/");
            int iLastIndexOf2 = str.lastIndexOf(Constants.COLON_SEPARATOR);
            if (iLastIndexOf != -1) {
                if (iLastIndexOf2 == -1) {
                    String strSubstring = str.substring(0, iLastIndexOf);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strSubstring);
                    sb.append("/");
                    sb.append(str2);
                    return StringBuilderCache.release(sb);
                }
                return str;
            }
            if (str.equals(str2)) {
                return str;
            }
            return str2;
        }
        return str;
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.manifest.AttributeSet
    public boolean getAttributeBooleanValue(String str, String str2, boolean z) {
        int iFindAttribute = findAttribute(str, str2);
        if (iFindAttribute == -1) {
            return z;
        }
        return getAttributeBooleanValue(iFindAttribute, z);
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.manifest.AttributeSet
    public float getAttributeFloatValue(String str, String str2, float f) {
        int iFindAttribute = findAttribute(str, str2);
        if (iFindAttribute == -1) {
            return f;
        }
        return getAttributeFloatValue(iFindAttribute, f);
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.manifest.AttributeSet
    public int getAttributeIntValue(String str, String str2, int i) {
        int iFindAttribute = findAttribute(str, str2);
        if (iFindAttribute == -1) {
            return i;
        }
        return getAttributeIntValue(iFindAttribute, i);
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.manifest.AttributeSet
    public int getAttributeResourceValue(String str, String str2, int i) {
        int iFindAttribute = findAttribute(str, str2);
        if (iFindAttribute == -1) {
            return i;
        }
        return getAttributeResourceValue(iFindAttribute, i);
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.manifest.AttributeSet
    public int getAttributeUnsignedIntValue(String str, String str2, int i) {
        int iFindAttribute = findAttribute(str, str2);
        if (iFindAttribute == -1) {
            return i;
        }
        return getAttributeUnsignedIntValue(iFindAttribute, i);
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void require(int i, String str, String str2) throws XmlPullParserException {
        if (i == getEventType() && ((str == null || str.equals(getNamespace())) && (str2 == null || str2.equals(getName())))) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(XmlPullParser.TYPES[i]);
        sb.append(" is expected.");
        throw new XmlPullParserException(StringBuilderCache.release(sb), this, null);
    }
}
