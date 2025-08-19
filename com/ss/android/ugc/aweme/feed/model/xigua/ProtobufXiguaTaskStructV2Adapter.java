package com.ss.android.ugc.aweme.feed.model.xigua;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes49.dex */
public final class ProtobufXiguaTaskStructV2Adapter extends ProtoAdapter<XiGuaTaskStruct> {

    public static final class ProtoBuilder {
        public String desc;
        public String entrance_url;
        public String icon_url;
        public Boolean is_xigua_task;
        public String jump_url;
        public Integer switch_type;
        public String title;
    }

    public ProtobufXiguaTaskStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, XiGuaTaskStruct.class);
    }

    public String desc(XiGuaTaskStruct xiGuaTaskStruct) {
        return xiGuaTaskStruct.desc;
    }

    public String entrance_url(XiGuaTaskStruct xiGuaTaskStruct) {
        return xiGuaTaskStruct.entranceUrl;
    }

    public String icon_url(XiGuaTaskStruct xiGuaTaskStruct) {
        return xiGuaTaskStruct.iconUrl;
    }

    public String jump_url(XiGuaTaskStruct xiGuaTaskStruct) {
        return xiGuaTaskStruct.jumpUrl;
    }

    public String title(XiGuaTaskStruct xiGuaTaskStruct) {
        return xiGuaTaskStruct.title;
    }

    public Boolean is_xigua_task(XiGuaTaskStruct xiGuaTaskStruct) {
        return Boolean.valueOf(xiGuaTaskStruct.isXiGuaTask);
    }

    public Integer switch_type(XiGuaTaskStruct xiGuaTaskStruct) {
        return Integer.valueOf(xiGuaTaskStruct.switchType);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(XiGuaTaskStruct xiGuaTaskStruct) {
        int iEncodedSizeWithTag = ProtoAdapter.BOOL.encodedSizeWithTag(1, is_xigua_task(xiGuaTaskStruct));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, jump_url(xiGuaTaskStruct)) + protoAdapter.encodedSizeWithTag(3, title(xiGuaTaskStruct)) + protoAdapter.encodedSizeWithTag(4, desc(xiGuaTaskStruct)) + protoAdapter.encodedSizeWithTag(5, icon_url(xiGuaTaskStruct)) + ProtoAdapter.INT32.encodedSizeWithTag(6, switch_type(xiGuaTaskStruct)) + protoAdapter.encodedSizeWithTag(7, entrance_url(xiGuaTaskStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public XiGuaTaskStruct decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.is_xigua_task = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.jump_url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.title = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.desc = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.icon_url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.switch_type = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.entrance_url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                XiGuaTaskStruct xiGuaTaskStruct = new XiGuaTaskStruct();
                Boolean bool = protoBuilder.is_xigua_task;
                if (bool != null) {
                    xiGuaTaskStruct.isXiGuaTask = bool.booleanValue();
                }
                String str = protoBuilder.jump_url;
                if (str != null) {
                    xiGuaTaskStruct.jumpUrl = str;
                }
                String str2 = protoBuilder.title;
                if (str2 != null) {
                    xiGuaTaskStruct.title = str2;
                }
                String str3 = protoBuilder.desc;
                if (str3 != null) {
                    xiGuaTaskStruct.desc = str3;
                }
                String str4 = protoBuilder.icon_url;
                if (str4 != null) {
                    xiGuaTaskStruct.iconUrl = str4;
                }
                Integer num = protoBuilder.switch_type;
                if (num != null) {
                    xiGuaTaskStruct.switchType = num.intValue();
                }
                String str5 = protoBuilder.entrance_url;
                if (str5 != null) {
                    xiGuaTaskStruct.entranceUrl = str5;
                }
                return xiGuaTaskStruct;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, XiGuaTaskStruct xiGuaTaskStruct) {
        ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, is_xigua_task(xiGuaTaskStruct));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 2, jump_url(xiGuaTaskStruct));
        protoAdapter.encodeWithTag(protoWriter, 3, title(xiGuaTaskStruct));
        protoAdapter.encodeWithTag(protoWriter, 4, desc(xiGuaTaskStruct));
        protoAdapter.encodeWithTag(protoWriter, 5, icon_url(xiGuaTaskStruct));
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, switch_type(xiGuaTaskStruct));
        protoAdapter.encodeWithTag(protoWriter, 7, entrance_url(xiGuaTaskStruct));
    }
}
