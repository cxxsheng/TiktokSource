package kotlin.jvm.internal;

import X.C1638910sdq;
import X.C1641430shu;
import X.C1645650soi;
import X.C21236917wy;
import X.C21248617yr;
import X.C946800adX;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftResultData;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdk.gift.model.IPropConsumeResult;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.gift.platform.business.sendGift.GiftTransaction;
import com.bytedance.android.livesdk.gift.platform.core.model.extension.IRevenuePropConsumeResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes27.dex */
public class ALambdaS2S1102100_32 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
    public long j4;
    public Object l1;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S1102100_32 aLambdaS2S1102100_32, Object obj) throws JSONException {
        ExtraResponse<ISendGiftResult, ? extends Extra> extraResponse = (ExtraResponse) obj;
        long jLIZIZ = C946800adX.LIZIZ();
        GiftTransaction giftTransaction = (GiftTransaction) aLambdaS2S1102100_32.l1;
        ISendGiftResult iSendGiftResult = extraResponse.LIZJ;
        String str = extraResponse.logId;
        String str2 = aLambdaS2S1102100_32.s0;
        int i = aLambdaS2S1102100_32.i3;
        giftTransaction.getClass();
        iSendGiftResult.setLogId(str);
        iSendGiftResult.setTraceId(str2);
        iSendGiftResult.setReqIndex(i);
        ((GiftTransaction) aLambdaS2S1102100_32.l1).LJIIIIZZ.onNext(extraResponse);
        ((GiftTransaction) aLambdaS2S1102100_32.l1).LJIIJJI(extraResponse.LIZJ, aLambdaS2S1102100_32.i2, aLambdaS2S1102100_32.i3, aLambdaS2S1102100_32.j4, jLIZIZ);
        if (C1641430shu.LIZ().getSendLog()) {
            C1645650soi.LJJIL(aLambdaS2S1102100_32.s0, ((GiftTransaction) aLambdaS2S1102100_32.l1).LIZ, aLambdaS2S1102100_32.i2, "0", ProfileManager.VERSION, -1, aLambdaS2S1102100_32.j4, jLIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S1102100_32 aLambdaS2S1102100_32, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        if (th instanceof CustomApiServerException) {
            String traceId = ((CustomApiServerException) th).getTraceId();
            Intrinsics.checkNotNullExpressionValue(traceId, "<get-traceId>(...)");
            if (traceId.length() == 0) {
                traceId = aLambdaS2S1102100_32.s0;
            }
            ((GiftTransaction) aLambdaS2S1102100_32.l1).LJIIJ(aLambdaS2S1102100_32.i2, aLambdaS2S1102100_32.i3, traceId, th);
        } else {
            GiftTransaction giftTransaction = (GiftTransaction) aLambdaS2S1102100_32.l1;
            Intrinsics.checkNotNull(th);
            giftTransaction.LJIIJ(aLambdaS2S1102100_32.i2, aLambdaS2S1102100_32.i3, aLambdaS2S1102100_32.s0, th);
        }
        if (C1641430shu.LIZ().getSendLog()) {
            C1645650soi.LJJIL(aLambdaS2S1102100_32.s0, ((GiftTransaction) aLambdaS2S1102100_32.l1).LIZ, aLambdaS2S1102100_32.i2, "0", "0", C21236917wy.LIZ(th), aLambdaS2S1102100_32.j4, C946800adX.LIZIZ());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS2S1102100_32 aLambdaS2S1102100_32, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        if (th instanceof CustomApiServerException) {
            String traceId = ((CustomApiServerException) th).getTraceId();
            Intrinsics.checkNotNullExpressionValue(traceId, "<get-traceId>(...)");
            if (traceId.length() == 0) {
                traceId = aLambdaS2S1102100_32.s0;
            }
            ((GiftTransaction) aLambdaS2S1102100_32.l1).LJIIJ(aLambdaS2S1102100_32.i2, aLambdaS2S1102100_32.i3, traceId, th);
        } else {
            GiftTransaction giftTransaction = (GiftTransaction) aLambdaS2S1102100_32.l1;
            Intrinsics.checkNotNull(th);
            giftTransaction.LJIIJ(aLambdaS2S1102100_32.i2, aLambdaS2S1102100_32.i3, aLambdaS2S1102100_32.s0, th);
        }
        if (C1641430shu.LIZ().getSendLog()) {
            C1645650soi.LJJIL(aLambdaS2S1102100_32.s0, ((GiftTransaction) aLambdaS2S1102100_32.l1).LIZ, aLambdaS2S1102100_32.i2, ProfileManager.VERSION, "0", C21236917wy.LIZ(th), aLambdaS2S1102100_32.j4, C946800adX.LIZIZ());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S1102100_32 aLambdaS2S1102100_32, Object obj) throws JSONException, NumberFormatException {
        long j;
        IGift gift;
        ExtraResponse<IPropConsumeResult, Extra> extraResponse = (ExtraResponse) obj;
        long jLIZIZ = C946800adX.LIZIZ();
        IPropConsumeResult data = extraResponse.LIZJ;
        Intrinsics.checkNotNullParameter(data, "data");
        ISendGiftResult iSendGiftResult = (ISendGiftResult) ((FlexModel) C21248617yr.LIZLLL(ISendGiftResult.class));
        String logId = data.getLogId();
        String str = "";
        if (logId == null) {
            logId = "";
        }
        iSendGiftResult.setLogId(logId);
        iSendGiftResult.setDisplayText(data.getDisplayText());
        iSendGiftResult.setFanTicketCount(data.getFanTicketCount());
        iSendGiftResult.setLeftDiamonds(data.getLeftDiamonds());
        String describe = data.getDescribe();
        if (describe != null) {
            str = describe;
        }
        iSendGiftResult.setDescribe(str);
        iSendGiftResult.setGiftId(data.getGiftId());
        iSendGiftResult.setGroupCount(data.getGroupCount());
        iSendGiftResult.setGroupId(data.getGroupId());
        iSendGiftResult.setRepeatCount(data.getRepeatCount());
        iSendGiftResult.setGiftCnt(data.getGiftCnt());
        iSendGiftResult.setComboCount(data.getComboCount());
        String msgId = data.getMsgId();
        long clientGiftSource = 0;
        if (msgId != null) {
            try {
                j = Long.parseLong(msgId);
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.ut.sen35", "pastrtlon", "java/lang/NumberFormatException", ProfileManager.VERSION);
                C1638910sdq.LIZIZ("SendGiftResultUtils", "parse failed, msgId is ".concat(msgId));
            }
        } else {
            j = 0;
        }
        iSendGiftResult.setMsgId(j);
        iSendGiftResult.setPropId(data.getPropId());
        iSendGiftResult.setPropType(data.getPropType());
        List<IProp> props = data.getProps();
        Intrinsics.checkNotNull(props);
        iSendGiftResult.setProps(props);
        List<IGiftResultData> gifts = data.getGifts();
        Intrinsics.checkNotNull(gifts);
        iSendGiftResult.setGifts(gifts);
        iSendGiftResult.setTraceId(data.getTraceId());
        IRevenuePropConsumeResult iRevenuePropConsumeResult = (IRevenuePropConsumeResult) data.castToOrNull(IRevenuePropConsumeResult.class);
        if (iRevenuePropConsumeResult != null) {
            gift = iRevenuePropConsumeResult.getGift();
        } else {
            gift = null;
        }
        iSendGiftResult.setGift(gift);
        iSendGiftResult.setConsumeDiamonds(data.getConsumeDiamonds());
        IRevenuePropConsumeResult iRevenuePropConsumeResult2 = (IRevenuePropConsumeResult) data.castToOrNull(IRevenuePropConsumeResult.class);
        if (iRevenuePropConsumeResult2 != null) {
            clientGiftSource = iRevenuePropConsumeResult2.getClientGiftSource();
        }
        iSendGiftResult.setClientGiftSource((int) clientGiftSource);
        GiftTransaction giftTransaction = (GiftTransaction) aLambdaS2S1102100_32.l1;
        String str2 = extraResponse.logId;
        String str3 = extraResponse.LIZIZ;
        int i = aLambdaS2S1102100_32.i3;
        giftTransaction.getClass();
        iSendGiftResult.setLogId(str2);
        iSendGiftResult.setTraceId(str3);
        iSendGiftResult.setReqIndex(i);
        ((GiftTransaction) aLambdaS2S1102100_32.l1).LJIIIZ.onNext(extraResponse);
        ((GiftTransaction) aLambdaS2S1102100_32.l1).LJIIJJI(iSendGiftResult, aLambdaS2S1102100_32.i2, aLambdaS2S1102100_32.i3, aLambdaS2S1102100_32.j4, jLIZIZ);
        if (C1641430shu.LIZ().getSendLog()) {
            C1645650soi.LJJIL(aLambdaS2S1102100_32.s0, ((GiftTransaction) aLambdaS2S1102100_32.l1).LIZ, aLambdaS2S1102100_32.i2, "0", "0", -1, aLambdaS2S1102100_32.j4, jLIZIZ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1102100_32(String str, GiftTransaction giftTransaction, int i, int i2, long j, int i3) {
        super(1);
        this.$t = i3;
        this.s0 = str;
        this.l1 = giftTransaction;
        this.i2 = i;
        this.i3 = i2;
        this.j4 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1102100_32(GiftTransaction giftTransaction, int i, int i2, long j, String str, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = giftTransaction;
        this.i3 = i;
        this.i2 = i2;
        this.j4 = j;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1102100_32(GiftTransaction giftTransaction, String str, int i, int i2, long j, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = giftTransaction;
        this.s0 = str;
        this.i3 = i;
        this.i2 = i2;
        this.j4 = j;
    }
}
