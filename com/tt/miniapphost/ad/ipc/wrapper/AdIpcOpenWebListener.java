package com.tt.miniapphost.ad.ipc.wrapper;

import X.InterfaceC21472918tw;
import android.content.Context;
import com.ss.android.excitingvideo.model.BaseAd;
import com.tt.miniapphost.ad.ipc.AdIpcActivity;

/* loaded from: classes40.dex */
public class AdIpcOpenWebListener implements InterfaceC21472918tw {
    public InterfaceC21472918tw mTarget;

    public interface Holder {
        public static final AdIpcOpenWebListener INSTANCE = new AdIpcOpenWebListener();
    }

    public static AdIpcOpenWebListener mainProxy() {
        return Holder.INSTANCE;
    }

    public AdIpcOpenWebListener() {
    }

    public static InterfaceC21472918tw newChildProxy() {
        return new InterfaceC21472918tw() { // from class: com.tt.miniapphost.ad.ipc.wrapper.AdIpcOpenWebListener.1
            @Override // com.ss.android.excitingvideo.IOpenWebListener
            public void openWebUrl(Context context, String str, String str2, String str3, String str4, BaseAd baseAd) {
                AdIpcActivity.openWebUrl(context, str, str2, str3, str4, baseAd);
            }
        };
    }

    public void setTarget(InterfaceC21472918tw interfaceC21472918tw) {
        this.mTarget = interfaceC21472918tw;
    }

    @Override // com.ss.android.excitingvideo.IOpenWebListener
    public void openWebUrl(Context context, String str, String str2, String str3, String str4, BaseAd baseAd) {
        InterfaceC21472918tw interfaceC21472918tw = this.mTarget;
        if (interfaceC21472918tw != null) {
            interfaceC21472918tw.openWebUrl(context, str, str2, str3, str4, baseAd);
        }
    }
}
