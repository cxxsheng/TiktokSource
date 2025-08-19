package com.ss.android.ugc.aweme.innerpush.tools;

import com.ss.android.ugc.aweme.innerpush.api.callback.InnerPushMessageStateCallback;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class StateCallbackManager {
    public static final StateCallbackManager INSTANCE = new StateCallbackManager();
    public static volatile InnerPushMessageStateCallback pushMessageStateCallback;

    public final InnerPushMessageStateCallback getCallback() {
        if (pushMessageStateCallback == null) {
            pushMessageStateCallback = new InnerPushMessageStateCallback() { // from class: com.ss.android.ugc.aweme.innerpush.tools.StateCallbackManager.getCallback.1
                @Override // com.ss.android.ugc.aweme.innerpush.api.callback.InnerPushMessageStateCallback
                public void onChange(InnerPushMessage innerPushMessage, InnerPushMessageStateCallback.State state) {
                    Intrinsics.checkNotNullParameter(state, "state");
                }
            };
        }
        InnerPushMessageStateCallback innerPushMessageStateCallback = pushMessageStateCallback;
        Intrinsics.checkNotNull(innerPushMessageStateCallback);
        return innerPushMessageStateCallback;
    }

    public final void setCallback(InnerPushMessageStateCallback innerPushMessageStateCallback) {
        pushMessageStateCallback = innerPushMessageStateCallback;
    }
}
