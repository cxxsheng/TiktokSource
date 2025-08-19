package com.googlecode.mp4parser.boxes.microsoft;

import O.O;
import X.C21732519ui;
import X.InterfaceC21731319uW;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Date;
import java.util.Iterator;
import java.util.Vector;

/* loaded from: classes41.dex */
public class XtraBox extends AbstractBox {
    public static final String TYPE = "Xtra";
    public static final /* synthetic */ InterfaceC21731319uW ajc$tjp_0 = null;
    public static final /* synthetic */ InterfaceC21731319uW ajc$tjp_1 = null;
    public static final /* synthetic */ InterfaceC21731319uW ajc$tjp_10 = null;
    public static final /* synthetic */ InterfaceC21731319uW ajc$tjp_2 = null;
    public static final /* synthetic */ InterfaceC21731319uW ajc$tjp_3 = null;
    public static final /* synthetic */ InterfaceC21731319uW ajc$tjp_4 = null;
    public static final /* synthetic */ InterfaceC21731319uW ajc$tjp_5 = null;
    public static final /* synthetic */ InterfaceC21731319uW ajc$tjp_6 = null;
    public static final /* synthetic */ InterfaceC21731319uW ajc$tjp_7 = null;
    public static final /* synthetic */ InterfaceC21731319uW ajc$tjp_8 = null;
    public static final /* synthetic */ InterfaceC21731319uW ajc$tjp_9 = null;
    public ByteBuffer data;
    public boolean successfulParse;
    public Vector<XtraTag> tags;

    public static long millisToFiletime(long j) {
        return (j + 11644473600000L) * ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    }

    static {
        ajc$preClinit();
    }

    public static class XtraTag {
        public int inputSize;
        public String tagName;
        public Vector<XtraValue> values;

        public XtraTag() {
            this.values = new Vector<>();
        }

        public int getContentSize() {
            int length = this.tagName.length() + 12;
            for (int i = 0; i < this.values.size(); i++) {
                length += this.values.elementAt(i).getContentSize();
            }
            return length;
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(this.tagName);
            stringBuffer.append(" [");
            stringBuffer.append(this.inputSize);
            stringBuffer.append("/");
            stringBuffer.append(this.values.size());
            stringBuffer.append("]:\n");
            for (int i = 0; i < this.values.size(); i++) {
                stringBuffer.append("  ");
                stringBuffer.append(this.values.elementAt(i).toString());
                stringBuffer.append("\n");
            }
            return stringBuffer.toString();
        }

        public /* synthetic */ XtraTag(XtraTag xtraTag) {
            this();
        }

        public XtraTag(String str) {
            this();
            this.tagName = str;
        }

        public void getContent(ByteBuffer byteBuffer) {
            byteBuffer.putInt(getContentSize());
            byteBuffer.putInt(this.tagName.length());
            XtraBox.writeAsciiString(byteBuffer, this.tagName);
            byteBuffer.putInt(this.values.size());
            for (int i = 0; i < this.values.size(); i++) {
                this.values.elementAt(i).getContent(byteBuffer);
            }
        }

        public void parse(ByteBuffer byteBuffer) {
            this.inputSize = byteBuffer.getInt();
            this.tagName = XtraBox.readAsciiString(byteBuffer, byteBuffer.getInt());
            int i = byteBuffer.getInt();
            for (int i2 = 0; i2 < i; i2++) {
                XtraValue xtraValue = new XtraValue((XtraValue) null);
                xtraValue.parse(byteBuffer);
                this.values.addElement(xtraValue);
            }
            if (this.inputSize == getContentSize()) {
                return;
            }
            throw new RuntimeException("Improperly handled Xtra tag: Sizes don't match ( " + this.inputSize + "/" + getContentSize() + ") on " + this.tagName);
        }

        public /* synthetic */ XtraTag(String str, XtraTag xtraTag) {
            this(str);
        }
    }

    public static class XtraValue {
        public Date fileTimeValue;
        public long longValue;
        public byte[] nonParsedValue;
        public String stringValue;
        public int type;

        public Object getValueAsObject() {
            int i = this.type;
            if (i != 8) {
                if (i != 19) {
                    if (i != 21) {
                        return this.nonParsedValue;
                    }
                    return this.fileTimeValue;
                }
                return new Long(this.longValue);
            }
            return this.stringValue;
        }

        public int getContentSize() {
            int length;
            int i = this.type;
            if (i != 8) {
                if (i != 19 && i != 21) {
                    length = this.nonParsedValue.length;
                } else {
                    return 14;
                }
            } else {
                length = (this.stringValue.length() * 2) + 2;
            }
            return length + 6;
        }

        public String toString() {
            int i = this.type;
            if (i != 8) {
                if (i != 19) {
                    if (i != 21) {
                        return "[GUID](nonParsed)";
                    }
                    return O.C("[filetime]", this.fileTimeValue.toString());
                }
                return O.C("[long]", String.valueOf(this.longValue));
            }
            return O.C("[string]", this.stringValue);
        }

        public XtraValue() {
        }

        public /* synthetic */ XtraValue(XtraValue xtraValue) {
            this();
        }

        public XtraValue(Date date) {
            this.type = 21;
            this.fileTimeValue = date;
        }

        public XtraValue(String str) {
            this.type = 8;
            this.stringValue = str;
        }

        public void getContent(ByteBuffer byteBuffer) {
            try {
                byteBuffer.putInt(getContentSize());
                byteBuffer.putShort((short) this.type);
                byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
                int i = this.type;
                if (i != 8) {
                    if (i != 19) {
                        if (i != 21) {
                            byteBuffer.put(this.nonParsedValue);
                        } else {
                            byteBuffer.putLong(XtraBox.millisToFiletime(this.fileTimeValue.getTime()));
                        }
                    } else {
                        byteBuffer.putLong(this.longValue);
                    }
                } else {
                    XtraBox.writeUtf16String(byteBuffer, this.stringValue);
                }
            } finally {
                byteBuffer.order(ByteOrder.BIG_ENDIAN);
            }
        }

        public void parse(ByteBuffer byteBuffer) {
            int i = byteBuffer.getInt() - 6;
            this.type = byteBuffer.getShort();
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            int i2 = this.type;
            if (i2 != 8) {
                if (i2 != 19) {
                    if (i2 != 21) {
                        byte[] bArr = new byte[i];
                        this.nonParsedValue = bArr;
                        byteBuffer.get(bArr);
                    } else {
                        this.fileTimeValue = new Date(XtraBox.filetimeToMillis(byteBuffer.getLong()));
                    }
                } else {
                    this.longValue = byteBuffer.getLong();
                }
            } else {
                this.stringValue = XtraBox.readUtf16String(byteBuffer, i);
            }
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        public XtraValue(long j) {
            this.type = 19;
            this.longValue = j;
        }

        public /* synthetic */ XtraValue(Date date, XtraValue xtraValue) {
            this(date);
        }

        public /* synthetic */ XtraValue(String str, XtraValue xtraValue) {
            this(str);
        }

        public /* synthetic */ XtraValue(long j, XtraValue xtraValue) {
            this(j);
        }
    }

    public XtraBox() {
        super(TYPE);
        this.tags = new Vector<>();
    }

    private int detailSize() {
        int contentSize = 0;
        for (int i = 0; i < this.tags.size(); i++) {
            contentSize += this.tags.elementAt(i).getContentSize();
        }
        return contentSize;
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public long getContentSize() {
        int iLimit;
        if (this.successfulParse) {
            iLimit = detailSize();
        } else {
            iLimit = this.data.limit();
        }
        return iLimit;
    }

    public String[] getAllTagNames() {
        RequiresParseDetailAspect.aspectOf().before(C21732519ui.LIZIZ(ajc$tjp_1, this, this));
        String[] strArr = new String[this.tags.size()];
        for (int i = 0; i < this.tags.size(); i++) {
            strArr[i] = this.tags.elementAt(i).tagName;
        }
        return strArr;
    }

    public String toString() {
        RequiresParseDetailAspect.aspectOf().before(C21732519ui.LIZIZ(ajc$tjp_0, this, this));
        if (!isParsed()) {
            parseDetails();
        }
        StringBuffer stringBuffer = new StringBuffer("XtraBox[");
        Iterator<XtraTag> it = this.tags.iterator();
        while (it.hasNext()) {
            XtraTag next = it.next();
            Iterator<XtraValue> it2 = next.values.iterator();
            while (it2.hasNext()) {
                XtraValue next2 = it2.next();
                stringBuffer.append(next.tagName);
                stringBuffer.append("=");
                stringBuffer.append(next2.toString());
                stringBuffer.append(";");
            }
        }
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    public static /* synthetic */ void ajc$preClinit() {
        C21732519ui c21732519ui = new C21732519ui("XtraBox.java", XtraBox.class);
        ajc$tjp_0 = c21732519ui.LJFF(c21732519ui.LJ("toString", "com.googlecode.mp4parser.boxes.microsoft.XtraBox", "", "", "", "java.lang.String"), 88);
        ajc$tjp_1 = c21732519ui.LJFF(c21732519ui.LJ("getAllTagNames", "com.googlecode.mp4parser.boxes.microsoft.XtraBox", "", "", "", "[Ljava.lang.String;"), 151);
        ajc$tjp_10 = c21732519ui.LJFF(c21732519ui.LJ("setTagValue", "com.googlecode.mp4parser.boxes.microsoft.XtraBox", "java.lang.String:long", "name:value", "", "void"), 289);
        ajc$tjp_2 = c21732519ui.LJFF(c21732519ui.LJ("getFirstStringValue", "com.googlecode.mp4parser.boxes.microsoft.XtraBox", "java.lang.String", "name", "", "java.lang.String"), 166);
        ajc$tjp_3 = c21732519ui.LJFF(c21732519ui.LJ("getFirstDateValue", "com.googlecode.mp4parser.boxes.microsoft.XtraBox", "java.lang.String", "name", "", "java.util.Date"), 183);
        ajc$tjp_4 = c21732519ui.LJFF(c21732519ui.LJ("getFirstLongValue", "com.googlecode.mp4parser.boxes.microsoft.XtraBox", "java.lang.String", "name", "", "java.lang.Long"), CameraPositionSearchWaitTime.DEFAULT);
        ajc$tjp_5 = c21732519ui.LJFF(c21732519ui.LJ("getValues", "com.googlecode.mp4parser.boxes.microsoft.XtraBox", "java.lang.String", "name", "", "[Ljava.lang.Object;"), 216);
        ajc$tjp_6 = c21732519ui.LJFF(c21732519ui.LJ("removeTag", "com.googlecode.mp4parser.boxes.microsoft.XtraBox", "java.lang.String", "name", "", "void"), 236);
        ajc$tjp_7 = c21732519ui.LJFF(c21732519ui.LJ("setTagValues", "com.googlecode.mp4parser.boxes.microsoft.XtraBox", "java.lang.String:[Ljava.lang.String;", "name:values", "", "void"), 249);
        ajc$tjp_8 = c21732519ui.LJFF(c21732519ui.LJ("setTagValue", "com.googlecode.mp4parser.boxes.microsoft.XtraBox", "java.lang.String:java.lang.String", "name:value", "", "void"), 265);
        ajc$tjp_9 = c21732519ui.LJFF(c21732519ui.LJ("setTagValue", "com.googlecode.mp4parser.boxes.microsoft.XtraBox", "java.lang.String:java.util.Date", "name:date", "", "void"), 276);
    }

    public XtraBox(String str) {
        super(str);
        this.tags = new Vector<>();
    }

    public static long filetimeToMillis(long j) {
        return (j / ImSdkSlowDbOpCostLimitSettings.DEFAULT) - 11644473600000L;
    }

    private XtraTag getTagByName(String str) {
        Iterator<XtraTag> it = this.tags.iterator();
        while (it.hasNext()) {
            XtraTag next = it.next();
            if (next.tagName.equals(str)) {
                return next;
            }
        }
        return null;
    }

    public void removeTag(String str) {
        RequiresParseDetailAspect.aspectOf().before(C21732519ui.LIZJ(ajc$tjp_6, this, this, str));
        XtraTag tagByName = getTagByName(str);
        if (tagByName != null) {
            this.tags.remove(tagByName);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void getContent(ByteBuffer byteBuffer) {
        if (this.successfulParse) {
            for (int i = 0; i < this.tags.size(); i++) {
                this.tags.elementAt(i).getContent(byteBuffer);
            }
            return;
        }
        this.data.rewind();
        byteBuffer.put(this.data);
    }

    public Date getFirstDateValue(String str) {
        RequiresParseDetailAspect.aspectOf().before(C21732519ui.LIZJ(ajc$tjp_3, this, this, str));
        for (Object obj : getValues(str)) {
            if (obj instanceof Date) {
                return (Date) obj;
            }
        }
        return null;
    }

    public Long getFirstLongValue(String str) {
        RequiresParseDetailAspect.aspectOf().before(C21732519ui.LIZJ(ajc$tjp_4, this, this, str));
        for (Object obj : getValues(str)) {
            if (obj instanceof Long) {
                return (Long) obj;
            }
        }
        return null;
    }

    public String getFirstStringValue(String str) {
        RequiresParseDetailAspect.aspectOf().before(C21732519ui.LIZJ(ajc$tjp_2, this, this, str));
        for (Object obj : getValues(str)) {
            if (obj instanceof String) {
                return (String) obj;
            }
        }
        return null;
    }

    public Object[] getValues(String str) {
        RequiresParseDetailAspect.aspectOf().before(C21732519ui.LIZJ(ajc$tjp_5, this, this, str));
        XtraTag tagByName = getTagByName(str);
        if (tagByName != null) {
            Object[] objArr = new Object[tagByName.values.size()];
            for (int i = 0; i < tagByName.values.size(); i++) {
                objArr[i] = tagByName.values.elementAt(i).getValueAsObject();
            }
            return objArr;
        }
        return new Object[0];
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void _parseDetails(ByteBuffer byteBuffer) {
        int iDetailSize;
        int iRemaining = byteBuffer.remaining();
        this.data = byteBuffer.slice();
        this.successfulParse = false;
        try {
            try {
                this.tags.clear();
                while (byteBuffer.remaining() > 0) {
                    XtraTag xtraTag = new XtraTag((XtraTag) null);
                    xtraTag.parse(byteBuffer);
                    this.tags.addElement(xtraTag);
                }
                iDetailSize = detailSize();
            } catch (Exception e) {
                this.successfulParse = false;
                System.err.println("Malformed Xtra Tag detected: " + e.toString());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                byteBuffer.position(byteBuffer.position() + byteBuffer.remaining());
            }
            if (iRemaining == iDetailSize) {
                this.successfulParse = true;
                return;
            }
            throw new RuntimeException("Improperly handled Xtra tag: Calculated sizes don't match ( " + iRemaining + "/" + iDetailSize + ")");
        } finally {
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }
    }

    public static String readAsciiString(ByteBuffer byteBuffer, int i) {
        byte[] bArr = new byte[i];
        byteBuffer.get(bArr);
        try {
            return new String(bArr, "US-ASCII");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Shouldn't happen", e);
        }
    }

    public static String readUtf16String(ByteBuffer byteBuffer, int i) {
        int i2 = (i / 2) - 1;
        char[] cArr = new char[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            cArr[i3] = byteBuffer.getChar();
        }
        byteBuffer.getChar();
        return new String(cArr);
    }

    public static void writeAsciiString(ByteBuffer byteBuffer, String str) {
        try {
            byteBuffer.put(str.getBytes("US-ASCII"));
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Shouldn't happen", e);
        }
    }

    public static void writeUtf16String(ByteBuffer byteBuffer, String str) {
        for (char c : str.toCharArray()) {
            byteBuffer.putChar(c);
        }
        byteBuffer.putChar((char) 0);
    }

    public void setTagValue(String str, String str2) {
        RequiresParseDetailAspect.aspectOf().before(C21732519ui.LIZLLL(ajc$tjp_8, this, this, str, str2));
        setTagValues(str, new String[]{str2});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTagValue(String str, Date date) {
        RequiresParseDetailAspect.aspectOf().before(C21732519ui.LIZLLL(ajc$tjp_9, this, this, str, date));
        removeTag(str);
        XtraTag xtraTag = new XtraTag(str, null);
        xtraTag.values.addElement(new XtraValue(date, (XtraValue) (0 == true ? 1 : 0)));
        this.tags.addElement(xtraTag);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTagValues(String str, String[] strArr) {
        RequiresParseDetailAspect.aspectOf().before(C21732519ui.LIZLLL(ajc$tjp_7, this, this, str, strArr));
        removeTag(str);
        Object[] objArr = 0;
        XtraTag xtraTag = new XtraTag(str, null);
        for (String str2 : strArr) {
            xtraTag.values.addElement(new XtraValue(str2, (XtraValue) (objArr == true ? 1 : 0)));
        }
        this.tags.addElement(xtraTag);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTagValue(String str, long j) {
        RequiresParseDetailAspect.aspectOf().before(C21732519ui.LIZLLL(ajc$tjp_10, this, this, str, new Long(j)));
        removeTag(str);
        XtraTag xtraTag = new XtraTag(str, null);
        xtraTag.values.addElement(new XtraValue(j, (XtraValue) (0 == true ? 1 : 0)));
        this.tags.addElement(xtraTag);
    }
}
