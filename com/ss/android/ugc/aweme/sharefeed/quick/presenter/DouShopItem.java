package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharefeed.quick.presenter.DouShopModel;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DouShopItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DouShopItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0eJD
            public final ChannelKey d = ChannelKey.douShop;

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final void b0() {
                int i;
                int i2;
                boolean z;
                String str;
                int i3;
                String str2;
                ShareChannelModel shareChannelModel;
                ShareChannelModel shareChannelModel2;
                ShareChannelModel shareChannelModel3;
                UrlModel urlModelLIZIZ;
                if (Z() instanceof DouShopModel) {
                    AbstractC1069140dor abstractC1069140dorZ = Z();
                    Intrinsics.checkNotNull(abstractC1069140dorZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sharefeed.quick.presenter.DouShopModel");
                    DouShopModel douShopModel = (DouShopModel) abstractC1069140dorZ;
                    String string = AbstractC1088120eJT.i0(Z()).getExtras().getString(ExtraKey.enterFrom.getValue(), "");
                    Intrinsics.checkNotNull(string);
                    if (douShopModel.LJJIIJZLJL(string)) {
                        if (douShopModel.LJJIIZ(string)) {
                            if (TiktokSkinHelper.isNightMode()) {
                                urlModelLIZIZ = C1087970eJE.LIZ();
                            } else {
                                urlModelLIZIZ = C1087970eJE.LIZIZ();
                            }
                            InterfaceC1088000eJH interfaceC1088000eJH = this.c;
                            if (interfaceC1088000eJH != null) {
                                interfaceC1088000eJH.LIZ(urlModelLIZIZ, new InterfaceC1088390eJu() { // from class: X.0eJG
                                    @Override // X.InterfaceC1088390eJu
                                    public final void onFailed() {
                                        InterfaceC1088000eJH interfaceC1088000eJH2 = this.LIZ.c;
                                        if (interfaceC1088000eJH2 != null) {
                                            interfaceC1088000eJH2.LIZLLL();
                                        }
                                    }

                                    @Override // X.InterfaceC1088390eJu
                                    public final void onFinish() {
                                        InterfaceC1088000eJH interfaceC1088000eJH2 = this.LIZ.c;
                                        if (interfaceC1088000eJH2 != null) {
                                            interfaceC1088000eJH2.LIZIZ(1.15f);
                                        }
                                    }
                                });
                            }
                        } else {
                            InterfaceC1088000eJH interfaceC1088000eJH2 = this.c;
                            if (interfaceC1088000eJH2 != null) {
                                interfaceC1088000eJH2.LIZLLL();
                            }
                        }
                    }
                }
                Aweme awemeLIZIZ = C1081400e8d.LIZIZ(Z());
                SharePackage sharePackageI0 = AbstractC1088120eJT.i0(Z());
                sharePackageI0.getExtras().putInt("share_position", Z().LJIIJJI());
                Bundle extras = sharePackageI0.getExtras();
                AbstractC1069140dor abstractC1069140dorZ2 = Z();
                if ((abstractC1069140dorZ2 instanceof ShareChannelModel) && (shareChannelModel3 = (ShareChannelModel) abstractC1069140dorZ2) != null) {
                    i = shareChannelModel3.f12342m;
                } else {
                    i = 0;
                }
                extras.putInt("original_position", i);
                int iLJIIJJI = Z().LJIIJJI();
                AbstractC1069140dor abstractC1069140dorZ3 = Z();
                if ((abstractC1069140dorZ3 instanceof ShareChannelModel) && (shareChannelModel2 = (ShareChannelModel) abstractC1069140dorZ3) != null) {
                    i2 = shareChannelModel2.f12342m;
                } else {
                    i2 = 0;
                }
                if (iLJIIJJI != i2) {
                    z = true;
                } else {
                    z = false;
                }
                sharePackageI0.getExtras().putBoolean("is_move", z);
                String string2 = sharePackageI0.getExtras().getString(ExtraKey.enterFrom.getValue(), "");
                if (C1671410tUG.LIZLLL(awemeLIZIZ)) {
                    str = "image";
                } else if (awemeLIZIZ.isLive()) {
                    str = "live";
                } else {
                    str = UGCMonitor.TYPE_VIDEO;
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", string2);
                eventMapBuilderNewBuilder.appendParam("group_id", awemeLIZIZ.getAid());
                eventMapBuilderNewBuilder.appendParam("author_id", awemeLIZIZ.getAuthorUid());
                eventMapBuilderNewBuilder.appendParam("enter_method", sharePackageI0.getExtras().getString("enter_method", ""));
                eventMapBuilderNewBuilder.appendParam("share_position", Z().LJIIJJI());
                AbstractC1069140dor abstractC1069140dorZ4 = Z();
                if ((abstractC1069140dorZ4 instanceof ShareChannelModel) && (shareChannelModel = (ShareChannelModel) abstractC1069140dorZ4) != null) {
                    i3 = shareChannelModel.f12342m;
                } else {
                    i3 = 0;
                }
                eventMapBuilderNewBuilder.appendParam("original_position", i3);
                eventMapBuilderNewBuilder.appendParam("is_move", Boolean.valueOf(z));
                eventMapBuilderNewBuilder.appendParam("source_type", str);
                if (Z() instanceof DouShopModel) {
                    AbstractC1069140dor abstractC1069140dorZ5 = Z();
                    Intrinsics.checkNotNull(abstractC1069140dorZ5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sharefeed.quick.presenter.DouShopModel");
                    Intrinsics.checkNotNull(string2);
                    if (((DouShopModel) abstractC1069140dorZ5).LJJIIJZLJL(string2)) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    eventMapBuilderNewBuilder.appendParam("is_breathing", str2);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_shop_promote", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sharefeed.quick.presenter.DouShopPresenter", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.DouShopPresenter", "onChannelShow", "()V", "0");
            }
        };
    }

    public DouShopItem(int i) {
        super(i);
    }
}
