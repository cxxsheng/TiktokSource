package com.ss.android.ugc.aweme.sidebar.component.recentlyhistory;

import X.AbstractC849680XEt;
import X.C0XD3;
import X.C1258404pP;
import X.C831100WcD;
import X.C837960WnH;
import X.C849740XEz;
import X.C849800XFf;
import X.C849860XFl;
import X.InterfaceC829820Wa9;
import Y.ACallableS407S0100000_20;
import Y.AConsumerS32S0110000_20;
import Y.AObjectS158S0100000_20;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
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
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarDataViewModel;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.component.SideBarGridLayoutManager;
import com.ss.android.ugc.aweme.sidebar.component.recentlyhistory.utils.HistoryCardDataType;
import com.ss.android.ugc.aweme.sidebar.component.recentlyhistory.utils.HistoryDataTransformer;
import com.ss.android.ugc.aweme.sidebar.component.recentlyhistory.utils.HistoryNewStyleUtils;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarUiStyle;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class RecentlyHistoryComponent extends AbstractC849680XEt<C831100WcD> {
    public String A;
    public DuxTextView B;
    public AsyncListDiffer<C831100WcD> C;
    public final Lazy D;
    public boolean x;
    public int y;
    public int z;

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJL() {
        if (this.x) {
            LJJJLZIJ();
        }
    }

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        return AccountProxyService.userService().isLogin();
    }

    public final void LJJJLZIJ() {
        this.x = false;
        this.r.a.clear();
        this.r.notifyDataSetChanged();
        View viewLJJJJLI = LJJJJLI();
        if (viewLJJJJLI != null) {
            viewLJJJJLI.setVisibility(8);
        }
        C849800XFf c849800XFf = this.f;
        if (c849800XFf != null) {
            c849800XFf.LIZ(false);
        }
    }

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZI() {
        String str;
        Double d;
        Double d2;
        super.LJJIIZI();
        Object obj = this.a.LJ.get("module_appear_cards");
        if ((obj instanceof Double) && (d2 = (Double) obj) != null) {
            this.y = (int) d2.doubleValue();
        }
        Object obj2 = this.a.LJ.get("module_max_cards");
        if ((obj2 instanceof Double) && (d = (Double) obj2) != null) {
            this.z = (int) d.doubleValue();
        }
        Object obj3 = this.a.LJ.get("schema_url");
        if (!(obj3 instanceof String) || (str = (String) obj3) == null) {
            str = "";
        }
        this.A = str;
    }

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        super.LJJIL();
        AsyncDifferConfig.Builder builder = new AsyncDifferConfig.Builder((DiffUtil.ItemCallback) this.D.getValue());
        builder.setBackgroundThreadExecutor(ThreadPoolHelper.getIOExecutor());
        AsyncDifferConfig asyncDifferConfigBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(asyncDifferConfigBuild, "build(...)");
        AsyncListDiffer<C831100WcD> asyncListDiffer = new AsyncListDiffer<>(new AdapterListUpdateCallback(this.r), (AsyncDifferConfig<C831100WcD>) asyncDifferConfigBuild);
        this.r.a = asyncListDiffer.getCurrentList();
        this.C = asyncListDiffer;
        Task.call(new ACallableS407S0100000_20(this, 26), ThreadPoolHelper.getIOExecutor());
        HomeSideBarDataViewModel homeSideBarDataViewModel = this.p;
        if (homeSideBarDataViewModel != null) {
            homeSideBarDataViewModel.bl1(this.a.LIZJ, this, new AObjectS158S0100000_20(this, 120));
            homeSideBarDataViewModel.b.observe(this, new AObjectS158S0100000_20(this, BuildConfig.VERSION_CODE));
            homeSideBarDataViewModel.c.observe(this, new AObjectS158S0100000_20(this, 122));
        }
    }

    public final void LJJJZ() {
        String string;
        CharSequence text;
        IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
        if (iPadCommonServiceDelegate.isPad()) {
            String str = this.A;
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.a.LIZ.requireContext(), this.A);
            Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute, "buildRoute(...)");
            iPadCommonServiceDelegate.LJIJJLI(str, smartRouteBuildRoute, null);
        } else {
            SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(this.a.LIZ.requireContext(), this.A);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a.LIZJ);
            sb.append("_all");
            smartRouteBuildRoute2.withCallback(new C837960WnH(StringBuilderCache.release(sb)));
            smartRouteBuildRoute2.open();
        }
        C0XD3 c0xd3 = new C0XD3();
        c0xd3.LIZLLL(this.a.LIZJ);
        c0xd3.LIZJ = "recently_watch_history_all";
        c0xd3.LJ(this.A);
        DuxTextView duxTextView = this.B;
        if (duxTextView == null || (text = duxTextView.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        c0xd3.LIZIZ = string;
        SideBarMobHelper.LJIILLIIL(c0xd3.LIZ(), false, null, null);
    }

    @Override // X.AbstractC849680XEt
    public final void LJJJJZ(C849740XEz adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        adapter.LLLLJI(C831100WcD.class, new RecentlyHistoryViewBinder(LJJIII(), new ALambdaS904S0100000_20(this, 328)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentlyHistoryComponent(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.y = 2;
        this.z = 6;
        this.A = "";
        this.D = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(619));
    }

    public final void LJJLI(final String str, boolean z) {
        Disposable disposableSubscribe = Observable.create(new ObservableOnSubscribe() { // from class: X.0XEB
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<C0IQ9<List<C831100WcD>>> it) {
                Collection collectionSubList;
                Aweme aweme;
                Intrinsics.checkNotNullParameter(it, "it");
                ArrayList arrayList = new ArrayList();
                try {
                    C0XEV c0xev = (C0XEV) HistoryDataTransformer.LJ.fromJson(str, new TypeToken<C0XEV<C831100WcD>>() { // from class: X.0XEG
                    }.getType());
                    ArrayList arrayList2 = new ArrayList();
                    List<T> listLIZ = c0xev.LIZ();
                    if (listLIZ != null) {
                        for (T t2 : listLIZ) {
                            arrayList.add(t2);
                            if (t2.LIZIZ() == HistoryCardDataType.AWEME.getValue()) {
                                Object objLIZ = t2.LIZ();
                                if ((objLIZ instanceof Aweme) && (aweme = (Aweme) objLIZ) != null) {
                                    arrayList2.add(aweme);
                                }
                            }
                        }
                    }
                    HistoryDataTransformer.LIZ(arrayList2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.recentlyhistory.RecentlyHistoryComponent$updateData$disposable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("RecentlyHistoryComponent", "updateData e:" + e);
                }
                if (arrayList.size() >= this.z) {
                    int size = arrayList.size();
                    int i = this.z;
                    collectionSubList = arrayList;
                    if (size > i) {
                        collectionSubList = arrayList.subList(0, i);
                    }
                } else {
                    int size2 = arrayList.size();
                    collectionSubList = arrayList;
                    if (size2 < this.y) {
                        it.onNext(new C0IQ9<>(null));
                        return;
                    }
                }
                it.onNext(new C0IQ9<>(collectionSubList));
            }
        }).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS32S0110000_20(this, z, 3));
        Intrinsics.checkNotNull(disposableSubscribe);
        LJJJJJ(disposableSubscribe);
    }

    public final void LJJL(int i, boolean z) {
        View viewLJJJJLI;
        String str;
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = LJJIII();
        if (interfaceC829820Wa9LJJIII != null && interfaceC829820Wa9LJJIII.LJIILIIL() && (viewLJJJJLI = LJJJJLI()) != null && viewLJJJJLI.getVisibility() == 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_navigation");
            eventMapBuilderNewBuilder.appendParam("card_num", i);
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_cache", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("watch_history_module_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobWatchHistoryShow", "(IZ)V", "0");
        }
    }

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final View LJJIJIIJI(Bundle bundle, ViewGroup viewGroup) {
        String str;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        boolean zLIZ = HomeSideBarUiStyle.LIZ();
        Context contextRequireContext = this.a.LIZ.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        View viewLJJJJL = AbstractC849680XEt.LJJJJL(contextRequireContext, viewGroup, zLIZ, this.a.LIZIZ);
        this.q = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJL, R.id.recycler_view);
        if (viewLJJJJL != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJL, R.id.aj3);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJL, R.id.a3__res_0x7f0a0b53);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                C1258404pP.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS904S0100000_20(this, 326));
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                C1258404pP.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ALambdaS904S0100000_20(this, 327));
            }
            DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJL, R.id.rht);
            this.B = duxTextView;
            if (duxTextView != null) {
                Object obj = this.a.LJ.get(MiPushMessage.KEY_TITLE);
                if (!(obj instanceof String) || (str = (String) obj) == null) {
                    str = "观看历史";
                }
                duxTextView.setText(str);
            }
        }
        RecyclerView recyclerView = this.q;
        if (recyclerView != null) {
            if (HomeSideBarUiStyle.LIZ()) {
                float f = 12;
                recyclerView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            } else {
                float f2 = 12;
                float f3 = 0;
                recyclerView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            Context contextRequireContext2 = this.a.LIZ.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            recyclerView.setLayoutManager(new SideBarGridLayoutManager(contextRequireContext2, 3));
            if (recyclerView.getItemDecorationCount() == 0) {
                recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.08ks
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        super.getItemOffsets(outRect, view, parent, state);
                        int childAdapterPosition = parent.getChildAdapterPosition(view);
                        float fDp2px = DuxUnitExtensionKt.dp2px(HistoryNewStyleUtils.LIZ());
                        outRect.left = (int) (((childAdapterPosition % 3) * fDp2px) / 3.0f);
                        outRect.right = (int) (fDp2px - (((r4 + 1) * fDp2px) / 3.0f));
                        if (childAdapterPosition / 3 > 0) {
                            outRect.top = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                    }
                });
            }
        }
        return viewLJJJJL;
    }
}
