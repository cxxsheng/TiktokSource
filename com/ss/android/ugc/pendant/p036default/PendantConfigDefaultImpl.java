package com.ss.android.ugc.pendant.p036default;

import X.C1129430fO6;
import X.C1133640fUt;
import X.C1139710feg;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.ss.android.ugc.pendant.IPendant;
import com.ss.android.ugc.pendant.IPendantConfig;
import com.ss.android.ugc.pendant.config.PendantType;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PendantConfigDefaultImpl implements IPendantConfig {
    public IPendant createNewGiftPendant(ViewGroup rootView, String scene) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return null;
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public IPendant createTopViewPendant(Integer num) {
        return null;
    }

    public boolean getAndClearHidePendantBubbleFromTaskPage() {
        return false;
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public float getCenterX() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public float getCenterY() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public float getCurrentX() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public float getCurrentY() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public int getPendantHideStatus() {
        return 0;
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public AbsGlobalNitaView getVideoCountPendantNitaView() {
        return null;
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public String getVideoCountPendantNitaViewTag() {
        return null;
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public C1129430fO6 getWatchVideoDefaultConfig(Function0<String> eventPageProvider, PendantType pendantType) {
        Intrinsics.checkNotNullParameter(eventPageProvider, "eventPageProvider");
        return null;
    }

    public int getWidgetStyle() {
        return 0;
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public void init() {
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public boolean isGiftPendantEnable() {
        return false;
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public boolean isHitAllowancePendant() {
        return false;
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public boolean isHitPendantPerformance() {
        return false;
    }

    public boolean isNewGiftPendant() {
        return false;
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public boolean isPendantFold() {
        return false;
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public boolean isTopViewPendant() {
        return false;
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public boolean isUserActive() {
        return false;
    }

    public void preLoadGiftPendantRes() {
    }

    public void setPendantHideStatus(int i) {
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public void setPendantHideStatus(boolean z) {
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public void setUserActive(boolean z) {
    }

    public void showHidePendantBubbleFromTaskPage() {
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public void showVideoPendantWithDefaultConfig(ViewGroup rootView, String scene) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public void showVideoPendantWithDefaultConfig(ViewGroup rootView, Function0<String> func, Function2<? super ViewGroup, ? super View, Unit> function2) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(func, "func");
    }

    public boolean statusActive() {
        return false;
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public PublishSubject<C1139710feg<C1133640fUt>> videoTaskDone() {
        PublishSubject<C1139710feg<C1133640fUt>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        return publishSubjectCreate;
    }
}
