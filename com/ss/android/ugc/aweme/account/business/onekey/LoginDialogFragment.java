package com.ss.android.ugc.aweme.account.business.onekey;

import X.C0V5I;
import X.C0V8Q;
import X.C0VBY;
import X.C0X1W;
import X.C0XNL;
import X.C1256004p1;
import X.C1256104p2;
import X.C793650Uy0;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.ui.dialog.AccountStatusViewDialog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LoginDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public C0VBY halfScreenFragment;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/onekey/LoginDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LoginDialogFragment";
    }

    public final C0VBY getHalfScreenFragment() {
        return this.halfScreenFragment;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void setHalfScreenFragment(C0VBY c0vby) {
        this.halfScreenFragment = c0vby;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public BottomSheetDialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new BottomSheetDialog(context, R.style.__res_0x7f120639);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Object objFirstOrNull;
        FragmentActivity activity;
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (supportFragmentManager = activity2.getSupportFragmentManager()) != null && (fragments = supportFragmentManager.getFragments()) != null) {
            objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) fragments);
        } else {
            objFirstOrNull = null;
        }
        if ((objFirstOrNull instanceof C0VBY) && (activity = getActivity()) != null) {
            activity.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Serializable serializable;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        final C0VBY c0vby = this.halfScreenFragment;
        if (c0vby == null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        } else if (c0vby.Q) {
            FragmentActivity activity2 = c0vby.getActivity();
            if (activity2 != null) {
                C0V5I.LJIIJ(0, activity2);
            }
            Bundle arguments = c0vby.getArguments();
            OneLoginPhoneBean oneLoginPhoneBean = null;
            if (arguments != null) {
                serializable = arguments.getSerializable("one_login_phone_bean");
            } else {
                serializable = null;
            }
            if (serializable instanceof OneLoginPhoneBean) {
                oneLoginPhoneBean = (OneLoginPhoneBean) serializable;
            }
            c0vby.L = oneLoginPhoneBean;
            View viewFindViewById = c0vby.findViewById(R.id.one_key_login_back);
            if (viewFindViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(c0vby, 1272));
            }
            TextView textView = (TextView) c0vby.findViewById(R.id.one_key_login_help);
            c0vby.RV(textView);
            if (textView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS43S0100000_6(c0vby, 384));
            }
            FragmentActivity activity3 = c0vby.getActivity();
            if (activity3 != null) {
                c0vby.N = new AccountStatusViewDialog(activity3, new C1256104p2(activity3), R.style.__res_0x7f120620);
                String string = activity3.getString(R.string.__res_0x7f11648c);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                c0vby.f2329O = new AccountStatusViewDialog(activity3, new C1256004p1(activity3, string), R.style.__res_0x7f120620);
            }
            View viewFindViewById2 = c0vby.findViewById(R.id.one_key_login_other_phone_login);
            if (viewFindViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS43S0100000_6(c0vby, 385));
            }
            View viewFindViewById3 = c0vby.findViewById(R.id.one_key_login);
            if (viewFindViewById3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginHalfScreenFragment$initView$5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, OneKeyLoginHalfScreenFragment$initView$5.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    public static void LIZ(OneKeyLoginHalfScreenFragment$initView$5 oneKeyLoginHalfScreenFragment$initView$5, View view2) {
                        String fromMobLabel;
                        oneKeyLoginHalfScreenFragment$initView$5.getClass();
                        C793650Uy0 c793650Uy0 = new C793650Uy0();
                        c793650Uy0.LJFF("enter_method", c0vby.getEnterMethod());
                        OneLoginPhoneBean oneLoginPhoneBean2 = c0vby.L;
                        String simpleName = null;
                        if (oneLoginPhoneBean2 != null) {
                            fromMobLabel = oneLoginPhoneBean2.getFromMobLabel();
                        } else {
                            fromMobLabel = null;
                        }
                        c793650Uy0.LJFF("carrier", fromMobLabel);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_one_click_login", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginHalfScreenFragment", "com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginHalfScreenFragment$initView$5", "com_ss_android_ugc_aweme_account_business_onekey_OneKeyLoginHalfScreenFragment$initView$5__onClick$___twin___", "(Landroid/view/View;)V", "0");
                        AccountPrivacyView accountPrivacyView = (AccountPrivacyView) c0vby.findViewById(R.id.one_key_login_privacy_view);
                        if (accountPrivacyView != null) {
                            C0VBY c0vby2 = c0vby;
                            AccountPrivacyView.LJI(accountPrivacyView, c0vby2, new ALambdaS850S0100000_19(c0vby2, 212), 2);
                            accountPrivacyView.LIZJ(c0vby);
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(oneKeyLoginHalfScreenFragment$initView$5.toString());
                                sb.append(',');
                                if (view2 != null) {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.onekey.OneKeyLoginHalfScreenFragment$initView$5", "com_ss_android_ugc_aweme_account_business_onekey_OneKeyLoginHalfScreenFragment$initView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            OneLoginPhoneBean oneLoginPhoneBean2 = c0vby.L;
            if (oneLoginPhoneBean2 == null) {
                c0vby.P = System.currentTimeMillis();
                C0X1W.LIZJ(c0vby.N);
                C0V8Q.LIZ().LIZLLL(c0vby.M);
            } else {
                c0vby.updateViewWithPhoneInfo(oneLoginPhoneBean2);
            }
        }
        AccountPrivacyView accountPrivacyView = (AccountPrivacyView) _$_findCachedViewById(R.id.one_key_login_privacy_view);
        if (accountPrivacyView != null) {
            accountPrivacyView.LIZJ(this.halfScreenFragment);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d039a, viewGroup, false);
    }
}
