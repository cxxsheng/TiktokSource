package com.bytedance.creativex.camerakit.camera.session.builder;

import X.InterfaceC705300Ren;
import com.bytedance.creativex.camerakit.camera.session.PreviewRatio;
import com.ss.android.vesdk.VEDisplaySettings;
import java.lang.Enum;

/* loaded from: classes9.dex */
public interface ITransparentContextBuilder<KEY extends Enum<KEY>> extends InterfaceC705300Ren<KEY> {
    /* synthetic */ void fitMode(VEDisplaySettings.VEDisplayFitMode vEDisplayFitMode);

    /* synthetic */ void outputSize(int i, int i2);

    /* synthetic */ void previewRatio(PreviewRatio previewRatio);

    /* synthetic */ void previewSize(int i, int i2);

    /* synthetic */ void renderSize(int i, int i2);

    /* synthetic */ void translate(int i, int i2);
}
