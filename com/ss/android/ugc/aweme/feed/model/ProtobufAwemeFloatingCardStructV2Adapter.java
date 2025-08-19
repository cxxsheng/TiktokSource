package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;

/* loaded from: classes2.dex */
public final class ProtobufAwemeFloatingCardStructV2Adapter extends ProtoAdapter<FloatingCardInfo> {

    public static final class ProtoBuilder {
        public UrlModel button_bg;
        public String button_desc;
        public String description;
        public List<UrlModel> icons = Internal.newMutableList();
        public String schema;
        public String schema_desc;
        public String title;
    }

    public ProtobufAwemeFloatingCardStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, FloatingCardInfo.class);
    }

    public UrlModel button_bg(FloatingCardInfo floatingCardInfo) {
        return floatingCardInfo.buttonBackground;
    }

    public String button_desc(FloatingCardInfo floatingCardInfo) {
        return floatingCardInfo.buttonDesc;
    }

    public String description(FloatingCardInfo floatingCardInfo) {
        return floatingCardInfo.description;
    }

    public List<UrlModel> icons(FloatingCardInfo floatingCardInfo) {
        return floatingCardInfo.icons;
    }

    public String schema(FloatingCardInfo floatingCardInfo) {
        return floatingCardInfo.schema;
    }

    public String schema_desc(FloatingCardInfo floatingCardInfo) {
        return floatingCardInfo.schemaDesc;
    }

    public String title(FloatingCardInfo floatingCardInfo) {
        return floatingCardInfo.title;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(FloatingCardInfo floatingCardInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, schema(floatingCardInfo)) + protoAdapter.encodedSizeWithTag(2, schema_desc(floatingCardInfo));
        ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
        return iEncodedSizeWithTag + protoAdapter2.asRepeated().encodedSizeWithTag(3, icons(floatingCardInfo)) + protoAdapter.encodedSizeWithTag(4, title(floatingCardInfo)) + protoAdapter.encodedSizeWithTag(5, description(floatingCardInfo)) + protoAdapter.encodedSizeWithTag(6, button_desc(floatingCardInfo)) + protoAdapter2.encodedSizeWithTag(7, button_bg(floatingCardInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public FloatingCardInfo decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.schema = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.schema_desc = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.icons.add(UrlModel.ADAPTER.decode(protoReader));
                        break;
                    case 4:
                        protoBuilder.title = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.description = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.button_desc = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.button_bg = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                FloatingCardInfo floatingCardInfo = new FloatingCardInfo();
                String str = protoBuilder.schema;
                if (str != null) {
                    floatingCardInfo.schema = str;
                }
                String str2 = protoBuilder.schema_desc;
                if (str2 != null) {
                    floatingCardInfo.schemaDesc = str2;
                }
                List<UrlModel> list = protoBuilder.icons;
                if (list != null) {
                    floatingCardInfo.icons = list;
                }
                String str3 = protoBuilder.title;
                if (str3 != null) {
                    floatingCardInfo.title = str3;
                }
                String str4 = protoBuilder.description;
                if (str4 != null) {
                    floatingCardInfo.description = str4;
                }
                String str5 = protoBuilder.button_desc;
                if (str5 != null) {
                    floatingCardInfo.buttonDesc = str5;
                }
                UrlModel urlModel = protoBuilder.button_bg;
                if (urlModel != null) {
                    floatingCardInfo.buttonBackground = urlModel;
                }
                return floatingCardInfo;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, FloatingCardInfo floatingCardInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, schema(floatingCardInfo));
        protoAdapter.encodeWithTag(protoWriter, 2, schema_desc(floatingCardInfo));
        ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
        protoAdapter2.asRepeated().encodeWithTag(protoWriter, 3, icons(floatingCardInfo));
        protoAdapter.encodeWithTag(protoWriter, 4, title(floatingCardInfo));
        protoAdapter.encodeWithTag(protoWriter, 5, description(floatingCardInfo));
        protoAdapter.encodeWithTag(protoWriter, 6, button_desc(floatingCardInfo));
        protoAdapter2.encodeWithTag(protoWriter, 7, button_bg(floatingCardInfo));
    }
}
