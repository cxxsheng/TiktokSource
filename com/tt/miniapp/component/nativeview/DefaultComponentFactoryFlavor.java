package com.tt.miniapp.component.nativeview;

import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.camera.CameraComponent;
import com.tt.miniapp.component.nativeview.canvas.CanvasComponent;
import com.tt.miniapp.component.nativeview.map.MapComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class DefaultComponentFactoryFlavor implements NativeComponentFactory {
    public static final DefaultComponentFactoryFlavor INSTANCE = new DefaultComponentFactoryFlavor();

    @Override // com.tt.miniapp.component.nativeview.NativeComponentFactory
    public String[] getComponentName() {
        return new String[]{"map", "canvas", "camera"};
    }

    @Override // com.tt.miniapp.component.nativeview.NativeComponentFactory
    public BaseAppComponent createComponent(MiniAppContext appContext, String componentName) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        int iHashCode = componentName.hashCode();
        if (iHashCode != -1367751899) {
            if (iHashCode != -1367706280) {
                if (iHashCode == 107868 && componentName.equals("map")) {
                    return new MapComponent(appContext);
                }
            } else if (componentName.equals("canvas")) {
                return new CanvasComponent(appContext);
            }
        } else if (componentName.equals("camera")) {
            return new CameraComponent(appContext);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Default component factory flavor can't create component for ");
        sb.append(componentName);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
