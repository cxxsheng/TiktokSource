package com.ss.android.ugc.aweme.xsearch.virtualitem;

import X.C0YDT;
import X.C0YDV;
import X.C873970YAe;
import X.C874150YAw;
import android.content.Context;
import android.graphics.Rect;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUIGroup;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVirtualitem extends PreloadedLynxUIGroup<C0YDT> {
    public static final C0YDV Companion = new Object() { // from class: X.0YDV
    };

    @Override // X.InterfaceC1222520hoF
    public String searchTagName() {
        return "search-virtual-item";
    }

    @LynxProp(name = "enableShrinkTransition")
    public final void setEnableShrinkTransition(Boolean bool) {
    }

    @Override // X.InterfaceC1222520hoF
    public void setupView(C0YDT view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public SearchVirtualitem(LynxContext lynxContext) {
        super(lynxContext);
    }

    @Override // X.InterfaceC1222520hoF
    public C0YDT onCreateView(Context context) {
        Intrinsics.checkNotNull(context);
        return new C0YDT(context);
    }

    @LynxProp(name = "anchormargin")
    public final void setAnchorMargin(Integer num) {
        if (num != null) {
            ((C0YDT) this.mView).setAnchorMargin(num.intValue());
        }
    }

    @LynxProp(name = "anchortype")
    public final void setAnchorType(String str) {
        if (str != null) {
            ((C0YDT) this.mView).setAnchorType(str);
        }
    }

    @LynxProp(name = "awemeid")
    public final void setAwemeid(String str) {
        if (str != null) {
            ((C0YDT) this.mView).setAwemeId(str);
        }
    }

    @LynxProp(name = "enableMagnifyTransition")
    public final void setEnableMagnifyTransition(Boolean bool) {
        if (bool != null) {
            ((C0YDT) this.mView).setEnableMagnifyTransition(bool.booleanValue());
        }
    }

    @LynxProp(name = "index")
    public final void setIndex(Integer num) {
        if (num != null) {
            ((C0YDT) this.mView).setAnchorIndex(num.intValue());
        }
    }

    @LynxProp(name = "sessionid")
    public final void setSessionId(Integer num) {
        if (num != null) {
            ((C0YDT) this.mView).setSessionId(num.intValue());
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateLayout(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        super.updateLayout(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
        ((C0YDT) this.mView).setRootHeight(getLynxContext().getLynxUIOwner().getRootHeight());
        ((C0YDT) this.mView).LIZIZ(i2, getLynxContext().getLynxUIOwner().getRootHeight(), i4);
        C873970YAe c873970YAeLIZJ = C874150YAw.LIZJ(hashCode());
        if (c873970YAeLIZJ != null) {
            c873970YAeLIZJ.LIZ("update_layout_end");
        }
    }
}
