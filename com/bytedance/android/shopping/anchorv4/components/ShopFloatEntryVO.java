package com.bytedance.android.shopping.anchorv4.components;

import X.C320590Cak;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.voavhs.shop.AnchorV4ShopAndStoreMeta;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class ShopFloatEntryVO implements Serializable {
    public static final C320590Cak Companion = new C320590Cak();
    public ComponentDTO component;
    public ShopFloatEntryDisplay display;
    public AnchorV4ShopAndStoreMeta meta;

    public final ComponentDTO getComponent() {
        return this.component;
    }

    public final ShopFloatEntryDisplay getDisplay() {
        return this.display;
    }

    public final AnchorV4ShopAndStoreMeta getMeta() {
        return this.meta;
    }

    public ShopFloatEntryVO() {
        this(null, null, null);
    }

    public final void setComponent(ComponentDTO componentDTO) {
        this.component = componentDTO;
    }

    public final void setDisplay(ShopFloatEntryDisplay shopFloatEntryDisplay) {
        this.display = shopFloatEntryDisplay;
    }

    public final void setMeta(AnchorV4ShopAndStoreMeta anchorV4ShopAndStoreMeta) {
        this.meta = anchorV4ShopAndStoreMeta;
    }

    public ShopFloatEntryVO(ShopFloatEntryDisplay shopFloatEntryDisplay, AnchorV4ShopAndStoreMeta anchorV4ShopAndStoreMeta, ComponentDTO componentDTO) {
        this.display = shopFloatEntryDisplay;
        this.meta = anchorV4ShopAndStoreMeta;
        this.component = componentDTO;
    }
}
