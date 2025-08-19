package com.bytedance.ott.sourceui.api.bean;

/* loaded from: classes37.dex */
public abstract class UIConfigLongSettings implements IUIConfigSettings {
    public abstract long provideValue(boolean z);

    @Override // com.bytedance.ott.sourceui.api.bean.IUIConfigSettings
    public Object getValue(boolean z) {
        return Long.valueOf(provideValue(z));
    }
}
