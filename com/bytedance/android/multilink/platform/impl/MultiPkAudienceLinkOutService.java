package com.bytedance.android.multilink.platform.impl;

import X.C0C3Y;
import X.C0CLP;
import X.C0COI;
import X.InterfaceC317170COq;
import X.InterfaceC317180COr;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.pk.audience.IMultiPkAudienceLinkOutService;
import com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerBattleConnectContent;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class MultiPkAudienceLinkOutService implements IMultiPkAudienceLinkOutService {
    public final IPkAudienceLinkOutService realService = (IPkAudienceLinkOutService) ServiceManager.getService(IPkAudienceLinkOutService.class);

    public final IPkAudienceLinkOutService getRealService() {
        return this.realService;
    }

    @Override // com.bytedance.android.live.pk.audience.IMultiPkAudienceLinkOutService
    public void onFirstRemoteVideoSend() {
        IPkAudienceLinkOutService iPkAudienceLinkOutService = this.realService;
        if (iPkAudienceLinkOutService != null) {
            iPkAudienceLinkOutService.onFirstRemoteVideoSend();
        }
    }

    @Override // com.bytedance.android.live.pk.audience.IMultiPkAudienceLinkOutService
    public void showInviteAndPermitDialog() {
        IPkAudienceLinkOutService iPkAudienceLinkOutService = this.realService;
        if (iPkAudienceLinkOutService != null) {
            iPkAudienceLinkOutService.showInviteAndPermitDialog();
        }
    }

    @Override // com.bytedance.android.live.pk.audience.IMultiPkAudienceLinkOutService
    public C0CLP createRtcData() {
        IPkAudienceLinkOutService iPkAudienceLinkOutService = this.realService;
        if (iPkAudienceLinkOutService != null) {
            return iPkAudienceLinkOutService.createRevRtcData();
        }
        return null;
    }

    @Override // com.bytedance.android.live.pk.audience.IMultiPkAudienceLinkOutService
    public Object getGuestLinkViewNew() {
        IPkAudienceLinkOutService iPkAudienceLinkOutService = this.realService;
        if (iPkAudienceLinkOutService != null) {
            return iPkAudienceLinkOutService.getGuestLinkViewNew();
        }
        return null;
    }

    @Override // com.bytedance.android.live.pk.audience.IMultiPkAudienceLinkOutService
    public Object getLiveVideoClientFactory() {
        IPkAudienceLinkOutService iPkAudienceLinkOutService = this.realService;
        if (iPkAudienceLinkOutService != null) {
            return iPkAudienceLinkOutService.getLiveVideoClientFactory();
        }
        return null;
    }

    @Override // com.bytedance.android.live.pk.audience.IMultiPkAudienceLinkOutService
    public C0C3Y getPkLinkUserInfoCenter() {
        IPkAudienceLinkOutService iPkAudienceLinkOutService = this.realService;
        Intrinsics.checkNotNull(iPkAudienceLinkOutService);
        final InterfaceC317180COr pkLinkUserInfoCenter = iPkAudienceLinkOutService.getPkLinkUserInfoCenter();
        return new C0C3Y(pkLinkUserInfoCenter) { // from class: X.0CJT
            public final InterfaceC317180COr LIZ;

            @Override // X.C0C3Y
            public final int LIZJ() {
                InterfaceC317180COr interfaceC317180COr = this.LIZ;
                if (interfaceC317180COr != null) {
                    return interfaceC317180COr.LIZJ();
                }
                return 0;
            }

            {
                this.LIZ = pkLinkUserInfoCenter;
            }

            @Override // X.C0C3Y
            public final ILinkPlayerInfoBridge getGuestInfo(String userId, String str) {
                Intrinsics.checkNotNullParameter(userId, "userId");
                InterfaceC317180COr interfaceC317180COr = this.LIZ;
                if (interfaceC317180COr != null) {
                    return interfaceC317180COr.getGuestInfo(userId, str);
                }
                return null;
            }
        };
    }

    @Override // com.bytedance.android.live.pk.audience.IMultiPkAudienceLinkOutService
    public boolean handleInteractClick() {
        IPkAudienceLinkOutService iPkAudienceLinkOutService = this.realService;
        if (iPkAudienceLinkOutService != null) {
            return iPkAudienceLinkOutService.handleInteractClick();
        }
        return false;
    }

    @Override // com.bytedance.android.live.pk.audience.IMultiPkAudienceLinkOutService
    public boolean isRealHasAudienceBeforePk() {
        IPkAudienceLinkOutService iPkAudienceLinkOutService = this.realService;
        if (iPkAudienceLinkOutService != null) {
            return iPkAudienceLinkOutService.isRealHasAudienceBeforePk();
        }
        return false;
    }

    @Override // com.bytedance.android.live.pk.audience.IMultiPkAudienceLinkOutService
    public boolean isRtcEngineOn() {
        IPkAudienceLinkOutService iPkAudienceLinkOutService = this.realService;
        Intrinsics.checkNotNull(iPkAudienceLinkOutService);
        return iPkAudienceLinkOutService.isRtcEngineOn();
    }

    @Override // com.bytedance.android.live.pk.audience.IMultiPkAudienceLinkOutService
    public void unLoadOtherWidget(int i) {
        IPkAudienceLinkOutService iPkAudienceLinkOutService = this.realService;
        if (iPkAudienceLinkOutService != null) {
            iPkAudienceLinkOutService.unLoadOtherWidget(i);
        }
    }

    @Override // com.bytedance.android.live.pk.audience.IMultiPkAudienceLinkOutService
    public void setLinkerContentMap(ILinkerBattleConnectContent content) {
        Intrinsics.checkNotNullParameter(content, "content");
        IPkAudienceLinkOutService iPkAudienceLinkOutService = this.realService;
        if (iPkAudienceLinkOutService != null) {
            iPkAudienceLinkOutService.setLinkerContentMap(content);
        }
    }

    @Override // com.bytedance.android.live.pk.audience.IMultiPkAudienceLinkOutService
    public void addPkGuestListener(final InterfaceC317170COq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        IPkAudienceLinkOutService iPkAudienceLinkOutService = this.realService;
        if (iPkAudienceLinkOutService != null) {
            iPkAudienceLinkOutService.addPkGuestListener(new C0COI() { // from class: X.0COl
                @Override // X.C0COI
                public final void onPermitSuccess(String uid) {
                    Intrinsics.checkNotNullParameter(uid, "uid");
                    listener.onPermitSuccess(uid);
                }

                @Override // X.C0COI
                public final void LJIILIIL(String uid, Throwable th) {
                    Intrinsics.checkNotNullParameter(uid, "uid");
                    listener.LIZ(th);
                }
            });
        }
    }

    @Override // com.bytedance.android.live.pk.audience.IMultiPkAudienceLinkOutService
    public void permit(ILinkPlayerInfoBridge user) {
        Intrinsics.checkNotNullParameter(user, "user");
        IPkAudienceLinkOutService iPkAudienceLinkOutService = this.realService;
        if (iPkAudienceLinkOutService != null) {
            FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(user);
            Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo");
            iPkAudienceLinkOutService.permit((LinkPlayerInfo) flexOriginInstance);
        }
    }

    @Override // com.bytedance.android.live.pk.audience.IMultiPkAudienceLinkOutService
    public void setRevGuestManagerData(C0CLP revRtcData, Object obj) {
        Intrinsics.checkNotNullParameter(revRtcData, "revRtcData");
        IPkAudienceLinkOutService iPkAudienceLinkOutService = this.realService;
        if (iPkAudienceLinkOutService != null) {
            iPkAudienceLinkOutService.setRevGuestManagerData(revRtcData, obj);
        }
    }

    @Override // com.bytedance.android.live.pk.audience.IMultiPkAudienceLinkOutService
    public void kickOut(String uid, String str, String reqFrom) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        IPkAudienceLinkOutService iPkAudienceLinkOutService = this.realService;
        Intrinsics.checkNotNull(iPkAudienceLinkOutService);
        iPkAudienceLinkOutService.kickOut(uid, str, reqFrom);
    }

    @Override // com.bytedance.android.live.pk.audience.IMultiPkAudienceLinkOutService
    public void invite(long j, String uid, String str, int i, long j2) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        IPkAudienceLinkOutService iPkAudienceLinkOutService = this.realService;
        if (iPkAudienceLinkOutService != null) {
            iPkAudienceLinkOutService.invite(j, uid, str, i, j2);
        }
    }
}
