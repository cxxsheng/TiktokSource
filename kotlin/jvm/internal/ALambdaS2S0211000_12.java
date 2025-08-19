package kotlin.jvm.internal;

import X.C0LF9;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.edit.EditorInstanceDSL;
import com.ss.android.ugc.aweme.services.external.RecordConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS2S0211000_12 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0211000_12 aLambdaS2S0211000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.ecommerceIMService().startECommerceIMRecordActivity((Fragment) aLambdaS2S0211000_12.l1, (Activity) aLambdaS2S0211000_12.l0, new RecordConfig(aLambdaS2S0211000_12.i3, aLambdaS2S0211000_12.z2, false), 2200);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0211000_12 aLambdaS2S0211000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS896S0100000_12((C0LF9) aLambdaS2S0211000_12.l0, 618));
        ShareDataWrapService wrap = (ShareDataWrapService) aLambdaS2S0211000_12.l1;
        int i = aLambdaS2S0211000_12.i3;
        boolean z = aLambdaS2S0211000_12.z2;
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        instance.stickers(new ALambdaS5S0111000_12(z, i, wrap, 2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0211000_12(Fragment fragment, Activity activity, int i, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = fragment;
        this.l0 = activity;
        this.i3 = i;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0211000_12(ShareDataWrapService shareDataWrapService, int i, boolean z, C0LF9 c0lf9, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = shareDataWrapService;
        this.i3 = i;
        this.z2 = z;
        this.l0 = c0lf9;
    }
}
