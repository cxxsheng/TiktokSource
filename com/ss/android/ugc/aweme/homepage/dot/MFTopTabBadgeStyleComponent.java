package com.ss.android.ugc.aweme.homepage.dot;

import X.C039G;
import X.C03EI;
import X.C0O4K;
import X.C0UWP;
import X.C1014203r7;
import X.C1017803rh;
import X.C1100704Cc;
import X.C1BN0;
import X.C2209671BTm;
import X.C788130Up6;
import X.InterfaceC1234520i7b;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.tab.ab.HpBadgeAdapterBackgroundConfig;
import com.ss.android.ugc.aweme.homepage.tab.ab.HpBadgeAdapterBackgroundExp;
import com.ss.android.ugc.aweme.homepage.tab.ab.HpBadgeStyleMonitorExp;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.ViewBaseComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MFTopTabBadgeStyleComponent extends ViewBaseComponent<C2209671BTm> implements C0UWP {
    public static final /* synthetic */ Collection g;
    public TabBadgeStyleMonitorManager e;
    public final ConcurrentHashMap<String, Boolean> d = new ConcurrentHashMap<>();
    public final C1014203r7 f = new InterfaceC1234520i7b() { // from class: X.03r7
        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.InterfaceC1234520i7b
        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
            int iIntValue;
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
            Integer numLIZ = HpBadgeAdapterBackgroundExp.LIZ();
            if (HpBadgeAdapterBackgroundExp.LIZIZ() && numLIZ != null && numLIZ.intValue() != 0) {
                if (HpBadgeAdapterBackgroundConfig.LIZ(tabId) && Intrinsics.areEqual(this.a.d.get(tabId), Boolean.TRUE)) {
                    iIntValue = numLIZ.intValue();
                } else {
                    iIntValue = 0;
                }
                Integer value = ((C2209671BTm) this.a.getViewModel()).k.getValue();
                if (value == null || value.intValue() != iIntValue) {
                    ((C2209671BTm) this.a.getViewModel()).k.postValue(Integer.valueOf(iIntValue));
                }
            }
        }
    };

    static {
        ArrayList arrayList = new ArrayList(2);
        g = arrayList;
        arrayList.add(new C0O4K(201, 0, State.ON_VIEW_CREATED, false, "onViewCreate"));
        arrayList.add(new C0O4K(202, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return C1100704Cc.LIZ(super.getComponentMessages(), g);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFTopTabBadgeStyleComponent";
    }

    @Override // X.C0UWP
    public final Integer X51() {
        if (HpBadgeAdapterBackgroundExp.LIZIZ() && HpBadgeAdapterBackgroundConfig.LIZ("homepage_groupon")) {
            return HpBadgeAdapterBackgroundExp.LIZ();
        }
        return null;
    }

    @Override // X.C0UWP
    public final void YW(final boolean z) {
        final Integer numLIZ = HpBadgeAdapterBackgroundExp.LIZ();
        if (HpBadgeAdapterBackgroundExp.LIZIZ() && numLIZ != null && numLIZ.intValue() != 0) {
            if (!HpBadgeAdapterBackgroundConfig.LIZ("homepage_groupon")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateBadgeStyle fail, business tabId: ");
                sb.append("homepage_groupon");
                sb.append(", is not in config list");
                ALog.i("MFTopTabBadgeStyleComponent", StringBuilderCache.release(sb));
                return;
            }
            this.d.put("homepage_groupon", Boolean.valueOf(z));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateBadgeStyle, isSpecializeBadge[");
            sb2.append("homepage_groupon");
            sb2.append("] = ");
            sb2.append(z);
            ALog.i("MFTopTabBadgeStyleComponent", StringBuilderCache.release(sb2));
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.03r2
                public CallbackRunnable _d_p;
                public final /* synthetic */ String a = "homepage_groupon";

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    String strCurrentShowTab;
                    int iIntValue;
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null) {
                        strCurrentShowTab = topTabAbility.currentShowTab();
                    } else {
                        strCurrentShowTab = null;
                    }
                    if (Intrinsics.areEqual(strCurrentShowTab, this.a)) {
                        if (z) {
                            iIntValue = numLIZ.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        Integer value = ((C2209671BTm) this.getViewModel()).k.getValue();
                        if (value == null || value.intValue() != iIntValue) {
                            ((C2209671BTm) this.getViewModel()).k.setValue(Integer.valueOf(iIntValue));
                            return;
                        }
                        return;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("updateBadgeStyle, tabId: ");
                    sb3.append(this.a);
                    sb3.append(", currentTab: ");
                    sb3.append(strCurrentShowTab);
                    sb3.append(", not current tab, will update in tabChange");
                    ALog.i("MFTopTabBadgeStyleComponent", StringBuilderCache.release(sb3));
                }
            });
            return;
        }
        ALog.i("MFTopTabBadgeStyleComponent", "updateBadgeStyle fail, config is null or default");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 201) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LJ(C0UWP.class, this, activity);
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.yV(this.f, "homepage_home");
            }
            ((C2209671BTm) getViewModel()).k.observe(getActivity(), new C03EI(new ALambdaS930S0100000_46(this, 476)));
            C1017803rh c1017803rh = (C1017803rh) HpBadgeStyleMonitorExp.LIZIZ.getValue();
            if (c1017803rh != null && c1017803rh.LIZIZ()) {
                TabBadgeStyleMonitorManager tabBadgeStyleMonitorManager = new TabBadgeStyleMonitorManager(getActivity());
                this.e = tabBadgeStyleMonitorManager;
                tabBadgeStyleMonitorManager.LIZIZ();
                return;
            }
            return;
        }
        if (i == 202) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(C0UWP.class, this);
            TabBadgeStyleMonitorManager tabBadgeStyleMonitorManager2 = this.e;
            if (tabBadgeStyleMonitorManager2 != null) {
                tabBadgeStyleMonitorManager2.LIZLLL();
            }
            this.e = null;
        }
    }
}
