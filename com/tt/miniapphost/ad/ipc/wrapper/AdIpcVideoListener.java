package com.tt.miniapphost.ad.ipc.wrapper;

import X.InterfaceC215108190d;
import android.app.Activity;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.VideoAd;
import com.tt.miniapphost.ad.ipc.AdIpcActivity;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class AdIpcVideoListener implements InterfaceC215108190d {
    public InterfaceC215108190d mTarget;

    public interface Holder {
        public static final AdIpcVideoListener INSTANCE = new AdIpcVideoListener();
    }

    public static AdIpcVideoListener mainProxy() {
        return Holder.INSTANCE;
    }

    public AdIpcVideoListener() {
    }

    public static InterfaceC215108190d newChildProxy() {
        return new InterfaceC215108190d() { // from class: com.tt.miniapphost.ad.ipc.wrapper.AdIpcVideoListener.1
            @Override // X.InterfaceC215108190d
            public void openCreative(Activity activity, BaseAd baseAd, JSONObject jSONObject) {
            }

            @Override // X.InterfaceC215108190d
            public void preloadForm(Activity activity, BaseAd baseAd) {
            }

            @Override // X.InterfaceC215108190d
            public void openVideoDetail(Activity activity, VideoAd videoAd) {
                AdIpcActivity.openVideoDetail(activity, videoAd);
            }
        };
    }

    public void setTarget(InterfaceC215108190d interfaceC215108190d) {
        this.mTarget = interfaceC215108190d;
    }

    @Override // X.InterfaceC215108190d
    public void openVideoDetail(Activity activity, VideoAd videoAd) {
        InterfaceC215108190d interfaceC215108190d = this.mTarget;
        if (interfaceC215108190d != null) {
            interfaceC215108190d.openVideoDetail(activity, videoAd);
        }
    }

    @Override // X.InterfaceC215108190d
    public void preloadForm(Activity activity, BaseAd baseAd) {
        InterfaceC215108190d interfaceC215108190d = this.mTarget;
        if (interfaceC215108190d != null) {
            interfaceC215108190d.preloadForm(activity, baseAd);
        }
    }

    @Override // X.InterfaceC215108190d
    public void openCreative(Activity activity, BaseAd baseAd, JSONObject jSONObject) {
        InterfaceC215108190d interfaceC215108190d = this.mTarget;
        if (interfaceC215108190d != null) {
            interfaceC215108190d.openCreative(activity, baseAd, jSONObject);
        }
    }
}
