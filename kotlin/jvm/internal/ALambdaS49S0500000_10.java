package kotlin.jvm.internal;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import com.GlobalProxyLancet;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public class ALambdaS49S0500000_10 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS49S0500000_10 aLambdaS49S0500000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query((ContentResolver) aLambdaS49S0500000_10.l3, (Uri) aLambdaS49S0500000_10.l4, (String[]) aLambdaS49S0500000_10.l1, (Bundle) aLambdaS49S0500000_10.l2, (CancellationSignal) aLambdaS49S0500000_10.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS49S0500000_10 aLambdaS49S0500000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query((ContentResolver) aLambdaS49S0500000_10.l3, (Uri) aLambdaS49S0500000_10.l4, (String[]) aLambdaS49S0500000_10.l1, (Bundle) aLambdaS49S0500000_10.l2, (CancellationSignal) aLambdaS49S0500000_10.l0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS49S0500000_10(ContentResolver contentResolver, Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal, int i) {
        super(0);
        this.$t = i;
        this.l3 = contentResolver;
        this.l4 = uri;
        this.l1 = strArr;
        this.l2 = bundle;
        this.l0 = cancellationSignal;
    }
}
