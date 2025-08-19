package com.bytedance.ies.mvp.presenter;

import X.C033L;
import X.C2285241EQd;
import Y.ACallableS140S0200000_49;
import android.os.Handler;
import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;

/* loaded from: classes46.dex */
public abstract class MvpPresenter<T, V extends C033L<T>> implements WeakHandler.IHandler {
    public boolean isLoading;
    public Handler mHandler;
    public V mMvpView;

    public void attachView(V v) {
    }

    public void detachView() {
    }

    public abstract T doWork(Object... objArr);

    public MvpPresenter() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "MvpPresenter_<init>_mHandler");
        this.mHandler = weakHandler;
    }

    public boolean execute(Object... objArr) {
        return executeWithForceTag(false, objArr);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        if (message.what == 1001) {
            this.isLoading = false;
        }
    }

    public boolean executeWithForceTag(boolean z, Object... objArr) {
        if (this.isLoading && !z) {
            return false;
        }
        this.isLoading = true;
        C2285241EQd.LIZIZ().LIZ(this.mHandler, new ACallableS140S0200000_49(objArr, this, 0), 1001);
        return true;
    }
}
