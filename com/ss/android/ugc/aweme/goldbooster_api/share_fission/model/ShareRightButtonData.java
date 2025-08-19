package com.ss.android.ugc.aweme.goldbooster_api.share_fission.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ShareRightButtonData {
    public final CharSequence LIZ;
    public final boolean LIZIZ;
    public final IconType LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ShareRightButtonData) {
            return CheckNpe.checkEqual(((ShareRightButtonData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShareRightButtonData:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class IconType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ IconType[] $VALUES;
        public static final IconType RED_PACKET_ICON;
        public static final IconType SHARE_ICON;

        public static EnumEntries<IconType> getEntries() {
            return $ENTRIES;
        }

        public static IconType[] values() {
            return (IconType[]) $VALUES.clone();
        }

        static {
            IconType iconType = new IconType("RED_PACKET_ICON", 0);
            RED_PACKET_ICON = iconType;
            IconType iconType2 = new IconType("SHARE_ICON", 1);
            SHARE_ICON = iconType2;
            IconType[] iconTypeArr = {iconType, iconType2};
            $VALUES = iconTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(iconTypeArr);
        }

        public static IconType valueOf(String str) {
            return (IconType) Enum.valueOf(IconType.class, str);
        }

        public IconType(String str, int i) {
        }
    }

    public ShareRightButtonData() {
        this("", false, IconType.SHARE_ICON);
    }

    public ShareRightButtonData(CharSequence shareAwardText, boolean z, IconType iconType) {
        Intrinsics.checkNotNullParameter(shareAwardText, "shareAwardText");
        Intrinsics.checkNotNullParameter(iconType, "iconType");
        this.LIZ = shareAwardText;
        this.LIZIZ = z;
        this.LIZJ = iconType;
    }
}
