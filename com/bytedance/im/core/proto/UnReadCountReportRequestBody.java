package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class UnReadCountReportRequestBody extends Message<UnReadCountReportRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ConvCountReport#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<ConvCountReport> conv_unread_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final Map<String, Long> group_symbol_unread_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean need_check;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long total_display_unread_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long total_unread_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Map<Integer, Long> total_unread_count_map;
    public static final ProtoAdapter<UnReadCountReportRequestBody> ADAPTER = new ProtoAdapter_UnReadCountReportRequestBody();
    public static final Long DEFAULT_TOTAL_UNREAD_COUNT = 0L;
    public static final Boolean DEFAULT_NEED_CHECK = Boolean.FALSE;
    public static final Long DEFAULT_TOTAL_DISPLAY_UNREAD_COUNT = 0L;

    public static final class Builder extends Message.Builder<UnReadCountReportRequestBody, Builder> {
        public Boolean need_check;
        public Long total_display_unread_count;
        public Long total_unread_count;
        public List<ConvCountReport> conv_unread_count = Internal.newMutableList();
        public Map<Integer, Long> total_unread_count_map = Internal.newMutableMap();
        public Map<String, Long> group_symbol_unread_count = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public UnReadCountReportRequestBody build() {
            return new UnReadCountReportRequestBody(this.total_unread_count, this.conv_unread_count, this.need_check, this.total_display_unread_count, this.total_unread_count_map, this.group_symbol_unread_count, buildUnknownFields());
        }

        public Builder need_check(Boolean bool) {
            this.need_check = bool;
            return this;
        }

        public Builder total_display_unread_count(Long l) {
            this.total_display_unread_count = l;
            return this;
        }

        public Builder total_unread_count(Long l) {
            this.total_unread_count = l;
            return this;
        }

        public Builder conv_unread_count(List<ConvCountReport> list) {
            Internal.checkElementsNotNull(list);
            this.conv_unread_count = list;
            return this;
        }

        public Builder group_symbol_unread_count(Map<String, Long> map) {
            Internal.checkElementsNotNull(map);
            this.group_symbol_unread_count = map;
            return this;
        }

        public Builder total_unread_count_map(Map<Integer, Long> map) {
            Internal.checkElementsNotNull(map);
            this.total_unread_count_map = map;
            return this;
        }
    }

    public static final class ProtoAdapter_UnReadCountReportRequestBody extends ProtoAdapter<UnReadCountReportRequestBody> {
        public final ProtoAdapter<Map<String, Long>> group_symbol_unread_count;
        public final ProtoAdapter<Map<Integer, Long>> total_unread_count_map;

        public ProtoAdapter_UnReadCountReportRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, UnReadCountReportRequestBody.class);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            this.total_unread_count_map = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter2);
            this.group_symbol_unread_count = ProtoAdapter.newMapAdapter(ProtoAdapter.STRING, protoAdapter2);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UnReadCountReportRequestBody redact(UnReadCountReportRequestBody unReadCountReportRequestBody) {
            Builder builderNewBuilder = unReadCountReportRequestBody.newBuilder();
            Internal.redactElements(builderNewBuilder.conv_unread_count, ConvCountReport.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UnReadCountReportRequestBody unReadCountReportRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, unReadCountReportRequestBody.total_unread_count) + ConvCountReport.ADAPTER.asRepeated().encodedSizeWithTag(2, unReadCountReportRequestBody.conv_unread_count) + ProtoAdapter.BOOL.encodedSizeWithTag(3, unReadCountReportRequestBody.need_check) + protoAdapter.encodedSizeWithTag(4, unReadCountReportRequestBody.total_display_unread_count) + this.total_unread_count_map.encodedSizeWithTag(5, unReadCountReportRequestBody.total_unread_count_map) + this.group_symbol_unread_count.encodedSizeWithTag(10, unReadCountReportRequestBody.group_symbol_unread_count) + unReadCountReportRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UnReadCountReportRequestBody decode(ProtoReader protoReader) {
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
                                        if (iNextTag != 10) {
                                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                        } else {
                                            builder.group_symbol_unread_count.putAll(this.group_symbol_unread_count.decode(protoReader));
                                        }
                                    } else {
                                        builder.total_unread_count_map.putAll(this.total_unread_count_map.decode(protoReader));
                                    }
                                } else {
                                    builder.total_display_unread_count(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.need_check(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.conv_unread_count.add(ConvCountReport.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.total_unread_count(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, UnReadCountReportRequestBody unReadCountReportRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, unReadCountReportRequestBody.total_unread_count);
            ConvCountReport.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, unReadCountReportRequestBody.conv_unread_count);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, unReadCountReportRequestBody.need_check);
            protoAdapter.encodeWithTag(protoWriter, 4, unReadCountReportRequestBody.total_display_unread_count);
            this.total_unread_count_map.encodeWithTag(protoWriter, 5, unReadCountReportRequestBody.total_unread_count_map);
            this.group_symbol_unread_count.encodeWithTag(protoWriter, 10, unReadCountReportRequestBody.group_symbol_unread_count);
            protoWriter.writeBytes(unReadCountReportRequestBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.total_unread_count = this.total_unread_count;
        builder.conv_unread_count = Internal.copyOf("conv_unread_count", this.conv_unread_count);
        builder.need_check = this.need_check;
        builder.total_display_unread_count = this.total_display_unread_count;
        builder.total_unread_count_map = Internal.copyOf("total_unread_count_map", this.total_unread_count_map);
        builder.group_symbol_unread_count = Internal.copyOf("group_symbol_unread_count", this.group_symbol_unread_count);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            Long l = this.total_unread_count;
            int iHashCode4 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode5 = (((iHashCode3 + iHashCode) * 37) + this.conv_unread_count.hashCode()) * 37;
            Boolean bool = this.need_check;
            if (bool != null) {
                iHashCode2 = bool.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i2 = (iHashCode5 + iHashCode2) * 37;
            Long l2 = this.total_display_unread_count;
            if (l2 != null) {
                iHashCode4 = l2.hashCode();
            }
            int iHashCode6 = ((((i2 + iHashCode4) * 37) + this.total_unread_count_map.hashCode()) * 37) + this.group_symbol_unread_count.hashCode();
            this.hashCode = iHashCode6;
            return iHashCode6;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.total_unread_count != null) {
            sb.append(", total_unread_count=");
            sb.append(this.total_unread_count);
        }
        if (!this.conv_unread_count.isEmpty()) {
            sb.append(", conv_unread_count=");
            sb.append(this.conv_unread_count);
        }
        if (this.need_check != null) {
            sb.append(", need_check=");
            sb.append(this.need_check);
        }
        if (this.total_display_unread_count != null) {
            sb.append(", total_display_unread_count=");
            sb.append(this.total_display_unread_count);
        }
        if (!this.total_unread_count_map.isEmpty()) {
            sb.append(", total_unread_count_map=");
            sb.append(this.total_unread_count_map);
        }
        if (!this.group_symbol_unread_count.isEmpty()) {
            sb.append(", group_symbol_unread_count=");
            sb.append(this.group_symbol_unread_count);
        }
        sb.replace(0, 2, "UnReadCountReportRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UnReadCountReportRequestBody)) {
            return false;
        }
        UnReadCountReportRequestBody unReadCountReportRequestBody = (UnReadCountReportRequestBody) obj;
        if (unknownFields().equals(unReadCountReportRequestBody.unknownFields()) && Internal.equals(this.total_unread_count, unReadCountReportRequestBody.total_unread_count) && this.conv_unread_count.equals(unReadCountReportRequestBody.conv_unread_count) && Internal.equals(this.need_check, unReadCountReportRequestBody.need_check) && Internal.equals(this.total_display_unread_count, unReadCountReportRequestBody.total_display_unread_count) && this.total_unread_count_map.equals(unReadCountReportRequestBody.total_unread_count_map) && this.group_symbol_unread_count.equals(unReadCountReportRequestBody.group_symbol_unread_count)) {
            return true;
        }
        return false;
    }

    public UnReadCountReportRequestBody(Long l, List<ConvCountReport> list, Boolean bool, Long l2, Map<Integer, Long> map, Map<String, Long> map2) {
        this(l, list, bool, l2, map, map2, ByteString.EMPTY);
    }

    public UnReadCountReportRequestBody(Long l, List<ConvCountReport> list, Boolean bool, Long l2, Map<Integer, Long> map, Map<String, Long> map2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.total_unread_count = l;
        this.conv_unread_count = Internal.immutableCopyOf("conv_unread_count", list);
        this.need_check = bool;
        this.total_display_unread_count = l2;
        this.total_unread_count_map = Internal.immutableCopyOf("total_unread_count_map", map);
        this.group_symbol_unread_count = Internal.immutableCopyOf("group_symbol_unread_count", map2);
    }
}
