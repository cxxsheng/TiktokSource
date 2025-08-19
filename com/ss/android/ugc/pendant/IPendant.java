package com.ss.android.ugc.pendant;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.pendant.config.PendantState;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes19.dex */
public interface IPendant {
    void createView(ViewGroup viewGroup, Function2<? super ViewGroup, ? super View, Unit> function2);

    void enableCountDownWhenHide(boolean z);

    String getCurFromPage();

    String getCurShowScene();

    void hidePendant(boolean z, boolean z2);

    void mobPendantVisible(boolean z, String str, Activity activity);

    void release();

    void setPendantGray(boolean z);

    void showPendant(boolean z, boolean z2);

    void startPendantCount();

    void stopPendantCount();

    void tryHideArrowAndShowPendant();

    void tryHidePendantAndShowArrow();

    void tryStartPendantCount();

    void updateCoolDownTimeStamp(long j);

    void updateFromPage(String str);

    void updatePendantState(PendantState pendantState, boolean z);

    void updateProgress(float f);

    void updateShowScene(String str);

    void updateText(String str);

    void updateTotalCount(long j);

    void updateTotalCountByProp(long j, float f);
}
