package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LandscapeAutoRotateItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeAutoRotateItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0eFn
            public final ChannelKey d = ChannelKey.autoRotate;
            public ImageView e;
            public TextView f;
            public boolean g;

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            public final void m0() {
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                if (this.g) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.__res_0x7f060156);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.__res_0x7f060096);
                }
                Drawable drawable = ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f0814b4);
                if (drawable == null) {
                    return;
                }
                DrawableCompat.wrap(drawable);
                Drawable drawableMutate = drawable.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                DrawableCompat.setTint(drawableMutate, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                ImageView imageView = this.e;
                if (imageView != null) {
                    imageView.setImageDrawable(drawableMutate);
                }
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                }
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean X() {
                Object obj;
                boolean z = !this.g;
                this.g = z;
                if (z) {
                    DuxToast.showText(getQContext().context(), "已开启画面自动旋转");
                } else {
                    DuxToast.showText(getQContext().context(), "已关闭画面自动旋转");
                }
                m0();
                LongerVideoProxyService.landscapeService().LJFF().LIZJ(this.g, true, false);
                String string = AbstractC1088120eJT.i0(Z()).getExtras().getString("event_type", "");
                Aweme awemeLIZIZ = C1081400e8d.LIZIZ(Z());
                Pair[] pairArr = new Pair[7];
                String str = "on";
                if (this.g) {
                    obj = "on";
                } else {
                    obj = "off";
                }
                pairArr[0] = TuplesKt.to("app_rotate_status", obj);
                pairArr[1] = TuplesKt.to("group_id", awemeLIZIZ.getAid());
                pairArr[2] = TuplesKt.to("author_id", awemeLIZIZ.getAuthorUid());
                pairArr[3] = TuplesKt.to("log_pb", C1972707hK.LIZ.LIZIZ(awemeLIZIZ.getRequestId()));
                pairArr[4] = TuplesKt.to("enter_from", string);
                pairArr[5] = TuplesKt.to("set_method", "play_setting");
                if (!LongerVideoProxyService.landscapeService().LJFF().LIZIZ()) {
                    str = "off";
                }
                pairArr[6] = TuplesKt.to("phone_rotate_status", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("rotate_landscape_screen_setting", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.sharefeed.quick.presenter.LandscapeAutoRotatePresenter", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.LandscapeAutoRotatePresenter", "logRotateSetting", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Z)V", "0");
                return super.X();
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel");
                final QModel qModel2 = (QModel) ((LinkedHashMap) ((C1069070dok) qModel).j).get(this);
                d0((C1069070dok) qModel);
                if (!(qModel2 instanceof ShareChannelModel)) {
                    return;
                }
                c0((AbstractC1069140dor) qModel2);
                k0((ShareChannelModel) qModel2, new InterfaceC1428105bg() { // from class: X.0eFm
                    @Override // X.InterfaceC1428105bg
                    public final void LIZ() {
                        boolean zX = X();
                        C1084170eD6 c1084170eD6LJIL = ((ShareChannelModel) qModel2).LJIL();
                        if (c1084170eD6LJIL != null) {
                            c1084170eD6LJIL.LIZ(((AbstractC1069140dor) qModel2).LJIIJ(), zX);
                        }
                    }
                });
            }

            @Override // X.AbstractC1088120eJT
            public final boolean k0(ShareChannelModel channelModel, InterfaceC1428105bg callBack) {
                Intrinsics.checkNotNullParameter(channelModel, "channelModel");
                Intrinsics.checkNotNullParameter(callBack, "callBack");
                super.k0(channelModel, callBack);
                this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x1y);
                this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x0__res_0x7f0a9cc2);
                this.g = LongerVideoProxyService.landscapeService().LJFF().LIZ();
                m0();
                return true;
            }
        };
    }

    public LandscapeAutoRotateItem(int i) {
        super(i);
    }
}
