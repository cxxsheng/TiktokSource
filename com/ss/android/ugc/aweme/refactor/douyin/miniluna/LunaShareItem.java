package com.ss.android.ugc.aweme.refactor.douyin.miniluna;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import com.ss.android.ugc.aweme.refactor.douyin.miniluna.LunaShareChannelModel;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;

/* loaded from: classes18.dex */
public final class LunaShareItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LunaShareItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0eJf
            public final InterfaceC1088230eJe m0() {
                LunaShareChannelModel lunaShareChannelModel;
                AbstractC1069140dor abstractC1069140dorZ = Z();
                if (!(abstractC1069140dorZ instanceof LunaShareChannelModel) || (lunaShareChannelModel = (LunaShareChannelModel) abstractC1069140dorZ) == null) {
                    return null;
                }
                return lunaShareChannelModel.u;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean U() {
                LunaShareChannelModel lunaShareChannelModel;
                AbstractC1069140dor abstractC1069140dorZ = Z();
                if (abstractC1069140dorZ instanceof LunaShareChannelModel) {
                    lunaShareChannelModel = (LunaShareChannelModel) abstractC1069140dorZ;
                } else {
                    lunaShareChannelModel = null;
                }
                if (lunaShareChannelModel == null) {
                    return true;
                }
                InterfaceC1088230eJe interfaceC1088230eJeM0 = m0();
                if (interfaceC1088230eJeM0 != null && interfaceC1088230eJeM0.LIZLLL(lunaShareChannelModel)) {
                    return true;
                }
                return false;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean X() {
                LunaShareChannelModel lunaShareChannelModel;
                InterfaceC1088230eJe interfaceC1088230eJeM0;
                AbstractC1069140dor abstractC1069140dorZ = Z();
                if (abstractC1069140dorZ instanceof LunaShareChannelModel) {
                    lunaShareChannelModel = (LunaShareChannelModel) abstractC1069140dorZ;
                } else {
                    lunaShareChannelModel = null;
                }
                if (lunaShareChannelModel == null || (interfaceC1088230eJeM0 = m0()) == null) {
                    return false;
                }
                return interfaceC1088230eJeM0.LJ(lunaShareChannelModel);
            }

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                InterfaceC1081140e8D interfaceC1081140e8DLJIIJ;
                AbstractC1069140dor abstractC1069140dorZ = Z();
                if (!(abstractC1069140dorZ instanceof ShareChannelModel) || abstractC1069140dorZ == null || (interfaceC1081140e8DLJIIJ = abstractC1069140dorZ.LJIIJ()) == null) {
                    return ChannelKey.f66default;
                }
                return interfaceC1081140e8DLJIIJ;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final void b0() {
                LunaShareChannelModel lunaShareChannelModel;
                super.b0();
                InterfaceC1088230eJe interfaceC1088230eJeM0 = m0();
                if (interfaceC1088230eJeM0 != null) {
                    AbstractC1069140dor abstractC1069140dorZ = Z();
                    if (abstractC1069140dorZ instanceof LunaShareChannelModel) {
                        lunaShareChannelModel = (LunaShareChannelModel) abstractC1069140dorZ;
                    } else {
                        lunaShareChannelModel = null;
                    }
                    interfaceC1088230eJeM0.LIZJ(lunaShareChannelModel);
                }
            }
        };
    }

    public LunaShareItem(int i) {
        super(i);
    }
}
