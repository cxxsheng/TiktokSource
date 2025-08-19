package com.ss.android.ugc.jingxuan.preview.video;

import X.C1362950lSk;
import X.C2301741EwT;
import X.InterfaceC680210QfQ;
import Y.ACListenerS17S0201000_29;
import Y.ACListenerS29S0300000_29;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfigHolder;
import com.ss.android.ugc.aweme.o.oseekbar.model.SeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.view.OSeekBar;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.jingxuan.preview.video.ExpandableButtonView;
import com.ss.android.ugc.jingxuan.preview.video.VideoPreviewScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class VideoPreviewScene extends UIScene<C2301741EwT, C1362950lSk> implements SeekBar.OnSeekBarChangeListener, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f14045m;
    public final Lazy n;
    public boolean o;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final ConstraintLayout LLJJIJIL() {
        return (ConstraintLayout) this.g.getValue();
    }

    public final ExpandableButtonView LLJJJ() {
        return (ExpandableButtonView) this.e.getValue();
    }

    public final DuxTextView LLJJJIL() {
        return (DuxTextView) this.f14045m.getValue();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        this.o = true;
        View view = (View) this.h.getValue();
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.o = false;
        getUiActions().LIZLLL.invoke();
        View view = (View) this.j.getValue();
        if (view != null) {
            ViewExtensionsKt.LJIIIIZZ(view);
        }
        View view2 = (View) this.n.getValue();
        if (view2 != null) {
            ViewExtensionsKt.LJIIIIZZ(view2);
        }
    }

    public VideoPreviewScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 442));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 443));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 438));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1259));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 441));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 437));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 440));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 445));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 447));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 436));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 444));
        this.f14045m = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 446));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 439));
    }

    public final SpannableString LLJJIJIIJIL(String str, String str2) {
        SpannableString spannableString = new SpannableString(str);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0624f3)), 0, str2.length(), 17);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060291)), str2.length(), str.length(), 17);
            Result.m1866constructorimpl(Unit.INSTANCE);
            return spannableString;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.jin1.pre2.vi.vid200", "des1for", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return spannableString;
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Button buttonCollapsed;
        Button[] buttons;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.jingxuan.preview.video.VideoPreviewScene$initStatus$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C2301741EwT) obj).LJFF);
            }
        }, null, new ALambdaS917S0100000_33(this, 613), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.jingxuan.preview.video.VideoPreviewScene$initStatus$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C2301741EwT) obj).LIZLLL);
            }
        }, null, new ALambdaS917S0100000_33(this, 614), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.jingxuan.preview.video.VideoPreviewScene$initStatus$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2301741EwT) obj).LIZ;
            }
        }, null, new ALambdaS921S0100000_37(this, 599), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.jingxuan.preview.video.VideoPreviewScene$initStatus$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2301741EwT) obj).LJ;
            }
        }, null, new ALambdaS900S0100000_16(this, 1382), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.jingxuan.preview.video.VideoPreviewScene$initStatus$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2301741EwT) obj).LJII;
            }
        }, null, new ALambdaS934S0100000_50(this, 274), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.jingxuan.preview.video.VideoPreviewScene$initStatus$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2301741EwT) obj).LJI;
            }
        }, null, new ALambdaS917S0100000_33(this, 612), 2, null);
        OSeekBar oSeekBar = (OSeekBar) this.f.getValue();
        if (oSeekBar != null) {
            oSeekBar.setMax(100);
            Lazy lazy = OSeekbarConfigHolder.LIZ;
            SeekbarConfig seekbarConfig = new SeekbarConfig();
            seekbarConfig.getBackgroundConfig().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#262626"));
            seekbarConfig.getProgressConfig().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#939393"));
            seekbarConfig.getThumbConfig().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#8f8f8f"));
            oSeekBar.setDefaultStyleConfig(seekbarConfig);
            SeekbarConfig seekbarConfigLIZIZ = OSeekbarConfigHolder.LIZIZ();
            seekbarConfigLIZIZ.getBackgroundConfig().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4c4c4c"));
            seekbarConfigLIZIZ.getProgressConfig().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#c9c9c9"));
            seekbarConfigLIZIZ.getThumbConfig().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
            oSeekBar.setActiveStyleConfig(seekbarConfigLIZIZ);
            SeekbarConfig seekbarConfigLIZJ = OSeekbarConfigHolder.LIZJ();
            seekbarConfigLIZJ.getBackgroundConfig().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#262626"));
            seekbarConfigLIZJ.getProgressConfig().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#e9e9e9"));
            seekbarConfigLIZJ.getThumbConfig().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
            oSeekBar.setDragStyleConfig(seekbarConfigLIZJ);
            oSeekBar.LIZIZ(this);
        }
        ConstraintLayout constraintLayoutLLJJIJIL = LLJJIJIL();
        if (constraintLayoutLLJJIJIL != null && (viewTreeObserver = constraintLayoutLLJJIJIL.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.05Z2
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ConstraintLayout constraintLayoutLLJJIJIL2 = this.a.LLJJIJIL();
                    Intrinsics.checkNotNull(constraintLayoutLLJJIJIL2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(constraintLayoutLLJJIJIL2.getViewTreeObserver(), this);
                    ConstraintLayout constraintLayoutLLJJIJIL3 = this.a.LLJJIJIL();
                    Intrinsics.checkNotNull(constraintLayoutLLJJIJIL3);
                    VideoPreviewScene videoPreviewScene = this.a;
                    ViewGroup.LayoutParams layoutParams = constraintLayoutLLJJIJIL3.getLayoutParams();
                    if (layoutParams != null) {
                        Intrinsics.checkNotNull(videoPreviewScene.LLJJIJIL());
                        layoutParams.height = (int) (r0.getMeasuredWidth() / (ScreenUtils.getScreenWidth(videoPreviewScene.getActivity()) / ScreenUtils.getScreenHeight(videoPreviewScene.getActivity())));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayoutLLJJIJIL3, layoutParams);
                        SurfaceView surfaceView = new SurfaceView(this.a.getActivity());
                        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-1, -1);
                        ConstraintLayout constraintLayoutLLJJIJIL4 = this.a.LLJJIJIL();
                        Intrinsics.checkNotNull(constraintLayoutLLJJIJIL4);
                        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayoutLLJJIJIL4, R.id.i4k);
                        if (viewGroup != null) {
                            viewGroup.addView(surfaceView, layoutParams2);
                        }
                        this.a.LLJJIJIL();
                        this.a.getUiActions().LIZ.invoke(surfaceView);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(surfaceView, new ACListenerS40S0100000_2(this.a, 4460));
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            });
        }
        if (((Boolean) PreviewSpeedChangeForJX.LIZ.getValue()).booleanValue()) {
            View view2 = (View) this.d.getValue();
            if (view2 != null) {
                view2.setVisibility(0);
            }
            ExpandableButtonView expandableButtonViewLLJJJ = LLJJJ();
            if (expandableButtonViewLLJJJ != null && (buttons = expandableButtonViewLLJJJ.getButtons()) != null) {
                int length = buttons.length;
                for (int i = 0; i < length; i++) {
                    Button button = buttons[i];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS17S0201000_29(button, this, i, 1));
                }
            }
            ExpandableButtonView expandableButtonViewLLJJJ2 = LLJJJ();
            if (expandableButtonViewLLJJJ2 != null && (buttonCollapsed = expandableButtonViewLLJJJ2.getButtonCollapsed()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(buttonCollapsed, new ACListenerS29S0300000_29(this, buttonCollapsed, buttonCollapsed, 10));
            }
        } else {
            ExpandableButtonView expandableButtonViewLLJJJ3 = LLJJJ();
            if (expandableButtonViewLLJJJ3 != null) {
                expandableButtonViewLLJJJ3.setVisibility(8);
            }
        }
        final FrameLayout frameLayout = (FrameLayout) this.b.getValue();
        if (frameLayout != null) {
            TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0lSl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.c.getValue() != null) {
                        View view3 = (View) this.a.c.getValue();
                        Intrinsics.checkNotNull(view3);
                        if (view3.getHeight() - frameLayout.getBottom() < UtilityKotlinExtentionsKt.getDpInt(44)) {
                            ExpandableButtonView expandableButtonViewLLJJJ4 = this.a.LLJJJ();
                            if (expandableButtonViewLLJJJ4 != null) {
                                expandableButtonViewLLJJJ4.setVisibility(8);
                            }
                            View view4 = (View) this.a.d.getValue();
                            if (view4 != null) {
                                view4.setVisibility(8);
                            }
                        }
                    }
                }
            });
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1fe9, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (this.o) {
            getUiActions().LIZIZ.invoke(Integer.valueOf(i));
            View view = (View) this.j.getValue();
            if (view != null) {
                ViewExtensionsKt.makeGone(view);
            }
            View view2 = (View) this.n.getValue();
            if (view2 != null) {
                ViewExtensionsKt.makeGone(view2);
            }
        }
    }
}
