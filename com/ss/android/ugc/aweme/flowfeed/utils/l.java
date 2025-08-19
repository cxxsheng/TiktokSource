package com.ss.android.ugc.aweme.flowfeed.utils;

import X.C0XNL;
import X.C0YR2;
import X.C1694890u68;
import X.C1699130uCy;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CompilationAutoShowPanelInnerExp;
import com.ss.android.ugc.aweme.experiment.CompilationShowPanelOuterExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.mix.MixEventExportExtensionKt;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class l {

    public static final class a implements View.OnClickListener {
        public final /* synthetic */ Aweme a;
        public final /* synthetic */ String b;
        public final /* synthetic */ Function0<Unit> c;
        public final /* synthetic */ Context d;

        public a(Aweme aweme, String str, Function0<Unit> function0, Context context) {
            this.a = aweme;
            this.b = str;
            this.c = function0;
            this.d = context;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ViewEventTracker.onViewClick(view);
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                LIZ(this, view);
            } else {
                OperateMonitor.onClick(view, a.class.getName());
                LIZ(this, view);
            }
        }

        public static void LIZ(a aVar, View view) {
            String str;
            String aid;
            int i;
            List listListOf;
            String str2;
            MixStruct mixInfo;
            Aweme aweme = aVar.a;
            String simpleName = null;
            if (aweme != null) {
                String str3 = aVar.b;
                MixStruct mixInfo2 = aweme.getMixInfo();
                if (mixInfo2 != null) {
                    str = mixInfo2.mixId;
                } else {
                    str = null;
                }
                Aweme aweme2 = aVar.a;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                Aweme aweme3 = aVar.a;
                if (aweme3 != null && (mixInfo = aweme3.getMixInfo()) != null) {
                    i = mixInfo.mixType;
                } else {
                    i = -1;
                }
                MixEventExportExtensionKt.LIZJ(aweme, Integer.valueOf(i), str3, str, aid, null);
                if (C1699130uCy.LJIJI(aVar.a)) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", aVar.b);
                    eventMapBuilderNewBuilder.appendParam("is_fullscreen", 0);
                    eventMapBuilderNewBuilder.appendParam("search_result_id", aVar.a.getAid());
                    eventMapBuilderNewBuilder.appendParam(new HashMap<>(C0YR2.LIZLLL(aVar.a, "search_related_video_bar_click", aVar.b)));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("search_related_video_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.flowfeed.utils.FlowMixExtensionKt", "com.ss.android.ugc.aweme.flowfeed.utils.FlowMixExtensionKt$prepareMixEntrance$1$1", "com_ss_android_ugc_aweme_flowfeed_utils_FlowMixExtensionKt$prepareMixEntrance$1$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
                }
                if (IPadCommonServiceDelegate.INSTANCE.LJFF()) {
                    listListOf = CollectionsKt__CollectionsJVMKt.listOf(aVar.a);
                } else {
                    listListOf = null;
                }
                int i2 = aVar.a.photosCurPos;
                Function0<Unit> function0 = aVar.c;
                if (function0 != null) {
                    function0.invoke();
                }
                Context context = aVar.d;
                MixVideoParam mixVideoParam = new MixVideoParam();
                Aweme aweme4 = aVar.a;
                String str4 = aVar.b;
                String aid2 = aweme4.getAid();
                String str5 = "";
                if (aid2 == null) {
                    aid2 = "";
                }
                mixVideoParam.setAid(aid2);
                MixStruct mixInfo3 = aweme4.getMixInfo();
                if (mixInfo3 != null && (str2 = mixInfo3.mixId) != null) {
                    str5 = str2;
                }
                mixVideoParam.setMixId(str5);
                mixVideoParam.setMixInfo(aweme4.getMixInfo());
                mixVideoParam.setPreviousPage(str4);
                mixVideoParam.enterMethod = "search_mix_bar";
                mixVideoParam.enterEpisode = C1694890u68.LJFF(aweme4);
                mixVideoParam.compilationEnterMethod = "search_mix_bar";
                mixVideoParam.setPhotoPosition(i2);
                mixVideoParam.setStructureEnterMethod("compilation_bar");
                mixVideoParam.setFeedMixBar(true);
                mixVideoParam.setShowDialogMixList(((Boolean) CompilationAutoShowPanelInnerExp.LIZ.getValue()).booleanValue());
                C1699130uCy.LJJIIJ(context, mixVideoParam, aVar.a, listListOf, 16);
            }
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(aVar.toString());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.flo4.ut.FlowMixExtensionKt$prepareMixEntrance$1$1", "com_ss_android_ugc_aweme_flowfeed_utils_FlowMixExtensionKt$prepareMixEntrance$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static final void LIZ(Context context, Aweme aweme, String eventType, Map<String, String> map, Function0<Unit> function0) {
        String str;
        int i;
        String str2;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (aweme == null) {
            return;
        }
        MixStruct mixInfo = aweme.getMixInfo();
        if (mixInfo != null) {
            str = mixInfo.mixId;
        } else {
            str = null;
        }
        String aid = aweme.getAid();
        MixStruct mixInfo2 = aweme.getMixInfo();
        if (mixInfo2 != null) {
            i = mixInfo2.mixType;
        } else {
            i = -1;
        }
        MixEventExportExtensionKt.LIZJ(aweme, Integer.valueOf(i), eventType, str, aid, null);
        if (C1699130uCy.LJIJI(aweme)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
            eventMapBuilderNewBuilder.appendParam("is_fullscreen", 0);
            eventMapBuilderNewBuilder.appendParam("search_result_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam(new HashMap<>(C0YR2.LIZLLL(aweme, "search_related_video_bar_click", eventType)));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("search_related_video_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.flowfeed.utils.FlowMixExtensionKt", "com.ss.android.ugc.aweme.flowfeed.utils.FlowMixExtensionKt", "clickMixEntrance", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function0;)V", ProfileManager.VERSION);
        }
        int i2 = aweme.photosCurPos;
        if (function0 != null) {
            function0.invoke();
        }
        MixVideoParam mixVideoParam = new MixVideoParam();
        String aid2 = aweme.getAid();
        String str3 = "";
        if (aid2 == null) {
            aid2 = "";
        }
        mixVideoParam.setAid(aid2);
        MixStruct mixInfo3 = aweme.getMixInfo();
        if (mixInfo3 != null && (str2 = mixInfo3.mixId) != null) {
            str3 = str2;
        }
        mixVideoParam.setMixId(str3);
        mixVideoParam.setMixInfo(aweme.getMixInfo());
        mixVideoParam.setPreviousPage(eventType);
        mixVideoParam.enterMethod = "search_mix_bar";
        mixVideoParam.enterEpisode = C1694890u68.LJFF(aweme);
        mixVideoParam.compilationEnterMethod = "search_mix_bar";
        mixVideoParam.setPhotoPosition(i2);
        mixVideoParam.setStructureEnterMethod("compilation_bar");
        mixVideoParam.setFeedMixBar(true);
        mixVideoParam.setShowDialogMixList(((Boolean) CompilationAutoShowPanelInnerExp.LIZ.getValue()).booleanValue());
        if (map != null) {
            mixVideoParam.logExtraMap.putAll(map);
        }
        C1699130uCy.LJJIIJ(context, mixVideoParam, aweme, null, 24);
    }

    public static final boolean LIZIZ(Context context, Aweme aweme, View view, TextView textView, String eventType, boolean z, Function0<Unit> function0) {
        MixStruct mixInfo;
        String str;
        ImageView imageView;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        boolean zLJJII = C1699130uCy.LJJII(aweme, z);
        String str2 = "";
        if (zLJJII) {
            if (view != null) {
                view.setVisibility(0);
                if (CompilationShowPanelOuterExp.LIZ() && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rd0)) != null) {
                    imageView.setImageResource(R.drawable.__res_0x7f0813e8);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new a(aweme, eventType, function0, context));
            }
            if (textView != null) {
                if (aweme != null && (mixInfo = aweme.getMixInfo()) != null && (str = mixInfo.mixName) != null) {
                    str2 = str;
                }
                textView.setText(str2);
            }
        } else {
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, null);
                view.setVisibility(8);
            }
            if (textView != null) {
                textView.setText("");
                return zLJJII;
            }
        }
        return zLJJII;
    }
}
