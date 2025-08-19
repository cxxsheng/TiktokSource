package com.bytedance.ies.ugc.aweme.hunter.jsbmethod.comment.reply;

import X.C03B7;
import X.C1060860dbV;
import X.C1060870dbW;
import X.InterfaceC1051350dMA;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes18.dex */
public final class CustomTrackNode implements InterfaceC1051350dMA {
    public Map<String, ? extends Object> a;

    public CustomTrackNode() {
        this(null);
    }

    @Override // X.InterfaceC1051350dMA
    public final InterfaceC1051350dMA SE() {
        return null;
    }

    @Override // X.InterfaceC1051350dMA
    public final ITrackContext mh() {
        return null;
    }

    @Override // X.InterfaceC1051350dMA
    public final InterfaceC1051350dMA referrerTrackNode() {
        return null;
    }

    public CustomTrackNode(Object obj) {
        this.a = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1051350dMA
    public final void nh(C03B7 trackParams, String eventName) {
        HashMap map;
        Object obj;
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (this.a == null) {
            return;
        }
        EnumEntries<SupportedCmtTrackChainEvents> entries = SupportedCmtTrackChainEvents.getEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(entries, 10)), 16));
        for (SupportedCmtTrackChainEvents supportedCmtTrackChainEvents : entries) {
            linkedHashMap.put(supportedCmtTrackChainEvents.getEventName(), supportedCmtTrackChainEvents);
        }
        Map<String, ? extends Object> map2 = this.a;
        Object obj2 = null;
        if (map2 != null) {
            obj2 = map2.get(eventName);
        }
        if (!(obj2 instanceof HashMap) || (map = (HashMap) obj2) == null || (obj = linkedHashMap.get(eventName)) == null) {
            return;
        }
        C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new ALambdaS526S0200000_1(map, (HashMap<String, Object>) trackParams, (C03B7) 13));
        c1060860dbVLIZ.LIZIZ = eventName;
        c1060860dbVLIZ.LIZ(obj);
    }
}
