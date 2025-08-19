package com.ss.android.ugc.aweme.account.business.phone.ui;

import X.C1DE0;
import X.C2256591DDy;
import X.C800350VLa;
import X.InterfaceC2256521DDr;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.ies.dmt.ui.dialog.DmtBottomDialog;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AccountPadCenterDialog extends DmtBottomDialog implements InterfaceC2256521DDr {
    public final C800350VLa builder;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // X.InterfaceC2256521DDr
    public boolean isNeedTopBar() {
        return false;
    }

    @Override // com.bytedance.ies.dmt.ui.dialog.DmtBottomDialog
    public C800350VLa getBuilder() {
        return this.builder;
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(0, false, new C1DE0(2.0f, 2.0f, 2.0f, 12.0f), null, false, false, false, false, false, false, 4091);
    }

    @Override // X.InterfaceC2256511DDq
    public int getPadAdaptMaxHeight(AvailableWindowSize currentPageSize) {
        Intrinsics.checkNotNullParameter(currentPageSize, "currentPageSize");
        return -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountPadCenterDialog(C800350VLa builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.builder = builder;
    }

    @Override // com.bytedance.ies.dmt.ui.dialog.DmtBottomDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewFindViewById = findViewById(R.id._3rt_res_0x7f0ac12b);
        if (viewFindViewById != null) {
            ViewExtensionFunctionsKt.setMargin(viewFindViewById, UnitUtils.dp2px(16.0d), UnitUtils.dp2px(16.0d), UnitUtils.dp2px(16.0d), UnitUtils.dp2px(16.0d));
        }
        View viewFindViewById2 = findViewById(R.id._3q8_res_0x7f0ac112);
        if (viewFindViewById2 != null) {
            IMExtKt.setHeight(viewFindViewById2, UnitUtils.dp2px(56.0d));
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(R.id._3q__res_0x7f0ac114);
        if (appCompatTextView != null) {
            appCompatTextView.setTextSize(2, 17.0f);
            appCompatTextView.setGravity(48);
            appCompatTextView.setPadding(0, UnitUtils.dp2px(16.0d), 0, 0);
        }
        View viewFindViewById3 = findViewById(R.id.ehu);
        if (viewFindViewById3 != null) {
            ViewExtensionFunctionsKt.setMargin(viewFindViewById3, -1, -1, -1, 0);
        }
    }
}
