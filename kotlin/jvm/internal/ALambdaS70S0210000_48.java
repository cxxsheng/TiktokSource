package kotlin.jvm.internal;

import X.C194921117s;
import X.C1DRJ;
import X.C2242311Cio;
import X.C2242671CjO;
import X.C2259601DPn;
import X.C2259781DQf;
import X.C693502gU;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.menu.DuxPopoverEntranceMenuView;
import com.bytedance.im.mangguo.answer.IMGuessFacialFragment;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.aimusic.AIChooseMusicManager;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility;
import com.ss.android.ugc.aweme.socialnotice.bean.AdditionalComment;
import com.ss.android.ugc.aweme.socialnotice.bean.AtMe;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.story.StoryFeedPageParam;
import io.reactivex.ObservableEmitter;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public class ALambdaS70S0210000_48 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS70S0210000_48 aLambdaS70S0210000_48, Object obj) {
        String desc = (String) obj;
        Intrinsics.checkNotNullParameter(desc, "desc");
        ((PaymentAdUnlockAbility) aLambdaS70S0210000_48.l1).LJJJLIIL(desc, (Map) aLambdaS70S0210000_48.l0, aLambdaS70S0210000_48.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS70S0210000_48 aLambdaS70S0210000_48, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((IMGuessFacialFragment) aLambdaS70S0210000_48.l1).GV().LJIJJ(!aLambdaS70S0210000_48.z2);
        ((IMGuessFacialFragment) aLambdaS70S0210000_48.l1).HV().LJIJJ(!aLambdaS70S0210000_48.z2);
        ((IMGuessFacialFragment) aLambdaS70S0210000_48.l1).IV().LJIJJ(!aLambdaS70S0210000_48.z2);
        C693502gU.LIZ("IMGuessFacialFragment-moreView-mute-click", new ALambdaS53S0010000_1(aLambdaS70S0210000_48.z2, 3));
        DuxPopover duxPopover = ((IMGuessFacialFragment) aLambdaS70S0210000_48.l1).K;
        if (duxPopover != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS70S0210000_48 aLambdaS70S0210000_48, Object obj) {
        Integer numValueOf;
        C2259781DQf c2259781DQf = (C2259781DQf) obj;
        AIChooseMusicManager aIChooseMusicManager = (AIChooseMusicManager) aLambdaS70S0210000_48.l1;
        List<MusicBuzModel> list = c2259781DQf.LIZ;
        Boolean bool = c2259781DQf.LJ;
        Intrinsics.checkNotNullExpressionValue(bool, "getHasMore(...)");
        aIChooseMusicManager.LIZIZ = new C1DRJ(list, bool.booleanValue(), 0L, 3);
        AIChooseMusicManager aIChooseMusicManager2 = (AIChooseMusicManager) aLambdaS70S0210000_48.l1;
        Integer num = c2259781DQf.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(num, "getCursor(...)");
        aIChooseMusicManager2.LIZJ = num.intValue();
        ObservableEmitter observableEmitter = (ObservableEmitter) aLambdaS70S0210000_48.l0;
        C1DRJ c1drj = ((AIChooseMusicManager) aLambdaS70S0210000_48.l1).LIZIZ;
        Intrinsics.checkNotNull(c1drj);
        observableEmitter.onNext(c1drj);
        AIChooseMusicManager aIChooseMusicManager3 = (AIChooseMusicManager) aLambdaS70S0210000_48.l1;
        PublishSubject<C1DRJ> publishSubject = aIChooseMusicManager3.LJIIIIZZ;
        C1DRJ c1drj2 = aIChooseMusicManager3.LIZIZ;
        Intrinsics.checkNotNull(c1drj2);
        publishSubject.onNext(c1drj2);
        ((AIChooseMusicManager) aLambdaS70S0210000_48.l1).LJIILL(false);
        if (aLambdaS70S0210000_48.z2) {
            C1DRJ c1drj3 = ((AIChooseMusicManager) aLambdaS70S0210000_48.l1).LIZIZ;
            if (c1drj3 != null) {
                numValueOf = Integer.valueOf((int) c1drj3.LIZJ);
            } else {
                numValueOf = null;
            }
            C2259601DPn.LIZ(numValueOf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS70S0210000_48 aLambdaS70S0210000_48, Object obj) {
        String aid;
        Comment comment;
        StoryFeedPageParam build = (StoryFeedPageParam) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        Aweme aweme = (Aweme) aLambdaS70S0210000_48.l0;
        String cid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        build.LIZLLL = aid;
        AtMe atMe = ((C2242671CjO) aLambdaS70S0210000_48.l1).Q.getAtMe();
        if (atMe != null && (comment = atMe.getComment()) != null) {
            cid = comment.getCid();
        }
        build.LJI = cid;
        build.setSource(1);
        build.setEnterFrom(C194921117s.LIZIZ.LIZJ());
        if (!aLambdaS70S0210000_48.z2) {
            build.LJIIZILJ = 1;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS70S0210000_48 aLambdaS70S0210000_48, Object obj) {
        String aid;
        Comment comment;
        StoryFeedPageParam build = (StoryFeedPageParam) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        Aweme aweme = (Aweme) aLambdaS70S0210000_48.l0;
        String cid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        build.LIZLLL = aid;
        AdditionalComment additionalCommentLIZ = C2242311Cio.LIZ((BaseNotice) aLambdaS70S0210000_48.l1);
        if (additionalCommentLIZ != null && (comment = additionalCommentLIZ.getComment()) != null) {
            cid = comment.getCid();
        }
        build.LJI = cid;
        build.setSource(1);
        build.setEnterFrom(C194921117s.LIZIZ.LIZJ());
        if (!aLambdaS70S0210000_48.z2) {
            build.LJIIZILJ = 1;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S0210000_48(IMGuessFacialFragment iMGuessFacialFragment, boolean z, DuxPopoverEntranceMenuView.Builder builder, int i) {
        super(1);
        this.$t = i;
        this.l1 = iMGuessFacialFragment;
        this.z2 = z;
        this.l0 = builder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS70S0210000_48(PaymentAdUnlockAbility paymentAdUnlockAbility, PaymentAdUnlockAbility paymentAdUnlockAbility2, boolean z, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l1 = paymentAdUnlockAbility;
        this.z2 = paymentAdUnlockAbility2;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS70S0210000_48(AIChooseMusicManager aIChooseMusicManager, AIChooseMusicManager aIChooseMusicManager2, ObservableEmitter<C1DRJ> observableEmitter, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l1 = aIChooseMusicManager;
        this.l0 = aIChooseMusicManager2;
        this.z2 = observableEmitter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S0210000_48(Aweme aweme, BaseNotice baseNotice, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = baseNotice;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S0210000_48(Aweme aweme, C2242671CjO c2242671CjO, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = c2242671CjO;
        this.z2 = z;
    }
}
