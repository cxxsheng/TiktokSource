package com.ss.android.ugc.aweme.refactor.douyin.share;

import X.C0USZ;
import android.app.Activity;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SilentShareChannel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SilentShareChannel[] $VALUES;
    public static final C0USZ Companion = new Object() { // from class: X.0USZ
    };
    public final int iconRes;
    public final String key;
    public final String label;
    public final int saveType;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0USZ] */
    static {
        SilentShareChannel[] silentShareChannelArr = new SilentShareChannel[0];
        $VALUES = silentShareChannelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(silentShareChannelArr);
    }

    public static EnumEntries<SilentShareChannel> getEntries() {
        return $ENTRIES;
    }

    public final int getIconRes() {
        return this.iconRes;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getSaveType() {
        return this.saveType;
    }

    public static SilentShareChannel[] values() {
        return (SilentShareChannel[]) $VALUES.clone();
    }

    @JvmStatic
    public static final List<SilentShareChannel> supportChannels(Activity activity) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static SilentShareChannel valueOf(String str) {
        return (SilentShareChannel) Enum.valueOf(SilentShareChannel.class, str);
    }
}
