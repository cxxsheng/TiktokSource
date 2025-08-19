package com.tt.miniapp.component.nativeview.map;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.StatefulNativeComponent;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.option.ext.WebEventCallback;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class MapComponent extends StatefulNativeComponent {
    public Map mMap;

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapComponent(MiniAppContext miniAppContext) {
        super(miniAppContext);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onDestroy(WebEventCallback webEventCallback) {
        super.onDestroy(webEventCallback);
        Map map = this.mMap;
        Intrinsics.checkNotNull(map);
        map.onDestroy();
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent
    public void onPagePause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPagePause(owner);
        Map map = this.mMap;
        Intrinsics.checkNotNull(map);
        map.onPause();
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent
    public void onPageResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPageResume(owner);
        Map map = this.mMap;
        Intrinsics.checkNotNull(map);
        map.onResume();
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) throws JSONException, NumberFormatException {
        Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
        Map map = this.mMap;
        Intrinsics.checkNotNull(map);
        map.updateView(updateProperties, webEventCallback);
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public View onCreateView(Context context, AbsoluteLayout container, ParamsProvider properties, WebEventCallback webEventCallback) throws JSONException, NumberFormatException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(properties, "properties");
        boolean z = true;
        if (getRenderType() != NativeComponentService.RenderType.SURFACE && (getRenderType() != null || properties.optString("mapId", null) == null)) {
            z = false;
        }
        Map mapCreateMap = Map.createMap(container, this, z);
        this.mMap = mapCreateMap;
        Intrinsics.checkNotNull(mapCreateMap);
        mapCreateMap.addView(properties, webEventCallback);
        Map map = this.mMap;
        Intrinsics.checkNotNull(map);
        return map;
    }
}
