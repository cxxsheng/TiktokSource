package com.ss.android.ugc.aweme.teen.profile.mine.viewhelper;

import X.C05PQ;
import X.C1305620jyH;
import android.app.Dialog;
import android.content.DialogInterface;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public /* synthetic */ class TeenProfileMineUserHelper$initViewModel$1 extends FunctionReferenceImpl implements Function1<TeenUserSelf, Unit> {
    public TeenProfileMineUserHelper$initViewModel$1(Object obj) {
        super(1, obj, TeenProfileMineUserHelper.class, "updateUser", "updateUser(Lcom/ss/android/ugc/aweme/teen/profile/api/model/TeenUserSelf;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(TeenUserSelf teenUserSelf) {
        invoke2(teenUserSelf);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final TeenUserSelf p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        final TeenProfileMineUserHelper teenProfileMineUserHelper = (TeenProfileMineUserHelper) this.receiver;
        teenProfileMineUserHelper.getClass();
        if (p0.getShowUserBanDialog() && Intrinsics.areEqual(C1305620jyH.LIZIZ.getCurUserId(), p0.getUid())) {
            DmtDialog.Builder builder = new DmtDialog.Builder(teenProfileMineUserHelper.b);
            builder.setMessage(R.string.__res_0x7f11895d);
            builder.setPositiveButton(R.string.__res_0x7f11899a, new DialogInterface.OnClickListener() { // from class: X.0k4m
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    String strLIZIZ = C965540b7l.LIZ().LIZIZ();
                    if (strLIZIZ == null) {
                        strLIZIZ = "https://api.amemv.com/falcon/douyin/user_banned_appeal/?hide_nav_bar=1&appeal_type=6&enter_from=ban_dialog_level2or3";
                    }
                    C1440650nU4 c1440650nU4 = new C1440650nU4(strLIZIZ);
                    TeenUserSelf teenUserSelf = p0;
                    c1440650nU4.LIZLLL("uid", teenUserSelf.getUid());
                    c1440650nU4.LIZLLL("sec_uid", teenUserSelf.getSecUid());
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(teenProfileMineUserHelper.b, "//webview");
                    smartRouteBuildRoute.withParam("url", c1440650nU4.LJ());
                    smartRouteBuildRoute.withParam("show_load_dialog", false);
                    smartRouteBuildRoute.withParam("hide_nav_bar", true);
                    smartRouteBuildRoute.open();
                }
            });
            builder.setNegativeButton(R.string.__res_0x7f110cca, (DialogInterface.OnClickListener) null);
            Dialog dialogShowDmtDialog = builder.create().showDmtDialog();
            Intrinsics.checkNotNullExpressionValue(dialogShowDmtDialog, "showDmtDialog(...)");
            C05PQ.LIZ(dialogShowDmtDialog);
        }
    }
}
