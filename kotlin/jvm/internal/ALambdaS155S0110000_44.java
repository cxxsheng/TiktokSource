package kotlin.jvm.internal;

import X.C21558619In;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkPresenter;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.interaction.quick.FeedStoryDiggPresenter;
import com.ss.android.ugc.aweme.interaction.quick.view.FeedStoryMultiDiggView;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.playable.feed.module.FeedPlayablePresenter;
import com.ss.android.ugc.aweme.playable.feed.module.FeedPlayablePresenter$showPlayableMaskView$1;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.FriendInteractionDiggStruct;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes40.dex */
public class ALambdaS155S0110000_44 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS155S0110000_44 aLambdaS155S0110000_44) {
        ((FeedAnchorFrameworkPresenter) aLambdaS155S0110000_44.l0).o0(aLambdaS155S0110000_44.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS155S0110000_44 aLambdaS155S0110000_44) {
        AsyncQuery asyncQuery = (AsyncQuery) aLambdaS155S0110000_44.l0;
        boolean z = aLambdaS155S0110000_44.z1;
        View view = asyncQuery.LIZ;
        if (view != null) {
            view.setEnabled(z);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS155S0110000_44 aLambdaS155S0110000_44) {
        View view = ((AsyncQuery) aLambdaS155S0110000_44.l0).LIZ;
        if (view != null) {
            view.setSelected(aLambdaS155S0110000_44.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS155S0110000_44 aLambdaS155S0110000_44) {
        AwemeRawAd awemeRawAd;
        CoroutineScope coroutineScope;
        FeedPlayablePresenter feedPlayablePresenter = (FeedPlayablePresenter) aLambdaS155S0110000_44.l0;
        boolean z = aLambdaS155S0110000_44.z1;
        C21558619In c21558619In = feedPlayablePresenter.a;
        if (c21558619In != null && (awemeRawAd = c21558619In.e) != null && (coroutineScope = feedPlayablePresenter.P) != null) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FeedPlayablePresenter$showPlayableMaskView$1(feedPlayablePresenter, z, awemeRawAd, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS155S0110000_44 aLambdaS155S0110000_44) {
        FeedStoryMultiDiggView feedStoryMultiDiggView;
        FeedStoryMultiDiggView feedStoryMultiDiggView2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        List<FriendInteractionDiggStruct> diggList;
        FeedStoryMultiDiggView feedStoryMultiDiggView3;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAlpha2;
        ViewPropertyAnimator duration2;
        FeedStoryMultiDiggView feedStoryMultiDiggView4 = ((FeedStoryDiggPresenter) aLambdaS155S0110000_44.l0).a;
        if (feedStoryMultiDiggView4 != null) {
            feedStoryMultiDiggView4.LJ(aLambdaS155S0110000_44.z1);
        }
        if (aLambdaS155S0110000_44.z1 && ((feedStoryMultiDiggView3 = ((FeedStoryDiggPresenter) aLambdaS155S0110000_44.l0).a) == null || feedStoryMultiDiggView3.getParent() == null)) {
            FeedStoryMultiDiggView feedStoryMultiDiggView5 = ((FeedStoryDiggPresenter) aLambdaS155S0110000_44.l0).a;
            if (feedStoryMultiDiggView5 != null) {
                feedStoryMultiDiggView5.setAlpha(0.0f);
            }
            FeedStoryDiggPresenter feedStoryDiggPresenter = (FeedStoryDiggPresenter) aLambdaS155S0110000_44.l0;
            LinearLayout linearLayout = feedStoryDiggPresenter.b;
            if (linearLayout != null) {
                linearLayout.addView(feedStoryDiggPresenter.a);
            }
            FeedStoryMultiDiggView feedStoryMultiDiggView6 = ((FeedStoryDiggPresenter) aLambdaS155S0110000_44.l0).a;
            if (feedStoryMultiDiggView6 != null && (viewPropertyAnimatorAnimate2 = feedStoryMultiDiggView6.animate()) != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate2.alpha(1.0f)) != null && (duration2 = viewPropertyAnimatorAlpha2.setDuration(100L)) != null) {
                duration2.start();
            }
        } else if (!aLambdaS155S0110000_44.z1 && (((feedStoryMultiDiggView = ((FeedStoryDiggPresenter) aLambdaS155S0110000_44.l0).a) == null || (diggList = feedStoryMultiDiggView.getDiggList()) == null || diggList.isEmpty()) && (feedStoryMultiDiggView2 = ((FeedStoryDiggPresenter) aLambdaS155S0110000_44.l0).a) != null && (viewPropertyAnimatorAnimate = feedStoryMultiDiggView2.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(100L)) != null)) {
            final FeedStoryDiggPresenter feedStoryDiggPresenter2 = (FeedStoryDiggPresenter) aLambdaS155S0110000_44.l0;
            ViewPropertyAnimator viewPropertyAnimatorWithEndAction = duration.withEndAction(new Runnable() { // from class: X.19eT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LinearLayout linearLayout2 = feedStoryDiggPresenter2.b;
                    if (linearLayout2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout2);
                    }
                }
            });
            if (viewPropertyAnimatorWithEndAction != null) {
                viewPropertyAnimatorWithEndAction.start();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S0110000_44(FeedPlayablePresenter feedPlayablePresenter, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedPlayablePresenter;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S0110000_44(AsyncQuery asyncQuery, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = asyncQuery;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S0110000_44(FeedAnchorFrameworkPresenter feedAnchorFrameworkPresenter, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedAnchorFrameworkPresenter;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S0110000_44(FeedStoryDiggPresenter feedStoryDiggPresenter, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedStoryDiggPresenter;
        this.z1 = z;
    }
}
