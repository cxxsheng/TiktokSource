package com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view;

import X.AbstractC765770Tu8;
import X.C0SOF;
import X.C0U12;
import X.C0U14;
import X.C0XNL;
import X.C1883160yzn;
import X.C759160TjT;
import X.C765610Tts;
import X.C765780Tu9;
import X.C769600U0t;
import X.InterfaceC679930Qey;
import X.InterfaceC769530U0m;
import X.InterfaceC769660U0z;
import Y.ACallableS113S0200000_18;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.view.GestureDetectorCompat;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.cutsame.util.Size;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.SimpleOnGestureListenerProxy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.property.CoverAutoCutFrameExp;
import com.ss.android.ugc.aweme.setting.CoverToolsExperienceOpt;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ratio.AspectRatio;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.NleImagePreview;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewViewLayout;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PreviewViewLayout extends RelativeLayout {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f12468t = 0;
    public Size a;
    public AspectRatio b;
    public final TransmitHandler c;
    public Size d;
    public InterfaceC769530U0m e;
    public C769600U0t f;
    public NleImagePreview g;
    public List<InterfaceC769660U0z> h;
    public AbstractC765770Tu8 i;
    public MutableLiveData<Integer> j;
    public int k;
    public final ViewGroup.MarginLayoutParams l;

    /* renamed from: m, reason: collision with root package name */
    public final ViewGroup.MarginLayoutParams f12469m;
    public final GestureDetectorCompat n;
    public InterfaceC679930Qey o;
    public boolean p;
    public final C0U12 q;
    public volatile boolean r;
    public boolean s;

    public static final class Companion {
    }

    public final AspectRatio getAspectRatio() {
        return this.b;
    }

    public final C769600U0t getImageViewPreview() {
        return this.f;
    }

    public final List<InterfaceC769660U0z> getOnPreviewLayoutCompleteListeners() {
        return this.h;
    }

    public final boolean getRecommendCoverIsShow() {
        return this.p;
    }

    public final Size getVideoResSize() {
        return this.a;
    }

    private final int getHorizontalPadding() {
        int i;
        if (this.p && Intrinsics.areEqual(this.b, AspectRatio.Ratio3_4.INSTANCE)) {
            i = 45;
        } else {
            i = 20;
        }
        return C0SOF.LIZ(i);
    }

    public final void LJI() {
        InterfaceC679930Qey interfaceC679930Qey = this.o;
        if (interfaceC679930Qey != null && interfaceC679930Qey.isShowing()) {
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
        c1883160yzn.LIZIZ = false;
        c1883160yzn.LIZLLL = false;
        c1883160yzn.LJIIIIZZ = R.color.transparent;
        InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(context, 1530, creativeStyleProgressBuilder);
        this.o = interfaceC679930QeyLIZ;
        interfaceC679930QeyLIZ.show();
    }

    public final void LIZJ() {
        LinearLayout linearLayout;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPreviewResSizeChanged previewMaxHeight=");
        sb.append(this.k);
        sb.append(" videoPreview(");
        sb.append(this.a.width);
        sb.append(',');
        sb.append(this.a.height);
        sb.append(") isVertical=");
        sb.append(C0U14.LIZ(this.d));
        sb.append(",previewResSize=(");
        sb.append(this.d.width);
        sb.append(',');
        sb.append(this.d.height);
        sb.append("), previewRatio = ");
        Intrinsics.checkNotNullParameter(this.d, "<this>");
        sb.append(r2.width / r2.height);
        C765610Tts.LIZ("PreviewViewLayout", StringBuilderCache.release(sb));
        if (this.k != -1) {
            AspectRatio aspectRatio = this.b;
            AspectRatio.RatioNone ratioNone = AspectRatio.RatioNone.INSTANCE;
            if (!Intrinsics.areEqual(aspectRatio, ratioNone)) {
                ViewGroup.MarginLayoutParams marginLayoutParams = this.f12469m;
                ViewGroup.MarginLayoutParams marginLayoutParams2 = this.l;
                int screenWidth = UIUtils.getScreenWidth(getContext());
                int horizontalPadding = getHorizontalPadding();
                C0SOF.LIZ(20);
                int i = this.k;
                AspectRatio aspectRatio2 = this.b;
                AspectRatio.Ratio16_10 ratio16_10 = AspectRatio.Ratio16_10.INSTANCE;
                if (Intrinsics.areEqual(aspectRatio2, ratio16_10) && C0U14.LIZ(this.a)) {
                    this.b = AspectRatio.Ratio3_4.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("newCoverEdit video Model size(");
                    sb2.append(this.a.width);
                    sb2.append(',');
                    sb2.append(this.a.height);
                    sb2.append("),config = ");
                    AbstractC765770Tu8 abstractC765770Tu8 = this.i;
                    if (abstractC765770Tu8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("config");
                        abstractC765770Tu8 = null;
                    }
                    sb2.append(abstractC765770Tu8);
                    sb2.append(" ,previewHeight =");
                    sb2.append(this.k);
                    IllegalStateException illegalStateException = new IllegalStateException(StringBuilderCache.release(sb2));
                    CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                    CrashlyticsWrapper.logException(illegalStateException);
                }
                int i2 = screenWidth - (horizontalPadding * 2);
                if (Intrinsics.areEqual(this.b, ratio16_10)) {
                    int value = (int) (i2 / ratio16_10.getValue());
                    marginLayoutParams2.width = i2;
                    marginLayoutParams2.height = value;
                    marginLayoutParams2.leftMargin = horizontalPadding;
                    marginLayoutParams2.topMargin = (this.k - value) / 2;
                    if (CoverAutoCutFrameExp.LIZ()) {
                        marginLayoutParams2.topMargin -= C0SOF.LIZ(18);
                    }
                } else {
                    AspectRatio.Ratio3_4 ratio3_4 = AspectRatio.Ratio3_4.INSTANCE;
                    int value2 = (int) (i2 / ratio3_4.getValue());
                    if (value2 > i) {
                        marginLayoutParams2.height = i;
                        int value3 = (int) (i * ratio3_4.getValue());
                        marginLayoutParams2.width = value3;
                        marginLayoutParams2.leftMargin = (screenWidth - value3) / 2;
                        marginLayoutParams2.topMargin = 0;
                    } else {
                        marginLayoutParams2.width = i2;
                        marginLayoutParams2.height = value2;
                        marginLayoutParams2.leftMargin = horizontalPadding;
                        marginLayoutParams2.topMargin = (this.k - value2) / 2;
                        if (CoverAutoCutFrameExp.LIZ()) {
                            marginLayoutParams2.topMargin -= C0SOF.LIZ(18);
                        }
                    }
                }
                marginLayoutParams.width = screenWidth;
                marginLayoutParams.height = this.k;
                C769600U0t c769600U0t = this.f;
                if (c769600U0t != null) {
                    AbstractC765770Tu8 config = this.i;
                    if (config == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("config");
                        config = null;
                    }
                    Size videoSize = this.a;
                    AspectRatio aspectRatio3 = this.b;
                    Intrinsics.checkNotNullParameter(config, "config");
                    Intrinsics.checkNotNullParameter(videoSize, "videoSize");
                    Intrinsics.checkNotNullParameter(aspectRatio3, "aspectRatio");
                    c769600U0t.a.getLayoutParams().width = marginLayoutParams.width;
                    c769600U0t.a.getLayoutParams().height = marginLayoutParams.height;
                    int i3 = marginLayoutParams2.leftMargin;
                    int i4 = marginLayoutParams2.topMargin;
                    Rect rect = new Rect(i3, i4, marginLayoutParams2.width + i3, marginLayoutParams2.height + i4);
                    c769600U0t.a.setDisplayWindowRect(rect);
                    c769600U0t.b.getLayoutParams().width = marginLayoutParams.width;
                    c769600U0t.b.getLayoutParams().height = marginLayoutParams.height;
                    PreviewBoxView previewBoxView = c769600U0t.b;
                    previewBoxView.e.set(rect);
                    previewBoxView.LIZ();
                    previewBoxView.invalidate();
                    c769600U0t.c.setRect(rect);
                    if (!Intrinsics.areEqual(c769600U0t.f, ratioNone)) {
                        c769600U0t.a.LJIILIIL();
                    }
                    c769600U0t.f = aspectRatio3;
                    c769600U0t.a.setPivotX(marginLayoutParams.width / 2);
                    c769600U0t.a.setPivotY(0.0f);
                    c769600U0t.b.setPivotX(marginLayoutParams.width / 2);
                    c769600U0t.b.setPivotY(0.0f);
                }
                NleImagePreview nleImagePreview = this.g;
                if (nleImagePreview != null) {
                    AbstractC765770Tu8 config2 = this.i;
                    if (config2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("config");
                        config2 = null;
                    }
                    Size videoSize2 = this.a;
                    AspectRatio aspectRatio4 = this.b;
                    Intrinsics.checkNotNullParameter(config2, "config");
                    Intrinsics.checkNotNullParameter(videoSize2, "videoSize");
                    Intrinsics.checkNotNullParameter(aspectRatio4, "aspectRatio");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onPreviewSizeChanged nleImagePreviewLp (");
                    sb3.append(marginLayoutParams2.width);
                    sb3.append(',');
                    sb3.append(marginLayoutParams2.height);
                    sb3.append("),topMargin = ");
                    sb3.append(marginLayoutParams2.topMargin);
                    C765610Tts.LIZ("NleImagePreview", StringBuilderCache.release(sb3));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(nleImagePreview.e, new RelativeLayout.LayoutParams(marginLayoutParams2));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(nleImagePreview.h, new RelativeLayout.LayoutParams(marginLayoutParams2));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(nleImagePreview.d, new RelativeLayout.LayoutParams(marginLayoutParams2));
                    if (CoverToolsExperienceOpt.INSTANCE.enable() && (linearLayout = nleImagePreview.f12464m) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new RelativeLayout.LayoutParams(marginLayoutParams2));
                    }
                    C759160TjT.LJ(nleImagePreview.d);
                    nleImagePreview.d.setPivotX(marginLayoutParams2.width / 2);
                    nleImagePreview.d.setPivotY(0.0f);
                    nleImagePreview.e.setPivotX(marginLayoutParams2.width / 2);
                    nleImagePreview.e.setPivotY(0.0f);
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = nleImagePreview.i;
                    int i5 = marginLayoutParams3.width;
                    int i6 = marginLayoutParams2.width;
                    if (i5 != i6 || marginLayoutParams3.height != marginLayoutParams2.height || nleImagePreview.c == null) {
                        marginLayoutParams3.width = i6;
                        marginLayoutParams3.height = marginLayoutParams2.height;
                        marginLayoutParams3.topMargin = marginLayoutParams2.topMargin;
                        SurfaceView surfaceView = nleImagePreview.c;
                        if (surfaceView != null) {
                            InterfaceC769530U0m interfaceC769530U0m = nleImagePreview.k;
                            if (interfaceC769530U0m != null) {
                                interfaceC769530U0m.LJIILIIL(surfaceView);
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(nleImagePreview.d, surfaceView);
                        }
                        SurfaceView surfaceView2 = new SurfaceView(nleImagePreview.d.getContext());
                        nleImagePreview.d.addView(surfaceView2, -1, -1);
                        InterfaceC769530U0m interfaceC769530U0m2 = nleImagePreview.k;
                        if (interfaceC769530U0m2 != null) {
                            interfaceC769530U0m2.LIZ(surfaceView2);
                        }
                        nleImagePreview.c = surfaceView2;
                    }
                }
                for (InterfaceC769660U0z interfaceC769660U0z : this.h) {
                    if (interfaceC769660U0z != null) {
                        AbstractC765770Tu8 abstractC765770Tu82 = this.i;
                        if (abstractC765770Tu82 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("config");
                            abstractC765770Tu82 = null;
                        }
                        interfaceC769660U0z.LIZ(abstractC765770Tu82, this.a, this.b, marginLayoutParams, marginLayoutParams2);
                    }
                }
            }
        }
    }

    public final void setRecommendCoverIsShow(boolean z) {
        this.p = z;
    }

    public final void setOnPreviewLayoutCompleteListeners(List<InterfaceC769660U0z> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.h = list;
    }

    public final void setVideoResSize(Size size) {
        Intrinsics.checkNotNullParameter(size, "<set-?>");
        this.a = size;
    }

    public final void LIZ(Function1<? super Bitmap, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C769600U0t c769600U0t = this.f;
        if (c769600U0t != null) {
            Task.callInBackground(new ACallableS113S0200000_18(new ALambdaS886S0100000_2(callback, (Function1<? super Bitmap, Unit>) 353), c769600U0t, 1));
        }
    }

    public final MotionEvent LIZIZ(MotionEvent motionEvent) {
        if (this.g == null) {
            return motionEvent;
        }
        motionEvent.offsetLocation(-r2.d.getLeft(), -r2.d.getTop());
        return motionEvent;
    }

    public final void LJFF(Size size) {
        Intrinsics.checkNotNullParameter(size, "size");
        Size size2 = this.d;
        Intrinsics.checkNotNullParameter(size2, "<this>");
        if (size2.width == size.width && size2.height == size.height) {
            return;
        }
        this.d = size;
        LIZJ();
    }

    public final void LIZLLL(int i) {
        AbstractC765770Tu8 abstractC765770Tu8 = this.i;
        if (abstractC765770Tu8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            abstractC765770Tu8 = null;
        }
        if (Intrinsics.areEqual(abstractC765770Tu8, C765780Tu9.LIZ)) {
            if (LJ(3)) {
                C769600U0t c769600U0t = this.f;
                if (c769600U0t != null) {
                    c769600U0t.LIZ(i, false);
                    return;
                }
                return;
            }
            C769600U0t c769600U0t2 = this.f;
            if (c769600U0t2 == null) {
                return;
            }
            QmiHandler.removeMessages2(c769600U0t2.e, 0);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(true, ev, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.pre2.v.PreviewViewLayout", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_preview_view_PreviewViewLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setPreviewHeight(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPreviewHeight height = ");
        sb.append(i);
        C765610Tts.LIZ("PreviewViewLayout", StringBuilderCache.release(sb));
        if (i != this.k) {
            this.k = i;
            LIZJ();
            getLayoutParams().height = this.k;
            getLayoutParams().width = UIUtils.getScreenWidth(getContext());
            setPivotX(getLayoutParams().width / 2);
            setPivotY(0.0f);
            requestLayout();
        }
    }

    public final boolean LJ(int i) {
        MutableLiveData<Integer> mutableLiveData = this.j;
        MutableLiveData<Integer> mutableLiveData2 = null;
        if (mutableLiveData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewStateLiveData");
            mutableLiveData = null;
        }
        Integer value = mutableLiveData.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("previewState currentState= ");
        sb.append(value);
        sb.append(",dest = ");
        sb.append(i);
        C765610Tts.LIZ("PreviewViewLayout", StringBuilderCache.release(sb));
        if (value == null || value.intValue() != i) {
            if (i == 1 && (value == null || value.intValue() != 2)) {
                C765610Tts.LIZ("PreviewViewLayout", "previewState cancel ,because PREVIEW_STATE_NLE must be changed from PREVIEW_STATE_NLE_RENDERING ");
                return false;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        QmiHandler.removeCallbacks2(this.c, this.q);
                        InterfaceC679930Qey interfaceC679930Qey = this.o;
                        if (interfaceC679930Qey != null) {
                            interfaceC679930Qey.dismiss();
                            this.o = null;
                        }
                        NleImagePreview nleImagePreview = this.g;
                        if (nleImagePreview != null) {
                            nleImagePreview.h.setVisibility(0);
                            nleImagePreview.e.LIZ();
                            nleImagePreview.e.setVisibility(8);
                        }
                        C769600U0t c769600U0t = this.f;
                        if (c769600U0t != null) {
                            C759160TjT.LJ(c769600U0t.a);
                            C759160TjT.LJ(c769600U0t.c);
                            C759160TjT.LJ(c769600U0t.b);
                        }
                    }
                } else {
                    this.c.postDelayed(this.q, 500L);
                    NleImagePreview nleImagePreview2 = this.g;
                    if (nleImagePreview2 != null) {
                        nleImagePreview2.h.setVisibility(0);
                    }
                }
            } else {
                QmiHandler.removeCallbacks2(this.c, this.q);
                InterfaceC679930Qey interfaceC679930Qey2 = this.o;
                if (interfaceC679930Qey2 != null) {
                    interfaceC679930Qey2.dismiss();
                    this.o = null;
                }
                NleImagePreview nleImagePreview3 = this.g;
                if (nleImagePreview3 != null) {
                    nleImagePreview3.h.setVisibility(8);
                    nleImagePreview3.e.setVisibility(0);
                }
                C769600U0t c769600U0t2 = this.f;
                if (c769600U0t2 != null) {
                    C759160TjT.LIZIZ(c769600U0t2.a);
                    C759160TjT.LIZIZ(c769600U0t2.c);
                    C759160TjT.LIZIZ(c769600U0t2.b);
                }
            }
            MutableLiveData<Integer> mutableLiveData3 = this.j;
            if (mutableLiveData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewStateLiveData");
            } else {
                mutableLiveData2 = mutableLiveData3;
            }
            mutableLiveData2.setValue(Integer.valueOf(i));
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r6.j
            java.lang.String r3 = "previewStateLiveData"
            r2 = 0
            if (r0 != 0) goto L10
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r0 = r2
        L10:
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            r5 = 1
            if (r0 == 0) goto L20
            int r1 = r0.intValue()
            r0 = 3
            if (r1 == r0) goto L37
        L20:
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r6.j
            if (r0 != 0) goto L28
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r0 = r2
        L28:
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L45
            int r1 = r0.intValue()
            r0 = 2
            if (r1 != r0) goto L45
        L37:
            X.0U0t r0 = r6.f
            if (r0 == 0) goto L40
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewPinchView r0 = r0.a
            r0.onTouchEvent(r7)
        L40:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            if (r0 == 0) goto Lad
            goto L8e
        L45:
            int r0 = r7.getActionMasked()
            r2 = 0
            if (r0 != 0) goto L5f
            X.0U0m r0 = r6.e
            if (r0 == 0) goto L77
            X.0U1U r0 = r0.LJIJI()
            if (r0 == 0) goto L77
            X.0lgi r0 = r0.LIZIZ()
            if (r0 == 0) goto L77
            r0 = 1
        L5d:
            r6.s = r0
        L5f:
            int r1 = r7.getActionMasked()
            r0 = 5
            if (r1 != r0) goto L79
            boolean r0 = r6.s
            if (r0 != 0) goto L79
            r6.LIZLLL(r2)
            X.0U0t r0 = r6.f
            if (r0 == 0) goto L40
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewPinchView r0 = r0.a
            r0.onTouchEvent(r7)
            goto L40
        L77:
            r0 = 0
            goto L5d
        L79:
            boolean r0 = r6.s
            if (r0 == 0) goto L88
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.NleImagePreview r0 = r6.g
            if (r0 == 0) goto L40
            r6.LIZIZ(r7)
            r0.LIZ(r7)
            goto L40
        L88:
            androidx.core.view.GestureDetectorCompat r0 = r6.n
            r0.onTouchEvent(r7)
            goto L40
        L8e:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> La0
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> La0
            if (r0 == 0) goto Lac
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> La0
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> La0
            if (r0 == 0) goto Lac
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> La0
            return r5
        La0:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sho.edi.new4.pre2.v.PreviewViewLayout"
            java.lang.String r0 = "com_ss_android_ugc_aweme_shortvideo_edit_newcover_preview_view_PreviewViewLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lac:
            return r5
        Lad:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewViewLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0U12] */
    public PreviewViewLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Size(0, 0);
        this.b = AspectRatio.RatioNone.INSTANCE;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PreviewViewLayout_<init>_previewHandler");
        this.c = transmitHandler;
        this.d = new Size(0, 0);
        this.h = new ArrayList();
        this.k = -1;
        this.l = new ViewGroup.MarginLayoutParams(-1, -1);
        this.f12469m = new ViewGroup.MarginLayoutParams(-1, -1);
        this.n = new GestureDetectorCompat(context, new SimpleOnGestureListenerProxy() { // from class: X.0U0u
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onShowPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.LIZLLL(0);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent downEvent) {
                Intrinsics.checkNotNullParameter(downEvent, "downEvent");
                C769600U0t imageViewPreview = this.a.getImageViewPreview();
                if (imageViewPreview != null) {
                    imageViewPreview.a.onTouchEvent(downEvent);
                }
                PreviewViewLayout previewViewLayout = this.a;
                NleImagePreview nleImagePreview = previewViewLayout.g;
                if (nleImagePreview != null) {
                    previewViewLayout.LIZIZ(downEvent);
                    nleImagePreview.LIZ(downEvent);
                    return true;
                }
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent upEvent) {
                Intrinsics.checkNotNullParameter(upEvent, "upEvent");
                C769600U0t imageViewPreview = this.a.getImageViewPreview();
                if (imageViewPreview != null) {
                    imageViewPreview.a.onTouchEvent(upEvent);
                }
                PreviewViewLayout previewViewLayout = this.a;
                NleImagePreview nleImagePreview = previewViewLayout.g;
                if (nleImagePreview != null) {
                    previewViewLayout.LIZIZ(upEvent);
                    nleImagePreview.LIZ(upEvent);
                }
                return super.onSingleTapUp(upEvent);
            }

            @Override // com.ss.android.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent moveEvent, float f, float f2) {
                Intrinsics.checkNotNullParameter(moveEvent, "moveEvent");
                this.a.LIZLLL(0);
                return true;
            }
        });
        this.q = new Runnable() { // from class: X.0U12
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJI();
            }
        };
        this.r = true;
    }
}
