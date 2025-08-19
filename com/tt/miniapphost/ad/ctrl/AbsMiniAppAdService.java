package com.tt.miniapphost.ad.ctrl;

import android.app.Activity;
import android.view.KeyEvent;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.ad.context.AdContext;
import com.tt.miniapp.ad.context.AdContextService;
import com.tt.miniapp.ad.manager.MiniAppAdManager;
import com.tt.miniapphost.ad.manager.impl.MiniAppAdManagerImpl;

/* loaded from: classes43.dex */
public abstract class AbsMiniAppAdService {
    public final MiniAppAdManager.Callback mCallback;
    public final MiniAppAdManagerImpl mMiniAppAdManager;

    public String getAdFrom() {
        return "applet";
    }

    public AdContext getAdContext() {
        return this.mCallback;
    }

    public Activity getActivity() {
        return getAppContext().getCurrentActivity();
    }

    public AdContextService getAdContextService() {
        return (AdContextService) getAppContext().getService(AdContextService.class);
    }

    public BdpAppContext getAppContext() {
        return getAdContext().getAppContext();
    }

    public ViewGroup getVideoAdContainer() {
        KeyEvent.Callback videoAdContainer = this.mCallback.getVideoAdContainer();
        if (videoAdContainer == null && getActivity() != null) {
            videoAdContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getActivity().getWindow());
        }
        if (videoAdContainer instanceof ViewGroup) {
            return (ViewGroup) videoAdContainer;
        }
        return null;
    }

    public AbsMiniAppAdService(MiniAppAdManagerImpl miniAppAdManagerImpl, MiniAppAdManager.Callback callback) {
        this.mMiniAppAdManager = miniAppAdManagerImpl;
        this.mCallback = callback;
    }
}
