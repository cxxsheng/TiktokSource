package com.ss.android.ugc.aweme.profile.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufPermissionStructV2Adapter extends ProtoAdapter<GeneralPermission> {

    public static final class ProtoBuilder {
        public Integer follow_toast;
        public Integer original_list;
        public Integer share_toast;
        public Integer shop_toast;
    }

    public ProtobufPermissionStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, GeneralPermission.class);
    }

    public Integer follow_toast(GeneralPermission generalPermission) {
        return Integer.valueOf(generalPermission.mFollowToast);
    }

    public Integer original_list(GeneralPermission generalPermission) {
        return Integer.valueOf(generalPermission.mOriginalList);
    }

    public Integer share_toast(GeneralPermission generalPermission) {
        return Integer.valueOf(generalPermission.mShareToast);
    }

    public Integer shop_toast(GeneralPermission generalPermission) {
        return Integer.valueOf(generalPermission.mShopToast);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(GeneralPermission generalPermission) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        return protoAdapter.encodedSizeWithTag(1, follow_toast(generalPermission)) + protoAdapter.encodedSizeWithTag(2, original_list(generalPermission)) + protoAdapter.encodedSizeWithTag(3, shop_toast(generalPermission)) + protoAdapter.encodedSizeWithTag(4, share_toast(generalPermission));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public GeneralPermission decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                break;
            }
            if (iNextTag != 1) {
                if (iNextTag != 2) {
                    if (iNextTag != 3) {
                        if (iNextTag != 4) {
                            protoReader.skip();
                        } else {
                            protoBuilder.share_toast = ProtoAdapter.INT32.decode(protoReader);
                        }
                    } else {
                        protoBuilder.shop_toast = ProtoAdapter.INT32.decode(protoReader);
                    }
                } else {
                    protoBuilder.original_list = ProtoAdapter.INT32.decode(protoReader);
                }
            } else {
                protoBuilder.follow_toast = ProtoAdapter.INT32.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        GeneralPermission generalPermission = new GeneralPermission();
        Integer num = protoBuilder.follow_toast;
        if (num != null) {
            generalPermission.mFollowToast = num.intValue();
        }
        Integer num2 = protoBuilder.original_list;
        if (num2 != null) {
            generalPermission.mOriginalList = num2.intValue();
        }
        Integer num3 = protoBuilder.shop_toast;
        if (num3 != null) {
            generalPermission.mShopToast = num3.intValue();
        }
        Integer num4 = protoBuilder.share_toast;
        if (num4 != null) {
            generalPermission.mShareToast = num4.intValue();
        }
        return generalPermission;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, GeneralPermission generalPermission) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, follow_toast(generalPermission));
        protoAdapter.encodeWithTag(protoWriter, 2, original_list(generalPermission));
        protoAdapter.encodeWithTag(protoWriter, 3, shop_toast(generalPermission));
        protoAdapter.encodeWithTag(protoWriter, 4, share_toast(generalPermission));
    }
}
