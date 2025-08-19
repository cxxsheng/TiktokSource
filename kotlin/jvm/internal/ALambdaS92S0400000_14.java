package kotlin.jvm.internal;

import X.AbstractC623850OSe;
import X.C0A42;
import X.C0OF1;
import X.C0OFG;
import X.C0OFI;
import X.C0OIQ;
import X.C0ONH;
import X.C0OPN;
import X.C0OUA;
import X.C0OXX;
import X.C2031807qr;
import X.C584940Mq9;
import X.C586530Msi;
import X.C587130Mtg;
import X.C587710Muc;
import X.C620240OEh;
import X.C620270OEk;
import X.C620380OEv;
import X.C621410OIu;
import X.C622090OLk;
import X.C624000OSt;
import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PageParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.core.utils.LoginUtil;
import com.bytedance.android.ec.model.playback.ECReplayVideo;
import com.bytedance.android.ec.model.playback.ExplainPlaybackVideoInfo;
import com.bytedance.android.ec.model.playback.ExplainReplayResponse;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.promotion.ECUIPromotionV2;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.model.sku.SkuShowAndDismissState;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.iron.helper.PromotionJumpDispatcher;
import com.bytedance.android.livesdk.livecommerce.iron.listheader.IronListHeaderReputationLayout;
import com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView;
import com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel;
import com.bytedance.android.livesdk.livecommerce.playback.model.ExplainPlaybackFinalParams;
import com.bytedance.android.livesdk.livecommerce.playback.utils.ExplainPlaybackUtils;
import com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListExplainBarPresenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.ExplainCardWidgetController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.RelatedCardWidgetController;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.router.ShopHelper;
import com.bytedance.android.ui.ec.widget.button.ECButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public class ALambdaS92S0400000_14 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S0400000_14(PromotionParams promotionParams, C0OPN c0opn, PromotionJumpDispatcher promotionJumpDispatcher, LiveRoomParams liveRoomParams, int i) {
        super(1);
        this.$t = i;
        this.l2 = promotionParams;
        this.l0 = c0opn;
        this.l3 = promotionJumpDispatcher;
        this.l1 = liveRoomParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S0400000_14(ECUIPromotion eCUIPromotion, ExplainReplayResponse explainReplayResponse, ECReplayVideo eCReplayVideo, ExplainPlaybackViewModel explainPlaybackViewModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCUIPromotion;
        this.l0 = explainReplayResponse;
        this.l2 = eCReplayVideo;
        this.l3 = explainPlaybackViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS92S0400000_14(IronListHeaderReputationLayout ironListHeaderReputationLayout, IronListHeaderReputationLayout ironListHeaderReputationLayout2, Map<String, String> map, C0OIQ c0oiq, C622090OLk c622090OLk) {
        super(1);
        this.$t = c622090OLk;
        this.l3 = ironListHeaderReputationLayout;
        this.l1 = ironListHeaderReputationLayout2;
        this.l0 = map;
        this.l2 = c0oiq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS92S0400000_14(Runnable runnable, Runnable runnable2, ECCustomizedElementView eCCustomizedElementView, Function1<? super List<? extends View>, ? extends Animator> function1, ArrayList<Triple<Integer, Boolean, View>> arrayList) {
        super(1);
        this.$t = arrayList;
        this.l2 = runnable;
        this.l3 = runnable2;
        this.l0 = eCCustomizedElementView;
        this.l1 = function1;
    }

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
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS92S0400000_14 aLambdaS92S0400000_14, Object obj) {
        ShopHelper.LIZIZ((Activity) aLambdaS92S0400000_14.l0, (ECStoreParam) aLambdaS92S0400000_14.l2, (FragmentActivity) aLambdaS92S0400000_14.l1, (Uri) aLambdaS92S0400000_14.l3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS92S0400000_14 aLambdaS92S0400000_14, Object obj) {
        int i = ((Ref.IntRef) aLambdaS92S0400000_14.l0).element;
        if (i >= 0 && i < ((List) aLambdaS92S0400000_14.l2).size()) {
            ((ECMallFeed) aLambdaS92S0400000_14.l3).LJJLIIIJILLIZJL.LJ((Map) ((List) aLambdaS92S0400000_14.l2).get(((Ref.IntRef) aLambdaS92S0400000_14.l0).element), false, (Map) aLambdaS92S0400000_14.l1);
        }
        ((Ref.IntRef) aLambdaS92S0400000_14.l0).element++;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS92S0400000_14 aLambdaS92S0400000_14, Object obj) {
        C587130Mtg jobResult = (C587130Mtg) obj;
        Intrinsics.checkNotNullParameter(jobResult, "jobResult");
        C586530Msi c586530Msi = (C586530Msi) aLambdaS92S0400000_14.l0;
        if (c586530Msi != null && c586530Msi.LIZ) {
            c586530Msi.LIZJ.invoke(jobResult);
        } else {
            ((ECMallFeed) aLambdaS92S0400000_14.l3).LJJI(jobResult, true, (Function0) aLambdaS92S0400000_14.l1, (Function0) aLambdaS92S0400000_14.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS92S0400000_14 aLambdaS92S0400000_14, Object obj) {
        C587130Mtg jobResult = (C587130Mtg) obj;
        Intrinsics.checkNotNullParameter(jobResult, "jobResult");
        C586530Msi c586530Msi = (C586530Msi) aLambdaS92S0400000_14.l0;
        if (c586530Msi != null && c586530Msi.LIZ) {
            c586530Msi.LIZJ.invoke(jobResult);
        } else {
            ((ECMallFeed) aLambdaS92S0400000_14.l3).LJJI(jobResult, true, (Function0) aLambdaS92S0400000_14.l1, (Function0) aLambdaS92S0400000_14.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS92S0400000_14 aLambdaS92S0400000_14, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((IronListHeaderReputationLayout) aLambdaS92S0400000_14.l3).getContext() != null) {
            IronListHeaderReputationLayout ironListHeaderReputationLayout = (IronListHeaderReputationLayout) aLambdaS92S0400000_14.l3;
            Map map = (Map) aLambdaS92S0400000_14.l1;
            Context context = ironListHeaderReputationLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            BtmModel btmModel = BtmUtilsKt.LIZLLL(PageFinder.via((View) ironListHeaderReputationLayout), "a1.b0715.c9204.d8210");
            Intrinsics.checkNotNullParameter(btmModel, "btmModel");
            LoginUtil.INSTANCE.checkLogin(context, "list_card_clickshopstore", new ALambdaS288S0300000_14(map, (Map<String, String>) context, (Context) btmModel, (BtmModel) 4));
        }
        C621410OIu.LIZIZ(true, (IronListHeaderReputationLayout) aLambdaS92S0400000_14.l3, (Map) aLambdaS92S0400000_14.l1, (C0OIQ) aLambdaS92S0400000_14.l0, (C622090OLk) aLambdaS92S0400000_14.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS92S0400000_14 aLambdaS92S0400000_14, Object obj) {
        Map map;
        Map<String, ? extends Object> mutableMap;
        int i = ((Ref.IntRef) aLambdaS92S0400000_14.l0).element;
        if (i >= 0 && i < ((List) aLambdaS92S0400000_14.l3).size() && (map = (Map) CollectionsKt___CollectionsKt.getOrNull((List) aLambdaS92S0400000_14.l3, ((Ref.IntRef) aLambdaS92S0400000_14.l0).element)) != null && (mutableMap = MapsKt__MapsKt.toMutableMap(map)) != null) {
            C584940Mq9 c584940Mq9 = (C584940Mq9) aLambdaS92S0400000_14.l1;
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS92S0400000_14.l2;
            C587710Muc.LIZ(mutableMap, c584940Mq9);
            c584940Mq9.LIZIZ.LJJLIIIJILLIZJL.LIZ(mutableMap, (Map) objectRef.element, null, false);
        }
        ((Ref.IntRef) aLambdaS92S0400000_14.l0).element++;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$12(kotlin.jvm.internal.ALambdaS92S0400000_14 r8, java.lang.Object r9) {
        /*
            com.bytedance.android.shopping.store.hybrid.entity.ECStorePreloadInfoResponse r9 = (com.bytedance.android.shopping.store.hybrid.entity.ECStorePreloadInfoResponse) r9
            java.lang.Object r7 = r8.l0
            android.app.Activity r7 = (android.app.Activity) r7
            java.lang.Object r2 = r8.l2
            com.bytedance.android.shopping.store.home.api.ECStoreParam r2 = (com.bytedance.android.shopping.store.home.api.ECStoreParam) r2
            java.lang.Object r6 = r8.l1
            androidx.fragment.app.FragmentActivity r6 = (androidx.fragment.app.FragmentActivity) r6
            java.lang.Object r3 = r8.l3
            android.net.Uri r3 = (android.net.Uri) r3
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            if (r6 == 0) goto L7c
            r1 = r6
        L18:
            com.bytedance.android.shopping.store.hybrid.entity.PreLoadShopInfo r0 = r9.getShopInfo()
            if (r0 == 0) goto L49
            java.lang.Integer r5 = r0.getShopType()
            com.bytedance.android.shopping.store.home.api.ShopType r0 = com.bytedance.android.shopping.store.home.api.ShopType.WHITE_BRAND
            int r4 = r0.getType()
            if (r5 == 0) goto L49
            int r0 = r5.intValue()
            if (r0 != r4) goto L49
            boolean r0 = X.C0NV6.LIZJ
            if (r0 == 0) goto L49
            com.bytedance.android.shopping.store.home.api.ShopType r0 = com.bytedance.android.shopping.store.home.api.ShopType.WHITE_BRAND
            int r0 = r0.getType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.setShopType(r0)
            java.lang.Class<X.0NYG> r0 = X.C0NYG.class
            X.C599930NYe.LIZJ(r1, r2, r3, r0)
        L46:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L49:
            com.bytedance.android.shopping.store.hybrid.entity.PreLoadShopInfo r0 = r9.getShopInfo()
            if (r0 == 0) goto L78
            java.lang.Integer r5 = r0.getShopType()
            com.bytedance.android.shopping.store.home.api.ShopType r0 = com.bytedance.android.shopping.store.home.api.ShopType.RED_MAN
            int r4 = r0.getType()
            if (r5 == 0) goto L78
            int r0 = r5.intValue()
            if (r0 != r4) goto L78
            boolean r0 = X.C0NV6.LIZ
            if (r0 == 0) goto L78
            com.bytedance.android.shopping.store.home.api.ShopType r0 = com.bytedance.android.shopping.store.home.api.ShopType.RED_MAN
            int r0 = r0.getType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.setShopType(r0)
            java.lang.Class<X.0NYF> r0 = X.C0NYF.class
            X.C599930NYe.LIZJ(r1, r2, r3, r0)
            goto L46
        L78:
            com.bytedance.android.shopping.store.router.ShopHelper.LIZIZ(r7, r2, r6, r3)
            goto L46
        L7c:
            r1 = r7
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS92S0400000_14.invoke$12(kotlin.jvm.internal.ALambdaS92S0400000_14, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS92S0400000_14 aLambdaS92S0400000_14, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Runnable) aLambdaS92S0400000_14.l2).run();
        ((ECCustomizedElementView) aLambdaS92S0400000_14.l3).f = null;
        Function1 function1 = (Function1) aLambdaS92S0400000_14.l0;
        ArrayList arrayList = (ArrayList) aLambdaS92S0400000_14.l1;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object third = ((Triple) it2.next()).getThird();
            if (third != null) {
                arrayList2.add(third);
            }
        }
        Object objInvoke = function1.invoke(arrayList2);
        ECCustomizedElementView eCCustomizedElementView = (ECCustomizedElementView) aLambdaS92S0400000_14.l3;
        Animator animator = (Animator) objInvoke;
        eCCustomizedElementView.g = animator;
        ALambdaS898S0100000_14 aLambdaS898S0100000_14 = new ALambdaS898S0100000_14(eCCustomizedElementView, 59);
        Intrinsics.checkNotNullParameter(animator, "<this>");
        TimonTransmit.android_animation_Animator_addListener(animator, new C2031807qr(aLambdaS898S0100000_14));
        animator.start();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS92S0400000_14 r3, java.lang.Object r4) {
        /*
            java.lang.Integer r4 = (java.lang.Integer) r4
            com.bytedance.android.ec.sdk.log.ECLogService r1 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            java.lang.String r0 = "BottomRightKMPCardManager"
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r2 = r1.tag(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "in hideExplainCard, ecom_disable_explain_card_anim decision is "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r0)
            if (r4 == 0) goto L48
            int r1 = r4.intValue()
            r0 = 1
            if (r1 != r0) goto L30
            java.lang.Object r0 = r3.l0
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r0.invoke()
        L2d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L30:
            int r0 = r4.intValue()
            if (r0 != 0) goto L48
            java.lang.Object r0 = r3.l3
            X.0OUA r0 = (X.C0OUA) r0
            X.0OV6 r2 = r0.LIZLLL
            java.lang.Object r1 = r3.l2
            android.view.View r1 = (android.view.View) r1
            java.lang.Object r0 = r3.l0
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            X.C1365450lWm.LIZ(r1, r2, r0)
            goto L2d
        L48:
            java.lang.Object r0 = r3.l1
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r0.run()
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS92S0400000_14.invoke$5(kotlin.jvm.internal.ALambdaS92S0400000_14, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS92S0400000_14 r3, java.lang.Object r4) {
        /*
            java.lang.Integer r4 = (java.lang.Integer) r4
            com.bytedance.android.ec.sdk.log.ECLogService r1 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            java.lang.String r0 = "BottomRightCardManager"
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r2 = r1.tag(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "in hideExplainCard, ecom_disable_explain_card_anim decision is "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r0)
            if (r4 == 0) goto L48
            int r1 = r4.intValue()
            r0 = 1
            if (r1 != r0) goto L30
            java.lang.Object r0 = r3.l0
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r0.invoke()
        L2d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L30:
            int r0 = r4.intValue()
            if (r0 != 0) goto L48
            java.lang.Object r0 = r3.l3
            com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.ExplainCardWidgetController r0 = (com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.ExplainCardWidgetController) r0
            X.0OV6 r2 = r0.LJII
            java.lang.Object r1 = r3.l2
            android.view.View r1 = (android.view.View) r1
            java.lang.Object r0 = r3.l0
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            X.C1365450lWm.LIZ(r1, r2, r0)
            goto L2d
        L48:
            java.lang.Object r0 = r3.l1
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r0.run()
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS92S0400000_14.invoke$6(kotlin.jvm.internal.ALambdaS92S0400000_14, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$7(kotlin.jvm.internal.ALambdaS92S0400000_14 r3, java.lang.Object r4) {
        /*
            java.lang.Integer r4 = (java.lang.Integer) r4
            com.bytedance.android.ec.sdk.log.ECLogService r1 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            java.lang.String r0 = "RelatedCardWidgetController"
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r2 = r1.tag(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "in hideExplainCard, ecom_disable_explain_card_anim decision is "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r0)
            if (r4 == 0) goto L48
            int r1 = r4.intValue()
            r0 = 1
            if (r1 != r0) goto L30
            java.lang.Object r0 = r3.l0
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r0.invoke()
        L2d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L30:
            int r0 = r4.intValue()
            if (r0 != 0) goto L48
            java.lang.Object r0 = r3.l3
            com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.RelatedCardWidgetController r0 = (com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.RelatedCardWidgetController) r0
            X.0OV6 r2 = r0.LJI
            java.lang.Object r1 = r3.l2
            android.view.View r1 = (android.view.View) r1
            java.lang.Object r0 = r3.l0
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            X.C1365450lWm.LIZ(r1, r2, r0)
            goto L2d
        L48:
            java.lang.Object r0 = r3.l1
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r0.run()
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS92S0400000_14.invoke$7(kotlin.jvm.internal.ALambdaS92S0400000_14, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS92S0400000_14 aLambdaS92S0400000_14, Object obj) {
        AbstractC623850OSe abstractC623850OSe;
        String roomId;
        String roomUniqueKey;
        String roomId2;
        String roomUniqueKey2;
        SkuShowAndDismissState state = (SkuShowAndDismissState) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        if (!state.isShow()) {
            SkuRestoreState restoreState = state.getRestoreState();
            if (restoreState != null) {
                C0OPN c0opn = (C0OPN) aLambdaS92S0400000_14.l0;
                PromotionJumpDispatcher promotionJumpDispatcher = (PromotionJumpDispatcher) aLambdaS92S0400000_14.l3;
                String[] selectSkuKeys = restoreState.getSelectSkuKeys();
                long productCount = restoreState.getProductCount();
                String str = c0opn.LJFF;
                if (str != null) {
                    promotionJumpDispatcher.LIZLLL.updateSkuRestoreStateMap(str, selectSkuKeys, productCount);
                }
            }
            PageParams pageParams = (PageParams) ((PromotionParams) aLambdaS92S0400000_14.l2).getParamsModel(Reflection.getOrCreateKotlinClass(PageParams.class));
            if (pageParams != null && (abstractC623850OSe = pageParams.d) != null && Intrinsics.areEqual(abstractC623850OSe, C624000OSt.LIZIZ)) {
                LiveRoomParams liveRoomParams = (LiveRoomParams) aLambdaS92S0400000_14.l1;
                ECLogService.INSTANCE.tag("LiveAddCart").i("clear cart loc for search card add cart");
                if (liveRoomParams != null) {
                    roomId = liveRoomParams.getRoomId();
                    roomUniqueKey = liveRoomParams.getRoomUniqueKey();
                } else {
                    roomId = null;
                    roomUniqueKey = null;
                }
                ControllerCenter.LJIIIIZZ(roomId, roomUniqueKey).LLJJIJIIJIL(null);
                if (liveRoomParams != null) {
                    roomId2 = liveRoomParams.getRoomId();
                    roomUniqueKey2 = liveRoomParams.getRoomUniqueKey();
                } else {
                    roomId2 = null;
                    roomUniqueKey2 = null;
                }
                ControllerCenter.LJIIIIZZ(roomId2, roomUniqueKey2).LLJJIJIL(null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS92S0400000_14 aLambdaS92S0400000_14, Object obj) {
        String title;
        ECRitTag eCRitTag;
        String roomSchema;
        C0OFI c0ofi;
        List<ECRitTag> commentaryTags;
        C0OF1 setState = (C0OF1) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C0OFG c0ofg = new C0OFG((ECUIPromotion) aLambdaS92S0400000_14.l1, 2);
        ExplainPlaybackVideoInfo videoInfo = ((ExplainReplayResponse) aLambdaS92S0400000_14.l0).getVideoInfo();
        if (videoInfo == null || (title = videoInfo.getTitle()) == null) {
            ECReplayVideo eCReplayVideo = (ECReplayVideo) aLambdaS92S0400000_14.l2;
            if (eCReplayVideo != null) {
                title = eCReplayVideo.getTitle();
            } else {
                title = null;
            }
        }
        ExplainReplayResponse explainReplayResponse = (ExplainReplayResponse) aLambdaS92S0400000_14.l0;
        if (explainReplayResponse != null && (commentaryTags = explainReplayResponse.getCommentaryTags()) != null) {
            eCRitTag = (ECRitTag) CollectionsKt___CollectionsKt.getOrNull(commentaryTags, 0);
        } else {
            eCRitTag = null;
        }
        ExplainPlaybackViewModel explainPlaybackViewModel = (ExplainPlaybackViewModel) aLambdaS92S0400000_14.l3;
        boolean z = explainPlaybackViewModel.g;
        ExplainPlaybackFinalParams explainPlaybackFinalParams = explainPlaybackViewModel.i;
        if (explainPlaybackFinalParams != null) {
            roomSchema = explainPlaybackFinalParams.getRoomSchema();
        } else {
            roomSchema = null;
        }
        C620240OEh c620240OEh = new C620240OEh(z, roomSchema);
        C620270OEk c620270OEk = new C620270OEk(((ExplainReplayResponse) aLambdaS92S0400000_14.l0).getRoomTitle(), ((ExplainReplayResponse) aLambdaS92S0400000_14.l0).getRoomSchemaV2());
        C620380OEv c620380OEv = new C620380OEv(((ExplainReplayResponse) aLambdaS92S0400000_14.l0).getReplayViewCnt());
        ExplainPlaybackViewModel explainPlaybackViewModel2 = (ExplainPlaybackViewModel) aLambdaS92S0400000_14.l3;
        ExplainReplayResponse explainReplayResponse2 = (ExplainReplayResponse) aLambdaS92S0400000_14.l0;
        explainPlaybackViewModel2.getClass();
        if (ExplainPlaybackUtils.LIZLLL()) {
            c0ofi = new C0OFI(null, false);
        } else {
            c0ofi = new C0OFI(explainReplayResponse2.getAuthorInfo(), true);
        }
        return C0OF1.LIZ(setState, false, false, null, c0ofg, null, title, eCRitTag, c620240OEh, null, c0ofi, c620380OEv, c620270OEk, ((ExplainReplayResponse) aLambdaS92S0400000_14.l0).getReplayCards(), null, null, ((ExplainReplayResponse) aLambdaS92S0400000_14.l0).LIZ(), 24855);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS92S0400000_14 aLambdaS92S0400000_14, Object obj) {
        C0OXX c0oxxLIZIZ;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ECButton eCButton = (ECButton) aLambdaS92S0400000_14.l0;
        BtmModel btmModelLIZLLL = BtmUtilsKt.LIZLLL(PageFinder.via((View) eCButton), "a1.b0715.c9204.d353231");
        PromotionParams promotionParams = (PromotionParams) ((LivePromotionListExplainBarPresenter) aLambdaS92S0400000_14.l3).LLJJL().hl1().buildParams(Reflection.getOrCreateKotlinClass(PromotionParams.class), new PromotionParams.Factory((ECUIPromotionV2) aLambdaS92S0400000_14.l2));
        C0OXX c0oxxLLJLLL = ((LivePromotionListExplainBarPresenter) aLambdaS92S0400000_14.l3).LLJLLL("button", btmModelLIZLLL);
        IPromotionJumpDispatcher iPromotionJumpDispatcher = ((LivePromotionListExplainBarPresenter) aLambdaS92S0400000_14.l3).LLJJL().q;
        if (iPromotionJumpDispatcher != null) {
            iPromotionJumpDispatcher.LIZJ(promotionParams, "button", true, "a1.b0715.c9204.d353231", null, eCButton, true);
        }
        C0A42 c0a42LIZ = ((C0ONH) aLambdaS92S0400000_14.l1).LIZ();
        if (c0a42LIZ != null) {
            LivePromotionListExplainBarPresenter livePromotionListExplainBarPresenter = (LivePromotionListExplainBarPresenter) aLambdaS92S0400000_14.l3;
            if (c0oxxLLJLLL != null) {
                c0oxxLLJLLL.LIZIZ("check_explain_bar", null, true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action", c0a42LIZ)), null, null);
            }
            IPromotionJumpDispatcher iPromotionJumpDispatcher2 = livePromotionListExplainBarPresenter.LLJJL().q;
            if (iPromotionJumpDispatcher2 != null) {
                iPromotionJumpDispatcher2.LIZIZ(0, 0, -1, livePromotionListExplainBarPresenter.getQContext().context(), btmModelLIZLLL, null, promotionParams, c0a42LIZ, null, c0oxxLLJLLL, 1, "button");
            }
        } else if (c0oxxLLJLLL != null && (c0oxxLIZIZ = c0oxxLLJLLL.LIZIZ("check_explain_bar", "action_is_null", false, null, null, null)) != null) {
            c0oxxLIZIZ.LIZLLL(false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS92S0400000_14(Function0 function0, Function0<Unit> function02, ExplainCardWidgetController explainCardWidgetController, View view, Runnable runnable) {
        super(1);
        this.$t = runnable;
        this.l0 = function0;
        this.l3 = function02;
        this.l2 = explainCardWidgetController;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS92S0400000_14(Function0 function0, Function0<Unit> function02, RelatedCardWidgetController relatedCardWidgetController, View view, Runnable runnable) {
        super(1);
        this.$t = runnable;
        this.l0 = function0;
        this.l3 = function02;
        this.l2 = relatedCardWidgetController;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S0400000_14(ECButton eCButton, LivePromotionListExplainBarPresenter livePromotionListExplainBarPresenter, ECUIPromotionV2 eCUIPromotionV2, C0ONH c0onh, int i) {
        super(1);
        this.$t = i;
        this.l0 = eCButton;
        this.l3 = livePromotionListExplainBarPresenter;
        this.l2 = eCUIPromotionV2;
        this.l1 = c0onh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS92S0400000_14(Function0 function0, Function0<Unit> function02, C0OUA c0oua, View view, Runnable runnable) {
        super(1);
        this.$t = runnable;
        this.l0 = function0;
        this.l3 = function02;
        this.l2 = c0oua;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS92S0400000_14(Ref.IntRef intRef, Ref.IntRef intRef2, List<? extends Map<String, ? extends Object>> list, C584940Mq9 c584940Mq9, Ref.ObjectRef<Map<String, Object>> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l0 = intRef;
        this.l3 = intRef2;
        this.l1 = list;
        this.l2 = c584940Mq9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS92S0400000_14(C586530Msi c586530Msi, C586530Msi c586530Msi2, ECMallFeed eCMallFeed, Function0<Boolean> function0, Function0<Unit> function02) {
        super(1);
        this.$t = function02;
        this.l0 = c586530Msi;
        this.l3 = c586530Msi2;
        this.l1 = eCMallFeed;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS92S0400000_14(Ref.IntRef intRef, Ref.IntRef intRef2, List<? extends Map<String, ? extends Object>> list, ECMallFeed eCMallFeed, Map<String, ? extends Object> map) {
        super(1);
        this.$t = map;
        this.l0 = intRef;
        this.l2 = intRef2;
        this.l3 = list;
        this.l1 = eCMallFeed;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S0400000_14(Activity activity, ECStoreParam eCStoreParam, FragmentActivity fragmentActivity, Uri uri, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l2 = eCStoreParam;
        this.l1 = fragmentActivity;
        this.l3 = uri;
    }
}
