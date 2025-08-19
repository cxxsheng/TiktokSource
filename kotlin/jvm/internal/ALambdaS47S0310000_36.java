package kotlin.jvm.internal;

import X.C1820340xMT;
import X.C1820360xMV;
import X.C1822560xQ3;
import X.C1824140xSb;
import X.C1824180xSf;
import X.C1840630xtC;
import X.InterfaceC1840010xsC;
import com.bytedance.android.xferrari.livecore.api.v2.StreamOptType;
import com.bytedance.android.xr.business.newlivecore.XrCallingCoreImpl;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.fusion.XrAvCallManager;
import com.bytedance.android.xr.fusion.view.XrFusionTextureViewController;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public class ALambdaS47S0310000_36 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS47S0310000_36 aLambdaS47S0310000_36) {
        XrFusionTextureViewController xrFusionTextureViewController;
        if (((Ref.BooleanRef) aLambdaS47S0310000_36.l1).element && (xrFusionTextureViewController = ((XrAvCallManager) aLambdaS47S0310000_36.l2).f7370m) != null) {
            xrFusionTextureViewController.LJFF(String.valueOf(XrUserManager.LIZJ()), false);
        }
        ((XrAvCallManager) aLambdaS47S0310000_36.l2).LJJI(false, aLambdaS47S0310000_36.z3, true, false, false, false, false, null, null);
        ((Function0) aLambdaS47S0310000_36.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS47S0310000_36 aLambdaS47S0310000_36) {
        boolean z;
        ContactParams.Builder builder = (ContactParams.Builder) aLambdaS47S0310000_36.l2;
        if (((ChatEnterParams) aLambdaS47S0310000_36.l0) != null) {
            z = true;
        } else {
            z = false;
        }
        C1840630xtC c1840630xtC = new C1840630xtC(z, (InterfaceC1840010xsC) aLambdaS47S0310000_36.l1, aLambdaS47S0310000_36.z3, null, 16);
        builder.getClass();
        builder.LIZ.LJIILLIIL = c1840630xtC;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS47S0310000_36 aLambdaS47S0310000_36) {
        C1824180xSf c1824180xSf;
        int iSubscribeAllStreamsAudio;
        C1824140xSb c1824140xSb = ((XrCallingCoreImpl) aLambdaS47S0310000_36.l2).f7374m;
        if (c1824140xSb != null && (c1824180xSf = c1824140xSb.LIZIZ) != null) {
            int i = C1820340xMT.LIZ[((StreamOptType) aLambdaS47S0310000_36.l1).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        c1824180xSf.LIZ.subscribeAllStreamsAudio(!aLambdaS47S0310000_36.z3);
                        iSubscribeAllStreamsAudio = c1824180xSf.LIZ.subscribeAllStreamsVideo(!aLambdaS47S0310000_36.z3);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    iSubscribeAllStreamsAudio = c1824180xSf.LIZ.subscribeAllStreamsVideo(!aLambdaS47S0310000_36.z3);
                }
            } else {
                iSubscribeAllStreamsAudio = c1824180xSf.LIZ.subscribeAllStreamsAudio(!aLambdaS47S0310000_36.z3);
            }
            Function1 function1 = (Function1) aLambdaS47S0310000_36.l0;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(iSubscribeAllStreamsAudio));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS47S0310000_36 aLambdaS47S0310000_36) {
        C1824180xSf c1824180xSf;
        int iPublishStreamAudio;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("muteLocalStreamOpt mute = ");
        sb.append(aLambdaS47S0310000_36.z3);
        sb.append(" streamOptType = ");
        sb.append(((StreamOptType) aLambdaS47S0310000_36.l1).name());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrCallingCoreImpl", StringBuilderCache.release(sb), 1);
        C1824140xSb c1824140xSb = ((XrCallingCoreImpl) aLambdaS47S0310000_36.l2).f7374m;
        if (c1824140xSb != null && (c1824180xSf = c1824140xSb.LIZIZ) != null) {
            int i = C1820360xMV.LIZ[((StreamOptType) aLambdaS47S0310000_36.l1).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (aLambdaS47S0310000_36.z3) {
                            c1824180xSf.LIZ.publishStreamAudio(false);
                        } else {
                            c1824180xSf.LIZ.publishStreamAudio(true);
                        }
                        if (aLambdaS47S0310000_36.z3) {
                            iPublishStreamAudio = c1824180xSf.LIZ.publishStreamVideo(false);
                        } else {
                            iPublishStreamAudio = c1824180xSf.LIZ.publishStreamVideo(true);
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (aLambdaS47S0310000_36.z3) {
                    iPublishStreamAudio = c1824180xSf.LIZ.publishStreamVideo(false);
                } else {
                    iPublishStreamAudio = c1824180xSf.LIZ.publishStreamVideo(true);
                }
            } else if (aLambdaS47S0310000_36.z3) {
                iPublishStreamAudio = c1824180xSf.LIZ.publishStreamAudio(false);
            } else {
                iPublishStreamAudio = c1824180xSf.LIZ.publishStreamAudio(true);
            }
            Function1 function1 = (Function1) aLambdaS47S0310000_36.l0;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(iPublishStreamAudio));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS47S0310000_36(XrCallingCoreImpl xrCallingCoreImpl, XrCallingCoreImpl xrCallingCoreImpl2, StreamOptType streamOptType, boolean z, Function1<? super Integer, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = xrCallingCoreImpl;
        this.l1 = xrCallingCoreImpl2;
        this.z3 = streamOptType;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS47S0310000_36(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, XrAvCallManager xrAvCallManager, boolean z, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = booleanRef;
        this.l2 = booleanRef2;
        this.z3 = xrAvCallManager;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS47S0310000_36(ContactParams.Builder builder, ChatEnterParams chatEnterParams, InterfaceC1840010xsC interfaceC1840010xsC, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l2 = builder;
        this.l0 = chatEnterParams;
        this.l1 = interfaceC1840010xsC;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS47S0310000_36(boolean z, boolean z2, StreamOptType streamOptType, XrCallingCoreImpl xrCallingCoreImpl, Function1<? super Integer, Unit> function1) {
        super(0);
        this.$t = function1;
        this.z3 = z;
        this.l1 = z2;
        this.l2 = streamOptType;
        this.l0 = xrCallingCoreImpl;
    }
}
