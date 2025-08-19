package com.ss.android.ugc.aweme.bullet.transcode;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.bullet.transcode.ab.TranscodeTypeSignalSupport;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes43.dex */
public abstract class PageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PageType[] $VALUES;
    public static final PageType NORMAL;
    public static final PageType NOVEL;
    public static final PageType OTHER;
    public static final PageType UNKNOWN;
    public static final PageType VIDEO;

    public PageType() {
        throw null;
    }

    public static EnumEntries<PageType> getEntries() {
        return $ENTRIES;
    }

    public abstract String getStr();

    public abstract String getStrDebug();

    public final boolean getNotNormal() {
        if (this != NORMAL) {
            return true;
        }
        return false;
    }

    public final boolean getNotNovel() {
        if (this != NOVEL) {
            return true;
        }
        return false;
    }

    public final boolean getNotOther() {
        if (this != OTHER) {
            return true;
        }
        return false;
    }

    public final boolean getNotUnknown() {
        if (this != UNKNOWN) {
            return true;
        }
        return false;
    }

    public final boolean getNotVideo() {
        if (this != VIDEO) {
            return true;
        }
        return false;
    }

    public final boolean isNormal() {
        if (this == NORMAL) {
            return true;
        }
        return false;
    }

    public final boolean isNovel() {
        if (this == NOVEL) {
            return true;
        }
        return false;
    }

    public final boolean isOther() {
        if (this == OTHER) {
            return true;
        }
        return false;
    }

    public final boolean isUnknown() {
        if (this == UNKNOWN) {
            return true;
        }
        return false;
    }

    public final boolean isVideo() {
        if (this == VIDEO) {
            return true;
        }
        return false;
    }

    public static PageType[] values() {
        return (PageType[]) $VALUES.clone();
    }

    static {
        PageType pageType = new PageType("VIDEO", 0) { // from class: com.ss.android.ugc.aweme.bullet.transcode.PageType.VIDEO
            public final String str = UGCMonitor.TYPE_VIDEO;
            public final String strDebug = "影视";

            @Override // com.ss.android.ugc.aweme.bullet.transcode.PageType
            public String getStr() {
                return this.str;
            }

            @Override // com.ss.android.ugc.aweme.bullet.transcode.PageType
            public String getStrDebug() {
                return this.strDebug;
            }
        };
        VIDEO = pageType;
        PageType pageType2 = new PageType("NOVEL", 1) { // from class: com.ss.android.ugc.aweme.bullet.transcode.PageType.NOVEL
            public final String str = "novel";
            public final String strDebug;

            @Override // com.ss.android.ugc.aweme.bullet.transcode.PageType
            public String getStr() {
                return this.str;
            }

            @Override // com.ss.android.ugc.aweme.bullet.transcode.PageType
            public String getStrDebug() {
                return this.strDebug;
            }

            {
                String str;
                if (TranscodeTypeSignalSupport.LIZ()) {
                    str = "小说";
                } else {
                    str = "小说/普通";
                }
                this.strDebug = str;
            }
        };
        NOVEL = pageType2;
        PageType pageType3 = new PageType("NORMAL", 2) { // from class: com.ss.android.ugc.aweme.bullet.transcode.PageType.NORMAL
            public final String str = LiveAudienceAvatarConfig.DEFAULT;
            public final String strDebug;

            @Override // com.ss.android.ugc.aweme.bullet.transcode.PageType
            public String getStr() {
                return this.str;
            }

            @Override // com.ss.android.ugc.aweme.bullet.transcode.PageType
            public String getStrDebug() {
                return this.strDebug;
            }

            {
                String str;
                if (TranscodeTypeSignalSupport.LIZ()) {
                    str = "普通";
                } else {
                    str = "小说/普通";
                }
                this.strDebug = str;
            }
        };
        NORMAL = pageType3;
        PageType pageType4 = new PageType("OTHER", 3) { // from class: com.ss.android.ugc.aweme.bullet.transcode.PageType.OTHER
            public final String str = "other";
            public final String strDebug;

            @Override // com.ss.android.ugc.aweme.bullet.transcode.PageType
            public String getStr() {
                return this.str;
            }

            @Override // com.ss.android.ugc.aweme.bullet.transcode.PageType
            public String getStrDebug() {
                return this.strDebug;
            }

            {
                String str;
                if (TranscodeTypeSignalSupport.LIZ()) {
                    str = "普通";
                } else {
                    str = "小说/普通";
                }
                this.strDebug = str;
            }
        };
        OTHER = pageType4;
        PageType pageType5 = new PageType("UNKNOWN", 4) { // from class: com.ss.android.ugc.aweme.bullet.transcode.PageType.UNKNOWN
            public final String str = "unknown";
            public final String strDebug = "未知";

            @Override // com.ss.android.ugc.aweme.bullet.transcode.PageType
            public String getStr() {
                return this.str;
            }

            @Override // com.ss.android.ugc.aweme.bullet.transcode.PageType
            public String getStrDebug() {
                return this.strDebug;
            }
        };
        UNKNOWN = pageType5;
        PageType[] pageTypeArr = {pageType, pageType2, pageType3, pageType4, pageType5};
        $VALUES = pageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pageTypeArr);
    }

    public static PageType valueOf(String str) {
        return (PageType) Enum.valueOf(PageType.class, str);
    }

    public PageType(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
    }
}
