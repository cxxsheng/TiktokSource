package com.ss.android.ugc.aweme.subtitle;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TriggerWord implements Serializable {

    @SerializedName("color")
    public final String color;

    @SerializedName("effect")
    public final String effect;

    @SerializedName("words")
    public final String words;

    private Object[] getObjects() {
        return new Object[]{this.color, this.effect, this.words};
    }

    public final TriggerWord copy(String color, String effect, String words) {
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(words, "words");
        return new TriggerWord(color, effect, words);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TriggerWord) {
            return CheckNpe.checkEqual(((TriggerWord) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TriggerWord:%s,%s,%s", getObjects());
    }

    public final String getColor() {
        return this.color;
    }

    public final String getEffect() {
        return this.effect;
    }

    public final String getWords() {
        return this.words;
    }

    public TriggerWord(String color, String effect, String words) {
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(words, "words");
        this.color = color;
        this.effect = effect;
        this.words = words;
    }
}
