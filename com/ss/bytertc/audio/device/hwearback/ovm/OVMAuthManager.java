package com.ss.bytertc.audio.device.hwearback.ovm;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.RXLogging;
import com.coremedia.iso.boxes.AuthorBox;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.bytertc.audio.device.base.ManufacturerChecker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes41.dex */
public class OVMAuthManager extends TransmitHandler {
    public static final Uri authUri = Uri.parse("content://com.oplus.ocs.out.OpenCapabilityThirdProvider/oplus");
    public static volatile OVMAuthManager sInstance;
    public List<AuthCallback> listenerList;
    public Messenger mAuthMessenger;
    public int mAuthResultCode;
    public Runnable notifyResultRunnable;

    public interface AuthCallback {
        void onResult(int i);
    }

    public static class CommonStatusCodes {
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            com_ss_bytertc_audio_device_hwearback_ovm_OVMAuthManager_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public OVMAuthManager() {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        this.mAuthResultCode = -2;
        this.mAuthMessenger = new Messenger(this);
        this.listenerList = new ArrayList();
        this.notifyResultRunnable = new Runnable() { // from class: X.1A3j
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$new$0();
            }
        };
    }

    private void notifyResult() {
        if (this.mAuthResultCode != -2) {
            QmiHandler.removeCallbacks2(this, this.notifyResultRunnable);
            postDelayed(this.notifyResultRunnable, 200L);
        }
    }

    public static OVMAuthManager getInstance() {
        if (sInstance == null) {
            synchronized (OVMAuthManager.class) {
                if (sInstance == null) {
                    OVMAuthManager oVMAuthManager = new OVMAuthManager();
                    QmiHandler.setName2(oVMAuthManager, "OVMAuthManager_getInstance_sInstance");
                    sInstance = oVMAuthManager;
                }
            }
        }
        return sInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.listenerList);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AuthCallback) it.next()).onResult(this.mAuthResultCode);
        }
    }

    public synchronized void removeCallback(AuthCallback authCallback) {
        this.listenerList.remove(authCallback);
    }

    public synchronized void addCallback(AuthCallback authCallback) {
        if (!this.listenerList.contains(authCallback)) {
            this.listenerList.add(authCallback);
        }
        notifyResult();
    }

    public void com_ss_bytertc_audio_device_hwearback_ovm_OVMAuthManager_fork_by_async_handleMessage(Message message) {
        super.handleMessage(message);
        synchronized (this) {
            Bundle data = message.getData();
            if (data == null) {
                RXLogging.e("OVMAuthManager", "handleMessage get bundle is null");
            } else {
                this.mAuthResultCode = data.getInt("result_code");
                notifyResult();
            }
        }
    }

    public void startAuth(Context context, String str) {
        if (ManufacturerChecker.getManufacturerType() == ManufacturerChecker.Type.OP) {
            Bundle bundle = new Bundle();
            bundle.putBinder("callback", this.mAuthMessenger.getBinder());
            this.mAuthResultCode = -2;
            try {
                GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(context.getContentResolver(), authUri, AuthorBox.TYPE, str, bundle);
                return;
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.hwe.ovm.ovm3", "staut1", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                RXLogging.i("OVMAuthManager", "url is not exist, do not need auth ");
                this.mAuthResultCode = -3;
                notifyResult();
                return;
            } catch (RuntimeException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.au.dev.hwe.ovm.ovm3", "staut1", "java/lang/RuntimeException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("auth error ");
                sb.append(e2.toString());
                RXLogging.e("OVMAuthManager", StringBuilderCache.release(sb));
                this.mAuthResultCode = -1;
                notifyResult();
                return;
            }
        }
        RXLogging.e("OVMAuthManager", "no need to auth");
        this.mAuthResultCode = 1001;
        notifyResult();
    }
}
