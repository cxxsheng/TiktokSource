package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.ss.android.ugc.parcel.runtime.AutoParcelManager;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class AntiAddictionMask implements Serializable, Parcelable {
    public static final Parcelable.Creator<AntiAddictionMask> CREATOR = new C445510HSg(AntiAddictionMask.class);
    public final int animationLoopPoint;
    public final long countdownDuration;
    public final boolean countdownVisible;
    public final boolean isUserRule;
    public final Object originalUxStyle;
    public final Pair<String, View.OnClickListener> primaryButton;
    public final String relaxType;
    public final long releaseTimeMillis;
    public final int remindType;
    public final int rule;
    public final Pair<String, View.OnClickListener> secondaryButton;
    public final String subtitle;
    public final String title;
    public final AntiAddictionMaskType type;

    public AntiAddictionMask(Parcel parcel) {
        this.originalUxStyle = AutoParcelManager.getInstance().LIZIZ(parcel);
        this.type = (AntiAddictionMaskType) parcel.readParcelable(AntiAddictionMaskType.class.getClassLoader());
        this.isUserRule = parcel.readByte() != 0;
        this.remindType = parcel.readInt();
        this.rule = parcel.readInt();
        this.relaxType = parcel.readString();
        this.title = parcel.readString();
        this.subtitle = parcel.readString();
        this.primaryButton = (Pair) AutoParcelManager.getInstance().LIZIZ(parcel);
        this.secondaryButton = (Pair) AutoParcelManager.getInstance().LIZIZ(parcel);
        this.releaseTimeMillis = parcel.readLong();
        this.countdownDuration = parcel.readLong();
        this.countdownVisible = parcel.readByte() != 0;
        this.animationLoopPoint = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AutoParcelManager autoParcelManager = AutoParcelManager.getInstance();
        Object obj = this.originalUxStyle;
        autoParcelManager.getClass();
        AutoParcelManager.LIZJ(obj, i, parcel);
        parcel.writeParcelable(this.type, i);
        parcel.writeByte(this.isUserRule ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.remindType);
        parcel.writeInt(this.rule);
        parcel.writeString(this.relaxType);
        parcel.writeString(this.title);
        parcel.writeString(this.subtitle);
        AutoParcelManager autoParcelManager2 = AutoParcelManager.getInstance();
        Pair<String, View.OnClickListener> pair = this.primaryButton;
        autoParcelManager2.getClass();
        AutoParcelManager.LIZJ(pair, i, parcel);
        AutoParcelManager autoParcelManager3 = AutoParcelManager.getInstance();
        Pair<String, View.OnClickListener> pair2 = this.secondaryButton;
        autoParcelManager3.getClass();
        AutoParcelManager.LIZJ(pair2, i, parcel);
        parcel.writeLong(this.releaseTimeMillis);
        parcel.writeLong(this.countdownDuration);
        parcel.writeByte(this.countdownVisible ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.animationLoopPoint);
    }

    public final int getAnimationLoopPoint() {
        return this.animationLoopPoint;
    }

    public final long getCountdownDuration() {
        return this.countdownDuration;
    }

    public final boolean getCountdownVisible() {
        return this.countdownVisible;
    }

    public final Object getOriginalUxStyle() {
        return this.originalUxStyle;
    }

    public final Pair<String, View.OnClickListener> getPrimaryButton() {
        return this.primaryButton;
    }

    public final String getRelaxType() {
        return this.relaxType;
    }

    public final long getReleaseTimeMillis() {
        return this.releaseTimeMillis;
    }

    public final int getRemindType() {
        return this.remindType;
    }

    public final int getRule() {
        return this.rule;
    }

    public final Pair<String, View.OnClickListener> getSecondaryButton() {
        return this.secondaryButton;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final AntiAddictionMaskType getType() {
        return this.type;
    }

    public final boolean isUserRule() {
        return this.isUserRule;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AntiAddictionMaskType implements Parcelable {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AntiAddictionMaskType[] $VALUES;
        public static final Parcelable.Creator<AntiAddictionMaskType> CREATOR = new C445510HSg(AntiAddictionMaskType.class);
        public static final AntiAddictionMaskType REMIND_BLOCK;
        public static final AntiAddictionMaskType REMIND_STYLE_1;
        public static final AntiAddictionMaskType REMIND_STYLE_2;

        public AntiAddictionMaskType(Parcel parcel) {
        }

        public static EnumEntries<AntiAddictionMaskType> getEntries() {
            return $ENTRIES;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
        }

        public static AntiAddictionMaskType[] values() {
            return (AntiAddictionMaskType[]) $VALUES.clone();
        }

        static {
            AntiAddictionMaskType antiAddictionMaskType = new AntiAddictionMaskType("REMIND_STYLE_1", 0);
            REMIND_STYLE_1 = antiAddictionMaskType;
            AntiAddictionMaskType antiAddictionMaskType2 = new AntiAddictionMaskType("REMIND_STYLE_2", 1);
            REMIND_STYLE_2 = antiAddictionMaskType2;
            AntiAddictionMaskType antiAddictionMaskType3 = new AntiAddictionMaskType("REMIND_BLOCK", 2);
            REMIND_BLOCK = antiAddictionMaskType3;
            AntiAddictionMaskType[] antiAddictionMaskTypeArr = {antiAddictionMaskType, antiAddictionMaskType2, antiAddictionMaskType3};
            $VALUES = antiAddictionMaskTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(antiAddictionMaskTypeArr);
        }

        public static AntiAddictionMaskType valueOf(String str) {
            return (AntiAddictionMaskType) Enum.valueOf(AntiAddictionMaskType.class, str);
        }

        public AntiAddictionMaskType(String str, int i) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AntiAddictionMask(Object originalUxStyle, AntiAddictionMaskType type, boolean z, int i, int i2, String str, String title, String subtitle, Pair<String, ? extends View.OnClickListener> primaryButton, Pair<String, ? extends View.OnClickListener> secondaryButton, long j, long j2, boolean z2, int i3) {
        Intrinsics.checkNotNullParameter(originalUxStyle, "originalUxStyle");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(primaryButton, "primaryButton");
        Intrinsics.checkNotNullParameter(secondaryButton, "secondaryButton");
        this.originalUxStyle = originalUxStyle;
        this.type = type;
        this.isUserRule = z;
        this.remindType = i;
        this.rule = i2;
        this.relaxType = str;
        this.title = title;
        this.subtitle = subtitle;
        this.primaryButton = primaryButton;
        this.secondaryButton = secondaryButton;
        this.releaseTimeMillis = j;
        this.countdownDuration = j2;
        this.countdownVisible = z2;
        this.animationLoopPoint = i3;
    }
}
