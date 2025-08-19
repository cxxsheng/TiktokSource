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
public final class VideoSafetyControl extends Message<VideoSafetyControl, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("need_play_check")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean needPlayCheck;

    @SerializedName("potential_risk_level")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int potentialRiskLevel;
    public static final Parcelable.Creator<VideoSafetyControl> CREATOR = new C445510HSg(VideoSafetyControl.class);
    public static final ProtoAdapter<VideoSafetyControl> ADAPTER = new ProtoAdapter_VideoSafetyControl();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.needPlayCheck ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.potentialRiskLevel);
    }

    public static final class ProtoAdapter_VideoSafetyControl extends ProtoAdapter<VideoSafetyControl> {
        public ProtoAdapter_VideoSafetyControl() {
            super(FieldEncoding.LENGTH_DELIMITED, VideoSafetyControl.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(VideoSafetyControl videoSafetyControl) {
            return ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(videoSafetyControl.needPlayCheck)) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(videoSafetyControl.potentialRiskLevel)) + videoSafetyControl.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public VideoSafetyControl decode(ProtoReader protoReader) {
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
                            builder.potential_risk_level(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.need_play_check(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, VideoSafetyControl videoSafetyControl) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(videoSafetyControl.needPlayCheck));
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(videoSafetyControl.potentialRiskLevel));
            protoWriter.writeBytes(videoSafetyControl.unknownFields());
        }
    }

    public VideoSafetyControl() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<VideoSafetyControl, Builder> {
        public boolean need_play_check;
        public int potential_risk_level;

        @Override // com.squareup.wire.Message.Builder
        public VideoSafetyControl build() {
            return new VideoSafetyControl(Boolean.valueOf(this.need_play_check), Integer.valueOf(this.potential_risk_level), buildUnknownFields());
        }

        public Builder need_play_check(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.need_play_check = bool.booleanValue();
            return this;
        }

        public Builder potential_risk_level(Integer num) {
            if (num == null) {
                return this;
            }
            this.potential_risk_level = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.need_play_check = this.needPlayCheck;
        builder.potential_risk_level = this.potentialRiskLevel;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.needPlayCheck), Integer.valueOf(this.potentialRiskLevel));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", need_play_check=");
        sb.append(this.needPlayCheck);
        sb.append(", potential_risk_level=");
        sb.append(this.potentialRiskLevel);
        sb.replace(0, 2, "VideoSafetyControl{");
        sb.append('}');
        return sb.toString();
    }

    public VideoSafetyControl(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.needPlayCheck = z;
        this.potentialRiskLevel = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VideoSafetyControl)) {
            return false;
        }
        VideoSafetyControl videoSafetyControl = (VideoSafetyControl) obj;
        if (unknownFields().equals(videoSafetyControl.unknownFields()) && Internal.equals(Boolean.valueOf(this.needPlayCheck), Boolean.valueOf(videoSafetyControl.needPlayCheck)) && Internal.equals(Integer.valueOf(this.potentialRiskLevel), Integer.valueOf(videoSafetyControl.potentialRiskLevel))) {
            return true;
        }
        return false;
    }

    public VideoSafetyControl(Boolean bool, Integer num) {
        this(bool, num, ByteString.EMPTY);
    }

    public VideoSafetyControl(Boolean bool, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.needPlayCheck = bool.booleanValue();
        this.potentialRiskLevel = num.intValue();
    }
}
