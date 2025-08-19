package com.bytedance.common.jato.view.dump;

import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

/* loaded from: classes16.dex */
public enum ViewTypeEnum {
    text(TextView.class, 2),
    image(ImageView.class, 3),
    texture(TextureView.class, 4),
    surface(SurfaceView.class, 5),
    group(ViewGroup.class, 1),
    normal(View.class, 0);

    public final int index;
    public final Class<? extends View> type;

    ViewTypeEnum(Class cls, int i) {
        this.type = cls;
        this.index = i;
    }
}
