package com.bytedance.livesdk.impl;

import X.C03AN;
import X.C0ZLU;
import X.C2219421Bmz;
import X.C2219431Bn0;
import X.C2270221Dmj;
import X.C902420ZLp;
import X.C905460ZXh;
import X.InterfaceC789150Uqk;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.platformplayer.effect.IPlayerEffectHelper;
import com.bytedance.android.live.platformplayer.effect.VrEffectDownloader;
import com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomOthersData;
import com.bytedance.android.livesdkapi.depend.model.live.vr.VrInfo;
import com.bytedance.android.livesdkapi.depend.model.live.vr.VrSixdofTransferInfo;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectInitConfigBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS296S0300000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class VrPerviewEffectInitilizer {
    public C902420ZLp LIZ;

    public static void LIZIZ(ILivePlayerClient iLivePlayerClient, String effectId) {
        VrEffectDownloader vrEffectDownloaderQ;
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        if (C0ZLU.LIZ.getValue().booleanValue()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preview checkAndUpdateVrEffectResource,player=");
        sb.append(iLivePlayerClient);
        ALogger.d("LiveVrEffect", StringBuilderCache.release(sb));
        if (iLivePlayerClient != null) {
            ILivePlatformPlayerService iLivePlatformPlayerService = (ILivePlatformPlayerService) ServiceManager.getService(ILivePlatformPlayerService.class);
            if (iLivePlatformPlayerService != null && (vrEffectDownloaderQ = iLivePlatformPlayerService.q()) != null) {
                vrEffectDownloaderQ.LIZJ(iLivePlayerClient, effectId);
            } else {
                ALogger.d("LiveVrEffect", "preview get ,EffectResourceManager=null");
            }
        }
    }

    public final void LIZ(ILivePlayerClient iLivePlayerClient, LiveRequest liveRequest, Room room) {
        RoomOthersData roomOthersData;
        VrInfo vrInfo;
        long vrTransferType;
        VrInfo vrInfo2;
        VrSixdofTransferInfo vrSixdofTransferInfo;
        long materialId;
        VrInfo vrInfo3;
        VrSixdofTransferInfo vrSixdofTransferInfo2;
        VrInfo vrInfo4;
        long materialId2;
        String materialUrl;
        List<Integer> listLIZ;
        VrEffectDownloader vrEffectDownloaderQ;
        VideoEffectInitConfigBuilder videoEffectInitConfigBuilderLIZ;
        VrEffectDownloader vrEffectDownloaderQ2;
        Intrinsics.checkNotNullParameter(liveRequest, "liveRequest");
        if (C0ZLU.LIZ.getValue().booleanValue()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("perview init, player=");
        sb.append(iLivePlayerClient);
        ALogger.d("LiveVrEffect", StringBuilderCache.release(sb));
        List<Integer> listLIZ2 = null;
        videoEffectInitConfigBuilderLJ = null;
        VideoEffectInitConfigBuilder videoEffectInitConfigBuilderLJ = null;
        listLIZ2 = null;
        listLIZ2 = null;
        if (iLivePlayerClient != null) {
            ILivePlatformPlayerService iLivePlatformPlayerService = (ILivePlatformPlayerService) ServiceManager.getService(ILivePlatformPlayerService.class);
            if (iLivePlatformPlayerService != null && (vrEffectDownloaderQ2 = iLivePlatformPlayerService.q()) != null) {
                videoEffectInitConfigBuilderLIZ = vrEffectDownloaderQ2.LJ(iLivePlayerClient);
            } else {
                ALogger.d("LiveVrEffect", "perview get service=null, use tmp service");
                videoEffectInitConfigBuilderLIZ = C905460ZXh.LIZ(iLivePlayerClient);
            }
            liveRequest.LJJIII = videoEffectInitConfigBuilderLIZ;
        }
        if (room != null && (roomOthersData = room.others) != null && (vrInfo = roomOthersData.getVrInfo()) != null) {
            C902420ZLp c902420ZLp = this.LIZ;
            if (c902420ZLp == null) {
                long vrTransferType2 = vrInfo.getVrTransferType();
                Map<String, Long> streamMapping = vrInfo.getStreamMapping();
                VrSixdofTransferInfo vrSixdofTransferInfo3 = vrInfo.getVrSixdofTransferInfo();
                if (vrSixdofTransferInfo3 != null) {
                    materialId2 = vrSixdofTransferInfo3.getMaterialId();
                } else {
                    materialId2 = 0;
                }
                VrSixdofTransferInfo vrSixdofTransferInfo4 = vrInfo.getVrSixdofTransferInfo();
                if (vrSixdofTransferInfo4 == null || (materialUrl = vrSixdofTransferInfo4.getMaterialUrl()) == null) {
                    materialUrl = "";
                }
                C902420ZLp c902420ZLp2 = new C902420ZLp(vrTransferType2, streamMapping, materialId2, materialUrl, String.valueOf(room.getId()), 2016);
                VrSixdofTransferInfo vrSixdofTransferInfo5 = vrInfo.getVrSixdofTransferInfo();
                if (vrSixdofTransferInfo5 != null) {
                    listLIZ = C03AN.LIZ(vrSixdofTransferInfo5);
                } else {
                    listLIZ = null;
                }
                c902420ZLp2.LJIIIZ = listLIZ;
                if (iLivePlayerClient != null) {
                    ILivePlatformPlayerService iLivePlatformPlayerService2 = (ILivePlatformPlayerService) ServiceManager.getService(ILivePlatformPlayerService.class);
                    if (iLivePlatformPlayerService2 != null && (vrEffectDownloaderQ = iLivePlatformPlayerService2.q()) != null) {
                        videoEffectInitConfigBuilderLJ = vrEffectDownloaderQ.LJ(iLivePlayerClient);
                    }
                    c902420ZLp2.LJFF = videoEffectInitConfigBuilderLJ;
                }
                this.LIZ = c902420ZLp2;
            } else {
                RoomOthersData roomOthersData2 = room.others;
                if (roomOthersData2 != null && (vrInfo4 = roomOthersData2.getVrInfo()) != null) {
                    vrTransferType = vrInfo4.getVrTransferType();
                } else {
                    vrTransferType = 0;
                }
                c902420ZLp.LIZ = vrTransferType;
                C902420ZLp c902420ZLp3 = this.LIZ;
                if (c902420ZLp3 != null) {
                    RoomOthersData roomOthersData3 = room.others;
                    if (roomOthersData3 != null && (vrInfo3 = roomOthersData3.getVrInfo()) != null && (vrSixdofTransferInfo2 = vrInfo3.getVrSixdofTransferInfo()) != null) {
                        materialId = vrSixdofTransferInfo2.getMaterialId();
                    } else {
                        materialId = 0;
                    }
                    c902420ZLp3.LIZJ = materialId;
                }
                C902420ZLp c902420ZLp4 = this.LIZ;
                if (c902420ZLp4 != null) {
                    RoomOthersData roomOthersData4 = room.others;
                    if (roomOthersData4 != null && (vrInfo2 = roomOthersData4.getVrInfo()) != null && (vrSixdofTransferInfo = vrInfo2.getVrSixdofTransferInfo()) != null) {
                        listLIZ2 = C03AN.LIZ(vrSixdofTransferInfo);
                    }
                    c902420ZLp4.LJIIIZ = listLIZ2;
                }
            }
            C902420ZLp c902420ZLp5 = this.LIZ;
            if (c902420ZLp5 == null || c902420ZLp5.LIZ <= 0) {
                return;
            }
            ALogger.d("LiveVrEffect", "preview applyVrEffectInfo");
            liveRequest.LJJII = c902420ZLp5;
            if (LiveFlavorUtils.isDylite) {
                try {
                    Hive.INSTANCE.getClass();
                    boolean zLIZLLL = Hive.LIZLLL("texturerender_native", "effect");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("preview link effect ret = ");
                    sb2.append(zLIZLLL);
                    ALogger.d("LiveVrEffect", StringBuilderCache.release(sb2));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.li.im.VrPerviewEffectInitilizer", "applyVrEffectInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("preview link effect fail ,message=");
                    sb3.append(th.getMessage());
                    ALogger.d("LiveVrEffect", StringBuilderCache.release(sb3));
                }
            }
            ILivePlatformPlayerService iLivePlatformPlayerService3 = (ILivePlatformPlayerService) ServiceManager.getService(ILivePlatformPlayerService.class);
            if (iLivePlatformPlayerService3 == null) {
                if (LiveFlavorUtils.isDylite) {
                    if (!C2270221Dmj.LIZ.hasPluginLoaded()) {
                        ALogger.d("LiveVrEffect", "plugin not loaded , start load");
                        final ALambdaS296S0300000_22 aLambdaS296S0300000_22 = new ALambdaS296S0300000_22(c902420ZLp5, this, iLivePlayerClient, 44);
                        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
                        C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
                        c2219431Bn0.LIZIZ = "m.l.live.plugin";
                        c2219431Bn0.LIZJ = true;
                        c2219431Bn0.LJIIIIZZ = new InterfaceC789150Uqk() { // from class: X.0Uql
                            @Override // X.InterfaceC789150Uqk
                            public final void onFailed(String str, boolean z) {
                            }

                            @Override // X.InterfaceC789150Uqk
                            public final /* synthetic */ void onFailed(String str, boolean z, int i) {
                            }

                            @Override // X.InterfaceC789150Uqk
                            public final /* synthetic */ void onFailedInMainThread(String str, boolean z, int i) {
                                C789140Uqj.LIZ(this, str, z, i);
                            }

                            @Override // X.InterfaceC789150Uqk
                            public final /* synthetic */ void onSuccessInMainThread(String str, boolean z) {
                                C789140Uqj.LIZIZ(this, str, z);
                            }

                            @Override // X.InterfaceC789150Uqk
                            public final void onSuccess(String str, boolean z) {
                                aLambdaS296S0300000_22.invoke();
                            }
                        };
                        iPluginServiceCreateIPluginServicebyMonsterPlugin.install(new C2219421Bmz(c2219431Bn0));
                        return;
                    }
                    return;
                }
            } else {
                IPlayerEffectHelper iPlayerEffectHelperEffectHelper = iLivePlatformPlayerService3.effectHelper();
                if (iPlayerEffectHelperEffectHelper != null) {
                    iPlayerEffectHelperEffectHelper.prepare();
                }
            }
            long j = c902420ZLp5.LIZJ;
            if (j > 0) {
                LIZIZ(iLivePlayerClient, String.valueOf(j));
            }
        }
    }
}
