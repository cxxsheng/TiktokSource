package com.bytedance.creativex.mediaimport.repository.internal.iterablesource;

import X.C0IFC;
import X.C567770M8m;
import X.C567780M8n;
import X.C567810M8q;
import X.InterfaceC567750M8k;
import X.InterfaceC568000M9j;
import com.bytedance.creativex.mediaimport.repository.internal.main.GroupItemInternal;
import defpackage.ECShopBackgroundModuleV2;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class IteratorFunctionsKt {
    public static final boolean LIZJ(C567770M8m materialRange, C0IFC materialCursor) {
        Intrinsics.checkNotNullParameter(materialRange, "materialRange");
        Intrinsics.checkNotNullParameter(materialCursor, "materialCursor");
        if (C567810M8q.LIZ(materialRange)) {
            if (!materialCursor.LIZIZ) {
                return true;
            }
            return false;
        }
        if (materialCursor.LIZ >= materialRange.LIZ + materialRange.LIZIZ) {
            return true;
        }
        return false;
    }

    public static final <GROUP_ITEM, GROUP_ITEM_KEY> void LIZIZ(InterfaceC568000M9j interfaceC568000M9j, Function1<? super InterfaceC568000M9j, ? extends List<? extends GROUP_ITEM_KEY>> groupItemKeysProvider, Function1<? super GROUP_ITEM_KEY, ? extends GROUP_ITEM> groupItemProvider, Function3<? super InterfaceC568000M9j, ? super GROUP_ITEM_KEY, ? super GROUP_ITEM, Unit> addToGroupItemBlock) {
        Intrinsics.checkNotNullParameter(interfaceC568000M9j, "<this>");
        Intrinsics.checkNotNullParameter(groupItemKeysProvider, "groupItemKeysProvider");
        Intrinsics.checkNotNullParameter(groupItemProvider, "groupItemProvider");
        Intrinsics.checkNotNullParameter(addToGroupItemBlock, "addToGroupItemBlock");
        Iterator<T> it = groupItemKeysProvider.invoke(interfaceC568000M9j).iterator();
        while (it.hasNext()) {
            ECShopBackgroundModuleV2 eCShopBackgroundModuleV2 = (Object) it.next();
            GROUP_ITEM group_itemInvoke = groupItemProvider.invoke(eCShopBackgroundModuleV2);
            if (group_itemInvoke != null) {
                addToGroupItemBlock.invoke(interfaceC568000M9j, eCShopBackgroundModuleV2, group_itemInvoke);
            }
        }
    }

    public static final <FOLDER_KEY, CATEGORY_TYPE, MAP_KEY> void LIZ(InterfaceC568000M9j interfaceC568000M9j, final InterfaceC567750M8k groupStrategy, Function1<? super C567780M8n, GroupItemInternal> groupItemProvider, final Class<? extends InterfaceC567750M8k> groupStrategyClazz, final FOLDER_KEY folder_key, final CATEGORY_TYPE category_type, final Map<MAP_KEY, GroupItemInternal> changedGroups, final Function4<? super FOLDER_KEY, ? super CATEGORY_TYPE, ? super Class<? extends InterfaceC567750M8k>, ? super C567780M8n, ? extends MAP_KEY> mapKeyProvider) {
        Intrinsics.checkNotNullParameter(interfaceC568000M9j, "<this>");
        Intrinsics.checkNotNullParameter(groupStrategy, "groupStrategy");
        Intrinsics.checkNotNullParameter(groupItemProvider, "groupItemProvider");
        Intrinsics.checkNotNullParameter(groupStrategyClazz, "groupStrategyClazz");
        Intrinsics.checkNotNullParameter(changedGroups, "changedGroups");
        Intrinsics.checkNotNullParameter(mapKeyProvider, "mapKeyProvider");
        LIZIZ(interfaceC568000M9j, new ALambdaS486S0200000_13(groupStrategy, interfaceC568000M9j, 14), groupItemProvider, new Function3<InterfaceC568000M9j, C567780M8n, GroupItemInternal, Unit>() { // from class: com.bytedance.creativex.mediaimport.repository.internal.iterablesource.IteratorFunctionsKt$addToGroup$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC568000M9j interfaceC568000M9j2, C567780M8n c567780M8n, GroupItemInternal groupItemInternal) {
                InterfaceC568000M9j materialItem = interfaceC568000M9j2;
                C567780M8n groupKey = c567780M8n;
                GroupItemInternal groupItem = groupItemInternal;
                Intrinsics.checkNotNullParameter(materialItem, "materialItem");
                Intrinsics.checkNotNullParameter(groupKey, "groupKey");
                Intrinsics.checkNotNullParameter(groupItem, "groupItem");
                Comparator<InterfaceC568000M9j> comparatorLIZ = groupStrategy.LIZ(groupKey);
                Object objLastOrNull = CollectionsKt___CollectionsKt.lastOrNull((List<? extends Object>) groupItem.c);
                Function4<FOLDER_KEY, CATEGORY_TYPE, Class<? extends InterfaceC567750M8k>, C567780M8n, MAP_KEY> function4 = mapKeyProvider;
                FOLDER_KEY folder_key2 = folder_key;
                CATEGORY_TYPE category_type2 = category_type;
                Class<? extends InterfaceC567750M8k> cls = groupStrategyClazz;
                Map<MAP_KEY, GroupItemInternal> map = changedGroups;
                if (comparatorLIZ != 0 && objLastOrNull != null) {
                    int iCompare = comparatorLIZ.compare(materialItem, objLastOrNull);
                    Object objInvoke = function4.invoke(folder_key2, category_type2, cls, groupKey);
                    if (iCompare < 0) {
                        map.put(objInvoke, groupItem);
                    }
                }
                ((ArrayList) groupItem.c).add(materialItem);
                return Unit.INSTANCE;
            }
        });
    }
}
