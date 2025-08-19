package com.bytedance.common.jato.view;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes44.dex */
public interface InflateListener {
    void onEnd(View view, int i, ViewGroup viewGroup, boolean z);

    void onStart(int i, ViewGroup viewGroup, boolean z);
}
