package com.coremedia.iso.boxes;

import X.C21732519ui;
import X.InterfaceC21731319uW;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;

/* loaded from: classes41.dex */
public class KeywordsBox extends AbstractFullBox {
    public static final String TYPE = "kywd";
    public static final /* synthetic */ InterfaceC21731319uW ajc$tjp_0 = null;
    public static final /* synthetic */ InterfaceC21731319uW ajc$tjp_1 = null;
    public static final /* synthetic */ InterfaceC21731319uW ajc$tjp_2 = null;
    public static final /* synthetic */ InterfaceC21731319uW ajc$tjp_3 = null;
    public static final /* synthetic */ InterfaceC21731319uW ajc$tjp_4 = null;
    public String[] keywords;
    public String language;

    static {
        ajc$preClinit();
    }

    public KeywordsBox() {
        super(TYPE);
    }

    public String[] getKeywords() {
        RequiresParseDetailAspect.aspectOf().before(C21732519ui.LIZIZ(ajc$tjp_1, this, this));
        return this.keywords;
    }

    public String getLanguage() {
        RequiresParseDetailAspect.aspectOf().before(C21732519ui.LIZIZ(ajc$tjp_0, this, this));
        return this.language;
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public long getContentSize() {
        long jUtf8StringLengthInBytes = 7;
        for (int i = 0; i < this.keywords.length; i++) {
            jUtf8StringLengthInBytes += Utf8.utf8StringLengthInBytes(r6[i]) + 1 + 1;
        }
        return jUtf8StringLengthInBytes;
    }

    public String toString() {
        RequiresParseDetailAspect.aspectOf().before(C21732519ui.LIZIZ(ajc$tjp_4, this, this));
        StringBuffer stringBuffer = new StringBuffer("KeywordsBox[language=");
        stringBuffer.append(getLanguage());
        for (int i = 0; i < this.keywords.length; i++) {
            stringBuffer.append(";keyword");
            stringBuffer.append(i);
            stringBuffer.append("=");
            stringBuffer.append(this.keywords[i]);
        }
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    public static /* synthetic */ void ajc$preClinit() {
        C21732519ui c21732519ui = new C21732519ui("KeywordsBox.java", KeywordsBox.class);
        ajc$tjp_0 = c21732519ui.LJFF(c21732519ui.LJ("getLanguage", "com.coremedia.iso.boxes.KeywordsBox", "", "", "", "java.lang.String"), 40);
        ajc$tjp_1 = c21732519ui.LJFF(c21732519ui.LJ("getKeywords", "com.coremedia.iso.boxes.KeywordsBox", "", "", "", "[Ljava.lang.String;"), 44);
        ajc$tjp_2 = c21732519ui.LJFF(c21732519ui.LJ("setLanguage", "com.coremedia.iso.boxes.KeywordsBox", "java.lang.String", "language", "", "void"), 48);
        ajc$tjp_3 = c21732519ui.LJFF(c21732519ui.LJ("setKeywords", "com.coremedia.iso.boxes.KeywordsBox", "[Ljava.lang.String;", "keywords", "", "void"), 52);
        ajc$tjp_4 = c21732519ui.LJFF(c21732519ui.LJ("toString", "com.coremedia.iso.boxes.KeywordsBox", "", "", "", "java.lang.String"), 87);
    }

    public void setKeywords(String[] strArr) {
        RequiresParseDetailAspect.aspectOf().before(C21732519ui.LIZJ(ajc$tjp_3, this, this, strArr));
        this.keywords = strArr;
    }

    public void setLanguage(String str) {
        RequiresParseDetailAspect.aspectOf().before(C21732519ui.LIZJ(ajc$tjp_2, this, this, str));
        this.language = str;
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.language = IsoTypeReader.readIso639(byteBuffer);
        int uInt8 = IsoTypeReader.readUInt8(byteBuffer);
        this.keywords = new String[uInt8];
        for (int i = 0; i < uInt8; i++) {
            IsoTypeReader.readUInt8(byteBuffer);
            this.keywords[i] = IsoTypeReader.readString(byteBuffer);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        IsoTypeWriter.writeIso639(byteBuffer, this.language);
        IsoTypeWriter.writeUInt8(byteBuffer, this.keywords.length);
        for (String str : this.keywords) {
            IsoTypeWriter.writeUInt8(byteBuffer, Utf8.utf8StringLengthInBytes(str) + 1);
            byteBuffer.put(Utf8.convert(str));
        }
    }
}
