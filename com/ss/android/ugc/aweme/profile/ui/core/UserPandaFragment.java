package com.ss.android.ugc.aweme.profile.ui.core;

import O.O;
import X.AbstractC19287710Rc;
import X.AbstractC19346510fk;
import X.AbstractC21647719h2;
import X.AnonymousClass1955;
import X.C00EH;
import X.C018I;
import X.C029J;
import X.C08CP;
import X.C08CQ;
import X.C098S;
import X.C0G0D;
import X.C0LXI;
import X.C0M3Z;
import X.C0W3G;
import X.C1022800cc7;
import X.C103Q;
import X.C1050920dLT;
import X.C108N;
import X.C10PX;
import X.C10RI;
import X.C10S4;
import X.C10TV;
import X.C10TZ;
import X.C10VI;
import X.C10VM;
import X.C10W6;
import X.C10ZO;
import X.C112J;
import X.C112K;
import X.C1257590iio;
import X.C1267820izJ;
import X.C1289380jY5;
import X.C1289590jYQ;
import X.C1690690tzM;
import X.C1697090u9g;
import X.C192232102h;
import X.C19288310Ri;
import X.C19290610Sf;
import X.C19291410Sn;
import X.C19293210Tf;
import X.C19305310Xw;
import X.C19305410Xx;
import X.C19339310ea;
import X.C19346410fj;
import X.C19347410ft;
import X.C19347510fu;
import X.C19348110g0;
import X.C19348710g6;
import X.C19353610gt;
import X.C19358210hd;
import X.C19361010i5;
import X.C19361110i6;
import X.C19386010m7;
import X.C19430510tI;
import X.C194921117s;
import X.C1968607gf;
import X.C19818112Zc;
import X.C1DCZ;
import X.C1DY8;
import X.C20210913vs;
import X.C21629419e5;
import X.C2263631Dc6;
import X.C2265801Dfb;
import X.C2401111IsM;
import X.C382720Esl;
import X.C556160Lkp;
import X.C565630M0g;
import X.C786380UmH;
import X.C845903Cc;
import X.C895903Vi;
import X.C934330aJQ;
import X.InterfaceC19280110Oe;
import X.InterfaceC19289810Rx;
import X.InterfaceC19292210Sv;
import X.InterfaceC19347310fs;
import X.InterfaceC786330UmC;
import Y.AConsumerS106S0100000_19;
import Y.AFunctionS452S0100000_19;
import Y.AObjectS175S0100000_38;
import Y.AObjectS327S0100000_38;
import Y.AObjectS75S0200000_19;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.btm.api.FragmentPageInstance;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.android.btm.api.viewpager.BtmViewPagerUtils;
import com.bytedance.android.btm.api.viewpager.IBtmFragment;
import com.bytedance.android.live.base.event.RoomStatusEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.analysis.Analysis;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.classpreload.TriggerEvent;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.service.IAdShowUtilsService;
import com.ss.android.ugc.aweme.commercialize.utils.AdShowUtilsServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CoCreateAvatarExchangeSettings;
import com.ss.android.ugc.aweme.experiment.CoCreateSecUidFixDisable;
import com.ss.android.ugc.aweme.experiment.ProfileSingleUserPageRequestOpt;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Anchor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.IVideoSpeedService;
import com.ss.android.ugc.aweme.feed.service.VideoSpeedService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateApi;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateRequest;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import com.ss.android.ugc.aweme.metrics.StayTimeEvent;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.profile.ThanksDiggDialogTrigger;
import com.ss.android.ugc.aweme.profile.event.ProfileMobEvent;
import com.ss.android.ugc.aweme.profile.event.ProfileMobEventV2;
import com.ss.android.ugc.aweme.profile.experiment.ProfileFunctionAreaRefactorExperiment;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.ProfileMoreItemViewModel;
import com.ss.android.ugc.aweme.profile.model.ProfileShareAwemeListViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaAdBottomContainer;
import com.ss.android.ugc.aweme.profile.panda.PandaAdHalfWebPageContainer;
import com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager;
import com.ss.android.ugc.aweme.profile.panda.PandaUserBottomArea;
import com.ss.android.ugc.aweme.profile.panda.core.ObserveUserType;
import com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.settings.ProfileLoadFullUserFixSetting;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabManager;
import com.ss.android.ugc.aweme.profile.ui.UserProfileActivity;
import com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment;
import com.ss.android.ugc.aweme.profile.util.ProfileSchemaKey;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileViewModel;
import com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.services.IMainService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.video.opt.VideoPlayOptKt;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.CooperationInfoStruct;
import com.ss.ugc.aweme.MateRelationStructData;
import com.ss.ugc.aweme.PrivateRelationStruct;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.io.Serializable;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS242S0300000_19;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS89S1000000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public class UserPandaFragment extends BasePandaFragment implements InterfaceC19292210Sv, IBtmFragment, C0W3G {
    public Aweme A;
    public boolean B;
    public long C;
    public boolean D;
    public User E;
    public AnalysisStayTimeFragmentComponent F;
    public C19346410fj I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f11913J;
    public boolean L;
    public boolean M;
    public final C19348710g6 N;

    /* renamed from: O, reason: collision with root package name */
    public final C10PX f11914O;
    public Aweme P;
    public final IMainService Q;
    public C0LXI R;
    public final C19339310ea S;
    public final Lazy T;
    public boolean U;
    public User q;
    public boolean r;
    public boolean s;
    public InterfaceC19347310fs u;
    public boolean w;
    public boolean x;
    public boolean y;
    public User z;

    /* renamed from: t, reason: collision with root package name */
    public final int f11915t = 1;
    public final int v = 2;
    public long G = -1;
    public long H = -1;
    public final C19347410ft K = new Object() { // from class: X.10ft
    };

    @Override // com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/ui/core/UserPandaFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "UserPandaFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment
    public final boolean wV() {
        return false;
    }

    @Override // com.bytedance.android.btm.api.viewpager.IBtmFragment
    public final Boolean disableUserVisibleHint() {
        return Boolean.TRUE;
    }

    public final C08CQ GV() {
        return C08CP.LIZ(new ALambdaS922S0100000_38(this, 773));
    }

    public final boolean KV() {
        C10TZ c10tz = this.f;
        if (c10tz != null) {
            return c10tz.i;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.analysis.AnalysisProvider
    public final Analysis getAnalysis() {
        Analysis analysis = new Analysis();
        analysis.setLabelName("others_homepage");
        return analysis;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C19291410Sn c19291410SnLIZLLL = C19288310Ri.LIZLLL(this);
        if (c19291410SnLIZLLL != null) {
            c19291410SnLIZLLL.LIZ();
        }
    }

    public final void YV() {
        User user = this.z;
        if (user != null && user.getVerificationType() == 2) {
            this.H = System.currentTimeMillis();
        }
    }

    public final void Yg() {
        PandaProfileUserPager pandaProfileUserPager;
        InterfaceC19289810Rx interfaceC19289810Rx;
        C10TZ c10tz = this.f;
        if (c10tz != null && (pandaProfileUserPager = (PandaProfileUserPager) c10tz.LIZLLL(PandaProfileUserPager.class)) != null && (interfaceC19289810Rx = (InterfaceC19289810Rx) pandaProfileUserPager.LJLIIIL().LJ(InterfaceC19289810Rx.class)) != null) {
            interfaceC19289810Rx.Yg();
        }
    }

    public final void PV() {
        String authorUid;
        if (this.G > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.G;
            if (jCurrentTimeMillis > 0) {
                User user = this.z;
                C19348710g6 c19348710g6 = this.N;
                if (C10W6.LJJI(user) && c19348710g6 != null) {
                    Aweme aweme = c19348710g6.LIZIZ;
                    if (aweme == null) {
                        authorUid = "";
                    } else {
                        authorUid = aweme.getAuthorUid();
                    }
                    C19305310Xw.LIZJ(user, c19348710g6.LJJIJIIJIL, c19348710g6.LJIJ, c19348710g6.LIZJ, authorUid, jCurrentTimeMillis);
                }
            }
            this.G = -1L;
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.10ea] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.10ft] */
    public UserPandaFragment() {
        PublishSubject<TriggerEvent> publishSubject = C1267820izJ.LIZ;
        C1267820izJ.LIZ(TriggerEvent.ON_CREATE_USER_PROFILE_FRAGMENT_INSTANCE);
        C1257590iio.LIZ("user_profile_newinstance");
        this.N = new C19348710g6();
        this.f11914O = new C10PX(0);
        this.Q = MainServiceImpl.createIMainServicebyMonsterPlugin(false);
        this.S = new JsEventSubscriber() { // from class: X.10ea
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                XReadableMap params;
                String string;
                String uid;
                String secUid;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual(jsEvent.getEventName(), "profile_js_block_event") && (params = jsEvent.getParams()) != null) {
                    int i = params.getInt("status");
                    XReadableMap params2 = jsEvent.getParams();
                    if (params2 != null && (string = params2.getString("user_id")) != null) {
                        User user = this.a.z;
                        if (user != null) {
                            uid = user.getUid();
                        } else {
                            uid = null;
                        }
                        if (Intrinsics.areEqual(string, uid)) {
                            UserPandaFragment userPandaFragment = this.a;
                            User user2 = userPandaFragment.z;
                            if (user2 == null || (secUid = user2.getSecUid()) == null) {
                                secUid = "";
                            }
                            userPandaFragment.HV(new C1050920dLT(string, secUid, i, "js bridge"));
                        }
                    }
                }
            }
        };
        this.T = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(482));
    }

    public final void NV() {
        User user = this.z;
        if (user != null && this.H > 0 && user.getVerificationType() == 2) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.H;
            if (jCurrentTimeMillis > 0) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "musician_personal_homepage");
                eventMapBuilderNewBuilder.appendParam("musician_id", user.getUid());
                eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
                eventMapBuilderNewBuilder.appendParam("previous_page", this.N.LJFF);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("musician_homepage_stay_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment", "com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment", "logMusicianPageStayDuration", "()V", "0");
            }
            this.H = -1L;
        }
    }

    public final void clearData() {
        this.x = false;
        this.D = false;
        this.y = false;
        this.z = null;
        this.E = null;
        this.L = false;
        C10TZ c10tz = this.f;
        if (c10tz != null) {
            c10tz.LIZIZ();
        }
        C19361110i6 c19361110i6LIZ = C19293210Tf.LIZ(this, false);
        c19361110i6LIZ.LJIJI = 0;
        ((HashMap) c19361110i6LIZ.LJIIJ).clear();
        ((HashMap) c19361110i6LIZ.LJIIJJI).clear();
        ((HashMap) c19361110i6LIZ.LJIIL).clear();
        ((HashMap) c19361110i6LIZ.LJIILIIL).clear();
        ((HashMap) c19361110i6LIZ.LJIILJJIL).clear();
        ((HashMap) c19361110i6LIZ.LJIILLIIL).clear();
        ((HashMap) c19361110i6LIZ.LJIILL).clear();
        ((HashMap) c19361110i6LIZ.LJIIZILJ).clear();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onPause() {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        super.onPause();
        C1289380jY5.LJ(0, "profile", "info");
        C19353610gt.LIZIZ("others_homepage");
        if (this.r) {
            VideoPlayOptKt.LIZLLL(true);
            InterfaceC19347310fs interfaceC19347310fs = this.u;
            if (interfaceC19347310fs != null) {
                interfaceC19347310fs.onPause();
            }
        }
        PV();
        NV();
        C19346410fj c19346410fj = this.I;
        if (c19346410fj != null && (mutableLiveData2 = c19346410fj.a) != null) {
            mutableLiveData2.setValue(Boolean.FALSE);
        }
        C19346410fj c19346410fj2 = this.I;
        if (c19346410fj2 != null && (mutableLiveData = c19346410fj2.a) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
        C0LXI c0lxi = this.R;
        if (c0lxi != null) {
            c0lxi.Yk1(new AbstractC19346510fk() { // from class: X.10fn
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void EV() {
        /*
            r10 = this;
            com.ss.android.ugc.aweme.profile.model.User r0 = r10.z
            if (r0 == 0) goto L7f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.profile.model.GeneralPermission r0 = r0.getGeneralPermission()
            if (r0 == 0) goto L7f
            com.ss.android.ugc.aweme.profile.model.User r0 = r10.z
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.profile.model.GeneralPermission r0 = r0.getGeneralPermission()
            r2 = 0
            if (r0 == 0) goto L8c
            java.lang.String r0 = r0.getProfileToast()
        L1d:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L7f
            androidx.fragment.app.FragmentActivity r1 = r10.getActivity()
            com.ss.android.ugc.aweme.profile.model.User r0 = r10.z
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.profile.model.GeneralPermission r0 = r0.getGeneralPermission()
            if (r0 == 0) goto L36
            java.lang.String r2 = r0.getProfileToast()
        L36:
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNegativeToast(r1, r2)
            r0.show()
            java.lang.String r3 = "show_punish_toast"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = new com.ss.android.ugc.aweme.app.event.EventMapBuilder
            r2.<init>()
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "others_homepage"
            r2.appendParam(r1, r0)
            com.ss.android.ugc.aweme.profile.model.User r1 = r10.z
            com.ss.android.ugc.aweme.profile.model.GeneralPermission r0 = r1.getGeneralPermission()
            if (r0 == 0) goto L89
            com.ss.android.ugc.aweme.profile.model.GeneralPermission r0 = r1.getGeneralPermission()
            int r1 = r0.getFollowToastType()
            r0 = 1
            if (r1 == r0) goto L86
            r0 = 2
            if (r1 == r0) goto L83
            r0 = 3
            if (r1 == r0) goto L80
            r0 = 4
            if (r1 != r0) goto L89
            java.lang.String r1 = "viewmodeB"
        L69:
            java.lang.String r0 = "show_type"
            r2.appendParam(r0, r1)
            java.util.Map r4 = r2.builder()
            java.lang.String r5 = "com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment"
            java.lang.String r6 = "com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment"
            java.lang.String r7 = "checkUserPenalty"
            java.lang.String r8 = "()V"
            java.lang.String r9 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r3, r4, r5, r6, r7, r8, r9)
        L7f:
            return
        L80:
            java.lang.String r1 = "viewmodeA"
            goto L69
        L83:
            java.lang.String r1 = "suspend"
            goto L69
        L86:
            java.lang.String r1 = "ban"
            goto L69
        L89:
            java.lang.String r1 = ""
            goto L69
        L8c:
            r0 = r2
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment.EV():void");
    }

    public final void OV() {
        String uid;
        String str;
        String str2;
        String str3;
        String authorUid;
        if (this.z == null) {
            return;
        }
        this.G = System.currentTimeMillis();
        User user = this.z;
        C19348710g6 c19348710g6 = this.N;
        if (C10W6.LJJI(user) && c19348710g6 != null) {
            Aweme aweme = c19348710g6.LIZIZ;
            if (aweme == null) {
                authorUid = "";
            } else {
                authorUid = aweme.getAuthorUid();
            }
            C19305310Xw.LIZIZ(user, c19348710g6.LJJIJIIJIL, c19348710g6.LJIJ, c19348710g6.LIZJ, authorUid);
        }
        User user2 = this.z;
        String str4 = null;
        if (user2 != null) {
            uid = user2.getUid();
        } else {
            uid = null;
        }
        C19348710g6 c19348710g62 = this.N;
        if (uid != null && Intrinsics.areEqual(uid, C934330aJQ.LIZ) && (str = C934330aJQ.LIZIZ) != null && uid != null && Intrinsics.areEqual(uid, C934330aJQ.LIZ) && (str2 = C934330aJQ.LIZJ) != null && Intrinsics.areEqual(C934330aJQ.LJ, "vs")) {
            C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ("homepage_ad", "othershow", str, str2, null, null);
            c19818112ZcLIZ.LIZJ(C934330aJQ.LJI, "room_id");
            c19818112ZcLIZ.LIZJ(C934330aJQ.LJFF, "vs_episode_id");
            c19818112ZcLIZ.LIZJ(uid, "author_id");
            if (c19348710g62 != null) {
                str3 = c19348710g62.LJFF;
            } else {
                str3 = null;
            }
            c19818112ZcLIZ.LIZJ(str3, "enter_from_merge");
            if (c19348710g62 != null) {
                str4 = c19348710g62.LJIL;
            }
            c19818112ZcLIZ.LIZJ(str4, "enter_from_method");
            c19818112ZcLIZ.LIZLLL("vs_video_native_action", "event_type");
            c19818112ZcLIZ.LJIIIZ();
        }
    }

    public final void RV() throws JSONException {
        String string = null;
        if (TextUtils.equals(this.n.LIZIZ().get("mb_auto"), ProfileManager.VERSION)) {
            ProfileMobEventV2.Name name = ProfileMobEventV2.Name.enter_personal_detail;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.N.LJIJ);
            eventMapBuilderNewBuilder.appendParam("enter_method", this.N.LJJIJIIJIL);
            eventMapBuilderNewBuilder.appendParam("user_id", this.N.LJJIIZI);
            eventMapBuilderNewBuilder.appendParam("to_user_id", this.N.LJJIIZI);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            ProfileMobEventV2.LIZJ(name, mapBuilder, this.n.LIZIZ(), null);
            return;
        }
        if (!this.x || !KV() || !isViewValid() || this.L || TextUtils.isEmpty(this.N.LJLJL)) {
            return;
        }
        this.L = true;
        try {
            JSONObject jSONObject = new JSONObject(URLDecoder.decode(this.N.LJLJL, "UTF-8"));
            jSONObject.put("enter_from", this.N.LJIJ);
            jSONObject.put("user_id", this.N.LJJIIZI);
            if (!jSONObject.has("relation_tag")) {
                User user = this.z;
                if (user != null) {
                    string = Integer.valueOf(user.getFollowStatus()).toString();
                }
                jSONObject.put("relation_tag", string);
            }
            jSONObject.put("to_user_id", this.N.LJJIIZI);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", jSONObject, "com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment", "com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment", "mobProfileEnterByMobReport", "()V", "0");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.co.use5", "mproenbmr", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void SV() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.profile.model.User r0 = r5.z
            if (r0 != 0) goto L5
            return
        L5:
            boolean r0 = X.C19315810an.LIZIZ(r0)
            if (r0 == 0) goto L1a
            com.ss.android.ugc.aweme.profile.model.User r0 = r5.z
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = X.C19294910Tw.LJFF(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L2f
        L1a:
            com.ss.android.ugc.aweme.profile.model.User r0 = r5.z
            boolean r0 = X.C19315810an.LIZJ(r0)
            if (r0 != 0) goto L2f
            com.ss.android.ugc.aweme.profile.model.User r0 = r5.z
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = r0.getNewFriendType()
            int r0 = r5.f11915t
            if (r1 != r0) goto L97
        L2f:
            com.ss.android.ugc.aweme.profile.model.User r0 = r5.z
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = com.ss.android.ugc.aweme.userservice.api.UserNameUtils.LIZLLL(r0)
            int r0 = r0.length()
            r1 = 1
            if (r0 != 0) goto L97
            java.util.Set<java.lang.String> r0 = X.C10XT.j
            com.ss.android.ugc.aweme.profile.model.User r0 = r5.z
            boolean r0 = X.C19285610Qh.LIZ(r0, r1)
            if (r0 != 0) goto L97
            com.bytedance.keva.Keva r0 = X.C08CJ.LIZ
            com.ss.android.ugc.aweme.profile.model.User r0 = r5.z
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r4 = r0.getUid()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r3 = ""
            if (r0 == 0) goto L62
            java.lang.String r0 = r0.getCurUserId()
            if (r0 != 0) goto L63
        L62:
            r0 = r3
        L63:
            int r0 = r0.length()
            if (r0 == 0) goto L97
            if (r4 == 0) goto L97
            int r0 = r4.length()
            if (r0 == 0) goto L97
            com.bytedance.keva.Keva r2 = X.C08CJ.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            if (r0 == 0) goto L84
            java.lang.String r0 = r0.getCurUserId()
            if (r0 == 0) goto L84
            r3 = r0
        L84:
            r1.append(r3)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            int r0 = X.C08CJ.LIZ(r4)
            int r0 = r0 + 1
            r2.storeInt(r1, r0)
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment.SV():void");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        List<PrivateRelationStruct> list;
        String uid;
        super.onDestroyView();
        this.y = false;
        SV();
        if (this.z != null) {
            C1DY8 c1dy8LIZ = C1DY8.LIZ();
            User user = this.z;
            Intrinsics.checkNotNull(user);
            String uid2 = user.getUid();
            if (((HashSet) c1dy8LIZ.LIZ).contains(uid2)) {
                ((HashSet) c1dy8LIZ.LIZ).remove(uid2);
            }
            IUserService iUserService = C556160Lkp.LIZ;
            User user2 = this.z;
            Intrinsics.checkNotNull(user2);
            iUserService.LJJIFFI(user2);
            User user3 = this.z;
            Intrinsics.checkNotNull(user3);
            iUserService.LJJJLIIL(user3);
            User user4 = this.z;
            if (user4 != null && (list = user4.privateRelationList) != null) {
                for (PrivateRelationStruct privateRelationStruct : list) {
                    int i = privateRelationStruct.relationType;
                    if (i == 2) {
                        String uid3 = user4.getUid();
                        if (uid3 != null) {
                            C556160Lkp.LIZ.LJJIIZ(new C845903Cc(uid3, privateRelationStruct.relationValue));
                        }
                    } else if (i == 1 && (uid = user4.getUid()) != null) {
                        C556160Lkp.LIZ.LJJJJJL(new C845903Cc(uid, privateRelationStruct.relationValue));
                    }
                }
            }
        }
        if (this.z != null && this.N.LJJLIIIJJI) {
            IMiniAppService service = MiniAppServiceProxy.inst().getService();
            User user5 = this.z;
            Intrinsics.checkNotNull(user5);
            service.notifyFollowAwemeState(user5.getFollowStatus());
        }
        VideoPlayOptKt.LIZLLL(true);
        EventCenter.unregisterJsEventSubscriber("profile_js_block_event", this.S);
        if (ProfileSingleUserPageRequestOpt.LIZ() && (getActivity() instanceof UserProfileActivity)) {
            C19386010m7 c19386010m7 = C19347510fu.LIZ;
            c19386010m7.LIZIZ.LIZJ(c19386010m7.LIZ);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        MutableLiveData<Boolean> mutableLiveData;
        String value;
        C19346410fj c19346410fj;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<String> mutableLiveData3;
        String value2;
        MutableLiveData<String> mutableLiveData4;
        C19361010i5 c19361010i5 = C19348110g0.LIZIZ;
        if (c19361010i5 != null) {
            c19361010i5.LIZ.LIZ(null, "event_panda_fragment_onresume_begin");
        }
        super.onResume();
        if (this.r) {
            OV();
            YV();
            VideoPlayOptKt.LIZLLL(false);
            C19346410fj c19346410fj2 = this.I;
            if (c19346410fj2 != null && c19346410fj2.b != null) {
                if (c19346410fj2 != null && (mutableLiveData4 = c19346410fj2.b) != null) {
                    value2 = mutableLiveData4.getValue();
                } else {
                    value2 = null;
                }
                if (TextUtils.equals(value2, "page_profile")) {
                    C2265801Dfb.LIZ("user_profile");
                }
            }
            InterfaceC19347310fs interfaceC19347310fs = this.u;
            if (interfaceC19347310fs != null) {
                interfaceC19347310fs.onResume();
            }
        }
        C19346410fj c19346410fj3 = this.I;
        if (c19346410fj3 != null && (c19346410fj3.c.getValue() == null || c19346410fj3.c.getValue().booleanValue())) {
            C19346410fj c19346410fj4 = this.I;
            if (c19346410fj4 != null && (mutableLiveData3 = c19346410fj4.b) != null) {
                value = mutableLiveData3.getValue();
            } else {
                value = null;
            }
            if (TextUtils.equals(value, "page_profile") && (c19346410fj = this.I) != null && (mutableLiveData2 = c19346410fj.a) != null) {
                mutableLiveData2.setValue(Boolean.TRUE);
            }
        }
        C19346410fj c19346410fj5 = this.I;
        if (c19346410fj5 != null && (mutableLiveData = c19346410fj5.a) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        if (this.M) {
            this.M = false;
            C10TZ c10tz = this.f;
            if (c10tz != null) {
                c10tz.LJJIIZI(getUserVisibleHint());
            }
        }
        C0LXI c0lxi = this.R;
        if (c0lxi != null) {
            c0lxi.Yk1(new AbstractC19346510fk() { // from class: X.10fo
            });
        }
        C19361010i5 c19361010i52 = C19348110g0.LIZIZ;
        if (c19361010i52 != null) {
            c19361010i52.LIZ.LIZ(null, "event_panda_fragment_onresume_end");
        }
    }

    public final HashMap<String, String> FV() {
        List<CardEntry> list;
        String str;
        String str2;
        User user;
        String string;
        String string2;
        String string3;
        HashMap map = new HashMap();
        map.put("initial_container", "others_homepage");
        String str3 = this.N.LJJIIZI;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        map.put("initial_merchant_user_id", str3);
        String str5 = this.N.LJJIIZI;
        if (str5 == null) {
            str5 = "";
        }
        map.put("initial_to_user_id", str5);
        String str6 = this.N.LJIL;
        if (str6 == null) {
            str6 = "";
        }
        map.put("initial_container_enter_method", str6);
        C19348710g6 c19348710g6 = this.N;
        String str7 = c19348710g6.LJIJ;
        if (str7 == null && (str7 = c19348710g6.LJI) == null) {
            str7 = "";
        }
        map.put("initial_container_enter_page", str7);
        Aweme aweme = this.N.LIZIZ;
        if (aweme != null) {
            String groupIdForMob = aweme.getGroupIdForMob();
            if (groupIdForMob == null) {
                groupIdForMob = "";
            }
            map.put("initial_group_id", groupIdForMob);
        }
        Bundle arguments = getArguments();
        if (arguments != null && (string3 = arguments.getString("material_id")) != null) {
            map.put("material_id", string3);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string2 = arguments2.getString("poi_id")) != null) {
            map.put("material_poi_id", string2);
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (string = arguments3.getString("life_scan_log_extra")) != null) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    map.put(itKeys.next(), jSONObject.optString(string));
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ui.co.use5", "getra1sesma", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        C19348710g6 c19348710g62 = this.N;
        if (c19348710g62 != null && (user = c19348710g62.LJJLL) != null) {
            list = user.cardEntries;
        } else {
            list = null;
        }
        Integer numLJ = C10RI.LJ(list);
        if (numLJ != null && 2 == numLJ.intValue()) {
            C19348710g6 c19348710g63 = this.N;
            if (c19348710g63 != null && (str2 = c19348710g63.LJJIIZI) != null) {
                str4 = str2;
            }
            map.put("initial_assi_user_id", str4);
        } else if (numLJ != null && 1 == numLJ.intValue()) {
            C19348710g6 c19348710g64 = this.N;
            if (c19348710g64 != null && (str = c19348710g64.LJJIIZI) != null) {
                str4 = str;
            }
            map.put("initial_pro_user_id", str4);
        }
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("life_initial_info", FormatExtensionKtKt.toJSONString(map)));
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment
    public final void setUserVisibleHintCompat(boolean z) {
        super.setUserVisibleHintCompat(z);
        setUserVisibleHint(z);
    }

    public final void XV(String str) {
        this.N.LJIL = str;
        BV(new ALambdaS89S1000000_38(str, 10));
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment, androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        AnalysisStayTimeFragmentComponent analysisStayTimeFragmentComponent = this.F;
        if (analysisStayTimeFragmentComponent != null) {
            analysisStayTimeFragmentComponent.LIZIZ(!z);
        }
    }

    @Override // X.C0W3G
    public final void WO0(Exception exc) {
        this.w = true;
        this.x = true;
        C19353610gt.LIZIZ("others_homepage");
        C19293210Tf.LIZ(this, false).LJIIIIZZ(exc);
        C19361010i5 c19361010i5 = C19348110g0.LIZIZ;
        if (c19361010i5 != null) {
            c19361010i5.LJ(exc);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onAttach(activity);
        BV(new ALambdaS922S0100000_38(activity, 774));
    }

    @Subscribe(sticky = false)
    public final void onMobRequestIdEvent(C1968607gf event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!IMProxy.get().getExperimentService().LJLJJL()) {
            this.N.LJIIIIZZ = event.LIZ;
        }
    }

    @Subscribe(sticky = true)
    public final void onMobRequestIdEventSticky(C1968607gf event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (IMProxy.get().getExperimentService().LJLJJL()) {
            EventBusWrapper.removeStickyEvent(event);
            this.N.LJIIIIZZ = event.LIZ;
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putString("user_id_from_save_instance", this.N.LJJIIZI);
        outState.putString("sec_user_id_from_save_instance", this.N.LJJIJ);
        super.onSaveInstanceState(outState);
    }

    public final void setEventType(String str) {
        C19348710g6 c19348710g6 = this.N;
        c19348710g6.LJFF = str;
        c19348710g6.LJI = str;
        BV(new ALambdaS89S1000000_38(str, 9));
        C10PX c10px = this.f11914O;
        c10px.LIZLLL = str;
        c10px.LJFF = str;
    }

    public final void TV(boolean z) {
        FragmentActivity activity;
        String string;
        if (this.U || (activity = getActivity()) == null) {
            return;
        }
        if (!(activity instanceof UserProfileActivity) && !z) {
            return;
        }
        this.U = true;
        BtmSDKWrapper btmSDKWrapper = BtmSDKWrapper.INSTANCE;
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("source_btm_token");
        } else {
            string = null;
        }
        btmSDKWrapper.registerBtmPageOnCreate(new FragmentPageInstance(this, "a1128.b8274", true, false, true, string));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 58) {
            Object obj = event.LIZIZ;
            if (obj instanceof Aweme) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                Aweme aweme = (Aweme) obj;
                User user = this.z;
                if (user != null) {
                    Intrinsics.checkNotNull(user);
                    if (TextUtils.equals(user.getUid(), aweme.getAuthorUid())) {
                        C108N.LIZJ(-1);
                    }
                }
            }
        }
    }

    public final boolean JV(Aweme aweme) {
        CooperationInfoStruct cooperationInfoStruct;
        List<CoCreatorStruct> list;
        Aweme aweme2;
        CooperationInfoStruct cooperationInfoStruct2;
        List<CoCreatorStruct> list2;
        String profileUid = null;
        if (((Boolean) CoCreateSecUidFixDisable.LIZ.getValue()).booleanValue()) {
            Aweme aweme3 = this.N.LIZIZ;
            if (aweme3 != null) {
                profileUid = aweme3.getProfileUid();
            }
            if (TextUtils.isEmpty(profileUid) || (aweme2 = this.N.LIZIZ) == null || (cooperationInfoStruct2 = aweme2.cooperationInfo) == null || (list2 = cooperationInfoStruct2.coCreators) == null || true != (!list2.isEmpty()) || !CoCreateAvatarExchangeSettings.LIZ()) {
                return false;
            }
            return true;
        }
        if (aweme != null) {
            profileUid = aweme.getProfileUid();
        }
        if (TextUtils.isEmpty(profileUid) || aweme == null || (cooperationInfoStruct = aweme.cooperationInfo) == null || (list = cooperationInfoStruct.coCreators) == null || true != (!list.isEmpty()) || !CoCreateAvatarExchangeSettings.LIZ()) {
            return false;
        }
        return true;
    }

    @Subscribe
    public final void onAntiCrawlerEvent(C2263631Dc6 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        if (str == null) {
            return;
        }
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("sec_user_id");
        String str2 = "0";
        if (queryParameter == null) {
            queryParameter = "0";
        }
        String queryParameter2 = uri.getQueryParameter("uid");
        if (queryParameter2 != null) {
            str2 = queryParameter2;
        }
        if (TextUtils.equals(queryParameter, this.N.LJJIJ) || TextUtils.equals(str2, this.N.LJJIIZI)) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/aweme/v1/user/profile/other/?", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/aweme/v1/aweme/post/?", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/aweme/v1/aweme/favorite/?", false, 2, (Object) null)) {
                EventBusWrapper.cancelEventDelivery(event);
                AV("UserProfileFragment_onAntiCrawlerEvent", true, null);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMsgFromRnAndH5(C895903Vi broadCastEvent) {
        String curUserId;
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
            String str = this.N.LJJIIZI;
            if (str == null) {
                str = "";
            }
            if (TextUtils.equals(curUserId, str)) {
                UV(1, "UserProfileFragment_onMsgFromRnAndH5", null);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        try {
            if ((!MainPageExperimentServiceImpl.LJI().LJFF() || !C2401111IsM.LIZIZ.LJJIL()) && (getActivity() instanceof UserProfileActivity) && bundle != null && !this.y) {
                String string = bundle.getString("user_id_from_save_instance", "");
                String string2 = bundle.getString("sec_user_id_from_save_instance", "");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("USER_ID_FROM_SAVE_INSTANCE: ");
                sb.append(string);
                StringBuilderCache.release(sb);
                Lazy lazy = PandaLog.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SEC_USER_ID_FROM_SAVE_INSTANCE: ");
                sb2.append(string2);
                StringBuilderCache.release(sb2);
                IV(string, string2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.co.use5", "ovsta1res17", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    public final void HV(C1050920dLT c1050920dLT) {
        PandaProfileUserPager pandaProfileUserPager;
        boolean z;
        User user = this.z;
        if (user != null && isViewValid() && c1050920dLT != null) {
            if (TextUtils.equals(user.getUid(), c1050920dLT.LIZ)) {
                if (c1050920dLT.LIZJ == 1) {
                    z = true;
                } else {
                    z = false;
                }
                user.setBlock(z);
                if (user.isBlock()) {
                    Yg();
                }
            }
            if (TextUtils.equals(this.N.LJJIIZI, c1050920dLT.LIZ)) {
                int i = c1050920dLT.LIZJ;
                this.y = false;
                C10TZ c10tz = this.f;
                if (c10tz != null) {
                    PandaBaseRoot pandaBaseRoot = (PandaBaseRoot) c10tz.LIZLLL(C10VI.class);
                    if (pandaBaseRoot != null && pandaBaseRoot.isViewValid()) {
                        pandaBaseRoot.LJJZ().aj();
                    }
                    C10ZO c10zo = (C10ZO) c10tz.LIZLLL(C10ZO.class);
                    if (c10zo != null) {
                        if (ProfileFunctionAreaRefactorExperiment.LIZ()) {
                            Iterator it = ((ArrayList) c10zo.j).iterator();
                            while (it.hasNext()) {
                                ((C10TV) it.next()).LJJIIZI();
                            }
                        } else {
                            c10zo.e.LJ();
                        }
                    }
                    if (C00EH.LIZ && (pandaProfileUserPager = (PandaProfileUserPager) c10tz.LIZLLL(PandaProfileUserPager.class)) != null) {
                        pandaProfileUserPager.w &= ~pandaProfileUserPager.y;
                        pandaProfileUserPager.p = false;
                    }
                }
                if (i == 1) {
                    User user2 = this.z;
                    if (user2 != null) {
                        user2.setFollowStatus(0);
                        user2.setFollowerStatus(0);
                        MateRelationStructData mateRelation = user2.getMateRelation();
                        if (mateRelation != null) {
                            mateRelation.setMateStatus(0);
                            mateRelation.setMateApplyForward(0);
                            mateRelation.setMateApplyReverse(0);
                            mateRelation.setMateCreateTime(0L);
                        }
                        user2.setBlock(true);
                        C10TZ c10tz2 = this.f;
                        if (c10tz2 != null) {
                            c10tz2.LJJIFFI(user2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                UV(1, "UserProfileFragment_doActionAfterBlockUser", null);
            }
        }
    }

    public final void Uj(Aweme aweme) {
        String profileSecUid;
        String uid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (isViewValid() && !C10RI.LJIILLIIL(this.N.LIZIZ, aweme)) {
            BV(new ALambdaS922S0100000_38(aweme, 775));
            User author = aweme.getAuthor();
            if (author != null) {
                profileSecUid = author.getUid();
            } else {
                profileSecUid = "";
            }
            if (JV(aweme)) {
                profileSecUid = aweme.getProfileSecUid();
            }
            this.N.LIZJ = aweme.getAid();
            this.N.LIZIZ(aweme);
            if (TextUtils.equals(profileSecUid, this.N.LJJIIZI)) {
                if (!Intrinsics.areEqual(this.A, aweme)) {
                    updateAweme(aweme, false);
                    return;
                }
                return;
            }
            String secUid = null;
            if (!TextUtils.isEmpty(this.N.LJJLIIIIJ)) {
                this.N.LJJLIIIIJ = null;
            }
            if (!this.N.LJLJJLL) {
                clearData();
                if (((Boolean) ProfileLoadFullUserFixSetting.LIZ.getValue()).booleanValue()) {
                    if (JV(aweme)) {
                        qF0(aweme.getProfileUid(), aweme.getProfileSecUid());
                    } else {
                        User author2 = aweme.getAuthor();
                        if (author2 != null) {
                            uid = author2.getUid();
                        } else {
                            uid = null;
                        }
                        User author3 = aweme.getAuthor();
                        if (author3 != null) {
                            secUid = author3.getSecUid();
                        }
                        qF0(uid, secUid);
                    }
                }
            }
            if (this.r) {
                WV(aweme);
            } else {
                if (!this.s) {
                    return;
                }
                MV(aweme.getAuthor());
            }
        }
    }

    public final void WV(Aweme aweme) {
        User user;
        User user2;
        this.N.LIZIZ(aweme);
        if (aweme == null) {
            return;
        }
        if (!isViewValid()) {
            this.f11914O.LIZJ = aweme;
            return;
        }
        BV(new ALambdaS511S0200000_38(aweme, this, 126));
        String authorUid = aweme.getAuthorUid();
        String secAuthorUid = aweme.getSecAuthorUid();
        if (JV(aweme)) {
            authorUid = aweme.getProfileUid();
            secAuthorUid = aweme.getProfileSecUid();
        }
        if (!Intrinsics.areEqual(this.A, aweme)) {
            updateAweme(aweme, true);
        }
        this.A = aweme;
        if (!TextUtils.isEmpty(authorUid) && (user2 = this.z) != null) {
            Intrinsics.checkNotNull(user2);
            if (TextUtils.equals(authorUid, user2.getUid())) {
                return;
            }
        }
        if (!TextUtils.isEmpty(secAuthorUid) && (user = this.z) != null) {
            Intrinsics.checkNotNull(user);
            if (TextUtils.equals(authorUid, user.getSecUid())) {
                return;
            }
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C19361110i6 c19361110i6LIZ = C19293210Tf.LIZ(this, false);
            String simpleName = activity.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            C19348710g6 c19348710g6 = this.N;
            String str = c19348710g6.LJIJ;
            if (str == null) {
                str = c19348710g6.LJFF;
            }
            c19361110i6LIZ.LIZ(simpleName, str);
            C19361010i5 c19361010i5 = C19348110g0.LIZIZ;
            if (c19361010i5 != null) {
                String simpleName2 = activity.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                c19361010i5.LIZLLL.put("current_page", simpleName2);
                C19348710g6 c19348710g62 = this.N;
                String str2 = c19348710g62.LJIJ;
                if (str2 == null) {
                    str2 = c19348710g62.LJFF;
                }
                c19361010i5.LIZLLL.put("enter_from", str2);
            }
        }
        aweme.getFollowStatus();
        IV(authorUid, secAuthorUid);
    }

    public final void MV(User user) {
        User user2;
        ProfileViewModel profileViewModelLJIILL;
        if (user != null && !Intrinsics.areEqual(this.E, user) && user != (user2 = this.E)) {
            if ((user2 != null && TextUtils.equals(user.getUid(), user2.getUid())) || JV(this.N.LIZIZ)) {
                return;
            }
            if (!isViewValid()) {
                this.q = user;
                return;
            }
            this.E = user;
            this.D = true;
            qF0(user.getUid(), user.getSecUid());
            C10TZ c10tz = this.f;
            if (c10tz != null && (profileViewModelLJIILL = c10tz.LJIILL()) != null) {
                profileViewModelLJIILL.ol1(user);
            }
            C10TZ c10tz2 = this.f;
            if (c10tz2 != null && !C10RI.LJIILIIL(c10tz2.LJFF())) {
                if (c10tz2.LJIJJ() != null) {
                    C19348710g6 c19348710g6LJIJJ = c10tz2.LJIJJ();
                    Intrinsics.checkNotNull(c19348710g6LJIJJ);
                    c19348710g6LJIJJ.LJLJJLL = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadSimpleUser: ");
                sb.append(C10RI.LJIJJLI(user));
                PandaLog.LIZLLL("Router", StringBuilderCache.release(sb));
                long jNanoTime = System.nanoTime();
                C029J c029j = c10tz2.p;
                if (c029j != null) {
                    c029j.LIZJ("panda_load_simple_user");
                    c10tz2.d.LJJIII(user);
                    c10tz2.p.LIZ("panda_load_simple_user");
                } else {
                    c10tz2.d.LJJIII(user);
                }
                C192232102h c192232102hVV = c10tz2.LJIIL().vV();
                if (c192232102hVV != null) {
                    c192232102hVV.LIZ(System.nanoTime() - jNanoTime, C19305410Xx.LIZ(c10tz2.d), "Router", "panda_load_simple_user");
                }
                Map<ObserveUserType, User> map = c10tz2.f3919t;
                ObserveUserType observeUserType = ObserveUserType.SIMPLE_USER;
                map.put(observeUserType, user);
                c10tz2.LJJIIJ(observeUserType);
            }
            ShareService shareService = ShareProxyService.shareService();
            Intent intent = requireActivity().getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            if (!shareService.isInterceptShare(intent)) {
                return;
            }
            MutableLiveData<List<Aweme>> mutableLiveData = ((ProfileShareAwemeListViewModel) ViewModelProviders.of(requireActivity()).get(ProfileShareAwemeListViewModel.class)).awemeListLiveData;
            mutableLiveData.observe(requireActivity(), new AObjectS75S0200000_19(this, mutableLiveData, 8));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onLiveStatusEvent(RoomStatusEvent event) {
        User user;
        final long jLJII;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.N.LIZIZ != null && (user = this.z) != null) {
            try {
                Intrinsics.checkNotNull(user);
                String uid = user.getUid();
                if (uid != null) {
                    lValueOf = Long.valueOf(Long.parseLong(uid));
                } else {
                    lValueOf = null;
                }
                jLJII = C0G0D.LJII(lValueOf);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ui.co.use5", "olivstae", "java/lang/Throwable", ProfileManager.VERSION);
                jLJII = 0;
            }
            if (jLJII != event.b) {
                if (LiveOuterService.LLLLLLIL().LLIFFJFJJ().LJFF(Long.valueOf(event.b)) != null) {
                    if (event.d) {
                        LiveOuterService.LLLLLLIL().LLIFFJFJJ().LJIIJ(event.b, 0L);
                        return;
                    } else {
                        LiveOuterService.LLLLLLIL().LLIFFJFJJ().LJIIJ(event.b, event.a);
                        return;
                    }
                }
                return;
            }
            if (event.d) {
                User user2 = this.z;
                Intrinsics.checkNotNull(user2);
                if (user2.roomId != 0) {
                    if (((Boolean) LiveOuterService.LLLLLLIL().getLive().getLiveSettingValue("live_check_live_status_change", Boolean.TRUE)).booleanValue()) {
                        LiveOuterService.LLLLLLIL().LLIFFJFJJ().removeCache(jLJII);
                        final int i = 8;
                        ((LiveStateManagerV2) C786380UmH.LIZIZ()).LJIIJ(8, jLJII);
                        LiveStateRequest.Builder builder = new LiveStateRequest.Builder();
                        builder.LIZLLL(CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(jLJII)));
                        builder.LIZJ(CollectionsKt__CollectionsJVMKt.listOf(8));
                        builder.LJIIIZ = new Function1<Map<Integer, ? extends Map<Long, ? extends UserLiveStatus>>, Unit>() { // from class: com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment.onLiveStatusEvent.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Map<Integer, ? extends Map<Long, ? extends UserLiveStatus>> map) {
                                Map<Long, ? extends UserLiveStatus> map2;
                                Map<Integer, ? extends Map<Long, ? extends UserLiveStatus>> map3 = map;
                                if (map3 != null && UserPandaFragment.this.z != null && (map2 = map3.get(Integer.valueOf(i))) != null) {
                                    UserLiveStatus userLiveStatus = map2.get(Long.valueOf(jLJII));
                                    if (userLiveStatus == null) {
                                        userLiveStatus = new UserLiveStatus();
                                        userLiveStatus.setRoomId(0L);
                                        userLiveStatus.setLiveStatus(0);
                                    }
                                    User user3 = UserPandaFragment.this.z;
                                    Intrinsics.checkNotNull(user3);
                                    user3.roomId = userLiveStatus.LIZJ();
                                    User user4 = UserPandaFragment.this.z;
                                    Intrinsics.checkNotNull(user4);
                                    user4.liveStatus = userLiveStatus.getLiveStatus();
                                    UserPandaFragment userPandaFragment = UserPandaFragment.this;
                                    C10TZ c10tz = userPandaFragment.f;
                                    if (c10tz != null) {
                                        User user5 = userPandaFragment.z;
                                        Intrinsics.checkNotNull(user5);
                                        c10tz.LIZJ(user5.isLive());
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        C786380UmH.LIZIZ().getClass();
                        if (C018I.LIZ) {
                            builder.LIZ(CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(LiveAdSupportService.LJIJ().LJIIIIZZ(this.N.LIZIZ))));
                            builder.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(LiveAdSupportService.LJIJ().LJIIL(this.N.LIZIZ))));
                        }
                        ((LiveStateManagerV2) C786380UmH.LIZIZ()).LIZLLL(new LiveStateRequest(builder));
                        return;
                    }
                    User user3 = this.z;
                    Intrinsics.checkNotNull(user3);
                    user3.roomId = 0L;
                    BusinessComponentServiceUtils.getLiveStateManager().removeCache(jLJII);
                    C10TZ c10tz = this.f;
                    if (c10tz != null) {
                        User user4 = this.z;
                        Intrinsics.checkNotNull(user4);
                        c10tz.LIZJ(user4.isLive());
                    }
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(final boolean z) throws JSONException {
        String authorUid;
        String anchorId;
        Anchor anchor;
        MutableLiveData<Boolean> mutableLiveData;
        List<PrivateRelationStruct> list;
        String uid;
        super.setUserVisibleHint(z);
        this.r = z;
        BtmViewPagerUtils btmViewPagerUtils = BtmViewPagerUtils.INSTANCE;
        PageShowParams pageShowParams = new PageShowParams();
        pageShowParams.setReuse(true);
        btmViewPagerUtils.setUserVisibleHint(this, z, pageShowParams);
        String aid = null;
        if (!z) {
            C1289380jY5.LJ(0, "profile", "info");
            C19353610gt.LIZIZ("others_homepage");
            User user = this.z;
            if (user != null) {
                IUserService iUserService = C556160Lkp.LIZ;
                Intrinsics.checkNotNull(user);
                iUserService.LJJIFFI(user);
                User user2 = this.z;
                Intrinsics.checkNotNull(user2);
                iUserService.LJJJLIIL(user2);
            }
            User user3 = this.z;
            if (user3 != null && (list = user3.privateRelationList) != null) {
                for (PrivateRelationStruct privateRelationStruct : list) {
                    int i = privateRelationStruct.relationType;
                    if (i == 2) {
                        String uid2 = user3.getUid();
                        if (uid2 != null) {
                            C556160Lkp.LIZ.LJJIIZ(new C845903Cc(uid2, privateRelationStruct.relationValue));
                        }
                    } else if (i == 1 && (uid = user3.getUid()) != null) {
                        C556160Lkp.LIZ.LJJJJJL(new C845903Cc(uid, privateRelationStruct.relationValue));
                    }
                }
            }
            PV();
            NV();
            zV();
            C1DY8 c1dy8LIZ = C1DY8.LIZ();
            String str = this.N.LJJIIZI;
            if (((HashSet) c1dy8LIZ.LIZ).contains(str)) {
                ((HashSet) c1dy8LIZ.LIZ).remove(str);
            }
            if (!(getActivity() instanceof UserProfileActivity)) {
                ((ICommerceNationalTaskService) this.T.getValue()).LJIIJJI(null);
                ((ICommerceNationalTaskService) this.T.getValue()).setPageType(null, null);
            }
        } else {
            this.l = System.currentTimeMillis();
            SV();
            OV();
            YV();
            int i2 = C1289590jYQ.LIZIZ;
            FpsMonitorFactory.LIZ("transition_profile").LJII(2000L);
            C2265801Dfb.LIZ("user_profile");
            RV();
            if (getActivity() != null) {
                IVideoSpeedService iVideoSpeedServiceLJIIL = VideoSpeedService.LJIIL();
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                iVideoSpeedServiceLJIIL.LJI(fragmentActivityRequireActivity);
            }
            if (this.N.LJJIIZI != null) {
                BcmParams bcmParams = new BcmParams();
                C19348710g6 c19348710g6 = this.N;
                String str2 = c19348710g6.LJIJ;
                if (str2 == null) {
                    str2 = c19348710g6.LJFF;
                }
                bcmParams.put("personal_enter_page", str2);
                C19348710g6 c19348710g62 = this.N;
                String str3 = c19348710g62.LJJIJIIJIL;
                if (str3 == null) {
                    str3 = c19348710g62.LJIL;
                }
                bcmParams.put("personal_enter_method", str3);
                bcmParams.put("to_user_id", this.N.LJJIIZI);
                Aweme aweme = this.N.LIZIZ;
                if (aweme != null) {
                    authorUid = aweme.getAuthorUid();
                } else {
                    authorUid = null;
                }
                bcmParams.put("author_id", authorUid);
                Aweme aweme2 = this.N.LIZIZ;
                if (aweme2 != null && (anchor = aweme2.getAnchor()) != null) {
                    anchorId = anchor.getAnchorId();
                } else {
                    anchorId = null;
                }
                bcmParams.put("anchor_id", anchorId);
                BcmSDK.setPageParams(PageFinder.via((Fragment) this), "page_show", bcmParams);
            }
            Aweme aweme3 = this.P;
            if (aweme3 != null) {
                aid = aweme3.getAid();
            }
            C1022800cc7.LIZ(64, aid);
            if (!(getActivity() instanceof UserProfileActivity)) {
                ICommerceNationalTaskService iCommerceNationalTaskService = (ICommerceNationalTaskService) this.T.getValue();
                String str4 = this.N.LJJIIZI;
                String str5 = "";
                if (str4 == null) {
                    str4 = "";
                }
                iCommerceNationalTaskService.LJIIJJI(new Pair<>("profile", str4));
                ((ICommerceNationalTaskService) this.T.getValue()).checkLongLinkTask();
                ICommerceNationalTaskService iCommerceNationalTaskService2 = (ICommerceNationalTaskService) this.T.getValue();
                String str6 = this.N.LJJIIZI;
                if (str6 != null) {
                    str5 = str6;
                }
                iCommerceNationalTaskService2.setPageType(7, str5);
            }
        }
        C19346410fj c19346410fj = this.I;
        if (c19346410fj != null && (mutableLiveData = c19346410fj.a) != null) {
            mutableLiveData.setValue(Boolean.valueOf(z));
        }
        VideoPlayOptKt.LIZLLL(!z);
        C10TZ c10tz = this.f;
        if (c10tz != null) {
            c10tz.LJJIIZI(z);
        } else {
            this.M = true;
        }
        AnalysisStayTimeFragmentComponent analysisStayTimeFragmentComponent = this.F;
        if (analysisStayTimeFragmentComponent != null) {
            analysisStayTimeFragmentComponent.LIZIZ(z);
        }
        C0LXI c0lxi = this.R;
        if (c0lxi != null) {
            c0lxi.Yk1(new AbstractC19346510fk(z) { // from class: X.10fi
                public final boolean LIZ;

                public final Object[] LIZ() {
                    return new Object[]{Boolean.valueOf(this.LIZ)};
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof C19346310fi) {
                        return CheckNpe.checkEqual(((C19346310fi) obj).LIZ(), LIZ());
                    }
                    return false;
                }

                public final int hashCode() {
                    return Objects.hash(LIZ());
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("ProfileEvent$UserVisibleHintEvent:%s", LIZ());
                }

                {
                    this.LIZ = z;
                }
            });
        }
        C1697090u9g.LJFF("others_homepage");
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0294 A[PHI: r2
      0x0294: PHI (r2v9 java.lang.String) = (r2v8 java.lang.String), (r2v16 java.lang.String), (r2v18 java.lang.String) binds: [B:102:0x0273, B:124:0x02df, B:108:0x0292] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02c9  */
    @Override // com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 810
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment.onCreate(android.os.Bundle):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007a A[PHI: r5
      0x007a: PHI (r5v30 java.lang.String) = (r5v0 java.lang.String), (r5v31 java.lang.String) binds: [B:32:0x0078, B:30:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0080 A[PHI: r5
      0x0080: PHI (r5v29 java.lang.String) = (r5v0 java.lang.String), (r5v30 java.lang.String) binds: [B:32:0x0078, B:34:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C0W3G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void tm(com.ss.android.ugc.aweme.profile.model.User r29) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1631
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment.tm(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    public final void qF0(String str, String str2) {
        String str3;
        String str4;
        C19348710g6 c19348710g6 = this.N;
        if (c19348710g6 != null) {
            if (str == null) {
                str3 = "";
            } else {
                str3 = str;
            }
            c19348710g6.LJJIIZI = str3;
            if (str2 == null) {
                str4 = "";
            } else {
                str4 = str2;
            }
            c19348710g6.LJJIJ = str4;
        }
        C10PX c10px = this.f11914O;
        if (c10px != null) {
            if (str == null) {
                str = "";
            }
            c10px.LIZ = str;
            if (str2 == null) {
                str2 = "";
            }
            c10px.LIZIZ = str2;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Boolean boolValueOf;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.I = (C19346410fj) ViewModelProviders.of(requireActivity()).get(C19346410fj.class);
        if (!(getActivity() instanceof UserProfileActivity) && (aweme = this.N.LIZIZ) != null) {
            WV(aweme);
        }
        User user = this.q;
        Boolean boolValueOf2 = null;
        if (user != null) {
            MV(user);
            this.q = null;
        }
        C10PX c10px = this.f11914O;
        C19348710g6 c19348710g6 = this.N;
        c10px.LIZ = c19348710g6.LJJIIZI;
        c10px.LIZIZ = c19348710g6.LJJIJ;
        c10px.LIZJ = c19348710g6.LIZIZ;
        c10px.LIZLLL = c19348710g6.LJFF;
        c10px.LJ = c19348710g6.LJII;
        c10px.LJFF = c19348710g6.LJI;
        c10px.LJII = 15;
        this.f11914O.LJII = 31;
        C10PX c10px2 = this.f11914O;
        C19348710g6 c19348710g62 = this.N;
        c10px2.LJI = c19348710g62.LJIJ;
        c10px2.LJIIIIZZ = Integer.valueOf(C19358210hd.LIZ(c19348710g62));
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJIIZILJ(GV(), new AObjectS175S0100000_38(this, 170));
        iUserService.LJJJ(GV(), new AObjectS175S0100000_38(this, 171));
        iUserService.LJIJI(GV(), new AObjectS175S0100000_38(this, 172));
        iUserService.LJJL(GV(), new AObjectS175S0100000_38(this, 173));
        iUserService.LJJIIJ(GV(), new AObjectS175S0100000_38(this, 174));
        C194921117s.LIZIZ.LJI(this, new ALambdaS922S0100000_38(this, 777));
        C382720Esl c382720EslLIZ = C1DCZ.LIZIZ.LIZIZ().LIZ();
        C103Q c103q = new C103Q(this, "UserPandaFragment");
        c103q.LIZJ = true;
        c382720EslLIZ.LIZ(c103q, new AObjectS327S0100000_38(this, 14));
        EventCenter.registerJsEventSubscriber("profile_js_block_event", this.S);
        Context context = getContext();
        if (context != null) {
            C19290610Sf c19290610SfLIZ = C19288310Ri.LIZ(this);
            if (c19290610SfLIZ != null) {
                boolValueOf = Boolean.valueOf(Intrinsics.areEqual(c19290610SfLIZ.LIZLLL(ProfileSchemaKey.KEY_THANKS_DIGG_DIALOG), "can_show_thanks_digg_dialog"));
            } else {
                boolValueOf = null;
            }
            if (C098S.LIZIZ(boolValueOf)) {
                PopViewManager.LJIIJ(C19430510tI.LIZ);
                PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, context, this), ThanksDiggDialogTrigger.LIZ);
            }
        }
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        c565630M0g.getClass();
        final AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivityRequireActivity);
        abstractC21647719h2LIZ.ul1(this, new Observer() { // from class: X.0jr3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                String pagerNameByIndex;
                Integer num = (Integer) obj;
                if (num != null) {
                    pagerNameByIndex = abstractC21647719h2LIZ.getPagerNameByIndex(num.intValue());
                } else {
                    pagerNameByIndex = null;
                }
                if (TextUtils.equals(pagerNameByIndex, "page_profile")) {
                    this.a.C = SystemClock.elapsedRealtime();
                }
            }
        });
        C19348710g6 c19348710g63 = this.N;
        final String str = c19348710g63.LJI;
        final String str2 = c19348710g63.LJIIJ;
        if (!TextUtils.equals(str, "poi_page") && !TextUtils.equals(str, "poi_map")) {
            AnalysisStayTimeFragmentComponent analysisStayTimeFragmentComponent = new AnalysisStayTimeFragmentComponent(this, false, false, null);
            this.F = analysisStayTimeFragmentComponent;
            analysisStayTimeFragmentComponent.f = new HashMap();
            AnalysisStayTimeFragmentComponent analysisStayTimeFragmentComponent2 = this.F;
            if (analysisStayTimeFragmentComponent2 != null) {
                analysisStayTimeFragmentComponent2.d = new C0M3Z() { // from class: X.10X8
                    @Override // X.C0M3Z
                    public final StayTimeEvent LLLLLLLLLL(StayTimeEvent stayTimeEvent) {
                        PoiStruct poiStruct;
                        String string;
                        Aweme aweme2 = this.a.N.LIZIZ;
                        String string2 = null;
                        if (aweme2 != null) {
                            poiStruct = aweme2.getPoiStruct();
                        } else {
                            poiStruct = null;
                        }
                        Bundle arguments = this.a.getArguments();
                        String str3 = "";
                        if (arguments != null && (string = arguments.getString("related_gid", "")) != null) {
                            str3 = string;
                        }
                        Intrinsics.checkNotNull(stayTimeEvent);
                        stayTimeEvent.LJJJLZIJ = str;
                        stayTimeEvent.LJJJJIZL(this.a.N.LIZIZ);
                        UserPandaFragment userPandaFragment = this.a;
                        C19348710g6 c19348710g64 = userPandaFragment.N;
                        stayTimeEvent.LJJL = c19348710g64.LJJIIZI;
                        stayTimeEvent.LJJJLL = c19348710g64.LIZJ;
                        stayTimeEvent.LJJIIJZLJL = str3;
                        User user2 = userPandaFragment.z;
                        if (user2 != null) {
                            string2 = Integer.valueOf(user2.getFollowStatus()).toString();
                        }
                        stayTimeEvent.LJJLIIIJL = string2;
                        stayTimeEvent.LJJJZ = str2;
                        stayTimeEvent.LJ.LJ(poiStruct);
                        UserPandaFragment userPandaFragment2 = this.a;
                        if (userPandaFragment2.e != null) {
                            Map<String, String> autoMobParams = userPandaFragment2.n.LIZIZ();
                            JSONObject jSONObject = this.a.e;
                            Intrinsics.checkNotNullParameter(autoMobParams, "autoMobParams");
                            if (jSONObject != null) {
                                try {
                                    ProfileMobEvent.LIZ(jSONObject, stayTimeEvent);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ev.pro42", "asta9tiep", "java/lang/Throwable", ProfileManager.VERSION);
                                    CrashlyticsWrapper.catchException(new RuntimeException(th));
                                }
                            }
                            if (ProfileMobEventV2.LIZIZ(ProfileMobEventV2.Name.stay_time, autoMobParams)) {
                                boolean zLIZ = ProfileMobEventV2.LIZ(autoMobParams);
                                for (Map.Entry<String, String> entry : autoMobParams.entrySet()) {
                                    if (zLIZ) {
                                        stayTimeEvent.LJFF(entry.getKey(), entry.getValue());
                                    } else {
                                        stayTimeEvent.LIZLLL(entry.getKey(), entry.getValue());
                                    }
                                }
                            }
                        }
                        return stayTimeEvent;
                    }
                };
            }
            Bundle arguments = getArguments();
            if (arguments != null) {
                boolValueOf2 = Boolean.valueOf(arguments.getBoolean("stay_time_visible_hint"));
            }
            if (C098S.LIZIZ(boolValueOf2)) {
                Bundle arguments2 = getArguments();
                if (arguments2 != null) {
                    arguments2.remove("stay_time_visible_hint");
                }
                AnalysisStayTimeFragmentComponent analysisStayTimeFragmentComponent3 = this.F;
                if (analysisStayTimeFragmentComponent3 != null) {
                    analysisStayTimeFragmentComponent3.LIZIZ(true);
                }
            }
        }
        final ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0cUD
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    if (viewTreeObserver.isAlive()) {
                        C19353610gt.LIZJ("others_homepage").LIZLLL();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this);
                    } else {
                        C19353610gt.LIZIZ("others_homepage");
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
        }
        C0LXI c0lxi = this.R;
        if (c0lxi != null) {
            c0lxi.Yk1(new AbstractC19346510fk() { // from class: X.10fp
            });
        }
    }

    public final void updateAweme(Aweme aweme, boolean z) {
        boolean zIsFamiliar;
        String aid;
        C10VI c10vi;
        String str;
        User user;
        PandaProfileUserPager pandaProfileUserPager;
        String aid2;
        String followCardType;
        this.f11914O.LIZJ = aweme;
        Aweme aweme2 = this.N.LIZIZ;
        String str2 = "";
        if (aweme2 != null) {
            RelationService relationService = RelationService.INSTANCE;
            if (relationService.needMobFollowCardFromFamiliarVideo(aweme2)) {
                followCardType = relationService.getFollowCardType(this.N.LIZIZ);
            } else {
                Aweme aweme3 = this.N.LIZIZ;
                if (aweme3 != null) {
                    aid2 = aweme3.getAid();
                } else {
                    aid2 = null;
                }
                if (TextUtils.isEmpty(aid2) || !relationService.isRecUserBigCard(this.N.LIZIZ)) {
                    followCardType = "";
                } else {
                    followCardType = "big_card";
                }
            }
            this.N.LJJI = followCardType;
        }
        C19348710g6 c19348710g6 = this.N;
        if (aweme != null) {
            zIsFamiliar = aweme.isFamiliar();
        } else {
            zIsFamiliar = false;
        }
        c19348710g6.LJJJI = zIsFamiliar;
        C19348710g6 c19348710g62 = this.N;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c19348710g62.LIZJ = aid;
        C10TZ c10tz = this.f;
        if (c10tz != null) {
            PandaBaseRoot pandaBaseRootLJI = c10tz.LJI();
            if ((pandaBaseRootLJI instanceof C10VI) && (c10vi = (C10VI) pandaBaseRootLJI) != null && aweme != null) {
                aweme.getPoiStruct();
                if (c10vi.isViewValid()) {
                    if (!z && (pandaProfileUserPager = c10vi.C) != null) {
                        pandaProfileUserPager.LJLIIIL().LIZIZ();
                    }
                    PandaProfileUserPager pandaProfileUserPager2 = c10vi.C;
                    if (pandaProfileUserPager2 != null) {
                        if (aweme.getAuthor() != null) {
                            User author = aweme.getAuthor();
                            pandaProfileUserPager2.j = aweme;
                            if (aweme.getAwemeType() == 122) {
                                int iLJIIJJI = pandaProfileUserPager2.LJLIIIL().LJIIJJI(24);
                                C10S4.LIZ("landing to moment tab due to aweme");
                                pandaProfileUserPager2.u = true;
                                pandaProfileUserPager2.LJJLJ(iLJIIJJI);
                            } else if (pandaProfileUserPager2.u && (user = pandaProfileUserPager2.LJLIIIL().LJII) != null) {
                                pandaProfileUserPager2.u = false;
                                pandaProfileUserPager2.LJJLJLI(user);
                            }
                            pandaProfileUserPager2.h = C10W6.LJIJJ(author);
                        }
                        ProfileTabManager profileTabManagerLJLIIIL = pandaProfileUserPager2.LJLIIIL();
                        if (profileTabManagerLJLIIIL != null) {
                            Iterator it = ((ArrayList) profileTabManagerLJLIIIL.LJIILL).iterator();
                            while (it.hasNext()) {
                                AbstractC19287710Rc abstractC19287710Rc = (AbstractC19287710Rc) it.next();
                                if ((abstractC19287710Rc instanceof InterfaceC19280110Oe) && abstractC19287710Rc != null) {
                                    abstractC19287710Rc.updateAweme(aweme, z);
                                }
                            }
                        }
                        if (C098S.LIZIZ(Boolean.valueOf(aweme.isCopyRightLongVideo()))) {
                            pandaProfileUserPager2.LJJIL().LJIILL = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
                        }
                    }
                    PandaUserBottomArea pandaUserBottomArea = c10vi.D;
                    if (pandaUserBottomArea == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mPandaUserBottomArea");
                        pandaUserBottomArea = null;
                    }
                    PandaAdBottomContainer pandaAdBottomContainer = pandaUserBottomArea.f;
                    if (pandaAdBottomContainer != null) {
                        pandaAdBottomContainer.q.LIZJ(pandaAdBottomContainer.LJJIJIIJI(), aweme);
                        IAdShowUtilsService iAdShowUtilsServiceLJI = AdShowUtilsServiceImpl.LJI();
                        C19348710g6 c19348710g6LJJJJLL = pandaAdBottomContainer.LJJJJLL();
                        if (c19348710g6LJJJJLL != null && (str = c19348710g6LJJJJLL.LJFF) != null) {
                            str2 = str;
                        }
                        boolean zLJFF = iAdShowUtilsServiceLJI.LJFF(aweme, str2);
                        pandaAdBottomContainer.v = zLJFF;
                        if (zLJFF) {
                            pandaAdBottomContainer.LJJLJ(aweme, Boolean.TRUE);
                        } else {
                            pandaAdBottomContainer.LJJZ(0);
                        }
                    }
                    PandaAdHalfWebPageContainer pandaAdHalfWebPageContainer = c10vi.B;
                    if (pandaAdHalfWebPageContainer == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mPandaAdHalfWebPageContainer");
                        pandaAdHalfWebPageContainer = null;
                    }
                    C10VM c10vm = pandaAdHalfWebPageContainer.h;
                    if (c10vm != null) {
                        ((AnonymousClass1955) c10vm).LJIIJJI();
                    }
                    pandaAdHalfWebPageContainer.h = null;
                }
            }
        }
    }

    public final void IV(String str, String str2) {
        String str3;
        C19348710g6 c19348710g6;
        Serializable serializableExtra;
        FragmentActivity activity;
        Intent intent;
        String stringExtra;
        ProfileMoreItemViewModel profileMoreItemViewModelLIZ;
        User user;
        Intent intent2;
        String uid;
        String secUid;
        String profileSecUid = str2;
        final String profileUid = str;
        CV();
        Aweme aweme = null;
        uid = null;
        String uid2 = null;
        if (JV(this.N.LIZIZ)) {
            Aweme aweme2 = this.N.LIZIZ;
            if (aweme2 != null) {
                profileUid = aweme2.getProfileUid();
            } else {
                profileUid = null;
            }
            Aweme aweme3 = this.N.LIZIZ;
            if (aweme3 != null) {
                profileSecUid = aweme3.getProfileSecUid();
            } else {
                profileSecUid = null;
            }
        }
        C20210913vs.LIZIZ(5000L);
        C10TZ c10tz = this.f;
        if (c10tz != null) {
            c10tz.LJJIIZ(System.currentTimeMillis());
        }
        CrashlyticsWrapper.log(3, "UserProfileFragment", O.C("initUserData,userId is ", profileUid, ", mUserId is ", profileUid, ", mIsUserLoaded is ", Boolean.valueOf(this.y)));
        if (this.y && !TextUtils.isEmpty(profileUid)) {
            User user2 = this.z;
            if (user2 != null) {
                uid = user2.getUid();
            } else {
                uid = null;
            }
            if (TextUtils.equals(profileUid, uid) && !TextUtils.isEmpty(profileSecUid)) {
                User user3 = this.z;
                if (user3 != null) {
                    secUid = user3.getSecUid();
                } else {
                    secUid = null;
                }
                if (TextUtils.equals(profileUid, secUid)) {
                    if (this.z != null && !TextUtils.isEmpty(profileUid) && profileUid != null) {
                        LiveStateRequest.Builder builder = new LiveStateRequest.Builder();
                        builder.LIZLLL(CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(profileUid)));
                        final int i = 8;
                        builder.LIZJ(CollectionsKt__CollectionsJVMKt.listOf(8));
                        builder.LJIIIZ = new Function1<Map<Integer, ? extends Map<Long, ? extends UserLiveStatus>>, Unit>() { // from class: com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment$refreshLiveState$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Map<Integer, ? extends Map<Long, ? extends UserLiveStatus>> map) throws JSONException, NumberFormatException {
                                Map<Long, ? extends UserLiveStatus> map2;
                                long j;
                                Map<Integer, ? extends Map<Long, ? extends UserLiveStatus>> map3 = map;
                                Intrinsics.checkNotNullParameter(map3, "map");
                                if (this.this$0.z != null && (map2 = map3.get(Integer.valueOf(i))) != null) {
                                    String str4 = profileUid;
                                    if (str4 != null) {
                                        j = Long.parseLong(str4);
                                    } else {
                                        j = 0;
                                    }
                                    UserLiveStatus userLiveStatus = map2.get(Long.valueOf(j));
                                    if (userLiveStatus == null) {
                                        userLiveStatus = new UserLiveStatus();
                                        userLiveStatus.setRoomId(0L);
                                        userLiveStatus.setLiveStatus(0);
                                    }
                                    long jLIZJ = userLiveStatus.LIZJ();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("success roomid:");
                                    sb.append(jLIZJ);
                                    ALog.e("ttlive_profile_aweme", StringBuilderCache.release(sb));
                                    User user4 = this.this$0.z;
                                    Intrinsics.checkNotNull(user4);
                                    user4.roomId = jLIZJ;
                                    User user5 = this.this$0.z;
                                    Intrinsics.checkNotNull(user5);
                                    long j2 = user5.liveStatus;
                                    User user6 = this.this$0.z;
                                    Intrinsics.checkNotNull(user6);
                                    user6.liveStatus = userLiveStatus.getLiveStatus();
                                    UserPandaFragment userPandaFragment = this.this$0;
                                    long liveStatus = userLiveStatus.getLiveStatus();
                                    userPandaFragment.getClass();
                                    if (j2 != liveStatus && liveStatus != 0) {
                                        UserPandaFragment userPandaFragment2 = this.this$0;
                                        User user7 = userPandaFragment2.z;
                                        Intrinsics.checkNotNull(user7);
                                        final String str5 = profileUid;
                                        final UserPandaFragment userPandaFragment3 = this.this$0;
                                        InterfaceC786330UmC interfaceC786330UmC = new InterfaceC786330UmC() { // from class: X.0UmK
                                            @Override // X.InterfaceC786330UmC
                                            public final void LIZ() {
                                                RoomStatusEvent roomStatusEvent = new RoomStatusEvent();
                                                roomStatusEvent.b = Long.parseLong(str5);
                                                User user8 = userPandaFragment3.z;
                                                Intrinsics.checkNotNull(user8);
                                                roomStatusEvent.a = user8.roomId;
                                                Intrinsics.checkNotNull(userPandaFragment3.z);
                                                roomStatusEvent.d = !r0.isLive();
                                                EventBusWrapper.post(roomStatusEvent);
                                            }
                                        };
                                        userPandaFragment2.getClass();
                                        String strValueOf = String.valueOf(userLiveStatus.LIZJ());
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put(strValueOf, userLiveStatus.LIZ());
                                        String str6 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment$refreshRoomByFetchInfo$requestTag$1
                                            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                                            public final int triggerType() {
                                                return 0;
                                            }
                                        }).second;
                                        LiveStateApi liveStateApiLJI = C786380UmH.LIZIZ().LJI();
                                        String strValueOf2 = String.valueOf(userLiveStatus.getLiveStatus());
                                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                        Intrinsics.checkNotNull(str6);
                                        liveStateApiLJI.getMultipleRoomByScene(strValueOf, "feed_new_struct", strValueOf2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, str6).map(new AFunctionS452S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(445), 26)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS242S0300000_19(userLiveStatus, user7, interfaceC786330UmC, 23), CameraPositionSearchWaitTime.DEFAULT), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(446), CameraPositionSearchWaitTime.DEFAULT));
                                    } else {
                                        RoomStatusEvent roomStatusEvent = new RoomStatusEvent();
                                        roomStatusEvent.b = Long.parseLong(profileUid);
                                        User user8 = this.this$0.z;
                                        Intrinsics.checkNotNull(user8);
                                        roomStatusEvent.a = user8.roomId;
                                        Intrinsics.checkNotNull(this.this$0.z);
                                        roomStatusEvent.d = !r0.isLive();
                                        EventBusWrapper.post(roomStatusEvent);
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        C786380UmH.LIZIZ();
                        if (C018I.LIZ) {
                            builder.LIZ(CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(LiveAdSupportService.LJIJ().LJIIIIZZ(this.N.LIZIZ))));
                            builder.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(LiveAdSupportService.LJIJ().LJIIL(this.N.LIZIZ))));
                        }
                        ((LiveStateManagerV2) C786380UmH.LIZIZ()).LIZLLL(new LiveStateRequest(builder));
                    }
                    Yg();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("type", "user info is loaded");
                    eventMapBuilderNewBuilder.appendParam("detail", "user info is loaded, so don't request net again");
                    eventMapBuilderNewBuilder.appendParam("uid", profileUid);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_exception_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment", "com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment", "initUserData", "(Ljava/lang/String;Ljava/lang/String;I)V", "0");
                    EV();
                    return;
                }
            }
        }
        if (TextUtils.isEmpty(profileUid) && TextUtils.isEmpty(this.N.LJJLIIIJLLLLLLLZ) && TextUtils.isEmpty(profileSecUid)) {
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("type", "uid == null");
            eventMapBuilderNewBuilder2.appendParam("detail", "don't request user, because uid is null");
            eventMapBuilderNewBuilder2.appendParam("uid", profileUid);
            eventMapBuilderNewBuilder2.appendParam("sec_uid", profileSecUid);
            eventMapBuilderNewBuilder2.appendParam("unique_id", this.N.LJJLIIIJLLLLLLLZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_exception_monitor", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment", "com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment", "initUserData", "(Ljava/lang/String;Ljava/lang/String;I)V", "0");
        } else {
            C19348710g6 c19348710g62 = this.N;
            c19348710g62.LJJIIZI = profileUid;
            c19348710g62.LJJIJ = profileSecUid;
            C10PX c10px = this.f11914O;
            c10px.LIZ = profileUid;
            c10px.LIZIZ = profileSecUid;
            C19353610gt.LJ(1114114, "others_homepage");
            this.y = true;
            this.w = false;
            UV(1, "UserProfileFragment_initUserData", new ALambdaS869S0100000_38(this, 633));
        }
        try {
            C19290610Sf c19290610Sf = this.n;
            if (c19290610Sf != null) {
                str3 = c19290610Sf.LJIIIZ;
            } else {
                str3 = null;
            }
            if (Intrinsics.areEqual(str3, UGCMonitor.EVENT_COMMENT) && ((c19348710g6 = this.N) == null || c19348710g6.LIZIZ == null)) {
                FragmentActivity activity2 = getActivity();
                if (activity2 != null && (intent2 = activity2.getIntent()) != null) {
                    serializableExtra = intent2.getSerializableExtra("commment_from_aweme_author_uid");
                } else {
                    serializableExtra = null;
                }
                if ((serializableExtra instanceof User) && (user = (User) serializableExtra) != null) {
                    uid2 = user.getUid();
                }
                if (Intrinsics.areEqual(uid2, profileUid) && (activity = getActivity()) != null && (intent = activity.getIntent()) != null && (stringExtra = intent.getStringExtra("source_aid")) != null && (profileMoreItemViewModelLIZ = ProfileMoreItemViewModel.Companion.LIZ(this)) != null) {
                    Aweme aweme4 = new Aweme();
                    aweme4.setAid(stringExtra);
                    profileMoreItemViewModelLIZ.El1(aweme4);
                    return;
                }
                return;
            }
            ProfileMoreItemViewModel profileMoreItemViewModelLIZ2 = ProfileMoreItemViewModel.Companion.LIZ(this);
            if (profileMoreItemViewModelLIZ2 != null) {
                C19348710g6 c19348710g63 = this.N;
                if (c19348710g63 != null) {
                    aweme = c19348710g63.LIZIZ;
                }
                profileMoreItemViewModelLIZ2.El1(aweme);
            }
            ProfileMoreItemViewModel profileMoreItemViewModelLIZ3 = ProfileMoreItemViewModel.Companion.LIZ(this);
            if (profileMoreItemViewModelLIZ3 != null) {
                profileMoreItemViewModelLIZ3.Yl1(this.N);
            }
            ProfileMoreItemViewModel profileMoreItemViewModelLIZ4 = ProfileMoreItemViewModel.Companion.LIZ(this);
            if (profileMoreItemViewModelLIZ4 != null) {
                profileMoreItemViewModelLIZ4.Sl1(this.n);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.co.use5", "updateMoreItemViewModelAweme", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "updateMoreItemViewModelAweme");
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment
    public final void AV(String source, boolean z, Function0 function0) {
        PandaProfileUserPager pandaProfileUserPager;
        C10TZ c10tz;
        Intrinsics.checkNotNullParameter(source, "source");
        if (z && (c10tz = this.f) != null) {
            c10tz.LIZIZ();
        }
        C10TZ c10tz2 = this.f;
        if (c10tz2 != null && (pandaProfileUserPager = (PandaProfileUserPager) c10tz2.LIZLLL(PandaProfileUserPager.class)) != null) {
            pandaProfileUserPager.LJZ();
        }
        UV(1, source, function0);
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Aweme awemeById;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        if ((TextUtils.equals(this.N.LJIJ, "landscape_mode") || TextUtils.equals(this.N.LJIJ, "personal_homepage_recommend") || TextUtils.equals(this.N.LIZ, "landscape_mode")) && !TextUtils.isEmpty(this.N.LIZJ) && (awemeById = AwemeService.LJIJI().getAwemeById(this.N.LIZJ)) != null) {
            this.A = awemeById;
        }
        if (getArguments() != null) {
            C19348710g6 c19348710g6 = this.N;
            if (c19348710g6.LJLILLLLZI == null) {
                c19348710g6.LIZJ(getArguments());
            }
            C19348710g6 c19348710g62 = this.N;
            String str = c19348710g62.LJJIIZI;
            String str2 = c19348710g62.LJJIJ;
            if (str == null) {
                str = "";
            }
            if (str2 == null) {
                str2 = "";
            }
            IV(str, str2);
        } else {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("type", "bundle == null");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_exception_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment", "com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "0");
        }
        C0LXI c0lxi = this.R;
        if (c0lxi != null) {
            c0lxi.Yk1(new AbstractC19346510fk() { // from class: X.10fm
            });
        }
        return viewOnCreateView;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0161  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void UV(int r25, java.lang.String r26, kotlin.jvm.functions.Function0 r27) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment.UV(int, java.lang.String, kotlin.jvm.functions.Function0):void");
    }
}
