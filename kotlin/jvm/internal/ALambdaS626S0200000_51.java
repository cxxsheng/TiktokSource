package kotlin.jvm.internal;

import X.C0OP6;
import X.C0UOZ;
import X.C1365450lWm;
import X.C1GMA;
import X.C2348651Gpw;
import X.C2348711Gq2;
import X.C622090OLk;
import android.view.View;
import com.bytedance.android.ec.model.response.IconItem;
import com.bytedance.android.ec.model.response.IconShowStrategy;
import com.bytedance.android.ec.model.response.LocalIconState;
import com.bytedance.android.livesdk.livecommerce.iron.ui.IronPromotionListBackgroundView;
import com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListListingPresenter;
import com.bytedance.android.livesdk.livecommerce.room.coupon.EnterRequestHandler;
import com.bytedance.android.livesdk.livecommerce.room.widgets.anim.BottomRightAnimController;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiEditDialog;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes48.dex */
public class ALambdaS626S0200000_51 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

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
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS626S0200000_51(DanmuEmojiEditDialog danmuEmojiEditDialog, C0UOZ c0uoz, int i) {
        super(2);
        this.$t = i;
        this.l1 = danmuEmojiEditDialog;
        this.l0 = c0uoz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS626S0200000_51(IronPromotionListBackgroundView ironPromotionListBackgroundView, C622090OLk c622090OLk, int i) {
        super(2);
        this.$t = i;
        this.l1 = ironPromotionListBackgroundView;
        this.l0 = c622090OLk;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS626S0200000_51 aLambdaS626S0200000_51, Object obj, Object obj2) {
        ((IronPromotionListBackgroundView) aLambdaS626S0200000_51.l1).LIZLLL((C1GMA) obj, (String) obj2, (C622090OLk) aLambdaS626S0200000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS626S0200000_51 aLambdaS626S0200000_51, Object obj, Object obj2) {
        ((IronPromotionListBackgroundView) aLambdaS626S0200000_51.l1).LIZLLL((C1GMA) obj, (String) obj2, (C622090OLk) aLambdaS626S0200000_51.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS626S0200000_51(LivePromotionListListingPresenter livePromotionListListingPresenter, LivePromotionListListingPresenter livePromotionListListingPresenter2, Function0<Unit> function0) {
        super(2);
        this.$t = function0;
        this.l1 = livePromotionListListingPresenter;
        this.l0 = livePromotionListListingPresenter2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS626S0200000_51 aLambdaS626S0200000_51, Object obj, Object obj2) {
        Function0 function0;
        View view = (View) obj;
        C0OP6 promotion = (C0OP6) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        if (!((LivePromotionListListingPresenter) aLambdaS626S0200000_51.l1).LLJJL().al1(view, promotion, (Function0) aLambdaS626S0200000_51.l0) && (function0 = (Function0) aLambdaS626S0200000_51.l0) != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS626S0200000_51 aLambdaS626S0200000_51, Object obj, Object obj2) {
        View animView = (View) obj;
        Function0 onEnd = (Function0) obj2;
        Intrinsics.checkNotNullParameter(animView, "animView");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        Function0 function0 = (Function0) aLambdaS626S0200000_51.l0;
        if (function0 != null) {
            function0.invoke();
        }
        C1365450lWm.LIZ(animView, ((BottomRightAnimController) aLambdaS626S0200000_51.l1).LIZ, onEnd);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS626S0200000_51 aLambdaS626S0200000_51, Object obj, Object obj2) {
        View animView = (View) obj;
        Function0 onEnd = (Function0) obj2;
        Intrinsics.checkNotNullParameter(animView, "animView");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        Function0 function0 = (Function0) aLambdaS626S0200000_51.l0;
        if (function0 != null) {
            function0.invoke();
        }
        C1365450lWm.LIZJ(animView, ((BottomRightAnimController) aLambdaS626S0200000_51.l1).LIZ, onEnd, AFLambdaS349S0000000_51.get$arr$(37));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS626S0200000_51 aLambdaS626S0200000_51, Object obj, Object obj2) {
        Emoji emoji = (Emoji) obj;
        String localPath = (String) obj2;
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        DanmuEmojiUtil.LJIIL("update unloadedEmojiMap");
        ((DanmuEmojiEditDialog) aLambdaS626S0200000_51.l1).unloadedEmojiMap.put((C0UOZ) aLambdaS626S0200000_51.l0, new C2348711Gq2(emoji, localPath));
        DanmuEmojiEditDialog danmuEmojiEditDialog = (DanmuEmojiEditDialog) aLambdaS626S0200000_51.l1;
        C2348651Gpw c2348651Gpw = danmuEmojiEditDialog.danmuEmojiMob;
        c2348651Gpw.LIZIZ = 1;
        danmuEmojiEditDialog.logDanmuEmojiTech(c2348651Gpw);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS626S0200000_51(Function0 function0, Function0<Unit> function02, BottomRightAnimController bottomRightAnimController) {
        super(2);
        this.$t = bottomRightAnimController;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS626S0200000_51 aLambdaS626S0200000_51, Object obj, Object obj2) {
        LocalIconState localIconState = (LocalIconState) obj;
        IconShowStrategy showStrategy = (IconShowStrategy) obj2;
        Intrinsics.checkNotNullParameter(localIconState, "localIconState");
        Intrinsics.checkNotNullParameter(showStrategy, "showStrategy");
        Lazy lazy = EnterRequestHandler.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        if (localIconState.getTotalTimes() < showStrategy.getTotalTimes() && localIconState.getCurRoomTimes() < showStrategy.getSingleTimes() && localIconState.getCurRoomSkipTimestamp() < jCurrentTimeMillis && localIconState.getSkipTimestamp() < jCurrentTimeMillis) {
            ((Ref.ObjectRef) aLambdaS626S0200000_51.l1).element = ((IconItem) aLambdaS626S0200000_51.l0).getAnimatedIcon();
            localIconState.setCurRoomTimes(localIconState.getCurRoomTimes() + 1);
            localIconState.setTotalTimes(localIconState.getTotalTimes() + 1);
            EnterRequestHandler.LJI((IconItem) aLambdaS626S0200000_51.l0);
        } else if (localIconState.getTotalTimes() >= showStrategy.getTotalTimes()) {
            localIconState.setOutOfTimes(true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS626S0200000_51(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, IconItem iconItem) {
        super(2);
        this.$t = iconItem;
        this.l1 = objectRef;
        this.l0 = objectRef2;
    }
}
