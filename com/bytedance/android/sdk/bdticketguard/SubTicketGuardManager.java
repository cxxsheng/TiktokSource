package com.bytedance.android.sdk.bdticketguard;

import X.AbstractC813090VoG;
import X.C812840Vnr;
import X.C812850Vns;
import X.C812860Vnt;
import X.C812910Vny;
import X.C813060VoD;
import X.C813330Voe;
import X.C813370Voi;
import X.C813570Vp2;
import X.InterfaceC812750Vni;
import X.InterfaceC812900Vnx;
import android.database.Cursor;
import com.bytedance.android.sdk.bdticketguard.init.InitTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS111S1300000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes13.dex */
public final class SubTicketGuardManager extends TicketGuardManager {
    public static final /* synthetic */ KProperty[] LJIIJ;
    public final Map<String, C813570Vp2> LJ = MapsKt__MapsKt.mapOf(TuplesKt.to("ree", new C813570Vp2()), TuplesKt.to("tee", new C813570Vp2()), TuplesKt.to("encryption", new C813570Vp2()));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 48));
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public boolean LJIIIZ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SubTicketGuardManager.class), "providerHelper", "getProviderHelper()Lcom/bytedance/android/sdk/bdticketguard/TicketGuardProviderHelper;");
        Reflection.property1(propertyReference1Impl);
        LJIIJ = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final void LJJIII(String str) {
    }

    public final C813330Voe LJJIJL() {
        Lazy lazy = this.LJFF;
        KProperty[] kPropertyArr = LJIIJ;
        return (C813330Voe) lazy.getValue();
    }

    @Override // X.InterfaceC812760Vnj
    public final void LIZIZ() {
        C813330Voe c813330VoeLJJIJL = LJJIJL();
        c813330VoeLJJIJL.LJIIIIZZ(c813330VoeLJJIJL.LIZIZ("clear_server_cert", null));
    }

    @Override // X.InterfaceC812760Vnj
    public final String LJI() {
        return LJJIJL().LJII("delta_public_key", "delta_public_key");
    }

    @Override // X.InterfaceC812760Vnj
    public final String LJIIJ() {
        String str = this.LJII;
        if (str == null || str.length() == 0) {
            this.LJII = LJJIJL().LJII("query_client_cert", "client_cert");
        }
        return this.LJII;
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final String LJIILIIL() {
        String str = this.LJIIIIZZ;
        if (str == null || str.length() == 0) {
            this.LJIIIIZZ = LJJIJL().LJII("query_ree_public_key", "ree_public_key");
        }
        return this.LJIIIIZZ;
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final String LJIILJJIL() {
        String str = this.LJI;
        if (str == null || str.length() == 0) {
            this.LJI = LJJIJL().LJII("query_csr", "csr");
        }
        return this.LJI;
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final String LJIJ() throws Throwable {
        String strLJII = LJJIJL().LJII("query_ree_create_log", "ree_create_log");
        if (strLJII == null) {
            return "";
        }
        return strLJII;
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final String LJIJI() throws Throwable {
        String strLJII = LJJIJL().LJII("query_tee_create_log", "tee_create_log");
        if (strLJII == null) {
            return "";
        }
        return strLJII;
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final String LJIJJLI() throws Throwable {
        String strLJII = LJJIJL().LJII("QUERY_TEE_PUB", "TEE_PUB");
        if (strLJII == null) {
            return "";
        }
        return strLJII;
    }

    @Override // X.InterfaceC812760Vnj
    public final C813370Voi LJIIIIZZ() {
        Cursor cursorLJFF;
        C813330Voe c813330VoeLJJIJL = LJJIJL();
        c813330VoeLJJIJL.getClass();
        C813370Voi c813370Voi = null;
        try {
            try {
                cursorLJFF = c813330VoeLJJIJL.LJFF(c813330VoeLJJIJL.LIZIZ("query_server_cert", null));
            } finally {
            }
        } catch (Exception e) {
            e = e;
            cursorLJFF = null;
        } catch (Throwable th) {
            throw th;
        }
        if (cursorLJFF != null) {
            try {
                if (cursorLJFF.moveToFirst()) {
                    String string = cursorLJFF.getString(cursorLJFF.getColumnIndexOrThrow("server_cert_string"));
                    String string2 = cursorLJFF.getString(cursorLJFF.getColumnIndexOrThrow("serial_number"));
                    String string3 = cursorLJFF.getString(cursorLJFF.getColumnIndexOrThrow("public_key"));
                    if (string != null && string.length() != 0 && string2 != null && string2.length() != 0 && string3 != null && string3.length() != 0) {
                        c813370Voi = new C813370Voi(string, string2, string3);
                    }
                }
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.b.a.sd.bdticketguard.TicketGuardProviderHelper", "getServerCert", "java/lang/Exception", ProfileManager.VERSION);
                C812910Vny.LIZJ(6, "TicketGuardProvider", "get server cert from provider failed", e);
                if (cursorLJFF != null) {
                    cursorLJFF.close();
                }
                return c813370Voi;
            }
            cursorLJFF.close();
        }
        return c813370Voi;
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final boolean LJIJJ() {
        if (!this.LJIIIZ) {
            C813330Voe c813330VoeLJJIJL = LJJIJL();
            c813330VoeLJJIJL.getClass();
            boolean z = false;
            Cursor cursorLJFF = null;
            try {
                try {
                    cursorLJFF = c813330VoeLJJIJL.LJFF(c813330VoeLJJIJL.LIZIZ("QUERY_TEE_EVER_FAIL", null));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sd.bdticketguard.TicketGuardProviderHelper", "queryBoolean", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get ");
                    sb.append("TEE_EVER_FAIL");
                    sb.append(" from provider failed");
                    C812910Vny.LIZJ(6, "TicketGuardProvider", StringBuilderCache.release(sb), e);
                    if (cursorLJFF != null) {
                    }
                }
                if (cursorLJFF != null) {
                    if (cursorLJFF.moveToFirst()) {
                        if (cursorLJFF.getInt(cursorLJFF.getColumnIndexOrThrow("TEE_EVER_FAIL")) == 1) {
                            z = true;
                        }
                    }
                    cursorLJFF.close();
                }
                this.LJIIIZ = z;
            } catch (Throwable th) {
                if (cursorLJFF != null) {
                    cursorLJFF.close();
                }
                throw th;
            }
        }
        return this.LJIIIZ;
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final void LJJI(Function2<? super InitTask, ? super InterfaceC812750Vni, Unit> function2) {
        LJJIJIIJIL("init", function2);
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final Pair<Boolean, String> LJIIL(Function3<? super Result<AttestationResult>, ? super Integer, ? super Boolean, Unit> function3) {
        return TuplesKt.to(Boolean.FALSE, "Key attestation is not supported in sub process");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.07nO] */
    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final void LJJII(AbstractC813090VoG abstractC813090VoG) {
        final Function0<Unit> function0 = abstractC813090VoG.LIZ;
        if (function0 != null) {
            function0 = new Runnable() { // from class: X.07nO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Intrinsics.checkExpressionValueIsNotNull(function0.invoke(), "invoke(...)");
                }
            };
        }
        ThreadMethodProxy.start(new TransmitThread((Runnable) function0));
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final void LJJIJIIJI(String str) {
        C813330Voe c813330VoeLJJIJL = LJJIJL();
        c813330VoeLJJIJL.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("tee_fail_reason", str);
        c813330VoeLJJIJL.LJIIIIZZ(c813330VoeLJJIJL.LIZIZ("update_tee_ever_fail", linkedHashMap));
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final InterfaceC812900Vnx LJIILLIIL(InitTask initTask) {
        C813570Vp2 c813570Vp2 = this.LJ.get(initTask.getType());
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

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final C813060VoD LJIL(String str) {
        Cursor cursorLJFF;
        C813330Voe c813330VoeLJJIJL = LJJIJL();
        c813330VoeLJJIJL.getClass();
        C813060VoD c813060VoD = null;
        try {
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("ticket", str);
                cursorLJFF = c813330VoeLJJIJL.LJFF(c813330VoeLJJIJL.LIZIZ("ticket_data", linkedHashMap));
            } finally {
            }
        } catch (Exception e) {
            e = e;
            cursorLJFF = null;
        } catch (Throwable th) {
            throw th;
        }
        if (cursorLJFF != null) {
            try {
                if (cursorLJFF.moveToFirst()) {
                    String type = cursorLJFF.getString(cursorLJFF.getColumnIndexOrThrow("type"));
                    String string = cursorLJFF.getString(cursorLJFF.getColumnIndexOrThrow("ts_sign"));
                    String string2 = cursorLJFF.getString(cursorLJFF.getColumnIndexOrThrow("ts_sign_ree"));
                    String string3 = cursorLJFF.getString(cursorLJFF.getColumnIndexOrThrow("cert"));
                    Intrinsics.checkExpressionValueIsNotNull(type, "type");
                    c813060VoD = new C813060VoD(type, str, string, string2, string3);
                }
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.b.a.sd.bdticketguard.TicketGuardProviderHelper", "getTicketData", "java/lang/Exception", ProfileManager.VERSION);
                C812910Vny.LIZJ(6, "TicketGuardProvider", "get ticket data from provider failed", e);
                if (cursorLJFF != null) {
                    cursorLJFF.close();
                }
                return c813060VoD;
            }
            cursorLJFF.close();
        }
        return c813060VoD;
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final void LJJIJIL(C813060VoD c813060VoD) {
        C813330Voe c813330VoeLJJIJL = LJJIJL();
        c813330VoeLJJIJL.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", c813060VoD.LJFF());
        linkedHashMap.put("ticket", c813060VoD.LIZJ());
        String strLIZLLL = c813060VoD.LIZLLL();
        if (strLIZLLL != null) {
            linkedHashMap.put("ts_sign", strLIZLLL);
        }
        String strLJ = c813060VoD.LJ();
        if (strLJ != null) {
            linkedHashMap.put("ts_sign_ree", strLJ);
        }
        String strLIZ = c813060VoD.LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        linkedHashMap.put("cert", strLIZ);
        c813330VoeLJJIJL.LJIIIIZZ(c813330VoeLJJIJL.LIZIZ("update_ticket_data", linkedHashMap));
    }

    /* JADX WARN: Not initialized variable reg: 8, insn: 0x007b: MOVE (r6 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:17170555), block:B:32:0x007b */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0065 A[PHI: r5 r6 r8
      0x0065: PHI (r5v3 byte[]) = (r5v2 byte[]), (r5v7 byte[]) binds: [B:21:0x0063, B:14:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x0065: PHI (r6v4 java.lang.String) = (r6v3 java.lang.String), (r6v8 java.lang.String) binds: [B:21:0x0063, B:14:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x0065: PHI (r8v3 android.database.Cursor) = (r8v2 android.database.Cursor), (r8v4 android.database.Cursor) binds: [B:21:0x0063, B:14:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0073 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007e  */
    @Override // X.InterfaceC812760Vnj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] decrypt(byte[] r10) throws java.lang.Throwable {
        /*
            r9 = this;
            X.0Voe r5 = r9.LJJIJL()
            r5.getClass()
            r7 = 1
            r0 = 0
            r6 = 0
            java.lang.String r4 = "decrypt"
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            r3.<init>()     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            java.lang.String r2 = "content"
            java.lang.String r1 = android.util.Base64.encodeToString(r10, r0)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            java.lang.String r0 = "Base64.encodeToString(content, Base64.DEFAULT)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            r3.put(r2, r1)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            android.net.Uri r0 = r5.LIZIZ(r4, r3)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            android.database.Cursor r8 = r5.LJFF(r0)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            if (r8 == 0) goto L47
            boolean r0 = r8.moveToFirst()     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L7a
            if (r0 != r7) goto L47
            java.lang.String r0 = "decrypted"
            int r0 = r8.getColumnIndexOrThrow(r0)     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L7a
            byte[] r5 = r8.getBlob(r0)     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L7a
            int r0 = X.C813330Voe.LIZJ(r8)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> L7a
            java.lang.String r6 = r8.getString(r0)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> L7a
            goto L48
        L42:
            r4 = move-exception
            goto L50
        L44:
            r4 = move-exception
            r5 = r6
            goto L50
        L47:
            r5 = r6
        L48:
            if (r8 == 0) goto L68
            goto L65
        L4b:
            r0 = move-exception
            goto L7c
        L4d:
            r4 = move-exception
            r8 = r6
            r5 = r6
        L50:
            java.lang.String r3 = "c.b.a.sd.bdticketguard.TicketGuardProviderHelper"
            java.lang.String r2 = "dec1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L7a
            java.lang.String r2 = "TicketGuardProvider"
            java.lang.String r1 = "get decrypt data from provider failed"
            r0 = 6
            X.C812910Vny.LIZJ(r0, r2, r1, r4)     // Catch: java.lang.Throwable -> L7a
            if (r8 == 0) goto L68
        L65:
            r8.close()
        L68:
            if (r6 == 0) goto L71
            int r0 = r6.length()
            if (r0 == 0) goto L71
            r7 = 0
        L71:
            if (r7 == 0) goto L74
            return r5
        L74:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r6)
            throw r0
        L7a:
            r0 = move-exception
            r6 = r8
        L7c:
            if (r6 == 0) goto L81
            r6.close()
        L81:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.sdk.bdticketguard.SubTicketGuardManager.decrypt(byte[]):byte[]");
    }

    @Override // X.InterfaceC812760Vnj
    public final String LIZLLL(String str, String str2) {
        return LJJIJL().LJ(str, str2, "sign_type_tee");
    }

    @Override // X.InterfaceC812760Vnj
    public final String LJII(String str, String str2) {
        return LJJIJL().LJ(str, str2, "sign_type_ree");
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final void LJJIIJ(String str, Function2<? super InitTask, ? super InterfaceC812750Vni, Unit> function2) {
        C813570Vp2 c813570Vp2 = this.LJ.get("encryption");
        if (c813570Vp2 == null) {
            Intrinsics.throwNpe();
        }
        C813570Vp2 c813570Vp22 = c813570Vp2;
        if (Intrinsics.areEqual(c813570Vp22.LIZ, Boolean.TRUE)) {
            if (function2 != null) {
                function2.invoke(InitTask.InitEncryption, C812860Vnt.LIZIZ);
                return;
            }
            return;
        }
        LJJIJL().LJI("encryption", str, new ALambdaS111S1300000_19(c813570Vp22, this, function2, str, 0));
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final void LJJIIJZLJL(String str, Function2<? super InitTask, ? super InterfaceC812750Vni, Unit> function2) {
        C813570Vp2 c813570Vp2 = this.LJ.get("ree");
        if (c813570Vp2 == null) {
            Intrinsics.throwNpe();
        }
        C813570Vp2 c813570Vp22 = c813570Vp2;
        if (Intrinsics.areEqual(c813570Vp22.LIZ, Boolean.TRUE)) {
            if (function2 != null) {
                function2.invoke(InitTask.InitRee, C812860Vnt.LIZIZ);
                return;
            }
            return;
        }
        LJJIJL().LJI("ree", str, new ALambdaS111S1300000_19(c813570Vp22, this, function2, str, 1));
    }

    @Override // com.bytedance.android.sdk.bdticketguard.TicketGuardManager
    public final void LJJIIZ(String str, Function2<? super InitTask, ? super InterfaceC812750Vni, Unit> function2) {
        C813570Vp2 c813570Vp2 = this.LJ.get("tee");
        if (c813570Vp2 == null) {
            Intrinsics.throwNpe();
        }
        C813570Vp2 c813570Vp22 = c813570Vp2;
        if (Intrinsics.areEqual(c813570Vp22.LIZ, Boolean.TRUE)) {
            if (function2 != null) {
                function2.invoke(InitTask.InitTee, C812860Vnt.LIZIZ);
                return;
            }
            return;
        }
        LJJIJL().LJI("tee", str, new ALambdaS111S1300000_19(c813570Vp22, this, function2, str, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0071  */
    @Override // X.InterfaceC812760Vnj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZJ(java.lang.String r10, java.lang.String r11) throws java.lang.Throwable {
        /*
            r9 = this;
            X.0Voe r3 = r9.LJJIJL()
            r3.getClass()
            r8 = 1
            r5 = 0
            java.lang.String r2 = "ree_hmac"
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r1.<init>()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.lang.String r0 = "content"
            r1.put(r0, r10)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.lang.String r0 = "path"
            r1.put(r0, r11)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            android.net.Uri r0 = r3.LIZIZ(r2, r1)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            android.database.Cursor r7 = r3.LJFF(r0)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            if (r7 == 0) goto L55
            boolean r0 = r7.moveToFirst()     // Catch: java.lang.Exception -> L3f java.lang.Throwable -> L6d
            if (r0 != r8) goto L55
            java.lang.String r0 = "ree_hmac_result"
            int r0 = r7.getColumnIndexOrThrow(r0)     // Catch: java.lang.Exception -> L3f java.lang.Throwable -> L6d
            java.lang.String r6 = r7.getString(r0)     // Catch: java.lang.Exception -> L3f java.lang.Throwable -> L6d
            int r0 = X.C813330Voe.LIZLLL(r7)     // Catch: java.lang.Exception -> L3d java.lang.Throwable -> L6d
            java.lang.String r5 = r7.getString(r0)     // Catch: java.lang.Exception -> L3d java.lang.Throwable -> L6d
            goto L56
        L3d:
            r4 = move-exception
            goto L47
        L3f:
            r4 = move-exception
            r6 = r5
            goto L47
        L42:
            r0 = move-exception
            goto L6f
        L44:
            r4 = move-exception
            r7 = r5
            r6 = r5
        L47:
            java.lang.String r3 = "c.b.a.sd.bdticketguard.TicketGuardProviderHelper"
            java.lang.String r2 = "getBase64HMAC"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L6d
            if (r7 == 0) goto L5b
            goto L58
        L55:
            r6 = r5
        L56:
            if (r7 == 0) goto L5b
        L58:
            r7.close()
        L5b:
            if (r5 == 0) goto L64
            int r0 = r5.length()
            if (r0 == 0) goto L64
            r8 = 0
        L64:
            if (r8 == 0) goto L67
            return r6
        L67:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r5)
            throw r0
        L6d:
            r0 = move-exception
            r5 = r7
        L6f:
            if (r5 == 0) goto L74
            r5.close()
        L74:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.sdk.bdticketguard.SubTicketGuardManager.LIZJ(java.lang.String, java.lang.String):java.lang.String");
    }

    @Override // X.InterfaceC812760Vnj
    public final void LJIIJJI(String str, String str2) {
        C813330Voe c813330VoeLJJIJL = LJJIJL();
        c813330VoeLJJIJL.getClass();
        if ((str == null || str.length() == 0) && (str2 == null || str2.length() == 0)) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null && str.length() != 0) {
            linkedHashMap.put("client_cert", str);
        }
        if (str2 != null && str2.length() != 0) {
            linkedHashMap.put("server_cert", str2);
        }
        c813330VoeLJJIJL.LJIIIIZZ(c813330VoeLJJIJL.LIZIZ("update_cert", linkedHashMap));
    }
}
