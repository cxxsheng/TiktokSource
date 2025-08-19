package com.ss.android.ugc.aweme.im.business.chat.feature.title.component;

import X.AbstractC1721480un1;
import X.C1708080uRP;
import X.C1721490un2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes29.dex */
public class ChatCallLogical extends BasicRipsLogic<C1708080uRP> {
    public final StateFlow<AbstractC1721480un1> callIcon;
    public final StateFlow<Boolean> onlineState;

    public void startAudioCall() {
    }

    public void startMergeCall() {
    }

    public void startVideoCall() {
    }

    public StateFlow<AbstractC1721480un1> getCallIcon() {
        return this.callIcon;
    }

    public StateFlow<Boolean> getOnlineState() {
        return this.onlineState;
    }

    public final String getLogOnline() {
        if (!UserActiveStatusManager.LJIJJ()) {
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
        if (getOnlineState().getValue().booleanValue()) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        new ALambdaS865S0100000_34(getCallIcon().getValue(), 380);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = null;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatCallLogical(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.callIcon = StateFlowKt.MutableStateFlow(C1721490un2.LIZ);
        this.onlineState = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    }
}
