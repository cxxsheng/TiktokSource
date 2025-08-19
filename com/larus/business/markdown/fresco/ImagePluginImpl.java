package com.larus.business.markdown.fresco;

import X.C2299711EtC;
import android.graphics.Rect;
import com.larus.business.markdown.api.extplugin.image.ICustomImgHandler;
import com.larus.business.markdown.api.extplugin.image.IImagePlugin;
import io.noties.markwon.AbstractMarkwonPlugin;
import java.util.Map;

/* loaded from: classes46.dex */
public final class ImagePluginImpl implements IImagePlugin {
    @Override // com.larus.business.markdown.api.extplugin.image.IImagePlugin
    public AbstractMarkwonPlugin getPlugin(Integer num, int i, Integer num2, int i2, Rect rect, ICustomImgHandler iCustomImgHandler, Map<String, ? extends Object> map) {
        return new C2299711EtC(num, i, num2, i2, rect, iCustomImgHandler, map);
    }
}
