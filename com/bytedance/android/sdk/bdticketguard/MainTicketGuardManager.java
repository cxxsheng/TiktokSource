package com.bytedance.android.sdk.bdticketguard;

import X.AbstractC813090VoG;
import X.C0VZ5;
import X.C21751019xh;
import X.C809820Viz;
import X.C809830Vj0;
import X.C812840Vnr;
import X.C812850Vns;
import X.C812860Vnt;
import X.C812910Vny;
import X.C813060VoD;
import X.C813370Voi;
import X.C813380Voj;
import X.C813400Vol;
import X.C813530Voy;
import X.C813550Vp0;
import X.C813570Vp2;
import X.InterfaceC812750Vni;
import X.InterfaceC812900Vnx;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Base64;
import android.util.Log;
import com.bytedance.android.sdk.bdticketguard.init.InitTask;
import com.bytedance.android.sdk.bdticketguard.init.TicketInitTaskManager;
import com.bytedance.android.sdk.bdticketguard.init.TicketInitThreadManager;
import com.bytedance.android.sdk.bdticketguard.key.TeeKeyHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.ByteArrayInputStream;
import java.nio.charset.Charset;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.interfaces.ECPublicKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS144S1100000_19;
import kotlin.jvm.internal.ALambdaS185S1200000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import net.bytedance.zdplib.Delta;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class MainTicketGuardManager extends TicketGuardManager {
    public static final /* synthetic */ KProperty[] LJIILJJIL;
    public C813530Voy<AttestationResult> LJ;
    public volatile String LJII;
    public volatile Function1<? super JSONObject, Unit> LJIILIIL;
    public final AtomicBoolean LJFF = new AtomicBoolean(false);
    public final AtomicBoolean LJI = new AtomicBoolean(false);
    public final Map<String, C813570Vp2> LJIIIIZZ = MapsKt__MapsKt.mapOf(TuplesKt.to("ree", new C813570Vp2()), TuplesKt.to("tee", new C813570Vp2()), TuplesKt.to("encryption", new C813570Vp2()));
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 46));
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 47));
    public final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 44));
    public final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 45));

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MainTicketGuardManager.class), "sp", "getSp()Landroid/content/SharedPreferences;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MainTicketGuardManager.class), "teeKeyHelper", "getTeeKeyHelper()Lcom/bytedance/android/sdk/bdticketguard/key/TeeKeyHelper;");
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MainTicketGuardManager.class), "reeKeyHelper", "getReeKeyHelper()Lcom/bytedance/android/sdk/bdticketguard/key/ReeKeyHelper;");
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MainTicketGuardManager.class), "savedTicketData", "getSavedTicketData()Ljava/util/Map;");
        Reflection.property1(propertyReference1Impl4);
        LJIILJJIL = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public final C813380Voj LJJIJLIJ() {
        Lazy lazy = this.LJIIJJI;
        KProperty[] kPropertyArr = LJIILJJIL;
        return (C813380Voj) lazy.getValue();
    }

    public final Map<String, C813060VoD> LJJIL() {
        Lazy lazy = this.LJIIL;
        KProperty[] kPropertyArr = LJIILJJIL;
        return (Map) lazy.getValue();
    }

    public final SharedPreferences LJJIZ() {
        Lazy lazy = this.LJIIIZ;
        KProperty[] kPropertyArr = LJIILJJIL;
        return (SharedPreferences) lazy.getValue();
    }

    public final TeeKeyHelper LJJJ() {
        Lazy lazy = this.LJIIJ;
        KProperty[] kPropertyArr = LJIILJJIL;
        return (TeeKeyHelper) lazy.getValue();
    }

    @Override // X.InterfaceC812760Vnj
    public final C813370Voi LJIIIIZZ() {
        return LJJIJLIJ().LJII;
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final boolean LJIJJ() {
        return LJJJ().LJI;
    }

    @Override // X.InterfaceC812760Vnj
    public final String LJI() {
        Delta delta = LJJIJLIJ().LJI;
        if (delta != null) {
            return delta.LIZJ();
        }
        return null;
    }

    @Override // X.InterfaceC812760Vnj
    public final String LJIIJ() {
        C813550Vp0 c813550Vp0 = (C813550Vp0) LJJJ().LIZ;
        if (c813550Vp0 != null) {
            return c813550Vp0.LIZLLL;
        }
        return null;
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final String LJIILJJIL() {
        C813550Vp0 c813550Vp0 = (C813550Vp0) LJJJ().LIZ;
        if (c813550Vp0 != null) {
            return c813550Vp0.LIZJ;
        }
        return null;
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final String LJIJ() {
        String str = LJJIJLIJ().LIZLLL;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final String LJIJI() {
        String str = LJJJ().LIZLLL;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final String LJIILIIL() {
        C813400Vol c813400Vol = (C813400Vol) LJJIJLIJ().LIZ;
        if (c813400Vol != null) {
            String strEncodeToString = Base64.encodeToString(Delta.LJ(c813400Vol.LIZIZ), 2);
            Intrinsics.checkExpressionValueIsNotNull(strEncodeToString, "Base64.encodeToString(De…y(publicKey), encodeFlag)");
            return strEncodeToString;
        }
        return null;
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final String LJIJJLI() {
        C813550Vp0 c813550Vp0 = (C813550Vp0) LJJJ().LIZ;
        if (c813550Vp0 != null) {
            return c813550Vp0.LIZIZ(0);
        }
        return "";
    }

    @Override // X.InterfaceC812760Vnj
    public final void LIZIZ() throws JSONException {
        C813380Voj c813380VojLJJIJLIJ = LJJIJLIJ();
        c813380VojLJJIJLIJ.LJII = null;
        c813380VojLJJIJLIJ.LJIIJJI().edit().putString("sp_key_server_cert", null).apply();
        c813380VojLJJIJLIJ.LJI = null;
        TicketGuardEventHelper.LJ.getClass();
        C812910Vny.LIZ("TicketGuardEventHelper", "invalidate server cert");
        TicketGuardEventHelper.onEvent("bd_ticket_guard_invalidate_server_cert", new JSONObject());
        C812910Vny.LIZ("TicketGuardEventHelper", "invalidate server cert");
        TicketGuardEventHelper.onEvent("bd_ticket_guard_invalidate_server_cert", new JSONObject());
    }

    public final void LJJIJL() {
        TicketInitTaskManager.LJII.getClass();
        if (!TicketInitTaskManager.LIZIZ()) {
            Collection<C813570Vp2> collectionValues = this.LJIIIIZZ.values();
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator<T> it = collectionValues.iterator();
                while (it.hasNext()) {
                    if (((C813570Vp2) it.next()).LIZ == null) {
                        return;
                    }
                }
            }
            TicketInitTaskManager.LJII.getClass();
            TicketInitTaskManager.LIZJ();
        }
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final void LJJIJIIJI(String str) {
        LJJJ().LJIIJJI(str, null);
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final C813060VoD LJIL(String str) {
        for (C813060VoD c813060VoD : LJJIL().values()) {
            if (Intrinsics.areEqual(c813060VoD.LIZJ(), str)) {
                C812910Vny.LIZ("MainTicketGuardManager", "getTicketData success");
                return c813060VoD;
            }
        }
        return null;
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final void LJJIJIL(C813060VoD c813060VoD) {
        C812910Vny.LIZ("MainTicketGuardManager", "realUpdateTicketData start");
        String json = GsonProtectorUtils.toJson(LJIILL(), c813060VoD);
        json.toString();
        LJJIL().put(c813060VoD.LJFF(), c813060VoD);
        SharedPreferences.Editor editorEdit = LJJIZ().edit();
        editorEdit.putString(c813060VoD.LJFF(), json);
        editorEdit.putStringSet("sp_key_saved_ticket_data", LJJIL().keySet());
        editorEdit.apply();
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final InterfaceC812900Vnx LJIILLIIL(InitTask initTask) {
        TicketInitTaskManager.LJII.getClass();
        if (TicketInitTaskManager.LIZIZ()) {
            Object obj = ((ConcurrentHashMap) TicketInitTaskManager.LIZIZ).get(initTask);
            if (obj == null) {
                Intrinsics.throwNpe();
            }
            return (InterfaceC812900Vnx) obj;
        }
        C813570Vp2 c813570Vp2 = this.LJIIIIZZ.get(initTask.getType());
        if (c813570Vp2 == null) {
            Intrinsics.throwNpe();
        }
        Boolean bool = c813570Vp2.LIZ;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return C812860Vnt.LIZIZ;
        }
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            return C812840Vnr.LIZIZ;
        }
        return C812850Vns.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.07nP] */
    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final void LJJII(final AbstractC813090VoG abstractC813090VoG) {
        C809820Viz.LJJIJIIJI.getClass();
        C0VZ5 c0vz5 = C809820Viz.LJII;
        KProperty[] kPropertyArr = C809820Viz.LIZLLL;
        if (((Boolean) c0vz5.LIZ().LIZ()).booleanValue()) {
            synchronized (TicketInitThreadManager.LIZJ) {
                final Class<?> cls = abstractC813090VoG.getClass();
                Lazy lazy = TicketInitThreadManager.LIZIZ;
                KProperty[] kPropertyArr2 = TicketInitThreadManager.LIZ;
                Object obj = ((Map) lazy.getValue()).get(cls);
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                ((ExecutorService) obj).submit(new Runnable() { // from class: X.0VoE
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C809820Viz.LJJIJIIJI.getClass();
                        C0VZ5 c0vz52 = C809820Viz.LJIIIIZZ;
                        KProperty[] kPropertyArr3 = C809820Viz.LIZLLL;
                        if (((Boolean) c0vz52.LIZ().LIZ()).booleanValue() && abstractC813090VoG.LIZIZ) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("run init task: ");
                            sb.append(cls);
                            sb.append(" with high priority, source: ");
                            sb.append(abstractC813090VoG.LIZJ);
                            C812910Vny.LIZIZ("InitTaskManager", StringBuilderCache.release(sb));
                            C0HUU.LIZ(abstractC813090VoG.LIZ);
                            return;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("run init task: ");
                        sb2.append(cls);
                        sb2.append(" with normal priority, source: ");
                        sb2.append(abstractC813090VoG.LIZJ);
                        C812910Vny.LIZIZ("InitTaskManager", StringBuilderCache.release(sb2));
                        abstractC813090VoG.LIZ.invoke();
                    }
                });
            }
            return;
        }
        final Function0<Unit> function0 = abstractC813090VoG.LIZ;
        if (function0 != null) {
            function0 = new Runnable() { // from class: X.07nP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Intrinsics.checkExpressionValueIsNotNull(function0.invoke(), "invoke(...)");
                }
            };
        }
        ThreadMethodProxy.start(new TransmitThread((Runnable) function0));
    }

    public final void LJJJIL(C813060VoD c813060VoD) throws JSONException {
        TicketGuardEventHelper ticketGuardEventHelper = TicketGuardEventHelper.LJ;
        ticketGuardEventHelper.getClass();
        ALambdaS850S0100000_19 aLambdaS850S0100000_19 = new ALambdaS850S0100000_19(c813060VoD, 50);
        String strLJFF = c813060VoD.LJFF();
        ticketGuardEventHelper.getClass();
        TicketGuardEventHelper.LJ("remove_ticket_data", strLJFF, "cert not match key", null, 0, aLambdaS850S0100000_19);
        String strLJFF2 = c813060VoD.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove ticket data, type=");
        sb.append(strLJFF2);
        C812910Vny.LIZ("MainTicketGuardManager", StringBuilderCache.release(sb));
        LJJIL().remove(strLJFF2);
        SharedPreferences.Editor editorEdit = LJJIZ().edit();
        editorEdit.remove(strLJFF2);
        editorEdit.putStringSet("sp_key_saved_ticket_data", LJJIL().keySet());
        editorEdit.apply();
    }

    @Override // X.InterfaceC812760Vnj
    public final byte[] decrypt(byte[] bArr) throws JSONException {
        byte[] bArrLIZ;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Delta delta = LJJIJLIJ().LJI;
            if (delta != null) {
                bArrLIZ = delta.LIZ(bArr);
            } else {
                bArrLIZ = null;
            }
            if (bArrLIZ != null) {
                TicketGuardEventHelper ticketGuardEventHelper = TicketGuardEventHelper.LJ;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                ticketGuardEventHelper.getClass();
                TicketGuardEventHelper.LIZLLL(jCurrentTimeMillis2, null);
                return bArrLIZ;
            }
            TicketGuardEventHelper.LJ.getClass();
            TicketGuardEventHelper.LIZLLL(0L, "result is null");
            return bArrLIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sd.bdticketguard.MainTicketGuardManager", "dec1", "java/lang/Throwable", ProfileManager.VERSION);
            TicketGuardEventHelper.LJ.getClass();
            TicketGuardEventHelper.LIZLLL(0L, TicketGuardEventHelper.LIZIZ(th));
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final Pair<Boolean, String> LJIIL(Function3<? super Result<AttestationResult>, ? super Integer, ? super Boolean, Unit> function3) {
        if (!this.LJI.compareAndSet(false, true)) {
            C812910Vny.LIZIZ("MainTicketGuardManager", "startKeyAttestation fail, already started");
            return TuplesKt.to(Boolean.FALSE, "already started");
        }
        C812910Vny.LIZIZ("MainTicketGuardManager", "doInitKeyAttestation");
        C809820Viz c809820Viz = C809820Viz.LJJIJIIJI;
        c809820Viz.getClass();
        C809830Vj0 c809830Vj0 = C809820Viz.LJIIJJI;
        KProperty[] kPropertyArr = C809820Viz.LIZLLL;
        if (!((Boolean) c809830Vj0.LIZ.LIZ()).booleanValue()) {
            if (((Boolean) C809820Viz.LJIIZILJ.LIZ.LIZ()).booleanValue()) {
                C812910Vny.LIZIZ("MainTicketGuardManager", "startKeyAttestation fail, switch is off, wait for settings change enabled");
                ALambdaS492S0200000_19 aLambdaS492S0200000_19 = new ALambdaS492S0200000_19(this, function3, 6);
                c809820Viz.LIZ.add(aLambdaS492S0200000_19);
                this.LJIILIIL = aLambdaS492S0200000_19;
                return TuplesKt.to(Boolean.FALSE, "switch is off, wait for settings change");
            }
            C812910Vny.LIZIZ("MainTicketGuardManager", "startKeyAttestation fail, switch is off, wait for settings change disabled");
            return TuplesKt.to(Boolean.FALSE, "switch is off");
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return LJJJJ(false, timeUnit.toMillis(((Number) C809820Viz.LJIIL.LIZ.LIZ()).longValue()), timeUnit.toMillis(((Number) C809820Viz.LJIILIIL.LIZ.LIZ()).longValue()), ((Number) C809820Viz.LJ().LIZ()).intValue(), function3);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006e  */
    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(kotlin.jvm.functions.Function2<? super com.bytedance.android.sdk.bdticketguard.init.InitTask, ? super X.InterfaceC812750Vni, kotlin.Unit> r6) {
        /*
            r5 = this;
            X.0Viz r0 = X.C809820Viz.LJJIJIIJI
            r0.getClass()
            X.0VZ5 r1 = X.C809820Viz.LJII
            kotlin.reflect.KProperty[] r0 = X.C809820Viz.LIZLLL
            X.0VZ7 r0 = r1.LIZ()
            java.lang.Object r0 = r0.LIZ()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L7d
            com.bytedance.android.sdk.bdticketguard.init.InitTask r2 = com.bytedance.android.sdk.bdticketguard.init.InitTask.InitRee
            X.0Vnx r0 = r5.LJIILLIIL(r2)
            X.0Vnt r4 = X.C812860Vnt.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            r0 = r0 ^ 1
            java.lang.String r3 = "initData"
            if (r0 != 0) goto L6e
            com.bytedance.android.sdk.bdticketguard.init.InitTask r1 = com.bytedance.android.sdk.bdticketguard.init.InitTask.InitEncryption
            X.0Vnx r0 = r5.LJIILLIIL(r1)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            r0 = r0 ^ 1
            if (r0 != 0) goto L6e
            if (r6 == 0) goto L41
            r6.invoke(r2, r4)
            r6.invoke(r1, r4)
        L41:
            com.bytedance.android.sdk.bdticketguard.init.InitTask r1 = com.bytedance.android.sdk.bdticketguard.init.InitTask.InitTee
            X.0Vnx r0 = r5.LJIILLIIL(r1)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            r0 = r0 ^ 1
            if (r0 == 0) goto L68
            X.0VoT r2 = new X.0VoT
            kotlin.jvm.internal.ALambdaS544S0200000_19 r1 = new kotlin.jvm.internal.ALambdaS544S0200000_19
            r0 = 6
            r1.<init>(r5, r6, r0)
            r2.<init>(r3, r1)
            r5.LJJII(r2)
        L5d:
            r0 = 0
            kotlin.jvm.internal.AFLambdaS480S0000000_19 r0 = kotlin.jvm.internal.AFLambdaS480S0000000_19.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS480S0000000_19 r0 = (kotlin.jvm.internal.AFLambdaS480S0000000_19) r0
            r5.LJIIL(r0)
            return
        L68:
            if (r6 == 0) goto L5d
            r6.invoke(r1, r4)
            goto L5d
        L6e:
            X.0VoS r2 = new X.0VoS
            kotlin.jvm.internal.ALambdaS544S0200000_19 r1 = new kotlin.jvm.internal.ALambdaS544S0200000_19
            r0 = 5
            r1.<init>(r5, r6, r0)
            r2.<init>(r3, r1)
            r5.LJJII(r2)
            goto L41
        L7d:
            java.lang.String r0 = "init"
            r5.LJJIJIIJIL(r0, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.sdk.bdticketguard.MainTicketGuardManager.LJJI(kotlin.jvm.functions.Function2):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final void LJJIII(String str) {
        C809820Viz.LJJIJIIJI.getClass();
        C809830Vj0 c809830Vj0 = C809820Viz.LJIILLIIL;
        KProperty[] kPropertyArr = C809820Viz.LIZLLL;
        if (((Boolean) c809830Vj0.LIZ.LIZ()).booleanValue() && ((Boolean) C809820Viz.LJIIJJI.LIZ.LIZ()).booleanValue()) {
            if (this.LJFF.compareAndSet(false, true)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invalidateAttestsByHeader, path: ");
                sb.append(str);
                C812910Vny.LIZIZ("MainTicketGuardManager", StringBuilderCache.release(sb));
                C812910Vny.LIZIZ("MainTicketGuardManager", "clearAttestationResult");
                SharedPreferences.Editor editorEdit = LJJIZ().edit();
                editorEdit.remove("sp_key_attestation_result");
                editorEdit.apply();
                long millis = TimeUnit.SECONDS.toMillis(((Number) C809820Viz.LJIILIIL.LIZ.LIZ()).longValue());
                int iIntValue = ((Number) C809820Viz.LJ().LIZ()).intValue();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("invalidateAttestsByHeader, startKeyAttestation. RetryInterval: ");
                sb2.append(millis);
                sb2.append(", maxAttempts: ");
                sb2.append(iIntValue);
                C812910Vny.LIZIZ("MainTicketGuardManager", StringBuilderCache.release(sb2));
                if (this.LJI.get()) {
                    LJJJJ(true, 0L, millis, iIntValue, null);
                    return;
                } else {
                    C812910Vny.LIZIZ("MainTicketGuardManager", "invalidateAttestsByHeader, startKeyAttestation, isInitAttestationStarted is false, wait for init");
                    return;
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("invalidateAttestsByHeader fail, already invalidated this run, path: ");
            sb3.append(str);
            C812910Vny.LIZIZ("MainTicketGuardManager", StringBuilderCache.release(sb3));
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("invalidateAttestsByHeader, switch is off, path: ");
        sb4.append(str);
        C812910Vny.LIZIZ("MainTicketGuardManager", StringBuilderCache.release(sb4));
    }

    @Override // X.InterfaceC812760Vnj
    public final String LIZJ(String str, String str2) {
        C813380Voj c813380VojLJJIJLIJ = LJJIJLIJ();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
        byte[] bArrLJIIL = c813380VojLJJIJLIJ.LJIIL(str2, bytes);
        if (bArrLJIIL != null) {
            return Base64.encodeToString(bArrLJIIL, 2);
        }
        return null;
    }

    @Override // X.InterfaceC812760Vnj
    public final String LJII(String str, String str2) throws JSONException {
        C813380Voj c813380VojLJJIJLIJ = LJJIJLIJ();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
        byte[] bArrLJIILJJIL = c813380VojLJJIJLIJ.LJIILJJIL(str2, bytes);
        if (bArrLJIILJJIL != null) {
            return Base64.encodeToString(bArrLJIILJJIL, 2);
        }
        return null;
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final void LJJIIJ(String str, Function2<? super InitTask, ? super InterfaceC812750Vni, Unit> function2) {
        TicketInitTaskManager.LJII.getClass();
        if (TicketInitTaskManager.LIZIZ()) {
            LJJIIJZLJL(str, new ALambdaS185S1200000_19(this, str, function2, 0));
        } else {
            LJJIIJZLJL(str, new ALambdaS185S1200000_19(this, str, function2, 1));
        }
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final void LJJIIJZLJL(String str, Function2<? super InitTask, ? super InterfaceC812750Vni, Unit> function2) {
        boolean zBooleanValue;
        TicketInitTaskManager.LJII.getClass();
        if (TicketInitTaskManager.LIZIZ()) {
            TicketInitTaskManager.LIZ(InitTask.InitRee, function2, new ALambdaS144S1100000_19(this, str, 5));
            return;
        }
        C813570Vp2 c813570Vp2 = this.LJIIIIZZ.get("ree");
        if (c813570Vp2 == null) {
            Intrinsics.throwNpe();
        }
        C813570Vp2 c813570Vp22 = c813570Vp2;
        Boolean bool = c813570Vp22.LIZ;
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, bool2)) {
            synchronized (c813570Vp22.LIZIZ) {
                if (!Intrinsics.areEqual(c813570Vp22.LIZ, bool2)) {
                    c813570Vp22.LIZ = Boolean.valueOf(LJJIJLIJ().LJIIJ(str));
                }
            }
        }
        LJJIJL();
        Boolean bool3 = c813570Vp22.LIZ;
        if (bool3 != null) {
            zBooleanValue = bool3.booleanValue();
        } else {
            zBooleanValue = false;
        }
        LJJJI(zBooleanValue, "ree", function2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00ad A[LOOP:0: B:10:0x0035->B:21:0x00ad, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x002c A[EDGE_INSN: B:28:0x002c->B:6:0x002c BREAK  A[LOOP:0: B:10:0x0035->B:21:0x00ad], SYNTHETIC] */
    @Override // X.InterfaceC812760Vnj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZLLL(java.lang.String r23, java.lang.String r24) throws org.json.JSONException {
        /*
            r22 = this;
            com.bytedance.android.sdk.bdticketguard.key.TeeKeyHelper r4 = r22.LJJJ()
            java.nio.charset.Charset r0 = kotlin.text.Charsets.UTF_8
            r1 = r23
            byte[] r3 = r1.getBytes(r0)
            java.lang.String r0 = "(this as java.lang.String).getBytes(charset)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r3, r0)
            K extends X.0Voz r1 = r4.LIZ
            X.0Vp0 r1 = (X.C813550Vp0) r1
            r15 = 0
            java.lang.String r2 = "TeeKeyHelper"
            r10 = r24
            if (r1 != 0) goto L34
            java.lang.String r0 = "签名失败, 获取私钥失败"
            X.C812910Vny.LIZ(r2, r0)
            r5 = 4002(0xfa2, float:5.608E-42)
            java.lang.String r9 = "empty private key"
            r7 = 0
            r6 = 0
            com.bytedance.android.sdk.bdticketguard.TicketGuardEventHelper.LJIJ(r5, r6, r7, r9, r10)
        L2b:
            r0 = r15
        L2c:
            if (r0 == 0) goto Lb0
            r1 = 2
            java.lang.String r0 = android.util.Base64.encodeToString(r0, r1)
            return r0
        L34:
            r12 = 1
        L35:
            r0 = 3
            if (r12 > r0) goto L2b
            java.security.KeyPair r0 = r1.LIZIZ
            java.security.PrivateKey r5 = r0.getPrivate()
            java.lang.String r0 = "it.keyPair.private"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r5, r0)
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L7d
            java.lang.String r0 = "SHA256withECDSA"
            java.security.Signature r0 = java.security.Signature.getInstance(r0)     // Catch: java.lang.Throwable -> L7d
            r0.initSign(r5)     // Catch: java.lang.Throwable -> L7d
            r0.update(r3)     // Catch: java.lang.Throwable -> L7d
            byte[] r0 = r0.sign()     // Catch: java.lang.Throwable -> L7d
            java.lang.String r5 = "s.sign()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r5)     // Catch: java.lang.Throwable -> L7d
            java.lang.String r5 = "签名成功"
            X.C812910Vny.LIZ(r2, r5)     // Catch: java.lang.Throwable -> L7b
            r11 = 0
            long r13 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L7b
            long r13 = r13 - r6
            r16 = r10
            com.bytedance.android.sdk.bdticketguard.TicketGuardEventHelper.LJIJ(r11, r12, r13, r15, r16)     // Catch: java.lang.Throwable -> L7b
            r14 = 1
            long r17 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L7b
            long r17 = r17 - r6
            r16 = r12
            r19 = r10
            com.bytedance.android.sdk.bdticketguard.TicketGuardEventHelper.LJIILJJIL(r14, r15, r16, r17, r19)     // Catch: java.lang.Throwable -> L7b
            goto Lab
        L7b:
            r7 = move-exception
            goto L7f
        L7d:
            r7 = move-exception
            r0 = r15
        L7f:
            java.lang.String r9 = "c.b.a.sd.bdticketguard.key7.TeeKeyHelper"
            java.lang.String r8 = "realSign"
            java.lang.String r6 = "java/lang/Throwable"
            java.lang.String r5 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r9, r8, r6, r5)
            java.lang.String r5 = "sign"
            r4.LJIIJJI(r5, r7)
            r6 = 6
            java.lang.String r5 = "签名失败"
            X.C812910Vny.LIZJ(r6, r2, r5, r7)
            r16 = -1
            java.lang.String r20 = "sign error, see bd_ticket_guard_create_signature"
            r18 = 0
            r17 = 3
            r21 = r10
            com.bytedance.android.sdk.bdticketguard.TicketGuardEventHelper.LJIJ(r16, r17, r18, r20, r21)
            r5 = 0
            r6 = r7
            r7 = r12
            r8 = r18
            r10 = r10
            com.bytedance.android.sdk.bdticketguard.TicketGuardEventHelper.LJIILJJIL(r5, r6, r7, r8, r10)
        Lab:
            if (r0 != 0) goto L2c
            int r12 = r12 + 1
            goto L35
        Lb0:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.sdk.bdticketguard.MainTicketGuardManager.LIZLLL(java.lang.String, java.lang.String):java.lang.String");
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final void LJJIIZ(String str, Function2<? super InitTask, ? super InterfaceC812750Vni, Unit> function2) {
        TicketInitTaskManager.LJII.getClass();
        if (TicketInitTaskManager.LIZIZ()) {
            TicketInitTaskManager.LIZ(InitTask.InitTee, function2, new ALambdaS144S1100000_19(this, str, 6));
            return;
        }
        C813570Vp2 c813570Vp2 = this.LJIIIIZZ.get("tee");
        if (c813570Vp2 == null) {
            Intrinsics.throwNpe();
        }
        C813570Vp2 c813570Vp22 = c813570Vp2;
        Boolean bool = c813570Vp22.LIZ;
        Boolean bool2 = Boolean.TRUE;
        boolean zBooleanValue = false;
        if (!Intrinsics.areEqual(bool, bool2)) {
            synchronized (c813570Vp22.LIZIZ) {
                if (!Intrinsics.areEqual(c813570Vp22.LIZ, bool2)) {
                    boolean zLJIIJ = LJJJ().LJIIJ(str);
                    c813570Vp22.LIZ = Boolean.valueOf(zLJIIJ);
                    LJJJI(zLJIIJ, "tee", function2);
                    if (Intrinsics.areEqual(c813570Vp22.LIZ, bool2)) {
                        ArrayList arrayList = new ArrayList();
                        for (C813060VoD c813060VoD : LJJIL().values()) {
                            String strLIZ = c813060VoD.LIZ();
                            if (strLIZ != null && strLIZ.length() != 0) {
                                TeeKeyHelper teeKeyHelperLJJJ = LJJJ();
                                teeKeyHelperLJJJ.getClass();
                                byte[] bArrDecode = Base64.decode(strLIZ, 0);
                                Intrinsics.checkExpressionValueIsNotNull(bArrDecode, "Base64.decode(base64Cert, Base64.DEFAULT)");
                                if (Intrinsics.areEqual(teeKeyHelperLJJJ.LJIILLIIL(bArrDecode), Boolean.FALSE)) {
                                    arrayList.add(c813060VoD);
                                }
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                LJJJIL((C813060VoD) it.next());
                            }
                        }
                    }
                    return;
                }
            }
        }
        LJJIJL();
        Boolean bool3 = c813570Vp22.LIZ;
        if (bool3 != null) {
            zBooleanValue = bool3.booleanValue();
        }
        LJJJI(zBooleanValue, "tee", function2);
    }

    @Override // X.InterfaceC812760Vnj
    public final void LJIIJJI(String str, String str2) throws JSONException {
        boolean z;
        boolean z2;
        String stackTraceString;
        X509Certificate x509Certificate;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realUpdateLocalCert: resClientCert=");
        sb.append(str);
        sb.append(", resServerCert=");
        sb.append(str2);
        C812910Vny.LIZ("MainTicketGuardManager", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            TeeKeyHelper teeKeyHelperLJJJ = LJJJ();
            teeKeyHelperLJJJ.getClass();
            Charset charset = Charsets.UTF_8;
            byte[] bytes = str.getBytes(charset);
            Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
            if (Intrinsics.areEqual(teeKeyHelperLJJJ.LJIILLIIL(bytes), Boolean.TRUE)) {
                byte[] bytes2 = str.getBytes(charset);
                Intrinsics.checkExpressionValueIsNotNull(bytes2, "(this as java.lang.String).getBytes(charset)");
                String base64Cert = Base64.encodeToString(bytes2, 2);
                C813550Vp0 c813550Vp0 = (C813550Vp0) teeKeyHelperLJJJ.LIZ;
                if (c813550Vp0 != null) {
                    c813550Vp0.LIZLLL = base64Cert;
                }
                teeKeyHelperLJJJ.LIZIZ.edit().putString(teeKeyHelperLJJJ.LJIILL(), base64Cert).apply();
                TicketGuardEventHelper ticketGuardEventHelper = TicketGuardEventHelper.LJ;
                Intrinsics.checkExpressionValueIsNotNull(base64Cert, "base64Cert");
                ticketGuardEventHelper.LJIJI(base64Cert);
            }
        }
        if (str2 != null && str2.length() != 0) {
            C813380Voj c813380VojLJJIJLIJ = LJJIJLIJ();
            c813380VojLJJIJLIJ.getClass();
            if (str2.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            C813370Voi c813370Voi = null;
            if (!z2) {
                try {
                    byte[] bytes3 = str2.getBytes(Charsets.UTF_8);
                    Intrinsics.checkExpressionValueIsNotNull(bytes3, "(this as java.lang.String).getBytes(charset)");
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes3);
                    Certificate certificateGenerateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(byteArrayInputStream);
                    byteArrayInputStream.close();
                    if ((certificateGenerateCertificate instanceof X509Certificate) && (x509Certificate = (X509Certificate) certificateGenerateCertificate) != null) {
                        if (!(x509Certificate.getPublicKey() instanceof ECPublicKey)) {
                            stackTraceString = "certificate's public key is not ECPublicKey";
                        } else {
                            String string = x509Certificate.getSerialNumber().toString();
                            Intrinsics.checkExpressionValueIsNotNull(string, "certificate.serialNumber.toString()");
                            PublicKey publicKey = x509Certificate.getPublicKey();
                            if (publicKey != null) {
                                String strLJ = C21751019xh.LJ((ECPublicKey) publicKey);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("snNumber=");
                                sb2.append(string);
                                sb2.append(", serverPubKey=");
                                sb2.append(strLJ);
                                C812910Vny.LIZ("ReeKeyHelper", StringBuilderCache.release(sb2));
                                KProperty[] kPropertyArr = TicketGuardEventHelper.LIZ;
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("error_code", 0);
                                jSONObject.put("error_desc", (Object) null);
                                TicketGuardEventHelper.onEvent("bd_ticket_guard_parse_server", jSONObject);
                                c813370Voi = new C813370Voi(str2, string, strLJ);
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type java.security.interfaces.ECPublicKey");
                            }
                        }
                    } else {
                        stackTraceString = "parse certificate failed without exception";
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sd.bdticketguard.key7.ReeKeyHelper", "parseServerCert", "java/lang/Throwable", ProfileManager.VERSION);
                    stackTraceString = Log.getStackTraceString(th);
                    String stackTraceString2 = Log.getStackTraceString(th);
                    Intrinsics.checkExpressionValueIsNotNull(stackTraceString2, "Log.getStackTraceString(e)");
                    C812910Vny.LIZ("ReeKeyHelper", stackTraceString2);
                }
                KProperty[] kPropertyArr2 = TicketGuardEventHelper.LIZ;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("error_code", -1);
                jSONObject2.put("error_desc", stackTraceString);
                TicketGuardEventHelper.onEvent("bd_ticket_guard_parse_server", jSONObject2);
            }
            c813380VojLJJIJLIJ.LJII = c813370Voi;
            c813380VojLJJIJLIJ.LJIILLIIL(c813370Voi, true);
        }
    }

    public static void LJJJI(boolean z, String str, Function2 function2) {
        Object obj;
        InitTask.Companion.getClass();
        InitTask initTask = InitTask.statusMap.get(str);
        if (initTask != null) {
            if (z) {
                obj = C812860Vnt.LIZIZ;
            } else if (!z) {
                obj = C812840Vnr.LIZIZ;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            if (function2 != null) {
                function2.invoke(initTask, obj);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pair LJJJJ(final boolean z, final long j, final long j2, final int i, final Function3 function3) {
        C813530Voy<AttestationResult> c813530Voy;
        C812910Vny.LIZIZ("MainTicketGuardManager", "startKeyAttestation");
        final ALambdaS893S0100000_9 aLambdaS893S0100000_9 = new ALambdaS893S0100000_9(function3, 20);
        C809820Viz.LJJIJIIJI.getClass();
        C809830Vj0 c809830Vj0 = C809820Viz.LJIIJJI;
        KProperty[] kPropertyArr = C809820Viz.LIZLLL;
        if (((Boolean) c809830Vj0.LIZ.LIZ()).booleanValue() && ((Number) C809820Viz.LJ().LIZ()).intValue() > 0) {
            if (Build.VERSION.SDK_INT < 24) {
                return aLambdaS893S0100000_9.invoke$1("Key attestation is not supported on this version of Android");
            }
            if (!z && this.LJ != null) {
                return aLambdaS893S0100000_9.invoke$1("Key attestation is already started");
            }
            synchronized (this) {
                if (!z) {
                    if (this.LJ != null) {
                        return aLambdaS893S0100000_9.invoke$1("Key attestation is already in progress");
                    }
                }
                final boolean z2 = false;
                Function3<Result<? extends AttestationResult>, Integer, Boolean, Unit> function32 = new Function3<Result<? extends AttestationResult>, Integer, Boolean, Unit>() { // from class: com.bytedance.android.sdk.bdticketguard.MainTicketGuardManager$startKeyAttestation$$inlined$synchronized$lambda$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:121:0x0303  */
                    /* JADX WARN: Removed duplicated region for block: B:124:0x0309  */
                    /* JADX WARN: Removed duplicated region for block: B:126:0x0312  */
                    /* JADX WARN: Removed duplicated region for block: B:129:0x0318  */
                    /* JADX WARN: Removed duplicated region for block: B:131:0x0320  */
                    /* JADX WARN: Removed duplicated region for block: B:143:0x0368  */
                    /* JADX WARN: Removed duplicated region for block: B:146:0x0371  */
                    /* JADX WARN: Removed duplicated region for block: B:147:0x0385  */
                    /* JADX WARN: Removed duplicated region for block: B:148:0x0387  */
                    /* JADX WARN: Removed duplicated region for block: B:149:0x0389  */
                    /* JADX WARN: Removed duplicated region for block: B:152:0x038f  */
                    /* JADX WARN: Removed duplicated region for block: B:153:0x0391  */
                    /* JADX WARN: Removed duplicated region for block: B:154:0x0394  */
                    /* JADX WARN: Removed duplicated region for block: B:15:0x00a6  */
                    /* JADX WARN: Removed duplicated region for block: B:161:0x03a9  */
                    /* JADX WARN: Removed duplicated region for block: B:172:0x03c8  */
                    /* JADX WARN: Removed duplicated region for block: B:173:0x03cc  */
                    /* JADX WARN: Removed duplicated region for block: B:179:0x03e8  */
                    /* JADX WARN: Removed duplicated region for block: B:183:0x03fe  */
                    /* JADX WARN: Removed duplicated region for block: B:184:0x0401  */
                    /* JADX WARN: Removed duplicated region for block: B:190:0x0437  */
                    /* JADX WARN: Removed duplicated region for block: B:194:0x0468  */
                    /* JADX WARN: Removed duplicated region for block: B:197:0x046d  */
                    /* JADX WARN: Removed duplicated region for block: B:199:0x047d  */
                    /* JADX WARN: Removed duplicated region for block: B:200:0x047f  */
                    /* JADX WARN: Removed duplicated region for block: B:31:0x010d  */
                    /* JADX WARN: Removed duplicated region for block: B:34:0x0118  */
                    /* JADX WARN: Removed duplicated region for block: B:50:0x0191  */
                    /* JADX WARN: Removed duplicated region for block: B:53:0x0197  */
                    /* JADX WARN: Removed duplicated region for block: B:59:0x01a5  */
                    /* JADX WARN: Removed duplicated region for block: B:73:0x022e  */
                    /* JADX WARN: Removed duplicated region for block: B:76:0x0235  */
                    /* JADX WARN: Removed duplicated region for block: B:85:0x024a  */
                    /* JADX WARN: Removed duplicated region for block: B:92:0x0294  */
                    /* JADX WARN: Removed duplicated region for block: B:95:0x02aa  */
                    @Override // kotlin.jvm.functions.Function3
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(kotlin.Result<? extends com.bytedance.android.sdk.bdticketguard.AttestationResult> r26, java.lang.Integer r27, java.lang.Boolean r28) throws org.json.JSONException {
                        /*
                            Method dump skipped, instructions count: 1165
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.sdk.bdticketguard.MainTicketGuardManager$startKeyAttestation$$inlined$synchronized$lambda$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                    }
                };
                if (z && (c813530Voy = this.LJ) != null && !c813530Voy.LIZ.isTerminated()) {
                    return aLambdaS893S0100000_9.invoke$1("Key attestation is in progress, please wait for it to complete");
                }
                final C813530Voy<AttestationResult> c813530Voy2 = new C813530Voy<>(j, i, j2, new MainTicketGuardManager$startKeyAttestation$3$3(this), function32);
                c813530Voy2.LIZ.schedule(new Runnable() { // from class: X.0Vow
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c813530Voy2.LIZ(0);
                    }
                }, j, TimeUnit.MILLISECONDS);
                this.LJ = c813530Voy2;
                C812910Vny.LIZIZ("MainTicketGuardManager", "Key attestation executor started");
                return TuplesKt.to(Boolean.TRUE, "");
            }
        }
        return aLambdaS893S0100000_9.invoke$1("Key attestation is disabled");
    }
}
