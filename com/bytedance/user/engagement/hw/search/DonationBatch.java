package com.bytedance.user.engagement.hw.search;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class DonationBatch extends Message<DonationBatch, Builder> {
    public static final ProtoAdapter<DonationBatch> ADAPTER = new ProtoAdapter_DonationBatch();
    public static final Boolean DEFAULT_DELETE_ALL;
    public static final Boolean DEFAULT_HAS_MORE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.user.engagement.hw.search.BdIndexData#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<BdIndexData> delete;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean delete_all;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String extra;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean has_more;

    @WireField(adapter = "com.bytedance.user.engagement.hw.search.BdIndexData#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<BdIndexData> insert;

    @WireField(adapter = "com.bytedance.user.engagement.hw.search.BdIndexData#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<BdIndexData> update;

    public static final class ProtoAdapter_DonationBatch extends ProtoAdapter<DonationBatch> {
        public ProtoAdapter_DonationBatch() {
            super(FieldEncoding.LENGTH_DELIMITED, DonationBatch.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public DonationBatch redact(DonationBatch donationBatch) {
            Builder builderNewBuilder = donationBatch.newBuilder();
            List<BdIndexData> list = builderNewBuilder.insert;
            ProtoAdapter<BdIndexData> protoAdapter = BdIndexData.ADAPTER;
            Internal.redactElements(list, protoAdapter);
            Internal.redactElements(builderNewBuilder.update, protoAdapter);
            Internal.redactElements(builderNewBuilder.delete, protoAdapter);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DonationBatch donationBatch) {
            ProtoAdapter<BdIndexData> protoAdapter = BdIndexData.ADAPTER;
            int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(1, donationBatch.insert) + protoAdapter.asRepeated().encodedSizeWithTag(2, donationBatch.update) + protoAdapter.asRepeated().encodedSizeWithTag(3, donationBatch.delete);
            ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, donationBatch.delete_all) + protoAdapter2.encodedSizeWithTag(5, donationBatch.has_more) + ProtoAdapter.STRING.encodedSizeWithTag(6, donationBatch.extra) + donationBatch.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DonationBatch decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.insert.add(BdIndexData.ADAPTER.decode(protoReader));
                            break;
                        case 2:
                            builder.update.add(BdIndexData.ADAPTER.decode(protoReader));
                            break;
                        case 3:
                            builder.delete.add(BdIndexData.ADAPTER.decode(protoReader));
                            break;
                        case 4:
                            builder.delete_all(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 5:
                            builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 6:
                            builder.extra(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DonationBatch donationBatch) {
            ProtoAdapter<BdIndexData> protoAdapter = BdIndexData.ADAPTER;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, donationBatch.insert);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, donationBatch.update);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, donationBatch.delete);
            ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
            protoAdapter2.encodeWithTag(protoWriter, 4, donationBatch.delete_all);
            protoAdapter2.encodeWithTag(protoWriter, 5, donationBatch.has_more);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, donationBatch.extra);
            protoWriter.writeBytes(donationBatch.unknownFields());
        }
    }

    static {
        Boolean bool = Boolean.FALSE;
        DEFAULT_DELETE_ALL = bool;
        DEFAULT_HAS_MORE = bool;
    }

    public static final class Builder extends Message.Builder<DonationBatch, Builder> {
        public Boolean delete_all;
        public String extra;
        public Boolean has_more;
        public List<BdIndexData> insert;
        public List<BdIndexData> update = Internal.newMutableList();
        public List<BdIndexData> delete = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public DonationBatch build() {
            return new DonationBatch(this.insert, this.update, this.delete, this.delete_all, this.has_more, this.extra, buildUnknownFields());
        }

        public Builder() {
            this.insert = new ArrayList();
            this.insert = Internal.newMutableList();
            Boolean bool = Boolean.FALSE;
            this.delete_all = bool;
            this.has_more = bool;
            this.extra = "";
        }

        public Builder delete_all(Boolean bool) {
            this.delete_all = bool;
            return this;
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder delete(List<BdIndexData> list) {
            Internal.checkElementsNotNull(list);
            this.delete = list;
            return this;
        }

        public Builder insert(List<BdIndexData> list) {
            Internal.checkElementsNotNull(list);
            this.insert = list;
            return this;
        }

        public Builder update(List<BdIndexData> list) {
            Internal.checkElementsNotNull(list);
            this.update = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.insert = Internal.copyOf("insert", this.insert);
        builder.update = Internal.copyOf("update", this.update);
        builder.delete = Internal.copyOf("delete", this.delete);
        builder.delete_all = this.delete_all;
        builder.has_more = this.has_more;
        builder.extra = this.extra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = ((((((unknownFields().hashCode() * 37) + this.insert.hashCode()) * 37) + this.update.hashCode()) * 37) + this.delete.hashCode()) * 37;
            Boolean bool = this.delete_all;
            int iHashCode4 = 0;
            if (bool != null) {
                iHashCode = bool.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            Boolean bool2 = this.has_more;
            if (bool2 != null) {
                iHashCode2 = bool2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            String str = this.extra;
            if (str != null) {
                iHashCode4 = str.hashCode();
            }
            int i4 = i3 + iHashCode4;
            this.hashCode = i4;
            return i4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.insert.isEmpty()) {
            sb.append(", insert=");
            sb.append(this.insert);
        }
        if (!this.update.isEmpty()) {
            sb.append(", update=");
            sb.append(this.update);
        }
        if (!this.delete.isEmpty()) {
            sb.append(", delete=");
            sb.append(this.delete);
        }
        if (this.delete_all != null) {
            sb.append(", delete_all=");
            sb.append(this.delete_all);
        }
        if (this.has_more != null) {
            sb.append(", has_more=");
            sb.append(this.has_more);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.replace(0, 2, "DonationBatch{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DonationBatch)) {
            return false;
        }
        DonationBatch donationBatch = (DonationBatch) obj;
        if (unknownFields().equals(donationBatch.unknownFields()) && this.insert.equals(donationBatch.insert) && this.update.equals(donationBatch.update) && this.delete.equals(donationBatch.delete) && Internal.equals(this.delete_all, donationBatch.delete_all) && Internal.equals(this.has_more, donationBatch.has_more) && Internal.equals(this.extra, donationBatch.extra)) {
            return true;
        }
        return false;
    }

    public DonationBatch(List<BdIndexData> list, List<BdIndexData> list2, List<BdIndexData> list3, Boolean bool, Boolean bool2, String str) {
        this(list, list2, list3, bool, bool2, str, ByteString.EMPTY);
    }

    public DonationBatch(List<BdIndexData> list, List<BdIndexData> list2, List<BdIndexData> list3, Boolean bool, Boolean bool2, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.insert = Internal.immutableCopyOf("insert", list);
        this.update = Internal.immutableCopyOf("update", list2);
        this.delete = Internal.immutableCopyOf("delete", list3);
        this.delete_all = bool;
        this.has_more = bool2;
        this.extra = str;
    }
}
