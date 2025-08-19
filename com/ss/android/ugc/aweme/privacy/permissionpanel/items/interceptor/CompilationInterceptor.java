package com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor;

import X.C1086670eH8;
import X.C2255821DAz;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class CompilationInterceptor implements IItemClickInterceptor {
    public static volatile CompilationInterceptor LIZLLL;
    public final int LIZIZ = 5000;
    public final List<PermissionItemType> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new PermissionItemType[]{PermissionItemType.PRIVATE, PermissionItemType.FRIEND, PermissionItemType.PART_SEE, PermissionItemType.CLOSE_FRIENDS, PermissionItemType.FRIEND_AND_DONT_SHARE, PermissionItemType.FRIEND_AND_MUTUAL_CLOSE_FRIENDS, PermissionItemType.FRIEND_AND_ONE_WAY_CLOSE_FRIENDS, PermissionItemType.MATE, PermissionItemType.MATE_AND_DONT_SHARE});

    public static CompilationInterceptor LIZJ() {
        if (LIZLLL == null) {
            synchronized (CompilationInterceptor.class) {
                if (LIZLLL == null) {
                    LIZLLL = new CompilationInterceptor();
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
        Intrinsics.checkNotNullParameter(interceptorParams, "interceptorParams");
        if (!C1086670eH8.LIZ || !interceptorParams.LIZ.isCompilation() || !this.LIZJ.contains(interceptorParams.LIZIZ.LIZIZ)) {
            return false;
        }
        PermissionItemType permissionItemType = interceptorParams.LIZIZ.LIZIZ;
        PermissionItemType permissionItemType2 = PermissionItemType.EXCLUDE;
        if (permissionItemType == permissionItemType2) {
            Integer num = interceptorParams.LJ;
            int value = permissionItemType2.getValue();
            if ((num == null || num.intValue() != value) && !interceptorParams.LJFF.isEmpty()) {
                return false;
            }
            return true;
        }
        PermissionItemType permissionItemType3 = PermissionItemType.PART_SEE;
        if (permissionItemType != permissionItemType3) {
            return true;
        }
        Integer num2 = interceptorParams.LJ;
        int value2 = permissionItemType3.getValue();
        if ((num2 == null || num2.intValue() != value2) && !interceptorParams.LJFF.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor.IItemClickInterceptor
    public final void LIZIZ(C2255821DAz interceptorParams) {
        Intrinsics.checkNotNullParameter(interceptorParams, "interceptorParams");
        Context context = interceptorParams.LIZIZ.LIZ;
        if (context != null) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
            duxAlertDialogBuilder.autoDismiss(true);
            duxAlertDialogBuilder.title("视频将从合集中移除");
            duxAlertDialogBuilder.message("当前视频为公开内容，更改权限视频将自动移出合集");
            duxAlertDialogBuilder.forceHideCloseIcon(true);
            duxAlertDialogBuilder.horizontalButton();
            String string = context.getString(R.string.__res_0x7f116bdf);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            duxAlertDialogBuilder.positiveButton(string, new ALambdaS984S0100000_48(interceptorParams, 71));
            String string2 = context.getString(R.string.__res_0x7f116bd6);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, string2, (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
            duxAlertDialogBuilder.show();
        }
    }
}
