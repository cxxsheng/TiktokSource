package kotlin.jvm.internal;

import android.graphics.Bitmap;
import android.webkit.ValueCallback;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.util.PictureService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes4.dex */
public class ALambdaS2S0300001_11 extends Lambda implements Function0 {
    public final int $t;
    public float f3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0300001_11 aLambdaS2S0300001_11) {
        ((ValueCallback) aLambdaS2S0300001_11.l0).onReceiveValue(((PictureService) aLambdaS2S0300001_11.l2).getPageSnapshotByPixelCopy((AppbrandSinglePage) aLambdaS2S0300001_11.l1, aLambdaS2S0300001_11.f3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0300001_11 aLambdaS2S0300001_11) {
        ((ValueCallback) aLambdaS2S0300001_11.l0).onReceiveValue(((PictureService) aLambdaS2S0300001_11.l2).getPageSnapshot((AppbrandSinglePage) aLambdaS2S0300001_11.l1, aLambdaS2S0300001_11.f3));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S0300001_11(ValueCallback valueCallback, ValueCallback<Bitmap> valueCallback2, PictureService pictureService, AppbrandSinglePage appbrandSinglePage, float f) {
        super(0);
        this.$t = f;
        this.l0 = valueCallback;
        this.l2 = valueCallback2;
        this.l1 = pictureService;
        this.f3 = appbrandSinglePage;
    }
}
