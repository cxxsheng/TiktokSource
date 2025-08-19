package com.ss.android.ugc.aweme.profile.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufPlatformSyncStatusStructV2Adapter extends ProtoAdapter<PlatformInfo> {

    public static final class ProtoBuilder {
        public Boolean full_synced;
        public String nickname;
        public String platform_name;
    }

    public ProtobufPlatformSyncStatusStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, PlatformInfo.class);
    }

    public String nickname(PlatformInfo platformInfo) {
        return platformInfo.nickName;
    }

    public String platform_name(PlatformInfo platformInfo) {
        return platformInfo.patformName;
    }

    public Boolean full_synced(PlatformInfo platformInfo) {
        return Boolean.valueOf(platformInfo.fullSynced);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(PlatformInfo platformInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, platform_name(platformInfo)) + protoAdapter.encodedSizeWithTag(2, nickname(platformInfo)) + ProtoAdapter.BOOL.encodedSizeWithTag(3, full_synced(platformInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public PlatformInfo decode(ProtoReader protoReader) {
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
                        protoBuilder.full_synced = ProtoAdapter.BOOL.decode(protoReader);
                    }
                } else {
                    protoBuilder.nickname = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                protoBuilder.platform_name = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        PlatformInfo platformInfo = new PlatformInfo();
        String str = protoBuilder.platform_name;
        if (str != null) {
            platformInfo.patformName = str;
        }
        String str2 = protoBuilder.nickname;
        if (str2 != null) {
            platformInfo.nickName = str2;
        }
        Boolean bool = protoBuilder.full_synced;
        if (bool != null) {
            platformInfo.fullSynced = bool.booleanValue();
        }
        return platformInfo;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, PlatformInfo platformInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, platform_name(platformInfo));
        protoAdapter.encodeWithTag(protoWriter, 2, nickname(platformInfo));
        ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, full_synced(platformInfo));
    }
}
