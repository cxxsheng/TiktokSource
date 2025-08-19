package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraEffectDSL;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public class ALambdaS3S2001000_16 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S2001000_16 aLambdaS3S2001000_16, Object obj) {
        EnableMode enableMode;
        FeatureCameraEffectDSL effect = (FeatureCameraEffectDSL) obj;
        Intrinsics.checkNotNullParameter(effect, "$this$effect");
        if (aLambdaS3S2001000_16.i2 == 1) {
            enableMode = EnableMode.ENABLEMOEE_FORCE_OPEN;
        } else {
            enableMode = EnableMode.ENABLEMOEE_FORCE_CLOSE;
        }
        effect.setEnable(enableMode);
        if (aLambdaS3S2001000_16.s1 != null) {
            String str = aLambdaS3S2001000_16.s0;
            if ((!StringsKt__StringsKt.isBlank(r0)) && str != null && (!StringsKt__StringsKt.isBlank(str))) {
                String str2 = aLambdaS3S2001000_16.s1;
                String str3 = aLambdaS3S2001000_16.s0;
                effect.setCustomPanelName(str2);
                effect.setSlideCategory(str3);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S2001000_16 aLambdaS3S2001000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code_num", String.valueOf(aLambdaS3S2001000_16.i2)), TuplesKt.to("enter_from", aLambdaS3S2001000_16.s0), TuplesKt.to("enter_method", aLambdaS3S2001000_16.s1), TuplesKt.to("tab_name", ScanMobHelper.LIZLLL())));
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS3S2001000_16(int r3, java.lang.String r4, java.lang.String r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            if (r6 == 0) goto L10
            r1 = r2
            r1.i2 = r3
            r1.s0 = r4
            r1.s1 = r5
            r0 = 1
        Lc:
            r1.<init>(r0)
            return
        L10:
            r1 = r2
            r1.i2 = r3
            r1.s1 = r4
            r1.s0 = r5
            r0 = 1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS3S2001000_16.<init>(int, java.lang.String, java.lang.String, int):void");
    }
}
