package kotlin.jvm.internal;

import X.C1250440iXH;
import X.C1257690iiy;
import android.app.Activity;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.PageContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.bpea.hybrid.BasePageContextProvider;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.bytex.async.stack.StackPrinter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public class AFLambdaS440S0000000_27 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(8);
    public final int $t;

    public static AFLambdaS440S0000000_27 get$arr$(int i) {
        AFLambdaS440S0000000_27 aFLambdaS440S0000000_27 = (AFLambdaS440S0000000_27) arr$.get(i);
        if (aFLambdaS440S0000000_27 != null) {
            return aFLambdaS440S0000000_27;
        }
        arr$.compareAndSet(i, null, new AFLambdaS440S0000000_27(i));
        return (AFLambdaS440S0000000_27) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS440S0000000_27(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS440S0000000_27 aFLambdaS440S0000000_27, Object obj, Object obj2) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS440S0000000_27 aFLambdaS440S0000000_27, Object obj, Object obj2) throws BPEAException {
        throw new BPEAException(((Number) obj).intValue(), (String) obj2);
    }

    public static final Object invoke$1(AFLambdaS440S0000000_27 aFLambdaS440S0000000_27, Object obj, Object obj2) {
        if (obj == null) {
            throw new RuntimeException();
        }
        return obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS440S0000000_27 aFLambdaS440S0000000_27, Object obj, Object obj2) {
        return Integer.valueOf(((int) ((C1257690iiy) obj2).LJI) - ((int) ((C1257690iiy) obj).LJI));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS440S0000000_27 aFLambdaS440S0000000_27, Object obj, Object obj2) {
        BasePageContextProvider basePageContextProvider;
        if (((PageContext.Type) obj) == PageContext.Type.WebView) {
            basePageContextProvider = WebViewPageContextProvider.INSTANCE;
        } else {
            basePageContextProvider = C1250440iXH.LIZJ;
        }
        return basePageContextProvider.getAndAddPageContainer(obj2).LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS440S0000000_27 aFLambdaS440S0000000_27, Object obj, Object any) {
        BasePageContextProvider basePageContextProvider;
        PageContext.Type type = (PageContext.Type) obj;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(any, "any");
        if (type == PageContext.Type.WebView) {
            basePageContextProvider = WebViewPageContextProvider.INSTANCE;
        } else {
            basePageContextProvider = C1250440iXH.LIZJ;
        }
        return basePageContextProvider.getAndAddPageContainer(any).LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS440S0000000_27 aFLambdaS440S0000000_27, Object obj, Object obj2) {
        Activity activity = (Activity) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(activity, "activity");
        return LegoExecutor.INSTANCE.workExecutor(false).submit(new Runnable() { // from class: X.0iE0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C432401fT.LIZ("transition_comment");
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS440S0000000_27 aFLambdaS440S0000000_27, Object obj, Object obj2) {
        String className = (String) obj;
        String methodName = (String) obj2;
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        StringBuilder sb = StringBuilderCache.get();
        String strSubstring = className.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) className, '/', 0, false, 6, (Object) null) + 1, className.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        sb.append('_');
        sb.append(methodName);
        sb.append("_Detected");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("com.bytedance.helios.sdk.detector.OneshotActionDetector.");
        sb2.append(strRelease);
        sb2.append("(OneshotActionDetector.kt:0)");
        return StackPrinter.getFullStack(StringBuilderCache.release(sb2));
    }
}
