package com.ss.android.ugc.aweme.legoImp.task;

import X.InterfaceC1239230iFC;
import android.app.Application;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.extensions.LegoRunStateTask;
import com.ss.android.ugc.aweme.story.app.StoryInit;

/* loaded from: classes21.dex */
public class IndexServiceRouterTask extends LegoRunStateTask {
    @Override // com.ss.android.ugc.aweme.lego.extensions.LegoRunStateTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        CrashlyticsWrapper.log("IndexServiceRouterTask");
        new InterfaceC1239230iFC<Application>() { // from class: X.0iFB
            @Override // X.InterfaceC1239230iFC
            public final void run(Application application) {
                new StoryInit().init(application);
            }
        }.run(AppContextManager.INSTANCE.getApplicationContext());
    }
}
