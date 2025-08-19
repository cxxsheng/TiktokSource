package com.bytedance.android.sdk.bdticketguard;

import X.AbstractC813090VoG;
import X.C0HUU;
import X.C0VZ5;
import X.C0VZP;
import X.C809820Viz;
import X.C809830Vj0;
import X.C812800Vnn;
import X.C812830Vnq;
import X.C812860Vnt;
import X.C812910Vny;
import X.C813060VoD;
import X.C813100VoH;
import X.C813110VoI;
import X.C813120VoJ;
import X.C813140VoL;
import X.C813180VoP;
import X.C813190VoQ;
import X.C813210VoS;
import X.C813220VoT;
import X.C813260VoX;
import X.C813370Voi;
import X.InterfaceC812560VnP;
import X.InterfaceC812570VnQ;
import X.InterfaceC812750Vni;
import X.InterfaceC812760Vnj;
import X.InterfaceC812900Vnx;
import X.InterfaceC812920Vnz;
import android.os.Build;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.sdk.bdticketguard.init.InitTask;
import com.bytedance.android.sdk.bdticketguard.init.TicketInitThreadManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS480S0000000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public abstract class TicketGuardManager implements InterfaceC812760Vnj {
    public static final /* synthetic */ KProperty[] LIZLLL;
    public volatile InterfaceC812920Vnz LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(98));
    public final AtomicBoolean LIZJ = new AtomicBoolean(false);

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TicketGuardManager.class), "gson", "getGson()Lcom/google/gson/Gson;");
        Reflection.property1(propertyReference1Impl);
        LIZLLL = new KProperty[]{propertyReference1Impl};
    }

    public abstract Pair<Boolean, String> LJIIL(Function3<? super Result<AttestationResult>, ? super Integer, ? super Boolean, Unit> function3);

    public abstract String LJIILIIL();

    public abstract String LJIILJJIL();

    public final Gson LJIILL() {
        Lazy lazy = this.LIZ;
        KProperty[] kPropertyArr = LIZLLL;
        return (Gson) lazy.getValue();
    }

    public abstract InterfaceC812900Vnx LJIILLIIL(InitTask initTask);

    public abstract String LJIJ();

    public abstract String LJIJI();

    public abstract boolean LJIJJ();

    public abstract String LJIJJLI();

    public abstract C813060VoD LJIL(String str);

    public abstract void LJJI(Function2<? super InitTask, ? super InterfaceC812750Vni, Unit> function2);

    public abstract void LJJII(AbstractC813090VoG abstractC813090VoG);

    public abstract void LJJIII(String str);

    public abstract void LJJIIJ(String str, Function2<? super InitTask, ? super InterfaceC812750Vni, Unit> function2);

    public abstract void LJJIIJZLJL(String str, Function2<? super InitTask, ? super InterfaceC812750Vni, Unit> function2);

    public abstract void LJJIIZ(String str, Function2<? super InitTask, ? super InterfaceC812750Vni, Unit> function2);

    public abstract void LJJIJIIJI(String str);

    public abstract void LJJIJIL(C813060VoD c813060VoD);

    public final InterfaceC812920Vnz LJJ() {
        InterfaceC812920Vnz interfaceC812920Vnz = this.LIZIZ;
        if (interfaceC812920Vnz == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ticketGuardInitParam");
        }
        return interfaceC812920Vnz;
    }

    public final Boolean LJIIZILJ(String str) {
        InitTask.Companion.getClass();
        InitTask initTask = InitTask.statusMap.get(str);
        if (initTask == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getInitResult, type=");
            sb.append(str);
            sb.append(", not found");
            C812910Vny.LIZJ(6, "TicketGuardManager", StringBuilderCache.release(sb), null);
            return null;
        }
        return C812830Vnq.LIZ(LJIILLIIL(initTask));
    }

    public final void LJJIJ(InterfaceC812920Vnz interfaceC812920Vnz) {
        AFLambdaS377S0000000_19 aFLambdaS377S0000000_19 = AFLambdaS377S0000000_19.get$arr$(92);
        C809820Viz.LJJIJIIJI.getClass();
        C809830Vj0 c809830Vj0 = C809820Viz.LJIJ;
        KProperty[] kPropertyArr = C809820Viz.LIZLLL;
        if (((Boolean) c809830Vj0.LIZ.LIZ()).booleanValue()) {
            if (this.LIZIZ != null) {
                InterfaceC812920Vnz interfaceC812920Vnz2 = this.LIZIZ;
                if (interfaceC812920Vnz2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ticketGuardInitParam");
                }
                if (aFLambdaS377S0000000_19.invoke$0(interfaceC812920Vnz2) || !aFLambdaS377S0000000_19.invoke$0(interfaceC812920Vnz)) {
                    C812910Vny.LIZIZ("TicketGuardManager", "ticketGuardInitParam is already initialized, skip");
                    return;
                }
            }
            this.LIZIZ = interfaceC812920Vnz;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ticketGuardInitParam impl class: ");
            sb.append(interfaceC812920Vnz.getClass().getName());
            C812910Vny.LIZIZ("TicketGuardManager", StringBuilderCache.release(sb));
            return;
        }
        this.LIZIZ = interfaceC812920Vnz;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enablePersistInitParam is off, ticketGuardInitParam impl class: ");
        sb2.append(interfaceC812920Vnz.getClass().getName());
        C812910Vny.LIZIZ("TicketGuardManager", StringBuilderCache.release(sb2));
    }

    public final void LJJIFFI(AbstractC813090VoG abstractC813090VoG) {
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            C812910Vny.LIZJ(5, "TicketGuardManager", "WARNING: Attempt to init bd_ticket_guard on main thread", null);
            LJJII(abstractC813090VoG);
            return;
        }
        TicketInitThreadManager.LIZJ.getClass();
        C809820Viz.LJJIJIIJI.getClass();
        C0VZ5 c0vz5 = C809820Viz.LJIIIIZZ;
        KProperty[] kPropertyArr = C809820Viz.LIZLLL;
        if (((Boolean) c0vz5.LIZ().LIZ()).booleanValue() && abstractC813090VoG.LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("run init task: ");
            sb.append(abstractC813090VoG.getClass());
            sb.append(" with high priority on demand, source: ");
            sb.append(abstractC813090VoG.LIZJ);
            C812910Vny.LIZIZ("InitTaskManager", StringBuilderCache.release(sb));
            C0HUU.LIZ(abstractC813090VoG.LIZ);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("run init task: ");
        sb2.append(abstractC813090VoG.getClass());
        sb2.append(" with normal priority on demand, source: ");
        sb2.append(abstractC813090VoG.LIZJ);
        C812910Vny.LIZIZ("InitTaskManager", StringBuilderCache.release(sb2));
        abstractC813090VoG.LIZ.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0164  */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.String] */
    @Override // X.InterfaceC812760Vnj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C0VZV> LJ(final X.C812810Vno r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.sdk.bdticketguard.TicketGuardManager.LJ(X.0Vno):java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ba A[PHI: r1
      0x00ba: PHI (r1v15 java.lang.String) = (r1v5 java.lang.String), (r1v16 java.lang.String) binds: [B:58:0x0148, B:29:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014c A[PHI: r1
      0x014c: PHI (r1v6 java.lang.String) = (r1v5 java.lang.String), (r1v15 java.lang.String), (r1v15 java.lang.String) binds: [B:58:0x0148, B:31:0x00be, B:33:0x00c2] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC812760Vnj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(X.C812820Vnp r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.sdk.bdticketguard.TicketGuardManager.LJFF(X.0Vnp):void");
    }

    @Override // X.InterfaceC812760Vnj
    public final C813140VoL LJIIIZ(C813190VoQ c813190VoQ) {
        String strLIZLLL;
        String str;
        ArrayList arrayList = null;
        LJJIJIIJIL("ticket_network", null);
        String strLJIIJ = LJIIJ();
        String strLJIILJJIL = LJIILJJIL();
        String strLJIILIIL = LJIILIIL();
        System.currentTimeMillis();
        ArrayList arrayList2 = new ArrayList();
        AFLambdaS317S0000000_19 aFLambdaS317S0000000_19 = AFLambdaS317S0000000_19.get$arr$(96);
        AFLambdaS317S0000000_19 aFLambdaS317S0000000_192 = AFLambdaS317S0000000_19.get$arr$(97);
        if (!c813190VoQ.LIZLLL) {
            if (strLJIIJ != null && strLJIIJ.length() != 0) {
                if (!Intrinsics.areEqual(c813190VoQ.LIZIZ, "/passport/ticket_guard/verify_pub_key/")) {
                    arrayList2.add(new android.util.Pair("bd-ticket-guard-client-cert", strLJIIJ));
                }
            } else if (strLJIILJJIL != null && strLJIILJJIL.length() != 0) {
                Charset charset = Charsets.UTF_8;
                if (strLJIILJJIL != null) {
                    byte[] bytes = strLJIILJJIL.getBytes(charset);
                    Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                    arrayList2.add(new android.util.Pair("bd-ticket-guard-client-csr", Base64.encodeToString(bytes, 2)));
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
            }
            if (arrayList2.isEmpty()) {
                LJJIJIIJI("get provider header, csr and cert are empty");
            }
        }
        String str2 = "0";
        if (strLJIILIIL != null) {
            if (!Intrinsics.areEqual(c813190VoQ.LIZIZ, "/passport/ticket_guard/verify_pub_key/")) {
                arrayList2.add(new android.util.Pair("bd-ticket-guard-ree-public-key", strLJIILIIL));
            }
            if (!LJIJJ()) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            arrayList2.add(new android.util.Pair("bd-ticket-guard-tee-status", str));
        }
        if (c813190VoQ.LJ || c813190VoQ.LJFF) {
            C813370Voi c813370VoiLJIIIIZZ = LJIIIIZZ();
            if (c813370VoiLJIIIIZZ != null && (strLIZLLL = c813370VoiLJIIIIZZ.LIZLLL()) != null) {
                str2 = strLIZLLL;
            }
            arrayList2.add(new android.util.Pair("bd-ticket-guard-server-cert-sn", str2));
        }
        if (!arrayList2.isEmpty()) {
            arrayList2.add(new android.util.Pair("bd-ticket-guard-version", "3"));
            arrayList2.add(new android.util.Pair("bd-ticket-guard-display-os-version", Build.DISPLAY));
            arrayList2.add(new android.util.Pair("bd-ticket-guard-iteration-version", "2"));
            aFLambdaS317S0000000_19.invoke$0();
            arrayList = arrayList2;
        } else {
            aFLambdaS317S0000000_192.invoke$1();
        }
        return new C813140VoL(strLJIIJ, arrayList, c813190VoQ);
    }

    @Override // X.InterfaceC812760Vnj
    public final C813110VoI LIZ(C813180VoP c813180VoP) throws JSONException {
        long jCurrentTimeMillis;
        C813120VoJ c813120VoJ;
        boolean z;
        String strLJ;
        boolean z2;
        String strLJ2;
        String strLJIIJ;
        String strLIZLLL;
        boolean z3;
        ArrayList arrayList = new ArrayList();
        if (!c813180VoP.LJIIIIZZ && !c813180VoP.LJI && !c813180VoP.LJII) {
            return new C813110VoI(c813180VoP, arrayList, "empty sign type", "", new C813100VoH("", "", 0L, "", "", "", ""), "");
        }
        StringBuilder sb = new StringBuilder();
        String str = c813180VoP.LIZLLL;
        String str2 = c813180VoP.LIZIZ;
        C809820Viz.LJJIJIIJI.getClass();
        C0VZ5 c0vz5 = C809820Viz.LJII;
        KProperty[] kPropertyArr = C809820Viz.LIZLLL;
        String str3 = null;
        if (((Boolean) c0vz5.LIZ().LIZ()).booleanValue()) {
            if (c813180VoP.LJI && (!Intrinsics.areEqual(LJIILLIIL(InitTask.InitTee), C812860Vnt.LIZIZ))) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("initOnDemand by path: ");
                sb2.append(str2);
                LJJIFFI(new C813220VoT(StringBuilderCache.release(sb2), new ALambdaS850S0100000_19(this, 51)));
            }
            if ((c813180VoP.LJII || c813180VoP.LJIIIIZZ || c813180VoP.LJFF) && (!Intrinsics.areEqual(LJIILLIIL(InitTask.InitRee), C812860Vnt.LIZIZ))) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("initOnDemand by path: ");
                sb3.append(str2);
                LJJIFFI(new C813210VoS(StringBuilderCache.release(sb3), new ALambdaS850S0100000_19(this, 52)));
            }
            if ((c813180VoP.LJIIIIZZ || c813180VoP.LJFF) && (!Intrinsics.areEqual(LJIILLIIL(InitTask.InitEncryption), C812860Vnt.LIZIZ))) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("initOnDemand by path: ");
                sb4.append(str2);
                LJJIFFI(new C813210VoS(StringBuilderCache.release(sb4), new ALambdaS850S0100000_19(this, 53)));
            }
        } else {
            LJJIJIIJIL("ticket_network", null);
        }
        String str4 = "3";
        arrayList.add(new android.util.Pair("bd-ticket-guard-version", "3"));
        arrayList.add(new android.util.Pair("bd-ticket-guard-display-os-version", Build.DISPLAY));
        long j = c813180VoP.LIZJ;
        if (j == 0) {
            jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        } else {
            jCurrentTimeMillis = j / 1000;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("ticket=");
        sb5.append(str);
        sb5.append("&path=");
        sb5.append(str2);
        sb5.append("&timestamp=");
        sb5.append(jCurrentTimeMillis);
        String strRelease = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("ticket=");
        sb6.append(C813260VoX.LIZ(str));
        sb6.append("&path=");
        sb6.append(str2);
        sb6.append("&timestamp=");
        sb6.append(jCurrentTimeMillis);
        String strRelease2 = StringBuilderCache.release(sb6);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("contentToSign=");
        sb7.append(strRelease);
        C812910Vny.LIZ("TicketGuardManager", StringBuilderCache.release(sb7));
        C813060VoD c813060VoDLJIL = LJIL(str);
        C813100VoH c813100VoH = new C813100VoH("ticket,path,timestamp", strRelease2, jCurrentTimeMillis, "", "", "", "");
        StringBuilder sb8 = new StringBuilder();
        if (c813180VoP instanceof C0VZP) {
            C812910Vny.LIZIZ("TicketGuardManager", "is ConsumerRequestWithTsSign");
            String str5 = ((C0VZP) c813180VoP).LJIIIZ;
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("input tsSign=");
            sb9.append(str5);
            C812910Vny.LIZIZ("TicketGuardManager", StringBuilderCache.release(sb9));
            try {
                c813120VoJ = (C813120VoJ) LJIILL().fromJson(str5, C813120VoJ.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sd.bdticketguard.TicketGuardManager", "getConsumerRequestContent", "java/lang/Throwable", ProfileManager.VERSION);
                String stackTraceString = Log.getStackTraceString(th);
                Intrinsics.checkExpressionValueIsNotNull(stackTraceString, "Log.getStackTraceString(ignore)");
                TicketGuardEventHelper.LJIILIIL("custom_ts_sign", str5, stackTraceString);
            }
            if (c813120VoJ == null) {
                str3 = null;
                c813120VoJ = new C813120VoJ(str5, null);
            } else {
                str3 = null;
            }
        } else {
            C812910Vny.LIZ("TicketGuardManager", "is ConsumerRequest");
            c813120VoJ = null;
        }
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("combineTsSign=");
        sb10.append(c813120VoJ);
        C812910Vny.LIZ("TicketGuardManager", StringBuilderCache.release(sb10));
        if (c813180VoP.LJI) {
            if (c813060VoDLJIL == null || (strLJIIJ = c813060VoDLJIL.LIZ()) == null || strLJIIJ.length() == 0) {
                strLJIIJ = LJIIJ();
            }
            if (c813120VoJ == null || (strLIZLLL = c813120VoJ.LIZIZ()) == null) {
                if (c813060VoDLJIL != null) {
                    strLIZLLL = c813060VoDLJIL.LIZLLL();
                } else {
                    strLIZLLL = str3;
                }
            }
            String strLIZLLL2 = LIZLLL(strRelease, str2);
            if (strLJIIJ != null && strLJIIJ.length() != 0) {
                if (!Intrinsics.areEqual(str2, "/passport/ticket_guard/verify_pub_key/")) {
                    arrayList.add(new android.util.Pair("bd-ticket-guard-client-cert", strLJIIJ));
                }
                z3 = true;
            } else {
                sb.append("tee error: client cert, ");
                z3 = false;
            }
            if (strLIZLLL != null && strLIZLLL.length() != 0) {
                c813100VoH.LJII(strLIZLLL);
            } else {
                sb.append("tee error: tsSign, ");
                z3 = false;
            }
            if (strLIZLLL2 != null && strLIZLLL2.length() != 0) {
                c813100VoH.LJFF(strLIZLLL2);
                if (z3) {
                    sb8.append("tee, ");
                }
            } else {
                sb.append("tee error: sign, ");
            }
        }
        String str6 = "2";
        if (c813180VoP.LJII || c813180VoP.LJFF) {
            if (!c813180VoP.LJIIIIZZ) {
                str4 = "2";
                z = true;
            } else {
                String strLJIILIIL = LJIILIIL();
                if (c813120VoJ == null || (strLJ2 = c813120VoJ.LIZJ()) == null) {
                    if (c813060VoDLJIL != null) {
                        strLJ2 = c813060VoDLJIL.LJ();
                    } else {
                        strLJ2 = null;
                    }
                }
                String strLIZJ = LIZJ(strRelease, str2);
                if (strLJIILIIL != null && strLJIILIIL.length() != 0) {
                    if (!Intrinsics.areEqual(str2, "/passport/ticket_guard/verify_pub_key/")) {
                        arrayList.add(new android.util.Pair("bd-ticket-guard-ree-public-key", strLJIILIIL));
                    }
                    z = true;
                } else {
                    sb.append("hmac error: public key, ");
                    z = false;
                }
                if (strLJ2 != null && strLJ2.length() != 0) {
                    c813100VoH.LJIIIIZZ(strLJ2);
                } else {
                    sb.append("hmac error: tsSignRee, ");
                    z = false;
                }
                if (strLIZJ != null && strLIZJ.length() != 0) {
                    c813100VoH.LJI(strLIZJ);
                    if (z) {
                        sb8.append("hmac, ");
                    }
                } else {
                    sb.append("hmac error: hmac, ");
                    z = false;
                }
            }
            if (c813180VoP.LJIIIIZZ && z) {
                str6 = str4;
            } else {
                String strLJIILIIL2 = LJIILIIL();
                if (c813120VoJ == null || (strLJ = c813120VoJ.LIZJ()) == null) {
                    if (c813060VoDLJIL != null) {
                        strLJ = c813060VoDLJIL.LJ();
                    } else {
                        strLJ = null;
                    }
                }
                String strLJII = LJII(strRelease, str2);
                if (strLJIILIIL2 != null && strLJIILIIL2.length() != 0) {
                    if (!Intrinsics.areEqual(str2, "/passport/ticket_guard/verify_pub_key/")) {
                        arrayList.add(new android.util.Pair("bd-ticket-guard-ree-public-key", strLJIILIIL2));
                    }
                    z2 = true;
                } else {
                    sb.append("ree error: public key, ");
                    z2 = false;
                }
                if (strLJ != null && strLJ.length() != 0) {
                    c813100VoH.LJIIIIZZ(strLJ);
                } else {
                    sb.append("ree error: tsSignRee, ");
                    z2 = false;
                }
                if (strLJII != null && strLJII.length() != 0) {
                    c813100VoH.LJI(strLJII);
                    if (z2) {
                        sb8.append("ree, ");
                    }
                } else {
                    sb.append("ree error: sign, ");
                }
            }
        }
        arrayList.add(new android.util.Pair("bd-ticket-guard-iteration-version", str6));
        String json = GsonProtectorUtils.toJson(LJIILL(), c813100VoH);
        Intrinsics.checkExpressionValueIsNotNull(json, "gson.toJson(clientData)");
        byte[] bytes = json.getBytes(Charsets.UTF_8);
        Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
        String clientDataBase64 = Base64.encodeToString(bytes, 2);
        arrayList.add(new android.util.Pair("bd-ticket-guard-client-data", clientDataBase64));
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "errorDesc.toString()");
        String string2 = sb8.toString();
        Intrinsics.checkExpressionValueIsNotNull(string2, "signType.toString()");
        Intrinsics.checkExpressionValueIsNotNull(clientDataBase64, "clientDataBase64");
        return new C813110VoI(c813180VoP, arrayList, string, string2, c813100VoH, clientDataBase64);
    }

    public final void onEvent(String str, JSONObject jSONObject) {
        if (this.LIZIZ != null) {
            InterfaceC812920Vnz interfaceC812920Vnz = this.LIZIZ;
            if (interfaceC812920Vnz == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ticketGuardInitParam");
            }
            interfaceC812920Vnz.getMonitor().onEvent(str, jSONObject);
        }
    }

    public final void LJJIJIIJIL(String str, Function2<? super InitTask, ? super InterfaceC812750Vni, Unit> function2) {
        C809820Viz.LJJIJIIJI.getClass();
        C0VZ5 c0vz5 = C809820Viz.LJI;
        KProperty[] kPropertyArr = C809820Viz.LIZLLL;
        if (((Boolean) c0vz5.LIZ().LIZ()).booleanValue()) {
            LJJIIJZLJL(str, function2);
            LJJIIJ(str, function2);
            LJJIIZ(str, function2);
        } else {
            LJJIIJZLJL(str, function2);
            LJJIIZ(str, function2);
            LJJIIJ(str, function2);
        }
        if (Intrinsics.areEqual(str, "init")) {
            LJIIL(AFLambdaS480S0000000_19.get$arr$(1));
        }
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [X.0Vnk] */
    public final void LJJIIZI(final InterfaceC812570VnQ interfaceC812570VnQ, final String str) {
        boolean z;
        final boolean z2;
        final String strLJIILJJIL;
        InterfaceC812920Vnz interfaceC812920VnzLJJ;
        final InterfaceC812560VnP interfaceC812560VnPLIZ;
        String strLJIIJ = LJIIJ();
        boolean z3 = false;
        if (strLJIIJ != null && strLJIIJ.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (LJIIIIZZ() == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            strLJIILJJIL = LJIILJJIL();
        } else {
            strLJIILJJIL = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestCert, needClient=");
        sb.append(z);
        sb.append(", needServer=");
        sb.append(z2);
        C812910Vny.LIZ("TicketGuardManager", StringBuilderCache.release(sb));
        final ?? r8 = new InterfaceC812570VnQ() { // from class: X.0Vnk
            @Override // X.InterfaceC812570VnQ
            public final void onCallback(String str2, String str3) {
                this.LIZ.LJIIJJI(str2, str3);
                InterfaceC812570VnQ interfaceC812570VnQ2 = interfaceC812570VnQ;
                if (interfaceC812570VnQ2 != null) {
                    interfaceC812570VnQ2.onCallback(str2, str3);
                }
            }
        };
        if (strLJIILJJIL == null || strLJIILJJIL.length() == 0) {
            z3 = true;
        }
        boolean z4 = !z2;
        if (z3 && z4) {
            C812910Vny.LIZ("TicketGuardNetworkHelper", "getCert, no need for any cert. callback");
            r8.onCallback(null, null);
            return;
        }
        TicketGuardManager ticketGuardManager = C812800Vnn.LIZ;
        if (ticketGuardManager != null && (interfaceC812920VnzLJJ = ticketGuardManager.LJJ()) != null && (interfaceC812560VnPLIZ = interfaceC812920VnzLJJ.LIZ()) != null) {
            ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0VnO
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r13v0, types: [com.bytedance.android.sdk.bdticketguard.TicketGuardNetworkHelper$requestCert$1] */
                @Override // java.lang.Runnable
                public final void run() {
                    final boolean z5;
                    String str2 = strLJIILJJIL;
                    boolean z6 = z2;
                    final String str3 = str;
                    final InterfaceC812570VnQ interfaceC812570VnQ2 = r8;
                    InterfaceC812560VnP interfaceC812560VnP = interfaceC812560VnPLIZ;
                    if (str2 != null && str2.length() != 0) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    final boolean z7 = !z6;
                    HashMap map = new HashMap();
                    if (str2 != null && str2.length() != 0) {
                        Charset charset = Charsets.UTF_8;
                        if (str2 != null) {
                            byte[] bytes = str2.getBytes(charset);
                            Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                            map.put("csr", Base64.encodeToString(bytes, 2));
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }
                    }
                    if (z6) {
                        map.put("server_data", ProfileManager.VERSION);
                    }
                    C0VVH c0vvh = new C0VVH("x-tt-request-tag", "t=" + (!Intrinsics.areEqual(str3, "init") ? 1 : 0) + ";n=1");
                    ?? r13 = new Function5<Long, String, String, String, String, Unit>() { // from class: com.bytedance.android.sdk.bdticketguard.TicketGuardNetworkHelper$requestCert$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(5);
                        }

                        @Override // kotlin.jvm.functions.Function5
                        public /* bridge */ /* synthetic */ Unit invoke(Long l, String str4, String str5, String str6, String str7) {
                            invoke(l.longValue(), str4, str5, str6, str7);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(long j, String str4, String str5, String str6, String str7) {
                            boolean z8;
                            boolean z9;
                            String str8 = str3;
                            boolean z10 = z5;
                            boolean z11 = z7;
                            boolean z12 = false;
                            if (str5 != null && str5.length() != 0) {
                                z8 = false;
                            } else {
                                z8 = true;
                            }
                            boolean z13 = !z8;
                            if (str6 != null && str6.length() != 0) {
                                z9 = false;
                            } else {
                                z9 = true;
                            }
                            boolean z14 = !z9;
                            if (str7 == null || str7.length() == 0) {
                                z12 = true;
                            }
                            TicketGuardEventHelper.LJIIZILJ(j, null, str8, str4, true, z10, z11, z13, z14, !z12);
                            interfaceC812570VnQ2.onCallback(str5, str6);
                        }
                    };
                    Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.bytedance.android.sdk.bdticketguard.TicketGuardNetworkHelper$requestCert$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(String str4) {
                            invoke2(str4);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(String str4) {
                            TicketGuardEventHelper.LJIIZILJ(0L, str4, str3, null, false, z5, z7, false, false, false);
                            interfaceC812570VnQ2.onCallback(null, null);
                        }
                    };
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C805850Vca c805850VcaLIZ = interfaceC812560VnP.LIZ("https://security.snssdk.com/passport/ticket_guard/get_client_cert/", CollectionsKt__CollectionsKt.arrayListOf(c0vvh), map);
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        if (c805850VcaLIZ != null && c805850VcaLIZ.LIZJ != null) {
                            String str4 = (String) ((HashMap) C805860Vcb.LIZ(c805850VcaLIZ)).get("x-tt-logid");
                            if (str4 == null) {
                                str4 = "";
                            }
                            String str5 = c805850VcaLIZ.LIZJ;
                            if (str5 == null) {
                                str5 = "{}";
                            }
                            JSONObject jSONObjectOptJSONObject = new JSONObject(str5).optJSONObject("data");
                            if (jSONObjectOptJSONObject != null) {
                                r13.invoke(jCurrentTimeMillis2, str4, jSONObjectOptJSONObject.optString("cert"), jSONObjectOptJSONObject.optString("server_cert"), jSONObjectOptJSONObject.optString("server_sn"));
                                return;
                            } else {
                                function1.invoke2((String) null);
                                return;
                            }
                        }
                        function1.invoke2("resp or resp.body is null");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sd.bdticketguard.TicketGuardNetworkHelper", "requestCert$bd_ticket_guard_api_release", "java/lang/Exception", ProfileManager.VERSION);
                        C812910Vny.LIZJ(6, "TicketGuardNetworkHelper", "get cert exception", e);
                        function1.invoke2(Log.getStackTraceString(e));
                    }
                }
            }));
        } else {
            C812910Vny.LIZ("TicketGuardNetworkHelper", "get cert fail, for no network implementation");
            r8.onCallback(null, null);
        }
    }
}
