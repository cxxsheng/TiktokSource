package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.MainShootBizData;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerDslFunctionsKt;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraTab;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public class ALambdaS308S0000000_12 extends Lambda implements Function0 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS308S0000000_12(int i) {
        super(0);
        this.$t = i;
    }

    public static final Object invoke$0(ALambdaS308S0000000_12 aLambdaS308S0000000_12) {
        return new BizDataCompat();
    }

    public static final Object invoke$1(ALambdaS308S0000000_12 aLambdaS308S0000000_12) {
        return new BizDataCompat();
    }

    public static final Object invoke$2(ALambdaS308S0000000_12 aLambdaS308S0000000_12) {
        return new MainShootBizData();
    }

    public static final Object invoke$3(ALambdaS308S0000000_12 aLambdaS308S0000000_12) {
        return EditComposerDslFunctionsKt.music(AFLambdaS365S0000000_12.get$arr$(760));
    }

    public static final Object invoke$4(ALambdaS308S0000000_12 aLambdaS308S0000000_12) {
        return new FeatureCameraTab(null, new ArrayList(), new LinkedHashMap());
    }

    public static final Object invoke$5(ALambdaS308S0000000_12 aLambdaS308S0000000_12) {
        return new FeatureCameraTab(null, new ArrayList(), new LinkedHashMap());
    }
}
