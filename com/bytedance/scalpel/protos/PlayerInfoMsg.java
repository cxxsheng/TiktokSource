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
public final class PlayerInfoMsg extends Message<PlayerInfoMsg, Builder> {
    public static final ProtoAdapter<PlayerInfoMsg> ADAPTER = new ProtoAdapter_PlayerInfoMsg();
    public static final long serialVersionUID = 0;

    @SerializedName("buffering_duration")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", label = WireField.Label.REQUIRED, tag = 1)
    public Integer bufferingDuration;

    @SerializedName(Scene.SCENE_SERVICE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String scene;

    public static final class ProtoAdapter_PlayerInfoMsg extends ProtoAdapter<PlayerInfoMsg> {
        public ProtoAdapter_PlayerInfoMsg() {
            super(FieldEncoding.LENGTH_DELIMITED, PlayerInfoMsg.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PlayerInfoMsg decode(ProtoReader protoReader) {
            return new Builder().build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PlayerInfoMsg playerInfoMsg) {
            return ProtoAdapter.UINT32.encodedSizeWithTag(1, playerInfoMsg.bufferingDuration) + ProtoAdapter.STRING.encodedSizeWithTag(2, playerInfoMsg.scene) + playerInfoMsg.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, PlayerInfoMsg playerInfoMsg) {
            ProtoAdapter.UINT32.encodeWithTag(protoWriter, 1, playerInfoMsg.bufferingDuration);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, playerInfoMsg.scene);
            protoWriter.writeBytes(playerInfoMsg.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.buffering_duration = this.bufferingDuration;
        builder.scene = this.scene;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<PlayerInfoMsg, Builder> {
        public Integer buffering_duration;
        public String scene;

        @Override // com.squareup.wire.Message.Builder
        public PlayerInfoMsg build() {
            Integer num = this.buffering_duration;
            if (num != null) {
                return new PlayerInfoMsg(this.buffering_duration, this.scene, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(num, "buffering_duration");
        }
    }

    public PlayerInfoMsg(Integer num, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.bufferingDuration = num;
        this.scene = str;
    }
}
