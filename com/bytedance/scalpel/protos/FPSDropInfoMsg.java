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

/* loaded from: classes49.dex */
public final class FPSDropInfoMsg extends Message<FPSDropInfoMsg, Builder> {
    public static final ProtoAdapter<FPSDropInfoMsg> ADAPTER = new ProtoAdapter_FPSDropInfoMsg();
    public static final long serialVersionUID = 0;

    @SerializedName("drop_heavy")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", label = WireField.Label.REQUIRED, tag = 4)
    public Integer dropHeavy;

    @SerializedName("drop_light")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", label = WireField.Label.REQUIRED, tag = 2)
    public Integer dropLight;

    @SerializedName("drop_middle")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", label = WireField.Label.REQUIRED, tag = 3)
    public Integer dropMiddle;

    @SerializedName("fps")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 1)
    public Integer fps;

    @SerializedName(Scene.SCENE_SERVICE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 5)
    public String scene;

    public static final class ProtoAdapter_FPSDropInfoMsg extends ProtoAdapter<FPSDropInfoMsg> {
        public ProtoAdapter_FPSDropInfoMsg() {
            super(FieldEncoding.LENGTH_DELIMITED, FPSDropInfoMsg.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FPSDropInfoMsg decode(ProtoReader protoReader) {
            return new Builder().build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FPSDropInfoMsg fPSDropInfoMsg) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.UINT32;
            return protoAdapter.encodedSizeWithTag(1, fPSDropInfoMsg.fps) + protoAdapter.encodedSizeWithTag(2, fPSDropInfoMsg.dropLight) + protoAdapter.encodedSizeWithTag(3, fPSDropInfoMsg.dropMiddle) + protoAdapter.encodedSizeWithTag(4, fPSDropInfoMsg.dropHeavy) + ProtoAdapter.STRING.encodedSizeWithTag(5, fPSDropInfoMsg.scene) + fPSDropInfoMsg.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FPSDropInfoMsg fPSDropInfoMsg) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.UINT32;
            protoAdapter.encodeWithTag(protoWriter, 1, fPSDropInfoMsg.fps);
            protoAdapter.encodeWithTag(protoWriter, 2, fPSDropInfoMsg.dropLight);
            protoAdapter.encodeWithTag(protoWriter, 3, fPSDropInfoMsg.dropMiddle);
            protoAdapter.encodeWithTag(protoWriter, 4, fPSDropInfoMsg.dropHeavy);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, fPSDropInfoMsg.scene);
            protoWriter.writeBytes(fPSDropInfoMsg.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.fps = this.fps;
        builder.drop_light = this.dropLight;
        builder.drop_middle = this.dropMiddle;
        builder.drop_heavy = this.dropHeavy;
        builder.scene = this.scene;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<FPSDropInfoMsg, Builder> {
        public Integer drop_heavy;
        public Integer drop_light;
        public Integer drop_middle;
        public Integer fps;
        public String scene;

        @Override // com.squareup.wire.Message.Builder
        public FPSDropInfoMsg build() {
            Integer num = this.drop_light;
            if (num != null && this.drop_middle != null && this.drop_heavy != null && this.scene != null) {
                return new FPSDropInfoMsg(this.fps, this.drop_light, this.drop_middle, this.drop_heavy, this.scene, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(num, "drop_light", this.drop_middle, "drop_middle", this.drop_heavy, "drop_heavy", this.scene, Scene.SCENE_SERVICE);
        }
    }

    public FPSDropInfoMsg(Integer num, Integer num2, Integer num3, Integer num4, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.fps = num;
        this.dropLight = num2;
        this.dropMiddle = num3;
        this.dropHeavy = num4;
        this.scene = str;
    }
}
