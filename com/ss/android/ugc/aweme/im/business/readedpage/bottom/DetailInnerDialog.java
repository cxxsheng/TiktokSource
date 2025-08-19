package com.ss.android.ugc.aweme.im.business.readedpage.bottom;

import X.C1740710vI2;
import android.content.Context;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.viewholder.like.bottom.InnerDialog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class DetailInnerDialog extends InnerDialog {
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.viewholder.like.bottom.InnerDialog
    public int generateLayoutParamsHeight() {
        if (getNeedHeightRestriction()) {
            return (int) (UIUtils.getScreenHeight(C1740710vI2.LIZJ()) * 0.65d);
        }
        return -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailInnerDialog(Context context, int i) {
        super(context, i, true);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
