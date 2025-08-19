package com.bytedance.ies.bullet.service.popup;

import com.bytedance.ies.bullet.service.base.IBulletPopupFragment;
import com.bytedance.ies.bullet.service.base.IPopupConfig;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PopupConfig implements IPopupConfig {
    public final Class<? extends IBulletPopupFragment> fragmentCls;

    public final PopupConfig copy(Class<? extends IBulletPopupFragment> cls) {
        return new PopupConfig(cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PopupConfig) && Intrinsics.areEqual(this.fragmentCls, ((PopupConfig) obj).fragmentCls);
    }

    public int hashCode() {
        Class<? extends IBulletPopupFragment> cls = this.fragmentCls;
        if (cls == null) {
            return 0;
        }
        return cls.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopupConfig(fragmentCls=");
        sb.append(this.fragmentCls);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.ies.bullet.service.base.IPopupConfig
    public Class<? extends IBulletPopupFragment> getFragmentClazz() {
        return this.fragmentCls;
    }

    public final Class<? extends IBulletPopupFragment> getFragmentCls() {
        return this.fragmentCls;
    }

    public PopupConfig() {
        this(null);
    }

    public PopupConfig(Class<? extends IBulletPopupFragment> cls) {
        this.fragmentCls = cls;
    }
}
