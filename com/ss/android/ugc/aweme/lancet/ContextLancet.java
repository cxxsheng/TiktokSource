package com.ss.android.ugc.aweme.lancet;

import X.C1BQP;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.splash.SplashActivity;
import java.util.ArrayList;
import java.util.List;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class ContextLancet {
    public static final List<String> targetActivityClassList;

    static {
        ArrayList arrayList = new ArrayList();
        targetActivityClassList = arrayList;
        arrayList.add(MainActivity.class.getName());
        arrayList.add(SplashActivity.class.getName());
        arrayList.add("com.ss.android.ugc.aweme.app.AppLinkHandler");
    }

    public static void checkRouteCid(Intent intent) {
        if ((C1BQP.LIZLLL() || C1BQP.LJ()) && isLackRouteCid(intent)) {
            Bundle extras = intent.getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startActivity lack route_cid bundle: ");
            sb.append(extras);
            Ensure.ensureNotReachHereWithLogType("HomeSideBar", new Throwable(StringBuilderCache.release(sb)), "startActivity lack route_cid");
        }
    }

    public static boolean isLackRouteCid(Intent intent) {
        ComponentName component;
        if (!C1BQP.LJFF(intent) || (component = intent.getComponent()) == null) {
            return false;
        }
        String className = component.getClassName();
        if (!DeepLinkServiceImpl.LIZ().isDeeplinkHandlerActivity(className) && !targetActivityClassList.contains(className)) {
            return false;
        }
        return true;
    }

    public void startActivityLancet(Intent intent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Origin.callVoid();
        } else {
            checkRouteCid(intent);
            Origin.callVoid();
        }
    }

    public void startActivityLancet(Intent intent, Bundle bundle) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Origin.callVoid();
        } else {
            checkRouteCid(intent);
            Origin.callVoid();
        }
    }
}
