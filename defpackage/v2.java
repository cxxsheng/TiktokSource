package defpackage;

import X.C0XNL;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class v2 {
    public static long LIZ;
    public static long LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;

    public static String LIZ() {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "Throwable().stackTrace");
        return CollectionsKt___CollectionsKt.joinToString$default(ArraysKt___ArraysKt.take(stackTrace, 15), "\n", null, null, 0, null, AFLambdaS363S0000000_10.get$arr$(0), 30, null);
    }

    public static void LIZIZ(boolean z, MotionEvent motionEvent, Object target) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (!z || !(target instanceof View) || !C0XNL.LIZLLL.LIZIZ() || motionEvent == null) {
            return;
        }
        int action = motionEvent.getAction();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (action == 2) {
            if (jCurrentTimeMillis - LIZIZ <= 3000 && target.hashCode() == LIZLLL) {
                return;
            }
        } else {
            if (action != 2) {
                LIZ = 0L;
                LIZJ = 0;
            }
            String strLIZ = LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append(",0,");
            sb.append(action);
            sb.append(',');
            sb.append(target.getClass().getSimpleName());
            sb.append(',');
            sb.append((int) motionEvent.getRawX());
            sb.append(',');
            sb.append((int) motionEvent.getRawY());
            sb.append(',');
            sb.append(strLIZ);
            C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
        }
        LIZIZ = jCurrentTimeMillis;
        LIZLLL = target.hashCode();
        String strLIZ2 = LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(System.currentTimeMillis());
        sb2.append(",0,");
        sb2.append(action);
        sb2.append(',');
        sb2.append(target.getClass().getSimpleName());
        sb2.append(',');
        sb2.append((int) motionEvent.getRawX());
        sb2.append(',');
        sb2.append((int) motionEvent.getRawY());
        sb2.append(',');
        sb2.append(strLIZ2);
        C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb2));
    }

    public static void LIZJ(boolean z, MotionEvent motionEvent, Object target) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (!z || !(target instanceof View) || !C0XNL.LIZLLL.LIZIZ() || motionEvent == null) {
            return;
        }
        int action = motionEvent.getAction();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (action == 2) {
            if (jCurrentTimeMillis - LIZ <= 3000 && target.hashCode() == LIZJ) {
                return;
            }
        } else {
            if (action != 2) {
                LIZ = 0L;
                LIZJ = 0;
            }
            String strLIZ = LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append(",1,");
            sb.append(action);
            sb.append(',');
            sb.append(target.getClass().getSimpleName());
            sb.append(',');
            sb.append((int) motionEvent.getRawX());
            sb.append(',');
            sb.append((int) motionEvent.getRawY());
            sb.append(',');
            sb.append(strLIZ);
            C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
        }
        LIZ = jCurrentTimeMillis;
        LIZJ = target.hashCode();
        String strLIZ2 = LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(System.currentTimeMillis());
        sb2.append(",1,");
        sb2.append(action);
        sb2.append(',');
        sb2.append(target.getClass().getSimpleName());
        sb2.append(',');
        sb2.append((int) motionEvent.getRawX());
        sb2.append(',');
        sb2.append((int) motionEvent.getRawY());
        sb2.append(',');
        sb2.append(strLIZ2);
        C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb2));
    }
}
