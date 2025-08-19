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
public final class InteractSubBar extends Message<InteractSubBar, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("btns")
    @WireField(adapter = "com.ss.ugc.aweme.InteractSubBarBtn#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public List<InteractSubBarBtn> btns;

    @SerializedName("contents")
    @WireField(adapter = "com.ss.ugc.aweme.InteractSubBarContent#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<InteractSubBarContent> contents;
    public static final Parcelable.Creator<InteractSubBar> CREATOR = new C445510HSg(InteractSubBar.class);
    public static final ProtoAdapter<InteractSubBar> ADAPTER = new ProtoAdapter_InteractSubBar();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.contents);
        parcel.writeTypedList(this.btns);
    }

    public static final class ProtoAdapter_InteractSubBar extends ProtoAdapter<InteractSubBar> {
        public ProtoAdapter_InteractSubBar() {
            super(FieldEncoding.LENGTH_DELIMITED, InteractSubBar.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(InteractSubBar interactSubBar) {
            return InteractSubBarContent.ADAPTER.asRepeated().encodedSizeWithTag(1, interactSubBar.contents) + InteractSubBarBtn.ADAPTER.asRepeated().encodedSizeWithTag(2, interactSubBar.btns) + interactSubBar.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public InteractSubBar decode(ProtoReader protoReader) {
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
                            builder.btns.add(InteractSubBarBtn.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.contents.add(InteractSubBarContent.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, InteractSubBar interactSubBar) {
            InteractSubBarContent.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, interactSubBar.contents);
            InteractSubBarBtn.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, interactSubBar.btns);
            protoWriter.writeBytes(interactSubBar.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<InteractSubBar, Builder> {
        public List<InteractSubBarContent> contents = Internal.newMutableList();
        public List<InteractSubBarBtn> btns = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public InteractSubBar build() {
            return new InteractSubBar(this.contents, this.btns, buildUnknownFields());
        }

        public Builder btns(List<InteractSubBarBtn> list) {
            Internal.checkElementsNotNull(list);
            this.btns = list;
            return this;
        }

        public Builder contents(List<InteractSubBarContent> list) {
            Internal.checkElementsNotNull(list);
            this.contents = list;
            return this;
        }
    }

    public InteractSubBar() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.contents, this.btns);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.contents = Internal.copyOf("contents", this.contents);
        builder.btns = Internal.copyOf("btns", this.btns);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<InteractSubBarContent> list = this.contents;
        if (list != null && !list.isEmpty()) {
            sb.append(", contents=");
            sb.append(this.contents);
        }
        List<InteractSubBarBtn> list2 = this.btns;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", btns=");
            sb.append(this.btns);
        }
        sb.replace(0, 2, "InteractSubBar{");
        sb.append('}');
        return sb.toString();
    }

    public InteractSubBar(Parcel parcel) {
        super(parcel);
        this.contents = parcel.createTypedArrayList(InteractSubBarContent.CREATOR);
        this.btns = parcel.createTypedArrayList(InteractSubBarBtn.CREATOR);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InteractSubBar)) {
            return false;
        }
        InteractSubBar interactSubBar = (InteractSubBar) obj;
        if (unknownFields().equals(interactSubBar.unknownFields()) && Internal.equals(this.contents, interactSubBar.contents) && Internal.equals(this.btns, interactSubBar.btns)) {
            return true;
        }
        return false;
    }

    public InteractSubBar(List<InteractSubBarContent> list, List<InteractSubBarBtn> list2) {
        this(list, list2, ByteString.EMPTY);
    }

    public InteractSubBar(List<InteractSubBarContent> list, List<InteractSubBarBtn> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.contents = Internal.immutableCopyOf("contents", list);
        this.btns = Internal.immutableCopyOf("btns", list2);
    }
}
