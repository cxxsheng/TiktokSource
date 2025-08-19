package com.ss.android.ugc.aweme.socialnotice.quick.presenter;

import X.AnonymousClass1580;
import X.C05S1;
import X.C08CP;
import X.C0B0K;
import X.C0FFS;
import X.C1300550jq6;
import X.C1315404yb;
import X.C1363380lTR;
import X.C1364940lVx;
import X.C1364990lW2;
import X.C1365020lW5;
import X.C14G8;
import X.C158E;
import X.C159C;
import X.C159V;
import X.C15AW;
import X.C19363210iR;
import X.C194736110p;
import X.C1DCZ;
import X.C205139158s;
import X.C205160159n;
import X.C2240631Cg6;
import X.C2240691CgC;
import X.C2240861CgT;
import X.C2241141Cgv;
import X.C2241171Cgy;
import X.C2241181Cgz;
import X.C2241201Ch1;
import X.C2241221Ch3;
import X.C2241261Ch7;
import X.C2241271Ch8;
import X.C2241381ChJ;
import X.C2241401ChL;
import X.C2241431ChO;
import X.C2241441ChP;
import X.C2241451ChQ;
import X.C2241511ChW;
import X.C2241541ChZ;
import X.C2241601Chf;
import X.C2241861Ci5;
import X.C2242301Cin;
import X.C280560AsN;
import X.C434801fr;
import X.C512380JwP;
import X.C556160Lkp;
import X.InterfaceC1364930lVw;
import X.InterfaceC2241121Cgt;
import X.InterfaceC2241131Cgu;
import X.InterfaceC2241531ChY;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS151S0100000_13;
import Y.AObjectS175S0100000_38;
import Y.AObjectS183S0100000_48;
import android.util.TypedValue;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.AtMe;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.CommentNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeFrom;
import com.ss.android.ugc.aweme.socialnotice.bean.VoteNotice;
import com.ss.android.ugc.aweme.socialnotice.expriment.HighFansOtherTabOpt;
import com.ss.android.ugc.aweme.socialnotice.expriment.SocialNoticeLargeFontOptExp;
import com.ss.android.ugc.aweme.socialnotice.group.InteractiveGroupValueManager;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.NoticeContentVM;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.NoticeRootVM;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.NoticeTagFilterVM;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.header.NoticeTopLeftStatusAVM;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeRecommendStatusHelper;
import com.ss.android.ugc.aweme.socialnotice.view.adapter.NotificationAdapterV2;
import com.ss.android.ugc.aweme.socialnotice.viewmodel.InteractiveNoticeSharedAVM;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes44.dex */
public final class NoticeContentPresenter extends BaseNoticePresenter<NoticeContentVM> implements InterfaceC1364930lVw {
    public static final /* synthetic */ KProperty<Object>[] y;
    public DmtStatusView c;
    public DmtStatusView.Builder d;
    public C2241201Ch1 e;
    public final int f;
    public final double g;
    public RecyclerView h;
    public final Lazy i;
    public final Lazy j;
    public DoubleBallSwipeRefreshLayout k;
    public final C2241381ChJ l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12720m;
    public final int n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12721t;
    public final Lazy u;
    public final C1364940lVx v;
    public final C2241451ChQ w;
    public final Lazy x;

    public final NotificationAdapterV2 Y() {
        return (NotificationAdapterV2) this.i.getValue();
    }

    public final C0FFS Z() {
        return (C0FFS) this.x.getValue();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter, com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        ThreadUtils.LIZ(T().n);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(NoticeContentPresenter.class, "singleNoticeFragmentApi", "getSingleNoticeFragmentApi()Lcom/ss/android/ugc/aweme/socialnotice/quick/exposeapi/NoticeSingleFragmentApi;", 0);
        Reflection.property1(propertyReference1Impl);
        y = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC1364930lVw
    public final boolean isRefreshing() {
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.k;
        if ((doubleBallSwipeRefreshLayout == null || !doubleBallSwipeRefreshLayout.isRefreshing()) && !T().e) {
            return false;
        }
        return true;
    }

    public final boolean a0() {
        Function0<Integer> function0;
        C2241441ChP c2241441ChP;
        Integer numValueOf;
        InteractiveNoticeSharedAVM interactiveNoticeSharedAVM = (InteractiveNoticeSharedAVM) this.r.getValue();
        if (interactiveNoticeSharedAVM != null && (function0 = interactiveNoticeSharedAVM.a) != null) {
            C2241141Cgv c2241141Cgv = this.b;
            if (c2241141Cgv != null && (c2241441ChP = c2241141Cgv.b) != null && (numValueOf = Integer.valueOf(c2241441ChP.LIZLLL)) != null && function0.invoke().intValue() == numValueOf.intValue()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void e0() {
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.k;
        if (doubleBallSwipeRefreshLayout != null) {
            doubleBallSwipeRefreshLayout.setRefreshing(false);
        }
        NoticeTopLeftStatusAVM noticeTopLeftStatusAVM = (NoticeTopLeftStatusAVM) this.f12721t.getValue();
        if (noticeTopLeftStatusAVM != null) {
            C280560AsN.LIZIZ((MutableLiveData) noticeTopLeftStatusAVM.e.getValue(), Boolean.FALSE);
        }
        DmtStatusView dmtStatusView = this.c;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
    }

    /* JADX WARN: Type inference failed for: r0v31, types: [X.1ChQ] */
    public NoticeContentPresenter() {
        super(NoticeContentVM.class);
        this.f = 89;
        this.g = 0.5d;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 519));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 518));
        this.l = new C2241381ChJ();
        this.f12720m = true;
        NoticeRecommendStatusHelper.LIZ.getClass();
        C2241401ChL c2241401ChL = NoticeRecommendStatusHelper.LIZJ;
        KProperty<Object> property = NoticeRecommendStatusHelper.LIZIZ[0];
        c2241401ChL.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        Function0<Integer> function0 = c2241401ChL.LIZLLL;
        this.n = C434801fr.LIZ(c2241401ChL.LIZIZ, c2241401ChL.LIZJ).getInt(c2241401ChL.LIZ, function0 != null ? function0.invoke().intValue() : 0);
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 523));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 517));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 516));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 522));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 521));
        this.f12721t = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 524));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 520));
        this.v = new C1364940lVx(this);
        this.w = new C2241601Chf() { // from class: X.1ChQ
            @Override // X.InterfaceC2242101CiT
            public final void d1() {
                String nid;
                NotificationAdapterV2 notificationAdapterV2Y = this.LIZ.Y();
                int i = notificationAdapterV2Y.A;
                if (i > 0) {
                    List<T> list = notificationAdapterV2Y.mItems;
                    if (list != 0) {
                        int iMin = Math.min(i, list.size());
                        for (int i2 = 0; i2 < iMin; i2++) {
                            BaseNotice baseNotice = (BaseNotice) CollectionsKt___CollectionsKt.getOrNull(list, i2);
                            if (baseNotice != null && (nid = baseNotice.getNid()) != null && nid.length() != 0 && !notificationAdapterV2Y.C.containsKey(baseNotice.getNid())) {
                                notificationAdapterV2Y.C.put(baseNotice.getNid(), baseNotice);
                                notificationAdapterV2Y.notifyItemChanged(i2);
                            }
                        }
                    }
                    notificationAdapterV2Y.A = 0;
                    ((LinkedHashMap) notificationAdapterV2Y.W).clear();
                }
            }

            @Override // X.C2241601Chf, X.InterfaceC2242101CiT
            public final void c2() {
                C159X c159x;
                List<C159X> list;
                Object next;
                List<C159X> list2;
                MutableLiveData<?> mutableLiveData;
                MutableLiveData<?> mutableLiveDataPutIfAbsent;
                NoticeTagFilterVM noticeTagFilterVM = (NoticeTagFilterVM) this.LIZ.o.getValue();
                noticeTagFilterVM.getClass();
                int iLJIIIZ = NoticeConstantsHelper.LJIIIZ();
                if (HighFansOtherTabOpt.LIZ() && (c159x = noticeTagFilterVM.e) != null && c159x.LIZ == 8 && c159x.LIZJ != NoticeConstantsHelper.LJIIIZ() && (list = noticeTagFilterVM.bl1().LIZ) != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((C159X) next).LIZJ == iLJIIIZ) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C159X c159x2 = (C159X) next;
                    if (c159x2 != null && c159x2.LJFF > 0 && (list2 = noticeTagFilterVM.bl1().LIZ) != null) {
                        Iterator<C159X> it2 = list2.iterator();
                        int i = 0;
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            if (it2.next().LIZJ == iLJIIIZ) {
                                if (i >= 0) {
                                    C2241561Chb c2241561Chb = new C2241561Chb(i);
                                    String qualifiedName = Reflection.getOrCreateKotlinClass(C2241561Chb.class).getQualifiedName();
                                    if (qualifiedName != null) {
                                        ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk1 = noticeTagFilterVM.Zk1();
                                        MutableLiveData<?> mutableLiveData2 = concurrentHashMapZk1.get(qualifiedName);
                                        if (mutableLiveData2 == null && (mutableLiveDataPutIfAbsent = concurrentHashMapZk1.putIfAbsent(qualifiedName, (mutableLiveData2 = new MutableLiveData<>()))) != null) {
                                            mutableLiveData2 = mutableLiveDataPutIfAbsent;
                                        }
                                        if ((mutableLiveData2 instanceof MutableLiveData) && (mutableLiveData = mutableLiveData2) != null) {
                                            C280560AsN.LIZIZ(mutableLiveData, c2241561Chb);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            } else {
                                i++;
                            }
                        }
                    }
                }
                this.LIZ.d0("bit_tag_reselected", false, true, false);
            }
        };
        this.x = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS869S0100000_38(this, 790));
    }

    public final void f0(int i) {
        Integer numValueOf;
        C2241511ChW c2241511ChW;
        DmtStatusView.Builder builder = this.d;
        if (builder != null) {
            C2241141Cgv c2241141Cgv = this.b;
            if (c2241141Cgv != null && (c2241511ChW = c2241141Cgv.a) != null) {
                numValueOf = Integer.valueOf(c2241511ChW.LIZ);
            } else {
                numValueOf = null;
            }
            builder.setEmptyViewStatus(C159C.LIZ(i, numValueOf));
        }
        DmtStatusView dmtStatusView = this.c;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(this.d);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onColdLaunchPushClearUnreadEvent(AnonymousClass1580 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Y().A = C2241221Ch3.LIZ(C2241431ChO.LJ(this.b));
        NoticeRootVM noticeRootVM = (NoticeRootVM) T().h.getValue();
        if (noticeRootVM != null) {
            noticeRootVM.fl1();
        }
        Y().notifyDataSetChanged();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onInteractiveGroupUpdateEvent(C158E event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Lazy lazy = InteractiveGroupValueManager.LIZ;
        Integer numLIZJ = InteractiveGroupValueManager.LIZJ(C2241431ChO.LJ(this.b));
        if (numLIZJ != null) {
            int iIntValue = numLIZJ.intValue();
            C2241141Cgv c2241141Cgv = this.b;
            if (c2241141Cgv != null) {
                c2241141Cgv.b.LIZJ = iIntValue;
            }
            f0(iIntValue);
        }
    }

    public final void c0(boolean z) {
        MutableLiveData<?> mutableLiveData;
        MutableLiveData<?> mutableLiveDataPutIfAbsent;
        e0();
        if (z) {
            ((LinearLayoutManager) this.j.getValue()).scrollToPositionWithOffset(0, 0);
            NoticeContentVM noticeContentVMT = T();
            C2240691CgC c2240691CgC = new C2240691CgC(2);
            noticeContentVMT.getClass();
            noticeContentVMT.clearData();
            InterfaceC2241131Cgu<? extends C14G8> interfaceC2241131CguGl1 = noticeContentVMT.gl1();
            if (interfaceC2241131CguGl1 != null) {
                interfaceC2241131CguGl1.LJFF(c2240691CgC);
            }
            C2240631Cg6 c2240631Cg6 = new C2240631Cg6(c2240691CgC);
            String qualifiedName = Reflection.getOrCreateKotlinClass(C2240631Cg6.class).getQualifiedName();
            if (qualifiedName != null) {
                ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk1 = noticeContentVMT.Zk1();
                MutableLiveData<?> mutableLiveData2 = concurrentHashMapZk1.get(qualifiedName);
                if (mutableLiveData2 == null && (mutableLiveDataPutIfAbsent = concurrentHashMapZk1.putIfAbsent(qualifiedName, (mutableLiveData2 = new MutableLiveData<>()))) != null) {
                    mutableLiveData2 = mutableLiveDataPutIfAbsent;
                }
                if ((mutableLiveData2 instanceof MutableLiveData) && (mutableLiveData = mutableLiveData2) != null) {
                    C280560AsN.LIZIZ(mutableLiveData, c2240631Cg6);
                    return;
                }
                return;
            }
            return;
        }
        T().clearData();
        DmtStatusView dmtStatusView = this.c;
        if (dmtStatusView == null) {
            return;
        }
        dmtStatusView.showEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001d A[Catch: Exception -> 0x0066, TryCatch #0 {Exception -> 0x0066, blocks: (B:4:0x000b, B:6:0x0012, B:8:0x0017, B:9:0x0019, B:11:0x001d, B:18:0x0029, B:19:0x002c, B:21:0x0030, B:22:0x0033, B:23:0x003e, B:25:0x0044, B:30:0x005b, B:31:0x005f), top: B:36:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0030 A[Catch: Exception -> 0x0066, TryCatch #0 {Exception -> 0x0066, blocks: (B:4:0x000b, B:6:0x0012, B:8:0x0017, B:9:0x0019, B:11:0x001d, B:18:0x0029, B:19:0x002c, B:21:0x0030, B:22:0x0033, B:23:0x003e, B:25:0x0044, B:30:0x005b, B:31:0x005f), top: B:36:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0044 A[Catch: Exception -> 0x0066, TryCatch #0 {Exception -> 0x0066, blocks: (B:4:0x000b, B:6:0x0012, B:8:0x0017, B:9:0x0019, B:11:0x001d, B:18:0x0029, B:19:0x002c, B:21:0x0030, B:22:0x0033, B:23:0x003e, B:25:0x0044, B:30:0x005b, B:31:0x005f), top: B:36:0x000b }] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v5 */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCommentEvent(X.C1051100dLl r9) {
        /*
            r8 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r1 = r9.LIZ
            r0 = 10
            if (r1 != r0) goto L77
            java.lang.Object r1 = r9.LIZIZ     // Catch: java.lang.Exception -> L66
            boolean r0 = r1 instanceof java.lang.Object[]     // Catch: java.lang.Exception -> L66
            r7 = 0
            if (r0 == 0) goto L20
            java.lang.Object[] r1 = (java.lang.Object[]) r1     // Catch: java.lang.Exception -> L66
            r0 = 0
            if (r1 == 0) goto L21
            r6 = r1[r0]     // Catch: java.lang.Exception -> L66
        L19:
            boolean r0 = r6 instanceof java.lang.String     // Catch: java.lang.Exception -> L66
            if (r0 == 0) goto L23
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Exception -> L66
            goto L24
        L20:
            r1 = r7
        L21:
            r6 = r7
            goto L19
        L23:
            r6 = r7
        L24:
            if (r1 == 0) goto L27
            goto L29
        L27:
            r1 = r7
            goto L2c
        L29:
            r0 = 1
            r1 = r1[r0]     // Catch: java.lang.Exception -> L66
        L2c:
            boolean r0 = r1 instanceof java.lang.Boolean     // Catch: java.lang.Exception -> L66
            if (r0 == 0) goto L33
            r7 = r1
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Exception -> L66
        L33:
            com.ss.android.ugc.aweme.socialnotice.view.adapter.NotificationAdapterV2 r5 = r8.Y()     // Catch: java.lang.Exception -> L66
            java.util.List<T> r0 = r5.mItems     // Catch: java.lang.Exception -> L66
            java.util.Iterator r4 = r0.iterator()     // Catch: java.lang.Exception -> L66
            r3 = 0
        L3e:
            boolean r0 = r4.hasNext()     // Catch: java.lang.Exception -> L66
            if (r0 == 0) goto L77
            int r2 = r3 + 1
            java.lang.Object r1 = r4.next()     // Catch: java.lang.Exception -> L66
            com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r1 = (com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice) r1     // Catch: java.lang.Exception -> L66
            java.lang.String r0 = r1.getAwemeId()     // Catch: java.lang.Exception -> L66
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)     // Catch: java.lang.Exception -> L66
            if (r0 == 0) goto L64
            if (r7 == 0) goto L59
            goto L5b
        L59:
            r0 = 0
            goto L5f
        L5b:
            boolean r0 = r7.booleanValue()     // Catch: java.lang.Exception -> L66
        L5f:
            r1.itemDisable = r0     // Catch: java.lang.Exception -> L66
            r5.notifyItemChanged(r3)     // Catch: java.lang.Exception -> L66
        L64:
            r3 = r2
            goto L3e
        L66:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.soc.q.pre.not32"
            java.lang.String r0 = "ocom1e"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r0 = "InteractiveNoticeFragmentV3"
            com.ss.android.agilelogger.ALog.e(r0, r4)
        L77:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.quick.presenter.NoticeContentPresenter.onCommentEvent(X.0dLl):void");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter
    public final void onResume(LifecycleOwner lifecycleOwner) {
        C2241511ChW c2241511ChW;
        int i;
        C2241511ChW c2241511ChW2;
        String str;
        C2241511ChW c2241511ChW3;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        NoticeContentVM noticeContentVMT = T();
        noticeContentVMT.getClass();
        InterfaceC2241121Cgt interfaceC2241121CgtLIZIZ = C159V.LIZIZ();
        String str2 = ProfileManager.VERSION;
        if (interfaceC2241121CgtLIZIZ != null) {
            C2241141Cgv c2241141Cgv = noticeContentVMT.c;
            if (c2241141Cgv == null || (c2241511ChW3 = c2241141Cgv.a) == null || !c2241511ChW3.LJ) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            interfaceC2241121CgtLIZIZ.LIZJ("from_push", str);
            if (C205160159n.LIZIZ()) {
                str2 = "0";
            }
            interfaceC2241121CgtLIZIZ.LIZJ("is_high_fans", str2);
            interfaceC2241121CgtLIZIZ.LIZIZ("fragment_resume_stage");
        }
        int i2 = -1;
        if (interfaceC2241121CgtLIZIZ != null) {
            C2241141Cgv c2241141Cgv2 = noticeContentVMT.c;
            if (c2241141Cgv2 != null && (c2241511ChW2 = c2241141Cgv2.a) != null) {
                i = c2241511ChW2.LIZ;
            } else {
                i = -1;
            }
            interfaceC2241121CgtLIZIZ.LIZJ("page_mode", String.valueOf(i));
        }
        noticeContentVMT.f12722m.putExtra("fragment_version", "V2");
        FpsMonitor fpsMonitor = noticeContentVMT.f12722m;
        C2241141Cgv c2241141Cgv3 = noticeContentVMT.c;
        if (c2241141Cgv3 != null && (c2241511ChW = c2241141Cgv3.a) != null) {
            i2 = c2241511ChW.LIZ;
        }
        fpsMonitor.putExtra("page_mode", Integer.valueOf(i2));
        noticeContentVMT.f12722m.start();
        ThreadUtils.LIZJ(PageSessionHandleDelay.DEFAULT, noticeContentVMT.n);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
    public final void W(C2241141Cgv nContext) {
        int i;
        C2241511ChW c2241511ChW;
        SimpleItemAnimator simpleItemAnimator;
        Intrinsics.checkNotNullParameter(nContext, "nContext");
        C1365020lW5.LIZ(this, InterfaceC1364930lVw.class, this);
        RecyclerView recyclerView = (RecyclerView) getQuery().find(R.id.sed).viewNullable();
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = null;
        if (recyclerView != null) {
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            if ((itemAnimator instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator) != null) {
                simpleItemAnimator.setSupportsChangeAnimations(false);
            }
            RecyclerView.ItemAnimator itemAnimator2 = recyclerView.getItemAnimator();
            if (itemAnimator2 != null) {
                C19363210iR c19363210iR = C19363210iR.LIZIZ;
                itemAnimator2.setAddDuration(c19363210iR.LJIIJ());
                itemAnimator2.setRemoveDuration(c19363210iR.LJIIJ());
                itemAnimator2.setMoveDuration(300L);
            }
            recyclerView.setLayoutManager((RecyclerView.LayoutManager) this.j.getValue());
            recyclerView.addOnScrollListener(new C1363380lTR(getQContext().activityNullable()));
            recyclerView.setAdapter(Z().adapter());
            if (SocialNoticeLargeFontOptExp.LIZ()) {
                C05S1 c05s1 = new C05S1(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) this.g, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(recyclerView.getResources(), R.color.__res_0x7f06026c));
                c05s1.g = true;
                c05s1.e = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                c05s1.f = 0;
                recyclerView.addItemDecoration(c05s1);
            }
        } else {
            recyclerView = null;
        }
        this.h = recyclerView;
        FpsMonitor fpsMonitorCreate = FpsMonitorFactory.Companion.create("notice_fps_recyclerview");
        C2241141Cgv c2241141Cgv = this.b;
        if (c2241141Cgv != null && (c2241511ChW = c2241141Cgv.a) != null) {
            i = c2241511ChW.LIZ;
        } else {
            i = -1;
        }
        fpsMonitorCreate.putExtra("page_mode", Integer.valueOf(i));
        fpsMonitorCreate.putExtra("fragment_version", "V2");
        fpsMonitorCreate.startRecyclerView(this.h);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getQContext().context());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840bf, R.string.__res_0x7f11b48d, R.string.__res_0x7f11b489, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 4017));
        this.d = builderCreateDefaultBuilder;
        this.c = (DmtStatusView) getQuery().find(R.id.uje).viewNullable();
        f0(C2241431ChO.LJ(this.b));
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = (DoubleBallSwipeRefreshLayout) getQuery().find(R.id.sel).viewNullable();
        if (doubleBallSwipeRefreshLayout2 != null) {
            doubleBallSwipeRefreshLayout2.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.1ChX
                @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
                public final void onRefresh() {
                    this.a.d0("manual", false, false, false);
                }
            });
            doubleBallSwipeRefreshLayout = doubleBallSwipeRefreshLayout2;
        }
        this.k = doubleBallSwipeRefreshLayout;
        InterfaceC2241531ChY interfaceC2241531ChY = (InterfaceC2241531ChY) this.v.getValue(this, y[0]);
        if (interfaceC2241531ChY != null) {
            interfaceC2241531ChY.Gi1(this.w);
        }
        Z().LIZJ(false);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
    public final void V(C2241141Cgv nContext) {
        MutableLiveData mutableLiveDataYk1;
        String qualifiedName;
        MutableLiveData<?> mutableLiveDataPutIfAbsent;
        String qualifiedName2;
        MutableLiveData<?> mutableLiveDataPutIfAbsent2;
        String qualifiedName3;
        MutableLiveData<?> mutableLiveDataPutIfAbsent3;
        String qualifiedName4;
        MutableLiveData<?> mutableLiveDataPutIfAbsent4;
        String qualifiedName5;
        MutableLiveData<?> mutableLiveDataPutIfAbsent5;
        String qualifiedName6;
        MutableLiveData<?> mutableLiveDataPutIfAbsent6;
        Intrinsics.checkNotNullParameter(nContext, "nContext");
        T().cl1(getQContext().lifecycleOwner(), new AObjectS183S0100000_48(this, 80));
        NoticeContentVM noticeContentVMT = T();
        LifecycleOwner lifecycleOwner = getQContext().lifecycleOwner();
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(C2241171Cgy.class);
        AObjectS183S0100000_48 aObjectS183S0100000_48 = new AObjectS183S0100000_48(this, 81);
        if (lifecycleOwner != null && (qualifiedName6 = orCreateKotlinClass.getQualifiedName()) != null) {
            ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk1 = noticeContentVMT.Zk1();
            MutableLiveData<?> mutableLiveData = concurrentHashMapZk1.get(qualifiedName6);
            if (mutableLiveData == null && (mutableLiveDataPutIfAbsent6 = concurrentHashMapZk1.putIfAbsent(qualifiedName6, (mutableLiveData = new MutableLiveData<>()))) != null) {
                mutableLiveData = mutableLiveDataPutIfAbsent6;
            }
            mutableLiveData.observe(lifecycleOwner, new C512380JwP(new ALambdaS932S0100000_48(aObjectS183S0100000_48, 424)));
        }
        NoticeContentVM noticeContentVMT2 = T();
        LifecycleOwner lifecycleOwner2 = getQContext().lifecycleOwner();
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(C2240631Cg6.class);
        AObjectS183S0100000_48 aObjectS183S0100000_482 = new AObjectS183S0100000_48(this, 82);
        if (lifecycleOwner2 != null && (qualifiedName5 = orCreateKotlinClass2.getQualifiedName()) != null) {
            ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk12 = noticeContentVMT2.Zk1();
            MutableLiveData<?> mutableLiveData2 = concurrentHashMapZk12.get(qualifiedName5);
            if (mutableLiveData2 == null && (mutableLiveDataPutIfAbsent5 = concurrentHashMapZk12.putIfAbsent(qualifiedName5, (mutableLiveData2 = new MutableLiveData<>()))) != null) {
                mutableLiveData2 = mutableLiveDataPutIfAbsent5;
            }
            mutableLiveData2.observe(lifecycleOwner2, new C512380JwP(new ALambdaS932S0100000_48(aObjectS183S0100000_482, 425)));
        }
        NoticeContentVM noticeContentVMT3 = T();
        LifecycleOwner lifecycleOwner3 = getQContext().lifecycleOwner();
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(C2241261Ch7.class);
        AObjectS183S0100000_48 aObjectS183S0100000_483 = new AObjectS183S0100000_48(this, 83);
        if (lifecycleOwner3 != null && (qualifiedName4 = orCreateKotlinClass3.getQualifiedName()) != null) {
            ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk13 = noticeContentVMT3.Zk1();
            MutableLiveData<?> mutableLiveData3 = concurrentHashMapZk13.get(qualifiedName4);
            if (mutableLiveData3 == null && (mutableLiveDataPutIfAbsent4 = concurrentHashMapZk13.putIfAbsent(qualifiedName4, (mutableLiveData3 = new MutableLiveData<>()))) != null) {
                mutableLiveData3 = mutableLiveDataPutIfAbsent4;
            }
            mutableLiveData3.observe(lifecycleOwner3, new C512380JwP(new ALambdaS932S0100000_48(aObjectS183S0100000_483, 426)));
        }
        NoticeContentVM noticeContentVMT4 = T();
        LifecycleOwner lifecycleOwner4 = getQContext().lifecycleOwner();
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(C2241271Ch8.class);
        AObjectS183S0100000_48 aObjectS183S0100000_484 = new AObjectS183S0100000_48(this, 84);
        if (lifecycleOwner4 != null && (qualifiedName3 = orCreateKotlinClass4.getQualifiedName()) != null) {
            ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk14 = noticeContentVMT4.Zk1();
            MutableLiveData<?> mutableLiveData4 = concurrentHashMapZk14.get(qualifiedName3);
            if (mutableLiveData4 == null && (mutableLiveDataPutIfAbsent3 = concurrentHashMapZk14.putIfAbsent(qualifiedName3, (mutableLiveData4 = new MutableLiveData<>()))) != null) {
                mutableLiveData4 = mutableLiveDataPutIfAbsent3;
            }
            mutableLiveData4.observe(lifecycleOwner4, new C512380JwP(new ALambdaS932S0100000_48(aObjectS183S0100000_484, 427)));
        }
        NoticeContentVM noticeContentVMT5 = T();
        LifecycleOwner lifecycleOwner5 = getQContext().lifecycleOwner();
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(C194736110p.class);
        AObjectS175S0100000_38 aObjectS175S0100000_38 = new AObjectS175S0100000_38(this, 222);
        if (lifecycleOwner5 != null && (qualifiedName2 = orCreateKotlinClass5.getQualifiedName()) != null) {
            ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk15 = noticeContentVMT5.Zk1();
            MutableLiveData<?> mutableLiveData5 = concurrentHashMapZk15.get(qualifiedName2);
            if (mutableLiveData5 == null && (mutableLiveDataPutIfAbsent2 = concurrentHashMapZk15.putIfAbsent(qualifiedName2, (mutableLiveData5 = new MutableLiveData<>()))) != null) {
                mutableLiveData5 = mutableLiveDataPutIfAbsent2;
            }
            mutableLiveData5.observe(lifecycleOwner5, new C512380JwP(new ALambdaS932S0100000_48(aObjectS175S0100000_38, 428)));
        }
        BaseNoticeVM baseNoticeVM = (BaseNoticeVM) this.o.getValue();
        LifecycleOwner lifecycleOwner6 = getQContext().lifecycleOwner();
        KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(C2241541ChZ.class);
        AObjectS183S0100000_48 aObjectS183S0100000_485 = new AObjectS183S0100000_48(this, 85);
        if (lifecycleOwner6 != null && (qualifiedName = orCreateKotlinClass6.getQualifiedName()) != null) {
            ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk16 = baseNoticeVM.Zk1();
            MutableLiveData<?> mutableLiveData6 = concurrentHashMapZk16.get(qualifiedName);
            if (mutableLiveData6 == null && (mutableLiveDataPutIfAbsent = concurrentHashMapZk16.putIfAbsent(qualifiedName, (mutableLiveData6 = new MutableLiveData<>()))) != null) {
                mutableLiveData6 = mutableLiveDataPutIfAbsent;
            }
            mutableLiveData6.observe(lifecycleOwner6, new C512380JwP(new ALambdaS932S0100000_48(aObjectS183S0100000_485, 429)));
        }
        BaseNoticeVM baseNoticeVM2 = (BaseNoticeVM) this.p.getValue();
        if (baseNoticeVM2 != null && (mutableLiveDataYk1 = baseNoticeVM2.Yk1(Reflection.getOrCreateKotlinClass(C1364990lW2.class))) != null) {
            C280560AsN.LIZ(mutableLiveDataYk1, new ALambdaS913S0100000_29(nContext, 562)).observe(getQContext().lifecycleOwner(), new C1315404yb(new ALambdaS913S0100000_29(this, 563)));
        }
        BaseNoticeVM baseNoticeVM3 = (BaseNoticeVM) this.q.getValue();
        DmtStatusView dmtStatusView = this.c;
        LifecycleOwner lifecycleOwner7 = getQContext().lifecycleOwner();
        baseNoticeVM3.getClass();
        Intrinsics.checkNotNullParameter(lifecycleOwner7, "lifecycleOwner");
        baseNoticeVM3.cl1(lifecycleOwner7, new AObjectS151S0100000_13(dmtStatusView, 104));
        InteractiveNoticeSharedAVM interactiveNoticeSharedAVM = (InteractiveNoticeSharedAVM) this.r.getValue();
        if (interactiveNoticeSharedAVM != null) {
            LifecycleOwner owner = getQContext().lifecycleOwner();
            AObjectS183S0100000_48 aObjectS183S0100000_486 = new AObjectS183S0100000_48(this, 79);
            Intrinsics.checkNotNullParameter(owner, "owner");
            ((LiveData) interactiveNoticeSharedAVM.c.getValue()).observe(owner, aObjectS183S0100000_486);
        }
        if (C205139158s.LIZIZ.LIZIZ().LIZIZ()) {
            C556160Lkp.LIZ.LJIJI(C08CP.LIZ(new ALambdaS913S0100000_29(this, 561)), new AObjectS175S0100000_38(this, 223));
        }
    }

    public final void b0(int i, List list) {
        int i2;
        Object objLIZ;
        CommentNotice commentNotice;
        C2240861CgT c2240861CgT;
        VoteNotice voteNotice;
        User user;
        List<User> listLJI;
        List<User> listLIZLLL;
        if (list == null || list.isEmpty() || (i2 = Y().A) == 0) {
            return;
        }
        Iterator it = list.iterator();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (it.hasNext()) {
            int i6 = i3 + 1;
            BaseNotice baseNotice = (BaseNotice) it.next();
            if (baseNotice != null && (((objLIZ = C0B0K.a.LIZ("mark_read_notice_id")) == null || !Intrinsics.areEqual(objLIZ, baseNotice.getNid())) && (baseNotice.noticeFrom != NoticeFrom.FROM_PRELOAD.getFrom() || !baseNotice.hasRead))) {
                if (i + i3 >= i2) {
                    break;
                }
                AtMe atMe = baseNotice.getAtMe();
                if ((atMe == null || (user = atMe.getUser()) == null) && (((commentNotice = baseNotice.getCommentNotice()) == null || (user = commentNotice.getUser()) == null) && (((c2240861CgT = baseNotice.visitorNoticeStruct) == null || (listLIZLLL = c2240861CgT.LIZLLL()) == null || (user = (User) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZLLL)) == null) && ((voteNotice = baseNotice.getVoteNotice()) == null || (listLJI = voteNotice.LJI()) == null || (user = (User) CollectionsKt___CollectionsKt.firstOrNull((List) listLJI)) == null)))) {
                    C2242301Cin c2242301Cin = baseNotice.interactiveGeneralNoticeStruct;
                    if (c2242301Cin != null) {
                        user = c2242301Cin.getUser();
                    } else {
                        user = null;
                    }
                }
                C1DCZ c1dcz = C1DCZ.LIZIZ;
                if (c1dcz.LIZ().LIZJ(user, "NoticeContentPresenter")) {
                    i4++;
                } else if (c1dcz.LIZ().LJII(user)) {
                    i5++;
                }
            }
            i3 = i6;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_message_real_relation_count", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("high_familiar_confidence_count", String.valueOf(i4)), TuplesKt.to("low_familiar_confidence_count", String.valueOf(i5))), "com.ss.android.ugc.aweme.socialnotice.quick.presenter.NoticeContentPresenter", "com.ss.android.ugc.aweme.socialnotice.quick.presenter.NoticeContentPresenter", "mobSocialRealRelation", "(Ljava/util/List;I)V", "0");
    }

    public final void X(int i, int i2, String str) {
        boolean z;
        Object next;
        if (i == i2) {
            z = true;
        } else {
            z = false;
            C2241141Cgv c2241141Cgv = this.b;
            if (c2241141Cgv != null) {
                c2241141Cgv.b.LIZJ = i2;
            }
            f0(i2);
            InterfaceC2241131Cgu interfaceC2241131Cgu = (InterfaceC2241131Cgu) ((LinkedHashMap) T().k).get(Integer.valueOf(i));
            if (interfaceC2241131Cgu != null) {
                interfaceC2241131Cgu.unBind();
            }
            Integer numValueOf = Integer.valueOf(i2);
            String str2 = null;
            if (numValueOf != null) {
                numValueOf.intValue();
                Iterator it = ((ArrayList) C15AW.LIZIZ(false)).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((C2241861Ci5) next).LIZ == numValueOf.intValue()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C2241861Ci5 c2241861Ci5 = (C2241861Ci5) next;
                if (c2241861Ci5 != null) {
                    str2 = c2241861Ci5.LIZJ;
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_notice_tab_filter", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab_name", str2)), "com.ss.android.ugc.aweme.socialnotice.quick.presenter.NoticeContentPresenter", "com.ss.android.ugc.aweme.socialnotice.quick.presenter.NoticeContentPresenter", "mobFilterChange", "(I)V", "0");
        }
        EventBusWrapper.post(new Object() { // from class: X.110e
        });
        d0(str, !z, z, false);
    }

    public final void d0(String str, boolean z, boolean z2, boolean z3) {
        DmtStatusView dmtStatusView;
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout;
        C1300550jq6.LIZ("notice_refresh_way", str, null);
        if (z2) {
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = this.k;
            if (doubleBallSwipeRefreshLayout2 != null && !doubleBallSwipeRefreshLayout2.isRefreshing() && (doubleBallSwipeRefreshLayout = this.k) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(doubleBallSwipeRefreshLayout) == 0) {
                DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout3 = this.k;
                if (doubleBallSwipeRefreshLayout3 != null) {
                    doubleBallSwipeRefreshLayout3.setRefreshing(true);
                }
            } else {
                return;
            }
        } else if (z3 && (dmtStatusView = this.c) != null) {
            dmtStatusView.showLoading();
        }
        ((LinearLayoutManager) this.j.getValue()).scrollToPositionWithOffset(0, 0);
        if (z) {
            T().clearData();
            Z().LIZJ(false);
        }
        NoticeContentVM noticeContentVMT = T();
        noticeContentVMT.getClass();
        EventBusWrapper.post(new C2241181Cgz());
        InterfaceC2241131Cgu<? extends C14G8> interfaceC2241131CguGl1 = noticeContentVMT.gl1();
        if (interfaceC2241131CguGl1 != null) {
            interfaceC2241131CguGl1.LIZ(z);
        }
    }
}
