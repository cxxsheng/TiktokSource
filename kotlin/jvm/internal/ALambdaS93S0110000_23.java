package kotlin.jvm.internal;

import X.C1019490cWm;
import X.C1020750cYo;
import X.C1D5L;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import X.InterfaceC990540bm5;
import X.InterfaceC991150bn4;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.ugc.aweme.cube.preload.LynxTemplatePreLoader;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.play.NearbyC2FeedPlayStrategy;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.play.GuessLikeFeedPlayStrategy;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.NearbyTabPopupMenu;
import com.ss.android.ugc.aweme.familiar.repetition.FamiliarRepetitionFeedDeteriorationBeat;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModelUtils;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes17.dex */
public class ALambdaS93S0110000_23 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS93S0110000_23 aLambdaS93S0110000_23, Object obj) {
        ((NearbyTabPopupMenu) aLambdaS93S0110000_23.l0).LJIIL((NearbyCities) obj, aLambdaS93S0110000_23.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS93S0110000_23 aLambdaS93S0110000_23, Object obj) {
        ((NearbyTabPopupMenu) aLambdaS93S0110000_23.l0).LJIIL((NearbyCities) obj, aLambdaS93S0110000_23.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS93S0110000_23 aLambdaS93S0110000_23, Object obj) {
        InterfaceC990540bm5 playAction = (InterfaceC990540bm5) obj;
        Intrinsics.checkNotNullParameter(playAction, "$this$playAction");
        ((NearbyC2FeedPlayStrategy) aLambdaS93S0110000_23.l0).f = playAction;
        playAction.play(aLambdaS93S0110000_23.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS93S0110000_23 aLambdaS93S0110000_23, Object obj) {
        InterfaceC991150bn4 playAction = (InterfaceC991150bn4) obj;
        Intrinsics.checkNotNullParameter(playAction, "$this$playAction");
        if (!Intrinsics.areEqual(playAction, ((GuessLikeFeedPlayStrategy) aLambdaS93S0110000_23.l0).LJ) || aLambdaS93S0110000_23.z1) {
            InterfaceC991150bn4 interfaceC991150bn4 = ((GuessLikeFeedPlayStrategy) aLambdaS93S0110000_23.l0).LJ;
            if (interfaceC991150bn4 != null) {
                interfaceC991150bn4.stop();
            }
            ((GuessLikeFeedPlayStrategy) aLambdaS93S0110000_23.l0).LJ = null;
        }
        ((GuessLikeFeedPlayStrategy) aLambdaS93S0110000_23.l0).LJ = playAction;
        if (!playAction.isPlaying()) {
            playAction.play(aLambdaS93S0110000_23.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS93S0110000_23 aLambdaS93S0110000_23, Object obj) {
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1019490cWm.LIZIZ((String) CollectionsKt___CollectionsKt.first((List) aLambdaS93S0110000_23.l0), "preDownload", it);
        boolean z = aLambdaS93S0110000_23.z1;
        List list = (List) aLambdaS93S0110000_23.l0;
        if (z) {
            try {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    LynxTemplatePreLoader.LJ((String) it2.next());
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.pre1.LynxTemplatePreLoader$getTemplateFromNet$1$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS93S0110000_23 aLambdaS93S0110000_23, Object obj) {
        boolean z;
        FamiliarFeed it = (FamiliarFeed) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FamiliarFeedModelUtils.INSTANCE.getClass();
        if (FamiliarFeedModelUtils.LJII(it) && !((BaseFamiliarModel) ((InterfaceC1020340cY9) aLambdaS93S0110000_23.l0).LIZIZ()).LJJLIIIJLJLI(it)) {
            if (aLambdaS93S0110000_23.z1 && FamiliarRepetitionFeedDeteriorationBeat.LJ.LIZIZ()) {
                ((C1D5L) FamiliarRepetitionFeedDeteriorationBeat.LJFF.getValue()).trigger();
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS93S0110000_23(NearbyTabPopupMenu nearbyTabPopupMenu, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = nearbyTabPopupMenu;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS93S0110000_23(NearbyC2FeedPlayStrategy nearbyC2FeedPlayStrategy, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = nearbyC2FeedPlayStrategy;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS93S0110000_23(GuessLikeFeedPlayStrategy guessLikeFeedPlayStrategy, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = guessLikeFeedPlayStrategy;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS93S0110000_23(List list, List<String> list2, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = list;
        this.z1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS93S0110000_23(InterfaceC1020340cY9 interfaceC1020340cY9, InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY92, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = interfaceC1020340cY9;
        this.z1 = interfaceC1020340cY92;
    }
}
