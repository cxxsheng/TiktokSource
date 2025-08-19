package kotlin.jvm.internal;

import X.InterfaceC2265001DeJ;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes44.dex */
public class ALambdaS20S0401000_48 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS20S0401000_48 aLambdaS20S0401000_48, Object obj) throws JSONException {
        ((Boolean) obj).booleanValue();
        PaymentAdUnlockAbility paymentAdUnlockAbility = (PaymentAdUnlockAbility) aLambdaS20S0401000_48.l3;
        paymentAdUnlockAbility.LJJLIL(paymentAdUnlockAbility.LJJII, (Map) aLambdaS20S0401000_48.l1, (Function1) aLambdaS20S0401000_48.l0, ((Integer) aLambdaS20S0401000_48.l2).intValue(), false, aLambdaS20S0401000_48.i4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS20S0401000_48 r12, java.lang.Object r13) throws org.json.JSONException {
        /*
            java.lang.String r13 = (java.lang.String) r13
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>(r13)
            java.lang.String r0 = "cast_screen_info"
            org.json.JSONArray r0 = r1.optJSONArray(r0)
            r6 = 0
            if (r0 == 0) goto Ld1
            java.util.List r1 = com.ss.android.ugc.aweme.projectscreen_api.util.CastExtensionKt.LIZIZ(r0)
            if (r1 == 0) goto Ld2
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto Ld2
            r0 = 0
        L1d:
            java.lang.String r5 = "error_msg"
            r4 = -300011(0xfffffffffffb6c15, float:NaN)
            java.lang.String r3 = "error_code"
            if (r0 == 0) goto L3e
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            r1.put(r3, r4)
            java.lang.String r0 = "投屏信息list为空"
            r1.put(r5, r0)
            java.lang.String r0 = "video_info"
            r1.put(r0, r13)
            X.C2264761Ddv.LIZLLL(r1)
        L3b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3e:
            if (r1 == 0) goto L80
            java.lang.Object r10 = r12.l3
            java.util.Map r10 = (java.util.Map) r10
            int r9 = r12.i4
            java.lang.Object r8 = r12.l2
            kotlin.jvm.internal.Ref$ObjectRef r8 = (kotlin.jvm.internal.Ref.ObjectRef) r8
            java.lang.Object r7 = r12.l1
            X.1DeJ r7 = (X.InterfaceC2265001DeJ) r7
            java.util.Iterator r11 = r1.iterator()
        L52:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L80
            java.lang.Object r0 = r11.next()
            java.lang.String r0 = (java.lang.String) r0
            com.bytedance.ott.cast.entity.play.PlayInfo r2 = com.ss.android.ugc.aweme.projectscreen_impl.data.CastDataHelper.LJ(r9, r0, r10)
            java.lang.String r1 = r2.getVideoId()
            T r0 = r8.element
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L52
            java.util.List r0 = r2.getResolutionInfoList()
            if (r0 == 0) goto L52
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L52
            r7.LIZ(r2)
            goto L3b
        L80:
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "投屏信息list为空:Get video info failed. Because cacheVideoInfoList is null. The vid is "
            r1.append(r0)
            java.lang.Object r0 = r12.l2
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            T r0 = r0.element
            java.lang.String r0 = (java.lang.String) r0
            r1.append(r0)
            java.lang.String r0 = ". The title is : "
            r1.append(r0)
            java.lang.Object r0 = r12.l0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            if (r0 == 0) goto La8
            java.lang.String r6 = r0.getDesc()
        La8:
            r1.append(r6)
            java.lang.String r0 = ". The rep is : "
            r1.append(r0)
            r1.append(r13)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.put(r5, r0)
            r2.put(r3, r4)
            X.C2264761Ddv.LIZLLL(r2)
            com.ss.android.ugc.aweme.projectscreen_api.api.ICastService r0 = com.ss.android.ugc.aweme.projectscreen_impl.data.CastDataHelper.LIZ
            java.lang.Object r2 = r12.l0
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = (com.ss.android.ugc.aweme.feed.model.Aweme) r2
            int r1 = r12.i4
            java.lang.Object r0 = r12.l1
            X.1DeJ r0 = (X.InterfaceC2265001DeJ) r0
            com.ss.android.ugc.aweme.projectscreen_impl.data.CastDataHelper.LJII(r2, r1, r0)
            goto L3b
        Ld1:
            r1 = r6
        Ld2:
            r0 = 1
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS20S0401000_48.invoke$2(kotlin.jvm.internal.ALambdaS20S0401000_48, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS20S0401000_48 r8, java.lang.Object r9) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS20S0401000_48.invoke$1(kotlin.jvm.internal.ALambdaS20S0401000_48, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS20S0401000_48(PaymentAdUnlockAbility paymentAdUnlockAbility, PaymentAdUnlockAbility paymentAdUnlockAbility2, Map<String, String> map, Function1<? super Boolean, Unit> function1, Integer num, int i) {
        super(1);
        this.$t = i;
        this.l3 = paymentAdUnlockAbility;
        this.l1 = paymentAdUnlockAbility2;
        this.l0 = map;
        this.l2 = function1;
        this.i4 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS20S0401000_48(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, Aweme aweme, int i, InterfaceC2265001DeJ interfaceC2265001DeJ, Map<String, Aweme> map) {
        super(1);
        this.$t = map;
        this.l2 = objectRef;
        this.l0 = objectRef2;
        this.i4 = aweme;
        this.l1 = i;
        this.l3 = interfaceC2265001DeJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS20S0401000_48(Map map, Map<String, Aweme> map2, int i, InterfaceC2265001DeJ interfaceC2265001DeJ, Ref.ObjectRef<String> objectRef, Aweme aweme) {
        super(1);
        this.$t = aweme;
        this.l3 = map;
        this.i4 = map2;
        this.l1 = i;
        this.l2 = interfaceC2265001DeJ;
        this.l0 = objectRef;
    }
}
