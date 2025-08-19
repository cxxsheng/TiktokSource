package kotlin.jvm.internal;

import X.C680130QfI;
import X.C680850QgS;
import X.C680980Qgf;
import X.C681080Qgp;
import com.ss.android.ugc.aweme.services.composer.feature.album.BasicAlbumSelectControlDSL;
import com.ss.android.vesdk.VECameraSettings;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS5S0002000_16 extends Lambda implements Function1 {
    public final int $t;
    public int i0;
    public int i1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S0002000_16 aLambdaS5S0002000_16, Object obj) {
        VECameraSettings.Builder it = (VECameraSettings.Builder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPreviewSize(aLambdaS5S0002000_16.i1, aLambdaS5S0002000_16.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS5S0002000_16 aLambdaS5S0002000_16, Object obj) {
        C680850QgS setState = (C680850QgS) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C680850QgS.LIZ(setState, null, new Pair(Integer.valueOf(aLambdaS5S0002000_16.i1), Integer.valueOf(aLambdaS5S0002000_16.i0)), 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS5S0002000_16 aLambdaS5S0002000_16, Object obj) {
        C680980Qgf setState = (C680980Qgf) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C680980Qgf.LIZ(setState, null, false, new Pair(Integer.valueOf(aLambdaS5S0002000_16.i1), Integer.valueOf(aLambdaS5S0002000_16.i0)), 3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S0002000_16 aLambdaS5S0002000_16, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.setMinPhotoCount(0);
        selectControl.setMaxPhotoCount(Integer.valueOf(aLambdaS5S0002000_16.i0));
        selectControl.setMinVideoCount(0);
        selectControl.setMaxVideoCount(Integer.valueOf(aLambdaS5S0002000_16.i1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS5S0002000_16 aLambdaS5S0002000_16, Object obj) {
        C681080Qgp setState = (C681080Qgp) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C681080Qgp.LIZ(setState, null, false, false, new Pair(Integer.valueOf(aLambdaS5S0002000_16.i1), Integer.valueOf(aLambdaS5S0002000_16.i0)), false, 55);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS5S0002000_16 aLambdaS5S0002000_16, Object obj) {
        C680130QfI setState = (C680130QfI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Pair pair = new Pair(Integer.valueOf(aLambdaS5S0002000_16.i1), Integer.valueOf(aLambdaS5S0002000_16.i0));
        int i = setState.LIZ;
        setState.getClass();
        return new C680130QfI(i, pair);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS5S0002000_16(int r3, int r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 0: goto Lf;
                case 1: goto L5;
                case 2: goto Lf;
                case 3: goto Lf;
                case 4: goto Lf;
                case 5: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.i0 = r3
            r1.i1 = r4
            r0 = 1
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.i1 = r3
            r1.i0 = r4
            r0 = 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS5S0002000_16.<init>(int, int, int):void");
    }
}
