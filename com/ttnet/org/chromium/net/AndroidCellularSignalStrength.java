package com.ttnet.org.chromium.net;

import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ttnet.org.chromium.base.ApplicationStatus;
import com.ttnet.org.chromium.base.ContextUtils;
import com.ttnet.org.chromium.base.ThreadUtils;

/* loaded from: classes3.dex */
public class AndroidCellularSignalStrength {
    public static final AndroidCellularSignalStrength sInstance = new AndroidCellularSignalStrength();
    public volatile int mSignalLevel = Integer.MIN_VALUE;

    public class CellStateListener extends PhoneStateListener implements ApplicationStatus.ApplicationStateListener {
        public static final /* synthetic */ boolean $assertionsDisabled = false;
        public final TelephonyManager mTelephonyManager;

        /* renamed from: com_ttnet_org_chromium_net_AndroidCellularSignalStrength$CellStateListener_-2132378087_android_telephony_TelephonyManager_listen, reason: not valid java name */
        public static void m1081x925083d3(TelephonyManager telephonyManager, PhoneStateListener phoneStateListener, int i) {
            if (HeliosOptimize.shouldSkip(100913, telephonyManager)) {
                telephonyManager.listen(phoneStateListener, i);
                return;
            }
            Object[] objArr = {phoneStateListener, Integer.valueOf(i)};
            if (HeliosOptimize.shouldSkip(100913, telephonyManager, objArr)) {
                telephonyManager.listen(phoneStateListener, i);
                return;
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/telephony/PhoneStateListener;I)V");
            extraInfo.setHashTokenValue(-2132378087);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(100913, "android/telephony/TelephonyManager", "listen", telephonyManager, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
            telephonyManager.listen(phoneStateListener, i);
        }

        /* renamed from: com_ttnet_org_chromium_net_AndroidCellularSignalStrength$CellStateListener_-523151307_android_telephony_TelephonyManager_getSimState, reason: not valid java name */
        public static int m1082x3743eb38(TelephonyManager telephonyManager) {
            if (HeliosOptimize.shouldSkip(102048, telephonyManager)) {
                return telephonyManager.getSimState();
            }
            Object[] objArr = new Object[0];
            if (HeliosOptimize.shouldSkip(102048, telephonyManager, objArr)) {
                return telephonyManager.getSimState();
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "()I");
            extraInfo.setHashTokenValue(-523151307);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(102048, "android/telephony/TelephonyManager", "getSimState", telephonyManager, objArr, "int", extraInfo);
            return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : telephonyManager.getSimState();
        }

        /* renamed from: com_ttnet_org_chromium_net_AndroidCellularSignalStrength$CellStateListener_-606149710_android_telephony_TelephonyManager_listen, reason: not valid java name */
        public static void m1083x37e17b58(TelephonyManager telephonyManager, PhoneStateListener phoneStateListener, int i) {
            if (HeliosOptimize.shouldSkip(100913, telephonyManager)) {
                telephonyManager.listen(phoneStateListener, i);
                return;
            }
            Object[] objArr = {phoneStateListener, Integer.valueOf(i)};
            if (HeliosOptimize.shouldSkip(100913, telephonyManager, objArr)) {
                telephonyManager.listen(phoneStateListener, i);
                return;
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/telephony/PhoneStateListener;I)V");
            extraInfo.setHashTokenValue(-606149710);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(100913, "android/telephony/TelephonyManager", "listen", telephonyManager, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
            telephonyManager.listen(phoneStateListener, i);
        }

        private void register() {
            m1081x925083d3(this.mTelephonyManager, this, 256);
        }

        private void unregister() {
            AndroidCellularSignalStrength.this.mSignalLevel = Integer.MIN_VALUE;
            m1083x37e17b58(this.mTelephonyManager, this, 0);
        }

        @Override // com.ttnet.org.chromium.base.ApplicationStatus.ApplicationStateListener
        public void onApplicationStateChange(int i) {
            if (i == 1) {
                register();
            } else {
                if (i != 2) {
                    return;
                }
                unregister();
            }
        }

        @Override // android.telephony.PhoneStateListener
        public void onSignalStrengthsChanged(SignalStrength signalStrength) {
            if (ApplicationStatus.getStateForApplication() != 1) {
                return;
            }
            try {
                AndroidCellularSignalStrength.this.mSignalLevel = signalStrength.getLevel();
            } catch (SecurityException unused) {
                AndroidCellularSignalStrength.this.mSignalLevel = Integer.MIN_VALUE;
            }
        }

        public CellStateListener() {
            ThreadUtils.assertOnBackgroundThread();
            TelephonyManager telephonyManager = (TelephonyManager) ContextUtils.getApplicationContext().getSystemService("phone");
            this.mTelephonyManager = telephonyManager;
            if (m1082x3743eb38(telephonyManager) != 5) {
                return;
            }
            ApplicationStatus.registerApplicationStateListener(this);
            onApplicationStateChange(ApplicationStatus.getStateForApplication());
        }
    }

    public static int getSignalStrengthLevel() {
        return sInstance.mSignalLevel;
    }

    public AndroidCellularSignalStrength() {
        if (TTAppSecurityManager.getInstance().isUserPrivacyRestrictionEnabled()) {
            return;
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("AndroidCellularSignalStrength");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "AndroidCellularSignalStrength_<init>");
        transmitHandler.post(new Runnable() { // from class: com.ttnet.org.chromium.net.AndroidCellularSignalStrength.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AndroidCellularSignalStrength.this.new CellStateListener();
            }
        });
    }
}
