package com.ss.android.ugc.aweme.share.social.relation;

import X.C194888116l;
import X.InterfaceC20654215lB;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class UserShareQRHelper {
    public static WeakReference<InterfaceC20654215lB> LIZ;

    public static void LIZ(ShareQrcodeConfig config, SharePackage sharePackage) {
        InterfaceC20654215lB interfaceC20654215lB;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!SettingsManager.getInstance().getBooleanValue("social_share_add_id_enable", true)) {
            return;
        }
        WeakReference<InterfaceC20654215lB> weakReference = LIZ;
        if (weakReference != null && (interfaceC20654215lB = weakReference.get()) != null) {
            interfaceC20654215lB.release();
        }
        FragmentActivity fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(config.getContext());
        if (fragmentActivityTryAsFragmentActivity != null) {
            C194888116l c194888116lLIZIZ = RelationService.INSTANCE.shareService().LIZIZ(fragmentActivityTryAsFragmentActivity, true);
            LIZ = new WeakReference<>(c194888116lLIZIZ);
            c194888116lLIZIZ.LIZJ(new ALambdaS873S0100000_42(sharePackage, 571), AFLambdaS340S0000000_42.get$arr$(308));
        }
    }
}
