package com.ss.android.ugc.aweme.feed.model.cloudgame;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes22.dex */
public final class ProtobufCloudGameStructV2Adapter extends ProtoAdapter<CloudGameStruct> {

    public static final class ProtoBuilder {
        public String cloud_game_id;
        public String download_url;
        public CloudGameEntranceStruct entrance_info;
        public String extra;
    }

    public ProtobufCloudGameStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, CloudGameStruct.class);
    }

    public String cloud_game_id(CloudGameStruct cloudGameStruct) {
        return cloudGameStruct.cloudGameId;
    }

    public String download_url(CloudGameStruct cloudGameStruct) {
        return cloudGameStruct.downLoadUrl;
    }

    public CloudGameEntranceStruct entrance_info(CloudGameStruct cloudGameStruct) {
        return cloudGameStruct.entranceStruct;
    }

    public String extra(CloudGameStruct cloudGameStruct) {
        return cloudGameStruct.extra;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(CloudGameStruct cloudGameStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, cloud_game_id(cloudGameStruct)) + CloudGameEntranceStruct.ADAPTER.encodedSizeWithTag(2, entrance_info(cloudGameStruct)) + protoAdapter.encodedSizeWithTag(3, download_url(cloudGameStruct)) + protoAdapter.encodedSizeWithTag(4, extra(cloudGameStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public CloudGameStruct decode(ProtoReader protoReader) {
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
                            protoBuilder.extra = ProtoAdapter.STRING.decode(protoReader);
                        }
                    } else {
                        protoBuilder.download_url = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    protoBuilder.entrance_info = CloudGameEntranceStruct.ADAPTER.decode(protoReader);
                }
            } else {
                protoBuilder.cloud_game_id = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        CloudGameStruct cloudGameStruct = new CloudGameStruct();
        String str = protoBuilder.cloud_game_id;
        if (str != null) {
            cloudGameStruct.cloudGameId = str;
        }
        CloudGameEntranceStruct cloudGameEntranceStruct = protoBuilder.entrance_info;
        if (cloudGameEntranceStruct != null) {
            cloudGameStruct.entranceStruct = cloudGameEntranceStruct;
        }
        String str2 = protoBuilder.download_url;
        if (str2 != null) {
            cloudGameStruct.downLoadUrl = str2;
        }
        String str3 = protoBuilder.extra;
        if (str3 != null) {
            cloudGameStruct.extra = str3;
        }
        return cloudGameStruct;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, CloudGameStruct cloudGameStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, cloud_game_id(cloudGameStruct));
        CloudGameEntranceStruct.ADAPTER.encodeWithTag(protoWriter, 2, entrance_info(cloudGameStruct));
        protoAdapter.encodeWithTag(protoWriter, 3, download_url(cloudGameStruct));
        protoAdapter.encodeWithTag(protoWriter, 4, extra(cloudGameStruct));
    }
}
