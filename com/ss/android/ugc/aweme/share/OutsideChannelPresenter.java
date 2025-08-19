package com.ss.android.ugc.aweme.share;

import X.AbstractC1069060doj;
import X.AbstractC1069140dor;
import X.AbstractC1082920eB5;
import X.AbstractC1088120eJT;
import X.C1069070dok;
import X.C1084170eD6;
import X.C1086610eH2;
import X.C1094630eTy;
import X.C20648215kD;
import X.C20662215mT;
import X.C20673115oE;
import X.C20703015t3;
import X.C958570awW;
import X.InterfaceC1081140e8D;
import X.InterfaceC1428105bg;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.Toast;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.share.qrcode.ShareDirectParams;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class OutsideChannelPresenter extends AbstractC1088120eJT {
    public final ChannelKey d = ChannelKey.qrCode;

    @Override // X.AbstractC1066610dkm
    public final InterfaceC1081140e8D Y() {
        return this.d;
    }

    @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        final AbstractC1082920eB5 abstractC1082920eB5;
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel");
        final QModel qModel2 = (QModel) ((LinkedHashMap) ((C1069070dok) qModel).j).get(this);
        d0((C1069070dok) qModel);
        if (!(qModel2 instanceof OutsideShareChannelModel)) {
            return;
        }
        c0((AbstractC1069140dor) qModel2);
        AbstractC1069060doj abstractC1069060doj = a0().l;
        if ((abstractC1069060doj instanceof AbstractC1082920eB5) && (abstractC1082920eB5 = (AbstractC1082920eB5) abstractC1069060doj) != null) {
            final C1086610eH2 c1086610eH2 = (C1086610eH2) ((AbstractC1069140dor) qModel2).LJIIJ();
            k0((ShareChannelModel) qModel2, new InterfaceC1428105bg() { // from class: com.ss.android.ugc.aweme.share.OutsideChannelPresenter.onBind.1
                @Override // X.InterfaceC1428105bg
                public final void LIZ() {
                    if (((OutsideShareChannelModel) qModel2).y) {
                        C1084170eD6 c1084170eD6 = abstractC1082920eB5.LJI;
                        if (c1084170eD6 != null) {
                            c1084170eD6.LIZ(c1086610eH2, this.m0(null, null));
                        }
                        this.getClass();
                        Dialog dialog = this.a0().e;
                        if (dialog != null) {
                            dialog.dismiss();
                            return;
                        }
                        return;
                    }
                    C1084170eD6 c1084170eD62 = abstractC1082920eB5.LJI;
                    if (c1084170eD62 == null) {
                        return;
                    }
                    InterfaceC1081140e8D interfaceC1081140e8D = c1086610eH2;
                    OutsideChannelPresenter outsideChannelPresenter = this;
                    c1084170eD62.LIZ(interfaceC1081140e8D, outsideChannelPresenter.m0(new ALambdaS926S0100000_42(outsideChannelPresenter, 478), new ALambdaS926S0100000_42(this, 479)));
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean m0(final Function1<? super Bundle, Unit> function1, Function1<? super Bundle, Unit> function12) {
        OutsideShareChannelModel outsideShareChannelModel;
        AbstractC1082920eB5 abstractC1082920eB5;
        C958570awW c958570awWLJIIIIZZ;
        String str;
        long j;
        SharePackage sharePackageLIZIZ;
        AbstractC1069140dor abstractC1069140dorZ = Z();
        SharePackage sharePackageLIZIZ2 = null;
        if ((abstractC1069140dorZ instanceof OutsideShareChannelModel) && (outsideShareChannelModel = (OutsideShareChannelModel) abstractC1069140dorZ) != null) {
            AbstractC1069060doj abstractC1069060doj = a0().l;
            if (abstractC1069060doj instanceof AbstractC1082920eB5) {
                abstractC1082920eB5 = (AbstractC1082920eB5) abstractC1069060doj;
            } else {
                abstractC1082920eB5 = null;
            }
            if (abstractC1082920eB5 == null) {
                return true;
            }
            InterfaceC1081140e8D interfaceC1081140e8DLJIIJ = outsideShareChannelModel.LJIIJ();
            int i = outsideShareChannelModel.x;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 4) {
                            if (i == 5) {
                                ShareProxyService.extService().LJJIII(getQContext().context(), C20703015t3.LIZ(abstractC1082920eB5.LIZIZ().getUrl(), outsideShareChannelModel.u), getQContext().context().getString(R.string.__res_0x7f111f2b));
                                if (function1 != null) {
                                    function1.invoke(new Bundle());
                                }
                            }
                        } else {
                            outsideShareChannelModel.u.LJI(getQContext().context(), abstractC1082920eB5.LIZIZ().selectContent(outsideShareChannelModel.u));
                            if (function1 != null) {
                                function1.invoke(new Bundle());
                                return true;
                            }
                        }
                        return true;
                    }
                    ShareCommandParams shareCommandParams = outsideShareChannelModel.v;
                    if (shareCommandParams == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("commandParams");
                        shareCommandParams = null;
                    }
                    Object obj = abstractC1082920eB5.LJ.get("listener");
                    if (obj instanceof Object) {
                        sharePackageLIZIZ2 = obj;
                    }
                    C20662215mT c20662215mT = new C20662215mT(sharePackageLIZIZ2);
                    c20662215mT.LIZIZ = new C1094630eTy() { // from class: X.0fhn
                        @Override // X.C1094630eTy
                        public final void LIZIZ() {
                            Function1<Bundle, Unit> function13 = function1;
                            if (function13 != null) {
                                function13.invoke(new Bundle());
                            }
                        }
                    };
                    new CommandSharePlatformChannel(abstractC1082920eB5.LJI(), abstractC1082920eB5.LIZIZ(), outsideShareChannelModel.u, c20662215mT, shareCommandParams).LJI(getQContext().context(), new C20673115oE("", null, null, null, null, 30));
                    return true;
                }
                Intrinsics.throwUninitializedPropertyAccessException("customParams");
                return true;
            }
            final C20648215kD c20648215kD = new C20648215kD(-1);
            c20648215kD.LIZJ("share_direct_go_to_app", c20648215kD.toString());
            ShareDirectParams shareDirectParams = outsideShareChannelModel.w;
            if (shareDirectParams != null) {
                AbstractC1069060doj abstractC1069060doj2 = a0().l;
                if (abstractC1069060doj2 != null) {
                    sharePackageLIZIZ = abstractC1069060doj2.LIZIZ();
                } else {
                    sharePackageLIZIZ = null;
                }
                c958570awWLJIIIIZZ = shareDirectParams.LJIIIIZZ(sharePackageLIZIZ);
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("directParams");
                c958570awWLJIIIIZZ = null;
            }
            Toast toast = DuxToast.lastShownToast.get();
            if (toast != null) {
                toast.cancel();
            }
            Context context = getQContext().context();
            if (c958570awWLJIIIIZZ == null || (str = c958570awWLJIIIIZZ.LIZIZ) == null) {
                str = "";
            }
            DuxToast.showToast(context, str, (Drawable) null);
            if (function1 != null) {
                function1.invoke(new Bundle());
            }
            final C1086610eH2 c1086610eH2 = (C1086610eH2) interfaceC1081140e8DLJIIJ;
            Runnable runnable = new Runnable() { // from class: X.15np
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    if (ActivityStack.getTopActivity() != null) {
                        InterfaceC1081140e8D interfaceC1081140e8D = c1086610eH2;
                        C20648215kD c20648215kD2 = c20648215kD;
                        InterfaceC1147480frD shareItem = ShareManager.inst().getShareItem(interfaceC1081140e8D.getValue());
                        Context context2 = UGFileUtilsKt.getContext();
                        if (shareItem != null) {
                            if (ToolUtils.isInstalledApp(context2, shareItem.getPackageName())) {
                                ToolUtils.openInstalledApp(context2, shareItem.getPackageName());
                                z = true;
                            } else {
                                DmtToast.makeNeutralToast(context2, shareItem.LIZ(context2)).show();
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        if (z) {
                            C20648215kD.LJ(c20648215kD2, "share_direct_go_to_app", null, 6);
                        } else {
                            C20648215kD.LIZIZ(c20648215kD2, "share_direct_go_to_app", null, 6);
                        }
                    }
                }
            };
            if (c958570awWLJIIIIZZ != null) {
                j = c958570awWLJIIIIZZ.LIZ;
            } else {
                j = 0;
            }
            ThreadUtils.LIZJ(j, runnable);
            ShareDirectParams shareDirectParams2 = outsideShareChannelModel.w;
            if (shareDirectParams2 != null) {
                String strKey = outsideShareChannelModel.u.key();
                AbstractC1069060doj abstractC1069060doj3 = a0().l;
                if (abstractC1069060doj3 != null) {
                    sharePackageLIZIZ2 = abstractC1069060doj3.LIZIZ();
                }
                shareDirectParams2.LJIIIZ(sharePackageLIZIZ2, strKey);
                return true;
            }
            Intrinsics.throwUninitializedPropertyAccessException("directParams");
            return true;
        }
        return false;
    }
}
