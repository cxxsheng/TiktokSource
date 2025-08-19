package com.ss.android.ugc.aweme.rewarded_ad.utils;

import X.C21471918tm;
import X.InterfaceC21471818tl;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.DialogInfo;
import com.ss.android.excitingvideo.sdk.IDialogInfoListener;
import com.ss.android.ugc.aweme.rewarded_ad.model.AdInfo;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class RewardedAdUtilsKt {
    public static final IDialogInfoListener unWrap(final InterfaceC21471818tl interfaceC21471818tl) {
        Intrinsics.checkNotNullParameter(interfaceC21471818tl, "<this>");
        return new IDialogInfoListener(interfaceC21471818tl) { // from class: X.18tk
            @Override // com.ss.android.excitingvideo.sdk.IDialogInfoListener
            public final DialogInfo getCustomDialogInfo(int i, String str) {
                throw null;
            }
        };
    }

    public static final AdInfo toAdInfo(BaseAd baseAd) {
        if (baseAd == null) {
            return null;
        }
        AdInfo.Builder builder = new AdInfo.Builder();
        builder.fill(new ALambdaS928S0100000_44(baseAd, 189));
        return builder.build();
    }

    public static final DialogInfo unWrap(C21471918tm c21471918tm) {
        Intrinsics.checkNotNullParameter(c21471918tm, "<this>");
        DialogInfo.Builder builder = new DialogInfo.Builder();
        c21471918tm.getClass();
        builder.setBitmap(null);
        c21471918tm.getClass();
        builder.setTitle(null);
        c21471918tm.getClass();
        builder.setContinueText(null);
        c21471918tm.getClass();
        builder.setCloseText(null);
        DialogInfo dialogInfoBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(dialogInfoBuild, "build(...)");
        return dialogInfoBuild;
    }
}
