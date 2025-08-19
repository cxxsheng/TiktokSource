package kotlin.jvm.internal;

import X.AbstractC335230CyM;
import X.C0DE8;
import X.C0DMX;
import X.C336090Czk;
import X.C338300D7x;
import X.C349580DgP;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.core.utils.CheckValidBeforeActivityLauncherHelperKt;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import com.bytedance.android.ec.model.sku.SkuProductInfo;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.anchorv3.sku.SkuPanelHelperForSchema;
import com.bytedance.android.shopping.feed.ProductFeedStarter;
import com.bytedance.android.shopping.feed.model.InflowGuessFeedResponse;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedState;
import com.bytedance.android.shopping.inflow.common.action.InFeedCardActionHelper;
import com.bytedance.android.shopping.verify.AuthUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.JediViewModel;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public class ALambdaS18S0310000_7 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS18S0310000_7 aLambdaS18S0310000_7, Object obj) {
        boolean z;
        AbstractC335230CyM action = (AbstractC335230CyM) obj;
        Intrinsics.checkNotNullParameter(action, "action");
        Context context = (Context) aLambdaS18S0310000_7.l0;
        if (Intrinsics.areEqual((Boolean) aLambdaS18S0310000_7.l1, Boolean.TRUE)) {
            z = true;
        } else {
            z = aLambdaS18S0310000_7.z3;
        }
        CheckValidBeforeActivityLauncherHelperKt.tryWaitValidActivityCreatedWithErrorMessage(context, z, null, new ALambdaS583S0200000_7((Ref.ObjectRef) aLambdaS18S0310000_7.l2, (Ref.ObjectRef<FragmentActivity>) action, (AbstractC335230CyM) 6), new ALambdaS944S0100000_7(action, 13));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS18S0310000_7 aLambdaS18S0310000_7, Object obj) {
        String str;
        C0DMX c0dmx = (C0DMX) aLambdaS18S0310000_7.l2;
        if (aLambdaS18S0310000_7.z3) {
            str = "已取消收藏";
        } else {
            str = "添加收藏成功";
        }
        UIUtils.displayToast(c0dmx.b, str);
        PromotionProductExtraStruct extraInfo = ((PromotionProductStruct) aLambdaS18S0310000_7.l1).getExtraInfo();
        if (extraInfo != null) {
            extraInfo.setFavorited(Boolean.valueOf(!aLambdaS18S0310000_7.z3));
        }
        Function1 function1 = (Function1) aLambdaS18S0310000_7.l0;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(!aLambdaS18S0310000_7.z3));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS18S0310000_7 aLambdaS18S0310000_7, Object obj) {
        String str;
        InFeedCardActionHelper inFeedCardActionHelper = (InFeedCardActionHelper) aLambdaS18S0310000_7.l2;
        if (aLambdaS18S0310000_7.z3) {
            str = "已取消收藏";
        } else {
            str = "添加收藏成功";
        }
        UIUtils.displayToast(inFeedCardActionHelper.b, str);
        PromotionProductExtraStruct extraInfo = ((PromotionProductStruct) aLambdaS18S0310000_7.l1).getExtraInfo();
        if (extraInfo != null) {
            extraInfo.setFavorited(Boolean.valueOf(!aLambdaS18S0310000_7.z3));
        }
        Function1 function1 = (Function1) aLambdaS18S0310000_7.l0;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(!aLambdaS18S0310000_7.z3));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS18S0310000_7 aLambdaS18S0310000_7, Object obj) {
        Async async = (Async) obj;
        if (aLambdaS18S0310000_7.z3 && ((Thread) aLambdaS18S0310000_7.l0) == ThreadMethodProxy.currentThread()) {
            "you need schedule upstream to another thread, you can call subscribeOn(IO)".toString();
            throw new IllegalStateException("you need schedule upstream to another thread, you can call subscribeOn(IO)");
        }
        ((JediViewModel) aLambdaS18S0310000_7.l2).setState(new ALambdaS480S0200000_7((Function2) aLambdaS18S0310000_7.l1, async, 174));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS18S0310000_7 aLambdaS18S0310000_7, Object obj) {
        boolean zLIZIZ;
        ProductFeedState setState = (ProductFeedState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C338300D7x page = ((InflowGuessFeedResponse) aLambdaS18S0310000_7.l2).getPage();
        if (page != null) {
            zLIZIZ = page.LIZIZ();
        } else {
            zLIZIZ = false;
        }
        return setState.copy(setState.navBtnVO, setState.activityVO, false, zLIZIZ, setState.headerList, (List) aLambdaS18S0310000_7.l1, (List) aLambdaS18S0310000_7.l0, aLambdaS18S0310000_7.z3, setState.isResourceCardLoaded, setState.cardList, setState.topicCardPosition, setState.mallDivertResourceCard, setState.isFloatMallIconVisible, setState.searchCard, setState.goodPriceCards, setState.goodPriceStrips, setState.removeGoodPriceCardByProdId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS18S0310000_7 aLambdaS18S0310000_7, Object obj) {
        long type;
        long type2;
        AbstractC335230CyM action = (AbstractC335230CyM) obj;
        Intrinsics.checkNotNullParameter(action, "action");
        if (aLambdaS18S0310000_7.z3 && C336090Czk.LIZ()) {
            if (Intrinsics.areEqual((Boolean) aLambdaS18S0310000_7.l0, Boolean.TRUE) && SkuPanelHelperForSchema.LIZ) {
                AuthUtils authUtils = AuthUtils.LIZ;
                Context context = (Context) ((Ref.ObjectRef) aLambdaS18S0310000_7.l1).element;
                Long promotionSource = ((SkuProductInfo) aLambdaS18S0310000_7.l2).getPromotionSource();
                if (promotionSource != null) {
                    type2 = promotionSource.longValue();
                } else {
                    type2 = SourceType.UNKNOWN.getType();
                }
                AFLambdaS420S0000000_7 aFLambdaS420S0000000_7 = AFLambdaS420S0000000_7.get$arr$(3);
                authUtils.getClass();
                AuthUtils.LIZ(context, type2, null, aFLambdaS420S0000000_7);
                action.LIZIZ(true);
                ECLogService.INSTANCE.tag("SkuPanelHelperForSchema").i("AuthUtils.checkLawHint skip");
            } else {
                AuthUtils authUtils2 = AuthUtils.LIZ;
                Context context2 = (Context) ((Ref.ObjectRef) aLambdaS18S0310000_7.l1).element;
                Long promotionSource2 = ((SkuProductInfo) aLambdaS18S0310000_7.l2).getPromotionSource();
                if (promotionSource2 != null) {
                    type = promotionSource2.longValue();
                } else {
                    type = SourceType.UNKNOWN.getType();
                }
                ALambdaS944S0100000_7 aLambdaS944S0100000_7 = new ALambdaS944S0100000_7(action, 14);
                authUtils2.getClass();
                AuthUtils.LIZ(context2, type, null, aLambdaS944S0100000_7);
            }
        } else {
            action.LIZIZ(true);
            ECLogService.INSTANCE.tag("SkuPanelHelperForSchema").i("skip checkLawHint");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS18S0310000_7 aLambdaS18S0310000_7, Object obj) {
        long type;
        long type2;
        AbstractC335230CyM action = (AbstractC335230CyM) obj;
        Intrinsics.checkNotNullParameter(action, "action");
        if (aLambdaS18S0310000_7.z3 && C336090Czk.LIZ()) {
            if (Intrinsics.areEqual((Boolean) aLambdaS18S0310000_7.l0, Boolean.TRUE) && C349580DgP.LIZ) {
                AuthUtils authUtils = AuthUtils.LIZ;
                FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS18S0310000_7.l1;
                Long promotionSource = ((com.bytedance.android.shopping.sku.params.schema.SkuProductInfo) aLambdaS18S0310000_7.l2).getPromotionSource();
                if (promotionSource != null) {
                    type2 = promotionSource.longValue();
                } else {
                    type2 = SourceType.UNKNOWN.getType();
                }
                AFLambdaS420S0000000_7 aFLambdaS420S0000000_7 = AFLambdaS420S0000000_7.get$arr$(30);
                authUtils.getClass();
                AuthUtils.LIZ(fragmentActivity, type2, null, aFLambdaS420S0000000_7);
                action.LIZIZ(true);
                ECLogService.INSTANCE.tag("SkuSchemaHandler").i("AuthUtils.checkLawHint skip");
            } else {
                AuthUtils authUtils2 = AuthUtils.LIZ;
                FragmentActivity fragmentActivity2 = (FragmentActivity) aLambdaS18S0310000_7.l1;
                Long promotionSource2 = ((com.bytedance.android.shopping.sku.params.schema.SkuProductInfo) aLambdaS18S0310000_7.l2).getPromotionSource();
                if (promotionSource2 != null) {
                    type = promotionSource2.longValue();
                } else {
                    type = SourceType.UNKNOWN.getType();
                }
                ALambdaS944S0100000_7 aLambdaS944S0100000_7 = new ALambdaS944S0100000_7(action, 134);
                authUtils2.getClass();
                AuthUtils.LIZ(fragmentActivity2, type, null, aLambdaS944S0100000_7);
            }
        } else {
            action.LIZIZ(true);
            ECLogService.INSTANCE.tag("SkuSchemaHandler").i("skip checkLawHint");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0216  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS18S0310000_7 r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS18S0310000_7.invoke$2(kotlin.jvm.internal.ALambdaS18S0310000_7, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS18S0310000_7(C0DMX c0dmx, C0DMX c0dmx2, boolean z, PromotionProductStruct promotionProductStruct, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = c0dmx;
        this.z3 = c0dmx2;
        this.l1 = z;
        this.l0 = promotionProductStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS18S0310000_7(ProductFeedStarter productFeedStarter, ProductFeedStarter productFeedStarter2, boolean z, Ref.ObjectRef<Dialog> objectRef, Activity activity) {
        super(1);
        this.$t = activity;
        this.l2 = productFeedStarter;
        this.z3 = productFeedStarter2;
        this.l1 = z;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS18S0310000_7(InFeedCardActionHelper inFeedCardActionHelper, InFeedCardActionHelper inFeedCardActionHelper2, boolean z, PromotionProductStruct promotionProductStruct, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = inFeedCardActionHelper;
        this.z3 = inFeedCardActionHelper2;
        this.l1 = z;
        this.l0 = promotionProductStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS18S0310000_7(InflowGuessFeedResponse inflowGuessFeedResponse, InflowGuessFeedResponse inflowGuessFeedResponse2, List<C0DE8> list, List<C0DE8> list2, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l2 = inflowGuessFeedResponse;
        this.l1 = inflowGuessFeedResponse2;
        this.l0 = list;
        this.z3 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS18S0310000_7(Context context, Context context2, Boolean bool, boolean z, Ref.ObjectRef<FragmentActivity> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l0 = context;
        this.l1 = context2;
        this.z3 = bool;
        this.l2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS18S0310000_7(boolean z, boolean z2, Boolean bool, Ref.ObjectRef<FragmentActivity> objectRef, SkuProductInfo skuProductInfo) {
        super(1);
        this.$t = skuProductInfo;
        this.z3 = z;
        this.l0 = z2;
        this.l1 = bool;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS18S0310000_7(boolean z, boolean z2, Thread thread, JediViewModel<S> jediViewModel, Function2<? super S, ? super Async<? extends V>, ? extends S> function2) {
        super(1);
        this.$t = function2;
        this.z3 = z;
        this.l0 = z2;
        this.l2 = thread;
        this.l1 = jediViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S0310000_7(boolean z, Boolean bool, FragmentActivity fragmentActivity, com.bytedance.android.shopping.sku.params.schema.SkuProductInfo skuProductInfo, int i) {
        super(1);
        this.$t = i;
        this.z3 = z;
        this.l0 = bool;
        this.l1 = fragmentActivity;
        this.l2 = skuProductInfo;
    }
}
