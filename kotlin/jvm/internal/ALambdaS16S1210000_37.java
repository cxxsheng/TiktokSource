package kotlin.jvm.internal;

import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes32.dex */
public class ALambdaS16S1210000_37 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS16S1210000_37 aLambdaS16S1210000_37, Object obj) {
        RequestListener withEach = (RequestListener) obj;
        Intrinsics.checkNotNullParameter(withEach, "$this$withEach");
        withEach.onRequestFailure((ImageRequest) aLambdaS16S1210000_37.l1, aLambdaS16S1210000_37.s0, (Throwable) aLambdaS16S1210000_37.l2, aLambdaS16S1210000_37.z3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS16S1210000_37 aLambdaS16S1210000_37, Object obj) {
        RequestListener withEach = (RequestListener) obj;
        Intrinsics.checkNotNullParameter(withEach, "$this$withEach");
        withEach.onRequestStart((ImageRequest) aLambdaS16S1210000_37.l2, aLambdaS16S1210000_37.l1, aLambdaS16S1210000_37.s0, aLambdaS16S1210000_37.z3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S1210000_37(ImageRequest imageRequest, String str, Throwable th, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = imageRequest;
        this.s0 = str;
        this.l2 = th;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S1210000_37(ImageRequest imageRequest, Object obj, String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l2 = imageRequest;
        this.l1 = obj;
        this.s0 = str;
        this.z3 = z;
    }
}
