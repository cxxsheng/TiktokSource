package com.bytedance.common.jato.view;

import android.view.View;
import com.bytedance.common.jato.view.ViewInfo;

/* loaded from: classes49.dex */
public interface ViewInfoListener<T extends ViewInfo> {
    void onViewAttached(View view, T t2);

    void onViewCreated(View view, T t2);

    void onViewDestroy(T t2);

    void onViewDetached(View view, T t2);
}
