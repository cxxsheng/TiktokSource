package com.bytedance.android.livesdkapi.depend.model.live.vs;

import X.C07WH;
import X.C0A2Z;
import X.C0A8D;
import X.C0A8F;
import X.C0A8G;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IBubble;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IMultiTab;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ITabItem;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.ALambdaS836S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class MultiTab extends FlexModelBase<IMultiTab> implements IMultiTab, InterfaceC2508409lX, C07WH {
    public static final C0A8D Companion = new C0A8D();
    public static final InterfaceC21248117ym<MultiTab> META;
    public static final AtomicLong count;
    public static final InterfaceC21252217zR meta_disable_background;
    public static final InterfaceC21252217zR meta_tab_title_color;
    public static final InterfaceC21252217zR meta_tabs;

    @SerializedName("disable_background")
    public int disableBackground;

    @SerializedName("tab_title_color")
    public String tabTitleColor;

    @SerializedName("tabs")
    public List<TabItem> tabs;
    public final Lazy validTabs$delegate;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IMultiTab
    public int getDisableBackground() {
        return ((Integer) getDataNode().get(meta_disable_background, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IMultiTab
    public String getTabTitleColor() {
        return (String) getDataNode().get(meta_tab_title_color, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IMultiTab
    public List<TabItem> getTabs() {
        return (List) getDataNode().get(meta_tabs, new ArrayList());
    }

    public void setDisableBackground(int i) {
        getDataNode().set(meta_disable_background, Integer.valueOf(i));
    }

    public void setTabTitleColor(String str) {
        getDataNode().set(meta_tab_title_color, str);
    }

    public void setTabs(List<TabItem> list) {
        getDataNode().set(meta_tabs, list);
    }

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class Bubble extends FlexModelBase<IBubble> implements IBubble, InterfaceC2508409lX, C07WH {
        public static final C0A8G Companion = new C0A8G();
        public static final InterfaceC21248117ym<Bubble> META;
        public static final InterfaceC21252217zR meta_bubble_id;
        public static final InterfaceC21252217zR meta_bubble_text;
        public static final InterfaceC21252217zR meta_delay;
        public static final InterfaceC21252217zR meta_duration;
        public static final InterfaceC21252217zR meta_switch;

        @SerializedName("bubble_id")
        public long bubbleId;

        @SerializedName("bubble_text")
        public String bubbleText;

        @SerializedName("delay")
        public long delay;

        @SerializedName("duration")
        public long duration;
        public long showTabId;

        /* renamed from: switch, reason: not valid java name */
        @SerializedName("switch")
        public int f5switch;

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IBubble
        public long getBubbleId() {
            return ((Long) getDataNode().get(meta_bubble_id, 0L)).longValue();
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IBubble
        public String getBubbleText() {
            return (String) getDataNode().get(meta_bubble_text, null);
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IBubble
        public long getDelay() {
            return ((Long) getDataNode().get(meta_delay, 0L)).longValue();
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IBubble
        public long getDuration() {
            return ((Long) getDataNode().get(meta_duration, 0L)).longValue();
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IBubble
        public int getSwitch() {
            return ((Integer) getDataNode().get(meta_switch, 0)).intValue();
        }

        public void setBubbleId(long j) {
            getDataNode().set(meta_bubble_id, Long.valueOf(j));
        }

        public void setBubbleText(String str) {
            getDataNode().set(meta_bubble_text, str);
        }

        public void setDelay(long j) {
            getDataNode().set(meta_delay, Long.valueOf(j));
        }

        public void setDuration(long j) {
            getDataNode().set(meta_duration, Long.valueOf(j));
        }

        public void setSwitch(int i) {
            getDataNode().set(meta_switch, Integer.valueOf(i));
        }

        public final long getShowTabId() {
            return this.showTabId;
        }

        public Bubble() {
            super(IBubble.class);
            this.showTabId = -1L;
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("switch", 1, C260330A2a.LIZJ, null);
            meta_switch = c21247917yk;
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("bubble_id", 2, c0a2z, null);
            meta_bubble_id = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("duration", 3, c0a2z, null);
            meta_duration = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("delay", 4, c0a2z, null);
            meta_delay = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("bubble_text", 5, C260390A2g.LIZJ, null);
            meta_bubble_text = c21247917yk5;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk5, c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(Bubble.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.MultiTab.Bubble");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 5);
            META = new C21247817yj(Bubble.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bubble_text:");
            sb.append(getBubbleText());
            sb.append(", bubbleId:");
            sb.append(getBubbleId());
            sb.append(", switch:");
            sb.append(getSwitch());
            sb.append(", delay:");
            sb.append(getDelay());
            sb.append(", duration:");
            sb.append(getDuration());
            sb.append(", showTabId:");
            sb.append(this.showTabId);
            return StringBuilderCache.release(sb);
        }

        public final void setShowTabId(long j) {
            this.showTabId = j;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Bubble(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.showTabId = -1L;
            getDataNode().initWith(reader, META);
        }
    }

    public final List<TabItem> getValidTabs() {
        return (List) this.validTabs$delegate.getValue();
    }

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class TabItem extends FlexModelBase<ITabItem> implements ITabItem, InterfaceC2508409lX, C07WH {
        public static final C0A8F Companion = new C0A8F();
        public static final InterfaceC21248117ym<TabItem> META;
        public static final InterfaceC21252217zR meta_bubble;
        public static final InterfaceC21252217zR meta_color;
        public static final InterfaceC21252217zR meta_disable_preload;
        public static final InterfaceC21252217zR meta_jump_link;
        public static final InterfaceC21252217zR meta_tab_id;
        public static final InterfaceC21252217zR meta_tab_name;
        public static final InterfaceC21252217zR meta_tab_show_type;
        public static final InterfaceC21252217zR meta_tab_type;

        @SerializedName("bubble")
        public Bubble bubble;
        public NullableCachedModelProperty<Bubble> bubbleDelegate;

        @SerializedName("color")
        public String color;

        @SerializedName("disable_preload")
        public int disablePreload;

        @SerializedName("jump_link")
        public String schema;

        @SerializedName("tab_show_type")
        public int showType;

        @SerializedName("tab_id")
        public long tabId;

        @SerializedName("tab_name")
        public String tabName;

        @SerializedName("tab_type")
        public long tabType;

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ITabItem
        public Bubble getBubble() {
            return this.bubbleDelegate.getValue();
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ITabItem
        public String getColor() {
            return (String) getDataNode().get(meta_color, "");
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ITabItem
        public int getDisablePreload() {
            return ((Integer) getDataNode().get(meta_disable_preload, 0)).intValue();
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ITabItem
        public String getSchema() {
            return (String) getDataNode().get(meta_jump_link, null);
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ITabItem
        public int getShowType() {
            return ((Integer) getDataNode().get(meta_tab_show_type, 0)).intValue();
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ITabItem
        public long getTabId() {
            return ((Long) getDataNode().get(meta_tab_id, 0L)).longValue();
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ITabItem
        public String getTabName() {
            return (String) getDataNode().get(meta_tab_name, null);
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ITabItem
        public long getTabType() {
            return ((Long) getDataNode().get(meta_tab_type, 0L)).longValue();
        }

        public void setBubble(Bubble bubble) {
            this.bubbleDelegate.setValue(bubble);
        }

        public void setColor(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            getDataNode().set(meta_color, str);
        }

        public void setDisablePreload(int i) {
            getDataNode().set(meta_disable_preload, Integer.valueOf(i));
        }

        public void setSchema(String str) {
            getDataNode().set(meta_jump_link, str);
        }

        public void setShowType(int i) {
            getDataNode().set(meta_tab_show_type, Integer.valueOf(i));
        }

        public void setTabId(long j) {
            getDataNode().set(meta_tab_id, Long.valueOf(j));
        }

        public void setTabName(String str) {
            getDataNode().set(meta_tab_name, str);
        }

        public void setTabType(long j) {
            getDataNode().set(meta_tab_type, Long.valueOf(j));
        }

        public TabItem() {
            super(ITabItem.class);
            this.bubbleDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_bubble, null);
        }

        static {
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("tab_type", 1, c0a2z, null);
            meta_tab_type = c21247917yk;
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("tab_name", 2, c260390A2g, null);
            meta_tab_name = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("jump_link", 3, c260390A2g, null);
            meta_jump_link = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("tab_id", 4, c0a2z, null);
            meta_tab_id = c21247917yk4;
            C260330A2a c260330A2a = C260330A2a.LIZJ;
            C21247917yk c21247917yk5 = new C21247917yk("tab_show_type", 5, c260330A2a, null);
            meta_tab_show_type = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("bubble", 7, new C21247617yh("webcast.data.MultiTab.Bubble"), AFLambdaS301S0000000_5.get$arr$(3175));
            meta_bubble = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("disable_preload", 8, c260330A2a, null);
            meta_disable_preload = c21247917yk7;
            C21247917yk c21247917yk8 = new C21247917yk("color", 9, c260390A2g, null);
            meta_color = c21247917yk8;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk8, c21247917yk6, c21247917yk7, c21247917yk2, c21247917yk3, c21247917yk5};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TabItem.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.MultiTab.TabItem");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 8);
            META = new C21247817yj(TabItem.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public TabItem(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.bubbleDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_bubble, null);
            getDataNode().initWith(reader, META);
        }
    }

    public MultiTab() {
        super(IMultiTab.class);
        this.validTabs$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS836S0100000_5(this, 15));
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("tabs", 2, new C1607280rop(new C21247617yh("webcast.data.MultiTab.TabItem")), AFLambdaS301S0000000_5.get$arr$(3174));
        meta_tabs = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("tab_title_color", 1, C260390A2g.LIZJ, null);
        meta_tab_title_color = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("disable_background", 4, C260330A2a.LIZJ, null);
        meta_disable_background = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MultiTab.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MultiTab");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(MultiTab.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        count = new AtomicLong(100L);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiTab(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.validTabs$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS836S0100000_5(this, 15));
        getDataNode().initWith(reader, META);
    }
}
