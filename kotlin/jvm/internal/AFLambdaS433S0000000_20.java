package kotlin.jvm.internal;

import X.C0MRZ;
import X.C0X0I;
import X.C0X0K;
import X.C0X6T;
import X.C844080Wx9;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.ultra.danmaku.monitor.IDanmakuLog;
import com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timonbase.TimonTokenStack;
import com.ss.android.ad.splash.core.ui.compliance.button.BlingDrawable;
import com.ss.android.ad.splash.core.ui.compliance.button.normal.AbsBlingAdButton;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes14.dex */
public class AFLambdaS433S0000000_20 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(18);
    public final int $t;

    public static AFLambdaS433S0000000_20 get$arr$(int i) {
        AFLambdaS433S0000000_20 aFLambdaS433S0000000_20 = (AFLambdaS433S0000000_20) arr$.get(i);
        if (aFLambdaS433S0000000_20 != null) {
            return aFLambdaS433S0000000_20;
        }
        arr$.compareAndSet(i, null, new AFLambdaS433S0000000_20(i));
        return (AFLambdaS433S0000000_20) arr$.get(i);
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
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS433S0000000_20(int i) {
        super(2);
        this.$t = i;
    }

    public static final Object invoke$3(AFLambdaS433S0000000_20 aFLambdaS433S0000000_20, Object obj, Object obj2) {
        if (obj == null) {
            throw new RuntimeException();
        }
        return obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS433S0000000_20 aFLambdaS433S0000000_20, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((C0X6T) obj, "<anonymous parameter 0>");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS433S0000000_20 aFLambdaS433S0000000_20, Object obj, Object obj2) {
        Throwable throwable = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((CoroutineContext) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        C844080Wx9.LIZIZ("ClassroomFeedbackViewModel", ExceptionsKt__ExceptionsKt.stackTraceToString(throwable));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS433S0000000_20 aFLambdaS433S0000000_20, Object obj, Object obj2) {
        Throwable throwable = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((CoroutineContext) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        C844080Wx9.LIZIZ("ClassroomFeedbackViewModel", ExceptionsKt__ExceptionsKt.stackTraceToString(throwable));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS433S0000000_20 aFLambdaS433S0000000_20, Object obj, Object obj2) {
        boolean z;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((C0X6T) obj, "<anonymous parameter 0>");
        if (iIntValue == 5) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS433S0000000_20 aFLambdaS433S0000000_20, Object obj, Object obj2) {
        boolean z;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((C0X6T) obj, "<anonymous parameter 0>");
        if (iIntValue == 5) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS433S0000000_20 aFLambdaS433S0000000_20, Object obj, Object obj2) {
        ((Number) obj).intValue();
        View child = (View) obj2;
        Intrinsics.checkNotNullParameter(child, "child");
        child.setImportantForAccessibility(4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS433S0000000_20 aFLambdaS433S0000000_20, Object obj, Object obj2) {
        List first = (List) obj;
        List second = (List) obj2;
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(first);
        arrayList.addAll(second);
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS433S0000000_20 aFLambdaS433S0000000_20, Object obj, Object obj2) {
        return Integer.valueOf(((C0X0I) obj2).LIZJ() - ((C0X0I) obj).LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS433S0000000_20 aFLambdaS433S0000000_20, Object obj, Object obj2) {
        return Integer.valueOf(((C0X0K) obj2).LIZJ() - ((C0X0K) obj).LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS433S0000000_20 aFLambdaS433S0000000_20, Object obj, Object obj2) {
        Throwable throwable = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((CoroutineContext) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        C844080Wx9.LIZIZ("ClassroomFeedbackViewModel", ExceptionsKt__ExceptionsKt.stackTraceToString(throwable));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS433S0000000_20 aFLambdaS433S0000000_20, Object obj, Object obj2) {
        String str = (String) obj;
        Function0 function0 = (Function0) obj2;
        try {
            TimonTokenStack.push(str);
            return function0.invoke();
        } finally {
            TimonTokenStack.pop(str);
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS433S0000000_20 aFLambdaS433S0000000_20, Object obj, Object obj2) {
        boolean z;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((C0X6T) obj, "<anonymous parameter 0>");
        if (iIntValue == 5) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS433S0000000_20 aFLambdaS433S0000000_20, Object obj, Object obj2) {
        boolean z;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((C0X6T) obj, "<anonymous parameter 0>");
        if (iIntValue == 7) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS433S0000000_20 aFLambdaS433S0000000_20, Object obj, Object obj2) {
        boolean z;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((C0X6T) obj, "<anonymous parameter 0>");
        if (iIntValue == 5) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS433S0000000_20 aFLambdaS433S0000000_20, Object obj, Object obj2) {
        String msg = (String) obj;
        Throwable throwable = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
        if (logger != null) {
            logger.e("danmaku_error", msg, true, throwable);
        }
        CrashlyticsWrapper.catchException(new RuntimeException(throwable));
        EnsureManager.ensureNotReachHere(throwable, "danmaku_error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS433S0000000_20 aFLambdaS433S0000000_20, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (Intrinsics.areEqual((String) obj2, "群红包开启特效")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("群红包开启特效 retry download succeed: ");
            sb.append(zBooleanValue);
            C0MRZ.LIZJ("BaseSpringOpenPanel", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS433S0000000_20 aFLambdaS433S0000000_20, Object obj, Object obj2) {
        AbsBlingAdButton setImageAsync = (AbsBlingAdButton) obj;
        Drawable drawable = (Drawable) obj2;
        Intrinsics.checkNotNullParameter(setImageAsync, "$this$setImageAsync");
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        BlingDrawable blingDrawable = setImageAsync.getBlingDrawable();
        blingDrawable.getClass();
        blingDrawable.LIZ();
        blingDrawable.a = drawable;
        blingDrawable.e.LIZJ(2);
        return Unit.INSTANCE;
    }
}
