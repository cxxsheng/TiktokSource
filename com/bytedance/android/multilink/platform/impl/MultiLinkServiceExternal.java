package com.bytedance.android.multilink.platform.impl;

import X.C07NN;
import X.C07PH;
import X.C0C3O;
import X.C0C5U;
import X.C0C5Y;
import X.C0CMV;
import X.C0P8T;
import X.C0QBG;
import X.C1460830o0c;
import X.C17GE;
import X.C316830CNi;
import X.InterfaceC316780CNd;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.model.LinkCrossRoomLog;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes8.dex */
public class MultiLinkServiceExternal implements IMultiLinkServiceExternal {
    public final ILinkServiceExternal realService;

    public final ILinkServiceExternal getRealService() {
        return this.realService;
    }

    @Override // com.bytedance.android.live.link.IMultiLinkServiceExternal
    public C316830CNi createRevRtcData() {
        return this.realService.createRevRtcData();
    }

    @Override // com.bytedance.android.live.link.IMultiLinkServiceExternal
    public String getAnchorCountString() {
        return this.realService.getAnchorCount();
    }

    @Override // com.bytedance.android.live.link.IMultiLinkServiceExternal
    @Deprecated(message = "controlService")
    public C0C5Y getControlServiceExternal() {
        return getControlService();
    }

    @Override // com.bytedance.android.live.link.IMultiLinkServiceExternal
    @Deprecated(message = "linkAnchorCount")
    public String getLinkAnchorCountString() {
        return getAnchorCountString();
    }

    @Override // com.bytedance.android.live.link.IMultiLinkServiceExternal
    @Deprecated(message = "multiAnchorService")
    public C0QBG getMultiAnchorServiceExternal() {
        return getMultiAnchorService();
    }

    @Override // com.bytedance.android.live.link.IMultiLinkServiceExternal
    @Deprecated(message = "multiDataHolder")
    public C0C3O getMultiDataHolderExternal() {
        return getMultiDataHolder();
    }

    @Override // com.bytedance.android.live.link.IMultiLinkServiceExternal
    @Deprecated(message = "pkService")
    public C0C5U getPkServiceExternal() {
        return getPkService();
    }

    @Override // com.bytedance.android.live.link.IMultiLinkServiceExternal
    public C0C5Y getControlService() {
        return new C1460830o0c(this.realService.getControlService());
    }

    @Override // com.bytedance.android.live.link.IMultiLinkServiceExternal
    public C0QBG getMultiAnchorService() {
        final C17GE multiAnchorService = this.realService.getMultiAnchorService();
        return new C0QBG(multiAnchorService) { // from class: X.0QCE
            {
                Intrinsics.checkNotNullParameter(multiAnchorService, "compat");
            }
        };
    }

    @Override // com.bytedance.android.live.link.IMultiLinkServiceExternal
    public C0C3O getMultiDataHolder() {
        final InterfaceC316780CNd multiDataHolder = this.realService.getMultiDataHolder();
        return new C0C3O(multiDataHolder) { // from class: X.0CNe
            public final InterfaceC316780CNd LIZ;

            @Override // X.C0C3O
            public final long LJJJJLL() {
                return this.LIZ.LJJJJLL();
            }

            @Override // X.C0C3O
            public final String LJJJJZ() {
                return this.LIZ.LJJJJZ();
            }

            @Override // X.C0C3O
            public final String LJJJJZI() {
                return this.LIZ.LJJJJZI();
            }

            @Override // X.C0C3O
            public final String LJJJLIIL() {
                return this.LIZ.LJJJLIIL();
            }

            @Override // X.C0C3O
            public final String LJJJLL() {
                return this.LIZ.LJJJLL();
            }

            @Override // X.C0C3O
            public final String LJJJLZIJ() {
                return this.LIZ.LJJJLZIJ();
            }

            @Override // X.C0C3O
            public final LinkCrossRoomLog d0() {
                return this.LIZ.d0();
            }

            @Override // X.C0C3O
            public final long getChannelId() {
                return this.LIZ.getChannelId();
            }

            @Override // X.C0C3O
            public final long getDuration() {
                return this.LIZ.getDuration();
            }

            @Override // X.C0C3O
            public final int getInviteType() {
                return this.LIZ.getInviteType();
            }

            @Override // X.C0C3O
            public final int getMatchType() {
                return this.LIZ.getMatchType();
            }

            {
                Intrinsics.checkNotNullParameter(multiDataHolder, "compat");
                this.LIZ = multiDataHolder;
            }
        };
    }

    @Override // com.bytedance.android.live.link.IMultiLinkServiceExternal
    public C0C5U getPkService() {
        return new C0CMV(this.realService.getPkService());
    }

    public MultiLinkServiceExternal() {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(ILinkServiceExternal.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        this.realService = (ILinkServiceExternal) iServiceLJIIJ;
    }

    @Override // com.bytedance.android.live.link.IMultiLinkServiceExternal
    public int getAnchorCount() {
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(this.realService.getAnchorCount());
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return 0;
    }

    @Override // com.bytedance.android.live.link.IMultiLinkServiceExternal
    public C0P8T getIAudioFilterManagerProxy(final IAudioFilterManager iAudioFilterManager) {
        return new C0P8T(iAudioFilterManager) { // from class: X.0P8S
            public final IAudioFilterManager LIZ;

            {
                this.LIZ = iAudioFilterManager;
            }

            @Override // X.C0P8T
            public final void LIZ(float f) {
                IAudioFilterManager iAudioFilterManager2 = this.LIZ;
                if (iAudioFilterManager2 != null) {
                    iAudioFilterManager2.setBGMPlayerVolume(f);
                }
            }

            @Override // X.C0P8T
            public final void LIZIZ(float f) {
                IAudioFilterManager iAudioFilterManager2 = this.LIZ;
                if (iAudioFilterManager2 != null) {
                    iAudioFilterManager2.setBGMPushVolume(f);
                }
            }
        };
    }

    @Override // com.bytedance.android.live.link.IMultiLinkServiceExternal
    public boolean isPaidLive(DataCenter dataCenter) {
        return C07NN.LIZLLL(dataCenter).ch();
    }

    @Override // com.bytedance.android.live.link.IMultiLinkServiceExternal
    public Observable<Pair<PaidSceneEnum, PaidSceneState>> registerCurrentStateChangeForAllScene(DataCenter dataCenter) {
        C07PH c07phRg = C07NN.LIZLLL(dataCenter).Rg();
        if (c07phRg != null) {
            return c07phRg.Pc();
        }
        return null;
    }

    @Override // com.bytedance.android.live.link.IMultiLinkServiceExternal
    public boolean hasRightEnteringScene(DataCenter dataCenter, PaidSceneEnum scene, List<? extends PaidSceneEnum> list) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return C07NN.LIZLLL(dataCenter).Dg(scene, list);
    }
}
