package com.ss.android.socialbase.appdownloader.util.package_info;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;

/* loaded from: classes3.dex */
public class AXmlResourceParser implements XmlResourceParser {
    public int[] m_attributes;
    public int m_classAttribute;
    public boolean m_decreaseDepth;
    public int m_event;
    public int m_idAttribute;
    public int m_lineNumber;
    public int m_name;
    public int m_namespaceUri;
    public NamespaceStack m_namespaces = new NamespaceStack();
    public boolean m_operational;
    public IntReader m_reader;
    public int[] m_resourceIDs;
    public StringBlock m_strings;
    public int m_styleAttribute;

    public int getAttributeListValue(int i, String[] strArr, int i2) {
        return 0;
    }

    public int getAttributeListValue(String str, String str2, String[] strArr, int i) {
        return 0;
    }

    public String getAttributeType(int i) {
        return "CDATA";
    }

    @Override // com.ss.android.socialbase.appdownloader.util.package_info.XmlPullParser
    public int getColumnNumber() {
        return -1;
    }

    public boolean getFeature(String str) {
        return false;
    }

    public String getInputEncoding() {
        return null;
    }

    public Object getProperty(String str) {
        return null;
    }

    public boolean isAttributeDefault(int i) {
        return false;
    }

    public boolean isEmptyElementTag() {
        return false;
    }

    @Override // com.ss.android.socialbase.appdownloader.util.package_info.XmlPullParser
    public boolean isWhitespace() {
        return false;
    }

    public static final class NamespaceStack {
        public int[] m_data = new int[32];
        public int m_dataLength;
        public int m_depth;

        public final int getDepth() {
            return this.m_depth;
        }

        public final void reset() {
            this.m_dataLength = 0;
            this.m_depth = 0;
        }

        public final int getCurrentCount() {
            int i = this.m_dataLength;
            if (i == 0) {
                return 0;
            }
            return this.m_data[i - 1];
        }

        public final void decreaseDepth() {
            int i = this.m_dataLength;
            if (i != 0) {
                int i2 = i - 1;
                int i3 = this.m_data[i2] * 2;
                if ((i2 - 1) - i3 != 0) {
                    this.m_dataLength = i - (i3 + 2);
                    this.m_depth--;
                }
            }
        }

        public final void increaseDepth() {
            ensureDataCapacity(2);
            int i = this.m_dataLength;
            int[] iArr = this.m_data;
            iArr[i] = 0;
            iArr[i + 1] = 0;
            this.m_dataLength = i + 2;
            this.m_depth++;
        }

        public final boolean pop() {
            int i;
            int[] iArr;
            int i2;
            int i3 = this.m_dataLength;
            if (i3 == 0 || (i2 = (iArr = this.m_data)[i3 - 1]) == 0) {
                return false;
            }
            int i4 = i2 - 1;
            int i5 = i - 2;
            iArr[i5] = i4;
            iArr[i5 - ((i4 * 2) + 1)] = i4;
            this.m_dataLength = i3 - 2;
            return true;
        }

        public final int findPrefix(int i) {
            return find(i, false);
        }

        public final int getPrefix(int i) {
            return get(i, true);
        }

        public final int getUri(int i) {
            return get(i, false);
        }

        private void ensureDataCapacity(int i) {
            int[] iArr = this.m_data;
            int length = iArr.length;
            int i2 = this.m_dataLength;
            int i3 = length - i2;
            if (i3 <= i) {
                int[] iArr2 = new int[(iArr.length + i3) * 2];
                System.arraycopy(iArr, 0, iArr2, 0, i2);
                this.m_data = iArr2;
            }
        }

        public final int getAccumulatedCount(int i) {
            int i2 = 0;
            if (this.m_dataLength != 0 && i >= 0) {
                int i3 = this.m_depth;
                if (i > i3) {
                    i = i3;
                }
                int i4 = 0;
                while (i != 0) {
                    int i5 = this.m_data[i4];
                    i2 += i5;
                    i4 += (i5 * 2) + 2;
                    i--;
                }
            }
            return i2;
        }

        private final int find(int i, boolean z) {
            int i2 = this.m_dataLength;
            if (i2 == 0) {
                return -1;
            }
            int i3 = i2 - 1;
            for (int i4 = this.m_depth; i4 != 0; i4--) {
                i3 -= 2;
                for (int i5 = this.m_data[i3]; i5 != 0; i5--) {
                    if (z) {
                        int[] iArr = this.m_data;
                        if (iArr[i3] == i) {
                            return iArr[i3 + 1];
                        }
                    } else {
                        int[] iArr2 = this.m_data;
                        if (iArr2[i3 + 1] == i) {
                            return iArr2[i3];
                        }
                    }
                    i3 -= 2;
                }
            }
            return -1;
        }

        private final int get(int i, boolean z) {
            if (this.m_dataLength != 0 && i >= 0) {
                int i2 = 0;
                for (int i3 = this.m_depth; i3 != 0; i3--) {
                    int[] iArr = this.m_data;
                    int i4 = iArr[i2];
                    if (i < i4) {
                        int i5 = i2 + (i * 2) + 1;
                        if (!z) {
                            i5++;
                        }
                        return iArr[i5];
                    }
                    i -= i4;
                    i2 += (i4 * 2) + 2;
                }
            }
            return -1;
        }

        public final void push(int i, int i2) {
            if (this.m_depth == 0) {
                increaseDepth();
            }
            ensureDataCapacity(2);
            int i3 = this.m_dataLength;
            int i4 = i3 - 1;
            int[] iArr = this.m_data;
            int i5 = iArr[i4];
            int i6 = (i4 - 1) - (i5 * 2);
            int i7 = i5 + 1;
            iArr[i6] = i7;
            iArr[i4] = i;
            iArr[i4 + 1] = i2;
            iArr[i4 + 2] = i7;
            this.m_dataLength = i3 + 2;
        }
    }

    @Override // com.ss.android.socialbase.appdownloader.util.package_info.XmlPullParser
    public int getEventType() {
        return this.m_event;
    }

    @Override // com.ss.android.socialbase.appdownloader.util.package_info.XmlPullParser
    public int getLineNumber() {
        return this.m_lineNumber;
    }

    public final StringBlock getStrings() {
        return this.m_strings;
    }

    public int nextToken() {
        return next();
    }

    public AXmlResourceParser() {
        resetEventInfo();
    }

    @Override // com.ss.android.socialbase.appdownloader.util.package_info.XmlPullParser, com.ss.android.socialbase.appdownloader.util.package_info.AttributeSet
    public int getAttributeCount() {
        if (this.m_event != 2) {
            return -1;
        }
        return this.m_attributes.length / 5;
    }

    public int getDepth() {
        return this.m_namespaces.getDepth() - 1;
    }

    @Override // com.ss.android.socialbase.appdownloader.util.package_info.XmlPullParser
    public String getNamespace() {
        return this.m_strings.getString(this.m_namespaceUri);
    }

    public String getPrefix() {
        return this.m_strings.getString(this.m_namespaces.findPrefix(this.m_namespaceUri));
    }

    private final void resetEventInfo() {
        this.m_event = -1;
        this.m_lineNumber = -1;
        this.m_name = -1;
        this.m_namespaceUri = -1;
        this.m_attributes = null;
        this.m_idAttribute = -1;
        this.m_classAttribute = -1;
        this.m_styleAttribute = -1;
    }

    @Override // com.ss.android.socialbase.appdownloader.util.package_info.XmlResourceParser
    public void close() throws IOException {
        if (this.m_operational) {
            this.m_operational = false;
            this.m_reader.close();
            this.m_reader = null;
            this.m_strings = null;
            this.m_resourceIDs = null;
            this.m_namespaces.reset();
            resetEventInfo();
        }
    }

    public String getClassAttribute() {
        int i = this.m_classAttribute;
        if (i == -1) {
            return null;
        }
        return this.m_strings.getString(this.m_attributes[getAttributeOffset(i) + 2]);
    }

    public String getIdAttribute() {
        int i = this.m_idAttribute;
        if (i == -1) {
            return null;
        }
        return this.m_strings.getString(this.m_attributes[getAttributeOffset(i) + 2]);
    }

    @Override // com.ss.android.socialbase.appdownloader.util.package_info.XmlPullParser
    public String getName() {
        int i = this.m_name;
        if (i != -1) {
            int i2 = this.m_event;
            if (i2 == 2 || i2 == 3) {
                return this.m_strings.getString(i);
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.socialbase.appdownloader.util.package_info.XmlPullParser
    public String getPositionDescription() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XML line #");
        sb.append(getLineNumber());
        return StringBuilderCache.release(sb);
    }

    public int getStyleAttribute() {
        int i = this.m_styleAttribute;
        if (i == -1) {
            return 0;
        }
        return this.m_attributes[getAttributeOffset(i) + 4];
    }

    @Override // com.ss.android.socialbase.appdownloader.util.package_info.XmlPullParser
    public String getText() {
        int i = this.m_name;
        if (i != -1 && this.m_event == 4) {
            return this.m_strings.getString(i);
        }
        return null;
    }

    @Override // com.ss.android.socialbase.appdownloader.util.package_info.XmlPullParser
    public int next() throws IOException, XmlPullParserException {
        if (this.m_reader != null) {
            try {
                doNext();
                return this.m_event;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.pac4.ax", "nex", "java/io/IOException", ProfileManager.VERSION);
                close();
                throw e;
            }
        }
        throw new XmlPullParserException("Parser is not opened.", this, null);
    }

    public int nextTag() throws IOException, XmlPullParserException {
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

    public String nextText() throws IOException, XmlPullParserException {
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

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c8, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("Invalid resource ids size (");
        r1.append(r6);
        r1.append(").");
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e0, code lost:
    
        throw new java.io.IOException(com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0168, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("Invalid chunk type (");
        r1.append(r6);
        r1.append(").");
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0180, code lost:
    
        throw new java.io.IOException(com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void doNext() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.appdownloader.util.package_info.AXmlResourceParser.doNext():void");
    }

    public String getNamespace(String str) {
        throw new RuntimeException("Method is not supported.");
    }

    public int getNamespaceCount(int i) {
        return this.m_namespaces.getAccumulatedCount(i);
    }

    public void setInput(Reader reader) throws XmlPullParserException {
        throw new XmlPullParserException("Method is not supported.");
    }

    @Override // com.ss.android.socialbase.appdownloader.util.package_info.AttributeSet
    public int getAttributeValueData(int i) {
        return this.m_attributes[getAttributeOffset(i) + 4];
    }

    @Override // com.ss.android.socialbase.appdownloader.util.package_info.AttributeSet
    public int getAttributeValueType(int i) {
        return this.m_attributes[getAttributeOffset(i) + 3];
    }

    public String getNamespacePrefix(int i) {
        return this.m_strings.getString(this.m_namespaces.getPrefix(i));
    }

    public String getNamespaceUri(int i) {
        return this.m_strings.getString(this.m_namespaces.getUri(i));
    }

    public void open(InputStream inputStream) throws IOException {
        close();
        if (inputStream != null) {
            this.m_reader = new IntReader(inputStream, false);
        }
    }

    @Override // com.ss.android.socialbase.appdownloader.util.package_info.XmlPullParser, com.ss.android.socialbase.appdownloader.util.package_info.AttributeSet
    public String getAttributeName(int i) {
        int i2 = this.m_attributes[getAttributeOffset(i) + 1];
        if (i2 == -1) {
            return "";
        }
        return this.m_strings.getString(i2);
    }

    public int getAttributeNameResource(int i) {
        int i2 = this.m_attributes[getAttributeOffset(i) + 1];
        int[] iArr = this.m_resourceIDs;
        if (iArr != null && i2 >= 0 && i2 < iArr.length) {
            return iArr[i2];
        }
        return 0;
    }

    public String getAttributeNamespace(int i) {
        int i2 = this.m_attributes[getAttributeOffset(i)];
        if (i2 == -1) {
            return "";
        }
        return this.m_strings.getString(i2);
    }

    public String getAttributePrefix(int i) {
        int iFindPrefix = this.m_namespaces.findPrefix(this.m_attributes[getAttributeOffset(i)]);
        if (iFindPrefix == -1) {
            return "";
        }
        return this.m_strings.getString(iFindPrefix);
    }

    @Override // com.ss.android.socialbase.appdownloader.util.package_info.XmlPullParser, com.ss.android.socialbase.appdownloader.util.package_info.AttributeSet
    public String getAttributeValue(int i) {
        int attributeOffset = getAttributeOffset(i);
        int[] iArr = this.m_attributes;
        if (iArr[attributeOffset + 3] == 3) {
            return this.m_strings.getString(iArr[attributeOffset + 2]);
        }
        return "";
    }

    public int getIdAttributeResourceValue(int i) {
        int i2 = this.m_idAttribute;
        if (i2 == -1) {
            return i;
        }
        int attributeOffset = getAttributeOffset(i2);
        int[] iArr = this.m_attributes;
        if (iArr[attributeOffset + 3] == 1) {
            return iArr[attributeOffset + 4];
        }
        return i;
    }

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

    private final int getAttributeOffset(int i) {
        if (this.m_event == 2) {
            int i2 = i * 5;
            if (i2 < this.m_attributes.length) {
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

    public void defineEntityReplacementText(String str, String str2) throws XmlPullParserException {
        throw new XmlPullParserException("Method is not supported.");
    }

    @Override // com.ss.android.socialbase.appdownloader.util.package_info.AttributeSet
    public int getAttributeUnsignedIntValue(int i, int i2) {
        return getAttributeIntValue(i, i2);
    }

    public void setFeature(String str, boolean z) throws XmlPullParserException {
        throw new XmlPullParserException("Method is not supported.");
    }

    public void setProperty(String str, Object obj) throws XmlPullParserException {
        throw new XmlPullParserException("Method is not supported.");
    }

    public String getAttributeValue(String str, String str2) {
        int iFindAttribute = findAttribute(str, str2);
        if (iFindAttribute == -1) {
            return null;
        }
        return getAttributeValue(iFindAttribute);
    }

    public void setInput(InputStream inputStream, String str) throws XmlPullParserException {
        throw new XmlPullParserException("Method is not supported.");
    }

    @Override // com.ss.android.socialbase.appdownloader.util.package_info.AttributeSet
    public boolean getAttributeBooleanValue(int i, boolean z) {
        if (getAttributeIntValue(i, z ? 1 : 0) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.socialbase.appdownloader.util.package_info.AttributeSet
    public float getAttributeFloatValue(int i, float f) {
        int attributeOffset = getAttributeOffset(i);
        int[] iArr = this.m_attributes;
        if (iArr[attributeOffset + 3] == 4) {
            return Float.intBitsToFloat(iArr[attributeOffset + 4]);
        }
        return f;
    }

    @Override // com.ss.android.socialbase.appdownloader.util.package_info.AttributeSet
    public int getAttributeIntValue(int i, int i2) {
        int attributeOffset = getAttributeOffset(i);
        int[] iArr = this.m_attributes;
        int i3 = iArr[attributeOffset + 3];
        if (i3 >= 16 && i3 <= 31) {
            return iArr[attributeOffset + 4];
        }
        return i2;
    }

    @Override // com.ss.android.socialbase.appdownloader.util.package_info.AttributeSet
    public int getAttributeResourceValue(int i, int i2) {
        int attributeOffset = getAttributeOffset(i);
        int[] iArr = this.m_attributes;
        if (iArr[attributeOffset + 3] == 1) {
            return iArr[attributeOffset + 4];
        }
        return i2;
    }

    private final int findAttribute(String str, String str2) {
        int iFind;
        int iFind2;
        StringBlock stringBlock = this.m_strings;
        if (stringBlock == null || str2 == null || (iFind = stringBlock.find(str2)) == -1) {
            return -1;
        }
        if (str != null) {
            iFind2 = this.m_strings.find(str);
        } else {
            iFind2 = -1;
        }
        int i = 0;
        while (true) {
            int[] iArr = this.m_attributes;
            if (i == iArr.length) {
                break;
            }
            int i2 = i + 1;
            if (iFind == iArr[i2] && (iFind2 == -1 || iFind2 == iArr[i])) {
                break;
            }
            i = i2;
        }
        return i / 5;
    }

    public boolean getAttributeBooleanValue(String str, String str2, boolean z) {
        int iFindAttribute = findAttribute(str, str2);
        if (iFindAttribute != -1) {
            return getAttributeBooleanValue(iFindAttribute, z);
        }
        return z;
    }

    public float getAttributeFloatValue(String str, String str2, float f) {
        int iFindAttribute = findAttribute(str, str2);
        if (iFindAttribute != -1) {
            return getAttributeFloatValue(iFindAttribute, f);
        }
        return f;
    }

    public int getAttributeIntValue(String str, String str2, int i) {
        int iFindAttribute = findAttribute(str, str2);
        if (iFindAttribute != -1) {
            return getAttributeIntValue(iFindAttribute, i);
        }
        return i;
    }

    public int getAttributeResourceValue(String str, String str2, int i) {
        int iFindAttribute = findAttribute(str, str2);
        if (iFindAttribute != -1) {
            return getAttributeResourceValue(iFindAttribute, i);
        }
        return i;
    }

    public int getAttributeUnsignedIntValue(String str, String str2, int i) {
        int iFindAttribute = findAttribute(str, str2);
        if (iFindAttribute != -1) {
            return getAttributeUnsignedIntValue(iFindAttribute, i);
        }
        return i;
    }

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
