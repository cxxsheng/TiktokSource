package com.ss.android.ugc.aweme.setting.ui;

import X.C0W02;
import X.C0W06;
import X.C0W0S;
import X.C0XNL;
import X.C19270310Kk;
import X.C2397761Imx;
import X.C819960VzL;
import X.C820240Vzn;
import X.C820250Vzo;
import X.InterfaceC817150Vuo;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS106S0100000_19;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.INotificationManager;
import com.ss.android.ugc.aweme.im.service.security.IIMSecurityService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.api.BlackApiManager;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatBlockSetting;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatPermission;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS101S1200000_19;
import kotlin.jvm.internal.ALambdaS242S0300000_19;
import kotlin.jvm.internal.ALambdaS29S0010000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class PrivacyManagerChatSettingFragment extends AmeBaseFragment {
    public static final /* synthetic */ int n = 0;
    public PrivacySettingViewModel h;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12297m;
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(894));
    public String e = "";
    public final HashSet<String> f = new HashSet<>();
    public final List<C0W06> g = new ArrayList();
    public final CompositeDisposable j = new CompositeDisposable();
    public final PrivacyManagerChatSettingFragment$chatPermissionClickListener$1 k = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragment$chatPermissionClickListener$1
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ViewEventTracker.onViewClick(view);
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                LIZ(this, view);
            } else {
                OperateMonitor.onClick(view, PrivacyManagerChatSettingFragment$chatPermissionClickListener$1.class.getName());
                LIZ(this, view);
            }
        }

        public static void LIZ(PrivacyManagerChatSettingFragment$chatPermissionClickListener$1 privacyManagerChatSettingFragment$chatPermissionClickListener$1, View view) {
            privacyManagerChatSettingFragment$chatPermissionClickListener$1.getClass();
            Object tag = view.getTag();
            if ((view instanceof CommonItemView) && (tag instanceof String) && !privacyManagerChatSettingFragment$chatPermissionClickListener$1.a.f.contains(tag)) {
                CommonItemView commonItemView = (CommonItemView) view;
                if (commonItemView.getId() == R.id.l_9 && commonItemView.LJIIIZ()) {
                    C2397761Imx.LIZIZ.getPushSettingsManager().LIZJ(privacyManagerChatSettingFragment$chatPermissionClickListener$1.a.getFragmentManager(), new ALambdaS242S0300000_19(privacyManagerChatSettingFragment$chatPermissionClickListener$1.a, view, tag, 27));
                } else {
                    privacyManagerChatSettingFragment$chatPermissionClickListener$1.a.vV(commonItemView, (String) tag);
                }
            }
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + privacyManagerChatSettingFragment$chatPermissionClickListener$1.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.PrivacyManagerChatSettingFragment$chatPermissionClickListener$1", "com_ss_android_ugc_aweme_setting_ui_PrivacyManagerChatSettingFragment$chatPermissionClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    };
    public final ACListenerS40S0100000_2 l = new ACListenerS40S0100000_2(this, 3797);

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/ui/PrivacyManagerChatSettingFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PrivacyManagerChatSettingFragment";
    }

    public View.OnClickListener wV() {
        return this.k;
    }

    public void _$_clearFindViewByIdCache() {
        this.c.clear();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.j.dispose();
        CV();
    }

    public final ChatPermission xV() {
        return (ChatPermission) this.d.getValue();
    }

    public void CV() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("message_privacy_button_click", zV().builder(), "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragment", "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragment", "mobChatControlChangeStatus", "()V", "0");
    }

    public EventMapBuilder zV() {
        String str;
        String str2;
        String str3;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.e);
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_setting");
        String str4 = "on";
        if (xV().LIZIZ()) {
            str = "on";
        } else {
            str = "off";
        }
        eventMapBuilderNewBuilder.appendParam("friends_button_status", str);
        if (xV().LIZ()) {
            str2 = "on";
        } else {
            str2 = "off";
        }
        eventMapBuilderNewBuilder.appendParam("following_button_status", str2);
        if (xV().LJFF()) {
            str3 = "on";
        } else {
            str3 = "off";
        }
        eventMapBuilderNewBuilder.appendParam("familiar_button_status", str3);
        if (!xV().LJ()) {
            str4 = "off";
        }
        eventMapBuilderNewBuilder.appendParam("strangers_button_status", str4);
        return eventMapBuilderNewBuilder;
    }

    public void BV() {
        View view_$_findCachedViewById;
        TextView tvwLeft;
        View view_$_findCachedViewById2;
        TextView tvwLeft2;
        ViewStub viewStub = (ViewStub) _$_findCachedViewById(R.id._4_t_res_0x7f0acaa2);
        if (viewStub != null) {
            viewStub.inflate();
        }
        String strLLFF = IMProxy.get().getExperimentService().LLFF();
        if (strLLFF != null && (view_$_findCachedViewById2 = _$_findCachedViewById(R.id.l_9)) != null && (tvwLeft2 = ((CommonItemView) view_$_findCachedViewById2).getTvwLeft()) != null) {
            tvwLeft2.setText(strLLFF);
        }
        String strLJJIII = IMProxy.get().getExperimentService().LJJIII();
        if (strLJJIII != null && (view_$_findCachedViewById = _$_findCachedViewById(R.id.meq)) != null && (tvwLeft = ((CommonItemView) view_$_findCachedViewById).getTvwLeft()) != null) {
            tvwLeft.setText(strLJJIII);
        }
        boolean zLJIJJLI = IMProxy.get().getSpService().LJIJJLI();
        CommonItemView commonItemView = (CommonItemView) _$_findCachedViewById(R.id.l_9);
        commonItemView.setTag("friend");
        commonItemView.setChecked(xV().LIZIZ());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, wV());
        CommonItemView commonItemView2 = (CommonItemView) _$_findCachedViewById(R.id.l_6);
        commonItemView2.setTag("follow");
        if (zLJIJJLI) {
            commonItemView2.setAlpha(0.5f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView2, this.l);
        } else {
            commonItemView2.setChecked(xV().LIZ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView2, wV());
        }
        CommonItemView commonItemView3 = (CommonItemView) _$_findCachedViewById(R.id.meq);
        commonItemView3.setTag("mayfriend");
        if (zLJIJJLI) {
            commonItemView3.setAlpha(0.5f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView3, this.l);
        } else {
            commonItemView3.setChecked(xV().LJFF());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView3, wV());
        }
        CommonItemView commonItemView4 = (CommonItemView) _$_findCachedViewById(R.id.men);
        commonItemView4.setTag("stranger");
        if (zLJIJJLI) {
            commonItemView4.setAlpha(0.5f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView4, this.l);
        } else {
            commonItemView4.setChecked(xV().LJ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView4, wV());
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("enter_from")) == null) {
            string = "";
        }
        this.e = string;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Lazy<MutableLiveData<Integer>> lazy = PrivacySettingViewModel.i;
            PrivacySettingViewModel privacySettingViewModelLIZ = C0W02.LIZ(activity);
            String str = this.e;
            privacySettingViewModelLIZ.getClass();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            privacySettingViewModelLIZ.h = str;
        }
    }

    public final void AV(Throwable th) {
        IIMSecurityService securityService;
        if (th != null) {
            CrashlyticsWrapper.logException(th);
            if (th instanceof ApiServerException) {
                ApiServerException apiServerException = (ApiServerException) th;
                switch (apiServerException.getErrorCode()) {
                    case 7400:
                        IIMService iIMService = IMProxy.get();
                        if (iIMService != null && (securityService = iIMService.getSecurityService()) != null) {
                            securityService.LJIIIIZZ();
                            break;
                        }
                        break;
                    case 7401:
                    case 7402:
                        Context context = getContext();
                        String errorMsg = apiServerException.getErrorMsg();
                        if (errorMsg == null) {
                            errorMsg = getString(R.string.__res_0x7f116bbd);
                            Intrinsics.checkNotNullExpressionValue(errorMsg, "getString(...)");
                        }
                        DuxToast.showToast(context, errorMsg, (Drawable) null);
                        break;
                    default:
                        Context context2 = getContext();
                        String errorMsg2 = apiServerException.getErrorMsg();
                        if (errorMsg2 == null) {
                            errorMsg2 = getString(R.string.__res_0x7f116bbd);
                            Intrinsics.checkNotNullExpressionValue(errorMsg2, "getString(...)");
                        }
                        DuxToast.showToast(context2, errorMsg2, (Drawable) null);
                        break;
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public void uV(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        switch (key.hashCode()) {
            case -1268958287:
                if (key.equals("follow")) {
                    xV().LJII(!xV().LIZ());
                    break;
                }
                break;
            case -1266283874:
                if (key.equals("friend")) {
                    xV().LJIIIIZZ(!xV().LIZIZ());
                    break;
                }
                break;
            case 852316227:
                if (key.equals("mayfriend")) {
                    xV().LJIIJJI(!xV().LJFF());
                    break;
                }
                break;
            case 1787621494:
                if (key.equals("stranger")) {
                    xV().LJIIJ(!xV().LJ());
                    break;
                }
                break;
        }
    }

    public final void vV(CommonItemView commonItemView, String str) {
        commonItemView.setChecked(!commonItemView.LJIIIZ());
        this.f.add(str);
        uV(str);
        BlackApiManager.LIZLLL(str, commonItemView.LJIIIZ(), xV()).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS101S1200000_19(this, commonItemView, str, 8), 210), new AConsumerS106S0100000_19((Function1) new ALambdaS101S1200000_19(this, commonItemView, str, 9), 210));
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        String str;
        View view_$_findCachedViewById;
        ButtonTitleBar buttonTitleBar;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.zub);
        Intent intent = null;
        if ((view_$_findCachedViewById2 instanceof ButtonTitleBar) && (buttonTitleBar = (ButtonTitleBar) view_$_findCachedViewById2) != null) {
            buttonTitleBar.setTitle(getString(R.string.__res_0x7f117e27));
            buttonTitleBar.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0W2S
                @Override // X.InterfaceC817150Vuo
                public final void onEndBtnClick(View view2) {
                }

                @Override // X.InterfaceC817150Vuo
                public final void onBackClick(View view2) {
                    FragmentActivity activity = this.a.getActivity();
                    if (activity != null) {
                        activity.onBackPressed();
                    }
                }
            });
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id._1w__res_0x7f0ab56b);
        if (textView != null) {
            textView.setText(R.string.__res_0x7f117b82);
        }
        BV();
        C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
        int i = 0;
        if (c2397761Imx.isIMOfflinePushOpen()) {
            _$_findCachedViewById(R.id.zpg).setVisibility(0);
            ((CommonItemView) _$_findCachedViewById(R.id.zpg)).setChecked(c2397761Imx.getIMOfflinePushCheckStatus());
        } else {
            _$_findCachedViewById(R.id._3e9_res_0x7f0abf29).setVisibility(8);
            _$_findCachedViewById(R.id.zpg).setVisibility(8);
        }
        INotificationManager iNotificationManagerLIZ = NotificationManager.LIZ();
        if (iNotificationManagerLIZ.LJJIFFI() && iNotificationManagerLIZ.LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        c2397761Imx.updateImPushShowDetail(z, _$_findCachedViewById(R.id.zpg));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.zpg), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragment$initImPushShowDetail$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, PrivacyManagerChatSettingFragment$initImPushShowDetail$1.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(PrivacyManagerChatSettingFragment$initImPushShowDetail$1 privacyManagerChatSettingFragment$initImPushShowDetail$1, View view2) {
                String simpleName;
                boolean z2 = !((CommonItemView) privacyManagerChatSettingFragment$initImPushShowDetail$1.a._$_findCachedViewById(R.id.zpg)).LJIIIZ();
                ((CommonItemView) privacyManagerChatSettingFragment$initImPushShowDetail$1.a._$_findCachedViewById(R.id.zpg)).setChecked(z2);
                Intrinsics.checkNotNullExpressionValue(C19270310Kk.LIZIZ.LIZJ().LIZIZ(!z2 ? 1 : 0, "im_push_hide_detail").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS29S0010000_19(z2, 19), 210), new AConsumerS106S0100000_19((Function1) AFLambdaS356S0000000_4.get$arr$(566), 210)), "subscribe(...)");
                C2397761Imx.LIZIZ.mobImPushDetailEvent("privacy_setting", z2);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(privacyManagerChatSettingFragment$initImPushShowDetail$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.PrivacyManagerChatSettingFragment$initImPushShowDetail$1", "com_ss_android_ugc_aweme_setting_ui_PrivacyManagerChatSettingFragment$initImPushShowDetail$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        _$_findCachedViewById(R.id._1mq_res_0x7f0ab3c1).setVisibility(8);
        _$_findCachedViewById(R.id._3e9_res_0x7f0abf29).setVisibility(8);
        _$_findCachedViewById(R.id.l_m_res_0x7f0a5294).setVisibility(8);
        Lazy<MutableLiveData<Integer>> lazy = PrivacySettingViewModel.i;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.h = C0W02.LIZ(fragmentActivityRequireActivity);
        CommonItemView commonItemView = (CommonItemView) _$_findCachedViewById(R.id.l_o_res_0x7f0a5296);
        C0W0S c0w0s = C0W0S.LIZ;
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        c0w0s.getClass();
        C0W06 c0w06LIZ = C0W0S.LIZ("key_chat_block_custom_words", commonItemView, fragmentActivityRequireActivity2);
        if (c0w06LIZ != null) {
            ((ArrayList) this.g).add(c0w06LIZ);
            if (commonItemView != null) {
                if (!c0w06LIZ.isVisible()) {
                    i = 8;
                }
                commonItemView.setVisibility(i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, c0w06LIZ);
            }
            if ((c0w06LIZ instanceof C819960VzL) && (view_$_findCachedViewById = _$_findCachedViewById(R.id._3qb_res_0x7f0ac0f1)) != null) {
                view_$_findCachedViewById.setVisibility(8);
            }
        }
        IIMService iIMService = IMProxy.get();
        if (this.h != null) {
            PrivacySettingViewModel.kl1(!iIMService.getContactService().LJJJJLI() ? 1 : 0);
        }
        ChatBlockSetting chatBlockSettingLJIIJ = iIMService.getSpService().LJIIJ();
        if (chatBlockSettingLJIIJ != null) {
            if (this.h != null) {
                PrivacySettingViewModel.il1(chatBlockSettingLJIIJ);
            }
        } else {
            Activity activity = getActivity();
            if (activity == null) {
                activity = ActivityStack.getValidTopActivity();
            }
            if (activity != null) {
                DuxToastV2.INSTANCE.LJFF(activity, new DuxToastContent.DuxToastTextContent("屏蔽设置获取失败"), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
            }
        }
        C820250Vzo c820250Vzo = new C820250Vzo();
        PrivacySettingViewModel privacySettingViewModel = this.h;
        if (privacySettingViewModel != null) {
            str = privacySettingViewModel.h;
        } else {
            str = null;
        }
        c820250Vzo.LIZ = str;
        C820240Vzn.LIZLLL("click_message_privacy", c820250Vzo.LIZ());
        if (!this.f12297m) {
            this.f12297m = true;
            FrameLayout frameLayout = (FrameLayout) _$_findCachedViewById(R.id.xy0);
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                intent = activity2.getIntent();
            }
            c2397761Imx.landingFromSearch(this, frameLayout, intent);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d32da, viewGroup, false);
    }
}
