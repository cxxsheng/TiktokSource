package com.lynx.tasm.ui.image;

import android.content.Context;
import com.lynx.tasm.behavior.ui.background.BackgroundImageLoader;
import com.lynx.tasm.behavior.ui.background.BackgroundLayerDrawable;

/* loaded from: classes32.dex */
public class FrescoBackgroundImageLoader implements BackgroundImageLoader {
    @Override // com.lynx.tasm.behavior.ui.background.BackgroundImageLoader
    public BackgroundLayerDrawable loadImage(Context context, String str) {
        return new FrescoBackgroundImageDrawable(context, str);
    }
}
