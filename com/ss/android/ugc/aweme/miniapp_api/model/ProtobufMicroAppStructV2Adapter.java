package com.ss.android.ugc.aweme.miniapp_api.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.model.MiniAppCard;

/* loaded from: classes40.dex */
public final class ProtobufMicroAppStructV2Adapter extends ProtoAdapter<MicroAppInfo> {
    public ProtobufMicroAppStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, MicroAppInfo.class);
    }

    public static final class ProtoBuilder {
        public String app_id;
        public String app_name;
        public MiniAppCard card;
        public String description;
        public String icon;
        public Integer orientation;
        public String schema;
        public Integer state;
        public String summary;
        public String title;
        public Integer type;
        public String web_url;

        public MicroAppInfo build() {
            MicroAppInfo microAppInfo = new MicroAppInfo();
            String str = this.app_id;
            if (str != null) {
                microAppInfo.appId = str;
            }
            String str2 = this.app_name;
            if (str2 != null) {
                microAppInfo.name = str2;
            }
            String str3 = this.icon;
            if (str3 != null) {
                microAppInfo.icon = str3;
            }
            Integer num = this.orientation;
            if (num != null) {
                microAppInfo.orientation = num.intValue();
            }
            String str4 = this.schema;
            if (str4 != null) {
                microAppInfo.schema = str4;
            }
            Integer num2 = this.state;
            if (num2 != null) {
                microAppInfo.state = num2.intValue();
            }
            String str5 = this.summary;
            if (str5 != null) {
                microAppInfo.summary = str5;
            }
            Integer num3 = this.type;
            if (num3 != null) {
                microAppInfo.type = num3.intValue();
            }
            String str6 = this.description;
            if (str6 != null) {
                microAppInfo.desc = str6;
            }
            String str7 = this.title;
            if (str7 != null) {
                microAppInfo.title = str7;
            }
            MiniAppCard miniAppCard = this.card;
            if (miniAppCard != null) {
                microAppInfo.miniAppCard = miniAppCard;
            }
            String str8 = this.web_url;
            if (str8 != null) {
                microAppInfo.webUrl = str8;
            }
            return microAppInfo;
        }

        public ProtoBuilder app_id(String str) {
            this.app_id = str;
            return this;
        }

        public ProtoBuilder app_name(String str) {
            this.app_name = str;
            return this;
        }

        public ProtoBuilder card(MiniAppCard miniAppCard) {
            this.card = miniAppCard;
            return this;
        }

        public ProtoBuilder description(String str) {
            this.description = str;
            return this;
        }

        public ProtoBuilder icon(String str) {
            this.icon = str;
            return this;
        }

        public ProtoBuilder orientation(Integer num) {
            this.orientation = num;
            return this;
        }

        public ProtoBuilder schema(String str) {
            this.schema = str;
            return this;
        }

        public ProtoBuilder state(Integer num) {
            this.state = num;
            return this;
        }

        public ProtoBuilder summary(String str) {
            this.summary = str;
            return this;
        }

        public ProtoBuilder title(String str) {
            this.title = str;
            return this;
        }

        public ProtoBuilder type(Integer num) {
            this.type = num;
            return this;
        }

        public ProtoBuilder web_url(String str) {
            this.web_url = str;
            return this;
        }
    }

    public String app_id(MicroAppInfo microAppInfo) {
        return microAppInfo.appId;
    }

    public String app_name(MicroAppInfo microAppInfo) {
        return microAppInfo.name;
    }

    public MiniAppCard card(MicroAppInfo microAppInfo) {
        return microAppInfo.miniAppCard;
    }

    public String description(MicroAppInfo microAppInfo) {
        return microAppInfo.desc;
    }

    public String icon(MicroAppInfo microAppInfo) {
        return microAppInfo.icon;
    }

    public String schema(MicroAppInfo microAppInfo) {
        return microAppInfo.schema;
    }

    public String summary(MicroAppInfo microAppInfo) {
        return microAppInfo.summary;
    }

    public String title(MicroAppInfo microAppInfo) {
        return microAppInfo.title;
    }

    public String web_url(MicroAppInfo microAppInfo) {
        return microAppInfo.webUrl;
    }

    public Integer orientation(MicroAppInfo microAppInfo) {
        return Integer.valueOf(microAppInfo.orientation);
    }

    public Integer state(MicroAppInfo microAppInfo) {
        return Integer.valueOf(microAppInfo.state);
    }

    public Integer type(MicroAppInfo microAppInfo) {
        return Integer.valueOf(microAppInfo.type);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public MicroAppInfo decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.app_id(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 2:
                        protoBuilder.app_name(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 3:
                        protoBuilder.icon(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 4:
                        protoBuilder.orientation(ProtoAdapter.INT32.decode(protoReader));
                        break;
                    case 5:
                        protoBuilder.schema(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 6:
                        protoBuilder.state(ProtoAdapter.INT32.decode(protoReader));
                        break;
                    case 7:
                        protoBuilder.summary(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 8:
                        protoBuilder.type(ProtoAdapter.INT32.decode(protoReader));
                        break;
                    case 9:
                        protoBuilder.description(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 10:
                        protoBuilder.title(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 11:
                        protoBuilder.card(MiniAppCard.ADAPTER.decode(protoReader));
                        break;
                    case 12:
                        protoBuilder.web_url(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                return protoBuilder.build();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(MicroAppInfo microAppInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, app_id(microAppInfo)) + protoAdapter.encodedSizeWithTag(2, app_name(microAppInfo)) + protoAdapter.encodedSizeWithTag(3, icon(microAppInfo));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, orientation(microAppInfo)) + protoAdapter.encodedSizeWithTag(5, schema(microAppInfo)) + protoAdapter2.encodedSizeWithTag(6, state(microAppInfo)) + protoAdapter.encodedSizeWithTag(7, summary(microAppInfo)) + protoAdapter2.encodedSizeWithTag(8, type(microAppInfo)) + protoAdapter.encodedSizeWithTag(9, description(microAppInfo)) + protoAdapter.encodedSizeWithTag(10, title(microAppInfo)) + MiniAppCard.ADAPTER.encodedSizeWithTag(11, card(microAppInfo)) + protoAdapter.encodedSizeWithTag(12, web_url(microAppInfo));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, MicroAppInfo microAppInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, app_id(microAppInfo));
        protoAdapter.encodeWithTag(protoWriter, 2, app_name(microAppInfo));
        protoAdapter.encodeWithTag(protoWriter, 3, icon(microAppInfo));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        protoAdapter2.encodeWithTag(protoWriter, 4, orientation(microAppInfo));
        protoAdapter.encodeWithTag(protoWriter, 5, schema(microAppInfo));
        protoAdapter2.encodeWithTag(protoWriter, 6, state(microAppInfo));
        protoAdapter.encodeWithTag(protoWriter, 7, summary(microAppInfo));
        protoAdapter2.encodeWithTag(protoWriter, 8, type(microAppInfo));
        protoAdapter.encodeWithTag(protoWriter, 9, description(microAppInfo));
        protoAdapter.encodeWithTag(protoWriter, 10, title(microAppInfo));
        MiniAppCard.ADAPTER.encodeWithTag(protoWriter, 11, card(microAppInfo));
        protoAdapter.encodeWithTag(protoWriter, 12, web_url(microAppInfo));
    }
}
