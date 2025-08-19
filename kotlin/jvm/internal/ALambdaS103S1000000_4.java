package kotlin.jvm.internal;

import X.C2268221DjV;
import android.app.Application;
import android.content.Context;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import java.util.LinkedHashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes45.dex */
public class ALambdaS103S1000000_4 extends Lambda implements Function0 {
    public final int $t;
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
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS103S1000000_4 aLambdaS103S1000000_4) {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("scene_info", aLambdaS103S1000000_4.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS103S1000000_4 aLambdaS103S1000000_4) {
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), aLambdaS103S1000000_4.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS103S1000000_4 aLambdaS103S1000000_4) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = aLambdaS103S1000000_4.s0;
        if (str != null) {
            linkedHashMap.put("pause_content", str);
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS103S1000000_4 aLambdaS103S1000000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFeature: name=");
        sb.append(aLambdaS103S1000000_4.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS103S1000000_4 aLambdaS103S1000000_4) {
        Context context = AppContextManager.INSTANCE.getApplicationContext();
        String text = aLambdaS103S1000000_4.s0;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        DuxToast.showText(context, text);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS103S1000000_4 aLambdaS103S1000000_4) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resourceFile:");
        sb.append(aLambdaS103S1000000_4.s0);
        sb.append(" 入参不合法!");
        return CreativeStyleToastFactory.LIZJ(applicationLIZIZ, StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS103S1000000_4 aLambdaS103S1000000_4) {
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), aLambdaS103S1000000_4.s0).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS103S1000000_4 aLambdaS103S1000000_4) {
        DmtToast.makeNeutralToast(AppMonitor.INSTANCE.getCurrentActivity(), aLambdaS103S1000000_4.s0).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS103S1000000_4 aLambdaS103S1000000_4) {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("wechatTask:");
        sb.append(aLambdaS103S1000000_4.s0);
        DuxToast.showText(applicationContext, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS103S1000000_4(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
