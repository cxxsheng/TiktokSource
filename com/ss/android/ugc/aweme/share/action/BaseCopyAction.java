package com.ss.android.ugc.aweme.share.action;

import X.C0M60;
import android.content.ClipData;
import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.android.ug.UGClipboardUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class BaseCopyAction implements SheetAction {
    public final int a;
    public final boolean b;

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public boolean enable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public String key() {
        return "copy";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f11804e;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return iconId();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public int iconId() {
        if (ShareProxyService.shareService().isUsingSocialActionsPanel()) {
            return R.drawable.__res_0x7f085929;
        }
        if (TiktokSkinHelper.isNightMode()) {
            return R.drawable.__res_0x7f08592c;
        }
        return R.drawable.__res_0x7f08592b;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        C0M60.LIZ(this, textView);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public void onFirstVisibleToUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onIconViewAttachedToWindow(ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public void execute(Context context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        new LinkSharePlatformAction(this.a, sharePackage, null, 0 == true ? 1 : 0, 12).execute(context, sharePackage);
    }

    public final void LIZ(Context context, String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        UGClipboardUtils uGClipboardUtils = UGClipboardUtils.INSTANCE;
        ClipData clipDataNewPlainText = ClipData.newPlainText(content, content);
        Intrinsics.checkNotNullExpressionValue(clipDataNewPlainText, "newPlainText(...)");
        UGClipboardUtils.LIZJ(uGClipboardUtils, clipDataNewPlainText, null, 6);
        if (this.b) {
            DmtToast.makePositiveToast(context, R.string.__res_0x7f111f2b).show();
        }
    }

    public BaseCopyAction(int i, String enterFrom, boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.a = i;
        this.b = z;
    }
}
