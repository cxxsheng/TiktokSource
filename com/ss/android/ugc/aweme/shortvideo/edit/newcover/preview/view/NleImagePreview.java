package com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view;

import X.AbstractC1371610lgi;
import X.C0U1U;
import X.C1371670lgo;
import X.C1384460m1R;
import X.C1H27;
import X.C1H2E;
import X.C1H2H;
import X.C1H2I;
import X.C1IGZ;
import X.InterfaceC769530U0m;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.os.Vibrator;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.setting.CoverToolsExperienceOpt;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.NleImagePreview;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes48.dex */
public final class NleImagePreview implements C1IGZ {
    public final Context a;
    public final String b;
    public SurfaceView c;
    public final FrameLayout d;
    public final PreviewElementEditView e;
    public final C1H2I f;
    public final C1H2E g;
    public final View h;
    public final ViewGroup.MarginLayoutParams i;
    public C0U1U j;
    public InterfaceC769530U0m k;
    public final Vibrator l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f12464m;
    public SimpleDraweeView n;
    public Animatable o;
    public boolean p;
    public final TransmitHandler q;
    public boolean r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12465t;
    public final Lazy u;

    public final void LIZLLL() {
        Vibrator vibrator = this.l;
        if (vibrator != null) {
            try {
                vibrator.vibrate(20L);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.edi.new4.pre2.v.nle19", "vir1", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // X.C1IGZ
    public final void LJJIJIIJI(String layerID) {
        Intrinsics.checkNotNullParameter(layerID, "layerID");
        LIZJ(layerID);
    }

    @Override // X.C1IGZ
    public final void LLIIL(AbstractC1371610lgi layer) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        LIZJ(layer.LIZ);
    }

    @Override // X.C1IGZ
    public final void LLJI(AbstractC1371610lgi layer) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        LIZJ(layer.LIZ);
    }

    @Override // X.C1IGZ
    public final void LJJIJIL(AbstractC1371610lgi lastLayer) {
        Intrinsics.checkNotNullParameter(lastLayer, "lastLayer");
        if (CoverToolsExperienceOpt.INSTANCE.enable()) {
            LIZIZ(null);
        }
        this.e.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r8) {
        /*
            r7 = this;
            r5 = r7
            X.0U1U r2 = r5.j
            if (r2 != 0) goto L6
            return
        L6:
            X.0lgi r0 = r2.LIZIZ()
            r4 = 1
            if (r0 == 0) goto L2e
            boolean r0 = X.C1384460m1R.LIZIZ(r0)
            if (r0 != r4) goto L2e
            X.0lgi r1 = r2.LIZIZ()
            boolean r0 = r1 instanceof X.C1371670lgo
            if (r0 == 0) goto L2e
            X.0lgo r1 = (X.C1371670lgo) r1
            if (r1 == 0) goto L2e
            boolean r0 = r1.LJIIIIZZ
            if (r0 != r4) goto L2e
        L23:
            kotlin.jvm.internal.ALambdaS22S1210000_29 r1 = new kotlin.jvm.internal.ALambdaS22S1210000_29
            r6 = 0
            r3 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            X.C620802Nn.LIZ(r1)
            return
        L2e:
            r4 = 0
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.NleImagePreview.LIZIZ(java.lang.String):void");
    }

    @Override // X.C1IGZ
    public final void LJJJI(String layerID) {
        C0U1U c0u1u;
        AbstractC1371610lgi abstractC1371610lgiLIZIZ;
        AbstractC1371610lgi abstractC1371610lgiLIZIZ2;
        Intrinsics.checkNotNullParameter(layerID, "layerID");
        C0U1U c0u1u2 = this.j;
        String str = null;
        if (c0u1u2 != null && (abstractC1371610lgiLIZIZ2 = c0u1u2.LIZIZ()) != null) {
            str = abstractC1371610lgiLIZIZ2.LIZ;
        }
        if (Intrinsics.areEqual(layerID, str) || (c0u1u = this.j) == null || (abstractC1371610lgiLIZIZ = c0u1u.LIZIZ()) == null || abstractC1371610lgiLIZIZ.LIZ == null) {
            this.e.LIZ();
        }
    }

    public final void LIZ(MotionEvent motionEvent) {
        AbstractC1371610lgi abstractC1371610lgiLIZIZ;
        AbstractC1371610lgi abstractC1371610lgiLIZIZ2;
        C1371670lgo c1371670lgo;
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        if (CoverToolsExperienceOpt.INSTANCE.enable()) {
            boolean z = false;
            if (this.p) {
                Animatable animatable = this.o;
                if (animatable != null) {
                    animatable.stop();
                }
                QmiHandler.removeCallbacksAndMessages2(this.q, null);
                LinearLayout linearLayout = this.f12464m;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                this.p = false;
                return;
            }
            C0U1U c0u1u = this.j;
            if (c0u1u != null && (abstractC1371610lgiLIZIZ = c0u1u.LIZIZ()) != null && C1384460m1R.LIZIZ(abstractC1371610lgiLIZIZ)) {
                C0U1U c0u1u2 = this.j;
                if (c0u1u2 != null) {
                    abstractC1371610lgiLIZIZ2 = c0u1u2.LIZIZ();
                } else {
                    abstractC1371610lgiLIZIZ2 = null;
                }
                if ((abstractC1371610lgiLIZIZ2 instanceof C1371670lgo) && (c1371670lgo = (C1371670lgo) abstractC1371610lgiLIZIZ2) != null && c1371670lgo.LJIIIIZZ) {
                    z = true;
                }
            }
            C1H2E c1h2e = this.g;
            C1H27 c1h27 = c1h2e.LJII;
            c1h27.LIZ = null;
            c1h27.LIZIZ = null;
            c1h27.LIZJ = null;
            if (!z) {
                c1h2e.onRotateTouchEvent(motionEvent);
            }
        }
        this.g.onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r6) {
        /*
            r5 = this;
            X.0U1U r2 = r5.j
            if (r2 != 0) goto L5
            return
        L5:
            r4 = 0
            r3 = 1
            if (r6 == 0) goto L4d
            X.0lgi r1 = r2.LIZIZ()
            r0 = 0
            if (r1 == 0) goto L12
            java.lang.String r0 = r1.LIZ
        L12:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto L4d
            com.ss.android.ugc.aweme.setting.CoverToolsExperienceOpt r0 = com.ss.android.ugc.aweme.setting.CoverToolsExperienceOpt.INSTANCE
            boolean r0 = r0.enable()
            if (r0 == 0) goto L44
            X.0lgi r0 = r2.LIZIZ()
            if (r0 == 0) goto L75
            boolean r0 = X.C1384460m1R.LIZIZ(r0)
            if (r0 != r3) goto L75
            X.0lgi r1 = r2.LIZIZ()
            boolean r0 = r1 instanceof X.C1371670lgo
            if (r0 == 0) goto L75
            X.0lgo r1 = (X.C1371670lgo) r1
            if (r1 == 0) goto L75
            boolean r0 = r1.LJIIIIZZ
            if (r0 != r3) goto L75
            r0 = 1
        L3d:
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewElementEditView r1 = r5.e
            r0 = r0 ^ 1
            r1.setCanShowEditRect(r0)
        L44:
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewElementEditView r0 = r5.e
            float[] r0 = r0.getElementBounds()
            r2.LIZJ(r6, r0)
        L4d:
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewElementEditView r0 = r5.e
            boolean r0 = r0.getShouldShowRule()
            if (r0 == 0) goto L6f
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewElementEditView r0 = r5.e
            float[] r0 = r0.getPreviewCenterPoint()
            r1 = 0
            r0[r4] = r1
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewElementEditView r0 = r5.e
            float[] r0 = r0.getPreviewCenterPoint()
            r0[r3] = r1
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewElementEditView r0 = r5.e
            float[] r0 = r0.getPreviewCenterPoint()
            r2.LIZLLL(r0)
        L6f:
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewElementEditView r0 = r5.e
            r0.postInvalidate()
            return
        L75:
            r0 = 0
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.NleImagePreview.LIZJ(java.lang.String):void");
    }

    @Override // X.C1IGZ
    public final void LJJIJIIJIL(AbstractC1371610lgi layer, AbstractC1371610lgi abstractC1371610lgi) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        LIZJ(layer.LIZ);
        if (CoverToolsExperienceOpt.INSTANCE.enable()) {
            LIZIZ(layer.LIZ);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.1H2J] */
    public NleImagePreview(Context context, PreviewViewLayout previewViewLayout) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(previewViewLayout, "previewViewLayout");
        this.a = context;
        this.b = "NleImagePreview";
        this.f = new C1H2I(this);
        this.g = new C1H2E(context, new C1H2H() { // from class: X.1H2J
            public boolean LIZ;

            @Override // X.C1H2H
            public final void LIZLLL(MotionEvent e) {
                String str;
                AbstractC1371610lgi abstractC1371610lgiLIZIZ;
                Intrinsics.checkNotNullParameter(e, "e");
                C765610Tts.LIZ(this.LIZIZ.b, "onGestureStart");
                this.LIZIZ.e.setShouldShowRule(true);
                NleImagePreview nleImagePreview = this.LIZIZ;
                C0U1U c0u1u = nleImagePreview.j;
                if (c0u1u != null && (abstractC1371610lgiLIZIZ = c0u1u.LIZIZ()) != null) {
                    str = abstractC1371610lgiLIZIZ.LIZ;
                } else {
                    str = null;
                }
                nleImagePreview.LIZJ(str);
                if (this.LIZIZ.e.getShowingEditRect() && this.LIZIZ.e.getRotateRectF().contains(e.getX(), e.getY())) {
                    this.LIZ = true;
                    return;
                }
                C1H2I c1h2i = this.LIZIZ.f;
                if (c1h2i != null) {
                    c1h2i.LIZLLL(e);
                }
            }

            @Override // X.C1H2H
            public final void onSingleTapUp(MotionEvent e) {
                AbstractC1371610lgi abstractC1371610lgiLIZIZ;
                AbstractC1371610lgi abstractC1371610lgiLIZIZ2;
                String str;
                C0U1U c0u1u;
                NewCoverMob newCoverMob;
                Intrinsics.checkNotNullParameter(e, "e");
                C765610Tts.LIZ(this.LIZIZ.b, "onSingleTap");
                if (this.LIZIZ.e.getShowingEditRect() && this.LIZIZ.e.getDeleteRectF().contains(e.getX(), e.getY())) {
                    C0U1U c0u1u2 = this.LIZIZ.j;
                    if (c0u1u2 != null) {
                        abstractC1371610lgiLIZIZ = c0u1u2.LIZIZ();
                    } else {
                        abstractC1371610lgiLIZIZ = null;
                    }
                    Activity activityLIZJ = C703150RbK.LIZJ(this.LIZIZ.a);
                    Intrinsics.checkNotNull(activityLIZJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    ObjectContainer objectContainerLJFF = AlsDSLKt.LIZJ((FragmentActivity) activityLIZJ).LJFF();
                    if (objectContainerLJFF != null && (newCoverMob = (NewCoverMob) objectContainerLJFF.LJIILIIL(null, NewCoverMob.class)) != null) {
                        newCoverMob.LJIJ(abstractC1371610lgiLIZIZ);
                    }
                    this.LIZIZ.e.LIZ();
                    C765610Tts.LIZ(this.LIZIZ.b, "removeCurrentLayer");
                    C1H2I c1h2i = this.LIZIZ.f;
                    C0U1U c0u1u3 = c1h2i.LJFF.j;
                    if (c0u1u3 != null && (abstractC1371610lgiLIZIZ2 = c0u1u3.LIZIZ()) != null && (str = abstractC1371610lgiLIZIZ2.LIZ) != null && (c0u1u = c1h2i.LJFF.j) != null) {
                        c0u1u.LJIILLIIL(str, false);
                        return;
                    }
                    return;
                }
                C1H2I c1h2i2 = this.LIZIZ.f;
                if (c1h2i2 != null) {
                    c1h2i2.onSingleTapUp(e);
                }
            }

            @Override // X.C1H2H
            public final void LIZJ(C1H27 data) {
                float f;
                float f2;
                Intrinsics.checkNotNullParameter(data, "data");
                String str = this.LIZIZ.b;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onGestureChanged ");
                sb.append(data);
                C765610Tts.LIZ(str, StringBuilderCache.release(sb));
                C1H2G c1h2g = data.LIZ;
                if (this.LIZ && c1h2g != null) {
                    Pair<Float, Float> centerCoordinate = this.LIZIZ.e.getCenterCoordinate();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("旋转缩放中心 x=");
                    sb2.append(centerCoordinate.getFirst().floatValue());
                    sb2.append(", y=");
                    sb2.append(centerCoordinate.getSecond().floatValue());
                    C765610Tts.LIZ("johnny", StringBuilderCache.release(sb2));
                    float x = (c1h2g.LIZ.getX() + c1h2g.LIZIZ) - centerCoordinate.getFirst().floatValue();
                    float y = (c1h2g.LIZ.getY() + c1h2g.LIZJ) - centerCoordinate.getSecond().floatValue();
                    float x2 = c1h2g.LIZ.getX() - centerCoordinate.getFirst().floatValue();
                    float y2 = c1h2g.LIZ.getY() - centerCoordinate.getSecond().floatValue();
                    double d = 2;
                    float fSqrt = (float) Math.sqrt(((float) Math.pow(x, d)) + ((float) Math.pow(y, d)));
                    float fSqrt2 = (float) Math.sqrt(((float) Math.pow(x2, d)) + ((float) Math.pow(y2, d)));
                    float f3 = 288;
                    float f4 = 2;
                    float f5 = 12;
                    double d2 = 2.0f;
                    double dAbs = (float) Math.abs(1.5707963267948966d - this.LIZIZ.e.getEditRectAlpha());
                    float fSqrt3 = (float) Math.sqrt((((float) Math.pow(fSqrt, d)) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - ((((fSqrt * f4) * MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) * ((float) Math.sqrt(d2))) * ((float) Math.cos(dAbs))));
                    float fSqrt4 = (float) Math.sqrt((((float) Math.pow(fSqrt2, d)) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - ((((f4 * fSqrt2) * MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) * ((float) Math.sqrt(d2))) * ((float) Math.cos(dAbs))));
                    if (fSqrt2 < MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                        f = 1.0f;
                    } else {
                        f = fSqrt4 / fSqrt3;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("缩放 scale=");
                    sb3.append(f);
                    C765610Tts.LIZ("johnnny", StringBuilderCache.release(sb3));
                    float degrees = (float) Math.toDegrees((float) Math.atan(y / x));
                    float degrees2 = (float) Math.toDegrees((float) Math.atan(y2 / x2));
                    if (x * x2 >= 0.0f) {
                        f2 = degrees2 - degrees;
                    } else {
                        f2 = (180.0f + degrees2) - degrees;
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("alphaA=");
                    sb4.append(degrees);
                    sb4.append(", alphaB=");
                    sb4.append(degrees2);
                    sb4.append(", 旋转角度 rotation=");
                    sb4.append(f2);
                    C765610Tts.LIZ("johnny", StringBuilderCache.release(sb4));
                    C1H27 c1h27 = new C1H27(null, Float.valueOf(-f2), Float.valueOf(f));
                    C1H2I c1h2i = this.LIZIZ.f;
                    if (c1h2i != null) {
                        c1h2i.LIZJ(c1h27);
                        return;
                    }
                    return;
                }
                C1H2I c1h2i2 = this.LIZIZ.f;
                if (c1h2i2 == null) {
                    return;
                }
                c1h2i2.LIZJ(data);
            }

            @Override // X.C1H2H
            public final void LIZIZ(MotionEvent downEvent, MotionEvent moveEvent) {
                Intrinsics.checkNotNullParameter(downEvent, "downEvent");
                Intrinsics.checkNotNullParameter(moveEvent, "moveEvent");
                this.LIZIZ.f.LIZIZ(downEvent, moveEvent);
            }

            @Override // X.C1H2H
            public final void LIZ(boolean z, boolean z2, boolean z3) {
                String str;
                AbstractC1371610lgi abstractC1371610lgiLIZIZ;
                String str2 = this.LIZIZ.b;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onGestureEnd moved=");
                sb.append(z);
                sb.append(",rotated=");
                sb.append(z2);
                sb.append(",scaled=");
                sb.append(z3);
                C765610Tts.LIZ(str2, StringBuilderCache.release(sb));
                this.LIZIZ.e.setShouldShowRule(false);
                this.LIZ = false;
                NleImagePreview nleImagePreview = this.LIZIZ;
                C0U1U c0u1u = nleImagePreview.j;
                if (c0u1u != null && (abstractC1371610lgiLIZIZ = c0u1u.LIZIZ()) != null) {
                    str = abstractC1371610lgiLIZIZ.LIZ;
                } else {
                    str = null;
                }
                nleImagePreview.LIZJ(str);
                C1H2I c1h2i = this.LIZIZ.f;
                if (c1h2i != null) {
                    c1h2i.LIZ(z, z2, z3);
                }
            }
        });
        this.i = new ViewGroup.MarginLayoutParams(0, 0);
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "NleImagePreview_<init>_handler");
        this.q = transmitHandler;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(519));
        this.s = lazy;
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.f12465t = ((Keva) value).getBoolean("has_show_gesture_guide", false);
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 675));
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d030c, previewViewLayout);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(previewViewLayout, R.id.ugg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (PreviewElementEditView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(previewViewLayout, R.id.zj7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (CoverToolsExperienceOpt.INSTANCE.enable()) {
            this.n = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(previewViewLayout, R.id.jxz);
            LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(previewViewLayout, R.id.jxy);
            this.f12464m = linearLayout;
            if (this.f12465t) {
                if (linearLayout != null) {
                    UtilityKotlinExtentionsKt.setVisibilityGone(linearLayout);
                }
            } else if (linearLayout != null) {
                UtilityKotlinExtentionsKt.setVisibilityVisible(linearLayout);
            }
            Fresco.initialize(context);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(previewViewLayout, R.id.zj8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Object systemService = context.getSystemService("vibrator");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        this.l = (Vibrator) systemService;
    }
}
