package com.ss.android.ugc.aweme.privacy.permissionpanel.filter;

import X.C2255511D9u;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class CloseFriendsTypeItemFilter implements IPermissionItemFilter {
    public static volatile CloseFriendsTypeItemFilter LIZJ;
    public final List<Integer> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(PermissionPanelScene.PUBLISH.getValue()), Integer.valueOf(PermissionPanelScene.DRAFT.getValue()), Integer.valueOf(PermissionPanelScene.MODIFY.getValue()), Integer.valueOf(PermissionPanelScene.DETAIL.getValue()), Integer.valueOf(PermissionPanelScene.LONG_PRESS_MENU.getValue()), Integer.valueOf(PermissionPanelScene.EDIT_TITLE.getValue())});

    public static CloseFriendsTypeItemFilter LIZJ() {
        if (LIZJ == null) {
            synchronized (CloseFriendsTypeItemFilter.class) {
                if (LIZJ == null) {
                    LIZJ = new CloseFriendsTypeItemFilter();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissionpanel.filter.IPermissionItemFilter
    public final boolean LIZIZ(PermissionPanelParams panelParams) {
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        if (this.LIZIZ.contains(Integer.valueOf(panelParams.getScene().getValue())) && CloseFriendsRelationService.LIZIZ.LIZJ() >= 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissionpanel.filter.IPermissionItemFilter
    public final List LIZ(PermissionPanelParams panelParams, List itemList) {
        Function1 closeFriendsTypeItemFilter$getFilter$4;
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        if (panelParams.useNewPermissionStatus()) {
            int iLIZIZ = C2255511D9u.LIZIZ.LIZIZ();
            if (iLIZIZ == PermissionItemType.FRIEND_AND_MUTUAL_CLOSE_FRIENDS.getValue()) {
                closeFriendsTypeItemFilter$getFilter$4 = new CloseFriendsTypeItemFilter$getFilter$1(this);
            } else if (iLIZIZ == PermissionItemType.FRIEND_AND_ONE_WAY_CLOSE_FRIENDS.getValue()) {
                closeFriendsTypeItemFilter$getFilter$4 = new CloseFriendsTypeItemFilter$getFilter$2(this);
            } else {
                closeFriendsTypeItemFilter$getFilter$4 = new CloseFriendsTypeItemFilter$getFilter$3(this);
            }
        } else {
            closeFriendsTypeItemFilter$getFilter$4 = new CloseFriendsTypeItemFilter$getFilter$4(this);
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(itemList, 10));
        Iterator it = itemList.iterator();
        while (it.hasNext()) {
            List list = (List) it.next();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (!((Boolean) closeFriendsTypeItemFilter$getFilter$4.invoke(obj)).booleanValue()) {
                    arrayList2.add(obj);
                }
            }
            arrayList.add(arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (!((List) next).isEmpty()) {
                arrayList3.add(next);
            }
        }
        return arrayList3;
    }
}
