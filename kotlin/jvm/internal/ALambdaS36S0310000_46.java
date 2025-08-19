package kotlin.jvm.internal;

import X.AbstractC2194381Anh;
import X.C1098904Bk;
import X.C1900440zRf;
import X.C19DZ;
import X.C2188301Adt;
import X.C2189041Af5;
import X.C2189241AfP;
import X.C2194201AnP;
import X.C2194521Anv;
import X.C2194541Anx;
import X.C2194581Ao1;
import X.C2198091Atg;
import X.InterfaceC21314718Ms;
import X.InterfaceC2199311Ave;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.BannerListResponse;
import com.ss.android.ugc.aweme.apibean.BannerStruct;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.dsp.DspBaseHelper;
import com.ss.android.ugc.aweme.dsp.anchor.FeedMusicPlaylistDetailFragmentViewModel;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.SongListPlaylist;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailResponse;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistHeadBeanWrapper;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMedia;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.music.MergedOriginMusicListNewStyleFragment;
import com.ss.android.ugc.aweme.music.luna.LunaOriginMusicListFragment;
import com.ss.android.ugc.aweme.music.luna.LunaOriginalMusicModel;
import com.ss.android.ugc.aweme.music.plugin.IDspPluginGlueService;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KClass;
import org.json.JSONException;

/* loaded from: classes42.dex */
public class ALambdaS36S0310000_46 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS36S0310000_46 aLambdaS36S0310000_46, Object obj) {
        ((LunaOriginalMusicModel) aLambdaS36S0310000_46.l2).LJIJJ(((NetMedia) aLambdaS36S0310000_46.l1).getId(), aLambdaS36S0310000_46.z3);
        ((Function1) aLambdaS36S0310000_46.l0).invoke(Boolean.valueOf(Intrinsics.areEqual((Boolean) obj, Boolean.TRUE)));
        ((IDspPluginGlueService) ServiceManagerExt.getOrDefault((KClass<C2194201AnP>) Reflection.getOrCreateKotlinClass(IDspPluginGlueService.class), C2194201AnP.LIZ)).LIZ(((NetMedia) aLambdaS36S0310000_46.l1).getId());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS36S0310000_46 aLambdaS36S0310000_46, Object obj) {
        FragmentActivity activity;
        LunaOriginalMusicModel model;
        List<Track> items;
        Object next;
        LunaOriginalMusicModel model2;
        int i = 1;
        if (((Boolean) obj).booleanValue()) {
            ((Track) aLambdaS36S0310000_46.l1).setCollected(aLambdaS36S0310000_46.z3);
            BaseListPresenter<LunaOriginalMusicModel> baseListPresenter = ((MergedOriginMusicListNewStyleFragment) aLambdaS36S0310000_46.l2).Z;
            if (baseListPresenter != null && (model2 = baseListPresenter.getModel()) != null) {
                model2.LJIIZILJ(((Track) aLambdaS36S0310000_46.l1).getId(), aLambdaS36S0310000_46.z3);
            }
            final MergedOriginMusicListNewStyleFragment mergedOriginMusicListNewStyleFragment = (MergedOriginMusicListNewStyleFragment) aLambdaS36S0310000_46.l2;
            boolean z = aLambdaS36S0310000_46.z3;
            Track track = (Track) aLambdaS36S0310000_46.l1;
            BaseListPresenter<LunaOriginalMusicModel> baseListPresenter2 = mergedOriginMusicListNewStyleFragment.Z;
            if (baseListPresenter2 != null && (model = baseListPresenter2.getModel()) != null && (items = model.getItems()) != null) {
                Iterator<T> it = items.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((Track) next).getId(), track.getId())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Track track2 = (Track) next;
                if (track2 != null) {
                    track2.setCollected(track.isCollected());
                }
                IMusicListPlayerController iMusicListPlayerController = mergedOriginMusicListNewStyleFragment.g1;
                if (iMusicListPlayerController != null) {
                    IMusicListPlayerController.DefaultImpls.updatePlaylist$default(iMusicListPlayerController, items, C2189241AfP.LJII, null, "musician_homepage", null, 20, null);
                }
            }
            if (z) {
                DspBaseHelper.LJIIJ().LIZJ();
                if (((Keva) mergedOriginMusicListNewStyleFragment.p1.getValue()).getBoolean("key_music_collect_popup_shown", false)) {
                    Context context = mergedOriginMusicListNewStyleFragment.getContext();
                    if (context != null) {
                        DuxToast.showText(context, R.string.__res_0x7f116fb1);
                    }
                } else {
                    if (mergedOriginMusicListNewStyleFragment.x1 == null && (activity = mergedOriginMusicListNewStyleFragment.getActivity()) != null) {
                        DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
                        DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, C19DZ.LIZIZ);
                        builder.setLeftIcon(C1900440zRf.LJ(R.drawable.__res_0x7f084fd4));
                        builder.setLeftTitle(C1900440zRf.LJFF(R.string.__res_0x7f116fb1));
                        builder.setRightTextAttrs(new ALambdaS83S0400000_2(builder, mergedOriginMusicListNewStyleFragment, activity, track, 4));
                        builder.setRightIconAttrs(new ALambdaS83S0400000_2(builder, mergedOriginMusicListNewStyleFragment, activity, track, 5));
                        builder.setHideCallback(new InterfaceC21314718Ms() { // from class: X.18Rf
                            @Override // X.InterfaceC21314718Ms
                            public final void LIZIZ(DuxPopupNotice duxPopupNotice, DuxPopupNotice.HideReason hideReason) {
                                C1460505gu.LIZ(duxPopupNotice, hideReason);
                            }

                            @Override // X.InterfaceC21314718Ms
                            public final void LIZ(DuxPopupNotice obj2, DuxPopupNotice.HideReason reason) {
                                Intrinsics.checkNotNullParameter(obj2, "obj");
                                Intrinsics.checkNotNullParameter(reason, "reason");
                                mergedOriginMusicListNewStyleFragment.x1 = null;
                            }
                        });
                        builder.setYOffset(C1098904Bk.LIZIZ(-24));
                        mergedOriginMusicListNewStyleFragment.x1 = builder.build();
                    }
                    DuxPopupNotice duxPopupNotice = mergedOriginMusicListNewStyleFragment.x1;
                    if (duxPopupNotice != null && !duxPopupNotice.isShowing()) {
                        duxPopupNotice.show();
                        mergedOriginMusicListNewStyleFragment.PV().LJIIIZ(track.getId());
                    }
                    ((Keva) mergedOriginMusicListNewStyleFragment.p1.getValue()).storeBoolean("key_music_collect_popup_shown", true);
                }
            }
            ((MergedOriginMusicListNewStyleFragment) aLambdaS36S0310000_46.l2).PV().LIZLLL(((Track) aLambdaS36S0310000_46.l1).getId(), aLambdaS36S0310000_46.z3);
            C2198091Atg c2198091AtgPV = ((MergedOriginMusicListNewStyleFragment) aLambdaS36S0310000_46.l2).PV();
            boolean z2 = aLambdaS36S0310000_46.z3;
            String id = ((Track) aLambdaS36S0310000_46.l1).getId();
            String requestId = ((Track) aLambdaS36S0310000_46.l1).getRequestId();
            if (requestId == null) {
                requestId = "";
            }
            c2198091AtgPV.LJ(id, requestId, z2);
        } else {
            ((InterfaceC2199311Ave) aLambdaS36S0310000_46.l0).LLZZ();
            MergedOriginMusicListNewStyleFragment mergedOriginMusicListNewStyleFragment2 = (MergedOriginMusicListNewStyleFragment) aLambdaS36S0310000_46.l2;
            Track track3 = (Track) aLambdaS36S0310000_46.l1;
            mergedOriginMusicListNewStyleFragment2.getClass();
            if (track3.isCollected()) {
                i = -1;
            }
            track3.setCountCollected(track3.getCountCollected() + (-i));
            ((InterfaceC2199311Ave) aLambdaS36S0310000_46.l0).H((Track) aLambdaS36S0310000_46.l1);
        }
        ((MergedOriginMusicListNewStyleFragment) aLambdaS36S0310000_46.l2).b1 = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS36S0310000_46 aLambdaS36S0310000_46, Object obj) {
        FragmentActivity activity;
        LunaOriginalMusicModel model;
        List<Track> items;
        Object next;
        if (((Boolean) obj).booleanValue()) {
            ((Track) aLambdaS36S0310000_46.l1).setCollected(aLambdaS36S0310000_46.z3);
            final LunaOriginMusicListFragment lunaOriginMusicListFragment = (LunaOriginMusicListFragment) aLambdaS36S0310000_46.l2;
            boolean z = aLambdaS36S0310000_46.z3;
            Track track = (Track) aLambdaS36S0310000_46.l1;
            BaseListPresenter<LunaOriginalMusicModel> baseListPresenter = lunaOriginMusicListFragment.s;
            if (baseListPresenter != null && (model = baseListPresenter.getModel()) != null && (items = model.getItems()) != null) {
                Iterator<T> it = items.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((Track) next).getId(), track.getId())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Track track2 = (Track) next;
                if (track2 != null) {
                    track2.setCollected(track.isCollected());
                }
                IMusicListPlayerController iMusicListPlayerController = lunaOriginMusicListFragment.f11376t;
                if (iMusicListPlayerController != null) {
                    IMusicListPlayerController.DefaultImpls.updatePlaylist$default(iMusicListPlayerController, items, C2189241AfP.LJII, null, "musician_homepage", null, 20, null);
                }
            }
            if (z) {
                DspBaseHelper.LJIIJ().LIZJ();
                if (((Keva) lunaOriginMusicListFragment.y.getValue()).getBoolean("key_music_collect_popup_shown", false)) {
                    Context context = lunaOriginMusicListFragment.getContext();
                    if (context != null) {
                        DuxToast.showText(context, R.string.__res_0x7f116fb1);
                    }
                } else {
                    if (lunaOriginMusicListFragment.q == null && (activity = lunaOriginMusicListFragment.getActivity()) != null) {
                        DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
                        DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, C19DZ.LIZIZ);
                        builder.setLeftIcon(C1900440zRf.LJ(R.drawable.__res_0x7f084fd4));
                        builder.setLeftTitle(C1900440zRf.LJFF(R.string.__res_0x7f116fb1));
                        builder.setRightTextAttrs(new ALambdaS83S0400000_2(builder, lunaOriginMusicListFragment, activity, track, 6));
                        builder.setRightIconAttrs(new ALambdaS83S0400000_2(builder, lunaOriginMusicListFragment, activity, track, 7));
                        builder.setHideCallback(new InterfaceC21314718Ms() { // from class: X.18P1
                            @Override // X.InterfaceC21314718Ms
                            public final void LIZIZ(DuxPopupNotice duxPopupNotice, DuxPopupNotice.HideReason hideReason) {
                                C1460505gu.LIZ(duxPopupNotice, hideReason);
                            }

                            @Override // X.InterfaceC21314718Ms
                            public final void LIZ(DuxPopupNotice obj2, DuxPopupNotice.HideReason reason) {
                                Intrinsics.checkNotNullParameter(obj2, "obj");
                                Intrinsics.checkNotNullParameter(reason, "reason");
                                lunaOriginMusicListFragment.q = null;
                            }
                        });
                        builder.setYOffset(C1098904Bk.LIZIZ(-24));
                        lunaOriginMusicListFragment.q = builder.build();
                    }
                    DuxPopupNotice duxPopupNotice = lunaOriginMusicListFragment.q;
                    if (duxPopupNotice != null && !duxPopupNotice.isShowing()) {
                        duxPopupNotice.show();
                        lunaOriginMusicListFragment.OV().LJIIIZ(track.getId());
                    }
                    ((Keva) lunaOriginMusicListFragment.y.getValue()).storeBoolean("key_music_collect_popup_shown", true);
                }
            }
            ((LunaOriginMusicListFragment) aLambdaS36S0310000_46.l2).OV().LIZLLL(((Track) aLambdaS36S0310000_46.l1).getId(), aLambdaS36S0310000_46.z3);
            C2198091Atg c2198091AtgOV = ((LunaOriginMusicListFragment) aLambdaS36S0310000_46.l2).OV();
            boolean z2 = aLambdaS36S0310000_46.z3;
            String id = ((Track) aLambdaS36S0310000_46.l1).getId();
            String requestId = ((Track) aLambdaS36S0310000_46.l1).getRequestId();
            if (requestId == null) {
                requestId = "";
            }
            c2198091AtgOV.LJ(id, requestId, z2);
        } else {
            ((InterfaceC2199311Ave) aLambdaS36S0310000_46.l0).LLZZ();
        }
        ((LunaOriginMusicListFragment) aLambdaS36S0310000_46.l2).L = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.util.ArrayList] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS36S0310000_46 aLambdaS36S0310000_46, Object obj) throws JSONException {
        MusicPlaylistDetailResponse musicPlaylistDetailResponse;
        boolean zIsCollected;
        boolean zBooleanValue;
        BannerListResponse bannerListResponse;
        List<BannerStruct> bannerList;
        BannerStruct bannerStruct;
        ?? EmptyList;
        int size;
        boolean zBooleanValue2;
        SongListPlaylist songListPlaylist;
        boolean zBooleanValue3;
        Object[] objArr = (Object[]) obj;
        Object obj2 = objArr[0];
        Object objLJIILIIL = null;
        if (obj2 instanceof MusicPlaylistDetailResponse) {
            musicPlaylistDetailResponse = (MusicPlaylistDetailResponse) obj2;
        } else {
            musicPlaylistDetailResponse = null;
        }
        if ((musicPlaylistDetailResponse != null && musicPlaylistDetailResponse.status_code == 0) || 0 != 0) {
            ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS36S0310000_46.l2).i.postValue(Boolean.FALSE);
            if (aLambdaS36S0310000_46.z3) {
                ArrayList arrayList = (ArrayList) aLambdaS36S0310000_46.l0;
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (((MusicPlaylistWrapper) next).getData() instanceof C2194581Ao1) {
                            arrayList2.add(next);
                        }
                    }
                    EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        Object data = ((MusicPlaylistWrapper) it2.next()).getData();
                        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.ss.android.ugc.aweme.player.queue.IDataSource");
                        EmptyList.add(((C2194581Ao1) data).getId());
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                List<MDMediaStruct> mediaList = musicPlaylistDetailResponse.getMediaList();
                if (mediaList != null) {
                    ArrayList arrayList3 = (ArrayList) aLambdaS36S0310000_46.l0;
                    FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel = (FeedMusicPlaylistDetailFragmentViewModel) aLambdaS36S0310000_46.l2;
                    Ref.IntRef intRef = (Ref.IntRef) aLambdaS36S0310000_46.l1;
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj3 : mediaList) {
                        String id = ((MDMediaStruct) obj3).getId();
                        if (!arrayList5.contains(id)) {
                            arrayList4.add(obj3);
                            arrayList5.add(id);
                        }
                    }
                    ArrayList arrayList6 = new ArrayList();
                    Iterator it3 = arrayList4.iterator();
                    while (it3.hasNext()) {
                        C2194521Anv c2194521AnvLIZ = C2194541Anx.LIZ((MDMediaStruct) it3.next(), C2189241AfP.LJI);
                        if (c2194521AnvLIZ != null) {
                            arrayList6.add(c2194521AnvLIZ);
                        }
                    }
                    ArrayList arrayList7 = new ArrayList();
                    Iterator it4 = arrayList6.iterator();
                    while (it4.hasNext()) {
                        Object next2 = it4.next();
                        if (!EmptyList.contains(((C2194581Ao1) next2).getId())) {
                            arrayList7.add(next2);
                        }
                    }
                    ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList7, 10));
                    Iterator it5 = arrayList7.iterator();
                    while (it5.hasNext()) {
                        C2194521Anv c2194521Anv = (C2194521Anv) it5.next();
                        c2194521Anv.setSourceQueue(feedMusicPlaylistDetailFragmentViewModel.q);
                        c2194521Anv.LJIJJLI.put("playlist_id", feedMusicPlaylistDetailFragmentViewModel.d);
                        C2189041Af5 c2189041Af5 = new C2189041Af5();
                        c2189041Af5.setData(c2194521Anv);
                        arrayList8.add(c2189041Af5);
                    }
                    if (arrayList3 != null) {
                        arrayList3.addAll(arrayList8);
                    }
                    AbstractC2194381Anh abstractC2194381Anh = feedMusicPlaylistDetailFragmentViewModel.c;
                    if (abstractC2194381Anh != null) {
                        objLJIILIIL = abstractC2194381Anh.LJIILIIL();
                    }
                    if ((objLJIILIIL instanceof SongListPlaylist) && (songListPlaylist = (SongListPlaylist) objLJIILIIL) != null) {
                        String str = feedMusicPlaylistDetailFragmentViewModel.d;
                        Boolean hasMore = musicPlaylistDetailResponse.getHasMore();
                        if (hasMore != null) {
                            zBooleanValue3 = hasMore.booleanValue();
                        } else {
                            zBooleanValue3 = false;
                        }
                        songListPlaylist.LJIIZILJ(str, zBooleanValue3, musicPlaylistDetailResponse.getCursor(), arrayList8);
                    }
                    intRef.element = arrayList8.size();
                }
                MutableLiveData<ArrayList<MusicPlaylistWrapper>> mutableLiveData = ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS36S0310000_46.l2).f;
                ArrayList<MusicPlaylistWrapper> arrayList9 = (ArrayList) aLambdaS36S0310000_46.l0;
                if (arrayList9 == null) {
                    arrayList9 = new ArrayList<>();
                }
                mutableLiveData.postValue(arrayList9);
                C2188301Adt c2188301Adt = C2188301Adt.LIZIZ;
                String str2 = ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS36S0310000_46.l2).d;
                ArrayList arrayList10 = (ArrayList) aLambdaS36S0310000_46.l0;
                if (arrayList10 != null) {
                    size = arrayList10.size() - 1;
                } else {
                    size = 0;
                }
                int i = ((Ref.IntRef) aLambdaS36S0310000_46.l1).element;
                Boolean hasMore2 = musicPlaylistDetailResponse.getHasMore();
                if (hasMore2 != null) {
                    zBooleanValue2 = hasMore2.booleanValue();
                } else {
                    zBooleanValue2 = false;
                }
                c2188301Adt.LJII(size, i, "FeedPlaylistDetailVM", str2, zBooleanValue2, true, null);
            } else {
                ArrayList<MusicPlaylistWrapper> arrayList11 = new ArrayList<>();
                if (musicPlaylistDetailResponse.getPlaylistInfo() == null) {
                    ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS36S0310000_46.l2).i.postValue(Boolean.TRUE);
                } else {
                    MusicPlaylistHeadBeanWrapper musicPlaylistHeadBeanWrapper = new MusicPlaylistHeadBeanWrapper();
                    musicPlaylistHeadBeanWrapper.setData(musicPlaylistDetailResponse.getPlaylistInfo());
                    musicPlaylistHeadBeanWrapper.setShowCreatePlaylistVideoEntrance(musicPlaylistDetailResponse.isShowCreatePlaylistVideoEntrance());
                    musicPlaylistHeadBeanWrapper.setItemId(((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS36S0310000_46.l2).y);
                    musicPlaylistHeadBeanWrapper.setPlaylistId(((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS36S0310000_46.l2).d);
                    musicPlaylistHeadBeanWrapper.setUserPlaylistNum(musicPlaylistDetailResponse.getUserPlaylistNum());
                    ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS36S0310000_46.l2).l = musicPlaylistDetailResponse.getPlaylistInfo();
                    arrayList11.add(musicPlaylistHeadBeanWrapper);
                    if (objArr.length > 1 && objArr != null) {
                        objLJIILIIL = objArr[1];
                    }
                    if ((objLJIILIIL instanceof BannerListResponse) && (bannerListResponse = (BannerListResponse) objLJIILIIL) != null && bannerListResponse.status_code == 0 && (bannerList = bannerListResponse.getBannerList()) != null && bannerList.size() > 0 && (bannerStruct = bannerList.get(0)) != null) {
                        musicPlaylistHeadBeanWrapper.setBannerData(bannerStruct);
                    }
                    MutableLiveData<Boolean> mutableLiveData2 = ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS36S0310000_46.l2).j;
                    SongListInfo playlistInfo = musicPlaylistDetailResponse.getPlaylistInfo();
                    if (playlistInfo != null) {
                        zIsCollected = playlistInfo.isCollected();
                    } else {
                        zIsCollected = false;
                    }
                    mutableLiveData2.postValue(Boolean.valueOf(zIsCollected));
                    ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS36S0310000_46.l2).Yk1();
                    List<MDMediaStruct> mediaList2 = musicPlaylistDetailResponse.getMediaList();
                    if (mediaList2 != null) {
                        Ref.IntRef intRef2 = (Ref.IntRef) aLambdaS36S0310000_46.l1;
                        FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel2 = (FeedMusicPlaylistDetailFragmentViewModel) aLambdaS36S0310000_46.l2;
                        ArrayList arrayList12 = new ArrayList();
                        ArrayList arrayList13 = new ArrayList();
                        for (Object obj4 : mediaList2) {
                            String id2 = ((MDMediaStruct) obj4).getId();
                            if (!arrayList13.contains(id2)) {
                                arrayList12.add(obj4);
                                arrayList13.add(id2);
                            }
                        }
                        ArrayList arrayList14 = new ArrayList();
                        Iterator it6 = arrayList12.iterator();
                        while (it6.hasNext()) {
                            C2194521Anv c2194521AnvLIZ2 = C2194541Anx.LIZ((MDMediaStruct) it6.next(), C2189241AfP.LJI);
                            if (c2194521AnvLIZ2 != null) {
                                arrayList14.add(c2194521AnvLIZ2);
                            }
                        }
                        ArrayList arrayList15 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList14, 10));
                        Iterator it7 = arrayList14.iterator();
                        while (it7.hasNext()) {
                            C2194521Anv c2194521Anv2 = (C2194521Anv) it7.next();
                            c2194521Anv2.setSourceQueue(feedMusicPlaylistDetailFragmentViewModel2.q);
                            c2194521Anv2.LJIJJLI.put("playlist_id", feedMusicPlaylistDetailFragmentViewModel2.d);
                            C2189041Af5 c2189041Af52 = new C2189041Af5();
                            c2189041Af52.setData(c2194521Anv2);
                            arrayList15.add(c2189041Af52);
                        }
                        arrayList11.addAll(arrayList15);
                        intRef2.element = arrayList15.size();
                    }
                    ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS36S0310000_46.l2).f.postValue(arrayList11);
                    C2188301Adt c2188301Adt2 = C2188301Adt.LIZIZ;
                    String str3 = ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS36S0310000_46.l2).d;
                    int size2 = arrayList11.size() - 1;
                    int i2 = ((Ref.IntRef) aLambdaS36S0310000_46.l1).element;
                    Boolean hasMore3 = musicPlaylistDetailResponse.getHasMore();
                    if (hasMore3 != null) {
                        zBooleanValue = hasMore3.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    c2188301Adt2.LJII(size2, i2, "FeedPlaylistDetailVM", str3, zBooleanValue, true, null);
                }
            }
            ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS36S0310000_46.l2).e.postValue(Long.valueOf(musicPlaylistDetailResponse.getCursor()));
            ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS36S0310000_46.l2).h.postValue(0);
            ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS36S0310000_46.l2).k.postValue(musicPlaylistDetailResponse.getHasMore());
            ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS36S0310000_46.l2).Zk1();
            if (!aLambdaS36S0310000_46.z3) {
                ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS36S0310000_46.l2).v.postValue(Boolean.TRUE);
            }
        } else if (aLambdaS36S0310000_46.z3) {
            ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS36S0310000_46.l2).h.postValue(-1);
        } else {
            ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS36S0310000_46.l2).i.postValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S0310000_46(Track track, boolean z, MergedOriginMusicListNewStyleFragment mergedOriginMusicListNewStyleFragment, InterfaceC2199311Ave interfaceC2199311Ave, int i) {
        super(1);
        this.$t = i;
        this.l1 = track;
        this.z3 = z;
        this.l2 = mergedOriginMusicListNewStyleFragment;
        this.l0 = interfaceC2199311Ave;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS36S0310000_46(FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel, FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel2, boolean z, ArrayList<MusicPlaylistWrapper> arrayList, Ref.IntRef intRef) {
        super(1);
        this.$t = intRef;
        this.l2 = feedMusicPlaylistDetailFragmentViewModel;
        this.z3 = feedMusicPlaylistDetailFragmentViewModel2;
        this.l0 = z;
        this.l1 = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS36S0310000_46(LunaOriginalMusicModel lunaOriginalMusicModel, LunaOriginalMusicModel lunaOriginalMusicModel2, NetMedia netMedia, boolean z, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = lunaOriginalMusicModel;
        this.l1 = lunaOriginalMusicModel2;
        this.z3 = netMedia;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S0310000_46(Track track, boolean z, LunaOriginMusicListFragment lunaOriginMusicListFragment, InterfaceC2199311Ave interfaceC2199311Ave, int i) {
        super(1);
        this.$t = i;
        this.l1 = track;
        this.z3 = z;
        this.l2 = lunaOriginMusicListFragment;
        this.l0 = interfaceC2199311Ave;
    }
}
