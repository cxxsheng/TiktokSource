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
public final class PropertyItem extends Message<PropertyItem, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String idempotent_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String sec_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String value;
    public static final ProtoAdapter<PropertyItem> ADAPTER = new ProtoAdapter_PropertyItem();
    public static final Long DEFAULT_UID = 0L;
    public static final Long DEFAULT_CREATE_TIME = 0L;

    public static final class ProtoAdapter_PropertyItem extends ProtoAdapter<PropertyItem> {
        public ProtoAdapter_PropertyItem() {
            super(FieldEncoding.LENGTH_DELIMITED, PropertyItem.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public PropertyItem redact(PropertyItem propertyItem) {
            Builder builderNewBuilder = propertyItem.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PropertyItem propertyItem) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, propertyItem.uid);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, propertyItem.sec_uid) + protoAdapter.encodedSizeWithTag(3, propertyItem.create_time) + protoAdapter2.encodedSizeWithTag(4, propertyItem.idempotent_id) + protoAdapter2.encodedSizeWithTag(5, propertyItem.value) + propertyItem.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PropertyItem decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.value(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.idempotent_id(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.create_time(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.sec_uid(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.uid(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, PropertyItem propertyItem) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, propertyItem.uid);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 2, propertyItem.sec_uid);
            protoAdapter.encodeWithTag(protoWriter, 3, propertyItem.create_time);
            protoAdapter2.encodeWithTag(protoWriter, 4, propertyItem.idempotent_id);
            protoAdapter2.encodeWithTag(protoWriter, 5, propertyItem.value);
            protoWriter.writeBytes(propertyItem.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<PropertyItem, Builder> {
        public Long create_time;
        public String idempotent_id;
        public String sec_uid;
        public Long uid;
        public String value;

        @Override // com.squareup.wire.Message.Builder
        public PropertyItem build() {
            return new PropertyItem(this.uid, this.sec_uid, this.create_time, this.idempotent_id, this.value, buildUnknownFields());
        }

        public Builder create_time(Long l) {
            this.create_time = l;
            return this;
        }

        public Builder idempotent_id(String str) {
            this.idempotent_id = str;
            return this;
        }

        public Builder sec_uid(String str) {
            this.sec_uid = str;
            return this;
        }

        public Builder uid(Long l) {
            this.uid = l;
            return this;
        }

        public Builder value(String str) {
            this.value = str;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.uid = this.uid;
        builder.sec_uid = this.sec_uid;
        builder.create_time = this.create_time;
        builder.idempotent_id = this.idempotent_id;
        builder.value = this.value;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode5 = unknownFields().hashCode() * 37;
            Long l = this.uid;
            int iHashCode6 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode5 + iHashCode) * 37;
            String str = this.sec_uid;
            if (str != null) {
                iHashCode2 = str.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l2 = this.create_time;
            if (l2 != null) {
                iHashCode3 = l2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str2 = this.idempotent_id;
            if (str2 != null) {
                iHashCode4 = str2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            String str3 = this.value;
            if (str3 != null) {
                iHashCode6 = str3.hashCode();
            }
            int i6 = i5 + iHashCode6;
            this.hashCode = i6;
            return i6;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.uid != null) {
            sb.append(", uid=");
            sb.append(this.uid);
        }
        if (this.sec_uid != null) {
            sb.append(", sec_uid=");
            sb.append(this.sec_uid);
        }
        if (this.create_time != null) {
            sb.append(", create_time=");
            sb.append(this.create_time);
        }
        if (this.idempotent_id != null) {
            sb.append(", idempotent_id=");
            sb.append(this.idempotent_id);
        }
        if (this.value != null) {
            sb.append(", value=");
            sb.append(this.value);
        }
        sb.replace(0, 2, "PropertyItem{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PropertyItem)) {
            return false;
        }
        PropertyItem propertyItem = (PropertyItem) obj;
        if (unknownFields().equals(propertyItem.unknownFields()) && Internal.equals(this.uid, propertyItem.uid) && Internal.equals(this.sec_uid, propertyItem.sec_uid) && Internal.equals(this.create_time, propertyItem.create_time) && Internal.equals(this.idempotent_id, propertyItem.idempotent_id) && Internal.equals(this.value, propertyItem.value)) {
            return true;
        }
        return false;
    }

    public PropertyItem(Long l, String str, Long l2, String str2, String str3) {
        this(l, str, l2, str2, str3, ByteString.EMPTY);
    }

    public PropertyItem(Long l, String str, Long l2, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.uid = l;
        this.sec_uid = str;
        this.create_time = l2;
        this.idempotent_id = str2;
        this.value = str3;
    }
}
