package com.ss.android.ugc.aweme.ml.api;

import X.C199871132c;
import X.C199873132e;
import X.InterfaceC199870132b;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.common.MLConstants;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import kotlin.jvm.JvmStatic;

/* loaded from: classes36.dex */
public abstract class SmartProfilePreloadService implements ISmartProfilePreloadService {
    public static final C199873132e Companion = new Object() { // from class: X.132e
    };
    public static final boolean debug = MLConstants.debug;

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartProfilePreloadService
    public abstract /* synthetic */ void checkAndInit();

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartProfilePreloadService
    public abstract /* synthetic */ boolean enable();

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartProfilePreloadService
    public abstract /* synthetic */ SmartOutputData lastResult();

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartProfilePreloadService
    public abstract /* synthetic */ void notifyProfilePanelInfo(Aweme aweme);

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartProfilePreloadService
    public abstract /* synthetic */ void preloadRealResult(String str, int i);

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartProfilePreloadService
    public abstract /* synthetic */ void startSmartPreloadJudge(SmartInputData smartInputData, InterfaceC199870132b interfaceC199870132b);

    public static final boolean getDebug() {
        Companion.getClass();
        return debug;
    }

    @JvmStatic
    public static final ISmartProfilePreloadService instance() {
        Companion.getClass();
        return C199871132c.LIZ;
    }
}
