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
public final class DiffMemberInfo extends Message<DiffMemberInfo, Builder> {
    public static final ProtoAdapter<DiffMemberInfo> ADAPTER = new ProtoAdapter_DiffMemberInfo();
    public static final Long DEFAULT_MEMBER_VERSION = 0L;
    public static final Boolean DEFAULT_USE_DIFF_DATA = Boolean.FALSE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.DiffParticipantsInfo#ADAPTER", tag = 3)
    public final DiffParticipantsInfo diff_participants_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long member_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 2)
    public final Boolean use_diff_data;

    public static final class ProtoAdapter_DiffMemberInfo extends ProtoAdapter<DiffMemberInfo> {
        public ProtoAdapter_DiffMemberInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, DiffMemberInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public DiffMemberInfo redact(DiffMemberInfo diffMemberInfo) {
            Builder builderNewBuilder = diffMemberInfo.newBuilder();
            DiffParticipantsInfo diffParticipantsInfo = builderNewBuilder.diff_participants_info;
            if (diffParticipantsInfo != null) {
                builderNewBuilder.diff_participants_info = DiffParticipantsInfo.ADAPTER.redact(diffParticipantsInfo);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DiffMemberInfo diffMemberInfo) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, diffMemberInfo.member_version) + ProtoAdapter.BOOL.encodedSizeWithTag(2, diffMemberInfo.use_diff_data) + DiffParticipantsInfo.ADAPTER.encodedSizeWithTag(3, diffMemberInfo.diff_participants_info) + diffMemberInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DiffMemberInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.diff_participants_info(DiffParticipantsInfo.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.use_diff_data(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.member_version(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DiffMemberInfo diffMemberInfo) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, diffMemberInfo.member_version);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, diffMemberInfo.use_diff_data);
            DiffParticipantsInfo.ADAPTER.encodeWithTag(protoWriter, 3, diffMemberInfo.diff_participants_info);
            protoWriter.writeBytes(diffMemberInfo.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.member_version = this.member_version;
        builder.use_diff_data = this.use_diff_data;
        builder.diff_participants_info = this.diff_participants_info;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<DiffMemberInfo, Builder> {
        public DiffParticipantsInfo diff_participants_info;
        public Long member_version;
        public Boolean use_diff_data;

        @Override // com.squareup.wire.Message.Builder
        public DiffMemberInfo build() {
            Long l = this.member_version;
            if (l != null && this.use_diff_data != null) {
                return new DiffMemberInfo(this.member_version, this.use_diff_data, this.diff_participants_info, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "member_version", this.use_diff_data, "use_diff_data");
        }

        public Builder diff_participants_info(DiffParticipantsInfo diffParticipantsInfo) {
            this.diff_participants_info = diffParticipantsInfo;
            return this;
        }

        public Builder member_version(Long l) {
            this.member_version = l;
            return this;
        }

        public Builder use_diff_data(Boolean bool) {
            this.use_diff_data = bool;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((((unknownFields().hashCode() * 37) + this.member_version.hashCode()) * 37) + this.use_diff_data.hashCode()) * 37;
            DiffParticipantsInfo diffParticipantsInfo = this.diff_participants_info;
            if (diffParticipantsInfo != null) {
                iHashCode = diffParticipantsInfo.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = iHashCode2 + iHashCode;
            this.hashCode = i2;
            return i2;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", member_version=");
        sb.append(this.member_version);
        sb.append(", use_diff_data=");
        sb.append(this.use_diff_data);
        if (this.diff_participants_info != null) {
            sb.append(", diff_participants_info=");
            sb.append(this.diff_participants_info);
        }
        sb.replace(0, 2, "DiffMemberInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DiffMemberInfo)) {
            return false;
        }
        DiffMemberInfo diffMemberInfo = (DiffMemberInfo) obj;
        if (unknownFields().equals(diffMemberInfo.unknownFields()) && this.member_version.equals(diffMemberInfo.member_version) && this.use_diff_data.equals(diffMemberInfo.use_diff_data) && Internal.equals(this.diff_participants_info, diffMemberInfo.diff_participants_info)) {
            return true;
        }
        return false;
    }

    public DiffMemberInfo(Long l, Boolean bool, DiffParticipantsInfo diffParticipantsInfo) {
        this(l, bool, diffParticipantsInfo, ByteString.EMPTY);
    }

    public DiffMemberInfo(Long l, Boolean bool, DiffParticipantsInfo diffParticipantsInfo, ByteString byteString) {
        super(ADAPTER, byteString);
        this.member_version = l;
        this.use_diff_data = bool;
        this.diff_participants_info = diffParticipantsInfo;
    }
}
