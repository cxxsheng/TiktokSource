package com.ss.android.ugc.aweme.lego;

import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.lego.processor.InflateProcessor;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;

/* loaded from: classes21.dex */
public interface LegoInflate extends LegoComponent {
    Class<? extends Activity> activity();

    Worker.Result doWork();

    @Override // com.ss.android.ugc.nimbleworker.Task
    ResourceType getResourceType();

    @Override // com.ss.android.ugc.nimbleworker.Task
    ScheduleType getScheduleType();

    void inflate(Context context, Activity activity);

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    void run(Context context);

    int theme();

    boolean threadSafe();

    /* renamed from: com.ss.android.ugc.aweme.lego.LegoInflate$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$run(LegoInflate legoInflate, Context context) {
        }

        public static boolean $default$threadSafe(LegoInflate legoInflate) {
            return false;
        }

        public static Worker.Result $default$doWork(final LegoInflate legoInflate) {
            LegoExecutor.INSTANCE.getUIResource().post(new Runnable() { // from class: X.0iCn
                @Override // java.lang.Runnable
                public final void run() {
                    InflateProcessor.INSTANCE.inflate(legoInflate.key());
                }
            });
            return Worker.Result.success();
        }
    }
}
