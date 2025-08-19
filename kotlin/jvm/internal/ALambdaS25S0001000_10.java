package kotlin.jvm.internal;

import X.C464620I3t;
import X.InterfaceC437720GzH;
import android.widget.RemoteViews;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public class ALambdaS25S0001000_10 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S0001000_10(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS25S0001000_10 aLambdaS25S0001000_10, Object obj) {
        boolean z;
        WeakReference listener = (WeakReference) obj;
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC437720GzH interfaceC437720GzH = (InterfaceC437720GzH) listener.get();
        if (interfaceC437720GzH != null) {
            interfaceC437720GzH.LIZ(aLambdaS25S0001000_10.i0);
        }
        if (listener.get() == null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS25S0001000_10 aLambdaS25S0001000_10, Object obj) {
        RemoteViews remoteViews = (RemoteViews) obj;
        if (remoteViews != null) {
            try {
                C464620I3t.LJ(aLambdaS25S0001000_10.i0, remoteViews, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.TaskPageMiuiWidgetAction$getNewRefreshView$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                WidgetProcessUtil widgetProcessUtil = WidgetProcessUtil.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update error, msg=");
                sb.append(e.getMessage());
                String strRelease = StringBuilderCache.release(sb);
                widgetProcessUtil.getClass();
                WidgetProcessUtil.LJIIIIZZ("TaskPageMiuiWidgetAction", strRelease);
            }
        }
        return Unit.INSTANCE;
    }
}
