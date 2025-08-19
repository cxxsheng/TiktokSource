package com.bytedance.android.shopping.feed.fullproductinflow.view.abilityview;

import X.C0D4L;
import X.C0D9W;
import X.C0DCA;
import X.C0DDQ;
import X.C0DE8;
import X.C0XNL;
import X.C338940DAj;
import X.C338950DAk;
import X.C339620DCz;
import Y.ACallableS0S7400000_7;
import Y.AConsumerS95S0100000_7;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductAuthorEntriesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductShopEntryStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.ShopBindAuthorDTO;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.feed.fullproductinflow.enums.EntryType;
import com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker;
import com.bytedance.android.shopping.feed.fullproductinflow.utils.EventPostUtils;
import com.bytedance.android.shopping.feed.fullproductinflow.viewmodel.ProductCardViewModel;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class InflowFullAbilityContainerView extends LinearLayout implements C0DDQ {
    public List<C338950DAk> a;
    public C339620DCz b;

    @Override // X.C0DDQ
    public final void LIZIZ() {
        C0DE8 c0de8LIZIZ;
        ProductCardViewModel productCardViewModel;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        AnchorV3Param anchorV3ParamLIZ;
        String str;
        String shopId;
        String authorId;
        String str2;
        PromotionProductShopEntryStruct shopEntry;
        ShopBindAuthorDTO shopBindAuthor;
        List<C338950DAk> list = this.a;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Integer numLIZLLL = ((C338950DAk) it.next()).LIZLLL();
                int type = EntryType.COMMENT.getType();
                if (numLIZLLL != null && numLIZLLL.intValue() == type) {
                    InflowFullProductTracker inflowFullProductTracker = InflowFullProductTracker.LIZ;
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    InflowFullProductTracker.LJIIIZ(inflowFullProductTracker, context, this.b, "show_comment_button");
                } else {
                    int type2 = EntryType.SHOP.getType();
                    if (numLIZLLL != null && numLIZLLL.intValue() == type2) {
                        InflowFullProductTracker inflowFullProductTracker2 = InflowFullProductTracker.LIZ;
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        C339620DCz c339620DCz = this.b;
                        inflowFullProductTracker2.getClass();
                        if (c339620DCz != null && (productCardViewModel = (c0de8LIZIZ = c339620DCz.LIZIZ()).LJIJI) != null && (promotionLJFF = c0de8LIZIZ.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (anchorV3ParamLIZ = productCardViewModel.LIZ()) != null) {
                            if (StringUtilKt.isNotNullOrEmpty(null)) {
                                str = null;
                            } else {
                                PromotionProductAuthorEntriesStruct entryInfo = promotionInfo.getEntryInfo();
                                if (entryInfo != null && entryInfo.getShopEntry() != null) {
                                    str = "window";
                                } else {
                                    str = "shop";
                                }
                            }
                            if (!C0DCA.LJIJJ()) {
                                Single.fromCallable(new ACallableS0S7400000_7(c339620DCz, promotionInfo, str, c0de8LIZIZ, null, null, null, null, null, anchorV3ParamLIZ, 0)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
                            } else {
                                Activity activityFindActivity = ECUIExtensionsKt.findActivity(context2);
                                if ((activityFindActivity instanceof LifecycleOwner) && activityFindActivity != null) {
                                    C338940DAj c338940DAj = new C338940DAj("show_store_entrance");
                                    c338940DAj.f = C0D9W.LIZLLL(promotionInfo);
                                    PromotionProductExtraStruct extraInfo = promotionInfo.getExtraInfo();
                                    if (extraInfo != null) {
                                        shopId = extraInfo.getShopId();
                                    } else {
                                        shopId = null;
                                    }
                                    c338940DAj.g = shopId;
                                    c338940DAj.h = str;
                                    PromotionProductAuthorEntriesStruct entryInfo2 = promotionInfo.getEntryInfo();
                                    if (entryInfo2 == null || (((shopEntry = entryInfo2.getShopEntry()) == null || (authorId = shopEntry.getShopAuthorId()) == null) && ((shopBindAuthor = entryInfo2.getShopBindAuthor()) == null || (authorId = shopBindAuthor.getAuthorId()) == null))) {
                                        authorId = "";
                                    }
                                    c338940DAj.b = authorId;
                                    c338940DAj.i = c0de8LIZIZ.LJJIIJZLJL;
                                    if (StringUtilKt.isNotNullOrEmpty(null)) {
                                        str2 = null;
                                    } else if (c0de8LIZIZ.LJIJJLI) {
                                        str2 = "product_flow_page_102";
                                    } else {
                                        str2 = "product_flow_page_101";
                                    }
                                    c338940DAj.d = str2;
                                    c338940DAj.c = null;
                                    c338940DAj.k = null;
                                    c338940DAj.l = null;
                                    c338940DAj.j = anchorV3ParamLIZ.getRequestParam().getSourcePage();
                                    C0D4L c0d4l = C0D4L.LIZ;
                                    String sourcePage = anchorV3ParamLIZ.getRequestParam().getSourcePage();
                                    c0d4l.getClass();
                                    c338940DAj.e = C0D4L.LIZ(sourcePage);
                                    c338940DAj.appendParam("entrance_info", InflowFullProductTracker.LIZIZ(c339620DCz, InflowFullProductTracker.LIZLLL()));
                                    c338940DAj.appendParam(InflowFullProductTracker.LIZ(c339620DCz.LIZIZ()));
                                    EventPostUtils.LIZ(c338940DAj, InflowFullProductTracker.LIZIZ.get(activityFindActivity), false, null);
                                } else {
                                    Single.fromCallable(new ACallableS0S7400000_7(c339620DCz, promotionInfo, str, c0de8LIZIZ, null, null, null, null, null, anchorV3ParamLIZ, 1)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
                                }
                            }
                        }
                    } else {
                        int type3 = EntryType.BOOK_MARK.getType();
                        if (numLIZLLL != null && numLIZLLL.intValue() == type3) {
                            InflowFullProductTracker inflowFullProductTracker3 = InflowFullProductTracker.LIZ;
                            Context context3 = getContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                            C339620DCz c339620DCz2 = this.b;
                            inflowFullProductTracker3.getClass();
                            InflowFullProductTracker.LJIILIIL(context3, false, null, c339620DCz2, "show_wish_button");
                        }
                    }
                }
            }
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.ful.v.abi9.InflowFullAbilityContainerView", "com_bytedance_android_shopping_feed_fullproductinflow_view_abilityview_InflowFullAbilityContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C339620DCz r13) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.fullproductinflow.view.abilityview.InflowFullAbilityContainerView.LIZ(X.0DCz):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InflowFullAbilityContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
