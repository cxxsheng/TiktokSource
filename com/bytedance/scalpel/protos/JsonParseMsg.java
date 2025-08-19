package com.bytedance.scalpel.protos;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes21.dex */
public final class JsonParseMsg extends Message<JsonParseMsg, Builder> {
    public static final ProtoAdapter<JsonParseMsg> ADAPTER = new ProtoAdapter_JsonParseMsg();
    public static final long serialVersionUID = 0;

    @SerializedName("cpu_duration")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", label = WireField.Label.REQUIRED, tag = 12)
    public Integer cpuDuration;

    @SerializedName("current_thread")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 7)
    public String currentThread;

    @SerializedName("current_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", label = WireField.Label.REQUIRED, tag = 10)
    public Long currentTime;

    @SerializedName("is_background")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 9)
    public Boolean isBackground;

    @SerializedName("json_length")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", label = WireField.Label.REQUIRED, tag = 1)
    public Integer jsonLength;

    @SerializedName("json_md5")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 11)
    public String jsonMd5;

    @SerializedName("parse_duration")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", label = WireField.Label.REQUIRED, tag = 2)
    public Integer parseDuration;

    @SerializedName("parse_key")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 5)
    public String parseKey;

    @SerializedName("parse_repeat_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", label = WireField.Label.REQUIRED, tag = 4)
    public Integer parseRepeatCount;

    @SerializedName("parse_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 3)
    public String parseType;

    @SerializedName(Scene.SCENE_SERVICE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 8)
    public String scene;

    @SerializedName("stack_trace")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 6)
    public String stackTrace;

    @SerializedName("sub_parse_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 13)
    public String subParseType;

    public static final class ProtoAdapter_JsonParseMsg extends ProtoAdapter<JsonParseMsg> {
        public ProtoAdapter_JsonParseMsg() {
            super(FieldEncoding.LENGTH_DELIMITED, JsonParseMsg.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public JsonParseMsg decode(ProtoReader protoReader) {
            return new Builder().build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(JsonParseMsg jsonParseMsg) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.UINT32;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, jsonParseMsg.jsonLength) + protoAdapter.encodedSizeWithTag(2, jsonParseMsg.parseDuration);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, jsonParseMsg.parseType) + protoAdapter.encodedSizeWithTag(4, jsonParseMsg.parseRepeatCount) + protoAdapter2.encodedSizeWithTag(5, jsonParseMsg.parseKey) + protoAdapter2.encodedSizeWithTag(6, jsonParseMsg.stackTrace) + protoAdapter2.encodedSizeWithTag(7, jsonParseMsg.currentThread) + protoAdapter2.encodedSizeWithTag(8, jsonParseMsg.scene) + ProtoAdapter.BOOL.encodedSizeWithTag(9, jsonParseMsg.isBackground) + ProtoAdapter.UINT64.encodedSizeWithTag(10, jsonParseMsg.currentTime) + protoAdapter2.encodedSizeWithTag(11, jsonParseMsg.jsonMd5) + protoAdapter.encodedSizeWithTag(12, jsonParseMsg.cpuDuration) + protoAdapter2.encodedSizeWithTag(13, jsonParseMsg.subParseType) + jsonParseMsg.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, JsonParseMsg jsonParseMsg) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.UINT32;
            protoAdapter.encodeWithTag(protoWriter, 1, jsonParseMsg.jsonLength);
            protoAdapter.encodeWithTag(protoWriter, 2, jsonParseMsg.parseDuration);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 3, jsonParseMsg.parseType);
            protoAdapter.encodeWithTag(protoWriter, 4, jsonParseMsg.parseRepeatCount);
            protoAdapter2.encodeWithTag(protoWriter, 5, jsonParseMsg.parseKey);
            protoAdapter2.encodeWithTag(protoWriter, 6, jsonParseMsg.stackTrace);
            protoAdapter2.encodeWithTag(protoWriter, 7, jsonParseMsg.currentThread);
            protoAdapter2.encodeWithTag(protoWriter, 8, jsonParseMsg.scene);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 9, jsonParseMsg.isBackground);
            ProtoAdapter.UINT64.encodeWithTag(protoWriter, 10, jsonParseMsg.currentTime);
            protoAdapter2.encodeWithTag(protoWriter, 11, jsonParseMsg.jsonMd5);
            protoAdapter.encodeWithTag(protoWriter, 12, jsonParseMsg.cpuDuration);
            protoAdapter2.encodeWithTag(protoWriter, 13, jsonParseMsg.subParseType);
            protoWriter.writeBytes(jsonParseMsg.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.json_length = this.jsonLength;
        builder.parse_duration = this.parseDuration;
        builder.parse_type = this.parseType;
        builder.parse_repeat_count = this.parseRepeatCount;
        builder.parse_key = this.parseKey;
        builder.stack_trace = this.stackTrace;
        builder.current_thread = this.currentThread;
        builder.scene = this.scene;
        builder.is_background = this.isBackground;
        builder.current_time = this.currentTime;
        builder.json_md5 = this.jsonMd5;
        builder.cpu_duration = this.cpuDuration;
        builder.sub_parse_type = this.subParseType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<JsonParseMsg, Builder> {
        public Integer cpu_duration;
        public String current_thread;
        public Long current_time;
        public Boolean is_background;
        public Integer json_length;
        public String json_md5;
        public Integer parse_duration;
        public String parse_key;
        public Integer parse_repeat_count;
        public String parse_type;
        public String scene;
        public String stack_trace;
        public String sub_parse_type;

        @Override // com.squareup.wire.Message.Builder
        public JsonParseMsg build() {
            Integer num = this.json_length;
            if (num != null && this.parse_duration != null && this.parse_type != null && this.parse_repeat_count != null && this.parse_key != null && this.stack_trace != null && this.current_thread != null && this.scene != null && this.is_background != null && this.current_time != null && this.json_md5 != null && this.cpu_duration != null && this.sub_parse_type != null) {
                return new JsonParseMsg(this.json_length, this.parse_duration, this.parse_type, this.parse_repeat_count, this.parse_key, this.stack_trace, this.current_thread, this.scene, this.is_background, this.current_time, this.json_md5, this.cpu_duration, this.sub_parse_type, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(num, "json_length", this.parse_duration, "parse_duration", this.parse_type, "parse_type", this.parse_repeat_count, "parse_repeat_count", this.parse_key, "parse_key", this.stack_trace, "stack_trace", this.current_thread, "current_thread", this.scene, Scene.SCENE_SERVICE, this.is_background, "is_background", this.current_time, "current_time", this.json_md5, "json_md5", this.cpu_duration, "cpu_duration", this.sub_parse_type, "sub_parse_type");
        }
    }

    public JsonParseMsg(Integer num, Integer num2, String str, Integer num3, String str2, String str3, String str4, String str5, Boolean bool, Long l, String str6, Integer num4, String str7, ByteString byteString) {
        super(ADAPTER, byteString);
        this.jsonLength = num;
        this.parseDuration = num2;
        this.parseType = str;
        this.parseRepeatCount = num3;
        this.parseKey = str2;
        this.stackTrace = str3;
        this.currentThread = str4;
        this.scene = str5;
        this.isBackground = bool;
        this.currentTime = l;
        this.jsonMd5 = str6;
        this.cpuDuration = num4;
        this.subParseType = str7;
    }
}
