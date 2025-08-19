package com.bytedance.android.shopping.api.mall;

/* loaded from: classes48.dex */
public interface OnStateChangedListener {
    void onRefreshStateChanged(boolean z);

    void onTemplateLoadFailed(String str);

    void onTemplateLoadSuccess();
}
