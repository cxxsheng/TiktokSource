package com.ss.android.ugc.aweme.privacy.permissionpanel.filter;

import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ConsumerFriendDontShareItemFilter implements IPermissionItemFilter {
    public static volatile ConsumerFriendDontShareItemFilter LIZJ;
    public final List<Integer> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(PermissionPanelScene.MODIFY.getValue()), Integer.valueOf(PermissionPanelScene.DETAIL.getValue()), Integer.valueOf(PermissionPanelScene.LONG_PRESS_MENU.getValue()), Integer.valueOf(PermissionPanelScene.EDIT_TITLE.getValue())});

    public static ConsumerFriendDontShareItemFilter LIZJ() {
        if (LIZJ == null) {
            synchronized (ConsumerFriendDontShareItemFilter.class) {
                if (LIZJ == null) {
                    LIZJ = new ConsumerFriendDontShareItemFilter();
                }
            }
        }
        return LIZJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    @Override // com.ss.android.ugc.aweme.privacy.permissionpanel.filter.IPermissionItemFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams r8) {
        /*
            r7 = this;
            java.lang.String r0 = "panelParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r1 = r8.getInitPermission()
            com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType r6 = com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType.FRIEND_AND_DONT_SHARE
            int r0 = r6.getValue()
            r5 = 1
            if (r1 != r0) goto L92
            r2 = 1
        L13:
            X.10iI r0 = X.C19362310iI.LIZIZ
            boolean r4 = r0.LJIIIIZZ()
            java.util.List<java.lang.Integer> r1 = r7.LIZIZ
            com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelScene r0 = r8.getScene()
            int r0 = r0.getValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L94
            if (r2 != 0) goto L94
            boolean r0 = r8.isStory()
            if (r0 == 0) goto L94
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r3 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r3.LJJ()
            if (r0 != 0) goto L7f
            int r1 = r8.getInitPermission()
            com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType r2 = com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType.MATE_AND_DONT_SHARE
            int r0 = r2.getValue()
            if (r1 == r0) goto L91
            com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType r0 = com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType.MATE
            int r0 = r0.getValue()
            if (r1 == r0) goto L91
            X.118W r0 = X.C118W.LIZIZ
            boolean r0 = r0.LJFF()
            if (r0 == 0) goto L7f
            if (r4 == 0) goto L7f
            int r1 = r8.getInitPermission()
            int r0 = r6.getValue()
            if (r1 == r0) goto L7f
            com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType r0 = com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType.FRIEND
            int r0 = r0.getValue()
            if (r1 == r0) goto L7f
            int r1 = r8.getInitPermission()
            int r0 = r2.getValue()
            if (r1 == r0) goto L7f
            com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType r0 = com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType.MATE
            int r0 = r0.getValue()
            if (r1 != r0) goto L91
        L7f:
            boolean r0 = r3.LJJ()
            if (r0 == 0) goto L94
            int r1 = r8.getInitPermission()
            com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType r0 = com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType.MATE_AND_DONT_SHARE
            int r0 = r0.getValue()
            if (r1 != r0) goto L94
        L91:
            return r5
        L92:
            r2 = 0
            goto L13
        L94:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.privacy.permissionpanel.filter.ConsumerFriendDontShareItemFilter.LIZIZ(com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams):boolean");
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
                if (((Number) obj).intValue() != PermissionItemType.FRIEND_AND_DONT_SHARE.getValue()) {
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
