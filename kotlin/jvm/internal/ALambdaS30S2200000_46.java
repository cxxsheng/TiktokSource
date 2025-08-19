package kotlin.jvm.internal;

import X.C1791600wc7;
import X.C1AUM;
import X.C1BUJ;
import X.InterfaceC1790950wb4;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.interaction.clonex.compose.CloneXSchemaProxyActivity;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes42.dex */
public class ALambdaS30S2200000_46 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS30S2200000_46 aLambdaS30S2200000_46, Object obj) {
        C1791600wc7 it = (C1791600wc7) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bubble verify result:");
        sb.append(it);
        sb.append(".\ttabId:");
        sb.append(aLambdaS30S2200000_46.s1);
        sb.append("\tcomponentId:");
        sb.append(aLambdaS30S2200000_46.s0);
        c1buj.LIZLLL("Bubble", StringBuilderCache.release(sb));
        ((Function2) aLambdaS30S2200000_46.l2).invoke(it, (InterfaceC1790950wb4) aLambdaS30S2200000_46.l3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS30S2200000_46 aLambdaS30S2200000_46, Object obj) {
        C1791600wc7 it = (C1791600wc7) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bubble verify result:");
        sb.append(it);
        sb.append(".\ttabId:");
        sb.append(aLambdaS30S2200000_46.s1);
        sb.append("\tcomponentId:");
        sb.append(aLambdaS30S2200000_46.s0);
        c1buj.LIZLLL("Bubble", StringBuilderCache.release(sb));
        ((Function2) aLambdaS30S2200000_46.l2).invoke(it, (InterfaceC1790950wb4) aLambdaS30S2200000_46.l3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS30S2200000_46 aLambdaS30S2200000_46, Object obj) {
        List list = (List) obj;
        if (list != null && !list.isEmpty()) {
            C1AUM c1aum = C1AUM.LIZIZ;
            CloneXSchemaProxyActivity cloneXSchemaProxyActivity = (CloneXSchemaProxyActivity) aLambdaS30S2200000_46.l3;
            User user = (User) aLambdaS30S2200000_46.l2;
            Intrinsics.checkNotNull(user);
            c1aum.LJ(cloneXSchemaProxyActivity, aLambdaS30S2200000_46.s0, "feed_anchor", aLambdaS30S2200000_46.s1, user, null, ((CloneXSchemaProxyActivity) aLambdaS30S2200000_46.l3).e);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((CloneXSchemaProxyActivity) aLambdaS30S2200000_46.l3, "合拍需要至少 1 位朋友", 1));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S2200000_46(CloneXSchemaProxyActivity cloneXSchemaProxyActivity, User user, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l3 = cloneXSchemaProxyActivity;
        this.l2 = user;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS30S2200000_46(String str, String str2, String str3, Function2<? super C1791600wc7, ? super InterfaceC1790950wb4, Unit> function2, InterfaceC1790950wb4 interfaceC1790950wb4) {
        super(1);
        this.$t = interfaceC1790950wb4;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = str3;
        this.l3 = function2;
    }
}
