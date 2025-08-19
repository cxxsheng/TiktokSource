package org.chromium.mpa;

import X.InterfaceC2377951Hw6;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.reflect.Reflect;
import com.ttnet.org.chromium.net.CronetEngine;
import com.ttnet.org.chromium.net.TTMpaService;
import java.util.List;
import org.chromium.CronetClient;
import org.chromium.mpa.CronetMpaServiceImpl;

/* loaded from: classes49.dex */
public class CronetMpaServiceImpl {
    public CronetEngine mCronetEngine;
    public InterfaceC2377951Hw6 mOuterAccAddressCallback;
    public InterfaceC2377951Hw6 mOuterInitCallback;
    public TTMpaService mTTNetMpaService;
    public TTMpaService.ICallback mCronetInitCallback = new TTMpaService.ICallback() { // from class: X.1Hw4
        @Override // com.ttnet.org.chromium.net.TTMpaService.ICallback
        public final void onFinish(boolean z, String str) {
            this.LIZ.getClass();
        }
    };
    public TTMpaService.ICallback mCronetAccAddressCallback = new TTMpaService.ICallback() { // from class: X.1Hw5
        @Override // com.ttnet.org.chromium.net.TTMpaService.ICallback
        public final void onFinish(boolean z, String str) {
            synchronized (CronetMpaServiceImpl.class) {
                this.LIZ.getClass();
            }
        }
    };

    public void start() {
        TTMpaService tTMpaService = this.mTTNetMpaService;
        if (tTMpaService != null) {
            tTMpaService.start();
        }
    }

    public void stop() {
        TTMpaService tTMpaService = this.mTTNetMpaService;
        if (tTMpaService != null) {
            tTMpaService.stop();
        }
    }

    private boolean createMpaService() {
        if (!loadCronetKernel()) {
            return false;
        }
        if (this.mTTNetMpaService == null) {
            this.mTTNetMpaService = this.mCronetEngine.createTTMpaService();
            return true;
        }
        return true;
    }

    private boolean loadCronetKernel() {
        if (this.mCronetEngine != null) {
            return true;
        }
        try {
            Reflect.on(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ttnet.TTNetInit").newInstance()).call("preInitCronetKernel");
            CronetEngine cronetEngine = CronetClient.getCronetEngine();
            this.mCronetEngine = cronetEngine;
            if (cronetEngine != null) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    public void init(InterfaceC2377951Hw6 interfaceC2377951Hw6) {
        if (!createMpaService()) {
            interfaceC2377951Hw6.onFinish();
        } else {
            this.mTTNetMpaService.init(this.mCronetInitCallback);
        }
    }

    public void command(String str, String str2) {
        TTMpaService tTMpaService = this.mTTNetMpaService;
        if (tTMpaService != null) {
            tTMpaService.command(str, str2);
        }
    }

    public void setAccAddress(List<String> list, InterfaceC2377951Hw6 interfaceC2377951Hw6) {
        if (this.mTTNetMpaService != null) {
            synchronized (CronetMpaServiceImpl.class) {
            }
            this.mTTNetMpaService.setAccAddress(list, this.mCronetAccAddressCallback);
        } else if (interfaceC2377951Hw6 != null) {
            interfaceC2377951Hw6.onFinish();
        }
    }
}
