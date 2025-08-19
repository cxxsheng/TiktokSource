package com.ss.android.ugc.aweme.aicreation;

import android.view.View;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class AICreationNoticeBannerInfo extends BannerInfo {
    public final String aiType;
    public final String firstLineText;
    public final boolean isErrorStatus;
    public final Boolean isFinish;
    public final String leftImagePath;
    public final Function0<Unit> onDismiss;
    public final Function0<Unit> onShow;
    public final String secondLineText;
    public final Function3<View, View, View, Unit> tailClickListener;
    public final String tailText;

    public final String getAiType() {
        return this.aiType;
    }

    public final String getFirstLineText() {
        return this.firstLineText;
    }

    public final String getLeftImagePath() {
        return this.leftImagePath;
    }

    public final Function0<Unit> getOnDismiss() {
        return this.onDismiss;
    }

    public final Function0<Unit> getOnShow() {
        return this.onShow;
    }

    public final String getSecondLineText() {
        return this.secondLineText;
    }

    public final Function3<View, View, View, Unit> getTailClickListener() {
        return this.tailClickListener;
    }

    public final String getTailText() {
        return this.tailText;
    }

    public final boolean isErrorStatus() {
        return this.isErrorStatus;
    }

    public final Boolean isFinish() {
        return this.isFinish;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AICreationNoticeBannerInfo(String str, String leftImagePath, String firstLineText, String secondLineText, String str2, Boolean bool, Function3<? super View, ? super View, ? super View, Unit> function3, boolean z, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(leftImagePath, "leftImagePath");
        Intrinsics.checkNotNullParameter(firstLineText, "firstLineText");
        Intrinsics.checkNotNullParameter(secondLineText, "secondLineText");
        this.aiType = str;
        this.leftImagePath = leftImagePath;
        this.firstLineText = firstLineText;
        this.secondLineText = secondLineText;
        this.tailText = str2;
        this.isFinish = bool;
        this.tailClickListener = function3;
        this.isErrorStatus = z;
        this.onShow = function0;
        this.onDismiss = function02;
    }
}
