package com.ss.android.ugc.aweme.share.improve.action;

import X.C0M60;
import X.C20662215mT;
import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.action.LinkSharePlatformAction;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public final class ShareToThirdAppAction implements SheetAction {
    public final int a;
    public final SharePackage b;

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        return R.drawable.__res_0x7f0827f6;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return "share_to_third_app";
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
        return R.drawable.__res_0x7f0827f6;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        C0M60.LIZ(this, textView);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onFirstVisibleToUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onIconViewAttachedToWindow(ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
    }

    public ShareToThirdAppAction(int i, SharePackage mSharePackage) {
        Intrinsics.checkNotNullParameter(mSharePackage, "mSharePackage");
        this.a = i;
        this.b = mSharePackage;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if ((context instanceof AppCompatActivity) && this.a == 1) {
            Ref.IntRef intRef = new Ref.IntRef();
            int i = this.b.getExtras().getInt("schema_type");
            intRef.element = i;
            if (i == 0) {
                intRef.element = 1;
            }
            int i2 = this.a;
            SharePackage sharePackage2 = this.b;
            C20662215mT c20662215mT = new C20662215mT(null);
            c20662215mT.LJ = new ALambdaS247S0300000_24(this, intRef, context, 55);
            LinkSharePlatformAction linkSharePlatformAction = new LinkSharePlatformAction(i2, sharePackage2, c20662215mT, null, 8);
            linkSharePlatformAction.g = false;
            linkSharePlatformAction.execute(context, sharePackage);
        }
    }
}
