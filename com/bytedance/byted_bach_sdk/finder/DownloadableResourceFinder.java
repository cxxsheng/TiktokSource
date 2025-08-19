package com.bytedance.byted_bach_sdk.finder;

import android.content.Context;
import android.content.res.AssetManager;
import com.GlobalProxyLancet;
import java.io.File;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes6.dex */
public class DownloadableResourceFinder extends BachResourceFinder {
    public AssetManager m_assetMgr;
    public Context m_context;
    public HashMap<String, String> m_params;

    private native long nativeCreate(String str, String[] strArr, AssetManager assetManager);

    private native void nativeDestroy(long j);

    private native void nativeDownloadModels(long j, String[] strArr, ModelDownloadListener modelDownloadListener);

    public void finalize() throws Throwable {
        super.finalize();
        destroy();
    }

    @Override // com.bytedance.byted_bach_sdk.finder.BachResourceFinder
    public void destroy() {
        if (this.isDestroyed) {
            return;
        }
        this.isDestroyed = true;
        nativeDestroy(this.m_nativePtr);
    }

    private void init() {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(this.m_context), "model");
        String[] strArr = new String[this.m_params.size() * 2];
        int i = 0;
        for (String str : this.m_params.keySet()) {
            int i2 = i * 2;
            strArr[i2] = str;
            strArr[i2 + 1] = this.m_params.get(str);
            i++;
        }
        this.m_nativePtr = nativeCreate(file.getAbsolutePath(), strArr, this.m_assetMgr);
    }

    public void downloadModels(List<String> list, ModelDownloadListener modelDownloadListener) {
        String[] strArr = new String[list.size()];
        list.toArray(strArr);
        nativeDownloadModels(this.m_nativePtr, strArr, modelDownloadListener);
    }

    public DownloadableResourceFinder(Context context, HashMap<String, String> map) {
        this.m_assetMgr = context.getAssets();
        this.m_context = context;
        this.m_params = map;
        init();
    }
}
