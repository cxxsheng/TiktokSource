package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class VisualSpeechSentence implements Serializable, Parcelable {
    public static final Parcelable.Creator<VisualSpeechSentence> CREATOR = new C445510HSg(VisualSpeechSentence.class);
    public int endIndex;

    @SerializedName("end_time")
    public final long endTime;
    public VisualSpeechParagraph paragraph;
    public int startIndex;

    @SerializedName("start_time")
    public final long startTime;

    @SerializedName("text")
    public final String text;

    @SerializedName("text_extras")
    public final List<TextExtraStruct> textExtras;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.startTime);
        parcel.writeLong(this.endTime);
        parcel.writeString(this.text);
        parcel.writeTypedList(this.textExtras);
        parcel.writeInt(this.startIndex);
        parcel.writeInt(this.endIndex);
        parcel.writeParcelable(this.paragraph, i);
    }

    public VisualSpeechSentence() {
    }

    public final int getEndIndex() {
        return this.endIndex;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final VisualSpeechParagraph getParagraph() {
        return this.paragraph;
    }

    public final int getStartIndex() {
        return this.startIndex;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final String getText() {
        return this.text;
    }

    public final List<TextExtraStruct> getTextExtras() {
        return this.textExtras;
    }

    public final int length() {
        String str = this.text;
        if (str != null && str.length() != 0) {
            return this.text.length();
        }
        return this.endIndex - this.startIndex;
    }

    public int hashCode() {
        int iHashCode;
        long j = this.startTime;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.endTime;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        String str = this.text;
        int iHashCode2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i3 = (i2 + iHashCode) * 31;
        List<TextExtraStruct> list = this.textExtras;
        if (list != null) {
            iHashCode2 = list.hashCode();
        }
        return i3 + iHashCode2;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisualSpeechSentence(startTime=");
        sb.append(this.startTime);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", textExtras=");
        sb.append(this.textExtras);
        sb.append(", startIndex=");
        sb.append(this.startIndex);
        sb.append(", endIndex=");
        sb.append(this.endIndex);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setEndIndex(int i) {
        this.endIndex = i;
    }

    public final void setParagraph(VisualSpeechParagraph visualSpeechParagraph) {
        this.paragraph = visualSpeechParagraph;
    }

    public final void setStartIndex(int i) {
        this.startIndex = i;
    }

    public VisualSpeechSentence(Parcel parcel) {
        this.startTime = parcel.readLong();
        this.endTime = parcel.readLong();
        this.text = parcel.readString();
        this.textExtras = parcel.createTypedArrayList(TextExtraStruct.CREATOR);
        this.startIndex = parcel.readInt();
        this.endIndex = parcel.readInt();
        this.paragraph = (VisualSpeechParagraph) parcel.readParcelable(VisualSpeechParagraph.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(VisualSpeechSentence.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.VisualSpeechSentence");
        VisualSpeechSentence visualSpeechSentence = (VisualSpeechSentence) obj;
        if (this.startTime == visualSpeechSentence.startTime && this.endTime == visualSpeechSentence.endTime && Intrinsics.areEqual(this.text, visualSpeechSentence.text) && Intrinsics.areEqual(this.textExtras, visualSpeechSentence.textExtras)) {
            return true;
        }
        return false;
    }
}
