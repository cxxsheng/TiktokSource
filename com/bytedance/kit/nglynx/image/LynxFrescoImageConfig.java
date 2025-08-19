package com.bytedance.kit.nglynx.image;

import android.content.Context;
import com.bytedance.ies.bullet.lynx.init.ILynxImageConfig;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.ui.background.BackgroundImageLoader;
import com.lynx.tasm.ui.image.FrescoBackgroundImageLoader;
import com.lynx.tasm.ui.image.LynxImage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LynxFrescoImageConfig extends ILynxImageConfig {
    public final Context application;

    public final Context getApplication() {
        return this.application;
    }

    private final void initFresco() {
        if (!Fresco.hasBeenInitialized()) {
            Fresco.initialize(this.application);
        }
    }

    @Override // com.bytedance.ies.bullet.lynx.init.ILynxImageConfig
    public BackgroundImageLoader getBackgroundImageLoader() {
        initFresco();
        return new FrescoBackgroundImageLoader();
    }

    @Override // com.bytedance.ies.bullet.lynx.init.ILynxImageConfig
    public List<Behavior> getImageBehaviors() {
        initFresco();
        List<Behavior> listCreate = LynxImage.imageBehaviorBundle().create();
        Intrinsics.checkNotNullExpressionValue(listCreate, "imageBehaviorBundle().create()");
        return listCreate;
    }

    public LynxFrescoImageConfig(Context application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.application = application;
    }
}
