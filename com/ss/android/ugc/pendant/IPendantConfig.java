package com.ss.android.ugc.pendant;

import X.C1129430fO6;
import X.C1133640fUt;
import X.C1139710feg;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.ss.android.ugc.pendant.config.PendantType;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes19.dex */
public interface IPendantConfig {
    IPendant createTopViewPendant(Integer num);

    float getCenterX();

    float getCenterY();

    float getCurrentX();

    float getCurrentY();

    int getPendantHideStatus();

    AbsGlobalNitaView getVideoCountPendantNitaView();

    String getVideoCountPendantNitaViewTag();

    C1129430fO6 getWatchVideoDefaultConfig(Function0<String> function0, PendantType pendantType);

    void init();

    boolean isGiftPendantEnable();

    boolean isHitAllowancePendant();

    boolean isHitPendantPerformance();

    boolean isPendantFold();

    boolean isTopViewPendant();

    boolean isUserActive();

    void setPendantHideStatus(boolean z);

    void setUserActive(boolean z);

    void showVideoPendantWithDefaultConfig(ViewGroup viewGroup, String str);

    void showVideoPendantWithDefaultConfig(ViewGroup viewGroup, Function0<String> function0, Function2<? super ViewGroup, ? super View, Unit> function2);

    PublishSubject<C1139710feg<C1133640fUt>> videoTaskDone();
}
