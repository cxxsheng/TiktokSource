package com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension;

import com.bytedance.caijing.sdk.infra.base.api.container.IRelease;
import com.bytedance.caijing.sdk.infra.base.api.container.annie_container.IPageConfig;

/* loaded from: classes26.dex */
public final class CJPayAnniePageConfig implements IPageConfig, IRelease {
    public boolean a;

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IRelease
    public final void release() {
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.annie_container.IPageConfig
    public final boolean isDisableHistory() {
        return this.a;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.annie_container.IPageConfig
    public final void setDisableHistory(boolean z) {
        this.a = z;
    }
}
