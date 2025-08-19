package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.ugc.aweme.ActivityButtonStruct;
import com.ss.ugc.aweme.TextContentStruct;

/* loaded from: classes49.dex */
public final class ProtobufAwemeActivityStructV2Adapter extends ProtoAdapter<AwemeActivity> {

    public static final class ProtoBuilder {
        public String activity_id;
        public String activity_tag;
        public String activity_type;
        public TextContentStruct content;
        public ActivityButtonStruct primary_btn;
        public String schema_url;
        public Long show_delay_time;
    }

    public ProtobufAwemeActivityStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, AwemeActivity.class);
    }

    public String activity_id(AwemeActivity awemeActivity) {
        return awemeActivity.activityId;
    }

    public String activity_tag(AwemeActivity awemeActivity) {
        return awemeActivity.activityTag;
    }

    public String activity_type(AwemeActivity awemeActivity) {
        return awemeActivity.activityType;
    }

    public TextContentStruct content(AwemeActivity awemeActivity) {
        return awemeActivity.content;
    }

    public ActivityButtonStruct primary_btn(AwemeActivity awemeActivity) {
        return awemeActivity.primaryBtn;
    }

    public String schema_url(AwemeActivity awemeActivity) {
        return awemeActivity.schemaUrl;
    }

    public Long show_delay_time(AwemeActivity awemeActivity) {
        return awemeActivity.showDelayTime;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(AwemeActivity awemeActivity) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, activity_id(awemeActivity)) + ProtoAdapter.INT64.encodedSizeWithTag(2, show_delay_time(awemeActivity)) + protoAdapter.encodedSizeWithTag(3, schema_url(awemeActivity)) + TextContentStruct.ADAPTER.encodedSizeWithTag(4, content(awemeActivity)) + ActivityButtonStruct.ADAPTER.encodedSizeWithTag(5, primary_btn(awemeActivity)) + protoAdapter.encodedSizeWithTag(6, activity_type(awemeActivity)) + protoAdapter.encodedSizeWithTag(7, activity_tag(awemeActivity));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public AwemeActivity decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.activity_id = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.show_delay_time = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.schema_url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.content = TextContentStruct.ADAPTER.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.primary_btn = ActivityButtonStruct.ADAPTER.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.activity_type = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.activity_tag = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                AwemeActivity awemeActivity = new AwemeActivity();
                String str = protoBuilder.activity_id;
                if (str != null) {
                    awemeActivity.activityId = str;
                }
                Long l = protoBuilder.show_delay_time;
                if (l != null) {
                    awemeActivity.showDelayTime = l;
                }
                String str2 = protoBuilder.schema_url;
                if (str2 != null) {
                    awemeActivity.schemaUrl = str2;
                }
                TextContentStruct textContentStruct = protoBuilder.content;
                if (textContentStruct != null) {
                    awemeActivity.content = textContentStruct;
                }
                ActivityButtonStruct activityButtonStruct = protoBuilder.primary_btn;
                if (activityButtonStruct != null) {
                    awemeActivity.primaryBtn = activityButtonStruct;
                }
                String str3 = protoBuilder.activity_type;
                if (str3 != null) {
                    awemeActivity.activityType = str3;
                }
                String str4 = protoBuilder.activity_tag;
                if (str4 != null) {
                    awemeActivity.activityTag = str4;
                }
                return awemeActivity;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, AwemeActivity awemeActivity) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, activity_id(awemeActivity));
        ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, show_delay_time(awemeActivity));
        protoAdapter.encodeWithTag(protoWriter, 3, schema_url(awemeActivity));
        TextContentStruct.ADAPTER.encodeWithTag(protoWriter, 4, content(awemeActivity));
        ActivityButtonStruct.ADAPTER.encodeWithTag(protoWriter, 5, primary_btn(awemeActivity));
        protoAdapter.encodeWithTag(protoWriter, 6, activity_type(awemeActivity));
        protoAdapter.encodeWithTag(protoWriter, 7, activity_tag(awemeActivity));
    }
}
