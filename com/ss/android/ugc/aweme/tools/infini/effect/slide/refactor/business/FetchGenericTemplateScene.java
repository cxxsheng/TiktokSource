package com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class FetchGenericTemplateScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FetchGenericTemplateScene[] $VALUES;
    public static final FetchGenericTemplateScene AIRecommendResultTimeout;
    public static final FetchGenericTemplateScene Default;
    public static final FetchGenericTemplateScene ShootReuseSafeFrame;
    public static final FetchGenericTemplateScene UploadReuseTarotFeature;

    public static EnumEntries<FetchGenericTemplateScene> getEntries() {
        return $ENTRIES;
    }

    public static FetchGenericTemplateScene[] values() {
        return (FetchGenericTemplateScene[]) $VALUES.clone();
    }

    static {
        FetchGenericTemplateScene fetchGenericTemplateScene = new FetchGenericTemplateScene("Default", 0);
        Default = fetchGenericTemplateScene;
        FetchGenericTemplateScene fetchGenericTemplateScene2 = new FetchGenericTemplateScene("AIRecommendResultTimeout", 1);
        AIRecommendResultTimeout = fetchGenericTemplateScene2;
        FetchGenericTemplateScene fetchGenericTemplateScene3 = new FetchGenericTemplateScene("UploadReuseTarotFeature", 2);
        UploadReuseTarotFeature = fetchGenericTemplateScene3;
        FetchGenericTemplateScene fetchGenericTemplateScene4 = new FetchGenericTemplateScene("ShootReuseSafeFrame", 3);
        ShootReuseSafeFrame = fetchGenericTemplateScene4;
        FetchGenericTemplateScene[] fetchGenericTemplateSceneArr = {fetchGenericTemplateScene, fetchGenericTemplateScene2, fetchGenericTemplateScene3, fetchGenericTemplateScene4};
        $VALUES = fetchGenericTemplateSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fetchGenericTemplateSceneArr);
    }

    public static FetchGenericTemplateScene valueOf(String str) {
        return (FetchGenericTemplateScene) Enum.valueOf(FetchGenericTemplateScene.class, str);
    }

    public FetchGenericTemplateScene(String str, int i) {
    }
}
