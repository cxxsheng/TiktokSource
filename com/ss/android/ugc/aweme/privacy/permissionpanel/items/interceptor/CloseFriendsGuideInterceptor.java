package com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor;

import X.C194921117s;
import X.C19920812qB;
import X.C19920912qC;
import X.C2255821DAz;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class CloseFriendsGuideInterceptor implements IItemClickInterceptor {
    public static volatile CloseFriendsGuideInterceptor LIZLLL;
    public final int LIZIZ = 6000;
    public final List<PermissionItemType> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new PermissionItemType[]{PermissionItemType.CLOSE_FRIENDS, PermissionItemType.FRIEND_AND_MUTUAL_CLOSE_FRIENDS, PermissionItemType.FRIEND_AND_ONE_WAY_CLOSE_FRIENDS});

    public static CloseFriendsGuideInterceptor LIZJ() {
        if (LIZLLL == null) {
            synchronized (CloseFriendsGuideInterceptor.class) {
                if (LIZLLL == null) {
                    LIZLLL = new CloseFriendsGuideInterceptor();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor.IItemClickInterceptor
    public final int getPriority() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor.IItemClickInterceptor
    public final boolean LIZ(C2255821DAz interceptorParams) {
        boolean z;
        Intrinsics.checkNotNullParameter(interceptorParams, "interceptorParams");
        if (!this.LIZJ.contains(interceptorParams.LIZIZ.LIZIZ) || !interceptorParams.LIZ.getShouldShowCloseFriendsGuide()) {
            return false;
        }
        PermissionPanelParams permissionPanelParams = interceptorParams.LIZ;
        if (CloseFriendsRelationService.LIZIZ.LIZJ() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!PrivacyPermissionService.LIZIZ.isCloseFriends(permissionPanelParams.getInitPermission()) && (!z || !C194921117s.LIZIZ.isExperimentOn())) {
            return false;
        }
        String str = C19920812qB.LIZIZ;
        if (!C19920912qC.LIZ().LIZ()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027 A[PHI: r1
      0x0027: PHI (r1v4 android.content.Context) = (r1v3 android.content.Context), (r1v6 android.content.Context) binds: [B:11:0x0025, B:5:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor.IItemClickInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C2255821DAz r9) {
        /*
            r8 = this;
            java.lang.String r0 = "interceptorParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams r0 = r9.LIZ
            androidx.lifecycle.LifecycleOwner r1 = r0.getOuterLifecycleOwner()
            boolean r0 = r1 instanceof android.app.Activity
            if (r0 == 0) goto L13
            android.content.Context r1 = (android.content.Context) r1
            if (r1 != 0) goto L27
        L13:
            com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams r0 = r9.LIZ
            androidx.lifecycle.LifecycleOwner r1 = r0.getOuterLifecycleOwner()
            boolean r0 = r1 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L5a
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
            if (r1 == 0) goto L5a
            androidx.fragment.app.FragmentActivity r1 = r1.getActivity()
            if (r1 == 0) goto L5a
        L27:
            com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder r2 = new com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder
            r2.<init>(r1)
            java.lang.String r0 = "发布作品后，不会因为你移除或新增密友而改变该作品的可见范围。"
            r2.message(r0)
            java.lang.String r0 = "该作品仅当前的密友可见"
            r2.title(r0)
            java.lang.String r3 = "取消"
            X.1DBV r4 = new android.content.DialogInterface.OnClickListener() { // from class: X.1DBV
                static {
                    /*
                        X.1DBV r0 = new X.1DBV
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.1DBV) X.1DBV.a X.1DBV
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1DBV.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1DBV.<init>():void");
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(android.content.DialogInterface r1, int r2) {
                    /*
                        r0 = this;
                        r1.dismiss()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1DBV.onClick(android.content.DialogInterface, int):void");
                }
            }
            r5 = 0
            r6 = 4
            r7 = r5
            com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder.negativeButton$default(r2, r3, r4, r5, r6, r7)
            java.lang.String r3 = "知道了"
            Y.ACListenerS567S0100000_48 r4 = new Y.ACListenerS567S0100000_48
            r0 = 10
            r4.<init>(r9, r0)
            r7 = r5
            com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder.positiveButton$default(r2, r3, r4, r5, r6, r7)
            com.bytedance.dux.dialog.alert.DuxAlertDialog r1 = r2.LIZ()
            if (r1 == 0) goto L5a
            r0 = 0
            r1.setCanceledOnTouchOutside(r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(r1)
        L5a:
            java.lang.String r0 = X.C19920812qB.LIZIZ
            X.12qB r0 = X.C19920912qC.LIZ()
            r0.LIZIZ()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor.CloseFriendsGuideInterceptor.LIZIZ(X.1DAz):void");
    }
}
