package com.ss.android.ugc.aweme.feedliveshare.dialog;

import X.C10KT;
import X.C10L4;
import X.C10LF;
import X.C10LK;
import X.C19271410Kv;
import X.C19271510Kw;
import X.C19273510Lq;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsAwemeSearchListFragment;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FlsAwemeSearchDialog extends BaseFlsDialogFragment {
    public final C10KT listener;
    public final C19271510Kw mFlsProfileAwemeListStateListener;
    public final C19271410Kv mProfileListener;
    public final AwemeListPanelParams params;
    public FlsAwemeSearchListFragment searchAwemeFragment;

    public FlsAwemeSearchDialog() {
        this(null, null);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window;
        Context context = getContext();
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        C10LK.LJFF(context, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        super.onStop();
    }

    private final void initView() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        AwemeListPanelParams awemeListPanelParams = this.params;
        if (awemeListPanelParams == null || this.listener == null) {
            return;
        }
        String str8 = awemeListPanelParams.LJIIJ;
        String str9 = "";
        if (str8 == null) {
            str8 = "";
        }
        String str10 = awemeListPanelParams.LJIIJJI;
        if (str10 != null) {
            str9 = str10;
        }
        if (this.searchAwemeFragment == null) {
            FlsAwemeSearchListFragment flsAwemeSearchListFragment = new FlsAwemeSearchListFragment(this.params, str8, str9, this.mFlsProfileAwemeListStateListener, this.listener);
            this.searchAwemeFragment = flsAwemeSearchListFragment;
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.hkp, flsAwemeSearchListFragment, "fls_search");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        FlsAwemeSearchListFragment flsAwemeSearchListFragment2 = this.searchAwemeFragment;
        if (flsAwemeSearchListFragment2 != null) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            C19273510Lq c19273510Lq = flsAwemeSearchListFragment2.c.LJ;
            String str11 = null;
            if (c19273510Lq != null) {
                str = c19273510Lq.LIZJ;
            } else {
                str = null;
            }
            if (!TextUtils.equals(curUserId, str)) {
                str2 = "guest";
            } else {
                str2 = "anchor";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("function_type", "co_play_watch");
            C19273510Lq c19273510Lq2 = flsAwemeSearchListFragment2.c.LJ;
            if (c19273510Lq2 != null) {
                str3 = c19273510Lq2.LIZJ;
            } else {
                str3 = null;
            }
            eventMapBuilderNewBuilder.appendParam("anchor_id", str3);
            C19273510Lq c19273510Lq3 = flsAwemeSearchListFragment2.c.LJ;
            if (c19273510Lq3 != null) {
                str4 = c19273510Lq3.LIZLLL;
            } else {
                str4 = null;
            }
            eventMapBuilderNewBuilder.appendParam("room_id", str4);
            C19273510Lq c19273510Lq4 = flsAwemeSearchListFragment2.c.LJ;
            if (c19273510Lq4 != null) {
                str5 = c19273510Lq4.LJFF;
            } else {
                str5 = null;
            }
            eventMapBuilderNewBuilder.appendParam("privacy_status", str5);
            eventMapBuilderNewBuilder.appendParam("user_type", str2);
            if (Intrinsics.areEqual(str2, "guest")) {
                C19273510Lq c19273510Lq5 = flsAwemeSearchListFragment2.c.LJ;
                if (c19273510Lq5 != null) {
                    str6 = c19273510Lq5.LJI;
                } else {
                    str6 = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_from_merge", str6);
                C19273510Lq c19273510Lq6 = flsAwemeSearchListFragment2.c.LJ;
                if (c19273510Lq6 != null) {
                    str7 = c19273510Lq6.LJII;
                } else {
                    str7 = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_method", str7);
                C19273510Lq c19273510Lq7 = flsAwemeSearchListFragment2.c.LJ;
                if (c19273510Lq7 != null) {
                    str11 = c19273510Lq7.LJIIIIZZ;
                }
                eventMapBuilderNewBuilder.appendParam("action_type", str11);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_enter_search", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsAwemeSearchListFragment", "com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsAwemeSearchListFragment", "initSearch", "()V", "0");
        }
    }

    public final void showOtherProfile(User user) {
        AwemeListPanelParams awemeListPanelParams;
        if (user == null || (awemeListPanelParams = this.params) == null || this.listener == null) {
            return;
        }
        C10L4 c10l4 = new C10L4(initOtherProfileParams(user, awemeListPanelParams), this.listener, this.mProfileListener, this.mFlsProfileAwemeListStateListener, "search");
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.__res_0x7f010167, 0, 0, R.anim.__res_0x7f010168);
        fragmentTransactionBeginTransaction.add(R.id.hkp, c10l4, "fls_profile_list");
        fragmentTransactionBeginTransaction.addToBackStack(getTag());
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.10Kv] */
    public FlsAwemeSearchDialog(AwemeListPanelParams awemeListPanelParams, C10KT c10kt) {
        this.params = awemeListPanelParams;
        this.listener = c10kt;
        this.mFlsProfileAwemeListStateListener = new C19271510Kw(this);
        this.mProfileListener = new C10LF() { // from class: X.10Kv
            @Override // X.C10LF
            public final void LIZ() {
            }

            @Override // X.C10LF
            public final void LIZIZ() {
            }

            @Override // X.C10LF
            public final void dismissAllowingStateLoss() {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                Window window;
                Context context = this.LIZ.getContext();
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity != null && (window = activity.getWindow()) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
                }
                C10LK.LJFF(context, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                this.LIZ.mFlsProfileAwemeListStateListener.dismissAllowingStateLoss();
            }
        };
    }

    private final AwemeListPanelParams initOtherProfileParams(User user, AwemeListPanelParams awemeListPanelParams) {
        AwemeListPanelParams awemeListPanelParams2 = new AwemeListPanelParams(user, awemeListPanelParams.LIZIZ, awemeListPanelParams.LIZJ, awemeListPanelParams.LIZLLL, awemeListPanelParams.LJ, 0, false, 96);
        awemeListPanelParams2.LJIIIZ = false;
        awemeListPanelParams2.LJIIIIZZ = false;
        return awemeListPanelParams2;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d11b4, viewGroup, false);
    }
}
