package com.ss.android.ugc.campaign.api.coin.alienation;

import X.C04CG;
import X.InterfaceC1021603sJ;
import X.InterfaceC1028803tT;
import X.InterfaceC1032403u3;
import X.InterfaceC1039503vC;
import X.InterfaceC1107320eoR;
import android.view.View;

/* loaded from: classes12.dex */
public interface IAlienationStateManager {
    void addManager(InterfaceC1107320eoR interfaceC1107320eoR);

    float dyProgress();

    InterfaceC1028803tT eventHelper();

    InterfaceC1021603sJ extendAnimationHelper();

    Object findOwnerByPriority(int i);

    InterfaceC1107320eoR getCurrentCoinManager();

    String getPendantFoldState();

    boolean interceptCloseClick(View view);

    boolean interceptPendantClick(View view);

    void needDispatchUnLoginSlide();

    void needSlide();

    void notifyCoinViewDragChange(int i);

    void notifyCoinViewStateChange(int i);

    void notifyDYCoinSlideFinish();

    void notifyDYCoinVisible(boolean z);

    InterfaceC1032403u3 pendantUIHelper();

    void progressChange(float f);

    void removeManager(InterfaceC1107320eoR interfaceC1107320eoR);

    InterfaceC1039503vC router();

    boolean showCenterInExpand();

    boolean showNoCloseInPreCenter();

    void startTimerByBusiness(long j);

    void syncViewStateTo(C04CG c04cg);

    void tryRequestBusinessReplace(int i);
}
