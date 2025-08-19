package com.ss.android.ugc.aweme.account.ui.theme;

import X.C0VJ3;
import X.C0VJ5;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LoginThemeResHelper {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ImgArea {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ImgArea[] $VALUES;
        public static final ImgArea BACKGROUND;
        public static final ImgArea BACKGROUND_PAD_HORIZONTAL;
        public static final ImgArea BACKGROUND_PAD_VERTICAL;
        public static final ImgArea HEAD;
        public static final ImgArea HEAD_PAD_HORIZONTAL;
        public static final ImgArea HEAD_PAD_VERTICAL;
        public final String fileName;
        public final String type;

        public static EnumEntries<ImgArea> getEntries() {
            return $ENTRIES;
        }

        public final String getFileName() {
            return this.fileName;
        }

        public final String getType() {
            return this.type;
        }

        public static ImgArea[] values() {
            return (ImgArea[]) $VALUES.clone();
        }

        static {
            ImgArea imgArea = new ImgArea("HEAD", 0, "head", "head_image.png");
            HEAD = imgArea;
            ImgArea imgArea2 = new ImgArea("HEAD_PAD_VERTICAL", 1, "head", "head_image_pad_vertical.png");
            HEAD_PAD_VERTICAL = imgArea2;
            ImgArea imgArea3 = new ImgArea("HEAD_PAD_HORIZONTAL", 2, "head", "head_image_pad_horizontal.png");
            HEAD_PAD_HORIZONTAL = imgArea3;
            ImgArea imgArea4 = new ImgArea("BACKGROUND", 3, "bg", "background_image.png");
            BACKGROUND = imgArea4;
            ImgArea imgArea5 = new ImgArea("BACKGROUND_PAD_VERTICAL", 4, "bg", "background_image_pad_vertical.png");
            BACKGROUND_PAD_VERTICAL = imgArea5;
            ImgArea imgArea6 = new ImgArea("BACKGROUND_PAD_HORIZONTAL", 5, "bg", "background_image_pad_horizontal.png");
            BACKGROUND_PAD_HORIZONTAL = imgArea6;
            ImgArea[] imgAreaArr = {imgArea, imgArea2, imgArea3, imgArea4, imgArea5, imgArea6};
            $VALUES = imgAreaArr;
            $ENTRIES = EnumEntriesKt.enumEntries(imgAreaArr);
        }

        public static ImgArea valueOf(String str) {
            return (ImgArea) Enum.valueOf(ImgArea.class, str);
        }

        public ImgArea(String str, int i, String str2, String str3) {
            this.type = str2;
            this.fileName = str3;
        }
    }

    public static String LIZ(String themeId) {
        C0VJ3 c0vj3LIZJ;
        String strLJI;
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        C0VJ5 c0vj5 = LoginShowThemeHelperV2.LIZLLL;
        if (c0vj5 != null && (c0vj3LIZJ = c0vj5.LIZJ()) != null && (strLJI = c0vj3LIZJ.LJI()) != null && StringUtilsKt.isNonNullOrEmpty(strLJI)) {
            return strLJI;
        }
        return "#ff000000";
    }

    public static String LIZIZ(String themeId) {
        C0VJ3 c0vj3LIZJ;
        String strLJI;
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        C0VJ5 c0vj5 = LoginShowThemeHelperV2.LIZLLL;
        if (c0vj5 != null && (c0vj3LIZJ = c0vj5.LIZJ()) != null && (strLJI = c0vj3LIZJ.LJI()) != null && StringUtilsKt.isNonNullOrEmpty(strLJI)) {
            return strLJI;
        }
        return "#161823";
    }
}
