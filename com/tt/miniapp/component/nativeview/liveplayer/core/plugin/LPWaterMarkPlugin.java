package com.tt.miniapp.component.nativeview.liveplayer.core.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.tt.miniapp.component.nativeview.api.ComponentSignatureEntity;
import com.tt.miniapp.component.nativeview.liveplayer.bean.LivePlayerModel;
import com.tt.miniapp.component.nativeview.liveplayer.core.base.BaseLivePlayerPlugin;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.ILivePlayerPluginEvent;
import com.tt.miniapp.video.core.VideoGestureSupportViewGroup;
import com.tt.miniapp.video.plugin.feature.watermark.WaterMarkLayout;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LPWaterMarkPlugin extends BaseLivePlayerPlugin {
    public WaterMarkLayout mWaterMarkLayout;

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPlugin
    public int getPluginType() {
        return 16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LPWaterMarkPlugin(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.BaseLivePlayerPlugin
    public View inflatePluginRootView(VideoGestureSupportViewGroup videoGestureSupportViewGroup) {
        ViewGroup relativeLayout = videoGestureSupportViewGroup;
        if (videoGestureSupportViewGroup == null) {
            relativeLayout = new RelativeLayout(getContext());
        }
        WaterMarkLayout waterMarkLayout = new WaterMarkLayout(getContext(), relativeLayout);
        this.mWaterMarkLayout = waterMarkLayout;
        View rootView = waterMarkLayout.getRootView();
        if (relativeLayout.indexOfChild(rootView) >= 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(relativeLayout, rootView);
        }
        return rootView;
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPlugin
    public boolean handleLivePlayerEvent(ILivePlayerPluginEvent iLivePlayerPluginEvent) {
        Serializable serializable;
        Bundle args;
        if (iLivePlayerPluginEvent == null) {
            return false;
        }
        int action = iLivePlayerPluginEvent.getAction();
        WaterMarkLayout waterMarkLayout = null;
        if (action != 701) {
            if (action == 703 && (args = iLivePlayerPluginEvent.getArgs()) != null) {
                boolean z = args.getBoolean("enable");
                String string = args.getString(MiPushMessage.KEY_CONTENT);
                String string2 = args.getString("color");
                if (z) {
                    notifyPluginVisibilityChanged(true);
                    WaterMarkLayout waterMarkLayout2 = this.mWaterMarkLayout;
                    if (waterMarkLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mWaterMarkLayout");
                        waterMarkLayout2 = null;
                    }
                    waterMarkLayout2.setUserWaterMarkText(string);
                    WaterMarkLayout waterMarkLayout3 = this.mWaterMarkLayout;
                    if (waterMarkLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mWaterMarkLayout");
                        waterMarkLayout3 = null;
                    }
                    waterMarkLayout3.setUserWaterMarkColor(string2);
                    WaterMarkLayout waterMarkLayout4 = this.mWaterMarkLayout;
                    if (waterMarkLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mWaterMarkLayout");
                    } else {
                        waterMarkLayout = waterMarkLayout4;
                    }
                    waterMarkLayout.enableUserWaterMark(z);
                } else {
                    notifyPluginVisibilityChanged(false);
                    return false;
                }
            }
        } else {
            Bundle args2 = iLivePlayerPluginEvent.getArgs();
            if (args2 != null && (serializable = args2.getSerializable("MODEL_SHOW_STATE")) != null) {
                if (serializable instanceof LivePlayerModel) {
                    LivePlayerModel livePlayerModel = (LivePlayerModel) serializable;
                    if (livePlayerModel.hasSignature) {
                        ComponentSignatureEntity componentSignatureEntity = livePlayerModel.signature;
                        WaterMarkLayout waterMarkLayout5 = this.mWaterMarkLayout;
                        if (waterMarkLayout5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mWaterMarkLayout");
                            waterMarkLayout5 = null;
                        }
                        waterMarkLayout5.enableSignature(componentSignatureEntity.enable);
                        WaterMarkLayout waterMarkLayout6 = this.mWaterMarkLayout;
                        if (waterMarkLayout6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mWaterMarkLayout");
                            waterMarkLayout6 = null;
                        }
                        waterMarkLayout6.setSignatureText(componentSignatureEntity.content);
                        WaterMarkLayout waterMarkLayout7 = this.mWaterMarkLayout;
                        if (waterMarkLayout7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mWaterMarkLayout");
                            waterMarkLayout7 = null;
                        }
                        waterMarkLayout7.setSignatureColor(componentSignatureEntity.color);
                        WaterMarkLayout waterMarkLayout8 = this.mWaterMarkLayout;
                        if (waterMarkLayout8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mWaterMarkLayout");
                        } else {
                            waterMarkLayout = waterMarkLayout8;
                        }
                        waterMarkLayout.setSignaturePosition(Integer.valueOf(componentSignatureEntity.position));
                        notifyPluginVisibilityChanged(componentSignatureEntity.enable);
                        return false;
                    }
                }
                notifyPluginVisibilityChanged(false);
                return false;
            }
        }
        return false;
    }
}
