package com.ss.android.ugc.aweme.shootmode;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class CameraShootMode implements Parcelable {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CameraShootMode[] $VALUES;
    public static final Parcelable.Creator<CameraShootMode> CREATOR;
    public static final CameraShootMode SHOOT_MODE_ALBUM;
    public static final CameraShootMode SHOOT_MODE_COMBINE;
    public static final CameraShootMode SHOOT_MODE_COMBINE_15_SECOND;
    public static final CameraShootMode SHOOT_MODE_COMBINE_180_SECOND;
    public static final CameraShootMode SHOOT_MODE_COMBINE_60_SECOND;
    public static final CameraShootMode SHOOT_MODE_CREATION_ALBUM;
    public static final CameraShootMode SHOOT_MODE_INSPIRE;
    public static final CameraShootMode SHOOT_MODE_LITE_THEME;
    public static final CameraShootMode SHOOT_MODE_LIVE;
    public static final CameraShootMode SHOOT_MODE_LIVE_PHOTO;
    public static final CameraShootMode SHOOT_MODE_MV;
    public static final CameraShootMode SHOOT_MODE_NOW_CAMERA;
    public static final CameraShootMode SHOOT_MODE_PHOTO;
    public static final CameraShootMode SHOOT_MODE_PHOTO_M;
    public static final CameraShootMode SHOOT_MODE_QUICK;
    public static final CameraShootMode SHOOT_MODE_SNAP;
    public static final CameraShootMode SHOOT_MODE_SPLIT;
    public static final CameraShootMode SHOOT_MODE_STORY;
    public static final CameraShootMode SHOOT_MODE_STORY_TEXT;
    public static final CameraShootMode SHOOT_MODE_TEXT;
    public final String label;
    public final String uiTag;

    public static EnumEntries<CameraShootMode> getEntries() {
        return $ENTRIES;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(name());
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getUiTag() {
        return this.uiTag;
    }

    public static CameraShootMode[] values() {
        return (CameraShootMode[]) $VALUES.clone();
    }

    static {
        CameraShootMode cameraShootMode = new CameraShootMode("SHOOT_MODE_PHOTO", 0, UGCMonitor.TYPE_PHOTO, "拍照模式");
        SHOOT_MODE_PHOTO = cameraShootMode;
        CameraShootMode cameraShootMode2 = new CameraShootMode("SHOOT_MODE_LIVE", 1, "live", "直播模式");
        SHOOT_MODE_LIVE = cameraShootMode2;
        CameraShootMode cameraShootMode3 = new CameraShootMode("SHOOT_MODE_QUICK", 2, "quickshoot", "视频模式");
        SHOOT_MODE_QUICK = cameraShootMode3;
        CameraShootMode cameraShootMode4 = new CameraShootMode("SHOOT_MODE_SNAP", 3, "snap", "快拍模式");
        SHOOT_MODE_SNAP = cameraShootMode4;
        CameraShootMode cameraShootMode5 = new CameraShootMode("SHOOT_MODE_COMBINE", 4, UGCMonitor.TYPE_VIDEO, "融合模式");
        SHOOT_MODE_COMBINE = cameraShootMode5;
        CameraShootMode cameraShootMode6 = new CameraShootMode("SHOOT_MODE_SPLIT", 5, "split", "分段模式");
        SHOOT_MODE_SPLIT = cameraShootMode6;
        CameraShootMode cameraShootMode7 = new CameraShootMode("SHOOT_MODE_COMBINE_15_SECOND", 6, "video_15s", "拍15s");
        SHOOT_MODE_COMBINE_15_SECOND = cameraShootMode7;
        CameraShootMode cameraShootMode8 = new CameraShootMode("SHOOT_MODE_COMBINE_60_SECOND", 7, "video_60s", "拍60s");
        SHOOT_MODE_COMBINE_60_SECOND = cameraShootMode8;
        CameraShootMode cameraShootMode9 = new CameraShootMode("SHOOT_MODE_COMBINE_180_SECOND", 8, "video_3m", "拍180s");
        SHOOT_MODE_COMBINE_180_SECOND = cameraShootMode9;
        CameraShootMode cameraShootMode10 = new CameraShootMode("SHOOT_MODE_TEXT", 9, "text", "文字模式");
        SHOOT_MODE_TEXT = cameraShootMode10;
        CameraShootMode cameraShootMode11 = new CameraShootMode("SHOOT_MODE_MV", 10, "mv", "影集");
        SHOOT_MODE_MV = cameraShootMode11;
        CameraShootMode cameraShootMode12 = new CameraShootMode("SHOOT_MODE_LITE_THEME", 11, "sticker_theme", "主题模式");
        SHOOT_MODE_LITE_THEME = cameraShootMode12;
        CameraShootMode cameraShootMode13 = new CameraShootMode("SHOOT_MODE_ALBUM", 12, "multi_photo", "相册TAB");
        SHOOT_MODE_ALBUM = cameraShootMode13;
        CameraShootMode cameraShootMode14 = new CameraShootMode("SHOOT_MODE_NOW_CAMERA", 13, "now", "时刻模式");
        SHOOT_MODE_NOW_CAMERA = cameraShootMode14;
        CameraShootMode cameraShootMode15 = new CameraShootMode("SHOOT_MODE_PHOTO_M", 14, "photo_m", "拍照模式M");
        SHOOT_MODE_PHOTO_M = cameraShootMode15;
        CameraShootMode cameraShootMode16 = new CameraShootMode("SHOOT_MODE_LIVE_PHOTO", 15, "live_photo", "实况");
        SHOOT_MODE_LIVE_PHOTO = cameraShootMode16;
        CameraShootMode cameraShootMode17 = new CameraShootMode("SHOOT_MODE_INSPIRE", 16, "inspire", "灵感");
        SHOOT_MODE_INSPIRE = cameraShootMode17;
        CameraShootMode cameraShootMode18 = new CameraShootMode("SHOOT_MODE_CREATION_ALBUM", 17, "creation_album", "创作相册TAB");
        SHOOT_MODE_CREATION_ALBUM = cameraShootMode18;
        CameraShootMode cameraShootMode19 = new CameraShootMode("SHOOT_MODE_STORY", 18, "story", "日常模式");
        SHOOT_MODE_STORY = cameraShootMode19;
        CameraShootMode cameraShootMode20 = new CameraShootMode("SHOOT_MODE_STORY_TEXT", 19, "story_text", "文字");
        SHOOT_MODE_STORY_TEXT = cameraShootMode20;
        CameraShootMode[] cameraShootModeArr = {cameraShootMode, cameraShootMode2, cameraShootMode3, cameraShootMode4, cameraShootMode5, cameraShootMode6, cameraShootMode7, cameraShootMode8, cameraShootMode9, cameraShootMode10, cameraShootMode11, cameraShootMode12, cameraShootMode13, cameraShootMode14, cameraShootMode15, cameraShootMode16, cameraShootMode17, cameraShootMode18, cameraShootMode19, cameraShootMode20};
        $VALUES = cameraShootModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cameraShootModeArr);
        CREATOR = new Parcelable.Creator<CameraShootMode>() { // from class: X.0QrF
            @Override // android.os.Parcelable.Creator
            public final CameraShootMode[] newArray(int i) {
                return new CameraShootMode[i];
            }

            @Override // android.os.Parcelable.Creator
            public final CameraShootMode createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return CameraShootMode.valueOf(parcel.readString());
            }
        };
    }

    public static CameraShootMode valueOf(String str) {
        return (CameraShootMode) Enum.valueOf(CameraShootMode.class, str);
    }

    public CameraShootMode(String str, int i, String str2, String str3) {
        this.label = str2;
        this.uiTag = str3;
    }
}
