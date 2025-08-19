package com.ss.android.ugc.aweme.search.caption;

import X.C1918510zuo;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes33.dex */
public final class ProtobufCaptionAnchorStructV2Adapter extends ProtoAdapter<CaptionAnchor> {
    public ProtobufCaptionAnchorStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, CaptionAnchor.class);
    }

    public UrlModel icon(CaptionAnchor captionAnchor) {
        return captionAnchor.icon;
    }

    public String keyword(CaptionAnchor captionAnchor) {
        return captionAnchor.keyword;
    }

    public String link(CaptionAnchor captionAnchor) {
        return captionAnchor.link;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(CaptionAnchor captionAnchor) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, keyword(captionAnchor)) + protoAdapter.encodedSizeWithTag(2, link(captionAnchor)) + UrlModel.ADAPTER.encodedSizeWithTag(3, icon(captionAnchor));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public CaptionAnchor decode(ProtoReader protoReader) {
        C1918510zuo c1918510zuo = new C1918510zuo();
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
                        c1918510zuo.LIZJ = UrlModel.ADAPTER.decode(protoReader);
                    }
                } else {
                    c1918510zuo.LIZIZ = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                c1918510zuo.LIZ = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        CaptionAnchor captionAnchor = new CaptionAnchor();
        String str = c1918510zuo.LIZ;
        if (str != null) {
            captionAnchor.keyword = str;
        }
        String str2 = c1918510zuo.LIZIZ;
        if (str2 != null) {
            captionAnchor.link = str2;
        }
        UrlModel urlModel = c1918510zuo.LIZJ;
        if (urlModel != null) {
            captionAnchor.icon = urlModel;
        }
        return captionAnchor;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, CaptionAnchor captionAnchor) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, keyword(captionAnchor));
        protoAdapter.encodeWithTag(protoWriter, 2, link(captionAnchor));
        UrlModel.ADAPTER.encodeWithTag(protoWriter, 3, icon(captionAnchor));
    }
}
