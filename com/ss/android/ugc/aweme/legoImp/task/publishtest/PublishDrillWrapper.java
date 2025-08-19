package com.ss.android.ugc.aweme.legoImp.task.publishtest;

import android.content.Context;
import com.ss.android.drill.IPublishDrill;

/* loaded from: classes53.dex */
public class PublishDrillWrapper implements IPublishDrill {
    public final PublishDrillServiceImpl LIZ = new PublishDrillServiceImpl();

    public static PublishDrillWrapper LIZIZ() {
        return new PublishDrillWrapper();
    }

    @Override // com.ss.android.drill.IPublishDrill
    public final void LIZ(Context context, String str) {
        this.LIZ.LIZ(context, str);
    }
}
