package com.ss.android.ugc.aweme.im.business.chat.feature.punish;

import X.AbstractActivityC1297010jkO;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1482705kU;
import X.C1707880uR5;
import X.C1748690vUu;
import X.ViewOnClickListenerC1220304jG;
import Y.ACListenerS16S0200000_2;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelDoubleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMMsgPunishFoldDialogConfig;
import com.ss.android.ugc.aweme.im.abtest.IMMsgPunishFoldSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.punish.PunishFoldDialogActivity;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PunishFoldDialogActivity extends AbstractActivityC1297010jkO {
    public static WeakReference<Fragment> a;
    public static Message b;

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.fea.pun.pun1", "com_ss_android_ugc_aweme_im_business_chat_feature_punish_PunishFoldDialogActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.bu.cha.fea.pun.pun1", "com_ss_android_ugc_aweme_im_business_chat_feature_punish_PunishFoldDialogActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String uuid;
        String strLIZ;
        String str;
        String name = PunishFoldDialogActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d163e);
        String stringExtra = getIntent().getStringExtra("msg_uuid");
        if (stringExtra != null && stringExtra.length() != 0) {
            Message message = b;
            if (message != null) {
                uuid = message.getUuid();
            } else {
                uuid = null;
            }
            if (!Intrinsics.areEqual(uuid, stringExtra)) {
                finish();
                return;
            }
            DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(this, 0);
            duxInfoPanelView.setMinimumHeight(0);
            duxInfoPanelView.setMinHeight(0);
            Intrinsics.checkNotNullParameter(message, "<this>");
            if (!IMMsgPunishFoldSetting.LIZ()) {
                strLIZ = null;
            } else {
                strLIZ = message.getExt().get("a:s_msg_punish_pop_up_display_text");
            }
            IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("punish popup display text is ");
            if (strLIZ == null) {
                str = "empty";
            } else {
                str = strLIZ;
            }
            sb.append(str);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            String str2 = "";
            if ((strLIZ == null || !C1748690vUu.LIZ(strLIZ)) && (strLIZ = ((C1482705kU) IMMsgPunishFoldDialogConfig.LIZIZ.getValue()).LIZ()) == null) {
                strLIZ = "";
            }
            Lazy lazy = IMMsgPunishFoldDialogConfig.LIZIZ;
            String strLIZLLL = ((C1482705kU) lazy.getValue()).LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            duxInfoPanelView.setTitle(strLIZLLL);
            duxInfoPanelView.setDesc(strLIZ);
            DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView = new DuxInfoPanelDoubleBtnActionView(this, DuxInfoPanelDoubleBtnActionView.Style.PRIMARY_SECONDARY, false, 12);
            String strLIZJ = ((C1482705kU) lazy.getValue()).LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            duxInfoPanelDoubleBtnActionView.configLeftBtn(strLIZJ, new ACListenerS16S0200000_2(this, message, 625));
            String strLIZIZ = ((C1482705kU) lazy.getValue()).LIZIZ();
            if (strLIZIZ != null) {
                str2 = strLIZIZ;
            }
            duxInfoPanelDoubleBtnActionView.configRightBtn(str2, new ACListenerS16S0200000_2(this, message, 626));
            duxInfoPanelView.setBottomActionView(duxInfoPanelDoubleBtnActionView, true);
            DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
            builder.content(duxInfoPanelView);
            BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(this, null, null, false, false, 30, null);
            C1707880uR5.LIZLLL(basicPanelDefaultHeader.LJII);
            builder.header(basicPanelDefaultHeader);
            builder.allowHeaderFloating(true);
            builder.LJIILL = true;
            ViewOnClickListenerC1220304jG listener = new View.OnClickListener() { // from class: X.04jG
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1220304jG.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1220304jG viewOnClickListenerC1220304jG, View view) {
                    String simpleName;
                    viewOnClickListenerC1220304jG.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ2 = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(viewOnClickListenerC1220304jG.toString());
                            sb2.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ2);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.pun.PunishFoldDialogActivity$showDialogInternal$panel$2", "com_ss_android_ugc_aweme_im_business_chat_feature_punish_PunishFoldDialogActivity$showDialogInternal$panel$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            };
            Intrinsics.checkNotNullParameter(listener, "listener");
            builder.LJJIIZ = listener;
            builder.onCancelListener(new DialogInterface.OnCancelListener() { // from class: X.055N
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    Fragment fragment;
                    FragmentActivity activity;
                    this.a.finish();
                    WeakReference<Fragment> weakReference = PunishFoldDialogActivity.a;
                    if (weakReference != null && (fragment = weakReference.get()) != null && (activity = fragment.getActivity()) != null && !activity.isFinishing()) {
                        activity.finish();
                    }
                }
            });
            builder.build().show(getSupportFragmentManager(), "punish_fold_dialog");
            return;
        }
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PunishFoldDialogActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
