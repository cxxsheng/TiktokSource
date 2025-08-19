package kotlin.jvm.internal;

import X.C0JX3;
import X.C1792750wdy;
import X.C2313031FZa;
import X.InterfaceC2326081Fud;
import android.app.Activity;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.model.BufferBtm;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.history.HistoryMsgAIMiddleware;
import com.ss.android.ugc.aweme.servicimpl.aigc.AIGCStickerServiceImpl;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes47.dex */
public class ALambdaS106S1300000_50 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS106S1300000_50 aLambdaS106S1300000_50) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Add cd success,Btm:");
        sb.append(((BufferBtm) aLambdaS106S1300000_50.l1).getBtm());
        sb.append(",path:");
        sb.append(aLambdaS106S1300000_50.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS106S1300000_50 aLambdaS106S1300000_50) {
        ((C0JX3) aLambdaS106S1300000_50.l3).updateConsumed(((AIGCStickerModel) aLambdaS106S1300000_50.l2).getDraftId());
        Keva keva = C2313031FZa.LIZ;
        C2313031FZa.LJII(((AIGCStickerModel) aLambdaS106S1300000_50.l2).getTaskId(), 4);
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS286S0300000_12((C0JX3) aLambdaS106S1300000_50.l3, (Activity) aLambdaS106S1300000_50.l1, (AIGCStickerModel) aLambdaS106S1300000_50.l2, 29));
        AIGCStickerServiceImpl aIGCStickerServiceImpl = AIGCStickerServiceImpl.LIZ;
        AIGCStickerServiceImpl.LIZ(aLambdaS106S1300000_50.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS106S1300000_50 aLambdaS106S1300000_50) {
        ((C0JX3) aLambdaS106S1300000_50.l3).enqueueInnerPush((Activity) aLambdaS106S1300000_50.l1, ((AIGCStickerModel) aLambdaS106S1300000_50.l2).getDraftId());
        ((C0JX3) aLambdaS106S1300000_50.l3).updateConsumed(((AIGCStickerModel) aLambdaS106S1300000_50.l2).getDraftId());
        Keva keva = C2313031FZa.LIZ;
        C2313031FZa.LJII(((AIGCStickerModel) aLambdaS106S1300000_50.l2).getTaskId(), 4);
        AIGCStickerServiceImpl aIGCStickerServiceImpl = AIGCStickerServiceImpl.LIZ;
        AIGCStickerServiceImpl.LIZ(aLambdaS106S1300000_50.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS106S1300000_50 aLambdaS106S1300000_50) {
        for (Pair pair : (List) aLambdaS106S1300000_50.l2) {
            ((HistoryMsgAIMiddleware) aLambdaS106S1300000_50.l3).LJI.LIZJ().LJIIJ(new C1792750wdy(((InterfaceC2326081Fud) pair.getFirst()).getId(), (String) pair.getSecond(), ((HistoryMsgAIMiddleware) aLambdaS106S1300000_50.l3).LIZJ.LIZ(), ((InterfaceC2326081Fud) pair.getFirst()).getMessageType(), ((InterfaceC2326081Fud) pair.getFirst()).toJson(((HistoryMsgAIMiddleware) aLambdaS106S1300000_50.l3).LJIIIIZZ())));
        }
        C1792750wdy c1792750wdy = new C1792750wdy(((InterfaceC2326081Fud) aLambdaS106S1300000_50.l1).getId(), aLambdaS106S1300000_50.s0, ((HistoryMsgAIMiddleware) aLambdaS106S1300000_50.l3).LIZJ.LIZ(), ((InterfaceC2326081Fud) aLambdaS106S1300000_50.l1).getMessageType(), ((InterfaceC2326081Fud) aLambdaS106S1300000_50.l1).toJson(((HistoryMsgAIMiddleware) aLambdaS106S1300000_50.l3).LJIIIIZZ()));
        if (((HistoryMsgAIMiddleware) aLambdaS106S1300000_50.l3).LJI.LIZJ().LJIIIZ(((InterfaceC2326081Fud) aLambdaS106S1300000_50.l1).getId()) != null) {
            ((HistoryMsgAIMiddleware) aLambdaS106S1300000_50.l3).LJI.LIZJ().LJI(((InterfaceC2326081Fud) aLambdaS106S1300000_50.l1).getId(), ((InterfaceC2326081Fud) aLambdaS106S1300000_50.l1).toJson(((HistoryMsgAIMiddleware) aLambdaS106S1300000_50.l3).LJIIIIZZ()));
        } else {
            ((HistoryMsgAIMiddleware) aLambdaS106S1300000_50.l3).LJI.LIZJ().LJIIJ(c1792750wdy);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS106S1300000_50(BufferBtm bufferBtm, BcmRawChain.Item item, String str, BcmRawChain bcmRawChain, int i) {
        super(0);
        this.$t = i;
        this.l1 = bufferBtm;
        this.l2 = item;
        this.s0 = str;
        this.l3 = bcmRawChain;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS106S1300000_50(C0JX3 c0jx3, AIGCStickerModel aIGCStickerModel, String str, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l3 = c0jx3;
        this.l2 = aIGCStickerModel;
        this.s0 = str;
        this.l1 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS106S1300000_50(List list, List<? extends Pair<? extends InterfaceC2326081Fud, String>> list2, HistoryMsgAIMiddleware historyMsgAIMiddleware, InterfaceC2326081Fud interfaceC2326081Fud, String str) {
        super(0);
        this.$t = str;
        this.l2 = list;
        this.l3 = list2;
        this.l1 = historyMsgAIMiddleware;
        this.s0 = interfaceC2326081Fud;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS106S1300000_50(C0JX3 c0jx3, Activity activity, AIGCStickerModel aIGCStickerModel, String str, int i) {
        super(0);
        this.$t = i;
        this.l3 = c0jx3;
        this.l1 = activity;
        this.l2 = aIGCStickerModel;
        this.s0 = str;
    }
}
