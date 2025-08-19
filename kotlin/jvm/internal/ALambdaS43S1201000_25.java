package kotlin.jvm.internal;

import X.C1117480f4p;
import X.C1117590f50;
import X.C464620I3t;
import android.content.Context;
import android.widget.RemoteViews;
import com.bytedance.android.ug.expore.widget.incentive.TaskPageApp11WidgetAction;
import com.bytedance.android.ug.expore.widget.incentive.TaskPageApp41WidgetAction;
import com.bytedance.android.ug.expore.widget.incentive.TaskPageAppWidgetHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes19.dex */
public class ALambdaS43S1201000_25 extends Lambda implements Function2 {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS43S1201000_25 aLambdaS43S1201000_25, Object obj, Object obj2) {
        RemoteViews remoteViews = (RemoteViews) obj;
        String errMsg = (String) obj2;
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        if (remoteViews != null) {
            try {
                TaskPageApp11WidgetAction taskPageApp11WidgetAction = TaskPageApp11WidgetAction.g;
                Context context = (Context) aLambdaS43S1201000_25.l1;
                taskPageApp11WidgetAction.getClass();
                remoteViews.setTextViewText(R.id._3li_res_0x7f0ac02d, TaskPageApp11WidgetAction.LJJJI(context));
                C464620I3t.LJ(aLambdaS43S1201000_25.i3, remoteViews, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.inc4.TaskPageApp11WidgetAction$showGifStyle$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                TaskPageApp11WidgetAction.g.LJJJJJ((Context) aLambdaS43S1201000_25.l1, aLambdaS43S1201000_25.i3, (C1117590f50) aLambdaS43S1201000_25.l2, aLambdaS43S1201000_25.s0);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showGifStyle, errMsg=");
                sb.append(e.getMessage());
                ALog.e("TaskPageApp11WidgetAction", StringBuilderCache.release(sb));
                Keva keva = TaskPageAppWidgetHelper.LIZ;
                String value = TaskPageApp11WidgetAction.h.getValue();
                C1117480f4p c1117480f4pLJI = ((C1117590f50) aLambdaS43S1201000_25.l2).LJI();
                String str = aLambdaS43S1201000_25.s0;
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                TaskPageAppWidgetHelper.LJIIZILJ(value, "gif", c1117480f4pLJI, str, message);
            }
        } else {
            TaskPageApp11WidgetAction.g.LJJJJJ((Context) aLambdaS43S1201000_25.l1, aLambdaS43S1201000_25.i3, (C1117590f50) aLambdaS43S1201000_25.l2, aLambdaS43S1201000_25.s0);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("showGifStyle, views is null, errMsg=");
            sb2.append(errMsg);
            ALog.e("TaskPageApp11WidgetAction", StringBuilderCache.release(sb2));
            Keva keva2 = TaskPageAppWidgetHelper.LIZ;
            TaskPageAppWidgetHelper.LJIIZILJ(TaskPageApp11WidgetAction.h.getValue(), "gif", ((C1117590f50) aLambdaS43S1201000_25.l2).LJI(), aLambdaS43S1201000_25.s0, errMsg);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS43S1201000_25 aLambdaS43S1201000_25, Object obj, Object obj2) {
        RemoteViews remoteViews = (RemoteViews) obj;
        String errMsg = (String) obj2;
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        if (remoteViews != null) {
            try {
                C464620I3t.LJ(aLambdaS43S1201000_25.i3, remoteViews, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.inc4.TaskPageApp41WidgetAction$showGifStyle$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                TaskPageApp41WidgetAction.f.LJJIZ((Context) aLambdaS43S1201000_25.l1, aLambdaS43S1201000_25.i3, (C1117590f50) aLambdaS43S1201000_25.l2, aLambdaS43S1201000_25.s0);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showGifStyle, errMsg=");
                sb.append(e.getMessage());
                ALog.e("TaskPageApp41WidgetAction", StringBuilderCache.release(sb));
                Keva keva = TaskPageAppWidgetHelper.LIZ;
                String value = TaskPageApp41WidgetAction.g.getValue();
                C1117480f4p c1117480f4pLJI = ((C1117590f50) aLambdaS43S1201000_25.l2).LJI();
                String str = aLambdaS43S1201000_25.s0;
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                TaskPageAppWidgetHelper.LJIIZILJ(value, "gif", c1117480f4pLJI, str, message);
            }
        } else {
            TaskPageApp41WidgetAction.f.LJJIZ((Context) aLambdaS43S1201000_25.l1, aLambdaS43S1201000_25.i3, (C1117590f50) aLambdaS43S1201000_25.l2, aLambdaS43S1201000_25.s0);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("showGifStyle, views is null, errMsg=");
            sb2.append(errMsg);
            ALog.e("TaskPageApp41WidgetAction", StringBuilderCache.release(sb2));
            Keva keva2 = TaskPageAppWidgetHelper.LIZ;
            TaskPageAppWidgetHelper.LJIIZILJ(TaskPageApp41WidgetAction.g.getValue(), "gif", ((C1117590f50) aLambdaS43S1201000_25.l2).LJI(), aLambdaS43S1201000_25.s0, errMsg);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S1201000_25(int i, Context context, C1117590f50 c1117590f50, String str, int i2) {
        super(2);
        this.$t = i2;
        this.i3 = i;
        this.l1 = context;
        this.l2 = c1117590f50;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S1201000_25(Context context, int i, C1117590f50 c1117590f50, String str, int i2) {
        super(2);
        this.$t = i2;
        this.l1 = context;
        this.i3 = i;
        this.l2 = c1117590f50;
        this.s0 = str;
    }
}
