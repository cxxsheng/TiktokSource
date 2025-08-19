package com.ss.android.ugc.aweme.setting.ui.action;

import X.C0W02;
import X.C0W06;
import X.C0W1G;
import X.C0W3B;
import X.C0XNL;
import X.C1072340du1;
import X.C1464905hc;
import X.C19270310Kk;
import X.C2397761Imx;
import X.C3301019s;
import X.C511710JvK;
import X.C805902yc;
import X.C820750W1m;
import X.C820760W1n;
import X.C820770W1o;
import X.C820780W1p;
import X.C855730Xaq;
import Y.AConsumerS106S0100000_19;
import android.app.Dialog;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.ISettingControlItemDialog;
import com.ss.android.ugc.aweme.setting.ItemData;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS29S0010000_19;
import kotlin.jvm.internal.ALambdaS89S0110000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes13.dex */
public final class PrivacyNotFriendShowStoryItemAction extends C0W06 {
    public static final /* synthetic */ int d = 0;
    public final CommonItemView c;

    @Override // X.C0W08
    public final boolean isVisible() {
        return C0W3B.LIZ();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, PrivacyNotFriendShowStoryItemAction.class.getName());
            LIZ(this, view);
        }
    }

    public final void LIZJ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trigger request to ");
        sb.append(z);
        ALog.i("PrivacyNotFriendShowStoryItemAction", StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(C19270310Kk.LIZIZ.LIZJ().LIZIZ(z ? 1 : 0, "not_mate_can_see").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS29S0010000_19(z, 20), 212), new AConsumerS106S0100000_19((Function1) new ALambdaS89S0110000_19(this, z, 8), 212)), "subscribe(...)");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x007e -> B:12:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.Boolean r7) {
        /*
            r6 = this;
            boolean r0 = X.C805902yc.LIZ()
            r4 = 1
            r1 = -1
            if (r0 == 0) goto L81
            com.bytedance.ies.dmt.ui.common.views.CommonItemView r0 = r6.c
            if (r0 == 0) goto Lf
            r0.setRightUIMode(r1)
        Lf:
            com.bytedance.ies.dmt.ui.common.views.CommonItemView r5 = r6.c
            if (r5 == 0) goto L2d
            androidx.fragment.app.FragmentActivity r1 = r6.a
            java.lang.String r0 = "fragmentActivity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r0 = X.C3301019s.LIZ()
            if (r0 != 0) goto L2e
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            java.lang.String r0 = X.C820240Vzn.LIZJ(r1, r0)
        L2a:
            r5.setRightText(r0)
        L2d:
            return
        L2e:
            if (r7 == 0) goto L7e
            X.0W1n r0 = X.C820780W1p.LIZ
            com.bytedance.ies.abmock.SettingsManager r3 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.Class<X.0W1n> r2 = X.C820760W1n.class
            X.0W1n r1 = X.C820780W1p.LIZ
            java.lang.String r0 = "not_mate_can_see_story_option_config"
            java.lang.Object r0 = r3.getValueSafely(r0, r2, r1)
            X.0W1n r0 = (X.C820760W1n) r0
            if (r0 == 0) goto L45
            r1 = r0
        L45:
            java.util.List r1 = r1.LIZ()
            boolean r0 = r7.booleanValue()     // Catch: java.lang.Throwable -> L72
            if (r0 == 0) goto L61
            if (r1 == 0) goto L7e
            r0 = 0
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)     // Catch: java.lang.Throwable -> L72
            X.0W1o r0 = (X.C820770W1o) r0     // Catch: java.lang.Throwable -> L72
            if (r0 == 0) goto L7e
            java.lang.String r0 = r0.LIZIZ()     // Catch: java.lang.Throwable -> L72
            if (r0 != 0) goto L2a
            goto L7e
        L61:
            if (r1 == 0) goto L7e
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r1, r4)     // Catch: java.lang.Throwable -> L72
            X.0W1o r0 = (X.C820770W1o) r0     // Catch: java.lang.Throwable -> L72
            if (r0 == 0) goto L7e
            java.lang.String r0 = r0.LIZIZ()     // Catch: java.lang.Throwable -> L72
            if (r0 != 0) goto L2a
            goto L7e
        L72:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.set.pri.not_friend_show.PrivacyNotFriendsShowExpKt"
            java.lang.String r0 = "getPrivacyNotFriendsActionRightText"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L7e:
            java.lang.String r0 = ""
            goto L2a
        L81:
            if (r7 != 0) goto L8b
            com.bytedance.ies.dmt.ui.common.views.CommonItemView r0 = r6.c
            if (r0 == 0) goto L8a
            r0.setRightUIMode(r1)
        L8a:
            return
        L8b:
            com.bytedance.ies.dmt.ui.common.views.CommonItemView r0 = r6.c
            if (r0 == 0) goto L92
            r0.setRightUIMode(r4)
        L92:
            com.bytedance.ies.dmt.ui.common.views.CommonItemView r1 = r6.c
            if (r1 == 0) goto L2d
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            r1.setChecked(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.ui.action.PrivacyNotFriendShowStoryItemAction.LIZIZ(java.lang.Boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyNotFriendShowStoryItemAction(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        if (commonItemView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonItemView, R.id.pvo)) != null) {
            C1072340du1.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 25, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        int iLIZ = C855730Xaq.LIZJ.LIZ(-1, "not_mate_can_see");
        if (iLIZ != -1) {
            PrivacySettingViewModel privacySettingViewModel = this.b;
            boolean z = iLIZ == 1;
            Lazy<MutableLiveData<Integer>> lazy = PrivacySettingViewModel.i;
            privacySettingViewModel.getClass();
            PrivacySettingViewModel.ll1(z, false);
        } else {
            this.b.getClass();
            PrivacySettingViewModel.D.getValue().setValue(null);
            PrivacySettingViewModel.C.getValue().setValue(null);
            LIZIZ(null);
        }
        this.b.getClass();
        PrivacySettingViewModel.C.getValue().observe(fragmentActivity, new C511710JvK(new ALambdaS903S0100000_19(this, 631)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(PrivacyNotFriendShowStoryItemAction privacyNotFriendShowStoryItemAction, View view) {
        Context context;
        boolean zLJIIIZ;
        String str;
        Dialog dialog;
        Context context2;
        privacyNotFriendShowStoryItemAction.getClass();
        ClickUtils.LIZ.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            if (C805902yc.LIZ()) {
                if (!privacyNotFriendShowStoryItemAction.a.isFinishing()) {
                    privacyNotFriendShowStoryItemAction.b.getClass();
                    Lazy<MutableLiveData<Boolean>> lazy = PrivacySettingViewModel.C;
                    if (lazy.getValue().getValue() == null) {
                        CommonItemView commonItemView = privacyNotFriendShowStoryItemAction.c;
                        if (commonItemView != null && (context2 = commonItemView.getContext()) != null) {
                            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context2, "网络失败，请稍后再试", null, null, 0, false, null, false, 252, null);
                        }
                    } else if (C3301019s.LIZ()) {
                        final FragmentActivity fragmentActivity = privacyNotFriendShowStoryItemAction.a;
                        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
                        PrivacySettingViewModel privacySettingViewModelLIZ = C0W02.LIZ(fragmentActivity);
                        C820750W1m.LIZ = false;
                        privacySettingViewModelLIZ.getClass();
                        boolean zAreEqual = Intrinsics.areEqual(lazy.getValue().getValue(), Boolean.TRUE);
                        C820760W1n c820760W1n = C820780W1p.LIZ;
                        SettingsManager settingsManager = SettingsManager.getInstance();
                        C820760W1n c820760W1n2 = C820780W1p.LIZ;
                        C820760W1n c820760W1n3 = (C820760W1n) settingsManager.getValueSafely("not_mate_can_see_story_option_config", C820760W1n.class, c820760W1n2);
                        if (c820760W1n3 != null) {
                            c820760W1n2 = c820760W1n3;
                        }
                        List<C820770W1o> listLIZ = c820760W1n2.LIZ();
                        if (listLIZ == null || listLIZ.size() < 2) {
                            c820760W1n2 = new C820760W1n();
                        }
                        ArrayList arrayList = new ArrayList();
                        final ISettingControlItemDialog iSettingControlItemDialogCreateSettingControlItemDialog = C2397761Imx.LIZIZ.createSettingControlItemDialog(fragmentActivity, zAreEqual ? 1 : 0, arrayList, null, null, null);
                        String strLIZIZ = c820760W1n2.LIZIZ();
                        if (strLIZIZ == null) {
                            strLIZIZ = "";
                        }
                        iSettingControlItemDialogCreateSettingControlItemDialog.setHeader(strLIZIZ);
                        List<C820770W1o> listLIZ2 = c820760W1n2.LIZ();
                        if (listLIZ2 != null) {
                            for (final C820770W1o c820770W1o : listLIZ2) {
                                ItemData.Builder builder = new ItemData.Builder();
                                String strLIZIZ2 = c820770W1o.LIZIZ();
                                if (strLIZIZ2 == null) {
                                    strLIZIZ2 = "";
                                }
                                builder.withTitle(strLIZIZ2);
                                String strLIZ = c820770W1o.LIZ();
                                if (strLIZ == null) {
                                    strLIZ = "";
                                }
                                builder.withDec(strLIZ);
                                builder.withItemOnClickListener(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.setting.privacy.not_friend_show.PrivacyNotFriendsSwitchDialogShower$fillItem$1$1
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        ViewEventTracker.onViewClick(view2);
                                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                            LIZ(this, view2);
                                        } else {
                                            OperateMonitor.onClick(view2, PrivacyNotFriendsSwitchDialogShower$fillItem$1$1.class.getName());
                                            LIZ(this, view2);
                                        }
                                    }

                                    public static void LIZ(PrivacyNotFriendsSwitchDialogShower$fillItem$1$1 privacyNotFriendsSwitchDialogShower$fillItem$1$1, View curItemView) {
                                        boolean z;
                                        privacyNotFriendsSwitchDialogShower$fillItem$1$1.getClass();
                                        Intrinsics.checkNotNullParameter(curItemView, "curItemView");
                                        FragmentActivity fragmentActivity2 = fragmentActivity;
                                        C820770W1o c820770W1o2 = c820770W1o;
                                        ISettingControlItemDialog iSettingControlItemDialog = iSettingControlItemDialogCreateSettingControlItemDialog;
                                        try {
                                            if (c820770W1o2.LIZJ() == 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            C820750W1m.LIZ(fragmentActivity2, z);
                                            iSettingControlItemDialog.setChecked(curItemView);
                                            Result.m1866constructorimpl(BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(fragmentActivity2), null, null, new PrivacyNotFriendsSwitchDialogShower$fillItem$1$1$1$1(iSettingControlItemDialog, null), 3, null));
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.pri.not_friend_show.PrivacyNotFriendsSwitchDialogShower$fillItem$1$1", "com_ss_android_ugc_aweme_setting_privacy_not_friend_show_PrivacyNotFriendsSwitchDialogShower$fillItem$1$1__onClick$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                                        }
                                        try {
                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + privacyNotFriendsSwitchDialogShower$fillItem$1$1.toString() + ',' + curItemView.getClass().getSimpleName() + ',' + v2.LIZ());
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.pri.not_friend_show.PrivacyNotFriendsSwitchDialogShower$fillItem$1$1", "com_ss_android_ugc_aweme_setting_privacy_not_friend_show_PrivacyNotFriendsSwitchDialogShower$fillItem$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                });
                                builder.withItemValue(c820770W1o.LIZJ());
                                arrayList.add(builder.build());
                            }
                        }
                        if ((iSettingControlItemDialogCreateSettingControlItemDialog instanceof Dialog) && (dialog = (Dialog) iSettingControlItemDialogCreateSettingControlItemDialog) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
                        }
                    } else {
                        String stringValue = SettingsManager.getInstance().getStringValue("un_mate_can_see_story_text", "非朋友可以看最近 3 条{social_brand}封面");
                        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                        BrandService brandService = BrandService.INSTANCE;
                        String switchContentText = brandService.getString(stringValue);
                        String stringValue2 = SettingsManager.getInstance().getStringValue("not_mate_can_see_story_dialog_desc_text", "关闭后，最新的三个{social_brand}封面也只有朋友才能看到。");
                        Intrinsics.checkNotNullExpressionValue(stringValue2, "getStringValue(...)");
                        String string = brandService.getString(stringValue2);
                        C1464905hc c1464905hc = new C1464905hc(switchContentText);
                        c1464905hc.LIZIZ = string;
                        c1464905hc.LIZLLL = 0;
                        Intrinsics.checkNotNullParameter(switchContentText, "switchContentText");
                        c1464905hc.LJIIJJI = switchContentText;
                        c1464905hc.LIZJ(R.drawable.__res_0x7f084e5f);
                        c1464905hc.LIZIZ(R.drawable.__res_0x7f084e59);
                        privacyNotFriendShowStoryItemAction.b.getClass();
                        Boolean value = lazy.getValue().getValue();
                        Boolean bool = Boolean.TRUE;
                        c1464905hc.LJIIJ = true ^ Intrinsics.areEqual(value, bool);
                        privacyNotFriendShowStoryItemAction.b.getClass();
                        c1464905hc.LJIIIZ = Intrinsics.areEqual(lazy.getValue().getValue(), bool);
                        c1464905hc.LJII = AFLambdaS377S0000000_19.get$arr$(474);
                        c1464905hc.LJI = new ALambdaS903S0100000_19(privacyNotFriendShowStoryItemAction, 632);
                        C0W1G c0w1gLIZ = c1464905hc.LIZ();
                        FragmentManager supportFragmentManager = privacyNotFriendShowStoryItemAction.a.getSupportFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                        c0w1gLIZ.showDialog(supportFragmentManager, "PrivacyNotFriendShowStoryItemAction");
                    }
                }
            } else {
                CommonItemView commonItemView2 = privacyNotFriendShowStoryItemAction.c;
                if (commonItemView2 != null && (context = commonItemView2.getContext()) != null) {
                    CommonItemView commonItemView3 = privacyNotFriendShowStoryItemAction.c;
                    if (commonItemView3 != null && commonItemView3.getRightUIMode() == -1) {
                        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, "网络失败，请稍后再试", null, null, 0, false, null, false, 252, null);
                    } else {
                        CommonItemView commonItemView4 = privacyNotFriendShowStoryItemAction.c;
                        if (commonItemView4 != null) {
                            zLJIIIZ = commonItemView4.LJIIIZ();
                        } else {
                            zLJIIIZ = false;
                        }
                        boolean z = !zLJIIIZ;
                        privacyNotFriendShowStoryItemAction.b.getClass();
                        PrivacySettingViewModel.ll1(z, true);
                        privacyNotFriendShowStoryItemAction.LIZJ(z);
                        Pair[] pairArr = new Pair[3];
                        pairArr[0] = TuplesKt.to("enter_from", privacyNotFriendShowStoryItemAction.b.d);
                        pairArr[1] = TuplesKt.to("previous_page", privacyNotFriendShowStoryItemAction.b.e);
                        if (!zLJIIIZ) {
                            str = "open";
                        } else {
                            str = "off";
                        }
                        pairArr[2] = TuplesKt.to("to_status", str);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("view_latest_story", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.setting.ui.action.PrivacyNotFriendShowStoryItemAction", "com.ss.android.ugc.aweme.setting.ui.action.PrivacyNotFriendShowStoryItemAction", "clickSwitch", "()V", "0");
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(privacyNotFriendShowStoryItemAction.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyNotFriendShowStoryItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyNotFriendShowStoryItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
