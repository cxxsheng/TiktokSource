package kotlin.jvm.internal;

import X.C0F2O;
import X.C464620I3t;
import X.InterfaceC385590ExO;
import android.widget.RemoteViews;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes54.dex */
public class ALambdaS23S0001000_8 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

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
    public ALambdaS23S0001000_8(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS23S0001000_8 aLambdaS23S0001000_8, Object obj) {
        return Integer.valueOf(((C0F2O) obj).LIZ - aLambdaS23S0001000_8.i0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS23S0001000_8 aLambdaS23S0001000_8, Object obj) {
        return Integer.valueOf(((InterfaceC385590ExO) obj).getIndex() - aLambdaS23S0001000_8.i0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS23S0001000_8 aLambdaS23S0001000_8, Object obj) {
        RemoteViews remoteViews = (RemoteViews) obj;
        if (remoteViews != null) {
            try {
                C464620I3t.LJ(aLambdaS23S0001000_8.i0, remoteViews, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.inc4.TaskPageWeather22WidgetAction$showBubbleStyle$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showBubbleStyle, errMsg=");
                sb.append(e.getMessage());
                ALog.e("TaskPageWeather22WidgetAction", StringBuilderCache.release(sb));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS23S0001000_8 aLambdaS23S0001000_8, Object obj) {
        RemoteViews remoteViews = (RemoteViews) obj;
        if (remoteViews != null) {
            try {
                C464620I3t.LJ(aLambdaS23S0001000_8.i0, remoteViews, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.inc4.TaskPageWeather22WidgetAction$showButtonStyle$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showButtonStyle, errMsg=");
                sb.append(e.getMessage());
                ALog.e("TaskPageWeather22WidgetAction", StringBuilderCache.release(sb));
            }
        }
        return Unit.INSTANCE;
    }
}
