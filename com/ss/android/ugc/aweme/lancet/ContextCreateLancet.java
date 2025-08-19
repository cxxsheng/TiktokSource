package com.ss.android.ugc.aweme.lancet;

import X.C1275970jCS;
import android.content.Context;
import android.content.res.Configuration;
import me.ele.lancet.base.Origin;

/* loaded from: classes3.dex */
public class ContextCreateLancet {
    public Context createConfigurationContext(Configuration configuration) {
        Context context = (Context) Origin.call();
        C1275970jCS.LIZIZ(context, context.getResources());
        return context;
    }
}
