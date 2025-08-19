package com.ss.android.ugc.aweme.profile.ui.core;

import X.AbstractC21633419ej;
import X.AbstractC21647719h2;
import X.AnonymousClass0194;
import X.C08CP;
import X.C098S;
import X.C0FWQ;
import X.C0GZK;
import X.C0L1H;
import X.C0VQM;
import X.C0VQN;
import X.C0VVM;
import X.C0W3G;
import X.C0W5M;
import X.C0W5X;
import X.C1050920dLT;
import X.C108N;
import X.C10TZ;
import X.C1257590iio;
import X.C1289590jYQ;
import X.C1289670jYY;
import X.C1384360m1H;
import X.C1388390m7m;
import X.C13Q2;
import X.C1672530tW4;
import X.C1697090u9g;
import X.C16EO;
import X.C18NZ;
import X.C19287610Rb;
import X.C19288510Rk;
import X.C19290610Sf;
import X.C19290810Sh;
import X.C19293210Tf;
import X.C19293310Tg;
import X.C19295010Tx;
import X.C19295510Uc;
import X.C19305310Xw;
import X.C19347610fv;
import X.C19347810fx;
import X.C19347910fy;
import X.C19348010fz;
import X.C19348110g0;
import X.C19348310g2;
import X.C19348410g3;
import X.C19353510gs;
import X.C19353610gt;
import X.C19361010i5;
import X.C19361110i6;
import X.C19361910iE;
import X.C19386010m7;
import X.C19398610o9;
import X.C1D09;
import X.C1IMO;
import X.C20210913vs;
import X.C2263631Dc6;
import X.C2265801Dfb;
import X.C2397761Imx;
import X.C296270Bcc;
import X.C3148013v;
import X.C556160Lkp;
import X.C809890Vj6;
import X.C809910Vj8;
import X.C815490Vs8;
import X.C818910Vxe;
import X.C819420VyT;
import X.C820960W2h;
import X.C854900XYv;
import X.C880910YaM;
import X.C895903Vi;
import X.C985403mT;
import X.InterfaceC20123613hn;
import Y.AContinuationS683S0100000_38;
import Y.AObjectS166S0100000_29;
import Y.AObjectS175S0100000_38;
import Y.AObserverS399S0200000_38;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmPage;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.android.btm.api.viewpager.BtmViewPagerUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.analysis.Analysis;
import com.ss.android.ugc.aweme.api.IHomepageService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.experiment.ProfileMainSelfRequestOpt;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.LocalBasicUserService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.storage.util.SceneType;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2;
import com.ss.android.ugc.aweme.profile.experiment.FollowCountFix;
import com.ss.android.ugc.aweme.profile.model.BannedToastModel;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.notice.MultiAccountNoticeKeva;
import com.ss.android.ugc.aweme.profile.notice.MultiAccountNoticeViewModel;
import com.ss.android.ugc.aweme.profile.panda.PandaProfileMyPager;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.ui.AwemeListFragment;
import com.ss.android.ugc.aweme.profile.util.ProfileSchemaKey;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileViewModel;
import com.ss.android.ugc.aweme.recentdelete.RestoreWorkType;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.IMainService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.social.relation.privatetab.timedrequest.PrivateTabDataTimedRequestManager;
import com.ss.android.ugc.aweme.social.utils.PrivateAwemeCountManager;
import com.ss.android.ugc.aweme.swipe.ISwipeBackListener;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.utils.permission.AwemePermissionUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

@BtmPage("a1128.b6207")
/* loaded from: classes33.dex */
public final class MyPandaFragment extends BasePandaFragment implements C0W3G, C0W5M {
    public final Lazy A;
    public boolean B;
    public boolean C;
    public String D;
    public long E;
    public String F;
    public int G;
    public int H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f11911J;
    public boolean K;
    public final MyPandaFragment$accountUserChangeListener$1 L;
    public boolean M;
    public final C19348010fz N;
    public final String q = "MyPandaFragment";
    public final boolean r;
    public final String s;

    /* renamed from: t, reason: collision with root package name */
    public final int f11912t;
    public final int u;
    public boolean v;
    public final Lazy w;
    public boolean x;
    public final Lazy y;
    public final IMainService z;

    @Override // com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/ui/core/MyPandaFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MyPandaFragment";
    }

    @Override // X.C0W5M
    public final void onFailed(Exception exc) {
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment
    public final boolean wV() {
        return this.r;
    }

    static {
        BtmSDK.INSTANCE.registerPageClass(MyPandaFragment.class, "a1128.b6207", true);
    }

    public final User FV() {
        return AccountProxyService.userService().getCurUser();
    }

    public final C19347610fv GV() {
        return (C19347610fv) this.y.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.analysis.AnalysisProvider
    public final Analysis getAnalysis() {
        Analysis analysis = new Analysis();
        analysis.setLabelName("personal_homepage");
        return analysis;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        xV("onDestroy");
        ComplianceServiceProvider.businessService().removePersonalRecommendStatusListener(this.N);
        C19290810Sh c19290810ShLIZIZ = C19287610Rb.LIZIZ(this);
        if (c19290810ShLIZIZ != null) {
            c19290810ShLIZIZ.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        if (ProfileMainSelfRequestOpt.LIZ()) {
            C19386010m7 c19386010m7 = C19347910fy.LIZ;
            c19386010m7.LIZIZ.LIZJ(c19386010m7.LIZ);
        }
        AccountProxyService.userService().removeUserChangeListener(this.L);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        if (this.v && isVisible()) {
            FamiliarTabService.INSTANCE.getSocialSceneService().enterSocialScene("personal_homepage", 1);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        xV("onStop");
        if (isVisible() && this.v) {
            FamiliarTabService.INSTANCE.getSocialSceneService().exitSocialScene("personal_homepage", 1);
        }
    }

    public final User EV() {
        int iLJJIIZ;
        Intent intent;
        String stringExtra;
        Integer intOrNull;
        C19361110i6 c19361110i6LIZ = C19293210Tf.LIZ(this, true);
        c19361110i6LIZ.LJIILIIL();
        User curUser = AccountProxyService.userService().getCurUser();
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null && (stringExtra = intent.getStringExtra(ProfileSchemaKey.TARGET_LANDING_TAB.getKeyStr())) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(stringExtra)) != null) {
            iLJJIIZ = intOrNull.intValue();
        } else {
            iLJJIIZ = C19295010Tx.LJJIIZ(curUser);
        }
        c19361110i6LIZ.LJIIIZ(iLJJIIZ);
        return curUser;
    }

    public final void IV() {
        String str;
        if (this.E > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.E;
            if (jCurrentTimeMillis > 0) {
                User userFV = FV();
                AbstractC21647719h2 abstractC21647719h2 = (AbstractC21647719h2) this.w.getValue();
                if (abstractC21647719h2 != null) {
                    str = abstractC21647719h2.v;
                } else {
                    str = null;
                }
                C19305310Xw.LIZJ(userFV, "", str, "", "", jCurrentTimeMillis);
            }
            this.E = -1L;
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        C19353610gt.LIZIZ("personal_homepage");
        String strLIZJ = C1289590jYQ.LIZJ("personal_homepage");
        FpsMonitorFactory.Companion.getClass();
        FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ(strLIZJ);
        if (fpsMonitorLIZ != null) {
            fpsMonitorLIZ.stop();
        }
        GV().b.setValue(Boolean.FALSE);
        IV();
        ((AnalysisStayTimeFragmentComponent) this.I.getValue()).onPause();
    }

    public final void refreshData() {
        if (!isViewValid()) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(getActivity())) {
            if (!((Boolean) C3148013v.LIZ.getValue()).booleanValue()) {
                DmtToast.makeNegativeToast(getActivity(), R.string.network_unavailable).show();
            }
        } else {
            KV("MyProfileFragment_refreshData");
            this.x = false;
            PandaLog.LIZ(this.q);
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment$accountUserChangeListener$1] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.10fz] */
    public MyPandaFragment() {
        C1257590iio.LIZ("my_profile_newinstance");
        this.r = true;
        this.s = "https://aweme.snssdk.com/falcon/douyin/user_banned_appeal/?hide_nav_bar=1&appeal_type=6&enter_from=ban_dialog_level2or3";
        this.f11912t = -1;
        this.u = 1;
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 637));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 630));
        this.z = MainServiceImpl.createIMainServicebyMonsterPlugin(false);
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 636));
        this.D = "";
        this.E = -1L;
        this.F = "";
        this.G = -1;
        this.H = -1;
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 660));
        this.f11911J = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 629));
        this.L = new IAccountUserService.IAccountUserChangeListener() { // from class: com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment$accountUserChangeListener$1
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "MyPandaFragment";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                View view = this.a.getView();
                final ALambdaS563S0200000_38 aLambdaS563S0200000_38 = new ALambdaS563S0200000_38(this.a, newUser, 91);
                long jLIZ = AnonymousClass0194.LIZIZ.LIZ();
                if (jLIZ > 0 && view != null) {
                    TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0JbM
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            aLambdaS563S0200000_38.invoke();
                        }
                    }, jLIZ);
                } else {
                    aLambdaS563S0200000_38.invoke();
                }
            }
        };
        this.N = new C18NZ() { // from class: X.10fz
            @Override // X.C18NZ
            public final void LJJLL(boolean z) {
                this.a.x = true;
            }
        };
    }

    public final void JV() {
        String str;
        boolean z;
        String str2;
        String str3;
        Intent intent;
        Intent intent2;
        if (!TextUtils.isEmpty(uV())) {
            AbstractC21647719h2 abstractC21647719h2 = (AbstractC21647719h2) this.w.getValue();
            if (abstractC21647719h2 != null) {
                str = abstractC21647719h2.v;
            } else {
                str = null;
            }
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                FragmentActivity activity = getActivity();
                if (activity == null || (intent = activity.getIntent()) == null || !intent.hasExtra("switch_account_to_profile")) {
                    str = "";
                } else {
                    FragmentActivity activity2 = getActivity();
                    if (activity2 != null && (intent2 = activity2.getIntent()) != null) {
                        intent2.removeExtra("switch_account_to_profile");
                    }
                    str = "switch_account";
                }
            }
            IHomepageService iHomepageServiceLJII = HomepageCommonService.LJII();
            if (!iHomepageServiceLJII.LJIIZILJ()) {
                str2 = "";
            } else {
                str2 = "others";
            }
            if (!StringUtilsKt.isNonNullOrEmpty(str2)) {
                str3 = "";
            } else if (iHomepageServiceLJII.LJIILIIL()) {
                str3 = "number_dot";
            } else {
                str3 = "normal_dot";
            }
            boolean zLIZIZ = MuteModeService.LIZIZ.LIZIZ();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("tab_name", uV());
            eventMapBuilderNewBuilder.appendParam("notice_type", str2);
            eventMapBuilderNewBuilder.appendParam("dot_type", str3);
            eventMapBuilderNewBuilder.appendParam("network_speed", Double.valueOf(C13Q2.LIZ().LIZ));
            eventMapBuilderNewBuilder.appendParam("network_speed_timestamp", C13Q2.LIZ().LIZIZ);
            eventMapBuilderNewBuilder.appendParam("network_status", TTNetInit.getEffectiveConnectionType());
            eventMapBuilderNewBuilder.appendParam("is_silence_mode", String.valueOf(zLIZIZ ? 1 : 0));
            if (!Intrinsics.areEqual(this.n.LJIIJ, "click_edit_photo_bubble") && !Intrinsics.areEqual(this.n.LJIIJ, "click_message_notice_bar") && !Intrinsics.areEqual(this.n.LJIIJ, "click_message_push")) {
                if (Intrinsics.areEqual(str, "message")) {
                    eventMapBuilderNewBuilder.appendParam("enter_method", "click_tab_bar");
                } else if (Intrinsics.areEqual(str, "homepage_hot")) {
                    eventMapBuilderNewBuilder.appendParam("enter_method", "click");
                }
            } else {
                eventMapBuilderNewBuilder.appendParam("enter_method", this.n.LJIIJ);
                C19290610Sf c19290610Sf = this.n;
                c19290610Sf.getClass();
                c19290610Sf.LJIIJ = "";
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_homepage", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment", "com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment", "mobEnterPersonalEvent", "()V", "0");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        String str;
        Intent intent;
        ?? stringExtra;
        Intent intent2;
        C19361010i5 c19361010i5 = C19348110g0.LIZ;
        if (c19361010i5 != null) {
            c19361010i5.LIZ.LIZ(null, "event_panda_fragment_onresume_begin");
        }
        super.onResume();
        xV("onResume");
        if (this.v) {
            C20210913vs.LIZIZ(PageSessionHandleDelay.DEFAULT);
            if (this.x) {
                PandaLog.LIZLLL(this.q, "refreshData onResume");
                refreshData();
            } else {
                User userEV = EV();
                if (userEV != null) {
                    userEV.setCacheForProfile(true);
                    C10TZ c10tz = this.f;
                    if (c10tz != null) {
                        c10tz.LJJIFFI(userEV);
                    }
                }
            }
            SceneType sceneType = SceneType.FOLLOWER_LIST;
            if (C19353510gs.LIZIZ(sceneType) && !this.C) {
                this.C = true;
                LocalBasicUserService.INSTANCE.fetchAndUpdateDb(sceneType, 1);
            }
            GV().b.setValue(Boolean.TRUE);
            ProfileViewModel profileViewModel = this.k;
            if (profileViewModel != null) {
                profileViewModel.fl1();
            }
            this.E = System.currentTimeMillis();
            User userFV = FV();
            AbstractC21647719h2 abstractC21647719h2 = (AbstractC21647719h2) this.w.getValue();
            if (abstractC21647719h2 != null) {
                str = abstractC21647719h2.v;
            } else {
                str = null;
            }
            C19305310Xw.LIZIZ(userFV, "", str, "", "");
            if (this.M) {
                JV();
                this.M = false;
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            FragmentActivity activity = getActivity();
            if (activity != null && (intent = activity.getIntent()) != null && (stringExtra = intent.getStringExtra("original_url")) != 0) {
                objectRef.element = stringExtra;
                FragmentActivity activity2 = getActivity();
                if (activity2 != null && (intent2 = activity2.getIntent()) != null) {
                    intent2.removeExtra("original_url");
                }
                BV(new ALambdaS511S0200000_38(this, (MyPandaFragment) objectRef, (Ref.ObjectRef<String>) 125));
                C19288510Rk.LIZ(this, this.n);
            }
            C1289670jYY.LJ = -1;
        } else if (this.x) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            if (((Boolean) callScope.getCallResult().value).booleanValue()) {
                refreshData();
            }
        }
        ((AnalysisStayTimeFragmentComponent) this.I.getValue()).onResume();
        C19361010i5 c19361010i52 = C19348110g0.LIZ;
        if (c19361010i52 != null) {
            c19361010i52.LIZ.LIZ(null, "event_panda_fragment_onresume_end");
        }
    }

    public final void onBlockUserEvent(C1050920dLT c1050920dLT) {
        PandaLog.LIZ(this.q);
        if (c1050920dLT.LIZJ == 1) {
            this.x = true;
        }
    }

    @Subscribe
    public final void onUpdateUserSuccessEvent(C0L1H c0l1h) {
        AccountProxyService.userService().queryUser("MyProfileFragment_UpdateUserSuccess");
    }

    @Override // X.C0W3G
    public final void WO0(Exception exc) {
        C19353610gt.LIZIZ("personal_homepage");
        C19293210Tf.LIZ(this, true).LJIIIIZZ(exc);
        C19361010i5 c19361010i5 = C19348110g0.LIZ;
        if (c19361010i5 != null) {
            c19361010i5.LJ(exc);
        }
    }

    @Subscribe
    public final void onAntiCrawlerEvent(C2263631Dc6 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/aweme/v1/user/profile/self/", false, 2, (Object) null)) {
            EventBusWrapper.cancelEventDelivery(event);
            refreshData();
        }
    }

    @Subscribe
    public final void onCampusCardGuideDialogShownEvent(C1388390m7m event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!SchoolService.INSTANCE.LIZLLL().LIZ()) {
            return;
        }
        this.x = true;
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onDetailSwipeBackEvent(C880910YaM event) {
        User userFV;
        C10TZ c10tz;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == ISwipeBackListener.SwipeState.DRAGGING.ordinal() && (userFV = FV()) != null && (c10tz = this.f) != null) {
            c10tz.LJJIFFI(userFV);
        }
    }

    @Subscribe(threadMode = ThreadMode.POSTING)
    public final void onMusicCardEntrySettingChange(C820960W2h c820960W2h) {
        if (c820960W2h == null) {
            return;
        }
        Integer num = c820960W2h.LIZ;
        if (num != null && num.intValue() == 1) {
            refreshData();
        } else {
            this.x = true;
        }
    }

    @Subscribe
    public final void onSchoolDailyOpen(C296270Bcc c296270Bcc) {
        if (!SchoolService.INSTANCE.LIZLLL().LIZ()) {
            return;
        }
        this.x = true;
    }

    public final void MV(User user) {
        ProfileViewModel profileViewModelLJIILL;
        if (!isViewValid()) {
            return;
        }
        user.setCacheForProfile(false);
        C10TZ c10tz = this.f;
        if (c10tz != null && (profileViewModelLJIILL = c10tz.LJIILL()) != null) {
            profileViewModelLJIILL.ol1(user);
        }
        if (this.B) {
            this.B = false;
            return;
        }
        C10TZ c10tz2 = this.f;
        if (c10tz2 != null) {
            c10tz2.LJJIFFI(user);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAccountSwitchEvent(C0VQN c0vqn) {
        if (c0vqn != null && C0VVM.LIZ()) {
            this.A.getValue().getClass();
            Lazy lazy = MultiAccountNoticeKeva.LIZ;
            ((Keva) MultiAccountNoticeKeva.LIZ.getValue()).storeLong("last_request_time", 0L);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment, androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        String str;
        super.onHiddenChanged(z);
        ((AnalysisStayTimeFragmentComponent) this.I.getValue()).LIZIZ(!z);
        if (z) {
            IV();
            zV();
            return;
        }
        this.l = System.currentTimeMillis();
        this.E = System.currentTimeMillis();
        User userFV = FV();
        AbstractC21647719h2 abstractC21647719h2 = (AbstractC21647719h2) this.w.getValue();
        if (abstractC21647719h2 != null) {
            str = abstractC21647719h2.v;
        } else {
            str = null;
        }
        C19305310Xw.LIZIZ(userFV, "", str, "", "");
    }

    @Subscribe
    public final void onSaveUserDataEvent(C819420VyT c819420VyT) {
        Boolean value = GV().b.getValue();
        if (value != null && value.booleanValue()) {
            PandaLog.LIZLLL(this.q, "refreshData onSaveUserDataEvent");
            refreshData();
        } else {
            this.x = true;
        }
    }

    @Override // X.C0W5M
    public final void onSuccess(PushSettings pushSettings) {
        C10TZ c10tz;
        ProfileViewModel profileViewModelLJIILL;
        if (pushSettings == null) {
            ALog.d("Tools-Client.album.ec", "[MyPandaFragment onSuccess] pushSettings is null");
            return;
        }
        if (pushSettings.LLD() == 1 && (c10tz = this.f) != null && (profileViewModelLJIILL = c10tz.LJIILL()) != null) {
            profileViewModelLJIILL.bl1(pushSettings.LLF());
        }
        ALog.d("Tools-Client.album.ec", "[MyPandaFragment onSuccess] register IExternalService initializer for sync cloudalbum status");
        IExternalService.Companion.runOnReady(new ALambdaS896S0100000_12(pushSettings, 728));
    }

    @Subscribe
    public final void onUpdateUserTabSuccessEvent(C19348310g2 c19348310g2) {
        String uid;
        if (c19348310g2 == null) {
            return;
        }
        String uid2 = c19348310g2.LIZ.getUid();
        User userFV = FV();
        if (userFV != null) {
            uid = userFV.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(uid2, uid)) {
            MV(c19348310g2.LIZ);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMsgFromRnAndH5(C895903Vi broadCastEvent) {
        String curUserId;
        String strLJJIJL;
        boolean z;
        Intrinsics.checkNotNullParameter(broadCastEvent, "broadCastEvent");
        JSONObject jSONObject = broadCastEvent.LIZIZ;
        if (jSONObject != null && TextUtils.equals(jSONObject.optString("eventName"), "mp_refresh_profile_page")) {
            JSONObject jSONObjectOptJSONObject = broadCastEvent.LIZIZ.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                curUserId = jSONObjectOptJSONObject.optString("userId");
            } else {
                curUserId = null;
            }
            if (TextUtils.isEmpty(curUserId)) {
                curUserId = AccountProxyService.userService().getCurUserId();
            }
            if (TextUtils.isEmpty(C16EO.LJJIJL(FV()))) {
                strLJJIJL = AccountProxyService.userService().getCurUserId();
                Intrinsics.checkNotNull(strLJJIJL);
            } else {
                strLJJIJL = C16EO.LJJIJL(FV());
                Intrinsics.checkNotNull(strLJJIJL);
            }
            if (TextUtils.equals(curUserId, strLJJIJL)) {
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optBoolean("only_refresh_user_data")) {
                    z = true;
                } else {
                    z = false;
                }
                this.B = z;
                KV("MyProfileFragment_onMsgFromRnAndH5");
            }
        }
    }

    @Subscribe
    public final void onPrivateModelEvent(C1672530tW4 privateModelEvent) {
        Intrinsics.checkNotNullParameter(privateModelEvent, "privateModelEvent");
        Aweme aweme = privateModelEvent.LIZIZ;
        if (aweme == null) {
            return;
        }
        String aid = aweme.getAid();
        if (aid != null && !C1D09.LIZIZ.LIZ().LJIIIIZZ(aweme)) {
            if (privateModelEvent.LJFF == 1 && !PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                PrivateAwemeCountManager.LIZ(aid);
                PrivateAwemeCountManager.LJII(true);
            } else if (privateModelEvent.LJFF != 1 && PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                PrivateAwemeCountManager.LIZLLL(aid);
                PrivateAwemeCountManager.LJII(true);
            }
        }
        if (!C815490Vs8.LIZIZ() || !this.z.isMainPage(getActivity())) {
            return;
        }
        aweme.getStatus();
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.LIZ(aweme)) {
            C108N.LIZJ(-1);
            HV(this.u, aweme);
        } else {
            if (privateModelEvent.LJFF != 1 || privacyPermissionService.LIZ(aweme)) {
                return;
            }
            C108N.LIZJ(1);
            HV(this.f11912t, aweme);
        }
    }

    @Subscribe
    public final void onRecentDeleteRestoreEvent(C0FWQ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        long j = event.LIZ;
        if (j > 0) {
            C108N.LJFF(j);
        }
        if (!event.LIZJ) {
            int i = 0;
            for (Object obj : event.LIZIZ) {
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (((Number) obj).intValue() == RestoreWorkType.PRIVATE.getValue()) {
                    if (i <= -1) {
                        return;
                    }
                } else {
                    i++;
                }
            }
            return;
        }
        PrivateAwemeCountManager.LJII(true);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        IEntertainApiMobService iEntertainApiMobService;
        super.setUserVisibleHint(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUserVisibleHint-");
        sb.append(z);
        xV(StringBuilderCache.release(sb));
        this.v = z;
        BtmViewPagerUtils btmViewPagerUtils = BtmViewPagerUtils.INSTANCE;
        PageShowParams pageShowParams = new PageShowParams();
        pageShowParams.setReuse(true);
        btmViewPagerUtils.setUserVisibleHint(this, z, pageShowParams);
        if (z) {
            PrivateAwemeCountManager.LJII(true);
        }
        C10TZ c10tz = this.f;
        if (c10tz != null) {
            c10tz.LJJIIZI(z);
        }
        if (z) {
            if (getView() == null) {
                this.M = true;
            } else {
                JV();
            }
            C2265801Dfb.LIZ("my_profile");
            refreshData();
            PrivateTabDataTimedRequestManager.LIZ();
            C10TZ c10tz2 = this.f;
            if (c10tz2 != null && c10tz2.LJJI()) {
                ServiceManager serviceManager = ServiceManager.get();
                if (serviceManager != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null) {
                    iEntertainApiMobService.LJJIIZ();
                    return;
                }
                return;
            }
            C1697090u9g.LJFF("personal_homepage");
            return;
        }
        EnterpriseServiceImpl.LJJJJLL().LJJIJIL();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void KV(java.lang.String r15) {
        /*
            r14 = this;
            r5 = 1
            X.10i6 r0 = X.C19293210Tf.LIZ(r14, r5)
            r0.LJIILIIL()
            X.10i5 r0 = X.C19348110g0.LIZ
            r11 = 0
            if (r0 == 0) goto L10
            r0.LJIIIIZZ(r11)
        L10:
            X.0GAx r2 = new X.0GAx
            r10 = r15
            r2.<init>(r10)
            java.util.Map<java.lang.String, java.lang.String> r3 = r2.LIZIZ
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r6 = r0.getCurSecUserId()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r7 = r0.getCurUserId()
            int r0 = r14.G
            r4 = -1
            if (r0 == r4) goto L93
            int r0 = r14.H
            if (r0 == r4) goto L93
            java.lang.String r1 = r14.F
            java.lang.String r0 = "music_detail"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L74
            r8 = 1
        L3c:
            int r0 = r14.G
            if (r0 == r4) goto L72
            int r0 = r14.H
            if (r0 == r4) goto L72
            int r9 = r14.H
        L46:
            r12 = 0
            r13 = 960(0x3c0, float:1.345E-42)
            java.util.Map r0 = X.C19384610lt.LIZJ(r6, r7, r8, r9, r10, r11, r12, r13)
            r3.putAll(r0)
            boolean r0 = X.C19274310Ly.LIZ()
            if (r0 == 0) goto L65
            java.util.Map<java.lang.String, java.lang.String> r3 = r2.LIZIZ
            int r0 = X.C19274310Ly.LIZIZ()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "collection_tab_to_cards"
            r3.put(r0, r1)
        L65:
            com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi r3 = com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi.MyUser
            kotlin.jvm.internal.ALambdaS135S1100000_9 r1 = new kotlin.jvm.internal.ALambdaS135S1100000_9
            r0 = 13
            r1.<init>(r14, r10, r0)
            com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt.LIZ(r2, r3, r1)
            return
        L72:
            r9 = -1
            goto L46
        L74:
            java.lang.String r1 = r14.F
            java.lang.String r0 = "prop_page"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            r8 = 3
            if (r0 != 0) goto L3c
            int r1 = r14.G
            r0 = 2
            if (r1 != r0) goto L86
            r8 = 2
            goto L3c
        L86:
            if (r1 != r8) goto L8a
            r8 = 4
            goto L3c
        L8a:
            if (r1 != r5) goto L8e
            r8 = 6
            goto L3c
        L8e:
            r8 = 8
            if (r1 != r8) goto L93
            goto L3c
        L93:
            r8 = 0
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment.KV(java.lang.String):void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAccountDeleteEvent(C0VQM c0vqm) {
        if (c0vqm != null) {
            MultiAccountNoticeViewModel multiAccountNoticeViewModel = (MultiAccountNoticeViewModel) this.A.getValue();
            String mUid = c0vqm.LIZ;
            Intrinsics.checkNotNullExpressionValue(mUid, "mUid");
            multiAccountNoticeViewModel.getClass();
            ((ArrayList) multiAccountNoticeViewModel.g).remove(mUid);
            multiAccountNoticeViewModel.a.remove(mUid);
            if (MultiAccountNoticeKeva.LIZ().getBoolean("should_show_notice", true)) {
                MutableLiveData<Integer> mutableLiveData = multiAccountNoticeViewModel.b;
                Collection collectionValues = ((LinkedHashMap) multiAccountNoticeViewModel.a).values();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((Number) ((Triple) it.next()).getThird()).intValue()));
                }
                mutableLiveData.setValue(Integer.valueOf(CollectionsKt___CollectionsKt.sumOfInt(arrayList)));
            } else if (multiAccountNoticeViewModel.a.size() < 2) {
                multiAccountNoticeViewModel.b.setValue(0);
            }
            Object value = this.A.getValue();
            Intrinsics.checkNotNullExpressionValue(c0vqm.LIZ, "mUid");
            value.getClass();
            Lazy lazy = MultiAccountNoticeKeva.LIZ;
            ((Keva) MultiAccountNoticeKeva.LIZ.getValue()).storeLong("last_request_time", 0L);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFollowStatusUpdate(FollowStatus followStatus) throws Throwable {
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        if (getParentFragment() instanceof ProfilePageFragmentV2) {
            return;
        }
        if (!AccountProxyService.userService().isLogin() && TextUtils.equals(followStatus.getUserId(), AccountProxyService.userService().getCurUserId())) {
            return;
        }
        String str = this.q;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFollowStatusUpdate, uid is ");
        sb.append(followStatus.getUserId());
        sb.append(", status is ");
        sb.append(followStatus.getFollowStatus());
        StringBuilderCache.release(sb);
        PandaLog.LIZ(str);
        User userFV = FV();
        if (C854900XYv.LIZ(userFV) && (userFV.countStatus & 1) > 0) {
            PandaLog.LIZ(this.q);
            return;
        }
        if (((Number) FollowCountFix.LIZ.getValue()).intValue() == 1) {
            ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38(followStatus, 632);
            if (!Intrinsics.areEqual(C19348410g3.LIZ, followStatus)) {
                aLambdaS869S0100000_38.invoke();
                C19348410g3.LIZ = followStatus;
                return;
            }
            return;
        }
        int iLIZ = C19347810fx.LIZ(AccountProxyService.userService().getCurUser().getFollowingCount(), followStatus);
        User curUser = AccountProxyService.userService().getCurUser();
        curUser.setFollowingCount(iLIZ);
        AccountProxyService.userService().updateCurUser(curUser, "profile_edit");
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) throws JSONException {
        String string;
        Bundle arguments;
        String secUid;
        String uid;
        String string2;
        String str = "";
        if (ProfileMainSelfRequestOpt.LIZ() && bundle == null) {
            C19386010m7 c19386010m7 = C19347910fy.LIZ;
            User userFV = FV();
            if (userFV != null) {
                secUid = userFV.getSecUid();
            } else {
                secUid = null;
            }
            User userFV2 = FV();
            if (userFV2 != null) {
                uid = userFV2.getUid();
            } else {
                uid = null;
            }
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                string2 = arguments2.getString("enter_from", "");
            } else {
                string2 = null;
            }
            C19347910fy.LIZ.LJ(20, secUid, uid, string2);
        }
        C19361010i5 c19361010i5 = C19348110g0.LIZ;
        if (c19361010i5 != null) {
            c19361010i5.LIZ.LIZ(null, "event_panda_fragment_oncreate_begin");
        }
        super.onCreate(bundle);
        C1IMO c1imo = C818910Vxe.LIZ;
        Integer cache = c1imo.LIZLLL().getCache();
        if (cache.intValue() <= 3) {
            c1imo.LIZLLL().LIZLLL(Integer.valueOf(cache.intValue() + 1), false);
        }
        InterfaceC20123613hn interfaceC20123613hnLIZLLL = C19353610gt.LIZLLL(C985403mT.LIZ("personal_homepage"), "personal_homepage");
        if (!(!Intrinsics.areEqual("from_main", this.h))) {
            Intrinsics.checkNotNull(interfaceC20123613hnLIZLLL);
            interfaceC20123613hnLIZLLL.LIZJ(1, "is_bottom_tab");
        }
        String strLIZJ = C1289590jYQ.LIZJ("personal_homepage");
        FpsMonitorFactory.Companion.getClass();
        FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ(strLIZJ);
        if (fpsMonitorLIZ != null) {
            fpsMonitorLIZ.LIZ(1, "first");
        }
        AccountProxyService.userService().addUserChangeListener(this.L);
        if (getArguments() != null) {
            Bundle arguments3 = getArguments();
            if (arguments3 == null || (string = arguments3.getString("enter_from")) == null) {
                string = "";
            }
            if (!TextUtils.isEmpty(string) || ((arguments = getArguments()) != null && (string = arguments.getString("from")) != null)) {
                str = string;
            }
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if ((activity instanceof IMainActivity) && C19293310Tg.LIZIZ <= 0 && C19293310Tg.LIZ > 0) {
                C19293310Tg.LIZIZ = System.currentTimeMillis() - C19293310Tg.LIZ;
            }
            C19361110i6 c19361110i6LIZ = C19293210Tf.LIZ(this, true);
            String simpleName = activity.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            c19361110i6LIZ.LIZ(simpleName, str);
            C19398610o9 c19398610o9LIZIZ = C19361910iE.LIZIZ(activity, this.r);
            String simpleName2 = activity.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
            c19398610o9LIZIZ.LIZJ(simpleName2, str);
        }
        PrivateAwemeCountManager.LJII(true);
        ComplianceServiceProvider.businessService().addPersonalRecommendStatusListener(this.N);
        C19361010i5 c19361010i52 = C19348110g0.LIZ;
        if (c19361010i52 != null) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                String simpleName3 = activity2.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName3, "getSimpleName(...)");
                c19361010i52.LIZLLL.put("current_page", simpleName3);
            }
            c19361010i52.LIZLLL.put("enter_from", str);
            c19361010i52.LIZ.LIZ(null, "event_panda_fragment_oncreate_end");
        }
    }

    @Override // X.C0W3G
    public final void tm(User user) {
        C19290610Sf c19290610SfLJIILIIL;
        if (this.B) {
            this.B = false;
            return;
        }
        if (getActivity() == null || user == null) {
            return;
        }
        C19293210Tf.LIZ(this, true).LJIIIZ(C19295010Tx.LJJIIZ(user));
        C19361010i5 c19361010i5 = C19348110g0.LIZ;
        if (c19361010i5 != null) {
            c19361010i5.LJFF(C19295010Tx.LJJIIZ(user), false);
        }
        C10TZ c10tz = this.f;
        if (c10tz != null && (c19290610SfLJIILIIL = c10tz.LJIILIIL()) != null) {
            c19290610SfLJIILIIL.LJIIIIZZ = user;
        }
        if (C854900XYv.LIZ(user)) {
            if ((user.countStatus & 1) == 0) {
                String uid = user.getUid();
                int followingCount = user.getFollowingCount();
                Keva keva = C809910Vj8.LIZ;
                Intrinsics.checkNotNullParameter(uid, "uid");
                Keva keva2 = C809910Vj8.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(uid);
                sb.append("_following_count");
                keva2.storeInt(StringBuilderCache.release(sb), followingCount);
                String uid2 = user.getUid();
                int followerCount = user.getFollowerCount();
                Intrinsics.checkNotNullParameter(uid2, "uid");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(uid2);
                sb2.append("_follower_count");
                keva2.storeInt(StringBuilderCache.release(sb2), followerCount);
            }
            if ((user.countStatus & 2) == 0) {
                String uid3 = user.getUid();
                int fansCount = user.getFansCount();
                Keva keva3 = C809910Vj8.LIZ;
                Intrinsics.checkNotNullParameter(uid3, "uid");
                Keva keva4 = C809910Vj8.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(uid3);
                sb3.append("_mplatform_follower_count");
                keva4.storeInt(StringBuilderCache.release(sb3), fansCount);
            }
            if ((user.countStatus & 4) == 0) {
                String uid4 = user.getUid();
                int friendCount = user.getFriendCount();
                Keva keva5 = C809910Vj8.LIZ;
                Intrinsics.checkNotNullParameter(uid4, "uid");
                Keva keva6 = C809910Vj8.LIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(uid4);
                sb4.append("_friend_count");
                keva6.storeInt(StringBuilderCache.release(sb4), friendCount);
            }
            String uid5 = user.getUid();
            int i = user.newVisitorCount;
            Keva keva7 = C809910Vj8.LIZ;
            Intrinsics.checkNotNullParameter(uid5, "uid");
            Keva keva8 = C809910Vj8.LIZ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(uid5);
            sb5.append("_key_new_visitor_count");
            keva8.storeInt(StringBuilderCache.release(sb5), i);
            String uid6 = user.getUid();
            int newAwemehtsGreetCount = user.getNewAwemehtsGreetCount();
            Intrinsics.checkNotNullParameter(uid6, "uid");
            keva8.storeInt("key_new_hts_greet_count", newAwemehtsGreetCount);
        }
        C19353610gt.LIZJ("personal_homepage").LJII(1);
        if (user.showUserBanDialog && AccountProxyService.userService().isMe(user.getUid())) {
            final C1384360m1H c1384360m1H = (C1384360m1H) this.f11911J.getValue();
            String uid7 = user.getUid();
            String str = "";
            if (uid7 == null) {
                uid7 = "";
            }
            String secUid = user.getSecUid();
            if (secUid != null) {
                str = secUid;
            }
            c1384360m1H.getClass();
            c1384360m1H.a.getBannedToastInfo(uid7, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<BannedToastModel>() { // from class: X.0lLk
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onNext(BannedToastModel t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    c1384360m1H.b.setValue(t2);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0198 A[PHI: r5
      0x0198: PHI (r5v2 com.ss.android.ugc.aweme.feed.model.Aweme) = 
      (r5v1 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r5v1 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r5v3 com.ss.android.ugc.aweme.feed.model.Aweme)
     binds: [B:91:0x0180, B:93:0x0186, B:97:0x0196] A[DONT_GENERATE, DONT_INLINE]] */
    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onVideoEvent(X.C21629419e5 r10) {
        /*
            Method dump skipped, instructions count: 697
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment.onVideoEvent(X.19e5):void");
    }

    public final void HV(int i, Aweme aweme) {
        C10TZ c10tz;
        PandaProfileMyPager pandaProfileMyPager;
        AwemeListFragment awemeListFragment;
        if (aweme == null) {
            return;
        }
        User curUser = AccountProxyService.userService().getCurUser();
        int i2 = GV().e;
        int privateAwemeCount = curUser.getPrivateAwemeCount();
        int i3 = 0;
        String str = String.format("Remote count = %s; Local count = %s", Arrays.copyOf(new Object[]{Integer.valueOf(privateAwemeCount), Integer.valueOf(i2)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        CrashlyticsWrapper.log(3, "MyProfilePrivateCount", str);
        if (i2 < 0) {
            i2 = privateAwemeCount;
        }
        int i4 = i2 + i;
        C19347610fv c19347610fvGV = GV();
        if (i4 < 0) {
            c19347610fvGV.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setLocalPrivateCount < 0, localPrivateCount is ");
            sb.append(i4);
            CrashlyticsWrapper.log(4, "MyProfileViewModel", StringBuilderCache.release(sb));
        } else {
            i3 = i4;
        }
        c19347610fvGV.e = i3;
        if (i4 == 0 && (c10tz = this.f) != null && (pandaProfileMyPager = (PandaProfileMyPager) c10tz.LIZLLL(PandaProfileMyPager.class)) != null && (awemeListFragment = (AwemeListFragment) pandaProfileMyPager.LJLJJLL().LJII(10)) != null) {
            awemeListFragment.showLoadEmpty();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Boolean boolValueOf;
        AbstractC21633419ej abstractC21633419ej;
        int iLJJIIZ;
        Intent intent;
        String stringExtra;
        Integer intOrNull;
        ProfileViewModel profileViewModelLJIILL;
        Intent intent2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        xV("onViewCreated");
        FragmentActivity activity = getActivity();
        if (activity != null && (intent2 = activity.getIntent()) != null && C809890Vj6.LJI != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = C809890Vj6.LJI;
            C809890Vj6.LJI = 0L;
            long j2 = jCurrentTimeMillis - j;
            if (intent2.hasExtra("is_start_by_switch_account")) {
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("enter_from", intent2.getStringExtra("enter_from"));
                eventMapBuilder.appendParam("duration", j2);
                eventMapBuilder.appendParam("landing_page", "new_profile");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("switch_account_duration", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment", "com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment", "mobSwitchAccountDuration", "()V", "0");
            }
        }
        AccountProxyService.loginService().LJJJJIZL(1);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("enter_from", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.F = string;
            C10TZ c10tz = this.f;
            if (c10tz != null && (profileViewModelLJIILL = c10tz.LJIILL()) != null) {
                profileViewModelLJIILL.cl1(this.F);
            }
            this.H = arguments.getInt("prefer_profile_tab_type", -1);
            this.G = arguments.getInt("general_search_card_type", -1);
        }
        C19353610gt.LIZJ("personal_homepage").LJIIZILJ();
        C10TZ c10tz2 = this.f;
        Boolean boolValueOf2 = null;
        if (c10tz2 != null) {
            boolValueOf = Boolean.valueOf(c10tz2.LJJI());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            C19361010i5 c19361010i5 = C19348110g0.LIZ;
            if (c19361010i5 != null) {
                c19361010i5.LJIIIIZZ(true);
            }
            User userEV = EV();
            if (userEV != null) {
                C19361010i5 c19361010i52 = C19348110g0.LIZ;
                if (c19361010i52 != null) {
                    FragmentActivity activity2 = getActivity();
                    if (activity2 != null && (intent = activity2.getIntent()) != null && (stringExtra = intent.getStringExtra(ProfileSchemaKey.TARGET_LANDING_TAB.getKeyStr())) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(stringExtra)) != null) {
                        iLJJIIZ = intOrNull.intValue();
                    } else {
                        iLJJIIZ = C19295010Tx.LJJIIZ(userEV);
                    }
                    c19361010i52.LJFF(iLJJIIZ, true);
                }
                C19295510Uc.LIZLLL(getView(), new ALambdaS563S0200000_38(this, userEV, 92));
            }
        } else {
            KV("MyProfileFragment_initData_sendRequest");
        }
        View view2 = getView();
        FragmentActivity activity3 = getActivity();
        if (activity3 != null && (abstractC21633419ej = (AbstractC21633419ej) this.w.getValue()) != null) {
            abstractC21633419ej.ul1(activity3, new AObserverS399S0200000_38(view2, this, 3));
        }
        GV().a.observe(getViewLifecycleOwner(), new C0GZK(new MyPandaFragment$initObserver$1(this)));
        C2397761Imx.LIZIZ.getPushSettingsManager().LIZLLL(new C0W5X() { // from class: X.10fw
            @Override // X.C0W5X
            public final boolean S() {
                return false;
            }

            @Override // X.C0W5X
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // X.C0W5X
            public final void onSuccess(PushSettings settings) {
                Intrinsics.checkNotNullParameter(settings, "settings");
                this.a.onSuccess(settings);
            }
        }, false, false, "first_enter_personal_homepage");
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJIJI(C08CP.LIZ(new ALambdaS913S0100000_29(this, 475)), new AObjectS166S0100000_29(this, 196));
        iUserService.LJJJ(C08CP.LIZ(new ALambdaS913S0100000_29(this, 476)), new AObjectS175S0100000_38(this, 168));
        iUserService.LJII(C08CP.LIZ(new ALambdaS913S0100000_29(this, 477)), new AObjectS175S0100000_38(this, 169));
        ((C1384360m1H) this.f11911J.getValue()).b.observe(getViewLifecycleOwner(), new C0GZK(new ALambdaS926S0100000_42(this, 465)));
        final ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0c6u
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    if (viewTreeObserver.isAlive()) {
                        C19353610gt.LIZJ("personal_homepage").LIZLLL();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this);
                    } else {
                        C19353610gt.LIZIZ("personal_homepage");
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
        }
        C10TZ c10tz3 = this.f;
        if (c10tz3 != null) {
            boolValueOf2 = Boolean.valueOf(c10tz3.LJJI());
        }
        if (C098S.LIZIZ(boolValueOf2) && !this.K) {
            String str = this.q;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preCreateSettingFragment() 预加载侧边栏设置页面, start: thread: ");
            sb.append(ThreadMethodProxy.currentThread());
            sb.append(", delay time: ");
            sb.append(2000L);
            StringBuilderCache.release(sb);
            PandaLog.LIZ(str);
            Task.delay(2000L).continueWith(new AContinuationS683S0100000_38(this, 10), Task.UI_THREAD_EXECUTOR);
            this.K = true;
        }
        PrivateTabDataTimedRequestManager.LIZ();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-fragment");
        }
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        AwemePermissionUtils.onRequestPermissionsResult(getActivity(), i, permissions, grantResults);
        super.onRequestPermissionsResult(i, permissions, grantResults);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c1  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r8, int r9, android.content.Intent r10) {
        /*
            r7 = this;
            java.lang.String r1 = "onActivityResult"
            java.lang.String r0 = "fragment"
            boolean r6 = com.bytedance.timon.scenecontext.SceneContextTracker.push(r7, r1, r0)
            super.onActivityResult(r8, r9, r10)
            r7.xV(r1)
            X.10TZ r3 = r7.f
            if (r3 == 0) goto Lcc
            java.lang.Class<com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatarMy> r0 = com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatarMy.class
            X.10TV r4 = r3.LIZLLL(r0)
            com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatarMy r4 = (com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatarMy) r4
            if (r4 == 0) goto L91
            r5 = 1
            r2 = 0
            if (r10 == 0) goto L37
            r0 = 10004(0x2714, float:1.4019E-41)
            if (r8 == r0) goto L30
            r0 = 10003(0x2713, float:1.4017E-41)
            if (r8 == r0) goto L30
            r0 = 10019(0x2723, float:1.404E-41)
            if (r8 == r0) goto L30
            r0 = 10020(0x2724, float:1.4041E-41)
            if (r8 != r0) goto L37
        L30:
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "personal_homepage"
            r10.putExtra(r1, r0)
        L37:
            if (r9 != 0) goto L7f
            if (r10 == 0) goto L7f
            java.lang.String r0 = "extra_restart_gallery"
            boolean r0 = r10.getBooleanExtra(r0, r2)
            if (r0 == 0) goto L7f
            com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter r0 = r4.L
            if (r0 == 0) goto L7f
            com.bytedance.ies.abmock.SettingsManager r1 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.String r0 = "back_avatar_picker_from_avatar_edit_page"
            boolean r0 = r1.getBooleanValue(r0, r5)
            if (r0 == 0) goto L7f
            com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter r0 = r4.L
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.enableGalleryActivityAnimation(r2)
            com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter r0 = r4.L
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            X.0KzH r0 = r0.getHeadUploadHelper()
            if (r0 != 0) goto L76
            com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter r2 = r4.L
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            androidx.fragment.app.FragmentActivity r1 = r4.LJJIJIIJI()
            com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment r0 = r4.LJJJIL()
            r2.initHeadUploadHelper(r1, r0)
        L76:
            com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter r1 = r4.L
            if (r1 == 0) goto L7f
            r0 = 11
            r1.chooseImage(r0)
        L7f:
            r0 = 10015(0x271f, float:1.4034E-41)
            if (r8 == r0) goto Lb7
            r0 = 10006(0x2716, float:1.4021E-41)
            if (r8 == r0) goto Lb7
            com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter r0 = r4.L
            if (r0 == 0) goto L91
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.onActivityResult(r8, r9, r10)
        L91:
            r0 = 20001(0x4e21, float:2.8027E-41)
            if (r8 != r0) goto Lb7
            r2 = -1
            if (r9 != r2) goto Lb7
            java.lang.Class<X.0XYZ> r0 = X.C0XYZ.class
            X.10TV r1 = r3.LIZLLL(r0)
            X.0XYZ r1 = (X.C0XYZ) r1
            if (r1 == 0) goto Lb7
            if (r10 == 0) goto Lac
            java.lang.String r0 = "recommend_count"
            int r0 = r10.getIntExtra(r0, r2)
            if (r0 != r2) goto Lae
        Lac:
            int r0 = r1.l
        Lae:
            r1.l = r0
            r1.LJJZZIII(r0)
            java.lang.String r0 = ""
            r1.f2443m = r0
        Lb7:
            java.lang.Class<com.ss.android.ugc.aweme.profile.panda.root.PandaMyRoot> r0 = com.ss.android.ugc.aweme.profile.panda.root.PandaMyRoot.class
            X.10TV r0 = r3.LIZLLL(r0)
            com.ss.android.ugc.aweme.profile.panda.root.PandaMyRoot r0 = (com.ss.android.ugc.aweme.profile.panda.root.PandaMyRoot) r0
            if (r0 == 0) goto Lcc
            kotlin.Lazy r0 = r0.z
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.profile.presenter.ChangeCoverPresenter r0 = (com.ss.android.ugc.aweme.profile.presenter.ChangeCoverPresenter) r0
            r0.LJ(r8, r9, r10)
        Lcc:
            com.bytedance.timon.scenecontext.SceneContextTracker.pop(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment.onActivityResult(int, int, android.content.Intent):void");
    }
}
