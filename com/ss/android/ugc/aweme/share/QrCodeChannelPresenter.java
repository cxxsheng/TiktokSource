package com.ss.android.ugc.aweme.share;

import X.AbstractC1069060doj;
import X.AbstractC1069140dor;
import X.AbstractC1082920eB5;
import X.AbstractC1088120eJT;
import X.C1069070dok;
import X.C1084170eD6;
import X.C1090390eN8;
import X.C20662215mT;
import X.InterfaceC1081140e8D;
import X.InterfaceC1428105bg;
import android.app.Dialog;
import android.os.Bundle;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class QrCodeChannelPresenter extends AbstractC1088120eJT {
    public final ChannelKey d = ChannelKey.qrCode;

    @Override // X.AbstractC1066610dkm
    public final InterfaceC1081140e8D Y() {
        return this.d;
    }

    @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        final AbstractC1082920eB5 abstractC1082920eB5;
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel");
        final QModel qModel2 = (QModel) ((LinkedHashMap) ((C1069070dok) qModel).j).get(this);
        d0((C1069070dok) qModel);
        if (!(qModel2 instanceof QrCodeShareChannelModel)) {
            return;
        }
        c0((AbstractC1069140dor) qModel2);
        AbstractC1069060doj abstractC1069060doj = a0().l;
        if ((abstractC1069060doj instanceof AbstractC1082920eB5) && (abstractC1082920eB5 = (AbstractC1082920eB5) abstractC1069060doj) != null) {
            final ChannelKey channelKey = ((QrCodeShareChannelModel) qModel2).v;
            k0((ShareChannelModel) qModel2, new InterfaceC1428105bg() { // from class: com.ss.android.ugc.aweme.share.QrCodeChannelPresenter.onBind.1
                @Override // X.InterfaceC1428105bg
                public final void LIZ() {
                    if (((QrCodeShareChannelModel) qModel2).w) {
                        C1084170eD6 c1084170eD6 = abstractC1082920eB5.LJI;
                        if (c1084170eD6 != null) {
                            InterfaceC1081140e8D interfaceC1081140e8D = channelKey;
                            this.m0(null, null);
                            c1084170eD6.LIZ(interfaceC1081140e8D, true);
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
                    InterfaceC1081140e8D interfaceC1081140e8D2 = channelKey;
                    QrCodeChannelPresenter qrCodeChannelPresenter = this;
                    qrCodeChannelPresenter.m0(new ALambdaS908S0100000_24(qrCodeChannelPresenter, 626), new ALambdaS908S0100000_24(this, 627));
                    c1084170eD62.LIZ(interfaceC1081140e8D2, true);
                }
            });
        }
    }

    public final boolean m0(final Function1<? super Bundle, Unit> function1, final Function1<? super Bundle, Unit> function12) {
        ShareQrCodeParams shareQrCodeParams;
        AbstractC1082920eB5 abstractC1082920eB5;
        QrCodeShareChannelModel qrCodeShareChannelModel;
        AbstractC1069140dor abstractC1069140dorZ = Z();
        Object obj = null;
        if ((abstractC1069140dorZ instanceof QrCodeShareChannelModel) && (qrCodeShareChannelModel = (QrCodeShareChannelModel) abstractC1069140dorZ) != null) {
            shareQrCodeParams = qrCodeShareChannelModel.u;
        } else {
            shareQrCodeParams = null;
        }
        AbstractC1069060doj abstractC1069060doj = a0().l;
        if (abstractC1069060doj instanceof AbstractC1082920eB5) {
            abstractC1082920eB5 = (AbstractC1082920eB5) abstractC1069060doj;
        } else {
            abstractC1082920eB5 = null;
        }
        if (abstractC1082920eB5 != null && shareQrCodeParams != null) {
            Object obj2 = abstractC1082920eB5.LJ.get("listener");
            if (obj2 instanceof Object) {
                obj = obj2;
            }
            C20662215mT c20662215mT = new C20662215mT(obj);
            c20662215mT.LIZJ = new C1090390eN8() { // from class: X.0eTO
                @Override // X.C1090390eN8
                public final void LIZ() {
                    Function1<Bundle, Unit> function13 = function12;
                    if (function13 != null) {
                        function13.invoke(new Bundle());
                    }
                }

                @Override // X.C1090390eN8
                public final void LJ(String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    Function1<Bundle, Unit> function13 = function1;
                    if (function13 != null) {
                        function13.invoke(new Bundle());
                    }
                }
            };
            new QrCodeSharePlatformAction(abstractC1082920eB5.LJI(), abstractC1082920eB5.LIZIZ(), c20662215mT, shareQrCodeParams).execute(getQContext().context(), abstractC1082920eB5.LIZIZ());
        }
        return true;
    }
}
