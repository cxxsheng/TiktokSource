package com.ss.android.ugc.aweme.refactor.douyin.live.share;

import X.C0M60;
import X.C20662215mT;
import X.C20675815of;
import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.action.LinkSharePlatformAction;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import kotlin.jvm.internal.ALambdaS102S0400000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public final class LiveShareToThirdAppAction implements SheetAction {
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
        return R.drawable.__res_0x7f086cca;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return "copy";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f118112;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return R.drawable.__res_0x7f086cca;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        C0M60.LIZ(this, textView);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onIconViewAttachedToWindow(ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onFirstVisibleToUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C20675815of.LIZIZ(this.b, "copy");
    }

    public LiveShareToThirdAppAction(int i, SharePackage mSharePackage) {
        Intrinsics.checkNotNullParameter(mSharePackage, "mSharePackage");
        this.a = i;
        this.b = mSharePackage;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (context instanceof AppCompatActivity) {
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = this.b.getExtras().getInt("schema_type");
            int i = this.a;
            SharePackage sharePackage2 = this.b;
            C20662215mT c20662215mT = new C20662215mT(null);
            c20662215mT.LJ = new ALambdaS102S0400000_24(this, intRef, sharePackage, context, 10);
            LinkSharePlatformAction linkSharePlatformAction = new LinkSharePlatformAction(i, sharePackage2, c20662215mT, null, 8);
            linkSharePlatformAction.g = false;
            linkSharePlatformAction.execute(context, sharePackage);
            C20675815of.LIZ(this.b, "copy");
        }
    }
}
