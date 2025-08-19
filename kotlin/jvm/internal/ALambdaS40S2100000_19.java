package kotlin.jvm.internal;

import X.C0V19;
import X.C1629430sOY;
import X.C784920Ujv;
import X.C786620Umf;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import io.reactivex.Maybe;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes13.dex */
public class ALambdaS40S2100000_19 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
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
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS40S2100000_19 aLambdaS40S2100000_19, Object obj) {
        C784920Ujv error = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(error, "$this$error");
        error.LIZ = aLambdaS40S2100000_19.s1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load ");
        sb.append(aLambdaS40S2100000_19.s0);
        sb.append(" on error.");
        error.LIZIZ = StringBuilderCache.release(sb);
        error.LIZJ = (Throwable) aLambdaS40S2100000_19.l2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS40S2100000_19 aLambdaS40S2100000_19, Object obj) {
        C784920Ujv error = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(error, "$this$error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load error ");
        sb.append(aLambdaS40S2100000_19.s1);
        sb.append(" = ");
        sb.append(aLambdaS40S2100000_19.s0);
        error.LIZIZ = StringBuilderCache.release(sb);
        error.LIZJ = (Throwable) aLambdaS40S2100000_19.l2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS40S2100000_19 aLambdaS40S2100000_19, Object obj) {
        C0V19 it = (C0V19) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.error == 0) {
            return NetworkHelper.LJIIJ((BaseAccountFlowFragment) aLambdaS40S2100000_19.l2, aLambdaS40S2100000_19.s0, aLambdaS40S2100000_19.s1, true);
        }
        C1629430sOY c1629430sOYLJIIIIZZ = Maybe.LJIIIIZZ(new NetworkException(-1, "no data", Scene.LOGIN, ((BaseAccountFlowFragment) aLambdaS40S2100000_19.l2).EV(), null, null));
        Intrinsics.checkNotNull(c1629430sOYLJIIIIZZ);
        return c1629430sOYLJIIIIZZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS40S2100000_19 aLambdaS40S2100000_19, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.booleanValue()) {
            return NetworkHelper.LJIIJ((BaseAccountFlowFragment) aLambdaS40S2100000_19.l2, aLambdaS40S2100000_19.s0, aLambdaS40S2100000_19.s1, true);
        }
        C1629430sOY c1629430sOYLJIIIIZZ = Maybe.LJIIIIZZ(new NetworkException(-1, "no data", Scene.LOGIN, ((BaseAccountFlowFragment) aLambdaS40S2100000_19.l2).EV(), null, null));
        Intrinsics.checkNotNull(c1629430sOYLJIIIIZZ);
        return c1629430sOYLJIIIIZZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS40S2100000_19 aLambdaS40S2100000_19, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        byte[] ninePatchChunk = bitmap.getNinePatchChunk();
        if (ninePatchChunk != null && NinePatch.isNinePatchChunk(ninePatchChunk)) {
            NinePatchDrawable ninePatchDrawable = new NinePatchDrawable(((Context) aLambdaS40S2100000_19.l2).getResources(), new NinePatch(bitmap, ninePatchChunk));
            Pair<String, ? extends Drawable> pair = C786620Umf.LIZ;
            C786620Umf.LIZIZ = aLambdaS40S2100000_19.s0;
            C786620Umf.LIZ = new Pair<>(aLambdaS40S2100000_19.s1, ninePatchDrawable);
            return ninePatchDrawable;
        }
        ALog.i("gold_entrance", "TipsNineHelper bitmap is not ninePatch");
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S2100000_19(String str, String str2, Throwable th, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S2100000_19(BaseAccountFlowFragment baseAccountFlowFragment, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = baseAccountFlowFragment;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S2100000_19(Context context, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = context;
        this.s0 = str;
        this.s1 = str2;
    }
}
