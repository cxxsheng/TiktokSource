package com.ss.android.ugc.aweme.payment.ability;

import X.C1695330u6q;
import X.C1CZL;
import X.C1CZO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.payment.model.PreviewConfig;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.push.BuildConfig;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class PaymentPreviewAbilityProvider implements IPaymentAbilityProvider {
    public static PaymentPreviewAbilityProvider LIZJ() {
        return new PaymentPreviewAbilityProvider();
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.IPaymentAbilityProvider
    public final boolean LIZIZ(C1695330u6q paymentData) {
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.IPaymentAbilityProvider
    public final Pair<Class<? extends C1CZL>, C1CZL> LIZ() {
        return new Pair<>(C1CZO.class, new C1CZO() { // from class: X.1CZc
            public C1695330u6q LIZ;
            public C909680Zff LIZIZ;
            public InterfaceC2236631CZe LIZJ;
            public long LIZLLL = -1;
            public boolean LJ;
            public boolean LJFF;
            public boolean LJI;
            public boolean LJII;

            @Override // X.C1CZL
            public final void LIZ() {
            }

            @Override // X.C1CZL
            public final void LJII() {
            }

            @Override // X.C1CZL
            public final void onShow() {
            }

            public final PreviewConfig LJJ() {
                C1695330u6q c1695330u6q = this.LIZ;
                if (c1695330u6q != null) {
                    return c1695330u6q.LJFF;
                }
                return null;
            }

            @Override // X.C1CZL
            public final void onHide() {
                this.LIZLLL = -1L;
                this.LJ = false;
                this.LJFF = false;
                this.LJI = false;
            }

            public final long LJIJJLI() {
                Function0<Long> function0;
                Long lInvoke;
                PreviewConfig previewConfigLJJ = LJJ();
                if (previewConfigLJJ != null && (function0 = previewConfigLJJ.LIZLLL) != null && (lInvoke = function0.invoke()) != null) {
                    return lInvoke.longValue();
                }
                return 0L;
            }

            public final long LJJI() {
                Function0<Long> function0;
                Long lInvoke;
                PreviewConfig previewConfigLJJ = LJJ();
                if (previewConfigLJJ != null && (function0 = previewConfigLJJ.LIZJ) != null && (lInvoke = function0.invoke()) != null) {
                    return lInvoke.longValue();
                }
                return 0L;
            }

            @Override // X.C1CZL
            public final void release() {
                ALog.i(LJIL(), BuildConfig.BUILD_TYPE);
                this.LIZLLL = -1L;
                this.LJ = false;
                this.LJFF = false;
                this.LJI = false;
            }

            @Override // X.C1CZO
            public final boolean LJI() {
                C1695420u6z c1695420u6z;
                Long l;
                C1695330u6q c1695330u6q = this.LIZ;
                if (c1695330u6q != null && (c1695420u6z = c1695330u6q.LJI) != null && (l = c1695420u6z.LJIILL) != null && l.longValue() == 0) {
                    return true;
                }
                C1695330u6q c1695330u6q2 = this.LIZ;
                if (c1695330u6q2 != null) {
                    C1695380u6v c1695380u6v = c1695330u6q2.LJII;
                    if (c1695380u6v != null && !c1695380u6v.LIZ) {
                        return true;
                    }
                    C1695500u77 c1695500u77 = c1695330u6q2.LJIIIIZZ;
                    if (c1695500u77 != null && !c1695500u77.LIZ) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            public final String LJIL() {
                String str;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PaymentPreviewAbility[");
                sb.append(hashCode());
                sb.append("][");
                C1695330u6q c1695330u6q = this.LIZ;
                Integer num = null;
                if (c1695330u6q != null) {
                    str = c1695330u6q.LIZ;
                } else {
                    str = null;
                }
                sb.append(str);
                sb.append("][");
                C1695330u6q c1695330u6q2 = this.LIZ;
                if (c1695330u6q2 != null) {
                    num = c1695330u6q2.LIZLLL;
                }
                sb.append(num);
                sb.append(']');
                return StringBuilderCache.release(sb);
            }

            @Override // X.C1CZO
            public final void startPreview() {
                Boolean boolValueOf;
                InterfaceC2236631CZe interfaceC2236631CZe;
                String strLJIL = LJIL();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startPreview: isPreview=");
                PreviewConfig previewConfigLJJ = LJJ();
                if (previewConfigLJJ != null) {
                    boolValueOf = Boolean.valueOf(previewConfigLJJ.LIZ);
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                sb.append(", player controller=");
                sb.append((Object) null);
                ALog.i(strLJIL, StringBuilderCache.release(sb));
                if (!this.LJII && (interfaceC2236631CZe = this.LIZJ) != null) {
                    interfaceC2236631CZe.LJIIIIZZ("payment_preview_did_start", null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("start_position", String.valueOf(LJJI())), TuplesKt.to("end_position", String.valueOf(LJIJJLI())), TuplesKt.to("current_position", String.valueOf(this.LIZLLL))));
                }
                InterfaceC2236631CZe interfaceC2236631CZe2 = this.LIZJ;
                if (interfaceC2236631CZe2 != null) {
                    interfaceC2236631CZe2.LJIILL();
                }
                this.LJII = true;
            }

            @Override // X.C1CZL
            public final void LJFF() {
                C1695330u6q c1695330u6q;
                PreviewConfig previewConfig;
                boolean z;
                PreviewConfig previewConfig2;
                C2236651CZg c2236651CZgLIZ;
                C1695420u6z c1695420u6z;
                Long l;
                C1695420u6z c1695420u6z2;
                Long l2;
                C1695330u6q c1695330u6q2 = this.LIZ;
                if (c1695330u6q2 != null && (c1695420u6z2 = c1695330u6q2.LJI) != null && (l2 = c1695420u6z2.LJIILL) != null && l2.longValue() == 1) {
                    return;
                }
                C1695330u6q c1695330u6q3 = this.LIZ;
                if ((c1695330u6q3 != null && (c1695420u6z = c1695330u6q3.LJI) != null && (l = c1695420u6z.LJIILL) != null && l.longValue() == 2) || (c1695330u6q = this.LIZ) == null || (previewConfig = c1695330u6q.LJFF) == null || !previewConfig.LIZ) {
                    return;
                }
                long jLJJI = LJJI() - 400;
                long jLJIJJLI = LJIJJLI();
                long j = this.LIZLLL;
                if (jLJJI > j || j > jLJIJJLI) {
                    return;
                }
                C909680Zff c909680Zff = this.LIZIZ;
                if (c909680Zff != null && (c2236651CZgLIZ = c909680Zff.LIZ()) != null && (c2236651CZgLIZ instanceof C2236661CZh)) {
                    return;
                }
                if (this.LJ && !this.LJFF) {
                    Pair[] pairArr = new Pair[4];
                    pairArr[0] = TuplesKt.to("current_position", String.valueOf(this.LIZLLL));
                    pairArr[1] = TuplesKt.to("start_position", String.valueOf(LJJI()));
                    pairArr[2] = TuplesKt.to("end_position", String.valueOf(LJIJJLI()));
                    C1695330u6q c1695330u6q4 = this.LIZ;
                    if (c1695330u6q4 != null && (previewConfig2 = c1695330u6q4.LJFF) != null && previewConfig2.LIZ) {
                        z = true;
                    } else {
                        z = false;
                    }
                    pairArr[3] = TuplesKt.to("is_preview", String.valueOf(z));
                    Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    try {
                        InterfaceC2236631CZe interfaceC2236631CZe = this.LIZJ;
                        if (interfaceC2236631CZe != null) {
                            JSONObject jSONObject = new JSONObject();
                            for (Map.Entry<String, String> entry : mapMutableMapOf.entrySet()) {
                                jSONObject.put(entry.getKey(), entry.getValue());
                            }
                            jSONObject.put("status", 0);
                            interfaceC2236631CZe.LJIJJLI("lvideo_iaa_preview_status", jSONObject);
                        }
                        InterfaceC2236631CZe interfaceC2236631CZe2 = this.LIZJ;
                        Unit unit = null;
                        if (interfaceC2236631CZe2 != null) {
                            interfaceC2236631CZe2.LJIIIIZZ("payment_preview_status_error", null, mapMutableMapOf);
                            unit = Unit.INSTANCE;
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pay.abi.pay22", "chsta", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    this.LJFF = true;
                    return;
                }
                this.LJ = true;
            }

            @Override // X.C1CZL
            public final void LJIIJ(C1CZZ paymentDataProvider) {
                Intrinsics.checkNotNullParameter(paymentDataProvider, "paymentDataProvider");
                this.LIZ = paymentDataProvider.LIZ;
                paymentDataProvider.LIZIZ.get();
                this.LIZIZ = paymentDataProvider.LIZJ;
                this.LIZJ = paymentDataProvider.LJ;
                ALog.i(LJIL(), "onInit");
            }

            @Override // X.C1CZO
            public final void LIZIZ(String reason) {
                InterfaceC2236631CZe interfaceC2236631CZe;
                Intrinsics.checkNotNullParameter(reason, "reason");
                ALog.i(LJIL(), "stopPreview");
                if (this.LJII && (interfaceC2236631CZe = this.LIZJ) != null) {
                    interfaceC2236631CZe.LJIIIIZZ("payment_preview_did_stop", null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("start_position", String.valueOf(LJJI())), TuplesKt.to("end_position", String.valueOf(LJIJJLI())), TuplesKt.to("current_position", String.valueOf(this.LIZLLL)), TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason)));
                }
                this.LJII = false;
            }

            @Override // X.C1CZL
            public final void LJIIL(float f, long j) {
                boolean z;
                C2236651CZg c2236651CZgLIZ;
                C1695330u6q c1695330u6q;
                C2236651CZg c2236651CZgLIZ2;
                Integer num;
                this.LIZLLL = j;
                PreviewConfig previewConfigLJJ = LJJ();
                if (previewConfigLJJ != null && (num = previewConfigLJJ.LIZIZ) != null && num.intValue() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                String str = null;
                Integer num2 = null;
                str = null;
                if (!z) {
                    String strLJIL = LJIL();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("progressUpdate: currentPosition=");
                    sb.append(j);
                    sb.append(", return cuz previewType=");
                    PreviewConfig previewConfigLJJ2 = LJJ();
                    if (previewConfigLJJ2 != null) {
                        num2 = previewConfigLJJ2.LIZIZ;
                    }
                    sb.append(num2);
                    ALog.i(strLJIL, StringBuilderCache.release(sb));
                    return;
                }
                C909680Zff c909680Zff = this.LIZIZ;
                if (c909680Zff != null) {
                    c2236651CZgLIZ = c909680Zff.LIZ();
                } else {
                    c2236651CZgLIZ = null;
                }
                if (!(c2236651CZgLIZ instanceof C2236661CZh)) {
                    this.LJI = false;
                    String strLJIL2 = LJIL();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("progressUpdate: currentPosition=");
                    sb2.append(j);
                    sb2.append(", return cuz currentState=");
                    C909680Zff c909680Zff2 = this.LIZIZ;
                    if (c909680Zff2 != null && (c2236651CZgLIZ2 = c909680Zff2.LIZ()) != null) {
                        str = c2236651CZgLIZ2.LIZ;
                    }
                    sb2.append(str);
                    ALog.i(strLJIL2, StringBuilderCache.release(sb2));
                    return;
                }
                PreviewConfig previewConfigLJJ3 = LJJ();
                if (previewConfigLJJ3 != null && previewConfigLJJ3.LIZ) {
                    if (j < LJJI() - 400) {
                        String strLJIL3 = LJIL();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("progressUpdate: preview end cuz currentPosition=");
                        sb3.append(j);
                        sb3.append(", startPosition=");
                        sb3.append(LJJI());
                        sb3.append(", threshold=");
                        sb3.append(400L);
                        ALog.i(strLJIL3, StringBuilderCache.release(sb3));
                        C909680Zff c909680Zff3 = this.LIZIZ;
                        if (c909680Zff3 != null) {
                            C909680Zff.LIZIZ(c909680Zff3, new C2236641CZf());
                            return;
                        }
                        return;
                    }
                    long jLJJI = LJJI();
                    if (j <= LJIJJLI() && jLJJI <= j) {
                        C909680Zff c909680Zff4 = this.LIZIZ;
                        if (c909680Zff4 != null) {
                            C909680Zff.LIZIZ(c909680Zff4, new C1CZX());
                        }
                        C960800b07 c960800b07 = new C960800b07(LJIJJLI() - j, j);
                        InterfaceC2236631CZe interfaceC2236631CZe = this.LIZJ;
                        if (interfaceC2236631CZe != null) {
                            interfaceC2236631CZe.LJIIJ(c960800b07);
                        }
                        if (this.LJI || (c1695330u6q = this.LIZ) == null || c1695330u6q.LJI == null) {
                            return;
                        }
                        this.LJI = true;
                        InterfaceC2236631CZe interfaceC2236631CZe2 = this.LIZJ;
                        if (interfaceC2236631CZe2 == null) {
                            return;
                        }
                        interfaceC2236631CZe2.LIZIZ("ce_iaa_status_show", null);
                        return;
                    }
                    if (j <= LJIJJLI()) {
                        return;
                    }
                    String strLJIL4 = LJIL();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("progressUpdate: preview end cuz currentPosition=");
                    sb4.append(j);
                    sb4.append(", endPosition=");
                    sb4.append(LJIJJLI());
                    ALog.i(strLJIL4, StringBuilderCache.release(sb4));
                    C909680Zff c909680Zff5 = this.LIZIZ;
                    if (c909680Zff5 == null) {
                        return;
                    }
                    C909680Zff.LIZIZ(c909680Zff5, new C2236641CZf());
                    return;
                }
                C909680Zff c909680Zff6 = this.LIZIZ;
                if (c909680Zff6 != null) {
                    C909680Zff.LIZIZ(c909680Zff6, new C2236641CZf());
                }
            }
        });
    }
}
