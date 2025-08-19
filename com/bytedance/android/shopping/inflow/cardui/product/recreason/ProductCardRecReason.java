package com.bytedance.android.shopping.inflow.cardui.product.recreason;

import X.C0BPC;
import X.C0BPH;
import X.C0D3G;
import X.C0XNL;
import X.C1068903zw;
import X.C10700040h;
import X.C2163008Sr;
import X.C326690Cka;
import X.C326700Ckb;
import X.C337290D4a;
import X.C338650D9g;
import X.C338680D9j;
import X.C357840Dtj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.model.response.anchorv3.ProductLeaderBoardEntryStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionBigSaleStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductAuthorEntriesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBannerStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCouponsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductServiceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ProductCardRecReason extends FrameLayout {
    public C0BPH<TextView> a;
    public C0BPH<C1068903zw> b;
    public final LinearLayout c;
    public final FrameLayout d;
    public final LinearLayout.LayoutParams e;
    public final LinearLayout.LayoutParams f;
    public final FrameLayout.LayoutParams g;
    public boolean h;
    public boolean i;

    public final C0BPH<C1068903zw> getRecCouponRecycler() {
        return this.b;
    }

    public final C0BPH<TextView> getRecTextRecycler() {
        return this.a;
    }

    public final boolean getShowRecReason() {
        return this.h;
    }

    public final boolean getShowServiceRight() {
        return this.i;
    }

    public final void setRecCouponRecycler(C0BPH<C1068903zw> c0bph) {
        this.b = c0bph;
    }

    public final void setRecTextRecycler(C0BPH<TextView> c0bph) {
        this.a = c0bph;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.cardui.pro14.recreason.ProductCardRecReason", "com_bytedance_android_shopping_inflow_cardui_product_recreason_ProductCardRecReason_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r1v15, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0BPC] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0Cka] */
    /* JADX WARN: Type inference failed for: r2v10, types: [X.0D9j] */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.0D3G] */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.0D4a] */
    /* JADX WARN: Type inference failed for: r2v5, types: [X.0Ckb] */
    /* JADX WARN: Type inference failed for: r2v6, types: [X.040h, android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r2v7, types: [X.0D9g] */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.0BPC, android.view.View] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.util.ArrayList] */
    public final void LIZ(PromotionProductStruct product) {
        List<PromotionProductServiceStruct> services;
        ?? c326690Cka;
        List<PromotionProductServiceStruct> listEmptyList;
        PromotionBigSaleStruct bigSaleInfo;
        PromotionProductPrivilegesStruct privilegeInfo;
        List<PromotionProductBannerStruct> banners;
        PromotionProductBannerStruct promotionProductBannerStruct;
        Integer bannerType;
        PromotionProductCouponsStruct coupons;
        List<PromotionDiscountLabel> discountLabels;
        ?? coupons2;
        C1068903zw c1068903zw;
        boolean z;
        C0BPH<C1068903zw> c0bph;
        PromotionProductCouponsStruct coupons3;
        List<PromotionDiscountLabel> discountLabels2;
        PromotionProductActivitiesStruct activities;
        PromotionProductActivitiesStruct activities2;
        Intrinsics.checkNotNullParameter(product, "product");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.c);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.d);
        this.h = false;
        this.i = false;
        final Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C0BPH<TextView> c0bph2 = this.a;
        C0BPH<C1068903zw> c0bph3 = this.b;
        PromotionProductPrivilegesStruct privilegeInfo2 = product.getPrivilegeInfo();
        List<PromotionProductServiceStruct> services2 = null;
        if (privilegeInfo2 != null && (activities2 = privilegeInfo2.getActivities()) != null && activities2.getMfPromotionEvent() != null) {
            c326690Cka = new C338680D9j(context);
            c326690Cka.LIZ(product);
        } else {
            PromotionProductPrivilegesStruct privilegeInfo3 = product.getPrivilegeInfo();
            if (privilegeInfo3 != null && (activities = privilegeInfo3.getActivities()) != null && activities.getPlatformTextActivity() != null && product.hasPlatformDiscountCoupon()) {
                c326690Cka = new C338650D9g(context);
                c326690Cka.LIZ(product);
            } else {
                PromotionProductPrivilegesStruct privilegeInfo4 = product.getPrivilegeInfo();
                if (privilegeInfo4 != null && (coupons = privilegeInfo4.getCoupons()) != null && (discountLabels = coupons.getDiscountLabels()) != null && !discountLabels.isEmpty() && product.isShowDiscount()) {
                    c326690Cka = new C10700040h(context);
                    c326690Cka.setCouponRecycler(c0bph3);
                    PromotionProductPrivilegesStruct privilegeInfo5 = product.getPrivilegeInfo();
                    if (privilegeInfo5 != null && (coupons3 = privilegeInfo5.getCoupons()) != null && (discountLabels2 = coupons3.getDiscountLabels()) != null) {
                        coupons2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(discountLabels2, 10));
                        for (PromotionDiscountLabel promotionDiscountLabel : discountLabels2) {
                            coupons2.add(new C2163008Sr(promotionDiscountLabel.getType(), promotionDiscountLabel.getTag(), promotionDiscountLabel.getTagHeader(), promotionDiscountLabel.getId(), 16));
                        }
                    } else {
                        coupons2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    Intrinsics.checkNotNullParameter(coupons2, "coupons");
                    ArrayList arrayList = new ArrayList();
                    Iterator it = ViewKt.getChildren(c326690Cka).iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next());
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c326690Cka);
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        View view = (View) it2.next();
                        if ((view instanceof C1068903zw) && (c0bph = c326690Cka.a) != null) {
                            c0bph.LIZ(view);
                        }
                    }
                    int i = 0;
                    for (C2163008Sr c2163008Sr : coupons2) {
                        int i2 = i + 1;
                        C0BPH<C1068903zw> c0bph4 = c326690Cka.a;
                        if (c0bph4 == null || (c1068903zw = (C1068903zw) c0bph4.LIZIZ()) == null) {
                            Context context2 = c326690Cka.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            c1068903zw = new C1068903zw(context2);
                        }
                        String str = c2163008Sr.LIZ;
                        if (str == null) {
                            str = "";
                        }
                        String str2 = c2163008Sr.LIZIZ;
                        c1068903zw.b.setVisibility(0);
                        c1068903zw.c.setVisibility(0);
                        c1068903zw.a.setVisibility(0);
                        c1068903zw.a.setText(str);
                        if (str2 != null && str2.length() != 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (!z) {
                            c1068903zw.b.setText(str2);
                            c1068903zw.d.setBackgroundResource(R.drawable.__res_0x7f081b8b);
                        } else {
                            c1068903zw.b.setVisibility(8);
                            c1068903zw.c.setVisibility(8);
                            c1068903zw.d.setBackgroundResource(R.drawable.__res_0x7f081b8b);
                        }
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, C357840Dtj.LIZIZ(16));
                        if (i == 0) {
                            layoutParams.setMargins(0, 0, 0, 0);
                        } else {
                            layoutParams.setMargins((int) UIUtils.dip2Px(c326690Cka.getContext(), 4.0f), 0, 0, 0);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1068903zw, layoutParams);
                        c326690Cka.addView(c1068903zw);
                        i = i2;
                    }
                } else {
                    PromotionProductExtraStruct extraInfo = product.getExtraInfo();
                    if (extraInfo != null && extraInfo.getCrossborderInfo() != null) {
                        c326690Cka = new C326700Ckb(context);
                        c326690Cka.LIZ(product);
                    } else {
                        PromotionProductPrivilegesStruct privilegeInfo6 = product.getPrivilegeInfo();
                        if (privilegeInfo6 == null || privilegeInfo6.getBanners() == null || ((privilegeInfo = product.getPrivilegeInfo()) != null && (banners = privilegeInfo.getBanners()) != null && (promotionProductBannerStruct = (PromotionProductBannerStruct) CollectionsKt___CollectionsKt.firstOrNull((List) banners)) != null && (bannerType = promotionProductBannerStruct.getBannerType()) != null && bannerType.intValue() == 4)) {
                            PromotionProductAuthorEntriesStruct entryInfo = product.getEntryInfo();
                            if (entryInfo != null && entryInfo.getLeaderBoardEntry() != null) {
                                c326690Cka = new C0D3G(context);
                                PromotionProductAuthorEntriesStruct entryInfo2 = product.getEntryInfo();
                                Intrinsics.checkNotNull(entryInfo2);
                                ProductLeaderBoardEntryStruct leaderBoardEntry = entryInfo2.getLeaderBoardEntry();
                                Intrinsics.checkNotNull(leaderBoardEntry);
                                c326690Cka.D1(leaderBoardEntry, null, true, null);
                            } else {
                                PromotionProductPrivilegesStruct privilegeInfo7 = product.getPrivilegeInfo();
                                if (privilegeInfo7 != null && privilegeInfo7.getTags() != null) {
                                    c326690Cka = new C326690Cka(context);
                                    PromotionProductExtraStruct extraInfo2 = product.getExtraInfo();
                                    if (extraInfo2 != null && (bigSaleInfo = extraInfo2.getBigSaleInfo()) != null) {
                                        bigSaleInfo.getInBigSale();
                                    }
                                    c326690Cka.LIZ(product);
                                } else {
                                    PromotionProductPrivilegesStruct privilegeInfo8 = product.getPrivilegeInfo();
                                    if (privilegeInfo8 == null || (services = privilegeInfo8.getServices()) == null || services.isEmpty()) {
                                        return;
                                    }
                                    c326690Cka = new LinearLayout(context) { // from class: X.0BPC
                                        public C0BPH<TextView> a;
                                        public boolean b;

                                        public final boolean getShowAtRight() {
                                            return this.b;
                                        }

                                        public final C0BPH<TextView> getTextRecycler() {
                                            return this.a;
                                        }

                                        public final void setShowAtRight(boolean z2) {
                                            this.b = z2;
                                        }

                                        public final void setTextRecycler(C0BPH<TextView> c0bph5) {
                                            this.a = c0bph5;
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(context, null, 0);
                                            Intrinsics.checkNotNullParameter(context, "context");
                                            setOrientation(0);
                                            setShowDividers(2);
                                            setDividerDrawable(ResourceHelper.Companion.getDrawable(context, R.drawable.__res_0x7f084e69));
                                            setDividerPadding(C357840Dtj.LIZIZ(4));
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
                                                    CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.cardui.pro14.recreason.safeguard.ProductCardSafeGuard", "com_bytedance_android_shopping_inflow_cardui_product_recreason_safeguard_ProductCardSafeGuard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                                }
                                                return zBooleanValue;
                                            }
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                        }

                                        public final void LIZ(List<PromotionProductServiceStruct> infoList) {
                                            TextView textView;
                                            C0BPH<TextView> c0bph5;
                                            Intrinsics.checkNotNullParameter(infoList, "infoList");
                                            ArrayList arrayList2 = new ArrayList();
                                            Iterator<T> it3 = ViewKt.getChildren(this).iterator();
                                            while (it3.hasNext()) {
                                                arrayList2.add(it3.next());
                                            }
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
                                            Iterator it4 = arrayList2.iterator();
                                            while (it4.hasNext()) {
                                                View view2 = (View) it4.next();
                                                if ((view2 instanceof TextView) && (c0bph5 = this.a) != null) {
                                                    c0bph5.LIZ(view2);
                                                }
                                            }
                                            for (PromotionProductServiceStruct promotionProductServiceStruct : infoList) {
                                                String title = promotionProductServiceStruct.getTitle();
                                                if (title != null && title.length() != 0) {
                                                    C0BPH<TextView> c0bph6 = this.a;
                                                    if (c0bph6 == null || (textView = (TextView) c0bph6.LIZIZ()) == null) {
                                                        textView = new TextView(getContext());
                                                    }
                                                    textView.setIncludeFontPadding(false);
                                                    textView.setGravity(17);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(-2, C357840Dtj.LIZIZ(16)));
                                                    textView.setMaxLines(1);
                                                    if (this.b) {
                                                        textView.setTextColor(ResUtilKt.getColor(R.color.__res_0x7f060861));
                                                        textView.setTextSize(1, 11.0f);
                                                    } else {
                                                        textView.setTextColor(ResUtilKt.getColor(R.color.__res_0x7f06081f));
                                                        textView.setTextSize(1, 12.0f);
                                                    }
                                                    textView.setText(promotionProductServiceStruct.getTitle());
                                                    addView(textView);
                                                }
                                            }
                                        }

                                        @Override // android.widget.LinearLayout, android.view.View
                                        public final void onMeasure(int i3, int i4) {
                                            ViewGroup.MarginLayoutParams marginLayoutParams;
                                            int i5;
                                            int i6;
                                            int i7;
                                            int iLIZIZ;
                                            int i8;
                                            super.onMeasure(i3, i4);
                                            int size = View.MeasureSpec.getSize(i3);
                                            int i9 = 0;
                                            int i10 = 0;
                                            int i11 = 0;
                                            for (Object obj : ViewKt.getChildren(this)) {
                                                int i12 = i10 + 1;
                                                if (i10 < 0) {
                                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                                }
                                                View view2 = (View) obj;
                                                view2.measure(View.MeasureSpec.makeMeasureSpec(size, 0), i4);
                                                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                                                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                                                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                                                } else {
                                                    marginLayoutParams = null;
                                                }
                                                if (i10 == 0) {
                                                    int measuredWidth = view2.getMeasuredWidth();
                                                    if (marginLayoutParams != null) {
                                                        i8 = marginLayoutParams.leftMargin;
                                                    } else {
                                                        i8 = 0;
                                                    }
                                                    i7 = measuredWidth + i8;
                                                    if (marginLayoutParams != null) {
                                                        iLIZIZ = marginLayoutParams.rightMargin;
                                                    } else {
                                                        iLIZIZ = 0;
                                                    }
                                                } else {
                                                    int measuredWidth2 = view2.getMeasuredWidth();
                                                    if (marginLayoutParams != null) {
                                                        i5 = marginLayoutParams.leftMargin;
                                                    } else {
                                                        i5 = 0;
                                                    }
                                                    int i13 = measuredWidth2 + i5;
                                                    if (marginLayoutParams != null) {
                                                        i6 = marginLayoutParams.rightMargin;
                                                    } else {
                                                        i6 = 0;
                                                    }
                                                    i7 = i13 + i6;
                                                    iLIZIZ = C357840Dtj.LIZIZ(9);
                                                }
                                                i11 += i7 + iLIZIZ;
                                                if (i11 > size) {
                                                    view2.setVisibility(8);
                                                } else {
                                                    i9 = i11;
                                                }
                                                i10 = i12;
                                            }
                                            setMeasuredDimension(i9, getMeasuredHeight());
                                        }
                                    };
                                    c326690Cka.setTextRecycler(c0bph2);
                                    PromotionProductPrivilegesStruct privilegeInfo9 = product.getPrivilegeInfo();
                                    if (privilegeInfo9 == null || (listEmptyList = privilegeInfo9.getServices()) == null) {
                                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                    }
                                    c326690Cka.LIZ(listEmptyList);
                                }
                            }
                        } else {
                            c326690Cka = new C337290D4a(context);
                            c326690Cka.LIZ(product, null);
                        }
                    }
                }
            }
        }
        this.h = true;
        this.c.addView(c326690Cka, this.e);
        PromotionProductPrivilegesStruct privilegeInfo10 = product.getPrivilegeInfo();
        if (privilegeInfo10 != null) {
            services2 = privilegeInfo10.getServices();
        }
        if (!(c326690Cka instanceof C0BPC) && services2 != null && !services2.isEmpty()) {
            final Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            ?? r5 = new LinearLayout(context3) { // from class: X.0BPC
                public C0BPH<TextView> a;
                public boolean b;

                public final boolean getShowAtRight() {
                    return this.b;
                }

                public final C0BPH<TextView> getTextRecycler() {
                    return this.a;
                }

                public final void setShowAtRight(boolean z2) {
                    this.b = z2;
                }

                public final void setTextRecycler(C0BPH<TextView> c0bph5) {
                    this.a = c0bph5;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context3, null, 0);
                    Intrinsics.checkNotNullParameter(context3, "context");
                    setOrientation(0);
                    setShowDividers(2);
                    setDividerDrawable(ResourceHelper.Companion.getDrawable(context3, R.drawable.__res_0x7f084e69));
                    setDividerPadding(C357840Dtj.LIZIZ(4));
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
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.cardui.pro14.recreason.safeguard.ProductCardSafeGuard", "com_bytedance_android_shopping_inflow_cardui_product_recreason_safeguard_ProductCardSafeGuard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                public final void LIZ(List<PromotionProductServiceStruct> infoList) {
                    TextView textView;
                    C0BPH<TextView> c0bph5;
                    Intrinsics.checkNotNullParameter(infoList, "infoList");
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it3 = ViewKt.getChildren(this).iterator();
                    while (it3.hasNext()) {
                        arrayList2.add(it3.next());
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
                    Iterator it4 = arrayList2.iterator();
                    while (it4.hasNext()) {
                        View view2 = (View) it4.next();
                        if ((view2 instanceof TextView) && (c0bph5 = this.a) != null) {
                            c0bph5.LIZ(view2);
                        }
                    }
                    for (PromotionProductServiceStruct promotionProductServiceStruct : infoList) {
                        String title = promotionProductServiceStruct.getTitle();
                        if (title != null && title.length() != 0) {
                            C0BPH<TextView> c0bph6 = this.a;
                            if (c0bph6 == null || (textView = (TextView) c0bph6.LIZIZ()) == null) {
                                textView = new TextView(getContext());
                            }
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(-2, C357840Dtj.LIZIZ(16)));
                            textView.setMaxLines(1);
                            if (this.b) {
                                textView.setTextColor(ResUtilKt.getColor(R.color.__res_0x7f060861));
                                textView.setTextSize(1, 11.0f);
                            } else {
                                textView.setTextColor(ResUtilKt.getColor(R.color.__res_0x7f06081f));
                                textView.setTextSize(1, 12.0f);
                            }
                            textView.setText(promotionProductServiceStruct.getTitle());
                            addView(textView);
                        }
                    }
                }

                @Override // android.widget.LinearLayout, android.view.View
                public final void onMeasure(int i3, int i4) {
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    int i5;
                    int i6;
                    int i7;
                    int iLIZIZ;
                    int i8;
                    super.onMeasure(i3, i4);
                    int size = View.MeasureSpec.getSize(i3);
                    int i9 = 0;
                    int i10 = 0;
                    int i11 = 0;
                    for (Object obj : ViewKt.getChildren(this)) {
                        int i12 = i10 + 1;
                        if (i10 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        View view2 = (View) obj;
                        view2.measure(View.MeasureSpec.makeMeasureSpec(size, 0), i4);
                        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                        } else {
                            marginLayoutParams = null;
                        }
                        if (i10 == 0) {
                            int measuredWidth = view2.getMeasuredWidth();
                            if (marginLayoutParams != null) {
                                i8 = marginLayoutParams.leftMargin;
                            } else {
                                i8 = 0;
                            }
                            i7 = measuredWidth + i8;
                            if (marginLayoutParams != null) {
                                iLIZIZ = marginLayoutParams.rightMargin;
                            } else {
                                iLIZIZ = 0;
                            }
                        } else {
                            int measuredWidth2 = view2.getMeasuredWidth();
                            if (marginLayoutParams != null) {
                                i5 = marginLayoutParams.leftMargin;
                            } else {
                                i5 = 0;
                            }
                            int i13 = measuredWidth2 + i5;
                            if (marginLayoutParams != null) {
                                i6 = marginLayoutParams.rightMargin;
                            } else {
                                i6 = 0;
                            }
                            i7 = i13 + i6;
                            iLIZIZ = C357840Dtj.LIZIZ(9);
                        }
                        i11 += i7 + iLIZIZ;
                        if (i11 > size) {
                            view2.setVisibility(8);
                        } else {
                            i9 = i11;
                        }
                        i10 = i12;
                    }
                    setMeasuredDimension(i9, getMeasuredHeight());
                }
            };
            r5.setTextRecycler(this.a);
            r5.setShowAtRight(true);
            r5.LIZ(services2);
            this.i = true;
            this.c.addView(this.d, this.f);
            this.d.addView(r5, this.g);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductCardRecReason(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new FrameLayout(context);
        this.e = new LinearLayout.LayoutParams(-2, -2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.leftMargin = C357840Dtj.LIZIZ(36);
        this.f = layoutParams;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 8388613;
        this.g = layoutParams2;
        FrameLayout.inflate(context, R.layout.__res_0x7f0d34ea, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ppw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
