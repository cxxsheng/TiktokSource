package com.ss.android.ugc.aweme.services.external;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* loaded from: classes43.dex */
public interface ICacheService {
    String applyShortVideoCacheDir(String str);

    String cacheDir();

    void clearDraftEffectCache();

    void clearEffectCache();

    void clearFilterCache();

    void clearMvCache();

    String compatMusDraftDir();

    ArrayList<String> draftEffectList();

    ArrayList<String> draftMusicList();

    Collection<String> draftWhiteList();

    String effectCacheDir();

    String filterDir();

    Map<String, Long> getAutoCleanConfig();

    File getExternalFaceCacheDir();

    File getLrcExternalCacheDir();

    Set<String> getNotAutoCleanConfig();

    String musicDir();

    String mvRootDir();

    Collection<String> originSoundFile();

    File[] outputFile();

    File[] rawDuetFile();

    File[] rawVideoFile();

    String rootDir();

    String shareDir();

    void startCustomClean(Context context, Function0<Boolean> function0);

    String stickerDir();

    File[] synthesisFile();

    File[] tempDuetFile();

    Collection<String> tempVideoFile();

    File[] voiceFile();

    Collection<String> whiteList();
}
