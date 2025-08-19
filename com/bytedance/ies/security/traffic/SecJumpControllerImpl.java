package com.bytedance.ies.security.traffic;

import X.C0HA7;
import X.C1235250i8m;
import X.C1236240iAN;
import X.C1236450iAi;
import X.C1236480iAl;
import X.C1236490iAm;
import X.C1236620iAz;
import X.C1236980iBZ;
import X.C1237030iBe;
import X.C1237050iBg;
import X.C1237070iBi;
import X.C1237220iBx;
import X.C1239070iEw;
import X.C1253820icj;
import X.InterfaceC1236530iAq;
import X.InterfaceC1237040iBf;
import X.InterfaceC1237130iBo;
import X.InterfaceC1237140iBp;
import X.InterfaceC1237150iBq;
import X.InterfaceC1239080iEx;
import X.InterfaceC1241350iIc;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.seclink.impl.SecLinkServiceImpl;
import com.bytedance.ies.security.settings.GatewayABConfig;
import com.bytedance.ies.security.settings.SeclinkPreload;
import com.bytedance.ies.security.settings.SquirtleUnitConfig;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.squirtle.security.jump.safe.CreditIntentFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes21.dex */
public final class SecJumpControllerImpl implements InterfaceC1241350iIc {
    public static final SecJumpControllerImpl LIZ = new SecJumpControllerImpl();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(60));

    public static String LIZ() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public final void LJ() {
        C1253820icj interceptor = C1253820icj.LIZ;
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        ArrayList arrayList = (ArrayList) C1237050iBg.LIZ;
        if (!arrayList.contains(interceptor)) {
            arrayList.add(interceptor);
        }
    }

    static {
        C1236980iBZ interceptor = new InterfaceC1237040iBf() { // from class: X.0iBZ
            @Override // X.InterfaceC1237040iBf
            public final void LIZ(String eventName, Map<String, ? extends Object> map, InterfaceC1237000iBb caller) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(caller, "caller");
            }

            @Override // X.InterfaceC1237040iBf
            public final void LIZIZ(C1237180iBt result, InterfaceC1237000iBb caller) {
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(caller, "caller");
            }

            @Override // X.InterfaceC1237040iBf
            public final int priority() {
                return 1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:25:0x00b4  */
            /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r5v2, types: [X.0iAb] */
            /* JADX WARN: Type inference failed for: r5v7, types: [X.0iAb] */
            @Override // X.InterfaceC1237040iBf
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C1237180iBt LIZJ(X.AbstractC1237170iBs r16, final X.InterfaceC1237000iBb r17) {
                /*
                    Method dump skipped, instructions count: 287
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1236980iBZ.LIZJ(X.0iBs, X.0iBb):X.0iBt");
            }
        };
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        ArrayList arrayList = (ArrayList) C1237050iBg.LIZ;
        if (!arrayList.contains(interceptor)) {
            arrayList.add(interceptor);
        }
    }

    public final boolean LIZIZ(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return CreditIntentFactory.LIZ(intent);
    }

    public final boolean LIZJ(Intent[] intents) {
        Intrinsics.checkNotNullParameter(intents, "intents");
        for (Intent intent : intents) {
            if (CreditIntentFactory.LIZ(intent)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0035, code lost:
    
        if (kotlin.text.StringsKt__StringsKt.contains$default((java.lang.CharSequence) r4, (java.lang.CharSequence) com.bytedance.memoryx.StringBuilderCache.release(r2), false, 2, (java.lang.Object) null) != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL(android.content.Intent r9) {
        /*
            java.lang.String r4 = r9.getAction()
            r6 = 0
            r3 = 1
            if (r4 == 0) goto L38
            int r0 = r4.length()
            if (r0 <= 0) goto L38
            java.lang.String r0 = LIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto L37
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            r1 = 45
            r2.append(r1)
            java.lang.String r0 = LIZ()
            r2.append(r0)
            r2.append(r1)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r1 = 2
            r0 = 0
            boolean r0 = kotlin.text.StringsKt.contains$default(r4, r2, r6, r1, r0)
            if (r0 == 0) goto L38
        L37:
            return r3
        L38:
            java.lang.String r4 = r9.getType()
            if (r4 == 0) goto L75
            int r0 = r4.length()
            if (r0 <= 0) goto L75
            java.lang.String r0 = LIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L4f
            return r3
        L4f:
            java.lang.String r0 = "/"
            java.lang.String[] r5 = new java.lang.String[]{r0}
            r8 = 6
            r9 = 0
            r7 = r6
            java.util.List r0 = kotlin.text.StringsKt.split$default(r4, r5, r6, r7, r8, r9)
            java.util.Iterator r2 = r0.iterator()
        L60:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L75
            java.lang.Object r1 = r2.next()
            java.lang.String r0 = LIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L60
            return r3
        L75:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.security.traffic.SecJumpControllerImpl.LIZLLL(android.content.Intent):boolean");
    }

    @Override // X.InterfaceC1241350iIc
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AtomicBoolean atomicBoolean = SecJumpInitialize.LIZ;
        SystemClock.elapsedRealtimeNanos();
        Lazy lazy = GatewayABConfig.LIZIZ;
        if (!Intrinsics.areEqual(lazy.getValue(), Boolean.FALSE)) {
            Lazy lazy2 = SecJumpInitialize.LIZJ;
            if (((C1236490iAm) lazy2.getValue()).LIZJ() && SecJumpInitialize.LIZ.compareAndSet(false, true)) {
                C1236480iAl c1236480iAl = C1236620iAz.LIZ;
                C1236620iAz.LIZJ = (Boolean) lazy.getValue();
                C1236450iAi c1236450iAi = new C1236450iAi(context, (C1236490iAm) lazy2.getValue());
                c1236450iAi.LIZ = new BpeaContextService();
                c1236450iAi.LIZIZ = new InterfaceC1236530iAq() { // from class: X.0iBh
                    @Override // X.InterfaceC1236530iAq
                    public final String LIZ(Intent intent) {
                        Intrinsics.checkNotNullParameter(intent, "intent");
                        return C0H25.LIZIZ(intent, "ug_open_third_app_last_cert_id");
                    }

                    @Override // X.InterfaceC1236530iAq
                    public final String LIZIZ(Intent intent) {
                        Intrinsics.checkNotNullParameter(intent, "intent");
                        return C0H25.LIZIZ(intent, "ug_open_third_app_cert_id");
                    }
                };
                boolean zLIZ = SquirtleUnitConfig.LIZ("appjump_security", true);
                boolean zLIZ2 = SquirtleUnitConfig.LIZ("appjump_security", false);
                c1236450iAi.LIZJ = zLIZ;
                c1236450iAi.LIZLLL = zLIZ2;
                C1237070iBi.LIZIZ = new InterfaceC1237130iBo() { // from class: X.0iBl
                    @Override // X.InterfaceC1237130iBo
                    public final C2256171DCi create(Context context2) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        return new C2256171DCi(context2);
                    }
                };
                C1237070iBi.LIZ = new InterfaceC1237150iBq() { // from class: X.0iBn
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0iBr] */
                    @Override // X.InterfaceC1237150iBq
                    public final C1237160iBr LIZ(final Context context2, final String str) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        return new InterfaceC1237080iBj() { // from class: X.0iBr
                            @Override // X.InterfaceC1237080iBj
                            public final void LIZIZ(Function0<Unit> function0) {
                            }

                            @Override // X.InterfaceC1237080iBj
                            public final void dismiss() {
                            }

                            @Override // X.InterfaceC1237080iBj
                            public final void setDismissListener(Function1<? super String, Unit> function1) {
                            }

                            @Override // X.InterfaceC1237080iBj
                            public final int type() {
                                return 1;
                            }

                            @Override // X.InterfaceC1237080iBj
                            public final void show(Map params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("show() called with: params = ");
                                sb.append(params);
                                StringBuilderCache.release(sb);
                                DuxToast.showText(context2, str);
                            }
                        };
                    }
                };
                C1237070iBi.LIZJ = new InterfaceC1237140iBp() { // from class: X.0iBm
                    @Override // X.InterfaceC1237140iBp
                    public final C19805512Ug create(Context context2) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        return new C19805512Ug(context2);
                    }
                };
                AppContextManager.INSTANCE.getUpdateVersionCode();
                c1236450iAi.LIZ();
                InterfaceC1239080iEx interfaceC1239080iEx = C1239070iEw.LIZ;
                C1239070iEw.LJ(Boolean.valueOf(((Boolean) SquirtleUnitConfig.LIZIZ.getValue()).booleanValue()), "support_multi_process_with_file");
                C1236240iAN.LJ(context);
                String[] strArr = SeclinkPreload.LIZ;
                if (((List) SeclinkPreload.LIZIZ.getValue()).contains("app_jump")) {
                    SecLinkServiceImpl.LJIIJJI().prepare();
                }
                SecJumpInitialize.LIZIZ = true;
            }
        }
    }

    @Override // X.InterfaceC1241350iIc
    public final boolean jumpExportCheck(Intent intent, String source) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SecurityCenter: receive traffic from source: ");
        sb.append(source);
        C1235250i8m.LIZIZ("SecJumpController", StringBuilderCache.release(sb));
        if (LIZLLL(intent)) {
            C1235250i8m.LIZIZ("SQSEC", "DupApp Internal Jump，ignore");
            return false;
        }
        String launchApp = C0HA7.LIZIZ(AppContextManager.INSTANCE.getApplicationContext(), intent);
        if (Intrinsics.areEqual(launchApp, LIZ())) {
            C1235250i8m.LIZIZ("SQSEC", "internal launch，ignore");
            return false;
        }
        if (CreditIntentFactory.LIZ(intent)) {
            C1235250i8m.LIZIZ("SQSEC", "Credit Jump，ignore");
            return false;
        }
        C1237220iBx.LIZ.LIZLLL(null);
        Intrinsics.checkNotNullParameter(launchApp, "launchApp");
        return !new C1237030iBe(intent, launchApp, source, C1237050iBg.LIZ).LJFF();
    }

    @Override // X.InterfaceC1241350iIc
    public final boolean jumpExportCheck(Intent[] intents, String source) {
        Intrinsics.checkNotNullParameter(intents, "intents");
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SecurityCenter: receive traffic from source: ");
        sb.append(source);
        C1235250i8m.LIZIZ("SecJumpController", StringBuilderCache.release(sb));
        Pair pair = (Pair) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.mapNotNull(SequencesKt___SequencesKt.filterNot(SequencesKt___SequencesKt.filterNot(ArraysKt___ArraysKt.asSequence(intents), AFLambdaS385S0000000_27.get$arr$(5)), AFLambdaS385S0000000_27.get$arr$(6)), new ALambdaS911S0100000_27(AppContextManager.INSTANCE.getApplicationContext(), 2)));
        if (pair != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("jump export detected: ");
            sb2.append((String) pair.getFirst());
            C1235250i8m.LIZIZ("SQSEC", StringBuilderCache.release(sb2));
            C1237220iBx.LIZ.LIZLLL(null);
            Intent jumpExportIntent = (Intent) pair.getSecond();
            String launchApp = (String) pair.getFirst();
            Intrinsics.checkNotNullParameter(jumpExportIntent, "jumpExportIntent");
            Intrinsics.checkNotNullParameter(launchApp, "launchApp");
            new C1237030iBe(jumpExportIntent, launchApp, source, C1237050iBg.LIZ).LJ = intents;
            return !r1.LJFF();
        }
        C1235250i8m.LIZIZ("SQSEC", "All intents are internal or ignored");
        return false;
    }
}
