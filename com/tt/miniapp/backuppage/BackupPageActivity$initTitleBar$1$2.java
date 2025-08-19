package com.tt.miniapp.backuppage;

import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public /* synthetic */ class BackupPageActivity$initTitleBar$1$2 extends FunctionReferenceImpl implements Function1<BdpTitleBar.DrawableStyle, Unit> {
    public final /* synthetic */ BackupPageActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackupPageActivity$initTitleBar$1$2(BackupPageActivity backupPageActivity) {
        super(1, Intrinsics.Kotlin.class, "nativizeTitleBar", "initTitleBar$nativizeTitleBar(Lcom/tt/miniapp/backuppage/BackupPageActivity;Lcom/bytedance/bdp/appbase/titlebar/BdpTitleBar$DrawableStyle;)V", 0);
        this.this$0 = backupPageActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(BdpTitleBar.DrawableStyle drawableStyle) {
        invoke2(drawableStyle);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(BdpTitleBar.DrawableStyle p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        p0.setRightViewBackground(this.this$0.getDrawable(R.drawable.__res_0x7f0846fb));
    }
}
