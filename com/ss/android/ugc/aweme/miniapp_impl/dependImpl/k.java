package com.ss.android.ugc.aweme.miniapp_impl.dependImpl;

import android.app.Activity;
import android.view.View;
import com.bytedance.ies.uikit.toast.PopupToast;
import com.ss.android.ugc.aweme.miniapp_api.depend.IPopToastDepend;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class k implements IPopToastDepend {
    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IPopToastDepend
    public final void showLongToast(Activity activity, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        new PopupToast(activity).showLongToast(text);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IPopToastDepend
    public final void showToast(Activity activity, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        new PopupToast(activity).showToast(text);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IPopToastDepend
    public final void showLongToast(Activity activity, String text, int i) {
        Intrinsics.checkNotNullParameter(text, "text");
        new PopupToast(activity).showLongToast(text, i);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IPopToastDepend
    public final void showLongToast(Activity activity, int i, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        new PopupToast(activity).showLongToast(i, text);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IPopToastDepend
    public final void showToast(Activity activity, String text, int i) {
        Intrinsics.checkNotNullParameter(text, "text");
        new PopupToast(activity).showToast(text, i);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IPopToastDepend
    public final void showToast(Activity activity, int i, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        new PopupToast(activity).showLongToast(i, text);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IPopToastDepend
    public final void showToast(Activity activity, View parent, int i, int i2) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        new PopupToast(activity).showToast(parent, i, i2);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IPopToastDepend
    public final void showToast(Activity activity, View parent, int i, String text) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(text, "text");
        new PopupToast(activity).showToast(parent, i, text);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IPopToastDepend
    public final void showToast(Activity activity, int i, String text, int i2) {
        Intrinsics.checkNotNullParameter(text, "text");
        new PopupToast(activity).showToast(i, text, i2);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IPopToastDepend
    public final void showToast(Activity activity, String text, int i, int i2) {
        Intrinsics.checkNotNullParameter(text, "text");
        new PopupToast(activity).showToast(text, i, i2);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IPopToastDepend
    public final void showToast(Activity activity, int i, String text, int i2, int i3) {
        Intrinsics.checkNotNullParameter(text, "text");
        new PopupToast(activity).showToast(i, text, i2, i3);
    }
}
