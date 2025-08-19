package com.ss.android.ugc.aweme.ml.api;

import X.C1067430dm6;
import X.C1070610drE;
import X.InterfaceC1070580drB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.common.MLConstants;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import kotlin.jvm.JvmStatic;

/* loaded from: classes18.dex */
public abstract class SmartCommentPreloadService implements ISmartCommentPreloadService {
    public static final C1070610drE Companion = new Object() { // from class: X.0drE
    };
    public static final boolean debug = MLConstants.debug;

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartCommentPreloadService
    public abstract /* synthetic */ void checkAndInit();

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartCommentPreloadService
    public abstract /* synthetic */ boolean enable();

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartCommentPreloadService
    public abstract /* synthetic */ boolean isMoreScene(String str);

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartCommentPreloadService
    public abstract /* synthetic */ SmartOutputData lastResult();

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartCommentPreloadService
    public abstract /* synthetic */ void notifyCommentPanelInfo(Aweme aweme, boolean z);

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartCommentPreloadService
    public abstract /* synthetic */ void preloadRealResult(String str, int i);

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartCommentPreloadService
    public abstract /* synthetic */ void startSmartPreloadJudge(SmartInputData smartInputData, InterfaceC1070580drB interfaceC1070580drB);

    public static final boolean getDebug() {
        Companion.getClass();
        return debug;
    }

    @JvmStatic
    public static final ISmartCommentPreloadService instance() {
        Companion.getClass();
        return C1067430dm6.LIZ;
    }
}
