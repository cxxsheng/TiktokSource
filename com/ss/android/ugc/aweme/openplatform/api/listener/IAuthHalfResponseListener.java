package com.ss.android.ugc.aweme.openplatform.api.listener;

import com.bytedance.sdk.account.common.model.SendAuth$Response;

/* loaded from: classes48.dex */
public interface IAuthHalfResponseListener {
    void onCancel(SendAuth$Response sendAuth$Response, String str);

    void onError(SendAuth$Response sendAuth$Response, String str);

    void onSuccess(SendAuth$Response sendAuth$Response, String str);
}
