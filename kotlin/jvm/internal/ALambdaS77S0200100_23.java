package kotlin.jvm.internal;

import X.AbstractC533250Koy;
import X.C1G59;
import X.C970540bFp;
import X.C970550bFq;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.handler.IMSocialEffectMessageHandler;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.ImSocialRequestType;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public class ALambdaS77S0200100_23 extends Lambda implements Function2 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS77S0200100_23 aLambdaS77S0200100_23, Object obj, Object obj2) throws JSONException {
        String effectId;
        String ugcId = (String) obj;
        String savePath = (String) obj2;
        Intrinsics.checkNotNullParameter(ugcId, "ugcId");
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        IMSocialEffectMessageHandler iMSocialEffectMessageHandler = (IMSocialEffectMessageHandler) aLambdaS77S0200100_23.l1;
        long j = aLambdaS77S0200100_23.j2;
        int value = ((ImSocialRequestType) aLambdaS77S0200100_23.l0).getValue();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("has_ugc", "true");
        jSONObject.put("ugc_id", ugcId);
        jSONObject.put("ugc_dir_path", savePath);
        iMSocialEffectMessageHandler.getClass();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(IMSocialEffectMessageHandler.LJII(value, 0, jSONObject));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        AbstractC533250Koy.LJFF(iMSocialEffectMessageHandler, j, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, false, 9);
        C970540bFp c970540bFp = C970540bFp.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("effect ugc data handle success!, effectId = ");
        Effect effectInvoke = ((IMSocialEffectMessageHandler) aLambdaS77S0200100_23.l1).LJFF.invoke();
        if (effectInvoke != null) {
            effectId = effectInvoke.getEffectId();
        } else {
            effectId = null;
        }
        sb.append(effectId);
        sb.append(", ugcId = ");
        sb.append(ugcId);
        C1G59.LJIILIIL(c970540bFp, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS77S0200100_23 aLambdaS77S0200100_23, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C970550bFq c970550bFq = C970550bFq.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("single user info request failed, code = ");
        sb.append(iIntValue);
        sb.append(", msg = ");
        sb.append(msg);
        C1G59.LJI(c970550bFq, StringBuilderCache.release(sb));
        IMSocialEffectMessageHandler iMSocialEffectMessageHandler = (IMSocialEffectMessageHandler) aLambdaS77S0200100_23.l1;
        long j = aLambdaS77S0200100_23.j2;
        int value = ((ImSocialRequestType) aLambdaS77S0200100_23.l0).getValue();
        iMSocialEffectMessageHandler.getClass();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(IMSocialEffectMessageHandler.LJII(value, 1, null));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        AbstractC533250Koy.LJFF(iMSocialEffectMessageHandler, j, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, false, 9);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S0200100_23(IMSocialEffectMessageHandler iMSocialEffectMessageHandler, long j, ImSocialRequestType imSocialRequestType, int i) {
        super(2);
        this.$t = i;
        this.l1 = iMSocialEffectMessageHandler;
        this.j2 = j;
        this.l0 = imSocialRequestType;
    }
}
