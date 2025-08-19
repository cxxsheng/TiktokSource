package com.ss.android.ugc.luckybird.pendant.core.view.material.anim;

import X.C1135750fYI;
import X.InterfaceC1135920fYZ;
import X.InterfaceC1136130fYu;
import java.util.HashMap;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PendantAnimationLayerFactory {
    public final InterfaceC1135920fYZ LIZ;
    public final HashMap<String, Class<? extends InterfaceC1136130fYu>> LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LayerName {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LayerName[] $VALUES;
        public static final LayerName RED_COLLECT;
        public final String strVal = "newbie_long_node_video";

        public static EnumEntries<LayerName> getEntries() {
            return $ENTRIES;
        }

        public final String getStrVal() {
            return this.strVal;
        }

        public static LayerName[] values() {
            return (LayerName[]) $VALUES.clone();
        }

        static {
            LayerName layerName = new LayerName();
            RED_COLLECT = layerName;
            LayerName[] layerNameArr = {layerName};
            $VALUES = layerNameArr;
            $ENTRIES = EnumEntriesKt.enumEntries(layerNameArr);
        }

        public static LayerName valueOf(String str) {
            return (LayerName) Enum.valueOf(LayerName.class, str);
        }
    }

    public PendantAnimationLayerFactory(InterfaceC1135920fYZ pendantView) {
        Intrinsics.checkNotNullParameter(pendantView, "pendantView");
        this.LIZ = pendantView;
        HashMap<String, Class<? extends InterfaceC1136130fYu>> map = new HashMap<>(5);
        this.LIZIZ = map;
        map.put(LayerName.RED_COLLECT.getStrVal(), C1135750fYI.class);
    }
}
