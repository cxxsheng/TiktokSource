package com.ss.android.ugc.aweme.privacy.permissionpanel.filter;

import X.C118W;
import X.C19362310iI;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelScene;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ConsumerFriendItemFilter implements IPermissionItemFilter {
    public static volatile ConsumerFriendItemFilter LIZJ;
    public final List<Integer> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(PermissionPanelScene.MODIFY.getValue()), Integer.valueOf(PermissionPanelScene.DETAIL.getValue()), Integer.valueOf(PermissionPanelScene.LONG_PRESS_MENU.getValue()), Integer.valueOf(PermissionPanelScene.EDIT_TITLE.getValue())});

    public static ConsumerFriendItemFilter LIZJ() {
        if (LIZJ == null) {
            synchronized (ConsumerFriendItemFilter.class) {
                if (LIZJ == null) {
                    LIZJ = new ConsumerFriendItemFilter();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissionpanel.filter.IPermissionItemFilter
    public final boolean LIZIZ(PermissionPanelParams panelParams) {
        boolean z;
        int initPermission;
        int initPermission2;
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        int initPermission3 = panelParams.getInitPermission();
        PermissionItemType permissionItemType = PermissionItemType.FRIEND;
        if (initPermission3 == permissionItemType.getValue()) {
            z = true;
        } else {
            z = false;
        }
        boolean zLJIIIIZZ = C19362310iI.LIZIZ.LJIIIIZZ();
        if (this.LIZIZ.contains(Integer.valueOf(panelParams.getScene().getValue())) && panelParams.isStory() && !z && !PrivacyPermissionService.LIZIZ.LJJ()) {
            int initPermission4 = panelParams.getInitPermission();
            PermissionItemType permissionItemType2 = PermissionItemType.MATE;
            if (initPermission4 == permissionItemType2.getValue() || initPermission4 == PermissionItemType.MATE_AND_DONT_SHARE.getValue()) {
                return true;
            }
            if (C118W.LIZIZ.LJFF() && zLJIIIIZZ && (initPermission = panelParams.getInitPermission()) != permissionItemType.getValue() && initPermission != PermissionItemType.FRIEND_AND_DONT_SHARE.getValue() && (initPermission2 = panelParams.getInitPermission()) != permissionItemType2.getValue() && initPermission2 != PermissionItemType.MATE_AND_DONT_SHARE.getValue()) {
                return true;
            }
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
                if (((Number) obj).intValue() != PermissionItemType.FRIEND.getValue()) {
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
