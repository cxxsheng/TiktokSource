package com.ss.android.ugc.aweme.follow.tetris.component.notice;

import X.AbstractC21633419ej;
import X.C039G;
import X.C0G0D;
import X.C0O4K;
import X.C1021840caZ;
import X.C1022340cbN;
import X.C142P;
import X.C142S;
import X.C14LD;
import X.C1D7I;
import X.C1D7Q;
import X.C1D7R;
import X.C1D7T;
import X.C1D7U;
import X.C2004007mN;
import X.C20267814Cb;
import X.C2251961CyN;
import X.C788130Up6;
import X.InterfaceC1020910cZ4;
import X.InterfaceC1021830caY;
import X.InterfaceC2254811D7c;
import X.InterfaceC2254821D7d;
import X.InterfaceC2254841D7f;
import Y.AComparatorS818S0100000_40;
import Y.AComparatorS90S0000000_40;
import Y.AObjectS183S0100000_48;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.dot.FollowNoticeType;
import com.ss.android.ugc.aweme.experiment.FollowTabRedPointStableOpt;
import com.ss.android.ugc.aweme.feed.experiment.FollowLiveBubbleGuideOptExp;
import com.ss.android.ugc.aweme.notice.api.bean.FollowTabNoticeEvent;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS454S0000000_40;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes44.dex */
public final class FollowRedPointComponentNew extends BaseComponent<ViewModel> implements InterfaceC2254841D7f {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ Collection f10215m;
    public FollowTabNoticeEvent b;
    public AObjectS183S0100000_48 d;
    public BasicNoticeHandler h;
    public FollowFeedRedPointViewProxy k;
    public boolean a = true;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 402));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 161));
    public final PriorityQueue<NoticeCount> f = new PriorityQueue<>(2, new AComparatorS818S0100000_40((Function2) AFLambdaS454S0000000_40.get$arr$(6), 1));
    public final List<InterfaceC2254811D7c> g = new ArrayList();
    public final Lazy i = LazyKt__LazyJVMKt.lazy((FollowRedPointComponentNew$mMainThreadHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.follow.tetris.component.notice.FollowRedPointComponentNew$mMainThreadHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "FollowRedPointComponentNew$mMainThreadHandler$2_invoke");
            return transmitHandler;
        }
    });
    public final C2251961CyN j = new IAccountService.ILoginOrLogoutListener() { // from class: X.1CyN
        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final String getListenerTag() {
            return "FollowRedPointComponentNew";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final void onAccountResult(int i, boolean z, int i2, User user) {
            if (i == 2) {
                this.a.LLII();
            }
        }
    };
    public final C1D7U l = new InterfaceC2254821D7d() { // from class: X.1D7U
        @Override // X.InterfaceC2254821D7d
        public final void LIZ(InterfaceC2254811D7c handler) {
            int group;
            Intrinsics.checkNotNullParameter(handler, "handler");
            if (!this.LIZ.f.isEmpty()) {
                String strLIZIZ = handler.LIZIZ();
                if (C2004007mN.LIZ) {
                    C1D7R c1d7r = C1D7R.LIZ;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "downgrade");
                    eventMapBuilderNewBuilder.appendParam("from", strLIZIZ);
                    NoticeCount noticeCountPeek = this.LIZ.f.peek();
                    int group2 = -1;
                    if (noticeCountPeek != null) {
                        group = noticeCountPeek.getGroup();
                    } else {
                        group = -1;
                    }
                    eventMapBuilderNewBuilder.appendParam("to", C1D7R.LIZ(group));
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    c1d7r.LIZJ(mapBuilder);
                    FragmentActivity activity = this.LIZ.getActivity();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("O3: downgrade, from ");
                    sb.append(strLIZIZ);
                    sb.append(" to ");
                    NoticeCount noticeCountPeek2 = this.LIZ.f.peek();
                    if (noticeCountPeek2 != null) {
                        group2 = noticeCountPeek2.getGroup();
                    }
                    sb.append(C1D7R.LIZ(group2));
                    c1d7r.LIZIZ(activity, StringBuilderCache.release(sb));
                }
            } else {
                C142P.LJIIJ = 0;
            }
            if (!Intrinsics.areEqual(handler, this.LIZ.h)) {
                return;
            }
            this.LIZ.LLIIII();
        }
    };

    static {
        ArrayList arrayList = new ArrayList(5);
        f10215m = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_VIEW_CREATED, false, "beforeSuperOnViewCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(103, 0, State.ON_VIEW_CREATED, false, "onViewCreate"));
        arrayList.add(new C0O4K(104, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(105, 0, State.ON_RESUME, false, "onResume"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return f10215m;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "FollowRedPointComponentNew";
    }

    public final void LLII() {
        this.f.clear();
        Iterator it = ((ArrayList) this.g).iterator();
        while (it.hasNext()) {
            ((InterfaceC2254811D7c) it.next()).LIZ();
        }
        ((ArrayList) this.g).clear();
        this.h = null;
    }

    public final void LLIIII() {
        Integer numValueOf;
        NoticeCount noticeCountPoll = this.f.poll();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryShowNoticeByPriority size = ");
        sb.append(this.f.size());
        sb.append(", currentType = ");
        FollowFeedRedPointViewProxy followFeedRedPointViewProxy = null;
        if (noticeCountPoll != null) {
            numValueOf = Integer.valueOf(noticeCountPoll.getGroup());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        if (noticeCountPoll == null) {
            this.h = null;
            C142S.LIZIZ = null;
            return;
        }
        FollowFeedRedPointViewProxy followFeedRedPointViewProxy2 = this.k;
        if (followFeedRedPointViewProxy2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewProxy");
        } else {
            followFeedRedPointViewProxy = followFeedRedPointViewProxy2;
        }
        BasicNoticeHandler basicNoticeHandlerLIZ = C1D7T.LIZ(noticeCountPoll, followFeedRedPointViewProxy, this.l);
        if (basicNoticeHandlerLIZ != null) {
            ((ArrayList) this.g).add(basicNoticeHandlerLIZ);
            this.h = basicNoticeHandlerLIZ;
            basicNoticeHandlerLIZ.LJIIIZ();
        }
    }

    @Subscribe
    public final void onFollowTabSelectEvent(C1D7Q event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.getClass();
        BasicNoticeHandler basicNoticeHandler = this.h;
        if (basicNoticeHandler != null) {
            basicNoticeHandler.LJI();
        }
    }

    public final void LLI(List<NoticeCount> list) {
        LLII();
        LLFZ(list);
        this.f.addAll(list);
        if (this.f.isEmpty()) {
            return;
        }
        LLIIII();
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        super.init(fragmentOrActivity);
        FollowFeedRedPointViewProxy followFeedRedPointViewProxy = new FollowFeedRedPointViewProxy(getFragment(), getActivity(), (Handler) this.i.getValue());
        this.k = followFeedRedPointViewProxy;
        Fragment fragment = followFeedRedPointViewProxy.LIZ;
        if (fragment != null) {
            ((LiveData) followFeedRedPointViewProxy.LIZJ.getValue()).observe(fragment, new AObjectS183S0100000_48(followFeedRedPointViewProxy, 32));
        }
    }

    public static void LLFZ(List list) {
        boolean z;
        int count;
        Object next;
        int count2;
        Object next2;
        int count3;
        Iterator it = list.iterator();
        while (true) {
            z = true;
            count = 0;
            if (it.hasNext()) {
                next = it.next();
                if (((NoticeCount) next).getGroup() == 40) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NoticeCount noticeCount = (NoticeCount) next;
        if (noticeCount != null) {
            count2 = noticeCount.getCount();
        } else {
            count2 = 0;
        }
        Iterator it2 = list.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (((NoticeCount) next2).getGroup() == 38) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        NoticeCount noticeCount2 = (NoticeCount) next2;
        if (noticeCount2 != null) {
            count3 = noticeCount2.getCount();
        } else {
            count3 = 0;
        }
        int i = count2 - count3;
        Iterator it3 = list.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next3 = it3.next();
            if (((NoticeCount) next3).getGroup() == 491) {
                if (next3 == null) {
                    break;
                }
            }
        }
        z = false;
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            NoticeCount noticeCount3 = (NoticeCount) it4.next();
            C14LD extra = noticeCount3.getExtra();
            if (extra != null && extra.LIZJ() != null) {
                int group = noticeCount3.getGroup();
                if (group != 40) {
                    if (group == 41) {
                        count += noticeCount3.getCount();
                    }
                } else {
                    count += noticeCount3.getCount();
                    if (z) {
                        noticeCount3.setDuration(((Number) FollowLiveBubbleGuideOptExp.LIZ.getValue()).intValue());
                    }
                }
                noticeCount3.setRealCount(i);
            }
        }
        C142P.LJIIJ = count;
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            NoticeCount noticeCount4 = (NoticeCount) it5.next();
            if (noticeCount4.getGroup() == 40) {
                C142P c142p = C142P.LIZ;
                C142P.LJIJ = new C1022340cbN(noticeCount4.getHighValueLiveCount(), noticeCount4.getCommonLiveCount(), noticeCount4.getHighValueVideoCount());
                return;
            }
        }
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onFollowTabNoticeEvent(FollowTabNoticeEvent event) {
        String strSc;
        String strSc2;
        String noticeName;
        Boolean boolValueOf;
        Object next;
        Integer numLIZ;
        Integer numLIZ2;
        C1D7I c1d7iLIZJ;
        C1D7I c1d7iLIZJ2;
        String noticeName2;
        Integer numLIZ3;
        Integer numLIZ4;
        Integer numLIZ5;
        NoticeCount noticeCount;
        NoticeCount noticeCount2;
        C14LD extra;
        C1D7I c1d7iLIZJ3;
        C1D7I c1d7iLIZJ4;
        C1D7I c1d7iLIZJ5;
        NoticeCount noticeCount3;
        C14LD extra2;
        C1D7I c1d7iLIZJ6;
        NoticeCount noticeCount4;
        NoticeCount noticeCount5;
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        EventBus.getDefault().removeStickyEvent(event);
        if (C2004007mN.LIZ) {
            for (NoticeCount noticeCount6 : event.LIZ()) {
                C1D7R c1d7r = C1D7R.LIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "receive_notice");
                eventMapBuilderNewBuilder.appendParam("sticky", event.LIZLLL ? 1 : 0);
                if (this.b == null) {
                    i = 0;
                } else {
                    i = 1;
                }
                eventMapBuilderNewBuilder.appendParam("cache_event", i);
                eventMapBuilderNewBuilder.appendParam("is_cold_start", event.LIZLLL ? 1 : 0);
                eventMapBuilderNewBuilder.appendParam("notice_type", noticeCount6.getNoticeName());
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                c1d7r.LIZJ(mapBuilder);
            }
            C1D7R.LIZ.LIZIZ(getActivity(), "K1:receive notice");
        }
        if (this.a && event.LIZJ) {
            this.b = event;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mTabChangerManager.getCurTabName=");
        InterfaceC1020910cZ4 interfaceC1020910cZ4 = (InterfaceC1020910cZ4) this.c.getValue();
        Integer numLIZ6 = null;
        if (interfaceC1020910cZ4 != null) {
            strSc = interfaceC1020910cZ4.sc();
        } else {
            strSc = null;
        }
        sb.append(strSc);
        StringBuilderCache.release(sb);
        if (AccountProxyService.userService().isLogin() && !TextUtils.isEmpty(AccountProxyService.userService().getCurUserId()) && this.c.getValue() != null) {
            InterfaceC1020910cZ4 interfaceC1020910cZ42 = (InterfaceC1020910cZ4) this.c.getValue();
            if (interfaceC1020910cZ42 != null) {
                strSc2 = interfaceC1020910cZ42.sc();
            } else {
                strSc2 = null;
            }
            if (!TextUtils.equals("FOLLOW", strSc2) && !ComplianceServiceProvider.teenModeService().isInTeenagerModeNewVersion()) {
                List<NoticeCount> listLIZ = event.LIZ();
                Iterator<T> it = listLIZ.iterator();
                while (it.hasNext()) {
                    ((NoticeCount) it.next()).setSource(event.LJ);
                }
                if (listLIZ.isEmpty()) {
                    return;
                }
                String str = event.LJFF;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                C142S.LJ = str;
                List<NoticeCount> listLIZ2 = event.LIZ();
                C142P c142p = C142P.LIZ;
                if (C142P.LJIIJ(listLIZ2)) {
                    c142p.LJIL(true);
                }
                if (FollowTabRedPointStableOpt.LIZ()) {
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    BasicNoticeHandler basicNoticeHandler = this.h;
                    if (basicNoticeHandler != null && (noticeCount5 = basicNoticeHandler.LIZLLL) != null) {
                        noticeName = noticeCount5.getNoticeName();
                    } else {
                        noticeName = null;
                    }
                    eventMapBuilderNewBuilder2.appendParam("current_notice_type", noticeName);
                    BasicNoticeHandler basicNoticeHandler2 = this.h;
                    if (basicNoticeHandler2 != null && (noticeCount4 = basicNoticeHandler2.LIZLLL) != null) {
                        boolValueOf = Boolean.valueOf(noticeCount4.getFromLocal());
                    } else {
                        boolValueOf = null;
                    }
                    eventMapBuilderNewBuilder2.appendParam("is_from_local", boolValueOf);
                    Iterator<T> it2 = listLIZ.iterator();
                    if (!it2.hasNext()) {
                        next = null;
                    } else {
                        next = it2.next();
                        if (it2.hasNext()) {
                            C14LD extra3 = ((NoticeCount) next).getExtra();
                            if (extra3 != null && (c1d7iLIZJ2 = extra3.LIZJ()) != null) {
                                numLIZ = c1d7iLIZJ2.LIZ();
                            } else {
                                numLIZ = null;
                            }
                            int iLJI = C0G0D.LJI(numLIZ);
                            do {
                                Object next2 = it2.next();
                                C14LD extra4 = ((NoticeCount) next2).getExtra();
                                if (extra4 != null && (c1d7iLIZJ = extra4.LIZJ()) != null) {
                                    numLIZ2 = c1d7iLIZJ.LIZ();
                                } else {
                                    numLIZ2 = null;
                                }
                                int iLJI2 = C0G0D.LJI(numLIZ2);
                                if (iLJI > iLJI2) {
                                    next = next2;
                                    iLJI = iLJI2;
                                }
                            } while (it2.hasNext());
                        }
                    }
                    NoticeCount noticeCount7 = (NoticeCount) next;
                    if (noticeCount7 != null) {
                        noticeName2 = noticeCount7.getNoticeName();
                    } else {
                        noticeName2 = null;
                    }
                    eventMapBuilderNewBuilder2.appendParam("new_notice_type", noticeName2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("red_point_stable", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.follow.tetris.component.notice.FollowRedPointComponentNew", "com.ss.android.ugc.aweme.follow.tetris.component.notice.FollowRedPointComponentNew", "processNoticeListByLevel", "(Ljava/util/List;)V", "0");
                    if (this.h == null) {
                        LLI(listLIZ);
                        return;
                    }
                    LLFZ(listLIZ);
                    if (listLIZ.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(listLIZ, new AComparatorS90S0000000_40(2));
                    }
                    BasicNoticeHandler basicNoticeHandler3 = this.h;
                    if (basicNoticeHandler3 != null && (noticeCount3 = basicNoticeHandler3.LIZLLL) != null && (extra2 = noticeCount3.getExtra()) != null && (c1d7iLIZJ6 = extra2.LIZJ()) != null) {
                        numLIZ3 = c1d7iLIZJ6.LIZ();
                    } else {
                        numLIZ3 = null;
                    }
                    int iLJI3 = C0G0D.LJI(numLIZ3);
                    C14LD extra5 = listLIZ.get(0).getExtra();
                    if (extra5 != null && (c1d7iLIZJ5 = extra5.LIZJ()) != null) {
                        numLIZ4 = c1d7iLIZJ5.LIZ();
                    } else {
                        numLIZ4 = null;
                    }
                    if (iLJI3 > C0G0D.LJI(numLIZ4)) {
                        LLI(listLIZ);
                        return;
                    }
                    C14LD extra6 = listLIZ.get(0).getExtra();
                    if (extra6 != null && (c1d7iLIZJ4 = extra6.LIZJ()) != null) {
                        numLIZ5 = c1d7iLIZJ4.LIZ();
                    } else {
                        numLIZ5 = null;
                    }
                    int iLJI4 = C0G0D.LJI(numLIZ5);
                    BasicNoticeHandler basicNoticeHandler4 = this.h;
                    if (basicNoticeHandler4 != null && (noticeCount2 = basicNoticeHandler4.LIZLLL) != null && (extra = noticeCount2.getExtra()) != null && (c1d7iLIZJ3 = extra.LIZJ()) != null) {
                        numLIZ6 = c1d7iLIZJ3.LIZ();
                    }
                    if (iLJI4 == C0G0D.LJI(numLIZ6)) {
                        NoticeCount noticeCount8 = listLIZ.get(0);
                        BasicNoticeHandler basicNoticeHandler5 = this.h;
                        if (basicNoticeHandler5 != null && (noticeCount = basicNoticeHandler5.LIZLLL) != null && noticeCount8.getGroup() == noticeCount.getGroup()) {
                            basicNoticeHandler5.LJIIJ(noticeCount8);
                        }
                        listLIZ.remove(0);
                    }
                    this.f.clear();
                    this.f.addAll(listLIZ);
                    return;
                }
                LLI(listLIZ);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        C20267814Cb c20267814CbLIZIZ;
        NoticeCount noticeCount;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            EventBusWrapper.register(this);
            return;
        }
        if (i == 102) {
            EventBusWrapper.unregister(this);
            AccountService.LIZLLL().removeLoginOrLogoutListener(this.j);
            ((AbstractC21633419ej) this.e.getValue()).Fl1(this.d);
            LLII();
            return;
        }
        FollowFeedRedPointViewProxy followFeedRedPointViewProxy = null;
        if (i == 103) {
            this.a = false;
            Fragment fragment = getFragment();
            if (fragment != null) {
                AObjectS183S0100000_48 aObjectS183S0100000_48 = new AObjectS183S0100000_48(this, 33);
                this.d = aObjectS183S0100000_48;
                ((AbstractC21633419ej) this.e.getValue()).Cl1(fragment, aObjectS183S0100000_48);
            }
            FollowTabNoticeEvent followTabNoticeEvent = this.b;
            if (followTabNoticeEvent != null) {
                onFollowTabNoticeEvent(followTabNoticeEvent);
                this.b = null;
                return;
            }
            return;
        }
        if (i == 104) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LIZ(InterfaceC2254841D7f.class, this, activity);
            AccountService.LIZLLL().addLoginOrLogoutListener(this.j);
            return;
        }
        if (i == 105) {
            if (FollowTabRedPointStableOpt.LIZ()) {
                FollowFeedRedPointViewProxy followFeedRedPointViewProxy2 = this.k;
                if (followFeedRedPointViewProxy2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewProxy");
                } else {
                    followFeedRedPointViewProxy = followFeedRedPointViewProxy2;
                }
                followFeedRedPointViewProxy.getClass();
                InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
                if (!interfaceC1021830caY.Fd() && !interfaceC1021830caY.eg() && (c20267814CbLIZIZ = C142P.LIZ.LIZIZ()) != null && (noticeCount = c20267814CbLIZIZ.LJIIJ) != null) {
                    noticeCount.setFromLocal(true);
                    LLII();
                    this.f.offer(noticeCount);
                    LLIIII();
                    return;
                }
                return;
            }
            FollowFeedRedPointViewProxy followFeedRedPointViewProxy3 = this.k;
            if (followFeedRedPointViewProxy3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewProxy");
            } else {
                followFeedRedPointViewProxy = followFeedRedPointViewProxy3;
            }
            followFeedRedPointViewProxy.getClass();
            InterfaceC1021830caY interfaceC1021830caY2 = C1021840caZ.LIZ;
            if (interfaceC1021830caY2.Fd() || interfaceC1021830caY2.eg() || !C142P.LIZ.LIZ()) {
                return;
            }
            NoticeCount noticeCount2 = new NoticeCount(1, 40, 0, null, 1, 0L, 2, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 1, 0, "", -1, "yellow_dot", 0, 0, FollowNoticeType.DOT.getComponentId(), null, 0, 0, 0, true, -1);
            LLII();
            this.f.offer(noticeCount2);
            LLIIII();
        }
    }
}
