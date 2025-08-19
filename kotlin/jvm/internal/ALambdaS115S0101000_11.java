package kotlin.jvm.internal;

import X.C474190Ibu;
import X.C491370J8q;
import X.RunnableC474200Ibv;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.titlemenu.view.contact.ContactListAdapter;
import com.tt.miniapphost.util.JsonBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public class ALambdaS115S0101000_11 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS115S0101000_11 aLambdaS115S0101000_11, Object obj) {
        ((C491370J8q) aLambdaS115S0101000_11.l0).d.invoke(Integer.valueOf(aLambdaS115S0101000_11.i1), Boolean.valueOf(((Boolean) obj).booleanValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS115S0101000_11 aLambdaS115S0101000_11, Object obj) {
        ((ContactListAdapter) aLambdaS115S0101000_11.l0).selectContactListener.invoke(Integer.valueOf(aLambdaS115S0101000_11.i1), Boolean.valueOf(((Boolean) obj).booleanValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS115S0101000_11 aLambdaS115S0101000_11, Object obj) {
        String value = (String) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        JsonBuilder jsonBuilder = new JsonBuilder();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportLog:");
        sb.append(value);
        jsonBuilder.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, StringBuilderCache.release(sb));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonBuilder.build());
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JsonBuilder()\n          …      .build().toString()");
        C474190Ibu c474190Ibu = (C474190Ibu) aLambdaS115S0101000_11.l0;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("javascript:invokeHandler(");
        sb2.append(aLambdaS115S0101000_11.i1);
        sb2.append(", ");
        sb2.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        sb2.append(')');
        TimonTransmit.android_view_View_post(c474190Ibu.LIZIZ, new RunnableC474200Ibv(c474190Ibu, StringBuilderCache.release(sb2)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS115S0101000_11(C474190Ibu c474190Ibu, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c474190Ibu;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS115S0101000_11(ContactListAdapter contactListAdapter, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = contactListAdapter;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS115S0101000_11(C491370J8q c491370J8q, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c491370J8q;
        this.i1 = i;
    }
}
