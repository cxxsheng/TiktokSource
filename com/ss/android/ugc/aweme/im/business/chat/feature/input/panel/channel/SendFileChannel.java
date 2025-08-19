package com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel;

import X.AbstractC1718440ui7;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileManageUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SendFileChannel extends AbstractC1718440ui7 {
    public final int LJIIJ;

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final int LJ() {
        return R.drawable.im_send_file_icon;
    }

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final int LJFF() {
        return R.string.__res_0x7f11494e;
    }

    @Override // X.AbstractC1718440ui7
    public final int LJIIJ() {
        return R.drawable.im_send_file_icon;
    }

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return this.LJIIJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendFileChannel(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJ = 55;
    }

    @Override // X.AbstractC1722200uoB
    public final boolean LJII(Context context, Fragment fragment) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        Context contextLJIIIIZZ = ZoomUtils.LJIIIIZZ(context);
        Activity activityLIZIZ = null;
        if (contextLJIIIIZZ != null) {
            activityLIZIZ = IMExtensionsKt.LIZIZ(contextLJIIIIZZ);
        }
        if ((activityLIZIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZIZ) != null) {
            FileManageUtil fileManageUtil = FileManageUtil.LIZ;
            ALambdaS486S0200000_13 aLambdaS486S0200000_13 = new ALambdaS486S0200000_13(this, context, 40);
            fileManageUtil.getClass();
            FileManageUtil.LJIIJ(fragmentActivity, aLambdaS486S0200000_13);
            return true;
        }
        return true;
    }
}
