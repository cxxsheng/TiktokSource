package com.ss.android.ugc.aweme.im.sdk.chat.viewholder.like.bottom;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class InnerDialog extends BottomSheetDialog {
    public final boolean needHeightRestriction;

    public final boolean getNeedHeightRestriction() {
        return this.needHeightRestriction;
    }

    public int generateLayoutParamsHeight() {
        if (this.needHeightRestriction) {
            return (int) UIUtils.dip2Px(getContext(), 400.0f);
        }
        return -1;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        BottomSheetBehavior bottomSheetBehaviorFrom;
        super.onCreate(bundle);
        View viewFindViewById = getDelegate().findViewById(R.id.ehu);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.transparent));
        }
        int iGenerateLayoutParamsHeight = generateLayoutParamsHeight();
        if (viewFindViewById != null && (bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById)) != null) {
            bottomSheetBehaviorFrom.setPeekHeight(iGenerateLayoutParamsHeight);
            bottomSheetBehaviorFrom.setState(3);
        }
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, iGenerateLayoutParamsHeight);
            window.setGravity(80);
            window.getAttributes().gravity = 80;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerDialog(Context context, int i, boolean z) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.needHeightRestriction = z;
    }
}
