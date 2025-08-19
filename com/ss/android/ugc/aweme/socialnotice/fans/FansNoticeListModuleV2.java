package com.ss.android.ugc.aweme.socialnotice.fans;

import X.AnonymousClass1580;
import X.C020S;
import X.C034E;
import X.C08CP;
import X.C08CQ;
import X.C0FFS;
import X.C0LNW;
import X.C0XH9;
import X.C105C;
import X.C110I;
import X.C110O;
import X.C110R;
import X.C110U;
import X.C110V;
import X.C110Y;
import X.C110Z;
import X.C112J;
import X.C112K;
import X.C116U;
import X.C1289380jY5;
import X.C1298300jmT;
import X.C158T;
import X.C19334810dr;
import X.C19343610fH;
import X.C19394410nT;
import X.C19437410uP;
import X.C19437810uT;
import X.C19438810ud;
import X.C194880116d;
import X.C194881116e;
import X.C19512111Fk;
import X.C205088156t;
import X.C205136158p;
import X.C205160159n;
import X.C21633819en;
import X.C2178201A6l;
import X.C2244551CmQ;
import X.C2264311DdC;
import X.C412740G0f;
import X.C504160Jj9;
import X.C504170JjA;
import X.C505350Jl4;
import X.C556160Lkp;
import X.C784790Uji;
import X.C784800Ujj;
import X.C928630aAE;
import X.InterfaceC1149710fuo;
import X.InterfaceC19328310co;
import X.InterfaceC19343410fF;
import X.InterfaceC19375910kU;
import X.InterfaceC2241981CiH;
import Y.AObjectS175S0100000_38;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.deprecated.services.PushParamsManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.concatadapter.ConcatAdapter;
import com.ss.android.ugc.aweme.contact.synccontactnames.view.SyncContactFriendNamesCellAdapter;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.push.IPushParamsManager;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.socialnotice.bean.AtMe;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.FollowNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeConsistencyGroupMonitorExp;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeConsistencyUnreadMonitorExp;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class FansNoticeListModuleV2 implements C0XH9<BaseNotice>, C110I, InterfaceC2241981CiH {
    public final Lazy A;
    public final Lazy B;
    public final InterfaceC1149710fuo C;
    public final C19437410uP a;
    public final InterfaceC19328310co b;
    public final String c;
    public final Lazy d;
    public final Lazy e;
    public C110R f;
    public boolean g;
    public boolean h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final HashSet<String> l;

    /* renamed from: m, reason: collision with root package name */
    public Pair<? extends List<BaseNotice>, Boolean> f12718m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12719t;
    public final Lazy u;
    public final Map<String, Boolean> v;
    public WeakReference<DuxPopover> w;
    public WeakReference<InterfaceC19375910kU> x;
    public final Lazy y;
    public final Lazy z;

    @Override // X.InterfaceC2241981CiH
    public final void init() {
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<BaseNotice> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    public final FansNoticeAdapter LJ() {
        return (FansNoticeAdapter) this.o.getValue();
    }

    public final String LJI() {
        return (String) this.d.getValue();
    }

    public final boolean LJII() {
        return ((Boolean) this.i.getValue()).booleanValue();
    }

    public final String LJIIIIZZ() {
        return (String) this.e.getValue();
    }

    public final C0FFS LJIIIZ() {
        return (C0FFS) this.y.getValue();
    }

    public final C110O LJIIJ() {
        return (C110O) this.k.getValue();
    }

    @Override // X.InterfaceC2241981CiH
    public final void onDestroy() {
        this.b.LIZJ(this.c);
        C19512111Fk.LIZIZ.clearMarkJustFollowedFromFans();
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        LJ().showLoadMoreLoading();
        C110Z.LIZ(0, 4, false);
    }

    @Override // X.C0XH9
    public final void showLoading() {
        C110R c110r = this.f;
        if (c110r != null) {
            c110r.onRefreshLoading();
        }
        C110Z.LIZ(0, 1, false);
    }

    @Override // X.InterfaceC2241981CiH
    public final ConcatAdapter adapter() {
        SyncContactFriendNamesCellAdapter syncContactFriendNamesCellAdapterLJ;
        ConcatAdapter concatAdapterAdapter = LJIIIZ().adapter();
        InterfaceC1149710fuo interfaceC1149710fuo = this.C;
        if (interfaceC1149710fuo != null && (syncContactFriendNamesCellAdapterLJ = interfaceC1149710fuo.LJ()) != null) {
            if (concatAdapterAdapter instanceof ConcatAdapter) {
                concatAdapterAdapter.getClass();
                concatAdapterAdapter.a.LIZ(0, syncContactFriendNamesCellAdapterLJ);
                return concatAdapterAdapter;
            }
            return new ConcatAdapter(ConcatAdapter.Config.LIZIZ, syncContactFriendNamesCellAdapterLJ, concatAdapterAdapter);
        }
        return LJIIIZ().adapter();
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        this.b.LJIIJ(new C784790Uji(this.c, 1, 1));
        LJIIIZ().LJFF(new C19334810dr(true, 0, false, 0));
        String strLIZIZ = C110Z.LIZIZ(0);
        if (strLIZIZ != null) {
            C1289380jY5.LJI("message", strLIZIZ, null);
        }
    }

    public final void LIZLLL() {
        int iLJI = NoticeConstantsHelper.LJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJI());
        sb.append(" clear unread count ");
        sb.append(iLJI);
        CrashlyticsWrapper.log(4, "InterActiveNoticeLog", StringBuilderCache.release(sb));
        NoticeManager.LIZ("FansNoticeListModuleV2_clearFollowUnreadCount", iLJI);
        IMLog2.INSTANCE.getDelegate().logPostUnread(iLJI, 0, "FansNotice clearFollow");
        EventBusWrapper.post(new NotificationIndicator("FansNoticeListModuleV2_clearFollowUnreadCount", iLJI, 0));
        EventBusWrapper.post(new C205088156t(iLJI));
    }

    public final int LJFF() {
        List<BaseNotice> first;
        if (AccountProxyService.get().userService().getCurUser().isSecret()) {
            return -1;
        }
        Pair<? extends List<BaseNotice>, Boolean> pair = this.f12718m;
        int i = 0;
        if (pair != null && (first = pair.getFirst()) != null && (!(first instanceof Collection) || !first.isEmpty())) {
            Iterator<T> it = first.iterator();
            while (it.hasNext()) {
                if (((BaseNotice) it.next()).isUnRead && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        return Math.max(3, i);
    }

    public final void LJIJI() {
        if (LJII() || this.h) {
            return;
        }
        this.h = true;
        FragmentActivity fragmentActivity = this.a.LIZIZ;
        if (fragmentActivity == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", LJI());
        Fragment fragment = this.a.LIZ;
        FansDetailTrigger fansDetailTrigger = FansDetailTrigger.LIZ;
        fansDetailTrigger.getClass();
        PopViewManager.LJIIIIZZ(fragment, new String[]{C0LNW.LIZ(fansDetailTrigger)}, new ALambdaS869S0100000_38(bundle, 786));
        PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, fragmentActivity, this.a.LIZ), fansDetailTrigger);
    }

    @Subscribe
    public final void onRemoveFansEvent(C110Y event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    @Override // X.C110I
    public final void LIZIZ(String str) {
        LJ().K = C412740G0f.LIZ(str);
    }

    @Subscribe
    public final void onRevertRefuseFollowReq(C504170JjA event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIIZILJ(event.LIZIZ, event.LIZ, event.LIZJ);
    }

    public final void LJIILIIL(boolean z) {
        C110R c110r = this.f;
        if (c110r != null) {
            c110r.LIZ(z);
        }
        C19512111Fk.LIZIZ.markFollowerNoticeRead("message_fans", LJI());
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        LJ().LLLLLLZZ();
        int iLIZ = C2178201A6l.LIZ(this.a.LIZIZ, exc);
        String strLIZIZ = C110Z.LIZIZ(0);
        if (strLIZIZ != null) {
            C1289380jY5.LIZIZ(iLIZ, "message", strLIZIZ, null);
        }
    }

    public final void LIZJ(List<? extends BaseNotice> list) {
        FollowNotice followNotice;
        User user;
        String uid;
        if (list == null) {
            return;
        }
        for (BaseNotice baseNotice : list) {
            if (baseNotice.getType() == 33 && (followNotice = baseNotice.getFollowNotice()) != null && (user = followNotice.getUser()) != null && (uid = user.getUid()) != null && this.l.contains(uid)) {
                baseNotice.appendMobParams("is_from_shuren_follow_back_push", ProfileManager.VERSION);
            }
        }
    }

    public final void LJIIL(boolean z) {
        LJIJ(null);
        if (z) {
            LJ().LLLLZLLLI(CollectionsKt__CollectionsKt.mutableListOf(new C110U()));
            RecyclerView recyclerView = LJ().H;
            if (recyclerView != null) {
                TimonTransmit.android_view_View_post(recyclerView, new C105C(recyclerView, 0));
            }
            LJIILIIL(false);
            return;
        }
        LJ().clearData();
        LJIILIIL(true);
    }

    public final void LJIILLIIL(int i) {
        List<T> list = LJ().mItems;
        if (list != 0 && !list.isEmpty() && i >= 0 && i < list.size()) {
            list.remove(i);
            LJ().notifyItemRemoved(i);
            if (list.isEmpty()) {
                LJIIL(LJIIIZ().LIZ());
            }
        }
    }

    public final void LJIJ(List<? extends Object> list) {
        if (list != null && !list.isEmpty()) {
            InterfaceC1149710fuo interfaceC1149710fuo = this.C;
            if (interfaceC1149710fuo != null) {
                interfaceC1149710fuo.LIZJ(true);
            }
            InterfaceC1149710fuo interfaceC1149710fuo2 = this.C;
            if (interfaceC1149710fuo2 != null) {
                interfaceC1149710fuo2.LIZIZ();
                return;
            }
            return;
        }
        InterfaceC1149710fuo interfaceC1149710fuo3 = this.C;
        if (interfaceC1149710fuo3 != null) {
            interfaceC1149710fuo3.LIZJ(false);
        }
        InterfaceC1149710fuo interfaceC1149710fuo4 = this.C;
        if (interfaceC1149710fuo4 == null) {
            return;
        }
        interfaceC1149710fuo4.LIZLLL();
    }

    @Subscribe
    public final void onRefuseFollowReq(C110V event) {
        BaseNotice baseNotice;
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<Object> it = LJ().getItems().iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                Object next = it.next();
                String nid = null;
                if ((next instanceof BaseNotice) && (baseNotice = (BaseNotice) next) != null) {
                    nid = baseNotice.getNid();
                }
                if (Intrinsics.areEqual(nid, event.LIZ)) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        LJIILLIIL(i);
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        this.b.LJIIJ(new C784790Uji(this.c, 0, 0));
        LJIIIZ().LJFF(new C19334810dr(false, 0, false, 0));
        int iLIZ = C2178201A6l.LIZ(this.a.LIZIZ, exc);
        String strLIZIZ = C110Z.LIZIZ(0);
        if (strLIZIZ != null) {
            C1289380jY5.LIZIZ(iLIZ, "message", strLIZIZ, null);
        }
    }

    public final void LJIILL(int i) {
        List<T> list = LJ().mItems;
        if (list != 0 && !list.isEmpty() && i >= 0 && i < list.size()) {
            Object obj = list.get(i);
            if (obj instanceof BaseNotice) {
                BaseNotice baseNotice = (BaseNotice) obj;
                if (baseNotice.getType() == 33) {
                    if (C205160159n.LIZLLL()) {
                        C158T.b.deleteNotice(baseNotice.getNid());
                    } else {
                        C158T.b.deleteNotice(baseNotice.getNid()).continueWith(C504160Jj9.a);
                    }
                } else {
                    FollowRequestPresenter followRequestPresenter = new FollowRequestPresenter();
                    followRequestPresenter.LJJ(new InterfaceC19343410fF() { // from class: X.0KuJ
                        @Override // X.InterfaceC19343410fF
                        public final void de0() {
                            EventBusWrapper.post(new C504120Jj5());
                        }

                        @Override // X.InterfaceC19343410fF
                        public final void J60(Exception exc) {
                            C819590Vyk.LJFF(AppContextManager.INSTANCE.getApplicationContext(), exc, R.string.__res_0x7f110b41);
                        }
                    });
                    followRequestPresenter.sendRequest(1, baseNotice.getNid(), 1);
                }
                LJIIJJI(i, baseNotice);
            }
            LJIILLIIL(i);
        }
    }

    @Subscribe
    public final void onProfileFollowEvent(C928630aAE event) {
        FollowNotice followNotice;
        String uid;
        Intrinsics.checkNotNullParameter(event, "event");
        Object obj = event.LIZIZ;
        if (obj != null && (obj instanceof User)) {
            FansNoticeAdapter fansNoticeAdapterLJ = LJ();
            User user = (User) obj;
            int i = event.LIZ;
            fansNoticeAdapterLJ.getClass();
            Intrinsics.checkNotNullParameter(user, "user");
            Iterator<Integer> it = CollectionsKt__CollectionsKt.getIndices(fansNoticeAdapterLJ.getItems()).iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                Object objLLLLZLLIL = fansNoticeAdapterLJ.LLLLZLLIL(iNextInt);
                if ((objLLLLZLLIL instanceof BaseNotice) && (followNotice = ((BaseNotice) objLLLLZLLIL).getFollowNotice()) != null && followNotice.getUser() != null) {
                    User user2 = followNotice.getUser();
                    if (user2 != null) {
                        uid = user2.getUid();
                    } else {
                        uid = null;
                    }
                    if (TextUtils.equals(uid, user.getUid())) {
                        User user3 = followNotice.getUser();
                        if (user3 != null) {
                            user3.setFollowStatus(i);
                        }
                        fansNoticeAdapterLJ.notifyItemChanged(iNextInt);
                    }
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onColdLaunchPushClearUnreadEvent(AnonymousClass1580 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int iLJII = NoticeManager.LJII(NoticeConstantsHelper.LJI());
        LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onColdLaunchPushClearUnreadEvent: count=");
        sb.append(iLJII);
        C19437810uT.LIZ(StringBuilderCache.release(sb));
        LJIIJ().LIZ(iLJII);
        List<Object> items = LJ().getItems();
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            if (obj instanceof BaseNotice) {
                arrayList.add(obj);
            }
        }
        List listTake = CollectionsKt___CollectionsKt.take(arrayList, LJIIJ().LIZ);
        Iterator it = listTake.iterator();
        while (it.hasNext()) {
            ((BaseNotice) it.next()).isUnRead = true;
        }
        ((HashMap) LJ().G).clear();
        LJIIJ().LIZ(LJIIJ().LIZ - listTake.size());
        LJ().notifyItemRangeChanged(0, LJ().getItems().size());
        C19394410nT c19394410nT = (C19394410nT) this.q.getValue();
        if (c19394410nT != null) {
            c19394410nT.a.setValue(Boolean.TRUE);
        }
    }

    public FansNoticeListModuleV2(C19437410uP params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
        InterfaceC19328310co relationListPerformanceMonitor = RelationService.INSTANCE.getRelationListPerformanceMonitor();
        this.b = relationListPerformanceMonitor;
        this.c = relationListPerformanceMonitor.getUniqueKey();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 777));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 781));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 779));
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 776));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 787));
        this.l = new HashSet<>();
        this.n = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 775));
        this.o = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 774));
        this.p = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS336S0000000_38.get$arr$(705));
        this.q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 780));
        this.r = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 778));
        this.s = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 773));
        this.f12719t = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 785));
        this.u = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 788));
        this.v = new LinkedHashMap();
        this.y = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 783));
        this.z = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 782));
        this.A = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS336S0000000_38.get$arr$(707));
        this.B = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 784));
        this.C = C19343610fH.LIZIZ.LJ(params.LIZ, "message_fans", null, null);
    }

    @Override // X.InterfaceC2241981CiH
    public final void LIZ(C110R callback) {
        NoticeResponse noticeResponse;
        C194881116e c194881116e;
        InterfaceC19375910kU interfaceC19375910kU;
        Observable<?> observableLIZ;
        MutableLiveData<Boolean> mutableLiveData;
        HashSet hashSet;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.g) {
            this.g = true;
            String uniqueKey = this.c;
            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            C020S.LIZ.put(uniqueKey, Long.valueOf(System.currentTimeMillis()));
            this.b.LJIIIZ(new C784800Ujj(this.c, "message_card"));
            Bundle arguments = this.a.LIZ.getArguments();
            if (arguments != null) {
                Serializable serializable = arguments.getSerializable("uid");
                if ((serializable instanceof HashSet) && (hashSet = (HashSet) serializable) != null && !hashSet.isEmpty()) {
                    this.l.addAll(hashSet);
                } else {
                    String string = arguments.getString("uid");
                    if (string != null && string.length() != 0) {
                        this.l.add(string);
                    }
                }
            }
            IPushParamsManager iPushParamsManagerLJI = PushParamsManager.LJI();
            iPushParamsManagerLJI.LIZ(this.a.LIZIZ);
            Intrinsics.checkNotNull(iPushParamsManagerLJI);
            C21633819en.LIZIZ(this.a.LIZIZ, iPushParamsManagerLJI);
            C2244551CmQ c2244551CmQ = (C2244551CmQ) this.p.getValue();
            C110O c110oLJIIJ = LJIIJ();
            InterfaceC1149710fuo interfaceC1149710fuo = this.C;
            if (interfaceC1149710fuo != null) {
                observableLIZ = interfaceC1149710fuo.LIZ();
            } else {
                observableLIZ = null;
            }
            c2244551CmQ.bindModel(new C116U(c110oLJIIJ, observableLIZ));
            c2244551CmQ.LJJ(this);
            C08CQ c08cqLIZ = C08CP.LIZ(new ALambdaS922S0100000_38(this, 906));
            IUserService iUserService = C556160Lkp.LIZ;
            iUserService.LJJIIJ(c08cqLIZ, new AObjectS175S0100000_38(this, 218));
            iUserService.LJJIZ(c08cqLIZ, new AObjectS175S0100000_38(this, 219));
            iUserService.LJ(c08cqLIZ, new AObjectS175S0100000_38(this, 220));
            iUserService.LJIJI(c08cqLIZ, new AObjectS175S0100000_38(this, 221));
            this.a.LIZ.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.110L
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_CREATE) {
                        onCreate();
                    } else if (event == Lifecycle.Event.ON_RESUME) {
                        onResume();
                    } else if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
                public final void onCreate() {
                    EventBusWrapper.register(this.a);
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    EventBusWrapper.unregister(this.a);
                    this.a.a.LIZ.getLifecycle().removeObserver(this);
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                public final void onResume() {
                    this.a.LJ().notifyItemRangeChanged(0, this.a.LJ().getItems().size());
                }
            });
            C1298300jmT c1298300jmT = (C1298300jmT) this.s.getValue();
            if (c1298300jmT != null && (mutableLiveData = c1298300jmT.a) != null) {
                mutableLiveData.observe(this.a.LIZ, new C505350Jl4(new ALambdaS922S0100000_38(this, 905)));
            }
        }
        this.f = callback;
        C2264311DdC c2264311DdC = C2264311DdC.LIZIZ;
        Object objLIZ = c2264311DdC.LJIILL().LIZ();
        if ((objLIZ instanceof InterfaceC19375910kU) && (interfaceC19375910kU = (InterfaceC19375910kU) objLIZ) != null) {
            interfaceC19375910kU.LJ();
            c2264311DdC.LJIILL().LIZJ(null, true);
        }
        this.b.LJIILLIIL(this.c);
        C2244551CmQ c2244551CmQ2 = (C2244551CmQ) this.p.getValue();
        String str = (String) this.f12719t.getValue();
        c2244551CmQ2.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh: topNoticeIds=");
        sb.append(str);
        C19437810uT.LIZ(StringBuilderCache.release(sb));
        C116U c116u = (C116U) c2244551CmQ2.mModel;
        if (c116u != null) {
            c116u.d = false;
            c116u.e = 0L;
            c116u.f = 0L;
            if (NoticeConsistencyGroupMonitorExp.LIZ() && c116u.i && (c194881116e = C194880116d.LIZJ.get(0)) != null) {
                c194881116e.LIZ(NoticeConstantsHelper.LJI());
            }
            if (NoticeConsistencyUnreadMonitorExp.LIZ()) {
                C194880116d.LIZ(NoticeConstantsHelper.LJI(), !c116u.i ? 1 : 0).LIZIZ(c116u.a.LIZ);
            }
            c116u.LJIIJJI(c116u.e, c116u.f, str);
        }
        T t2 = c2244551CmQ2.mModel;
        if (t2 != 0 && (noticeResponse = (NoticeResponse) t2.getData()) != null) {
            noticeResponse.setHasMore(false);
        }
        c2244551CmQ2.showLoading();
        LJ().clearData();
        C19438810ud c19438810ud = (C19438810ud) this.r.getValue();
        if (c19438810ud != null) {
            c19438810ud.a.clear();
            c19438810ud.b.clear();
        }
        LJIIIZ().LIZJ(false);
        LJIJ(null);
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<BaseNotice> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRefreshResult:list.size=");
        sb.append(list.size());
        sb.append(", hasMore=");
        sb.append(z);
        C19437810uT.LIZ(StringBuilderCache.release(sb));
        String strLIZIZ = C110Z.LIZIZ(0);
        if (strLIZIZ != null) {
            C1289380jY5.LJI("message", strLIZIZ, null);
        }
        this.b.LJIIJ(new C784790Uji(this.c, 1, 0));
        LIZJ(list);
        LIZLLL();
        this.f12718m = new Pair<>(list, Boolean.valueOf(z));
        C0FFS c0ffsLJIIIZ = LJIIIZ();
        int size = list.size();
        c0ffsLJIIIZ.LJFF(new C19334810dr(true, size, z, size));
    }

    public final void LJIIJJI(int i, BaseNotice baseNotice) {
        String from;
        int i2;
        String stringExtra;
        AtMe atMe;
        String fromPre;
        HashMap map = new HashMap();
        map.put("scene_id", "1005");
        map.put("enter_from", LJI());
        map.put("account_type", "fans");
        map.put("client_order", String.valueOf(i));
        map.put("action_type", "delete");
        FollowNotice followNotice = baseNotice.getFollowNotice();
        String str = "";
        if (followNotice == null || (from = followNotice.getFrom()) == null) {
            from = "";
        }
        map.put("message_fans_from", from);
        FollowNotice followNotice2 = baseNotice.getFollowNotice();
        if (followNotice2 != null && (fromPre = followNotice2.getFromPre()) != null) {
            str = fromPre;
        }
        map.put("message_fans_from_pre", str);
        map.put("type", "33");
        FollowNotice followNotice3 = baseNotice.getFollowNotice();
        if (followNotice3 != null && followNotice3.getContentSource() > 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        map.put("follow_post", String.valueOf(i2));
        if (baseNotice.getAtMe() != null && (atMe = baseNotice.getAtMe()) != null && atMe.getLabelType() == 11) {
            map.put("fresh_tag", "tongxiang");
        }
        if (this.a.LIZIZ.getIntent() != null && (stringExtra = this.a.LIZIZ.getIntent().getStringExtra("rule_id")) != null && !TextUtils.isEmpty(stringExtra)) {
            map.put("rule_id", stringExtra);
        }
        if (Intrinsics.areEqual(baseNotice.getMobParams().get("is_raised"), ProfileManager.VERSION)) {
            map.put("is_raised", ProfileManager.VERSION);
        }
        Long lLIZIZ = C205136158p.LIZIZ(baseNotice);
        if (lLIZIZ != null) {
            map.put("group_id", String.valueOf(lLIZIZ.longValue()));
        }
        if (!StringsKt__StringsKt.isBlank(LJIIIIZZ())) {
            map.put("previous_page", LJIIIIZZ());
        }
        if (TextUtils.equals((CharSequence) map.get("enter_from"), "personal_homepage_notification_page")) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_notification_message_inner_message", map, "com.ss.android.ugc.aweme.socialnotice.fans.FansNoticeListModuleV2", "com.ss.android.ugc.aweme.socialnotice.fans.FansNoticeListModuleV2", "logNoticeDelete", "(Lcom/ss/android/ugc/aweme/socialnotice/bean/BaseNotice;I)V", "0");
        } else {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_message_inner_message", map, "com.ss.android.ugc.aweme.socialnotice.fans.FansNoticeListModuleV2", "com.ss.android.ugc.aweme.socialnotice.fans.FansNoticeListModuleV2", "logNoticeDelete", "(Lcom/ss/android/ugc/aweme/socialnotice/bean/BaseNotice;I)V", "0");
        }
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<BaseNotice> list, boolean z) {
        Integer numValueOf;
        User user;
        String secUid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadMoreResult: list.size=");
        Integer numValueOf2 = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", hasMore=");
        sb.append(z);
        C19437810uT.LIZ(StringBuilderCache.release(sb));
        String strLIZIZ = C110Z.LIZIZ(0);
        if (strLIZIZ != null) {
            C1289380jY5.LJI("message", strLIZIZ, null);
        }
        LIZJ(list);
        FansNoticeAdapter fansNoticeAdapterLJ = LJ();
        fansNoticeAdapterLJ.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("loadMoreNoticeData: list.size=");
        if (list != null) {
            numValueOf2 = Integer.valueOf(list.size());
        }
        sb2.append(numValueOf2);
        C19437810uT.LIZ(StringBuilderCache.release(sb2));
        if (list != null && !list.isEmpty()) {
            IExternalExperimentService experimentService = IMProxy.get().getExperimentService();
            List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf("light_interaction_reverse_receiver");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                FollowNotice followNotice = ((BaseNotice) it.next()).getFollowNotice();
                if (followNotice != null && (user = followNotice.getUser()) != null && (secUid = user.getSecUid()) != null) {
                    arrayList.add(secUid);
                }
            }
            experimentService.LJJLIIIJ(listListOf, CollectionsKt___CollectionsKt.toList(arrayList));
            if (fansNoticeAdapterLJ.mItems == null) {
                fansNoticeAdapterLJ.mItems = new ArrayList();
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                List<Object> items = fansNoticeAdapterLJ.getItems();
                if (!(items instanceof Collection) || !items.isEmpty()) {
                    for (Object obj2 : items) {
                        if (!(obj instanceof BaseNotice) || !(obj2 instanceof BaseNotice) || !Intrinsics.areEqual(((BaseNotice) obj).getNid(), ((BaseNotice) obj2).getNid())) {
                        }
                    }
                }
                arrayList2.add(obj);
            }
            int size = fansNoticeAdapterLJ.getItems().size();
            List<T> list2 = fansNoticeAdapterLJ.mItems;
            if (list2 != 0) {
                list2.addAll(arrayList2);
            }
            fansNoticeAdapterLJ.notifyItemRangeInserted(size, arrayList2.size());
        }
        if (z) {
            fansNoticeAdapterLJ.resetLoadMoreState();
            if (fansNoticeAdapterLJ.isShowFooter()) {
                fansNoticeAdapterLJ.notifyItemChanged(fansNoticeAdapterLJ.getItemCount() - 1);
                return;
            }
            return;
        }
        fansNoticeAdapterLJ.LLLLLLLLLL();
        LJIIIZ().LJIIJJI();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00cb A[PHI: r11
      0x00cb: PHI (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v4 java.lang.String) binds: [B:14:0x0075, B:16:0x0080] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(final int r20, final com.ss.android.ugc.aweme.profile.model.User r21, final java.lang.String r22) {
        /*
            r19 = this;
            r1 = r20
            if (r1 >= 0) goto L5
            return
        L5:
            java.lang.String r4 = "click_remove_fans"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r2 = "enter_from"
            java.lang.String r0 = "message_fans"
            r3.appendParam(r2, r0)
            r17 = r21
            if (r17 == 0) goto Lcd
            int r2 = r17.getFollowStatus()
        L1a:
            java.lang.String r0 = "relation_tag"
            r3.appendParam(r0, r2)
            if (r17 == 0) goto L27
            java.lang.String r2 = r17.getUid()
            if (r2 != 0) goto L29
        L27:
            java.lang.String r2 = ""
        L29:
            java.lang.String r0 = "to_user_id"
            r3.appendParam(r0, r2)
            java.lang.String r0 = "enter_method"
            r12 = r22
            r3.appendParam(r0, r12)
            java.lang.String r2 = "previous_page"
            r14 = r19
            java.lang.String r0 = r14.LJIIIIZZ()
            r3.appendParam(r2, r0)
            java.util.Map r5 = r3.builder()
            java.lang.String r6 = "com.ss.android.ugc.aweme.socialnotice.fans.FansNoticeListModuleV2"
            java.lang.String r7 = "com.ss.android.ugc.aweme.socialnotice.fans.FansNoticeListModuleV2"
            java.lang.String r8 = "removeFans"
            java.lang.String r9 = "(ILcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;)V"
            java.lang.String r10 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
            com.ss.android.ugc.aweme.socialnotice.fans.FansNoticeAdapter r0 = r14.LJ()
            java.lang.Object r15 = r0.LLLLZLLIL(r1)
            X.1DdC r0 = X.C2264311DdC.LIZIZ
            X.10iG r4 = new X.10iG
            X.10uP r2 = r14.a
            androidx.fragment.app.Fragment r5 = r2.LIZ
            X.10iH r6 = new X.10iH
            kotlin.Lazy r2 = com.ss.android.ugc.aweme.familiar.snackbar.RemoveFansSnackBarTitleSetting.LIZ
            java.lang.Object r2 = r2.getValue()
            java.lang.String r2 = (java.lang.String) r2
            r11 = 0
            r6.<init>(r2, r11)
            X.10uq r7 = new X.10uq
            java.lang.String r9 = "remove_fans_toast"
            java.lang.String r10 = "message_fans"
            if (r17 == 0) goto Lcb
            java.lang.String r11 = r17.getUid()
            boolean r2 = r17.isSecret()
            r8 = 1
            if (r2 != r8) goto Lcb
        L82:
            r13 = 32
            r7.<init>(r8, r9, r10, r11, r12, r13)
            kotlin.jvm.internal.ALambdaS922S0100000_38 r8 = new kotlin.jvm.internal.ALambdaS922S0100000_38
            r2 = 907(0x38b, float:1.271E-42)
            r8.<init>(r14, r2)
            com.ss.android.ugc.aweme.socialnotice.fans.FansNoticeListModuleV2$showSnackBar$2 r9 = new com.ss.android.ugc.aweme.socialnotice.fans.FansNoticeListModuleV2$showSnackBar$2
            r9.<init>()
            com.ss.android.ugc.aweme.socialnotice.fans.FansNoticeListModuleV2$showSnackBar$3 r10 = new com.ss.android.ugc.aweme.socialnotice.fans.FansNoticeListModuleV2$showSnackBar$3
            r13 = r10
            r16 = r1
            r18 = r12
            r13.<init>()
            X.10bY r11 = new X.10bY
            com.ss.android.ugc.aweme.socialnotice.fans.FansNoticeAdapter r2 = r14.LJ()
            r2.getClass()
            java.lang.String r3 = com.ss.android.ugc.aweme.socialnotice.fans.FansNoticeAdapter.LLLLZLL(r15)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            com.ss.android.ugc.aweme.socialnotice.fans.FansNoticeAdapter r1 = r14.LJ()
            java.util.List r1 = r1.LLLLZIL()
            r11.<init>(r2, r15, r3, r1)
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            X.10kU r1 = r0.LJII(r4)
            r1.LIZ()
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r1)
            r14.x = r0
            return
        Lcb:
            r8 = 0
            goto L82
        Lcd:
            r2 = 0
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.fans.FansNoticeListModuleV2.LJIILJJIL(int, com.ss.android.ugc.aweme.profile.model.User, java.lang.String):void");
    }

    public final void LJIIZILJ(Object obj, String str, List list) {
        RecyclerView recyclerView;
        String nid;
        if ((obj instanceof BaseNotice) && obj != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int i = 0;
            for (Object obj2 : LJ().getItems()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str2 = "";
                if (obj2 instanceof BaseNotice) {
                    nid = ((BaseNotice) obj2).getNid();
                } else if (!(obj2 instanceof C110U)) {
                    nid = "";
                    str2 = nid;
                    linkedHashMap.put(str2, Integer.valueOf(i));
                    i = i2;
                } else {
                    nid = ((C110U) obj2).LIZ;
                }
                if (nid != null) {
                    str2 = nid;
                }
                linkedHashMap.put(str2, Integer.valueOf(i));
                i = i2;
            }
            int iLIZ = C034E.LIZ(str, list, linkedHashMap);
            if (iLIZ < 0) {
                return;
            }
            List<T> list2 = LJ().mItems;
            if (TypeIntrinsics.isMutableList(list2) && list2 != 0) {
                if (list2.isEmpty()) {
                    list2.add(obj);
                    LJ().notifyDataSetChanged();
                } else if (list2.size() == 1 && (list2.get(0) instanceof C110U)) {
                    list2.set(0, obj);
                    LJ().notifyItemChanged(0);
                } else if (iLIZ <= list2.size()) {
                    list2.add(iLIZ, obj);
                    LJ().notifyItemInserted(iLIZ);
                } else {
                    list2.add(obj);
                    LJ().notifyItemInserted(iLIZ);
                }
                LJIJ(list2);
                if (iLIZ == 0 && (recyclerView = LJ().H) != null) {
                    TimonTransmit.android_view_View_post(recyclerView, new C105C(recyclerView, iLIZ));
                }
                LJIILIIL(false);
            }
        }
    }
}
