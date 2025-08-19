package kotlin.jvm.internal;

import X.C0OKS;
import X.C0OP1;
import X.C0OP6;
import X.C0ORT;
import X.C2031807qr;
import X.C2335311GMs;
import X.C621580OJl;
import X.C622230OLy;
import android.animation.Animator;
import android.view.View;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.ec.common.api.jump.model.BaseParams;
import com.bytedance.android.ec.common.api.jump.model.PageParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView;
import com.bytedance.android.livesdk.livecommerce.model.ECV2HotAtmosphere;
import com.bytedance.android.livesdk.livecommerce.model.ProductUpdateMessage;
import com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCard;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardV2;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.DefaultCardShowStrategy;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public class ALambdaS334S0300000_14 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS334S0300000_14 aLambdaS334S0300000_14, Object obj, Object obj2) {
        View childAt;
        Function1 ra = (Function1) obj;
        Function1 aa = (Function1) obj2;
        Intrinsics.checkNotNullParameter(ra, "ra");
        Intrinsics.checkNotNullParameter(aa, "aa");
        ECCustomizedElementView eCCustomizedElementView = (ECCustomizedElementView) aLambdaS334S0300000_14.l2;
        eCCustomizedElementView.i = C0OKS.LIZ;
        ArrayList arrayList = (ArrayList) aLambdaS334S0300000_14.l0;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Triple triple = (Triple) it.next();
            if (((Boolean) triple.getSecond()).booleanValue() && (childAt = eCCustomizedElementView.getChildAt(((Number) triple.getFirst()).intValue())) != null) {
                arrayList2.add(childAt);
            }
        }
        Object objInvoke = ra.invoke(arrayList2);
        ECCustomizedElementView eCCustomizedElementView2 = (ECCustomizedElementView) aLambdaS334S0300000_14.l2;
        Animator animator = (Animator) objInvoke;
        eCCustomizedElementView2.f = animator;
        ALambdaS92S0400000_14 aLambdaS92S0400000_14 = new ALambdaS92S0400000_14((Runnable) aLambdaS334S0300000_14.l1, (Runnable) eCCustomizedElementView2, (ECCustomizedElementView) aa, (Function1<? super List<? extends View>, ? extends Animator>) aLambdaS334S0300000_14.l0, (ArrayList<Triple<Integer, Boolean, View>>) 2);
        Intrinsics.checkNotNullParameter(animator, "<this>");
        TimonTransmit.android_animation_Animator_addListener(animator, new C2031807qr(aLambdaS92S0400000_14));
        animator.start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS334S0300000_14 aLambdaS334S0300000_14, Object obj, Object obj2) {
        String btmPageId;
        final String en = (String) obj;
        final Map eventParams = (Map) obj2;
        Intrinsics.checkNotNullParameter(en, "en");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        if (Intrinsics.areEqual(en, "livesdk_show_product")) {
            LivePromotionCard livePromotionCard = (LivePromotionCard) aLambdaS334S0300000_14.l2;
            C621580OJl c621580OJl = (C621580OJl) aLambdaS334S0300000_14.l0;
            String btm = ((BstItemBuilder) aLambdaS334S0300000_14.l1).getBtm();
            livePromotionCard.getClass();
            ECUIPromotion eCUIPromotion = c621580OJl.a;
            if (EComABUtils.isRitTagBuryingOptEnable() && !eCUIPromotion.isLottery()) {
                PageParams pageParams = (PageParams) c621580OJl.getParamsModel(Reflection.getOrCreateKotlinClass(PageParams.class));
                if (pageParams != null) {
                    btmPageId = pageParams.getBtmPageId();
                } else {
                    btmPageId = null;
                }
                C0OP1.LIZJ(eCUIPromotion, c621580OJl, "live_cart_list_cart", btm, btmPageId);
            }
        }
        AsyncTaskKt.asyncEvent(new Runnable() { // from class: X.0ONz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C625110OXa.LJ(en, eventParams);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS334S0300000_14 aLambdaS334S0300000_14, Object obj, Object obj2) {
        String btmPageId;
        final String en = (String) obj;
        final Map eventParams = (Map) obj2;
        Intrinsics.checkNotNullParameter(en, "en");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        if (Intrinsics.areEqual(en, "livesdk_show_product")) {
            LivePromotionCardV2 livePromotionCardV2 = (LivePromotionCardV2) aLambdaS334S0300000_14.l2;
            PromotionParams promotionParams = (PromotionParams) aLambdaS334S0300000_14.l0;
            String btm = ((BstItemBuilder) aLambdaS334S0300000_14.l1).getBtm();
            livePromotionCardV2.getClass();
            C0OP6 c0op6 = promotionParams.a;
            if (EComABUtils.isRitTagBuryingOptEnable() && !c0op6.isLottery()) {
                PageParams pageParams = (PageParams) promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(PageParams.class));
                if (pageParams != null) {
                    btmPageId = pageParams.getBtmPageId();
                } else {
                    btmPageId = null;
                }
                C0OP1.LIZJ(c0op6, promotionParams, "live_cart_list_cart", btm, btmPageId);
            }
        }
        AsyncTaskKt.asyncEvent(new Runnable() { // from class: X.0ONv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C625110OXa.LJ(en, eventParams);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS334S0300000_14 aLambdaS334S0300000_14, Object obj, Object obj2) {
        String str;
        QLiveData<C0ORT<ECHotAtmosphere>> qLiveData;
        ECUIPromotion promotion = (ECUIPromotion) obj;
        ECV2HotAtmosphere hotAtmosphere = (ECV2HotAtmosphere) obj2;
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        Intrinsics.checkNotNullParameter(hotAtmosphere, "hotAtmosphere");
        C622230OLy c622230OLy = new C622230OLy("livesdk_hot_atmosphere_message_received", BaseParams.INSTANCE);
        C2335311GMs c2335311GMs = ((ProductUpdateMessage) aLambdaS334S0300000_14.l0).a;
        if (c2335311GMs == null || (str = c2335311GMs.LIZ) == null) {
            str = "NoValue";
        }
        c622230OLy.LIZJ("message_id", str);
        c622230OLy.LIZJ("product_id", promotion.getProductId());
        c622230OLy.LIZJ(Scene.SCENE_SERVICE, "promotion_card");
        c622230OLy.LIZJ("use_new_message", "0");
        c622230OLy.LIZJ("handled", ProfileManager.VERSION);
        c622230OLy.LJII(null);
        ExplainCardViewModel explainCardViewModel = (ExplainCardViewModel) aLambdaS334S0300000_14.l2;
        if (explainCardViewModel != null && (qLiveData = explainCardViewModel.y) != null) {
            qLiveData.setValue(new C0ORT<>(hotAtmosphere));
        }
        ((Ref.BooleanRef) aLambdaS334S0300000_14.l1).element = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS334S0300000_14 r14, java.lang.Object r15, java.lang.Object r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS334S0300000_14.invoke$4(kotlin.jvm.internal.ALambdaS334S0300000_14, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS334S0300000_14(LivePromotionCard livePromotionCard, C621580OJl c621580OJl, BstItemBuilder bstItemBuilder, int i) {
        super(2);
        this.$t = i;
        this.l2 = livePromotionCard;
        this.l0 = c621580OJl;
        this.l1 = bstItemBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS334S0300000_14(DefaultCardShowStrategy defaultCardShowStrategy, DefaultCardShowStrategy defaultCardShowStrategy2, ExplainCardViewModel explainCardViewModel, Function1<? super ECUIPromotion, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l2 = defaultCardShowStrategy;
        this.l1 = defaultCardShowStrategy2;
        this.l0 = explainCardViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS334S0300000_14(LivePromotionCardV2 livePromotionCardV2, PromotionParams promotionParams, BstItemBuilder bstItemBuilder, int i) {
        super(2);
        this.$t = i;
        this.l2 = livePromotionCardV2;
        this.l0 = promotionParams;
        this.l1 = bstItemBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS334S0300000_14(ECCustomizedElementView eCCustomizedElementView, ECCustomizedElementView eCCustomizedElementView2, ArrayList<Triple<Integer, Boolean, View>> arrayList, Runnable runnable) {
        super(2);
        this.$t = runnable;
        this.l2 = eCCustomizedElementView;
        this.l0 = eCCustomizedElementView2;
        this.l1 = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS334S0300000_14(ProductUpdateMessage productUpdateMessage, ExplainCardViewModel explainCardViewModel, Ref.BooleanRef booleanRef, int i) {
        super(2);
        this.$t = i;
        this.l0 = productUpdateMessage;
        this.l2 = explainCardViewModel;
        this.l1 = booleanRef;
    }
}
