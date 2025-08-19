package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.services.composer.common.CallbackDsl;
import com.ss.android.ugc.aweme.services.composer.edit.AlbumCallbackDsl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes50.dex */
public class ALambdaS35S2000000_53 extends Lambda implements Function1 {
    public final int $t;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS35S2000000_53 aLambdaS35S2000000_53, Object obj) {
        AlbumCallbackDsl albumCallback = (AlbumCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(albumCallback, "$this$albumCallback");
        albumCallback.onBundleTransient(new ALambdaS23S2000000_16(aLambdaS35S2000000_53.s0, aLambdaS35S2000000_53.s1, 11));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS35S2000000_53 aLambdaS35S2000000_53, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.albumCallback(new ALambdaS35S2000000_53(aLambdaS35S2000000_53.s0, aLambdaS35S2000000_53.s1, 0));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S2000000_53(String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
    }
}
