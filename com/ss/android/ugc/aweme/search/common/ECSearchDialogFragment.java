package com.ss.android.ugc.aweme.search.common;

import X.C06UG;
import X.C1171080gTH;
import X.C1171090gTI;
import X.C1174440gYh;
import X.C1174460gYj;
import X.C1175490gaO;
import X.C1175530gaS;
import X.C1175550gaU;
import X.C1179070ggA;
import X.C779470Ub8;
import X.InterfaceC1185400gqN;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.event.ECMallBackViewClickEvent;
import com.ss.android.ugc.aweme.commerce.sdk.search.SearchMallServiceImpl;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.common.ECSearchDialogFragment;
import com.ss.android.ugc.aweme.search.common.ECSearchFragment;
import com.ss.android.ugc.aweme.search.common.base.BaseBottomSheetDialogFragment;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.viewmodel.Status;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class ECSearchDialogFragment extends BaseBottomSheetDialogFragment implements C06UG, DialogInterface.OnKeyListener {
    public static final C1175490gaO Companion = new C1175490gaO();
    public boolean canExpand;
    public Integer curDialogHeight;
    public ECSearchFragment fragment;
    public C1171080gTH nonFullConfig;
    public ECSearchParam param;
    public C1175530gaS statusViewModel;
    public String hostType = LiveAudienceAvatarConfig.DEFAULT;
    public final JsEventSubscriber subscriber = new JsEventSubscriber() { // from class: X.0gaT
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            Status statusYk1;
            BottomSheetBehavior<View> behavior;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            C1175530gaS c1175530gaS = this.a.statusViewModel;
            if (c1175530gaS != null) {
                statusYk1 = c1175530gaS.Yk1();
            } else {
                statusYk1 = null;
            }
            if (statusYk1 == Status.COLLAPSED && (behavior = this.a.getBehavior()) != null) {
                behavior.setState(3);
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.search.common.base.BaseBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/common/ECSearchDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.search.common.base.BaseBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ECSearchDialogFragment";
    }

    public final boolean getCanExpand() {
        return this.canExpand;
    }

    public final ECSearchFragment getFragment() {
        return this.fragment;
    }

    public final String getHostType() {
        return this.hostType;
    }

    public final ECSearchParam getParam() {
        return this.param;
    }

    public final JsEventSubscriber getSubscriber() {
        return this.subscriber;
    }

    @Override // com.ss.android.ugc.aweme.search.common.base.BaseBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        EventCenter.unregisterJsEventSubscriber("ec_search_seven_page_full_event", this.subscriber);
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.search.common.base.BaseBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        sendMessage();
        invokeDestroyListener();
        EventBusWrapper.unregister(this);
        super.dismissAllowingStateLoss();
    }

    private final JSONObject generateCloseParams() throws JSONException {
        String needSendCloseExtra;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("search_scene", "7ppage_search");
        ECSearchParam eCSearchParam = this.param;
        if (eCSearchParam != null && (needSendCloseExtra = eCSearchParam.getNeedSendCloseExtra()) != null) {
            jSONObject.put(MiPushMessage.KEY_EXTRA, needSendCloseExtra);
        }
        return jSONObject;
    }

    private final void invokeDestroyListener() {
        FragmentActivity activity;
        Function1<? super String, Unit> function1 = C1179070ggA.LIZJ;
        if (function1 != null) {
            function1.invoke("topTabMall");
        }
        if (Intrinsics.areEqual(this.hostType, "stub") && (activity = getActivity()) != null) {
            activity.finish();
        }
    }

    private final void sendMessage() {
        ECSearchParam eCSearchParam = this.param;
        if (eCSearchParam != null && eCSearchParam.getNeedSendCloseMessage()) {
            SearchMallServiceImpl.LIZIZ().LIZ("search_seven_page_close", generateCloseParams());
        }
    }

    @Override // com.ss.android.ugc.aweme.search.common.base.BaseBottomSheetDialogFragment
    public int getState() {
        Status statusYk1;
        int i;
        C1175530gaS c1175530gaS = this.statusViewModel;
        if (c1175530gaS == null || (statusYk1 = c1175530gaS.Yk1()) == null || (i = C1174440gYh.LIZ[statusYk1.ordinal()]) == 1) {
            return 4;
        }
        if (i == 2) {
            return 3;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.ss.android.ugc.aweme.search.common.base.BaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        Status statusYk1;
        super.onResume();
        C1175530gaS c1175530gaS = this.statusViewModel;
        if (c1175530gaS != null && (statusYk1 = c1175530gaS.Yk1()) != null) {
            int i = C1174440gYh.LIZ[statusYk1.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    setFragmentHeight(-1);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            setFragmentHeight(getDialogHeight());
        }
    }

    @Override // com.ss.android.ugc.aweme.search.common.base.BaseBottomSheetDialogFragment
    public void onOutSideClick() {
        String enterFrom;
        String searchFrom;
        C1175550gaU c1175550gaU = new C1175550gaU("sevenpage_blank_click");
        ECSearchParam eCSearchParam = this.param;
        String enterFromSecond = null;
        if (eCSearchParam != null) {
            enterFrom = eCSearchParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        c1175550gaU.LIZJ("enter_from", enterFrom);
        ECSearchParam eCSearchParam2 = this.param;
        if (eCSearchParam2 != null) {
            enterFromSecond = eCSearchParam2.getEnterFromSecond();
        }
        c1175550gaU.LIZJ("enter_from_second", enterFromSecond);
        ECSearchParam eCSearchParam3 = this.param;
        if (eCSearchParam3 == null || (searchFrom = eCSearchParam3.getEnterMethod()) == null) {
            ECSearchParam eCSearchParam4 = this.param;
            if (eCSearchParam4 != null) {
                searchFrom = eCSearchParam4.getSearchFrom();
            } else {
                searchFrom = "";
            }
        }
        c1175550gaU.LIZJ("enter_method", searchFrom);
        c1175550gaU.LIZLLL();
        sendMessage();
        invokeDestroyListener();
    }

    public final void setCanExpand(boolean z) {
        this.canExpand = z;
    }

    public final void setFragment(ECSearchFragment eCSearchFragment) {
        this.fragment = eCSearchFragment;
    }

    public final void setParam(ECSearchParam eCSearchParam) {
        this.param = eCSearchParam;
    }

    public final void setHostType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hostType = str;
    }

    @Subscribe
    public final void onEcMallBackViewEvent(ECMallBackViewClickEvent eCMallBackViewClickEvent) {
        Intrinsics.checkNotNullParameter(eCMallBackViewClickEvent, "eCMallBackViewClickEvent");
        try {
            dismissAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.ecs17", "oecmalbacve", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void setFragmentHeight(int i) {
        ViewGroup.LayoutParams layoutParams;
        Integer num = this.curDialogHeight;
        if (num != null && num.intValue() == i) {
            return;
        }
        this.curDialogHeight = Integer.valueOf(i);
        ECSearchFragment eCSearchFragment = this.fragment;
        if (eCSearchFragment != null) {
            View view = eCSearchFragment.getView();
            if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                layoutParams.height = i;
            }
            View view2 = eCSearchFragment.getView();
            if (view2 != null) {
                view2.requestLayout();
            }
        }
    }

    @Override // X.C06UG
    public void back(boolean z) {
        String enterFrom;
        String searchFrom;
        FragmentActivity activity;
        dismissAllowingStateLoss();
        if (Intrinsics.areEqual(this.hostType, "stub") && z && (activity = getActivity()) != null) {
            activity.finish();
        }
        if (this.canExpand) {
            C1175550gaU c1175550gaU = new C1175550gaU("sevenpage_close_button_click");
            ECSearchParam eCSearchParam = this.param;
            String enterFromSecond = null;
            if (eCSearchParam != null) {
                enterFrom = eCSearchParam.getEnterFrom();
            } else {
                enterFrom = null;
            }
            c1175550gaU.LIZJ("enter_from", enterFrom);
            ECSearchParam eCSearchParam2 = this.param;
            if (eCSearchParam2 != null) {
                enterFromSecond = eCSearchParam2.getEnterFromSecond();
            }
            c1175550gaU.LIZJ("enter_from_second", enterFromSecond);
            ECSearchParam eCSearchParam3 = this.param;
            if (eCSearchParam3 == null || (searchFrom = eCSearchParam3.getEnterMethod()) == null) {
                ECSearchParam eCSearchParam4 = this.param;
                if (eCSearchParam4 != null) {
                    searchFrom = eCSearchParam4.getSearchFrom();
                } else {
                    searchFrom = "";
                }
            }
            c1175550gaU.LIZJ("enter_method", searchFrom);
            c1175550gaU.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.common.base.BaseBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        C1175530gaS c1175530gaS;
        String nonFullConfig;
        C779470Ub8 c779470Ub8LIZ;
        C1171090gTI c1171090gTILIZLLL;
        C1175530gaS c1175530gaS2;
        super.onCreate(bundle);
        boolean enablePullToFullPage = false;
        setEnablePullDownClose(false);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            c1175530gaS = (C1175530gaS) ViewModelProviders.of(activity).get(C1175530gaS.class);
        } else {
            c1175530gaS = null;
        }
        this.statusViewModel = c1175530gaS;
        Serializable serializable = requireArguments().getSerializable("param");
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.common.bean.ECSearchParam");
        this.param = (ECSearchParam) serializable;
        String string = requireArguments().getString("host_type");
        if (string == null) {
            string = LiveAudienceAvatarConfig.DEFAULT;
        }
        this.hostType = string;
        ECSearchParam eCSearchParam = this.param;
        if (eCSearchParam != null && (nonFullConfig = eCSearchParam.getNonFullConfig()) != null) {
            try {
                if (this.nonFullConfig == null) {
                    this.nonFullConfig = (C1171080gTH) new Gson().fromJson(nonFullConfig, C1171080gTH.class);
                }
                C1171080gTH c1171080gTH = this.nonFullConfig;
                boolean zLIZIZ = true;
                if (c1171080gTH != null && (c1171090gTILIZLLL = c1171080gTH.LIZLLL()) != null) {
                    setEnableCollapseState(c1171090gTILIZLLL.LIZJ());
                    setEnablePullDownClose(c1171090gTILIZLLL.LIZ());
                    setEnablePullUpExpand(c1171090gTILIZLLL.LIZIZ());
                    this.canExpand = getEnablePullUpExpand();
                    ECSearchParam eCSearchParam2 = this.param;
                    if (eCSearchParam2 != null && eCSearchParam2.getPageType() == 0 && ((getEnablePullUpExpand() || getEnablePullDownClose()) && (c1175530gaS2 = this.statusViewModel) != null)) {
                        Status status = Status.COLLAPSED;
                        Intrinsics.checkNotNullParameter(status, "status");
                        c1175530gaS2.b.setValue(status);
                    }
                }
                C1171080gTH c1171080gTH2 = this.nonFullConfig;
                if (c1171080gTH2 != null && (c779470Ub8LIZ = c1171080gTH2.LIZ()) != null) {
                    if (!Intrinsics.areEqual(this.hostType, "stub")) {
                        zLIZIZ = c779470Ub8LIZ.LIZIZ();
                    }
                    setEnableTransparent(zLIZIZ);
                    setEnableBgClick(c779470Ub8LIZ.LIZ());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.ecs17", "oc", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "ec_search_dialog");
            }
        }
        ECSearchParam eCSearchParam3 = this.param;
        if (eCSearchParam3 != null) {
            setFloatScreen(eCSearchParam3.getFloatScreen());
        }
        ECSearchParam eCSearchParam4 = this.param;
        if (eCSearchParam4 != null) {
            enablePullToFullPage = eCSearchParam4.getEnablePullToFullPage();
        }
        setEnablePullToFullPage(enablePullToFullPage);
        setOnBottomSheetCallback(new InterfaceC1185400gqN() { // from class: X.0gaR
            @Override // X.InterfaceC1185400gqN
            public final void LIZ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                this.LIZ.setFragmentHeight(-1);
                ECSearchFragment fragment = this.LIZ.getFragment();
                if (fragment != null) {
                    ECSearchDialogFragment eCSearchDialogFragment = this.LIZ;
                    fragment.onSlide(bottomSheet, f, eCSearchDialogFragment.getDialogHeight() + ((int) (eCSearchDialogFragment.getScreenHeight() * (1 - eCSearchDialogFragment.getFloatScreen()) * f)));
                }
            }

            @Override // X.InterfaceC1185400gqN
            public final void onStateChanged(View bottomSheet, int i) {
                String enterFrom;
                String enterMethod;
                String enterFrom2;
                String enterMethod2;
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                String searchFrom = "";
                String enterFromSecond = null;
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            this.LIZ.dismissAllowingStateLoss();
                            C1175550gaU c1175550gaU = new C1175550gaU("sevenpage_slide_close");
                            ECSearchParam param = this.LIZ.getParam();
                            if (param != null) {
                                enterFrom2 = param.getEnterFrom();
                            } else {
                                enterFrom2 = null;
                            }
                            c1175550gaU.LIZJ("enter_from", enterFrom2);
                            ECSearchParam param2 = this.LIZ.getParam();
                            if (param2 != null) {
                                enterFromSecond = param2.getEnterFromSecond();
                            }
                            c1175550gaU.LIZJ("enter_from_second", enterFromSecond);
                            ECSearchParam param3 = this.LIZ.getParam();
                            if (param3 != null && (enterMethod2 = param3.getEnterMethod()) != null) {
                                searchFrom = enterMethod2;
                            } else {
                                ECSearchParam param4 = this.LIZ.getParam();
                                if (param4 != null) {
                                    searchFrom = param4.getSearchFrom();
                                }
                            }
                            c1175550gaU.LIZJ("enter_method", searchFrom);
                            c1175550gaU.LIZLLL();
                            return;
                        }
                        return;
                    }
                    C1175530gaS c1175530gaS3 = this.LIZ.statusViewModel;
                    if (c1175530gaS3 != null) {
                        Status status2 = Status.COLLAPSED;
                        Intrinsics.checkNotNullParameter(status2, "status");
                        c1175530gaS3.b.setValue(status2);
                    }
                    ECSearchFragment fragment = this.LIZ.getFragment();
                    if (fragment == null) {
                        return;
                    }
                    ECSearchDialogFragment eCSearchDialogFragment = this.LIZ;
                    eCSearchDialogFragment.setFragmentHeight(eCSearchDialogFragment.getDialogHeight());
                    fragment.onStateChanged(bottomSheet, Status.COLLAPSED);
                    return;
                }
                C1175530gaS c1175530gaS4 = this.LIZ.statusViewModel;
                if (c1175530gaS4 != null) {
                    Status status3 = Status.EXPANDED;
                    Intrinsics.checkNotNullParameter(status3, "status");
                    c1175530gaS4.b.setValue(status3);
                }
                ECSearchFragment fragment2 = this.LIZ.getFragment();
                if (fragment2 != null) {
                    this.LIZ.setFragmentHeight(-1);
                    fragment2.onStateChanged(bottomSheet, Status.EXPANDED);
                }
                C1175550gaU c1175550gaU2 = new C1175550gaU("sevenpage_slide_up");
                ECSearchParam param5 = this.LIZ.getParam();
                if (param5 != null) {
                    enterFrom = param5.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                c1175550gaU2.LIZJ("enter_from", enterFrom);
                ECSearchParam param6 = this.LIZ.getParam();
                if (param6 != null) {
                    enterFromSecond = param6.getEnterFromSecond();
                }
                c1175550gaU2.LIZJ("enter_from_second", enterFromSecond);
                ECSearchParam param7 = this.LIZ.getParam();
                if (param7 != null && (enterMethod = param7.getEnterMethod()) != null) {
                    searchFrom = enterMethod;
                } else {
                    ECSearchParam param8 = this.LIZ.getParam();
                    if (param8 != null) {
                        searchFrom = param8.getSearchFrom();
                    }
                }
                c1175550gaU2.LIZJ("enter_method", searchFrom);
                c1175550gaU2.LIZLLL();
            }
        });
        EventBusWrapper.register(this);
        EventCenter.registerJsEventSubscriber("ec_search_seven_page_full_event", this.subscriber);
    }

    @Override // com.ss.android.ugc.aweme.search.common.base.BaseBottomSheetDialogFragment
    public QUIModule createRootModule(LayoutInflater inflater, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2fb6, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new ECSearchDialogModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // com.ss.android.ugc.aweme.search.common.base.BaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ECSearchFragment eCSearchFragmentLIZ;
        FragmentTransaction fragmentTransactionBeginTransaction;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        try {
            ECSearchParam eCSearchParam = this.param;
            Integer numValueOf = null;
            if (eCSearchParam != null) {
                ECSearchFragment.Companion.getClass();
                eCSearchFragmentLIZ = C1174460gYj.LIZ(eCSearchParam);
            } else {
                eCSearchFragmentLIZ = null;
            }
            this.fragment = eCSearchFragmentLIZ;
            if (eCSearchFragmentLIZ != null) {
                eCSearchFragmentLIZ.setSearchBackListener(this);
                FragmentManager childFragmentManager = getChildFragmentManager();
                if (childFragmentManager != null && (fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction()) != null) {
                    fragmentTransactionBeginTransaction.replace(R.id.gx5, eCSearchFragmentLIZ);
                    numValueOf = Integer.valueOf(fragmentTransactionBeginTransaction.commitAllowingStateLoss());
                }
            }
            Result.m1866constructorimpl(numValueOf);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.ecs17", "ovcr", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(this);
        }
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Integer numValueOf;
        ECSearchFragment eCSearchFragment;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onKey invoke, keyCode = ");
        sb.append(i);
        sb.append("，eventAction = ");
        if (keyEvent != null) {
            numValueOf = Integer.valueOf(keyEvent.getAction());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        Logger.d("EcSearchTraining", StringBuilderCache.release(sb));
        if (i != 4 || keyEvent == null || keyEvent.getAction() != 1 || (eCSearchFragment = this.fragment) == null || !eCSearchFragment.onBackClick()) {
            return false;
        }
        return true;
    }
}
