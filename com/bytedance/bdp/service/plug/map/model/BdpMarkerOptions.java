package com.bytedance.bdp.service.plug.map.model;

import android.graphics.Bitmap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes30.dex */
public class BdpMarkerOptions {
    public Bitmap icon;
    public String id;
    public BdpInfoWindowOptions labelOptions;
    public BdpLatLng position;
    public String rawJsonString;
    public float rotate;
    public String title;
    public float zIndex;
    public float alpha = 1.0f;
    public float anchorX = 0.5f;
    public float anchorY = 1.0f;
    public BdpInfoWindowOptions infoWindowOptions = new BdpInfoWindowOptions(null);
    public BdpCustomInfoWindowOptions customInfoWindowOptions = null;
    public AtomicBoolean isInterrupt = new AtomicBoolean(false);
    public AtomicBoolean isMoving = new AtomicBoolean(false);
    public final Object lock = new Object();

    public void checkAndInterrupt() {
        synchronized (this.lock) {
            if (this.isMoving.get()) {
                this.isInterrupt.set(true);
            }
        }
    }

    public BdpMarkerOptions alpha(float f) {
        this.alpha = f;
        return this;
    }

    public BdpMarkerOptions anchorX(float f) {
        this.anchorX = f;
        return this;
    }

    public BdpMarkerOptions anchorY(float f) {
        this.anchorY = f;
        return this;
    }

    public BdpMarkerOptions bdpCustomInfoWindowOptions(BdpCustomInfoWindowOptions bdpCustomInfoWindowOptions) {
        this.customInfoWindowOptions = bdpCustomInfoWindowOptions;
        return this;
    }

    public BdpMarkerOptions bdpInfoWindowOptions(BdpInfoWindowOptions bdpInfoWindowOptions) {
        this.infoWindowOptions = bdpInfoWindowOptions;
        return this;
    }

    public BdpMarkerOptions bdpLabelOptions(BdpInfoWindowOptions bdpInfoWindowOptions) {
        this.labelOptions = bdpInfoWindowOptions;
        return this;
    }

    public BdpMarkerOptions icon(Bitmap bitmap) {
        this.icon = bitmap;
        return this;
    }

    public BdpMarkerOptions id(String str) {
        this.id = str;
        return this;
    }

    public BdpMarkerOptions position(BdpLatLng bdpLatLng) {
        this.position = bdpLatLng;
        return this;
    }

    public BdpMarkerOptions rawJsonString(String str) {
        this.rawJsonString = str;
        return this;
    }

    public BdpMarkerOptions rotate(float f) {
        this.rotate = f;
        return this;
    }

    public BdpMarkerOptions title(String str) {
        this.title = str;
        return this;
    }

    public BdpMarkerOptions zIndex(double d) {
        this.zIndex = (float) d;
        return this;
    }

    public boolean rawEquals(BdpMarkerOptions bdpMarkerOptions) {
        String str;
        String str2 = this.rawJsonString;
        if (str2 != null && (str = bdpMarkerOptions.rawJsonString) != null) {
            return str2.equals(str);
        }
        return false;
    }

    public void setMovingState(boolean z) {
        synchronized (this.lock) {
            this.isMoving.set(z);
        }
    }
}
