package kotlin.jvm.internal;

import X.C1741600vJT;
import X.C1741610vJU;
import X.C1744610vOK;
import X.C1754270vdu;
import X.InterfaceC558370LoO;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.live.FeedVoipShareInviteViewHolder;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.uploader.EncryptCommonMediaFileUploader;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public class ALambdaS22S0300100_34 extends Lambda implements Function1 {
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
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS22S0300100_34 aLambdaS22S0300100_34, Object obj) {
        int iLIZLLL;
        Exception exc;
        Throwable th = (Throwable) obj;
        C1741600vJT c1741600vJT = (C1741600vJT) aLambdaS22S0300100_34.l1;
        c1741600vJT.getClass();
        c1741600vJT.LIZJ = System.currentTimeMillis();
        Function1 function1 = (Function1) aLambdaS22S0300100_34.l0;
        if (function1 != null) {
            if ((th instanceof ApiServerException) && (exc = (Exception) th) != null) {
                iLIZLLL = IMExtKt.LIZLLL(exc);
            } else {
                iLIZLLL = -1;
            }
            function1.invoke(Integer.valueOf(iLIZLLL));
        }
        C1741610vJU c1741610vJU = (C1741610vJU) aLambdaS22S0300100_34.l2;
        long j = aLambdaS22S0300100_34.j3;
        String message = th.getMessage();
        c1741610vJU.getClass();
        HashMap mapLIZ = C1741610vJU.LIZ(j, null, null, message);
        mapLIZ.put(Scene.SCENE_SERVICE, "add_elfemoji");
        ((C1741600vJT) aLambdaS22S0300100_34.l1).LIZ(th.getMessage(), mapLIZ, false);
        IMModuleTag iMModuleTag = IMModuleTag.IM_ELF_EMOJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request error!, it.message");
        sb.append(th.getMessage());
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS22S0300100_34 aLambdaS22S0300100_34, Object obj) {
        SessionInfo sessionInfo;
        IMUser iMUser = (IMUser) obj;
        if ((iMUser != null && iMUser.getFollowStatus() == 2) || ((sessionInfo = (SessionInfo) aLambdaS22S0300100_34.l2) != null && sessionInfo.isGroupChat())) {
            ((Function0) aLambdaS22S0300100_34.l0).invoke();
        } else {
            IIMXRtcProxy xrtcProxy = C1754270vdu.LIZ().getProxy().getXrtcProxy();
            if (xrtcProxy != null) {
                xrtcProxy.LJII(aLambdaS22S0300100_34.j3, new ALambdaS481S0200000_8((Message) aLambdaS22S0300100_34.l1, (Message) aLambdaS22S0300100_34.l0, (Function0<Unit>) 55));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS22S0300100_34 aLambdaS22S0300100_34, Object obj) {
        SessionInfo sessionInfo;
        IMUser iMUser = (IMUser) obj;
        if ((iMUser != null && iMUser.getFollowStatus() == 2) || ((sessionInfo = ((FeedVoipShareInviteViewHolder) aLambdaS22S0300100_34.l2).n4) != null && sessionInfo.isGroupChat())) {
            ((Function0) aLambdaS22S0300100_34.l0).invoke();
        } else {
            IIMXRtcProxy xrtcProxy = C1754270vdu.LIZ().getProxy().getXrtcProxy();
            if (xrtcProxy != null) {
                xrtcProxy.LJII(aLambdaS22S0300100_34.j3, new ALambdaS481S0200000_8((Message) aLambdaS22S0300100_34.l1, (Message) aLambdaS22S0300100_34.l0, (Function0<Unit>) 58));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS22S0300100_34 aLambdaS22S0300100_34, Object obj) {
        String str = (String) obj;
        IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ch.kb compileOnBackground finish, cost ");
        sb.append(System.currentTimeMillis() - aLambdaS22S0300100_34.j3);
        sb.append("  originPath ");
        sb.append(str);
        sb.append(" compileResult ");
        sb.append(((EncryptCommonMediaFileUploader) aLambdaS22S0300100_34.l2).LIZ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1744610vOK c1744610vOK = (C1744610vOK) aLambdaS22S0300100_34.l1;
        c1744610vOK.LIZ.LJIIIZ = str;
        ((EncryptCommonMediaFileUploader) aLambdaS22S0300100_34.l2).LIZJ(c1744610vOK, (InterfaceC558370LoO) aLambdaS22S0300100_34.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S0300100_34(long j, EncryptCommonMediaFileUploader encryptCommonMediaFileUploader, C1744610vOK c1744610vOK, InterfaceC558370LoO interfaceC558370LoO, int i) {
        super(1);
        this.$t = i;
        this.j3 = j;
        this.l2 = encryptCommonMediaFileUploader;
        this.l1 = c1744610vOK;
        this.l0 = interfaceC558370LoO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS22S0300100_34) (LINE:84082697) kotlin.jvm.internal.ALambdaS22S0300100_34.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS22S0300100_34(SessionInfo sessionInfo, SessionInfo sessionInfo2, Function0<Unit> function0, long j, Message message) {
        Object obj;
        super(1);
        this.$t = message;
        this.l2 = sessionInfo;
        this.l0 = sessionInfo2;
        this.j3 = function0;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0000: IPUT (r8 I:int), (r2 I:kotlin.jvm.internal.ALambdaS22S0300100_34) (LINE:84148224) kotlin.jvm.internal.ALambdaS22S0300100_34.$t int, block:B:2:0x0000 */
    public ALambdaS22S0300100_34(C1741600vJT c1741600vJT, C1741600vJT c1741600vJT2, Function1<? super Integer, Unit> function1, C1741610vJU c1741610vJU, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l1 = c1741600vJT;
        this.l0 = c1741600vJT2;
        this.l2 = function1;
        this.j3 = c1741610vJU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS22S0300100_34) (LINE:84213769) kotlin.jvm.internal.ALambdaS22S0300100_34.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS22S0300100_34(FeedVoipShareInviteViewHolder feedVoipShareInviteViewHolder, FeedVoipShareInviteViewHolder feedVoipShareInviteViewHolder2, Function0<Unit> function0, long j, Message message) {
        Object obj;
        super(1);
        this.$t = message;
        this.l2 = feedVoipShareInviteViewHolder;
        this.l0 = feedVoipShareInviteViewHolder2;
        this.j3 = function0;
        this.l1 = obj;
    }
}
