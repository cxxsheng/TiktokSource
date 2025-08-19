package com.bytedance.ott.sourceui.api.bean;

/* loaded from: classes37.dex */
public abstract class UIConfigBooleanSettings implements IUIConfigSettings {
    public abstract boolean provideValue(boolean z);

    @Override // com.bytedance.ott.sourceui.api.bean.IUIConfigSettings
    public Object getValue(boolean z) {
        return Boolean.valueOf(provideValue(z));
    }
}
