package kotlin.jvm.internal;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.CancellationSignal;
import com.GlobalProxyLancet;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public class ALambdaS7S2500000_10 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S2500000_10 aLambdaS7S2500000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query((ContentResolver) aLambdaS7S2500000_10.l5, (Uri) aLambdaS7S2500000_10.l6, (String[]) aLambdaS7S2500000_10.l3, aLambdaS7S2500000_10.s0, (String[]) aLambdaS7S2500000_10.l4, aLambdaS7S2500000_10.s1, (CancellationSignal) aLambdaS7S2500000_10.l2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S2500000_10 aLambdaS7S2500000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query((ContentResolver) aLambdaS7S2500000_10.l5, (Uri) aLambdaS7S2500000_10.l6, (String[]) aLambdaS7S2500000_10.l3, aLambdaS7S2500000_10.s0, (String[]) aLambdaS7S2500000_10.l4, aLambdaS7S2500000_10.s1, (CancellationSignal) aLambdaS7S2500000_10.l2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S2500000_10(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal, int i) {
        super(0);
        this.$t = i;
        this.l5 = contentResolver;
        this.l6 = uri;
        this.l3 = strArr;
        this.s0 = str;
        this.l4 = strArr2;
        this.s1 = str2;
        this.l2 = cancellationSignal;
    }
}
