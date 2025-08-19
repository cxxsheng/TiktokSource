package com.ss.android.ugc.aweme.tools.external.anchor.imagefilter;

import X.C1776250wDM;
import Y.AConsumerS111S0100000_24;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.external.anchor.imagefilter.api.ImageFilterAnchorApi;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class ImageFilterAnchorHelperKt {
    public static final void LIZIZ(final float f, final View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", view.getAlpha(), f);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.04XW
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (f == 0.0f) {
                    view.setVisibility(8);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (f == 1.0f) {
                    view.setVisibility(0);
                }
            }
        });
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
    }

    public static final Disposable LIZ(Activity activity, Aweme aweme) {
        String id;
        Intrinsics.checkNotNullParameter(activity, "activity");
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo == null || (id = anchorInfo.getId()) == null) {
            return null;
        }
        ImageFilterAnchorApi.Companion companion = ImageFilterAnchorApi.LIZ;
        ALambdaS497S0200000_24 aLambdaS497S0200000_24 = new ALambdaS497S0200000_24(activity, aweme, 170);
        ImageFilterAnchorHelperKt$requestImageFilterAnchorDetail$2 onError = (ImageFilterAnchorHelperKt$requestImageFilterAnchorDetail$2) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.tools.external.anchor.imagefilter.ImageFilterAnchorHelperKt$requestImageFilterAnchorDetail$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable it = th;
                Intrinsics.checkNotNullParameter(it, "it");
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error cause = ");
                sb.append(it.getMessage());
                ToolsLogUtil.d(c1776250wDM, StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        };
        companion.getClass();
        Intrinsics.checkNotNullParameter(onError, "onError");
        Disposable disposableSubscribe = ImageFilterAnchorApi.Companion.LIZIZ.getValue().requestImageFilterAnchorDetailPageInfo(id).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS111S0100000_24(aLambdaS497S0200000_24, 59), new AConsumerS111S0100000_24(onError, 59));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
