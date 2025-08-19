package com.tt.miniapp.video.plugin.feature.watermark;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.tt.miniapp.video.core.VideoGestureSupportViewGroup;
import com.tt.miniapp.video.plugin.base.BaseVideoPlugin;
import com.tt.miniapp.video.plugin.base.IVideoPluginEvent;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class WaterMarkPlugin extends BaseVideoPlugin {
    public WaterMarkLayout waterMarkLayout;

    @Override // com.tt.miniapp.video.plugin.base.BaseVideoPlugin, com.tt.miniapp.video.plugin.base.IVideoPlugin
    public int getPluginType() {
        return 211;
    }

    public final WaterMarkLayout getWaterMarkLayout() {
        return this.waterMarkLayout;
    }

    private final void initView() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        VideoGestureSupportViewGroup pluginMainContainer = getPluginMainContainer();
        Intrinsics.checkNotNullExpressionValue(pluginMainContainer, "pluginMainContainer");
        this.waterMarkLayout = new WaterMarkLayout(context, pluginMainContainer);
    }

    @Override // com.tt.miniapp.video.plugin.base.BaseVideoPlugin, com.tt.miniapp.video.plugin.base.IVideoPlugin
    public boolean handleVideoEvent(IVideoPluginEvent iVideoPluginEvent) {
        if (iVideoPluginEvent == null) {
            return false;
        }
        int type = iVideoPluginEvent.getType();
        if (type != 200) {
            if (type != 501) {
                if (type != 502) {
                    return false;
                }
                Bundle args = iVideoPluginEvent.getArgs();
                final String string = args.getString(MiPushMessage.KEY_CONTENT);
                final String string2 = args.getString("color");
                final boolean z = args.getBoolean("enable");
                final int i = args.getInt("position");
                BdpPool.postMain(new Function0<Unit>() { // from class: com.tt.miniapp.video.plugin.feature.watermark.WaterMarkPlugin.handleVideoEvent.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        WaterMarkLayout waterMarkLayout = WaterMarkPlugin.this.waterMarkLayout;
                        if (waterMarkLayout != null) {
                            waterMarkLayout.setSignatureText(string);
                        }
                        WaterMarkLayout waterMarkLayout2 = WaterMarkPlugin.this.waterMarkLayout;
                        if (waterMarkLayout2 != null) {
                            waterMarkLayout2.setSignatureColor(string2);
                        }
                        WaterMarkLayout waterMarkLayout3 = WaterMarkPlugin.this.waterMarkLayout;
                        if (waterMarkLayout3 != null) {
                            waterMarkLayout3.setSignaturePosition(Integer.valueOf(i));
                        }
                        WaterMarkLayout waterMarkLayout4 = WaterMarkPlugin.this.waterMarkLayout;
                        if (waterMarkLayout4 != null) {
                            waterMarkLayout4.enableSignature(z);
                        }
                        return Unit.INSTANCE;
                    }
                });
                return true;
            }
            Bundle args2 = iVideoPluginEvent.getArgs();
            final String string3 = args2.getString(MiPushMessage.KEY_CONTENT);
            final String string4 = args2.getString("color");
            final boolean z2 = args2.getBoolean("enable");
            BdpPool.postMain(new Function0<Unit>() { // from class: com.tt.miniapp.video.plugin.feature.watermark.WaterMarkPlugin.handleVideoEvent.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    WaterMarkLayout waterMarkLayout = WaterMarkPlugin.this.waterMarkLayout;
                    if (waterMarkLayout != null) {
                        waterMarkLayout.setUserWaterMarkText(string3);
                    }
                    WaterMarkLayout waterMarkLayout2 = WaterMarkPlugin.this.waterMarkLayout;
                    if (waterMarkLayout2 != null) {
                        waterMarkLayout2.setUserWaterMarkColor(string4);
                    }
                    WaterMarkLayout waterMarkLayout3 = WaterMarkPlugin.this.waterMarkLayout;
                    if (waterMarkLayout3 != null) {
                        waterMarkLayout3.enableUserWaterMark(z2);
                    }
                    return Unit.INSTANCE;
                }
            });
            return true;
        }
        initView();
        return true;
    }
}
