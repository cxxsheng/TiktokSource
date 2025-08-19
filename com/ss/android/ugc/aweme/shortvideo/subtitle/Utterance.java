package com.ss.android.ugc.aweme.shortvideo.subtitle;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class Utterance implements Serializable, Cloneable {

    @SerializedName("end_time")
    public int endTime;

    @SerializedName("start_time")
    public int startTime;

    @SerializedName("text")
    public String text;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.startTime), Integer.valueOf(this.endTime), this.text};
    }

    public final Utterance copy(int i, int i2, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new Utterance(i, i2, text);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Utterance) {
            return CheckNpe.checkEqual(((Utterance) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Utterance:%s,%s,%s", getObjects());
    }

    public final int getEndTime() {
        return this.endTime;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public final String getText() {
        return this.text;
    }

    public Utterance() {
        this(0, 0, "");
    }

    public Object clone() {
        return super.clone();
    }

    public final Utterance deepCopy() {
        return new Utterance(this.startTime, this.endTime, this.text);
    }

    public final void setEndTime(int i) {
        this.endTime = i;
    }

    public final void setStartTime(int i) {
        this.startTime = i;
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Utterance(StickerItemModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int i = item.startTime;
        int i2 = item.endTime;
        String text = item.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        this(i, i2, text);
    }

    public Utterance(int i, int i2, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.startTime = i;
        this.endTime = i2;
        this.text = text;
    }
}
