package com.bytedance.bdp.appbase.base.launchcache.meta;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class TrustExtra {
    public static final Companion Companion = new Companion();
    public final JSONObject LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public final String LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;
    public final boolean LJIILJJIL;
    public final boolean LJIILL;

    public final String getIndustry() {
        return this.LIZLLL;
    }

    public final boolean isEmpty() {
        return this.LIZJ;
    }

    public final boolean isInTrustBlackLevel() {
        return this.LJIILL;
    }

    public final boolean isInTrustGreyLevel() {
        return this.LJIILJJIL;
    }

    public final boolean isInTrustLevel() {
        return this.LJIIL;
    }

    public final boolean isInTrustWhiteLevel() {
        return this.LJIILIIL;
    }

    public final String getIntercept_task_id() {
        return (String) this.LJI.getValue();
    }

    public final int getLevel() {
        return ((Number) this.LJFF.getValue()).intValue();
    }

    public final String getLevel_origin() {
        return (String) this.LJ.getValue();
    }

    public final int getQuotas() {
        return ((Number) this.LJIIIZ.getValue()).intValue();
    }

    public final int getQuotasMeet() {
        return ((Number) this.LJIIJJI.getValue()).intValue();
    }

    public final String getQuotasMeet_origin() {
        return (String) this.LJIIJ.getValue();
    }

    public final String getQuotas_origin() {
        return (String) this.LJIIIIZZ.getValue();
    }

    public final String getVersion() {
        return (String) this.LJII.getValue();
    }

    public final boolean isValid() {
        getLevel();
        getQuotas();
        getQuotasMeet();
        return this.LIZIZ;
    }

    public static final class Companion {
        public final TrustExtra create(String str) {
            JSONObject jSONObject;
            try {
                if (str == null) {
                    TrustExtra trustExtra = new TrustExtra(new JSONObject());
                    trustExtra.LIZJ = true;
                    return trustExtra;
                }
                if (str.length() == 0) {
                    jSONObject = new JSONObject();
                } else {
                    jSONObject = new JSONObject(str);
                }
                return new TrustExtra(jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.lau2.met3.tru5", "c", "java/lang/Exception", ProfileManager.VERSION);
                TrustExtra trustExtra2 = new TrustExtra(new JSONObject());
                trustExtra2.LIZIZ = false;
                return trustExtra2;
            }
        }
    }

    public TrustExtra(JSONObject json) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZ = json;
        this.LIZIZ = true;
        this.LIZLLL = json.optString("industry", "");
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 237));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 236));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 235));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 242));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 241));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 238));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, ReportExperiment.MASK_REPORT));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 239));
        if (getLevel() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.LJIIL = z;
        if ((getLevel() & 3) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LJIILIIL = z2;
        if ((getLevel() & 3) == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.LJIILJJIL = z3;
        this.LJIILL = (getLevel() & 3) == 3;
    }
}
