package com.bytedance.bdp.bdpbase.ipc;

import X.C2270041DmR;
import X.C2270161Dmd;
import android.content.Context;
import android.content.Intent;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;

/* loaded from: classes4.dex */
public interface BdpIPC {

    /* loaded from: classes46.dex */
    public interface BindCallback {
        void binderDied();

        boolean isBindEnable();

        void onBind(boolean z);

        void onRemoteCallException(boolean z, Exception exc, String str, String str2);

        void onUnBind();
    }

    public interface IntentConfig {
        void config(Intent intent);
    }

    void bind();

    <T extends IpcInterface> T create(Class<T> cls);

    boolean isConnected();

    void setBindCallback(BindCallback bindCallback);

    void setIntentConfig(IntentConfig intentConfig);

    void unbind();

    public static final class Builder {
        public String mAction;
        public String mClassName;
        public Context mContext;
        public IDispatcher mDispatcher;
        public String mPackageName;

        public BdpIPC build() {
            if (C2270161Dmd.LJIIJ(this.mPackageName)) {
                this.mPackageName = this.mContext.getPackageName();
            }
            if (!C2270161Dmd.LJIIJ(this.mPackageName)) {
                if (C2270161Dmd.LJIIJ(this.mAction) && C2270161Dmd.LJIIJ(this.mClassName)) {
                    throw new IllegalStateException("You must set one of the action or className.");
                }
                if (this.mDispatcher == null) {
                    this.mDispatcher = new IDispatcher() { // from class: X.0Ivw
                        @Override // com.bytedance.bdp.bdpbase.ipc.IDispatcher
                        public final void enqueue(Runnable runnable) {
                            BdpPool.executeQuickly(runnable);
                        }
                    };
                }
                return new C2270041DmR(this.mContext, this.mPackageName, this.mAction, this.mClassName, this.mDispatcher);
            }
            throw new IllegalStateException("Package name required.");
        }

        public Builder action(String str) {
            this.mAction = str;
            return this;
        }

        public Builder className(String str) {
            this.mClassName = str;
            return this;
        }

        public Builder dispatcher(IDispatcher iDispatcher) {
            this.mDispatcher = iDispatcher;
            return this;
        }

        public Builder packageName(String str) {
            this.mPackageName = str;
            return this;
        }

        public Builder(Context context) {
            this.mContext = context.getApplicationContext();
        }
    }
}
