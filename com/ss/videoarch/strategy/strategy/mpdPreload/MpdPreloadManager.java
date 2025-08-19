package com.ss.videoarch.strategy.strategy.mpdPreload;

import android.content.Context;
import com.ss.videoarch.strategy.strategy.networkStrategy.SettingsManager;
import com.ss.videoarch.strategy.utils.VeLSUtils;

/* loaded from: classes3.dex */
public class MpdPreloadManager {
    public Context mContext;
    public Boolean mInitialized;

    public static class MpdPreloadManagerInstance {
        public static final MpdPreloadManager mInstance = new MpdPreloadManager();
    }

    private native void nativeInit();

    public MpdPreloadManager() {
        this.mInitialized = Boolean.FALSE;
    }

    public static synchronized MpdPreloadManager getInstance() {
        return MpdPreloadManagerInstance.mInstance;
    }

    private void loadNative() {
        if (this.mInitialized.booleanValue() || !VeLSUtils.isLoadSoSuccess()) {
            return;
        }
        SettingsManager.getInstance();
        nativeInit();
        this.mInitialized = Boolean.TRUE;
    }

    public synchronized void init(Context context) {
        if (this.mContext != context) {
            this.mContext = context;
        }
        loadNative();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String GetPreloadInfo(java.lang.String r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.strategy.strategy.mpdPreload.MpdPreloadManager.GetPreloadInfo(java.lang.String):java.lang.String");
    }
}
