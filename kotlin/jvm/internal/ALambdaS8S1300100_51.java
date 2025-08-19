package kotlin.jvm.internal;

import X.AbstractC2354141Gyn;
import X.C1802810wuC;
import X.C1900090zR6;
import X.C1GSN;
import X.C2348651Gpw;
import X.C2353921GyR;
import X.C2353931GyS;
import X.C2354001GyZ;
import X.C2354031Gyc;
import X.C2354121Gyl;
import X.C2354131Gym;
import com.bytedance.forest.model.Response;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.bean.WordCheckResponse;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiEditDialog;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;

/* loaded from: classes48.dex */
public class ALambdaS8S1300100_51 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l1;
    public Object l2;
    public Object l3;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S1300100_51 aLambdaS8S1300100_51, Object obj) {
        final Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ((C1GSN) aLambdaS8S1300100_51.l3).f4894m.LIZJ.LIZIZ(((System.nanoTime() - aLambdaS8S1300100_51.j4) / 1000) / 1000.0d);
        final Function1 function1 = (Function1) aLambdaS8S1300100_51.l2;
        final Function1 function12 = (Function1) aLambdaS8S1300100_51.l1;
        C1802810wuC.LIZJ(new Runnable() { // from class: X.02Rw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                if (response.isSucceed()) {
                    byte[] bArrProvideBytes = response.provideBytes();
                    if (bArrProvideBytes != null) {
                        str = new String(bArrProvideBytes, Charsets.UTF_8);
                    } else {
                        str = "";
                    }
                    function1.invoke(str);
                    return;
                }
                function12.invoke(response);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S1300100_51 aLambdaS8S1300100_51, Object obj) {
        WordCheckResponse wordCheckResponse = (WordCheckResponse) obj;
        ((DanmuEmojiEditDialog) aLambdaS8S1300100_51.l3).inputWordCheckMap.put(aLambdaS8S1300100_51.s0, Boolean.valueOf(wordCheckResponse.LJJLIIIJLJLI()));
        ((Function1) aLambdaS8S1300100_51.l2).invoke(Boolean.valueOf(wordCheckResponse.LJJLIIIJLJLI()));
        int i = DanmuEmojiUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check result: ");
        sb.append(wordCheckResponse.LJJLIIIJLJLI());
        DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb));
        DanmuEmojiEditDialog danmuEmojiEditDialog = (DanmuEmojiEditDialog) aLambdaS8S1300100_51.l3;
        C2348651Gpw c2348651Gpw = (C2348651Gpw) aLambdaS8S1300100_51.l1;
        long j = aLambdaS8S1300100_51.j4;
        c2348651Gpw.LIZIZ = 1;
        c2348651Gpw.LJIIJJI = Long.valueOf(System.currentTimeMillis() - j);
        danmuEmojiEditDialog.logDanmuEmojiTech(c2348651Gpw);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS8S1300100_51 aLambdaS8S1300100_51, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zBooleanValue = ((Boolean) it.getFirst()).booleanValue();
        ((C2353931GyS) aLambdaS8S1300100_51.l1).LIZIZ.LIZIZ = System.currentTimeMillis() - aLambdaS8S1300100_51.j4;
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("decryptFile isSuc ");
        sb.append(zBooleanValue);
        sb.append(" finalSavePath ");
        sb.append(C1900090zR6.LIZ(aLambdaS8S1300100_51.s0));
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (zBooleanValue) {
            C2353931GyS c2353931GyS = (C2353931GyS) aLambdaS8S1300100_51.l1;
            c2353931GyS.LJIIIZ = aLambdaS8S1300100_51.s0;
            AbstractC2354141Gyn<Input, Output> abstractC2354141Gyn = ((C2354001GyZ) aLambdaS8S1300100_51.l3).LIZIZ;
            if (abstractC2354141Gyn != 0) {
                abstractC2354141Gyn.LIZ(c2353931GyS, (Function1) aLambdaS8S1300100_51.l2);
            } else {
                Function1 function1 = (Function1) aLambdaS8S1300100_51.l2;
                C2354121Gyl c2354121Gyl = new C2354121Gyl();
                String str = aLambdaS8S1300100_51.s0;
                C2354001GyZ c2354001GyZ = (C2354001GyZ) aLambdaS8S1300100_51.l3;
                c2354121Gyl.LIZ = true;
                c2354121Gyl.LJFF = str;
                c2354121Gyl.LIZIZ = c2354001GyZ.LIZ;
                function1.invoke(c2354121Gyl);
            }
        } else {
            Function1 function12 = (Function1) aLambdaS8S1300100_51.l2;
            C2354121Gyl c2354121Gyl2 = new C2354121Gyl();
            C2354001GyZ c2354001GyZ2 = (C2354001GyZ) aLambdaS8S1300100_51.l3;
            c2354121Gyl2.LIZ = false;
            c2354121Gyl2.LIZLLL = "decryptFile failed";
            c2354121Gyl2.LIZIZ = c2354001GyZ2.LIZ;
            c2354121Gyl2.LIZJ = -3;
            function12.invoke(c2354121Gyl2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS8S1300100_51 aLambdaS8S1300100_51, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C2353921GyR) aLambdaS8S1300100_51.l1).LIZIZ.LIZIZ = System.currentTimeMillis() - aLambdaS8S1300100_51.j4;
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("decryptVideo result : ");
        sb.append(((Boolean) it.getFirst()).booleanValue());
        sb.append(" error_msg : ");
        sb.append((String) it.getSecond());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("decryptVideo  checkFileExists ");
        sb2.append(C1900090zR6.LIZ(aLambdaS8S1300100_51.s0));
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        if (((Boolean) it.getFirst()).booleanValue()) {
            C2353921GyR c2353921GyR = (C2353921GyR) aLambdaS8S1300100_51.l1;
            c2353921GyR.LJIIL = aLambdaS8S1300100_51.s0;
            AbstractC2354141Gyn<Input, Output> abstractC2354141Gyn = ((C2354031Gyc) aLambdaS8S1300100_51.l3).LIZIZ;
            if (abstractC2354141Gyn == 0) {
                Function1 function1 = (Function1) aLambdaS8S1300100_51.l2;
                C2354131Gym c2354131Gym = new C2354131Gym(0);
                String str = aLambdaS8S1300100_51.s0;
                C2354031Gyc c2354031Gyc = (C2354031Gyc) aLambdaS8S1300100_51.l3;
                c2354131Gym.LIZ = true;
                c2354131Gym.LJFF = str;
                c2354131Gym.LIZIZ = c2354031Gyc.LIZ;
                function1.invoke(c2354131Gym);
            } else {
                abstractC2354141Gyn.LIZ(c2353921GyR, (Function1) aLambdaS8S1300100_51.l2);
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("decryptVideo fail ");
            sb3.append(it);
            sb3.append(' ');
            sb3.append(C1900090zR6.LIZ(aLambdaS8S1300100_51.s0));
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
            Function1 function12 = (Function1) aLambdaS8S1300100_51.l2;
            C2354131Gym c2354131Gym2 = new C2354131Gym(0);
            C2354031Gyc c2354031Gyc2 = (C2354031Gyc) aLambdaS8S1300100_51.l3;
            c2354131Gym2.LIZ = false;
            c2354131Gym2.LIZLLL = "decryptVideo fail";
            c2354131Gym2.LIZIZ = c2354031Gyc2.LIZ;
            c2354131Gym2.LIZJ = -3;
            function12.invoke(c2354131Gym2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.String), (r1 I:kotlin.jvm.internal.ALambdaS8S1300100_51) (LINE:100859911) kotlin.jvm.internal.ALambdaS8S1300100_51.s0 java.lang.String, block:B:2:0x0000 */
    public ALambdaS8S1300100_51(C1GSN c1gsn, C1GSN c1gsn2, long j, String str, Function1<? super String, Unit> function1, Function1<? super Response, Unit> function12) {
        String str2;
        super(1);
        this.$t = function12;
        this.l3 = c1gsn;
        this.j4 = c1gsn2;
        this.s0 = str2;
        this.l2 = str;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0000: IPUT (r9 I:int), (r2 I:kotlin.jvm.internal.ALambdaS8S1300100_51) (LINE:100925440) kotlin.jvm.internal.ALambdaS8S1300100_51.$t int, block:B:2:0x0000 */
    public ALambdaS8S1300100_51(DanmuEmojiEditDialog danmuEmojiEditDialog, DanmuEmojiEditDialog danmuEmojiEditDialog2, String str, Function1<? super Boolean, Unit> function1, C2348651Gpw c2348651Gpw, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l3 = danmuEmojiEditDialog;
        this.s0 = danmuEmojiEditDialog2;
        this.l2 = str;
        this.l1 = function1;
        this.j4 = c2348651Gpw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.String), (r1 I:kotlin.jvm.internal.ALambdaS8S1300100_51) (LINE:100990983) kotlin.jvm.internal.ALambdaS8S1300100_51.s0 java.lang.String, block:B:2:0x0000 */
    public ALambdaS8S1300100_51(C2353921GyR c2353921GyR, C2353921GyR c2353921GyR2, long j, String str, C2354031Gyc c2354031Gyc, Function1<? super C2354131Gym, Unit> function1) {
        String str2;
        super(1);
        this.$t = function1;
        this.l1 = c2353921GyR;
        this.j4 = c2353921GyR2;
        this.s0 = str2;
        this.l3 = str;
        this.l2 = c2354031Gyc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.String), (r1 I:kotlin.jvm.internal.ALambdaS8S1300100_51) (LINE:101056519) kotlin.jvm.internal.ALambdaS8S1300100_51.s0 java.lang.String, block:B:2:0x0000 */
    public ALambdaS8S1300100_51(C2353931GyS c2353931GyS, C2353931GyS c2353931GyS2, long j, String str, C2354001GyZ c2354001GyZ, Function1<? super C2354121Gyl, Unit> function1) {
        String str2;
        super(1);
        this.$t = function1;
        this.l1 = c2353931GyS;
        this.j4 = c2353931GyS2;
        this.s0 = str2;
        this.l3 = str;
        this.l2 = c2354001GyZ;
    }
}
