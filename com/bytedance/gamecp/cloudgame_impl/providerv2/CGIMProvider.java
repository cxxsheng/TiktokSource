package com.bytedance.gamecp.cloudgame_impl.providerv2;

import X.AnonymousClass1258;
import X.C0UJJ;
import X.C0X58;
import X.C0X5S;
import X.C123Y;
import X.C197347123a;
import X.C19756012Bf;
import X.C19758012Bz;
import X.InterfaceC197314121t;
import X.InterfaceC197421125w;
import X.InterfaceC197466127p;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseStatus;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.im.CloudGamingPodMessage;
import com.bytedance.android.gamecp.host_api.im.IMMessage;
import com.bytedance.android.gamecp.host_api.im.IMMessageListener;
import com.bytedance.android.gamecp.host_api.im.LiveImType;
import com.bytedance.android.gamecp.host_api.im.PodMessageType;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveImService;
import com.bytedance.gamecp.cloudgame_impl.float_view.CloudGameExitDownloadDialog;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameRuntimeProvider;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringNumberConversionsKt;

@CloudGameRuntimeProvider(isLazyInit = false)
/* loaded from: classes35.dex */
public final class CGIMProvider extends C123Y implements C0X5S, IMMessageListener {
    @Override // X.C0X5S
    public final void LIZJ() {
    }

    @Override // X.C0X5S
    public final void LJ() {
    }

    @Override // X.C0X5S
    public final void LJIIL() {
    }

    @Override // X.C0X5S
    public final void LJJIIZI() {
    }

    @Override // X.C0X5S
    public final void LJJJJLL() {
    }

    @Override // X.C0X5S
    public final void LJJJJZ() {
    }

    @Override // X.C123Y, com.bytedance.gamecp.cloudgame_impl.providerv2.base.ICloudGameRuntimeProvider
    public final void onRemove() {
        CGRuntimeContextProvider cGRuntimeContextProvider;
        CloudGameStartParam cloudGameStartParam;
        String str;
        Long longOrNull;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (cloudGameStartParam = cGRuntimeContextProvider.b) != null && (str = cloudGameStartParam.LJIILIIL) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            long jLongValue = longOrNull.longValue();
            ILiveImService imService = HostProxy.getHostService().getLiveService().getImService();
            if (imService != null) {
                imService.removeMessageListener(jLongValue, this);
            }
            this.a = null;
        }
    }

    @Override // X.C0X5S
    public final void LJIILLIIL(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.C0X5S
    public final void LJJJJ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.C0X5S
    public final void dg(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
    }

    @Override // X.C0X5S
    public final void LJJI(Bundle bundle) {
        CGRuntimeContextProvider cGRuntimeContextProvider;
        CloudGameStartParam cloudGameStartParam;
        String str;
        Long longOrNull;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (cloudGameStartParam = cGRuntimeContextProvider.b) != null && (str = cloudGameStartParam.LJIILIIL) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            long jLongValue = longOrNull.longValue();
            ILiveImService imService = HostProxy.getHostService().getLiveService().getImService();
            if (imService != null) {
                imService.addMessageListener(jLongValue, LiveImType.OPEN_GAME_CLOUD_GAMING_POD_MESSAGE.getWsMethod(), this);
            }
            ILiveImService imService2 = HostProxy.getHostService().getLiveService().getImService();
            if (imService2 != null) {
                imService2.addMessageListener(jLongValue, LiveImType.TEAM_PLAY_X_GAME_CLOSE_MESSAGE.getWsMethod(), this);
            }
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.im.IMMessageListener
    public final void onMessage(String str, String str2) {
        IMMessageListener.DefaultImpls.onMessage(this, str, str2);
    }

    @Override // com.bytedance.android.gamecp.host_api.im.IMMessageListener
    public final void onMessage(LiveImType type, IMMessage message) {
        CloudGamingPodMessage cloudGamingPodMessage;
        Boolean boolValueOf;
        AnonymousClass1258 anonymousClass1258LJJIJL;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        C19756012Bf c19756012BfLIZ;
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        InterfaceC197466127p interfaceC197466127p;
        CGRuntimeProvider cGRuntimeProvider;
        CGCoreProvider cGCoreProvider;
        CGRuntimeContainerProvider cGRuntimeContainerProvider;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        int i = C0UJJ.LIZ[type.ordinal()];
        Context context = null;
        if (i != 1) {
            if (i == 2) {
                C19758012Bz c19758012Bz = this.a;
                if (c19758012Bz != null && (cGRuntimeContainerProvider = (CGRuntimeContainerProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContainerProvider.class))) != null) {
                    boolValueOf = Boolean.valueOf(cGRuntimeContainerProvider.b);
                } else {
                    boolValueOf = null;
                }
                if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    C19758012Bz c19758012Bz2 = this.a;
                    if (c19758012Bz2 != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz2.LIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null) {
                        cGCoreProvider.LJJJJZI(CloudGameCloseReason.Companion.fromSuc("teamplay_close", CloudGameCloseStatus.USER_STOP), false);
                        return;
                    }
                    return;
                }
                C19758012Bz c19758012Bz3 = this.a;
                if (c19758012Bz3 != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz3.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null) {
                    anonymousClass1258LJJIJL = cGRuntimeProvider.LJJIJL();
                } else {
                    anonymousClass1258LJJIJL = null;
                }
                C19758012Bz c19758012Bz4 = this.a;
                if (c19758012Bz4 != null && (interfaceC197466127p = c19758012Bz4.LIZ) != null) {
                    context = interfaceC197466127p.getContext();
                }
                if (anonymousClass1258LJJIJL != null) {
                    InterfaceC197421125w interfaceC197421125w = anonymousClass1258LJJIJL.LIZ;
                    if (interfaceC197421125w != null && (iXPlayApiForLiveLJFF = interfaceC197421125w.LJFF()) != null) {
                        iXPlayApiForLiveLJFF.stop();
                    }
                    InterfaceC197421125w interfaceC197421125w2 = anonymousClass1258LJJIJL.LIZ;
                    if (interfaceC197421125w2 != null && (c19756012BfLIZ = interfaceC197421125w2.LIZ()) != null) {
                        c19756012BfLIZ.E1();
                    }
                    final CloudGameDialogHelper cloudGameDialogHelper = anonymousClass1258LJJIJL.LJ;
                    if (cloudGameDialogHelper != null) {
                        ALambdaS923S0100000_39 aLambdaS923S0100000_39 = new ALambdaS923S0100000_39(message, 422);
                        if (context != null && (context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                            final CloudGameExitDownloadDialog cloudGameExitDownloadDialog = new CloudGameExitDownloadDialog();
                            cloudGameExitDownloadDialog.setDialogMiddleWire(cloudGameDialogHelper.a);
                            cloudGameExitDownloadDialog.setGameId(cloudGameDialogHelper.a.LJJII);
                            cloudGameExitDownloadDialog.setGameName(cloudGameDialogHelper.a.LJJIIJ);
                            cloudGameExitDownloadDialog.setGameIconUrl(cloudGameDialogHelper.a.LJJIIJZLJL);
                            cloudGameExitDownloadDialog.setLastBackPressClickTime(System.currentTimeMillis());
                            cloudGameExitDownloadDialog.setDownloadProvider(cloudGameDialogHelper.a.LIZ());
                            cloudGameExitDownloadDialog.setAction(new InterfaceC197314121t() { // from class: X.122B
                                public final /* synthetic */ String LIZIZ = "teamplay_close";
                                public final /* synthetic */ boolean LIZLLL = true;

                                @Override // X.InterfaceC197314121t
                                public final void LIZ() {
                                    InterfaceC197421125w interfaceC197421125w3 = cloudGameDialogHelper.a.LIZ;
                                    if (interfaceC197421125w3 != null) {
                                        interfaceC197421125w3.LJJIIZ(CloudGameCloseReason.Companion.fromSuc(this.LIZIZ, CloudGameCloseStatus.USER_STOP));
                                    }
                                    cloudGameExitDownloadDialog.dismissAllowingStateLoss();
                                }

                                @Override // X.InterfaceC197314121t
                                public final void LIZIZ() {
                                    InterfaceC197421125w interfaceC197421125w3;
                                    if (this.LIZLLL && (interfaceC197421125w3 = cloudGameDialogHelper.a.LIZ) != null) {
                                        interfaceC197421125w3.LJJIIZ(CloudGameCloseReason.Companion.fromSuc(this.LIZIZ, CloudGameCloseStatus.USER_STOP));
                                    }
                                }

                                @Override // X.InterfaceC197314121t
                                public final void LIZJ() {
                                    InterfaceC197421125w interfaceC197421125w3 = cloudGameDialogHelper.a.LIZ;
                                    if (interfaceC197421125w3 != null) {
                                        interfaceC197421125w3.LJJIIZ(CloudGameCloseReason.Companion.fromSuc(this.LIZIZ, CloudGameCloseStatus.USER_STOP));
                                    }
                                }
                            });
                            aLambdaS923S0100000_39.invoke(cloudGameExitDownloadDialog);
                            ((ArrayList) cloudGameDialogHelper.h).add(cloudGameExitDownloadDialog);
                            C0X58.LIZ(supportFragmentManager, cloudGameExitDownloadDialog);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if ((message instanceof CloudGamingPodMessage) && (cloudGamingPodMessage = (CloudGamingPodMessage) message) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Cloud game pod message: ");
            sb.append(PodMessageType.values()[cloudGamingPodMessage.msgType]);
            C197347123a.LIZLLL("onMessage", StringBuilderCache.release(sb));
            PodMessageType podMessageType = PodMessageType.values()[cloudGamingPodMessage.msgType];
            int[] iArr = C0UJJ.LIZIZ;
            podMessageType.ordinal();
        }
    }
}
