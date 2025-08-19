package com.ss.android.ugc.aweme.sidebar.component.watchlater;

import X.AbstractC849680XEt;
import X.C0XD3;
import X.C2199921Awd;
import X.C565170LzM;
import X.C830070WaY;
import X.C830830Wbm;
import X.C849740XEz;
import X.C849800XFf;
import X.C849860XFl;
import X.InterfaceC565180LzN;
import X.InterfaceC829820Wa9;
import Y.ACListenerS40S0100000_2;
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
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.component.SideBarGridLayoutManager;
import com.ss.android.ugc.aweme.sidebar.component.recentlyhistory.utils.HistoryNewStyleUtils;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarUiStyle;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.ugc.aweme.WatchLaterInfoStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes14.dex */
public final class WatchLaterComponent extends AbstractC849680XEt<C830830Wbm> implements CoroutineScope {
    public DuxTextView A;
    public DuxTextView B;
    public DuxImageView C;
    public List<Aweme> D;
    public List<Aweme> E;
    public final Lazy F;
    public final Lazy G;
    public final CoroutineContext H;
    public int x;
    public boolean y;
    public AsyncListDiffer<C830830Wbm> z;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.H;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJL() {
        if (this.y) {
            LJJJLZIJ();
        }
    }

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        return AccountProxyService.userService().isLogin();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = LJJIII();
        if (interfaceC829820Wa9LJJIII != null) {
            interfaceC829820Wa9LJJIII.LJJJJZ((InterfaceC565180LzN) this.G.getValue());
        }
        this.D.clear();
    }

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        super.LJJIL();
        AsyncDifferConfig.Builder builder = new AsyncDifferConfig.Builder((DiffUtil.ItemCallback) this.F.getValue());
        builder.setBackgroundThreadExecutor(ThreadPoolHelper.getIOExecutor());
        AsyncDifferConfig asyncDifferConfigBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(asyncDifferConfigBuild, "build(...)");
        AsyncListDiffer<C830830Wbm> asyncListDiffer = new AsyncListDiffer<>(new AdapterListUpdateCallback(this.r), (AsyncDifferConfig<C830830Wbm>) asyncDifferConfigBuild);
        this.r.a = asyncListDiffer.getCurrentList();
        this.z = asyncListDiffer;
    }

    public final void LJJJLZIJ() {
        this.y = false;
        this.r.a.clear();
        this.r.notifyDataSetChanged();
        this.D.clear();
        this.E = null;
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
        Double d;
        Double d2;
        super.LJJIIZI();
        EventBusWrapper.register(this);
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = LJJIII();
        if (interfaceC829820Wa9LJJIII != null) {
            interfaceC829820Wa9LJJIII.LJLJJLL((InterfaceC565180LzN) this.G.getValue());
        }
        Object obj = this.a.LJ.get("module_appear_cards");
        if ((obj instanceof Double) && (d2 = (Double) obj) != null) {
            d2.doubleValue();
        }
        Object obj2 = this.a.LJ.get("module_max_cards");
        if ((obj2 instanceof Double) && (d = (Double) obj2) != null) {
            this.x = (int) d.doubleValue();
        }
    }

    public final void LJJJZ() {
        String string;
        Object text;
        CharSequence text2;
        long j;
        WatchLaterInfoStruct watchLaterInfoStruct;
        Context context = this.a.LIZ.getContext();
        if (context != null) {
            C2199921Awd c2199921Awd = C2199921Awd.LIZIZ;
            Bundle bundle = new Bundle();
            FragmentBundleDataDelegateKt.put(bundle, "enter_method", "homepage_navigation");
            Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) this.D);
            if (aweme != null && (watchLaterInfoStruct = aweme.watchLaterInfo) != null) {
                j = watchLaterInfoStruct.listNum;
            } else {
                j = -1;
            }
            FragmentBundleDataDelegateKt.put(bundle, "total_list_num", Long.valueOf(j));
            c2199921Awd.LJII(context, bundle, null, true);
        }
        C0XD3 c0xd3 = new C0XD3();
        c0xd3.LIZLLL(this.a.LIZJ);
        c0xd3.LIZIZ(this.a.LIZJ);
        c0xd3.LJ("WatchLaterService.openWatchLaterList");
        DuxTextView duxTextView = this.A;
        Object obj = "";
        if (duxTextView == null || (text2 = duxTextView.getText()) == null || (string = text2.toString()) == null) {
            string = "";
        }
        c0xd3.LIZIZ = string;
        SideBarMobHelper.LJIILLIIL(c0xd3.LIZ(), false, null, null);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        DuxTextView duxTextView2 = this.B;
        if (duxTextView2 != null && (text = duxTextView2.getText()) != null) {
            obj = text;
        }
        eventMapBuilderNewBuilder.appendParam("button_title", obj);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("watch_play_later_forward_button_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.watchlater.WatchLaterComponent", "com.ss.android.ugc.aweme.sidebar.component.watchlater.WatchLaterComponent", "openWatchLaterList", "()V", "0");
    }

    @Override // X.AbstractC849680XEt
    public final void LJJJJZ(C849740XEz adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        C830070WaY c830070WaY = new C830070WaY(LJJIII());
        c830070WaY.c = this.a;
        c830070WaY.d = new ALambdaS950S0100000_13(this, 76);
        adapter.LLLLJI(C830830Wbm.class, c830070WaY);
    }

    @Subscribe
    public final void onAddWatchLaterEvent(C565170LzM event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WatchLaterComponent.onAddWatchLaterEvent(), event = ");
        sb.append(event);
        CrashlyticsWrapper.log("WatchLaterComponent", StringBuilderCache.release(sb));
        if (event.LJ) {
            LJJJLZIJ();
        } else {
            if (event.LIZJ || !event.LIZIZ) {
                return;
            }
            CrashlyticsWrapper.log("WatchLaterComponent", "WatchLaterComponent.loadData()");
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new WatchLaterComponent$loadData$1(this, null), 3, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchLaterComponent(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.x = 3;
        this.D = new ArrayList();
        this.F = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(627));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 774));
        this.H = Dispatchers.getMain().getImmediate().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
    }

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final View LJJIJIIJI(Bundle bundle, ViewGroup viewGroup) {
        View viewLJJJJL;
        String str;
        RecyclerView recyclerView;
        DuxTextView duxTextView;
        DuxTextView duxTextView2;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        Context context = this.a.LIZ.getContext();
        DuxImageView duxImageView = null;
        if (context != null) {
            viewLJJJJL = AbstractC849680XEt.LJJJJL(context, viewGroup, HomeSideBarUiStyle.LIZ(), this.a.LIZIZ);
            if (viewLJJJJL != null) {
                recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJL, R.id.recycler_view);
            } else {
                recyclerView = null;
            }
            this.q = recyclerView;
            if (viewLJJJJL != null) {
                duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJL, R.id.rht);
            } else {
                duxTextView = null;
            }
            this.A = duxTextView;
            if (viewLJJJJL != null) {
                duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJL, R.id.aj3);
            } else {
                duxTextView2 = null;
            }
            this.B = duxTextView2;
            if (viewLJJJJL != null) {
                duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJL, R.id.a3__res_0x7f0a0b53);
            }
            this.C = duxImageView;
        } else {
            viewLJJJJL = null;
        }
        DuxTextView duxTextView3 = this.B;
        if (duxTextView3 != null) {
            ViewExtensionsKt.makeGone(duxTextView3);
        }
        DuxImageView duxImageView2 = this.C;
        if (duxImageView2 != null) {
            ViewExtensionsKt.makeGone(duxImageView2);
        }
        DuxTextView duxTextView4 = this.B;
        if (duxTextView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView4, new ACListenerS40S0100000_2(this, 3996));
        }
        DuxImageView duxImageView3 = this.C;
        if (duxImageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView3, new ACListenerS40S0100000_2(this, 3997));
        }
        DuxTextView duxTextView5 = this.A;
        if (duxTextView5 != null) {
            Object obj = this.a.LJ.get(MiPushMessage.KEY_TITLE);
            if (!(obj instanceof String) || (str = (String) obj) == null) {
                str = "稍后再看";
            }
            duxTextView5.setText(str);
        }
        RecyclerView recyclerView2 = this.q;
        if (recyclerView2 != null) {
            if (HomeSideBarUiStyle.LIZ()) {
                float f = 12;
                recyclerView2.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            } else {
                float f2 = 12;
                float f3 = 0;
                recyclerView2.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            Context contextRequireContext = this.a.LIZ.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            recyclerView2.setLayoutManager(new SideBarGridLayoutManager(contextRequireContext, this.x));
            if (recyclerView2.getItemDecorationCount() == 0) {
                recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.08kt
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        super.getItemOffsets(outRect, view, parent, state);
                        int childAdapterPosition = parent.getChildAdapterPosition(view);
                        int i = childAdapterPosition % this.a.x;
                        float fApplyDimension = TypedValue.applyDimension(1, HistoryNewStyleUtils.LIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                        int i2 = this.a.x;
                        float f4 = i2;
                        outRect.left = (int) ((i * fApplyDimension) / f4);
                        outRect.right = (int) (fApplyDimension - (((i + 1) * fApplyDimension) / f4));
                        if (childAdapterPosition / i2 > 0) {
                            outRect.top = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                    }
                });
            }
        }
        return viewLJJJJL;
    }
}
