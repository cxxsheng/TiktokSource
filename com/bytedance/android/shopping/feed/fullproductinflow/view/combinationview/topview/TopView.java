package com.bytedance.android.shopping.feed.fullproductinflow.view.combinationview.topview;

import X.C0D93;
import X.C0DG9;
import X.C0DGC;
import X.C0DGG;
import X.C0XNL;
import X.C2162908Sq;
import X.C339620DCz;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.fullproductinflow.viewmodel.ProductCardViewModel;
import com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TopView extends FrameLayout {
    public final FrameLayout a;
    public C339620DCz b;

    public final void LIZ() {
        boolean z;
        ProductCardViewModel productCardViewModel;
        String str;
        String productId;
        String currentPromotionId;
        AnchorV3PromotionRequestParam requestParam;
        FrameLayout frameLayout = this.a;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        FrameLayout frameLayout2 = this.a;
        if (frameLayout2 != null) {
            Context context = frameLayout2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final C0DG9 c0dg9 = new C0DG9(context);
            C339620DCz c339620DCz = this.b;
            if (c339620DCz != null) {
                c0dg9.f = c339620DCz;
                List<C0DGG> listLJI = c339620DCz.LJI();
                c0dg9.g = listLJI;
                if (listLJI != null && !listLJI.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    C339620DCz c339620DCz2 = c0dg9.f;
                    if (c339620DCz2 != null && c339620DCz2.LJIIZILJ) {
                        LinearLayout linearLayout = c0dg9.a;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(8);
                        }
                        LinearLayout linearLayout2 = c0dg9.e;
                        if (linearLayout2 != null) {
                            linearLayout2.setVisibility(8);
                        }
                    } else {
                        LinearLayout linearLayout3 = c0dg9.a;
                        if (linearLayout3 != null) {
                            linearLayout3.setVisibility(8);
                        }
                        LinearLayout linearLayout4 = c0dg9.e;
                        if (linearLayout4 != null) {
                            linearLayout4.setVisibility(0);
                        }
                    }
                } else {
                    LinearLayout linearLayout5 = c0dg9.a;
                    if (linearLayout5 != null) {
                        linearLayout5.setVisibility(0);
                    }
                    LinearLayout linearLayout6 = c0dg9.e;
                    if (linearLayout6 != null) {
                        linearLayout6.setVisibility(0);
                    }
                    C339620DCz c339620DCz3 = c0dg9.f;
                    if (c339620DCz3 != null && c339620DCz3.LJIIZILJ) {
                        TextView textView = c0dg9.c;
                        if (textView != null) {
                            textView.setVisibility(8);
                        }
                        ImageView imageView = c0dg9.d;
                        if (imageView != null) {
                            imageView.setVisibility(8);
                        }
                    }
                    ECViewFlipper eCViewFlipper = c0dg9.b;
                    if (eCViewFlipper != null) {
                        eCViewFlipper.setInfinity(true);
                        eCViewFlipper.setNeedKeepLastView(false);
                    }
                    ECViewFlipper eCViewFlipper2 = c0dg9.b;
                    if (eCViewFlipper2 != null) {
                        eCViewFlipper2.setViewFlipperAdapter(new ECViewFlipper.ECViewFlipperAdapter() { // from class: X.0DGA
                            @Override // com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper.ECViewFlipperAdapter
                            public final int getFlipperItemCount() {
                                List<C0DGG> list = c0dg9.g;
                                if (list != null) {
                                    return list.size();
                                }
                                return 0;
                            }

                            @Override // com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper.ECViewFlipperAdapter
                            public final ECViewFlipper.ECViewFlipperHolder onCreateViewFlipperHolder(ViewGroup parent, int i) {
                                Intrinsics.checkNotNullParameter(parent, "parent");
                                return new ECViewFlipper.ECViewFlipperHolder(new TextView(c0dg9.getContext()));
                            }

                            @Override // com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper.ECViewFlipperAdapter
                            public final void onBindViewFlipperHolder(ECViewFlipper.ECViewFlipperHolder holder, int i) {
                                C0DGG c0dgg;
                                TextView textView2;
                                Intrinsics.checkNotNullParameter(holder, "holder");
                                List<C0DGG> list = c0dg9.g;
                                if (list != null && (c0dgg = (C0DGG) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null) {
                                    View view = holder.itemView;
                                    if ((view instanceof TextView) && (textView2 = (TextView) view) != null) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(c0dgg.LIZIZ());
                                        sb.append(' ');
                                        sb.append(c0dgg.LIZ());
                                        textView2.setText(StringBuilderCache.release(sb));
                                        textView2.setTextColor(-1);
                                        textView2.setGravity(16);
                                        textView2.setTextSize(1, 13.0f);
                                        textView2.setSingleLine();
                                        textView2.setIncludeFontPadding(false);
                                    }
                                }
                            }
                        });
                    }
                    FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
                    Context context2 = c0dg9.getContext();
                    C339620DCz c339620DCz4 = c0dg9.f;
                    feedProductEventTracker.getClass();
                    if (context2 != null && c339620DCz4 != null && (productCardViewModel = c339620DCz4.LJIJI) != null) {
                        if (c339620DCz4.LJIJ == 0) {
                            str = "immersive_product_flow_first_page";
                        } else {
                            str = "immersive_product_flow_guess_page";
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("inflow_scrolling_info_");
                        sb.append(c339620DCz4.LJIJ);
                        String uniqueKey = StringBuilderCache.release(sb);
                        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                        if (productCardViewModel.LJIILLIIL.add(uniqueKey)) {
                            C0DGC c0dgc = new C0DGC();
                            AnchorV3Param anchorV3ParamLIZ = productCardViewModel.LIZ();
                            String itemId = null;
                            if (anchorV3ParamLIZ != null) {
                                productId = anchorV3ParamLIZ.getProductId();
                            } else {
                                productId = null;
                            }
                            c0dgc.b = productId;
                            AnchorV3Param anchorV3ParamLIZ2 = productCardViewModel.LIZ();
                            if (anchorV3ParamLIZ2 != null) {
                                currentPromotionId = anchorV3ParamLIZ2.getCurrentPromotionId();
                            } else {
                                currentPromotionId = null;
                            }
                            c0dgc.c = currentPromotionId;
                            c0dgc.a = str;
                            AnchorV3Param anchorV3ParamLIZ3 = productCardViewModel.LIZ();
                            if (anchorV3ParamLIZ3 != null && (requestParam = anchorV3ParamLIZ3.getRequestParam()) != null) {
                                itemId = requestParam.getItemId();
                            }
                            c0dgc.d = itemId;
                            c0dgc.e = Integer.valueOf(c339620DCz4.LJIJ);
                            C0D93.LIZJ(c0dgc, context2, CollectionsKt__CollectionsJVMKt.listOf("product_id"));
                        }
                    }
                }
            }
            frameLayout2.addView(c0dg9);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.ful.v.combinationview.top.TopView", "com_bytedance_android_shopping_feed_fullproductinflow_view_combinationview_topview_TopView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C2162908Sq.LIZ(context, R.layout.__res_0x7f0d0df4, this, true);
        this.a = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lnf);
    }
}
