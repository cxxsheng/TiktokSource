package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.services.composer.feature.ComponentLoadMode;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCameraDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCameraFeatureDSL;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes33.dex */
public class ALambdaS5S2001000_38 extends Lambda implements Function1 {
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S2001000_38 aLambdaS5S2001000_38, Object obj) {
        PageCameraDSL camera = (PageCameraDSL) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.setComponentLoadMode(ComponentLoadMode.INCREASE);
        camera.basic(AFLambdaS396S0000000_38.get$arr$(256));
        camera.feature(new ALambdaS5S2001000_38(aLambdaS5S2001000_38.i2, aLambdaS5S2001000_38.s1, aLambdaS5S2001000_38.s0, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S2001000_38 aLambdaS5S2001000_38, Object obj) {
        PageCameraFeatureDSL feature = (PageCameraFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.music(AFLambdaS396S0000000_38.get$arr$(257));
        feature.album(AFLambdaS396S0000000_38.get$arr$(258));
        feature.effect(new ALambdaS3S2001000_16(aLambdaS5S2001000_38.i2, aLambdaS5S2001000_38.s1, aLambdaS5S2001000_38.s0, 0));
        feature.beauty(AFLambdaS396S0000000_38.get$arr$(259));
        feature.filter(AFLambdaS396S0000000_38.get$arr$(260));
        feature.speed(AFLambdaS396S0000000_38.get$arr$(261));
        feature.countDown(AFLambdaS396S0000000_38.get$arr$(262));
        feature.advanceSettings(AFLambdaS396S0000000_38.get$arr$(263));
        feature.scan(AFLambdaS396S0000000_38.get$arr$(264));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S2001000_38(int i, String str, String str2, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.s1 = str;
        this.s0 = str2;
    }
}
