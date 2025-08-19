package com.bytedance.android.livesdkapi.interact;

import android.app.Activity;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;

/* loaded from: classes34.dex */
public interface IVSInputDialog {

    public interface InputListener {
        void onDismiss(InputDraft inputDraft, boolean z);

        void onSendMessage(String str, Map<String, Object> map);
    }

    void dismissAllowingStateLoss();

    void dismissInputDialog();

    void hideSoftKeyBoard();

    void onSendFailed();

    void onSendSuccess();

    void setDataCenter(DataCenter dataCenter);

    void setInputListener(InputListener inputListener);

    void show(Activity activity, String str);

    void updateInput(String str);
}
