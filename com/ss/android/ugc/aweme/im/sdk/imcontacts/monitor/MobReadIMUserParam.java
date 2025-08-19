package com.ss.android.ugc.aweme.im.sdk.imcontacts.monitor;

import X.C1866710yZG;
import X.C381380Eqb;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.exp.ContactMigrateUCSampleRateSettings;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.security.SecureRandom;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class MobReadIMUserParam {
    public static final Lazy<SecureRandom> LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(234));
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final long LJFF;
    public final boolean LJI;
    public String LJII;

    public final void LIZ() {
        if (LJIIIIZZ.getValue().nextDouble() < ((C381380Eqb) ContactMigrateUCSampleRateSettings.LIZIZ.getValue()).LIZIZ()) {
            C1866710yZG.LJFF("imuser_read", MapsKt__MapsKt.mapOf(TuplesKt.to("input_count", String.valueOf(this.LIZ)), TuplesKt.to("output_count", String.valueOf(this.LIZIZ)), TuplesKt.to("is_sec_uid", String.valueOf(ObjectExtKt.toInt(this.LIZJ))), TuplesKt.to("source", this.LJII), TuplesKt.to("type", this.LIZLLL), TuplesKt.to("sub_type", this.LJ), TuplesKt.to("duration", String.valueOf(this.LJFF)), TuplesKt.to("success", String.valueOf(ObjectExtKt.toInt(this.LJI))), TuplesKt.to("is_main_thread", String.valueOf(ObjectExtKt.toInt(Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))))));
        }
    }

    public MobReadIMUserParam(int i, int i2, boolean z, boolean z2, String type, String subType, long j) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(subType, "subType");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
        this.LIZLLL = type;
        this.LJ = subType;
        this.LJFF = j;
        this.LJI = z2;
        this.LJII = "";
    }
}
