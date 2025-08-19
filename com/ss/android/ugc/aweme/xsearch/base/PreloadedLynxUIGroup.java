package com.ss.android.ugc.aweme.xsearch.base;

import X.C1222480hoB;
import X.InterfaceC1222520hoF;
import X.InterfaceC873960YAd;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.ss.android.ugc.aweme.discover.lynx.PreloadViewPool;
import com.ss.android.ugc.aweme.discover.lynx.SearchLynxAndroidViewPreload;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public abstract class PreloadedLynxUIGroup<T extends ViewGroup> extends UISimpleView<T> implements InterfaceC1222520hoF<T> {
    public void onInitialize() {
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void initialize() {
        if (!(this.mContext instanceof C1222480hoB)) {
            super.initialize();
            onInitialize();
        }
    }

    public PreloadedLynxUIGroup(LynxContext lynxContext) {
        super(lynxContext);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void afterPropsUpdated(StylesDiffMap stylesDiffMap) {
        super.afterPropsUpdated(stylesDiffMap);
        if (this instanceof InterfaceC873960YAd) {
            ((InterfaceC873960YAd) this).tryBindSessionIdFromParent(getLynxContext());
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final T createView(Context context) {
        T tOnCreateView;
        PreloadViewPool<View> preloadViewPool = SearchLynxAndroidViewPreload.LIZ;
        View viewLIZIZ = SearchLynxAndroidViewPreload.LIZIZ(searchTagName());
        if (!(viewLIZIZ instanceof ViewGroup) || (tOnCreateView = (T) viewLIZIZ) == null) {
            Intrinsics.checkNotNull(context);
            tOnCreateView = onCreateView(context);
        }
        setupView(tOnCreateView);
        return tOnCreateView;
    }
}
