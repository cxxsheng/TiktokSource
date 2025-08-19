package com.ttnet.org.chromium.net;

/* loaded from: classes3.dex */
public final class TTAppSecurityManager {
    public static final String TAG = "TTAppSecurityManager";
    public static volatile TTAppSecurityManager sInstance;
    public ITTSystemApiSandbox mSystemApiSandbox;

    public interface ITTSystemApiSandbox {
        String getNetworkOperator();

        String getSimOperator();

        int getWifiFrequency();

        int getWifiRssi();
    }

    public interface Natives {
        boolean isTTPRestrictionEnabled();

        boolean isUserPrivacyRestrictionEnabled();
    }

    public String getNetworkOperator() {
        ITTSystemApiSandbox iTTSystemApiSandbox = this.mSystemApiSandbox;
        if (iTTSystemApiSandbox == null) {
            return "";
        }
        return iTTSystemApiSandbox.getNetworkOperator();
    }

    public String getSimOperator() {
        ITTSystemApiSandbox iTTSystemApiSandbox = this.mSystemApiSandbox;
        if (iTTSystemApiSandbox == null) {
            return "";
        }
        return iTTSystemApiSandbox.getSimOperator();
    }

    public int getWifiFrequency() {
        ITTSystemApiSandbox iTTSystemApiSandbox = this.mSystemApiSandbox;
        if (iTTSystemApiSandbox == null) {
            return 0;
        }
        return iTTSystemApiSandbox.getWifiFrequency();
    }

    public int getWifiRssi() {
        ITTSystemApiSandbox iTTSystemApiSandbox = this.mSystemApiSandbox;
        if (iTTSystemApiSandbox == null) {
            return 0;
        }
        return iTTSystemApiSandbox.getWifiRssi();
    }

    public boolean isTTPRestrictionEnabled() {
        return TTAppSecurityManagerJni.get().isTTPRestrictionEnabled();
    }

    public boolean isUserPrivacyRestrictionEnabled() {
        return TTAppSecurityManagerJni.get().isUserPrivacyRestrictionEnabled();
    }

    public static TTAppSecurityManager getInstance() {
        if (sInstance == null) {
            synchronized (TTAppSecurityManager.class) {
                if (sInstance == null) {
                    sInstance = new TTAppSecurityManager();
                }
            }
        }
        return sInstance;
    }

    public void setSystemApiSandbox(ITTSystemApiSandbox iTTSystemApiSandbox) {
        this.mSystemApiSandbox = iTTSystemApiSandbox;
    }
}
