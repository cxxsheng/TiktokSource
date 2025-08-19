package com.ss.android.ugc.aweme.profile;

import X.AbstractC21647719h2;
import X.C0LNH;
import X.C0LNI;
import X.C0M4G;
import X.C0XT5;
import X.C0XT6;
import X.C10RI;
import X.C10TZ;
import X.C11AF;
import X.C11AG;
import X.C11AJ;
import X.C1223420hph;
import X.C1275900jCL;
import X.C1289380jY5;
import X.C1289590jYQ;
import X.C1569460qpp;
import X.C1675600tb1;
import X.C19350210gL;
import X.C19394710nW;
import X.C19406710pS;
import X.C19QM;
import X.C19WU;
import X.C2002107m4;
import X.C202392141b;
import X.C204800jr;
import X.C21626919dg;
import X.C21645919gk;
import X.C2209221BRt;
import X.C2264041Dcl;
import X.C2397141Ilx;
import X.C5854029x;
import X.C5855029y;
import X.C818160VwR;
import X.HandlerC693602gV;
import X.InterfaceC1296730jjw;
import X.InterfaceC152900bU;
import X.InterfaceC1853410yDo;
import X.InterfaceC19350310gM;
import X.InterfaceC2137908Ja;
import X.InterfaceC858790Xfm;
import X.RunnableC1569800qqN;
import Y.AObjectS144S0100000_4;
import Y.AObjectS175S0100000_38;
import Y.ARunnableS162S0000000_38;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.highperformanceview.fps.FpsControlFrameLayout;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad_xplayer_api.AdXPlayerService;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.experiment.CoCreateAvatarExchangeSettings;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.page.delegate.ProfilePageDelegateMy;
import com.ss.android.ugc.aweme.profile.page.delegate.ProfilePageDelegateUser;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.settings.FixProfileLastDelegateFragmentLeakSetting;
import com.ss.android.ugc.aweme.profile.settings.FixProfileLegoLeakSetting;
import com.ss.android.ugc.aweme.profile.settings.FixProfilePageSwipeSetting;
import com.ss.android.ugc.aweme.profile.ui.UserProfileActivity;
import com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment;
import com.ss.android.ugc.aweme.profile.ui.inflate.ProfileSlideUserViewPreloadExp;
import com.ss.android.ugc.aweme.profile.ui.inflate.ProfileUserActivityViewPreloadExp;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.bl.IBenchmarkService;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.views.CheckHiddenFrameLayout;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.CooperationInfoStruct;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class ProfilePageFragmentV2 extends CommonPageFragment implements InterfaceC2137908Ja, C19WU, ViewPager.OnPageChangeListener, InterfaceC1853410yDo, InterfaceC858790Xfm {
    public static final /* synthetic */ int H = 0;
    public boolean A;
    public LegoTask B;
    public LegoTask C;
    public boolean D;
    public final C19350210gL F;
    public final HandlerC693602gV G;
    public PageStatus c;
    public ProfilePageDelegate d;
    public ProfilePageDelegateUser e;
    public ProfilePageDelegate f;
    public String g;
    public Aweme h;
    public AbstractC21647719h2 j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11789m;
    public Fragment n;
    public boolean o;
    public volatile Aweme p;
    public int q;
    public FpsControlFrameLayout r;
    public FpsControlFrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public FrameLayout f11790t;
    public Aweme u;
    public boolean v;
    public Aweme w;
    public boolean x;
    public boolean z;
    public boolean y = true;
    public boolean E = true;

    public boolean JV() {
        return false;
    }

    @Override // X.InterfaceC1853410yDo
    public final Fragment getFragmentByName(String str) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/ProfilePageFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ProfilePageFragmentV2";
    }

    @Override // X.InterfaceC1853410yDo
    public final String getTetrisPageName() {
        return "page_profile";
    }

    /* loaded from: classes.dex */
    public static class ProfilePreInitTask implements LegoTask {
        public final WeakReference<Handler> a;

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
        public final /* synthetic */ Worker.Result doWork() {
            return LegoTask.CC.$default$doWork(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ Condition getCondition() {
            return LegoTask.CC.$default$getCondition(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ int getPriority() {
            return LegoTask.CC.$default$getPriority(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ ResourceType getResourceType() {
            return LegoTask.CC.$default$getResourceType(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ ScheduleType getScheduleType() {
            return LegoTask.CC.$default$getScheduleType(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final /* synthetic */ int getState() {
            return LegoTask.CC.$default$getState(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ Worker getWorker() {
            LegoComponent.CC.$default$getWorker(this);
            return this;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ String key() {
            return getClass().getSimpleName();
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final /* synthetic */ ProcessType process() {
            return ProcessType.MAIN;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final /* synthetic */ boolean serialExecute() {
            return LegoTask.CC.$default$serialExecute(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
        public final /* synthetic */ int targetProcess() {
            return LegoComponent.CC.$default$targetProcess(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
        public final /* synthetic */ TriggerType triggerType() {
            return TriggerType.TASK_BOOT_FINISH;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final WorkType type() {
            return WorkType.BOOT_FINISH;
        }

        public ProfilePreInitTask(HandlerC693602gV handlerC693602gV) {
            this.a = new WeakReference<>(handlerC693602gV);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(Context context) {
            WeakReference<Handler> weakReference = this.a;
            if (weakReference != null && weakReference.get() != null) {
                this.a.get().sendEmptyMessage(0);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class ProfilePreloadTask implements LegoTask {
        public final WeakReference<FragmentActivity> a;

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
        public final /* synthetic */ Worker.Result doWork() {
            return LegoTask.CC.$default$doWork(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ Condition getCondition() {
            return LegoTask.CC.$default$getCondition(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ int getPriority() {
            return LegoTask.CC.$default$getPriority(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ ResourceType getResourceType() {
            return LegoTask.CC.$default$getResourceType(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ ScheduleType getScheduleType() {
            return LegoTask.CC.$default$getScheduleType(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final /* synthetic */ int getState() {
            return LegoTask.CC.$default$getState(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ Worker getWorker() {
            LegoComponent.CC.$default$getWorker(this);
            return this;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final String key() {
            return "ProfilePreloadTask";
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final /* synthetic */ ProcessType process() {
            return ProcessType.MAIN;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final /* synthetic */ boolean serialExecute() {
            return LegoTask.CC.$default$serialExecute(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
        public final /* synthetic */ int targetProcess() {
            return LegoComponent.CC.$default$targetProcess(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
        public final /* synthetic */ TriggerType triggerType() {
            return TriggerType.TASK_BOOT_FINISH;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final WorkType type() {
            return WorkType.BOOT_FINISH;
        }

        public ProfilePreloadTask(FragmentActivity fragmentActivity) {
            this.a = new WeakReference<>(fragmentActivity);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(Context context) {
            WeakReference<FragmentActivity> weakReference = this.a;
            if (weakReference != null && weakReference.get() != null) {
                C19394710nW.LIZIZ(this.a.get());
            }
        }
    }

    @Override // X.C19WU
    public final String hc() {
        String str = this.g;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment
    public final boolean tryHandleSwipeBack() {
        return !this.o;
    }

    public static abstract class ProfilePageDelegate {
        public InterfaceC19350310gM LIZ;
        public final RunnableC1569800qqN LIZIZ = new Runnable() { // from class: X.0qqN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIILJJIL();
            }
        };

        public enum LoadAwemeTiming {
            OnAwemeChanged,
            OnPageSwipStart,
            OnPageSwipEnd,
            OnPageSwipSelected,
            OnSetUserVisibleHint,
            DecideByMyself
        }

        public void LIZ() {
        }

        public abstract Aweme LJ();

        public boolean LJI() {
            return false;
        }

        public abstract Fragment LJII(Bundle bundle, Aweme aweme);

        public abstract void LJIIIIZZ(Aweme aweme);

        public void LJIIJ(boolean z) {
        }

        public void LJIIJJI(boolean z) {
        }

        public void LJIIL(boolean z) {
        }

        public void LJIILIIL(boolean z) {
        }

        public boolean LJIILL() {
            return false;
        }

        public void LJIILLIIL() {
        }

        public final FragmentActivity LIZJ() {
            InterfaceC19350310gM interfaceC19350310gM = this.LIZ;
            if (interfaceC19350310gM == null) {
                return null;
            }
            return ((C19350210gL) interfaceC19350310gM).LIZ.getActivity();
        }

        public final FragmentManager LIZLLL() {
            InterfaceC19350310gM interfaceC19350310gM = this.LIZ;
            if (interfaceC19350310gM == null) {
                return null;
            }
            return ((C19350210gL) interfaceC19350310gM).LIZ.getChildFragmentManager();
        }

        public final String LJFF() {
            InterfaceC19350310gM interfaceC19350310gM = this.LIZ;
            if (interfaceC19350310gM == null) {
                return null;
            }
            return ((C19350210gL) interfaceC19350310gM).LIZ.hc();
        }

        public final void LJIILJJIL() {
            InterfaceC19350310gM interfaceC19350310gM = this.LIZ;
            if (interfaceC19350310gM == null) {
                return;
            }
            ((C19350210gL) interfaceC19350310gM).LIZ.NV();
        }

        public LoadAwemeTiming LJIIIZ(Aweme aweme) {
            return LoadAwemeTiming.OnAwemeChanged;
        }

        public final void LIZIZ(String str, boolean z) {
            InterfaceC19350310gM interfaceC19350310gM = this.LIZ;
            if (interfaceC19350310gM == null) {
                return;
            }
            ((C19350210gL) interfaceC19350310gM).LIZ.xV(str, z);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C1289380jY5.LJ(0, "profile", "");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        if (getUserVisibleHintCompat()) {
            MV(true);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (getUserVisibleHintCompat()) {
            MV(false);
        }
    }

    public final String zV() {
        PageStatus pageStatus = this.c;
        if (pageStatus != null) {
            return pageStatus.name();
        }
        return "UNKNOWN_STATUS";
    }

    /* loaded from: classes40.dex */
    public enum PageStatus {
        PAGE_ALIEN_CARD_LYNX(C21645919gk.class, new C11AF() { // from class: X.19cf
            @Override // X.C11AF
            public final boolean LIZ(Aweme aweme) {
                return ProfilePageFragmentV2.PageStatus.lambda$static$0(aweme);
            }
        }),
        PAGE_MICRO_APP_LYNX(C19QM.class, new C11AF() { // from class: X.19cg
            @Override // X.C11AF
            public final boolean LIZ(Aweme aweme) {
                return ProfilePageFragmentV2.PageStatus.lambda$static$1(aweme);
            }
        }),
        PAGE_CLOUD_GAME(C11AJ.class, new C11AF() { // from class: X.19ch
            @Override // X.C11AF
            public final boolean LIZ(Aweme aweme) {
                return ProfilePageFragmentV2.PageStatus.lambda$static$2(aweme);
            }
        }),
        PAGE_AD(C1569460qpp.class, new C11AF() { // from class: X.19ci
            @Override // X.C11AF
            public final boolean LIZ(Aweme aweme) {
                return ProfilePageFragmentV2.PageStatus.lambda$static$3(aweme);
            }
        }),
        PAGE_MY(ProfilePageDelegateMy.class, new C11AF() { // from class: X.19cj
            @Override // X.C11AF
            public final boolean LIZ(Aweme aweme) {
                return ProfilePageFragmentV2.PageStatus.lambda$static$4(aweme);
            }
        }),
        PAGE_USER(ProfilePageDelegateUser.class, new C11AF() { // from class: X.19ce
            @Override // X.C11AF
            public final boolean LIZ(Aweme aweme) {
                return ProfilePageFragmentV2.PageStatus.lambda$static$5(aweme);
            }
        });

        public final C11AF belongsToMe;
        public final Class<? extends ProfilePageDelegate> clazz;

        public static /* synthetic */ boolean lambda$static$5(Aweme aweme) {
            return true;
        }

        public ProfilePageDelegate getInstance() {
            try {
                return this.clazz.newInstance();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pro192", "gins1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        public static boolean lambda$static$1(Aweme aweme) {
            return C2264041Dcl.LIZIZ.LIZLLL(aweme);
        }

        public static boolean lambda$static$3(Aweme aweme) {
            return C2264041Dcl.LIZIZ.LIZ(aweme);
        }

        public boolean isBelongToMe(Aweme aweme) {
            return this.belongsToMe.LIZ(aweme);
        }

        public static boolean lambda$static$0(Aweme aweme) {
            FeedEventCardInfo feedEventCardInfo;
            FeedCardTemplateInfo feedCardTemplateInfo;
            AlienCardTemplateManager.LIZ.getClass();
            Set<String> set = C1675600tb1.LIZ;
            if (!C1675600tb1.LIZLLL(aweme) || aweme == null || (feedEventCardInfo = aweme.feedEventCardInfo) == null || (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) == null || feedCardTemplateInfo.leftSlideType != 2) {
                return false;
            }
            return true;
        }

        public static boolean lambda$static$2(Aweme aweme) {
            AwemeRawAd awemeRawAdLIZIZ;
            if (aweme == null || AwemeRawAdExtensions.LIZIZ(aweme) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || TextUtils.isEmpty(awemeRawAdLIZIZ.getCloudGameId()) || awemeRawAdLIZIZ.canCloudGameEnterProfile()) {
                return false;
            }
            return true;
        }

        public static boolean lambda$static$4(Aweme aweme) {
            String authorUid;
            String profileUid;
            CooperationInfoStruct cooperationInfoStruct;
            List<CoCreatorStruct> list;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            String curUserId = AccountProxyService.userService().getCurUserId();
            if (CoCreateAvatarExchangeSettings.LIZ() && (profileUid = aweme.getProfileUid()) != null && profileUid.length() > 0 && (cooperationInfoStruct = aweme.cooperationInfo) != null && (list = cooperationInfoStruct.coCreators) != null && (!list.isEmpty())) {
                authorUid = aweme.getProfileUid();
            } else {
                authorUid = aweme.getAuthorUid();
            }
            return TextUtils.equals(curUserId, authorUid);
        }

        PageStatus(Class cls, C11AF c11af) {
            this.clazz = cls;
            this.belongsToMe = c11af;
        }
    }

    public final boolean GV() {
        if (((Boolean) FixProfilePageSwipeSetting.LIZ.getValue()).booleanValue() && HomeSideBarServiceProxy.INSTANCE.isLeftSideBarPageInMain() && !this.l) {
            return true;
        }
        return false;
    }

    public boolean KV() {
        if (!this.l && !C2209221BRt.Yk1(requireActivity()).f.LIZIZ("page_profile")) {
            return true;
        }
        return false;
    }

    public void NV() {
        if (!this.l) {
            AbstractC21647719h2.Ql1(getActivity()).Hl1(new TabRouteConfig("profile_page_fragment_v2", "click_button", "ProfilePageFragmentV2_toFeedPage"), "page_feed", true);
        }
    }

    public boolean SU() {
        C0XT6 c0xt6 = C0XT5.LIZ;
        BootHomeStyleService.LIZ.getClass();
        return BootHomeStyleService.Companion.LIZ().LIZLLL("profile");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.ui.IBackClick
    public final boolean handleBackPress() {
        ProfilePageDelegate profilePageDelegate = this.d;
        if (profilePageDelegate != null && profilePageDelegate.LJI()) {
            return true;
        }
        ProfilePageDelegate profilePageDelegate2 = this.d;
        if (profilePageDelegate2 != null && profilePageDelegate2.LJIILL()) {
            return true;
        }
        return false;
    }

    @Override // X.C19WU
    public final void ic() {
        ProfilePageDelegateUser profilePageDelegateUser;
        UserPandaFragment userPandaFragmentLJIIZILJ;
        C10TZ c10tz;
        User user;
        if (PageStatus.PAGE_USER.equals(this.c) && (profilePageDelegateUser = this.e) != null && (c10tz = (userPandaFragmentLJIIZILJ = profilePageDelegateUser.LJIIZILJ()).f) != null && (user = userPandaFragmentLJIIZILJ.z) != null) {
            c10tz.LJJIFFI(user);
        }
    }

    public ProfilePageFragmentV2() {
        if (SU()) {
            BootHomeStyleService.LIZ.getClass();
            BootHomeStyleService.Companion.LIZ().LJIILIIL(new ARunnableS162S0000000_38(0), "profile");
        }
        this.F = new C19350210gL(this);
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.02gV
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    ProfilePageFragmentV2 profilePageFragmentV2 = this.r;
                    profilePageFragmentV2.wV(profilePageFragmentV2.p);
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "ProfilePageFragmentV2_<init>_onAwemeChangeHandler");
        this.G = (HandlerC693602gV) transmitHandler;
    }

    public final void HV() {
        if (this.n == null) {
            return;
        }
        try {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove(this.n);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pro73", "remlasfr", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final boolean uV() {
        if (this.D) {
            return this.E;
        }
        if (!TextUtils.isEmpty(C204800jr.LIZ())) {
            C5854029x c5854029x = C5855029y.LIZ;
            String strLIZ = C204800jr.LIZ();
            c5854029x.getClass();
            this.E = C5854029x.LIZ(strLIZ);
        }
        this.D = true;
        return this.E;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        InterfaceC1296730jjw interfaceC1296730jjwLIZ = C0LNH.LIZ(getActivity());
        if (interfaceC1296730jjwLIZ != null && !JV()) {
            interfaceC1296730jjwLIZ.removeOnPageChangeListener(this);
        }
        QmiHandler.removeMessages2(this.G, 0);
        this.h = null;
        ((LinkedList) PandaViewUtils.LJIIIIZZ).clear();
        if (((Boolean) FixProfileLegoLeakSetting.LIZ.getValue()).booleanValue()) {
            this.B = null;
            this.C = null;
        }
        if (((Boolean) FixProfileLastDelegateFragmentLeakSetting.LIZ.getValue()).booleanValue()) {
            this.n = null;
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public static boolean BV(PageStatus pageStatus) {
        if (!PageStatus.PAGE_USER.equals(pageStatus) && !PageStatus.PAGE_MY.equals(pageStatus)) {
            return false;
        }
        return true;
    }

    public static void MV(boolean z) {
        IBenchmarkService iBenchmarkServiceBenchmarkService;
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService == null || (iBenchmarkServiceBenchmarkService = iExternalService.benchmarkService()) == null) {
            return;
        }
        if (z) {
            iBenchmarkServiceBenchmarkService.startBenchmark(2);
        } else {
            iBenchmarkServiceBenchmarkService.stopBenchmark();
        }
    }

    public final void IV(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(zV());
        sb.append("\tsetMethodFrom:");
        sb.append(str);
        StringBuilderCache.release(sb);
        Lazy lazy = PandaLog.LIZ;
        this.g = str;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment
    public void onContainerTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.o = IMProxy.get().getConversationService().LJIILLIIL();
        }
    }

    public final void vV(ProfilePageDelegate profilePageDelegate) {
        if (profilePageDelegate == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(zV());
        sb.append("\tclearDelegatePage");
        PandaLog.LIZLLL("ProfilePageFragmentV2", StringBuilderCache.release(sb));
        profilePageDelegate.LIZ();
    }

    public static boolean AV(Aweme aweme) {
        if (aweme != null && aweme.getAwemeType() != 147 && !aweme.isAwemeFromXiGua() && aweme.getAwemeType() != 4008 && aweme.getAwemeType() != 202) {
            return false;
        }
        return true;
    }

    public final void OV(boolean z) {
        Aweme aweme = this.u;
        if (aweme != null && z) {
            if (PageStatus.PAGE_USER.isBelongToMe(aweme)) {
                wV(this.u);
            } else {
                CrashlyticsWrapper.catchException(new RuntimeException("mAppFirstAweme is not for PAGE_USER"));
            }
            this.u = null;
        }
    }

    public final void EV(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(zV());
        sb.append("\tonPageSwipEnd: \t");
        sb.append(z);
        PandaLog.LIZLLL("ProfilePageFragmentV2", StringBuilderCache.release(sb));
        this.z = false;
        ProfilePageDelegate profilePageDelegate = this.d;
        if (profilePageDelegate != null) {
            if (z && ProfilePageDelegate.LoadAwemeTiming.OnPageSwipEnd.equals(profilePageDelegate.LJIIIZ(this.h)) && !C10RI.LJIILLIIL(this.h, this.d.LJ())) {
                this.d.LJIIIIZZ(this.h);
            }
            this.d.LJIIJJI(z);
        }
        MV(z);
        if (z) {
            AdXPlayerService.Companion.get().setAdXPlayerEnterFrom(2);
        } else {
            xV("ProfilePageFragment#onPageSwipeEnd", false);
        }
        EventBusWrapper.post(new C1223420hph(z));
    }

    public final void FV(boolean z) {
        this.z = true;
        OV(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(zV());
        sb.append("\tonPageSwipStart: \tstartFromFeed=");
        sb.append(z);
        PandaLog.LIZLLL("ProfilePageFragmentV2", StringBuilderCache.release(sb));
        PV(z);
        ProfilePageDelegate profilePageDelegate = this.d;
        if (profilePageDelegate != null) {
            if (z && ProfilePageDelegate.LoadAwemeTiming.OnPageSwipStart.equals(profilePageDelegate.LJIIIZ(this.h)) && !C10RI.LJIILLIIL(this.h, this.d.LJ())) {
                this.d.LJIIIIZZ(this.h);
            }
            this.d.LJIIL(z);
        }
    }

    public final void PV(boolean z) {
        Aweme aweme;
        if (!this.x && (aweme = this.w) != null && aweme == this.p && z) {
            if (C2397141Ilx.LIZIZ.LJJLIL(this.w)) {
                this.x = true;
                wV(this.w);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("关注页冷启懒加载主页aweme,awemeid=");
                sb.append(this.w.getAid());
                CrashlyticsWrapper.log("LazyLoadFollowFeedAweme", StringBuilderCache.release(sb));
            } else {
                CrashlyticsWrapper.log("LazyLoadFollowFeedAweme", "mLazyLoadFollowFeedAweme is not for PAGE_USER");
            }
            this.w = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0040  */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageScrollStateChanged(int r4) {
        /*
            r3 = this;
            boolean r0 = r3.l
            java.lang.String r2 = "page_profile"
            if (r0 != 0) goto L17
            androidx.fragment.app.FragmentActivity r0 = r3.requireActivity()
            X.1BRt r0 = X.C2209221BRt.Yk1(r0)
            X.1BSi r0 = r0.f
            boolean r0 = r0.LIZIZ(r2)
            if (r0 != 0) goto L17
            return
        L17:
            int r0 = r3.q
            r1 = 1
            if (r0 != 0) goto L48
            if (r4 != r1) goto L48
            boolean r0 = r3.f11789m
            if (r0 != 0) goto L27
            java.lang.String r0 = "slide"
            r3.IV(r0)
        L27:
            int r0 = r3.q
            if (r0 != 0) goto L3c
            boolean r0 = r3.GV()
            if (r0 != 0) goto L3c
            boolean r0 = r3.f11789m
            if (r0 != 0) goto L46
            boolean r0 = r3.y
            if (r0 == 0) goto L46
        L39:
            r3.FV(r1)
        L3c:
            com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2$ProfilePageDelegate r0 = r3.d
            if (r0 == 0) goto L43
            r0.getClass()
        L43:
            r3.q = r4
            return
        L46:
            r1 = 0
            goto L39
        L48:
            r0 = 0
            if (r4 == 0) goto L51
            if (r4 == r1) goto L27
            r0 = 2
            if (r4 == r0) goto L27
            goto L3c
        L51:
            r3.A = r0
            X.19h2 r0 = r3.j
            boolean r0 = r0.isCurrentPager(r2)
            r3.f11789m = r0
            X.19h2 r1 = r3.j
            java.lang.String r0 = "page_feed"
            boolean r0 = r1.isCurrentPager(r0)
            r3.y = r0
            boolean r0 = r3.GV()
            if (r0 == 0) goto L75
            boolean r0 = r3.z
            if (r0 == 0) goto L3c
            boolean r0 = r3.f11789m
            r3.EV(r0)
            goto L3c
        L75:
            boolean r0 = r3.f11789m
            r3.EV(r0)
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.onPageScrollStateChanged(int):void");
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        FragmentActivity activity;
        super.setUserVisibleHint(z);
        if (z && (activity = getActivity()) != null) {
            ((C202392141b) ViewModelProviders.of(activity).get(C202392141b.class)).d.LIZIZ("leave_tab");
        }
        OV(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(zV());
        sb.append("\tsetUserVisibleHint: ");
        sb.append(z);
        StringBuilderCache.release(sb);
        Lazy lazy = PandaLog.LIZ;
        PV(z);
        ProfilePageDelegate profilePageDelegate = this.d;
        if (profilePageDelegate != null) {
            if (z && ProfilePageDelegate.LoadAwemeTiming.OnSetUserVisibleHint.equals(profilePageDelegate.LJIIIZ(this.h)) && !C10RI.LJIILLIIL(this.h, this.d.LJ())) {
                this.d.LJIIIIZZ(this.h);
            }
            this.d.LJIILIIL(z);
        }
    }

    public final ProfilePageDelegate CV(PageStatus pageStatus) {
        PageStatus pageStatus2 = PageStatus.PAGE_USER;
        if (pageStatus2.equals(pageStatus)) {
            if (this.e == null) {
                this.e = (ProfilePageDelegateUser) pageStatus2.getInstance();
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.add(R.id.u0i, this.e.LJII(getArguments(), null));
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                ProfilePageDelegateUser profilePageDelegateUser = this.e;
                if (profilePageDelegateUser != null) {
                    profilePageDelegateUser.LIZ = this.F;
                }
                this.v = true;
                this.e = profilePageDelegateUser;
            }
            return this.e;
        }
        PageStatus pageStatus3 = PageStatus.PAGE_MY;
        if (pageStatus3.equals(pageStatus)) {
            if (this.f == null) {
                this.f = pageStatus3.getInstance();
                FragmentTransaction fragmentTransactionBeginTransaction2 = getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction2.add(R.id.u0d, this.f.LJII(getArguments(), null));
                fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
                ProfilePageDelegate profilePageDelegate = this.f;
                if (profilePageDelegate != null) {
                    profilePageDelegate.LIZ = this.F;
                }
                this.f = profilePageDelegate;
            }
            return this.f;
        }
        ProfilePageDelegate pageStatus4 = pageStatus.getInstance();
        if (pageStatus4 != null) {
            pageStatus4.LIZ = this.F;
        }
        return pageStatus4;
    }

    @Override // X.InterfaceC2137908Ja
    public final void Uj(Aweme aweme) {
        PageStatus pageStatus;
        Object objValueOf;
        if (!isViewValid()) {
            return;
        }
        if (AV(aweme)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(zV());
            sb.append("\thasNotProfilePage: \tAwemeType=");
            String aid = "null";
            if (aweme == null) {
                objValueOf = "null";
            } else {
                objValueOf = Integer.valueOf(aweme.getAwemeType());
            }
            sb.append(objValueOf);
            sb.append("\tAwemeId=");
            if (aweme != null) {
                aid = aweme.getAid();
            }
            sb.append(aid);
            PandaLog.LIZLLL("ProfilePageFragmentV2", StringBuilderCache.release(sb));
            if (this.j.isCurrentPager("page_profile")) {
                NV();
            }
            xV("ProfilePageFragment#hasNotProfilePage", true);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(zV());
        sb2.append("\tonAwemeChange: \tawemeId=");
        sb2.append(aweme.getAid());
        PandaLog.LIZLLL("ProfilePageFragmentV2", StringBuilderCache.release(sb2));
        if (this.j.isCurrentPager("page_feed") && !IPadMultiScreenDelegate.INSTANCE.LJIILL(getActivity(), null)) {
            xV("ProfilePageFragment#extraUnlock", false);
        }
        this.p = aweme;
        if (!this.v) {
            PageStatus pageStatus2 = PageStatus.PAGE_USER;
            PageStatus[] pageStatusArrValues = PageStatus.values();
            int length = pageStatusArrValues.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    pageStatus = pageStatusArrValues[i];
                    if (pageStatus.isBelongToMe(aweme)) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    pageStatus = PageStatus.PAGE_USER;
                    break;
                }
            }
            if (pageStatus2.equals(pageStatus)) {
                this.u = aweme;
                if (!ABManager.getInstance().getBooleanValue(true, "profile_low_active_degrade_ab", 31744, false) || !uV()) {
                    if (((Boolean) FixProfileLegoLeakSetting.LIZ.getValue()).booleanValue()) {
                        this.C = new ProfilePreInitTask(this.G);
                        Lego.Transaction transaction = Lego.INSTANCE.transaction();
                        transaction.add(this.C);
                        transaction.commit();
                        return;
                    }
                    Lego.Transaction transaction2 = Lego.INSTANCE.transaction();
                    transaction2.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.5
                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
                        public final /* synthetic */ Worker.Result doWork() {
                            return LegoTask.CC.$default$doWork(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ Condition getCondition() {
                            return LegoTask.CC.$default$getCondition(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ int getPriority() {
                            return LegoTask.CC.$default$getPriority(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ ResourceType getResourceType() {
                            return LegoTask.CC.$default$getResourceType(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ ScheduleType getScheduleType() {
                            return LegoTask.CC.$default$getScheduleType(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask
                        public final /* synthetic */ int getState() {
                            return LegoTask.CC.$default$getState(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ Worker getWorker() {
                            LegoComponent.CC.$default$getWorker(this);
                            return this;
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ String key() {
                            return getClass().getSimpleName();
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask
                        public final /* synthetic */ ProcessType process() {
                            return ProcessType.MAIN;
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask
                        public final /* synthetic */ boolean serialExecute() {
                            return LegoTask.CC.$default$serialExecute(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                        public final /* synthetic */ int targetProcess() {
                            return LegoComponent.CC.$default$targetProcess(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                        public final /* synthetic */ TriggerType triggerType() {
                            return TriggerType.TASK_BOOT_FINISH;
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask
                        public final WorkType type() {
                            return WorkType.BOOT_FINISH;
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                        public final void run(Context context) {
                            sendEmptyMessage(0);
                        }
                    });
                    transaction2.commit();
                    return;
                }
                return;
            }
        }
        if (this.u != null) {
            this.u = null;
        }
        if (!this.x && C2397141Ilx.LIZIZ.LJJLIL(aweme)) {
            this.w = aweme;
        } else {
            sendEmptyMessage(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!C11AG.LIZ) {
            C11AG.LIZ = true;
            HashSet hashSet = (HashSet) C818160VwR.h;
            hashSet.add(Integer.valueOf(R.id.uvv));
            hashSet.add(Integer.valueOf(R.id.uvw));
            hashSet.add(Integer.valueOf(R.id._5i_res_0x7f0a0541));
            hashSet.add(Integer.valueOf(R.id.uvx));
            hashSet.add(Integer.valueOf(R.id.xs_));
            hashSet.add(Integer.valueOf(R.id.xs__res_0x7f0a9b80));
            hashSet.add(Integer.valueOf(R.id.keo));
            hashSet.add(Integer.valueOf(R.id._4v0_res_0x7f0ac81f));
            hashSet.add(Integer.valueOf(R.id._4vz_res_0x7f0ac81e));
            hashSet.add(Integer.valueOf(R.id.uv0));
            hashSet.add(Integer.valueOf(R.id.vw4));
            hashSet.add(Integer.valueOf(R.id.u0g));
            hashSet.add(Integer.valueOf(R.id.ipd));
            hashSet.add(Integer.valueOf(R.id.ipc));
        }
        if ((getActivity() instanceof UserProfileActivity) && !ProfileUserActivityViewPreloadExp.LIZ()) {
            final FragmentActivity activity = getActivity();
            ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.10pP
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
                /* JADX WARN: Type inference failed for: r0v36, types: [T, kotlin.Unit] */
                /* JADX WARN: Type inference failed for: r0v40, types: [T, kotlin.Unit] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r7 = this;
                        androidx.fragment.app.FragmentActivity r4 = r1
                        kotlin.Lazy r0 = com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils.LIZ
                        boolean r0 = X.C10RI.LJIILIIL(r4)
                        r3 = 1
                        r2 = 2
                        if (r0 != 0) goto Lb4
                        com.ss.android.ugc.aweme.service.IPerfService r0 = com.ss.android.ugc.aweme.service.PerfServiceImpl.LIZ()
                        com.ss.android.ugc.aweme.interfaces.IDeviceTypeInfo r0 = r0.getDeviceTypeInfo()
                        boolean r6 = r0.isPerformancePoor()
                        com.ss.aweme.paas.CallScope r5 = new com.ss.aweme.paas.CallScope
                        r5.<init>()
                        com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
                        boolean r0 = r5.getHasMatched()
                        if (r0 != 0) goto L30
                        com.ss.aweme.paas.CallResult r1 = r5.getCallResult()
                        if (r6 == 0) goto Lb4
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        r1.value = r0
                    L30:
                        r5.getCallResult()
                        boolean r0 = r4 instanceof X.C0QLV
                        r1 = 0
                        if (r0 == 0) goto L41
                        r0 = r4
                        X.0QLV r0 = (X.C0QLV) r0
                        if (r0 == 0) goto L41
                        X.0cU2 r1 = r0.getInflater()
                    L41:
                        boolean r0 = r1 instanceof X.AbstractC673860QOn
                        if (r0 == 0) goto Lb4
                        X.0QOn r1 = (X.AbstractC673860QOn) r1
                        X.0QOm r5 = r1.LJ()
                        r0 = 2131569547(0x7f0d2b8b, float:1.8764724E38)
                        r5.LIZ(r0, r3)
                        r0 = 2131569556(0x7f0d2b94, float:1.8764742E38)
                        r5.LIZ(r0, r3)
                        boolean r0 = com.ss.android.ugc.aweme.profile.experiment.ProfileFunctionAreaRefactorExperiment.LIZ()
                        if (r0 == 0) goto L103
                        r0 = 2131569650(0x7f0d2bf2, float:1.8764932E38)
                    L60:
                        r5.LIZ(r0, r3)
                        r0 = 2131569358(0x7f0d2ace, float:1.876434E38)
                        r5.LIZ(r0, r3)
                        r0 = 2131569305(0x7f0d2a99, float:1.8764233E38)
                        r5.LIZ(r0, r2)
                        X.0QOn r2 = r5.LIZIZ
                        r0 = 0
                        r2.LIZLLL(r5, r0)
                        com.ss.aweme.paas.CallScope r2 = new com.ss.aweme.paas.CallScope
                        r2.<init>()
                        com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
                        boolean r0 = r2.getHasMatched()
                        if (r0 != 0) goto L8c
                        com.ss.aweme.paas.CallResult r1 = r2.getCallResult()
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        r1.value = r0
                    L8c:
                        r2.getCallResult()
                        com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = X.C632140Ok5.LIZ
                        com.bytedance.nita.api.NitaSchdulerType r1 = com.bytedance.nita.api.NitaSchdulerType.AT_ONCE
                        java.lang.String r0 = "schedulerType"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                        if (r4 == 0) goto Lb4
                        boolean r0 = r4.isFinishing()
                        if (r0 != 0) goto Lb4
                        boolean r0 = r4.isDestroyed()
                        if (r0 != 0) goto Lb4
                        X.0tVs r0 = new X.0tVs
                        r0.<init>()
                        com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = X.C632140Ok5.LIZ
                        android.os.Message r0 = r1.obtainMessage(r3, r0)
                        r1.sendMessage(r0)
                    Lb4:
                        androidx.fragment.app.FragmentActivity r2 = r1
                        Y.AObjectS318S0100000_27 r1 = new Y.AObjectS318S0100000_27
                        r0 = 14
                        r1.<init>(r2, r0)
                        com.ss.aweme.paas.AwemePaasTargetUtilsKt.call(r1)
                        kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.ViewStubOptAB.LIZ
                        java.lang.Object r0 = r0.getValue()
                        java.lang.Number r0 = (java.lang.Number) r0
                        int r0 = r0.intValue()
                        r0 = r0 & 2
                        if (r0 == 0) goto L108
                        java.util.Map<java.lang.Integer, java.lang.Integer> r0 = com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils.LJ
                        java.util.Set r0 = r0.entrySet()
                        java.util.Iterator r4 = r0.iterator()
                    Lda:
                        boolean r0 = r4.hasNext()
                        if (r0 == 0) goto L108
                        java.lang.Object r1 = r4.next()
                        java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                        X.0kqs r3 = X.C1339350kqg.LIZ
                        java.lang.Object r0 = r1.getKey()
                        java.lang.Number r0 = (java.lang.Number) r0
                        int r2 = r0.intValue()
                        java.lang.Object r0 = r1.getValue()
                        java.lang.Number r0 = (java.lang.Number) r0
                        int r1 = r0.intValue()
                        r0 = 2131886256(0x7f1200b0, float:1.9407086E38)
                        r3.LIZIZ(r2, r0, r1)
                        goto Lda
                    L103:
                        r0 = 2131569649(0x7f0d2bf1, float:1.876493E38)
                        goto L60
                    L108:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC19406410pP.run():void");
                }
            });
            return;
        }
        if (ProfileSlideUserViewPreloadExp.LIZ()) {
            C19406710pS.LIZLLL(getActivity());
            return;
        }
        if (ABManager.getInstance().getBooleanValue(true, "profile_low_active_layout_degrade_ab", 31744, false) && uV()) {
            return;
        }
        if (InterfaceC152900bU.LIZ != -1) {
            if (System.currentTimeMillis() - Keva.getRepo("ab_repo_cold_boot").getLong("preload_profile", 0L) > r5 * 24 * 60 * 60 * 1000) {
                return;
            }
        }
        final FragmentActivity activity2 = getActivity();
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        if (((Boolean) FixProfileLegoLeakSetting.LIZ.getValue()).booleanValue()) {
            ProfilePreloadTask profilePreloadTask = new ProfilePreloadTask(activity2);
            this.B = profilePreloadTask;
            transaction.add((LegoTask) profilePreloadTask);
        } else {
            transaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.3
                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
                public final /* synthetic */ Worker.Result doWork() {
                    return LegoTask.CC.$default$doWork(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Condition getCondition() {
                    return LegoTask.CC.$default$getCondition(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ int getPriority() {
                    return LegoTask.CC.$default$getPriority(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ResourceType getResourceType() {
                    return LegoTask.CC.$default$getResourceType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ScheduleType getScheduleType() {
                    return LegoTask.CC.$default$getScheduleType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ int getState() {
                    return LegoTask.CC.$default$getState(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Worker getWorker() {
                    LegoComponent.CC.$default$getWorker(this);
                    return this;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final String key() {
                    return "ProfilePreloadTask";
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ ProcessType process() {
                    return ProcessType.MAIN;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ boolean serialExecute() {
                    return LegoTask.CC.$default$serialExecute(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ int targetProcess() {
                    return LegoComponent.CC.$default$targetProcess(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ TriggerType triggerType() {
                    return TriggerType.TASK_BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final WorkType type() {
                    return WorkType.BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(Context context) {
                    C19394710nW.LIZIZ(activity2);
                }
            });
        }
        transaction.commit();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        if (getActivity() != null && !KV()) {
            Integer numLJFF = C2209221BRt.Yk1(requireActivity()).d.LJFF("page_profile");
            boolean z4 = true;
            if (numLJFF != null && i == numLJFF.intValue()) {
                z = true;
            } else {
                z = false;
            }
            this.k = z;
            Integer numValueOf = Integer.valueOf(i);
            if (GV() && !this.A) {
                boolean zEquals = numValueOf.equals(C2209221BRt.Yk1(requireActivity()).d.LJFF("page_profile"));
                if (this.f11789m && !numValueOf.equals(C2209221BRt.Yk1(requireActivity()).d.LJFF("page_profile"))) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!zEquals && !z3) {
                    z2 = false;
                } else {
                    z2 = true;
                    this.A = true;
                }
            } else {
                z2 = false;
            }
            if (z2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(zV());
                sb.append("\tdo onPageSwipStart first before selected\tonPageDisplay: ");
                sb.append(this.k);
                sb.append("\tonPageSelected position:");
                sb.append(i);
                PandaLog.LIZLLL("ProfilePageFragmentV2", StringBuilderCache.release(sb));
                if (this.f11789m || !this.y) {
                    z4 = false;
                }
                FV(z4);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(zV());
            sb2.append("\tonPageDisplay: ");
            sb2.append(this.k);
            sb2.append("\tonPageSelected position:");
            sb2.append(i);
            PandaLog.LIZLLL("ProfilePageFragmentV2", StringBuilderCache.release(sb2));
            if (this.k) {
                int i2 = C1289590jYQ.LIZIZ;
                FpsMonitorFactory.LIZ("transition_profile").start();
                C1275900jCL.LIZ(2);
            } else {
                int i3 = C1289590jYQ.LIZIZ;
                FpsMonitorFactory.LIZ("transition_profile").stop();
            }
            ProfilePageDelegate profilePageDelegate = this.d;
            if (profilePageDelegate != null) {
                if (this.k && ProfilePageDelegate.LoadAwemeTiming.OnPageSwipSelected.equals(profilePageDelegate.LJIIIZ(this.h)) && !C10RI.LJIILLIIL(this.h, this.d.LJ())) {
                    this.d.LJIIIIZZ(this.h);
                }
                this.d.LJIIJ(this.k);
            }
        }
    }

    public void wV(Aweme aweme) {
        PageStatus pageStatus;
        int i;
        int i2;
        if (isViewValid() && aweme != null && !C10RI.LJIILLIIL(aweme, this.h)) {
            if (!C10RI.LJIILLIIL(aweme, this.h)) {
                PageStatus[] pageStatusArrValues = PageStatus.values();
                int length = pageStatusArrValues.length;
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    if (i4 < length) {
                        pageStatus = pageStatusArrValues[i4];
                        if (pageStatus.isBelongToMe(aweme)) {
                            break;
                        } else {
                            i4++;
                        }
                    } else {
                        pageStatus = PageStatus.PAGE_USER;
                        break;
                    }
                }
                FpsControlFrameLayout fpsControlFrameLayout = this.r;
                if (PageStatus.PAGE_USER.equals(pageStatus)) {
                    i = 0;
                } else {
                    i = 8;
                }
                ViewUtils.LJIILIIL(fpsControlFrameLayout, i);
                FpsControlFrameLayout fpsControlFrameLayout2 = this.s;
                if (PageStatus.PAGE_MY.equals(pageStatus)) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                ViewUtils.LJIILIIL(fpsControlFrameLayout2, i2);
                FrameLayout frameLayout = this.f11790t;
                if (BV(pageStatus)) {
                    i3 = 8;
                }
                ViewUtils.LJIILIIL(frameLayout, i3);
                if (BV(pageStatus)) {
                    if (this.d != null && !BV(this.c)) {
                        vV(this.d);
                        HV();
                    }
                    this.d = CV(pageStatus);
                } else if (pageStatus.equals(this.c)) {
                    this.d.LJIILLIIL();
                } else {
                    ProfilePageDelegate profilePageDelegate = this.d;
                    if (profilePageDelegate != null) {
                        vV(profilePageDelegate);
                        HV();
                    }
                    ProfilePageDelegate profilePageDelegateCV = CV(pageStatus);
                    this.d = profilePageDelegateCV;
                    Fragment fragmentLJII = profilePageDelegateCV.LJII(getArguments(), aweme);
                    if (fragmentLJII != null) {
                        try {
                            this.n = fragmentLJII;
                            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                            fragmentTransactionBeginTransaction.add(R.id.u0e, fragmentLJII);
                            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pro73", "afr", "java/lang/Exception", ProfileManager.VERSION);
                            CrashlyticsWrapper.catchException(e);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
                this.c = pageStatus;
            }
            this.h = aweme;
            ProfilePageDelegate profilePageDelegate2 = this.d;
            if (profilePageDelegate2 != null && ProfilePageDelegate.LoadAwemeTiming.OnAwemeChanged.equals(profilePageDelegate2.LJIIIZ(aweme)) && !C10RI.LJIILLIIL(this.h, this.d.LJ())) {
                this.d.LJIIIIZZ(aweme);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(zV());
            sb.append("\tdoAwemeChange over: \tawemeId=");
            sb.append(aweme.getAid());
            PandaLog.LIZLLL("ProfilePageFragmentV2", StringBuilderCache.release(sb));
        }
    }

    public final void xV(String str, boolean z) {
        boolean z2;
        if (getActivity() != null) {
            AbstractC21647719h2 abstractC21647719h2 = this.j;
            if (!z) {
                z2 = true;
            } else {
                z2 = false;
            }
            abstractC21647719h2.Ol1(str, z2);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
            try {
                setArguments(arguments);
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pro73", "ovcr", "java/lang/RuntimeException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(new Throwable(e), "ProfilePageFragmentV2 onViewCreated setArguments error");
            }
        }
        this.l = arguments.getBoolean("from_slides_view_pager", false);
        C0XT6 c0xt6 = C0XT5.LIZ;
        BootHomeStyleService.Companion companion = BootHomeStyleService.LIZ;
        companion.getClass();
        if (!BootHomeStyleService.Companion.LIZ().LIZLLL("profile")) {
            C2002107m4.Yk1(getActivity(), this, this);
        }
        this.j = AbstractC21647719h2.Ql1(getActivity());
        C21626919dg c21626919dgLIZ = C0M4G.LIZ(getActivity());
        AObjectS175S0100000_38 aObjectS175S0100000_38 = new AObjectS175S0100000_38(arguments, 161);
        c21626919dgLIZ.getClass();
        c21626919dgLIZ.f.observe(this, aObjectS175S0100000_38);
        if (getActivity() instanceof C0LNI) {
            InterfaceC1296730jjw interfaceC1296730jjwLIZ = C0LNH.LIZ(getActivity());
            if (interfaceC1296730jjwLIZ != null && !JV()) {
                interfaceC1296730jjwLIZ.addOnPageChangeListener(this);
            }
        } else {
            CrashlyticsWrapper.catchException(new RuntimeException("无法监听滑动"));
        }
        companion.getClass();
        if (BootHomeStyleService.Companion.LIZ().LIZLLL("profile")) {
            C2002107m4.bl1(getActivity()).observe(this, new AObjectS144S0100000_4((InterfaceC2137908Ja) this, 277), true);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        CheckHiddenFrameLayout checkHiddenFrameLayout = new CheckHiddenFrameLayout(layoutInflater.getContext());
        FpsControlFrameLayout fpsControlFrameLayout = new FpsControlFrameLayout(layoutInflater.getContext());
        this.s = fpsControlFrameLayout;
        fpsControlFrameLayout.setFpsGroup("fps_scroll_switch");
        FpsControlFrameLayout fpsControlFrameLayout2 = new FpsControlFrameLayout(layoutInflater.getContext());
        this.r = fpsControlFrameLayout2;
        fpsControlFrameLayout2.setFpsGroup("fps_scroll_switch");
        this.f11790t = new FrameLayout(layoutInflater.getContext());
        checkHiddenFrameLayout.addView(this.s, new FrameLayout.LayoutParams(-1, -1));
        checkHiddenFrameLayout.addView(this.r, new FrameLayout.LayoutParams(-1, -1));
        checkHiddenFrameLayout.addView(this.f11790t, new FrameLayout.LayoutParams(-1, -1));
        FpsControlFrameLayout fpsControlFrameLayout3 = this.r;
        fpsControlFrameLayout3.setId(R.id.u0i);
        SceneContextHookUtil.setViewInvokePoint(fpsControlFrameLayout3, "com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.onCreateView()");
        FpsControlFrameLayout fpsControlFrameLayout4 = this.s;
        fpsControlFrameLayout4.setId(R.id.u0d);
        SceneContextHookUtil.setViewInvokePoint(fpsControlFrameLayout4, "com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.onCreateView()");
        FrameLayout frameLayout = this.f11790t;
        frameLayout.setId(R.id.u0e);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.onCreateView()");
        return checkHiddenFrameLayout;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        if (!this.l && !C2209221BRt.Yk1(requireActivity()).f.LIZIZ("page_profile")) {
            return;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (GV() && !this.A && numValueOf.equals(C2209221BRt.Yk1(requireActivity()).d.LJFF("page_feed")) && f > 0.0f) {
            this.A = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(zV());
            sb.append("\tonPageScrolled to onPageSwipStart\toffset: ");
            sb.append(f);
            sb.append("\tposition:");
            sb.append(i);
            PandaLog.LIZLLL("ProfilePageFragmentV2", StringBuilderCache.release(sb));
            FV(!this.f11789m);
        }
    }
}
