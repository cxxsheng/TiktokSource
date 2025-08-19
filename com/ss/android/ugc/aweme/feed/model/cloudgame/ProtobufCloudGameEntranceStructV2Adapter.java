package com.ss.android.ugc.aweme.feed.model.cloudgame;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes22.dex */
public final class ProtobufCloudGameEntranceStructV2Adapter extends ProtoAdapter<CloudGameEntranceStruct> {

    public static final class ProtoBuilder {
        public String button_color;
        public String button_title;
        public Integer show_sticker_time;
        public String sticker_info_url;
        public String sticker_title;
    }

    public ProtobufCloudGameEntranceStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, CloudGameEntranceStruct.class);
    }

    public String button_color(CloudGameEntranceStruct cloudGameEntranceStruct) {
        return cloudGameEntranceStruct.buttonColor;
    }

    public String button_title(CloudGameEntranceStruct cloudGameEntranceStruct) {
        return cloudGameEntranceStruct.buttonTitle;
    }

    public Integer show_sticker_time(CloudGameEntranceStruct cloudGameEntranceStruct) {
        return cloudGameEntranceStruct.stickerTime;
    }

    public String sticker_info_url(CloudGameEntranceStruct cloudGameEntranceStruct) {
        return cloudGameEntranceStruct.stickerInfoUrl;
    }

    public String sticker_title(CloudGameEntranceStruct cloudGameEntranceStruct) {
        return cloudGameEntranceStruct.stickerTitle;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(CloudGameEntranceStruct cloudGameEntranceStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, button_color(cloudGameEntranceStruct)) + protoAdapter.encodedSizeWithTag(2, button_title(cloudGameEntranceStruct)) + protoAdapter.encodedSizeWithTag(3, sticker_info_url(cloudGameEntranceStruct)) + protoAdapter.encodedSizeWithTag(4, sticker_title(cloudGameEntranceStruct)) + ProtoAdapter.INT32.encodedSizeWithTag(5, show_sticker_time(cloudGameEntranceStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public CloudGameEntranceStruct decode(ProtoReader protoReader) {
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
                            if (iNextTag != 5) {
                                protoReader.skip();
                            } else {
                                protoBuilder.show_sticker_time = ProtoAdapter.INT32.decode(protoReader);
                            }
                        } else {
                            protoBuilder.sticker_title = ProtoAdapter.STRING.decode(protoReader);
                        }
                    } else {
                        protoBuilder.sticker_info_url = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    protoBuilder.button_title = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                protoBuilder.button_color = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        CloudGameEntranceStruct cloudGameEntranceStruct = new CloudGameEntranceStruct();
        String str = protoBuilder.button_color;
        if (str != null) {
            cloudGameEntranceStruct.buttonColor = str;
        }
        String str2 = protoBuilder.button_title;
        if (str2 != null) {
            cloudGameEntranceStruct.buttonTitle = str2;
        }
        String str3 = protoBuilder.sticker_info_url;
        if (str3 != null) {
            cloudGameEntranceStruct.stickerInfoUrl = str3;
        }
        String str4 = protoBuilder.sticker_title;
        if (str4 != null) {
            cloudGameEntranceStruct.stickerTitle = str4;
        }
        Integer num = protoBuilder.show_sticker_time;
        if (num != null) {
            cloudGameEntranceStruct.stickerTime = num;
        }
        return cloudGameEntranceStruct;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, CloudGameEntranceStruct cloudGameEntranceStruct) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, button_color(cloudGameEntranceStruct));
        protoAdapter.encodeWithTag(protoWriter, 2, button_title(cloudGameEntranceStruct));
        protoAdapter.encodeWithTag(protoWriter, 3, sticker_info_url(cloudGameEntranceStruct));
        protoAdapter.encodeWithTag(protoWriter, 4, sticker_title(cloudGameEntranceStruct));
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, show_sticker_time(cloudGameEntranceStruct));
    }
}
