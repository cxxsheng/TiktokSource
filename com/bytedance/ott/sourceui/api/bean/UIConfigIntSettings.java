package com.bytedance.ott.sourceui.api.bean;

/* loaded from: classes37.dex */
public abstract class UIConfigIntSettings implements IUIConfigSettings {
    public abstract int provideValue(boolean z);

    @Override // com.bytedance.ott.sourceui.api.bean.IUIConfigSettings
    public Object getValue(boolean z) {
        return Integer.valueOf(provideValue(z));
    }
}
