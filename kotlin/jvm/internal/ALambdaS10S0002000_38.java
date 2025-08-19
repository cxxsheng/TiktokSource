package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfigDSL;
import com.ss.android.ugc.aweme.services.composer.feature.album.BasicAlbumDSL;
import com.ss.android.ugc.aweme.services.composer.feature.album.BasicAlbumSelectControlDSL;
import com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbumDSL;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes33.dex */
public class ALambdaS10S0002000_38 extends Lambda implements Function1 {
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S0002000_38 aLambdaS10S0002000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(new ALambdaS10S0002000_38(aLambdaS10S0002000_38.i1, aLambdaS10S0002000_38.i0, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS10S0002000_38 aLambdaS10S0002000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(new ALambdaS10S0002000_38(aLambdaS10S0002000_38.i1, aLambdaS10S0002000_38.i0, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS10S0002000_38 aLambdaS10S0002000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(new ALambdaS5S0002000_16(aLambdaS10S0002000_38.i0, aLambdaS10S0002000_38.i1, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS10S0002000_38 aLambdaS10S0002000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(new ALambdaS10S0002000_38(aLambdaS10S0002000_38.i0, aLambdaS10S0002000_38.i1, 3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS10S0002000_38 aLambdaS10S0002000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(new ALambdaS10S0002000_38(aLambdaS10S0002000_38.i0, aLambdaS10S0002000_38.i1, 4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S0002000_38 aLambdaS10S0002000_38, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.mediaSource(AFLambdaS396S0000000_38.get$arr$(ReportExperiment.MASK_REPORT));
        selectControl.setMaxCount(1);
        selectControl.setMaxVideoCount(Integer.valueOf(aLambdaS10S0002000_38.i1));
        selectControl.setMaxPhotoCount(1);
        selectControl.setMaxVideoDuration(Integer.valueOf(aLambdaS10S0002000_38.i0));
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS10S0002000_38(int r3, int r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 0: goto Lf;
                case 1: goto Lf;
                case 2: goto Lf;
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
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS10S0002000_38.<init>(int, int, int):void");
    }
}
