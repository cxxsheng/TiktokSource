package com.ss.android.ugc.aweme.memories.serviceimpl;

import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalData;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes24.dex */
public final class EmptyThemeVideoServiceImpl implements IMemoriesThemeVideoService {
    public static final EmptyThemeVideoServiceImpl LIZ = new EmptyThemeVideoServiceImpl();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(747));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(397));

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService
    public final int getAssetValidInfoSize(MemoriesThemeVideoServerInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService
    public final AVMusic getUsedMusic(MemoriesThemeVideoServerInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService
    public final void prepare(LaunchConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService
    public final LocalData queryExistedThemeVideo(MemoriesThemeVideoServerInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService
    public final Object queryMemoriesThemeVideo(MemoriesThemeVideoServerInfo memoriesThemeVideoServerInfo, Continuation<? super LocalData> continuation) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService
    public final InfiniComposer queryVideoComposer(MemoriesThemeVideoServerInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService
    public final void cleanOutdatedData() {
        ((MemoriesThemeVideoServiceImpl) LIZJ.getValue()).cleanOutdatedData();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService
    public final List<MemoriesThemeVideoServerInfo> preFilterServerInfo(List<MemoriesThemeVideoServerInfo> list) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService
    public final MutableSharedFlow<Float> getProgressFlow(MemoriesThemeVideoServerInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        return (MutableSharedFlow) LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService
    public final Object prepare(MemoriesThemeVideoServerInfo memoriesThemeVideoServerInfo, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }
}
