package kotlin.jvm.internal;

import X.C812840Vnr;
import X.C812850Vns;
import X.C812860Vnt;
import X.C812870Vnu;
import X.C812890Vnw;
import X.C812910Vny;
import X.C813570Vp2;
import X.InterfaceC812570VnQ;
import X.InterfaceC812750Vni;
import X.InterfaceC812880Vnv;
import X.InterfaceC812900Vnx;
import com.bytedance.android.sdk.bdticketguard.MainTicketGuardManager;
import com.bytedance.android.sdk.bdticketguard.init.InitTask;
import com.bytedance.android.sdk.bdticketguard.init.TicketInitTaskManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes13.dex */
public class ALambdaS185S1200000_19 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS185S1200000_19 aLambdaS185S1200000_19, Object obj, Object obj2) {
        final InterfaceC812750Vni interfaceC812750Vni = (InterfaceC812750Vni) obj2;
        final MainTicketGuardManager mainTicketGuardManager = (MainTicketGuardManager) aLambdaS185S1200000_19.l2;
        final String str = aLambdaS185S1200000_19.s0;
        final Function2 function2 = (Function2) aLambdaS185S1200000_19.l1;
        mainTicketGuardManager.getClass();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        TicketInitTaskManager ticketInitTaskManager = TicketInitTaskManager.LJII;
        final InitTask initTask = InitTask.InitEncryption;
        Function1<InterfaceC812880Vnv, InterfaceC812750Vni> function1 = new Function1<InterfaceC812880Vnv, InterfaceC812750Vni>() { // from class: com.bytedance.android.sdk.bdticketguard.MainTicketGuardManager$loadEncryptionInner$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v13, types: [T, X.0Vnu] */
            /* JADX WARN: Type inference failed for: r0v15, types: [T, X.0Vnr] */
            /* JADX WARN: Type inference failed for: r1v10, types: [T, X.0Vni, X.0Vnr] */
            /* JADX WARN: Type inference failed for: r6v1, types: [T, X.0Vnv] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ InterfaceC812750Vni invoke(InterfaceC812880Vnv interfaceC812880Vnv) throws JSONException {
                objectRef.element = interfaceC812880Vnv;
                InterfaceC812900Vnx interfaceC812900Vnx = interfaceC812750Vni;
                C812860Vnt c812860Vnt = C812860Vnt.LIZIZ;
                if (!Intrinsics.areEqual(interfaceC812900Vnx, c812860Vnt)) {
                    Ref.ObjectRef objectRef2 = objectRef;
                    ?? r1 = C812840Vnr.LIZIZ;
                    objectRef2.element = r1;
                    return r1;
                }
                Ref.ObjectRef objectRef3 = objectRef;
                if (objectRef3.element instanceof C812850Vns) {
                    C812890Vnw c812890Vnw = InterfaceC812900Vnx.LIZ;
                    boolean zLJIILL = mainTicketGuardManager.LJJIJLIJ().LJIILL();
                    c812890Vnw.getClass();
                    T t2 = c812860Vnt;
                    if (!zLJIILL) {
                        t2 = C812840Vnr.LIZIZ;
                    }
                    objectRef3.element = t2;
                }
                if (objectRef.element instanceof C812840Vnr) {
                    if (Intrinsics.areEqual(str, "ticket_network")) {
                        objectRef.element = C812840Vnr.LIZIZ;
                    } else {
                        objectRef.element = C812870Vnu.LIZIZ;
                        booleanRef.element = true;
                    }
                }
                InterfaceC812900Vnx interfaceC812900Vnx2 = (InterfaceC812900Vnx) objectRef.element;
                if (!(interfaceC812900Vnx2 instanceof InterfaceC812750Vni)) {
                    interfaceC812900Vnx2 = null;
                }
                InterfaceC812750Vni interfaceC812750Vni2 = (InterfaceC812750Vni) interfaceC812900Vnx2;
                if (interfaceC812750Vni2 != null) {
                    return interfaceC812750Vni2;
                }
                return C812840Vnr.LIZIZ;
            }
        };
        ticketInitTaskManager.getClass();
        TicketInitTaskManager.LIZ(initTask, function2, function1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadEncryptionInner, shouldRequestCert=");
        sb.append(booleanRef.element);
        C812910Vny.LIZ("MainTicketGuardManager", StringBuilderCache.release(sb));
        if (booleanRef.element) {
            mainTicketGuardManager.LJJIIZI(new InterfaceC812570VnQ() { // from class: X.0Vo4
                @Override // X.InterfaceC812570VnQ
                public final void onCallback(String str2, String str3) {
                    boolean z;
                    boolean z2;
                    InterfaceC812750Vni interfaceC812750Vni2;
                    Object obj3;
                    boolean z3 = true;
                    if (mainTicketGuardManager.LJJIJLIJ().LJI != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getCert callback, resClientCert=");
                    if (str2 != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sb2.append(z2);
                    sb2.append(", resServerCert=");
                    if (str3 == null) {
                        z3 = false;
                    }
                    sb2.append(z3);
                    sb2.append(", getCertResult=");
                    sb2.append(z);
                    C812910Vny.LIZ("MainTicketGuardManager", StringBuilderCache.release(sb2));
                    TicketInitTaskManager ticketInitTaskManager2 = TicketInitTaskManager.LJII;
                    InitTask initTask2 = InitTask.InitEncryption;
                    if (z) {
                        interfaceC812750Vni2 = C812860Vnt.LIZIZ;
                    } else {
                        interfaceC812750Vni2 = C812840Vnr.LIZIZ;
                    }
                    ticketInitTaskManager2.getClass();
                    TicketInitTaskManager.LIZLLL(initTask2, interfaceC812750Vni2);
                    Function2 function22 = function2;
                    if (function22 != null) {
                        InitTask initTask3 = initTask;
                        if (z) {
                            obj3 = C812860Vnt.LIZIZ;
                        } else {
                            obj3 = C812840Vnr.LIZIZ;
                        }
                        function22.invoke(initTask3, obj3);
                    }
                }
            }, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(final ALambdaS185S1200000_19 aLambdaS185S1200000_19, Object obj, Object obj2) {
        boolean zBooleanValue = false;
        if (Intrinsics.areEqual((InterfaceC812900Vnx) obj2, C812860Vnt.LIZIZ)) {
            C813570Vp2 c813570Vp2 = ((MainTicketGuardManager) aLambdaS185S1200000_19.l2).LJIIIIZZ.get("encryption");
            if (c813570Vp2 == null) {
                Intrinsics.throwNpe();
            }
            final C813570Vp2 c813570Vp22 = c813570Vp2;
            Boolean bool = c813570Vp22.LIZ;
            Boolean bool2 = Boolean.TRUE;
            if (!Intrinsics.areEqual(bool, bool2)) {
                synchronized (c813570Vp22.LIZIZ) {
                    if (c813570Vp22.LIZ == null) {
                        c813570Vp22.LIZ = Boolean.valueOf(((MainTicketGuardManager) aLambdaS185S1200000_19.l2).LJJIJLIJ().LJIILL());
                    }
                    if (!Intrinsics.areEqual(c813570Vp22.LIZ, bool2) && !Intrinsics.areEqual(aLambdaS185S1200000_19.s0, "ticket_network")) {
                        ((MainTicketGuardManager) aLambdaS185S1200000_19.l2).LJJIIZI(new InterfaceC812570VnQ() { // from class: X.0Vof
                            @Override // X.InterfaceC812570VnQ
                            public final void onCallback(String str, String str2) {
                                boolean z;
                                C813570Vp2 c813570Vp23 = c813570Vp22;
                                boolean zBooleanValue2 = false;
                                if (((MainTicketGuardManager) aLambdaS185S1200000_19.l2).LJJIJLIJ().LJI != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c813570Vp23.LIZ = Boolean.valueOf(z);
                                MainTicketGuardManager mainTicketGuardManager = (MainTicketGuardManager) aLambdaS185S1200000_19.l2;
                                Boolean bool3 = c813570Vp22.LIZ;
                                if (bool3 != null) {
                                    zBooleanValue2 = bool3.booleanValue();
                                }
                                Function2 function2 = (Function2) aLambdaS185S1200000_19.l1;
                                mainTicketGuardManager.getClass();
                                MainTicketGuardManager.LJJJI(zBooleanValue2, "encryption", function2);
                            }
                        }, aLambdaS185S1200000_19.s0);
                    } else {
                        MainTicketGuardManager mainTicketGuardManager = (MainTicketGuardManager) aLambdaS185S1200000_19.l2;
                        Boolean bool3 = c813570Vp22.LIZ;
                        if (bool3 != null) {
                            zBooleanValue = bool3.booleanValue();
                        }
                        Function2 function2 = (Function2) aLambdaS185S1200000_19.l1;
                        mainTicketGuardManager.getClass();
                        MainTicketGuardManager.LJJJI(zBooleanValue, "encryption", function2);
                    }
                }
            } else {
                MainTicketGuardManager mainTicketGuardManager2 = (MainTicketGuardManager) aLambdaS185S1200000_19.l2;
                Function2 function22 = (Function2) aLambdaS185S1200000_19.l1;
                mainTicketGuardManager2.getClass();
                MainTicketGuardManager.LJJJI(true, "encryption", function22);
            }
            ((MainTicketGuardManager) aLambdaS185S1200000_19.l2).LJJIJL();
        } else {
            MainTicketGuardManager mainTicketGuardManager3 = (MainTicketGuardManager) aLambdaS185S1200000_19.l2;
            Function2 function23 = (Function2) aLambdaS185S1200000_19.l1;
            mainTicketGuardManager3.getClass();
            MainTicketGuardManager.LJJJI(false, "encryption", function23);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS185S1200000_19(MainTicketGuardManager mainTicketGuardManager, String str, Function2 function2, int i) {
        super(2);
        this.$t = i;
        this.l2 = mainTicketGuardManager;
        this.s0 = str;
        this.l1 = function2;
    }
}
