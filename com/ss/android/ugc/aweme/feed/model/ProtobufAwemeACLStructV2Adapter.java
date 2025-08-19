package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufAwemeACLStructV2Adapter extends ProtoAdapter<AwemeACLShare> {

    public static final class ProtoBuilder {
        public ACLCommonShare download_general;
        public ACLCommonShare download_mask_panel;
        public ACLCommonShare download_share_panel;
    }

    public ProtobufAwemeACLStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, AwemeACLShare.class);
    }

    public ACLCommonShare download_general(AwemeACLShare awemeACLShare) {
        return awemeACLShare.downloadGeneral;
    }

    public ACLCommonShare download_mask_panel(AwemeACLShare awemeACLShare) {
        return awemeACLShare.downloadMaskPanel;
    }

    public ACLCommonShare download_share_panel(AwemeACLShare awemeACLShare) {
        return awemeACLShare.downloadSharePanel;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(AwemeACLShare awemeACLShare) {
        ProtoAdapter<ACLCommonShare> protoAdapter = ACLCommonShare.ADAPTER;
        return protoAdapter.encodedSizeWithTag(1, download_general(awemeACLShare)) + protoAdapter.encodedSizeWithTag(2, download_mask_panel(awemeACLShare)) + protoAdapter.encodedSizeWithTag(3, download_share_panel(awemeACLShare));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public AwemeACLShare decode(ProtoReader protoReader) {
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
                        protoReader.skip();
                    } else {
                        protoBuilder.download_share_panel = ACLCommonShare.ADAPTER.decode(protoReader);
                    }
                } else {
                    protoBuilder.download_mask_panel = ACLCommonShare.ADAPTER.decode(protoReader);
                }
            } else {
                protoBuilder.download_general = ACLCommonShare.ADAPTER.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        AwemeACLShare awemeACLShare = new AwemeACLShare();
        ACLCommonShare aCLCommonShare = protoBuilder.download_general;
        if (aCLCommonShare != null) {
            awemeACLShare.downloadGeneral = aCLCommonShare;
        }
        ACLCommonShare aCLCommonShare2 = protoBuilder.download_mask_panel;
        if (aCLCommonShare2 != null) {
            awemeACLShare.downloadMaskPanel = aCLCommonShare2;
        }
        ACLCommonShare aCLCommonShare3 = protoBuilder.download_share_panel;
        if (aCLCommonShare3 != null) {
            awemeACLShare.downloadSharePanel = aCLCommonShare3;
        }
        return awemeACLShare;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, AwemeACLShare awemeACLShare) {
        ProtoAdapter<ACLCommonShare> protoAdapter = ACLCommonShare.ADAPTER;
        protoAdapter.encodeWithTag(protoWriter, 1, download_general(awemeACLShare));
        protoAdapter.encodeWithTag(protoWriter, 2, download_mask_panel(awemeACLShare));
        protoAdapter.encodeWithTag(protoWriter, 3, download_share_panel(awemeACLShare));
    }
}
