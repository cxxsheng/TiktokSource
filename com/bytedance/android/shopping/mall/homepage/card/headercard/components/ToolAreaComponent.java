package com.bytedance.android.shopping.mall.homepage.card.headercard.components;

import X.AbstractC590900Mzl;
import X.C0N3S;
import X.C0N3T;
import X.C5643021u;
import X.C590830Mze;
import X.InterfaceC497900JXt;
import Y.ASListenerS7S0100000_14;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.card.event.ECJs2NativeEvent;
import com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.shopping.mall.homepage.card.headercard.components.ToolAreaComponent;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.HeaderCardData;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ToolVO;
import com.bytedance.android.shopping.mall.homepage.card.headercard.toolarea.FixedLinearLayoutManager;
import com.bytedance.android.shopping.mall.homepage.card.headercard.toolarea.ToolListAdapter;
import com.bytedance.android.shopping.mall.homepage.card.headercard.widget.RVIndicator;
import com.bytedance.android.ui.base.widget.round.BackgroundDrawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS143S1200000_14;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ToolAreaComponent extends AbstractC590900Mzl<HeaderCardData> implements InterfaceC497900JXt {
    public final RecyclerView LIZLLL;
    public final RVIndicator LJ;
    public final ToolListAdapter LJFF;
    public final ToolAreaComponent$refreshSubscriber$1 LJI;
    public C0N3T LJII;
    public final C0N3S LJIIIIZZ;

    @Override // X.InterfaceC586770Mt6
    public final String getName() {
        return "TOOL_AREA";
    }

    @Override // X.AbstractC590900Mzl
    public final void LIZLLL() {
        RecyclerView recyclerView = this.LIZLLL;
        if (recyclerView != null) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0N3R
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    HeaderCardData.ToolList toolList;
                    List<ToolVO> data;
                    try {
                        HeaderCardData headerCardData = (HeaderCardData) this.a.LIZJ;
                        if (headerCardData != null && (toolList = headerCardData.getToolList()) != null && (data = toolList.getData()) != null && !data.isEmpty()) {
                            ToolAreaComponent toolAreaComponent = this.a;
                            if (!toolAreaComponent.LIZ.h) {
                                toolAreaComponent.LJFF.notifyDataSetChanged();
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.com7.ToolAreaComponent$themeChanged$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                    }
                }
            });
        }
    }

    @Override // X.AbstractC590900Mzl
    public final void LIZJ() {
        ECEventCenter.unregisterJsEventSubscriber("ecom_mall_resource_scope_refresh", this.LJI);
        C0N3T c0n3t = this.LJII;
        if (c0n3t != null) {
            ECEventCenter.unregisterJsEventSubscriber("ec.mallActionOpenOrderDetailSwitchHighlight", c0n3t);
        }
        ECEventCenter.unregisterJsEventSubscriber("ecom_mall_mask_tool_highlight", this.LJIIIIZZ);
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [X.0N3T, com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber] */
    @Override // X.InterfaceC586770Mt6
    public final void onCreate() {
        FrameLayout.LayoutParams layoutParams;
        String str = this.LIZ.c;
        ECEventCenter.registerJsEventSubscriber$default("ecom_mall_resource_scope_refresh", this.LJI, str, 0L, null, 24, null);
        if (Intrinsics.areEqual(this.LIZ.b.LIZIZ.getGlobalProps().get("order_guide_highlight"), ProfileManager.VERSION)) {
            ?? r1 = new ECJsEventSubscriber() { // from class: X.0N3T
                @Override // com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber
                public void onReceiveJsEvent(ECJs2NativeEvent jsEvent) {
                    Boolean bool;
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    Map<String, Object> params = jsEvent.getParams();
                    Object obj = null;
                    if (params != null) {
                        obj = params.get("show");
                    }
                    if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
                        final ToolListAdapter toolListAdapter = this.LIZ.LJFF;
                        final boolean z = !bool.booleanValue();
                        toolListAdapter.getClass();
                        RecyclerView recyclerView = toolListAdapter.f;
                        if (recyclerView != null) {
                            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0N3V
                                public CallbackRunnable _d_p;
                                public final /* synthetic */ String b = "2";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    ToolVO item;
                                    String componentId;
                                    try {
                                        List<ToolVO> list = toolListAdapter.e;
                                        if (list != null) {
                                            String str2 = this.b;
                                            Iterator<ToolVO> it = list.iterator();
                                            int i = 0;
                                            while (true) {
                                                if (it.hasNext()) {
                                                    ToolVO next = it.next();
                                                    if (next != null) {
                                                        componentId = next.getComponentId();
                                                    } else {
                                                        componentId = null;
                                                    }
                                                    if (Intrinsics.areEqual(str2, componentId)) {
                                                        break;
                                                    } else {
                                                        i++;
                                                    }
                                                } else {
                                                    i = -1;
                                                    break;
                                                }
                                            }
                                            Integer numValueOf = Integer.valueOf(i);
                                            if (numValueOf != null && numValueOf.intValue() >= 0 && (item = toolListAdapter.getItem(numValueOf.intValue())) != null) {
                                                boolean z2 = z;
                                                ToolListAdapter toolListAdapter2 = toolListAdapter;
                                                ToolVO.Corner corner = item.getCorner();
                                                if (corner != null) {
                                                    corner.setCanShow(z2);
                                                }
                                                toolListAdapter2.notifyItemChanged(numValueOf.intValue());
                                            }
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.too11.ToolListAdapter$controlItemBadgeVisible$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                        EnsureManager.ensureNotReachHere(e);
                                    }
                                }
                            });
                        }
                    }
                }
            };
            this.LJII = r1;
            ECEventCenter.registerJsEventSubscriber$default("ec.mallActionOpenOrderDetailSwitchHighlight", r1, str, 0L, null, 24, null);
        }
        ECEventCenter.registerJsEventSubscriber$default("ecom_mall_mask_tool_highlight", this.LJIIIIZZ, str, 0L, null, 24, null);
        RVIndicator rVIndicator = this.LJ;
        if (rVIndicator != null) {
            ViewGroup.LayoutParams layoutParams2 = rVIndicator.getLayoutParams();
            ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
            Context context = this.LIZIZ;
            eCDensityUtil.getClass();
            layoutParams2.width = ECDensityUtil.LIZJ(25, context, true);
            rVIndicator.getLayoutParams().height = ECDensityUtil.LIZJ(2, this.LIZIZ, true);
            ViewGroup.LayoutParams layoutParams3 = rVIndicator.getLayoutParams();
            if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams3) != null) {
                layoutParams.bottomMargin = ECDensityUtil.LIZJ(5, this.LIZIZ, true);
            }
        }
        RecyclerView recyclerView = this.LIZLLL;
        if (recyclerView != null) {
            ECDensityUtil eCDensityUtil2 = ECDensityUtil.INSTANCE;
            Context context2 = this.LIZIZ;
            eCDensityUtil2.getClass();
            final int iLIZJ = ECDensityUtil.LIZJ(1, context2, true);
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(iLIZJ) { // from class: X.05Tv
                public final int a;

                {
                    this.a = iLIZJ;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    if (parent.getAdapter() != null && childAdapterPosition < r0.getItemCount() - 1) {
                        outRect.right = this.a;
                    }
                }
            });
            RVIndicator rVIndicator2 = this.LJ;
            if (rVIndicator2 != null) {
                recyclerView.addOnScrollListener(new ASListenerS7S0100000_14(rVIndicator2, 35));
            }
            ToolListAdapter toolListAdapter = this.LJFF;
            toolListAdapter.getClass();
            toolListAdapter.f = recyclerView;
            recyclerView.addOnScrollListener(toolListAdapter.i);
            recyclerView.setAdapter(this.LJFF);
            Context context3 = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            recyclerView.setLayoutManager(new FixedLinearLayoutManager(context3));
        }
    }

    @Override // X.InterfaceC497900JXt
    public final void LIZIZ(String componentID, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(componentID, "componentID");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ECHybridExtensionsKt.LIZIZ(new ALambdaS143S1200000_14(this, (ToolAreaComponent) componentID, (String) callback, (Function1<? super Boolean, Unit>) 17));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC586770Mt6
    public final void LIZ(HeaderCardData headerCardData, String itemId) {
        List<ToolVO> data;
        HeaderCardData.ToolList toolList;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.LIZJ = headerCardData;
        ToolListAdapter toolListAdapter = this.LJFF;
        ToolVO searchCart = null;
        if (headerCardData != 0 && (toolList = headerCardData.getToolList()) != null) {
            data = toolList.getData();
        } else {
            data = null;
            if (headerCardData != 0) {
            }
            toolListAdapter.LLLLL(data, searchCart);
        }
        searchCart = headerCardData.getSearchCart();
        toolListAdapter.LLLLL(data, searchCart);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.android.shopping.mall.homepage.card.headercard.components.ToolAreaComponent$refreshSubscriber$1] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0N3S] */
    public ToolAreaComponent(View cardView, C590830Mze mallContext) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        FrameLayout.LayoutParams layoutParams;
        super(cardView, mallContext);
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        Intrinsics.checkNotNullParameter(mallContext, "mallContext");
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cardView, R.id.vf7);
        if (recyclerView != null) {
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            BackgroundDrawable backgroundDrawable = new BackgroundDrawable(context, null, true);
            if (Intrinsics.areEqual(mallContext.d, "order_homepage")) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(recyclerView.getContext(), R.color.__res_0x7f0619d4);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(recyclerView.getContext(), R.color.__res_0x7f0619ed);
            }
            backgroundDrawable.setBgColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
            Context context2 = this.LIZIZ;
            eCDensityUtil.getClass();
            backgroundDrawable.setCornerRadius(ECDensityUtil.LIZJ(12, context2, true));
            backgroundDrawable.invalidate();
            recyclerView.setBackground(backgroundDrawable);
            ViewGroup.LayoutParams layoutParams2 = recyclerView.getLayoutParams();
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.bottomMargin = ECDensityUtil.LIZJ(8, this.LIZIZ, true);
            }
            recyclerView.setTag("header_tool");
        } else {
            recyclerView = null;
        }
        this.LIZLLL = recyclerView;
        this.LJ = (RVIndicator) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cardView, R.id.i8l);
        this.LJFF = new ToolListAdapter(mallContext);
        this.LJI = new ECJsEventSubscriber() { // from class: com.bytedance.android.shopping.mall.homepage.card.headercard.components.ToolAreaComponent$refreshSubscriber$1
            @Override // com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber
            public void onReceiveJsEvent(ECJs2NativeEvent jsEvent) {
                Object obj;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = "";
                Map<String, Object> params = jsEvent.getParams();
                if (params != null) {
                    obj = params.get("tool_list");
                } else {
                    obj = null;
                }
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                C5643021u.LIZIZ(new ALambdaS288S0300000_14(obj, objectRef, (Ref.ObjectRef<String>) objectRef2, (Ref.ObjectRef<List<ToolVO>>) 20));
                ECHybridExtensionsKt.LIZIZ(new ALambdaS539S0200000_14(objectRef2, (Ref.ObjectRef<List<ToolVO>>) this.LIZ, (ToolAreaComponent) 74));
            }
        };
        this.LJIIIIZZ = new ECJsEventSubscriber() { // from class: X.0N3S
            @Override // com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber
            public void onReceiveJsEvent(ECJs2NativeEvent jsEvent) {
                Boolean bool;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                Map<String, Object> params = jsEvent.getParams();
                Object obj = null;
                if (params != null) {
                    obj = params.get("show");
                }
                if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
                    final ToolListAdapter toolListAdapter = this.LIZ.LJFF;
                    final boolean z = !bool.booleanValue();
                    RecyclerView recyclerView2 = toolListAdapter.f;
                    if (recyclerView2 != null) {
                        TimonTransmit.android_view_View_post(recyclerView2, new Runnable() { // from class: X.0N3U
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ToolVO.Corner corner;
                                try {
                                    List<ToolVO> list = toolListAdapter.e;
                                    if (list != null) {
                                        boolean z2 = z;
                                        for (ToolVO toolVO : list) {
                                            if (toolVO != null && (corner = toolVO.getCorner()) != null) {
                                                corner.setCanShow(z2);
                                            }
                                        }
                                    }
                                    toolListAdapter.notifyDataSetChanged();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.too11.ToolListAdapter$controlAllBadgeVisible$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    EnsureManager.ensureNotReachHere(e);
                                }
                            }
                        });
                    }
                }
            }
        };
    }
}
