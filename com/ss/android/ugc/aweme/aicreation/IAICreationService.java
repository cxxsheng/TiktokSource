package com.ss.android.ugc.aweme.aicreation;

import X.C0GFA;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.aigc.LoraPortraitCallback;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcSceneMobEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcSourceMobEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcTypeMobEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.Job;

/* loaded from: classes5.dex */
public interface IAICreationService {
    String aigcInfoSourceToAigcType(String str);

    void clearProfilePortraitCache();

    void downloadEffect(String str, IFetchEffectListener iFetchEffectListener);

    void downloadImageForDebug(String str, String str2, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12);

    AigcSceneMobEnum getAigcSceneForPerfMonitor(Effect effect);

    AigcSourceMobEnum getAigcSourceForPerfMonitor(Effect effect);

    String getAigcType(int i);

    String getAigcType(Effect effect);

    AigcTypeMobEnum getAigcTypeForPerfMonitor(Effect effect);

    String getDefaultLoraGenerationType(String str);

    String getEffectProvider(Aweme aweme);

    String getLocalPortraitModelId(String str);

    String getLokiBizParam(Effect effect);

    String getPreloadedPortraitImagePath(String str);

    void goToAICreationLoraUploadResultActivity(Context context, Bundle bundle);

    boolean isAICreationAnchor(Aweme aweme);

    boolean isAICreationProp(NewFaceStickerBean newFaceStickerBean);

    boolean isAICreationProp(Effect effect);

    Job loadLoraMultiPortraitDataList(String str, C0GFA c0gfa);

    Job loadLoraPortraitData(String str, LoraPortraitCallback loraPortraitCallback);

    void openAICreationEditPageForDebug(Context context, Effect effect, String str, String str2, String str3, String str4);

    Object preloadLoraEffectCover(String str, Continuation<? super Unit> continuation);

    void preloadPortraitHistoryList();

    void preloadProfilePortraitData(String str);

    boolean supportMultiMaterials(Effect effect);

    void updateLocalPortraitModelId(String str, String str2);
}
