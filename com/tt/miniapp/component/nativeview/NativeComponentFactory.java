package com.tt.miniapp.component.nativeview;

import com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.awemeuser.AwemeUserComponent;
import com.tt.miniapp.component.livereservation.LiveReservationComponent;
import com.tt.miniapp.component.nativeview.input.InputNativeComponent;
import com.tt.miniapp.component.nativeview.liveplayer.LivePlayerComponent;
import com.tt.miniapp.component.nativeview.livepreview.LivePreviewComponent;
import com.tt.miniapp.component.nativeview.rtc.component.RtcRoomComponent;
import com.tt.miniapp.component.nativeview.textarea.TextAreaComponent;
import com.tt.miniapp.component.nativeview.video.VideoComponent;
import com.tt.miniapp.component.nativeview.webview.WebComponent;
import com.tt.miniapp.kernel.WebKernelSwitcherComponent;
import com.tt.miniapp.reader.IBdpReaderService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public interface NativeComponentFactory {
    BaseAppComponent createComponent(MiniAppContext miniAppContext, String str);

    String[] getComponentName();

    public static final class DefaultComponentFactory implements NativeComponentFactory {
        public static final DefaultComponentFactory INSTANCE = new DefaultComponentFactory();

        @Override // com.tt.miniapp.component.nativeview.NativeComponentFactory
        public String[] getComponentName() {
            return new String[]{"input", "textarea", UGCMonitor.TYPE_VIDEO, "livePlayer", "livePreview", "ad", "draw-ad", "webHtml", "followAwemeUser", "rtcRoom", "aweme-live-book", "lynxView", "reader", "flow-ad", "kernelSwitcher"};
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // com.tt.miniapp.component.nativeview.NativeComponentFactory
        public BaseAppComponent createComponent(MiniAppContext appContext, String componentName) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(componentName, "componentName");
            switch (componentName.hashCode()) {
                case -1773553828:
                    if (componentName.equals("lynxView")) {
                        BaseAppComponent baseAppComponentCreateLynxViewComponent = ((BdpAnnieContainerService) BdpManager.getInst().getService(BdpAnnieContainerService.class)).createLynxViewComponent(appContext);
                        if (baseAppComponentCreateLynxViewComponent == null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Default component factory can't create component for ");
                            sb.append(componentName);
                            throw new IllegalArgumentException(StringBuilderCache.release(sb));
                        }
                        return baseAppComponentCreateLynxViewComponent;
                    }
                    break;
                case -1505875652:
                    if (componentName.equals("livePreview")) {
                        return new LivePreviewComponent(appContext);
                    }
                    break;
                case -1003243718:
                    if (componentName.equals("textarea")) {
                        return new TextAreaComponent(appContext);
                    }
                    break;
                case -934979389:
                    if (componentName.equals("reader")) {
                        StatefulNativeComponent statefulNativeComponentCreateComponent = ((IBdpReaderService) BdpManager.getInst().getService(IBdpReaderService.class)).createComponent(appContext);
                        if (statefulNativeComponentCreateComponent == null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Default component factory can't create component for ");
                            sb2.append(componentName);
                            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                        }
                        return statefulNativeComponentCreateComponent;
                    }
                    break;
                case -765854430:
                    if (componentName.equals("flow-ad")) {
                        StatefulNativeComponent statefulNativeComponentCreateFlowAdComponent = ((AdContainerService) appContext.getService(AdContainerService.class)).createFlowAdComponent();
                        Intrinsics.checkNotNullExpressionValue(statefulNativeComponentCreateFlowAdComponent, "{\n                    ap…onent()\n                }");
                        return statefulNativeComponentCreateFlowAdComponent;
                    }
                    break;
                case -714937794:
                    if (componentName.equals("kernelSwitcher")) {
                        return new WebKernelSwitcherComponent(appContext);
                    }
                    break;
                case 3107:
                    if (componentName.equals("ad")) {
                        StatefulNativeComponent statefulNativeComponentCreateAdContainerComponent = ((AdContainerService) appContext.getService(AdContainerService.class)).createAdContainerComponent();
                        Intrinsics.checkNotNullExpressionValue(statefulNativeComponentCreateAdContainerComponent, "appContext.getService(Ad…ateAdContainerComponent()");
                        return statefulNativeComponentCreateAdContainerComponent;
                    }
                    break;
                case 100358090:
                    if (componentName.equals("input")) {
                        return new InputNativeComponent(appContext);
                    }
                    break;
                case 112202875:
                    if (componentName.equals(UGCMonitor.TYPE_VIDEO)) {
                        return new VideoComponent(appContext);
                    }
                    break;
                case 777049837:
                    if (componentName.equals("livePlayer")) {
                        return new LivePlayerComponent(appContext);
                    }
                    break;
                case 1169533057:
                    if (componentName.equals("followAwemeUser")) {
                        return new AwemeUserComponent(appContext);
                    }
                    break;
                case 1223064863:
                    if (componentName.equals("webHtml")) {
                        return new WebComponent(appContext);
                    }
                    break;
                case 1393540516:
                    if (componentName.equals("aweme-live-book")) {
                        return new LiveReservationComponent(appContext);
                    }
                    break;
                case 1511167708:
                    if (componentName.equals("rtcRoom")) {
                        return new RtcRoomComponent(appContext);
                    }
                    break;
                case 1912951116:
                    if (componentName.equals("draw-ad")) {
                        StatefulNativeComponent statefulNativeComponentCreateDrawAdComponent = ((AdContainerService) appContext.getService(AdContainerService.class)).createDrawAdComponent();
                        Intrinsics.checkNotNullExpressionValue(statefulNativeComponentCreateDrawAdComponent, "appContext.getService(Ad… .createDrawAdComponent()");
                        return statefulNativeComponentCreateDrawAdComponent;
                    }
                    break;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Default component factory can't create component for ");
            sb3.append(componentName);
            throw new IllegalArgumentException(StringBuilderCache.release(sb3));
        }
    }
}
