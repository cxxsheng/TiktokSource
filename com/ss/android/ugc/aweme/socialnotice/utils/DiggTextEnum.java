package com.ss.android.ugc.aweme.socialnotice.utils;

import X.C21629519e6;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.socialnotice.bean.DiggNotice;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public abstract class DiggTextEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DiggTextEnum[] $VALUES;
    public static final DiggTextEnum COMMENT;
    public static final DiggTextEnum DIGG_AVATAR;
    public static final DiggTextEnum DIGG_BIRTHDAY;
    public static final DiggTextEnum DIGG_CLOSE_FRIENDS_MOMENT;
    public static final DiggTextEnum DIGG_COLOR_EMOTION;
    public static final DiggTextEnum DIGG_COMMENT_FOLLOWER;
    public static final DiggTextEnum DIGG_DANMAKU;
    public static final DiggTextEnum DIGG_FORWARD;
    public static final DiggTextEnum DIGG_FORWARD_COMMENT;
    public static final DiggTextEnum DIGG_IM_SHARE_AWEME;
    public static final DiggTextEnum DIGG_MENTION;
    public static final DiggTextEnum DIGG_MERGE_AWEME;
    public static final DiggTextEnum DIGG_MOMENT_PFP_LOCATION;
    public static final DiggTextEnum DIGG_MOMENT_PFP_PIC;
    public static final DiggTextEnum DIGG_NOTES;
    public static final DiggTextEnum DIGG_PROFILE;
    public static final DiggTextEnum STORY;
    public final int type;

    public DiggTextEnum() {
        throw null;
    }

    public static EnumEntries<DiggTextEnum> getEntries() {
        return $ENTRIES;
    }

    public abstract String getDesc(int i, DiggNotice diggNotice);

    public abstract String getSessionDesc(int i, DiggNotice diggNotice);

    public final int getType() {
        return this.type;
    }

    public static DiggTextEnum[] values() {
        return (DiggTextEnum[]) $VALUES.clone();
    }

    static {
        DiggTextEnum diggTextEnum = new DiggTextEnum("DIGG_BIRTHDAY", 0) { // from class: com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum.DIGG_BIRTHDAY
            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getSessionDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                return "";
            }

            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                if (i == 1) {
                    String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1143a0);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    return string;
                }
                return "";
            }
        };
        DIGG_BIRTHDAY = diggTextEnum;
        DiggTextEnum diggTextEnum2 = new DiggTextEnum("STORY", 1) { // from class: com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum.STORY
            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getSessionDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                return "";
            }

            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                if (i == 1) {
                    String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1143b5);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    return string;
                }
                String string2 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1143ac, Integer.valueOf(i));
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            }
        };
        STORY = diggTextEnum2;
        DiggTextEnum diggTextEnum3 = new DiggTextEnum("COMMENT", 2) { // from class: com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum.COMMENT
            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getSessionDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                if (i == 1) {
                    String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1143af);
                    Intrinsics.checkNotNull(string);
                    return string;
                }
                String string2 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1143ab, Integer.valueOf(i));
                Intrinsics.checkNotNull(string2);
                return string2;
            }

            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getDesc(int i, DiggNotice notice) {
                String string;
                Intrinsics.checkNotNullParameter(notice, "notice");
                if (notice.getVsNoticeDetail() != null) {
                    string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1143ad);
                } else {
                    string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1143af);
                }
                Intrinsics.checkNotNull(string);
                if (i != 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1163b6, Integer.valueOf(i)));
                    sb.append(string);
                    return StringBuilderCache.release(sb);
                }
                return string;
            }
        };
        COMMENT = diggTextEnum3;
        DiggTextEnum diggTextEnum4 = new DiggTextEnum("DIGG_FORWARD_COMMENT", 3) { // from class: com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum.DIGG_FORWARD_COMMENT
            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getSessionDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                if (i == 1) {
                    String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1143af);
                    Intrinsics.checkNotNull(string);
                    return string;
                }
                String string2 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1143ab, Integer.valueOf(i));
                Intrinsics.checkNotNull(string2);
                return string2;
            }

            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getDesc(int i, DiggNotice notice) {
                String string;
                Intrinsics.checkNotNullParameter(notice, "notice");
                if (notice.getVsNoticeDetail() != null) {
                    string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1143ad);
                } else {
                    string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1143af);
                }
                Intrinsics.checkNotNull(string);
                if (i != 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1163b6, Integer.valueOf(i)));
                    sb.append(string);
                    return StringBuilderCache.release(sb);
                }
                return string;
            }
        };
        DIGG_FORWARD_COMMENT = diggTextEnum4;
        DiggTextEnum diggTextEnum5 = new DiggTextEnum("DIGG_COMMENT_FOLLOWER", 4) { // from class: com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum.DIGG_COMMENT_FOLLOWER
            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getSessionDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                if (i == 1) {
                    String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1143af);
                    Intrinsics.checkNotNull(string);
                    return string;
                }
                String string2 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1143a2, Integer.valueOf(i));
                Intrinsics.checkNotNull(string2);
                return string2;
            }

            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getDesc(int i, DiggNotice notice) {
                String string;
                Intrinsics.checkNotNullParameter(notice, "notice");
                if (notice.getVsNoticeDetail() != null) {
                    string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1143ad);
                } else {
                    string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1143af);
                }
                Intrinsics.checkNotNull(string);
                if (i != 1) {
                    String string2 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1143a2, Integer.valueOf(i));
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    return string2;
                }
                return string;
            }
        };
        DIGG_COMMENT_FOLLOWER = diggTextEnum5;
        DiggTextEnum diggTextEnum6 = new DiggTextEnum("DIGG_FORWARD", 5) { // from class: com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum.DIGG_FORWARD
            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getSessionDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                return getDesc(i, notice);
            }

            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11763d);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
        };
        DIGG_FORWARD = diggTextEnum6;
        DiggTextEnum diggTextEnum7 = new DiggTextEnum("DIGG_CLOSE_FRIENDS_MOMENT", 6) { // from class: com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum.DIGG_CLOSE_FRIENDS_MOMENT
            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getSessionDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                return getDesc(i, notice);
            }

            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                new Bundle().putString(Scene.SCENE_SERVICE, "notice");
                if (i == 1) {
                    BrandService brandService = BrandService.INSTANCE;
                    brandService.getClass();
                    return brandService.getString(R.string.__res_0x7f112494, BrandService.LIZIZ);
                }
                BrandService brandService2 = BrandService.INSTANCE;
                brandService2.getClass();
                return brandService2.getString(R.string.__res_0x7f110b70, BrandService.LIZIZ);
            }
        };
        DIGG_CLOSE_FRIENDS_MOMENT = diggTextEnum7;
        DiggTextEnum diggTextEnum8 = new DiggTextEnum("DIGG_AVATAR", 7) { // from class: com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum.DIGG_AVATAR
            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getSessionDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                return getDesc(i, notice);
            }

            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                if (i == 1) {
                    String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f110b5b);
                    Intrinsics.checkNotNull(string);
                    return string;
                }
                String string2 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f110b6d, Integer.valueOf(i));
                Intrinsics.checkNotNull(string2);
                return string2;
            }
        };
        DIGG_AVATAR = diggTextEnum8;
        DiggTextEnum diggTextEnum9 = new DiggTextEnum("DIGG_COLOR_EMOTION", 8) { // from class: com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum.DIGG_COLOR_EMOTION
            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                String content = notice.getContent();
                if (content == null) {
                    return "";
                }
                return content;
            }

            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getSessionDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                return getDesc(i, notice);
            }
        };
        DIGG_COLOR_EMOTION = diggTextEnum9;
        DiggTextEnum diggTextEnum10 = new DiggTextEnum("DIGG_PROFILE", 9) { // from class: com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum.DIGG_PROFILE
            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                String content = notice.getContent();
                if (content == null) {
                    return "";
                }
                return content;
            }

            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getSessionDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                return getDesc(i, notice);
            }
        };
        DIGG_PROFILE = diggTextEnum10;
        DiggTextEnum diggTextEnum11 = new DiggTextEnum("DIGG_MENTION", 10) { // from class: com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum.DIGG_MENTION
            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getSessionDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                return getDesc(i, notice);
            }

            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                if (i == 1) {
                    String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f110b5d);
                    Intrinsics.checkNotNull(string);
                    return string;
                }
                String string2 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f110b6f, Integer.valueOf(i));
                Intrinsics.checkNotNull(string2);
                return string2;
            }
        };
        DIGG_MENTION = diggTextEnum11;
        DiggTextEnum diggTextEnum12 = new DiggTextEnum("DIGG_DANMAKU", 11) { // from class: com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum.DIGG_DANMAKU
            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getSessionDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                return getDesc(i, notice);
            }

            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                if (i == 1) {
                    String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f110b5c);
                    Intrinsics.checkNotNull(string);
                    return string;
                }
                String string2 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f110b6e, Integer.valueOf(i));
                Intrinsics.checkNotNull(string2);
                return string2;
            }
        };
        DIGG_DANMAKU = diggTextEnum12;
        DiggTextEnum diggTextEnum13 = new DiggTextEnum("DIGG_IM_SHARE_AWEME", 12) { // from class: com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum.DIGG_IM_SHARE_AWEME
            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getSessionDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                return getDesc(i, notice);
            }

            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                Aweme aweme = notice.getAweme();
                if (i != 1) {
                    return "";
                }
                if (aweme != null && aweme.isStory()) {
                    return BrandService.INSTANCE.getString(R.string.__res_0x7f1143b3);
                }
                PhotosService photosService = PhotosService.LIZIZ;
                if (photosService.LJJJ().isSlides(aweme)) {
                    String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1143b2);
                    Intrinsics.checkNotNull(string);
                    return string;
                }
                if (aweme != null && AwemeUtilKt.isFromNotes(aweme) && !photosService.LJJJ().isNoteRemoveExperimentEnable()) {
                    String string2 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1143b1);
                    Intrinsics.checkNotNull(string2);
                    return string2;
                }
                if (C21629519e6.LJJJIL(aweme)) {
                    String string3 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1143b0);
                    Intrinsics.checkNotNull(string3);
                    return string3;
                }
                String string4 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1143b4);
                Intrinsics.checkNotNull(string4);
                return string4;
            }
        };
        DIGG_IM_SHARE_AWEME = diggTextEnum13;
        DiggTextEnum diggTextEnum14 = new DiggTextEnum("DIGG_MOMENT_PFP_PIC", 13) { // from class: com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum.DIGG_MOMENT_PFP_PIC
            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getSessionDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                return getDesc(i, notice);
            }

            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                if (i == 1) {
                    String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f110b2e);
                    Intrinsics.checkNotNull(string);
                    return string;
                }
                String string2 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f110b72, Integer.valueOf(i));
                Intrinsics.checkNotNull(string2);
                return string2;
            }
        };
        DIGG_MOMENT_PFP_PIC = diggTextEnum14;
        DiggTextEnum diggTextEnum15 = new DiggTextEnum("DIGG_MOMENT_PFP_LOCATION", 14) { // from class: com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum.DIGG_MOMENT_PFP_LOCATION
            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getSessionDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                return getDesc(i, notice);
            }

            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                if (i == 1) {
                    String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f110b2d);
                    Intrinsics.checkNotNull(string);
                    return string;
                }
                String string2 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f110b71, Integer.valueOf(i));
                Intrinsics.checkNotNull(string2);
                return string2;
            }
        };
        DIGG_MOMENT_PFP_LOCATION = diggTextEnum15;
        DiggTextEnum diggTextEnum16 = new DiggTextEnum("DIGG_MERGE_AWEME", 15) { // from class: com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum.DIGG_MERGE_AWEME
            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getSessionDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                return getDesc(i, notice);
            }

            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                if (i != 1) {
                    String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1143ae, Integer.valueOf(i));
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    return string;
                }
                return "";
            }
        };
        DIGG_MERGE_AWEME = diggTextEnum16;
        DiggTextEnum diggTextEnum17 = new DiggTextEnum("DIGG_NOTES", 16) { // from class: com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum.DIGG_NOTES
            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getSessionDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                return getDesc(i, notice);
            }

            @Override // com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum
            public String getDesc(int i, DiggNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                if (i == 1) {
                    String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f112495, "喊话");
                    Intrinsics.checkNotNull(string);
                    return string;
                }
                String string2 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f110b73, Integer.valueOf(i), "喊话");
                Intrinsics.checkNotNull(string2);
                return string2;
            }
        };
        DIGG_NOTES = diggTextEnum17;
        DiggTextEnum[] diggTextEnumArr = {diggTextEnum, diggTextEnum2, diggTextEnum3, diggTextEnum4, diggTextEnum5, diggTextEnum6, diggTextEnum7, diggTextEnum8, diggTextEnum9, diggTextEnum10, diggTextEnum11, diggTextEnum12, diggTextEnum13, diggTextEnum14, diggTextEnum15, diggTextEnum16, diggTextEnum17};
        $VALUES = diggTextEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(diggTextEnumArr);
    }

    public static DiggTextEnum valueOf(String str) {
        return (DiggTextEnum) Enum.valueOf(DiggTextEnum.class, str);
    }

    public DiggTextEnum(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this.type = i2;
    }
}
