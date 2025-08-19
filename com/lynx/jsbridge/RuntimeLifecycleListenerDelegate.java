package com.lynx.jsbridge;

import X.InterfaceC2292721Ehv;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.utils.CallStackUtil;
import java.lang.ref.WeakReference;

/* loaded from: classes46.dex */
public class RuntimeLifecycleListenerDelegate implements InterfaceC2292721Ehv {
    public InterfaceC2292721Ehv mListener;
    public final WeakReference<LynxContext> mLynxContextWeak;

    @Override // X.InterfaceC2292721Ehv
    public void onRuntimeDetach() {
        InterfaceC2292721Ehv interfaceC2292721Ehv = this.mListener;
        if (interfaceC2292721Ehv != null) {
            try {
                interfaceC2292721Ehv.onRuntimeDetach();
            } catch (Exception e) {
                onError(e);
            }
        }
    }

    @Override // X.InterfaceC2292721Ehv
    public void onRuntimeAttach(long j) {
        InterfaceC2292721Ehv interfaceC2292721Ehv = this.mListener;
        if (interfaceC2292721Ehv != null) {
            try {
                interfaceC2292721Ehv.onRuntimeAttach(j);
            } catch (Exception e) {
                onError(e);
            }
        }
    }

    private void onError(Exception exc) {
        LLog.e("RuntimeListenerDelegate", exc.toString());
        LynxContext lynxContext = this.mLynxContextWeak.get();
        if (lynxContext != null) {
            String stackTraceStringTrimmed = CallStackUtil.getStackTraceStringTrimmed(exc);
            LynxError lynxError = new LynxError(20301, exc.getMessage());
            lynxError.setCallStack(stackTraceStringTrimmed);
            lynxContext.handleLynxError(lynxError);
        }
    }

    public RuntimeLifecycleListenerDelegate(WeakReference<LynxContext> weakReference, InterfaceC2292721Ehv interfaceC2292721Ehv) {
        this.mLynxContextWeak = weakReference;
        this.mListener = interfaceC2292721Ehv;
    }
}
