package kotlin.jvm.internal;

import X.C0WJ2;
import X.C1107940epR;
import X.C1136690fZo;
import X.C1139710feg;
import X.C1147090fqa;
import X.C1147230fqo;
import X.C1147300fqv;
import X.C21032085r;
import X.C964640b6J;
import X.C976580bPZ;
import X.InterfaceC1147080fqZ;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopKey;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopType;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.task.AssistantGuideResponse;
import com.ss.android.ugc.incentive_publish.shortvideo.ShortVideoTaskServiceImpl;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public class ALambdaS16S0300100_25 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS16S0300100_25 aLambdaS16S0300100_25, Object obj) {
        List<String> listLIZLLL;
        C964640b6J assistantGuide;
        AssistantGuideResponse assistantGuideResponse = (AssistantGuideResponse) obj;
        ((C976580bPZ) aLambdaS16S0300100_25.l2).LIZ.set(false);
        if (assistantGuideResponse.isApiSuccess()) {
            C1107940epR c1107940epR = C1107940epR.LIZIZ;
            CoinPendantConf data = assistantGuideResponse.getData();
            C964640b6J assistantGuide2 = null;
            if (data != null && (assistantGuide = data.getAssistantGuide()) != null) {
                listLIZLLL = assistantGuide.LIZLLL();
            } else {
                listLIZLLL = null;
            }
            c1107940epR.updateTriggerGuideTypes(listLIZLLL);
            Function1 function1 = (Function1) aLambdaS16S0300100_25.l1;
            CoinPendantConf data2 = assistantGuideResponse.getData();
            if (data2 != null) {
                assistantGuide2 = data2.getAssistantGuide();
            }
            function1.invoke(new C1136690fZo(null, null, null, null, null, assistantGuide2, null, null, null, Boolean.FALSE, 0, null, null, null, assistantGuideResponse.getData()));
        } else {
            Function1 function12 = (Function1) aLambdaS16S0300100_25.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("errorNum = ");
            sb.append(assistantGuideResponse.getErrorNumber());
            sb.append(", errorTips = ");
            sb.append(assistantGuideResponse.getErrorTips());
            function12.invoke(StringBuilderCache.release(sb));
        }
        C21032085r.LIZ(assistantGuideResponse.getErrorNumber(), System.currentTimeMillis() - aLambdaS16S0300100_25.j3, "/aweme/ughun/incentive/pendant_guide/", "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS16S0300100_25 aLambdaS16S0300100_25, Object obj) {
        String str;
        C1139710feg c1139710feg = (C1139710feg) obj;
        String str2 = "";
        if (c1139710feg == null) {
            InterfaceC1147080fqZ interfaceC1147080fqZ = (InterfaceC1147080fqZ) aLambdaS16S0300100_25.l0;
            if (interfaceC1147080fqZ != null) {
                interfaceC1147080fqZ.onFailed("");
            }
        } else if (c1139710feg.LIZIZ() == 0 && c1139710feg.LIZ() != null) {
            InterfaceC1147080fqZ interfaceC1147080fqZ2 = (InterfaceC1147080fqZ) aLambdaS16S0300100_25.l0;
            if (interfaceC1147080fqZ2 != null) {
                interfaceC1147080fqZ2.onSuccess(c1139710feg.LIZ());
            }
            ((ShortVideoTaskServiceImpl) aLambdaS16S0300100_25.l2).mIGoldBoosterDialog.mobRequestSuccessEvent(System.currentTimeMillis() - aLambdaS16S0300100_25.j3, Integer.valueOf(c1139710feg.LIZIZ()), c1139710feg.LIZJ(), "", new C0WJ2(PopType.POP_TYPE_NATIVE, PopKey.VIDEO_RED_PACK.getValue(), -1), false);
            ShortVideoTaskServiceImpl shortVideoTaskServiceImpl = (ShortVideoTaskServiceImpl) aLambdaS16S0300100_25.l2;
            C1147090fqa c1147090fqa = (C1147090fqa) aLambdaS16S0300100_25.l1;
            if (c1147090fqa != null) {
                str = null;
                c1147090fqa.getClass();
            } else {
                str = null;
            }
            Object objLIZ = c1139710feg.LIZ();
            Intrinsics.checkNotNull(objLIZ);
            shortVideoTaskServiceImpl.updateAwemeRedPacketStatus(str, ((C1147300fqv) objLIZ).LJIILL());
        } else {
            if (c1139710feg.LIZ() == null) {
                ((ShortVideoTaskServiceImpl) aLambdaS16S0300100_25.l2).mIGoldBoosterDialog.mobRequestSuccessEvent(System.currentTimeMillis() - aLambdaS16S0300100_25.j3, Integer.valueOf(c1139710feg.LIZIZ()), c1139710feg.LIZJ(), "", new C0WJ2(PopType.POP_TYPE_NATIVE, PopKey.VIDEO_RED_PACK.getValue(), -1), false);
            } else {
                ((ShortVideoTaskServiceImpl) aLambdaS16S0300100_25.l2).mIGoldBoosterDialog.mobRequestFailureEvent(Integer.valueOf(c1139710feg.LIZIZ()), c1139710feg.LIZJ(), "", new C0WJ2(PopType.POP_TYPE_NATIVE, PopKey.VIDEO_RED_PACK.getValue(), -1), false);
            }
            InterfaceC1147080fqZ interfaceC1147080fqZ3 = (InterfaceC1147080fqZ) aLambdaS16S0300100_25.l0;
            if (interfaceC1147080fqZ3 != null) {
                String strLIZJ = c1139710feg.LIZJ();
                if (strLIZJ != null) {
                    str2 = strLIZJ;
                }
                interfaceC1147080fqZ3.onFailed(str2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS16S0300100_25 aLambdaS16S0300100_25, Object obj) {
        C1139710feg c1139710feg = (C1139710feg) obj;
        Object objLIZ = c1139710feg.LIZ();
        String str = "";
        if (c1139710feg.LIZLLL() && objLIZ != null) {
            ((InterfaceC1147080fqZ) aLambdaS16S0300100_25.l1).onSuccess(objLIZ);
            ((ShortVideoTaskServiceImpl) aLambdaS16S0300100_25.l2).mIGoldBoosterDialog.mobTriggerEvent("", (C0WJ2) aLambdaS16S0300100_25.l0, false);
            ((ShortVideoTaskServiceImpl) aLambdaS16S0300100_25.l2).mIGoldBoosterDialog.mobRequestSuccessEvent(System.currentTimeMillis() - aLambdaS16S0300100_25.j3, 0, "", "", (C0WJ2) aLambdaS16S0300100_25.l0, false);
            ALog.i(((ShortVideoTaskServiceImpl) aLambdaS16S0300100_25.l2).TAG, "queryRetentionDialogData, request suc");
        } else {
            InterfaceC1147080fqZ interfaceC1147080fqZ = (InterfaceC1147080fqZ) aLambdaS16S0300100_25.l1;
            String strLIZJ = c1139710feg.LIZJ();
            if (strLIZJ != null) {
                str = strLIZJ;
            }
            interfaceC1147080fqZ.onFailed(str);
            ((ShortVideoTaskServiceImpl) aLambdaS16S0300100_25.l2).mIGoldBoosterDialog.mobRequestFailureEvent(Integer.valueOf(c1139710feg.getErrorCode()), c1139710feg.LIZJ(), "", (C0WJ2) aLambdaS16S0300100_25.l0, false);
            String str2 = ((ShortVideoTaskServiceImpl) aLambdaS16S0300100_25.l2).TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("queryRetentionDialogData, request failed, errMsg = ");
            sb.append(c1139710feg.LIZJ());
            ALog.i(str2, StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS16S0300100_25) (LINE:84017161) kotlin.jvm.internal.ALambdaS16S0300100_25.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS16S0300100_25(InterfaceC1147080fqZ interfaceC1147080fqZ, InterfaceC1147080fqZ<C1147300fqv> interfaceC1147080fqZ2, ShortVideoTaskServiceImpl shortVideoTaskServiceImpl, long j, C1147090fqa c1147090fqa) {
        Object obj;
        super(1);
        this.$t = c1147090fqa;
        this.l0 = interfaceC1147080fqZ;
        this.l2 = interfaceC1147080fqZ2;
        this.j3 = shortVideoTaskServiceImpl;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0000: IPUT (r8 I:int), (r2 I:kotlin.jvm.internal.ALambdaS16S0300100_25) (LINE:84082688) kotlin.jvm.internal.ALambdaS16S0300100_25.$t int, block:B:2:0x0000 */
    public ALambdaS16S0300100_25(C976580bPZ c976580bPZ, C976580bPZ c976580bPZ2, Function1<? super C1136690fZo, Unit> function1, Function1<? super String, Unit> function12, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l2 = c976580bPZ;
        this.l1 = c976580bPZ2;
        this.l0 = function1;
        this.j3 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0000: IPUT (r8 I:int), (r2 I:kotlin.jvm.internal.ALambdaS16S0300100_25) (LINE:84148224) kotlin.jvm.internal.ALambdaS16S0300100_25.$t int, block:B:2:0x0000 */
    public ALambdaS16S0300100_25(InterfaceC1147080fqZ interfaceC1147080fqZ, InterfaceC1147080fqZ<C1147230fqo> interfaceC1147080fqZ2, ShortVideoTaskServiceImpl shortVideoTaskServiceImpl, C0WJ2 c0wj2, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l1 = interfaceC1147080fqZ;
        this.l2 = interfaceC1147080fqZ2;
        this.l0 = shortVideoTaskServiceImpl;
        this.j3 = c0wj2;
    }
}
