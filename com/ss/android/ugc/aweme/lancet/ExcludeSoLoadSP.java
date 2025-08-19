package com.ss.android.ugc.aweme.lancet;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.lancet.ExcludeSoLoadLancet;
import java.util.Set;

/* loaded from: classes14.dex */
public class ExcludeSoLoadSP {
    public static Set<String> load() {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (applicationContext == null) {
            return null;
        }
        return applicationContext.getSharedPreferences("ExcludeSoLoadSP", 0).getStringSet(ExcludeSoLoadLancet.ExcludeSoLoadExperiment.KEY, null);
    }

    public static void store(Set<String> set) {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (applicationContext != null) {
            applicationContext.getSharedPreferences("ExcludeSoLoadSP", 0).edit().putStringSet(ExcludeSoLoadLancet.ExcludeSoLoadExperiment.KEY, set).commit();
        }
    }
}
