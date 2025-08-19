package kotlin.jvm.internal;

import X.AbstractC2354141Gyn;
import X.C1618190s6Q;
import X.C1748690vUu;
import X.C2336421GQz;
import X.C2340041Gc3;
import X.C2342921Ggh;
import X.C2353921GyR;
import X.C2353931GyS;
import X.C2354071Gyg;
import X.C2354121Gyl;
import X.C2354131Gym;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.ss.android.ugc.aweme.im.sdk.media.process.MediaProcessor;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.DrawTicketParamsInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes48.dex */
public class ALambdaS74S1300000_51 extends Lambda implements Function1 {
    public final int $t;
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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS74S1300000_51 aLambdaS74S1300000_51, Object obj) {
        IWRDSMessageManager iWRDSMessageManager;
        final IMessage newestWRDSMessage;
        IMessageManager it = (IMessageManager) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) it) != null && (newestWRDSMessage = iWRDSMessageManager.getNewestWRDSMessage((String) ((Ref.ObjectRef) aLambdaS74S1300000_51.l1).element)) != null) {
            final C2336421GQz c2336421GQz = (C2336421GQz) aLambdaS74S1300000_51.l3;
            final String str = aLambdaS74S1300000_51.s0;
            final IBDXBridgeContext iBDXBridgeContext = (IBDXBridgeContext) aLambdaS74S1300000_51.l2;
            String str2 = c2336421GQz.d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Stream Message Method: ");
            sb.append(str);
            sb.append(" Latest Message, msgId: ");
            sb.append(newestWRDSMessage.getMessageId());
            sb.append(", isFromWrds: ");
            sb.append(C1618190s6Q.LIZIZ(newestWRDSMessage));
            ALogger.i(str2, StringBuilderCache.release(sb));
            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.1GQx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2336421GQz c2336421GQz2 = c2336421GQz;
                    IMessage iMessage = newestWRDSMessage;
                    String str3 = str;
                    IBDXBridgeContext iBDXBridgeContext2 = iBDXBridgeContext;
                    c2336421GQz2.getClass();
                    C2336421GQz.LIZ(iMessage, str3, iBDXBridgeContext2);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS74S1300000_51 aLambdaS74S1300000_51, Object obj) {
        C2354121Gyl it = (C2354121Gyl) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MediaProcessor.LIZIZ(it, (C2353931GyS) aLambdaS74S1300000_51.l2);
        if (!((C2353931GyS) aLambdaS74S1300000_51.l2).LJI) {
            Function0 function0 = (Function0) aLambdaS74S1300000_51.l1;
            if (function0 != null) {
                function0.invoke();
            }
            IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scene ");
            sb.append(aLambdaS74S1300000_51.s0);
            sb.append(" downloadStoryPicture pictureProcessResult: ");
            sb.append(it);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            ((Function1) aLambdaS74S1300000_51.l3).invoke(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS74S1300000_51 aLambdaS74S1300000_51, Object obj) {
        C2354131Gym it = (C2354131Gym) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MediaProcessor.LIZIZ(it, (C2353921GyR) aLambdaS74S1300000_51.l2);
        if (!((C2353921GyR) aLambdaS74S1300000_51.l2).LJI) {
            IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scene ");
            sb.append(aLambdaS74S1300000_51.s0);
            sb.append(" downloadStoryVideo VideoProcessResult: ");
            sb.append(it);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            Function0 function0 = (Function0) aLambdaS74S1300000_51.l1;
            if (function0 != null) {
                function0.invoke();
            }
            ((Function1) aLambdaS74S1300000_51.l3).invoke(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS74S1300000_51 aLambdaS74S1300000_51, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = (String) it.getFirst();
        String str2 = (String) it.getSecond();
        if (C1748690vUu.LIZ(str)) {
            C2353921GyR c2353921GyR = (C2353921GyR) aLambdaS74S1300000_51.l1;
            c2353921GyR.LJIIJJI = str;
            AbstractC2354141Gyn<Input, Output> abstractC2354141Gyn = ((C2354071Gyg) aLambdaS74S1300000_51.l3).LIZIZ;
            if (abstractC2354141Gyn == 0) {
                Function1 function1 = (Function1) aLambdaS74S1300000_51.l2;
                C2354131Gym c2354131Gym = new C2354131Gym(0);
                c2354131Gym.LIZ = true;
                c2354131Gym.LJFF = str;
                function1.invoke(c2354131Gym);
            } else {
                abstractC2354141Gyn.LIZ(c2353921GyR, (Function1) aLambdaS74S1300000_51.l2);
            }
        } else {
            IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VideoDownloadProcess, downloadError downloadUrl ");
            sb.append(aLambdaS74S1300000_51.s0);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            Function1 function12 = (Function1) aLambdaS74S1300000_51.l2;
            C2354131Gym c2354131Gym2 = new C2354131Gym(0);
            C2354071Gyg c2354071Gyg = (C2354071Gyg) aLambdaS74S1300000_51.l3;
            c2354131Gym2.LIZ = false;
            c2354131Gym2.LIZLLL = str2;
            c2354131Gym2.LIZIZ = c2354071Gyg.LIZ;
            c2354131Gym2.LIZJ = -2;
            function12.invoke(c2354131Gym2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS74S1300000_51 aLambdaS74S1300000_51, Object obj) {
        List<Map<String, String>> trackParamsList;
        ((C2342921Ggh) aLambdaS74S1300000_51.l3).LIZLLL(aLambdaS74S1300000_51.s0, (Map) aLambdaS74S1300000_51.l2);
        DrawTicketParamsInfo drawTicketParamsInfo = (DrawTicketParamsInfo) aLambdaS74S1300000_51.l1;
        if (drawTicketParamsInfo != null && (trackParamsList = drawTicketParamsInfo.getTrackParamsList()) != null) {
            C2342921Ggh c2342921Ggh = (C2342921Ggh) aLambdaS74S1300000_51.l3;
            Iterator<T> it = trackParamsList.iterator();
            while (it.hasNext()) {
                C2340041Gc3.LIZIZ(c2342921Ggh.a, "card", "card", "3004", "fail", "error", (Map) it.next());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS74S1300000_51 aLambdaS74S1300000_51, Object obj) {
        List<Map<String, String>> trackParamsList;
        ((C2342921Ggh) aLambdaS74S1300000_51.l3).LIZJ(aLambdaS74S1300000_51.s0, (Map) aLambdaS74S1300000_51.l2);
        DrawTicketParamsInfo drawTicketParamsInfo = (DrawTicketParamsInfo) aLambdaS74S1300000_51.l1;
        if (drawTicketParamsInfo != null && (trackParamsList = drawTicketParamsInfo.getTrackParamsList()) != null) {
            C2342921Ggh c2342921Ggh = (C2342921Ggh) aLambdaS74S1300000_51.l3;
            Iterator<T> it = trackParamsList.iterator();
            while (it.hasNext()) {
                C2340041Gc3.LIZIZ(c2342921Ggh.a, "card", "button", "3004", "fail", "error", (Map) it.next());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS74S1300000_51(C2353931GyS c2353931GyS, C2353931GyS c2353931GyS2, Function0<Unit> function0, String str, Function1<? super C2354121Gyl, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = c2353931GyS;
        this.l1 = c2353931GyS2;
        this.s0 = function0;
        this.l3 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS74S1300000_51(C2353921GyR c2353921GyR, C2353921GyR c2353921GyR2, C2354071Gyg c2354071Gyg, Function1<? super C2354131Gym, Unit> function1, String str) {
        super(1);
        this.$t = str;
        this.l1 = c2353921GyR;
        this.l3 = c2353921GyR2;
        this.l2 = c2354071Gyg;
        this.s0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS74S1300000_51(C2342921Ggh c2342921Ggh, C2342921Ggh c2342921Ggh2, String str, Map<String, String> map, DrawTicketParamsInfo drawTicketParamsInfo) {
        super(1);
        this.$t = drawTicketParamsInfo;
        this.l3 = c2342921Ggh;
        this.s0 = c2342921Ggh2;
        this.l2 = str;
        this.l1 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS74S1300000_51(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, C2336421GQz c2336421GQz, String str, IBDXBridgeContext iBDXBridgeContext) {
        super(1);
        this.$t = iBDXBridgeContext;
        this.l1 = objectRef;
        this.l3 = objectRef2;
        this.s0 = c2336421GQz;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS74S1300000_51(C2353921GyR c2353921GyR, C2353921GyR c2353921GyR2, String str, Function0<Unit> function0, Function1<? super C2354131Gym, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = c2353921GyR;
        this.s0 = c2353921GyR2;
        this.l1 = str;
        this.l3 = function0;
    }
}
