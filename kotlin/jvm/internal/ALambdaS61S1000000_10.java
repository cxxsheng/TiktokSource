package kotlin.jvm.internal;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.client.Header;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.search.privacy.PrivacySearchManager;
import java.io.File;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes3.dex */
public class ALambdaS61S1000000_10 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS61S1000000_10(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS61S1000000_10 aLambdaS61S1000000_10, Object obj) {
        Header it = (Header) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(StringsKt__StringsJVMKt.equals(it.getName(), aLambdaS61S1000000_10.s0, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS61S1000000_10 aLambdaS61S1000000_10, Object obj) {
        return Boolean.valueOf(((File) obj).getName().equals(aLambdaS61S1000000_10.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS61S1000000_10 aLambdaS61S1000000_10, Object obj) {
        return Boolean.valueOf(((File) obj).getName().equals(aLambdaS61S1000000_10.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS61S1000000_10 aLambdaS61S1000000_10, Object obj) {
        Lazy lazy = PrivacySearchManager.LIZ;
        ((Keva) PrivacySearchManager.LIZ.getValue()).storeString("privacy_search_state", aLambdaS61S1000000_10.s0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchPrivacySearchState success, state = ");
        sb.append(aLambdaS61S1000000_10.s0);
        CrashlyticsWrapper.log("PrivacySearchManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }
}
