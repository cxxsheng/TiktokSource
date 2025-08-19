package com.ss.android.ugc.aweme.services.external.plugin;

import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.IVEExternalLibraryLoader;
import com.ss.android.ugc.aweme.services.external.plugin.IToolsSearchAsrCoreImpl;
import java.io.File;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function9;

/* loaded from: classes5.dex */
public interface IVEPluginService {
    @Deprecated(message = "just for local_test using, will causing crash online env")
    IVEExternalLibraryLoader IVEExternalLibraryLoader();

    IToolsByteNNAITrainer getToolsByteNNAITrainer();

    IToolsByteNNHolder getToolsByteNNHolder();

    IToolsByteNNVerifier getToolsByteNNVerifier(File file);

    IToolsECDowngradeStrategyDouyin getToolsECDowngradeStrategyDouyin();

    IToolsFeedAudioMetricsDouyinHelper getToolsFeedAudioMetricsDouyinHelper(Function9<? super Aweme, ? super String, ? super Integer, ? super Integer, ? super Long, ? super Integer, ? super Integer, ? super Float, ? super String, Unit> function9);

    IToolsSearchAsrCoreImpl getToolsSearchAsrCoreImpl(Function1<? super Integer, Unit> function1, Function2<? super String, ? super String, Unit> function2, Function0<Unit> function0, Function0<Unit> function02, Function1<? super byte[], Unit> function12, Function0<String> function03, Function0<String> function04, Function0<String> function05, Function0<IToolsSearchAsrCoreImpl.SearchAsrCoreParams> function06);

    void initAREffect();

    void registerResourceFinder();

    void setByteBenchScoreParams(Bundle bundle);

    void shutDownWSConnectPool();
}
