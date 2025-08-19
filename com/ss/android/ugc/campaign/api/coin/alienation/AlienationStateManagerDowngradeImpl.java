package com.ss.android.ugc.campaign.api.coin.alienation;

import X.C04CF;
import X.C04CG;
import X.C1010103qS;
import X.InterfaceC1021603sJ;
import X.InterfaceC1028803tT;
import X.InterfaceC1032403u3;
import X.InterfaceC1039503vC;
import X.InterfaceC1107320eoR;
import android.animation.AnimatorSet;
import android.content.Context;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.JsonObject;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AlienationStateManagerDowngradeImpl implements IAlienationStateManager {
    public final C1010103qS animationHelper = new InterfaceC1021603sJ() { // from class: X.03qS
        @Override // X.InterfaceC1021603sJ
        public final void LIZJ(View view, boolean z) {
        }

        @Override // X.InterfaceC1021603sJ
        public final void LIZLLL(C1135110fXG extendView, int i, CoinPendantConfBubble coinPendantConfBubble, boolean z, C1010403qV c1010403qV) {
            Intrinsics.checkNotNullParameter(extendView, "extendView");
        }

        @Override // X.InterfaceC1021603sJ
        public final void LJFF(View view) {
        }

        @Override // X.InterfaceC1021603sJ
        public final void LJI(int i, View view) {
        }

        @Override // X.InterfaceC1021603sJ
        public final void LJII(View pendantView, boolean z) {
            Intrinsics.checkNotNullParameter(pendantView, "pendantView");
        }

        @Override // X.InterfaceC1021603sJ
        public final C1135110fXG LIZIZ(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new C1135110fXG(context);
        }

        @Override // X.InterfaceC1021603sJ
        public final AnimatorSet LIZ(View view, Function1 onEnd, boolean z) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(onEnd, "onEnd");
            return new AnimatorSet();
        }

        @Override // X.InterfaceC1021603sJ
        public final AnimatorSet LJ(View view, boolean z, int i, int i2, Function1 onEnd) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(onEnd, "onEnd");
            return new AnimatorSet();
        }
    };
    public final C04CF eventHelper = new InterfaceC1028803tT() { // from class: X.04CF
        @Override // X.InterfaceC1028803tT
        public final void LIZ(int i, String content, Map logMap) {
            Intrinsics.checkNotNullParameter(logMap, "logMap");
            Intrinsics.checkNotNullParameter(content, "content");
        }

        @Override // X.InterfaceC1028803tT
        public final String LIZIZ() {
            return "";
        }

        @Override // X.InterfaceC1028803tT
        public final int LIZJ() {
            return 0;
        }

        @Override // X.InterfaceC1028803tT
        public final void LIZLLL() {
        }

        @Override // X.InterfaceC1028803tT
        public final void LJ(int i) {
        }

        @Override // X.InterfaceC1028803tT
        public final void LJFF(int i, boolean z, boolean z2) {
        }

        @Override // X.InterfaceC1028803tT
        public final JsonObject LJI() {
            return null;
        }

        @Override // X.InterfaceC1028803tT
        public final boolean LJII() {
            return false;
        }

        @Override // X.InterfaceC1028803tT
        public final void LJIIIIZZ() {
        }

        @Override // X.InterfaceC1028803tT
        public final void LJIIIZ(String content, Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(content, "content");
        }
    };

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public void addManager(InterfaceC1107320eoR coinManager) {
        Intrinsics.checkNotNullParameter(coinManager, "coinManager");
    }

    public void clearQuestionnaireBubbleShowSp() {
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public float dyProgress() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public Object findOwnerByPriority(int i) {
        return null;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public InterfaceC1107320eoR getCurrentCoinManager() {
        return null;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public String getPendantFoldState() {
        return ProfileManager.VERSION;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public boolean interceptCloseClick(View view) {
        return false;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public boolean interceptPendantClick(View view) {
        return false;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public void needDispatchUnLoginSlide() {
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public void needSlide() {
    }

    public void notifyCoinStyleChange(boolean z) {
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public void notifyCoinViewDragChange(int i) {
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public void notifyCoinViewStateChange(int i) {
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public void notifyDYCoinSlideFinish() {
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public void notifyDYCoinVisible(boolean z) {
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public InterfaceC1032403u3 pendantUIHelper() {
        return null;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public void progressChange(float f) {
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public void removeManager(InterfaceC1107320eoR coinManager) {
        Intrinsics.checkNotNullParameter(coinManager, "coinManager");
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public InterfaceC1039503vC router() {
        return null;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public boolean showCenterInExpand() {
        return false;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public boolean showNoCloseInPreCenter() {
        return false;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public void startTimerByBusiness(long j) {
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public void syncViewStateTo(C04CG view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public void tryRequestBusinessReplace(int i) {
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public InterfaceC1028803tT eventHelper() {
        return this.eventHelper;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public InterfaceC1021603sJ extendAnimationHelper() {
        return this.animationHelper;
    }
}
