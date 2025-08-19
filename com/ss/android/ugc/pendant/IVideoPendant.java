package com.ss.android.ugc.pendant;

import X.AnonymousClass1931;
import X.C1129430fO6;
import X.InterfaceC1134090fVc;
import android.app.Activity;
import com.ss.android.ugc.pendant.ability.IGoldPendantAbility;
import kotlin.jvm.functions.Function0;

/* loaded from: classes19.dex */
public interface IVideoPendant extends IPendant, AnonymousClass1931 {
    void checkPendantState();

    C1129430fO6 getPendantPipelineConfig();

    @Override // X.AnonymousClass1931
    /* synthetic */ void onAdSelected(float f);

    @Override // X.AnonymousClass1931
    /* synthetic */ void onAdUnSelected();

    void onFollowFeedWindowShow();

    void onPlayCompleted(String str);

    void onReceiveColdBootBubble(boolean z);

    void onShowEcomPendantOrTopViewPendant();

    void onSkyLightShow();

    void onStartPlayLive(String str);

    void onStartPlayVideo(String str);

    void onStopPlayLive(String str);

    void onStopPlayVideo(String str);

    <T extends IGoldPendantAbility> T query(Class<T> cls);

    void setLiveWindowShowInFeed(Function0<Boolean> function0);

    void showLightAnimation();

    void showPendantBubble(String str, long j, InterfaceC1134090fVc interfaceC1134090fVc);

    boolean topViewMatch(Activity activity);

    void triggerVideoPendantShow();

    void updateFeedTopMargin(float f);

    void updateSkyLightTopMargin(float f);
}
