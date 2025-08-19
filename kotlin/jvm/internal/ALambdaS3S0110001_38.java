package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.services.composer.feature.ComponentLoadMode;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCameraBasicDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCameraDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.basic.BasicCameraPosition;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes33.dex */
public class ALambdaS3S0110001_38 extends Lambda implements Function1 {
    public final int $t;
    public float f2;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S0110001_38 aLambdaS3S0110001_38, Object obj) {
        PageCameraBasicDSL basic = (PageCameraBasicDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.mediaType(new ALambdaS45S0010000_38(aLambdaS3S0110001_38.z1, 5));
        basic.setPosition(BasicCameraPosition.BasicCameraBack);
        basic.setMinDuration((Float) aLambdaS3S0110001_38.l0);
        basic.setMaxDuration(Float.valueOf(aLambdaS3S0110001_38.f2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S0110001_38 aLambdaS3S0110001_38, Object obj) {
        PageCameraDSL camera = (PageCameraDSL) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.setComponentLoadMode(ComponentLoadMode.INCREASE);
        camera.basic(new ALambdaS3S0110001_38((Float) aLambdaS3S0110001_38.l0, aLambdaS3S0110001_38.f2, aLambdaS3S0110001_38.z1, 0));
        camera.feature(AFLambdaS396S0000000_38.get$arr$(393));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0110001_38(Float f, float f2, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = f;
        this.f2 = f2;
        this.z1 = z;
    }
}
