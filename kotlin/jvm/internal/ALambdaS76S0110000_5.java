package kotlin.jvm.internal;

import X.C0A68;
import X.C0AT3;
import X.C0C62;
import X.C0PQL;
import X.C0PS0;
import X.C0PV9;
import X.C0PWP;
import X.C0PWW;
import X.C12M5;
import X.C2578009wl;
import X.C2585809y1;
import X.C268680AYd;
import X.C269180Aa1;
import X.C269190Aa2;
import X.C269880Ab9;
import X.C307640Bux;
import X.C309360Bxj;
import X.C313420CAf;
import X.C650040PUx;
import X.C650330PWa;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC269870Ab8;
import X.InterfaceC271070Ad4;
import X.InterfaceC309910Byc;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.model.api.GetOrderedSongListResponse;
import com.bytedance.android.live.ktv.common.model.api.MultiChorusSongListItem;
import com.bytedance.android.live.ktv.common.model.api.MultiChorusUserBase;
import com.bytedance.android.live.ktv.common.model.api.WantSingSongListItem;
import com.bytedance.android.live.ktv.common.model.api.WantToSingSongListResponse;
import com.bytedance.android.live.ktv.common.music.download.KtvMusicManager;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.multilink.ktv.SongUniqueInfo;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.viewmodel.KtvComponentOrderSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.KtvComponentSetting;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.video.VideoChorusEntranceView;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MultiChorusSongItem;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.livesdk.message.model.RealTimeChorusInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes51.dex */
public class ALambdaS76S0110000_5 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS76S0110000_5 aLambdaS76S0110000_5, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        ((VideoChorusEntranceView) aLambdaS76S0110000_5.l0).setVideoChorusEnabled(((C2585809y1) c12m5.LIZJ).b);
        C650330PWa.n.getClass();
        MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ != null) {
            C307640Bux.LIZIZ(mutableLiveDataLIZIZ, new ALambdaS889S0100000_5(c12m5, (C12M5<KtvComponentSetting>) 207));
        }
        if (!((C2585809y1) c12m5.LIZJ).b) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null) {
                interfaceC309910BycLIZ.finishVideoTalk("stop_normally");
            }
        }
        C0PQL.LJ(0, null, "success", aLambdaS76S0110000_5.z1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS76S0110000_5 aLambdaS76S0110000_5, Object obj) {
        Map map;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<Long> mutableLiveData;
        List arrayList;
        IImageModel avatar;
        C12M5 response = (C12M5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ((KtvComponentOrderSongViewModel) aLambdaS76S0110000_5.l0).f6689X.LIZ = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("want_to_sing_song_list, success, size=");
        sb.append(((WantToSingSongListResponse) response.LIZJ).b.size());
        sb.append(" logId=");
        sb.append(response.logId);
        C0A68.LIZ("BaseOrderSongViewModel", StringBuilderCache.release(sb));
        MultiChorusSongListItem multiChorusSongListItem = ((WantToSingSongListResponse) response.LIZJ).getMultiChorusSongListItem();
        if (multiChorusSongListItem == null || (map = C2578009wl.LJFF(multiChorusSongListItem.b)) == null) {
            map = new HashMap();
        }
        for (WantSingSongListItem wantSingSongListItem : ((WantToSingSongListResponse) response.LIZJ).b) {
            MultiChorusSongItem multiChorusSongItem = wantSingSongListItem.getMultiChorusSongItem();
            if (multiChorusSongItem == null || (arrayList = C2578009wl.LJ(multiChorusSongItem.c)) == null) {
                arrayList = new ArrayList();
            }
            for (Object obj2 : arrayList) {
                MultiChorusUserBase multiChorusUserBase = (MultiChorusUserBase) map.get(obj2);
                if (multiChorusUserBase != null && (avatar = multiChorusUserBase.getAvatar()) != null) {
                    wantSingSongListItem.getChorusUserAvatarMap().put(obj2, avatar);
                }
            }
        }
        C0AT3 c0at3 = ((KtvComponentOrderSongViewModel) aLambdaS76S0110000_5.l0).f6689X;
        boolean z = aLambdaS76S0110000_5.z1;
        String nextCursor = ((WantToSingSongListResponse) response.LIZJ).getNextCursor();
        c0at3.getClass();
        Intrinsics.checkNotNullParameter(nextCursor, "<set-?>");
        c0at3.LIZIZ = nextCursor;
        c0at3.LIZJ.setValue(((WantToSingSongListResponse) response.LIZJ).b);
        c0at3.LJ = z;
        c0at3.LJFF = ((WantToSingSongListResponse) response.LIZJ).getHasMore();
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (mutableLiveData = value.g) != null) {
            mutableLiveData.setValue(Long.valueOf(((WantToSingSongListResponse) response.LIZJ).getTotalCount()));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS76S0110000_5 aLambdaS76S0110000_5, Object obj) {
        String strLJIJJ;
        InterfaceC269870Ab8 interfaceC269870Ab8;
        String idString;
        InteractiveSongUserInfo interactiveSongUserInfo;
        C0PS0 c0ps0;
        long kSongUid;
        InteractiveSongUserInfo interactiveSongUserInfo2;
        KtvMusic music;
        Object next;
        String strLIZIZ;
        String strLJIIIZ;
        MusicPanel musicPanel;
        boolean joined;
        List uids;
        HashMap map;
        RealTimeChorusInfo realTimeChorusInfoLJJIII;
        OrderInfo orderInfoLJJ;
        InteractiveSongUserInfo interactiveSongUserInfo3;
        String idString2;
        OrderInfo orderInfoLJJ2;
        InteractiveSongUserInfo interactiveSongUserInfo4;
        String idString3;
        MultiChorusSongItem multiChorusSongItem;
        MultiChorusSongItem multiChorusSongItem2;
        List<String> mutableList;
        List listLJ;
        List listLJ2;
        C12M5 response = (C12M5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        BaseOrderSongViewModel baseOrderSongViewModel = (BaseOrderSongViewModel) aLambdaS76S0110000_5.l0;
        baseOrderSongViewModel.o = false;
        GetOrderedSongListResponse getOrderedSongListResponse = (GetOrderedSongListResponse) response.LIZJ;
        C269180Aa1 c269180Aa1 = baseOrderSongViewModel.n;
        getOrderedSongListResponse.getWantSingCount();
        c269180Aa1.getClass();
        ((BaseOrderSongViewModel) aLambdaS76S0110000_5.l0).n.LIZ = getOrderedSongListResponse.getWantSingSongThreshold();
        BaseOrderSongViewModel baseOrderSongViewModel2 = (BaseOrderSongViewModel) aLambdaS76S0110000_5.l0;
        List<GetOrderedSongListResponse.ListInfo> listIfs = getOrderedSongListResponse.getListIfs();
        MultiChorusSongListItem userInfoBase = getOrderedSongListResponse.getUserInfoBase();
        baseOrderSongViewModel2.getClass();
        ArrayList arrayList = new ArrayList();
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        Iterator<T> it = listIfs.iterator();
        while (true) {
            String str = "";
            if (!it.hasNext()) {
                break;
            }
            GetOrderedSongListResponse.ListInfo listInfo = (GetOrderedSongListResponse.ListInfo) it.next();
            if (listInfo.getMusic() != null) {
                Iterator it2 = ((ArrayList) baseOrderSongViewModel2.w).iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        KtvMusic music2 = listInfo.getMusic();
                        Intrinsics.checkNotNull(music2);
                        if (KtvUtilsKt.LJIJJLI(music2, ((MusicPanel) next).getMusic())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                MusicPanel musicPanel2 = (MusicPanel) next;
                if (musicPanel2 != null) {
                    KtvMusic music3 = musicPanel2.getMusic();
                    KtvMusic music4 = listInfo.getMusic();
                    Intrinsics.checkNotNull(music4);
                    music3.LJJJJLL(music4.LJJ());
                    KtvMusic.Companion companion = KtvMusic.I;
                    KtvMusic music5 = musicPanel2.getMusic();
                    KtvMusic music6 = listInfo.getMusic();
                    Intrinsics.checkNotNull(music6);
                    companion.mergeExtraInfo(music5, music6);
                    musicPanel2.setSelfSeeing(listInfo.isSelfSeeing());
                    KtvMusic music7 = musicPanel2.getMusic();
                    KtvMusic music8 = listInfo.getMusic();
                    Intrinsics.checkNotNull(music8);
                    music7.LJJJJZI(music8.LJJIIJZLJL());
                    String strLJIJJLI = musicPanel2.getMusic().LJIJJLI();
                    if (strLJIJJLI == null || strLJIJJLI.length() == 0) {
                        KtvMusic music9 = listInfo.getMusic();
                        Intrinsics.checkNotNull(music9);
                        String strLJIJJLI2 = music9.LJIJJLI();
                        if (strLJIJJLI2 != null && strLJIJJLI2.length() != 0) {
                            KtvMusic music10 = musicPanel2.getMusic();
                            KtvMusic music11 = listInfo.getMusic();
                            Intrinsics.checkNotNull(music11);
                            music10.LJJJJLI(music11.LJIJJLI());
                        }
                    }
                    KtvMusic music12 = musicPanel2.getMusic();
                    KtvMusic music13 = listInfo.getMusic();
                    Intrinsics.checkNotNull(music13);
                    music12.LJJIJLIJ(music13.LIZIZ());
                    KtvMusic music14 = musicPanel2.getMusic();
                    KtvMusic music15 = listInfo.getMusic();
                    Intrinsics.checkNotNull(music15);
                    music14.LJJJLIIL(music15.LJJIIZ());
                    KtvMusic music16 = listInfo.getMusic();
                    Intrinsics.checkNotNull(music16);
                    musicPanel2.setFromRequestType(baseOrderSongViewModel2.dl1(music16.LIZIZ()));
                    musicPanel2.setState(4);
                    musicPanel = musicPanel2;
                } else {
                    KtvMusic music17 = listInfo.getMusic();
                    Intrinsics.checkNotNull(music17);
                    KtvMusic music18 = listInfo.getMusic();
                    if (music18 != null) {
                        strLIZIZ = music18.LIZIZ();
                    } else {
                        strLIZIZ = null;
                    }
                    String strDl1 = baseOrderSongViewModel2.dl1(strLIZIZ);
                    boolean zIsSelfSeeing = listInfo.isSelfSeeing();
                    MusicPanel.MusicPanelSource musicPanelSource = MusicPanel.MusicPanelSource.KTV;
                    C0C62 c0c62LJFF = C309360Bxj.LJFF();
                    if (c0c62LJFF != null) {
                        strLJIIIZ = c0c62LJFF.LJIIIZ();
                    } else {
                        strLJIIIZ = null;
                    }
                    musicPanel = new MusicPanel(music17, 4, strDl1, zIsSelfSeeing, musicPanelSource, strLJIIIZ, null, 536870788);
                }
                KtvMusic music19 = listInfo.getMusic();
                if (music19 != null && (orderInfoLJJ2 = music19.LJJ()) != null && (interactiveSongUserInfo4 = orderInfoLJJ2.topUser) != null && (idString3 = interactiveSongUserInfo4.getIdString()) != null && (((multiChorusSongItem = listInfo.getMultiChorusSongItem()) == null || (listLJ2 = C2578009wl.LJ(multiChorusSongItem.c)) == null || !listLJ2.contains(idString3)) && (multiChorusSongItem2 = listInfo.getMultiChorusSongItem()) != null)) {
                    MultiChorusSongItem multiChorusSongItem3 = listInfo.getMultiChorusSongItem();
                    if (multiChorusSongItem3 != null && (listLJ = C2578009wl.LJ(multiChorusSongItem3.c)) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLJ)) != null) {
                        mutableList.add(idString3);
                    } else {
                        mutableList = null;
                    }
                    multiChorusSongItem2.LIZ(mutableList);
                }
                MultiChorusSongItem multiChorusSongItem4 = listInfo.getMultiChorusSongItem();
                if (multiChorusSongItem4 != null) {
                    joined = multiChorusSongItem4.getJoined();
                } else {
                    joined = false;
                }
                musicPanel.setMultiChorusJoined(joined);
                MultiChorusSongItem multiChorusSongItem5 = listInfo.getMultiChorusSongItem();
                if (multiChorusSongItem5 == null || (uids = C2578009wl.LJ(multiChorusSongItem5.c)) == null) {
                    uids = CollectionsKt__CollectionsKt.emptyList();
                }
                KtvMusic music20 = listInfo.getMusic();
                if (music20 != null && (orderInfoLJJ = music20.LJJ()) != null && (interactiveSongUserInfo3 = orderInfoLJJ.topUser) != null && (idString2 = interactiveSongUserInfo3.getIdString()) != null) {
                    str = idString2;
                }
                Intrinsics.checkNotNullParameter(uids, "uids");
                if (userInfoBase == null) {
                    map = new HashMap();
                } else {
                    map = new HashMap();
                    Map mapLJFF = C2578009wl.LJFF(userInfoBase.b);
                    for (Object obj2 : uids) {
                        if (!Intrinsics.areEqual(obj2, currentUserIdStr) && !Intrinsics.areEqual(obj2, str) && mapLJFF != null && mapLJFF.containsKey(obj2)) {
                            Object obj3 = mapLJFF.get(obj2);
                            Intrinsics.checkNotNull(obj3);
                            if (((MultiChorusUserBase) obj3).getAvatar() != null) {
                                Object obj4 = mapLJFF.get(obj2);
                                Intrinsics.checkNotNull(obj4);
                                IImageModel avatar = ((MultiChorusUserBase) obj4).getAvatar();
                                Intrinsics.checkNotNull(avatar);
                                map.put(obj2, avatar);
                            }
                        }
                    }
                    if (uids.contains(currentUserIdStr) && mapLJFF != null && mapLJFF.containsKey(currentUserIdStr)) {
                        Object obj5 = mapLJFF.get(currentUserIdStr);
                        Intrinsics.checkNotNull(obj5);
                        if (((MultiChorusUserBase) obj5).getAvatar() != null) {
                            Object obj6 = mapLJFF.get(currentUserIdStr);
                            Intrinsics.checkNotNull(obj6);
                            IImageModel avatar2 = ((MultiChorusUserBase) obj6).getAvatar();
                            Intrinsics.checkNotNull(avatar2);
                            map.put(currentUserIdStr, avatar2);
                        }
                    }
                    if (uids.contains(str) && mapLJFF != null && mapLJFF.containsKey(str)) {
                        Object obj7 = mapLJFF.get(str);
                        Intrinsics.checkNotNull(obj7);
                        if (((MultiChorusUserBase) obj7).getAvatar() != null) {
                            Object obj8 = mapLJFF.get(str);
                            Intrinsics.checkNotNull(obj8);
                            IImageModel avatar3 = ((MultiChorusUserBase) obj8).getAvatar();
                            Intrinsics.checkNotNull(avatar3);
                            map.put(str, avatar3);
                        }
                    }
                }
                musicPanel.setMultiCHorusInfo("BaseOrderSongViewModel", map);
                KtvMusic music21 = listInfo.getMusic();
                if (music21 != null) {
                    realTimeChorusInfoLJJIII = music21.LJJIII();
                } else {
                    realTimeChorusInfoLJJIII = null;
                }
                musicPanel.setRealTimeChorusInfo(realTimeChorusInfoLJJIII);
                BaseOrderSongViewModel.gl1(musicPanel);
                baseOrderSongViewModel2.Yk1(musicPanel);
                arrayList.add(musicPanel);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getOrderedSongList success and refresh selected music,size:");
        sb.append(arrayList.size());
        sb.append((char) 65292);
        MusicPanel musicPanel3 = (MusicPanel) CollectionsKt___CollectionsKt.lastOrNull((List) arrayList);
        if (musicPanel3 != null && (music = musicPanel3.getMusic()) != null) {
            strLJIJJ = music.LJIJJ();
        } else {
            strLJIJJ = null;
        }
        sb.append(strLJIJJ);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ2 = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(BaseOrderSongViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ2, StringBuilderCache.release(sb2));
        final BaseOrderSongViewModel baseOrderSongViewModel3 = (BaseOrderSongViewModel) aLambdaS76S0110000_5.l0;
        baseOrderSongViewModel3.getClass();
        int i = KtvOrderSongThemeManager.LIZ;
        InterfaceC269870Ab8 interfaceC269870Ab82 = C269880Ab9.LIZ;
        if ((interfaceC269870Ab82 == null || !interfaceC269870Ab82.LIZJ()) && (interfaceC269870Ab8 = C269880Ab9.LIZ) != null && interfaceC269870Ab8.LJIIJJI()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            int i2 = 0;
            while (it3.hasNext()) {
                MusicPanel musicPanel4 = (MusicPanel) it3.next();
                String currentUserIdStr2 = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                currentUserIdStr2.toString();
                if (baseOrderSongViewModel3.isAnchor() && i2 < 5 && Intrinsics.areEqual(musicPanel4.getTopUserIdString(), currentUserIdStr2)) {
                    KtvMusicManager ktvMusicManager = KtvMusicManager.LIZ;
                    if (!KtvUtilsKt.LJIIL(musicPanel4) && !KtvMusicManager.LJII(musicPanel4)) {
                        arrayList2.add(musicPanel4);
                    }
                    i2++;
                }
            }
            if (!arrayList2.isEmpty()) {
                KtvMusicManager ktvMusicManager2 = KtvMusicManager.LIZ;
                InterfaceC271070Ad4 interfaceC271070Ad4 = new InterfaceC271070Ad4() { // from class: X.0Aa3
                    @Override // X.InterfaceC271070Ad4
                    public final void LIZJ(int i3, MusicPanel musicPanel5) {
                    }

                    @Override // X.InterfaceC271070Ad4
                    public final void LIZIZ(MusicPanel musicPanel5, String str2, String str3) {
                        ALogger.i("BaseOrderSongViewModel", "handleDownloadMusicList download onSuccessed.");
                        if (musicPanel5 == null) {
                            return;
                        }
                        baseOrderSongViewModel3.il1(musicPanel5);
                    }

                    @Override // X.InterfaceC271070Ad4
                    public final void LIZ(MusicPanel musicPanel5, int i3, String str2) {
                        ALogger.i("BaseOrderSongViewModel", "handleDownloadMusicList download onFailed.");
                        if (musicPanel5 == null) {
                            return;
                        }
                        String fromRequestType = musicPanel5.getFromRequestType();
                        if (fromRequestType == null) {
                            fromRequestType = "hot";
                        }
                        String ownerUserIdString = baseOrderSongViewModel3.getRoom().getOwnerUserIdString();
                        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
                        long id = baseOrderSongViewModel3.getRoom().getId();
                        String songId = String.valueOf(musicPanel5.getMusic().LJIILIIL());
                        String strLJIJJ2 = musicPanel5.getMusic().LJIJJ();
                        if (strLJIJJ2 == null) {
                            strLJIJJ2 = "";
                        }
                        Intrinsics.checkNotNullParameter(songId, "songId");
                        HashMap map2 = new HashMap(2);
                        KtvLoggerHelper.LJJII(map2);
                        map2.put("user_type", KtvLoggerHelper.LJJIJIIJIL());
                        map2.put("live_type", KtvLoggerHelper.LJJIIZI());
                        map2.put("anchor_id", ownerUserIdString);
                        map2.put("room_id", String.valueOf(id));
                        map2.put("play_mode", "music");
                        map2.put("song_id", songId);
                        map2.put("song_name", strLJIJJ2);
                        map2.put("from_request_type", fromRequestType);
                        map2.put("is_play_all", ProfileManager.VERSION);
                        MiddlewareLiveLogger.inst().sendLog("livesdk_ksong_request_song_failed", map2, IRoom.class);
                    }
                };
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    KtvMusicManager.LJ(KtvMusicManager.LIZ, (MusicPanel) it4.next(), interfaceC271070Ad4, false, null, false, 24);
                }
            }
        }
        ((BaseOrderSongViewModel) aLambdaS76S0110000_5.l0).ol1(arrayList);
        KtvContext.L1.getClass();
        C0PWP.LJI().rl1().LIZ(new Object());
        if (KtvSettingHelper.LJI()) {
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                MusicPanel musicPanel5 = (MusicPanel) it5.next();
                SongUniqueInfo songUniqueInfo = new SongUniqueInfo();
                songUniqueInfo.setSongId(musicPanel5.getMusicId());
                songUniqueInfo.setSongType(musicPanel5.getMusic().LJJIIJZLJL());
                songUniqueInfo.setPublic(!musicPanel5.isSelfSeeing());
                String topUserIdString = musicPanel5.getTopUserIdString();
                if (topUserIdString == null) {
                    topUserIdString = "";
                }
                songUniqueInfo.setUserId(topUserIdString);
                OrderInfo orderInfoLJJ3 = musicPanel5.getMusic().LJJ();
                if (orderInfoLJJ3 != null && (interactiveSongUserInfo2 = orderInfoLJJ3.topUser) != null) {
                    kSongUid = interactiveSongUserInfo2.getKSongUid();
                } else {
                    kSongUid = 0;
                }
                songUniqueInfo.setKSongUid(kSongUid);
                arrayList3.add(songUniqueInfo);
            }
            List<SongUniqueInfo> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3);
            C0PS0 c0ps02 = ((BaseOrderSongViewModel) aLambdaS76S0110000_5.l0).c;
            if (c0ps02 != null) {
                c0ps02.ol1(mutableList2);
            }
            C0PV9.LIZ.getClass();
            if (!C0PV9.LJIIIIZZ() && (c0ps0 = ((BaseOrderSongViewModel) aLambdaS76S0110000_5.l0).c) != null) {
                ArrayList arrayList4 = new ArrayList();
                Iterator it6 = arrayList.iterator();
                while (it6.hasNext()) {
                    Object next2 = it6.next();
                    if (!((MusicPanel) next2).isSelfSeeing()) {
                        arrayList4.add(next2);
                    }
                }
                c0ps0.nl1(CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.take(arrayList4, 2)));
            }
        }
        ((ArrayList) ((BaseOrderSongViewModel) aLambdaS76S0110000_5.l0).w).clear();
        List<MusicPanel> list = ((BaseOrderSongViewModel) aLambdaS76S0110000_5.l0).w;
        ArrayList arrayList5 = new ArrayList();
        Iterator it7 = arrayList.iterator();
        while (it7.hasNext()) {
            Object next3 = it7.next();
            OrderInfo orderInfo = ((MusicPanel) next3).getOrderInfo();
            if (orderInfo != null && (interactiveSongUserInfo = orderInfo.topUser) != null) {
                idString = interactiveSongUserInfo.getIdString();
            } else {
                idString = null;
            }
            String currentUserIdStr3 = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            currentUserIdStr3.toString();
            if (Intrinsics.areEqual(idString, currentUserIdStr3)) {
                arrayList5.add(next3);
            }
        }
        ((ArrayList) list).addAll(arrayList5);
        if (aLambdaS76S0110000_5.z1 && !((BaseOrderSongViewModel) aLambdaS76S0110000_5.l0).isAnchor()) {
            C650040PUx.o.getClass();
            C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
            if (c650040PUxLIZ != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ktvRoomEnterGetOrderSongSuccess:");
                sb3.append(true);
                sb3.append("---");
                sb3.append(c650040PUxLIZ);
                ALogger.i("checkKtvRoomContext", StringBuilderCache.release(sb3));
                ((InterfaceC1162304Zu) c650040PUxLIZ.n.LIZ(c650040PUxLIZ, C650040PUx.p[12])).setValue(Boolean.TRUE);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0110000_5(KtvComponentOrderSongViewModel ktvComponentOrderSongViewModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvComponentOrderSongViewModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0110000_5(BaseOrderSongViewModel baseOrderSongViewModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseOrderSongViewModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0110000_5(VideoChorusEntranceView videoChorusEntranceView, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoChorusEntranceView;
        this.z1 = z;
    }
}
