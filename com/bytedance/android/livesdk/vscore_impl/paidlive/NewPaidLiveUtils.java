package com.bytedance.android.livesdk.vscore_impl.paidlive;

import X.AbstractC904960ZVj;
import X.C04YG;
import X.C07NN;
import X.C07P7;
import X.C07U5;
import X.C1621630sBy;
import X.C1640506Ns;
import X.C1912807Ul;
import X.C1915807Vp;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C289860BHp;
import X.C929640aBr;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702306eo;
import X.InterfaceC1910407Tn;
import X.InterfaceC1910507To;
import Y.AConsumerS91S0100000_3;
import Y.AOSubscribeS758S0100000_3;
import android.os.Bundle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.config.LIVE_PAID_LIVE_TEMP_WATCH_CONFIG;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.CameraPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.PaidLiveCamBaseInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainVSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.pay.AsyncAuthData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes34.dex */
public final class NewPaidLiveUtils implements C07P7 {
    public static final NewPaidLiveUtils LIZ = new NewPaidLiveUtils();
    public static final String LIZIZ = "PaidLiveUtils";
    public static final long LIZJ = 1000;
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(374));

    @Override // X.C07P7
    public final C289860BHp<Boolean> LJIILIIL() {
        return (C289860BHp) LIZLLL.getValue();
    }

    @Override // X.C07P7
    public final String LIZJ() {
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        String value = Mob.CC.getValue("is_other_channel", C2359291HGy.LIZLLL().getFilter(LiveAdLog.class));
        if (value == null || value.length() == 0) {
            String value2 = Mob.CC.getValue("is_other_channel", filter);
            Intrinsics.checkNotNull(value2);
            return value2;
        }
        return value;
    }

    @Override // X.C07P7
    public final boolean LJFF(LiveMode liveMode) {
        if (liveMode != LiveMode.VIDEO && liveMode != LiveMode.AUDIO && liveMode != LiveMode.SCREEN_RECORD) {
            return false;
        }
        return true;
    }

    @Override // X.C07P7
    public final boolean LJI(DataCenter dataCenter) {
        LiveMode value;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1702306eoYl1 = roomContextLIZLLL.Yl1()) != null) {
            value = interfaceC1702306eoYl1.getValue();
        } else {
            value = null;
        }
        if (value == LiveMode.AUDIO) {
            return true;
        }
        return false;
    }

    @Override // X.C07P7
    public final CameraPaidInfo LJIIJJI(DataCenter dataCenter) {
        IMainVSCameraInfo iMainVSCameraInfo;
        VSCameraInfo vSCameraInfoLJIJ = LJIJ(dataCenter);
        if (vSCameraInfoLJIJ != null && (iMainVSCameraInfo = (IMainVSCameraInfo) vSCameraInfoLJIJ.castToOrNull(IMainVSCameraInfo.class)) != null) {
            return iMainVSCameraInfo.getCameraPaidInfo();
        }
        return null;
    }

    @Override // X.C07P7
    public final boolean LJIIL(DataCenter dataCenter) {
        Room room;
        if (dataCenter != null) {
            room = DataCenterExtensionsKt.room(dataCenter);
        } else {
            room = null;
        }
        return LJIIIZ(LJJ(dataCenter), room);
    }

    @Override // X.C07P7
    public final long LJJ(DataCenter dataCenter) {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL == null) {
            return 0L;
        }
        return roomContextLIZLLL.getCameraId().getValue().longValue();
    }

    @Override // X.C07P7
    public final boolean LIZLLL(DataCenter dataCenter) {
        CameraPaidInfo cameraPaidInfo;
        ALogger.i("PaidLiveTraceMonitor", "needRefreshPaidStream, start check");
        VSCameraInfo vSCameraInfoLJIJ = LJIJ(dataCenter);
        if (vSCameraInfoLJIJ != null) {
            NewPaidLiveUtils newPaidLiveUtils = LIZ;
            IMainVSCameraInfo iMainVSCameraInfo = (IMainVSCameraInfo) vSCameraInfoLJIJ.castToOrNull(IMainVSCameraInfo.class);
            if (iMainVSCameraInfo != null) {
                cameraPaidInfo = iMainVSCameraInfo.getCameraPaidInfo();
            } else {
                cameraPaidInfo = null;
            }
            return newPaidLiveUtils.LJII(cameraPaidInfo, vSCameraInfoLJIJ.cameraIdStr);
        }
        return false;
    }

    @Override // X.C07P7
    public final Disposable LJ(AbstractC904960ZVj session) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (!(session instanceof RoomSession)) {
            return null;
        }
        return Observable.create(new AOSubscribeS758S0100000_3(session, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(session, 902), 589));
    }

    @Override // X.C07P7
    public final String LJIIJ(DataCenter dataCenter) {
        InterfaceC1910407Tn interfaceC1910407TnPg;
        InterfaceC1910507To interfaceC1910507To;
        String strEi0;
        if (dataCenter == null || (interfaceC1910407TnPg = C07NN.LIZLLL(dataCenter).Pg(PaidSceneEnum.PAID_ROOM)) == null || (interfaceC1910507To = (InterfaceC1910507To) interfaceC1910407TnPg.getAbility(InterfaceC1910507To.class)) == null || (strEi0 = interfaceC1910507To.Ei0()) == null) {
            return "";
        }
        return strEi0;
    }

    @Override // X.C07P7
    public final String LIZ(DataCenter dataCenter) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        StreamUrl streamUrl;
        Room roomPn1;
        VSCameraInfo vSCameraInfoLJIJ = LJIJ(dataCenter);
        if (vSCameraInfoLJIJ != null) {
            IBaseStreamUrl iBaseStreamUrl = vSCameraInfoLJIJ.streamUrl;
            if (!(iBaseStreamUrl instanceof StreamUrl) || (streamUrl = (StreamUrl) iBaseStreamUrl) == null) {
                return null;
            }
            Room room2 = new Room();
            room2.setStreamUrl(streamUrl);
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
            if (roomContextLIZLLL != null && (roomPn1 = roomContextLIZLLL.pn1()) != null) {
                room2.setPlatform(roomPn1.getPlatform());
                room2.setClientVersion(roomPn1.getClientVersion());
                room2.setId(roomPn1.getId());
                room2.setOwnerUserIdString(roomPn1.getOwnerUserIdString());
            }
            return room2.getCompoundStreamData();
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL2 == null || (room = roomContextLIZLLL2.getRoom()) == null || (value = room.getValue()) == null) {
            return null;
        }
        return value.getCompoundStreamData();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004a A[PHI: r2
      0x004a: PHI (r2v1 java.lang.Long) = (r2v0 java.lang.Long), (r2v4 java.lang.Long), (r2v4 java.lang.Long) binds: [B:22:0x0047, B:12:0x0023, B:14:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C07P7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long LJIIIIZZ(com.bytedance.android.livesdkapi.depend.model.live.IRoom r5) {
        /*
            r4 = this;
            r3 = 0
            if (r5 == 0) goto L46
            com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData r1 = r5.getPaidLiveData()
            if (r1 == 0) goto L46
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData> r0 = com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData.class
            X.17yn r0 = r1.castToOrNull(r0)
            com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData r0 = (com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData) r0
            if (r0 == 0) goto L46
            com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData r0 = r0.getTicketSession()
            if (r0 == 0) goto L46
            long r0 = r0.ticketId
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
        L1f:
            com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData r1 = r5.getPaidLiveData()
            if (r1 == 0) goto L4a
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData> r0 = com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData.class
            X.17yn r0 = r1.castToOrNull(r0)
            com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData r0 = (com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData) r0
            if (r0 == 0) goto L4a
            long r0 = r0.getDuration()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
        L37:
            com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData r0 = r5.getPaidLiveData()
            if (r0 == 0) goto L41
            java.lang.Long r3 = r0.mo328getMaxViewDuration()
        L41:
            long r0 = LJJI(r2, r1, r3)
            return r0
        L46:
            r2 = r3
            if (r5 == 0) goto L4a
            goto L1f
        L4a:
            r1 = r3
            if (r5 == 0) goto L41
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.paidlive.NewPaidLiveUtils.LJIIIIZZ(com.bytedance.android.livesdkapi.depend.model.live.IRoom):long");
    }

    @Override // X.C07P7
    public final String LJIIZILJ(List<Integer> list) {
        if (CollectionUtils.isEmpty(list)) {
            return "";
        }
        StringBuilder sb = new StringBuilder("");
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                sb.append(((Number) obj).intValue());
                if (i < list.size() - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                i = i2;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // X.C07P7
    public final VSCameraInfo LJIJ(DataCenter dataCenter) {
        Room room;
        EpisodeExtraInfo episodeComponentData;
        List<VSCameraInfo> list;
        Object next;
        if (!LJIIL(dataCenter)) {
            return null;
        }
        long jLJJ = LJJ(dataCenter);
        if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null && (episodeComponentData = room.getEpisodeComponentData()) != null && (list = episodeComponentData.cameraInfos) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    VSCameraInfo vSCameraInfo = (VSCameraInfo) next;
                    if (vSCameraInfo.isPaidCamera() && vSCameraInfo.cameraId == jLJJ) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            VSCameraInfo vSCameraInfo2 = (VSCameraInfo) next;
            if (vSCameraInfo2 != null) {
                return vSCameraInfo2;
            }
        }
        return null;
    }

    @Override // X.C07P7
    public final boolean LJIJJ(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        boolean z = bundle.getBoolean("paid_room", false);
        boolean z2 = bundle.getBoolean("subscribe_room", false);
        boolean z3 = !bundle.getBoolean("watch_paidlive_status", false);
        if (z ? z3 : z2) {
            ALogger.i(LIZIZ, "skipPrePullForPaid: force true");
            return true;
        }
        String str = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("skipPrePullForPaid: skip judge: isPaidLive:");
        sb.append(z);
        sb.append(",isSubscribeLive:");
        sb.append(z2);
        sb.append(",isTempWatch:");
        sb.append(z3);
        ALogger.i(str, StringBuilderCache.release(sb));
        return false;
    }

    @Override // X.C07P7
    public final boolean LJIILLIIL(IRoom iRoom, Bundle bundle) {
        if (iRoom == null) {
            if (bundle == null) {
                return false;
            }
            boolean z = bundle.getBoolean("paid_room", false);
            boolean z2 = bundle.getBoolean("paid_live_temp_watch_end", false);
            if (!z && !z2) {
                return false;
            }
            return true;
        }
        return iRoom.isPaidRoom();
    }

    @Override // X.C07P7
    public final boolean LJIIIZ(long j, Room room) {
        IEpisodeExtraInfo episodeComponentData;
        List<? extends IVSCameraInfo> cameraInfos;
        Object obj = null;
        if (room != null && (episodeComponentData = room.getEpisodeComponentData()) != null && (cameraInfos = episodeComponentData.getCameraInfos()) != null) {
            Iterator<T> it = cameraInfos.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((IVSCameraInfo) next).getCameraId() == j) {
                    obj = next;
                    break;
                }
            }
            IVSCameraInfo iVSCameraInfo = (IVSCameraInfo) obj;
            if (iVSCameraInfo != null && iVSCameraInfo.isPaidCamera()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final String LJJIFFI(boolean z, boolean z2) {
        if (z) {
            if (z2) {
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a34c);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                return strLJJIII;
            }
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a34d);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            return strLJJIII2;
        }
        if (z2) {
            String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11a34b);
            Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
            return strLJJIII3;
        }
        if (!z && !z2) {
            String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f11a34e);
            Intrinsics.checkNotNullExpressionValue(strLJJIII4, "getString(...)");
            return strLJJIII4;
        }
        String strLJJIII5 = C1621630sBy.LJJIII(R.string.__res_0x7f11a34e);
        Intrinsics.checkNotNullExpressionValue(strLJJIII5, "getString(...)");
        return strLJJIII5;
    }

    @Override // X.C07P7
    public final boolean LJII(CameraPaidInfo cameraPaidInfo, String str) {
        String string;
        PaidLiveCamBaseInfo paidLiveCamBaseInfo;
        AsyncAuthData asyncAuthData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needRefreshPaidStream for camera=");
        sb.append(str);
        sb.append(", ");
        if (cameraPaidInfo != null) {
            string = cameraPaidInfo.toString();
        } else {
            string = null;
        }
        sb.append(string);
        ALogger.i("PaidLiveTraceMonitorPaidRefreshStreamAbility", StringBuilderCache.release(sb));
        if (cameraPaidInfo == null || (paidLiveCamBaseInfo = cameraPaidInfo.e) == null || paidLiveCamBaseInfo.getPaidLiveType() != 3 || (asyncAuthData = cameraPaidInfo.g) == null || asyncAuthData.needRefreshStream != 1) {
            return false;
        }
        return true;
    }

    @Override // X.C07P7
    public final void LJIILJJIL(IRoom iRoom, Map<String, String> map) {
        IPaidLiveData iPaidLiveData;
        long jLongValue;
        long jLIZIZ;
        Long lMo328getMaxViewDuration;
        if (iRoom != null) {
            IPaidLiveData paidLiveData = iRoom.getPaidLiveData();
            String str = "try";
            String str2 = "0";
            if (paidLiveData != null && (iPaidLiveData = (IPaidLiveData) paidLiveData.castToOrNull(IMainPaidLiveData.class)) != null) {
                HashMap map2 = (HashMap) map;
                if (iPaidLiveData.getPaidType() == 1) {
                    str2 = ProfileManager.VERSION;
                }
                map2.put("is_paidlive", str2);
                Long lMo327getDuration = iPaidLiveData.mo327getDuration();
                if (lMo327getDuration != null) {
                    jLongValue = lMo327getDuration.longValue();
                } else {
                    jLongValue = 0;
                }
                IPaidLiveData paidLiveData2 = iRoom.getPaidLiveData();
                if (paidLiveData2 != null && (lMo328getMaxViewDuration = paidLiveData2.mo328getMaxViewDuration()) != null) {
                    jLIZIZ = lMo328getMaxViewDuration.longValue();
                } else {
                    jLIZIZ = LIVE_PAID_LIVE_TEMP_WATCH_CONFIG.INSTANCE.getValue().LIZIZ();
                }
                if (jLongValue > jLIZIZ) {
                    str = "try_end";
                }
                if (iPaidLiveData.getViewRight() == 9) {
                    str = "vmember";
                } else if (iPaidLiveData.getViewRight() != 0) {
                    str = "regular";
                }
                map.put("watch_paidlive_status", str);
                return;
            }
            HashMap map3 = (HashMap) map;
            map3.put("is_paidlive", "0");
            map3.put("watch_paidlive_status", "try");
        }
    }

    @Override // X.C07P7
    public final void LJIILL(VSCameraInfo vSCameraInfo, Map map) {
        String str;
        CameraPaidInfo cameraPaidInfo;
        PaidLiveCamBaseInfo paidLiveCamBaseInfo;
        String str2;
        if (vSCameraInfo != null && map != null) {
            if (vSCameraInfo.isPaidCamera()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            map.put("is_paid_machine", str);
            String str3 = vSCameraInfo.title;
            if (str3 == null) {
                str3 = "";
            }
            map.put("vs_machine_title", str3);
            if (vSCameraInfo.isPaidCamera()) {
                if (vSCameraInfo.viewRight()) {
                    str2 = "regular";
                } else {
                    str2 = "try";
                }
                map.put("watch_paidlive_status", str2);
            }
            IMainVSCameraInfo iMainVSCameraInfo = (IMainVSCameraInfo) vSCameraInfo.castToOrNull(IMainVSCameraInfo.class);
            if (iMainVSCameraInfo != null && (cameraPaidInfo = iMainVSCameraInfo.getCameraPaidInfo()) != null && (paidLiveCamBaseInfo = cameraPaidInfo.e) != null) {
                map.put("pay_num", String.valueOf(paidLiveCamBaseInfo.d));
            }
        }
    }

    @Override // X.C07P7
    public final long LJIJJLI(long j, DataCenter dataCenter) {
        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
        Room value;
        ITicketData ticketSession;
        EpisodeExtraInfo episodeComponentData;
        List<VSCameraInfo> list;
        IMainVSCameraInfo iMainVSCameraInfo;
        CameraPaidInfo cameraPaidInfo;
        PaidLiveCamBaseInfo paidLiveCamBaseInfo;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        Object obj = null;
        if (roomContextLIZLLL == null || (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(new C1640506Ns(roomContextLIZLLL))) == null || (value = interfaceC1162204ZtLIZIZ.getValue()) == null) {
            return 0L;
        }
        if (j == 0 || ((episodeComponentData = value.getEpisodeComponentData()) != null && j == episodeComponentData.defaultCameraId)) {
            PaidLiveData paidLiveData = value.paidLiveData;
            if (paidLiveData == null || (ticketSession = paidLiveData.getTicketSession()) == null) {
                return 0L;
            }
            return ticketSession.getTicketId();
        }
        EpisodeExtraInfo episodeComponentData2 = value.getEpisodeComponentData();
        if (episodeComponentData2 == null || (list = episodeComponentData2.cameraInfos) == null) {
            return 0L;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((VSCameraInfo) next).cameraId == j) {
                obj = next;
                break;
            }
        }
        FlexModelBase flexModelBase = (FlexModelBase) obj;
        if (flexModelBase == null || (iMainVSCameraInfo = (IMainVSCameraInfo) flexModelBase.castToOrNull(IMainVSCameraInfo.class)) == null || (cameraPaidInfo = iMainVSCameraInfo.getCameraPaidInfo()) == null || (paidLiveCamBaseInfo = cameraPaidInfo.e) == null) {
            return 0L;
        }
        return paidLiveCamBaseInfo.c;
    }

    @Override // X.C07P7
    public final boolean LJIL(PaidLiveData paidLiveData, String str) {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needRefreshPaidStream for room=");
        sb.append(str);
        sb.append(", ");
        if (paidLiveData != null) {
            string = paidLiveData.toString();
        } else {
            string = null;
        }
        sb.append(string);
        ALogger.i("PaidLiveTraceMonitorPaidRefreshStreamAbility", StringBuilderCache.release(sb));
        if (paidLiveData == null || paidLiveData.getPaidType() == 0) {
            return false;
        }
        Long lNeedRefreshStream = paidLiveData.needRefreshStream();
        if ((lNeedRefreshStream == null || lNeedRefreshStream.longValue() != 1) && !C1912807Ul.LIZ.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIII(long r13, com.bytedance.android.livesdkapi.depend.model.live.IRoom r15) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.paidlive.NewPaidLiveUtils.LJJIII(long, com.bytedance.android.livesdkapi.depend.model.live.IRoom):boolean");
    }

    public static long LJJI(Long l, Long l2, Long l3) {
        long jLongValue;
        long jLIZIZ;
        HashMap<String, Number> mapLIZ = LivePluginProperties.LIVE_PAY_PERFORM_WATCH_DURATION.LIZ();
        Intrinsics.checkNotNullExpressionValue(mapLIZ, "getValue(...)");
        HashMap<String, Number> map = mapLIZ;
        String strValueOf = String.valueOf(l);
        Number number = map.get(strValueOf);
        if (number == null) {
            number = 0;
            map.put(strValueOf, number);
        }
        long jLongValue2 = number.longValue();
        if (l2 != null) {
            jLongValue = l2.longValue();
        } else {
            jLongValue = 0;
        }
        long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(jLongValue2, jLongValue);
        if (l3 != null && l3.longValue() > 0) {
            jLIZIZ = l3.longValue();
        } else {
            jLIZIZ = LIVE_PAID_LIVE_TEMP_WATCH_CONFIG.INSTANCE.getValue().LIZIZ();
        }
        return jLIZIZ - jCoerceAtLeast;
    }

    public final String LJJII(DataCenter dataCenter, boolean z, boolean z2) {
        if (LJIIL(dataCenter)) {
            if (z) {
                if (z2) {
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a32a);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                    return strLJJIII;
                }
                String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a32c);
                Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                return strLJJIII2;
            }
            if (z2) {
                String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11a339);
                Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
                return strLJJIII3;
            }
            if (!z && !z2) {
                String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f11a33b);
                Intrinsics.checkNotNullExpressionValue(strLJJIII4, "getString(...)");
                return strLJJIII4;
            }
            String strLJJIII5 = C1621630sBy.LJJIII(R.string.__res_0x7f11a33b);
            Intrinsics.checkNotNullExpressionValue(strLJJIII5, "getString(...)");
            return strLJJIII5;
        }
        if (z) {
            if (z2) {
                String strLJJIII6 = C1621630sBy.LJJIII(R.string.__res_0x7f11a329);
                Intrinsics.checkNotNullExpressionValue(strLJJIII6, "getString(...)");
                return strLJJIII6;
            }
            String strLJJIII7 = C1621630sBy.LJJIII(R.string.__res_0x7f11a32b);
            Intrinsics.checkNotNullExpressionValue(strLJJIII7, "getString(...)");
            return strLJJIII7;
        }
        if (z2) {
            String strLJJIII8 = C1621630sBy.LJJIII(R.string.__res_0x7f11a338);
            Intrinsics.checkNotNullExpressionValue(strLJJIII8, "getString(...)");
            return strLJJIII8;
        }
        if (!z && !z2) {
            String strLJJIII9 = C1621630sBy.LJJIII(R.string.__res_0x7f11a33a);
            Intrinsics.checkNotNullExpressionValue(strLJJIII9, "getString(...)");
            return strLJJIII9;
        }
        String strLJJIII10 = C1621630sBy.LJJIII(R.string.__res_0x7f11a33a);
        Intrinsics.checkNotNullExpressionValue(strLJJIII10, "getString(...)");
        return strLJJIII10;
    }

    @Override // X.C07P7
    public final void LIZIZ(ILivePlayerClient iLivePlayerClient, String str, NextLiveData<Boolean> nextLiveData, Map<String, String> map, DataCenter dataCenter) {
        String strName;
        String strName2;
        InterfaceC1910407Tn interfaceC1910407Tn;
        PaidSceneEnum sceneEnum;
        InterfaceC1910407Tn interfaceC1910407Tn2;
        PaidSceneViewEntry paidSceneViewEntryPv0;
        if (str != null) {
            if (iLivePlayerClient != null) {
                iLivePlayerClient.switchStreamData(str);
            }
            if (nextLiveData != null) {
                nextLiveData.setValue(Boolean.TRUE);
            }
            C929640aBr c929640aBr = C929640aBr.LIZIZ;
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("stream_data", str));
            Map.Entry entryLIZIZ = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(dataCenter).Bg());
            if (entryLIZIZ != null && (interfaceC1910407Tn2 = (InterfaceC1910407Tn) entryLIZIZ.getValue()) != null && (paidSceneViewEntryPv0 = interfaceC1910407Tn2.Pv0()) != null) {
                strName = paidSceneViewEntryPv0.name();
            } else {
                strName = null;
            }
            Map.Entry entryLIZIZ2 = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(dataCenter).Bg());
            if (entryLIZIZ2 != null && (interfaceC1910407Tn = (InterfaceC1910407Tn) entryLIZIZ2.getValue()) != null && (sceneEnum = interfaceC1910407Tn.getSceneEnum()) != null) {
                strName2 = sceneEnum.name();
            } else {
                strName2 = null;
            }
            IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_REFRESH_SWITCH_STREAM_DATA, null, mapMutableMapOf, strName, strName2, 2, null);
            Map<String, String> mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("refresh_action", "switch_stream_data"));
            if (map != null) {
                mapMutableMapOf2.putAll(map);
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_paidlive_switch_stream_data", mapMutableMapOf2, C274780Aj3.class, Room.class);
            C07U5 c07u5Rg = C07NN.LIZLLL(dataCenter).rg(PaidSceneEnum.PAID_ROOM);
            if (c07u5Rg != null) {
                c07u5Rg.s = new Pair<>("switch_stream_data", Long.valueOf(System.currentTimeMillis()));
            }
        }
    }

    @Override // X.C07P7
    public final boolean LJIJI(Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7) {
        long jLJJI;
        long jLongValue;
        String strName;
        long jLongValue2;
        InterfaceC1910407Tn interfaceC1910407Tn;
        PaidSceneEnum sceneEnum;
        InterfaceC1910407Tn interfaceC1910407Tn2;
        PaidSceneViewEntry paidSceneViewEntryPv0;
        if (l5 != null) {
            jLJJI = l5.longValue();
        } else {
            jLJJI = LJJI(l3, l4, l7);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("paidStreamUrlValid: start check for ticketId-");
        sb.append(l3);
        sb.append(", needRefresh is ");
        sb.append(l);
        sb.append(", keepAliveTime is ");
        sb.append(l2);
        sb.append(", serverDuration is ");
        sb.append(l4);
        sb.append(", remainTempWatchTime is ");
        sb.append(l5);
        ALogger.i("PaidLiveTraceMonitorPaidRefreshStreamAbility", StringBuilderCache.release(sb));
        C929640aBr c929640aBr = C929640aBr.LIZIZ;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ticket_id", String.valueOf(l3)), TuplesKt.to("need_refresh", String.valueOf(l)), TuplesKt.to("keepalivetime", String.valueOf(l2)), TuplesKt.to("server_duration", String.valueOf(l4)), TuplesKt.to("remain_temp_watch_time", String.valueOf(jLJJI)));
        long jLongValue3 = 0;
        if (l6 != null) {
            jLongValue = l6.longValue();
        } else {
            jLongValue = 0;
        }
        String strName2 = null;
        Map.Entry entryLIZIZ = KotlinUtilsKt.LIZIZ(C07NN.LIZ(jLongValue, null).Bg());
        if (entryLIZIZ != null && (interfaceC1910407Tn2 = (InterfaceC1910407Tn) entryLIZIZ.getValue()) != null && (paidSceneViewEntryPv0 = interfaceC1910407Tn2.Pv0()) != null) {
            strName = paidSceneViewEntryPv0.name();
        } else {
            strName = null;
        }
        if (l6 != null) {
            jLongValue2 = l6.longValue();
        } else {
            jLongValue2 = 0;
        }
        Map.Entry entryLIZIZ2 = KotlinUtilsKt.LIZIZ(C07NN.LIZ(jLongValue2, null).Bg());
        if (entryLIZIZ2 != null && (interfaceC1910407Tn = (InterfaceC1910407Tn) entryLIZIZ2.getValue()) != null && (sceneEnum = interfaceC1910407Tn.getSceneEnum()) != null) {
            strName2 = sceneEnum.name();
        }
        IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_REFRESH_CHECK_STREAM_VALID, null, mapMutableMapOf, strName, strName2, 2, null);
        if (l != null && l.longValue() == 1 && l2 != null && l2.longValue() > 0 && jLJJI > 0) {
            long jCurrentTimeMillis = (LiveNtpUtil.currentTimeMillis() / LIZJ) + jLJJI;
            if (l2 != null) {
                jLongValue3 = l2.longValue();
            }
            if (jCurrentTimeMillis > jLongValue3) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("paidStreamUrlValid: not valid for ticketId-");
                sb2.append(l3);
                sb2.append(", tempWatchEndTs is ");
                sb2.append(jCurrentTimeMillis);
                sb2.append(", keepAliveTime is ");
                sb2.append(l2);
                sb2.append(", remainDuration is ");
                sb2.append(jLJJI);
                ALogger.i("PaidLiveTraceMonitorPaidRefreshStreamAbility", StringBuilderCache.release(sb2));
                return false;
            }
        }
        return true;
    }
}
