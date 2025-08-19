package kotlin.jvm.internal;

import X.C1608970rrY;
import X.C1609340rs9;
import X.C1609410rsG;
import android.graphics.Path;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import com.bytedance.android.livesdk.interactivity.like.utils.LikeAnimUtil;
import com.bytedance.android.livesdk.utils.AnAnimator;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.random.Random;

/* loaded from: classes27.dex */
public class ALambdaS0S0400200_32 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public long j5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0400200_32 aLambdaS0S0400200_32, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.play(new ALambdaS0S0400200_32(aLambdaS0S0400200_32.j4, aLambdaS0S0400200_32.j5, (C1608970rrY) aLambdaS0S0400200_32.l2, (C1609340rs9) aLambdaS0S0400200_32.l3, (C1609410rsG) aLambdaS0S0400200_32.l1, (C1609410rsG) aLambdaS0S0400200_32.l0, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0400200_32 aLambdaS0S0400200_32, Object obj) {
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        play.setDuration(aLambdaS0S0400200_32.j4);
        play.setStartDelay(aLambdaS0S0400200_32.j5);
        play.setInterpolator(new LinearInterpolator());
        play.setOnStart(new ALambdaS557S0200000_32((C1609340rs9) aLambdaS0S0400200_32.l3, (C1608970rrY) aLambdaS0S0400200_32.l2, 50));
        play.setOnEnd(new ALambdaS557S0200000_32((C1609340rs9) aLambdaS0S0400200_32.l3, (C1608970rrY) aLambdaS0S0400200_32.l2, 51));
        final C1609410rsG c1609410rsG = (C1609410rsG) aLambdaS0S0400200_32.l1;
        final C1609340rs9 c1609340rs9 = (C1609340rs9) aLambdaS0S0400200_32.l3;
        final C1609410rsG c1609410rsG2 = (C1609410rsG) aLambdaS0S0400200_32.l0;
        final C1608970rrY c1608970rrY = (C1608970rrY) aLambdaS0S0400200_32.l2;
        play.floatValues(new float[]{0.0f, 1.0f}, null, new Function2<View, Float, Unit>() { // from class: com.bytedance.android.livesdk.interactivity.like.view.BottomSelfDiggOptimizeView$OthersLikeAnimation$createFrameAnimator$1$1$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(View view, Float f) {
                float fLIZ;
                int iLIZ;
                float fFloatValue = f.floatValue();
                if (c1609410rsG.LJ.contains(Float.valueOf(fFloatValue))) {
                    fLIZ = c1609410rsG.LIZ(fFloatValue, LikeAnimUtil.LIZ());
                } else {
                    fLIZ = 1.0f;
                }
                ImageView imageView = c1609340rs9.LJI;
                if (imageView != null) {
                    imageView.setScaleX(fLIZ);
                    imageView.setScaleY(fLIZ);
                }
                if (c1609410rsG2.LJ.contains(Float.valueOf(fFloatValue))) {
                    if (c1609410rsG2.LJ.contains(Float.valueOf(fFloatValue))) {
                        iLIZ = (int) c1609410rsG2.LIZ(fFloatValue, LikeAnimUtil.LIZIZ());
                    } else {
                        iLIZ = c1608970rrY.g;
                    }
                    ImageView imageView2 = c1609340rs9.LJI;
                    if (imageView2 != null) {
                        imageView2.setAlpha(iLIZ / 255.0f);
                    }
                }
                return Unit.INSTANCE;
            }
        });
        play.path((Path) CollectionsKt___CollectionsKt.random(((C1608970rrY) aLambdaS0S0400200_32.l2).d, Random.Default), new ALambdaS1017S0100000_32((C1609340rs9) aLambdaS0S0400200_32.l3, 5));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0400200_32(long j, long j2, C1608970rrY c1608970rrY, C1609340rs9 c1609340rs9, C1609410rsG c1609410rsG, C1609410rsG c1609410rsG2, int i) {
        super(1);
        this.$t = i;
        this.j4 = j;
        this.j5 = j2;
        this.l2 = c1608970rrY;
        this.l3 = c1609340rs9;
        this.l1 = c1609410rsG;
        this.l0 = c1609410rsG2;
    }
}
