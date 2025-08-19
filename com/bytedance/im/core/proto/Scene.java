package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class Scene extends Message<Scene, Builder> {
    public static final ProtoAdapter<Scene> ADAPTER = new ProtoAdapter_Scene();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String base_scene;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String sub_scene;

    public static final class ProtoAdapter_Scene extends ProtoAdapter<Scene> {
        public ProtoAdapter_Scene() {
            super(FieldEncoding.LENGTH_DELIMITED, Scene.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public Scene redact(Scene scene) {
            Builder builderNewBuilder = scene.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(Scene scene) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, scene.base_scene) + protoAdapter.encodedSizeWithTag(2, scene.sub_scene) + scene.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public Scene decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.sub_scene(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.base_scene(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, Scene scene) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, scene.base_scene);
            protoAdapter.encodeWithTag(protoWriter, 2, scene.sub_scene);
            protoWriter.writeBytes(scene.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<Scene, Builder> {
        public String base_scene;
        public String sub_scene;

        @Override // com.squareup.wire.Message.Builder
        public Scene build() {
            return new Scene(this.base_scene, this.sub_scene, buildUnknownFields());
        }

        public Builder base_scene(String str) {
            this.base_scene = str;
            return this;
        }

        public Builder sub_scene(String str) {
            this.sub_scene = str;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.base_scene = this.base_scene;
        builder.sub_scene = this.sub_scene;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            String str = this.base_scene;
            int iHashCode3 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            String str2 = this.sub_scene;
            if (str2 != null) {
                iHashCode3 = str2.hashCode();
            }
            int i3 = i2 + iHashCode3;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.base_scene != null) {
            sb.append(", base_scene=");
            sb.append(this.base_scene);
        }
        if (this.sub_scene != null) {
            sb.append(", sub_scene=");
            sb.append(this.sub_scene);
        }
        sb.replace(0, 2, "Scene{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Scene)) {
            return false;
        }
        Scene scene = (Scene) obj;
        if (unknownFields().equals(scene.unknownFields()) && Internal.equals(this.base_scene, scene.base_scene) && Internal.equals(this.sub_scene, scene.sub_scene)) {
            return true;
        }
        return false;
    }

    public Scene(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public Scene(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.base_scene = str;
        this.sub_scene = str2;
    }
}
