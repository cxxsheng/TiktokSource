package com.ss.android.ugc.aweme.closefriends.guide;

import X.C0T60;
import X.C1771910w6M;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.alligator.tools.now.camera.utils.CloseSaveLocalUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.text.SimpleDateFormat;
import kotlin.jvm.internal.AFLambdaS442S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentLogicServiceImpl implements C0T60 {
    @Override // X.C0T60
    public final boolean LIZIZ() {
        return C1771910w6M.LIZ.getBoolean("keva_is_hint_view_showed", false);
    }

    @Override // X.C0T60
    public final void LIZJ() {
        C1771910w6M.LIZ.storeBoolean("keva_is_hint_view_showed", true);
    }

    @Override // X.C0T60
    public final boolean newMomentSaveLocalWhenPublish() {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).closeFriendsExternalService().getNowComponentService().newMomentSaveLocalWhenPublish();
    }

    @Override // X.C0T60
    public final boolean newMomentSaveLocalWithFrame() {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).closeFriendsExternalService().getNowComponentService().newMomentSaveLocalWithFrame();
    }

    @Override // X.C0T60
    public final void showNewMomentSettingsDialog(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).closeFriendsExternalService().getNowComponentService().showNewMomentSettingsDialog(context);
    }

    @Override // X.C0T60
    public final void LIZ(Context context, String str, String str2, Long l, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        SimpleDateFormat simpleDateFormat = CloseSaveLocalUtils.LIZ;
        CloseSaveLocalUtils.LJI(context, str2, z, str, z2, l, AFLambdaS442S0000000_29.get$arr$(1), 4);
    }
}
