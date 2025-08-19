package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharefeed.quick.presenter.MoreChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.shareplatform.ui.CommonShareDialogPanel;
import com.ss.android.ugc.aweme.shareplatform.ui.ShareDialogPanelWithPad;
import com.ss.android.ugc.aweme.sharer.model.VisualMode;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MoreChannelItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MoreChannelItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0e8e
            public final ChannelKey d = ChannelKey.moreChannel;

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean X() {
                VisualMode uiMode;
                Bundle extras;
                AbstractC1069140dor abstractC1069140dorZ = Z();
                Intrinsics.checkNotNull(abstractC1069140dorZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sharefeed.quick.presenter.MoreChannelModel");
                MoreChannelModel moreChannelModel = (MoreChannelModel) abstractC1069140dorZ;
                C1081480e8l c1081480e8l = new AbstractC1081430e8g() { // from class: X.0e8l
                    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

                    @Override // X.AbstractC1081430e8g
                    public final List<String> LJI() {
                        return LIZIZ;
                    }

                    @Override // X.AbstractC1081430e8g
                    public final SharePanelModel LIZJ(C1086920eHX config) {
                        Intrinsics.checkNotNullParameter(config, "config");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("An operation is not implemented: ");
                        sb.append("Not yet implemented");
                        throw new NotImplementedError(StringBuilderCache.release(sb));
                    }

                    @Override // X.AbstractC1081430e8g
                    public final Dialog LIZLLL(Activity activity, Fragment fragment, int i, SharePanelModel model) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        Intrinsics.checkNotNullParameter(model, "model");
                        ShareDialogPanelWithPad shareDialogPanelWithPad = new ShareDialogPanelWithPad(activity, fragment, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(i, false));
                        CommonShareDialogPanel.init$default(shareDialogPanelWithPad, model, 0, 2, null);
                        return shareDialogPanelWithPad;
                    }
                };
                List<ShareChannelModel> list = (List) moreChannelModel.v.getValue();
                c1081480e8l.getClass();
                Intrinsics.checkNotNullParameter(list, "list");
                C1069100don c1069100don = new C1069100don(R.layout.__res_0x7f0d3374, new C1035600cwl(), false, 10);
                c1069100don.LJII(-1, new C1081210e8K(R.layout.__res_0x7f0d33db, "更多分享", false, 122));
                C1081130e8C c1081130e8C = new C1081130e8C(R.layout.__res_0x7f0d338d, null, new C1067900dmr(6, 6, 16, 2, 0), false, 10);
                if (TiktokSkinHelper.isNightMode()) {
                    uiMode = VisualMode.night;
                } else {
                    uiMode = VisualMode.light;
                }
                Intrinsics.checkNotNullParameter(uiMode, "uiMode");
                int i = 0;
                for (ShareChannelModel shareChannelModel : list) {
                    int i2 = i + 1;
                    boolean z = shareChannelModel instanceof InterfaceC1064730dhk;
                    if (z) {
                        if (shareChannelModel != null) {
                            shareChannelModel.l = i;
                        }
                        if (z) {
                            if (shareChannelModel != null) {
                                shareChannelModel.LJFF();
                            }
                            if (z) {
                                if (shareChannelModel != null) {
                                    shareChannelModel.LIZ(uiMode);
                                }
                                if (z && shareChannelModel != null) {
                                    shareChannelModel.LJ(ChannelUiKey.SMART_CIRCLE_DUX_TYPE.getKey());
                                }
                            }
                        }
                    }
                    if ((shareChannelModel instanceof ShareChannelModel) && shareChannelModel != null) {
                        c1081130e8C.LJI(-1, shareChannelModel);
                    }
                    i = i2;
                }
                c1069100don.LJII(-1, c1081130e8C);
                C1069070dok c1069070dokA0 = a0();
                Intrinsics.checkNotNull(c1069070dokA0, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel");
                C1086920eHX c1086920eHXLJIIJ = ((SharePanelModel) c1069070dokA0).LJIIJ();
                Intrinsics.checkNotNullParameter(c1086920eHXLJIIJ, "<set-?>");
                c1069100don.n = c1086920eHXLJIIJ;
                Fragment fragment = Z().b;
                if (fragment != null) {
                    c1069100don.f = fragment;
                    c1069100don.l = AbstractC1088120eJT.f0(Z());
                    Dialog dialogLIZLLL = new AbstractC1081430e8g() { // from class: X.0e8l
                        public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

                        @Override // X.AbstractC1081430e8g
                        public final List<String> LJI() {
                            return LIZIZ;
                        }

                        @Override // X.AbstractC1081430e8g
                        public final SharePanelModel LIZJ(C1086920eHX config) {
                            Intrinsics.checkNotNullParameter(config, "config");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("An operation is not implemented: ");
                            sb.append("Not yet implemented");
                            throw new NotImplementedError(StringBuilderCache.release(sb));
                        }

                        @Override // X.AbstractC1081430e8g
                        public final Dialog LIZLLL(Activity activity, Fragment fragment2, int i3, SharePanelModel model) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            Intrinsics.checkNotNullParameter(model, "model");
                            ShareDialogPanelWithPad shareDialogPanelWithPad = new ShareDialogPanelWithPad(activity, fragment2, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(i3, false));
                            CommonShareDialogPanel.init$default(shareDialogPanelWithPad, model, 0, 2, null);
                            return shareDialogPanelWithPad;
                        }
                    }.LIZLLL(getQContext().activity(), fragment, AbstractC1088120eJT.f0(Z()).LIZ, c1069100don);
                    AbstractC1088120eJT.f0(Z()).LIZLLL(dialogLIZLLL);
                    SharePackage sharePackageLJJ = moreChannelModel.LJJ();
                    if (sharePackageLJJ != null && (extras = sharePackageLJJ.getExtras()) != null) {
                        extras.putString("panel_type", "sub_share_panel");
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogLIZLLL);
                }
                return false;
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
                k0((ShareChannelModel) qModel2, new InterfaceC1428105bg() { // from class: X.0e8f
                    @Override // X.InterfaceC1428105bg
                    public final void LIZ() {
                        getClass();
                        Dialog dialog = a0().e;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        X();
                        C1084170eD6 c1084170eD6LJIL = ((ShareChannelModel) qModel2).LJIL();
                        if (c1084170eD6LJIL != null) {
                            c1084170eD6LJIL.LIZ(((AbstractC1069140dor) qModel2).LJIIJ(), false);
                        }
                        AbstractC1082920eB5 abstractC1082920eB5 = ((ShareChannelModel) qModel2).p;
                        if (abstractC1082920eB5 != null) {
                            abstractC1082920eB5.LIZJ(C1081060e85.class, null);
                        }
                    }
                });
            }
        };
    }

    public MoreChannelItem(int i) {
        super(i);
    }
}
