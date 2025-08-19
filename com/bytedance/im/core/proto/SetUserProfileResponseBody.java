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
public final class SetUserProfileResponseBody extends Message<SetUserProfileResponseBody, Builder> {
    public static final ProtoAdapter<SetUserProfileResponseBody> ADAPTER = new ProtoAdapter_SetUserProfileResponseBody();
    public static final Long DEFAULT_CHECK_CODE = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long check_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String check_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String extra_info;

    @WireField(adapter = "com.bytedance.im.core.proto.Profile#ADAPTER", tag = 1)
    public final Profile profile;

    public static final class ProtoAdapter_SetUserProfileResponseBody extends ProtoAdapter<SetUserProfileResponseBody> {
        public ProtoAdapter_SetUserProfileResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, SetUserProfileResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public SetUserProfileResponseBody redact(SetUserProfileResponseBody setUserProfileResponseBody) {
            Builder builderNewBuilder = setUserProfileResponseBody.newBuilder();
            Profile profile = builderNewBuilder.profile;
            if (profile != null) {
                builderNewBuilder.profile = Profile.ADAPTER.redact(profile);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SetUserProfileResponseBody setUserProfileResponseBody) {
            int iEncodedSizeWithTag = Profile.ADAPTER.encodedSizeWithTag(1, setUserProfileResponseBody.profile) + ProtoAdapter.INT64.encodedSizeWithTag(2, setUserProfileResponseBody.check_code);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, setUserProfileResponseBody.check_message) + protoAdapter.encodedSizeWithTag(4, setUserProfileResponseBody.extra_info) + setUserProfileResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SetUserProfileResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.extra_info(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.check_message(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.check_code(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.profile(Profile.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SetUserProfileResponseBody setUserProfileResponseBody) {
            Profile.ADAPTER.encodeWithTag(protoWriter, 1, setUserProfileResponseBody.profile);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, setUserProfileResponseBody.check_code);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 3, setUserProfileResponseBody.check_message);
            protoAdapter.encodeWithTag(protoWriter, 4, setUserProfileResponseBody.extra_info);
            protoWriter.writeBytes(setUserProfileResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SetUserProfileResponseBody, Builder> {
        public Long check_code;
        public String check_message;
        public String extra_info;
        public Profile profile;

        @Override // com.squareup.wire.Message.Builder
        public SetUserProfileResponseBody build() {
            return new SetUserProfileResponseBody(this.profile, this.check_code, this.check_message, this.extra_info, buildUnknownFields());
        }

        public Builder check_code(Long l) {
            this.check_code = l;
            return this;
        }

        public Builder check_message(String str) {
            this.check_message = str;
            return this;
        }

        public Builder extra_info(String str) {
            this.extra_info = str;
            return this;
        }

        public Builder profile(Profile profile) {
            this.profile = profile;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.profile = this.profile;
        builder.check_code = this.check_code;
        builder.check_message = this.check_message;
        builder.extra_info = this.extra_info;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode4 = unknownFields().hashCode() * 37;
            Profile profile = this.profile;
            int iHashCode5 = 0;
            if (profile != null) {
                iHashCode = profile.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
            Long l = this.check_code;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            String str = this.check_message;
            if (str != null) {
                iHashCode3 = str.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str2 = this.extra_info;
            if (str2 != null) {
                iHashCode5 = str2.hashCode();
            }
            int i5 = i4 + iHashCode5;
            this.hashCode = i5;
            return i5;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.profile != null) {
            sb.append(", profile=");
            sb.append(this.profile);
        }
        if (this.check_code != null) {
            sb.append(", check_code=");
            sb.append(this.check_code);
        }
        if (this.check_message != null) {
            sb.append(", check_message=");
            sb.append(this.check_message);
        }
        if (this.extra_info != null) {
            sb.append(", extra_info=");
            sb.append(this.extra_info);
        }
        sb.replace(0, 2, "SetUserProfileResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SetUserProfileResponseBody)) {
            return false;
        }
        SetUserProfileResponseBody setUserProfileResponseBody = (SetUserProfileResponseBody) obj;
        if (unknownFields().equals(setUserProfileResponseBody.unknownFields()) && Internal.equals(this.profile, setUserProfileResponseBody.profile) && Internal.equals(this.check_code, setUserProfileResponseBody.check_code) && Internal.equals(this.check_message, setUserProfileResponseBody.check_message) && Internal.equals(this.extra_info, setUserProfileResponseBody.extra_info)) {
            return true;
        }
        return false;
    }

    public SetUserProfileResponseBody(Profile profile, Long l, String str, String str2) {
        this(profile, l, str, str2, ByteString.EMPTY);
    }

    public SetUserProfileResponseBody(Profile profile, Long l, String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.profile = profile;
        this.check_code = l;
        this.check_message = str;
        this.extra_info = str2;
    }
}
