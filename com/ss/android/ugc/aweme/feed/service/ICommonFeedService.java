package com.ss.android.ugc.aweme.feed.service;

import X.C765490Ttg;
import X.InterfaceC1240890iHs;
import android.view.View;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public interface ICommonFeedService {
    String LIZJ(String str);

    void LJ(String str);

    void LJFF(ItemSignature itemSignature, String str, C765490Ttg c765490Ttg);

    void LJI(ItemSignature itemSignature, C765490Ttg c765490Ttg);

    View LJII(String str);

    InterfaceC1240890iHs LJIIIIZZ();

    BaseComponentGroup<ViewModel> LJIIIZ();

    long LJIIJ(Aweme aweme);

    boolean LJIIJJI();

    BaseComponentGroup<ViewModel> LJIIL();

    boolean LJIILIIL();

    void LJIILJJIL(String str);

    boolean LJIILL(String str);

    String LJIILLIIL(String str);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes10.dex */
    public static final class ItemTypeForAnchor {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ItemTypeForAnchor[] $VALUES;
        public static final ItemTypeForAnchor IMAGE;
        public static final ItemTypeForAnchor TEXT;
        public static final ItemTypeForAnchor VIDEO;
        public final int rpcValue;

        public static EnumEntries<ItemTypeForAnchor> getEntries() {
            return $ENTRIES;
        }

        public final int getRpcValue() {
            return this.rpcValue;
        }

        public static ItemTypeForAnchor[] values() {
            return (ItemTypeForAnchor[]) $VALUES.clone();
        }

        static {
            ItemTypeForAnchor itemTypeForAnchor = new ItemTypeForAnchor("VIDEO", 0, 1);
            VIDEO = itemTypeForAnchor;
            ItemTypeForAnchor itemTypeForAnchor2 = new ItemTypeForAnchor("IMAGE", 1, 2);
            IMAGE = itemTypeForAnchor2;
            ItemTypeForAnchor itemTypeForAnchor3 = new ItemTypeForAnchor("TEXT", 2, 3);
            TEXT = itemTypeForAnchor3;
            ItemTypeForAnchor[] itemTypeForAnchorArr = {itemTypeForAnchor, itemTypeForAnchor2, itemTypeForAnchor3};
            $VALUES = itemTypeForAnchorArr;
            $ENTRIES = EnumEntriesKt.enumEntries(itemTypeForAnchorArr);
        }

        public static ItemTypeForAnchor valueOf(String str) {
            return (ItemTypeForAnchor) Enum.valueOf(ItemTypeForAnchor.class, str);
        }

        public ItemTypeForAnchor(String str, int i, int i2) {
            this.rpcValue = i2;
        }
    }

    /* loaded from: classes10.dex */
    public static final class ItemSignature {
        public final String LIZ;
        public final ItemTypeForAnchor LIZIZ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ItemSignature)) {
                return false;
            }
            ItemSignature itemSignature = (ItemSignature) obj;
            return Intrinsics.areEqual(this.LIZ, itemSignature.LIZ) && this.LIZIZ == itemSignature.LIZIZ;
        }

        public final int hashCode() {
            String str = this.LIZ;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode();
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ItemSignature(creationId=");
            sb.append(this.LIZ);
            sb.append(", itemType=");
            sb.append(this.LIZIZ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public ItemSignature(String str, ItemTypeForAnchor itemType) {
            Intrinsics.checkNotNullParameter(itemType, "itemType");
            this.LIZ = str;
            this.LIZIZ = itemType;
        }
    }
}
