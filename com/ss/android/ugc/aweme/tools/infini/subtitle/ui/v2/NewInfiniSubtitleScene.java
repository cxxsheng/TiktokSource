package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.AbstractC1371810lh2;
import X.AbstractC1371920lhD;
import X.AbstractC677700QbN;
import X.C0BNQ;
import X.C0GDR;
import X.C0RKH;
import X.C0T32;
import X.C0T36;
import X.C0XNL;
import X.C1360610lOy;
import X.C1371380lgL;
import X.C1371400lgN;
import X.C1371430lgQ;
import X.C1371720lgt;
import X.C1371740lgv;
import X.C1371840lh5;
import X.C1371930lhE;
import X.C1371940lhF;
import X.C1372010lhM;
import X.C1372030lhO;
import X.C1372070lhS;
import X.C1373440ljf;
import X.C1373670lk2;
import X.C1DRD;
import X.C2260271DSc;
import X.C2325508x8;
import X.C568550MBm;
import X.C734060Sk5;
import X.HandlerC285110Azi;
import X.InterfaceC1371310lgE;
import X.InterfaceC1371420lgP;
import X.InterfaceC1372170lhc;
import X.InterfaceC1372180lhd;
import X.InterfaceC1372360lhv;
import X.RunnableC1372130lhY;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS41S0200000_29;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS531S0100000_2;
import Y.ACListenerS553S0100000_29;
import Y.ACListenerS66S0100000_29;
import Y.ASListenerS19S0100000_29;
import Y.ATListenerS635S0100000_29;
import Y.AUListenerS190S0100000_2;
import Y.AUListenerS209S0200000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Property;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.fdleak.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.editSticker.text.view.ColorCircleView;
import com.ss.android.ugc.aweme.editSticker.text.view.ColorSelectLayout;
import com.ss.android.ugc.aweme.editSticker.text.view.TextFontDrawableConfig;
import com.ss.android.ugc.aweme.editSticker.text.view.TextFontTypeLayoutConfig;
import com.ss.android.ugc.aweme.editSticker.text.view.TextSelectFontStyleGridLayout;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.sticker.view.MeasureFrameLayout;
import com.ss.android.ugc.aweme.tools.infini.subtitle.SelectAudioTrackSubtitles;
import com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.editor.SubtitleEditLayout;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.editor.SubtitleItemEditText;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.editor.SubtitleRecyclerView;
import com.ss.android.ugc.aweme.tools.seekbar.CustomEventConstraintLayout;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsCustomizedUISeekBar;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarAnimateState;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarState;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS119S0201000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class NewInfiniSubtitleScene extends UIScene<C1372030lhO, C1372010lhM> implements View.OnClickListener {
    public static final int C2;
    public static final int G2;
    public static final String H2;
    public static final String P2;
    public static final TextStickerEditText.FillMode[] y2 = {TextStickerEditText.FillMode.MODE_TEXT_NONE, TextStickerEditText.FillMode.MODE_TEXT_COLOR, TextStickerEditText.FillMode.MODE_TEXT_BG_COLOR, TextStickerEditText.FillMode.MODE_TEXT_ALPHA_BG_COLOR, TextStickerEditText.FillMode.MODE_TEXT_STROKE_COLOR, TextStickerEditText.FillMode.MODE_TEXT_RECTANGLE_BG_COLOR};
    public View A;
    public View B;
    public PopupToast C;
    public LinearLayout C1;
    public Job D;
    public long E;
    public final HandlerC285110Azi F;
    public boolean G;
    public final Lazy H;
    public int H0;
    public ImageView H1;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f13511J;
    public final Lazy K;
    public final Lazy L;
    public UtteranceWithWords L0;
    public C1360610lOy L1;
    public final Lazy M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f13512O;
    public C1360610lOy P;
    public UtteranceWithWords P0;
    public final Set<String> P1;
    public String Q;
    public LinearLayout R;
    public View S;
    public TextView T;
    public ScrollView T1;
    public final Lazy U;
    public final Lazy V;
    public SubtitleEditLayout V0;
    public final Lazy V1;
    public MeasureFrameLayout W;

    /* renamed from: X, reason: collision with root package name */
    public LinearLayout f13513X;

    /* renamed from: Y, reason: collision with root package name */
    public SubtitleItemEditText f13514Y;
    public String Z;
    public View a;
    public View b;
    public boolean b1;
    public Integer b2;
    public View c;
    public View d;
    public View e;
    public View f;
    public ToolsCustomizedUISeekBar g;
    public LinearLayout g1;
    public Integer g2;
    public ImageView h;
    public TextView i;
    public TextView j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f13515m;
    public ViewGroup n;
    public ViewGroup o;
    public SubtitleRecyclerView p;
    public FrameLayout p1;
    public String p2;
    public C1372070lhS q;
    public HighLightLayoutManager r;
    public ViewGroup s;

    /* renamed from: t, reason: collision with root package name */
    public DmtStatusView f13516t;
    public DmtTextView u;
    public TextSelectFontStyleGridLayout u1;
    public String u2;
    public DmtTextView v;
    public ColorSelectLayout v1;
    public Effect v2;
    public HandlerC285110Azi w;
    public RunnableC1372130lhY x;
    public TextView x1;
    public boolean x2;
    public ValueAnimator y;
    public RecyclerView y1;
    public AbstractC1371810lh2 z;

    /* JADX WARN: Type inference failed for: r11v5, types: [X.0lgO] */
    /* JADX WARN: Type inference failed for: r3v35, types: [X.0lhN] */
    /* JADX WARN: Type inference failed for: r3v76, types: [X.0lhY] */
    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        C0GDR c0gdr;
        C0T32 c0t32;
        ViewGroup.LayoutParams layoutParams;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id.zgf);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewRequireViewById;
        this.n = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            viewGroup = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup, new ATListenerS635S0100000_29(this, 17));
        this.o = (ViewGroup) requireViewById(R.id.zfk);
        View viewRequireViewById2 = requireViewById(R.id.tv_cancel);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.a = viewRequireViewById2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById2, new ACListenerS40S0100000_2(this, 4297));
        View viewRequireViewById3 = requireViewById(R.id._4gq_res_0x7f0ac5b9);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.b = viewRequireViewById3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById3, new ACListenerS16S0200000_2(viewRequireViewById3, this, 1164));
        View viewRequireViewById4 = requireViewById(R.id.tkt);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.c = viewRequireViewById4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById4, new View.OnClickListener() { // from class: X.04iV
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1215604iV.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1215604iV viewOnClickListenerC1215604iV, View view2) {
                String simpleName;
                viewOnClickListenerC1215604iV.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1215604iV.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.v2.NewInfiniSubtitleScene$initView$4", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_v2_NewInfiniSubtitleScene$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        View viewRequireViewById5 = requireViewById(R.id.exp);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        this.d = viewRequireViewById5;
        View viewRequireViewById6 = requireViewById(R.id.nm__res_0x7f0a5b90);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        this.e = viewRequireViewById6;
        View viewRequireViewById7 = requireViewById(R.id.mou);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById7, "requireViewById(...)");
        this.f = viewRequireViewById7;
        View view2 = this.e;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("advanceSaveView");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS16S0200000_2(view2, this, 1165));
        View view3 = this.f;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("advanceCancelView");
            view3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS16S0200000_2(view3, this, 1166));
        View viewRequireViewById8 = requireViewById(R.id.progress_bar);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById8, "requireViewById(...)");
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = (ToolsCustomizedUISeekBar) viewRequireViewById8;
        this.g = toolsCustomizedUISeekBar;
        if (toolsCustomizedUISeekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            toolsCustomizedUISeekBar = null;
        }
        toolsCustomizedUISeekBar.setRestrictDyWhenDrag(false);
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar2 = this.g;
        if (toolsCustomizedUISeekBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            toolsCustomizedUISeekBar2 = null;
        }
        toolsCustomizedUISeekBar2.setRestrictSlop(false);
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar3 = this.g;
        if (toolsCustomizedUISeekBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            toolsCustomizedUISeekBar3 = null;
        }
        float f = 0;
        toolsCustomizedUISeekBar3.setDefaultAnimateState(new ToolsSeekBarAnimateState(0.0f, 0.0f, 0L, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 33, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 87, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireSceneContext(), R.color.__res_0x7f060078), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0.0f, 0.0f, false, 123983));
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar4 = this.g;
        if (toolsCustomizedUISeekBar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            toolsCustomizedUISeekBar4 = null;
        }
        float f2 = 4;
        toolsCustomizedUISeekBar4.setPauseAnimateState(new ToolsSeekBarAnimateState(0.0f, 0.0f, 0L, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 34, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 204, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireSceneContext(), R.color.__res_0x7f060078), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0.0f, 0.0f, false, 123983));
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar5 = this.g;
        if (toolsCustomizedUISeekBar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            toolsCustomizedUISeekBar5 = null;
        }
        float f3 = 40;
        toolsCustomizedUISeekBar5.setDraggingAnimateState(new ToolsSeekBarAnimateState(0.0f, 0.0f, 0L, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 204, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireSceneContext(), R.color.__res_0x7f060078), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0.0f, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), false, 74831));
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar6 = this.g;
        if (toolsCustomizedUISeekBar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            toolsCustomizedUISeekBar6 = null;
        }
        toolsCustomizedUISeekBar6.setOnSeekBarChangeListener(new AbstractC677700QbN() { // from class: X.0lhR
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                this.a.getUiActions().LJ.invoke(Boolean.TRUE);
            }

            @Override // X.AbstractC677700QbN
            public final void LIZ(float f4) {
                long j = (long) (f4 * this.a.getUiStates().getState().LIZLLL);
                this.a.getUiActions().LJFF.invoke(Long.valueOf(j));
                ToolsCustomizedUISeekBar toolsCustomizedUISeekBar7 = this.a.g;
                TextView textView = null;
                if (toolsCustomizedUISeekBar7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                    toolsCustomizedUISeekBar7 = null;
                }
                int i = (int) j;
                toolsCustomizedUISeekBar7.setProgress(i);
                TextView textView2 = this.a.i;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentTime");
                } else {
                    textView = textView2;
                }
                textView.setText(C0QY6.LIZ(i));
            }

            @Override // X.AbstractC677700QbN
            public final void LIZIZ(SeekBar seekBar, boolean z) {
                this.a.getUiActions().LJ.invoke(Boolean.FALSE);
                this.a.LLLIILIL();
            }
        });
        if (getActivity() != null) {
            ToolsCustomizedUISeekBar toolsCustomizedUISeekBar7 = this.g;
            if (toolsCustomizedUISeekBar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                toolsCustomizedUISeekBar7 = null;
            }
            toolsCustomizedUISeekBar7.setExpandBounding(new Rect(0, 0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            ViewGroup viewGroup2 = this.n;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
                viewGroup2 = null;
            }
            CustomEventConstraintLayout customEventConstraintLayout = (CustomEventConstraintLayout) viewGroup2;
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            ToolsCustomizedUISeekBar toolsCustomizedUISeekBar8 = this.g;
            if (toolsCustomizedUISeekBar8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                toolsCustomizedUISeekBar8 = null;
            }
            customEventConstraintLayout.setTouchDelegate(new C1373440ljf(activity, toolsCustomizedUISeekBar8));
        }
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar9 = this.g;
        if (toolsCustomizedUISeekBar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            toolsCustomizedUISeekBar9 = null;
        }
        toolsCustomizedUISeekBar9.LIZLLL(ToolsSeekBarState.Action.VIDEO_CHANGE);
        View viewRequireViewById9 = requireViewById(R.id.mof);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById9, "requireViewById(...)");
        ImageView imageView = (ImageView) viewRequireViewById9;
        this.h = imageView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playBtn");
            imageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 4298));
        View viewRequireViewById10 = requireViewById(R.id.d8r);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById10, "requireViewById(...)");
        this.i = (TextView) viewRequireViewById10;
        View viewRequireViewById11 = requireViewById(R.id._03a_res_0x7f0ab016);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById11, "requireViewById(...)");
        this.j = (TextView) viewRequireViewById11;
        View viewRequireViewById12 = requireViewById(R.id.ps6);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById12, "requireViewById(...)");
        this.k = viewRequireViewById12;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById12, new ACListenerS16S0200000_2(viewRequireViewById12, this, 1167));
        View viewRequireViewById13 = requireViewById(R.id.ps__res_0x7f0a6917);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById13, "requireViewById(...)");
        this.f13515m = viewRequireViewById13;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById13, new ACListenerS16S0200000_2(viewRequireViewById13, this, 1162));
        View viewRequireViewById14 = requireViewById(R.id.phj);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById14, "requireViewById(...)");
        this.l = viewRequireViewById14;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById14, new ACListenerS41S0200000_29(viewRequireViewById14, this, 35));
        View viewRequireViewById15 = requireViewById(R.id.wqm);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById15, "requireViewById(...)");
        SubtitleRecyclerView subtitleRecyclerView = (SubtitleRecyclerView) viewRequireViewById15;
        this.p = subtitleRecyclerView;
        if (subtitleRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleContentList");
            subtitleRecyclerView = null;
        }
        subtitleRecyclerView.setHasFixedSize(true);
        SubtitleRecyclerView subtitleRecyclerView2 = this.p;
        if (subtitleRecyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleContentList");
            subtitleRecyclerView2 = null;
        }
        subtitleRecyclerView2.setItemViewCacheSize(10);
        ArrayList arrayList = new ArrayList();
        SubtitleRecyclerView subtitleRecyclerView3 = this.p;
        if (subtitleRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleContentList");
            subtitleRecyclerView3 = null;
        }
        this.q = new C1372070lhS(arrayList, subtitleRecyclerView3, new ALambdaS966S0100000_29(this, 70));
        SubtitleRecyclerView subtitleRecyclerView4 = this.p;
        if (subtitleRecyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleContentList");
            subtitleRecyclerView4 = null;
        }
        C1372070lhS c1372070lhS = this.q;
        if (c1372070lhS == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleContentAdapter");
            c1372070lhS = null;
        }
        this.r = new HighLightLayoutManager(subtitleRecyclerView4, c1372070lhS, requireActivity(), new InterfaceC1372170lhc() { // from class: X.0lhN
            @Override // X.InterfaceC1372170lhc
            public final void pause() {
                this.LIZ.getUiActions().LJJIIJ.invoke();
            }

            @Override // X.InterfaceC1372170lhc
            public final void play() {
                this.LIZ.getUiActions().LJJII.invoke();
            }

            @Override // X.InterfaceC1372170lhc
            public final boolean getPlayState() {
                return this.LIZ.getUiActions().LJJIFFI.invoke().booleanValue();
            }

            @Override // X.InterfaceC1372170lhc
            public final void scrollToPosition(int i) {
                this.LIZ.getUiActions().LJJI.invoke(Integer.valueOf(i));
            }
        });
        SubtitleRecyclerView subtitleRecyclerView5 = this.p;
        if (subtitleRecyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleContentList");
            subtitleRecyclerView5 = null;
        }
        C1372070lhS c1372070lhS2 = this.q;
        if (c1372070lhS2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleContentAdapter");
            c1372070lhS2 = null;
        }
        subtitleRecyclerView5.setAdapter(c1372070lhS2);
        SubtitleRecyclerView subtitleRecyclerView6 = this.p;
        if (subtitleRecyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleContentList");
            subtitleRecyclerView6 = null;
        }
        HighLightLayoutManager highLightLayoutManager = this.r;
        if (highLightLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleContentLayoutManager");
            highLightLayoutManager = null;
        }
        subtitleRecyclerView6.setLayoutManager(highLightLayoutManager);
        SubtitleRecyclerView subtitleRecyclerView7 = this.p;
        if (subtitleRecyclerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleContentList");
            subtitleRecyclerView7 = null;
        }
        float f4 = 2;
        subtitleRecyclerView7.addItemDecoration(new C0BNQ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        SubtitleRecyclerView subtitleRecyclerView8 = this.p;
        if (subtitleRecyclerView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleContentList");
            subtitleRecyclerView8 = null;
        }
        subtitleRecyclerView8.addOnScrollListener(new ASListenerS19S0100000_29(this, 21));
        View viewRequireViewById16 = requireViewById(R.id.dby);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById16, "requireViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewRequireViewById16;
        this.R = linearLayout;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandarinCheckBox");
            linearLayout = null;
        }
        linearLayout.setTag(R.id.zf6, P2);
        LinearLayout linearLayout2 = this.R;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandarinCheckBox");
            linearLayout2 = null;
        }
        float f5 = 30;
        ViewExtensionsKt.expandTouchArea(linearLayout2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        View viewRequireViewById17 = requireViewById(R.id.mpu);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById17, "requireViewById(...)");
        this.S = viewRequireViewById17;
        View viewRequireViewById18 = requireViewById(R.id._1we_res_0x7f0ab549);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById18, "requireViewById(...)");
        this.T = (TextView) viewRequireViewById18;
        LinearLayout linearLayout3 = this.R;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandarinCheckBox");
            linearLayout3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, new ACListenerS66S0100000_29(this, 63));
        if (SelectAudioTrackSubtitles.LIZJ()) {
            LinearLayout linearLayoutLLJLIL = LLJLIL();
            if (linearLayoutLLJLIL != null) {
                ViewExtensionsKt.expandTouchArea(linearLayoutLLJLIL, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            LinearLayout linearLayoutLLJLIL2 = LLJLIL();
            if (linearLayoutLLJLIL2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayoutLLJLIL2, new ACListenerS66S0100000_29(this, 59));
            }
        }
        View viewRequireViewById19 = requireViewById(R.id.pw7);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById19, "requireViewById(...)");
        this.s = (ViewGroup) viewRequireViewById19;
        View viewRequireViewById20 = requireViewById(R.id.l7m);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById20, "requireViewById(...)");
        this.f13516t = (DmtStatusView) viewRequireViewById20;
        View viewRequireViewById21 = requireViewById(R.id.loading_progress);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById21, "requireViewById(...)");
        this.u = (DmtTextView) viewRequireViewById21;
        View viewRequireViewById22 = requireViewById(R.id.px9);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById22, "requireViewById(...)");
        this.v = (DmtTextView) viewRequireViewById22;
        View viewRequireViewById23 = requireViewById(R.id.cancel_btn);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById23, "requireViewById(...)");
        DmtButton dmtButton = (DmtButton) viewRequireViewById23;
        if (dmtButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingCancelBtn");
            dmtButton = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton, new ACListenerS16S0200000_2(dmtButton, this, 1163));
        DmtStatusView dmtStatusView = this.f13516t;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
            dmtStatusView = null;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(requireActivity());
        builderCreateDefaultBuilder.setColorMode(1);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(this);
        QmiHandler.setName2(handlerC285110Azi, "NewInfiniSubtitleScene_initLoadingView_loadingTipsHandler");
        this.w = handlerC285110Azi;
        this.x = new Runnable() { // from class: X.0lhY
            public CallbackRunnable _d_p;
            public int a;
            public final int[] b = {R.string.__res_0x7f11075a, R.string.__res_0x7f110758, R.string.__res_0x7f110759};

            @Override // java.lang.Runnable
            public final void run() {
                DmtTextView dmtTextView = this.c.v;
                HandlerC285110Azi handlerC285110Azi2 = null;
                if (dmtTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("loadingProgressHint");
                    dmtTextView = null;
                }
                int[] iArr = this.b;
                int i = this.a;
                this.a = i + 1;
                dmtTextView.setText(iArr[i]);
                this.a %= 3;
                HandlerC285110Azi handlerC285110Azi3 = this.c.w;
                if (handlerC285110Azi3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("loadingTipsHandler");
                } else {
                    handlerC285110Azi2 = handlerC285110Azi3;
                }
                handlerC285110Azi2.postDelayed(this, 5000L);
            }
        };
        View viewRequireViewById24 = requireViewById(SelectAudioTrackSubtitles.LIZIZ() ? R.id.r9m : R.id.zgb);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById24, "requireViewById(...)");
        this.A = viewRequireViewById24;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById24, new View.OnClickListener() { // from class: X.04iX
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                ViewEventTracker.onViewClick(view4);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view4);
                } else {
                    OperateMonitor.onClick(view4, ViewOnClickListenerC1215804iX.class.getName());
                    LIZ(this, view4);
                }
            }

            public static void LIZ(ViewOnClickListenerC1215804iX viewOnClickListenerC1215804iX, View view4) {
                String simpleName;
                viewOnClickListenerC1215804iX.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1215804iX.toString());
                        sb.append(',');
                        if (view4 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view4.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.v2.NewInfiniSubtitleScene$initLoadingView$2", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_v2_NewInfiniSubtitleScene$initLoadingView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        View viewRequireViewById25 = requireViewById(SelectAudioTrackSubtitles.LIZIZ() ? R.id.r9l : R.id.zga);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById25, "requireViewById(...)");
        this.B = viewRequireViewById25;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById25, new View.OnClickListener() { // from class: X.04iY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                ViewEventTracker.onViewClick(view4);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view4);
                } else {
                    OperateMonitor.onClick(view4, ViewOnClickListenerC1215904iY.class.getName());
                    LIZ(this, view4);
                }
            }

            public static void LIZ(ViewOnClickListenerC1215904iY viewOnClickListenerC1215904iY, View view4) {
                String simpleName;
                viewOnClickListenerC1215904iY.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1215904iY.toString());
                        sb.append(',');
                        if (view4 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view4.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.v2.NewInfiniSubtitleScene$initLoadingView$3", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_v2_NewInfiniSubtitleScene$initLoadingView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        View viewRequireViewById26 = requireViewById(R.id.nw2);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById26, "requireViewById(...)");
        MeasureFrameLayout measureFrameLayout = (MeasureFrameLayout) viewRequireViewById26;
        this.W = measureFrameLayout;
        if (measureFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keyboardLayout");
            measureFrameLayout = null;
        }
        measureFrameLayout.LIZ(new C0RKH() { // from class: X.0lhQ
            @Override // X.C0RKH
            public final void LIZ(int i, boolean z) {
                MeasureFrameLayout measureFrameLayout2 = null;
                if (z && i > 0) {
                    final NewInfiniSubtitleScene newInfiniSubtitleScene = this.LIZ;
                    newInfiniSubtitleScene.getClass();
                    float fRoundToInt = i + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    if (newInfiniSubtitleScene.getUiActions().LJJJJI.invoke().booleanValue()) {
                        newInfiniSubtitleScene.getUiActions().LJJIJ.invoke();
                    } else {
                        ViewGroup viewGroup3 = newInfiniSubtitleScene.o;
                        if (viewGroup3 != null) {
                            viewGroup3.setVisibility(4);
                        }
                    }
                    newInfiniSubtitleScene.getUiActions().LJJJJL.invoke(Float.valueOf(fRoundToInt));
                    LinearLayout linearLayout4 = newInfiniSubtitleScene.f13513X;
                    if (linearLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editSingleSubtitleLayout");
                        linearLayout4 = null;
                    }
                    Property property = View.TRANSLATION_Y;
                    float[] fArr = new float[2];
                    MeasureFrameLayout measureFrameLayout3 = newInfiniSubtitleScene.W;
                    if (measureFrameLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("keyboardLayout");
                        measureFrameLayout3 = null;
                    }
                    fArr[0] = measureFrameLayout3.getMeasuredHeight();
                    MeasureFrameLayout measureFrameLayout4 = newInfiniSubtitleScene.W;
                    if (measureFrameLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("keyboardLayout");
                    } else {
                        measureFrameLayout2 = measureFrameLayout4;
                    }
                    fArr[1] = measureFrameLayout2.getMeasuredHeight() - fRoundToInt;
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout4, (Property<LinearLayout, Float>) property, fArr);
                    objectAnimatorOfFloat.setDuration(250L);
                    TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0lhZ
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationStart(animation);
                            LinearLayout linearLayout5 = newInfiniSubtitleScene.f13513X;
                            if (linearLayout5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("editSingleSubtitleLayout");
                                linearLayout5 = null;
                            }
                            linearLayout5.setVisibility(0);
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation, boolean z2) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationStart(animation, z2);
                            LinearLayout linearLayout5 = newInfiniSubtitleScene.f13513X;
                            if (linearLayout5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("editSingleSubtitleLayout");
                                linearLayout5 = null;
                            }
                            linearLayout5.setVisibility(0);
                        }
                    });
                    objectAnimatorOfFloat.start();
                    return;
                }
                final NewInfiniSubtitleScene newInfiniSubtitleScene2 = this.LIZ;
                if (!newInfiniSubtitleScene2.getUiActions().LJJJJIZL.invoke().booleanValue()) {
                    newInfiniSubtitleScene2.getUiActions().LJJJJL.invoke(null);
                }
                if (newInfiniSubtitleScene2.getUiActions().LJJJJI.invoke().booleanValue()) {
                    newInfiniSubtitleScene2.getUiActions().LJJIIZI.invoke();
                } else {
                    View view4 = newInfiniSubtitleScene2.c;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("playControlView");
                        view4 = null;
                    }
                    view4.setVisibility(0);
                    ToolsCustomizedUISeekBar toolsCustomizedUISeekBar10 = newInfiniSubtitleScene2.g;
                    if (toolsCustomizedUISeekBar10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                        toolsCustomizedUISeekBar10 = null;
                    }
                    toolsCustomizedUISeekBar10.setVisibility(0);
                    ViewGroup viewGroup4 = newInfiniSubtitleScene2.o;
                    if (viewGroup4 != null) {
                        viewGroup4.setVisibility(0);
                    }
                }
                LinearLayout linearLayout5 = newInfiniSubtitleScene2.f13513X;
                if (linearLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editSingleSubtitleLayout");
                    linearLayout5 = null;
                }
                Property property2 = View.TRANSLATION_Y;
                float[] fArr2 = new float[2];
                MeasureFrameLayout measureFrameLayout5 = newInfiniSubtitleScene2.W;
                if (measureFrameLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keyboardLayout");
                    measureFrameLayout5 = null;
                }
                fArr2[0] = (measureFrameLayout5.getMeasuredHeight() - 0.0f) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                MeasureFrameLayout measureFrameLayout6 = newInfiniSubtitleScene2.W;
                if (measureFrameLayout6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keyboardLayout");
                    measureFrameLayout6 = null;
                }
                fArr2[1] = measureFrameLayout6.getMeasuredHeight();
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(linearLayout5, (Property<LinearLayout, Float>) property2, fArr2);
                objectAnimatorOfFloat2.setDuration(250L);
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0lhU
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationCancel(animation);
                        LinearLayout linearLayout6 = newInfiniSubtitleScene2.f13513X;
                        if (linearLayout6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("editSingleSubtitleLayout");
                            linearLayout6 = null;
                        }
                        linearLayout6.setVisibility(8);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        LinearLayout linearLayout6 = newInfiniSubtitleScene2.f13513X;
                        if (linearLayout6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("editSingleSubtitleLayout");
                            linearLayout6 = null;
                        }
                        linearLayout6.setVisibility(8);
                        if (newInfiniSubtitleScene2.getUiActions().LJJJJIZL.invoke().booleanValue() && newInfiniSubtitleScene2.isVisible()) {
                            newInfiniSubtitleScene2.getUiActions().LJJJIL.invoke();
                        }
                    }
                });
                objectAnimatorOfFloat2.start();
                MeasureFrameLayout measureFrameLayout7 = newInfiniSubtitleScene2.W;
                if (measureFrameLayout7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keyboardLayout");
                } else {
                    measureFrameLayout2 = measureFrameLayout7;
                }
                measureFrameLayout2.setKeyboardCallbackEnabled(false);
            }
        });
        MeasureFrameLayout measureFrameLayout2 = this.W;
        if (measureFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keyboardLayout");
            measureFrameLayout2 = null;
        }
        measureFrameLayout2.setKeyboardCallbackEnabled(false);
        View viewRequireViewById27 = requireViewById(R.id.hho);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById27, "requireViewById(...)");
        this.f13513X = (LinearLayout) viewRequireViewById27;
        View viewRequireViewById28 = requireViewById(R.id.hhp);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById28, "requireViewById(...)");
        this.f13514Y = (SubtitleItemEditText) viewRequireViewById28;
        View viewRequireViewById29 = requireViewById(R.id.hhq);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById29, "requireViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById29, new ACListenerS43S0100000_6(this, 604));
        View viewRequireViewById30 = requireViewById(R.id.hhn);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById30, "requireViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById30, new ACListenerS66S0100000_29(this, 62));
        View viewRequireViewById31 = requireViewById(R.id.zft);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById31, "requireViewById(...)");
        this.V0 = (SubtitleEditLayout) viewRequireViewById31;
        if (SelectAudioTrackSubtitles.LIZLLL()) {
            if (SelectAudioTrackSubtitles.LJ() && getUiActions().LJIIL.invoke().booleanValue()) {
                this.N = true;
            }
            View viewLLJLLIL = LLJLLIL();
            if (viewLLJLLIL != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLLJLLIL, new View.OnClickListener() { // from class: X.04iW
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        ViewEventTracker.onViewClick(view4);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view4);
                        } else {
                            OperateMonitor.onClick(view4, ViewOnClickListenerC1215704iW.class.getName());
                            LIZ(this, view4);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1215704iW viewOnClickListenerC1215704iW, View view4) {
                        String simpleName;
                        viewOnClickListenerC1215704iW.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1215704iW.toString());
                                sb.append(',');
                                if (view4 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view4.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.v2.NewInfiniSubtitleScene$initChooseAudioView$1", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_v2_NewInfiniSubtitleScene$initChooseAudioView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            View view4 = (View) this.I.getValue();
            if (view4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS66S0100000_29(this, 60));
            }
            View view5 = (View) this.K.getValue();
            if (view5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new ACListenerS66S0100000_29(this, 61));
            }
            View view6 = (View) this.M.getValue();
            if (view6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene$initChooseAudioView$4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view7) {
                        ViewEventTracker.onViewClick(view7);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view7);
                        } else {
                            OperateMonitor.onClick(view7, NewInfiniSubtitleScene$initChooseAudioView$4.class.getName());
                            LIZ(this, view7);
                        }
                    }

                    public static void LIZ(NewInfiniSubtitleScene$initChooseAudioView$4 newInfiniSubtitleScene$initChooseAudioView$4, View view7) {
                        String simpleName = null;
                        newInfiniSubtitleScene$initChooseAudioView$4.a.getUiActions().LJIIZILJ.invoke(new C1371740lgv((String) null, (String) null, 7), new ALambdaS860S0100000_29(newInfiniSubtitleScene$initChooseAudioView$4.a, 1119));
                        Function3<String, SlotsType, String, Unit> function3 = newInfiniSubtitleScene$initChooseAudioView$4.a.getUiActions().LJJLIIIJJIZ;
                        NewInfiniSubtitleScene newInfiniSubtitleScene = newInfiniSubtitleScene$initChooseAudioView$4.a;
                        function3.invoke(newInfiniSubtitleScene.Q, newInfiniSubtitleScene.getUiStates().getState().LJIJJ, "click_recognition_button");
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(newInfiniSubtitleScene$initChooseAudioView$4.toString());
                                sb.append(',');
                                if (view7 != null) {
                                    simpleName = view7.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.v2.NewInfiniSubtitleScene$initChooseAudioView$4", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_v2_NewInfiniSubtitleScene$initChooseAudioView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            if (this.N && (recyclerView = (RecyclerView) this.f13512O.getValue()) != null) {
                C1360610lOy c1360610lOy = new C1360610lOy(new ALambdaS913S0100000_29(this, 1041));
                this.P = c1360610lOy;
                recyclerView.setAdapter(c1360610lOy);
                recyclerView.setLayoutManager(new LinearLayoutManager(requireSceneContext(), 0, false));
            }
        }
        LinearLayout linearLayout4 = (LinearLayout) findViewById(R.id.zha);
        this.g1 = linearLayout4;
        if (linearLayout4 != null) {
            linearLayout4.setTranslationY(C2);
        }
        LinearLayout linearLayout5 = this.g1;
        if (linearLayout5 != null && (layoutParams = linearLayout5.getLayoutParams()) != null) {
            layoutParams.height = C2;
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.jf0);
        this.p1 = frameLayout;
        if (frameLayout != null) {
            List<C1371380lgL> listLJI = C0T36.LJIIIIZZ().LJI();
            Context context = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final TextSelectFontStyleGridLayout textSelectFontStyleGridLayout = new TextSelectFontStyleGridLayout(context, null, 7, 2);
            Context context2 = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f0624e9);
            textSelectFontStyleGridLayout.setFontUIConfig(new TextFontTypeLayoutConfig(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), new TextFontDrawableConfig(-1, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), iRoundToInt, -1), new TextFontDrawableConfig(0, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, 0, iRoundToInt, -1), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            if (!((ArrayList) listLJI).isEmpty()) {
                textSelectFontStyleGridLayout.LIZJ(listLJI);
            } else {
                C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
                Context context3 = textSelectFontStyleGridLayout.getContext();
                ?? r11 = new InterfaceC1371420lgP() { // from class: X.0lgO
                    @Override // X.InterfaceC1371420lgP
                    public final void onSuccess() {
                        if (this.LIZ.getActivity() != null) {
                            Activity activity2 = this.LIZ.getActivity();
                            if (activity2 != null && activity2.isFinishing()) {
                                return;
                            }
                            textSelectFontStyleGridLayout.LIZJ(C0T36.LJIIIIZZ().LJI());
                        }
                    }
                };
                if (context3 != null) {
                    if (c0t36LJIIIIZZ.LJIIJ && (c0gdr = c0t36LJIIIIZZ.LJIIIIZZ) != null && (c0t32 = c0t36LJIIIIZZ.LJIIIZ) != null) {
                        c0gdr.LJIILL(c0t32.LIZ, false, new C1371400lgN(c0t36LJIIIIZZ, r11));
                    }
                } else {
                    c0t36LJIIIIZZ.getClass();
                }
            }
            textSelectFontStyleGridLayout.setClickFontStyleListener(new InterfaceC1371310lgE() { // from class: X.0lgy
                @Override // X.InterfaceC1371310lgE
                public final void LIZ(C1371380lgL c1371380lgL) {
                    String unzipPath;
                    NewInfiniSubtitleScene newInfiniSubtitleScene = this.LIZ;
                    Intrinsics.checkNotNull(c1371380lgL);
                    C734060Sk5 c734060Sk5Invoke = newInfiniSubtitleScene.getUiActions().LJIIJ.invoke();
                    String str = c734060Sk5Invoke.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    Effect effect = c1371380lgL.LJIILIIL;
                    if (effect != null) {
                        unzipPath = effect.getUnzipPath();
                    } else {
                        unzipPath = null;
                    }
                    sb.append(unzipPath);
                    sb.append('/');
                    sb.append(c1371380lgL.LJ);
                    if (!Intrinsics.areEqual(str, StringBuilderCache.release(sb))) {
                        if (c734060Sk5Invoke.LIZJ == null && Intrinsics.areEqual(c1371380lgL.LIZIZ, newInfiniSubtitleScene.requireSceneContext().getString(R.string.__res_0x7f11058b))) {
                            return;
                        }
                        newInfiniSubtitleScene.getUiActions().LJJJ.invoke();
                        C0T36.LJIIIIZZ().LJIJ(7, c1371380lgL.LJ);
                        Function1<String, Unit> function1 = newInfiniSubtitleScene.getUiActions().LJJJLZIJ;
                        String title = c1371380lgL.LIZIZ;
                        Intrinsics.checkNotNullExpressionValue(title, "title");
                        function1.invoke(title);
                        if (Intrinsics.areEqual(c1371380lgL.LIZIZ, newInfiniSubtitleScene.requireSceneContext().getString(R.string.__res_0x7f11058b))) {
                            newInfiniSubtitleScene.getUiActions().LJIIIZ.invoke(null, null, null, 3);
                            return;
                        }
                        Function4<Integer, Integer, String, Integer, Unit> function4 = newInfiniSubtitleScene.getUiActions().LJIIIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(c1371380lgL.LJIILIIL.getUnzipPath());
                        sb2.append('/');
                        sb2.append(c1371380lgL.LJ);
                        function4.invoke(null, null, StringBuilderCache.release(sb2), 0);
                    }
                }
            });
            frameLayout.addView(textSelectFontStyleGridLayout);
            this.u1 = textSelectFontStyleGridLayout;
            C1371380lgL c1371380lgL = (C1371380lgL) CollectionsKt___CollectionsKt.firstOrNull((List) listLJI);
            if (c1371380lgL != null) {
                C0T36.LJIIIIZZ().LJIJ(7, c1371380lgL.LJ);
            }
        }
        this.T1 = (ScrollView) findViewById(R.id.zhb);
        this.H1 = (ImageView) findViewById(R.id.fua);
        View viewFindViewById = findViewById(R.id.zg__res_0x7f0aa63e);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, this);
        }
        View viewFindViewById2 = findViewById(R.id.zg_);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, this);
        }
        LinearLayout linearLayout6 = (LinearLayout) findViewById(R.id.xz2);
        this.C1 = linearLayout6;
        if (linearLayout6 != null) {
            int childCount = linearLayout6.getChildCount();
            for (int i = 0; i < childCount; i++) {
                C1373670lk2.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout6, i), 300, new ALambdaS119S0201000_29(this, i, linearLayout6, 7));
            }
            LLLLZIL(0, TextStickerEditText.FillMode.MODE_TEXT_COLOR, linearLayout6);
        }
        ColorSelectLayout colorSelectLayout = (ColorSelectLayout) findViewById(R.id.d7__res_0x7f0a1f80);
        this.v1 = colorSelectLayout;
        if (colorSelectLayout != null) {
            colorSelectLayout.setIsInSubtitle(true);
        }
        ColorSelectLayout colorSelectLayout2 = this.v1;
        if (colorSelectLayout2 != null) {
            colorSelectLayout2.setNewStyle(true);
        }
        ColorSelectLayout colorSelectLayout3 = this.v1;
        if (colorSelectLayout3 != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(colorSelectLayout3.h, 0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams());
            }
            ColorCircleView colorCircleView = new ColorCircleView(colorSelectLayout3.a, colorSelectLayout3.d);
            int i2 = colorSelectLayout3.c;
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i2, i2);
            colorCircleView.f = 285212671;
            colorCircleView.a.setColor(285212671);
            colorCircleView.invalidate();
            colorCircleView.setVisibility(8);
            colorCircleView.setTag(Integer.valueOf(ViewCompat.MEASURED_SIZE_MASK));
            colorCircleView.setContentDescription(colorSelectLayout3.a.getString(R.string.__res_0x7f11058b));
            layoutParams2.rightMargin = colorSelectLayout3.b;
            layoutParams2.gravity = 16;
            colorSelectLayout3.h.addView(colorCircleView, 1, layoutParams2);
            ((ArrayList) colorSelectLayout3.g).add(1, colorCircleView);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(colorCircleView, new ACListenerS41S0200000_29(colorSelectLayout3, colorCircleView, 12));
        }
        ColorSelectLayout colorSelectLayout4 = this.v1;
        if (colorSelectLayout4 != null) {
            colorSelectLayout4.setColorChangeListener(new InterfaceC1372180lhd() { // from class: X.0lgz
                @Override // X.InterfaceC1372180lhd
                public final void LIZ(int i3) {
                    NewInfiniSubtitleScene newInfiniSubtitleScene = this.LIZ;
                    newInfiniSubtitleScene.getUiActions().LJJJLIIL.invoke(Integer.valueOf(i3));
                    C734060Sk5 c734060Sk5Invoke = newInfiniSubtitleScene.getUiActions().LJIIJ.invoke();
                    Integer num = c734060Sk5Invoke.LIZ;
                    if (num == null || num.intValue() != i3) {
                        if (c734060Sk5Invoke.LIZ == null && i3 == 16777215) {
                            return;
                        }
                        newInfiniSubtitleScene.getUiActions().LJJJ.invoke();
                        if (i3 == 16777215) {
                            newInfiniSubtitleScene.getUiActions().LJIIIZ.invoke(null, null, null, 1);
                        } else {
                            newInfiniSubtitleScene.getUiActions().LJIIIZ.invoke(Integer.valueOf(i3), null, null, 0);
                        }
                    }
                }
            });
        }
        this.y1 = (RecyclerView) findViewById(R.id.zhc);
        this.x1 = (TextView) findViewById(R.id.zhd);
        if (getUiActions().LJIIL.invoke().booleanValue()) {
            TextView textView = this.x1;
            if (textView != null) {
                textView.setVisibility(0);
            }
            RecyclerView recyclerView2 = this.y1;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(0);
            }
            RecyclerView recyclerView3 = this.y1;
            if (recyclerView3 != null) {
                C1360610lOy c1360610lOy2 = new C1360610lOy(new ALambdaS913S0100000_29(this, 1059));
                this.L1 = c1360610lOy2;
                recyclerView3.setAdapter(c1360610lOy2);
                recyclerView3.setLayoutManager(new LinearLayoutManager(requireSceneContext(), 0, false));
                getUiActions().LJI.invoke();
            }
        }
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1372030lhO) obj).LJIILJJIL;
            }
        }, null, new ALambdaS913S0100000_29(this, 1052), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1372030lhO) obj).LJIJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 1056), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1372030lhO) obj).LJIIZILJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 1057), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1372030lhO) obj).LJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 1058), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene$initObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1372030lhO) obj).LJIILL;
            }
        }, null, new ALambdaS913S0100000_29(this, 1042), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene$initObserver$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1372030lhO) obj).LJIILLIIL;
            }
        }, null, new ALambdaS913S0100000_29(this, 1043), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene$initObserver$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1372030lhO) obj).LIZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 1044), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene$initObserver$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1372030lhO) obj).LIZIZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 1045), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene$initObserver$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1372030lhO) obj).LIZLLL);
            }
        }, null, new ALambdaS913S0100000_29(this, 1046), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene$initObserver$19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1372030lhO) obj).LIZJ);
            }
        }, null, new ALambdaS913S0100000_29(this, 1047), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene$initObserver$21
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1372030lhO) obj).LJFF;
            }
        }, null, new ALambdaS913S0100000_29(this, 1048), 2, null);
        if (!SelectAudioTrackSubtitles.LIZIZ()) {
            UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene$initObserver$23
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C1372030lhO) obj).LJIIL;
                }
            }, null, new ALambdaS913S0100000_29(this, 1049), 2, null);
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene$initObserver$25
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1372030lhO) obj).LJII;
            }
        }, null, new ALambdaS913S0100000_29(this, 1050), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene$initObserver$27
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1372030lhO) obj).LJIIIZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 1051), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene$initObserver$29
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1372030lhO) obj).LJIIJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 1053), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene$initObserver$31
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1372030lhO) obj).LJIILIIL;
            }
        }, null, new ALambdaS913S0100000_29(this, 1054), 2, null);
        if (SelectAudioTrackSubtitles.LIZIZ()) {
            UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene$initObserver$33
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C1372030lhO) obj).LJIJI;
                }
            }, null, new ALambdaS913S0100000_29(this, 1055), 2, null);
        }
    }

    public final LinearLayout LLJLIL() {
        return (LinearLayout) this.U.getValue();
    }

    public final View LLJLLIL() {
        return (View) this.H.getValue();
    }

    public final void LLLJIL() {
        ThreadExtensionKt.postOnUIThread(200L, new ALambdaS860S0100000_29(this, 1130));
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public final void LLJJJ() {
        LLLLLZ(false);
        if (!SelectAudioTrackSubtitles.LIZIZ()) {
            this.b2 = null;
            this.g2 = null;
            this.p2 = null;
            this.u2 = null;
            this.v2 = null;
        }
        LLJZIJLIL(false);
    }

    public final void LLLIIL() {
        View view = this.b;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveView");
            view = null;
        }
        view.setVisibility(8);
        View view3 = this.a;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelView");
        } else {
            view2 = view3;
        }
        view2.setVisibility(8);
    }

    public final void LLJJL() {
        String name;
        Job job = this.D;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        PopupToast popupToast = this.C;
        if (popupToast != null) {
            popupToast.dismiss();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.E;
        Effect effect = this.v2;
        if (effect == null || (name = effect.getName()) == null) {
            name = "";
        }
        InfiniSubtitleMobKt.LJJIIZI(jCurrentTimeMillis, name);
    }

    public final void LLLII() {
        LinearLayout linearLayout = this.R;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandarinCheckBox");
            linearLayout = null;
        }
        if (linearLayout.getVisibility() != 8) {
            LLLLZLLIL(false);
            LinearLayout linearLayout3 = this.R;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandarinCheckBox");
            } else {
                linearLayout2 = linearLayout3;
            }
            linearLayout2.setVisibility(8);
        }
    }

    public final void LLLL() {
        LinearLayout linearLayout = this.R;
        TextView textView = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandarinCheckBox");
            linearLayout = null;
        }
        linearLayout.setTag(R.id.zf6, H2);
        View view = this.S;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandarinIcon");
            view = null;
        }
        view.setBackgroundResource(R.drawable.__res_0x7f084127);
        TextView textView2 = this.T;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandarinText");
        } else {
            textView = textView2;
        }
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireSceneContext(), R.color.white));
    }

    public final void LLLLIILL() {
        LinearLayout linearLayout = this.R;
        TextView textView = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandarinCheckBox");
            linearLayout = null;
        }
        linearLayout.setTag(R.id.zf6, P2);
        View view = this.S;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandarinIcon");
            view = null;
        }
        view.setBackgroundResource(R.drawable.__res_0x7f083471);
        TextView textView2 = this.T;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandarinText");
        } else {
            textView = textView2;
        }
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireSceneContext(), R.color.__res_0x7f060097));
    }

    static {
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 375, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        C2 = iRoundToInt;
        G2 = iRoundToInt + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        H2 = "checked";
        P2 = "unchecked";
    }

    public final void LLJJIJIIJIL() {
        int iIntValue;
        int iIntValue2;
        ColorSelectLayout colorSelectLayout = this.v1;
        if (colorSelectLayout != null) {
            Integer num = this.b2;
            if (num != null) {
                iIntValue2 = num.intValue();
            } else {
                iIntValue2 = -1;
            }
            colorSelectLayout.setSelectColorView(iIntValue2);
        }
        Integer num2 = this.g2;
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 1;
        }
        TextStickerEditText.FillMode fillMode = TextStickerEditText.FillMode.getFillMode(iIntValue);
        LinearLayout linearLayout = this.C1;
        if (linearLayout != null) {
            int iIndexOf = ArraysKt___ArraysKt.indexOf(y2, fillMode);
            Intrinsics.checkNotNull(fillMode);
            LLLLZIL(iIndexOf, fillMode, linearLayout);
        }
        String str = this.p2;
        if (str != null) {
            C0T36.LJIIIIZZ().LJIJ(7, str);
        }
        TextSelectFontStyleGridLayout textSelectFontStyleGridLayout = this.u1;
        if (textSelectFontStyleGridLayout != null) {
            textSelectFontStyleGridLayout.LJFF();
        }
    }

    public final int LLJLLL() {
        if (getUiActions().LJJJJI.invoke().booleanValue()) {
            if (this.N) {
                return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 402, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 375, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (this.N) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 358, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 331, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final void LLL() {
        LinearLayout linearLayoutLLJLIL;
        LLLIIL();
        View view = this.A;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryView");
            view = null;
        }
        view.setVisibility(8);
        View view3 = this.B;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emptyView");
            view3 = null;
        }
        view3.setVisibility(8);
        LLLFF();
        LLLII();
        LinearLayout linearLayoutLLJLIL2 = LLJLIL();
        if ((linearLayoutLLJLIL2 == null || linearLayoutLLJLIL2.getVisibility() != 8) && (linearLayoutLLJLIL = LLJLIL()) != null) {
            linearLayoutLLJLIL.setVisibility(8);
        }
        View viewLLJLLIL = LLJLLIL();
        if (viewLLJLLIL != null) {
            viewLLJLLIL.setVisibility(8);
        }
        View view4 = this.d;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("advanceTitleView");
        } else {
            view2 = view4;
        }
        view2.setVisibility(8);
    }

    public final void LLLFF() {
        ViewGroup viewGroup = this.s;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            viewGroup = null;
        }
        if (viewGroup.getVisibility() != 8) {
            ViewGroup viewGroup2 = this.s;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                viewGroup2 = null;
            }
            viewGroup2.setVisibility(8);
            DmtStatusView dmtStatusView = this.f13516t;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
                dmtStatusView = null;
            }
            dmtStatusView.reset();
            HandlerC285110Azi handlerC285110Azi = this.w;
            if (handlerC285110Azi == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingTipsHandler");
                handlerC285110Azi = null;
            }
            QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi, null);
            ValueAnimator valueAnimator = this.y;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (!SelectAudioTrackSubtitles.LIZIZ()) {
                LLLLLZ(false);
            }
        }
    }

    public final void LLLIIIIL() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        ViewGroup viewGroup;
        C1371430lgQ c1371430lgQ;
        C1371380lgL fontData;
        ColorSelectLayout colorSelectLayout = this.v1;
        if (colorSelectLayout != null) {
            View viewFindViewWithTag = colorSelectLayout.h.findViewWithTag(Integer.valueOf(ViewCompat.MEASURED_SIZE_MASK));
            if ((viewFindViewWithTag instanceof ColorCircleView) && ((ColorCircleView) viewFindViewWithTag).getColor() == 285212671) {
                viewFindViewWithTag.setVisibility(8);
            }
        }
        ImageView imageView = this.H1;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        TextSelectFontStyleGridLayout textSelectFontStyleGridLayout = this.u1;
        if (textSelectFontStyleGridLayout != null) {
            ViewGroup viewGroup2 = textSelectFontStyleGridLayout.f;
            String str = null;
            if ((viewGroup2 instanceof GridLayout) && viewGroup2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup2, 0)) != null) {
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C1371430lgQ) && (c1371430lgQ = (C1371430lgQ) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null && (fontData = c1371430lgQ.getFontData()) != null) {
                    str = fontData.LIZIZ;
                }
                if (Intrinsics.areEqual(str, "默认") && (viewGroup = textSelectFontStyleGridLayout.f) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005d A[PHI: r1
      0x005d: PHI (r1v6 java.lang.String) = (r1v4 java.lang.String), (r1v7 java.lang.String) binds: [B:31:0x005b, B:29:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLILZ() {
        /*
            r8 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r8.y1
            if (r0 != 0) goto L5
            return
        L5:
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r0.getLayoutManager()
            boolean r0 = r1 instanceof androidx.recyclerview.widget.LinearLayoutManager
            r7 = 0
            if (r0 == 0) goto L71
            androidx.recyclerview.widget.LinearLayoutManager r1 = (androidx.recyclerview.widget.LinearLayoutManager) r1
            if (r1 == 0) goto L71
            int r6 = r1.findFirstVisibleItemPosition()
            int r5 = r1.findLastVisibleItemPosition()
            if (r6 > r5) goto L70
        L1c:
            X.0lOy r0 = r8.L1
            if (r0 == 0) goto L6e
            java.util.List<X.0lG5> r0 = r0.b
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r6)
            X.0lG5 r0 = (X.C1355100lG5) r0
            if (r0 == 0) goto L6e
            com.ss.android.ugc.effectmanager.effect.model.Effect r4 = r0.LIZIZ
        L2c:
            java.util.Set<java.lang.String> r1 = r8.P1
            if (r4 == 0) goto L6c
            java.lang.String r0 = r4.getEffectId()
        L34:
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            if (r0 != 0) goto L67
            java.util.Set<java.lang.String> r1 = r8.P1
            java.lang.String r3 = ""
            if (r4 == 0) goto L46
            java.lang.String r0 = r4.getEffectId()
            if (r0 != 0) goto L47
        L46:
            r0 = r3
        L47:
            r1.add(r0)
            java.lang.Object r0 = r8.getUiActions()
            X.0lhM r0 = (X.C1372010lhM) r0
            kotlin.jvm.functions.Function2<java.lang.String, java.lang.String, kotlin.Unit> r2 = r0.LJJL
            if (r4 == 0) goto L5a
            java.lang.String r1 = r4.getEffectId()
            if (r1 != 0) goto L5d
        L5a:
            r1 = r3
            if (r4 == 0) goto L64
        L5d:
            java.lang.String r0 = r4.getName()
            if (r0 == 0) goto L64
            r3 = r0
        L64:
            r2.invoke(r1, r3)
        L67:
            if (r6 == r5) goto L70
            int r6 = r6 + 1
            goto L1c
        L6c:
            r0 = r7
            goto L34
        L6e:
            r4 = r7
            goto L2c
        L70:
            return
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene.LLLILZ():void");
    }

    public final void LLLLIILLL() {
        LinearLayout linearLayoutLLJLIL;
        String str;
        LinearLayout linearLayoutLLJLIL2 = LLJLIL();
        if ((linearLayoutLLJLIL2 == null || linearLayoutLLJLIL2.getVisibility() != 0) && (linearLayoutLLJLIL = LLJLIL()) != null) {
            linearLayoutLLJLIL.setVisibility(0);
        }
        TextView textView = (TextView) this.V.getValue();
        if (textView != null) {
            int i = C1371720lgt.LIZ[getUiStates().getState().LJIJJ.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    str = "原声字幕";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str = "音乐字幕";
            }
            textView.setText(str);
        }
    }

    public final void LLLLLIL() {
        AbstractC1371810lh2 abstractC1371810lh2;
        if (!getUiActions().LJJJI.invoke().booleanValue()) {
            UIEvent<AbstractC1371810lh2> uIEvent = getUiStates().getState().LJIJI;
            if (uIEvent != null) {
                abstractC1371810lh2 = uIEvent.LIZ;
            } else {
                abstractC1371810lh2 = null;
            }
            if (!(abstractC1371810lh2 instanceof C1371840lh5)) {
                getUiActions().LIZ.invoke();
                return;
            }
        }
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        C1DRD c1drd = new C1DRD();
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LIZIZ = "确认退出自动字幕？";
        c2260271DSc.LIZ = "退出将不保存当前效果";
        c1drd.LIZ("取消", new DialogInterface.OnClickListener() { // from class: X.0lhf
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
            }
        });
        c1drd.LIZIZ("确认", new ACListenerS531S0100000_2(this, 41));
        CreativeStyleDialogFactory.LIZ(activityRequireActivity, 6001, c1drd).show();
    }

    public final void LLLLLLLLL() {
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZIZ = requireActivity().getString(R.string.__res_0x7f11074c);
        c1drd.LIZ.LIZ = requireActivity().getString(R.string.__res_0x7f11074b);
        c1drd.LIZ(requireActivity().getString(R.string.__res_0x7f111e7f), new DialogInterface.OnClickListener() { // from class: X.0lhe
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
            }
        });
        c1drd.LIZIZ(requireActivity().getString(R.string.__res_0x7f111e7e), new ACListenerS553S0100000_29(this, 17));
        CreativeStyleDialogFactory.LIZ(activityRequireActivity, 1223, c1drd).show();
    }

    public final void LLLLLLLLLL() {
        View view = this.A;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryView");
            view = null;
        }
        view.setVisibility(0);
        if (SelectAudioTrackSubtitles.LIZIZ()) {
            View view3 = this.A;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("retryView");
            } else {
                view2 = view3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.bl9), new ACListenerS40S0100000_2(this, 4294));
            return;
        }
        View view4 = this.A;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryView");
            view4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.zfu), new ACListenerS40S0100000_2(this, 4295));
        View view5 = this.A;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryView");
        } else {
            view2 = view5;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.bl9), new ACListenerS40S0100000_2(this, 4296));
    }

    public NewInfiniSubtitleScene() {
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(this);
        QmiHandler.setName2(handlerC285110Azi, "NewInfiniSubtitleScene_<init>_subtitleSyncHandler");
        this.F = handlerC285110Azi;
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1114));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1117));
        this.f13511J = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1118));
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, BuildConfig.VERSION_CODE));
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1116));
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1112));
        this.f13512O = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1113));
        this.Q = "pending";
        this.U = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1110));
        this.V = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1111));
        this.Z = "";
        this.H0 = -1;
        this.P1 = new LinkedHashSet();
        this.V1 = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1133));
    }

    public final void LLLIILIL() {
        if (this.G) {
            return;
        }
        this.G = true;
        this.F.postDelayed(new Runnable() { // from class: X.0lhb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.G = false;
            }
        }, 200L);
        int size = getUiStates().getState().LJII.size();
        for (int i = 0; i < size; i++) {
            UtteranceWithWords utteranceWithWords = getUiStates().getState().LJII.get(i);
            Intrinsics.checkNotNullExpressionValue(utteranceWithWords, "get(...)");
            UtteranceWithWords utteranceWithWords2 = utteranceWithWords;
            if (utteranceWithWords2.getStartTime() != utteranceWithWords2.getEndTime() && utteranceWithWords2.getStartTime() <= getUiStates().getState().LIZJ && utteranceWithWords2.getEndTime() > getUiStates().getState().LIZJ) {
                HighLightLayoutManager highLightLayoutManager = this.r;
                SubtitleRecyclerView subtitleRecyclerView = null;
                if (highLightLayoutManager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("subtitleContentLayoutManager");
                    highLightLayoutManager = null;
                }
                SubtitleRecyclerView subtitleRecyclerView2 = this.p;
                if (subtitleRecyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("subtitleContentList");
                } else {
                    subtitleRecyclerView = subtitleRecyclerView2;
                }
                highLightLayoutManager.smoothScrollToPosition(subtitleRecyclerView, new RecyclerView.State(), Math.max(0, i));
                return;
            }
        }
    }

    public final void LLLIZZ() {
        Function2<Boolean, Boolean, Unit> function2 = getUiActions().LJJJJZ;
        String str = this.Z;
        SubtitleItemEditText subtitleItemEditText = this.f13514Y;
        SubtitleItemEditText subtitleItemEditText2 = null;
        if (subtitleItemEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editView");
            subtitleItemEditText = null;
        }
        function2.invoke(Boolean.valueOf(!TextUtils.equals(str, String.valueOf(subtitleItemEditText.getText()))), Boolean.FALSE);
        SubtitleItemEditText subtitleItemEditText3 = this.f13514Y;
        if (subtitleItemEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editView");
            subtitleItemEditText3 = null;
        }
        if (TextUtils.isEmpty(String.valueOf(subtitleItemEditText3.getText()))) {
            if (this.P0 != null) {
                Function1<UtteranceWithWords, Unit> function1 = getUiActions().LJJIJIIJI;
                UtteranceWithWords utteranceWithWords = this.P0;
                Intrinsics.checkNotNull(utteranceWithWords);
                function1.invoke(utteranceWithWords);
                C1372070lhS c1372070lhS = this.q;
                if (c1372070lhS == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("subtitleContentAdapter");
                    c1372070lhS = null;
                }
                c1372070lhS.LLLLJI(getUiActions().LJJIZ.invoke());
                C1372070lhS c1372070lhS2 = this.q;
                if (c1372070lhS2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("subtitleContentAdapter");
                    c1372070lhS2 = null;
                }
                c1372070lhS2.notifyDataSetChanged();
            }
        } else {
            if (!getUiActions().LJJJJIZL.invoke().booleanValue()) {
                getUiActions().LJJI.invoke(Integer.valueOf(this.H0));
            }
            C1372070lhS c1372070lhS3 = this.q;
            if (c1372070lhS3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subtitleContentAdapter");
                c1372070lhS3 = null;
            }
            c1372070lhS3.notifyItemChanged(this.H0);
        }
        LinearLayout linearLayout = this.f13513X;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editSingleSubtitleLayout");
            linearLayout = null;
        }
        linearLayout.setVisibility(8);
        SubtitleItemEditText subtitleItemEditText4 = this.f13514Y;
        if (subtitleItemEditText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editView");
        } else {
            subtitleItemEditText2 = subtitleItemEditText4;
        }
        KeyboardUtils.dismissKeyboard(subtitleItemEditText2);
    }

    public final void LLLLLILLIL() {
        ViewGroup viewGroup = this.s;
        RunnableC1372130lhY runnableC1372130lhY = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            viewGroup = null;
        }
        viewGroup.setVisibility(0);
        if (!SelectAudioTrackSubtitles.LIZIZ()) {
            View view = this.A;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("retryView");
                view = null;
            }
            view.setVisibility(8);
        }
        DmtStatusView dmtStatusView = this.f13516t;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
            dmtStatusView = null;
        }
        dmtStatusView.showLoading();
        HandlerC285110Azi handlerC285110Azi = this.w;
        if (handlerC285110Azi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingTipsHandler");
            handlerC285110Azi = null;
        }
        RunnableC1372130lhY runnableC1372130lhY2 = this.x;
        if (runnableC1372130lhY2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingTipsRunnable");
        } else {
            runnableC1372130lhY = runnableC1372130lhY2;
        }
        handlerC285110Azi.postDelayed(runnableC1372130lhY, 5000L);
        if (SelectAudioTrackSubtitles.LIZIZ()) {
            ValueAnimator valueAnimator = this.y;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 99);
            valueAnimatorOfInt.setDuration(15400L);
            valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfInt.addUpdateListener(new AUListenerS190S0100000_2(this, 43));
            valueAnimatorOfInt.start();
            this.y = valueAnimatorOfInt;
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(15400L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS209S0200000_2(valueAnimatorOfFloat, this, 16));
        this.y = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    public final void LLLLLLZ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        C1371430lgQ c1371430lgQ;
        C1371380lgL fontData;
        ColorSelectLayout colorSelectLayout = this.v1;
        if (colorSelectLayout != null) {
            View viewFindViewWithTag = colorSelectLayout.h.findViewWithTag(Integer.valueOf(ViewCompat.MEASURED_SIZE_MASK));
            if ((viewFindViewWithTag instanceof ColorCircleView) && ((ColorCircleView) viewFindViewWithTag).getColor() == 285212671) {
                viewFindViewWithTag.setVisibility(0);
            }
        }
        ImageView imageView = this.H1;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        TextSelectFontStyleGridLayout textSelectFontStyleGridLayout = this.u1;
        if (textSelectFontStyleGridLayout != null) {
            ViewGroup viewGroup = textSelectFontStyleGridLayout.f;
            String str = null;
            if (!(viewGroup instanceof GridLayout)) {
                viewGroup = null;
            }
            if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0)) != null) {
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C1371430lgQ) && (c1371430lgQ = (C1371430lgQ) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null && (fontData = c1371430lgQ.getFontData()) != null) {
                    str = fontData.LIZIZ;
                }
                if (Intrinsics.areEqual(str, textSelectFontStyleGridLayout.getContext().getString(R.string.__res_0x7f11058b))) {
                    return;
                }
            }
            if (textSelectFontStyleGridLayout.n == null) {
                C1371380lgL c1371380lgL = new C1371380lgL();
                c1371380lgL.LIZ = "";
                c1371380lgL.LJ = textSelectFontStyleGridLayout.getContext().getString(R.string.__res_0x7f11058b);
                c1371380lgL.LIZIZ = textSelectFontStyleGridLayout.getContext().getString(R.string.__res_0x7f11058b);
                c1371380lgL.LIZJ = 1;
                c1371380lgL.LJIIL = 1;
                c1371380lgL.LJIILJJIL = true;
                c1371380lgL.LJIILL = true;
                C1371430lgQ c1371430lgQLIZIZ = textSelectFontStyleGridLayout.LIZIZ(0, c1371380lgL);
                textSelectFontStyleGridLayout.n = c1371430lgQLIZIZ;
                c1371430lgQLIZIZ.setFontData(c1371380lgL);
            }
            ViewGroup viewGroup2 = textSelectFontStyleGridLayout.f;
            if (viewGroup2 != null) {
                viewGroup2.addView(textSelectFontStyleGridLayout.n, 0);
            }
            List<C1371430lgQ> list = textSelectFontStyleGridLayout.c;
            if (list == null) {
                return;
            }
            ((ArrayList) list).add(0, textSelectFontStyleGridLayout.n);
        }
    }

    public final void LLLLLLZZ() {
        int iIntValue;
        C1360610lOy c1360610lOy;
        int iIntValue2;
        C1360610lOy c1360610lOy2;
        getUiActions().LJJJJZI.invoke();
        LLLIIL();
        LLJZIJLIL(true);
        C734060Sk5 c734060Sk5Invoke = getUiActions().LJIIJ.invoke();
        Effect effectInvoke = getUiActions().LJIIJJI.invoke();
        String name = "";
        Effect effect = null;
        if (SelectAudioTrackSubtitles.LIZIZ()) {
            if (StringExtKt.isNotNullOrEmpty(c734060Sk5Invoke.LIZJ)) {
                String str = c734060Sk5Invoke.LIZJ;
                List<String> list = C568550MBm.LIZ;
                try {
                    name = new File(str).getName();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.u.a.ed.co.ut.FileUtil", "gfina", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                name = null;
            }
            this.p2 = name;
            this.u2 = c734060Sk5Invoke.LIZJ;
            this.b2 = c734060Sk5Invoke.LIZ;
            this.g2 = c734060Sk5Invoke.LIZIZ;
            if (effectInvoke != null) {
                effect = (Effect) C2325508x8.LIZ(C2325508x8.LIZJ(effectInvoke), Effect.class);
            }
            this.v2 = effect;
            if (effect != null && !Intrinsics.areEqual(effect.getEffectId(), "default")) {
                LLLLLLZ();
                LLJJIJIL(true, false);
                if (effectInvoke != null && (c1360610lOy2 = this.L1) != null) {
                    c1360610lOy2.LLLLJI(effectInvoke);
                }
            } else {
                LLLIIIIL();
                LLJJIJIL(false, false);
                C1360610lOy c1360610lOy3 = this.L1;
                if (c1360610lOy3 != null) {
                    Effect effect2 = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
                    effect2.setEffectId("default");
                    c1360610lOy3.LLLLJI(effect2);
                }
            }
        } else {
            String str2 = c734060Sk5Invoke.LIZJ;
            if (str2 != null) {
                this.u2 = str2;
                List<String> list2 = C568550MBm.LIZ;
                try {
                    name = new File(str2).getName();
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.u.a.ed.co.ut.FileUtil", "gfina", "java/lang/Exception", ProfileManager.VERSION);
                }
                this.p2 = name;
            }
            this.b2 = c734060Sk5Invoke.LIZ;
            this.g2 = c734060Sk5Invoke.LIZIZ;
            if (effectInvoke != null) {
                effect = (Effect) C2325508x8.LIZ(C2325508x8.LIZJ(effectInvoke), Effect.class);
            }
            this.v2 = effect;
            if (effectInvoke != null && !Intrinsics.areEqual(effectInvoke.getEffectId(), "default")) {
                LLLLLLZ();
                ColorSelectLayout colorSelectLayout = this.v1;
                if (colorSelectLayout != null) {
                    Integer num = this.b2;
                    if (num != null) {
                        iIntValue2 = num.intValue();
                    } else {
                        iIntValue2 = ViewCompat.MEASURED_SIZE_MASK;
                    }
                    colorSelectLayout.setSelectColorView(iIntValue2);
                }
                Integer num2 = this.g2;
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = -1;
                }
                TextStickerEditText.FillMode fillMode = TextStickerEditText.FillMode.getFillMode(iIntValue);
                LinearLayout linearLayout = this.C1;
                if (linearLayout != null) {
                    int iIndexOf = ArraysKt___ArraysKt.indexOf(y2, fillMode);
                    Intrinsics.checkNotNull(fillMode);
                    LLLLZIL(iIndexOf, fillMode, linearLayout);
                }
                C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
                String string = this.p2;
                if (string == null) {
                    string = requireSceneContext().getString(R.string.__res_0x7f11058b);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                c0t36LJIIIIZZ.LJIJ(7, string);
                TextSelectFontStyleGridLayout textSelectFontStyleGridLayout = this.u1;
                if (textSelectFontStyleGridLayout != null) {
                    textSelectFontStyleGridLayout.LJFF();
                }
                if (effectInvoke != null && (c1360610lOy = this.L1) != null) {
                    c1360610lOy.LLLLJI(effectInvoke);
                }
            } else {
                LLLIIIIL();
                LLJJIJIIJIL();
                C1360610lOy c1360610lOy4 = this.L1;
                if (c1360610lOy4 != null) {
                    Effect effect3 = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
                    effect3.setEffectId("default");
                    c1360610lOy4.LLLLJI(effect3);
                }
            }
        }
        if (!getUiActions().LJIIL.invoke().booleanValue()) {
            TextView textView = this.x1;
            if (textView != null) {
                textView.setVisibility(8);
            }
            RecyclerView recyclerView = this.y1;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
        }
        LLLILZ();
        RecyclerView recyclerView2 = this.y1;
        if (recyclerView2 != null) {
            recyclerView2.addOnScrollListener(new ASListenerS19S0100000_29(this, 20));
        }
    }

    public final void LLLILZJ(ArrayList<UtteranceWithWords> subtitleList) {
        Intrinsics.checkNotNullParameter(subtitleList, "subtitleList");
        C1372070lhS c1372070lhS = this.q;
        C1372070lhS c1372070lhS2 = null;
        if (c1372070lhS == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleContentAdapter");
            c1372070lhS = null;
        }
        c1372070lhS.LLLLJI(subtitleList);
        C1372070lhS c1372070lhS3 = this.q;
        if (c1372070lhS3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleContentAdapter");
        } else {
            c1372070lhS2 = c1372070lhS3;
        }
        c1372070lhS2.notifyDataSetChanged();
    }

    public final void LLLJL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        C1360610lOy c1360610lOy = this.L1;
        if (c1360610lOy != null) {
            c1360610lOy.LLLLJI(effect);
        }
        C1360610lOy c1360610lOy2 = this.P;
        if (c1360610lOy2 != null) {
            c1360610lOy2.LLLLJI(effect);
        }
    }

    public final void LLLLLL(boolean z) {
        if (z) {
            ViewGroup viewGroup = this.o;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.o;
        if (viewGroup2 == null) {
            return;
        }
        C1373670lk2.LIZJ(viewGroup2);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLJJJIL(view, this);
        } else {
            OperateMonitor.onClick(view, NewInfiniSubtitleScene.class.getName());
            LLJJJIL(view, this);
        }
    }

    public final void LLLLLJLJLL(boolean z) {
        LinearLayout linearLayout = this.R;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandarinCheckBox");
            linearLayout = null;
        }
        if (linearLayout.getVisibility() != 0) {
            LinearLayout linearLayout3 = this.R;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandarinCheckBox");
            } else {
                linearLayout2 = linearLayout3;
            }
            linearLayout2.setVisibility(0);
            LLLLZLLIL(true);
        }
        if (z) {
            LLLL();
        } else {
            LLLLIILL();
        }
    }

    public final void LLLLZI(AbstractC1371920lhD state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (Intrinsics.areEqual(state, C1371930lhE.LIZIZ)) {
            LLLII();
        } else if (Intrinsics.areEqual(state, C1371940lhF.LIZIZ)) {
            LLLLLJLJLL(true);
        } else {
            LLLLLJLJLL(false);
        }
    }

    public final void LLJZIJLIL(final boolean z) {
        int height;
        this.b1 = z;
        final LinearLayout linearLayout = this.g1;
        if (linearLayout != null) {
            float[] fArr = new float[2];
            int height2 = 0;
            if (!z) {
                height = 0;
            } else {
                height = linearLayout.getHeight();
            }
            fArr[0] = height;
            if (!z) {
                height2 = linearLayout.getHeight();
            }
            fArr[1] = height2;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout, "translationY", fArr);
            objectAnimatorOfFloat.setDuration(300L);
            new AnimatorSet().setInterpolator(new LinearInterpolator());
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0lhV
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (!z) {
                        linearLayout.setVisibility(8);
                        ScrollView scrollView = this.T1;
                        if (scrollView != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(scrollView) != 0) {
                            scrollView.scrollTo(0, 0);
                        }
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    linearLayout.setVisibility(0);
                    if (this.getUiActions().LJJJJ.invoke().booleanValue() && !z) {
                        this.getUiActions().LJJJIL.invoke();
                    }
                }
            });
            objectAnimatorOfFloat.start();
        }
    }

    public final void LLLLZLLIL(boolean z) {
        float f;
        DisplayMetrics displayMetrics;
        SubtitleRecyclerView subtitleRecyclerView = this.p;
        SubtitleRecyclerView subtitleRecyclerView2 = null;
        if (subtitleRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleContentList");
            subtitleRecyclerView = null;
        }
        ViewGroup.LayoutParams layoutParams = subtitleRecyclerView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (z) {
            f = 12;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        } else {
            f = 16;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        }
        marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
        SubtitleRecyclerView subtitleRecyclerView3 = this.p;
        if (subtitleRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleContentList");
        } else {
            subtitleRecyclerView2 = subtitleRecyclerView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(subtitleRecyclerView2, marginLayoutParams);
    }

    public final void LLLLIL(int i) {
        View view = this.c;
        SubtitleItemEditText subtitleItemEditText = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playControlView");
            view = null;
        }
        view.setVisibility(8);
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = this.g;
        if (toolsCustomizedUISeekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            toolsCustomizedUISeekBar = null;
        }
        toolsCustomizedUISeekBar.setVisibility(8);
        getUiActions().LJJJJLL.invoke("click_subtitle");
        LLLIIL();
        UtteranceWithWords utteranceWithWords = (UtteranceWithWords) CollectionsKt___CollectionsKt.getOrNull(getUiStates().getState().LJII, i);
        if (utteranceWithWords == null) {
            return;
        }
        this.P0 = utteranceWithWords;
        this.L0 = utteranceWithWords.deepCopy();
        this.H0 = i;
        if (!getUiActions().LJJJJIZL.invoke().booleanValue()) {
            getUiActions().LJJI.invoke(Integer.valueOf(this.H0));
        }
        MeasureFrameLayout measureFrameLayout = this.W;
        if (measureFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keyboardLayout");
            measureFrameLayout = null;
        }
        measureFrameLayout.setKeyboardCallbackEnabled(true);
        SubtitleItemEditText subtitleItemEditText2 = this.f13514Y;
        if (subtitleItemEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editView");
            subtitleItemEditText2 = null;
        }
        subtitleItemEditText2.requestFocus();
        SubtitleItemEditText subtitleItemEditText3 = this.f13514Y;
        if (subtitleItemEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editView");
            subtitleItemEditText3 = null;
        }
        KeyboardUtils.openKeyboardImplicit(subtitleItemEditText3);
        SubtitleItemEditText subtitleItemEditText4 = this.f13514Y;
        if (subtitleItemEditText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editView");
            subtitleItemEditText4 = null;
        }
        subtitleItemEditText4.setData(utteranceWithWords);
        this.Z = utteranceWithWords.getText();
        SubtitleItemEditText subtitleItemEditText5 = this.f13514Y;
        if (subtitleItemEditText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editView");
            subtitleItemEditText5 = null;
        }
        subtitleItemEditText5.getClass();
        subtitleItemEditText5.setOnKeyListener(new View.OnKeyListener() { // from class: X.0lhg
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i2, KeyEvent keyEvent) {
                return i2 == 66;
            }
        });
        SubtitleItemEditText subtitleItemEditText6 = this.f13514Y;
        if (subtitleItemEditText6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editView");
            subtitleItemEditText6 = null;
        }
        subtitleItemEditText6.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0Bfi
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                if (i2 != 6 && i2 != 2 && i2 != 5 && (keyEvent == null || keyEvent.getKeyCode() != 66 || keyEvent.getAction() != 0)) {
                    return false;
                }
                this.a.LLLLLZ(false);
                this.a.LLLIZZ();
                return true;
            }
        });
        SubtitleItemEditText subtitleItemEditText7 = this.f13514Y;
        if (subtitleItemEditText7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editView");
        } else {
            subtitleItemEditText = subtitleItemEditText7;
        }
        subtitleItemEditText.setTextChangeListener(new InterfaceC1372360lhv() { // from class: X.0lha
            @Override // X.InterfaceC1372360lhv
            public final void LIZIZ(int i2) {
            }

            @Override // X.InterfaceC1372360lhv
            public final void LIZ(UtteranceWithWords line) {
                Intrinsics.checkNotNullParameter(line, "line");
                this.LIZ.getUiActions().LJJIJIL.invoke(line);
            }
        });
    }

    public final void LLLLJ(boolean z) {
        String string;
        View view = this.B;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emptyView");
            view = null;
        }
        view.setVisibility(0);
        if (SelectAudioTrackSubtitles.LIZIZ()) {
            View view3 = this.B;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("emptyView");
                view3 = null;
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.title);
            View view4 = this.B;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("emptyView");
            } else {
                view2 = view4;
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.button);
            if (!getUiStates().getState().LJIL && !getUiStates().getState().LJJ) {
                if (z) {
                    string = getString(R.string.__res_0x7f111377);
                } else {
                    string = getString(R.string.__res_0x7f111376);
                }
                textView.setText(string);
                textView2.setText(getString(R.string.__res_0x7f111378));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 4292));
                return;
            }
            if (!getUiStates().getState().LJIL) {
                textView.setText("没有识别到原声字幕");
                textView2.setText("识别音乐字幕");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene$showEmptyView$2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        ViewEventTracker.onViewClick(view5);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view5);
                        } else {
                            OperateMonitor.onClick(view5, NewInfiniSubtitleScene$showEmptyView$2.class.getName());
                            LIZ(this, view5);
                        }
                    }

                    public static void LIZ(NewInfiniSubtitleScene$showEmptyView$2 newInfiniSubtitleScene$showEmptyView$2, View view5) {
                        Function1<SlotsType, Unit> function1 = newInfiniSubtitleScene$showEmptyView$2.a.getUiActions().LJIJJLI;
                        SlotsType slotsType = SlotsType.MUSIC;
                        function1.invoke(slotsType);
                        String simpleName = null;
                        newInfiniSubtitleScene$showEmptyView$2.a.getUiActions().LJIIZILJ.invoke(null, new ALambdaS860S0100000_29(newInfiniSubtitleScene$showEmptyView$2.a, 1131));
                        newInfiniSubtitleScene$showEmptyView$2.a.getUiActions().LJJLIIIJJIZ.invoke("fail", slotsType, "click_track_button");
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(newInfiniSubtitleScene$showEmptyView$2.toString());
                                sb.append(',');
                                if (view5 != null) {
                                    simpleName = view5.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.v2.NewInfiniSubtitleScene$showEmptyView$2", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_v2_NewInfiniSubtitleScene$showEmptyView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                return;
            } else {
                if (getUiStates().getState().LJJ) {
                    return;
                }
                textView.setText("没有识别到音乐字幕");
                textView2.setText("识别原声字幕");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene$showEmptyView$3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        ViewEventTracker.onViewClick(view5);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view5);
                        } else {
                            OperateMonitor.onClick(view5, NewInfiniSubtitleScene$showEmptyView$3.class.getName());
                            LIZ(this, view5);
                        }
                    }

                    public static void LIZ(NewInfiniSubtitleScene$showEmptyView$3 newInfiniSubtitleScene$showEmptyView$3, View view5) {
                        Function1<SlotsType, Unit> function1 = newInfiniSubtitleScene$showEmptyView$3.a.getUiActions().LJIJJLI;
                        SlotsType slotsType = SlotsType.ORIGINAL;
                        function1.invoke(slotsType);
                        String simpleName = null;
                        newInfiniSubtitleScene$showEmptyView$3.a.getUiActions().LJIIZILJ.invoke(null, new ALambdaS860S0100000_29(newInfiniSubtitleScene$showEmptyView$3.a, 1132));
                        newInfiniSubtitleScene$showEmptyView$3.a.getUiActions().LJJLIIIJJIZ.invoke("fail", slotsType, "click_track_button");
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(newInfiniSubtitleScene$showEmptyView$3.toString());
                                sb.append(',');
                                if (view5 != null) {
                                    simpleName = view5.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.v2.NewInfiniSubtitleScene$showEmptyView$3", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_v2_NewInfiniSubtitleScene$showEmptyView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                return;
            }
        }
        View view5 = this.B;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emptyView");
        } else {
            view2 = view5;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.b5b), new ACListenerS40S0100000_2(this, 4293));
    }

    public final void LLLLLZ(boolean z) {
        View view = null;
        if (SelectAudioTrackSubtitles.LIZIZ()) {
            if (getUiActions().LJJJJI.invoke().booleanValue()) {
                View view2 = this.d;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("advanceTitleView");
                    view2 = null;
                }
                view2.setVisibility(0);
                if (z) {
                    View view3 = this.e;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("advanceSaveView");
                    } else {
                        view = view3;
                    }
                    view.setVisibility(8);
                    return;
                }
                View view4 = this.e;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("advanceSaveView");
                } else {
                    view = view4;
                }
                view.setVisibility(0);
                return;
            }
            View view5 = this.b;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveView");
                view5 = null;
            }
            view5.setVisibility(0);
            View view6 = this.a;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cancelView");
                view6 = null;
            }
            view6.setVisibility(0);
            if (z) {
                View view7 = this.b;
                if (view7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("saveView");
                    view7 = null;
                }
                view7.setEnabled(false);
                View view8 = this.b;
                if (view8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("saveView");
                } else {
                    view = view8;
                }
                view.setAlpha(0.34f);
                return;
            }
            View view9 = this.b;
            if (view9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveView");
                view9 = null;
            }
            view9.setEnabled(true);
            View view10 = this.b;
            if (view10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveView");
            } else {
                view = view10;
            }
            view.setAlpha(1.0f);
            return;
        }
        if (getUiActions().LJJJJI.invoke().booleanValue()) {
            return;
        }
        View view11 = this.b;
        if (view11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveView");
            view11 = null;
        }
        view11.setVisibility(0);
        View view12 = this.a;
        if (view12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelView");
        } else {
            view = view12;
        }
        view.setVisibility(0);
    }

    public final void LLLLLZL(boolean z) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        ViewGroup.LayoutParams layoutParams5;
        ViewGroup.LayoutParams layoutParams6;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams7;
        ViewGroup.LayoutParams layoutParams8;
        ViewGroup.LayoutParams layoutParams9;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.LayoutParams layoutParams10;
        ViewGroup viewGroup = null;
        if (SelectAudioTrackSubtitles.LIZIZ()) {
            if (z) {
                View view = this.c;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playControlView");
                    view = null;
                }
                view.setVisibility(8);
                ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = this.g;
                if (toolsCustomizedUISeekBar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                    toolsCustomizedUISeekBar = null;
                }
                toolsCustomizedUISeekBar.setVisibility(8);
                LLLIIL();
                int iLLJLLL = LLJLLL();
                float f = 44;
                int iRoundToInt = iLLJLLL - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                ViewGroup viewGroup2 = this.o;
                if (viewGroup2 != null && (layoutParams10 = viewGroup2.getLayoutParams()) != null) {
                    layoutParams10.height = iLLJLLL;
                }
                View[] viewArr = new View[4];
                ViewGroup viewGroup3 = this.s;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                    viewGroup3 = null;
                }
                viewArr[0] = viewGroup3;
                viewArr[1] = LLJLLIL();
                View view2 = this.B;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("emptyView");
                    view2 = null;
                }
                viewArr[2] = view2;
                View view3 = this.A;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("retryView");
                    view3 = null;
                }
                viewArr[3] = view3;
                for (View view4 : CollectionsKt__CollectionsKt.listOf((Object[]) viewArr)) {
                    if (view4 != null) {
                        layoutParams9 = view4.getLayoutParams();
                    } else {
                        layoutParams9 = null;
                    }
                    if ((layoutParams9 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams9) != null) {
                        marginLayoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        marginLayoutParams2.height = iRoundToInt;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, marginLayoutParams2);
                    }
                }
                LinearLayout linearLayout = this.g1;
                if (linearLayout != null && (layoutParams8 = linearLayout.getLayoutParams()) != null) {
                    layoutParams8.height = iLLJLLL;
                }
                ViewGroup viewGroup4 = this.o;
                if (viewGroup4 != null) {
                    viewGroup4.setClickable(true);
                    return;
                }
                return;
            }
            View view5 = this.c;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playControlView");
                view5 = null;
            }
            view5.setVisibility(0);
            ToolsCustomizedUISeekBar toolsCustomizedUISeekBar2 = this.g;
            if (toolsCustomizedUISeekBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                toolsCustomizedUISeekBar2 = null;
            }
            toolsCustomizedUISeekBar2.setVisibility(0);
            int iLLJLLL2 = LLJLLL();
            ViewGroup viewGroup5 = this.o;
            if (viewGroup5 != null && (layoutParams7 = viewGroup5.getLayoutParams()) != null) {
                layoutParams7.height = iLLJLLL2;
            }
            View[] viewArr2 = new View[4];
            ViewGroup viewGroup6 = this.s;
            if (viewGroup6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                viewGroup6 = null;
            }
            viewArr2[0] = viewGroup6;
            viewArr2[1] = LLJLLIL();
            View view6 = this.B;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("emptyView");
                view6 = null;
            }
            viewArr2[2] = view6;
            View view7 = this.A;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("retryView");
                view7 = null;
            }
            viewArr2[3] = view7;
            for (View view8 : CollectionsKt__CollectionsKt.listOf((Object[]) viewArr2)) {
                if (view8 != null) {
                    layoutParams6 = view8.getLayoutParams();
                } else {
                    layoutParams6 = null;
                }
                if ((layoutParams6 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams6) != null) {
                    marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams.height = iLLJLLL2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view8, marginLayoutParams);
                }
            }
            LinearLayout linearLayout2 = this.g1;
            if (linearLayout2 != null && (layoutParams5 = linearLayout2.getLayoutParams()) != null) {
                layoutParams5.height = iLLJLLL2;
                return;
            }
            return;
        }
        if (z) {
            View view9 = this.c;
            if (view9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playControlView");
                view9 = null;
            }
            view9.setVisibility(8);
            View view10 = this.d;
            if (view10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("advanceTitleView");
                view10 = null;
            }
            view10.setVisibility(0);
            ToolsCustomizedUISeekBar toolsCustomizedUISeekBar3 = this.g;
            if (toolsCustomizedUISeekBar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                toolsCustomizedUISeekBar3 = null;
            }
            toolsCustomizedUISeekBar3.setVisibility(8);
            LLLIIL();
            ViewGroup viewGroup7 = this.o;
            if (viewGroup7 != null && (layoutParams4 = viewGroup7.getLayoutParams()) != null) {
                layoutParams4.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 331, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            ViewGroup viewGroup8 = this.s;
            if (viewGroup8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            } else {
                viewGroup = viewGroup8;
            }
            float f2 = 331;
            viewGroup.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            LinearLayout linearLayout3 = this.g1;
            if (linearLayout3 != null && (layoutParams3 = linearLayout3.getLayoutParams()) != null) {
                layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            ViewGroup viewGroup9 = this.o;
            if (viewGroup9 != null) {
                viewGroup9.setClickable(true);
                return;
            }
            return;
        }
        View view11 = this.d;
        if (view11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("advanceTitleView");
            view11 = null;
        }
        view11.setVisibility(8);
        View view12 = this.c;
        if (view12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playControlView");
            view12 = null;
        }
        view12.setVisibility(0);
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar4 = this.g;
        if (toolsCustomizedUISeekBar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            toolsCustomizedUISeekBar4 = null;
        }
        toolsCustomizedUISeekBar4.setVisibility(0);
        ViewGroup viewGroup10 = this.s;
        if (viewGroup10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        } else {
            viewGroup = viewGroup10;
        }
        ViewGroup.LayoutParams layoutParams11 = viewGroup.getLayoutParams();
        int i = C2;
        layoutParams11.height = i;
        ViewGroup viewGroup11 = this.o;
        if (viewGroup11 != null && (layoutParams2 = viewGroup11.getLayoutParams()) != null) {
            layoutParams2.height = i;
        }
        LinearLayout linearLayout4 = this.g1;
        if (linearLayout4 != null && (layoutParams = linearLayout4.getLayoutParams()) != null) {
            layoutParams.height = i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLZIL(final kotlin.jvm.functions.Function0<kotlin.Unit> r6, final kotlin.jvm.functions.Function0<kotlin.Unit> r7) {
        /*
            r5 = this;
            android.view.ViewGroup r4 = r5.n
            r2 = 0
            java.lang.String r1 = "rootContainer"
            if (r4 != 0) goto Lb
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r4 = r2
        Lb:
            int r3 = com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene.G2
            android.view.ViewGroup r0 = r5.n
            if (r0 != 0) goto L15
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r2
        L15:
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L38
            android.view.ViewGroup r0 = r5.n
            if (r0 != 0) goto L36
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
        L22:
            float r1 = r2.getAlpha()
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L38
            r1 = 0
        L2d:
            X.0lhK r0 = new X.0lhK
            r0.<init>()
            X.C959603iJ.LIZ(r4, r3, r1, r0)
            return
        L36:
            r2 = r0
            goto L22
        L38:
            r1 = 300(0x12c, double:1.48E-321)
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene.LLLLLZIL(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0):void");
    }

    public final void LLJJIJIL(boolean z, boolean z2) {
        int iIntValue;
        String string;
        String str;
        Integer num;
        Integer num2;
        int iIntValue2 = -1;
        if (!z2 && (num2 = this.b2) != null) {
            Intrinsics.checkNotNull(num2);
            iIntValue = num2.intValue();
        } else if (z) {
            iIntValue = ViewCompat.MEASURED_SIZE_MASK;
        } else {
            iIntValue = -1;
        }
        ColorSelectLayout colorSelectLayout = this.v1;
        if (colorSelectLayout != null) {
            colorSelectLayout.setSelectColorView(iIntValue);
        }
        if (!z2 && (num = this.g2) != null) {
            Intrinsics.checkNotNull(num);
            iIntValue2 = num.intValue();
        } else if (!z) {
            iIntValue2 = 1;
        }
        TextStickerEditText.FillMode fillMode = TextStickerEditText.FillMode.getFillMode(iIntValue2);
        LinearLayout linearLayout = this.C1;
        if (linearLayout != null) {
            int iIndexOf = ArraysKt___ArraysKt.indexOf(y2, fillMode);
            Intrinsics.checkNotNull(fillMode);
            LLLLZIL(iIndexOf, fillMode, linearLayout);
        }
        if (!z2 && (str = this.p2) != null) {
            C0T36.LJIIIIZZ().LJIJ(7, str);
        } else if (z) {
            C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
            Context contextRequireSceneContext = requireSceneContext();
            if (contextRequireSceneContext != null) {
                string = contextRequireSceneContext.getString(R.string.__res_0x7f11058b);
            } else {
                string = null;
            }
            c0t36LJIIIIZZ.LJIJ(7, string);
        } else {
            C1371380lgL c1371380lgL = (C1371380lgL) CollectionsKt___CollectionsKt.firstOrNull((List) C0T36.LJIIIIZZ().LJI());
            if (c1371380lgL != null) {
                C0T36.LJIIIIZZ().LJIJ(7, c1371380lgL.LJ);
                TextSelectFontStyleGridLayout textSelectFontStyleGridLayout = this.u1;
                if (textSelectFontStyleGridLayout != null) {
                    textSelectFontStyleGridLayout.LJFF();
                }
            }
        }
        TextSelectFontStyleGridLayout textSelectFontStyleGridLayout2 = this.u1;
        if (textSelectFontStyleGridLayout2 != null) {
            textSelectFontStyleGridLayout2.LJFF();
        }
    }

    public static void LLJJJIL(View view, NewInfiniSubtitleScene newInfiniSubtitleScene) {
        Integer numValueOf;
        String effectId;
        String effectId2;
        String effectId3;
        String effectId4;
        newInfiniSubtitleScene.getClass();
        String simpleName = null;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.zg__res_0x7f0aa63e) {
                if (SelectAudioTrackSubtitles.LIZIZ()) {
                    Effect effectInvoke = newInfiniSubtitleScene.getUiActions().LJIIJJI.invoke();
                    if (effectInvoke != null) {
                        effectId3 = effectInvoke.getEffectId();
                    } else {
                        effectId3 = null;
                    }
                    Effect effect = newInfiniSubtitleScene.v2;
                    if (effect != null) {
                        effectId4 = effect.getEffectId();
                    } else {
                        effectId4 = null;
                    }
                    if (!Intrinsics.areEqual(effectId3, effectId4)) {
                        newInfiniSubtitleScene.getUiActions().LJII.invoke(newInfiniSubtitleScene.v2, new ALambdaS860S0100000_29(newInfiniSubtitleScene, 1109));
                    } else {
                        newInfiniSubtitleScene.getUiActions().LJIIIZ.invoke(newInfiniSubtitleScene.b2, newInfiniSubtitleScene.g2, newInfiniSubtitleScene.u2, 4);
                        newInfiniSubtitleScene.LLJJJ();
                    }
                } else {
                    Effect effectInvoke2 = newInfiniSubtitleScene.getUiActions().LJIIJJI.invoke();
                    if (effectInvoke2 != null) {
                        effectId = effectInvoke2.getEffectId();
                    } else {
                        effectId = null;
                    }
                    Effect effect2 = newInfiniSubtitleScene.v2;
                    if (effect2 != null) {
                        effectId2 = effect2.getEffectId();
                    } else {
                        effectId2 = null;
                    }
                    if (!Intrinsics.areEqual(effectId, effectId2)) {
                        newInfiniSubtitleScene.getUiActions().LJII.invoke(newInfiniSubtitleScene.v2, null);
                    }
                    newInfiniSubtitleScene.getUiActions().LJIIIZ.invoke(newInfiniSubtitleScene.b2, newInfiniSubtitleScene.g2, newInfiniSubtitleScene.u2, 4);
                    newInfiniSubtitleScene.LLJJJ();
                }
            } else if (numValueOf.intValue() == R.id.zg_) {
                newInfiniSubtitleScene.LLJJJ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(newInfiniSubtitleScene.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.v2.NewInfiniSubtitleScene", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_v2_NewInfiniSubtitleScene_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0023 A[PHI: r1
      0x0023: PHI (r1v11 java.lang.String) = (r1v0 java.lang.String), (r1v12 java.lang.String) binds: [B:7:0x0021, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLILZLLLI(com.ss.android.ugc.effectmanager.effect.model.Effect r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene.LLLILZLLLI(com.ss.android.ugc.effectmanager.effect.model.Effect, boolean):void");
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e3f, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LLLLZIL(int i, TextStickerEditText.FillMode fillMode, LinearLayout linearLayout) {
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, i2);
            if (fillMode == y2[i2] && i == i2) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground((Drawable) this.V1.getValue());
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(null);
            }
        }
    }
}
