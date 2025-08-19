package com.ss.android.ugc.aweme.discover.mixfeed.components.header.avatar.model;

import X.C850710XIs;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class AvatarSize {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AvatarSize[] $VALUES;
    public static final AvatarSize SIZE_16;
    public static final AvatarSize SIZE_20;
    public static final AvatarSize SIZE_24;
    public static final AvatarSize SIZE_32;
    public static final AvatarSize SIZE_36;
    public static final AvatarSize SIZE_40;
    public static final AvatarSize SIZE_46;
    public static final AvatarSize SIZE_48;
    public static final AvatarSize SIZE_56;
    public static final AvatarSize SIZE_64;
    public final float size;

    public static EnumEntries<AvatarSize> getEntries() {
        return $ENTRIES;
    }

    public final float getSize() {
        return this.size;
    }

    public static AvatarSize[] values() {
        return (AvatarSize[]) $VALUES.clone();
    }

    static {
        AvatarSize avatarSize = new AvatarSize("SIZE_16", 0, C850710XIs.LIZIZ(16));
        SIZE_16 = avatarSize;
        AvatarSize avatarSize2 = new AvatarSize("SIZE_20", 1, C850710XIs.LIZIZ(20));
        SIZE_20 = avatarSize2;
        AvatarSize avatarSize3 = new AvatarSize("SIZE_24", 2, C850710XIs.LIZIZ(24));
        SIZE_24 = avatarSize3;
        AvatarSize avatarSize4 = new AvatarSize("SIZE_32", 3, C850710XIs.LIZIZ(32));
        SIZE_32 = avatarSize4;
        AvatarSize avatarSize5 = new AvatarSize("SIZE_36", 4, C850710XIs.LIZIZ(36));
        SIZE_36 = avatarSize5;
        AvatarSize avatarSize6 = new AvatarSize("SIZE_40", 5, UIUtils.sp2px(ApplicationHolder.getApplication(), 40));
        SIZE_40 = avatarSize6;
        AvatarSize avatarSize7 = new AvatarSize("SIZE_46", 6, C850710XIs.LIZIZ(46));
        SIZE_46 = avatarSize7;
        AvatarSize avatarSize8 = new AvatarSize("SIZE_48", 7, C850710XIs.LIZIZ(48));
        SIZE_48 = avatarSize8;
        AvatarSize avatarSize9 = new AvatarSize("SIZE_56", 8, C850710XIs.LIZIZ(56));
        SIZE_56 = avatarSize9;
        AvatarSize avatarSize10 = new AvatarSize("SIZE_64", 9, C850710XIs.LIZIZ(64));
        SIZE_64 = avatarSize10;
        AvatarSize[] avatarSizeArr = {avatarSize, avatarSize2, avatarSize3, avatarSize4, avatarSize5, avatarSize6, avatarSize7, avatarSize8, avatarSize9, avatarSize10};
        $VALUES = avatarSizeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(avatarSizeArr);
    }

    public static AvatarSize valueOf(String str) {
        return (AvatarSize) Enum.valueOf(AvatarSize.class, str);
    }

    public AvatarSize(String str, int i, float f) {
        this.size = f;
    }
}
