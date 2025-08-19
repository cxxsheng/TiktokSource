package com.bytedance.novel.open_novel_api.service;

import android.content.Context;
import com.bytedance.novel.audio.notification.session.config.INovelAudioServiceConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class NovelHostManager implements INovelHostService {
    public static final NovelHostManager LIZ = new NovelHostManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(143));

    @Override // com.bytedance.novel.open_novel_api.service.INovelHostService
    public final INovelAudioServiceConfig LIZIZ() {
        return ((INovelHostService) LIZIZ.getValue()).LIZIZ();
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHostService
    public final String LIZJ() {
        return ((INovelHostService) LIZIZ.getValue()).LIZJ();
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHostService
    public final Context getAppContext() {
        return ((INovelHostService) LIZIZ.getValue()).getAppContext();
    }

    public final void LJ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        LIZLLL(LogLevel.INFO, "NovelSDKMediaSessionService", message);
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHostService
    public final int LIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return ((INovelHostService) LIZIZ.getValue()).LIZ(name);
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHostService
    public final void LIZLLL(LogLevel logLevel, String tag, String message) {
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        ((INovelHostService) LIZIZ.getValue()).LIZLLL(logLevel, tag, message);
    }
}
