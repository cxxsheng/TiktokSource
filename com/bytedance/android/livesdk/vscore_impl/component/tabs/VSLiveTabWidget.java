package com.bytedance.android.livesdk.vscore_impl.component.tabs;

import X.AnonymousClass0701;
import X.C06KD;
import X.C07JV;
import X.C07KO;
import X.C1621630sBy;
import X.C1704906fE;
import X.C1706406fT;
import X.C1809606w7;
import X.C1809806w9;
import X.C1883907Ji;
import X.C1886107Ke;
import X.C1886207Kf;
import X.C1886407Kh;
import X.C1886807Kl;
import X.C1887007Kn;
import X.C289910BHu;
import X.InterfaceC1144304Sw;
import X.InterfaceC1162704Zy;
import X.InterfaceC1876707Go;
import X.InterfaceC1886907Km;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.util.LongSparseArray;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.commonui.LivePluginProperties;
import com.bytedance.android.live.commonui.LiveSettingKeys;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.VSSettingKeys;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.vscore_api.tab.MultiTabType;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.utils.TabTraceMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.RoomKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.MatchRoomInfo;
import com.bytedance.android.livesdkapi.depend.model.live.vs.MultiTab;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VSLiveTabWidget extends LiveTabsWidget {
    public CompositeDisposable s;
    public Disposable v;

    /* renamed from: t, reason: collision with root package name */
    public final CompositeDisposable f6927t = new CompositeDisposable();
    public final Function0<Integer> u = new ALambdaS834S0100000_3(this, 394);
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 393));

    @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget
    public final InterfaceC1886907Km Ah() {
        return C07KO.LIZ;
    }

    public final C1886107Ke Mh() {
        return (C1886107Ke) this.w.getValue();
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget
    public final boolean vh() {
        return MultiTabManagerImpl.LIZ.LJIIJJI(this.dataCenter);
    }

    public static int Nh() {
        float fLIZIZ;
        if (PadConfigUtils.LIZJ()) {
            fLIZIZ = C1621630sBy.LIZIZ(108.0f);
        } else {
            fLIZIZ = C1621630sBy.LIZIZ(100.0f);
        }
        return (int) fLIZIZ;
    }

    public final void Oh() {
        IRoom iRoomLJ;
        DataCenter dataCenter = this.dataCenter;
        IRoom iRoomLJ2 = null;
        if (dataCenter != null) {
            iRoomLJ = C1883907Ji.LJ(dataCenter);
        } else {
            iRoomLJ = null;
        }
        if (!RoomKt.LIZ(iRoomLJ)) {
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null) {
                iRoomLJ2 = C1883907Ji.LJ(dataCenter2);
            }
            if (!C1883907Ji.LIZIZ(iRoomLJ2)) {
                Hh(0);
                return;
            }
        }
        Hh(Nh());
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Sh() {
        /*
            r3 = this;
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r3.dataCenter
            r1 = 0
            if (r0 == 0) goto L3a
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = X.C1883907Ji.LJ(r0)
        L9:
            boolean r0 = com.bytedance.android.livesdkapi.depend.model.live.RoomKt.LIZ(r0)
            if (r0 != 0) goto L35
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r3.dataCenter
            if (r0 == 0) goto L17
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r1 = X.C1883907Ji.LJ(r0)
        L17:
            boolean r0 = X.C1883907Ji.LIZIZ(r1)
            if (r0 != 0) goto L35
            r2 = 0
        L1e:
            kotlin.jvm.functions.Function0<java.lang.Integer> r0 = r3.u
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r0 = 2131168669(0x7f070d9d, float:1.7951646E38)
            int r0 = X.C1621630sBy.LJIIIIZZ(r0)
            r3.Jh(r1, r2, r0)
            return
        L35:
            int r2 = Nh()
            goto L1e
        L3a:
            r0 = r1
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.component.tabs.VSLiveTabWidget.Sh():void");
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget
    public final Fragment zh() {
        InterfaceC1162704Zy<InterfaceC1144304Sw<Pair<Fragment, FragmentManager>>> interfaceC1162704ZyLJFF;
        InterfaceC1144304Sw<Pair<Fragment, FragmentManager>> value;
        Pair<Fragment, FragmentManager> pair;
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.dataCenter, null);
        if (c07jvLJIJI == null || (interfaceC1162704ZyLJFF = c07jvLJIJI.LJFF()) == null || (value = interfaceC1162704ZyLJFF.getValue()) == null || (pair = value.get()) == null) {
            return null;
        }
        return pair.getFirst();
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget
    public final String Jg() {
        Long lValueOf;
        MultiTab multiTab;
        MultiTab multiTab2;
        List<MultiTab.TabItem> validTabs;
        Object next;
        String color;
        C1886207Kf c1886207Kf;
        List<C1886207Kf> list = this.f;
        if (list != null && (c1886207Kf = (C1886207Kf) CollectionsKt___CollectionsKt.getOrNull(list, this.g)) != null) {
            lValueOf = Long.valueOf(c1886207Kf.LIZIZ);
        } else {
            lValueOf = null;
        }
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        EpisodeExtraInfo episodeExtraInfoLIZ = C1883907Ji.LIZ(C1883907Ji.LJ(dataCenter));
        if (episodeExtraInfoLIZ != null && (multiTab2 = episodeExtraInfoLIZ.multiTab) != null && (validTabs = multiTab2.getValidTabs()) != null) {
            Iterator<T> it = validTabs.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    long tabId = ((MultiTab.TabItem) next).getTabId();
                    if (lValueOf != null && tabId == lValueOf.longValue()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            MultiTab.TabItem tabItem = (MultiTab.TabItem) next;
            if (tabItem != null && (color = tabItem.getColor()) != null) {
                return color;
            }
        }
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        EpisodeExtraInfo episodeExtraInfoLIZ2 = C1883907Ji.LIZ(C1883907Ji.LJ(dataCenter2));
        if (episodeExtraInfoLIZ2 == null || (multiTab = episodeExtraInfoLIZ2.multiTab) == null) {
            return null;
        }
        return multiTab.getTabTitleColor();
    }

    public final void Qh() {
        int iIndexOf;
        MultiTabRoomViewPager multiTabRoomViewPager;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && Intrinsics.areEqual(dataCenter.get("match_scroll_to_chat_channel", (String) Boolean.FALSE), Boolean.TRUE)) {
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null) {
                dataCenter2.lambda$put$1("match_scroll_to_chat_channel", Boolean.FALSE);
            }
            C1886107Ke itemPageTab = Mh();
            Intrinsics.checkNotNullParameter(itemPageTab, "itemPageTab");
            List<C1886207Kf> list = this.f;
            if (list != null && (iIndexOf = ((ArrayList) list).indexOf(itemPageTab)) != this.g && iIndexOf > 0) {
                List<C1886207Kf> list2 = this.f;
                Intrinsics.checkNotNull(list2);
                if (iIndexOf < ((ArrayList) list2).size() && (multiTabRoomViewPager = this.a) != null) {
                    multiTabRoomViewPager.setCurrentItem(iIndexOf, false);
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        super.onUnload();
        CompositeDisposable compositeDisposable = this.s;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("match_tab_all_loaded", Boolean.FALSE);
        }
        C1886407Kh c1886407Kh = this.e;
        if (c1886407Kh != null) {
            c1886407Kh.p = null;
        }
        this.r = null;
        Disposable disposable = this.v;
        if (disposable != null) {
            disposable.dispose();
        }
        this.v = null;
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.removeObserver("paid_live_player_float_layer_show_boolean", this);
        }
        MultiTabManagerImpl multiTabManagerImpl = MultiTabManagerImpl.LIZ;
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            MultiTabManagerImpl.LIZIZ.remove(Integer.valueOf(dataCenter3.hashCode()));
        }
        this.f6927t.clear();
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget
    public final Long th() {
        long tabId;
        Long l;
        Long lLIZ = LivePluginProperties.MATCH_LAST_TAB_ID.LIZ();
        MultiTabType multiTabType = MultiTabType.CHANNEL_CHAT_TAB;
        long tabId2 = multiTabType.getTabId();
        if (lLIZ != null && lLIZ.longValue() == tabId2) {
            return Long.valueOf(multiTabType.getTabId());
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (l = (Long) dataCenter.get("multitab_select_tabid", (String) Long.valueOf(MultiTabType.PUBLIC_INTERACT_TAB.getTabId()))) != null) {
            tabId = l.longValue();
        } else {
            tabId = MultiTabType.PUBLIC_INTERACT_TAB.getTabId();
        }
        return Long.valueOf(tabId);
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget
    public final List<MultiTab.TabItem> Kg() {
        IRoom iRoomLJ;
        IRoom iRoomLJ2;
        EpisodeExtraInfo episodeExtraInfoLIZ;
        MultiTab multiTab;
        List<MultiTab.TabItem> validTabs;
        IRoom iRoomLJ3;
        ArrayList arrayList = new ArrayList();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (iRoomLJ2 = C1883907Ji.LJ(dataCenter)) != null && (episodeExtraInfoLIZ = C1883907Ji.LIZ(iRoomLJ2)) != null && (multiTab = episodeExtraInfoLIZ.multiTab) != null && (validTabs = multiTab.getValidTabs()) != null) {
            for (MultiTab.TabItem tabItem : validTabs) {
                InterfaceC1876707Go interfaceC1876707GoLJI = C1704906fE.LJI();
                DataCenter dataCenter2 = this.dataCenter;
                if (dataCenter2 != null) {
                    iRoomLJ3 = C1883907Ji.LJ(dataCenter2);
                } else {
                    iRoomLJ3 = null;
                }
                if (interfaceC1876707GoLJI.LJIIIZ(iRoomLJ3, this.dataCenter).contains(Long.valueOf(tabItem.getTabId()))) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("filter tab ");
                    sb.append(tabItem.getTabId());
                    sb.append(", ");
                    sb.append(tabItem.getTabName());
                    sb.append(" cuzz of hidetabids");
                    ALogger.e("LiveMultiTab", StringBuilderCache.release(sb));
                } else if (tabItem.getTabId() == MultiTabType.CHANNEL_CHAT_TAB.getTabId()) {
                    if (!AnonymousClass0701.LIZLLL().isSaas() && AnonymousClass0701.LIZJ().LIZ(this.dataCenter)) {
                        arrayList.add(tabItem);
                    }
                } else {
                    arrayList.add(tabItem);
                }
            }
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null && (iRoomLJ = C1883907Ji.LJ(dataCenter3)) != null) {
            long roomId = iRoomLJ.getRoomId();
            LongSparseArray<ArrayList<C1887007Kn>> longSparseArray = C1886807Kl.LIZ;
            C1886807Kl.LIZ(roomId, TabTraceMonitor.MultitabLinkEvent.MultitabLoadDataInit, null);
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
    
        r6 = 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:87:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Rh() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.component.tabs.VSLiveTabWidget.Rh():void");
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget
    public final void Ih(int i) {
        Sh();
    }

    /* renamed from: com.bytedance.android.livesdk.vscore_impl.component.tabs.VSLiveTabWidget$onLoad$9, reason: invalid class name */
    public /* synthetic */ class AnonymousClass9 extends FunctionReferenceImpl implements Function1<C1809806w9, Unit> {
        public AnonymousClass9(Object obj) {
            super(1, obj, VSLiveTabWidget.class, "onEvent", "onEvent(Lcom/bytedance/android/livesdk/vscore_api/event/LiveXTabDialogShowEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C1809806w9 c1809806w9) throws Resources.NotFoundException {
            invoke2(c1809806w9);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C1809806w9 p0) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((VSLiveTabWidget) this.receiver).onEvent(p0);
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget, androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((KVData) obj);
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget
    public final void xh(long j) {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("multitab_select_tabid", Long.valueOf(j));
        }
        PluginProperty<Long> pluginProperty = LivePluginProperties.MATCH_LAST_TAB_ID;
        Long lValueOf = Long.valueOf(j);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, lValueOf);
        Kh(true);
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget
    public final C1886107Ke Ig(MultiTab.TabItem tabItem) {
        Intrinsics.checkNotNullParameter(tabItem, "tabItem");
        long tabId = tabItem.getTabId();
        MultiTabType multiTabType = MultiTabType.PUBLIC_INTERACT_TAB;
        if (tabId == multiTabType.getTabId()) {
            long tabId2 = tabItem.getTabId();
            String tabName = tabItem.getTabName();
            if (tabName == null) {
                tabName = multiTabType.getTitle();
            }
            return new C1886107Ke(tabName, C06KD.class, tabId2);
        }
        if (tabId == MultiTabType.CHANNEL_CHAT_TAB.getTabId()) {
            return Mh();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget
    public final Uri.Builder Lh(String url) {
        IRoom iRoomLJ;
        EpisodeExtraInfo episodeExtraInfoLIZ;
        MatchRoomInfo matchRoomInfo;
        String themeId;
        Intrinsics.checkNotNullParameter(url, "url");
        Uri.Builder builderBuildUpon = Uri.parse(C1706406fT.LIZ().appendCommonParams(url)).buildUpon();
        Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (iRoomLJ = C1883907Ji.LJ(dataCenter)) != null && (episodeExtraInfoLIZ = C1883907Ji.LIZ(iRoomLJ)) != null && (matchRoomInfo = episodeExtraInfoLIZ.matchRoomInfo) != null && (themeId = matchRoomInfo.getThemeId()) != null) {
            builderBuildUpon.appendQueryParameter("theme_id", themeId);
        }
        return builderBuildUpon;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget
    public final void onChanged(KVData kVData) {
        boolean zBooleanValue;
        super.onChanged(kVData);
        if (kVData == null) {
            return;
        }
        String key = kVData.getKey();
        if (key.hashCode() == 1571632565 && key.equals("paid_live_player_float_layer_show_boolean")) {
            Boolean bool = (Boolean) kVData.getData(Boolean.FALSE);
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            MultiTabRoomViewPager multiTabRoomViewPager = this.a;
            if (multiTabRoomViewPager != null) {
                multiTabRoomViewPager.setEnableSwipe(!zBooleanValue);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        if (!LiveSettingKeys.LIVE_VS_FOLD_FIX_CONFIG.getValue().getEnable() && FoldScreenUtils.LJFF() && VSSettingKeys.LIVE_MATCHROOM_MULITITAB_FOLDSCREEN_ENABLE.getValue().booleanValue()) {
            View contentView = this.contentView;
            Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
            C1809606w7.LIZ(contentView, newConfig);
        }
        super.onConfigurationChanged(newConfig);
    }

    public final void onEvent(C1809806w9 event) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(event, "event");
        Long l = event.LIZ;
        if (l != null) {
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                Intrinsics.checkNotNull(l);
                dataCenter.lambda$put$1("multitab_select_tabid", Long.valueOf(l.longValue()));
            }
            Eh();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02ae  */
    /* JADX WARN: Type inference failed for: r0v67, types: [X.07KS] */
    @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r9) {
        /*
            Method dump skipped, instructions count: 698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.component.tabs.VSLiveTabWidget.onLoad(java.lang.Object[]):void");
    }
}
