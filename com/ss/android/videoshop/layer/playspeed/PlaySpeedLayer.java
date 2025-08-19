package com.ss.android.videoshop.layer.playspeed;

import X.C21413018kH;
import X.InterfaceC21412518kC;
import X.ViewOnClickListenerC21412218k9;
import android.content.Context;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.videoshop.layer.ILayerHost;
import com.ss.android.videoshop.layer.stub.BaseVideoLayer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes40.dex */
public final class PlaySpeedLayer extends BaseVideoLayer implements InterfaceC21412518kC {
    public static final List<Integer> c = new ArrayList(Arrays.asList(75, 100, 125, 150, Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT)));
    public ViewOnClickListenerC21412218k9 a;
    public final ArrayList<Integer> b = new ArrayList<Integer>() { // from class: com.ss.android.videoshop.layer.playspeed.PlaySpeedLayer.1
        {
            add(1003);
            add(102);
            add(115);
            add(300);
        }
    };

    @Override // com.ss.android.videoshop.layer.ILayer
    public final ArrayList<Integer> getSupportEvents() {
        return this.b;
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public final int getZIndex() {
        return C21413018kH.LIZJ;
    }

    @Override // com.ss.android.videoshop.layer.stub.BaseVideoLayer, com.ss.android.videoshop.layer.ILayer
    public final void onUnregister(ILayerHost iLayerHost) {
        super.onUnregister(iLayerHost);
        ViewOnClickListenerC21412218k9 viewOnClickListenerC21412218k9 = this.a;
        if (viewOnClickListenerC21412218k9 != null) {
            viewOnClickListenerC21412218k9.setCallback(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0030  */
    @Override // com.ss.android.videoshop.layer.stub.BaseVideoLayer, com.ss.android.videoshop.layer.ILayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleVideoEvent(com.ss.android.videoshop.event.IVideoLayerEvent r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L37
            int r1 = r3.getType()
            r0 = 102(0x66, float:1.43E-43)
            if (r1 == r0) goto L4b
            r0 = 115(0x73, float:1.61E-43)
            if (r1 == r0) goto L4b
            r0 = 300(0x12c, float:4.2E-43)
            if (r1 == r0) goto L3c
            r0 = 1003(0x3eb, float:1.406E-42)
            if (r1 != r0) goto L37
            com.ss.android.videoshop.entity.PlayEntity r0 = r2.getPlayEntity()
            if (r0 == 0) goto L30
            android.os.Bundle r1 = r0.getBundle()
            if (r1 == 0) goto L30
            java.lang.String r0 = "video_speed_options"
            java.util.ArrayList r1 = r1.getIntegerArrayList(r0)
            if (r1 == 0) goto L30
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L32
        L30:
            java.util.List<java.lang.Integer> r1 = com.ss.android.videoshop.layer.playspeed.PlaySpeedLayer.c
        L32:
            X.18k9 r0 = r2.a
            r0.LIZJ(r1)
        L37:
            boolean r0 = super.handleVideoEvent(r3)
            return r0
        L3c:
            r0 = r3
            com.ss.android.videoshop.event.FullScreenChangeEvent r0 = (com.ss.android.videoshop.event.FullScreenChangeEvent) r0
            boolean r0 = r0.isFullScreen()
            if (r0 != 0) goto L37
            X.18k9 r0 = r2.a
            r0.LIZIZ()
            goto L37
        L4b:
            X.18k9 r0 = r2.a
            r0.LIZIZ()
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.videoshop.layer.playspeed.PlaySpeedLayer.handleVideoEvent(com.ss.android.videoshop.event.IVideoLayerEvent):boolean");
    }

    @Override // com.ss.android.videoshop.layer.stub.BaseVideoLayer, com.ss.android.videoshop.layer.ILayer
    public final List<Pair<View, RelativeLayout.LayoutParams>> onCreateView(Context context, LayoutInflater layoutInflater) {
        if (context != null && layoutInflater != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            if (this.a == null) {
                ViewOnClickListenerC21412218k9 viewOnClickListenerC21412218k9 = new ViewOnClickListenerC21412218k9(context);
                this.a = viewOnClickListenerC21412218k9;
                viewOnClickListenerC21412218k9.setCallback(this);
            }
            return Collections.singletonList(new Pair(this.a, layoutParams));
        }
        return null;
    }
}
