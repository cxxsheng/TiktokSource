package com.lynx.tasm.service;

import android.content.ClipData;
import android.graphics.Bitmap;
import android.hardware.Camera;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.MediaMetadataRetriever;
import android.view.View;

/* loaded from: classes30.dex */
public interface ILynxSystemInvokeService extends IServiceProvider {
    String extractMetadata(MediaMetadataRetriever mediaMetadataRetriever, int i);

    String getLocale();

    @Override // com.lynx.tasm.service.IServiceProvider
    Class<? extends IServiceProvider> getServiceClass();

    Camera openCamera(int i);

    boolean registerSensorListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i);

    void releaseCamera(Camera camera);

    void setPrimaryClip(ClipData clipData);

    Bitmap takeScreenshot(View view, Bitmap.Config config);

    void unregisterSensorListener(SensorManager sensorManager, SensorEventListener sensorEventListener);

    /* renamed from: com.lynx.tasm.service.ILynxSystemInvokeService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static Class $default$getServiceClass(ILynxSystemInvokeService iLynxSystemInvokeService) {
            return ILynxSystemInvokeService.class;
        }
    }
}
