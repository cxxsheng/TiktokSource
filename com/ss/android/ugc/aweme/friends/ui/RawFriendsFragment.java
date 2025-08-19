package com.ss.android.ugc.aweme.friends.ui;

import X.AnonymousClass1164;
import X.C0XNL;
import X.C108K;
import X.C108M;
import X.C1212670hYM;
import X.C1220130hkO;
import X.C1298140jmD;
import X.C14HE;
import X.C19331110dG;
import X.C19393310nI;
import X.C19393710nM;
import X.C19394410nT;
import X.C1CUO;
import X.C205139158s;
import X.C509400Jrb;
import X.C823880WDn;
import X.C920003bv;
import X.InterfaceC1863330yTo;
import X.InterfaceC19394510nU;
import X.InterfaceC194941118m;
import Y.AObjectS165S0100000_28;
import Y.AObjectS175S0100000_38;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.friends.enums.FragmentType;
import com.ss.android.ugc.aweme.friends.ui.RawFriendsFragment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class RawFriendsFragment extends AmeBaseFragment implements ViewPager.OnPageChangeListener, View.OnClickListener, InterfaceC194941118m {
    public static final /* synthetic */ int q = 0;
    public Map<Integer, View> c = new LinkedHashMap();
    public String d = "";
    public View e;
    public DuxTabLayout f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy j;
    public final Lazy k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public String f10268m;
    public final Lazy n;
    public final Lazy o;
    public final AObjectS175S0100000_38 p;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/friends/ui/RawFriendsFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "RawFriendsFragment";
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final C19393710nM xV() {
        return (C19393710nM) this.h.getValue();
    }

    public final C1298140jmD zV() {
        return (C1298140jmD) this.j.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C1298140jmD c1298140jmDZV = zV();
        if (c1298140jmDZV != null) {
            c1298140jmDZV.a.removeObservers(this);
            c1298140jmDZV.c.removeObservers(this);
            c1298140jmDZV.d.removeObservers(this);
            c1298140jmDZV.e.removeObservers(this);
        }
    }

    public final String vV() {
        FragmentType fragmentType = xV().c;
        if (fragmentType != null) {
            int i = C19393310nI.LIZ[fragmentType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return "friends_list";
                    }
                } else {
                    return "message_fans";
                }
            } else {
                return "find_friends";
            }
        }
        C1212670hYM.LIZIZ("FragmentType is invalid!!!");
        return "";
    }

    public RawFriendsFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 384));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 383));
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 430));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 385));
        this.l = -1;
        this.f10268m = "reset";
        this.n = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 386));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 264));
        this.p = new AObjectS175S0100000_38(this, 89);
    }

    @Override // X.InterfaceC194941118m
    public final boolean LLLJIL() {
        boolean zAreEqual;
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        NextLiveData<Boolean> nextLiveData3;
        NextLiveData<Boolean> nextLiveData4;
        C1298140jmD c1298140jmDZV = zV();
        if (c1298140jmDZV != null && (nextLiveData4 = c1298140jmDZV.b) != null) {
            zAreEqual = Intrinsics.areEqual(nextLiveData4.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            C1298140jmD c1298140jmDZV2 = zV();
            if (c1298140jmDZV2 != null && (nextLiveData3 = c1298140jmDZV2.b) != null) {
                nextLiveData3.setValue(Boolean.FALSE);
            }
            return true;
        }
        C1298140jmD c1298140jmDZV3 = zV();
        if (c1298140jmDZV3 == null || (nextLiveData = c1298140jmDZV3.c) == null || !Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE)) {
            return false;
        }
        C1298140jmD c1298140jmDZV4 = zV();
        if (c1298140jmDZV4 != null && (nextLiveData2 = c1298140jmDZV4.c) != null) {
            nextLiveData2.setValue(Boolean.FALSE);
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            uV(this, view);
        } else {
            OperateMonitor.onClick(view, RawFriendsFragment.class.getName());
            uV(this, view);
        }
    }

    public final String wV(int i) {
        String tabName;
        FragmentType fragmentTypeLJJI = xV().LJJI(i);
        if (fragmentTypeLJJI == null || (tabName = fragmentTypeLJJI.getTabName()) == null) {
            return "";
        }
        return tabName;
    }

    public final void AV(boolean z) {
        DuxTabLayout.Tab tabLJIIJ;
        View customView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DuxTabLayout duxTabLayout = this.f;
        if (duxTabLayout != null && (tabLJIIJ = duxTabLayout.LJIIJ(xV().LJJIFFI(FragmentType.FIND_FRIEND))) != null && (customView = tabLJIIJ.getCustomView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.ei5)) != null) {
            ViewExtentionKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, z);
        }
    }

    public final View _$_findCachedViewById(int i) {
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

    /* JADX WARN: Removed duplicated region for block: B:47:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0121  */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageSelected(int r25) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.friends.ui.RawFriendsFragment.onPageSelected(int):void");
    }

    public static void uV(RawFriendsFragment rawFriendsFragment, View view) {
        String simpleName;
        FragmentManager supportFragmentManager;
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        NextLiveData<Boolean> nextLiveData3;
        NextLiveData<Boolean> nextLiveData4;
        rawFriendsFragment.getClass();
        if (view != null && !NoDoubleClickUtils.isDoubleClick(view)) {
            boolean zBackBtnForceBack = C823880WDn.LIZIZ.backBtnForceBack();
            int id = view.getId();
            if (id == R.id.back_btn) {
                C1298140jmD c1298140jmDZV = rawFriendsFragment.zV();
                if (c1298140jmDZV != null && (nextLiveData3 = c1298140jmDZV.b) != null && Intrinsics.areEqual(nextLiveData3.getValue(), Boolean.TRUE) && !zBackBtnForceBack) {
                    C1298140jmD c1298140jmDZV2 = rawFriendsFragment.zV();
                    if (c1298140jmDZV2 != null && (nextLiveData4 = c1298140jmDZV2.b) != null) {
                        nextLiveData4.setValue(Boolean.FALSE);
                    }
                } else {
                    C1298140jmD c1298140jmDZV3 = rawFriendsFragment.zV();
                    if (c1298140jmDZV3 != null && (nextLiveData = c1298140jmDZV3.c) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE) && !zBackBtnForceBack) {
                        C1298140jmD c1298140jmDZV4 = rawFriendsFragment.zV();
                        if (c1298140jmDZV4 != null && (nextLiveData2 = c1298140jmDZV4.c) != null) {
                            nextLiveData2.setValue(Boolean.FALSE);
                        }
                    } else if (rawFriendsFragment.getActivity() instanceof RawAddFriendsActivity) {
                        C1220130hkO.LIZJ(rawFriendsFragment.getActivity(), rawFriendsFragment._$_findCachedViewById(R.id.back_btn));
                        C1298140jmD c1298140jmDZV5 = rawFriendsFragment.zV();
                        if (c1298140jmDZV5 != null) {
                            c1298140jmDZV5.h = true;
                        }
                        FragmentActivity activity = rawFriendsFragment.getActivity();
                        if (activity != null) {
                            activity.finish();
                        }
                    } else {
                        rawFriendsFragment.onDestroy();
                    }
                }
            } else if (id == R.id.right_btn) {
                C108K c108k = C108K.LIZ;
                if (c108k.LIZ()) {
                    AnonymousClass1164.LIZIZ.LJIIJJI().LJIIIIZZ().goToPrivacyManager(view.getContext(), rawFriendsFragment.vV());
                } else {
                    FriendsMoreDialogFragment friendsMoreDialogFragment = new FriendsMoreDialogFragment();
                    friendsMoreDialogFragment.setEnterFrom(rawFriendsFragment.vV());
                    FragmentActivity activity2 = rawFriendsFragment.getActivity();
                    if (activity2 != null && (supportFragmentManager = activity2.getSupportFragmentManager()) != null) {
                        friendsMoreDialogFragment.show(supportFragmentManager, "FriendsMoreDialogFragment");
                    }
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", rawFriendsFragment.vV());
                eventMapBuilderNewBuilder.appendParam("if_merge", c108k.LIZ() ? 1 : 0);
                eventMapBuilderNewBuilder.appendParam("tab_page", (String) rawFriendsFragment.n.getValue());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_more_button_find_friends", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.ui.RawFriendsFragment", "com.ss.android.ugc.aweme.friends.ui.RawFriendsFragment", "com_ss_android_ugc_aweme_friends_ui_RawFriendsFragment__onClick$___twin___", "(Landroid/view/View;)V", "0");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(rawFriendsFragment.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.ui.raw6", "com_ss_android_ugc_aweme_friends_ui_RawFriendsFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        String stringExtra;
        boolean z;
        int iIntValue;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        MutableLiveData<Integer> mutableLiveData2;
        MutableLiveData mutableLiveData3;
        boolean z2;
        ImageView imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        DuxTabLayout.Tab tabLJIIJ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        TextView textView2;
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Activity activity;
        Intent intent;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        String str = this.d;
        Context context = getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null && (intent = activity.getIntent()) != null) {
            stringExtra = intent.getStringExtra("enter_method");
        } else {
            stringExtra = null;
        }
        if (C19331110dG.LIZ() && (Intrinsics.areEqual(str, "follow_card_outer_push") || (Intrinsics.areEqual(str, "homepage_familiar") && (Intrinsics.areEqual(stringExtra, "click_add_friend_icon") || Intrinsics.areEqual(stringExtra, "click_bubble"))))) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._00y_res_0x7f0aafb6);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jl7);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, R.id._01u_res_0x7f0aafda)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._364_res_0x7f0ac392);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(8);
            }
        }
        ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.viewpager);
        viewPager.setAdapter(xV());
        viewPager.setOffscreenPageLimit(3);
        viewPager.addOnPageChangeListener(this);
        DuxTabLayout duxTabLayout = this.f;
        if (duxTabLayout != null) {
            duxTabLayout.setupWithViewPager((ViewPager) _$_findCachedViewById(R.id.viewpager));
            duxTabLayout.LIZIZ(new C1CUO() { // from class: X.10nP
                @Override // X.C1CUO
                public final void LIZ(DuxTabLayout.Tab tab) {
                }

                @Override // X.C1CUO
                public final void LIZIZ(DuxTabLayout.Tab tab) {
                }

                @Override // X.C1CUO
                public final void LIZJ(DuxTabLayout.Tab tab) {
                    RawFriendsFragment rawFriendsFragment = this.LIZ;
                    rawFriendsFragment.getClass();
                    C19332710dW.LIZ("onTabSelected");
                    String str2 = "reset";
                    if (Intrinsics.areEqual(rawFriendsFragment.f10268m, "reset")) {
                        str2 = "click";
                    }
                    rawFriendsFragment.f10268m = str2;
                }
            });
        }
        DuxTabLayout duxTabLayout2 = this.f;
        if (duxTabLayout2 != null) {
            int tabCount = duxTabLayout2.getTabCount();
            for (int i = 0; i < tabCount; i++) {
                DuxTabLayout duxTabLayout3 = this.f;
                if (duxTabLayout3 != null && (tabLJIIJ = duxTabLayout3.LJIIJ(i)) != null) {
                    tabLJIIJ.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(tabLJIIJ.LJII.getContext()), R.layout.__res_0x7f0d1324, tabLJIIJ.LJII, false);
                    tabLJIIJ.LIZJ();
                    View customView = tabLJIIJ.getCustomView();
                    if ((customView instanceof ViewGroup) && (viewGroup = (ViewGroup) customView) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                    }
                    if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof TextView) && (textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                        tabLJIIJ.LIZLLL = ((Object) textView2.getText()) + "，按钮";
                        tabLJIIJ.LIZJ();
                    }
                }
            }
        }
        if (C108M.LIZ()) {
            View view2 = getView();
            if (view2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._3fg_res_0x7f0abf34)) != null) {
                textView.setVisibility(0);
                textView.setText(FragmentType.FIND_FRIEND.getShortTitle());
            }
            View view3 = getView();
            if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._364_res_0x7f0ac392)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            DuxTabLayout duxTabLayout4 = this.f;
            if (duxTabLayout4 != null) {
                duxTabLayout4.setVisibility(8);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.back_btn), this);
        View view4 = getView();
        if (view4 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.right_btn)) != null) {
            imageView.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
        }
        if (C108K.LIZ.LIZ()) {
            ((AppCompatImageView) _$_findCachedViewById(R.id.right_btn)).setImageResource(R.drawable.__res_0x7f082111);
        }
        int iLJJIFFI = xV().LJJIFFI((FragmentType) this.g.getValue());
        if (iLJJIFFI >= 0) {
            if (iLJJIFFI < xV().getCount()) {
                Iterator it = ((ArrayList) xV().a).iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ActivityResultCaller activityResultCaller = (Fragment) next;
                    if (activityResultCaller instanceof InterfaceC19394510nU) {
                        InterfaceC19394510nU interfaceC19394510nU = (InterfaceC19394510nU) activityResultCaller;
                        if (i2 != iLJJIFFI) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        interfaceC19394510nU.Mw(z2);
                    }
                    i2 = i3;
                }
                ((ViewPager) _$_findCachedViewById(R.id.viewpager)).setCurrentItem(iLJJIFFI);
                C1298140jmD c1298140jmDZV = zV();
                if (c1298140jmDZV != null && (mutableLiveData3 = c1298140jmDZV.e) != null) {
                    mutableLiveData3.setValue(this.g.getValue());
                }
            }
            if (iLJJIFFI == 0) {
                TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.viewpager), new Runnable() { // from class: X.10nN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            RawFriendsFragment rawFriendsFragment = this.a;
                            rawFriendsFragment.getClass();
                            C19332710dW.LIZ("onTabSelected");
                            String str2 = "reset";
                            if (Intrinsics.areEqual(rawFriendsFragment.f10268m, "reset")) {
                                str2 = "click";
                            }
                            rawFriendsFragment.f10268m = str2;
                            this.a.onPageSelected(0);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.ui.RawFriendsFragment$initView$4", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere();
                        }
                    }
                });
            }
        }
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("key_is_in_main", false)) {
            int statusBarHeight = StatusBarUtils.getStatusBarHeight(getContext());
            int i4 = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            FragmentActivity activity2 = getActivity();
            c14he.getClass();
            int iDp2px = UnitUtils.dp2px(C14HE.LJIIIZ(activity2));
            _$_findCachedViewById(R.id._00y_res_0x7f0aafb6).getLayoutParams().height = statusBarHeight;
            _$_findCachedViewById(R.id.bottom_space).getLayoutParams().height = iDp2px;
            _$_findCachedViewById(R.id._00y_res_0x7f0aafb6).requestLayout();
            _$_findCachedViewById(R.id.bottom_space).requestLayout();
            ((ImageView) _$_findCachedViewById(R.id.back_btn)).setVisibility(8);
        }
        C1298140jmD c1298140jmDZV2 = zV();
        if (c1298140jmDZV2 != null && (mutableLiveData2 = c1298140jmDZV2.f) != null) {
            mutableLiveData2.observe(this, new AObjectS165S0100000_28(this, 56));
        }
        C1298140jmD c1298140jmDZV3 = zV();
        if (c1298140jmDZV3 != null && (mutableLiveData = c1298140jmDZV3.f) != null && (value = mutableLiveData.getValue()) != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        if (this.g.getValue() == FragmentType.FRIEND_LIST && iIntValue > 0) {
            AV(true);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && arguments2.getBoolean("show_unread_count_at_top_left_corner", false)) {
            C205139158s.LIZIZ.LJJI((TextView) _$_findCachedViewById(R.id.opv));
            ((C19394410nT) this.k.getValue()).a.observe(this, new C509400Jrb(new ALambdaS922S0100000_38(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID)));
        }
        InterfaceC1863330yTo interfaceC1863330yTo = (InterfaceC1863330yTo) this.o.getValue();
        if (interfaceC1863330yTo != null) {
            interfaceC1863330yTo.KL0(this.p);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        String stringExtra;
        DuxTabLayout duxTabLayout;
        Intent intent;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        FragmentActivity activity = getActivity();
        if (activity == null || (intent = activity.getIntent()) == null || (stringExtra = intent.getStringExtra("enter_from")) == null) {
            stringExtra = "";
        }
        this.d = stringExtra;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1306, viewGroup, false);
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            duxTabLayout = (DuxTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wn6);
        } else {
            duxTabLayout = null;
        }
        this.f = duxTabLayout;
        return this.e;
    }
}
