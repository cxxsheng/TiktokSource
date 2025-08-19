package com.ss.android.ugc.aweme.search.caption;

import X.C1918460zuj;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufCaptionInfoStructV2Adapter extends ProtoAdapter<CaptionInfo> {
    public ProtobufCaptionInfoStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, CaptionInfo.class);
    }

    public String extra(CaptionInfo captionInfo) {
        return captionInfo.extra;
    }

    public String keyword(CaptionInfo captionInfo) {
        return captionInfo.keyword;
    }

    public String link(CaptionInfo captionInfo) {
        return captionInfo.link;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(CaptionInfo captionInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, keyword(captionInfo)) + protoAdapter.encodedSizeWithTag(2, link(captionInfo)) + protoAdapter.encodedSizeWithTag(3, extra(captionInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public CaptionInfo decode(ProtoReader protoReader) {
        C1918460zuj c1918460zuj = new C1918460zuj();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                break;
            }
            if (iNextTag != 1) {
                if (iNextTag != 2) {
                    if (iNextTag != 3) {
                        protoReader.skip();
                    } else {
                        c1918460zuj.LIZJ = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    c1918460zuj.LIZIZ = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                c1918460zuj.LIZ = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        CaptionInfo captionInfo = new CaptionInfo();
        String str = c1918460zuj.LIZ;
        if (str != null) {
            captionInfo.keyword = str;
        }
        String str2 = c1918460zuj.LIZIZ;
        if (str2 != null) {
            captionInfo.link = str2;
        }
        String str3 = c1918460zuj.LIZJ;
        if (str3 != null) {
            captionInfo.extra = str3;
        }
        return captionInfo;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, CaptionInfo captionInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, keyword(captionInfo));
        protoAdapter.encodeWithTag(protoWriter, 2, link(captionInfo));
        protoAdapter.encodeWithTag(protoWriter, 3, extra(captionInfo));
    }
}
