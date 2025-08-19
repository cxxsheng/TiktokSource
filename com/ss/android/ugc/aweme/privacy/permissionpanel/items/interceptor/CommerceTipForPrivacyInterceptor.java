package com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor;

import X.C0WV9;
import X.C2255821DAz;
import Y.ACListenerS552S0100000_28;
import android.app.Activity;
import android.content.DialogInterface;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class CommerceTipForPrivacyInterceptor implements IItemClickInterceptor {
    public static volatile CommerceTipForPrivacyInterceptor LIZLLL;
    public final int LIZIZ = 8000;
    public final List<PermissionItemType> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new PermissionItemType[]{PermissionItemType.PRIVATE, PermissionItemType.FRIEND, PermissionItemType.MATE});

    public static CommerceTipForPrivacyInterceptor LIZJ() {
        if (LIZLLL == null) {
            synchronized (CommerceTipForPrivacyInterceptor.class) {
                if (LIZLLL == null) {
                    LIZLLL = new CommerceTipForPrivacyInterceptor();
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
        if (!interceptorParams.LIZ.isTipForPrivacy() || interceptorParams.LIZ.isSpecifyAdType() || !this.LIZJ.contains(interceptorParams.LIZIZ.LIZIZ)) {
            return false;
        }
        return interceptorParams.LIZ.isTipForPrivacy();
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor.IItemClickInterceptor
    public final void LIZIZ(C2255821DAz interceptorParams) {
        Intrinsics.checkNotNullParameter(interceptorParams, "interceptorParams");
        Activity activityLIZ = C0WV9.LIZ(interceptorParams.LIZIZ.LIZ);
        if (activityLIZ != null) {
            ALambdaS879S0100000_48 aLambdaS879S0100000_48 = new ALambdaS879S0100000_48(interceptorParams, 436);
            DmtDialog.Builder builder = new DmtDialog.Builder(activityLIZ);
            builder.setMessage(R.string.__res_0x7f116bd4);
            builder.setNegativeButton(R.string.__res_0x7f110cca, (DialogInterface.OnClickListener) null);
            builder.setPositiveButton(R.string.__res_0x7f111e60, new ACListenerS552S0100000_28(aLambdaS879S0100000_48, 15));
            builder.create().showDefaultDialog();
        }
        Function0<Unit> function0 = interceptorParams.LIZ.getPanelContext().LIZ;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
