package com.ss.android.ugc.aweme.im.sdk.searchshare.huolongguo;

import X.AbstractC1843000xx1;
import X.C1842590xwM;
import X.C1843030xx4;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.SearchShareListAdapter;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1021S0100000_36;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes31.dex */
public final class HuolongguoChatSearchShareListAdapter extends SearchShareListAdapter {
    public final EnterRelationParams P;
    public final Lazy Q;
    public Function1<? super String, Unit> R;
    public final Function3<? super Integer, ? super Integer, ? super View, Unit> S;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ItemType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ItemType[] $VALUES;
        public static final ItemType GROUP;
        public static final ItemType PRIVATE;
        public final String value;

        public static EnumEntries<ItemType> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static ItemType[] values() {
            return (ItemType[]) $VALUES.clone();
        }

        static {
            ItemType itemType = new ItemType("GROUP", 0, "group");
            GROUP = itemType;
            ItemType itemType2 = new ItemType("PRIVATE", 1, "private");
            PRIVATE = itemType2;
            ItemType[] itemTypeArr = {itemType, itemType2};
            $VALUES = itemTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(itemTypeArr);
        }

        public static ItemType valueOf(String str) {
            return (ItemType) Enum.valueOf(ItemType.class, str);
        }

        public ItemType(String str, int i, String str2) {
            this.value = str2;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.SearchShareListAdapter
    public final Function3<Integer, Integer, View, Unit> LLLZLZ() {
        return this.S;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.SearchShareListAdapter
    public final SearchShareListViewModel LLLZZ() {
        return (SearchShareListViewModel) this.Q.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.SearchShareListAdapter, X.AbstractC1842950xww
    public final AbstractC1843000xx1 LLLZIIL(ViewGroup parent, LifecycleOwner owner) {
        String str;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(owner, "owner");
        EnterRelationParams enterRelationParams = this.P;
        if (enterRelationParams != null) {
            str = enterRelationParams.g1;
        } else {
            str = null;
        }
        return new C1843030xx4(owner, parent, str, this.S);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HuolongguoChatSearchShareListAdapter(HuolongguoChatSearchShareFragment owner, EnterRelationParams enterRelationParams) {
        super(owner);
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.P = enterRelationParams;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(C1842590xwM.class);
        this.Q = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8(owner, orCreateKotlinClass, orCreateKotlinClass, 27));
        this.S = new ALambdaS1021S0100000_36(this, 12);
    }
}
