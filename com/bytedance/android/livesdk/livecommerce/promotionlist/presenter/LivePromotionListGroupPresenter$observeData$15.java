package com.bytedance.android.livesdk.livecommerce.promotionlist.presenter;

import X.C1GAE;
import X.C2301581EwD;
import X.C622230OLy;
import com.bytedance.android.livesdk.livecommerce.iron.widgets.IronPromotionListToast;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes48.dex */
public final /* synthetic */ class LivePromotionListGroupPresenter$observeData$15 extends FunctionReferenceImpl implements Function1<C1GAE, Unit> {
    public LivePromotionListGroupPresenter$observeData$15(Object obj) {
        super(1, obj, LivePromotionListGroupPresenter.class, "showListUpdateToast", "showListUpdateToast(Lcom/bytedance/android/livesdk/livecommerce/promotionlist/viewmodel/LivePromotionListEvent$ListUpdateToast;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1GAE c1gae) {
        invoke2(c1gae);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1GAE p0) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        Intrinsics.checkNotNullParameter(p0, "p0");
        LivePromotionListGroupPresenter livePromotionListGroupPresenter = (LivePromotionListGroupPresenter) this.receiver;
        if (!livePromotionListGroupPresenter.LLJLIL().LJJLJ()) {
            C2301581EwD c2301581EwD = p0.LIZ;
            String str2 = c2301581EwD.LIZ;
            PromotionCategory promotionCategoryCl1 = livePromotionListGroupPresenter.LLJJL().cl1();
            int i = 0;
            if (promotionCategoryCl1 != null && !promotionCategoryCl1.isAllTab()) {
                z = true;
            } else {
                z = false;
            }
            if (z && str2 != null && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "讲解", false, 2, (Object) null)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (c2301581EwD.LIZIZ && c2301581EwD.LIZJ == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z2 && !z3 && str2 != null && str2.length() != 0) {
                IronPromotionListToast ironPromotionListToast = livePromotionListGroupPresenter.h;
                if (ironPromotionListToast == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toastView");
                    ironPromotionListToast = null;
                }
                ironPromotionListToast.LIZIZ(str2);
            } else {
                i = 1;
            }
            int i2 = c2301581EwD.LIZJ;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            str = "";
                        } else {
                            str = "classify_update";
                        }
                    } else {
                        str = "cancel_explain";
                    }
                } else {
                    str = "explain_update";
                }
            } else {
                str = "product_update";
            }
            C622230OLy c622230OLy = new C622230OLy("livesdk_list_update_prompt_show", livePromotionListGroupPresenter.LLJJL().hl1());
            c622230OLy.LIZ(livePromotionListGroupPresenter.LLJJL().z, "product_num");
            c622230OLy.LIZJ("toast_type", str);
            c622230OLy.LIZ(i ^ 1, "is_toast");
            c622230OLy.LJII(null);
        }
    }
}
