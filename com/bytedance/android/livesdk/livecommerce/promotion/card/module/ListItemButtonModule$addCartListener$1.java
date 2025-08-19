package com.bytedance.android.livesdk.livecommerce.promotion.card.module;

import X.AbstractC623850OSe;
import X.C0OOH;
import X.C2345001Gk3;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.common.api.AddCartListener;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECPromotionCartStepperInfo;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardItem;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ListItemButtonModule$addCartListener$1 implements AddCartListener {
    public final /* synthetic */ ListItemButtonModule LIZ;

    @Override // com.bytedance.android.ec.common.api.AddCartListener
    public final AbstractC623850OSe liveAddCartSourcePage() {
        return null;
    }

    @Override // com.bytedance.android.ec.common.api.AddCartListener
    public final void onFailed() {
        AddCartListener.DefaultImpls.onFailed(this);
    }

    @Override // com.bytedance.android.ec.common.api.AddCartListener
    public final boolean needHelperFailedToast() {
        return AddCartListener.DefaultImpls.needHelperFailedToast(this);
    }

    public ListItemButtonModule$addCartListener$1(ListItemButtonModule listItemButtonModule) {
        this.LIZ = listItemButtonModule;
    }

    @Override // com.bytedance.android.ec.common.api.AddCartListener
    public final void onSuccess(int i, String str, String str2, String str3, Integer num, String str4, String str5, Integer num2, String addType) {
        int cartNum;
        View view;
        boolean z;
        ILivePromotionCardContainerHandler containerHandler;
        Pair<Integer, Integer> pairLIZLLL;
        ILivePromotionCardContainerHandler containerHandler2;
        ECPromotionCartStepperInfo eCPromotionCartStepperInfo;
        Intrinsics.checkNotNullParameter(addType, "addType");
        PromotionCardItem promotionCardItem = this.LIZ.b;
        if (promotionCardItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promotionCardItem");
            promotionCardItem = null;
        }
        ECUIPromotion eCUIPromotion = promotionCardItem.a.a;
        if (eCUIPromotion != null && (eCPromotionCartStepperInfo = eCUIPromotion.stepperInfo) != null) {
            cartNum = eCPromotionCartStepperInfo.getCartNum();
        } else {
            cartNum = 0;
        }
        if ((Intrinsics.areEqual(addType, "stepper_add") || Intrinsics.areEqual(addType, "stepper_sub")) && num2 != null) {
            ECPromotionCartStepperInfo eCPromotionCartStepperInfo2 = eCUIPromotion.stepperInfo;
            if (eCPromotionCartStepperInfo2 != null) {
                eCPromotionCartStepperInfo2.setCartNum(num2.intValue());
            }
            this.LIZ.LJII(eCUIPromotion);
        }
        if (Intrinsics.areEqual(addType, "stepper_sub")) {
            return;
        }
        if (this.LIZ.f.getVisibility() == 0) {
            if (cartNum > 0) {
                view = this.LIZ.h;
            } else {
                view = this.LIZ.i;
            }
        } else {
            view = this.LIZ.d;
        }
        LivePromotionCardArgs livePromotionCardArgs = this.LIZ.c;
        if (livePromotionCardArgs != null && (containerHandler2 = livePromotionCardArgs.getContainerHandler()) != null && containerHandler2.LJIIIZ(view, eCUIPromotion)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ECLogService.INSTANCE.tag("LiveAddCart").i("ListItemButtonModule addCartSuccessForAnim == true");
            return;
        }
        LivePromotionCardArgs livePromotionCardArgs2 = this.LIZ.c;
        if (livePromotionCardArgs2 != null && (containerHandler = livePromotionCardArgs2.getContainerHandler()) != null && (pairLIZLLL = containerHandler.LIZLLL()) != null) {
            int iIntValue = pairLIZLLL.getFirst().intValue();
            int iIntValue2 = pairLIZLLL.getSecond().intValue();
            if (iIntValue > 0 && iIntValue2 > 0) {
                ListItemButtonModule listItemButtonModule = this.LIZ;
                int iIntValue3 = pairLIZLLL.getFirst().intValue();
                int iIntValue4 = pairLIZLLL.getSecond().intValue();
                Context context = listItemButtonModule.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (C2345001Gk3.LIZ(context, C0OOH.LIZ(listItemButtonModule.d), new float[]{iIntValue3, iIntValue4}, null, null, 0L, null, null, null, false, null, AFLambdaS311S0000000_14.get$arr$(174))) {
                    ECLogService.INSTANCE.tag("LiveAddCart").i("ListItemButtonModule animPlayed");
                    return;
                }
            }
        }
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LiveAddCart");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ListItemButtonModule is show toast = ");
        sb.append(Intrinsics.areEqual(addType, "normal_add"));
        eCLoggerTag.i(StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(addType, "normal_add")) {
            ECToast eCToast = ECToast.INSTANCE;
            Context context2 = this.LIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Context context3 = this.LIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            eCToast.showToast(context2, PluginResourcesKt.string(context3, R.string.__res_0x7f11822b), null);
        }
    }
}
