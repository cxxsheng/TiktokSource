package com.ss.android.ugc.aweme.crossplatform;

import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class SkinHelper {
    public static final SkinHelper INSTANCE = new SkinHelper();

    @JvmStatic
    public static /* synthetic */ void isBlack$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void isWhite$annotations() {
    }

    @JvmStatic
    public static final String getSkinType() {
        if (TiktokSkinHelper.isNightMode()) {
            return "black";
        }
        return "white";
    }

    public static final boolean isBlack() {
        return Intrinsics.areEqual("black", getSkinType());
    }

    public static final boolean isWhite() {
        return Intrinsics.areEqual("white", getSkinType());
    }
}
