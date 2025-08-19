package com.bytedance.locallife.live.lynx.impl.lynxui;

import android.content.Context;
import com.bytedance.locallife.live.view.LiveLifeAtmosphereAnimView;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveLifeAtmosphereViewUI extends UISimpleView<LiveLifeAtmosphereAnimView> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveLifeAtmosphereViewUI(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public LiveLifeAtmosphereAnimView createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LiveLifeAtmosphereAnimView liveLifeAtmosphereAnimView = new LiveLifeAtmosphereAnimView(context, null, 0);
        liveLifeAtmosphereAnimView.setScaleX(0.8f);
        liveLifeAtmosphereAnimView.setScaleY(0.8f);
        liveLifeAtmosphereAnimView.setPivotX(0.0f);
        liveLifeAtmosphereAnimView.setPivotY(0.0f);
        return liveLifeAtmosphereAnimView;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0068 A[PHI: r2
      0x0068: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v3 java.lang.String), (r2v3 java.lang.String) binds: [B:22:0x0065, B:12:0x0049, B:14:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    @com.lynx.tasm.behavior.LynxProp(name = "atmosphere_info")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void atmosphereInfo(com.lynx.react.bridge.ReadableMap r6) {
        /*
            r5 = this;
            if (r6 == 0) goto L34
            java.lang.String r0 = "atmosphere_type"
            int r1 = r6.getInt(r0)
            T extends android.view.View r0 = r5.mView
            com.bytedance.locallife.live.view.LiveLifeAtmosphereAnimView r0 = (com.bytedance.locallife.live.view.LiveLifeAtmosphereAnimView) r0
            r0.changeAnimType(r1)
            java.lang.String r0 = "num"
            int r3 = r6.getInt(r0)
            T extends android.view.View r2 = r5.mView
            com.bytedance.locallife.live.view.LiveLifeAtmosphereAnimView r2 = (com.bytedance.locallife.live.view.LiveLifeAtmosphereAnimView) r2
            java.lang.String r1 = "is_update"
            r0 = 0
            boolean r0 = r6.getBoolean(r1, r0)
            r0 = r0 ^ 1
            r2.setNum(r3, r0)
            java.lang.String r0 = "text"
            java.lang.String r1 = r6.getString(r0)
            if (r1 == 0) goto L34
            T extends android.view.View r0 = r5.mView
            com.bytedance.locallife.live.view.LiveLifeAtmosphereAnimView r0 = (com.bytedance.locallife.live.view.LiveLifeAtmosphereAnimView) r0
            r0.setText(r1)
        L34:
            java.lang.String r4 = "icon"
            r3 = 0
            if (r6 == 0) goto L64
            com.lynx.react.bridge.ReadableMap r1 = r6.getMap(r4)
            if (r1 == 0) goto L64
            java.lang.String r0 = "uri"
            java.lang.String r2 = r1.getString(r0)
        L45:
            com.lynx.react.bridge.ReadableMap r1 = r6.getMap(r4)
            if (r1 == 0) goto L68
            java.lang.String r0 = "url_list"
            com.lynx.react.bridge.ReadableArray r0 = r1.getArray(r0)
            if (r0 == 0) goto L68
            java.util.ArrayList r1 = r0.toArrayList()
        L57:
            boolean r0 = r1 instanceof java.util.List
            if (r0 == 0) goto L5c
            r3 = r1
        L5c:
            T extends android.view.View r0 = r5.mView
            com.bytedance.locallife.live.view.LiveLifeAtmosphereAnimView r0 = (com.bytedance.locallife.live.view.LiveLifeAtmosphereAnimView) r0
            r0.setIcon(r2, r3)
            return
        L64:
            r2 = r3
            if (r6 == 0) goto L68
            goto L45
        L68:
            r1 = r3
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.lynx.impl.lynxui.LiveLifeAtmosphereViewUI.atmosphereInfo(com.lynx.react.bridge.ReadableMap):void");
    }
}
