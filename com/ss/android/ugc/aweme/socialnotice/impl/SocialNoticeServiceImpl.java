package com.ss.android.ugc.aweme.socialnotice.impl;

import X.AbstractC1861480yQp;
import X.AbstractC19343310fE;
import X.AbstractC205141158u;
import X.AnonymousClass1561;
import X.AnonymousClass1591;
import X.AnonymousClass1592;
import X.AnonymousClass1593;
import X.AnonymousClass1594;
import X.AnonymousClass1595;
import X.BinderC1259780imL;
import X.C0W1N;
import X.C1146530fpg;
import X.C157P;
import X.C158F;
import X.C158Z;
import X.C159E;
import X.C159F;
import X.C159G;
import X.C159H;
import X.C159P;
import X.C159V;
import X.C19437410uP;
import X.C19439110ug;
import X.C205133158m;
import X.C205139158s;
import X.C205145158y;
import X.C205160159n;
import X.C2240751CgI;
import X.C2243141Ck9;
import X.C412740G0f;
import X.CallableC20277914Fy;
import X.InterfaceC1078110e3K;
import X.InterfaceC1255000ied;
import X.InterfaceC19335310dw;
import X.InterfaceC20462214vJ;
import X.InterfaceC205114157t;
import X.InterfaceC205124158d;
import X.InterfaceC205125158e;
import X.InterfaceC2241121Cgt;
import X.InterfaceC2241981CiH;
import Y.ACallableS3S1201000_40;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.uicomponent.FlavorUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteManager;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.im.platform.PlatformAbility;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hotsoon.flame.api.IFlameService;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.IMFlavorServiceImpl;
import com.ss.android.ugc.aweme.im.service.rips.ContentState;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.notice.NoticeCountServiceImpl;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeList;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.route_preload.PreloadScene;
import com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.FollowNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.MultiNoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.cache.NoticeListCacheManager;
import com.ss.android.ugc.aweme.socialnotice.count.NoticeCountClearManager;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeListPreloadKevaOptExperiment;
import com.ss.android.ugc.aweme.socialnotice.fans.FansDetailPadFragment;
import com.ss.android.ugc.aweme.socialnotice.fans.FansNoticeListModuleV2;
import com.ss.android.ugc.aweme.socialnotice.fans.FollowRequestPresenter;
import com.ss.android.ugc.aweme.socialnotice.group.InteractiveGroupValueFetcher;
import com.ss.android.ugc.aweme.socialnotice.group.InteractiveGroupValueStore;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import com.ss.android.ugc.aweme.socialnotice.monitor.NoticeLatencyMonitor;
import com.ss.android.ugc.aweme.socialnotice.preload.NoticeListSmartPreloadHelper;
import com.ss.android.ugc.aweme.socialnotice.session.InteractiveAndFansSession;
import com.ss.android.ugc.aweme.socialnotice.session.InteractiveNoticeSession;
import com.ss.android.ugc.aweme.socialnotice.session.config.SessionInteractExtKt;
import com.ss.android.ugc.aweme.socialnotice.session.config.SocialNoticeConfigModel;
import com.ss.android.ugc.aweme.socialnotice.utils.InteractivePushGuideHeaderContentProvider;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeMobParams;
import com.ss.android.ugc.aweme.socialnotice.utils.SocialNoticeHandler;
import com.ss.android.ugc.aweme.socialnotice.view.activity.NotificationDetailActivity;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.thanks.ThanksDiggDialogHelper;
import com.ss.android.ugc.aweme.socialnotice.view.fragment.FansNoticeListFragment;
import com.ss.android.ugc.aweme.socialnotice.view.fragment.InteractiveNoticePageFragment;
import com.ss.android.ugc.aweme.socialnotice.view.fragment.InteractiveNoticePageFragmentPad;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SocialNoticeServiceImpl implements ISocialNoticeService {
    public static volatile SocialNoticeServiceImpl LIZ;

    public static SocialNoticeServiceImpl LJJIL() {
        if (LIZ == null) {
            synchronized (SocialNoticeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SocialNoticeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final C158F LIZIZ() {
        return C205145158y.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final InterfaceC205114157t LJI() {
        return new InterfaceC205114157t() { // from class: X.14Fq
            @Override // X.InterfaceC205114157t
            public final void LJIIIZ() {
                NoticeListSmartPreloadHelper.LIZIZ();
            }

            @Override // X.InterfaceC205114157t
            public final void LIZ(BaseNotice baseNotice, Integer num) {
                int iIntValue;
                Map<String, Object> map = NoticeListSmartPreloadHelper.LIZ;
                if (NoticeListPreloadKevaOptExperiment.LIZ()) {
                    Map<String, Object> map2 = NoticeListSmartPreloadHelper.LIZ;
                    map2.put("notice_detail", baseNotice);
                    map2.put("notice_group", num);
                    return;
                }
                NoticeListSmartPreloadHelper.LIZ().storeString("notice_detail", GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), baseNotice));
                Keva kevaLIZ = NoticeListSmartPreloadHelper.LIZ();
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                kevaLIZ.storeInt("notice_group", iIntValue);
            }

            @Override // X.InterfaceC205114157t
            public final void LIZIZ(int i, BaseNotice baseNotice, Integer num, String str) {
                Map<String, Object> map = NoticeListSmartPreloadHelper.LIZ;
                Task.call(new ACallableS3S1201000_40(i, baseNotice, num, str, 0), ThreadPoolHelper.getIOExecutor());
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final AbstractC19343310fE LJIJI() {
        return new FollowRequestPresenter();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final InterfaceC1255000ied LJJ() {
        return new InterfaceC1255000ied() { // from class: X.0iee
            @Override // X.InterfaceC1255000ied
            public final String getId() {
                return "NoticePreloadTaskMatcher";
            }

            @Override // X.InterfaceC1255000ied
            public final AbstractC2276421Dwj<?> LIZ(final InterfaceC1255020ief preloadContext) {
                String strLIZIZ;
                C1251120iYN c1251120iYN;
                Intrinsics.checkNotNullParameter(preloadContext, "preloadContext");
                PreloadScene scene = preloadContext.getScene();
                if (scene != null) {
                    if ((scene == PreloadScene.DEEPLINK_EXTERNAL || scene == PreloadScene.PUSH) && (strLIZIZ = preloadContext.LIZIZ()) != null) {
                        try {
                            if (Intrinsics.areEqual(Uri.parse(strLIZIZ).getHost(), "notification") && (preloadContext instanceof C1254900ieT) && (c1251120iYN = ((C1254900ieT) preloadContext).LIZIZ) != null && c1251120iYN.LIZJ) {
                                return new AbstractC2276421Dwj<Object>(preloadContext) { // from class: X.1Dwm
                                    @Override // X.AbstractC2276421Dwj
                                    public final Object LIZLLL() {
                                        ThreadPlus.submitRunnable(new Runnable() { // from class: X.1CwH
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                RouteManager.getInstance().preloadInterceptManager();
                                            }
                                        });
                                        if (FlavorUtils.Companion.isDouyin()) {
                                            C158Z.LIZIZ.LIZJ();
                                            return null;
                                        }
                                        return null;
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(preloadContext);
                                        Intrinsics.checkNotNullParameter(preloadContext, "preloadContext");
                                    }
                                };
                            }
                            return null;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.soc.pre1.not40", "isnothos", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            return null;
                        }
                    }
                    return null;
                }
                return null;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final InterfaceC2241121Cgt LJJIFFI() {
        return C159V.LIZ("notice_pss_total_duration");
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final InterfaceC1078110e3K LJJIJIIJI() {
        return new InterfaceC1078110e3K() { // from class: X.1Cg5
            @Override // X.InterfaceC1078110e3K
            public final String LIZIZ() {
                return C2242281Cil.LIZIZ;
            }

            @Override // X.InterfaceC1078110e3K
            public final String LLLZZIL() {
                return C2242281Cil.LIZ;
            }

            @Override // X.InterfaceC1078110e3K
            public final void LIZ(View view) {
                C2242931Cjo.LIZ(view);
            }

            @Override // X.InterfaceC1078110e3K
            public final void LIZJ(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                C194738110r.LIZIZ(view, false);
            }

            @Override // X.InterfaceC1078110e3K
            public final Observable<C20461814vF> LJFF(int i, C2122008Cx itemDisable) {
                Intrinsics.checkNotNullParameter(itemDisable, "itemDisable");
                Observable<C20461814vF> observableDispatchAction = C158T.b.dispatchAction(i, GsonUtil.toJson(itemDisable));
                Intrinsics.checkNotNullExpressionValue(observableDispatchAction, "dispatchAction(...)");
                return observableDispatchAction;
            }

            @Override // X.InterfaceC1078110e3K
            public final String LIZLLL(String spannableString, TextView textView, float f, float f2) {
                Intrinsics.checkNotNullParameter(spannableString, "spannableString");
                Intrinsics.checkNotNullParameter(textView, "textView");
                return C838830Wog.LIZIZ(spannableString, textView, f, f2);
            }

            @Override // X.InterfaceC1078110e3K
            public final String LJ(String spannableString, TextView textView, float f, float f2) {
                Intrinsics.checkNotNullParameter(spannableString, "spannableString");
                Intrinsics.checkNotNullParameter(textView, "textView");
                return C838830Wog.LIZ(spannableString, textView, f, f2, false, true);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final void LIZ() {
        C158Z.LIZIZ.LJJIJIIJIL(new SocialNoticeHandler());
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final InterfaceC205125158e LJIIIIZZ() {
        return (InterfaceC205125158e) NoticeServiceProvider.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final INoticeMobParams LJIILLIIL() {
        NoticeMobParams.Companion.getClass();
        return new NoticeMobParams();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final InterfaceC205124158d LJIJJLI() {
        return (InterfaceC205124158d) NoticeServiceProvider.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final AnonymousClass1593 LJJIII() {
        return (AnonymousClass1593) NoticeServiceProvider.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final void LJJIJ() {
        if (NoticeListCacheManager.LIZJ.compareAndSet(false, true)) {
            Task.callInBackground(CallableC20277914Fy.a);
        }
    }

    public static ISocialNoticeService LJJIJLIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISocialNoticeService.class, false);
        if (serviceFromMap != null) {
            return (ISocialNoticeService) serviceFromMap;
        }
        return LJJIL();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final String LJIJJ() {
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f116fe5);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final boolean isBlockIncentiveSendEntrance() {
        return ((IFlameService) ServiceManager.get().getService(IFlameService.class)).isBlockIncentiveSendEntrance();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final boolean LJJII() {
        boolean z;
        int followerCount = AccountProxyService.userService().getCurUser().getFollowerCount();
        boolean zIsWithCommerceEntry = AccountProxyService.userService().getCurUser().isWithCommerceEntry();
        int intValue = SettingsManager.getInstance().getIntValue("can_be_searched_by_strangers_max_follower_count", 5000);
        if (C0W1N.LIZIZ.LIZ(0, "key_can_be_searched_by_stranger") == 1) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canShowCanBeSearchedByStrangers: followerCount=");
        sb.append(followerCount);
        sb.append(", commerceDaren=");
        sb.append(zIsWithCommerceEntry);
        sb.append(", followerCountThreshold=");
        sb.append(intValue);
        sb.append(", isCanBeSearchedByStrangersSettingClosed=");
        sb.append(z);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i("FansNoticeMoreSettingExperimentManager", msg);
        if ((followerCount >= intValue || zIsWithCommerceEntry) && !z) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final Set<Integer> LJIJ() {
        int iLIZIZ;
        int iLIZIZ2;
        int iLIZIZ3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(422);
        linkedHashSet.add(64);
        linkedHashSet.add(434);
        linkedHashSet.add(436);
        linkedHashSet.add(401);
        linkedHashSet.add(7);
        linkedHashSet.add(3);
        linkedHashSet.add(435);
        linkedHashSet.add(94);
        linkedHashSet.add(28);
        linkedHashSet.add(456);
        linkedHashSet.add(457);
        linkedHashSet.add(Integer.valueOf(InteractiveGroupValueFetcher.LIZ()));
        if (InteractiveGroupValueFetcher.LIZIZ("12") != -1) {
            iLIZIZ = InteractiveGroupValueFetcher.LIZIZ("12");
        } else if (AppContextManager.INSTANCE.isDouyinLite()) {
            iLIZIZ = 603;
        } else {
            iLIZIZ = 602;
        }
        linkedHashSet.add(Integer.valueOf(iLIZIZ));
        if (InteractiveGroupValueFetcher.LIZIZ("14") != -1) {
            iLIZIZ2 = InteractiveGroupValueFetcher.LIZIZ("14");
        } else if (AppContextManager.INSTANCE.isDouyinLite()) {
            iLIZIZ2 = 605;
        } else {
            iLIZIZ2 = 604;
        }
        linkedHashSet.add(Integer.valueOf(iLIZIZ2));
        linkedHashSet.add(Integer.valueOf(NoticeConstantsHelper.LJ()));
        linkedHashSet.add(Integer.valueOf(NoticeConstantsHelper.LJFF()));
        linkedHashSet.add(Integer.valueOf(NoticeConstantsHelper.LJIIIIZZ()));
        linkedHashSet.add(Integer.valueOf(NoticeConstantsHelper.LJIIJJI()));
        linkedHashSet.add(Integer.valueOf(NoticeConstantsHelper.LJIIIZ()));
        linkedHashSet.add(Integer.valueOf(NoticeConstantsHelper.LIZIZ()));
        linkedHashSet.add(Integer.valueOf(NoticeConstantsHelper.LJI()));
        if (C205133158m.LIZ()) {
            if (InteractiveGroupValueFetcher.LIZIZ("18") != -1) {
                iLIZIZ3 = InteractiveGroupValueFetcher.LIZIZ("18");
            } else {
                iLIZIZ3 = 546;
            }
            linkedHashSet.add(Integer.valueOf(iLIZIZ3));
        }
        return linkedHashSet;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final String LJFF(String str) {
        return C412740G0f.LIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final AbstractC1861480yQp LJJIIJ(int i) {
        return new C159G(i, null);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final InterfaceC19335310dw LJJIIJZLJL(FragmentActivity fragmentActivity) {
        return new C19439110ug(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final AbstractC1861480yQp LJJIJIIJIL(int i) {
        return new C159H(i, null);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final void LJII(InterfaceC20462214vJ interfaceC20462214vJ) {
        NoticeLatencyMonitor.LIZ.getClass();
        NoticeLatencyMonitor.LIZLLL(interfaceC20462214vJ);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final Fragment LJIIL(Bundle bundle) {
        FansNoticeListFragment fansNoticeListFragment = new FansNoticeListFragment();
        fansNoticeListFragment.setArguments(bundle);
        return fansNoticeListFragment;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final void LJIILJJIL(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ThanksDiggDialogHelper.LIZ.getClass();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final InterfaceC2241981CiH LJJIIZ(C19437410uP params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new FansNoticeListModuleV2(params);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final Fragment LJJIIZI(Bundle bundle) {
        FansDetailPadFragment fansDetailPadFragment = new FansDetailPadFragment();
        fansDetailPadFragment.setArguments(bundle);
        return fansDetailPadFragment;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final String LIZJ(int i) {
        if (i == NoticeConstantsHelper.LJII()) {
            if (C205139158s.LIZIZ.LIZIZ().LJ()) {
                return "fans_interaction";
            }
            return "interactive_session";
        }
        if (i == NoticeConstantsHelper.LJI()) {
            return "fans_session";
        }
        if (i == NoticeConstantsHelper.LIZIZ()) {
            return "flame_session";
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final void LJIIJ(MultiNoticeResponse multiNoticeResponse) {
        List<AnonymousClass1561> listLJJLIIIJLJLI;
        boolean z = InteractivePushGuideHeaderContentProvider.LIZ;
        if (multiNoticeResponse != null && (listLJJLIIIJLJLI = multiNoticeResponse.LJJLIIIJLJLI()) != null) {
            Iterator<T> it = listLJJLIIIJLJLI.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((AnonymousClass1561) next).LJ() == NoticeConstantsHelper.LJII()) {
                    if (next != null) {
                        return;
                    }
                }
            }
        }
        if (!InteractivePushGuideHeaderContentProvider.LIZ) {
            InteractivePushGuideHeaderContentProvider.LIZIZ.onNext(Boolean.TRUE);
            InteractivePushGuideHeaderContentProvider.LIZ = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final void LJIIIZ(String str) {
        AnonymousClass1592 anonymousClass1592;
        BaseNotice baseNotice;
        User user;
        if (str == null) {
            str = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFollowRequestApprove fromUid=");
        sb.append(str);
        ALog.i("fans_session", StringBuilderCache.release(sb));
        if (str.length() != 0) {
            AbstractC1861480yQp abstractC1861480yQpLJ = IMProxy.get().getNoticeService().LJ("fans_session");
            String uid = null;
            if ((abstractC1861480yQpLJ instanceof C159G) && (anonymousClass1592 = (AnonymousClass1592) abstractC1861480yQpLJ) != null && (baseNotice = anonymousClass1592.f4162m) != null && baseNotice.getType() == 98) {
                FollowNotice followNotice = baseNotice.getFollowNotice();
                if (followNotice != null && (user = followNotice.getUser()) != null) {
                    uid = user.getUid();
                }
                if (Intrinsics.areEqual(uid, str)) {
                    ALog.i("fans_session", "onFollowRequestApprove, refreshFollowNotice");
                    C158Z.LIZIZ.LJJIFFI();
                    return;
                }
            }
            ALog.i("fans_session", "onFollowRequestApprove, target notice null, skip refresh");
        }
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final void LJJI(TextView countView) {
        String strCurrentShowTab;
        int noticeUnReadCount;
        Intrinsics.checkNotNullParameter(countView, "countView");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
            strCurrentShowTab = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FansDetailPage: curTabName = ");
        sb.append(strCurrentShowTab);
        CrashlyticsWrapper.log(4, "NoticeMigrate2MyProfileTab", StringBuilderCache.release(sb));
        if (!IMFlavorServiceImpl.LIZLLL().LIZ()) {
            return;
        }
        if (!ABManager.getInstance().getBooleanValue(true, "fans_detail_debug_mode", 31744, false)) {
            noticeUnReadCount = NoticeCountServiceImpl.LIZIZ().getNoticeUnReadCount("SocialNoticeServiceImpl#refreshNoticeUnReadCount");
            if (noticeUnReadCount <= 0) {
                ViewExtentionKt.LIZIZ(countView, false);
                return;
            }
        } else {
            noticeUnReadCount = 1000;
        }
        countView.setText(C158Z.LIZIZ.LJIJJLI(noticeUnReadCount));
        ViewExtentionKt.LIZIZ(countView, true);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final boolean LJIIZILJ(int i) {
        InteractiveGroupValueStore.LIZ.getClass();
        return ArraysKt___ArraysKt.contains(new int[]{NoticeConstantsHelper.LJI(), NoticeConstantsHelper.LJIIIIZZ(), 3, 44, 2, 43, 80, 6, 421, 12, NoticeConstantsHelper.LJII(), NoticeConstantsHelper.LJIIJJI(), NoticeConstantsHelper.LJIIJ(), NoticeConstantsHelper.LJIIIZ(), NoticeConstantsHelper.LIZIZ(), NoticeConstantsHelper.LJ(), NoticeConstantsHelper.LJFF(), 520, InteractiveGroupValueStore.LIZ("24")}, i);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final C159P LJ(Context context, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        return new AnonymousClass1595(context, lifecycleOwner);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final void LJIILL(Message message, NoticeList noticeList) {
        C2243141Ck9.LIZIZ("handleNoticeUnread: ");
        NoticeCountClearManager.LJFF(noticeList);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final void setCouldReduceUnreadDotCountAwemeIds(int i, Set<String> awemeIds) {
        Intrinsics.checkNotNullParameter(awemeIds, "awemeIds");
        Set<String> set = SocialNoticeHandler.LJFF;
        if (i == 53) {
            ConcurrentHashMap<Integer, Set<String>> concurrentHashMap = SocialNoticeHandler.LJI;
            Set<String> set2 = concurrentHashMap.get(Integer.valueOf(i));
            if (set2 != null && !set2.isEmpty()) {
                return;
            }
            concurrentHashMap.put(Integer.valueOf(i), awemeIds);
            return;
        }
        SocialNoticeHandler.LJI.put(Integer.valueOf(i), awemeIds);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean removeReadAwemeId(int r8, java.lang.String r9) {
        /*
            r7 = this;
            java.lang.String r0 = "awemeId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.util.Set<java.lang.String> r0 = com.ss.android.ugc.aweme.socialnotice.utils.SocialNoticeHandler.LJFF
            X.158Z r6 = X.C158Z.LIZIZ
            X.157S r3 = r6.LJJIJL(r8)
            r5 = 0
            if (r3 == 0) goto L78
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            com.ss.android.ugc.aweme.utils.ConcurrentHashSet r0 = r3.LIZLLL
            boolean r0 = r0.contains(r9)
            r4 = 1
            r2 = 53
            if (r0 == 0) goto L6c
            if (r8 == r2) goto L36
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.util.Set<java.lang.String>> r1 = com.ss.android.ugc.aweme.socialnotice.utils.SocialNoticeHandler.LJI
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            java.lang.Object r0 = r1.get(r0)
            java.util.Set r0 = (java.util.Set) r0
            if (r0 == 0) goto L6c
            boolean r0 = r0.contains(r9)
            if (r0 != r4) goto L6c
            if (r8 != r2) goto L41
        L36:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            com.ss.android.ugc.aweme.utils.ConcurrentHashSet r0 = r3.LIZLLL
            r0.remove(r9)
            r3.LIZJ(r9)
        L41:
            X.0IPj r0 = r6.LJIILL()
            java.lang.Integer r1 = r0.LIZ(r8)
            if (r1 == 0) goto L6c
            int r0 = r1.intValue()
            if (r0 < 0) goto L6c
            int r3 = r1.intValue()
            int r3 = r3 - r4
            com.ss.android.ugc.aweme.familiar.service.FamiliarTabService r2 = com.ss.android.ugc.aweme.familiar.service.FamiliarTabService.INSTANCE
            X.158P r0 = r2.dotService()
            java.lang.String r1 = r0.LJIILIIL()
            X.1D3b r0 = r2.getFamiliarTabStatics()
            r0.LJ(r8, r3, r1)
            com.ss.android.ugc.aweme.notice.api.NoticeManager.LJIIJ(r8, r3, r4)
            r5 = 1
        L6b:
            return r5
        L6c:
            com.ss.android.ugc.aweme.utils.ConcurrentHashSet r0 = r3.LJFF
            boolean r0 = r0.contains(r9)
            if (r0 == 0) goto L6b
            r3.LIZJ(r9)
            return r5
        L78:
            java.util.Set<java.lang.String> r0 = com.ss.android.ugc.aweme.socialnotice.utils.SocialNoticeHandler.LJFF
            r0.add(r9)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.impl.SocialNoticeServiceImpl.removeReadAwemeId(int, java.lang.String):boolean");
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final AbstractC1861480yQp LIZLLL(final int i, final BaseNotice baseNotice, final String str) {
        if (C205139158s.LIZIZ.LIZIZ().LIZIZ()) {
            return new AnonymousClass1592(i, baseNotice, str) { // from class: X.159F
                public String s;

                /* renamed from: t, reason: collision with root package name */
                public C1860750yPe f4164t;

                @Override // X.AnonymousClass1592
                public final String LJJ() {
                    return "fans_interaction";
                }

                @Override // X.InterfaceC1857260yK1
                public final AbstractC1859050yMu LJ() {
                    InteractiveAndFansSession interactiveAndFansSession = new InteractiveAndFansSession(this.l, this.f4162m);
                    interactiveAndFansSession.LJJIL(LJIIJ().getAvatar());
                    interactiveAndFansSession.LJJJJI(LJIIJ().getTitle());
                    return interactiveAndFansSession;
                }

                @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
                public final InterfaceC1857730yKm LJII() {
                    String str2;
                    UnreadState.UnreadStyle unreadStyle;
                    boolean zLIZIZ;
                    C1860750yPe c1860750yPe;
                    LJJIIJ();
                    boolean zBooleanValue = C158Z.LIZIZ.LJJ().getSecond().booleanValue();
                    if (C158L.LIZIZ(this.l)) {
                        zBooleanValue = true;
                    }
                    SocialLog socialLog = SocialLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("InteractiveAndFansSessionInteract buildUIState, unreadCount ");
                    sb.append(this.q);
                    sb.append(", isShowYellowDot ");
                    sb.append(zBooleanValue);
                    socialLog.LIZLLL("Social_Notice", StringBuilderCache.release(sb));
                    this.p = zBooleanValue;
                    String strLJJIFFI = LJJIFFI(this.n);
                    Intrinsics.checkNotNullParameter(strLJJIFFI, "<set-?>");
                    this.o = strLJJIFFI;
                    int i2 = this.b;
                    String stringValue = ABManager.getInstance().getStringValue(true, "notice_entrance_merge_title", 31744, "互动与关注消息");
                    Intrinsics.checkNotNullExpressionValue(stringValue, "text(...)");
                    AppImageUri appImageUri = AppImageUri.parse(R.drawable.__res_0x7f080937);
                    ContentState contentState = new ContentState(this.o, CollectionsKt__CollectionsKt.emptyList());
                    if (!IMInternalProxy.get().getExperimentService().LJIIL()) {
                        str2 = null;
                    } else {
                        str2 = this.s;
                    }
                    int i3 = this.q;
                    if (zBooleanValue) {
                        unreadStyle = UnreadState.UnreadStyle.Dot;
                    } else {
                        unreadStyle = UnreadState.UnreadStyle.Number;
                    }
                    UnreadState unreadState = new UnreadState(i3, unreadStyle, 0, this.l);
                    AnonymousClass1591 anonymousClass1591 = this.j;
                    if (anonymousClass1591 != null) {
                        zLIZIZ = anonymousClass1591.LIZIZ(this);
                    } else {
                        zLIZIZ = false;
                    }
                    if (C205139158s.LIZIZ.LIZIZ().LJIJJ()) {
                        c1860750yPe = this.f4164t;
                    } else {
                        c1860750yPe = null;
                    }
                    return new C1857680yKh("fans_interaction", i2, stringValue, appImageUri, contentState, str2, unreadState, new Function5<View, View, Integer, Integer, Map<String, ? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.socialnotice.session.InteractiveAndFansSessionInteract$buildUIState$1
                        {
                            super(5);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // kotlin.jvm.functions.Function5
                        public /* bridge */ /* synthetic */ Unit invoke(View view, View view2, Integer num, Integer num2, Map<String, ? extends String> map) {
                            C159F c159f;
                            BaseNotice baseNotice2;
                            View itemView = view;
                            View view3 = view2;
                            num.intValue();
                            int iIntValue = num2.intValue();
                            Map<String, ? extends String> param = map;
                            Intrinsics.checkNotNullParameter(itemView, "itemView");
                            Intrinsics.checkNotNullParameter(view3, "view");
                            Intrinsics.checkNotNullParameter(param, "param");
                            if (iIntValue != 1 && iIntValue != 2) {
                                if (iIntValue == 0 && C205139158s.LIZIZ.LIZIZ().LJIJJ()) {
                                    C159F c159f2 = this.this$0;
                                    Context context = view3.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    C159F c159f3 = this.this$0;
                                    SessionInteractExtKt.LIZIZ(c159f2, context, c159f3.l, "fans_interaction", new ALambdaS896S0100000_12(c159f3, 914));
                                }
                            } else {
                                C159V.LIZ("notice_pss_total_duration").start();
                                int i4 = this.this$0.l;
                                C205139158s c205139158s = C205139158s.LIZIZ;
                                c205139158s.LJIJJLI().LIZ(64, i4);
                                LJJII(param);
                                LJJIII();
                                NoticeMobParams.Companion.getClass();
                                NoticeMobParams noticeMobParams = new NoticeMobParams();
                                noticeMobParams.put("notice_enter_notification_enter_method", "old_enter_log");
                                c205139158s.LJJIJL(64, null, "click_message_notification", "message", null, noticeMobParams, AFLambdaS339S0000000_41.get$arr$(639));
                                C159F c159f4 = this.this$0;
                                c159f4.q = 0;
                                c159f4.LJIIZILJ();
                                if (!C1146530fpg.LIZIZ(this.this$0.n) && (baseNotice2 = (c159f = this.this$0).f4162m) != null) {
                                    c159f.n = null;
                                    int i5 = c159f.l;
                                    Set<String> set = SocialNoticeHandler.LJFF;
                                    C157P.LIZ(baseNotice2, i5, null, null, null);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }, zLIZIZ, null, c1860750yPe);
                }

                @Override // X.AnonymousClass1592, X.InterfaceC1861720yRD
                public final void LIZLLL(Function0<String> provider) {
                    Intrinsics.checkNotNullParameter(provider, "provider");
                    this.s = provider.invoke();
                }

                @Override // X.AnonymousClass1592
                public final void LJIJJLI(EventMapBuilder eventMapBuilder) {
                    Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
                    C1069970dqC.LIZ(eventMapBuilder, this.f4162m, "notification_notice");
                }

                @Override // X.AnonymousClass1592
                public final int LJJI(int i2) {
                    return NoticeManager.LJII(i2);
                }

                /* JADX WARN: Type inference failed for: r0v12, types: [T, kotlin.Unit] */
                @Override // X.AnonymousClass1592, X.InterfaceC1861720yRD
                public final void LIZJ(Function1<? super Boolean, C1860750yPe> provider) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(provider, "provider");
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                    if (!C205139158s.LIZIZ.LIZIZ().LJIJJ()) {
                        return;
                    }
                    if (this.i == 50) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.f4164t = provider.invoke(Boolean.valueOf(z));
                }

                /* JADX WARN: Illegal instructions before constructor call */
                /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
                {
                    int i2;
                    if (!C205139158s.LIZIZ.LIZIZ().LJIJJ()) {
                        i2 = 99995;
                    } else if (SocialNoticeConfigModel.LIZ(i)) {
                        i2 = 50;
                    } else {
                        i2 = 0;
                    }
                    long createTime = 0;
                    if (baseNotice != null) {
                        if (baseNotice.getCreateTime() < 10000000000L) {
                            if (baseNotice != null) {
                                createTime = baseNotice.getCreateTime();
                            }
                            createTime *= 1000;
                        } else if (baseNotice != null) {
                            createTime = baseNotice.getCreateTime();
                        }
                    } else {
                        createTime *= 1000;
                    }
                    super("fans_interaction", createTime, i2, i, baseNotice, str);
                    this.f4164t = SessionInteractExtKt.LIZ(this);
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                    LJJIIJ();
                    SocialLog socialLog = SocialLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("InteractiveAndFansSessionInteract init, unreadCount ");
                    sb.append(this.q);
                    socialLog.LIZLLL("Social_Notice", StringBuilderCache.release(sb));
                }
            };
        }
        return new AnonymousClass1592(i, baseNotice, str) { // from class: X.159E
            public String s;

            /* renamed from: t, reason: collision with root package name */
            public C1860750yPe f4163t;

            @Override // X.AnonymousClass1592
            public final String LJJ() {
                return "interaction";
            }

            @Override // X.InterfaceC1857260yK1
            public final AbstractC1859050yMu LJ() {
                InteractiveNoticeSession interactiveNoticeSession = new InteractiveNoticeSession(this.l, this.f4162m);
                interactiveNoticeSession.LJJIL(LJIIJ().getAvatar());
                interactiveNoticeSession.LJJJJI(LJIIJ().getTitle());
                return interactiveNoticeSession;
            }

            @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
            public final InterfaceC1857730yKm LJII() {
                String str2;
                UnreadState.UnreadStyle unreadStyle;
                boolean zLIZIZ;
                LJJIIJ();
                boolean zBooleanValue = C158Z.LIZIZ.LJJ().getSecond().booleanValue();
                if (C158L.LIZIZ(this.l)) {
                    List<Integer> downgradeGroupList = NoticeCountServiceImpl.LIZIZ().getDowngradeGroupList();
                    SocialLog socialLog = SocialLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("buildUIState: isDot ");
                    sb.append(true);
                    sb.append(", downGrade List ");
                    sb.append(downgradeGroupList);
                    socialLog.LIZLLL("Social_Notice", StringBuilderCache.release(sb));
                    zBooleanValue = true;
                }
                SocialLog socialLog2 = SocialLog.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("InteractiveSessionInteract buildUIState, unreadCount ");
                sb2.append(this.q);
                sb2.append(", isShowYellowDot ");
                sb2.append(zBooleanValue);
                socialLog2.LIZLLL("Social_Notice", StringBuilderCache.release(sb2));
                this.p = zBooleanValue;
                String strLJJIFFI = LJJIFFI(this.n);
                Intrinsics.checkNotNullParameter(strLJJIFFI, "<set-?>");
                this.o = strLJJIFFI;
                int i2 = this.b;
                String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1163bc);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                AppImageUri appImageUri = AppImageUri.parse(R.drawable.__res_0x7f080936);
                C1860750yPe c1860750yPe = null;
                ContentState contentState = new ContentState(this.o, CollectionsKt__CollectionsKt.emptyList());
                if (!IMInternalProxy.get().getExperimentService().LJIIL()) {
                    str2 = null;
                } else {
                    str2 = this.s;
                }
                int i3 = this.q;
                if (zBooleanValue) {
                    unreadStyle = UnreadState.UnreadStyle.Dot;
                } else {
                    unreadStyle = UnreadState.UnreadStyle.Number;
                }
                UnreadState unreadState = new UnreadState(i3, unreadStyle, 0, this.l);
                AnonymousClass1591 anonymousClass1591 = this.j;
                if (anonymousClass1591 != null) {
                    zLIZIZ = anonymousClass1591.LIZIZ(this);
                } else {
                    zLIZIZ = false;
                }
                if (C205139158s.LIZIZ.LIZIZ().LJIJJ()) {
                    c1860750yPe = this.f4163t;
                }
                return new C1857680yKh("interactive_session", i2, string, appImageUri, contentState, str2, unreadState, new Function5<View, View, Integer, Integer, Map<String, ? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.socialnotice.session.InteractiveSessionInteract$buildUIState$1
                    {
                        super(5);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.jvm.functions.Function5
                    public /* bridge */ /* synthetic */ Unit invoke(View view, View view2, Integer num, Integer num2, Map<String, ? extends String> map) {
                        String strCreateJumpSourceBtmToken;
                        C159E c159e;
                        BaseNotice baseNotice2;
                        View itemView = view;
                        View view3 = view2;
                        int iIntValue = num.intValue();
                        int iIntValue2 = num2.intValue();
                        Map<String, ? extends String> param = map;
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        Intrinsics.checkNotNullParameter(view3, "view");
                        Intrinsics.checkNotNullParameter(param, "param");
                        boolean z = true;
                        if (iIntValue2 != 1 && iIntValue2 != 2) {
                            if (iIntValue2 == 0 && C205139158s.LIZIZ.LIZIZ().LJIJJ()) {
                                C159E c159e2 = this.this$0;
                                Context context = view3.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                C159E c159e3 = this.this$0;
                                SessionInteractExtKt.LIZIZ(c159e2, context, c159e3.l, "interactive_session", new ALambdaS896S0100000_12(c159e3, 915));
                            }
                        } else {
                            C159V.LIZ("notice_pss_total_duration").start();
                            int i4 = this.this$0.l;
                            C205139158s c205139158s = C205139158s.LIZIZ;
                            c205139158s.LJIJJLI().LIZ(64, i4);
                            LJJII(param);
                            LJJIII();
                            AnonymousClass1591 anonymousClass15912 = this.this$0.j;
                            if (anonymousClass15912 == null || !anonymousClass15912.LIZ()) {
                                z = false;
                            }
                            if (z) {
                                NoticeMobParams.Companion.getClass();
                                NoticeMobParams noticeMobParams = new NoticeMobParams();
                                noticeMobParams.put("notice_enter_notification_enter_method", "old_enter_log");
                                Fragment fragmentLJIL = c205139158s.LJIL(null, "click_message_notification", "message", null, noticeMobParams, true, null);
                                AnonymousClass1591 anonymousClass15913 = this.this$0.j;
                                if (anonymousClass15913 != null) {
                                    Context context2 = view3.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                    anonymousClass15913.LIZLLL(context2, fragmentLJIL, "interactive_fragment");
                                }
                            } else {
                                NoticeMobParams.Companion.getClass();
                                NoticeMobParams noticeMobParams2 = new NoticeMobParams();
                                noticeMobParams2.put("notice_enter_notification_enter_method", "old_enter_log");
                                if (PlatformAbility.LIZIZ.getBizSessionLegou().LJIILL()) {
                                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("c580804.d81774_i");
                                    sb3.append(iIntValue);
                                    String strRelease = StringBuilderCache.release(sb3);
                                    PageFinder pageFinderVia = PageFinder.via(view3);
                                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                                    strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(strRelease, pageFinderVia, null);
                                } else {
                                    strCreateJumpSourceBtmToken = null;
                                }
                                c205139158s.LJJIJL(64, null, "click_message_notification", "message", null, noticeMobParams2.put("source_btm_token", strCreateJumpSourceBtmToken), AFLambdaS339S0000000_41.get$arr$(641));
                            }
                            C159E c159e4 = this.this$0;
                            c159e4.q = 0;
                            c159e4.LJIIZILJ();
                            if (!C1146530fpg.LIZIZ(this.this$0.n) && (baseNotice2 = (c159e = this.this$0).f4162m) != null) {
                                c159e.n = null;
                                int i5 = c159e.l;
                                Set<String> set = SocialNoticeHandler.LJFF;
                                C157P.LIZ(baseNotice2, i5, null, null, null);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, zLIZIZ, null, c1860750yPe);
            }

            @Override // X.AnonymousClass1592, X.InterfaceC1861720yRD
            public final void LIZLLL(Function0<String> provider) {
                Intrinsics.checkNotNullParameter(provider, "provider");
                this.s = provider.invoke();
            }

            @Override // X.AnonymousClass1592
            public final void LJIJJLI(EventMapBuilder eventMapBuilder) {
                Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
                C1069970dqC.LIZ(eventMapBuilder, this.f4162m, "notification_notice");
            }

            @Override // X.AnonymousClass1592
            public final int LJJI(int i2) {
                return NoticeManager.LJII(i2);
            }

            /* JADX WARN: Type inference failed for: r0v12, types: [T, kotlin.Unit] */
            @Override // X.AnonymousClass1592, X.InterfaceC1861720yRD
            public final void LIZJ(Function1<? super Boolean, C1860750yPe> provider) {
                boolean z;
                Intrinsics.checkNotNullParameter(provider, "provider");
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                if (!C205139158s.LIZIZ.LIZIZ().LJIJJ()) {
                    return;
                }
                if (this.i == 50) {
                    z = true;
                } else {
                    z = false;
                }
                this.f4163t = provider.invoke(Boolean.valueOf(z));
            }

            /* JADX WARN: Illegal instructions before constructor call */
            /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
            {
                int i2;
                if (!C205139158s.LIZIZ.LIZIZ().LJIJJ()) {
                    i2 = 99995;
                } else if (SocialNoticeConfigModel.LIZ(i)) {
                    i2 = 50;
                } else {
                    i2 = 0;
                }
                long createTime = 0;
                if (baseNotice != null) {
                    if (baseNotice.getCreateTime() < 10000000000L) {
                        if (baseNotice != null) {
                            createTime = baseNotice.getCreateTime();
                        }
                        createTime *= 1000;
                    } else if (baseNotice != null) {
                        createTime = baseNotice.getCreateTime();
                    }
                } else {
                    createTime *= 1000;
                }
                super("interactive_session", createTime, i2, i, baseNotice, str);
                this.f4163t = SessionInteractExtKt.LIZ(this);
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                LJJIIJ();
                SocialLog socialLog = SocialLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InteractiveSessionInteract init, unreadCount ");
                sb.append(this.q);
                socialLog.LIZLLL("Social_Notice", StringBuilderCache.release(sb));
            }
        };
    }

    public static final void LJJJ(int i, String str, String str2) {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("is_push_to_comment", true);
        intent.putExtra("enter_method", str);
        if (i == 3) {
            intent.putExtra("from_comment_with_danamku", true);
        }
        if (!TextUtils.isEmpty(str2)) {
            intent.putExtra("mark_read_notice_id", str2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(topActivity, NotificationDetailActivity.Y3(topActivity, i, 0, null, intent));
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final void LJJIJIL(int i, String str, String str2) {
        Activity previousActivity = ActivityStack.getPreviousActivity();
        boolean zLIZIZ = C205160159n.LIZIZ();
        if (previousActivity == null) {
            if (zLIZIZ) {
                LJJIJL(i, null, str2, null, str, null, AFLambdaS339S0000000_41.get$arr$(636));
                return;
            } else {
                LJJJ(i, str2, str);
                return;
            }
        }
        if (previousActivity instanceof NotificationDetailActivity) {
            Intent intent = ((AmeActivity) previousActivity).getIntent();
            int intExtra = 64;
            if (intent != null) {
                intExtra = intent.getIntExtra("from_where", 64);
            }
            if (intExtra == i) {
                return;
            }
        }
        if (zLIZIZ) {
            LJJIJL(i, null, str2, null, str, null, AFLambdaS339S0000000_41.get$arr$(637));
        } else {
            LJJJ(i, str2, str);
        }
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final AnonymousClass1594 LJIIJJI(int i, BaseNotice notice, Context context, int i2) {
        Object next;
        AnonymousClass1594 anonymousClass1594LIZ;
        Intrinsics.checkNotNullParameter(notice, "notice");
        Intrinsics.checkNotNullParameter(context, "context");
        Iterator<T> it = new C2240751CgI().LIZ.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!((AbstractC205141158u) next).LIZIZ(notice));
        AbstractC205141158u abstractC205141158u = (AbstractC205141158u) next;
        if (abstractC205141158u == null || (anonymousClass1594LIZ = abstractC205141158u.LIZ(context, notice, i2)) == null) {
            return new AnonymousClass1594("");
        }
        return anonymousClass1594LIZ;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final void LJIILIIL(Context context, int i, int i2, String str, Intent extraIntent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extraIntent, "extraIntent");
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, NotificationDetailActivity.Y3(context, i, i2, str, extraIntent));
    }

    public static Bundle LJJIZ(int i, String str, String str2, String str3, String str4, INoticeMobParams iNoticeMobParams) {
        String str5;
        HashMap map = new HashMap();
        Integer numValueOf = Integer.valueOf(NoticeConstantsHelper.LJIIIIZZ());
        int[] iArr = {NoticeConstantsHelper.LJIIIIZZ()};
        Lazy lazy = NoticeManager.LIZ;
        map.put(numValueOf, Integer.valueOf(NoticeManager.LJI(iArr)));
        map.put(Integer.valueOf(NoticeConstantsHelper.LJFF()), Integer.valueOf(NoticeManager.LJI(new int[]{NoticeConstantsHelper.LJFF()})));
        map.put(Integer.valueOf(NoticeConstantsHelper.LJ()), Integer.valueOf(NoticeManager.LJI(new int[]{NoticeConstantsHelper.LJ()})));
        map.put(421, Integer.valueOf(NoticeManager.LJI(new int[]{421})));
        int iLJI = NoticeManager.LJI(new int[]{NoticeConstantsHelper.LJII()});
        Bundle bundle = new Bundle();
        FragmentBundleDataDelegateKt.put(bundle, "from_where", Integer.valueOf(i));
        FragmentBundleDataDelegateKt.put(bundle, "unRead_message_count", Integer.valueOf(iLJI));
        FragmentBundleDataDelegateKt.put(bundle, "enter_from", str);
        FragmentBundleDataDelegateKt.put(bundle, "enter_method", str2);
        FragmentBundleDataDelegateKt.put(bundle, "previous_page", str3);
        FragmentBundleDataDelegateKt.put(bundle, "sub_tab_unread_count_map", map);
        if (!TextUtils.isEmpty(str4)) {
            FragmentBundleDataDelegateKt.put(bundle, "mark_read_notice_id", str4);
        }
        if (iNoticeMobParams != null) {
            iNoticeMobParams.forEach(new ALambdaS958S0100000_21(bundle, 51));
        }
        if (str != null) {
            FragmentBundleDataDelegateKt.put(bundle, "notice_enter_notification_enter_method", "old_enter_log");
        }
        if (PlatformAbility.LIZIZ.getBizSessionLegou().LJIILL()) {
            if (iNoticeMobParams != null) {
                str5 = iNoticeMobParams.get("source_btm_token");
            } else {
                str5 = null;
            }
            FragmentBundleDataDelegateKt.put(bundle, "source_btm_token", str5);
        }
        return bundle;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final Fragment LJIL(String str, String str2, String str3, String str4, INoticeMobParams iNoticeMobParams, boolean z, Function0 function0) {
        Fragment interactiveNoticePageFragment;
        Bundle bundleLJJIZ = LJJIZ(64, str, str2, str3, str4, iNoticeMobParams);
        if (z) {
            interactiveNoticePageFragment = new InteractiveNoticePageFragmentPad();
        } else {
            interactiveNoticePageFragment = new InteractiveNoticePageFragment();
        }
        interactiveNoticePageFragment.setArguments(bundleLJJIZ);
        return interactiveNoticePageFragment;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService
    public final void LJJIJL(int i, String str, String str2, String str3, String str4, INoticeMobParams iNoticeMobParams, Function0<Unit> function0) {
        Activity resumedActivity = ActivityStack.getResumedActivity();
        if (resumedActivity == null && (resumedActivity = ActivityStack.getTopActivity()) == null) {
            return;
        }
        Bundle bundleLJJIZ = LJJIZ(i, str, str2, str3, str4, iNoticeMobParams);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(resumedActivity, "aweme://notification");
        smartRouteBuildRoute.withParam(bundleLJJIZ);
        Bundle bundle = new Bundle();
        bundle.putBinder("page_finish_call_back", new BinderC1259780imL(function0));
        smartRouteBuildRoute.withParam("page_call_back", bundle);
        smartRouteBuildRoute.open();
    }
}
