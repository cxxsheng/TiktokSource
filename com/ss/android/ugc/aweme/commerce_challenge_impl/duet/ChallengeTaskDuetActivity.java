package com.ss.android.ugc.aweme.commerce_challenge_impl.duet;

import X.C1257830ijC;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1297270jko;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.commerce_challenge_impl.duet.ChallengeTaskDuetListViewPager;
import com.ss.android.ugc.aweme.commerce_challenge_impl.duet.CommerceChallengeTaskDuetView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.DuetModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ChallengeTaskDuetActivity extends AmeSSActivity {
    public static final /* synthetic */ int a = 0;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        StatusBarUtils.setTransparent(this);
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 1024);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C1297270jko.LIZ().LIZ = null;
        C1297270jko.LIZ().LIZIZ = null;
        C1297270jko.LIZ().LIZJ = null;
        C1297270jko.LIZ().LIZLLL = null;
        C1257830ijC c1257830ijC = C1257830ijC.LIZ;
        c1257830ijC.LIZ().removeAVNationalTaskTips();
        c1257830ijC.LIZ().removeVideoBindMaterial();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com15.due.ChallengeTaskDuetActivity", "com_ss_android_ugc_aweme_commerce_challenge_impl_duet_ChallengeTaskDuetActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com15.due.ChallengeTaskDuetActivity", "com_ss_android_ugc_aweme_commerce_challenge_impl_duet_ChallengeTaskDuetActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = ChallengeTaskDuetActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00e3);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("challenge_task_duet_fragment_tag");
        if (fragmentFindFragmentByTag == null) {
            fragmentFindFragmentByTag = new AmeBaseFragment() { // from class: X.0kQf
                public static final /* synthetic */ int e = 0;
                public Map<Integer, View> c = new LinkedHashMap();
                public C1323250kQi d;

                @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneFullName() {
                    return "com/ss/android/ugc/aweme/commerce_challenge_impl/duet/ChallengeTaskDuetFragment";
                }

                @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneSimpleName() {
                    return "ChallengeTaskDuetFragment";
                }

                @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                public final void onDestroyView() {
                    super.onDestroyView();
                    this.c.clear();
                }

                @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                public final void onDestroy() {
                    CommerceChallengeTaskDuetView commerceChallengeTaskDuetView;
                    super.onDestroy();
                    C1323250kQi c1323250kQi = this.d;
                    if (c1323250kQi != null && (commerceChallengeTaskDuetView = c1323250kQi.LIZIZ) != null) {
                        EventBusWrapper.unregister(commerceChallengeTaskDuetView);
                        if (c1323250kQi.LIZIZ != null) {
                            C1323370kQu.LIZ.release();
                        }
                    }
                }

                @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                public final void onResume() throws NumberFormatException {
                    CommerceChallengeTaskDuetView commerceChallengeTaskDuetView;
                    CommerceChallengeTaskDuetView commerceChallengeTaskDuetView2;
                    super.onResume();
                    C1323250kQi c1323250kQi = this.d;
                    if (c1323250kQi != null && (commerceChallengeTaskDuetView = c1323250kQi.LIZIZ) != null && commerceChallengeTaskDuetView.getVisibility() == 0 && (commerceChallengeTaskDuetView2 = c1323250kQi.LIZIZ) != null) {
                        commerceChallengeTaskDuetView2.LJFF();
                    }
                }

                @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                public final void onPause() {
                    CommerceChallengeTaskDuetView commerceChallengeTaskDuetView;
                    C1323330kQq c1323330kQqLIZIZ;
                    C13ZT c13zt;
                    C13ZT c13zt2;
                    super.onPause();
                    C1323250kQi c1323250kQi = this.d;
                    if (c1323250kQi != null && c1323250kQi.LIZ() && (commerceChallengeTaskDuetView = c1323250kQi.LIZIZ) != null && (c1323330kQqLIZIZ = commerceChallengeTaskDuetView.LIZIZ(commerceChallengeTaskDuetView.o)) != null && (c13zt = c1323330kQqLIZIZ.h) != null && c13zt.LIZIZ() && (c13zt2 = c1323330kQqLIZIZ.h) != null) {
                        c13zt2.pause();
                    }
                }

                @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                public final void onViewCreated(View view, Bundle bundle2) throws Resources.NotFoundException, NumberFormatException {
                    boolean z;
                    CommerceChallengeTaskDuetView commerceChallengeTaskDuetView;
                    boolean zBooleanValue;
                    Intrinsics.checkNotNullParameter(view, "view");
                    super.onViewCreated(view, bundle2);
                    FragmentActivity fragmentActivityRequireActivity = requireActivity();
                    if (this.c == null) {
                        this.c = new LinkedHashMap();
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.c).get(Integer.valueOf(R.id.gne));
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                        View view2 = getView();
                        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.gne)) != null) {
                            this.c.put(Integer.valueOf(R.id.gne), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                        }
                    }
                    C1323250kQi c1323250kQi = new C1323250kQi(fragmentActivityRequireActivity, (ViewStubCompat) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    this.d = c1323250kQi;
                    if (c1323250kQi.LIZ()) {
                        EventBusWrapper.register(c1323250kQi.LIZIZ);
                        CommerceChallengeTaskDuetView commerceChallengeTaskDuetView2 = c1323250kQi.LIZIZ;
                        if (commerceChallengeTaskDuetView2 != null) {
                            commerceChallengeTaskDuetView2.setVisibility(0);
                            commerceChallengeTaskDuetView2.LJFF();
                        }
                        CommerceChallengeTaskDuetView commerceChallengeTaskDuetView3 = c1323250kQi.LIZIZ;
                        if (commerceChallengeTaskDuetView3 != null && commerceChallengeTaskDuetView3.getDataCount() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            DuetModel duetModel = C1297270jko.LIZ().LIZ;
                            if (duetModel == null) {
                                duetModel = new DuetModel();
                            }
                            if (!C619602Nb.LIZ(duetModel.getDuetAwemes()) && (commerceChallengeTaskDuetView = c1323250kQi.LIZIZ) != null) {
                                DuetModel duetModel2 = C1297270jko.LIZ().LIZ;
                                if (duetModel2 == null) {
                                    duetModel2 = new DuetModel();
                                }
                                List<Aweme> duetAwemes = duetModel2.getDuetAwemes();
                                if (duetAwemes != null && !C619602Nb.LIZ(duetAwemes)) {
                                    commerceChallengeTaskDuetView.c = duetModel2;
                                    Boolean canShoot = duetModel2.getCanShoot();
                                    if (canShoot != null) {
                                        zBooleanValue = canShoot.booleanValue();
                                    } else {
                                        zBooleanValue = true;
                                    }
                                    commerceChallengeTaskDuetView.b = zBooleanValue;
                                    String enterFrom = duetModel2.getEnterFrom();
                                    String str = "";
                                    if (enterFrom == null) {
                                        enterFrom = "";
                                    }
                                    commerceChallengeTaskDuetView.d = enterFrom;
                                    String shootWay = duetModel2.getShootWay();
                                    if (shootWay != null) {
                                        str = shootWay;
                                    }
                                    commerceChallengeTaskDuetView.e = str;
                                    commerceChallengeTaskDuetView.f = C1297270jko.LIZ().LIZIZ;
                                    commerceChallengeTaskDuetView.g = C1297270jko.LIZ().LIZJ;
                                    commerceChallengeTaskDuetView.h = C1297270jko.LIZ().LIZLLL;
                                    commerceChallengeTaskDuetView.LIZLLL();
                                    if (commerceChallengeTaskDuetView.getDataCount() != 0) {
                                        C1323230kQg c1323230kQg = commerceChallengeTaskDuetView.l;
                                        if (c1323230kQg != null && !C619602Nb.LIZ(duetAwemes)) {
                                            c1323230kQg.b.addAll(duetAwemes);
                                            c1323230kQg.notifyDataSetChanged();
                                            return;
                                        }
                                        return;
                                    }
                                    ChallengeTaskDuetListViewPager challengeTaskDuetListViewPager = commerceChallengeTaskDuetView.f9123m;
                                    if (challengeTaskDuetListViewPager != null) {
                                        challengeTaskDuetListViewPager.setAdapter(commerceChallengeTaskDuetView.l);
                                    }
                                    C1323230kQg c1323230kQg2 = commerceChallengeTaskDuetView.l;
                                    if (c1323230kQg2 != null && !C619602Nb.LIZ(duetAwemes)) {
                                        c1323230kQg2.b.clear();
                                        c1323230kQg2.b.addAll(duetAwemes);
                                        c1323230kQg2.notifyDataSetChanged();
                                    }
                                    if (commerceChallengeTaskDuetView.LIZ(R.id.e9e) == null || C619602Nb.LIZ(duetAwemes)) {
                                        return;
                                    }
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("1/");
                                    sb.append(duetAwemes.size());
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb));
                                    spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(commerceChallengeTaskDuetView.getContext().getResources(), R.color.ConstTextInverse)), 0, 1, 17);
                                    spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(commerceChallengeTaskDuetView.getContext().getResources(), R.color.__res_0x7f0609c3)), 1, spannableStringBuilder.length(), 17);
                                    ((TextView) commerceChallengeTaskDuetView.LIZ(R.id.e9e)).setText(spannableStringBuilder);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        CommerceChallengeTaskDuetView commerceChallengeTaskDuetView4 = c1323250kQi.LIZIZ;
                        if (commerceChallengeTaskDuetView4 == null) {
                            return;
                        }
                        commerceChallengeTaskDuetView4.LIZ(R.id.e2__res_0x7f0a24fe).setVisibility(0);
                        commerceChallengeTaskDuetView4.LIZ(R.id._0me_res_0x7f0aad5a).setVisibility(0);
                        commerceChallengeTaskDuetView4.LIZ(R.id.e9e).setVisibility(0);
                        ChallengeTaskDuetListViewPager challengeTaskDuetListViewPager2 = commerceChallengeTaskDuetView4.f9123m;
                        if (challengeTaskDuetListViewPager2 == null) {
                            return;
                        }
                        challengeTaskDuetListViewPager2.setNoScroll(false);
                    }
                }

                @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
                public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle2) {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0723, viewGroup, false);
                }
            };
        }
        fragmentFindFragmentByTag.setUserVisibleHint(true);
        fragmentTransactionBeginTransaction.replace(R.id.container, fragmentFindFragmentByTag, "challenge_task_duet_fragment_tag");
        fragmentTransactionBeginTransaction.commit();
        DuetModel duetModel = C1297270jko.LIZ().LIZ;
        if (duetModel == null) {
            duetModel = new DuetModel();
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (!TextUtils.isEmpty(duetModel.getCid())) {
            eventMapBuilderNewBuilder.appendParam("tag_id", duetModel.getCid());
        }
        if (!TextUtils.isEmpty(duetModel.getTaskId())) {
            eventMapBuilderNewBuilder.appendParam("task_id", duetModel.getTaskId());
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", duetModel.getEnterFrom());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dm_duet_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce_challenge_impl.duet.ChallengeTaskDuetActivity", "com.ss.android.ugc.aweme.commerce_challenge_impl.duet.ChallengeTaskDuetActivity", "mob", "()V", "0");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ChallengeTaskDuetActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
