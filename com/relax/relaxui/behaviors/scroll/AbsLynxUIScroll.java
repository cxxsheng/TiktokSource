package com.relax.relaxui.behaviors.scroll;

import X.C1899010zPM;
import android.view.ViewGroup;
import com.lynx.react.bridge.Dynamic;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.view.UISimpleView;

/* loaded from: classes46.dex */
public abstract class AbsLynxUIScroll<T extends ViewGroup> extends UISimpleView<T> {
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public boolean isScrollable() {
        return true;
    }

    @LynxProp(defaultInt = 0, name = "scroll-to-index")
    public abstract void scrollToIndex(int i);

    @LynxProp(defaultBoolean = false, name = "block-descendant-focusability")
    public void setBlockDescendantFocusability(boolean z) {
    }

    @LynxProp(defaultBoolean = false, name = "enable-new-nested")
    public void setEnableNewNested(boolean z) {
    }

    @LynxProp(defaultBoolean = true, name = "enable-scroll")
    public void setEnableScroll(boolean z) {
    }

    @LynxProp(defaultBoolean = false, name = "forbid-fling-focus-change")
    public void setForbidFlingFocusChange(boolean z) {
    }

    @LynxProp(defaultInt = 0, name = "lower-threshold")
    public abstract void setLowerThreshole(int i);

    @LynxProp(defaultBoolean = false, name = "scroll-bar-enable")
    public abstract void setScrollBarEnable(boolean z);

    @LynxProp(defaultInt = 0, name = "scroll-left")
    public abstract void setScrollLeft(int i);

    @LynxProp(defaultBoolean = false, name = "scroll-tap")
    public abstract void setScrollTap(boolean z);

    @LynxProp(defaultInt = 0, name = "scroll-top")
    public abstract void setScrollTop(int i);

    public abstract void setScrollX(boolean z);

    public abstract void setScrollY(boolean z);

    @LynxProp(defaultInt = 0, name = "upper-threshold")
    public abstract void setUpperThreshole(int i);

    public AbsLynxUIScroll(LynxContext lynxContext) {
        super(lynxContext);
    }

    @LynxProp(name = "scroll-x")
    public void setScrollX(Dynamic dynamic) {
        if (dynamic == null) {
            setScrollX(false);
            return;
        }
        int i = C1899010zPM.LIZ[dynamic.getType().ordinal()];
        if (i != 1) {
            if (i != 2) {
                return;
            }
            setScrollX("true".equals(dynamic.asString()));
            return;
        }
        setScrollX(dynamic.asBoolean());
    }

    @LynxProp(name = "scroll-y")
    public void setScrollY(Dynamic dynamic) {
        if (dynamic == null) {
            setScrollY(true);
            return;
        }
        int i = C1899010zPM.LIZ[dynamic.getType().ordinal()];
        if (i != 1) {
            if (i != 2) {
                return;
            }
            setScrollY("true".equals(dynamic.asString()));
            return;
        }
        setScrollY(dynamic.asBoolean());
    }
}
