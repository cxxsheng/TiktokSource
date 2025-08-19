package com.ss.android.ugc.aweme.commerce;

import X.C1I71;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes49.dex */
public final class ProtobufAwemeCommerceStructV2Adapter extends ProtoAdapter<AwemeCommerceStruct> {
    public ProtobufAwemeCommerceStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, AwemeCommerceStruct.class);
    }

    public Integer ad_style(AwemeCommerceStruct awemeCommerceStruct) {
        return awemeCommerceStruct.adStyle;
    }

    public Boolean prevent_share(AwemeCommerceStruct awemeCommerceStruct) {
        return awemeCommerceStruct.preventShare;
    }

    public Integer ad_auth_status(AwemeCommerceStruct awemeCommerceStruct) {
        return Integer.valueOf(awemeCommerceStruct.ad_auth_status);
    }

    public Integer ad_auth_target_type(AwemeCommerceStruct awemeCommerceStruct) {
        return Integer.valueOf(awemeCommerceStruct.adAuthTargetType);
    }

    public Integer ad_source(AwemeCommerceStruct awemeCommerceStruct) {
        return Integer.valueOf(awemeCommerceStruct.ad_source);
    }

    public Boolean avoid_global_pendant(AwemeCommerceStruct awemeCommerceStruct) {
        return Boolean.valueOf(awemeCommerceStruct.avoid_global_pendant);
    }

    public Boolean with_comment_filter_words(AwemeCommerceStruct awemeCommerceStruct) {
        return Boolean.valueOf(awemeCommerceStruct.with_comment_filter_words);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(AwemeCommerceStruct awemeCommerceStruct) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, ad_auth_status(awemeCommerceStruct)) + protoAdapter.encodedSizeWithTag(2, ad_source(awemeCommerceStruct));
        ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
        return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, avoid_global_pendant(awemeCommerceStruct)) + protoAdapter2.encodedSizeWithTag(4, with_comment_filter_words(awemeCommerceStruct)) + protoAdapter.encodedSizeWithTag(5, ad_style(awemeCommerceStruct)) + protoAdapter2.encodedSizeWithTag(6, prevent_share(awemeCommerceStruct)) + protoAdapter.encodedSizeWithTag(7, ad_auth_target_type(awemeCommerceStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public AwemeCommerceStruct decode(ProtoReader protoReader) {
        C1I71 c1i71 = new C1I71();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        c1i71.LIZ = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 2:
                        c1i71.LIZIZ = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 3:
                        c1i71.LIZJ = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 4:
                        c1i71.LIZLLL = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 5:
                        c1i71.LJ = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 6:
                        c1i71.LJFF = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 7:
                        c1i71.LJI = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                AwemeCommerceStruct awemeCommerceStruct = new AwemeCommerceStruct();
                Integer num = c1i71.LIZ;
                if (num != null) {
                    awemeCommerceStruct.ad_auth_status = num.intValue();
                }
                Integer num2 = c1i71.LIZIZ;
                if (num2 != null) {
                    awemeCommerceStruct.ad_source = num2.intValue();
                }
                Boolean bool = c1i71.LIZJ;
                if (bool != null) {
                    awemeCommerceStruct.avoid_global_pendant = bool.booleanValue();
                }
                Boolean bool2 = c1i71.LIZLLL;
                if (bool2 != null) {
                    awemeCommerceStruct.with_comment_filter_words = bool2.booleanValue();
                }
                Integer num3 = c1i71.LJ;
                if (num3 != null) {
                    awemeCommerceStruct.adStyle = num3;
                }
                Boolean bool3 = c1i71.LJFF;
                if (bool3 != null) {
                    awemeCommerceStruct.preventShare = bool3;
                }
                Integer num4 = c1i71.LJI;
                if (num4 != null) {
                    awemeCommerceStruct.adAuthTargetType = num4.intValue();
                }
                return awemeCommerceStruct;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, AwemeCommerceStruct awemeCommerceStruct) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, ad_auth_status(awemeCommerceStruct));
        protoAdapter.encodeWithTag(protoWriter, 2, ad_source(awemeCommerceStruct));
        ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
        protoAdapter2.encodeWithTag(protoWriter, 3, avoid_global_pendant(awemeCommerceStruct));
        protoAdapter2.encodeWithTag(protoWriter, 4, with_comment_filter_words(awemeCommerceStruct));
        protoAdapter.encodeWithTag(protoWriter, 5, ad_style(awemeCommerceStruct));
        protoAdapter2.encodeWithTag(protoWriter, 6, prevent_share(awemeCommerceStruct));
        protoAdapter.encodeWithTag(protoWriter, 7, ad_auth_target_type(awemeCommerceStruct));
    }
}
