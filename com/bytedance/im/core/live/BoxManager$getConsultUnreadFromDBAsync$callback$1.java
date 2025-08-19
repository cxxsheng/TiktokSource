package com.bytedance.im.core.live;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.model.IMError;

/* loaded from: classes54.dex */
public final class BoxManager$getConsultUnreadFromDBAsync$callback$1<T> implements ITaskCallback {
    public final /* synthetic */ IRequestListener<Long> a;

    public BoxManager$getConsultUnreadFromDBAsync$callback$1(IRequestListener<Long> iRequestListener) {
        this.a = iRequestListener;
    }

    @Override // com.bytedance.im.core.internal.task.ITaskCallback
    public final void LLIIJI(Object obj) {
        if (obj != null) {
            IRequestListener<Long> iRequestListener = this.a;
            if (iRequestListener != null) {
                iRequestListener.onSuccess(obj);
                return;
            }
            return;
        }
        IRequestListener<Long> iRequestListener2 = this.a;
        if (iRequestListener2 == null) {
            return;
        }
        IMError iMError = IMError.LIZIZ().LIZ;
        iMError.LIZJ = "getByMessage unread error";
        iRequestListener2.onFailure(iMError);
    }
}
