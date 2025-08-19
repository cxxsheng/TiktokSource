package com.ss.android.ugc.aweme.services.social.memories.sharememories;

import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes5.dex */
public interface IMemoriesThemeVideoService {
    void cleanOutdatedData();

    int getAssetValidInfoSize(MemoriesThemeVideoServerInfo memoriesThemeVideoServerInfo);

    MutableSharedFlow<Float> getProgressFlow(MemoriesThemeVideoServerInfo memoriesThemeVideoServerInfo);

    AVMusic getUsedMusic(MemoriesThemeVideoServerInfo memoriesThemeVideoServerInfo);

    List<MemoriesThemeVideoServerInfo> preFilterServerInfo(List<MemoriesThemeVideoServerInfo> list);

    Object prepare(MemoriesThemeVideoServerInfo memoriesThemeVideoServerInfo, Continuation<? super Unit> continuation);

    void prepare(LaunchConfig launchConfig);

    LocalData queryExistedThemeVideo(MemoriesThemeVideoServerInfo memoriesThemeVideoServerInfo);

    Object queryMemoriesThemeVideo(MemoriesThemeVideoServerInfo memoriesThemeVideoServerInfo, Continuation<? super LocalData> continuation);

    InfiniComposer queryVideoComposer(MemoriesThemeVideoServerInfo memoriesThemeVideoServerInfo);
}
