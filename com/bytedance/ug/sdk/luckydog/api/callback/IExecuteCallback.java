package com.bytedance.ug.sdk.luckydog.api.callback;

import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;

/* loaded from: classes19.dex */
public interface IExecuteCallback {
    void onComplete(ActionTaskModel actionTaskModel);

    void onFailure(ActionTaskModel actionTaskModel, String str);

    void onOpenResult(ActionTaskModel actionTaskModel, boolean z, String str, boolean z2);

    void onUpdate(ActionTaskModel actionTaskModel);

    public static final class DefaultImpls {
        public static /* synthetic */ void onOpenResult$default(IExecuteCallback iExecuteCallback, ActionTaskModel actionTaskModel, boolean z, String str, boolean z2, int i, Object obj) {
            if (obj == null) {
                if ((i & 8) != 0) {
                    z2 = true;
                }
                iExecuteCallback.onOpenResult(actionTaskModel, z, str, z2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onOpenResult");
        }
    }
}
