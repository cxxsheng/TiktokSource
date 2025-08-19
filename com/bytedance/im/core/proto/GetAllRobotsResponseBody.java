package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class GetAllRobotsResponseBody extends Message<GetAllRobotsResponseBody, Builder> {
    public static final ProtoAdapter<GetAllRobotsResponseBody> ADAPTER = new ProtoAdapter_GetAllRobotsResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.Profile#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<Profile> robots;

    public static final class ProtoAdapter_GetAllRobotsResponseBody extends ProtoAdapter<GetAllRobotsResponseBody> {
        public ProtoAdapter_GetAllRobotsResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetAllRobotsResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetAllRobotsResponseBody getAllRobotsResponseBody) {
            return Profile.ADAPTER.asRepeated().encodedSizeWithTag(1, getAllRobotsResponseBody.robots) + getAllRobotsResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetAllRobotsResponseBody redact(GetAllRobotsResponseBody getAllRobotsResponseBody) {
            Builder builderNewBuilder = getAllRobotsResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.robots, Profile.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetAllRobotsResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.robots.add(Profile.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetAllRobotsResponseBody getAllRobotsResponseBody) {
            Profile.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, getAllRobotsResponseBody.robots);
            protoWriter.writeBytes(getAllRobotsResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetAllRobotsResponseBody, Builder> {
        public List<Profile> robots = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetAllRobotsResponseBody build() {
            return new GetAllRobotsResponseBody(this.robots, buildUnknownFields());
        }

        public Builder robots(List<Profile> list) {
            Internal.checkElementsNotNull(list);
            this.robots = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.robots.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.robots = Internal.copyOf("robots", this.robots);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.robots.isEmpty()) {
            sb.append(", robots=");
            sb.append(this.robots);
        }
        sb.replace(0, 2, "GetAllRobotsResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public GetAllRobotsResponseBody(List<Profile> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetAllRobotsResponseBody)) {
            return false;
        }
        GetAllRobotsResponseBody getAllRobotsResponseBody = (GetAllRobotsResponseBody) obj;
        if (unknownFields().equals(getAllRobotsResponseBody.unknownFields()) && this.robots.equals(getAllRobotsResponseBody.robots)) {
            return true;
        }
        return false;
    }

    public GetAllRobotsResponseBody(List<Profile> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.robots = Internal.immutableCopyOf("robots", list);
    }
}
