package com.ss.android.ugc.aweme.globalgray;

import X.InterfaceC21678519m0;
import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.base.ConfigMode;
import java.util.Map;

/* loaded from: classes41.dex */
public interface GlobalGrayDepend {
    boolean LIZ();

    InterfaceC21678519m0 LIZIZ(ConfigMode configMode);

    long LIZLLL();

    boolean LJ();

    boolean LJFF(Activity activity);

    boolean LJI();

    boolean LJII(Activity activity);

    void LJIIIIZZ(Map map);

    boolean LJIIIZ();

    boolean LJIIJ();

    Context getApplicationContext();

    String getCurrentTabId();

    boolean isMainActivity(Activity activity);

    boolean isTeenMode();

    void log(String str, Throwable th);
}
