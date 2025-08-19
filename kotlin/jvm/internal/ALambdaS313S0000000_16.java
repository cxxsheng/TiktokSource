package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.services.composer.feature.album.features.FeatureAlbum;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public class ALambdaS313S0000000_16 extends Lambda implements Function0 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS313S0000000_16(int i) {
        super(0);
        this.$t = i;
    }

    public static final Object invoke$0(ALambdaS313S0000000_16 aLambdaS313S0000000_16) {
        return new FeatureAlbum(null, null, null, null, null, false, false, null, false, false, null, null, null, null, null, null, null, null, null);
    }

    public static final Object invoke$1(ALambdaS313S0000000_16 aLambdaS313S0000000_16) {
        return new FeatureAlbum(null, null, null, null, null, false, false, null, false, false, null, null, null, null, null, null, null, null, null);
    }
}
