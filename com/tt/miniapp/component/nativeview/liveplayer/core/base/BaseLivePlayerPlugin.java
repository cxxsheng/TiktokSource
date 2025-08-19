package com.tt.miniapp.component.nativeview.liveplayer.core.base;

import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPlugin;
import com.tt.miniapp.video.core.VideoGestureSupportViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class BaseLivePlayerPlugin implements ILivePlayerPlugin {
    public View _rootView;
    public final Context context;
    public boolean isVisible;
    public ILivePlayerPluginHost mPluginHost;
    public View mRootView;

    public static /* synthetic */ void isVisible$annotations() {
    }

    public boolean defaultVisibility() {
        return false;
    }

    public abstract View inflatePluginRootView(VideoGestureSupportViewGroup videoGestureSupportViewGroup);

    public void initPluginView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    public void release() {
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPlugin
    public ILivePlayerPluginHost getHost() {
        return this.mPluginHost;
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPlugin
    public boolean getVisibility() {
        return this.isVisible;
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPlugin
    public int getPriority() {
        return ILivePlayerPlugin.DefaultImpls.getPriority(this);
    }

    public final View getMRootView() {
        View view = this.mRootView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRootView");
        return null;
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPlugin
    public View getPluginRootView() {
        VideoGestureSupportViewGroup pluginMainContainer;
        VideoGestureSupportViewGroup pluginMainContainer2;
        if (this._rootView == null) {
            ILivePlayerPluginHost host = getHost();
            if (host != null) {
                pluginMainContainer = host.getPluginMainContainer();
            } else {
                pluginMainContainer = null;
            }
            this._rootView = inflatePluginRootView(pluginMainContainer);
            ILivePlayerPluginHost host2 = getHost();
            if (host2 != null && (pluginMainContainer2 = host2.getPluginMainContainer()) != null && pluginMainContainer2.indexOfChild(this._rootView) >= 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(pluginMainContainer2, this._rootView);
            }
            View view = this._rootView;
            Intrinsics.checkNotNull(view);
            setMRootView(view);
        }
        return getMRootView();
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPlugin
    public void setHost(ILivePlayerPluginHost iLivePlayerPluginHost) {
        this.mPluginHost = iLivePlayerPluginHost;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.lang.Comparable
    public int compareTo(ILivePlayerPlugin iLivePlayerPlugin) {
        return ILivePlayerPlugin.DefaultImpls.compareTo(this, iLivePlayerPlugin);
    }

    public final void setMRootView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.mRootView = view;
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPlugin
    public void notifyPluginVisibilityChanged(boolean z) {
        if (this.isVisible == z) {
            return;
        }
        this.isVisible = z;
        ILivePlayerPlugin.DefaultImpls.notifyPluginVisibilityChanged(this, z);
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPlugin
    public void onRegister(ILivePlayerPluginHost host) {
        Intrinsics.checkNotNullParameter(host, "host");
        setHost(host);
        initPluginView(getPluginRootView());
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPlugin
    public void onUnregister(ILivePlayerPluginHost host) {
        Intrinsics.checkNotNullParameter(host, "host");
        release();
        setHost(null);
        this._rootView = null;
    }

    public BaseLivePlayerPlugin(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.isVisible = defaultVisibility();
    }
}
