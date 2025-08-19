package com.tt.miniapp.component.nativeview.liveplayer.core.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.tt.miniapp.component.nativeview.liveplayer.bean.LivePlayerModel;
import com.tt.miniapp.component.nativeview.liveplayer.core.base.BaseLivePlayerPlugin;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.ILivePlayerPluginEvent;
import com.tt.miniapp.component.nativeview.liveplayer.core.plugin.view.LivePlayerLoadingLayoutHolder;
import com.tt.miniapp.video.core.VideoGestureSupportViewGroup;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LPLoadingPlugin extends BaseLivePlayerPlugin {
    public LivePlayerLoadingLayoutHolder mLoadingLayout;

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.BaseLivePlayerPlugin
    public boolean defaultVisibility() {
        return false;
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPlugin
    public int getPluginType() {
        return 18;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LPLoadingPlugin(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.BaseLivePlayerPlugin
    public View inflatePluginRootView(VideoGestureSupportViewGroup videoGestureSupportViewGroup) {
        LivePlayerLoadingLayoutHolder livePlayerLoadingLayoutHolder = new LivePlayerLoadingLayoutHolder(getContext());
        this.mLoadingLayout = livePlayerLoadingLayoutHolder;
        return livePlayerLoadingLayoutHolder.getRootView();
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPlugin
    public boolean handleLivePlayerEvent(ILivePlayerPluginEvent iLivePlayerPluginEvent) {
        Bundle args;
        LivePlayerModel livePlayerModel;
        if (iLivePlayerPluginEvent == null) {
            return false;
        }
        int action = iLivePlayerPluginEvent.getAction();
        LivePlayerLoadingLayoutHolder livePlayerLoadingLayoutHolder = null;
        if (action != 104) {
            if (action != 105) {
                if (action == 701 && (args = iLivePlayerPluginEvent.getArgs()) != null) {
                    Serializable serializable = args.getSerializable("MODEL_SHOW_STATE");
                    if (!(serializable instanceof LivePlayerModel) || (livePlayerModel = (LivePlayerModel) serializable) == null) {
                        return false;
                    }
                    if (livePlayerModel.hasShowLoading) {
                        notifyPluginVisibilityChanged(livePlayerModel.showLoading);
                    } else {
                        notifyPluginVisibilityChanged(false);
                        return false;
                    }
                }
                return false;
            }
            LivePlayerLoadingLayoutHolder livePlayerLoadingLayoutHolder2 = this.mLoadingLayout;
            if (livePlayerLoadingLayoutHolder2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLoadingLayout");
            } else {
                livePlayerLoadingLayoutHolder = livePlayerLoadingLayoutHolder2;
            }
            livePlayerLoadingLayoutHolder.showLoading(true);
            return false;
        }
        LivePlayerLoadingLayoutHolder livePlayerLoadingLayoutHolder3 = this.mLoadingLayout;
        if (livePlayerLoadingLayoutHolder3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingLayout");
        } else {
            livePlayerLoadingLayoutHolder = livePlayerLoadingLayoutHolder3;
        }
        livePlayerLoadingLayoutHolder.showLoading(false);
        return false;
    }
}
