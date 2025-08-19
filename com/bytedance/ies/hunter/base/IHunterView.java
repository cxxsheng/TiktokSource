package com.bytedance.ies.hunter.base;

import X.C1EH3;
import X.C2322911FpW;
import android.widget.FrameLayout;
import com.lynx.tasm.LynxView;

/* loaded from: classes47.dex */
public interface IHunterView {
    boolean LIZ();

    void LIZIZ(HunterContext hunterContext, FrameLayout frameLayout);

    void LIZJ(C2322911FpW c2322911FpW);

    void LIZLLL(String str);

    void LJ(C1EH3 c1eh3);

    void LJFF(HunterContext hunterContext, HunterContainerView hunterContainerView);

    void enterBackground();

    void enterForeground();

    String getContainerId();

    HunterContext getHunterContext();

    LynxView getLynxView();

    void release();

    public enum LoadType {
        LOAD_URI("loadUri"),
        RELOAD_TEMPLATE("reloadTemplate"),
        RELOAD_TEMPLATE_WITH_GLOBALPROPS("reloadTemplateWithGlobalProps"),
        CACHE_ON_SHOW("cacheOnShow");

        public final String type;

        public final String getType() {
            return this.type;
        }

        LoadType(String str) {
            this.type = str;
        }
    }
}
