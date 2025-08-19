package com.ss.android.ugc.aweme.discover.discuss.card;

import X.C0Z4F;
import X.C0Z4G;
import X.C0ZEZ;
import X.C0ZFA;
import X.C1363440lTX;
import X.C897750Z3q;
import X.C898070Z4w;
import X.InterfaceC10860046l;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.alibaba.android.vlayout.LayoutHelper;
import com.alibaba.android.vlayout.layout.StickyLayoutHelper;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.discuss.model.DiscussFilterModel;
import com.ss.android.ugc.aweme.discover.discuss.module.DiscussFilterModule;
import com.ss.android.ugc.aweme.discover.mob.MobUtilsKt;
import com.ss.android.ugc.aweme.discover.model.EntityPaths;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.scrollcontroller.SearchScrollViewController;
import com.ss.android.ugc.aweme.xsearch.base.list.InterceptableRecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import com.ss.ugc.aweme.DcmInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class DiscussFilterCard extends SearchCommonCard<DiscussFilterModel> implements C0ZFA {
    public final C0Z4F A;
    public final View B;
    public final InterceptableRecyclerView C;
    public final Lazy D;
    public final Lazy E;
    public boolean F;
    public int G;
    public final ViewGroup z;

    @Override // com.ss.ugc.android.cachalot.api.IContainerGetter
    public final Object getContainer() {
        return this;
    }

    @Override // X.C0ZFA
    public final void onScrollStateChanged(int i) {
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard
    public final View LJJLIIJ() {
        View rootView = this.B;
        Intrinsics.checkNotNullExpressionValue(rootView, "rootView");
        return rootView;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0ZEZ.LIZIZ(getContext(), this);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, X.AbstractC887460Ykv, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onViewRecycled() {
        super.onViewRecycled();
        ((SearchScrollViewController) this.E.getValue()).o = 0;
    }

    public final void LJLJJL() {
        LayoutHelper layoutHelperLJIIIZ = FlatFeedModelToListHelperKt.LJIIIZ(getModel());
        if (layoutHelperLJIIIZ instanceof StickyLayoutHelper) {
            StickyLayoutHelper stickyLayoutHelper = (StickyLayoutHelper) layoutHelperLJIIIZ;
            stickyLayoutHelper.setOffset(-this.z.getPaddingTop());
            stickyLayoutHelper.setStickyListener(new StickyLayoutHelper.StickyListener() { // from class: X.0Z46
                @Override // com.alibaba.android.vlayout.layout.StickyLayoutHelper.StickyListener
                public final void onSticky(int i, View view) {
                    this.LIZ.LJLJL();
                }

                @Override // com.alibaba.android.vlayout.layout.StickyLayoutHelper.StickyListener
                public final void onUnSticky(int i, View view) {
                    this.LIZ.LJLJL();
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJLJL() {
        int iComputeVerticalScrollOffset;
        boolean z;
        List<C0Z4G> listLJJLIIIJLLLLLLLZ;
        final int size;
        RecyclerViewAbstract recyclerViewAbstractE;
        CachalotFeedViewModule cachalotFeedViewModule = this.n;
        if (cachalotFeedViewModule != null && (recyclerViewAbstractE = cachalotFeedViewModule.e()) != null) {
            iComputeVerticalScrollOffset = ((C897750Z3q) recyclerViewAbstractE).computeVerticalScrollOffset();
        } else {
            iComputeVerticalScrollOffset = 0;
        }
        if (getCardLocationHelper().getCardTop() <= 0 && iComputeVerticalScrollOffset > 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.F != z) {
            this.F = z;
            LJLJJLL(z);
            DiscussFilterModel discussFilterModel = (DiscussFilterModel) this.r;
            if (discussFilterModel != null && (listLJJLIIIJLLLLLLLZ = discussFilterModel.LJJLIIIJLLLLLLLZ()) != null && (size = listLJJLIIIJLLLLLLLZ.size()) > 0) {
                TimonTransmit.android_view_View_post(this.C, new Runnable() { // from class: X.0Z45
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.A.notifyItemRangeChanged(0, size);
                    }
                });
            }
        }
        if (z) {
            ((SearchScrollViewController) this.E.getValue()).o = -1000;
        } else {
            ((SearchScrollViewController) this.E.getValue()).o = 1000;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onAttachedToWindow() {
        String str;
        String str2;
        Integer numValueOf;
        String str3;
        String str4;
        DcmInfo dcmInfo;
        List<C0Z4G> listLJJLIIIJLLLLLLLZ;
        super.onAttachedToWindow();
        C0ZEZ.LIZIZ(getContext(), this);
        C0ZEZ.LIZ(getContext(), this);
        LJLJJL();
        SearchResultShowMobEvent searchResultShowMobEvent = new SearchResultShowMobEvent(this.q);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(LJJLJ().LIZIZ);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        searchResultShowMobEvent.LJJIIZ(btmSDK.createReportParams("a1128.b22337.c57022.d0", pageFinderVia));
        ItemMobParam itemMobParam = this.q;
        String strJoinToString$default = null;
        if (itemMobParam != null) {
            str = itemMobParam.LJII;
        } else {
            str = null;
        }
        searchResultShowMobEvent.LJJIJIIJI(str);
        ItemMobParam itemMobParam2 = this.q;
        if (itemMobParam2 != null) {
            str2 = itemMobParam2.LJIILLIIL;
        } else {
            str2 = null;
        }
        searchResultShowMobEvent.LJJLIIIJL(str2);
        ItemMobParam itemMobParam3 = this.q;
        if (itemMobParam3 != null) {
            numValueOf = Integer.valueOf(itemMobParam3.LJIIZILJ);
        } else {
            numValueOf = null;
        }
        searchResultShowMobEvent.LJJLIIJ(numValueOf);
        ItemMobParam itemMobParam4 = this.q;
        if (itemMobParam4 != null) {
            str3 = itemMobParam4.LJIIL;
        } else {
            str3 = null;
        }
        searchResultShowMobEvent.LJJLL(str3);
        ItemMobParam itemMobParam5 = this.q;
        if (itemMobParam5 != null) {
            str4 = itemMobParam5.LJFF;
        } else {
            str4 = null;
        }
        searchResultShowMobEvent.LJJZ(str4);
        ItemMobParam itemMobParam6 = this.q;
        if (itemMobParam6 != null) {
            dcmInfo = itemMobParam6.LJJZZIII;
        } else {
            dcmInfo = null;
        }
        searchResultShowMobEvent.LJJIJ(dcmInfo, false);
        DiscussFilterModel discussFilterModel = (DiscussFilterModel) this.r;
        if (discussFilterModel != null && (listLJJLIIIJLLLLLLLZ = discussFilterModel.LJJLIIIJLLLLLLLZ()) != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listLJJLIIIJLLLLLLLZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS379S0000000_21.get$arr$(24), 30, null);
        }
        searchResultShowMobEvent.LJJI("tab_list", strJoinToString$default);
        searchResultShowMobEvent.post();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJLJJLL(boolean z) {
        if (z) {
            this.C.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.B.getContext(), R.color.BGPrimary));
            return;
        }
        DiscussFilterModel discussFilterModel = (DiscussFilterModel) this.r;
        if (discussFilterModel == null) {
            return;
        }
        this.C.setBackgroundColor(discussFilterModel.LJJLIIIJLJLI(getContext().LIZJ, AFLambdaS379S0000000_21.get$arr$(25)));
    }

    @Override // X.C0ZFA
    public final void LIZIZ(int i, int i2) {
        LJLJJL();
        if (i2 == 0) {
            return;
        }
        LJLJL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscussFilterCard(ViewGroup parent, CachalotContext context) throws Throwable {
        super(parent, context);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
        this.z = parent;
        C0Z4F c0z4f = new C0Z4F(this);
        this.A = c0z4f;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context.LIZJ), R.layout.__res_0x7f0d2fa5, parent, false);
        this.B = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        final InterceptableRecyclerView interceptableRecyclerView = (InterceptableRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.container);
        interceptableRecyclerView.setLayoutManager(new LinearLayoutManager(interceptableRecyclerView.getContext(), 0, false));
        interceptableRecyclerView.setHasFixedSize(true);
        interceptableRecyclerView.setAdapter(c0z4f);
        interceptableRecyclerView.setItemAnimator(null);
        interceptableRecyclerView.setEdgeEffectFactory(new C1363440lTX());
        interceptableRecyclerView.setOnDispatchTouchEventListener(new InterfaceC10860046l() { // from class: X.0YhK
            @Override // X.InterfaceC10860046l
            public final void onDispatchTouchEvent(MotionEvent event) {
                C1363440lTX c1363440lTX;
                Intrinsics.checkNotNullParameter(event, "event");
                RecyclerView.EdgeEffectFactory edgeEffectFactory = interceptableRecyclerView.getEdgeEffectFactory();
                if ((edgeEffectFactory instanceof C1363440lTX) && (c1363440lTX = (C1363440lTX) edgeEffectFactory) != null) {
                    InterceptableRecyclerView interceptableRecyclerView2 = interceptableRecyclerView;
                    Intrinsics.checkNotNull(interceptableRecyclerView2);
                    c1363440lTX.onTouchEvent(interceptableRecyclerView2, event);
                }
            }
        });
        interceptableRecyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Rr
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent2, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent2, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent2.getChildAdapterPosition(view) > 0) {
                    outRect.left = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            }
        });
        this.C = interceptableRecyclerView;
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 295));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 296));
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindData(Object obj, JSONObject jSONObject) {
        int iIntValue;
        List<C0Z4G> listEmptyList;
        Map<String, String> serverLogData;
        String str;
        Map<String, Object> dcmExtra;
        C0Z4G value;
        List<C0Z4G> listLJJLIIIJLLLLLLLZ;
        Integer numValueOf;
        DiscussFilterModel discussFilterModel = (DiscussFilterModel) obj;
        DiscussFilterModule discussFilterModule = (DiscussFilterModule) this.D.getValue();
        DcmInfo dcmInfo = null;
        if (discussFilterModule != null && (value = discussFilterModule.g.getValue()) != null && discussFilterModel != null && (listLJJLIIIJLLLLLLLZ = discussFilterModel.LJJLIIIJLLLLLLLZ()) != null && (numValueOf = Integer.valueOf(listLJJLIIIJLLLLLLLZ.indexOf(value))) != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 0;
        }
        if (this.G != iIntValue) {
            this.G = iIntValue;
        }
        this.C.scrollToPosition(iIntValue);
        ItemMobParam itemMobParamLIZIZ = MobUtilsKt.LIZIZ(getContext(), getBindPosition(), jSONObject, getModel().getLogPbBean());
        if (itemMobParamLIZIZ.LJJZZIII == null) {
            EntityPaths.Companion companion = EntityPaths.Companion;
            if (discussFilterModel != null) {
                serverLogData = discussFilterModel.getServerLogData();
            } else {
                serverLogData = null;
            }
            companion.getClass();
            if (serverLogData != null && (str = serverLogData.get("entity_paths")) != null) {
                try {
                    Object objFromJson = C898070Z4w.LIZ.fromJson(str, EntityPaths.class);
                    DcmInfo dcmInfo2 = ((EntityPaths) objFromJson).getDcmInfo();
                    if (dcmInfo2 != null && (dcmExtra = dcmInfo2.getDcmExtra()) != null) {
                        FormatExtensionKtKt.LIZ(dcmExtra);
                    }
                    EntityPaths entityPaths = (EntityPaths) objFromJson;
                    if (entityPaths != null) {
                        dcmInfo = entityPaths.getDcmInfo();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mo.ent73", "f", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            itemMobParamLIZIZ.LJJZZIII = dcmInfo;
        }
        this.q = itemMobParamLIZIZ;
        LJLJL();
        if (discussFilterModel == null || (listEmptyList = discussFilterModel.LJJLIIIJLLLLLLLZ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            this.B.setVisibility(8);
        } else {
            this.B.setVisibility(0);
            C0Z4F c0z4f = this.A;
            c0z4f.getClass();
            c0z4f.a = listEmptyList;
            c0z4f.notifyDataSetChanged();
        }
        LJLJJLL(this.F);
    }
}
