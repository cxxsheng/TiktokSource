package kotlin.jvm.internal;

import X.C1C46;
import X.C2228511C3y;
import com.bytedance.bdp.appbase.network.download.BdpDownloadModule;
import com.bytedance.bdp.appbase.network.upload.BdpUploadModule;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes43.dex */
public class ALambdaS189S0101000_47 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS189S0101000_47 aLambdaS189S0101000_47) {
        ((SearchSynthesisBulletActivity) aLambdaS189S0101000_47.l0).k5(aLambdaS189S0101000_47.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS189S0101000_47 aLambdaS189S0101000_47) {
        ((SearchSynthesisBulletActivity) aLambdaS189S0101000_47.l0).k5(aLambdaS189S0101000_47.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS189S0101000_47 aLambdaS189S0101000_47) {
        try {
            ((C1C46) aLambdaS189S0101000_47.l0).LIZIZ();
            BdpDownloadModule.LIZ.remove(Integer.valueOf(aLambdaS189S0101000_47.i1));
            return Unit.INSTANCE;
        } catch (Throwable th) {
            BdpDownloadModule.LIZ.remove(Integer.valueOf(aLambdaS189S0101000_47.i1));
            throw th;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS189S0101000_47 aLambdaS189S0101000_47) {
        try {
            ((C2228511C3y) aLambdaS189S0101000_47.l0).LIZ();
            BdpUploadModule.LIZ.remove(Integer.valueOf(aLambdaS189S0101000_47.i1));
            return Unit.INSTANCE;
        } catch (Throwable th) {
            BdpUploadModule.LIZ.remove(Integer.valueOf(aLambdaS189S0101000_47.i1));
            throw th;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS189S0101000_47(C2228511C3y c2228511C3y, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = c2228511C3y;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS189S0101000_47(C1C46 c1c46, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = c1c46;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS189S0101000_47(SearchSynthesisBulletActivity searchSynthesisBulletActivity, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = searchSynthesisBulletActivity;
        this.i1 = i;
    }
}
