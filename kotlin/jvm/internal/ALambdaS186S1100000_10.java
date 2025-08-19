package kotlin.jvm.internal;

import android.content.Context;
import android.util.Base64;
import android.webkit.CookieManager;
import com.bytedance.ies.ugc.aweme.hunter.background_js.helper.SecureHelper;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.security.Signature;
import java.security.SignatureException;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes3.dex */
public class ALambdaS186S1100000_10 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS186S1100000_10 aLambdaS186S1100000_10) {
        return ((CookieManager) aLambdaS186S1100000_10.l1).getCookie(aLambdaS186S1100000_10.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS186S1100000_10 aLambdaS186S1100000_10) {
        return KevaSpAopHook.getSharedPreferences((Context) aLambdaS186S1100000_10.l1, aLambdaS186S1100000_10.s0, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS186S1100000_10 aLambdaS186S1100000_10) throws SignatureException {
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS186S1100000_10.l1;
        Lazy lazy = SecureHelper.LIZ;
        String fileContent = aLambdaS186S1100000_10.s0;
        Intrinsics.checkNotNullParameter(fileContent, "fileContent");
        List listLines = StringsKt__StringsKt.lines(fileContent);
        boolean zVerify = false;
        if (listLines.size() > 1) {
            String str = (String) CollectionsKt___CollectionsKt.first(listLines);
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.drop(listLines, 1), "\n", null, null, 0, null, null, 62, null);
            Lazy lazy2 = SecureHelper.LIZ;
            Signature signature = (Signature) lazy2.getValue();
            byte[] bytes = strJoinToString$default.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            signature.update(bytes);
            zVerify = ((Signature) lazy2.getValue()).verify(Base64.decode(str, 0));
        }
        booleanRef.element = zVerify;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS186S1100000_10(Context context, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS186S1100000_10(Ref.BooleanRef booleanRef, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = booleanRef;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS186S1100000_10(CookieManager cookieManager, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = cookieManager;
        this.s0 = str;
    }
}
