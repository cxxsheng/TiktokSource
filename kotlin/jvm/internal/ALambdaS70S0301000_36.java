package kotlin.jvm.internal;

import X.C1754720ved;
import X.C1848230y5S;
import X.C504990JkU;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.xr.fusion.view.FeedShareDisplayDelegate;
import com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.BusinessSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.viewmodel.UserActivePrivacyViewModel;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public class ALambdaS70S0301000_36 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS70S0301000_36 aLambdaS70S0301000_36) {
        ((BusinessSessionInteract) aLambdaS70S0301000_36.l2).LJIJI((View) aLambdaS70S0301000_36.l0, (View) aLambdaS70S0301000_36.l1, aLambdaS70S0301000_36.i3, 19, null);
        ((BusinessSessionInteract) aLambdaS70S0301000_36.l2).LJIJJLI("chat_disappear_click");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS70S0301000_36 aLambdaS70S0301000_36) {
        if (CollectionsKt___CollectionsKt.contains(((FeedShareDisplayDelegate) aLambdaS70S0301000_36.l2).c, ((MemberInfoDisplayView) ((View) aLambdaS70S0301000_36.l0)).getCurrentModel())) {
            if (((FeedShareDisplayDelegate) aLambdaS70S0301000_36.l2).f.invoke().booleanValue()) {
                ((FeedShareDisplayDelegate) aLambdaS70S0301000_36.l2).LIZLLL(aLambdaS70S0301000_36.i3, false, Boolean.FALSE, null);
            } else {
                ((FeedShareDisplayDelegate) aLambdaS70S0301000_36.l2).LIZLLL(aLambdaS70S0301000_36.i3, false, null, null);
            }
        }
        Function0 function0 = (Function0) aLambdaS70S0301000_36.l1;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS70S0301000_36 aLambdaS70S0301000_36) {
        ((UserActivePrivacyViewModel) aLambdaS70S0301000_36.l2).cl1();
        if (((C1848230y5S) aLambdaS70S0301000_36.l1).LIZ == 5) {
            ((UserActivePrivacyViewModel) aLambdaS70S0301000_36.l2).g.getClass();
            UserActiveStatusManager.LJJIJIIJIL(true, true);
            if (Intrinsics.areEqual(((C1848230y5S) aLambdaS70S0301000_36.l1).LJII, "popup") && !((FragmentActivity) aLambdaS70S0301000_36.l0).isFinishing()) {
                C504990JkU.LIZ((FragmentActivity) aLambdaS70S0301000_36.l0).fl1(true, UserActiveFetchScene.SESSION_PULL);
            }
            if (PlatformAbility.LIZIZ.getFriends().LIZIZ() <= 0) {
                ((UserActivePrivacyViewModel) aLambdaS70S0301000_36.l2).Zk1(4);
            }
        } else if (aLambdaS70S0301000_36.i3 == 0 && PlatformAbility.LIZIZ.getFriends().LIZIZ() > 0) {
            ((UserActivePrivacyViewModel) aLambdaS70S0301000_36.l2).Zk1(5);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS70S0301000_36 aLambdaS70S0301000_36) {
        String str;
        ((BusinessSessionInteract) aLambdaS70S0301000_36.l2).LJIJI((View) aLambdaS70S0301000_36.l0, (View) aLambdaS70S0301000_36.l1, aLambdaS70S0301000_36.i3, 3, null);
        if (ImAbNewReportV2Experiment.LIZ()) {
            String conversationId = ((BusinessSessionInteract) aLambdaS70S0301000_36.l2).h.getConversationId();
            if (conversationId == null) {
                conversationId = "";
            }
            C1754720ved c1754720ved = new C1754720ved(conversationId);
            BusinessSessionInteract businessSessionInteract = (BusinessSessionInteract) aLambdaS70S0301000_36.l2;
            Integer cardType = businessSessionInteract.h.getCardType();
            if (cardType != null && 10001 == cardType.intValue()) {
                c1754720ved.LJI("e-commerce");
            } else {
                Integer cardType2 = businessSessionInteract.h.getCardType();
                if (cardType2 != null && 20001 == cardType2.intValue()) {
                    c1754720ved.LJI("ai");
                } else {
                    c1754720ved.LJIIIZ();
                }
            }
            if (Intrinsics.areEqual(((BusinessSessionInteract) aLambdaS70S0301000_36.l2).h.getMute(), Boolean.TRUE)) {
                str = "off";
            } else {
                str = "on";
            }
            c1754720ved.LIZJ("to_status", str);
            c1754720ved.report();
        } else {
            ((BusinessSessionInteract) aLambdaS70S0301000_36.l2).LJIJJLI("chat_mute_click");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S0301000_36(BusinessSessionInteract businessSessionInteract, View view, View view2, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = businessSessionInteract;
        this.l0 = view;
        this.l1 = view2;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS70S0301000_36(FeedShareDisplayDelegate feedShareDisplayDelegate, FeedShareDisplayDelegate feedShareDisplayDelegate2, View view, int i, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = feedShareDisplayDelegate;
        this.l0 = feedShareDisplayDelegate2;
        this.i3 = view;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S0301000_36(UserActivePrivacyViewModel userActivePrivacyViewModel, C1848230y5S c1848230y5S, FragmentActivity fragmentActivity, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = userActivePrivacyViewModel;
        this.l1 = c1848230y5S;
        this.l0 = fragmentActivity;
        this.i3 = i;
    }
}
