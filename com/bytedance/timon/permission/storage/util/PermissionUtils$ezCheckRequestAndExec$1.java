package com.bytedance.timon.permission.storage.util;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.callback.TimonMediaCallback;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes5.dex */
public final class PermissionUtils$ezCheckRequestAndExec$1 extends Lambda implements Function3<Boolean, String[], String[], Unit> {
    public final /* synthetic */ FragmentActivity $activity;
    public final /* synthetic */ Function0 $block;
    public final /* synthetic */ TimonMediaCallback $callback;
    public final /* synthetic */ TimonMedia.ExtraInfo $info;
    public final /* synthetic */ String[] $permissions;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionUtils$ezCheckRequestAndExec$1(TimonMedia.ExtraInfo extraInfo, FragmentActivity fragmentActivity, String[] strArr, Function0 function0, TimonMediaCallback timonMediaCallback) {
        super(3);
        this.$info = extraInfo;
        this.$activity = fragmentActivity;
        this.$permissions = strArr;
        this.$block = function0;
        this.$callback = timonMediaCallback;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0082, code lost:
    
        r8.$callback.LIZ(com.bytedance.timon.permission.storage.constant.ResultCode.DeniedPermission.getValue(), null, null);
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean r9, java.lang.String[] r10, java.lang.String[] r11) {
        /*
            r8 = this;
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r2 = r9.booleanValue()
            java.lang.String[] r10 = (java.lang.String[]) r10
            java.lang.String[] r11 = (java.lang.String[]) r11
            com.bytedance.timon.permission.storage.TimonMedia$ExtraInfo r0 = r8.$info
            kotlin.jvm.functions.Function3<? super java.lang.Boolean, ? super java.lang.String[], ? super java.lang.String[], kotlin.Unit> r1 = r0.LIZIZ
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            r1.invoke(r0, r10, r11)
            if (r2 != 0) goto L34
            com.bytedance.timon.permission.storage.TimonMedia$ExtraInfo r0 = r8.$info
            boolean r0 = r0.LJIIL
            if (r0 != 0) goto L34
            androidx.fragment.app.FragmentActivity r2 = r8.$activity
            java.lang.String[] r0 = r8.$permissions
            java.lang.String r1 = "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"
            boolean r0 = kotlin.collections.ArraysKt.contains(r0, r1)
            r7 = 0
            if (r0 == 0) goto L3c
            java.lang.String[] r0 = new java.lang.String[]{r1}
            boolean r0 = X.C538400KxH.LIZJ(r2, r0)
            if (r0 == 0) goto L3c
        L34:
            kotlin.jvm.functions.Function0 r0 = r8.$block
            r0.invoke()
        L39:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3c:
            com.bytedance.timon.permission.storage.TimonMedia$ExtraInfo r0 = r8.$info
            boolean r0 = r0.LJ
            if (r0 == 0) goto L57
            androidx.fragment.app.FragmentActivity r4 = r8.$activity
            java.lang.String[] r3 = r8.$permissions
            if (r4 == 0) goto L57
            int r2 = r3.length
            r1 = 0
        L4a:
            if (r1 >= r2) goto L34
            r0 = r3[r1]
            int r0 = androidx.core.content.ContextCompat.checkSelfPermission(r4, r0)
            if (r0 != 0) goto L57
            int r1 = r1 + 1
            goto L4a
        L57:
            java.lang.String[] r4 = r8.$permissions
            int r3 = r4.length
            r2 = 0
        L5b:
            if (r2 >= r3) goto L82
            r1 = r4[r2]
            androidx.fragment.app.FragmentActivity r0 = r8.$activity
            boolean r0 = X.C538400KxH.LIZLLL(r0, r1)
            if (r0 == 0) goto Lb8
            com.bytedance.timon.permission.storage.TimonMedia$ExtraInfo r1 = r8.$info
            boolean r0 = r1.LJIIJ
            if (r0 == 0) goto L8f
            com.bytedance.timon.permission.ui.PermissionRetainDialog r4 = new com.bytedance.timon.permission.ui.PermissionRetainDialog
            androidx.fragment.app.FragmentActivity r3 = r8.$activity
            java.lang.String[] r2 = r8.$permissions
            com.bytedance.timon.permission.storage.TimonMedia$ExtraInfo r0 = r8.$info
            java.lang.String r1 = r0.LJIIJJI
            X.0KxI r0 = new X.0KxI
            r0.<init>()
            r4.<init>(r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(r4)
        L82:
            com.bytedance.timon.permission.storage.callback.TimonMediaCallback r2 = r8.$callback
            com.bytedance.timon.permission.storage.constant.ResultCode r0 = com.bytedance.timon.permission.storage.constant.ResultCode.DeniedPermission
            int r1 = r0.getValue()
            r0 = 0
            r2.LIZ(r1, r0, r0)
            goto L39
        L8f:
            kotlin.jvm.functions.Function1<? super java.lang.String[], kotlin.Unit> r6 = r1.LIZJ
            java.lang.String[] r5 = r8.$permissions
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r3 = r5.length
            r2 = 0
        L9a:
            if (r2 >= r3) goto Lac
            r1 = r5[r2]
            androidx.fragment.app.FragmentActivity r0 = r8.$activity
            boolean r0 = X.C538400KxH.LIZLLL(r0, r1)
            if (r0 == 0) goto La9
            r4.add(r1)
        La9:
            int r2 = r2 + 1
            goto L9a
        Lac:
            java.lang.String[] r0 = new java.lang.String[r7]
            java.lang.Object[] r0 = r4.toArray(r0)
            if (r0 == 0) goto Lbb
            r6.invoke(r0)
            goto L82
        Lb8:
            int r2 = r2 + 1
            goto L5b
        Lbb:
            kotlin.TypeCastException r1 = new kotlin.TypeCastException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Array<T>"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.permission.storage.util.PermissionUtils$ezCheckRequestAndExec$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
