package kotlin.jvm.internal;

import X.C464620I3t;
import android.content.Context;
import android.widget.RemoteViews;
import com.bytedance.android.ug.expore.widget.incentive.TaskPageApp41WidgetAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public class ALambdaS7S2101000_25 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S2101000_25 aLambdaS7S2101000_25, Object obj) {
        String str;
        String str2;
        RemoteViews views = (RemoteViews) obj;
        Intrinsics.checkNotNullParameter(views, "views");
        String str3 = aLambdaS7S2101000_25.s1;
        if (str3 != null && str3.length() != 0) {
            str = aLambdaS7S2101000_25.s1;
        } else {
            str = "snssdk2329://router/proxy?_proxy_id_=luckycat_task_page&enter_from=task_page_widget&bdx_launch_mode=remove_same_page";
        }
        String str4 = aLambdaS7S2101000_25.s0;
        if (str4 != null && str4.length() != 0) {
            str2 = aLambdaS7S2101000_25.s0;
        } else {
            str2 = "task_default";
        }
        views.setOnClickPendingIntent(R.id.i59, TaskPageApp41WidgetAction.f.LJIILLIIL(aLambdaS7S2101000_25.i3, (Context) aLambdaS7S2101000_25.l2, TaskPageApp41WidgetAction.g, str, str2, "widget", "click_schema_lhft_47628551a", null));
        try {
            C464620I3t.LJ(aLambdaS7S2101000_25.i3, views, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.inc4.TaskPageApp41WidgetAction$showDefaultStyle$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showDefaultStyle, errMsg=");
            sb.append(e.getMessage());
            ALog.e("TaskPageApp41WidgetAction", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S2101000_25 aLambdaS7S2101000_25, Object obj) {
        RemoteViews views = (RemoteViews) obj;
        Intrinsics.checkNotNullParameter(views, "views");
        TaskPageApp41WidgetAction taskPageApp41WidgetAction = TaskPageApp41WidgetAction.f;
        Context context = (Context) aLambdaS7S2101000_25.l2;
        AppWidgetKey appWidgetKey = TaskPageApp41WidgetAction.g;
        String str = aLambdaS7S2101000_25.s1;
        String str2 = aLambdaS7S2101000_25.s0;
        if (str2 == null) {
            str2 = "";
        }
        views.setOnClickPendingIntent(R.id.i59, taskPageApp41WidgetAction.LJIILLIIL(aLambdaS7S2101000_25.i3, context, appWidgetKey, str, str2, "widget", "click_schema_lhft_47628551a", null));
        try {
            C464620I3t.LJ(aLambdaS7S2101000_25.i3, views, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.inc4.TaskPageApp41WidgetAction$showTaskStyle$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showTaskStyle, errMsg=");
            sb.append(e.getMessage());
            ALog.e("TaskPageApp41WidgetAction", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S2101000_25(Context context, String str, String str2, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = context;
        this.s1 = str;
        this.s0 = str2;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S2101000_25(String str, String str2, Context context, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = context;
        this.i3 = i;
    }
}
