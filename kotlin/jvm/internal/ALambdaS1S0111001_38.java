package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfigDSL;
import com.ss.android.ugc.aweme.services.composer.feature.album.BasicAlbumDSL;
import com.ss.android.ugc.aweme.services.composer.feature.album.BasicAlbumSelectControlDSL;
import com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbumDSL;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS45S0010000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class ALambdaS1S0111001_38 extends Lambda implements Function1 {
    public final int $t;
    public float f3;
    public int i2;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0111001_38 aLambdaS1S0111001_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        final int i = aLambdaS1S0111001_38.i2;
        final float f = aLambdaS1S0111001_38.f3;
        final Float f2 = (Float) aLambdaS1S0111001_38.l0;
        final boolean z = aLambdaS1S0111001_38.z1;
        basic.selectControl(new Function1<BasicAlbumSelectControlDSL, Unit>() { // from class: com.ss.android.ugc.aweme.poi.utils.CommentUploadUtils$getCreation$1$3$1$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BasicAlbumSelectControlDSL basicAlbumSelectControlDSL) {
                Integer numValueOf;
                BasicAlbumSelectControlDSL selectControl = basicAlbumSelectControlDSL;
                Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
                selectControl.mediaSource(new ALambdaS45S0010000_38(z, 4));
                selectControl.setMinCount(1);
                selectControl.setMaxCount(Integer.valueOf(i));
                selectControl.setMinPhotoCount(0);
                selectControl.setMaxPhotoCount(Integer.valueOf(i - 1));
                selectControl.setMinVideoCount(0);
                selectControl.setMaxVideoCount(1);
                selectControl.setMaxVideoDuration(Integer.valueOf((int) f));
                Float f3 = f2;
                if (f3 != null) {
                    numValueOf = Integer.valueOf((int) f3.floatValue());
                } else {
                    numValueOf = null;
                }
                selectControl.setMinVideoDuration(numValueOf);
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0111001_38 aLambdaS1S0111001_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(new ALambdaS1S0111001_38(aLambdaS1S0111001_38.i2, aLambdaS1S0111001_38.f3, (Float) aLambdaS1S0111001_38.l0, aLambdaS1S0111001_38.z1, 0));
        album.feature(AFLambdaS396S0000000_38.get$arr$(386));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S0111001_38 aLambdaS1S0111001_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(new ALambdaS1S0111001_38(aLambdaS1S0111001_38.i2, aLambdaS1S0111001_38.f3, (Float) aLambdaS1S0111001_38.l0, aLambdaS1S0111001_38.z1, 1));
        featureConfig.camera(new ALambdaS3S0110001_38((Float) aLambdaS1S0111001_38.l0, aLambdaS1S0111001_38.f3, aLambdaS1S0111001_38.z1, 1));
        featureConfig.editor(AFLambdaS396S0000000_38.get$arr$(414));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0111001_38(int i, float f, Float f2, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.f3 = f;
        this.l0 = f2;
        this.z1 = z;
    }
}
