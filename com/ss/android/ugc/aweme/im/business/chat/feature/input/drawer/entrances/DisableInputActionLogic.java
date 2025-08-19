package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances;

import X.C1722330uoO;
import X.C970100bF7;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoManager;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public final class DisableInputActionLogic extends NestedRipsLogic<C970100bF7> implements DisableInputActionApi {
    public final MutableLiveData<Boolean> data;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.DisableInputActionApi
    public LiveData<Boolean> exposeState() {
        return this.data;
    }

    public final MutableLiveData<Boolean> getData() {
        return this.data;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        boolean zBooleanValue;
        super.onCreate();
        Boolean bool = (Boolean) getInjectionAware().LIZ(Boolean.class, "showStrangerBar");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        check(Boolean.valueOf(zBooleanValue));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onCreateOpt() {
        boolean zBooleanValue;
        super.onCreateOpt();
        Boolean bool = (Boolean) getInjectionAware().LIZ(Boolean.class, "showStrangerBar");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        check(Boolean.valueOf(zBooleanValue));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisableInputActionLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.data = new MutableLiveData<>(Boolean.valueOf(ImBanInfoManager.LIZIZ()));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.DisableInputActionApi
    public void check(Boolean bool) {
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().LIZ(SessionInfo.class, null);
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (sessionInfo != null) {
            booleanRef.element = C1722330uoO.LIZ(Boolean.FALSE, sessionInfo.getConversationId());
        }
        this.data.setValue(Boolean.valueOf(ImBanInfoManager.LIZIZ()));
        setState(new ALambdaS496S0200000_23(booleanRef, bool, 53));
    }
}
