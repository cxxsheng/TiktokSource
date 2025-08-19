package com.ss.android.ugc.aweme;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import X.C0CZB;
import X.C1086920eHX;
import X.C1088110eJS;
import X.C1088150eJW;
import X.C1088220eJd;
import X.C1088270eJi;
import X.C1088280eJj;
import X.C1088300eJl;
import X.C1088370eJs;
import X.C407020Fqr;
import X.InterfaceC1088000eJH;
import X.InterfaceC1428105bg;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.collect.Ordering;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.sharePlatformApi.ISharePlatformService;
import com.ss.android.ugc.aweme.shareplatform.root.AdapterChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.sharer.model.VisualMode;
import com.ss.android.ugc.aweme.sharer.panelv2.base.DefaultChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public final class SharePlatformServiceImpl implements ISharePlatformService {
    public static volatile SharePlatformServiceImpl LIZ;

    public static SharePlatformServiceImpl LJIIL() {
        if (LIZ == null) {
            synchronized (SharePlatformServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SharePlatformServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.ISharePlatformService
    public final int LJI() {
        return R.layout.__res_0x7f0d338c;
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.ISharePlatformService
    public final int LJIIJ() {
        return R.layout.__res_0x7f0d3361;
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.ISharePlatformService
    public final AbstractC1066610dkm LIZIZ() {
        return new AbstractC1088120eJT() { // from class: X.0eJU
            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                AbstractC1069140dor abstractC1069140dorZ = Z();
                if ((abstractC1069140dorZ instanceof AdapterChannelModel) && abstractC1069140dorZ != null) {
                    return abstractC1069140dorZ.LJIIJ();
                }
                return DefaultChannelKey.f67default;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final void b0() {
                SheetAction sheetAction;
                AbstractC1069140dor abstractC1069140dorZ = Z();
                Intrinsics.checkNotNull(abstractC1069140dorZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shareplatform.root.AdapterChannelModel");
                AdapterChannelModel adapterChannelModel = (AdapterChannelModel) abstractC1069140dorZ;
                if (!adapterChannelModel.w && (sheetAction = adapterChannelModel.u) != null) {
                    sheetAction.onFirstVisibleToUser(getQContext().context());
                }
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean U() {
                AbstractC1069140dor abstractC1069140dorZ = Z();
                Intrinsics.checkNotNull(abstractC1069140dorZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shareplatform.root.AdapterChannelModel");
                AdapterChannelModel adapterChannelModel = (AdapterChannelModel) abstractC1069140dorZ;
                if (adapterChannelModel.w) {
                    InterfaceC1094210eTI interfaceC1094210eTI = adapterChannelModel.v;
                    if (interfaceC1094210eTI != null && !interfaceC1094210eTI.s2()) {
                        return true;
                    }
                    return false;
                }
                SheetAction sheetAction = adapterChannelModel.u;
                if (sheetAction == null) {
                    return true;
                }
                return sheetAction.enable();
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean X() {
                SheetAction sheetAction;
                AbstractC1082920eB5 abstractC1082920eB5;
                C1084170eD6 c1084170eD6;
                boolean zBooleanValue;
                AbstractC20673315oG abstractC20673315oGSelectContent;
                InterfaceC1094210eTI interfaceC1094210eTI;
                Boolean boolValueOf;
                AbstractC1069140dor abstractC1069140dorZ = Z();
                Intrinsics.checkNotNull(abstractC1069140dorZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shareplatform.root.AdapterChannelModel");
                AdapterChannelModel adapterChannelModel = (AdapterChannelModel) abstractC1069140dorZ;
                AbstractC1069060doj abstractC1069060doj = a0().l;
                SharePackage sharePackageLIZIZ = null;
                if (abstractC1069060doj != null) {
                    sharePackageLIZIZ = abstractC1069060doj.LIZIZ();
                }
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                booleanRef.element = true;
                if (adapterChannelModel.w) {
                    InterfaceC1094210eTI interfaceC1094210eTI2 = adapterChannelModel.v;
                    if (interfaceC1094210eTI2 != null) {
                        if (sharePackageLIZIZ != null && (abstractC20673315oGSelectContent = sharePackageLIZIZ.selectContent(interfaceC1094210eTI2)) != null && (interfaceC1094210eTI = adapterChannelModel.v) != null && (boolValueOf = Boolean.valueOf(interfaceC1094210eTI.LJI(getQContext().context(), abstractC20673315oGSelectContent))) != null) {
                            zBooleanValue = boolValueOf.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        booleanRef.element = zBooleanValue;
                    }
                } else if (sharePackageLIZIZ != null && (sheetAction = adapterChannelModel.u) != null) {
                    sheetAction.execute(getQContext().context(), sharePackageLIZIZ);
                }
                AbstractC1069060doj abstractC1069060doj2 = a0().l;
                if ((abstractC1069060doj2 instanceof AbstractC1082920eB5) && (abstractC1082920eB5 = (AbstractC1082920eB5) abstractC1069060doj2) != null && (c1084170eD6 = abstractC1082920eB5.LJI) != null) {
                    c1084170eD6.LIZ(adapterChannelModel.LJIIJ(), booleanRef.element);
                }
                return booleanRef.element;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                if (!(qModel instanceof SharePanelModel)) {
                    return;
                }
                d0((C1069070dok) qModel);
                QModel qModel2 = (QModel) ((LinkedHashMap) a0().j).get(this);
                if (!(qModel2 instanceof AdapterChannelModel)) {
                    return;
                }
                c0((AbstractC1069140dor) qModel2);
                k0((ShareChannelModel) qModel2, new InterfaceC1428105bg() { // from class: X.0eJc
                    @Override // X.InterfaceC1428105bg
                    public final void LIZ() {
                        X();
                        if (!U()) {
                            C1088130eJU c1088130eJU = this.LIZ;
                            c1088130eJU.getClass();
                            if (!(c1088130eJU instanceof C1088760eKV)) {
                                return;
                            }
                        }
                        Dialog dialog = a0().e;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                    }
                });
            }

            @Override // X.AbstractC1088120eJT
            public final boolean k0(ShareChannelModel channelModel, InterfaceC1428105bg callBack) {
                C1HEQ icon;
                Intrinsics.checkNotNullParameter(channelModel, "channelModel");
                Intrinsics.checkNotNullParameter(callBack, "callBack");
                C1088220eJd c1088220eJd = new C1088220eJd();
                int iLJIIIIZZ = Z().LJIIIIZZ();
                c1088220eJd.LIZ = iLJIIIIZZ;
                if (iLJIIIIZZ == ChannelUiKey.LANDSCAPE_UI_TYPE.getKey()) {
                    icon = channelModel.getIcon();
                } else if (iLJIIIIZZ == ChannelUiKey.COMMON_FULL_TYPE.getKey() || iLJIIIIZZ == ChannelUiKey.COMMON_HOR_TYPE_V2.getKey()) {
                    icon = channelModel.LJJI();
                } else if (iLJIIIIZZ == ChannelUiKey.SMART_CIRCLE_DUX_TYPE.getKey() || iLJIIIIZZ == ChannelUiKey.COMMON_GRAY_TYPE_56.getKey() || iLJIIIIZZ == ChannelUiKey.COMMON_GRAY_32_TYPE_56.getKey()) {
                    icon = channelModel.LIZLLL();
                } else if (iLJIIIIZZ == ChannelUiKey.COMMON_HOR_TYPE_56.getKey()) {
                    icon = channelModel.LJIJ();
                } else if (iLJIIIIZZ == ChannelUiKey.COMMON_FILLED_TYPE_56.getKey()) {
                    icon = channelModel.LJIJJ();
                } else if (iLJIIIIZZ == ChannelUiKey.COMMON_HOR_TYPE_V3.getKey()) {
                    icon = channelModel.LJIJI();
                } else {
                    icon = channelModel.getIcon();
                }
                c1088220eJd.LJ = icon;
                c1088220eJd.LJFF = channelModel.LJIJJLI();
                c1088220eJd.LIZJ = false;
                c1088220eJd.LIZLLL = U();
                VisualMode visualModeLJIIL = Z().LJIIL();
                Intrinsics.checkNotNullParameter(visualModeLJIIL, "<set-?>");
                c1088220eJd.LIZIZ = visualModeLJIIL;
                C1088150eJW.LIZLLL(getView(), c1088220eJd, new C0CZB("", new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "", 0), callBack, a0().c);
                return true;
            }
        };
    }

    public static ISharePlatformService LJIIJJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISharePlatformService.class, false);
        if (serviceFromMap != null) {
            return (ISharePlatformService) serviceFromMap;
        }
        return LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.ISharePlatformService
    public final void LJIIIZ(C1086920eHX config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C1088110eJS.LJ(config);
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.ISharePlatformService
    public final Bundle LIZJ(int i, Integer num) {
        Ordering<ShareChannelModel> ordering = C1088110eJS.LIZ;
        Bundle bundle = new Bundle();
        bundle.putString("eventKey", "natural_insert");
        bundle.putInt("targetIndexKey", i);
        bundle.putInt("priorityKey", 15000);
        if (num != null) {
            bundle.putInt("maxPositionKey", num.intValue());
        }
        return bundle;
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.ISharePlatformService
    public final Bundle LIZ(C0CZB desc, C1088300eJl operationModel) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(operationModel, "operationModel");
        C407020Fqr c407020Fqr = new C1088280eJj(desc).LIZ.LIZLLL().get(operationModel.LIZIZ);
        if (c407020Fqr == null) {
            return operationModel.LIZ;
        }
        Bundle bundle = new Bundle();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSortOperation: strategy=");
        sb.append(c407020Fqr.LIZJ());
        CrashlyticsWrapper.log(4, "share", StringBuilderCache.release(sb));
        int iLIZJ = c407020Fqr.LIZJ();
        if (iLIZJ != 0) {
            if (iLIZJ != 1) {
                if (iLIZJ != 3) {
                    if (iLIZJ == 4) {
                        bundle.putString("eventKey", "natural_insert");
                        bundle.putInt("targetIndexKey", c407020Fqr.LIZLLL());
                    }
                } else {
                    bundle.putString("eventKey", "swap");
                    bundle.putInt("targetIndexKey", c407020Fqr.LIZLLL());
                }
            } else {
                bundle.putString("eventKey", "behind");
                if (c407020Fqr.LIZIZ().length != 0) {
                    bundle.putStringArrayList("relateChannelsKey", CollectionsKt__CollectionsKt.arrayListOf(c407020Fqr.LIZIZ()[0]));
                }
                bundle.putInt("targetIndexKey", -1);
            }
        } else {
            bundle.putString("eventKey", "insert");
            bundle.putInt("targetIndexKey", c407020Fqr.LIZLLL());
        }
        bundle.putInt("priorityKey", c407020Fqr.LIZ());
        return bundle;
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.ISharePlatformService
    public final Bundle LIZLLL(int i, int i2, Integer num) {
        int i3 = C1088270eJi.LIZ;
        Bundle bundle = new Bundle();
        bundle.putString("eventKey", "insert");
        bundle.putInt("targetIndexKey", i);
        bundle.putInt("priorityKey", i2);
        if (num != null) {
            bundle.putInt("maxPositionKey", num.intValue());
        }
        return bundle;
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.ISharePlatformService
    public final InterfaceC1088000eJH LJFF(Activity activity, View view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (i != 0) {
            if (i != 1) {
                return null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x1y);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            return new C1088370eJs(activity, (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x05);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        return new C1088370eJs(activity, (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.ISharePlatformService
    public final InterfaceC1088000eJH LJIIIIZZ(View view, C1088220eJd uiModel, Activity activity) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(uiModel, "uiModel");
        Intrinsics.checkNotNullParameter(activity, "activity");
        int i = uiModel.LIZ;
        if (i != 0) {
            if (i != 1) {
                return null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x1y);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            return new C1088370eJs(activity, (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x05);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        return new C1088370eJs(activity, (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.ISharePlatformService
    public final Bundle LJ(int i, int i2, ArrayList channelList, boolean z) {
        Intrinsics.checkNotNullParameter(channelList, "channelList");
        int i3 = C1088270eJi.LIZ;
        Bundle bundle = new Bundle();
        bundle.putString("eventKey", "behind");
        bundle.putStringArrayList("relateChannelsKey", channelList);
        bundle.putInt("targetIndexKey", i);
        bundle.putInt("priorityKey", i2);
        bundle.putBoolean("useLastKey", z);
        return bundle;
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.ISharePlatformService
    public final boolean LJII(View view, C1088220eJd uiModel, C0CZB desc, InterfaceC1428105bg callBack, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(uiModel, "uiModel");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        C1088150eJW.LIZLLL(view, uiModel, desc, callBack, z);
        return true;
    }
}
