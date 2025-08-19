package kotlin.jvm.internal;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.CancellationSignal;
import com.GlobalProxyLancet;
import com.bytedance.bpea.entry.api.content.provider.ContentResolverTranslateEntry;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public class ALambdaS11S2400000_10 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S2400000_10 aLambdaS11S2400000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query((ContentResolver) aLambdaS11S2400000_10.l4, (Uri) aLambdaS11S2400000_10.l5, (String[]) aLambdaS11S2400000_10.l2, aLambdaS11S2400000_10.s0, (String[]) aLambdaS11S2400000_10.l3, aLambdaS11S2400000_10.s1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S2400000_10 aLambdaS11S2400000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query(((ContentResolverTranslateEntry.Companion.InnerContentResolver) aLambdaS11S2400000_10.l5).getContentResolver(), ((ContentResolverTranslateEntry.Companion.InnerContentResolver) aLambdaS11S2400000_10.l5).getUri(), (String[]) aLambdaS11S2400000_10.l3, aLambdaS11S2400000_10.s0, (String[]) aLambdaS11S2400000_10.l4, aLambdaS11S2400000_10.s1, (CancellationSignal) aLambdaS11S2400000_10.l2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S2400000_10(ContentResolverTranslateEntry.Companion.InnerContentResolver innerContentResolver, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal, int i) {
        super(0);
        this.$t = i;
        this.l5 = innerContentResolver;
        this.l3 = strArr;
        this.s0 = str;
        this.l4 = strArr2;
        this.s1 = str2;
        this.l2 = cancellationSignal;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S2400000_10(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, int i) {
        super(0);
        this.$t = i;
        this.l4 = contentResolver;
        this.l5 = uri;
        this.l2 = strArr;
        this.s0 = str;
        this.l3 = strArr2;
        this.s1 = str2;
    }
}
