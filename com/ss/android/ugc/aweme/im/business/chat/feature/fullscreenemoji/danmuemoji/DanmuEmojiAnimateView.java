package com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.danmuemoji;

import X.C0XNL;
import X.C1374070lkg;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.emoji.bean.DanmuEmojiAnimParam;
import com.ss.android.ugc.aweme.emoji.experiment.DanmuEmojiSetting;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes24.dex */
public final class DanmuEmojiAnimateView extends FrameLayout {
    public static final /* synthetic */ int E = 0;
    public final boolean A;
    public final int B;
    public final int C;
    public C1374070lkg D;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;
    public final float f;
    public final int g;
    public final int h;
    public final long i;
    public final long j;
    public final float k;
    public AnimatorSet l;

    /* renamed from: m, reason: collision with root package name */
    public final List<Animator> f10459m;
    public final List<FrameLayout> n;
    public final List<View> o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public final int f10460t;
    public final int u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final boolean z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DanmuEmojiAnimateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final float getMinExtraTranslationRatio() {
        return 0.0f;
    }

    public final AnimatorSet getAnimatorSet() {
        return this.l;
    }

    public final List<Animator> getAnimators() {
        return this.f10459m;
    }

    public final List<FrameLayout> getCommerceViewList() {
        return this.n;
    }

    public final int getDanmuHorizontalMaxDecorationRowCount() {
        return this.b;
    }

    public final List<View> getDanmuItemViewList() {
        return this.o;
    }

    public final int getDanmuMaxColumnCount() {
        return this.d;
    }

    public final int getDanmuMaxRowCount() {
        return this.a;
    }

    public final int getDanmuVerticalMaxDecorationRowCount() {
        return this.c;
    }

    public final int getDecorationColumnCountMaxHorizontal() {
        return this.f10460t;
    }

    public final int getDecorationColumnCountMaxVertical() {
        return this.u;
    }

    public final long getDecorationMaxAnimDelayTime() {
        return this.j;
    }

    public final int getDecorationSizeHeight() {
        return this.C;
    }

    public final int getDecorationSizeWidth() {
        return this.B;
    }

    public final boolean getEnableDecorationAnimHorizontal() {
        return this.z;
    }

    public final boolean getEnableDecorationAnimVertical() {
        return this.A;
    }

    public final int getHorizontalDanmakuHeight() {
        return this.p;
    }

    public final long getMaxAnimDelayTime() {
        return this.i;
    }

    public final float getMaxExtraTranslationRatio() {
        return this.k;
    }

    public final int getMaxMargin() {
        return this.h;
    }

    public final float getMaxScale() {
        return this.f;
    }

    public final int getMinMargin() {
        return this.g;
    }

    public final float getMinScale() {
        return this.e;
    }

    public final int getTextBarHeight() {
        return this.r;
    }

    public final int getTextBarWidth() {
        return this.s;
    }

    public final int getTrackItemMaxCountHorizontal() {
        return this.w;
    }

    public final int getTrackItemMaxCountVertical() {
        return this.y;
    }

    public final int getTrackItemMinCountHorizontal() {
        return this.v;
    }

    public final int getTrackItemMinCountVertical() {
        return this.x;
    }

    public final int getVerticalDanmakuWidth() {
        return this.q;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        LIZ();
        super.onDetachedFromWindow();
    }

    public final void LIZ() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2 = this.l;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.l) != null) {
            animatorSet.cancel();
        }
    }

    public final void setAnimatorSet(AnimatorSet animatorSet) {
        this.l = animatorSet;
    }

    public static boolean LIZIZ(C1374070lkg danmuPreloadData) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Intrinsics.checkNotNullParameter(danmuPreloadData, "danmuPreloadData");
        Bitmap bitmap3 = danmuPreloadData.LIZIZ;
        if (bitmap3 == null || bitmap3.isRecycled() || (bitmap = danmuPreloadData.LIZJ) == null || bitmap.isRecycled() || (bitmap2 = danmuPreloadData.LIZLLL) == null || bitmap2.isRecycled()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.fullscreenemoji.dan2.dan7", "com_ss_android_ugc_aweme_im_business_chat_feature_fullscreenemoji_danmuemoji_DanmuEmojiAnimateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(boolean z, C1374070lkg danmuPreloadData) {
        Intrinsics.checkNotNullParameter(danmuPreloadData, "danmuPreloadData");
        setVisibility(0);
        this.D = danmuPreloadData;
        int i = DanmuEmojiUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAnimationStart, isPreview: ");
        sb.append(z);
        DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb));
    }

    public final void LIZJ(Function0 function0, boolean z, boolean z2) {
        if (this.D == null) {
            DanmuEmojiUtil.LJIIL("danmuPreloadData = null, has Finish");
            return;
        }
        try {
            int i = DanmuEmojiUtil.LIZ;
            DanmuEmojiUtil.LJIIL("onAnimationFinish, isPreview: " + z + ", isCancel: " + z2);
            setVisibility(8);
            if (function0 != null) {
                function0.invoke();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            C1374070lkg c1374070lkg = this.D;
            if (c1374070lkg != null) {
                Bitmap bitmap = c1374070lkg.LIZ;
                Bitmap bitmap2 = c1374070lkg.LIZIZ;
                Bitmap bitmap3 = c1374070lkg.LIZJ;
                Bitmap bitmap4 = c1374070lkg.LIZLLL;
                if (bitmap != null && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    bitmap2.recycle();
                }
                if (bitmap3 != null && !bitmap3.isRecycled()) {
                    bitmap3.recycle();
                }
                if (bitmap4 != null && !bitmap4.isRecycled()) {
                    bitmap4.recycle();
                }
            }
            this.D = null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.fullscreenemoji.dan2.dan7", "oanifin1", "java/lang/Exception", ProfileManager.VERSION);
            DanmuEmojiUtil.LIZLLL(e);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DanmuEmojiAnimateView(Context context, AttributeSet attributeSet, int i) {
        int animMaxCount;
        int decorationMaxRowCount;
        int decorationMaxRowCount2;
        int animMaxCount2;
        int decorationColumnCountMax;
        int decorationColumnCountMax2;
        int trackItemMinCount;
        boolean z;
        DanmuEmojiAnimParam danmuEmojiAnimParam;
        DanmuEmojiAnimParam danmuEmojiAnimParam2;
        DanmuEmojiAnimParam danmuEmojiAnimParam3;
        DanmuEmojiAnimParam danmuEmojiAnimParam4;
        DanmuEmojiAnimParam danmuEmojiAnimParam5;
        DanmuEmojiAnimParam danmuEmojiAnimParam6;
        DanmuEmojiAnimParam danmuEmojiAnimParam7;
        DanmuEmojiAnimParam danmuEmojiAnimParam8;
        DanmuEmojiAnimParam danmuEmojiAnimParam9;
        DanmuEmojiAnimParam danmuEmojiAnimParam10;
        DanmuEmojiAnimParam danmuEmojiAnimParam11;
        DanmuEmojiAnimParam danmuEmojiAnimParam12;
        int trackItemMinCount2 = 2;
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z2 = false;
        super(context, attributeSet, 0);
        Map<String, DanmuEmojiAnimParam> animParamMap = DanmuEmojiSetting.LIZ().getAnimParamMap();
        if (animParamMap != null && (danmuEmojiAnimParam12 = animParamMap.get("0")) != null) {
            animMaxCount = danmuEmojiAnimParam12.getAnimMaxCount();
        } else {
            animMaxCount = 10;
        }
        this.a = animMaxCount;
        Map<String, DanmuEmojiAnimParam> animParamMap2 = DanmuEmojiSetting.LIZ().getAnimParamMap();
        int trackItemMaxCount = 4;
        if (animParamMap2 != null && (danmuEmojiAnimParam11 = animParamMap2.get("0")) != null) {
            decorationMaxRowCount = danmuEmojiAnimParam11.getDecorationMaxRowCount();
        } else {
            decorationMaxRowCount = 4;
        }
        this.b = decorationMaxRowCount;
        Map<String, DanmuEmojiAnimParam> animParamMap3 = DanmuEmojiSetting.LIZ().getAnimParamMap();
        if (animParamMap3 != null && (danmuEmojiAnimParam10 = animParamMap3.get("0")) != null) {
            decorationMaxRowCount2 = danmuEmojiAnimParam10.getDecorationMaxRowCount();
        } else {
            decorationMaxRowCount2 = 4;
        }
        this.c = decorationMaxRowCount2;
        Map<String, DanmuEmojiAnimParam> animParamMap4 = DanmuEmojiSetting.LIZ().getAnimParamMap();
        int trackItemMaxCount2 = 5;
        if (animParamMap4 != null && (danmuEmojiAnimParam9 = animParamMap4.get(ProfileManager.VERSION)) != null) {
            animMaxCount2 = danmuEmojiAnimParam9.getAnimMaxCount();
        } else {
            animMaxCount2 = 5;
        }
        this.d = animMaxCount2;
        this.e = 0.7f;
        this.f = 1.4f;
        this.g = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.h = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.i = 1500L;
        this.j = 3500L;
        this.k = 1.5f;
        this.f10459m = new ArrayList();
        this.n = new ArrayList();
        this.o = new ArrayList();
        float f = 60;
        this.p = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.q = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f2 = 40;
        this.r = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.s = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        Map<String, DanmuEmojiAnimParam> animParamMap5 = DanmuEmojiSetting.LIZ().getAnimParamMap();
        if (animParamMap5 != null && (danmuEmojiAnimParam8 = animParamMap5.get("0")) != null) {
            decorationColumnCountMax = danmuEmojiAnimParam8.getDecorationColumnCountMax();
        } else {
            decorationColumnCountMax = 2;
        }
        this.f10460t = decorationColumnCountMax;
        Map<String, DanmuEmojiAnimParam> animParamMap6 = DanmuEmojiSetting.LIZ().getAnimParamMap();
        if (animParamMap6 != null && (danmuEmojiAnimParam7 = animParamMap6.get(ProfileManager.VERSION)) != null) {
            decorationColumnCountMax2 = danmuEmojiAnimParam7.getDecorationColumnCountMax();
        } else {
            decorationColumnCountMax2 = 2;
        }
        this.u = decorationColumnCountMax2;
        Map<String, DanmuEmojiAnimParam> animParamMap7 = DanmuEmojiSetting.LIZ().getAnimParamMap();
        if (animParamMap7 != null && (danmuEmojiAnimParam6 = animParamMap7.get("0")) != null) {
            trackItemMinCount = danmuEmojiAnimParam6.getTrackItemMinCount();
        } else {
            trackItemMinCount = 2;
        }
        this.v = trackItemMinCount;
        Map<String, DanmuEmojiAnimParam> animParamMap8 = DanmuEmojiSetting.LIZ().getAnimParamMap();
        if (animParamMap8 != null && (danmuEmojiAnimParam5 = animParamMap8.get("0")) != null) {
            trackItemMaxCount = danmuEmojiAnimParam5.getTrackItemMaxCount();
        }
        this.w = trackItemMaxCount;
        Map<String, DanmuEmojiAnimParam> animParamMap9 = DanmuEmojiSetting.LIZ().getAnimParamMap();
        if (animParamMap9 != null && (danmuEmojiAnimParam4 = animParamMap9.get(ProfileManager.VERSION)) != null) {
            trackItemMinCount2 = danmuEmojiAnimParam4.getTrackItemMinCount();
        }
        this.x = trackItemMinCount2;
        Map<String, DanmuEmojiAnimParam> animParamMap10 = DanmuEmojiSetting.LIZ().getAnimParamMap();
        if (animParamMap10 != null && (danmuEmojiAnimParam3 = animParamMap10.get(ProfileManager.VERSION)) != null) {
            trackItemMaxCount2 = danmuEmojiAnimParam3.getTrackItemMaxCount();
        }
        this.y = trackItemMaxCount2;
        Map<String, DanmuEmojiAnimParam> animParamMap11 = DanmuEmojiSetting.LIZ().getAnimParamMap();
        if (animParamMap11 != null && (danmuEmojiAnimParam2 = animParamMap11.get("0")) != null && danmuEmojiAnimParam2.getEnableDecorationAnim() == 1) {
            z = true;
        } else {
            z = false;
        }
        this.z = z;
        Map<String, DanmuEmojiAnimParam> animParamMap12 = DanmuEmojiSetting.LIZ().getAnimParamMap();
        if (animParamMap12 != null && (danmuEmojiAnimParam = animParamMap12.get(ProfileManager.VERSION)) != null && danmuEmojiAnimParam.getEnableDecorationAnim() == 1) {
            z2 = true;
        }
        this.A = z2;
        this.B = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.C = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x037d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02b8 A[LOOP:4: B:95:0x02b2->B:97:0x02b8, LOOP_END] */
    /* JADX WARN: Type inference failed for: r13v4, types: [androidx.appcompat.widget.AppCompatImageView, com.bytedance.dux.image.DuxImageView] */
    /* JADX WARN: Type inference failed for: r13v5, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v6, types: [X.0lSr, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r39v0, types: [android.view.View, android.view.ViewGroup, com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.danmuemoji.DanmuEmojiAnimateView] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(final X.C1374070lkg r40, int r41, int r42, final boolean r43, final kotlin.jvm.functions.Function0<kotlin.Unit> r44) {
        /*
            Method dump skipped, instructions count: 894
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.danmuemoji.DanmuEmojiAnimateView.LJFF(X.0lkg, int, int, boolean, kotlin.jvm.functions.Function0):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0391 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02b7 A[LOOP:4: B:87:0x02b1->B:89:0x02b7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02e8  */
    /* JADX WARN: Type inference failed for: r13v6, types: [androidx.appcompat.widget.AppCompatImageView, com.bytedance.dux.image.DuxImageView] */
    /* JADX WARN: Type inference failed for: r13v7, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v8, types: [X.0lSp, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r37v0, types: [android.view.View, android.view.ViewGroup, com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.danmuemoji.DanmuEmojiAnimateView] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(final X.C1374070lkg r38, int r39, int r40, final boolean r41, final kotlin.jvm.functions.Function0<kotlin.Unit> r42) {
        /*
            Method dump skipped, instructions count: 914
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.danmuemoji.DanmuEmojiAnimateView.LJI(X.0lkg, int, int, boolean, kotlin.jvm.functions.Function0):void");
    }

    public final void LJ(C1374070lkg c1374070lkg, int i, int i2, Integer num, boolean z, Function0<Unit> function0) {
        if (c1374070lkg == null) {
            return;
        }
        if (num != null) {
            try {
                if (num.intValue() == 1) {
                    LJI(c1374070lkg, i, i2, z, function0);
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.fea.fullscreenemoji.dan2.dan7", "plani1", "java/lang/Throwable", ProfileManager.VERSION);
                DanmuEmojiUtil.LIZLLL(th);
                return;
            }
        }
        LJFF(c1374070lkg, i, i2, z, function0);
    }
}
