package com.ss.android.ugc.aweme.projectscreen_impl.inner;

import X.AbstractC2264811De0;
import X.C094H;
import X.C1141200fh5;
import X.C1220830hlW;
import X.C20848816bT;
import X.C2264801Ddz;
import X.C2264821De1;
import X.C2264861De5;
import X.C2264901De9;
import X.InterfaceC23545094i;
import Y.AObjectS525S0100000_48;
import android.app.Activity;
import android.content.Context;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.ui.PendantAvoidService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.common.interfaces.StartCastSendPlayCallBack;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastInnerEnableExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.init.CastSettingsManager;
import com.ss.android.ugc.aweme.projectscreen_impl.exp.CastSettingHelper;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerPlayInfoHelper;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CompilationPlayAwemeFetchService;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.data.GeneralSearchAwemeFetchService;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.data.HomePagePostAwemeFetchService;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.data.LandscapeAwemeFetchService;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.data.RecommendAwemeFetchService;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.data.SearchResultAwemeFetchService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class CastInnerService implements ICastInnerService {
    public static volatile CastInnerService LJI;
    public C1141200fh5 LIZIZ;
    public WeakReference<View> LIZJ;
    public final HashMap<String, Long> LIZLLL = new HashMap<>();
    public boolean LJ = true;
    public final HashMap<String, C1220830hlW> LJFF = MapsKt__MapsKt.hashMapOf(TuplesKt.to("homepage_hot", new RecommendAwemeFetchService()), TuplesKt.to("landscape_mode", new LandscapeAwemeFetchService()), TuplesKt.to("others_homepage", new HomePagePostAwemeFetchService()), TuplesKt.to("others_homepage_landscape_mode", new HomePagePostAwemeFetchService()), TuplesKt.to("personal_homepage", new HomePagePostAwemeFetchService()), TuplesKt.to("personal_homepage_landscape_mode", new HomePagePostAwemeFetchService()), TuplesKt.to("compilation_play", new CompilationPlayAwemeFetchService()), TuplesKt.to("compilation_play_landscape_mode", new CompilationPlayAwemeFetchService()), TuplesKt.to("search_result", new SearchResultAwemeFetchService()), TuplesKt.to("general_search", new GeneralSearchAwemeFetchService()));

    public static CastInnerService LJIIL() {
        if (LJI == null) {
            synchronized (CastInnerService.class) {
                if (LJI == null) {
                    LJI = new CastInnerService();
                }
            }
        }
        return LJI;
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService
    public final void LJIIJ() {
        this.LJ = false;
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService
    public final C094H LJIIIIZZ() {
        return C2264801Ddz.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService
    public final boolean LIZ() {
        if (CastInnerEnableExperiment.LIZ() && this.LJ) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService
    public final boolean LJII() {
        C2264801Ddz c2264801Ddz = C2264801Ddz.LIZ;
        Boolean value = C2264801Ddz.LIZIZ.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService
    public final View LJIIIZ(C2264901De9 params) {
        Context context;
        Intrinsics.checkNotNullParameter(params, "params");
        AbstractC2264811De0 abstractC2264811De0LIZ = C2264861De5.a.LIZ(params);
        CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
        WeakReference<Context> weakReference = params.LIZJ;
        if (weakReference != null) {
            context = weakReference.get();
        } else {
            context = null;
        }
        return castSourceUIManager.getInnerCastControlView(context, abstractC2264811De0LIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C2264901De9 r4) {
        /*
            r3 = this;
            java.lang.String r0 = "castParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r1 = r4.LJ
            java.lang.String r0 = "related_video_page"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r2 = 1
            if (r0 != 0) goto L12
            r3.LJ = r2
        L12:
            boolean r0 = r3.LJII()
            if (r0 == 0) goto L19
            return
        L19:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.projectscreen_api.experiment.CastUseRecommendStreamExperiment.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L5d
            com.ss.android.ugc.aweme.projectscreen_api.api.ICastService r0 = X.C2264821De1.LIZ
            java.lang.String r0 = r4.LJ
            boolean r0 = X.C2264821De1.LJFF(r0)
            if (r0 != 0) goto L5d
            com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper r0 = com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper.LIZ
            java.util.HashMap<java.lang.String, X.0hlW> r1 = r3.LJFF
            java.lang.String r0 = "homepage_hot"
            java.lang.Object r0 = r1.get(r0)
            X.0hlW r0 = (X.C1220830hlW) r0
            com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper.LJI = r0
        L3f:
            boolean r0 = com.ss.android.ugc.aweme.projectscreen_api.experiment.CastLongVideoAutoPlayOptExperiment.LIZ()
            if (r0 == 0) goto L5c
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.LIZ
            if (r0 == 0) goto L5c
            boolean r0 = r0.isCopyRightLongVideo()
            if (r0 != r2) goto L5c
            int r1 = r4.LJI
            r0 = 101(0x65, float:1.42E-43)
            if (r1 != r0) goto L5c
            X.16bT<java.lang.Boolean> r1 = X.C2264801Ddz.LJIIIIZZ
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
        L5c:
            return
        L5d:
            com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper r0 = com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper.LIZ
            java.util.HashMap<java.lang.String, X.0hlW> r1 = r3.LJFF
            java.lang.String r0 = r4.LJ
            java.lang.Object r0 = r1.get(r0)
            X.0hlW r0 = (X.C1220830hlW) r0
            com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper.LJI = r0
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.projectscreen_impl.inner.CastInnerService.LIZJ(X.1De9):void");
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService
    public final void LJIIJJI(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!Intrinsics.areEqual(reason, "enter_related_video_page") && !Intrinsics.areEqual(reason, "enter_live_cast")) {
            CastSourceUIManager.INSTANCE.exitCasting("stop_inner_cast");
        }
        C2264801Ddz.LJFF.setValue(Boolean.TRUE);
        if (!LJII()) {
            C2264861De5 c2264861De5 = C2264861De5.a;
            CastSourceUIManager.INSTANCE.removeGlobalPlayListener(C2264861De5.b);
            C20848816bT<Boolean> c20848816bT = C2264801Ddz.LIZIZ;
            Boolean bool = Boolean.FALSE;
            c20848816bT.setValue(bool);
            C2264801Ddz.LIZJ.setValue(bool);
            C2264801Ddz.LIZLLL.setValue(null);
            C2264801Ddz.LJIIJ.setValue(-1);
            C2264861De5.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService
    public final void updateCastCtrlViewStatus(View view, boolean z) {
        CastSourceUIManager.INSTANCE.updateCastCtrlViewStatus(view, z);
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService
    public final void LJFF(C2264901De9 params, View view) {
        Intrinsics.checkNotNullParameter(params, "params");
        CastSourceUIManager.INSTANCE.updateCastCtrlViewUIDepend(C2264861De5.a.LIZ(params), view);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme r11, boolean r12) {
        /*
            r10 = this;
            if (r11 != 0) goto L3
            return
        L3:
            X.16bT<X.1De9> r6 = X.C2264801Ddz.LIZLLL
            java.lang.Object r1 = r6.getValue()
            X.1De9 r1 = (X.C2264901De9) r1
            r0 = 0
            if (r1 == 0) goto L40
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r1.LIZ
        L10:
            X.1De9 r5 = X.C2264821De1.LIZJ(r0, r11)
            java.util.HashMap<java.lang.String, java.lang.Long> r2 = r10.LIZLLL
            java.lang.String r1 = X.C2264821De1.LIZLLL(r11)
            java.lang.Object r1 = r2.get(r1)
            java.lang.Long r1 = (java.lang.Long) r1
            if (r1 == 0) goto L42
            long r1 = r1.longValue()
            long r8 = java.lang.System.currentTimeMillis()
            long r8 = r8 - r1
            if (r12 == 0) goto L44
            android.util.LruCache<java.lang.String, java.lang.String> r1 = com.ss.android.ugc.aweme.projectscreen_impl.exp.CastSettingHelper.LIZ
            org.json.JSONObject r7 = com.ss.android.ugc.aweme.projectscreen_api.init.CastSettingsManager.LIZ()
            java.lang.String r3 = "play_cast_time_check_interval"
            r1 = 5000(0x1388, double:2.4703E-320)
            long r2 = r7.optLong(r3, r1)
            int r1 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r1 >= 0) goto L55
            return
        L40:
            r4 = r0
            goto L10
        L42:
            if (r12 != 0) goto L55
        L44:
            java.util.HashMap<java.lang.String, java.lang.Long> r7 = r10.LIZLLL
            java.lang.String r3 = X.C2264821De1.LIZLLL(r11)
            long r1 = java.lang.System.currentTimeMillis()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r7.put(r3, r1)
        L55:
            X.1De5 r1 = X.C2264861De5.a
            X.1De0 r3 = r1.LIZ(r5)
            com.bytedance.ott.sourceui.api.CastSourceUIManager r2 = com.bytedance.ott.sourceui.api.CastSourceUIManager.INSTANCE
            java.lang.ref.WeakReference<android.view.View> r1 = r10.LIZJ
            if (r1 == 0) goto L67
            java.lang.Object r0 = r1.get()
            android.view.View r0 = (android.view.View) r0
        L67:
            r2.playNewCastInfo(r0, r3)
            r6.setValue(r5)
            com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper r0 = com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper.LIZ
            int r0 = com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper.LJ
            int r0 = r0 + 1
            com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper.LJ = r0
            X.16bT<java.lang.Boolean> r0 = X.C2264801Ddz.LJIIIZ
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Laf
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r1 = com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper.LIZJ
            int r0 = kotlin.collections.CollectionsKt.indexOf(r1, r4)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            int r4 = r1.indexOf(r11)
            r3 = 0
            r2 = -1
            if (r0 == r2) goto Lb0
            if (r4 == r2) goto Lb0
            if (r0 >= r4) goto Lb0
            int r0 = com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper.LJFF
            int r0 = r0 + 1
            com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper.LJFF = r0
        L9d:
            int r1 = com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper.LJFF
            int r0 = com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper.LJIIJJI
            if (r1 <= r0) goto Laf
            if (r4 == r2) goto Laf
            com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper.LIZ(r4, r11)
            int r0 = com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper.LJIIIIZZ
            com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerPlayInfoHelper.LIZJ(r0)
            com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper.LJFF = r3
        Laf:
            return
        Lb0:
            com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper.LJFF = r3
            goto L9d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.projectscreen_impl.inner.CastInnerService.LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme, boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService
    public final void LJ(final Aweme aweme, Long l, final boolean z) {
        View view;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C2264901De9 c2264901De9LIZJ = C2264821De1.LIZJ(l, aweme);
        AbstractC2264811De0 abstractC2264811De0LIZ = C2264861De5.a.LIZ(c2264901De9LIZJ);
        this.LIZJ = new WeakReference<>(ICastInnerService.LIZ.getInstance().LJIIIZ(c2264901De9LIZJ));
        this.LIZLLL.put(C2264821De1.LIZLLL(aweme), Long.valueOf(System.currentTimeMillis()));
        CastInnerPlayInfoHelper.LIZJ = 0;
        C2264801Ddz.LIZLLL.setValue(c2264901De9LIZJ);
        CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
        WeakReference<View> weakReference = this.LIZJ;
        if (weakReference != null) {
            view = weakReference.get();
        } else {
            view = null;
        }
        castSourceUIManager.startCastSendPlay(view, abstractC2264811De0LIZ, new StartCastSendPlayCallBack() { // from class: X.1DeH
            @Override // com.bytedance.ott.sourceui.api.common.interfaces.StartCastSendPlayCallBack
            public final void onFailed() {
            }

            @Override // com.bytedance.ott.sourceui.api.common.interfaces.StartCastSendPlayCallBack
            public final void onSuccess() {
                if (z) {
                    C2264891De8.LIZ(0, aweme);
                } else {
                    CastInnerPlayInfoHelper.LIZJ(CastInnerDataHelper.LJIIIIZZ);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService
    public final InterfaceC23545094i LJI(Context context, ViewGroup container, final String enterFrom) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        LruCache<String, String> lruCache = CastSettingHelper.LIZ;
        if (!CastSettingsManager.LIZ().optBoolean("is_show_flow_item", true)) {
            return null;
        }
        if (this.LIZIZ == null) {
            Activity mainActivity = ActivityStack.getMainActivity();
            if (mainActivity != null) {
                this.LIZIZ = new C1141200fh5(mainActivity);
                PendantAvoidService pendantAvoidService = PendantAvoidService.LIZJ;
                AObjectS525S0100000_48 aObjectS525S0100000_48 = new AObjectS525S0100000_48(this, 8);
                pendantAvoidService.getClass();
                pendantAvoidService.LIZ.add(aObjectS525S0100000_48);
            }
            C1141200fh5 c1141200fh5 = this.LIZIZ;
            if (c1141200fh5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1141200fh5, new View.OnClickListener() { // from class: X.15Je
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) throws JSONException {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC20541115Je.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC20541115Je viewOnClickListenerC20541115Je, View view) throws JSONException {
                        C2264901De9 value;
                        Context context2;
                        viewOnClickListenerC20541115Je.getClass();
                        C20848816bT<Boolean> c20848816bT = C2264881De7.LJIILLIIL;
                        if (c20848816bT != null && Intrinsics.areEqual(c20848816bT.getValue(), Boolean.TRUE) && c20848816bT != null) {
                            c20848816bT.setValue(Boolean.FALSE);
                        }
                        C20848816bT<C2264901De9> c20848816bT2 = C2264801Ddz.LIZLLL;
                        String simpleName = null;
                        if (c20848816bT2 != null && (value = c20848816bT2.getValue()) != null) {
                            String str = enterFrom;
                            ArrayList arrayList = new ArrayList();
                            arrayList.addAll(CastInnerDataHelper.LIZJ);
                            synchronized (arrayList) {
                                HashMap map = new HashMap();
                                map.put("previous_page", str);
                                map.put("enter_method", "floating_view");
                                WeakReference<Context> weakReference = value.LIZJ;
                                if (weakReference != null) {
                                    context2 = weakReference.get();
                                } else {
                                    context2 = null;
                                }
                                C2250371Cvo.LIZ(context2, value.LIZ, arrayList, map);
                            }
                            C2264761Ddv.LIZIZ(new JSONObject(), value);
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC20541115Je.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro20.inn1.CastInnerService$showCastFlowItem$2", "com_ss_android_ugc_aweme_projectscreen_impl_inner_CastInnerService$showCastFlowItem$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
        C1141200fh5 c1141200fh52 = this.LIZIZ;
        if (c1141200fh52 != null) {
            ViewParent parent = c1141200fh52.getParent();
            if (!(parent instanceof ViewGroup)) {
                parent = null;
            }
            if (!Intrinsics.areEqual(parent, container)) {
                ViewParent parent2 = c1141200fh52.getParent();
                if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c1141200fh52);
                }
                container.addView(c1141200fh52);
            }
        }
        return this.LIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.content.Context r10, com.ss.android.ugc.aweme.feed.model.Aweme r11, java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r12, java.util.HashMap<java.lang.String, java.lang.String> r13, java.util.HashMap<java.lang.String, java.lang.String> r14) {
        /*
            r9 = this;
            java.lang.String r0 = "currentAweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "requestExtra"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "eventExtra"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            X.1De5 r0 = X.C2264861De5.a
            X.C2264861De5.LIZIZ()
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper.LIZJ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.addAll(r12)
            com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper.LJIIIZ = r13
            X.16bT<java.lang.Boolean> r8 = X.C2264801Ddz.LJIIIZ
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            r8.setValue(r7)
            X.16bT<java.lang.Boolean> r0 = X.C2264801Ddz.LJ
            r0.setValue(r7)
            java.lang.String r0 = "video_current_position"
            java.lang.Object r0 = r14.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            r2 = 0
            if (r0 == 0) goto L89
            java.lang.Long r6 = kotlin.text.StringsKt.toLongOrNull(r0)
        L38:
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r11.lvideoBrief
            if (r0 == 0) goto L87
            com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r0.episodeInfo
            if (r0 == 0) goto L87
            int r0 = r0.rank
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L46:
            r5 = 1
            r4 = 0
            if (r1 == 0) goto L85
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r11.lvideoBrief
            if (r0 == 0) goto L58
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r0.albumInfo
            if (r0 == 0) goto L58
            int r0 = r0.episodeUpdateAt
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L58:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 == 0) goto L85
            r3 = 1
        L5f:
            X.16bT<java.lang.Boolean> r2 = X.C2264801Ddz.LJIIIIZZ
            java.lang.Object r0 = r2.getValue()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L81
            if (r3 != 0) goto L81
            r8.setValue(r1)
            r2.setValue(r7)
            r9.LJ(r11, r6, r5)
        L78:
            X.C2250371Cvo.LIZ(r10, r11, r12, r14)
            X.16bT<java.lang.Boolean> r0 = X.C2264801Ddz.LIZJ
            r0.setValue(r1)
            return
        L81:
            r9.LJ(r11, r6, r4)
            goto L78
        L85:
            r3 = 0
            goto L5f
        L87:
            r1 = r2
            goto L46
        L89:
            r6 = r2
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.projectscreen_impl.inner.CastInnerService.LIZIZ(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, java.util.List, java.util.HashMap, java.util.HashMap):void");
    }
}
