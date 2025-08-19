package com.ss.android.ugc.aweme.sidebar.component.recentlyuser;

import X.AbstractC849680XEt;
import X.C0XD3;
import X.C0XE7;
import X.C0XO0;
import X.C1258404pP;
import X.C829660WZt;
import X.C849740XEz;
import X.C849800XFf;
import X.C849860XFl;
import X.C852040XNv;
import Y.ACallableS407S0100000_20;
import Y.AConsumerS32S0110000_20;
import Y.AObjectS158S0100000_20;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarDataViewModel;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.component.SideBarGridLayoutManager;
import com.ss.android.ugc.aweme.sidebar.component.recentlyuser.RecentlyUser;
import com.ss.android.ugc.aweme.sidebar.component.recentlyuser.RecentlyUsersComponent;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarUiStyle;
import com.ss.android.ugc.aweme.sidebar.setting.RecentUserInteractStrategyExper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class RecentlyUsersComponent extends AbstractC849680XEt<RecentlyUser> {
    public int A;
    public int B;
    public int C;
    public String D;
    public DuxTextView E;
    public boolean F;
    public AsyncListDiffer<RecentlyUser> G;
    public final Lazy H;
    public int x;
    public boolean y;
    public int z;

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        return AccountProxyService.userService().isLogin();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJL() {
        if (this.y) {
            LJJJZ();
        }
        this.F = false;
    }

    public final void LJJJZ() {
        this.y = false;
        this.r.a.clear();
        this.r.notifyDataSetChanged();
        LJJJLIIL(null, Boolean.FALSE);
        C849800XFf c849800XFf = this.f;
        if (c849800XFf != null) {
            c849800XFf.LIZ(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZ() {
        if (LJJJJLL()) {
            if (!SettingServiceImpl.LIZ().hasFrequentlyVisitedPermission()) {
                LJJJZ();
                return;
            }
            if (!this.F) {
                return;
            }
            this.F = false;
            HomeSideBarDataViewModel homeSideBarDataViewModel = this.p;
            if (homeSideBarDataViewModel == null) {
                return;
            }
            homeSideBarDataViewModel.Yk1(CollectionsKt__CollectionsJVMKt.listOf(this.a.LIZJ), true);
        }
    }

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZI() {
        String str;
        Double d;
        Double d2;
        super.LJJIIZI();
        Object obj = this.a.LJ.get("one_line_users_limit");
        if ((obj instanceof Double) && (d2 = (Double) obj) != null) {
            this.z = (int) d2.doubleValue();
        }
        Object obj2 = this.a.LJ.get("module_quit_users");
        if ((obj2 instanceof Double) && (d = (Double) obj2) != null) {
            this.C = (int) d.doubleValue();
        }
        Object obj3 = this.a.LJ.get("schema_url");
        if (!(obj3 instanceof String) || (str = (String) obj3) == null) {
            str = "";
        }
        this.D = str;
    }

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        super.LJJIL();
        AsyncDifferConfig.Builder builder = new AsyncDifferConfig.Builder((DiffUtil.ItemCallback) this.H.getValue());
        builder.setBackgroundThreadExecutor(ThreadPoolHelper.getIOExecutor());
        AsyncDifferConfig asyncDifferConfigBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(asyncDifferConfigBuild, "build(...)");
        AsyncListDiffer<RecentlyUser> asyncListDiffer = new AsyncListDiffer<>(new AdapterListUpdateCallback(this.r), (AsyncDifferConfig<RecentlyUser>) asyncDifferConfigBuild);
        this.r.a = new ArrayList();
        this.G = asyncListDiffer;
        if (SettingServiceImpl.LIZ().hasFrequentlyVisitedPermission()) {
            Task.call(new ACallableS407S0100000_20(this, 27), ThreadPoolHelper.getIOExecutor());
        }
        HomeSideBarDataViewModel homeSideBarDataViewModel = this.p;
        if (homeSideBarDataViewModel != null) {
            homeSideBarDataViewModel.bl1(this.a.LIZJ, this, new AObjectS158S0100000_20(this, 123));
            homeSideBarDataViewModel.b.observe(this, new AObjectS158S0100000_20(this, 124));
            homeSideBarDataViewModel.c.observe(this, new AObjectS158S0100000_20(this, 125));
        }
    }

    public final void LJJL() {
        String string;
        CharSequence text;
        SmartRouter.buildRoute(this.a.LIZ.requireContext(), this.D).open();
        C0XD3 c0xd3 = new C0XD3();
        c0xd3.LIZLLL(this.a.LIZJ);
        c0xd3.LIZJ = "recent_visited_all";
        String title = this.D;
        Intrinsics.checkNotNullParameter(title, "title");
        c0xd3.LIZIZ = title;
        DuxTextView duxTextView = this.E;
        if (duxTextView == null || (text = duxTextView.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        c0xd3.LIZIZ = string;
        SideBarMobHelper.LJIILLIIL(c0xd3.LIZ(), false, null, null);
        this.F = true;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0XG2] */
    @Override // X.AbstractC849680XEt
    public final void LJJJJZ(C849740XEz adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        adapter.LLLLJI(RecentlyUser.class, new C852040XNv(LJJIII(), this.a.LIZIZ, new C0XO0() { // from class: X.0XG2
            @Override // X.C0XO0
            public final RecentlyUsersComponent getLifeCycleOwner() {
                return this.LIZ;
            }

            @Override // X.C0XO0
            public final C849860XFl LIZ() {
                return this.LIZ.a;
            }

            @Override // X.C0XO0
            public final int LIZIZ() {
                return this.LIZ.x;
            }

            @Override // X.C0XO0
            public final String LIZLLL() {
                CharSequence text;
                String string;
                DuxTextView duxTextView = this.LIZ.E;
                if (duxTextView == null || (text = duxTextView.getText()) == null || (string = text.toString()) == null) {
                    return "";
                }
                return string;
            }

            @Override // X.C0XO0
            public final void LIZJ(RecentlyUser recentlyUser) {
                long j;
                String strRelease;
                String string;
                String uid;
                CharSequence text;
                Long lValueOf;
                C0XD3 c0xd3 = new C0XD3();
                c0xd3.LIZIZ(this.LIZ.a.LIZJ);
                if (recentlyUser != null) {
                    j = recentlyUser.roomId;
                } else {
                    j = 0;
                }
                if (j > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("roomId:");
                    if (recentlyUser != null) {
                        lValueOf = Long.valueOf(recentlyUser.roomId);
                    } else {
                        lValueOf = null;
                    }
                    sb.append(lValueOf);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = "//user/profile";
                }
                c0xd3.LJ(strRelease);
                DuxTextView duxTextView = this.LIZ.E;
                String str = "";
                if (duxTextView == null || (text = duxTextView.getText()) == null || (string = text.toString()) == null) {
                    string = "";
                }
                c0xd3.LIZIZ = string;
                if (recentlyUser != null && (uid = recentlyUser.getUid()) != null) {
                    str = uid;
                }
                c0xd3.LIZLLL = str;
                SideBarMobHelper.LJIILLIIL(c0xd3.LIZ(), false, null, null);
            }
        }));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentlyUsersComponent(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.z = 2;
        this.A = 3;
        this.B = 6;
        this.C = 1;
        this.D = "";
        this.H = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(624));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJLZIJ(List<?> list, final boolean z) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        T t2 = list;
        if (list == null) {
            t2 = 0;
        }
        try {
            objectRef.element = t2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.rec87.rec88", "muse3s", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("RecentlyUsersComponent", e);
        }
        if (objectRef.element != 0 && LJJJJLL()) {
            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0XNu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    int size;
                    List<String> notSeenItemIdListV2;
                    List<RecentlyUser> list2 = objectRef.element;
                    boolean z2 = z;
                    Iterator<T> it = list2.iterator();
                    int i = 0;
                    int i2 = 0;
                    int i3 = 0;
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        str = ProfileManager.VERSION;
                        if (!zHasNext) {
                            break;
                        }
                        Object next = it.next();
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        RecentlyUser recentlyUser = (RecentlyUser) next;
                        String str2 = "";
                        if (C0XO6.LIZ(recentlyUser)) {
                            i++;
                            String uid = recentlyUser.getUid();
                            if (uid == null) {
                                uid = "";
                            }
                            long j = recentlyUser.roomId;
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from_merge", "homepage_navigation");
                            eventMapBuilderNewBuilder.appendParam("enter_method", "video_head");
                            eventMapBuilderNewBuilder.appendParam("anchor_id", uid);
                            eventMapBuilderNewBuilder.appendParam("room_id", j);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "liveHeadShow", "(Ljava/lang/String;J)V", "0");
                        } else if (recentlyUser.getHasRedDot()) {
                            i2++;
                        }
                        String uid2 = recentlyUser.getUid();
                        if (uid2 != null) {
                            str2 = uid2;
                        }
                        int iLIZIZ = C0XO6.LIZIZ(recentlyUser);
                        if (!z2 && (notSeenItemIdListV2 = recentlyUser.getNotSeenItemIdListV2()) != null) {
                            size = notSeenItemIdListV2.size();
                        } else {
                            size = 0;
                        }
                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder2.appendParam("enter_from", "homepage_navigation");
                        eventMapBuilderNewBuilder2.appendParam("to_user_id", str2);
                        eventMapBuilderNewBuilder2.appendParam("relation_tag", iLIZIZ);
                        eventMapBuilderNewBuilder2.appendParam("index", i3);
                        eventMapBuilderNewBuilder2.appendParam("show_cnt", size);
                        if (!z2) {
                            str = "0";
                        }
                        eventMapBuilderNewBuilder2.appendParam("is_cache", str);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("frequent_visit_person_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "freqVisitPersonShow", "(Ljava/lang/String;IIIZ)V", "0");
                        i3 = i4;
                    }
                    int size2 = objectRef.element.size();
                    boolean z3 = z;
                    EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder3.appendParam("enter_from", "homepage_navigation");
                    eventMapBuilderNewBuilder3.appendParam("head_num", size2);
                    eventMapBuilderNewBuilder3.appendParam("live_num", i);
                    eventMapBuilderNewBuilder3.appendParam("red_dot_num", i2);
                    if (!z3) {
                        str = "0";
                    }
                    eventMapBuilderNewBuilder3.appendParam("is_cache", str);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("recent_visited_head_show", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobRecentlyUsersShow", "(IIIZ)V", "0");
                }
            });
        }
    }

    public final void LJJLI(final String str, final boolean z) {
        Disposable disposableSubscribe = Observable.create(new ObservableOnSubscribe() { // from class: X.0XG1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<C0IQ9<List<RecentlyUser>>> it) {
                ArrayList arrayListSubList;
                List<T> listLIZ;
                Intrinsics.checkNotNullParameter(it, "it");
                ArrayList arrayList = new ArrayList();
                try {
                    C0XEV c0xev = (C0XEV) GsonProvider.CC.get().getGson().fromJson(str, new TypeToken<C0XEV<RecentlyUser>>() { // from class: X.0XG3
                    }.getType());
                    if (c0xev != null && (listLIZ = c0xev.LIZ()) != null) {
                        boolean z2 = z;
                        for (T t2 : listLIZ) {
                            t2.isCache = z2;
                            if (z2) {
                                t2.roomId = 0L;
                                t2.setHasRedDot(false);
                            }
                            arrayList.add(t2);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.rec87.RecentlyUsersComponent$updateData$disposable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("RecentlyUsersComponent", "updateData e:" + e);
                }
                int size = arrayList.size();
                int i = this.B;
                if (size >= i) {
                    arrayListSubList = arrayList.subList(0, i);
                } else {
                    int size2 = arrayList.size();
                    RecentlyUsersComponent recentlyUsersComponent = this;
                    if (size2 <= recentlyUsersComponent.C) {
                        it.onNext(new C0IQ9<>(null));
                        return;
                    }
                    arrayListSubList = arrayList;
                    if (!recentlyUsersComponent.LJJJJLL()) {
                        int size3 = arrayList.size();
                        arrayListSubList = arrayList;
                        if (size3 < this.z) {
                            it.onNext(new C0IQ9<>(null));
                            return;
                        }
                    }
                }
                if (RecentUserInteractStrategyExper.LIZ()) {
                    C378410Elo.LIZIZ(arrayListSubList);
                }
                it.onNext(new C0IQ9<>(arrayListSubList));
            }
        }).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS32S0110000_20(this, z, 4));
        Intrinsics.checkNotNull(disposableSubscribe);
        LJJJJJ(disposableSubscribe);
    }

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final View LJJIJIIJI(Bundle bundle, ViewGroup viewGroup) {
        Double d;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Object obj = this.a.LJ.get("max_show_limit");
        String str = null;
        if (obj instanceof Double) {
            d = (Double) obj;
        } else {
            d = null;
        }
        if (d != null) {
            this.B = (int) d.doubleValue();
        } else {
            this.B = 0;
        }
        this.A = 3;
        if (this.B <= 0) {
            this.B = 6;
        }
        this.x = (bundle.getInt("container_width") - 16) / this.A;
        LJJJLIIL(viewGroup, Boolean.FALSE);
        if (HomeSideBarUiStyle.LIZ()) {
            C829660WZt c829660WZtLIZ = C0XE7.LIZ(this.a);
            RecyclerView recyclerView = new RecyclerView(this.a.LIZ.requireContext());
            this.q = recyclerView;
            c829660WZtLIZ.LLLIL(recyclerView, "");
            Intrinsics.checkNotNull(c829660WZtLIZ, "null cannot be cast to non-null type android.view.View");
            view = c829660WZtLIZ;
        } else {
            Context contextRequireContext = this.a.LIZ.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            View viewLJJJJL = AbstractC849680XEt.LJJJJL(contextRequireContext, viewGroup, false, this.a.LIZIZ);
            this.q = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJL, R.id.recycler_view);
            view = viewLJJJJL;
        }
        if (HomeSideBarUiStyle.LIZ()) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zgx);
            textView.setText("全部");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = textView;
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aj3);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a3__res_0x7f0a0b53);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            C1258404pP.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS904S0100000_20(this, 329));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            C1258404pP.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ALambdaS904S0100000_20(this, 330));
        }
        this.E = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rht);
        Object obj2 = this.a.LJ.get(MiPushMessage.KEY_TITLE);
        if (obj2 instanceof String) {
            str = (String) obj2;
        }
        DuxTextView duxTextView = this.E;
        if (duxTextView != null) {
            if (!StringUtilsKt.isNonNullOrEmpty(str)) {
                str = "最近常看";
            }
            duxTextView.setText(str);
        }
        RecyclerView recyclerView2 = this.q;
        if (recyclerView2 != null) {
            recyclerView2.setOverScrollMode(2);
            if (HomeSideBarUiStyle.LIZ()) {
                ViewExtensionFunctionsKt.setMargin(recyclerView2, DuxUnitExtensionKt.dp2px(8), 0, DuxUnitExtensionKt.dp2px(8), 0);
            }
            Context context = recyclerView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            recyclerView2.setLayoutManager(new SideBarGridLayoutManager(context, this.A));
            if (recyclerView2.getItemDecorationCount() == 0) {
                recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0XFy
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                        float fLIZJ;
                        C849960XFv c849960XFvLIZJ;
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view2, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        super.getItemOffsets(outRect, view2, parent, state);
                        if (HomeSideBarUiStyle.LIZ()) {
                            if (parent.getChildAdapterPosition(view2) / this.a.A <= 0) {
                                outRect.top = DuxUnitExtensionKt.dp2px(16);
                                return;
                            }
                            InterfaceC849980XFx largeModeManager = HomeSideBarServiceProxy.INSTANCE.getLargeModeManager();
                            if (largeModeManager != null && (c849960XFvLIZJ = largeModeManager.LIZJ()) != null) {
                                fLIZJ = c849960XFvLIZJ.LIZJ();
                            } else {
                                fLIZJ = 20.0f;
                            }
                            outRect.top = DuxUnitExtensionKt.dp2px(MathKt__MathJVMKt.roundToInt(fLIZJ));
                            return;
                        }
                        if (parent.getChildAdapterPosition(view2) / this.a.A <= 0) {
                            return;
                        }
                        outRect.top = DuxUnitExtensionKt.dp2px(16);
                    }
                });
            }
            recyclerView2.setClipChildren(false);
            recyclerView2.setClipToPadding(false);
        }
        return view;
    }
}
