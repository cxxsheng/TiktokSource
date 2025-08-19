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
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class EditAwemeBarInfo extends Message<EditAwemeBarInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("bar_toast")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String barToast;

    @SerializedName("button_status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int buttonStatus;

    @SerializedName("button_toast")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String buttonToast;

    @SerializedName("edit_status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int editStatus;

    @SerializedName("has_modified_all")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public boolean hasModifiedAll;

    @SerializedName("modify_all_edit_success_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public long modifyAllEditSuccessTime;
    public static final Parcelable.Creator<EditAwemeBarInfo> CREATOR = new C445510HSg(EditAwemeBarInfo.class);
    public static final ProtoAdapter<EditAwemeBarInfo> ADAPTER = new ProtoAdapter_EditAwemeBarInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.buttonStatus);
        parcel.writeString(this.buttonToast);
        parcel.writeString(this.barToast);
        parcel.writeInt(this.editStatus);
        parcel.writeLong(this.modifyAllEditSuccessTime);
        parcel.writeByte(this.hasModifiedAll ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_EditAwemeBarInfo extends ProtoAdapter<EditAwemeBarInfo> {
        public ProtoAdapter_EditAwemeBarInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, EditAwemeBarInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EditAwemeBarInfo editAwemeBarInfo) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Integer.valueOf(editAwemeBarInfo.buttonStatus));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, editAwemeBarInfo.buttonToast) + protoAdapter2.encodedSizeWithTag(3, editAwemeBarInfo.barToast) + protoAdapter.encodedSizeWithTag(4, Integer.valueOf(editAwemeBarInfo.editStatus)) + ProtoAdapter.INT64.encodedSizeWithTag(5, Long.valueOf(editAwemeBarInfo.modifyAllEditSuccessTime)) + ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(editAwemeBarInfo.hasModifiedAll)) + editAwemeBarInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EditAwemeBarInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.button_status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.button_toast(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.bar_toast(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.edit_status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.modify_all_edit_success_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.has_modified_all(ProtoAdapter.BOOL.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, EditAwemeBarInfo editAwemeBarInfo) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(editAwemeBarInfo.buttonStatus));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 2, editAwemeBarInfo.buttonToast);
            protoAdapter2.encodeWithTag(protoWriter, 3, editAwemeBarInfo.barToast);
            protoAdapter.encodeWithTag(protoWriter, 4, Integer.valueOf(editAwemeBarInfo.editStatus));
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 5, Long.valueOf(editAwemeBarInfo.modifyAllEditSuccessTime));
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(editAwemeBarInfo.hasModifiedAll));
            protoWriter.writeBytes(editAwemeBarInfo.unknownFields());
        }
    }

    public EditAwemeBarInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<EditAwemeBarInfo, Builder> {
        public String bar_toast;
        public int button_status;
        public String button_toast;
        public int edit_status;
        public boolean has_modified_all;
        public long modify_all_edit_success_time;

        @Override // com.squareup.wire.Message.Builder
        public EditAwemeBarInfo build() {
            return new EditAwemeBarInfo(Integer.valueOf(this.button_status), this.button_toast, this.bar_toast, Integer.valueOf(this.edit_status), Long.valueOf(this.modify_all_edit_success_time), Boolean.valueOf(this.has_modified_all), buildUnknownFields());
        }

        public Builder bar_toast(String str) {
            this.bar_toast = str;
            return this;
        }

        public Builder button_toast(String str) {
            this.button_toast = str;
            return this;
        }

        public Builder button_status(Integer num) {
            if (num == null) {
                return this;
            }
            this.button_status = num.intValue();
            return this;
        }

        public Builder edit_status(Integer num) {
            if (num == null) {
                return this;
            }
            this.edit_status = num.intValue();
            return this;
        }

        public Builder has_modified_all(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.has_modified_all = bool.booleanValue();
            return this;
        }

        public Builder modify_all_edit_success_time(Long l) {
            if (l == null) {
                return this;
            }
            this.modify_all_edit_success_time = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.button_status = this.buttonStatus;
        builder.button_toast = this.buttonToast;
        builder.bar_toast = this.barToast;
        builder.edit_status = this.editStatus;
        builder.modify_all_edit_success_time = this.modifyAllEditSuccessTime;
        builder.has_modified_all = this.hasModifiedAll;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.buttonStatus), this.buttonToast, this.barToast, Integer.valueOf(this.editStatus), Long.valueOf(this.modifyAllEditSuccessTime), Boolean.valueOf(this.hasModifiedAll));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", button_status=");
        sb.append(this.buttonStatus);
        if (this.buttonToast != null) {
            sb.append(", button_toast=");
            sb.append(this.buttonToast);
        }
        if (this.barToast != null) {
            sb.append(", bar_toast=");
            sb.append(this.barToast);
        }
        sb.append(", edit_status=");
        sb.append(this.editStatus);
        sb.append(", modify_all_edit_success_time=");
        sb.append(this.modifyAllEditSuccessTime);
        sb.append(", has_modified_all=");
        sb.append(this.hasModifiedAll);
        sb.replace(0, 2, "EditAwemeBarInfo{");
        sb.append('}');
        return sb.toString();
    }

    public EditAwemeBarInfo(Parcel parcel) {
        boolean z;
        super(parcel);
        this.buttonStatus = parcel.readInt();
        this.buttonToast = parcel.readString();
        this.barToast = parcel.readString();
        this.editStatus = parcel.readInt();
        this.modifyAllEditSuccessTime = parcel.readLong();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasModifiedAll = z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EditAwemeBarInfo)) {
            return false;
        }
        EditAwemeBarInfo editAwemeBarInfo = (EditAwemeBarInfo) obj;
        if (unknownFields().equals(editAwemeBarInfo.unknownFields()) && Internal.equals(Integer.valueOf(this.buttonStatus), Integer.valueOf(editAwemeBarInfo.buttonStatus)) && Internal.equals(this.buttonToast, editAwemeBarInfo.buttonToast) && Internal.equals(this.barToast, editAwemeBarInfo.barToast) && Internal.equals(Integer.valueOf(this.editStatus), Integer.valueOf(editAwemeBarInfo.editStatus)) && Internal.equals(Long.valueOf(this.modifyAllEditSuccessTime), Long.valueOf(editAwemeBarInfo.modifyAllEditSuccessTime)) && Internal.equals(Boolean.valueOf(this.hasModifiedAll), Boolean.valueOf(editAwemeBarInfo.hasModifiedAll))) {
            return true;
        }
        return false;
    }

    public EditAwemeBarInfo(Integer num, String str, String str2, Integer num2, Long l, Boolean bool) {
        this(num, str, str2, num2, l, bool, ByteString.EMPTY);
    }

    public EditAwemeBarInfo(Integer num, String str, String str2, Integer num2, Long l, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.buttonStatus = num.intValue();
        this.buttonToast = str;
        this.barToast = str2;
        this.editStatus = num2.intValue();
        this.modifyAllEditSuccessTime = l.longValue();
        this.hasModifiedAll = bool.booleanValue();
    }
}
