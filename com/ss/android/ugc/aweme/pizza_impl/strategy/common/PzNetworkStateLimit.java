package com.ss.android.ugc.aweme.pizza_impl.strategy.common;

import X.C1790480waJ;
import X.InterfaceC1790640waZ;
import X.InterfaceC1790950wb4;
import X.InterfaceC1791130wbM;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class PzNetworkStateLimit implements InterfaceC1790640waZ {
    public List<String> LIZ = CollectionsKt__CollectionsKt.emptyList();

    @Override // X.InterfaceC1790810waq
    public final boolean LJI() {
        return false;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class NetState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ NetState[] $VALUES;
        public static final NetState MOBILE;
        public static final NetState NO_NET;
        public static final NetState WIFI;
        public final String state;

        public static EnumEntries<NetState> getEntries() {
            return $ENTRIES;
        }

        public final String getState() {
            return this.state;
        }

        public static NetState[] values() {
            return (NetState[]) $VALUES.clone();
        }

        static {
            NetState netState = new NetState("NO_NET", 0, "no_net");
            NO_NET = netState;
            NetState netState2 = new NetState("WIFI", 1, "wifi");
            WIFI = netState2;
            NetState netState3 = new NetState("MOBILE", 2, "mobile");
            MOBILE = netState3;
            NetState[] netStateArr = {netState, netState2, netState3};
            $VALUES = netStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(netStateArr);
        }

        public static NetState valueOf(String str) {
            return (NetState) Enum.valueOf(NetState.class, str);
        }

        public NetState(String str, int i, String str2) {
            this.state = str2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    @Override // X.InterfaceC1790810waq
    public final void LIZJ(C1790480waJ model) {
        ?? EmptyList;
        List list;
        Intrinsics.checkNotNullParameter(model, "model");
        Map<Object, Object> mapLIZ = model.LIZ();
        Object obj = null;
        if (mapLIZ != null) {
            obj = mapLIZ.get("enable_net_state");
        }
        if ((obj instanceof List) && (list = (List) obj) != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String lowerCase = ((String) it.next()).toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                EmptyList.add(lowerCase);
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.LIZ = EmptyList;
    }

    @Override // X.InterfaceC1790640waZ
    public final boolean LIZIZ(InterfaceC1791130wbM pzEngine, InterfaceC1790950wb4 component) {
        NetState netState;
        Intrinsics.checkNotNullParameter(pzEngine, "pzEngine");
        Intrinsics.checkNotNullParameter(component, "component");
        if (this.LIZ.isEmpty()) {
            return true;
        }
        NetworkUtils.NetworkType networkType = NetworkUtils.getNetworkType(AppContextManager.INSTANCE.getApplicationContext());
        if (networkType.isAvailable()) {
            if (networkType.isWifi()) {
                netState = NetState.WIFI;
            } else {
                netState = NetState.MOBILE;
            }
        } else {
            netState = NetState.NO_NET;
        }
        return this.LIZ.contains(netState.getState());
    }
}
