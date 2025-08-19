package com.ss.android.ugc.campaign.api.coin;

import X.C1107550eoo;
import X.C1107600eot;
import X.C1107670ep0;
import X.C1291480jbT;
import X.C894903Uy;
import X.InterfaceC1107320eoR;
import X.InterfaceC1115790f26;
import X.InterfaceC1128750fN0;
import X.InterfaceC1292220jcf;
import android.content.Context;
import android.graphics.Rect;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.google.gson.JsonObject;
import com.ss.android.ugc.campaign.api.coin.CoinEntryType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ICoinManagerDefault implements ICoinGlobalManager {
    @Override // com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager
    public void afterBoot() {
    }

    @Override // X.InterfaceC1107320eoR
    public void attachView(Context context, ViewGroup root) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(root, "root");
    }

    @Override // X.InterfaceC1107320eoR
    public void avoid() {
    }

    @Override // X.InterfaceC1107320eoR
    public void cancelTimer(boolean z) {
    }

    public void clearCrowdLocalSp() {
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager
    public void clearManagers(Fragment containerFragment, C1107600eot c1107600eot) {
        Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager
    public boolean curPageOpt() {
        return true;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager
    public void eventShowFunnel(String reason, String enter) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(enter, "enter");
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager
    public Rect getCoinPendantPosition() {
        return null;
    }

    @Override // X.InterfaceC1107320eoR
    public String getCoinVersion() {
        return "";
    }

    @Override // X.InterfaceC1107320eoR
    public CoinEntryType getEntryType() {
        return null;
    }

    @Override // X.InterfaceC1107320eoR
    public JsonObject getGoldFeature() {
        return null;
    }

    public List<InterfaceC1107320eoR> getPendantManagers() {
        return null;
    }

    public boolean getTeenModeTurnOffStatus() {
        return false;
    }

    public InterfaceC1128750fN0 getTimerState() {
        return null;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager
    public C1107670ep0 getUnloginCoinPendantConfig() {
        return null;
    }

    public String getUserStatus() {
        return "";
    }

    public void hideCoin() {
    }

    @Override // X.InterfaceC1107320eoR
    public void hideFromCrowIncentive() {
    }

    @Override // X.InterfaceC1107320eoR
    public boolean inServerTime() {
        return false;
    }

    @Override // X.InterfaceC1107320eoR
    public boolean isCoinUsable() {
        return false;
    }

    @Override // X.InterfaceC1107320eoR
    public boolean isCoinVisible() {
        return false;
    }

    @Override // X.InterfaceC1107320eoR
    public boolean isUserClose() {
        return true;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager, X.InterfaceC1107320eoR
    public void onClickBubbleEvent(String str) {
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager, X.InterfaceC1107320eoR
    public void onShowBubbleEvent(String str) {
    }

    public void pendantManagerDestroy() {
    }

    public void removeCoinManager(InterfaceC1107320eoR manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
    }

    @Override // X.InterfaceC1107320eoR
    public int restartCoinTask(long j, boolean z) {
        return -1;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager
    public void setTeenModeTurnOffStatus(boolean z) {
    }

    @Override // X.InterfaceC1107320eoR
    public boolean setUserClose(boolean z, boolean z2, boolean z3) {
        return false;
    }

    public void showCoin() {
    }

    public void showProgress(float f) {
    }

    @Override // X.InterfaceC1107320eoR
    public void tryShowBubble(C1107550eoo c1107550eoo) {
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager
    public InterfaceC1292220jcf createNetworkPartner() {
        return new InterfaceC1115790f26() { // from class: com.ss.android.ugc.campaign.api.coin.ICoinManagerDefault.createNetworkPartner.1
            @Override // X.InterfaceC1115790f26
            public final void LIZJ(C1291480jbT<?> response, NetworkChain chain) {
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(chain, "chain");
            }

            @Override // X.InterfaceC1292220jcf
            public final String LJIIIIZZ() {
                return C894903Uy.LIZ(this);
            }
        };
    }

    @Override // X.InterfaceC1107320eoR
    public void updatePendantData(String pendantData) {
        Intrinsics.checkNotNullParameter(pendantData, "pendantData");
    }

    @Override // X.InterfaceC1107320eoR
    public void changePendantStatus(int i, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager
    public InterfaceC1107320eoR newCoinPendantManager(LifecycleOwner lifecycleOwner, Fragment containerFragment) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
        return new InterfaceC1107320eoR() { // from class: X.0eoU
            @Override // X.InterfaceC1107320eoR
            public final void attachView(Context context, ViewGroup root) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(root, "root");
            }

            @Override // X.InterfaceC1107320eoR
            public final void avoid() {
            }

            @Override // X.InterfaceC1107320eoR
            public final void cancelTimer(boolean z) {
            }

            @Override // X.InterfaceC1107320eoR
            public final String getCoinVersion() {
                return "";
            }

            @Override // X.InterfaceC1107320eoR
            public final CoinEntryType getEntryType() {
                return null;
            }

            @Override // X.InterfaceC1107320eoR
            public final JsonObject getGoldFeature() {
                return null;
            }

            @Override // X.InterfaceC1107320eoR
            public final void hideFromCrowIncentive() {
            }

            @Override // X.InterfaceC1107320eoR
            public final boolean inServerTime() {
                return false;
            }

            @Override // X.InterfaceC1107320eoR
            public final boolean isCoinUsable() {
                return false;
            }

            @Override // X.InterfaceC1107320eoR
            public final boolean isCoinVisible() {
                return false;
            }

            @Override // X.InterfaceC1107320eoR
            public final boolean isUserClose() {
                return false;
            }

            @Override // X.InterfaceC1107320eoR
            public void onClickBubbleEvent(String str) {
            }

            @Override // X.InterfaceC1107320eoR
            public void onShowBubbleEvent(String str) {
            }

            @Override // X.InterfaceC1107320eoR
            public final int restartCoinTask(long j, boolean z) {
                return -1;
            }

            @Override // X.InterfaceC1107320eoR
            public final boolean setUserClose(boolean z, boolean z2, boolean z3) {
                return false;
            }

            @Override // X.InterfaceC1107320eoR
            public final void tryShowBubble(C1107550eoo c1107550eoo) {
            }

            @Override // X.InterfaceC1107320eoR
            public final void updatePendantData(String pendantData) {
                Intrinsics.checkNotNullParameter(pendantData, "pendantData");
            }

            @Override // X.InterfaceC1107320eoR
            public final void changePendantStatus(int i, String enterFrom) {
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            }
        };
    }
}
