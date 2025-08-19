package com.ss.android.ugc.aweme.setting.ui;

import X.C19362310iI;
import X.C1IVM;
import Y.AConsumerS106S0100000_19;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.experiment.StrangerDisturbForceUpdateSetting;
import com.ss.android.ugc.aweme.im.service.experiment.StrangerDisturbSetting;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.api.BlackApiManager;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatPermission;
import com.ss.android.ugc.aweme.setting.ui.widget.PrivacyManagerChatSettingItem;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS101S1200000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PrivacyManagerChatSettingFragmentV2 extends PrivacyManagerChatSettingFragment {
    public Map<Integer, View> o = new LinkedHashMap();
    public final PrivacyManagerChatSettingFragmentV2$chatPermissionClickListener$1 p = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragmentV2$chatPermissionClickListener$1
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ViewEventTracker.onViewClick(view);
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                LIZ(this, view);
            } else {
                OperateMonitor.onClick(view, PrivacyManagerChatSettingFragmentV2$chatPermissionClickListener$1.class.getName());
                LIZ(this, view);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void LIZ(com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragmentV2$chatPermissionClickListener$1 r6, android.view.View r7) {
            /*
                r6.getClass()
                java.lang.Object r5 = r7.getTag()
                boolean r0 = com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick(r7)
                if (r0 != 0) goto L6d
                boolean r0 = r7 instanceof com.ss.android.ugc.aweme.setting.ui.widget.PrivacyManagerChatSettingItem
                if (r0 == 0) goto L6d
                boolean r0 = r5 instanceof java.lang.String
                if (r0 == 0) goto L6d
                com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragmentV2 r0 = r6.a
                com.ss.android.ugc.aweme.utils.ConcurrentHashSet<java.lang.String> r0 = r0.q
                boolean r0 = r0.contains(r5)
                if (r0 != 0) goto L6d
                r2 = r7
                com.ss.android.ugc.aweme.setting.ui.widget.PrivacyManagerChatSettingItem r2 = (com.ss.android.ugc.aweme.setting.ui.widget.PrivacyManagerChatSettingItem) r2
                boolean r0 = r2.a
                if (r0 == 0) goto L3c
                com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragmentV2 r1 = r6.a
                com.ss.android.ugc.aweme.setting.serverpush.model.ChatPermission r0 = r1.xV()
                boolean r0 = r0.LJ()
                if (r0 != 0) goto L6d
                com.ss.android.ugc.aweme.setting.serverpush.model.ChatPermission r0 = r1.xV()
                boolean r0 = r0.LJFF()
                if (r0 == 0) goto L6d
            L3c:
                int r1 = r2.getId()
                r0 = 2131383108(0x7f0a5344, float:1.838658E38)
                if (r1 != r0) goto L66
                X.1Imx r0 = X.C2397761Imx.LIZIZ
                com.ss.android.ugc.aweme.setting.services.IPushSettingManager r4 = r0.getPushSettingsManager()
                com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragmentV2 r0 = r6.a
                androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
                if (r0 == 0) goto L64
                androidx.fragment.app.FragmentManager r3 = r0.getSupportFragmentManager()
            L57:
                kotlin.jvm.internal.ALambdaS242S0300000_19 r2 = new kotlin.jvm.internal.ALambdaS242S0300000_19
                com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragmentV2 r1 = r6.a
                r0 = 28
                r2.<init>(r1, r7, r5, r0)
                r4.LIZJ(r3, r2)
                goto L6d
            L64:
                r3 = 0
                goto L57
            L66:
                com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragmentV2 r0 = r6.a
                java.lang.String r5 = (java.lang.String) r5
                r0.FV(r2, r5)
            L6d:
                X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lb7
                boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lb7
                if (r0 == 0) goto Lc3
                X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lb7
                boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lb7
                if (r0 == 0) goto Lc3
                java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lb7
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lb7
                r2.<init>()     // Catch: java.lang.Exception -> Lb7
                long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lb7
                r2.append(r0)     // Catch: java.lang.Exception -> Lb7
                java.lang.String r0 = ",2,"
                r2.append(r0)     // Catch: java.lang.Exception -> Lb7
                java.lang.String r0 = r6.toString()     // Catch: java.lang.Exception -> Lb7
                r2.append(r0)     // Catch: java.lang.Exception -> Lb7
                r1 = 44
                r2.append(r1)     // Catch: java.lang.Exception -> Lb7
                java.lang.Class r0 = r7.getClass()     // Catch: java.lang.Exception -> Lb7
                java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lb7
                r2.append(r0)     // Catch: java.lang.Exception -> Lb7
                r2.append(r1)     // Catch: java.lang.Exception -> Lb7
                r2.append(r3)     // Catch: java.lang.Exception -> Lb7
                java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Lb7
                X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lb7
                r0.LIZ(r1)     // Catch: java.lang.Exception -> Lb7
                return
            Lb7:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.set.ui.PrivacyManagerChatSettingFragmentV2$chatPermissionClickListener$1"
                java.lang.String r2 = "com_ss_android_ugc_aweme_setting_ui_PrivacyManagerChatSettingFragmentV2$chatPermissionClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            Lc3:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragmentV2$chatPermissionClickListener$1.LIZ(com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragmentV2$chatPermissionClickListener$1, android.view.View):void");
        }
    };
    public final ConcurrentHashSet<String> q = new ConcurrentHashSet<>();
    public ChatPermission r;
    public ChatPermission s;

    @Override // com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/ui/PrivacyManagerChatSettingFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PrivacyManagerChatSettingFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragment
    public final View.OnClickListener wV() {
        return this.p;
    }

    @Override // com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragment
    public final void _$_clearFindViewByIdCache() {
        this.o.clear();
    }

    @Override // com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragment
    public final void CV() {
        String strGV = GV(xV());
        ChatPermission chatPermission = this.s;
        if (chatPermission == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterChatPermission");
            chatPermission = null;
        }
        if (!Intrinsics.areEqual(strGV, GV(chatPermission))) {
            super.CV();
        }
    }

    @Override // com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragment
    public final EventMapBuilder zV() {
        EventMapBuilder eventMapBuilderZV = super.zV();
        eventMapBuilderZV.appendParam("to_button_status", GV(xV()));
        ChatPermission chatPermission = this.s;
        if (chatPermission == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterChatPermission");
            chatPermission = null;
        }
        eventMapBuilderZV.appendParam("from_button_status", GV(chatPermission));
        return eventMapBuilderZV;
    }

    public final void EV() {
        PrivacyManagerChatSettingItem privacyManagerChatSettingItem = (PrivacyManagerChatSettingItem) _$_findCachedViewById(R.id.mfb);
        if (privacyManagerChatSettingItem != null) {
            privacyManagerChatSettingItem.setSelect(false);
        }
        PrivacyManagerChatSettingItem privacyManagerChatSettingItem2 = (PrivacyManagerChatSettingItem) _$_findCachedViewById(R.id.l___res_0x7f0a52d4);
        if (privacyManagerChatSettingItem2 != null) {
            privacyManagerChatSettingItem2.setSelect(false);
        }
        PrivacyManagerChatSettingItem privacyManagerChatSettingItem3 = (PrivacyManagerChatSettingItem) _$_findCachedViewById(R.id.l_7);
        if (privacyManagerChatSettingItem3 != null) {
            privacyManagerChatSettingItem3.setSelect(false);
        }
        PrivacyManagerChatSettingItem privacyManagerChatSettingItem4 = (PrivacyManagerChatSettingItem) _$_findCachedViewById(R.id.mak);
        if (privacyManagerChatSettingItem4 != null) {
            privacyManagerChatSettingItem4.setSelect(false);
        }
        PrivacyManagerChatSettingItem privacyManagerChatSettingItem5 = (PrivacyManagerChatSettingItem) _$_findCachedViewById(R.id.mae);
        if (privacyManagerChatSettingItem5 != null) {
            privacyManagerChatSettingItem5.setSelect(false);
        }
        if (xV().LJ()) {
            PrivacyManagerChatSettingItem privacyManagerChatSettingItem6 = (PrivacyManagerChatSettingItem) _$_findCachedViewById(R.id.mfb);
            if (privacyManagerChatSettingItem6 != null) {
                privacyManagerChatSettingItem6.setSelect(true);
                return;
            }
            return;
        }
        if (xV().LJFF()) {
            PrivacyManagerChatSettingItem privacyManagerChatSettingItem7 = (PrivacyManagerChatSettingItem) _$_findCachedViewById(R.id.l_7);
            if (privacyManagerChatSettingItem7 == null) {
                return;
            }
            privacyManagerChatSettingItem7.setSelect(true);
            return;
        }
        if (xV().LIZ()) {
            PrivacyManagerChatSettingItem privacyManagerChatSettingItem8 = (PrivacyManagerChatSettingItem) _$_findCachedViewById(R.id.l_7);
            if (privacyManagerChatSettingItem8 == null) {
                return;
            }
            privacyManagerChatSettingItem8.setSelect(true);
            return;
        }
        if (xV().LIZIZ()) {
            PrivacyManagerChatSettingItem privacyManagerChatSettingItem9 = (PrivacyManagerChatSettingItem) _$_findCachedViewById(R.id.l___res_0x7f0a52d4);
            if (privacyManagerChatSettingItem9 == null) {
                return;
            }
            privacyManagerChatSettingItem9.setSelect(true);
            return;
        }
        if (xV().LIZJ()) {
            PrivacyManagerChatSettingItem privacyManagerChatSettingItem10 = (PrivacyManagerChatSettingItem) _$_findCachedViewById(R.id.mae);
            if (privacyManagerChatSettingItem10 == null) {
                return;
            }
            privacyManagerChatSettingItem10.setSelect(true);
            return;
        }
        PrivacyManagerChatSettingItem privacyManagerChatSettingItem11 = (PrivacyManagerChatSettingItem) _$_findCachedViewById(R.id.mak);
        if (privacyManagerChatSettingItem11 == null) {
            return;
        }
        privacyManagerChatSettingItem11.setSelect(true);
    }

    @Override // com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragment
    public final void BV() {
        View view_$_findCachedViewById;
        View view_$_findCachedViewById2;
        String strLJIIJJI;
        String strLJIIJ;
        String strLJIIIZ;
        String strLJIIIIZZ;
        ViewStub viewStub = (ViewStub) _$_findCachedViewById(R.id._4_t_res_0x7f0acaa2);
        if (viewStub != null) {
            viewStub.setLayoutResource(R.layout.__res_0x7f0d331e);
        }
        ViewStub viewStub2 = (ViewStub) _$_findCachedViewById(R.id._4_t_res_0x7f0acaa2);
        if (viewStub2 != null) {
            viewStub2.inflate();
        }
        PrivacyManagerChatSettingItem privacyManagerChatSettingItem = (PrivacyManagerChatSettingItem) _$_findCachedViewById(R.id.mfb);
        ChatPermission chatPermission = null;
        if (privacyManagerChatSettingItem != null) {
            C1IVM c1ivmLIZ = StrangerDisturbSetting.LIZ();
            if (c1ivmLIZ != null) {
                strLJIIIIZZ = c1ivmLIZ.LJIIIIZZ();
            } else {
                strLJIIIIZZ = null;
            }
            privacyManagerChatSettingItem.setText(strLJIIIIZZ);
        }
        PrivacyManagerChatSettingItem privacyManagerChatSettingItem2 = (PrivacyManagerChatSettingItem) _$_findCachedViewById(R.id.l_7);
        if (privacyManagerChatSettingItem2 != null) {
            C1IVM c1ivmLIZ2 = StrangerDisturbSetting.LIZ();
            if (c1ivmLIZ2 != null) {
                strLJIIIZ = c1ivmLIZ2.LJIIIZ();
            } else {
                strLJIIIZ = null;
            }
            privacyManagerChatSettingItem2.setText(strLJIIIZ);
        }
        PrivacyManagerChatSettingItem privacyManagerChatSettingItem3 = (PrivacyManagerChatSettingItem) _$_findCachedViewById(R.id.l___res_0x7f0a52d4);
        if (privacyManagerChatSettingItem3 != null) {
            C1IVM c1ivmLIZ3 = StrangerDisturbSetting.LIZ();
            if (c1ivmLIZ3 != null) {
                strLJIIJ = c1ivmLIZ3.LJIIJ();
            } else {
                strLJIIJ = null;
            }
            privacyManagerChatSettingItem3.setText(strLJIIJ);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.mak);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setVisibility(8);
        }
        if (C19362310iI.LIZIZ.LJIIIIZZ()) {
            PrivacyManagerChatSettingItem privacyManagerChatSettingItem4 = (PrivacyManagerChatSettingItem) _$_findCachedViewById(R.id.mae);
            if (privacyManagerChatSettingItem4 != null) {
                C1IVM c1ivmLIZ4 = StrangerDisturbSetting.LIZ();
                if (c1ivmLIZ4 != null) {
                    strLJIIJJI = c1ivmLIZ4.LJIIJJI();
                } else {
                    strLJIIJJI = null;
                }
                privacyManagerChatSettingItem4.setText(strLJIIJJI);
                privacyManagerChatSettingItem4.setVisibility(0);
            }
        } else {
            View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.mae);
            if (view_$_findCachedViewById4 != null) {
                view_$_findCachedViewById4.setVisibility(8);
            }
        }
        boolean zLJIJJLI = IMProxy.get().getSpService().LJIJJLI();
        View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.mfb);
        if (view_$_findCachedViewById5 != null) {
            view_$_findCachedViewById5.setTag("stranger");
            if (zLJIJJLI) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById5, this.l);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById5, this.p);
            }
        }
        View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.l___res_0x7f0a52d4);
        if (view_$_findCachedViewById6 != null) {
            view_$_findCachedViewById6.setTag("friend");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById6, this.p);
        }
        View view_$_findCachedViewById7 = _$_findCachedViewById(R.id.l_7);
        if (view_$_findCachedViewById7 != null) {
            view_$_findCachedViewById7.setTag("follow");
            if (zLJIJJLI) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById7, this.l);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById7, this.p);
            }
        }
        View view_$_findCachedViewById8 = _$_findCachedViewById(R.id.mak);
        if (view_$_findCachedViewById8 != null) {
            view_$_findCachedViewById8.setTag("nobody");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById8, this.p);
        }
        View view_$_findCachedViewById9 = _$_findCachedViewById(R.id.mae);
        if (view_$_findCachedViewById9 != null) {
            view_$_findCachedViewById9.setTag("mate");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById9, this.p);
        }
        EV();
        this.r = new ChatPermission(xV().LIZIZ(), xV().LIZ(), xV().LJFF(), xV().LJ(), xV().LIZJ());
        this.s = new ChatPermission(xV().LIZIZ(), xV().LIZ(), xV().LJFF(), xV().LJ(), xV().LIZJ());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.e);
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_settings");
        ChatPermission chatPermission2 = this.s;
        if (chatPermission2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterChatPermission");
        } else {
            chatPermission = chatPermission2;
        }
        eventMapBuilderNewBuilder.appendParam("button_status", GV(chatPermission));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("message_privacy_enter", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragmentV2", "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragmentV2", "logEnterPrivacy", "()V", "0");
        if (((Boolean) StrangerDisturbForceUpdateSetting.LIZ.getValue()).booleanValue() && !xV().LJ() && !xV().LJFF() && !xV().LIZ() && !xV().LIZIZ() && !xV().LIZJ() && (view_$_findCachedViewById2 = _$_findCachedViewById(R.id.l___res_0x7f0a52d4)) != null) {
            view_$_findCachedViewById2.performClick();
        }
        if (!xV().LJ() && xV().LJFF() && (view_$_findCachedViewById = _$_findCachedViewById(R.id.l_7)) != null) {
            view_$_findCachedViewById.performClick();
        }
    }

    public static String GV(ChatPermission chatPermission) {
        if (chatPermission.LJ()) {
            return "total";
        }
        if (chatPermission.LJFF()) {
            return "familiar";
        }
        if (chatPermission.LIZ()) {
            return "following";
        }
        if (chatPermission.LIZIZ()) {
            return "friends";
        }
        return "nobody";
    }

    @Override // com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragment
    public final View _$_findCachedViewById(int i) {
        if (this.o == null) {
            this.o = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.o.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.o.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragment
    public final void uV(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        switch (key.hashCode()) {
            case -1268958287:
                if (key.equals("follow")) {
                    IV(false, false, true, true, true);
                    return;
                }
                break;
            case -1266283874:
                if (key.equals("friend")) {
                    IV(false, false, true, false, true);
                    return;
                }
                break;
            case 3344133:
                if (key.equals("mate")) {
                    IV(false, false, false, false, true);
                    return;
                }
                break;
            case 1787621494:
                if (key.equals("stranger")) {
                    IV(true, true, true, true, true);
                    return;
                }
                break;
        }
        IV(false, false, false, false, false);
    }

    public final void FV(PrivacyManagerChatSettingItem privacyManagerChatSettingItem, String str) {
        this.q.add(str);
        uV(str);
        EV();
        BlackApiManager.LIZJ(xV()).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS101S1200000_19(this, privacyManagerChatSettingItem, str, 10), 211), new AConsumerS106S0100000_19((Function1) new ALambdaS101S1200000_19(this, privacyManagerChatSettingItem, str, 11), 211));
    }

    public final void HV(String str, Throwable th) {
        AV(th);
        ChatPermission chatPermissionXV = xV();
        ChatPermission chatPermission = this.r;
        ChatPermission chatPermission2 = null;
        if (chatPermission == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastChatPermission");
            chatPermission = null;
        }
        chatPermissionXV.LJIIJ(chatPermission.LJ());
        ChatPermission chatPermissionXV2 = xV();
        ChatPermission chatPermission3 = this.r;
        if (chatPermission3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastChatPermission");
            chatPermission3 = null;
        }
        chatPermissionXV2.LJIIJJI(chatPermission3.LJFF());
        ChatPermission chatPermissionXV3 = xV();
        ChatPermission chatPermission4 = this.r;
        if (chatPermission4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastChatPermission");
            chatPermission4 = null;
        }
        chatPermissionXV3.LJIIIIZZ(chatPermission4.LIZIZ());
        ChatPermission chatPermissionXV4 = xV();
        ChatPermission chatPermission5 = this.r;
        if (chatPermission5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastChatPermission");
            chatPermission5 = null;
        }
        chatPermissionXV4.LJII(chatPermission5.LIZ());
        ChatPermission chatPermissionXV5 = xV();
        ChatPermission chatPermission6 = this.r;
        if (chatPermission6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastChatPermission");
        } else {
            chatPermission2 = chatPermission6;
        }
        chatPermissionXV5.LJIIIZ(chatPermission2.LIZJ());
        EV();
        this.q.remove(str);
    }

    public final void IV(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        xV().LJIIJ(z);
        xV().LJIIJJI(z2);
        xV().LJIIIIZZ(z3);
        xV().LJII(z4);
        xV().LJIIIZ(z5);
    }
}
