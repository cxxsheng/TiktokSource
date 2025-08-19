package com.ss.android.ugc.aweme.lancet;

import android.os.Build;
import android.view.View;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import me.ele.lancet.base.Origin;

/* loaded from: classes3.dex */
public class Target30CompatLancet {
    public View getToastView() {
        if (Build.VERSION.SDK_INT > 29) {
            return new View(AppContextManager.INSTANCE.getApplicationContext());
        }
        return (View) Origin.call();
    }
}
