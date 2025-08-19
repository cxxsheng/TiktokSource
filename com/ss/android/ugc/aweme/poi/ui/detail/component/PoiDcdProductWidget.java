package com.ss.android.ugc.aweme.poi.ui.detail.component;

import X.C0XNL;
import X.C1111404Gf;
import X.C207613165w;
import X.C207614165x;
import X.InterfaceC1220630hlC;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS9S1300000_42;
import Y.ASListenerS14S0200000_42;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.alading.ScrollToOpenLayout;
import com.ss.android.ugc.aweme.poi.bean.PoiDcdProductItem;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiProduct;
import com.ss.android.ugc.aweme.poi.model.PoiProductInfo;
import com.ss.android.ugc.aweme.poi.model.PoiSpu;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiDcdProductWidget extends LinearLayout implements InterfaceC1220630hlC {
    public Map<Integer, View> a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public int g;
    public PoiDcdProductItem h;
    public PoiBundle i;

    private final TextView getMAllProduct() {
        return (TextView) this.c.getValue();
    }

    private final View getMAllProductContainer() {
        return (View) this.d.getValue();
    }

    private final ImageView getMArrow() {
        return (ImageView) this.f.getValue();
    }

    private final RecyclerView getMProductList() {
        return (RecyclerView) this.e.getValue();
    }

    private final DmtTextView getMTitle() {
        return (DmtTextView) this.b.getValue();
    }

    @Override // X.InterfaceC1220630hlC
    public final void LJII() {
        if (this.h != null) {
            LIZJ("slide_left");
        }
    }

    private final int getSize() {
        PoiProductInfo poiProductInfo;
        List<PoiProduct> list;
        PoiDcdProductItem poiDcdProductItem = this.h;
        if (poiDcdProductItem != null && (poiProductInfo = poiDcdProductItem.productInfo) != null && (list = poiProductInfo.products) != null) {
            return list.size();
        }
        return 0;
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.de.com3.PoiDcdProductWidget", "com_ss_android_ugc_aweme_poi_ui_detail_component_PoiDcdProductWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(String str) {
        PoiDcdProductItem poiDcdProductItem;
        PoiProductInfo poiProductInfo;
        String str2;
        Integer schemaType;
        String str3;
        String str4;
        PoiProductInfo poiProductInfo2;
        PoiBundle poiBundle = this.i;
        if (poiBundle != null && (poiDcdProductItem = this.h) != null && (poiProductInfo = poiDcdProductItem.productInfo) != null && !poiProductInfo.isMoreUrlEmpty()) {
            String str5 = "live";
            if (poiBundle.isFromLive) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("page_type", "half_screen");
                eventMapBuilderNewBuilder.appendParam("anchor_id", poiBundle.anchorId);
                eventMapBuilderNewBuilder.appendParam("room_id", poiBundle.roomId);
                PoiDcdProductItem poiDcdProductItem2 = this.h;
                if (poiDcdProductItem2 == null || (poiProductInfo2 = poiDcdProductItem2.productInfo) == null || (str3 = poiProductInfo2.supplierId) == null) {
                    str3 = "";
                }
                eventMapBuilderNewBuilder.appendParam("supplier_id", str3);
                eventMapBuilderNewBuilder.appendParam("enter_from", "live");
                eventMapBuilderNewBuilder.appendParam("enter_method", str);
                eventMapBuilderNewBuilder.appendParam("poi_id", poiBundle.poiId);
                eventMapBuilderNewBuilder.appendParam("content_type", "home_stay");
                PoiBundle poiBundle2 = this.i;
                if (poiBundle2 != null) {
                    str4 = poiBundle2.awemeid;
                } else {
                    str4 = null;
                }
                eventMapBuilderNewBuilder.appendParam("video_id", str4);
                C207613165w.LIZLLL(poiBundle, "project_click_more", eventMapBuilderNewBuilder);
            } else {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_from", "poi_page");
                eventMapBuilderNewBuilder2.appendParam("enter_method", str);
                PoiDcdProductItem poiDcdProductItem3 = this.h;
                Intrinsics.checkNotNull(poiDcdProductItem3);
                eventMapBuilderNewBuilder2.appendParam("poi_id", poiDcdProductItem3.poiId);
                PoiDcdProductItem poiDcdProductItem4 = this.h;
                Intrinsics.checkNotNull(poiDcdProductItem4);
                eventMapBuilderNewBuilder2.appendParam("content_type", poiDcdProductItem4.getSpSource());
                PoiBundle poiBundle3 = this.i;
                if (poiBundle3 != null) {
                    str2 = poiBundle3.awemeid;
                } else {
                    str2 = null;
                }
                eventMapBuilderNewBuilder2.appendParam("video_id", str2);
                C207613165w.LIZLLL(poiBundle, "project_click_more", eventMapBuilderNewBuilder2);
            }
            if (!poiBundle.isFromLive) {
                str5 = "poi_page";
            }
            Context context = getContext();
            PoiSpu poiSpu = poiProductInfo.moreStruct;
            if (poiSpu != null) {
                schemaType = poiSpu.getSchemaType();
            } else {
                schemaType = null;
            }
            C207614165x.LIZIZ(context, schemaType, poiProductInfo.getMoreUrl(), str5, "click_more");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiDcdProductWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2929, this);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 492));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 488));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 489));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 491));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 490));
    }

    public static void LIZIZ(PoiDcdProductWidget poiDcdProductWidget, PoiDcdProductItem poiDcdProductItem, final PoiBundle poiBundle) {
        if (poiDcdProductWidget.h == null) {
            poiDcdProductWidget.i = poiBundle;
            poiDcdProductWidget.h = poiDcdProductItem;
            final PoiProductInfo poiProductInfo = poiDcdProductItem.productInfo;
            if (poiProductInfo != null) {
                poiDcdProductWidget.getMTitle().setText(poiProductInfo.title);
                poiDcdProductWidget.getMAllProduct().setText(poiProductInfo.getMoreTitle());
                DmtTextView mTitle = poiDcdProductWidget.getMTitle();
                if (mTitle != null) {
                    C1111404Gf.LIZ(mTitle, 13.0f);
                }
                if (!CollectionUtils.isEmpty(poiProductInfo.products)) {
                    boolean z = !poiProductInfo.isMoreUrlEmpty();
                    int size = poiProductInfo.getSize();
                    if (z && size >= 5) {
                        ((ScrollToOpenLayout) poiDcdProductWidget.LIZ(R.id.wy__res_0x7f0a9619)).setOnScrollToEndListener(poiDcdProductWidget);
                        ((TextView) poiDcdProductWidget.LIZ(R.id._0ae_res_0x7f0aab74)).setText(poiDcdProductWidget.getContext().getString(R.string.__res_0x7f112fea));
                    } else {
                        ((ScrollToOpenLayout) poiDcdProductWidget.LIZ(R.id.wy__res_0x7f0a9619)).setOnScrollToEndListener(null);
                        ((TextView) poiDcdProductWidget.LIZ(R.id._0ae_res_0x7f0aab74)).setText(poiDcdProductWidget.getContext().getString(R.string.__res_0x7f11631a));
                    }
                    final boolean z2 = false;
                    RecyclerView.Adapter adapter = new RecyclerView.Adapter(poiProductInfo, poiBundle, z2) { // from class: X.15z4
                        public final PoiProductInfo a;
                        public final List<PoiProduct> b;
                        public final PoiBundle c;
                        public final boolean d;

                        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                        public final int getItemCount() {
                            return this.b.size();
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
                            int i2;
                            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
                            if (this.a.isDcd()) {
                                i2 = R.layout.__res_0x7f0d2937;
                            } else {
                                i2 = R.layout.__res_0x7f0d2938;
                            }
                            return new C20740415z5(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i2, viewGroup, false));
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                            String title;
                            if (viewHolder instanceof C20740415z5) {
                                final C20740415z5 c20740415z5 = (C20740415z5) viewHolder;
                                final PoiProduct poiProduct = this.b.get(i);
                                PoiProductInfo poiProductInfo2 = this.a;
                                final String str = poiProductInfo2.supplierSource;
                                final PoiBundle poiBundle2 = this.c;
                                final String str2 = poiProductInfo2.supplierId;
                                boolean z3 = this.d;
                                c20740415z5.getClass();
                                if (poiProduct != null) {
                                    if (z3) {
                                        c20740415z5.a.setBackgroundResource(R.drawable.__res_0x7f084c97);
                                        c20740415z5.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c20740415z5.itemView.getContext().getResources(), R.color.TextReverse));
                                        c20740415z5.f.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c20740415z5.itemView.getContext().getResources(), R.color.ConstTextInverse));
                                    }
                                    UrlModel urlModel = poiProduct.imageUrl;
                                    if (urlModel != null) {
                                        FrescoHelper.LJIIJJI(urlModel, c20740415z5.b);
                                    }
                                    c20740415z5.c.setText(poiProduct.name);
                                    c20740415z5.d.setText(poiProduct.price);
                                    if (!TextUtils.isEmpty(poiProduct.onSale)) {
                                        c20740415z5.e.setVisibility(0);
                                        c20740415z5.e.setText(poiProduct.onSale);
                                    } else {
                                        c20740415z5.e.setVisibility(4);
                                    }
                                    TextView textView = c20740415z5.f;
                                    PoiSpu poiSpu = poiProduct.buttonInfo;
                                    if (poiSpu != null) {
                                        title = poiSpu.getTitle();
                                    } else {
                                        title = "";
                                    }
                                    textView.setText(title);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c20740415z5.f, new View.OnClickListener() { // from class: X.15z2
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            String str3;
                                            C20740415z5 c20740415z52 = c20740415z5;
                                            PoiProduct poiProduct2 = poiProduct;
                                            PoiBundle poiBundle3 = poiBundle2;
                                            String str4 = str2;
                                            String str5 = str;
                                            c20740415z52.getClass();
                                            PoiSpu poiSpu2 = poiProduct2.buttonInfo;
                                            if (poiSpu2 != null && !TextUtils.isEmpty(poiSpu2.getUrl())) {
                                                if (poiBundle3.isFromLive) {
                                                    str3 = "live";
                                                } else {
                                                    str3 = "poi_page";
                                                }
                                                C207614165x.LIZIZ(c20740415z52.itemView.getContext(), poiProduct2.buttonInfo.getSchemaType(), poiProduct2.buttonInfo.getUrl(), str3, "click_button");
                                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                                eventMapBuilderNewBuilder.appendParam("product_id", poiProduct2.extId);
                                                eventMapBuilderNewBuilder.appendParam("poi_id", poiBundle3.poiId);
                                                eventMapBuilderNewBuilder.appendParam("video_id", poiBundle3.awemeid);
                                                C20740415z5.h2(poiProduct2, eventMapBuilderNewBuilder);
                                                if (poiBundle3.isFromLive) {
                                                    eventMapBuilderNewBuilder.appendParam("page_type", "half_screen");
                                                    eventMapBuilderNewBuilder.appendParam("anchor_id", poiBundle3.anchorId);
                                                    eventMapBuilderNewBuilder.appendParam("room_id", poiBundle3.roomId);
                                                    eventMapBuilderNewBuilder.appendParam("supplier_id", str4);
                                                    eventMapBuilderNewBuilder.appendParam("enter_from", "live");
                                                    eventMapBuilderNewBuilder.appendParam("content_type", "home_stay");
                                                } else {
                                                    eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
                                                    eventMapBuilderNewBuilder.appendParam("content_type", str5);
                                                }
                                                C207613165w.LIZLLL(poiBundle3, "project_click_price", eventMapBuilderNewBuilder);
                                            }
                                        }
                                    });
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c20740415z5.itemView, new ACListenerS9S1300000_42(c20740415z5, poiProduct, poiBundle2, str, 1));
                                }
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("product_id", poiProduct.extId);
                                eventMapBuilderNewBuilder.appendParam("poi_id", this.c.poiId);
                                eventMapBuilderNewBuilder.appendParam("video_id", this.c.awemeid);
                                C20740415z5.h2(poiProduct, eventMapBuilderNewBuilder);
                                if (this.c.isFromLive) {
                                    eventMapBuilderNewBuilder.appendParam("page_type", "half_screen");
                                    eventMapBuilderNewBuilder.appendParam("anchor_id", this.c.anchorId);
                                    eventMapBuilderNewBuilder.appendParam("room_id", this.c.roomId);
                                    eventMapBuilderNewBuilder.appendParam("supplier_id", this.a.supplierId);
                                    eventMapBuilderNewBuilder.appendParam("enter_from", "live");
                                    eventMapBuilderNewBuilder.appendParam("content_type", "home_stay");
                                } else {
                                    eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
                                    eventMapBuilderNewBuilder.appendParam("content_type", this.a.supplierSource);
                                }
                                C207613165w.LIZLLL(this.c, "project_card_show", eventMapBuilderNewBuilder);
                            }
                        }

                        {
                            this.a = poiProductInfo;
                            this.b = poiProductInfo.products;
                            this.c = poiBundle;
                            this.d = z2;
                        }
                    };
                    WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(poiDcdProductWidget.getContext());
                    wrapLinearLayoutManager.setOrientation(0);
                    poiDcdProductWidget.getMProductList().addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05TJ
                        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                        public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                            Intrinsics.checkNotNullParameter(outRect, "outRect");
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            Intrinsics.checkNotNullParameter(state, "state");
                            super.getItemOffsets(outRect, view, parent, state);
                            outRect.right = (int) UIUtils.dip2Px(parent.getContext(), 6.0f);
                        }
                    });
                    poiDcdProductWidget.getMProductList().addOnScrollListener(new ASListenerS14S0200000_42(poiDcdProductWidget, poiBundle, 11));
                    poiDcdProductWidget.getMProductList().setLayoutManager(wrapLinearLayoutManager);
                    poiDcdProductWidget.getMProductList().setAdapter(adapter);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(poiDcdProductWidget.getMAllProductContainer(), new ACListenerS40S0100000_2(poiDcdProductWidget, 3427));
            }
        }
    }
}
