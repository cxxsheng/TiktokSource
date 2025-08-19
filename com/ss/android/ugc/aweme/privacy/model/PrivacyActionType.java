package com.ss.android.ugc.aweme.privacy.model;

import X.C20723015wH;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.ugc.aweme.PrivacyFailInfoStruct;
import com.ss.ugc.aweme.PrivacyInfoStruct;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class PrivacyActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PrivacyActionType[] $VALUES;
    public static final PrivacyActionType DOWNLOAD;
    public static final PrivacyActionType DUET;

    public static EnumEntries<PrivacyActionType> getEntries() {
        return $ENTRIES;
    }

    public static PrivacyActionType[] values() {
        return (PrivacyActionType[]) $VALUES.clone();
    }

    public final String getMonitorType() {
        int i = C20723015wH.LIZ[ordinal()];
        if (i != 1) {
            if (i == 2) {
                return "duet";
            }
            throw new NoWhenBranchMatchedException();
        }
        return "Download";
    }

    static {
        PrivacyActionType privacyActionType = new PrivacyActionType("DOWNLOAD", 0);
        DOWNLOAD = privacyActionType;
        PrivacyActionType privacyActionType2 = new PrivacyActionType("DUET", 1);
        DUET = privacyActionType2;
        PrivacyActionType[] privacyActionTypeArr = {privacyActionType, privacyActionType2};
        $VALUES = privacyActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(privacyActionTypeArr);
    }

    public static PrivacyActionType valueOf(String str) {
        return (PrivacyActionType) Enum.valueOf(PrivacyActionType.class, str);
    }

    public final String getPermissionSnapshot(Aweme aweme) {
        String str;
        VideoControl videoControl;
        VideoControl videoControl2;
        PrivacyInfoStruct privacyInfoStruct;
        PrivacyFailInfoStruct privacyFailInfoStruct;
        VideoControl videoControl3;
        PrivacyInfoStruct privacyInfoStruct2;
        PrivacyFailInfoStruct privacyFailInfoStruct2;
        String str2;
        VideoControl videoControl4;
        VideoControl videoControl5;
        PrivacyInfoStruct privacyInfoStruct3;
        PrivacyFailInfoStruct privacyFailInfoStruct3;
        VideoControl videoControl6;
        PrivacyInfoStruct privacyInfoStruct4;
        PrivacyFailInfoStruct privacyFailInfoStruct4;
        int i = C20723015wH.LIZ[ordinal()];
        boolean z = false;
        Integer numValueOf = null;
        if (i != 1) {
            if (i == 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" reason:");
                if (aweme != null && (videoControl6 = aweme.getVideoControl()) != null && (privacyInfoStruct4 = videoControl6.duetInfo) != null && (privacyFailInfoStruct4 = privacyInfoStruct4.failInfo) != null) {
                    str2 = privacyFailInfoStruct4.reason;
                } else {
                    str2 = null;
                }
                sb.append(str2);
                sb.append(" code:");
                if (aweme != null && (videoControl5 = aweme.getVideoControl()) != null && (privacyInfoStruct3 = videoControl5.duetInfo) != null && (privacyFailInfoStruct3 = privacyInfoStruct3.failInfo) != null) {
                    numValueOf = Integer.valueOf(privacyFailInfoStruct3.code);
                }
                sb.append(numValueOf);
                sb.append(" isNull:");
                if (aweme == null || (videoControl4 = aweme.getVideoControl()) == null || videoControl4.duetInfo == null) {
                    z = true;
                }
                sb.append(z);
                return StringBuilderCache.release(sb);
            }
            throw new NoWhenBranchMatchedException();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" reason:");
        if (aweme != null && (videoControl3 = aweme.getVideoControl()) != null && (privacyInfoStruct2 = videoControl3.downloadInfo) != null && (privacyFailInfoStruct2 = privacyInfoStruct2.failInfo) != null) {
            str = privacyFailInfoStruct2.reason;
        } else {
            str = null;
        }
        sb2.append(str);
        sb2.append(" code:");
        if (aweme != null && (videoControl2 = aweme.getVideoControl()) != null && (privacyInfoStruct = videoControl2.downloadInfo) != null && (privacyFailInfoStruct = privacyInfoStruct.failInfo) != null) {
            numValueOf = Integer.valueOf(privacyFailInfoStruct.code);
        }
        sb2.append(numValueOf);
        sb2.append(" isNull:");
        if (aweme == null || (videoControl = aweme.getVideoControl()) == null || videoControl.downloadInfo == null) {
            z = true;
        }
        sb2.append(z);
        return StringBuilderCache.release(sb2);
    }

    public PrivacyActionType(String str, int i) {
    }
}
