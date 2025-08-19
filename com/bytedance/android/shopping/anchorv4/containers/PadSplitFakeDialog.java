package com.bytedance.android.shopping.anchorv4.containers;

import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.commerce.uikit.base.ImmersiveAppCompatDialog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PadSplitFakeDialog extends ImmersiveAppCompatDialog {
    public final View reallyDecorView;

    public final View getReallyDecorView() {
        return this.reallyDecorView;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public <T extends View> T findViewById(int i) {
        View view = this.reallyDecorView;
        if (view != null) {
            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadSplitFakeDialog(Context context, int i, View reallyDecorView) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(reallyDecorView, "reallyDecorView");
        this.reallyDecorView = reallyDecorView;
    }
}
