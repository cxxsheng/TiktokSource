package com.bytedance.sdk.account.ticketguard;

import X.C0VYC;
import X.C0VZ5;
import X.C0VZ7;
import X.C803780VYf;
import X.C809820Viz;
import X.InterfaceC802610VTs;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.TTAccountConfig;
import com.ss.android.account.TTAccountInit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class TicketGuardSettingsInit {
    public static volatile boolean LIZ;
    public static final TicketGuardSettingsInit LIZIZ = new TicketGuardSettingsInit();

    public final void LIZ() {
        C0VYC.LIZLLL("TicketGuardSettingsInit", "doInit start");
        LIZIZ();
        C809820Viz.LJJIJIIJI.LIZJ = new TicketGuardSettingsInit$doInit$1(this);
        final AFLambdaS317S0000000_19 aFLambdaS317S0000000_19 = AFLambdaS317S0000000_19.get$arr$(148);
        C0VZ7<T> c0vz7 = new C0VZ7<T>(aFLambdaS317S0000000_19) { // from class: X.0VZ3
            public final Function0<T> LIZ;

            @Override // X.C0VZ7
            public final T LIZ() {
                return this.LIZ.invoke();
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LIZ = aFLambdaS317S0000000_19;
            }
        };
        C0VZ5 c0vz5 = C809820Viz.LJ;
        KProperty[] kPropertyArr = C809820Viz.LIZLLL;
        c0vz5.LIZ = c0vz7;
        final AFLambdaS317S0000000_19 aFLambdaS317S0000000_192 = AFLambdaS317S0000000_19.get$arr$(149);
        C809820Viz.LJI.LIZ = new C0VZ7<T>(aFLambdaS317S0000000_192) { // from class: X.0VZ3
            public final Function0<T> LIZ;

            @Override // X.C0VZ7
            public final T LIZ() {
                return this.LIZ.invoke();
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LIZ = aFLambdaS317S0000000_192;
            }
        };
        final AFLambdaS317S0000000_19 aFLambdaS317S0000000_193 = AFLambdaS317S0000000_19.get$arr$(150);
        C809820Viz.LJII.LIZ = new C0VZ7<T>(aFLambdaS317S0000000_193) { // from class: X.0VZ3
            public final Function0<T> LIZ;

            @Override // X.C0VZ7
            public final T LIZ() {
                return this.LIZ.invoke();
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LIZ = aFLambdaS317S0000000_193;
            }
        };
        final AFLambdaS317S0000000_19 aFLambdaS317S0000000_194 = AFLambdaS317S0000000_19.get$arr$(151);
        C809820Viz.LJIIIIZZ.LIZ = new C0VZ7<T>(aFLambdaS317S0000000_194) { // from class: X.0VZ3
            public final Function0<T> LIZ;

            @Override // X.C0VZ7
            public final T LIZ() {
                return this.LIZ.invoke();
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LIZ = aFLambdaS317S0000000_194;
            }
        };
        final AFLambdaS317S0000000_19 aFLambdaS317S0000000_195 = AFLambdaS317S0000000_19.get$arr$(152);
        C809820Viz.LJIIIZ.LIZ = new C0VZ7<T>(aFLambdaS317S0000000_195) { // from class: X.0VZ3
            public final Function0<T> LIZ;

            @Override // X.C0VZ7
            public final T LIZ() {
                return this.LIZ.invoke();
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LIZ = aFLambdaS317S0000000_195;
            }
        };
        final AFLambdaS317S0000000_19 aFLambdaS317S0000000_196 = AFLambdaS317S0000000_19.get$arr$(153);
        C809820Viz.LJIIJ.LIZ = new C0VZ7<T>(aFLambdaS317S0000000_196) { // from class: X.0VZ3
            public final Function0<T> LIZ;

            @Override // X.C0VZ7
            public final T LIZ() {
                return this.LIZ.invoke();
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LIZ = aFLambdaS317S0000000_196;
            }
        };
    }

    public final void LIZIZ() {
        Context applicationContext;
        synchronized (this) {
            TTAccountConfig tTAccountConfig = TTAccountInit.LIZIZ;
            if (tTAccountConfig != null && (applicationContext = tTAccountConfig.getApplicationContext()) != null) {
                InterfaceC802610VTs interfaceC802610VTsLJIIIIZZ = C803780VYf.LJIIIIZZ(applicationContext);
                Intrinsics.checkExpressionValueIsNotNull(interfaceC802610VTsLJIIIIZZ, "BDAccountDelegateInner.getSettingsInstance(it)");
                JSONObject jSONObjectLJFF = interfaceC802610VTsLJIIIIZZ.LJFF();
                if (jSONObjectLJFF != null) {
                    JSONObject jSONObjectOptJSONObject = jSONObjectLJFF.optJSONObject("bd_ticket_guard_config");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onAccountSettingsUpdate, settings changed: ");
                    sb.append(jSONObjectOptJSONObject);
                    C0VYC.LIZLLL("TicketGuardSettingsInit", StringBuilderCache.release(sb));
                    LIZIZ.getClass();
                    C809820Viz.LJJIJIIJI.LIZLLL(jSONObjectOptJSONObject);
                }
            }
        }
    }
}
