package kotlin.jvm.internal;

import X.C03ZF;
import X.C0APH;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C384230EvC;
import X.C914540ZnV;
import X.C932260aG5;
import X.C933160aHX;
import X.C948400ag7;
import X.C948430agA;
import X.C948760agh;
import X.C948920agx;
import X.C949280ahX;
import X.C950530ajY;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.dynamic.model.HTSLiveHistoryPrecipitationDetail;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.notification.AudioLiveNotificationManager;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.rts.foundation.Promise;
import com.ss.android.ugc.aweme.feed.widget.LiveHandleInnerBackWidget;
import com.ss.android.ugc.aweme.lvtheater.banner.LVTLivePlayingBannerViewHolder;
import com.ss.android.ugc.aweme.xtab.newtab.component.KMPRevisitComponent;
import com.ss.android.ugc.aweme.xtab.newtab.component.LiveCapsuleComponent;
import com.ss.android.ugc.aweme.xtab.newtab.helper.RevisitManualOpenEventController;
import com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes16.dex */
public class ALambdaS92S0110000_22 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S0110000_22(boolean z, C949280ahX c949280ahX, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = c949280ahX;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS92S0110000_22 aLambdaS92S0110000_22, Object obj) {
        if (((LiveEvent) obj).getAction() == 7) {
            ((AudioLiveNotificationManager) aLambdaS92S0110000_22.l0).LJFF("live_end", aLambdaS92S0110000_22.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS92S0110000_22 aLambdaS92S0110000_22, Object obj) {
        C03ZF.LIZ((View) aLambdaS92S0110000_22.l0, !aLambdaS92S0110000_22.z1, 0L, false, null, null, 30);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS92S0110000_22 aLambdaS92S0110000_22, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (aLambdaS92S0110000_22.z1) {
            return new Promise(new ALambdaS165S0110000_22((C949280ahX) aLambdaS92S0110000_22.l0, zBooleanValue, 0));
        }
        return new Promise(new ALambdaS165S0110000_22((C949280ahX) aLambdaS92S0110000_22.l0, zBooleanValue, 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS92S0110000_22 aLambdaS92S0110000_22, Object obj) {
        T t2;
        ArrayList<C948400ag7> arrayListLIZIZ;
        C948430agA c948430agA = (C948430agA) obj;
        if (aLambdaS92S0110000_22.z1) {
            return (C948430agA) ((Ref.ObjectRef) aLambdaS92S0110000_22.l0).element;
        }
        if (c948430agA != null && (t2 = ((Ref.ObjectRef) aLambdaS92S0110000_22.l0).element) != 0) {
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.dynamic.model.GetSelectedVideoListResponse_Data");
            C948430agA c948430agA2 = (C948430agA) t2;
            ArrayList<C948400ag7> arrayListLIZIZ2 = null;
            if (c948430agA.LIZJ() != null && c948430agA2.LIZJ() != null) {
                ArrayList<C948400ag7> arrayListLIZJ = c948430agA.LIZJ();
                if (arrayListLIZJ != null) {
                    ArrayList<C948400ag7> arrayListLIZJ2 = c948430agA2.LIZJ();
                    Intrinsics.checkNotNull(arrayListLIZJ2);
                    arrayListLIZIZ = C948920agx.LIZIZ(arrayListLIZJ, arrayListLIZJ2);
                } else {
                    arrayListLIZIZ = null;
                }
                c948430agA2.LJ(arrayListLIZIZ);
            }
            if (c948430agA.LIZIZ() == null || c948430agA2.LIZIZ() == null) {
                return c948430agA2;
            }
            ArrayList<C948400ag7> arrayListLIZIZ3 = c948430agA.LIZIZ();
            if (arrayListLIZIZ3 != null) {
                ArrayList<C948400ag7> arrayListLIZIZ4 = c948430agA2.LIZIZ();
                Intrinsics.checkNotNull(arrayListLIZIZ4);
                arrayListLIZIZ2 = C948920agx.LIZIZ(arrayListLIZIZ3, arrayListLIZIZ4);
            }
            c948430agA2.LIZLLL(arrayListLIZIZ2);
            return c948430agA2;
        }
        return (C948430agA) ((Ref.ObjectRef) aLambdaS92S0110000_22.l0).element;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS92S0110000_22 aLambdaS92S0110000_22, Object obj) {
        String currentResolution;
        ILivePlayerClient currentClient;
        ILiveRoomService iLiveRoomService;
        if (LiveFlavorUtils.isDouyin && ((iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class)) == null || iLiveRoomService.getCurrentRoom() == null)) {
            ALogger.i("AudioLiveService#NotifyManager", "stop service since room doesn't exist");
            ((AudioLiveNotificationManager) aLambdaS92S0110000_22.l0).LJFF("live_end", aLambdaS92S0110000_22.z1);
            C914540ZnV.LIZ();
        } else {
            ((AudioLiveNotificationManager) aLambdaS92S0110000_22.l0).getClass();
            if (!AudioLiveNotificationManager.LIZJ()) {
                HashMap map = new HashMap();
                if (LivePlatformPlayerManager.INSTANCE == null || (currentClient = LivePlatformPlayerManager.getCurrentClient()) == null || (currentResolution = currentClient.getCurrentResolution()) == null) {
                    currentResolution = "";
                }
                map.put("resolution_sdkkey", currentResolution);
                C2359291HGy.LIZLLL().sendLog("livesdk_live_backstage_watch_30s", map, Room.class, C274780Aj3.class);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS92S0110000_22 aLambdaS92S0110000_22, Object obj) {
        int iLIZLLL;
        ArrayList<HTSLiveHistoryPrecipitationDetail> historyData;
        ArrayList<HTSLiveHistoryPrecipitationDetail> arrayListLJIIJJI;
        HTSLiveHistoryPrecipitationDetail hTSLiveHistoryPrecipitationDetail;
        HTSLiveLiveDynamicDetailsForAnchorData hTSLiveLiveDynamicDetailsForAnchorData = (HTSLiveLiveDynamicDetailsForAnchorData) obj;
        if (hTSLiveLiveDynamicDetailsForAnchorData != null) {
            Object objLIZJ = C950530ajY.LIZJ(hTSLiveLiveDynamicDetailsForAnchorData);
            Intrinsics.checkNotNull(objLIZJ);
            hTSLiveLiveDynamicDetailsForAnchorData = (HTSLiveLiveDynamicDetailsForAnchorData) objLIZJ;
            ArrayList<HTSLiveHistoryPrecipitationDetail> historyData2 = hTSLiveLiveDynamicDetailsForAnchorData.getHistoryData();
            if (historyData2 != null && (iLIZLLL = C948920agx.LIZLLL(historyData2, new ALambdaS906S0100000_22((HTSLiveHistoryPrecipitationDetail) aLambdaS92S0110000_22.l0, 13))) >= 0 && (historyData = hTSLiveLiveDynamicDetailsForAnchorData.getHistoryData()) != null && historyData.size() > 0) {
                ArrayList<HTSLiveHistoryPrecipitationDetail> historyData3 = hTSLiveLiveDynamicDetailsForAnchorData.getHistoryData();
                if (historyData3 != null) {
                    arrayListLJIIJJI = C948920agx.LJIIL(historyData3, 0, historyData3.size());
                } else {
                    arrayListLJIIJJI = C948920agx.LJIIJJI(new HTSLiveHistoryPrecipitationDetail[0]);
                }
                if (arrayListLJIIJJI.get(iLIZLLL) != null && (hTSLiveHistoryPrecipitationDetail = (HTSLiveHistoryPrecipitationDetail) C950530ajY.LIZJ(arrayListLJIIJJI.get(iLIZLLL))) != null) {
                    hTSLiveHistoryPrecipitationDetail.setHide(Boolean.valueOf(aLambdaS92S0110000_22.z1));
                    arrayListLJIIJJI.set(iLIZLLL, hTSLiveHistoryPrecipitationDetail);
                    hTSLiveLiveDynamicDetailsForAnchorData.setHistoryData(arrayListLJIIJJI);
                }
            }
            ArrayList<C948760agh> recentReplay = hTSLiveLiveDynamicDetailsForAnchorData.getRecentReplay();
            if (recentReplay != null) {
                HTSLiveHistoryPrecipitationDetail hTSLiveHistoryPrecipitationDetail2 = (HTSLiveHistoryPrecipitationDetail) aLambdaS92S0110000_22.l0;
                boolean z = aLambdaS92S0110000_22.z1;
                Iterator<C948760agh> it = recentReplay.iterator();
                while (it.hasNext()) {
                    C948760agh next = it.next();
                    if (Intrinsics.areEqual(next.LIZJ(), hTSLiveHistoryPrecipitationDetail2.getRoomIdStr())) {
                        next.LJFF(Boolean.valueOf(z));
                    }
                }
            }
        }
        return hTSLiveLiveDynamicDetailsForAnchorData;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$7(kotlin.jvm.internal.ALambdaS92S0110000_22 r5, java.lang.Object r6) {
        /*
            androidx.lifecycle.LifecycleOwner r6 = (androidx.lifecycle.LifecycleOwner) r6
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.lvtheater.banner.LVTLivePlayingBannerViewHolder r0 = (com.ss.android.ugc.aweme.lvtheater.banner.LVTLivePlayingBannerViewHolder) r0
            com.ss.ugc.live.sdk.message.interfaces.IMessageManager r0 = r0.N
            if (r0 == 0) goto L12
            r0.startMessage()
        L12:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.lvtheater.banner.LVTLivePlayingBannerViewHolder r0 = (com.ss.android.ugc.aweme.lvtheater.banner.LVTLivePlayingBannerViewHolder) r0
            com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter r1 = r0.L
            r2 = 1
            if (r1 == 0) goto L22
            boolean r0 = r5.z1
            r0 = r0 ^ 1
            r1.LJ(r0)
        L22:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.lvtheater.banner.LVTLivePlayingBannerViewHolder r0 = (com.ss.android.ugc.aweme.lvtheater.banner.LVTLivePlayingBannerViewHolder) r0
            r0.t2(r6)
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.lvtheater.banner.LVTLivePlayingBannerViewHolder r0 = (com.ss.android.ugc.aweme.lvtheater.banner.LVTLivePlayingBannerViewHolder) r0
            com.ss.android.ugc.aweme.live.player.LivePlayHelper r0 = r0.E
            if (r0 == 0) goto L3a
            com.bytedance.android.livesdkapi.roomplayer.LivePlayerView r1 = r0.k
            if (r1 == 0) goto L3a
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r1.setBackgroundColor(r0)
        L3a:
            java.lang.Object r1 = r5.l0
            com.ss.android.ugc.aweme.lvtheater.banner.LVTLivePlayingBannerViewHolder r1 = (com.ss.android.ugc.aweme.lvtheater.banner.LVTLivePlayingBannerViewHolder) r1
            com.ss.android.ugc.aweme.live.player.LivePlayHelper r0 = r1.E
            if (r0 == 0) goto L64
            com.bytedance.android.livesdkapi.roomplayer.LivePlayerView r4 = r0.k
            if (r4 == 0) goto L64
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r1.D
            r3 = 0
            if (r0 == 0) goto L96
            boolean r0 = r0.isMergeVSRoom()
            if (r0 != r2) goto L96
            r0 = 1
        L52:
            r2 = 2
            if (r0 == 0) goto L86
            com.bytedance.android.livesdkapi.depend.model.live.Room r1 = r1.D
            if (r1 == 0) goto L94
            boolean r0 = X.C07PV.LIZ
            int r0 = X.C07PV.LIZIZ(r1)
            if (r0 != r2) goto L94
        L61:
            r4.setScaleType(r3)
        L64:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.lvtheater.banner.LVTLivePlayingBannerViewHolder r0 = (com.ss.android.ugc.aweme.lvtheater.banner.LVTLivePlayingBannerViewHolder) r0
            com.ss.android.ugc.aweme.live.player.LivePlayHelper r0 = r0.E
            if (r0 == 0) goto L83
            com.bytedance.android.livesdkapi.roomplayer.LivePlayerView r0 = r0.k
            if (r0 == 0) goto L83
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r2 = r0.getClient()
            if (r2 == 0) goto L83
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.lvtheater.banner.LVTLivePlayingBannerViewHolder r0 = (com.ss.android.ugc.aweme.lvtheater.banner.LVTLivePlayingBannerViewHolder) r0
            com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter r1 = r0.L
            if (r1 == 0) goto L83
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.LJFF(r2, r0)
        L83:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L86:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r1.D
            if (r0 == 0) goto L61
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r0.getStreamUrl()
            if (r0 == 0) goto L61
            int r0 = r0.streamOrientation
            if (r0 != r2) goto L61
        L94:
            r3 = 2
            goto L61
        L96:
            r0 = 0
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS92S0110000_22.invoke$7(kotlin.jvm.internal.ALambdaS92S0110000_22, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS92S0110000_22 aLambdaS92S0110000_22, Object obj) {
        int i;
        Long value;
        int iIntValue;
        MutableLiveData<C0APH> mutableLiveData;
        C0APH value2;
        MutableLiveData<Integer> mutableLiveData2;
        Integer value3;
        MutableLiveData<Long> mutableLiveData3;
        C933160aHX it = (C933160aHX) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final C932260aG5 c932260aG5 = new C932260aG5();
        boolean z = aLambdaS92S0110000_22.z1;
        KMPRevisitComponent kMPRevisitComponent = (KMPRevisitComponent) aLambdaS92S0110000_22.l0;
        int i2 = 1;
        c932260aG5.LIZ = !z ? 1 : 0;
        String str = LiveChannelLogger.LIZLLL;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c932260aG5.LIZIZ = str;
        C384230EvC c384230EvC = kMPRevisitComponent.H;
        int i3 = 0;
        if (c384230EvC != null) {
            i = c384230EvC.LIZ;
        } else {
            i = 0;
        }
        c932260aG5.LIZJ = i;
        if (c384230EvC == null || !c384230EvC.LIZIZ) {
            i2 = 0;
        }
        c932260aG5.LIZLLL = i2;
        if (c384230EvC != null) {
            i3 = c384230EvC.LIZJ;
        }
        c932260aG5.LJ = i3;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = kMPRevisitComponent.LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData3 = liveTabFeedCommonViewModelLIZLLL.q) != null) {
            value = mutableLiveData3.getValue();
        } else {
            value = null;
        }
        String strValueOf = String.valueOf(value);
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        c932260aG5.LJIIIIZZ = strValueOf;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2 = kMPRevisitComponent.LIZLLL();
        int i4 = -1;
        if (liveTabFeedCommonViewModelLIZLLL2 != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZLLL2.p) != null && (value3 = mutableLiveData2.getValue()) != null) {
            iIntValue = value3.intValue();
        } else {
            iIntValue = -1;
        }
        c932260aG5.LJIIIZ = iIntValue;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL3 = kMPRevisitComponent.LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL3 != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL3.f13753m) != null && (value2 = mutableLiveData.getValue()) != null) {
            i4 = value2.LIZ;
        }
        c932260aG5.LJFF = i4;
        final KMPRevisitComponent kMPRevisitComponent2 = (KMPRevisitComponent) aLambdaS92S0110000_22.l0;
        kMPRevisitComponent2.b.post(new Runnable() { // from class: X.0aG9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RevisitManualOpenEventController revisitManualOpenEventController = (RevisitManualOpenEventController) kMPRevisitComponent2.K.getValue();
                if (revisitManualOpenEventController != null) {
                    C932260aG5 params = c932260aG5;
                    Intrinsics.checkNotNullParameter(params, "params");
                    C932290aG8 c932290aG8 = new C932290aG8(params);
                    c932290aG8.LIZIZ = revisitManualOpenEventController.LIZLLL;
                    RevisitManualOpenEventController revisitManualOpenEventController2 = (RevisitManualOpenEventController) kMPRevisitComponent2.K.getValue();
                    if (revisitManualOpenEventController2 != null) {
                        revisitManualOpenEventController2.LIZ(c932290aG8);
                    }
                }
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00de  */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v43 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$9(kotlin.jvm.internal.ALambdaS92S0110000_22 r9, java.lang.Object r10) {
        /*
            X.0aHX r10 = (X.C933160aHX) r10
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            X.0aG5 r4 = new X.0aG5
            r4.<init>()
            boolean r0 = r9.z1
            java.lang.Object r5 = r9.l0
            com.ss.android.ugc.aweme.xtab.newtab.component.LiveCapsuleComponent r5 = (com.ss.android.ugc.aweme.xtab.newtab.component.LiveCapsuleComponent) r5
            r0 = r0 ^ 1
            r4.LIZ = r0
            java.lang.String r0 = com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger.LIZLLL
            java.lang.String r7 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r7)
            r4.LIZIZ = r0
            X.0aH6 r0 = r10.LJII
            r8 = 0
            if (r0 == 0) goto Le1
            java.util.List<com.bytedance.android.live.base.model.feed.FeedItem> r0 = r0.LIZ
            if (r0 == 0) goto Le1
            int r0 = r0.size()
        L2c:
            r4.LIZJ = r0
            X.0aH9 r0 = r10.LJIILIIL
            r6 = 0
            if (r0 == 0) goto Lb2
            X.0aFW r0 = r0.LIZ
            if (r0 == 0) goto Lde
            java.util.List r0 = r0.LIZ()
            if (r0 == 0) goto Lde
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            X.0aFU r0 = (X.C931890aFU) r0
            if (r0 == 0) goto Lde
            boolean r0 = r0.LIZJ()
        L49:
            r4.LIZLLL = r0
            X.0aH7 r0 = r10.LJIIIZ
            if (r0 == 0) goto L57
            java.util.List<X.0APH> r0 = r0.LIZ
            if (r0 == 0) goto L57
            int r8 = r0.size()
        L57:
            r4.LJ = r8
            com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel r0 = r5.LIZLLL()
            if (r0 == 0) goto L67
            androidx.lifecycle.MutableLiveData<java.lang.Long> r0 = r0.q
            if (r0 == 0) goto L67
            java.lang.Object r6 = r0.getValue()
        L67:
            java.lang.String r0 = java.lang.String.valueOf(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r7)
            r4.LJIIIIZZ = r0
            com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel r0 = r5.LIZLLL()
            r1 = -1
            if (r0 == 0) goto Lb0
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.p
            if (r0 == 0) goto Lb0
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto Lb0
            int r0 = r0.intValue()
        L87:
            r4.LJIIIZ = r0
            com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel r0 = r5.LIZLLL()
            if (r0 == 0) goto L9d
            androidx.lifecycle.MutableLiveData<X.0APH> r0 = r0.f13753m
            if (r0 == 0) goto L9d
            java.lang.Object r0 = r0.getValue()
            X.0APH r0 = (X.C0APH) r0
            if (r0 == 0) goto L9d
            int r1 = r0.LIZ
        L9d:
            r4.LJFF = r1
            java.lang.Object r2 = r9.l0
            com.ss.android.ugc.aweme.xtab.newtab.component.LiveCapsuleComponent r2 = (com.ss.android.ugc.aweme.xtab.newtab.component.LiveCapsuleComponent) r2
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = r2.b
            X.0aGA r0 = new X.0aGA
            r0.<init>()
            r1.post(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lb0:
            r0 = -1
            goto L87
        Lb2:
            X.0aH8 r0 = r10.LJIIIIZZ
            if (r0 == 0) goto Lde
            java.util.List<X.0aDA> r0 = r0.LIZ
            if (r0 == 0) goto Lde
            java.util.Iterator r3 = r0.iterator()
        Lbe:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Ldc
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.0aDA r0 = (X.C930450aDA) r0
            int r1 = r0.LJI()
            r0 = 3
            if (r1 != r0) goto Lbe
        Ld2:
            X.0aDA r2 = (X.C930450aDA) r2
            if (r2 == 0) goto Lde
            boolean r0 = r2.LIZIZ()
            goto L49
        Ldc:
            r2 = r6
            goto Ld2
        Lde:
            r0 = 0
            goto L49
        Le1:
            r0 = 0
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS92S0110000_22.invoke$9(kotlin.jvm.internal.ALambdaS92S0110000_22, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS92S0110000_22 r6, java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS92S0110000_22.invoke$5(kotlin.jvm.internal.ALambdaS92S0110000_22, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S0110000_22(LiveHandleInnerBackWidget liveHandleInnerBackWidget, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = liveHandleInnerBackWidget;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S0110000_22(View view, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S0110000_22(KMPRevisitComponent kMPRevisitComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = kMPRevisitComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S0110000_22(LiveCapsuleComponent liveCapsuleComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = liveCapsuleComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S0110000_22(LVTLivePlayingBannerViewHolder lVTLivePlayingBannerViewHolder, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = lVTLivePlayingBannerViewHolder;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S0110000_22(AudioLiveNotificationManager audioLiveNotificationManager, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = audioLiveNotificationManager;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS92S0110000_22(boolean z, boolean z2, Ref.ObjectRef<C948430agA> objectRef) {
        super(1);
        this.$t = objectRef;
        this.z1 = z;
        this.l0 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S0110000_22(boolean z, HTSLiveHistoryPrecipitationDetail hTSLiveHistoryPrecipitationDetail, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = hTSLiveHistoryPrecipitationDetail;
    }
}
