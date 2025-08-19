package com.ss.android.ugc.aweme.ml.api;

import X.C132G;
import X.C132I;
import X.C132J;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.common.MLConstants;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import kotlin.jvm.JvmStatic;

/* loaded from: classes36.dex */
public abstract class SmartVirtualPreloadService implements ISmartVirtualPreloadService {
    public static final C132J Companion = new Object() { // from class: X.132J
    };
    public static final boolean debug = MLConstants.debug;

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartVirtualPreloadService
    public abstract /* synthetic */ void checkAndInit();

    public abstract /* synthetic */ boolean enable();

    public abstract /* synthetic */ SmartOutputData lastResult();

    public abstract /* synthetic */ void notifyProfilePanelInfo(Aweme aweme);

    public abstract /* synthetic */ void preloadRealResult(String str, int i);

    public abstract /* synthetic */ void startSmartPreloadJudge(SmartInputData smartInputData, C132I c132i);

    public static final boolean getDebug() {
        Companion.getClass();
        return debug;
    }

    @JvmStatic
    public static final ISmartVirtualPreloadService instance() {
        Companion.getClass();
        return C132G.LIZ;
    }
}
