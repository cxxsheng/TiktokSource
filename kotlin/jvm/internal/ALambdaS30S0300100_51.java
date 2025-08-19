package kotlin.jvm.internal;

import X.AbstractC2354141Gyn;
import X.C1752000vaF;
import X.C1GS9;
import X.C2348651Gpw;
import X.C2353921GyR;
import X.C2354041Gyd;
import X.C2354131Gym;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiEditDialog;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.model.EncryptModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes48.dex */
public class ALambdaS30S0300100_51 extends Lambda implements Function1 {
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS30S0300100_51 aLambdaS30S0300100_51, Object obj) {
        Integer numValueOf;
        Throwable th = (Throwable) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS30S0300100_51.j3;
        if (th instanceof ApiServerException) {
            numValueOf = Integer.valueOf(((ApiException) th).getErrorCode());
        } else if (th instanceof CronetIOException) {
            numValueOf = Integer.valueOf(((CronetIOException) th).getStatusCode());
        } else {
            numValueOf = null;
        }
        int i = DanmuEmojiUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorCode: ");
        sb.append(numValueOf);
        DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb));
        if (((DanmuEmojiEditDialog) aLambdaS30S0300100_51.l2).needWeekDirtyCheck(numValueOf)) {
            ((Function1) aLambdaS30S0300100_51.l1).invoke(Boolean.TRUE);
        } else {
            ((Function1) aLambdaS30S0300100_51.l1).invoke(Boolean.FALSE);
        }
        Intrinsics.checkNotNull(th);
        DanmuEmojiUtil.LIZLLL(th);
        DanmuEmojiEditDialog danmuEmojiEditDialog = (DanmuEmojiEditDialog) aLambdaS30S0300100_51.l2;
        C2348651Gpw c2348651Gpw = (C2348651Gpw) aLambdaS30S0300100_51.l0;
        c2348651Gpw.LIZIZ = 0;
        c2348651Gpw.LJIIJJI = Long.valueOf(jCurrentTimeMillis);
        c2348651Gpw.LIZLLL = String.valueOf(numValueOf);
        danmuEmojiEditDialog.logDanmuEmojiTech(c2348651Gpw);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS30S0300100_51 aLambdaS30S0300100_51, Object obj) {
        String playUrl;
        String playUrl2;
        String avaliableSkey;
        EncryptModel encryptModelLIZIZ;
        C1752000vaF c1752000vaF = (C1752000vaF) obj;
        ((C2353921GyR) aLambdaS30S0300100_51.l0).LIZIZ.LIZLLL = System.currentTimeMillis() - aLambdaS30S0300100_51.j3;
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoUrlObtainProcess url ");
        if (c1752000vaF != null && (encryptModelLIZIZ = c1752000vaF.LIZIZ()) != null) {
            playUrl = encryptModelLIZIZ.getPlayUrl();
        } else {
            playUrl = null;
        }
        sb.append(playUrl);
        sb.append(" rsp ");
        sb.append(c1752000vaF);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (c1752000vaF != null && c1752000vaF.LJFF()) {
            EncryptModel encryptModelLIZIZ2 = c1752000vaF.LIZIZ();
            if (encryptModelLIZIZ2 != null) {
                playUrl2 = encryptModelLIZIZ2.getPlayUrl();
            } else {
                playUrl2 = null;
            }
            EncryptModel encryptModelLIZIZ3 = c1752000vaF.LIZIZ();
            if (encryptModelLIZIZ3 != null) {
                avaliableSkey = encryptModelLIZIZ3.getAvaliableSkey(((C2353921GyR) aLambdaS30S0300100_51.l0).LJII);
            } else {
                avaliableSkey = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("VideoUrlObtainProcess url ");
            sb2.append(playUrl2);
            sb2.append(" secretKey ");
            sb2.append(avaliableSkey);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            C2353921GyR c2353921GyR = (C2353921GyR) aLambdaS30S0300100_51.l0;
            c2353921GyR.LJIIIZ = playUrl2;
            c2353921GyR.LJIIJ = avaliableSkey;
            AbstractC2354141Gyn<Input, Output> abstractC2354141Gyn = ((C2354041Gyd) aLambdaS30S0300100_51.l2).LIZIZ;
            if (abstractC2354141Gyn == 0) {
                Function1 function1 = (Function1) aLambdaS30S0300100_51.l1;
                C2354131Gym c2354131Gym = new C2354131Gym(0);
                C2354041Gyd c2354041Gyd = (C2354041Gyd) aLambdaS30S0300100_51.l2;
                c2354131Gym.LIZ = true;
                c2354131Gym.LIZIZ = c2354041Gyd.LIZ;
                function1.invoke(c2354131Gym);
            } else {
                abstractC2354141Gyn.LIZ(c2353921GyR, (Function1) aLambdaS30S0300100_51.l1);
            }
        } else {
            Function1 function12 = (Function1) aLambdaS30S0300100_51.l1;
            C2354131Gym c2354131Gym2 = new C2354131Gym(0);
            C2354041Gyd c2354041Gyd2 = (C2354041Gyd) aLambdaS30S0300100_51.l2;
            c2354131Gym2.LIZ = false;
            c2354131Gym2.LIZLLL = "url in valid";
            c2354131Gym2.LIZIZ = c2354041Gyd2.LIZ;
            c2354131Gym2.LIZJ = -1;
            function12.invoke(c2354131Gym2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS30S0300100_51 r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS30S0300100_51.invoke$2(kotlin.jvm.internal.ALambdaS30S0300100_51, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS30S0300100_51) (LINE:84017159) kotlin.jvm.internal.ALambdaS30S0300100_51.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS30S0300100_51(LiveGoodsShelvesViewModel liveGoodsShelvesViewModel, LiveGoodsShelvesViewModel liveGoodsShelvesViewModel2, long j, C1GS9 c1gs9, Map<String, String> map) {
        Object obj;
        super(1);
        this.$t = map;
        this.l2 = liveGoodsShelvesViewModel;
        this.j3 = liveGoodsShelvesViewModel2;
        this.l0 = obj;
        this.l1 = c1gs9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS30S0300100_51) (LINE:84082695) kotlin.jvm.internal.ALambdaS30S0300100_51.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS30S0300100_51(C2353921GyR c2353921GyR, C2353921GyR c2353921GyR2, long j, Function1<? super C2354131Gym, Unit> function1, C2354041Gyd c2354041Gyd) {
        Object obj;
        super(1);
        this.$t = c2354041Gyd;
        this.l0 = c2353921GyR;
        this.j3 = c2353921GyR2;
        this.l1 = obj;
        this.l2 = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS30S0300100_51) (LINE:84148227) kotlin.jvm.internal.ALambdaS30S0300100_51.j3 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS30S0300100_51) (LINE:84148229) kotlin.jvm.internal.ALambdaS30S0300100_51.l2 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS30S0300100_51, kotlin.jvm.internal.Lambda] */
    public ALambdaS30S0300100_51(long j, long j2, DanmuEmojiEditDialog danmuEmojiEditDialog, Function1<? super Boolean, Unit> function1, C2348651Gpw c2348651Gpw) {
        long j3;
        Object obj;
        lambda.$t = c2348651Gpw;
        lambda.j3 = j3;
        lambda.l2 = obj;
        lambda.l1 = danmuEmojiEditDialog;
        lambda.l0 = function1;
        ?? lambda = new Lambda(1);
    }
}
