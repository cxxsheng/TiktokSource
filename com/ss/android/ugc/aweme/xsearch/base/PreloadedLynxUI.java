package com.ss.android.ugc.aweme.xsearch.base;

import X.C1222480hoB;
import X.C2288971Ebs;
import X.InterfaceC1222520hoF;
import X.InterfaceC873960YAd;
import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.view.ComponentView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.lynx.PreloadViewPool;
import com.ss.android.ugc.aweme.discover.lynx.SearchLynxAndroidViewPreload;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public abstract class PreloadedLynxUI<T extends View> extends LynxUI<T> implements InterfaceC1222520hoF<T> {
    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void initialize() {
        if (!(this.mContext instanceof C1222480hoB)) {
            super.initialize();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void onNodeReady() {
        Object obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getTagName());
        sb.append(".onNodeReady");
        String strRelease = StringBuilderCache.release(sb);
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        SearchDynamicTools.LJIIJJI(strRelease);
        super.onNodeReady();
        if (this instanceof InterfaceC873960YAd) {
            LynxContext lynxContext = getLynxContext();
            Intrinsics.checkNotNullExpressionValue(lynxContext, "getLynxContext(...)");
            HashMap contextData = lynxContext.getContextData();
            Boolean bool = null;
            if (contextData != null) {
                obj = contextData.get("__is_no_diff");
            } else {
                obj = null;
            }
            if (obj instanceof Boolean) {
                bool = (Boolean) obj;
            }
            int i = 0;
            if (bool != null && bool.booleanValue()) {
                ((InterfaceC873960YAd) this).tryBindSessionIdFromParent(getLynxContext());
            }
            LynxContext lynxContext2 = getLynxContext();
            Intrinsics.checkNotNullExpressionValue(lynxContext2, "getLynxContext(...)");
            if (C2288971Ebs.LIZ(lynxContext2)) {
                for (ViewParent parent = getView().getParent(); parent != null && i < 30; parent = parent.getParent()) {
                    i++;
                    if (parent instanceof ComponentView) {
                        ((View) parent).setTag(R.id.w8f, this);
                    }
                }
            }
        }
        SearchDynamicTools searchDynamicTools2 = SearchDynamicTools.LIZ;
        SearchDynamicTools.LJIIL(strRelease);
    }

    public PreloadedLynxUI(LynxContext lynxContext) {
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
        PreloadViewPool<View> preloadViewPool = SearchLynxAndroidViewPreload.LIZ;
        T tOnCreateView = (T) SearchLynxAndroidViewPreload.LIZIZ(searchTagName());
        if (!(tOnCreateView instanceof View) || tOnCreateView == null) {
            Intrinsics.checkNotNull(context);
            tOnCreateView = onCreateView(context);
        }
        setupView(tOnCreateView);
        return tOnCreateView;
    }
}
