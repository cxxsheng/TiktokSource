package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticAlbumChosenImpl$processImageTemplate$1;
import com.ss.android.ugc.aweme.social.creationrouter.InfiniMvDataRouter$processImageTemplate$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes32.dex */
public class ALambdaS68S0010000_37 extends Lambda implements Function0 {
    public final int $t;
    public boolean z0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS68S0010000_37 aLambdaS68S0010000_37) {
        if (aLambdaS68S0010000_37.z0) {
            PixelPlasticAlbumChosenImpl$processImageTemplate$1.invokeSuspend$addAigc();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS68S0010000_37 aLambdaS68S0010000_37) {
        if (aLambdaS68S0010000_37.z0) {
            InfiniMvDataRouter$processImageTemplate$1.invokeSuspend$addAigc();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0010000_37(boolean z, int i) {
        super(0);
        this.$t = i;
        this.z0 = z;
    }
}
