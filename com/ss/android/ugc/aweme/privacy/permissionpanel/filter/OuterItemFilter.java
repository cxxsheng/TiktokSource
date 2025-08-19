package com.ss.android.ugc.aweme.privacy.permissionpanel.filter;

import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelScene;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class OuterItemFilter implements IPermissionItemFilter {
    public static volatile OuterItemFilter LIZJ;
    public final List<Integer> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(PermissionPanelScene.PUBLISH.getValue()), Integer.valueOf(PermissionPanelScene.DRAFT.getValue()), Integer.valueOf(PermissionPanelScene.MODIFY.getValue()), Integer.valueOf(PermissionPanelScene.DETAIL.getValue()), Integer.valueOf(PermissionPanelScene.LONG_PRESS_MENU.getValue()), Integer.valueOf(PermissionPanelScene.EDIT_TITLE.getValue())});

    public static OuterItemFilter LIZJ() {
        if (LIZJ == null) {
            synchronized (OuterItemFilter.class) {
                if (LIZJ == null) {
                    LIZJ = new OuterItemFilter();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissionpanel.filter.IPermissionItemFilter
    public final boolean LIZIZ(PermissionPanelParams panelParams) {
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        if (this.LIZIZ.contains(Integer.valueOf(panelParams.getScene().getValue())) && (!panelParams.getDisablePermissionItemTypeList().isEmpty())) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissionpanel.filter.IPermissionItemFilter
    public final List LIZ(PermissionPanelParams panelParams, List itemList) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(itemList, 10));
        Iterator it = itemList.iterator();
        while (it.hasNext()) {
            List list = (List) it.next();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                int iIntValue = ((Number) obj).intValue();
                List<PermissionItemType> disablePermissionItemTypeList = panelParams.getDisablePermissionItemTypeList();
                if (disablePermissionItemTypeList != null) {
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(disablePermissionItemTypeList, 10));
                    Iterator<T> it2 = disablePermissionItemTypeList.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(Integer.valueOf(((PermissionItemType) it2.next()).getValue()));
                    }
                    List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3);
                    if (mutableList == null || !mutableList.contains(Integer.valueOf(iIntValue))) {
                    }
                }
                arrayList2.add(obj);
            }
            arrayList.add(arrayList2);
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object next = it3.next();
            if (!((List) next).isEmpty()) {
                arrayList4.add(next);
            }
        }
        return arrayList4;
    }
}
