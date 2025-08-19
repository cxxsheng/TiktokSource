package kotlin.jvm.internal;

import X.InterfaceC1101290eei;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.sug.SystemAIMsgMiddleware;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes47.dex */
public class ALambdaS4S1220000_50 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S1220000_50 aLambdaS4S1220000_50) {
        SystemAIMsgMiddleware systemAIMsgMiddleware = (SystemAIMsgMiddleware) aLambdaS4S1220000_50.l2;
        boolean z = aLambdaS4S1220000_50.z3;
        systemAIMsgMiddleware.LIZLLL(aLambdaS4S1220000_50.s0, (Function1) aLambdaS4S1220000_50.l1, z, aLambdaS4S1220000_50.z4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0052 A[EDGE_INSN: B:136:0x0052->B:22:0x0052 BREAK  A[LOOP:2: B:88:0x0157->B:111:0x01b5], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS4S1220000_50 r12) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 501
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS4S1220000_50.invoke$1(kotlin.jvm.internal.ALambdaS4S1220000_50):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S1220000_50(SystemAIMsgMiddleware systemAIMsgMiddleware, SystemAIMsgMiddleware systemAIMsgMiddleware2, boolean z, String str, boolean z2, Function1<? super InterfaceC1101290eei, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = systemAIMsgMiddleware;
        this.z3 = systemAIMsgMiddleware2;
        this.s0 = z;
        this.z4 = str;
        this.l1 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S1220000_50(boolean z, boolean z2, ReadTextEffectScene readTextEffectScene, List<? extends EffectCategoryResponse> list, boolean z3, String str) {
        super(0);
        this.$t = str;
        this.z4 = z;
        this.l2 = z2;
        this.l1 = readTextEffectScene;
        this.z3 = list;
        this.s0 = z3;
    }
}
