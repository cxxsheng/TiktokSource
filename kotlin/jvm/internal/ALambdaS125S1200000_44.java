package kotlin.jvm.internal;

import X.C1835810xlQ;
import android.content.Context;
import com.ss.android.ugc.aweme.base.ui.anchor.AnchorsServiceImpl;
import com.ss.android.ugc.aweme.commercialize.anchors.AnchorService;
import com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback;
import com.ss.android.ugc.aweme.dislike.presenter.FeedDislikeBasePresenter;
import com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.risk.RiskInfoUpdateService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes40.dex */
public class ALambdaS125S1200000_44 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS125S1200000_44 aLambdaS125S1200000_44, Object obj) {
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj;
        if (c1835810xlQ == null || c1835810xlQ.LIZ == 0) {
            ((AnchorService) aLambdaS125S1200000_44.l2).handleStartChatResult((Aweme) aLambdaS125S1200000_44.l1, aLambdaS125S1200000_44.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS125S1200000_44 aLambdaS125S1200000_44, Object obj) {
        ((FeedDislikeBasePresenter) aLambdaS125S1200000_44.l2).LJJJLL((Context) aLambdaS125S1200000_44.l1, aLambdaS125S1200000_44.s0, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS125S1200000_44 aLambdaS125S1200000_44, Object obj) {
        ((Function1) aLambdaS125S1200000_44.l1).invoke((Throwable) obj);
        ((RiskInfoUpdateService) aLambdaS125S1200000_44.l2).LJJJLZIJ().remove(aLambdaS125S1200000_44.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS125S1200000_44 aLambdaS125S1200000_44, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (Intrinsics.areEqual(aLambdaS125S1200000_44.s0, "draw_ad")) {
            if (!zBooleanValue && !((Ref.BooleanRef) aLambdaS125S1200000_44.l2).element) {
                AnchorsServiceImpl.LIZ().setOtherAnchorIsPlaying();
            }
            AnchorsServiceImpl.LIZ().tryPauseVideo("homepage_hot");
        }
        ICommercializeFlowFeedCallback iCommercializeFlowFeedCallback = (ICommercializeFlowFeedCallback) aLambdaS125S1200000_44.l1;
        if (iCommercializeFlowFeedCallback != null && !iCommercializeFlowFeedCallback.LIZJ()) {
            ((ICommercializeFlowFeedCallback) aLambdaS125S1200000_44.l1).pauseVideo();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS125S1200000_44(Function1 function1, Function1<? super Throwable, Unit> function12, RiskInfoUpdateService riskInfoUpdateService, String str) {
        super(1);
        this.$t = str;
        this.l1 = function1;
        this.l2 = function12;
        this.s0 = riskInfoUpdateService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS125S1200000_44(FeedDislikeBasePresenter feedDislikeBasePresenter, Context context, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = feedDislikeBasePresenter;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS125S1200000_44(AnchorService anchorService, Aweme aweme, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = anchorService;
        this.l1 = aweme;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS125S1200000_44(String str, Ref.BooleanRef booleanRef, ICommercializeFlowFeedCallback iCommercializeFlowFeedCallback, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = booleanRef;
        this.l1 = iCommercializeFlowFeedCallback;
    }
}
