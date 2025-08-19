package kotlin.jvm.internal;

import X.C1741600vJT;
import X.C1741610vJU;
import X.C1747680vTH;
import X.C1755000vf5;
import X.C970260bFN;
import X.CallableC1501110p3a;
import X.InterfaceC1741840vJr;
import android.content.Context;
import bolts.Task;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.flamepetsynopsiscardsend.FlamePetSynopsisCardSendCellUI;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.pet.vh.FlamePetSynopsisCardSendViewHolder;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public class ALambdaS6S0201100_34 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public long j3;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S0201100_34 aLambdaS6S0201100_34, Object obj) {
        Throwable th = (Throwable) obj;
        C1741600vJT c1741600vJT = (C1741600vJT) aLambdaS6S0201100_34.l0;
        c1741600vJT.getClass();
        c1741600vJT.LIZJ = System.currentTimeMillis();
        C1741610vJU c1741610vJU = (C1741610vJU) aLambdaS6S0201100_34.l1;
        String errorMsg = String.valueOf(th.getMessage());
        long j = aLambdaS6S0201100_34.j3;
        int i = aLambdaS6S0201100_34.i2;
        c1741610vJU.getClass();
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        IMLog2.LIZ(IMModuleTag.IM_ELF_EMOJI, errorMsg, null);
        InterfaceC1741840vJr interfaceC1741840vJr = c1741610vJU.LIZ;
        if (interfaceC1741840vJr != null) {
            interfaceC1741840vJr.LIZJ(i, j, errorMsg);
        }
        C1741610vJU c1741610vJU2 = (C1741610vJU) aLambdaS6S0201100_34.l1;
        long j2 = aLambdaS6S0201100_34.j3;
        Integer numValueOf = Integer.valueOf(aLambdaS6S0201100_34.i2);
        String message = th.getMessage();
        c1741610vJU2.getClass();
        HashMap mapLIZ = C1741610vJU.LIZ(j2, numValueOf, null, message);
        mapLIZ.put(Scene.SCENE_SERVICE, "get_elfemoji");
        ((C1741600vJT) aLambdaS6S0201100_34.l0).LIZ(th.getMessage(), mapLIZ, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S0201100_34 aLambdaS6S0201100_34, Object obj) {
        IMUser singleChatFromUser;
        C970260bFN c970260bFN = (C970260bFN) obj;
        if (c970260bFN == null) {
            ((FlamePetSynopsisCardSendCellUI) aLambdaS6S0201100_34.l1).setCanClick(true);
        } else if (!C1755000vf5.LIZ((Conversation) aLambdaS6S0201100_34.l0)) {
            ((FlamePetSynopsisCardSendCellUI) aLambdaS6S0201100_34.l1).setCanClick(true);
            Context context = ((FlamePetSynopsisCardSendCellUI) aLambdaS6S0201100_34.l1).getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            SessionInfo mSessionInfo = ((FlamePetSynopsisCardSendCellUI) aLambdaS6S0201100_34.l1).getMSessionInfo();
            if (mSessionInfo != null) {
                singleChatFromUser = mSessionInfo.getSingleChatFromUser();
            } else {
                singleChatFromUser = null;
            }
            C1747680vTH.LIZJ(context, singleChatFromUser, c970260bFN, ((FlamePetSynopsisCardSendCellUI) aLambdaS6S0201100_34.l1).getCurrentMessage());
        } else {
            Task.callInBackground(new CallableC1501110p3a(aLambdaS6S0201100_34.i2, ((FlamePetSynopsisCardSendCellUI) aLambdaS6S0201100_34.l1).getCurrentMessage().getMsgId(), aLambdaS6S0201100_34.j3, c970260bFN, new ALambdaS865S0100000_34((FlamePetSynopsisCardSendCellUI) aLambdaS6S0201100_34.l1, 833)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS6S0201100_34 aLambdaS6S0201100_34, Object obj) {
        IMUser singleChatFromUser;
        C970260bFN c970260bFN = (C970260bFN) obj;
        if (c970260bFN == null) {
            ((FlamePetSynopsisCardSendViewHolder) aLambdaS6S0201100_34.l1).U4 = true;
        } else if (!C1755000vf5.LIZ((Conversation) aLambdaS6S0201100_34.l0)) {
            FlamePetSynopsisCardSendViewHolder flamePetSynopsisCardSendViewHolder = (FlamePetSynopsisCardSendViewHolder) aLambdaS6S0201100_34.l1;
            flamePetSynopsisCardSendViewHolder.U4 = true;
            Context context = flamePetSynopsisCardSendViewHolder.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            SessionInfo sessionInfo = ((FlamePetSynopsisCardSendViewHolder) aLambdaS6S0201100_34.l1).n4;
            if (sessionInfo != null) {
                singleChatFromUser = sessionInfo.getSingleChatFromUser();
            } else {
                singleChatFromUser = null;
            }
            C1747680vTH.LIZJ(context, singleChatFromUser, c970260bFN, ((FlamePetSynopsisCardSendViewHolder) aLambdaS6S0201100_34.l1).Z2());
        } else {
            Task.callInBackground(new CallableC1501110p3a(aLambdaS6S0201100_34.i2, ((FlamePetSynopsisCardSendViewHolder) aLambdaS6S0201100_34.l1).Z2().getMsgId(), aLambdaS6S0201100_34.j3, c970260bFN, new ALambdaS865S0100000_34((FlamePetSynopsisCardSendViewHolder) aLambdaS6S0201100_34.l1, 941)));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0201100_34(FlamePetSynopsisCardSendCellUI flamePetSynopsisCardSendCellUI, Conversation conversation, int i, long j, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = flamePetSynopsisCardSendCellUI;
        this.l0 = conversation;
        this.i2 = i;
        this.j3 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0201100_34(FlamePetSynopsisCardSendViewHolder flamePetSynopsisCardSendViewHolder, Conversation conversation, int i, long j, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = flamePetSynopsisCardSendViewHolder;
        this.l0 = conversation;
        this.i2 = i;
        this.j3 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0201100_34(C1741600vJT c1741600vJT, C1741610vJU c1741610vJU, long j, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c1741600vJT;
        this.l1 = c1741610vJU;
        this.j3 = j;
        this.i2 = i;
    }
}
