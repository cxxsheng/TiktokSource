package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class CollectTrends extends Message<CollectTrends, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("collect_effect_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public List<String> collectEffectId;

    @SerializedName("collect_music_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long collectMusicId;

    @SerializedName("collect_template_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public List<String> collectTemplateId;
    public static final Parcelable.Creator<CollectTrends> CREATOR = new C445510HSg(CollectTrends.class);
    public static final ProtoAdapter<CollectTrends> ADAPTER = new ProtoAdapter_CollectTrends();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.collectMusicId);
        parcel.writeStringList(this.collectEffectId);
        parcel.writeStringList(this.collectTemplateId);
    }

    public static final class ProtoAdapter_CollectTrends extends ProtoAdapter<CollectTrends> {
        public ProtoAdapter_CollectTrends() {
            super(FieldEncoding.LENGTH_DELIMITED, CollectTrends.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CollectTrends collectTrends) {
            int iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(collectTrends.collectMusicId));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.asRepeated().encodedSizeWithTag(2, collectTrends.collectEffectId) + protoAdapter.asRepeated().encodedSizeWithTag(3, collectTrends.collectTemplateId) + collectTrends.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CollectTrends decode(ProtoReader protoReader) {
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
                                builder.collect_template_id.add(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.collect_effect_id.add(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.collect_music_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CollectTrends collectTrends) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(collectTrends.collectMusicId));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, collectTrends.collectEffectId);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, collectTrends.collectTemplateId);
            protoWriter.writeBytes(collectTrends.unknownFields());
        }
    }

    public CollectTrends() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<CollectTrends, Builder> {
        public long collect_music_id;
        public List<String> collect_effect_id = Internal.newMutableList();
        public List<String> collect_template_id = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public CollectTrends build() {
            return new CollectTrends(Long.valueOf(this.collect_music_id), this.collect_effect_id, this.collect_template_id, buildUnknownFields());
        }

        public Builder collect_effect_id(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.collect_effect_id = list;
            return this;
        }

        public Builder collect_template_id(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.collect_template_id = list;
            return this;
        }

        public Builder collect_music_id(Long l) {
            if (l == null) {
                return this;
            }
            this.collect_music_id = l.longValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.collectMusicId), this.collectEffectId, this.collectTemplateId);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.collect_music_id = this.collectMusicId;
        builder.collect_effect_id = Internal.copyOf("collectEffectId", this.collectEffectId);
        builder.collect_template_id = Internal.copyOf("collectTemplateId", this.collectTemplateId);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", collect_music_id=");
        sb.append(this.collectMusicId);
        List<String> list = this.collectEffectId;
        if (list != null && !list.isEmpty()) {
            sb.append(", collect_effect_id=");
            sb.append(this.collectEffectId);
        }
        List<String> list2 = this.collectTemplateId;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", collect_template_id=");
            sb.append(this.collectTemplateId);
        }
        sb.replace(0, 2, "CollectTrends{");
        sb.append('}');
        return sb.toString();
    }

    public CollectTrends(Parcel parcel) {
        super(parcel);
        this.collectMusicId = parcel.readLong();
        this.collectEffectId = parcel.createStringArrayList();
        this.collectTemplateId = parcel.createStringArrayList();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CollectTrends)) {
            return false;
        }
        CollectTrends collectTrends = (CollectTrends) obj;
        if (unknownFields().equals(collectTrends.unknownFields()) && Internal.equals(Long.valueOf(this.collectMusicId), Long.valueOf(collectTrends.collectMusicId)) && Internal.equals(this.collectEffectId, collectTrends.collectEffectId) && Internal.equals(this.collectTemplateId, collectTrends.collectTemplateId)) {
            return true;
        }
        return false;
    }

    public CollectTrends(Long l, List<String> list, List<String> list2) {
        this(l, list, list2, ByteString.EMPTY);
    }

    public CollectTrends(Long l, List<String> list, List<String> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.collectMusicId = l.longValue();
        this.collectEffectId = Internal.immutableCopyOf("collectEffectId", list);
        this.collectTemplateId = Internal.immutableCopyOf("collectTemplateId", list2);
    }
}
