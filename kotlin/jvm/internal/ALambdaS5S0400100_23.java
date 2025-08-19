package kotlin.jvm.internal;

import X.C980340bVd;
import X.C980350bVe;
import X.C980390bVi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.handler.IMSocialEffectMessageHandler;
import com.ss.android.ugc.aweme.sticker.handler.IMSocialEffectMessageHandler$handleRandomGroupMemberResponse$1$1;
import com.ss.android.ugc.network.observer.NetworkStateDetector;
import com.ss.ugc.aweme.ImSocialRequestType;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes17.dex */
public class ALambdaS5S0400100_23 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S0400100_23 aLambdaS5S0400100_23, Object obj) {
        Map usersMap = (Map) obj;
        Intrinsics.checkNotNullParameter(usersMap, "usersMap");
        BuildersKt__Builders_commonKt.launch$default(((IMSocialEffectMessageHandler) aLambdaS5S0400100_23.l3).LJIIJJI(), null, null, new IMSocialEffectMessageHandler$handleRandomGroupMemberResponse$1$1((IMSocialEffectMessageHandler) aLambdaS5S0400100_23.l3, (List) aLambdaS5S0400100_23.l2, usersMap, aLambdaS5S0400100_23.j4, (ImSocialRequestType) aLambdaS5S0400100_23.l1, (Integer) aLambdaS5S0400100_23.l0, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S0400100_23 aLambdaS5S0400100_23, Object obj) {
        ((Number) obj).longValue();
        try {
            NetworkStateDetector.LIZ.remove(Long.valueOf(aLambdaS5S0400100_23.j4));
            C980340bVd.LIZ(aLambdaS5S0400100_23.j4, (C980350bVe) aLambdaS5S0400100_23.l3, (C980390bVi) aLambdaS5S0400100_23.l2, (Function2) aLambdaS5S0400100_23.l0, (Function1) aLambdaS5S0400100_23.l1);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.n.ob.NetworkStateDetector$generateTimeoutTask$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS5S0400100_23) (LINE:100859913) kotlin.jvm.internal.ALambdaS5S0400100_23.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS5S0400100_23(IMSocialEffectMessageHandler iMSocialEffectMessageHandler, IMSocialEffectMessageHandler iMSocialEffectMessageHandler2, List<String> list, long j, ImSocialRequestType imSocialRequestType, Integer num) {
        Object obj;
        super(1);
        this.$t = num;
        this.l3 = iMSocialEffectMessageHandler;
        this.l2 = iMSocialEffectMessageHandler2;
        this.j4 = list;
        this.l1 = obj;
        this.l0 = imSocialRequestType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S0400100_23(long j, C980350bVe c980350bVe, C980390bVi c980390bVi, Function2 function2, Function1 function1, int i) {
        super(1);
        this.$t = i;
        this.j4 = j;
        this.l3 = c980350bVe;
        this.l2 = c980390bVi;
        this.l0 = function2;
        this.l1 = function1;
    }
}
