package com.ss.android.ugc.aweme.minilunaplayer.views.cover;

import X.C0QS6;
import X.C0XNL;
import X.C1AO1;
import X.C1AO2;
import X.C1AQL;
import X.C1AQR;
import X.C1AQS;
import X.InterfaceC1885610z3k;
import android.content.Context;
import android.os.Trace;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.minilunaplayer.views.cover.CoverImageView;
import com.ss.android.ugc.aweme.ui.AsyncImageView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CoverImageView extends FrameLayout {
    public AsyncImageView a;
    public FrameLayout b;
    public C1AO2 c;
    public ImageInfo d;
    public InterfaceC1885610z3k e;
    public C1AQR f;
    public C0QS6 g;
    public C1AQS h;
    public C1AO1 i;

    public C1AQL getCurData() {
        return null;
    }

    public C1AQS getAnchorViewData() {
        return this.h;
    }

    public final ImageInfo getImageInfo() {
        return this.d;
    }

    public void setCoverProvider(C1AO2 c1ao2) {
        this.c = c1ao2;
    }

    public void setCoverLoadListener(InterfaceC1885610z3k imageLoadListener) {
        Intrinsics.checkNotNullParameter(imageLoadListener, "imageLoadListener");
        this.e = imageLoadListener;
    }

    public final void setListener(C0QS6 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g = listener;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.cov.CoverImageView", "com_ss_android_ugc_aweme_minilunaplayer_views_cover_CoverImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverImageView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d281a, this, true);
        this.b = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tlf);
        AsyncImageView asyncImageView = (AsyncImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b3);
        if (asyncImageView != null) {
            ScalingUtils.ScaleType FIT_CENTER = ScalingUtils.ScaleType.FIT_CENTER;
            Intrinsics.checkNotNullExpressionValue(FIT_CENTER, "FIT_CENTER");
            asyncImageView.setActualScaleType(FIT_CENTER);
            InterfaceC1885610z3k interfaceC1885610z3k = new InterfaceC1885610z3k() { // from class: X.1AO3
                @Override // X.InterfaceC1885610z3k
                public final void LJ() {
                }

                /* JADX WARN: Type inference failed for: r0v7, types: [X.1AO1, android.view.ViewTreeObserver$OnPreDrawListener] */
                @Override // X.InterfaceC1885610z3k
                public final void LIZLLL(final ImageInfo imageInfo) {
                    FrameLayout frameLayout;
                    ViewTreeObserver viewTreeObserver;
                    ViewTreeObserver viewTreeObserver2;
                    FrameLayout frameLayout2;
                    ViewTreeObserver viewTreeObserver3;
                    final CoverImageView coverImageView = this.LIZ;
                    coverImageView.d = imageInfo;
                    if (imageInfo != null && imageInfo.getWidth() != imageInfo.getHeight() && (frameLayout = coverImageView.b) != null && (viewTreeObserver = frameLayout.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
                        C1AO1 c1ao1 = coverImageView.i;
                        if (c1ao1 != null && (frameLayout2 = coverImageView.b) != null && (viewTreeObserver3 = frameLayout2.getViewTreeObserver()) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver3, c1ao1);
                        }
                        FrameLayout frameLayout3 = coverImageView.b;
                        if (frameLayout3 != null && (viewTreeObserver2 = frameLayout3.getViewTreeObserver()) != null) {
                            ?? r0 = new ViewTreeObserver.OnPreDrawListener() { // from class: X.1AO1
                                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                                public final boolean onPreDraw() {
                                    ViewGroup.LayoutParams layoutParams;
                                    C1AQR c1aqr;
                                    ViewTreeObserver viewTreeObserver4;
                                    FrameLayout frameLayout4 = coverImageView.b;
                                    if (frameLayout4 != null && (viewTreeObserver4 = frameLayout4.getViewTreeObserver()) != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver4, this);
                                    }
                                    CoverImageView coverImageView2 = coverImageView;
                                    ImageInfo imageInfo2 = imageInfo;
                                    FrameLayout frameLayout5 = coverImageView2.b;
                                    ViewGroup.MarginLayoutParams marginLayoutParams = null;
                                    if (frameLayout5 != null) {
                                        layoutParams = frameLayout5.getLayoutParams();
                                    } else {
                                        layoutParams = null;
                                    }
                                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                    }
                                    C1AO2 c1ao2 = coverImageView2.c;
                                    if (c1ao2 != null) {
                                        int iLJIILJJIL = c1ao2.LJIILJJIL();
                                        if (imageInfo2.getWidth() > imageInfo2.getHeight()) {
                                            float height = (iLJIILJJIL * (1 - (imageInfo2.getHeight() / imageInfo2.getWidth()))) / 2;
                                            if (marginLayoutParams != null) {
                                                marginLayoutParams.topMargin = (int) height;
                                                marginLayoutParams.bottomMargin = (int) height;
                                            }
                                        } else {
                                            float width = (iLJIILJJIL * (1 - (imageInfo2.getWidth() / imageInfo2.getHeight()))) / 2;
                                            if (marginLayoutParams != null) {
                                                marginLayoutParams.setMarginStart((int) width);
                                                marginLayoutParams.setMarginEnd((int) width);
                                            }
                                            C1AQS c1aqs = coverImageView2.h;
                                            if (c1aqs != null && (c1aqr = coverImageView2.f) != null) {
                                                c1aqr.LIZ(c1aqs);
                                            }
                                        }
                                        FrameLayout frameLayout6 = coverImageView2.b;
                                        if (frameLayout6 != null) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout6, marginLayoutParams);
                                        }
                                    }
                                    String strCheckClassName = OnPreDrawLancet.checkClassName(C1AO1.class.getName());
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("predraw false ");
                                    sb.append(strCheckClassName);
                                    Trace.beginSection(StringBuilderCache.release(sb));
                                    OnPreDrawLancet.cancelCount++;
                                    C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("predraw false ");
                                    sb2.append(strCheckClassName);
                                    ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
                                    if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                                        OnPreDrawLancet.cancelCount = 0;
                                        int i = OnPreDrawLancet.reportCount;
                                        OnPreDrawLancet.reportCount = i + 1;
                                        if (i % ReportExperiment.MASK_REPORT == 0) {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("OnPreDrawLancet ");
                                            sb3.append(strCheckClassName);
                                            Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                                            FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                                        }
                                    }
                                    Trace.endSection();
                                    return false;
                                }
                            };
                            coverImageView.i = r0;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver2, r0);
                        }
                    }
                    InterfaceC1885610z3k interfaceC1885610z3k2 = this.LIZ.e;
                    if (interfaceC1885610z3k2 != null) {
                        interfaceC1885610z3k2.LIZLLL(imageInfo);
                    }
                }

                @Override // X.InterfaceC1885610z3k
                public final void onSubmit(String str, Object obj) {
                    InterfaceC1885610z3k interfaceC1885610z3k2 = this.LIZ.e;
                    if (interfaceC1885610z3k2 != null) {
                        interfaceC1885610z3k2.onSubmit(str, obj);
                    }
                }
            };
            if (!asyncImageView.c.contains(interfaceC1885610z3k)) {
                asyncImageView.c.add(interfaceC1885610z3k);
            }
        } else {
            asyncImageView = null;
        }
        this.a = asyncImageView;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02ea A[Catch: Exception -> 0x02f1, PHI: r1
      0x02ea: PHI (r1v23 java.lang.reflect.Method) = (r1v22 java.lang.reflect.Method), (r1v26 java.lang.reflect.Method) binds: [B:55:0x00c1, B:67:0x00ef] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x02f1, blocks: (B:54:0x00bf, B:56:0x00c3, B:66:0x00e6, B:151:0x02ea, B:58:0x00c9, B:60:0x00d3, B:62:0x00dd, B:63:0x00e0), top: B:158:0x00bf, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x00bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:159:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r13, X.C1AQK r14) {
        /*
            Method dump skipped, instructions count: 780
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minilunaplayer.views.cover.CoverImageView.LIZ(java.lang.String, X.1AQK):void");
    }
}
