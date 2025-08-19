package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel;

import X.C0SW1;
import X.C768950TzG;
import X.C768960TzH;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS10S0100000_18;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyTrimTimePlayHead;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.base.NLEVideoTrackAdapter;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.android.editor.preview.gesture.CommonGestureLayout;
import com.ss.ugc.android.editor.preview.gesture.GestureScene;
import com.ss.ugc.android.editor.track.frame.VideoFrameCache;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes11.dex */
public final class UnifyAdjustRangeUIScene extends UIScene<C768960TzH, C768950TzG> {
    public static final int o;
    public static final float p;
    public RecyclerView a;
    public TextView b;
    public UnifyTrimTimePlayHead c;
    public boolean d;
    public int e;
    public float f;
    public long g;
    public int h;
    public long i;
    public int j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13580m = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(677));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 826));

    static {
        int iLIZ = C0SW1.LIZ(260.0f);
        o = iLIZ;
        p = iLIZ - C0SW1.LIZ(3.0f);
    }

    public final float LLJJIJIIJIL() {
        long jIntValue = ((Number) getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.UnifyAdjustRangeUIScene$updatePlayHeadX$currentPlayTime$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C768960TzH) obj).LIZJ);
            }
        }).getValue()).intValue() - this.j;
        this.g = jIntValue;
        float fMin = Math.min(Math.max(jIntValue * this.f, 0.0f), p);
        UnifyTrimTimePlayHead unifyTrimTimePlayHead = this.c;
        if (unifyTrimTimePlayHead != null) {
            unifyTrimTimePlayHead.setX(fMin);
        }
        return fMin;
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ((CommonGestureLayout) this.n.getValue()).setScene(GestureScene.TRIM_AND_CROP);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jj_);
        this.a = recyclerView;
        if (recyclerView != null) {
            recyclerView.setImportantForAccessibility(4);
        }
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hint);
        this.c = (UnifyTrimTimePlayHead) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3s8_res_0x7f0ac163);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._030_res_0x7f0ab030), new View.OnClickListener() { // from class: X.04iZ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1216004iZ.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1216004iZ viewOnClickListenerC1216004iZ, View view2) {
                String simpleName;
                viewOnClickListenerC1216004iZ.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1216004iZ.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.uni4.pa.UnifyAdjustRangeUIScene$onViewCreated$1", "com_ss_android_ugc_aweme_tools_infini_unifyeditor_panel_UnifyAdjustRangeUIScene$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        UnifyTrimTimePlayHead unifyTrimTimePlayHead = this.c;
        if (unifyTrimTimePlayHead != null) {
            unifyTrimTimePlayHead.setOnMoveListener(new ALambdaS955S0100000_18(this, 44));
            unifyTrimTimePlayHead.setOnMoveDownListener(new ALambdaS902S0100000_18(this, 821));
            unifyTrimTimePlayHead.setOnMoveUpListener(new ALambdaS902S0100000_18(this, 822));
        }
        DisplayMetrics displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        if (displayMetrics != null) {
            i = displayMetrics.widthPixels;
        } else {
            i = 0;
        }
        int i2 = (i - o) / 2;
        RecyclerView recyclerView2 = this.a;
        if (recyclerView2 != null) {
            recyclerView2.setPadding(i2, 0, i2, 0);
        }
        RecyclerView recyclerView3 = this.a;
        if (recyclerView3 != null) {
            recyclerView3.setClipToPadding(false);
        }
        RecyclerView recyclerView4 = this.a;
        if (recyclerView4 != null) {
            recyclerView4.addOnScrollListener(new ASListenerS10S0100000_18(this, 3));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b5b), new ACListenerS40S0100000_2(this, 4320));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d5y), new ACListenerS40S0100000_2(this, 4321));
        NLEVideoTrackAdapter nLEVideoTrackAdapter = (NLEVideoTrackAdapter) this.f13580m.getValue();
        VideoFrameCache frameCache = getUiStates().getState().LIZ;
        nLEVideoTrackAdapter.getClass();
        Intrinsics.checkNotNullParameter(frameCache, "frameCache");
        nLEVideoTrackAdapter.e = frameCache;
        frameCache.LIZIZ(nLEVideoTrackAdapter);
        RecyclerView recyclerView5 = this.a;
        if (recyclerView5 != null) {
            recyclerView5.setAdapter((RecyclerView.Adapter) this.f13580m.getValue());
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireSceneContext());
            linearLayoutManager.setOrientation(0);
            recyclerView5.setLayoutManager(linearLayoutManager);
            recyclerView5.setHasFixedSize(true);
            recyclerView5.setBackground(null);
            recyclerView5.setItemAnimator(null);
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.UnifyAdjustRangeUIScene.onViewCreated.7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C768960TzH) obj).LIZIZ;
            }
        }, null, new ALambdaS902S0100000_18(this, 823), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.UnifyAdjustRangeUIScene.onViewCreated.9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C768960TzH) obj).LIZLLL;
            }
        }, null, new ALambdaS902S0100000_18(this, 819), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.UnifyAdjustRangeUIScene.onViewCreated.11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C768960TzH) obj).LIZJ);
            }
        }, null, new ALambdaS902S0100000_18(this, 820), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2136, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
