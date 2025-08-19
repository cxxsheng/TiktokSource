package com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab;

import X.C039G;
import X.C03VP;
import X.C03VQ;
import X.C0O4K;
import X.C1BN0;
import X.C788130Up6;
import X.C855560XaZ;
import X.InterfaceC1234520i7b;
import X.InterfaceC855700Xan;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.BaseEntranceConfig;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS178S1100000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes12.dex */
public final class MFC2BottomTabEntranceComponent extends BaseComponent<ViewModel> implements InterfaceC855700Xan {
    public static final /* synthetic */ Collection d;
    public C855560XaZ a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 117));
    public final C03VP c = new InterfaceC1234520i7b() { // from class: X.03VP
        /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x007b  */
        @Override // X.InterfaceC1234520i7b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LJLLLLLL(java.lang.String r5, X.C14ED r6) {
            /*
                r4 = this;
                java.lang.String r0 = "tabId"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                java.lang.String r0 = "otherTabChangeInfo"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                java.lang.String r1 = r6.LIZLLL
                java.lang.String r0 = "root"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                java.lang.String r1 = "homepage_home"
                r3 = 0
                if (r0 != 0) goto L54
                com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
                if (r0 == 0) goto L52
                java.lang.String r0 = r0.currentShowTab()
            L21:
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                if (r0 != 0) goto L54
                com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
                if (r0 == 0) goto L7b
                java.lang.String r5 = r0.currentShowTab()
            L31:
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "onChange: finalSelectTabId = "
                r1.append(r0)
                r1.append(r5)
                java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                java.lang.String r0 = "MFC2BottomTabEntranceComponent"
                com.ss.android.agilelogger.ALog.d(r0, r1)
                if (r5 == 0) goto L51
                com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.MFC2BottomTabEntranceComponent r0 = r4.a
                X.0XaZ r0 = r0.a
                if (r0 == 0) goto L51
                r0.LIZ(r5)
            L51:
                return
            L52:
                r0 = r3
                goto L21
            L54:
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
                r2 = 1
                if (r0 == 0) goto L66
                com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
                if (r0 == 0) goto L7b
                java.lang.String r5 = r0.currentShowTab(r2)
                goto L31
            L66:
                java.lang.String r0 = "homepage_hot_container"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                if (r0 == 0) goto L31
                com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
                if (r1 == 0) goto L7b
                int r0 = r6.LIZ
                java.lang.String r5 = r1.getTabId(r0, r2)
                goto L31
            L7b:
                r5 = r3
                goto L31
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C03VP.LJLLLLLL(java.lang.String, X.14ED):void");
        }
    };

    static {
        ArrayList arrayList = new ArrayList(2);
        d = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return d;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFC2BottomTabEntranceComponent";
    }

    @Override // X.InterfaceC855700Xan
    public final Map<String, String> xa1() {
        C855560XaZ c855560XaZ = this.a;
        if (c855560XaZ != null) {
            Set<Map.Entry> setEntrySet = ((LinkedHashMap) c855560XaZ.LIZLLL).entrySet();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
            for (Map.Entry entry : setEntrySet) {
                Pair pair = TuplesKt.to(entry.getKey(), ((BaseEntranceConfig) entry.getValue()).LIZIZ());
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            return linkedHashMap;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onHandleEvent(Object obj) {
        if (obj instanceof C03VQ) {
            Pi0(((C03VQ) obj).LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        super.init(fragmentOrActivity);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC855700Xan.class, this, activity);
    }

    @Override // X.InterfaceC855700Xan
    public final void vO0(String str) {
        C855560XaZ c855560XaZ = this.a;
        if (c855560XaZ != null && c855560XaZ.LJFF) {
            MapModeKtxKt.runOnUiThread(c855560XaZ, 0L, new ALambdaS178S1100000_1(c855560XaZ, str, 9));
        }
    }

    @Override // X.InterfaceC855700Xan
    public final void Pi0(boolean z) {
        C855560XaZ c855560XaZ;
        C2PreviewViewModel c2PreviewViewModel = (C2PreviewViewModel) this.b.getValue();
        if ((c2PreviewViewModel == null || !c2PreviewViewModel.bl1()) && (c855560XaZ = this.a) != null) {
            c855560XaZ.LJFF = z;
            MapModeKtxKt.runOnUiThread(c855560XaZ, 0L, new ALambdaS832S0100000_1(c855560XaZ, 116));
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            this.a = new C855560XaZ(getActivity());
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.kf1(this.c);
            }
            EventBusWrapper.register(this);
            return;
        }
        if (i == 102) {
            C855560XaZ c855560XaZ = this.a;
            if (c855560XaZ != null) {
                ((LinkedHashMap) c855560XaZ.LIZJ).clear();
            }
            this.a = null;
            C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility2 != null) {
                mPFTabChangeAbility2.bH0(this.c);
            }
            EventBusWrapper.unregister(this);
        }
    }
}
