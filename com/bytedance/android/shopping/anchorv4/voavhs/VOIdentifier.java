package com.bytedance.android.shopping.anchorv4.voavhs;

import X.C324710ChO;
import X.C331610CsW;
import com.bytedance.android.ecom.arch.slice.adapter.BaseSlcAdapterItem;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class VOIdentifier extends BaseSlcAdapterItem {
    public final transient String identifier;
    public final C324710ChO scrollConfig;

    public final C324710ChO config() {
        return this.scrollConfig;
    }

    public String identifier() {
        return this.identifier;
    }

    public final boolean canDock() {
        return !Intrinsics.areEqual(this.scrollConfig.LIZ, "default");
    }

    public VOIdentifier() {
        super(0L, 1, null);
        this.scrollConfig = new C324710ChO(0);
        C331610CsW.LIZ.getClass();
        this.identifier = C331610CsW.LIZ();
    }

    @Override // com.bytedance.android.ecom.arch.slice.adapter.BaseSlcAdapterItem, com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem
    public boolean areContentsTheSame(ISlcAdapterItem newItem) {
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.areEqual(this, newItem);
    }

    @Override // com.bytedance.android.ecom.arch.slice.adapter.BaseSlcAdapterItem, com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem
    public boolean areItemsTheSame(ISlcAdapterItem newItem) {
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if ((newItem instanceof VOIdentifier) && Intrinsics.areEqual(identifier(), ((VOIdentifier) newItem).identifier())) {
            return true;
        }
        return false;
    }

    public final void scrollConfig(String scrollId, int i) {
        Intrinsics.checkNotNullParameter(scrollId, "scrollId");
        C324710ChO c324710ChO = this.scrollConfig;
        c324710ChO.getClass();
        c324710ChO.LIZ = scrollId;
        this.scrollConfig.LIZIZ = i;
    }

    public static /* synthetic */ void scrollConfig$default(VOIdentifier vOIdentifier, String str, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = 0;
            }
            vOIdentifier.scrollConfig(str, i);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scrollConfig");
    }
}
