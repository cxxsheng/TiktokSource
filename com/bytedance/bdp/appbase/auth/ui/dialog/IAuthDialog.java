package com.bytedance.bdp.appbase.auth.ui.dialog;

import android.view.View;
import com.bytedance.bdp.appbase.auth.constant.AuthEvent;
import com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public interface IAuthDialog {

    public interface OnAuthEventListener {
        void onAuthEvent(IAuthDialog iAuthDialog, AuthEvent authEvent, JSONObject jSONObject);
    }

    void dismiss();

    View getContentView();

    void setEventListener(OnAuthEventListener onAuthEventListener);

    void setResultListener(AppAuthResultListener appAuthResultListener);

    void show();
}
