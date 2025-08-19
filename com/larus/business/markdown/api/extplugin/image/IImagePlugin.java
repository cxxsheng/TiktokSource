package com.larus.business.markdown.api.extplugin.image;

import android.graphics.Rect;
import io.noties.markwon.AbstractMarkwonPlugin;
import java.util.Map;

/* loaded from: classes46.dex */
public interface IImagePlugin {
    AbstractMarkwonPlugin getPlugin(Integer num, int i, Integer num2, int i2, Rect rect, ICustomImgHandler iCustomImgHandler, Map<String, ? extends Object> map);
}
