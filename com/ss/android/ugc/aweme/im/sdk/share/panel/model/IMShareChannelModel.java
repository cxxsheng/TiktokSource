package com.ss.android.ugc.aweme.im.sdk.share.panel.model;

import X.C1HEQ;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class IMShareChannelModel extends ShareChannelModel {
    public final String u;

    @Override // X.AbstractC1069140dor
    public final Class<? extends ChannelItem> LJIILIIL() {
        return ChannelItem.class;
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("", -1, -1);
    }

    public int hashCode() {
        String str = this.u;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public IMShareChannelModel() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.u = simpleName;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IMShareChannelModel)) {
            return false;
        }
        String str = this.u;
        IMShareChannelModel iMShareChannelModel = (IMShareChannelModel) obj;
        if (str != null) {
            return Intrinsics.areEqual(str, iMShareChannelModel.u);
        }
        if (iMShareChannelModel.u == null) {
            return true;
        }
        return false;
    }
}
