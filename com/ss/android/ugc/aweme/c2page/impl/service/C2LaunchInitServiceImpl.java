package com.ss.android.ugc.aweme.c2page.impl.service;

import X.C1251120iYN;
import android.net.Uri;
import android.os.Bundle;
import com.ss.android.ugc.aweme.c2page.api.IC2LaunchInitService;
import com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask;
import com.ss.android.ugc.aweme.c2page.common.model.C2PreloadType;
import com.ss.android.ugc.aweme.c2page.impl.task.C2LaunchAppBackgroundPreloadTask;
import com.ss.android.ugc.aweme.c2page.impl.task.C2LaunchIdlePreloadTask;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class C2LaunchInitServiceImpl implements IC2LaunchInitService {
    public static volatile C2LaunchInitServiceImpl LIZ;

    public static C2LaunchInitServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (C2LaunchInitServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new C2LaunchInitServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchInitService
    public final C2LaunchAppBackgroundPreloadTask LIZIZ() {
        return new C2LaunchAppBackgroundPreloadTask();
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchInitService
    public final C2LaunchIdlePreloadTask LIZJ() {
        return new C2LaunchIdlePreloadTask();
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchInitService
    public final void LIZ(final C1251120iYN launchInfo) {
        Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
        LegoExecutor.INSTANCE.workExecutor(false).submit(new Runnable() { // from class: X.0ih9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1251120iYN c1251120iYN = launchInfo;
                Intrinsics.checkNotNullParameter(c1251120iYN, "<this>");
                Uri uri = Uri.parse(c1251120iYN.LJ);
                if (!Intrinsics.areEqual("land_tab", uri.getHost()) && !Intrinsics.areEqual("land_tab", uri.getPath())) {
                    return;
                }
                Bundle bundle = new Bundle();
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                for (String str : queryParameterNames) {
                    Intrinsics.checkNotNull(str);
                    FragmentBundleDataDelegateKt.put(bundle, str, uri.getQueryParameter(str));
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("preload_bundle", bundle);
                C038E c038e = IC2LaunchPreloadTask.LIZ;
                C2PreloadType c2PreloadType = C2PreloadType.COLD_LANDING_C2;
                c038e.getClass();
                C038E.LIZ(c2PreloadType, linkedHashMap);
            }
        });
    }
}
