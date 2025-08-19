package com.ss.ugc.aweme.large_font_mode_impl.service;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0M4G;
import X.C0O4K;
import X.C20643815jV;
import X.C21626919dg;
import X.C2208711BPu;
import X.C565630M0g;
import X.C858740Xfh;
import Y.AObserverS213S0300000_20;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.collect.HashBiMap;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MPFFontSwitchComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFFontSwitchComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            ILargeFontModeService iLargeFontModeService = C20643815jV.LIZ;
            FragmentActivity mainActivity = getActivity();
            Intrinsics.checkNotNullParameter(mainActivity, "mainActivity");
            Intent intent = mainActivity.getIntent();
            String stringExtra = intent.getStringExtra("enter_from");
            String stringExtra2 = intent.getStringExtra("setting_previous_page");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryLandingSideBar, ");
            sb.append(stringExtra);
            sb.append(", ");
            sb.append(stringExtra2);
            ALog.i("FontModeHotSwitchManager", StringBuilderCache.release(sb));
            intent.removeExtra("setting_previous_page");
            if (Intrinsics.areEqual(stringExtra, "font_hot_switch") && stringExtra2 != null && stringExtra2.length() != 0) {
                AbstractC21647719h2.w.getClass();
                AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(mainActivity);
                if (Intrinsics.areEqual(abstractC21647719h2LIZ.j, stringExtra2)) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putBoolean("forceNotSmooth", true);
                    TabRouteConfig tabRouteConfig = new TabRouteConfig("font_hot_switch", "auto", "FontModeHotSwitch_landingSidebarByRecreateMainActivity", bundle2);
                    HashBiMap<String, String> hashBiMap = C2208711BPu.LIZ;
                    String strLIZIZ = C2208711BPu.LIZIZ(abstractC21647719h2LIZ.j);
                    if (strLIZIZ == null) {
                        strLIZIZ = "";
                    }
                    if (!Intrinsics.areEqual(abstractC21647719h2LIZ.j, "USER") && !Intrinsics.areEqual(abstractC21647719h2LIZ.j, "HUBBLE")) {
                        if (HomeSideBarServiceProxy.INSTANCE.isSupportSideBarEntranceWithReason(strLIZIZ).getFirst().booleanValue()) {
                            abstractC21647719h2LIZ.Hl1(tabRouteConfig, "page_side_bar", false);
                            return;
                        }
                        return;
                    }
                    C21626919dg c21626919dgLIZ = C0M4G.LIZ(mainActivity);
                    List<C858740Xfh> value = c21626919dgLIZ.q.getValue();
                    if (value != null && (!(value instanceof Collection) || !value.isEmpty())) {
                        Iterator<T> it = value.iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.areEqual(((C858740Xfh) it.next()).LIZIZ, "page_setting")) {
                                abstractC21647719h2LIZ.Hl1(tabRouteConfig, "page_setting", false);
                                return;
                            }
                        }
                    }
                    c21626919dgLIZ.q.observe(mainActivity, new AObserverS213S0300000_20(c21626919dgLIZ, abstractC21647719h2LIZ, tabRouteConfig, 2));
                }
            }
        }
    }
}
