package com.ss.android.ugc.aweme.sidebar.component.collect;

import X.AbstractC849680XEt;
import X.C0XD3;
import X.C1258404pP;
import X.C1341480ku7;
import X.C831060Wc9;
import X.C849740XEz;
import X.C849800XFf;
import X.C849860XFl;
import Y.ACallableS407S0100000_20;
import Y.AConsumerS32S0110000_20;
import Y.AOSubscribeS86S1100000_20;
import Y.AObjectS158S0100000_20;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarDataViewModel;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.component.SideBarGridLayoutManager;
import com.ss.android.ugc.aweme.sidebar.component.collect.model.MyCollectViewBinder;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarUiStyle;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes14.dex */
public final class MyCollectComponent extends AbstractC849680XEt<C831060Wc9> {
    public boolean A;
    public final Lazy B;
    public AsyncListDiffer<C831060Wc9> x;
    public int y;
    public int z;

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJL() {
        if (this.A) {
            LJJJZ();
        }
    }

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        return AccountProxyService.userService().isLogin();
    }

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZI() {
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
    }

    public final void LJJJZ() {
        this.A = false;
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
    public final void LJJIL() {
        super.LJJIL();
        AsyncDifferConfig.Builder builder = new AsyncDifferConfig.Builder((DiffUtil.ItemCallback) this.B.getValue());
        builder.setBackgroundThreadExecutor(ThreadPoolHelper.getIOExecutor());
        AsyncDifferConfig asyncDifferConfigBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(asyncDifferConfigBuild, "build(...)");
        AsyncListDiffer<C831060Wc9> asyncListDiffer = new AsyncListDiffer<>(new AdapterListUpdateCallback(this.r), (AsyncDifferConfig<C831060Wc9>) asyncDifferConfigBuild);
        this.r.a = asyncListDiffer.getCurrentList();
        this.x = asyncListDiffer;
        Task.call(new ACallableS407S0100000_20(this, 24), ThreadPoolHelper.getIOExecutor());
        HomeSideBarDataViewModel homeSideBarDataViewModel = this.p;
        if (homeSideBarDataViewModel != null) {
            homeSideBarDataViewModel.bl1(this.a.LIZJ, this, new AObjectS158S0100000_20(this, 114));
        }
        EventBusWrapper.register(this);
    }

    public final void LJJJLZIJ() {
        String str;
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.a.LIZ.requireContext(), "//user/profile");
        smartRouteBuildRoute.withParam("tab_type", 16);
        smartRouteBuildRoute.withParam("enter_from", "homepage_line");
        smartRouteBuildRoute.withParam("uid", AccountProxyService.userService().getCurUserId());
        smartRouteBuildRoute.open();
        C0XD3 c0xd3 = new C0XD3();
        c0xd3.LIZLLL(this.a.LIZJ);
        c0xd3.LIZIZ(this.a.LIZJ);
        c0xd3.LJ("//user/profile");
        Object obj = this.a.LJ.get(MiPushMessage.KEY_TITLE);
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            str = "我的收藏";
        }
        c0xd3.LIZIZ = str;
        SideBarMobHelper.LJIILLIIL(c0xd3.LIZ(), false, null, null);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_homepage", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "homepage_line"), TuplesKt.to("enter_method", "auto")), "com.ss.android.ugc.aweme.sidebar.component.collect.MyCollectComponent", "com.ss.android.ugc.aweme.sidebar.component.collect.MyCollectComponent", "goToProfile", "()V", "0");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("navigation_collection_card_item_click", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "homepage_line"), TuplesKt.to("click_position", "all")), "com.ss.android.ugc.aweme.sidebar.component.collect.MyCollectComponent", "com.ss.android.ugc.aweme.sidebar.component.collect.MyCollectComponent", "mobClick", "()V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyCollectComponent(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.y = 1;
        this.z = 3;
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(613));
    }

    @Subscribe
    public final void onUserCollectEvent(C1341480ku7 c1341480ku7) {
        HomeSideBarDataViewModel homeSideBarDataViewModel = this.p;
        if (homeSideBarDataViewModel != null) {
            homeSideBarDataViewModel.Yk1(CollectionsKt__CollectionsJVMKt.listOf(this.a.LIZJ), true);
        }
    }

    @Override // X.AbstractC849680XEt
    public final void LJJJJZ(C849740XEz adapter) {
        SideBarCollectViewModel sideBarCollectViewModel;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        MyCollectViewBinder myCollectViewBinder = new MyCollectViewBinder(LJJIII());
        Fragment fragment = this.a.LIZ;
        if (fragment.isAdded()) {
            sideBarCollectViewModel = (SideBarCollectViewModel) ViewModelProviders.of(fragment).get(SideBarCollectViewModel.class);
        } else {
            sideBarCollectViewModel = null;
        }
        myCollectViewBinder.c = sideBarCollectViewModel;
        myCollectViewBinder.d = this.a;
        adapter.LLLLJI(C831060Wc9.class, myCollectViewBinder);
    }

    public final void LJJL(String str, boolean z) {
        Disposable disposableSubscribe = Observable.create(new AOSubscribeS86S1100000_20(this, str, 3)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS32S0110000_20(this, z, 1));
        Intrinsics.checkNotNull(disposableSubscribe);
        LJJJJJ(disposableSubscribe);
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJL, R.id.aj3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJL, R.id.a3__res_0x7f0a0b53);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            C1258404pP.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS904S0100000_20(this, 314));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            C1258404pP.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ALambdaS904S0100000_20(this, 315));
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJL, R.id.rht);
        if (textView != null) {
            Object obj = this.a.LJ.get(MiPushMessage.KEY_TITLE);
            if (!(obj instanceof String) || (str = (String) obj) == null) {
                str = "我的收藏";
            }
            textView.setText(str);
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
                recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05it
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                        int i;
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        super.getItemOffsets(outRect, view, parent, state);
                        int childAdapterPosition = parent.getChildAdapterPosition(view);
                        int i2 = childAdapterPosition % 3;
                        this.a.getClass();
                        Context mainActivity = ActivityStack.getMainActivity();
                        if (mainActivity == null) {
                            mainActivity = AppContextManager.INSTANCE.getApplicationContext();
                        }
                        if (UnitUtils.px2dp(UIUtils.getScreenWidth(mainActivity)) > 360) {
                            i = 12;
                        } else {
                            i = 8;
                        }
                        float fApplyDimension = TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                        outRect.left = (int) ((i2 * fApplyDimension) / 3.0f);
                        outRect.right = (int) (fApplyDimension - (((i2 + 1) * fApplyDimension) / 3.0f));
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
