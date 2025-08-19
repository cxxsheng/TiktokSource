package kotlin.jvm.internal;

import X.C0MRZ;
import X.C1776250wDM;
import X.C1AOG;
import X.C1AXP;
import X.C1G59;
import X.C2187001Abn;
import X.C2187981AdN;
import X.C2189241AfP;
import X.C2190621Ahd;
import X.C2190631Ahe;
import X.C2190641Ahf;
import X.C2190651Ahg;
import X.C2190661Ahh;
import X.C2194521Anv;
import X.C2194541Anx;
import X.C963050b3k;
import X.InterfaceC1370120leJ;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.logic.model.api.data.ProfileNaviUserConfigureModel;
import com.bytedance.ies.ui_for_d.view.ProfileNaviActivity;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviOnboardingState;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviState;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.adjust.ImageAdjustScene;
import com.ss.android.ugc.aweme.adjust.ui.ImageAdjustmentView;
import com.ss.android.ugc.aweme.adjust.ui.PinchImageView;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailResponse;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketCoverManageViewModel;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferReceiveParams;
import com.ss.android.ugc.aweme.fund.transfer.viewmodel.TransferReceiveViewModel;
import com.ss.android.ugc.aweme.miniluna.collection.shareguide.LunaShareCollectDialogManager;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaResource;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.view.StickPointMultiMusicView;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes42.dex */
public class ALambdaS143S0101000_46 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS143S0101000_46 aLambdaS143S0101000_46, Object obj) {
        ProfileNaviOnboardingState setStateImmediate = (ProfileNaviOnboardingState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.starterAvatarList, (C2187001Abn) aLambdaS143S0101000_46.l0, setStateImmediate.shouldStartAutoCreation, setStateImmediate.currGender, aLambdaS143S0101000_46.i1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS143S0101000_46 aLambdaS143S0101000_46, Object obj) {
        AVMusic aVMusic = (AVMusic) obj;
        C1AOG c1aog = ((StickPointMultiMusicView) aLambdaS143S0101000_46.l0).k;
        if (c1aog != null) {
            c1aog.LIZ(aLambdaS143S0101000_46.i1, aVMusic);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS143S0101000_46 aLambdaS143S0101000_46, Object obj) {
        String avatarId;
        ProfileNaviState it = (ProfileNaviState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ProfileNaviUserConfigureModel selfUserConfig = it.getSelfUserConfig();
        boolean z = false;
        if (selfUserConfig != null && (avatarId = selfUserConfig.getAvatarId()) != null && avatarId.length() > 0) {
            z = true;
        }
        ((ProfileNaviActivity) aLambdaS143S0101000_46.l0).d4(aLambdaS143S0101000_46.i1, z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS143S0101000_46 aLambdaS143S0101000_46, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((LiveData) ((TransferReceiveViewModel) aLambdaS143S0101000_46.l0).h.getValue()).setValue(it);
        TransferReceiveParams transferReceiveParams = ((TransferReceiveViewModel) aLambdaS143S0101000_46.l0).a;
        Intrinsics.checkNotNull(transferReceiveParams);
        C1AXP.LJIIIZ(0, GeckoXAdapter.INVALID_BUCKET_ID, transferReceiveParams, aLambdaS143S0101000_46.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS143S0101000_46 aLambdaS143S0101000_46, Object obj) {
        DiversionEntranceParam diversionEntranceParam;
        if (((BaseResponse) obj).status_code == 0) {
            LunaShareCollectDialogManager lunaShareCollectDialogManager = (LunaShareCollectDialogManager) aLambdaS143S0101000_46.l0;
            int i = aLambdaS143S0101000_46.i1;
            Context context = lunaShareCollectDialogManager.a;
            if (context != null && ((diversionEntranceParam = lunaShareCollectDialogManager.g) == null || !diversionEntranceParam.LIZ())) {
                lunaShareCollectDialogManager.LIZIZ(i, context);
                lunaShareCollectDialogManager.LIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS143S0101000_46 aLambdaS143S0101000_46, Object obj) {
        ApiServerException apiServerException;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRedPacketCoverManage error=");
        sb.append(it.getMessage());
        sb.append(", response=");
        String response = null;
        if ((it instanceof ApiServerException) && (apiServerException = (ApiServerException) it) != null) {
            response = apiServerException.getResponse();
        }
        sb.append(response);
        C0MRZ.LIZJ("RedPacketCoverManageViewModel", StringBuilderCache.release(sb));
        ((LiveData) ((RedPacketCoverManageViewModel) aLambdaS143S0101000_46.l0).c.getValue()).setValue(Integer.valueOf(aLambdaS143S0101000_46.i1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS143S0101000_46 aLambdaS143S0101000_46, Object obj) {
        ApiServerException apiServerException;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRedPacketCoverManage error=");
        sb.append(it.getMessage());
        sb.append(", response=");
        String response = null;
        if ((it instanceof ApiServerException) && (apiServerException = (ApiServerException) it) != null) {
            response = apiServerException.getResponse();
        }
        sb.append(response);
        C0MRZ.LIZJ("RedPacketCoverManageViewModel", StringBuilderCache.release(sb));
        ((LiveData) ((RedPacketCoverManageViewModel) aLambdaS143S0101000_46.l0).c.getValue()).setValue(Integer.valueOf(aLambdaS143S0101000_46.i1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS143S0101000_46 aLambdaS143S0101000_46, Object obj) {
        Bitmap resultBitmap = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(resultBitmap, "resultBitmap");
        C963050b3k c963050b3kLIZIZ = ((InterfaceC1370120leJ) CollectionsKt___CollectionsKt.first((List) ((ImageAdjustScene) aLambdaS143S0101000_46.l0).f.getAdapterData())).LIZIZ(resultBitmap.getWidth() / resultBitmap.getHeight());
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageAdjust: reset all params, result image ratio:");
        sb.append(resultBitmap.getWidth());
        sb.append('x');
        sb.append(resultBitmap.getHeight());
        C1G59.LJIILIIL(c1776250wDM, StringBuilderCache.release(sb));
        ((ImageAdjustScene) aLambdaS143S0101000_46.l0).f.getAdapterData().set(0, c963050b3kLIZIZ);
        ImageAdjustmentView imageAdjustmentViewLLJJJIL = ((ImageAdjustScene) aLambdaS143S0101000_46.l0).LLJJJIL();
        Intrinsics.checkNotNull(imageAdjustmentViewLLJJJIL);
        imageAdjustmentViewLLJJJIL.LIZIZ(((ImageAdjustScene) aLambdaS143S0101000_46.l0).f.getAdapterData().get(aLambdaS143S0101000_46.i1), true, false);
        PinchImageView pinchImageViewLLJJL = ((ImageAdjustScene) aLambdaS143S0101000_46.l0).LLJJL();
        Intrinsics.checkNotNull(pinchImageViewLLJJL);
        pinchImageViewLLJJL.getClass();
        pinchImageViewLLJJL.f8528m.reset();
        pinchImageViewLLJJL.n = 0;
        pinchImageViewLLJJL.o.set(0.0f, 0.0f);
        pinchImageViewLLJJL.p.set(0.0f, 0.0f);
        pinchImageViewLLJJL.q = 0.0f;
        pinchImageViewLLJJL.LIZJ();
        pinchImageViewLLJJL.setImageBitmap(resultBitmap);
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS877S0100000_46((ImageAdjustScene) aLambdaS143S0101000_46.l0, 152));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS143S0101000_46 aLambdaS143S0101000_46, Object obj) {
        long jLongValue;
        MDLunaDataSource mDLunaDataSourceLIZJ;
        C2194521Anv c2194521AnvLIZ;
        MusicPlaylistDetailResponse musicPlaylistDetailResponse = (MusicPlaylistDetailResponse) obj;
        if (musicPlaylistDetailResponse.status_code == 0) {
            SongListInfo playlistInfo = musicPlaylistDetailResponse.getPlaylistInfo();
            if (playlistInfo != null) {
                ((C2190621Ahd) aLambdaS143S0101000_46.l0).x = Long.valueOf(playlistInfo.getSongCount());
            }
            if (Intrinsics.areEqual(musicPlaylistDetailResponse.getHasMore(), Boolean.TRUE)) {
                List<MDMediaStruct> mediaList = musicPlaylistDetailResponse.getMediaList();
                if (mediaList != null) {
                    C2190621Ahd c2190621Ahd = (C2190621Ahd) aLambdaS143S0101000_46.l0;
                    int i = aLambdaS143S0101000_46.i1;
                    c2190621Ahd.u.addAll(mediaList);
                    c2190621Ahd.el1(i + 1, musicPlaylistDetailResponse.getCursor());
                } else {
                    List<NetMediaResource> mediaResources = musicPlaylistDetailResponse.getMediaResources();
                    if (mediaResources != null) {
                        C2190621Ahd c2190621Ahd2 = (C2190621Ahd) aLambdaS143S0101000_46.l0;
                        int i2 = aLambdaS143S0101000_46.i1;
                        c2190621Ahd2.v.addAll(mediaResources);
                        c2190621Ahd2.el1(i2 + 1, musicPlaylistDetailResponse.getCursor());
                    } else {
                        ((C2190621Ahd) aLambdaS143S0101000_46.l0).dl1(aLambdaS143S0101000_46.i1 + 1, new Exception("MusicPlaylistManageVM - Batch management first load media list is empty"));
                    }
                }
            } else {
                C2190621Ahd c2190621Ahd3 = (C2190621Ahd) aLambdaS143S0101000_46.l0;
                Intrinsics.checkNotNull(musicPlaylistDetailResponse);
                int i3 = aLambdaS143S0101000_46.i1 + 1;
                c2190621Ahd3.getClass();
                if (musicPlaylistDetailResponse.getMediaList() == null && musicPlaylistDetailResponse.getMediaResources() == null) {
                    c2190621Ahd3.dl1(i3, new Exception("MusicPlaylistManageVM - Batch management first load media list is empty"));
                } else {
                    List<MDMediaStruct> mediaList2 = musicPlaylistDetailResponse.getMediaList();
                    int i4 = 0;
                    if (mediaList2 != null) {
                        c2190621Ahd3.u.addAll(mediaList2);
                        ArrayList<C2194521Anv> arrayList = c2190621Ahd3.f4585t;
                        List<MDMediaStruct> list = c2190621Ahd3.u;
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            C2194521Anv c2194521AnvLIZ2 = C2194541Anx.LIZ((MDMediaStruct) it.next(), C2189241AfP.LJI);
                            if (c2194521AnvLIZ2 != null) {
                                arrayList2.add(c2194521AnvLIZ2);
                            }
                        }
                        arrayList.addAll(arrayList2);
                        List<MDMediaStruct> list2 = c2190621Ahd3.u;
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj2 : list2) {
                            String id = ((MDMediaStruct) obj2).getId();
                            if (!arrayList4.contains(id)) {
                                arrayList3.add(obj2);
                                arrayList4.add(id);
                            }
                        }
                        List<C2190641Ahf> list3 = c2190621Ahd3.h;
                        ArrayList arrayList5 = new ArrayList();
                        Iterator it2 = arrayList3.iterator();
                        int i5 = 0;
                        while (it2.hasNext()) {
                            MDMediaStruct mDMediaStruct = (MDMediaStruct) it2.next();
                            if (mDMediaStruct != null && (c2194521AnvLIZ = C2194541Anx.LIZ(mDMediaStruct, C2189241AfP.LJI)) != null) {
                                C2190641Ahf c2190641Ahf = new C2190641Ahf(C2190631Ahe.LIZ(c2194521AnvLIZ), c2194521AnvLIZ);
                                C2190651Ahg c2190651Ahg = c2190641Ahf.LIZ;
                                if (c2190651Ahg != null) {
                                    c2190651Ahg.LJ = i5;
                                    i5++;
                                }
                                arrayList5.add(c2190641Ahf);
                            }
                        }
                        list3.addAll(arrayList5);
                    }
                    List<NetMediaResource> mediaResources2 = musicPlaylistDetailResponse.getMediaResources();
                    if (mediaResources2 != null) {
                        c2190621Ahd3.v.addAll(mediaResources2);
                        ArrayList<C2194521Anv> arrayList6 = c2190621Ahd3.f4585t;
                        List<NetMediaResource> list4 = c2190621Ahd3.v;
                        ArrayList arrayList7 = new ArrayList();
                        for (NetMediaResource netMediaResource : list4) {
                            C2189241AfP c2189241AfP = C2189241AfP.LJI;
                            Integer num = c2190621Ahd3.d;
                            LunaBaseResponse.Companion.getClass();
                            MDLunaDataSource mDLunaDataSourceLIZJ2 = C2190661Ahh.LIZJ(netMediaResource, c2189241AfP, num, C2187981AdN.LIZ(musicPlaylistDetailResponse));
                            if (mDLunaDataSourceLIZJ2 != null) {
                                arrayList7.add(mDLunaDataSourceLIZJ2);
                            }
                        }
                        arrayList6.addAll(arrayList7);
                        List<NetMediaResource> list5 = c2190621Ahd3.v;
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        for (Object obj3 : list5) {
                            String id2 = ((NetMediaResource) obj3).getId();
                            if (!arrayList9.contains(id2)) {
                                arrayList8.add(obj3);
                                arrayList9.add(id2);
                            }
                        }
                        List<C2190641Ahf> list6 = c2190621Ahd3.h;
                        ArrayList arrayList10 = new ArrayList();
                        Iterator it3 = arrayList8.iterator();
                        while (it3.hasNext()) {
                            NetMediaResource netMediaResource2 = (NetMediaResource) it3.next();
                            Integer num2 = c2190621Ahd3.d;
                            LunaBaseResponse.Companion.getClass();
                            String logId = C2187981AdN.LIZ(musicPlaylistDetailResponse);
                            Intrinsics.checkNotNullParameter(logId, "logId");
                            if (netMediaResource2 != null && (mDLunaDataSourceLIZJ = C2190661Ahh.LIZJ(netMediaResource2, C2189241AfP.LJI, num2, logId)) != null) {
                                C2190641Ahf c2190641Ahf2 = new C2190641Ahf(C2190631Ahe.LIZ(mDLunaDataSourceLIZJ), mDLunaDataSourceLIZJ);
                                C2190651Ahg c2190651Ahg2 = c2190641Ahf2.LIZ;
                                if (c2190651Ahg2 != null) {
                                    c2190651Ahg2.LJ = i4;
                                    i4++;
                                }
                                arrayList10.add(c2190641Ahf2);
                            }
                        }
                        list6.addAll(arrayList10);
                    }
                    MutableLiveData<Boolean> mutableLiveData = c2190621Ahd3.j;
                    Boolean bool = Boolean.FALSE;
                    mutableLiveData.postValue(bool);
                    c2190621Ahd3.l.postValue(bool);
                    c2190621Ahd3.g.postValue(c2190621Ahd3.h);
                    c2190621Ahd3.f4584m.postValue(musicPlaylistDetailResponse.getHasMore());
                    c2190621Ahd3.f.postValue(Long.valueOf(musicPlaylistDetailResponse.getCursor()));
                    String str = c2190621Ahd3.c;
                    long j = i3;
                    Long l = c2190621Ahd3.x;
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = -1;
                    }
                    MusicLoggerUtil.LJJJJZI(j, jLongValue, str, System.currentTimeMillis() - c2190621Ahd3.w, true);
                }
            }
        } else {
            ((C2190621Ahd) aLambdaS143S0101000_46.l0).dl1(aLambdaS143S0101000_46.i1 + 1, new Exception("MusicPlaylistManageVM - Batch management first load request failed"));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S0101000_46(TransferReceiveViewModel transferReceiveViewModel, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = transferReceiveViewModel;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S0101000_46(ImageAdjustScene imageAdjustScene, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = imageAdjustScene;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S0101000_46(RedPacketCoverManageViewModel redPacketCoverManageViewModel, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = redPacketCoverManageViewModel;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S0101000_46(ProfileNaviActivity profileNaviActivity, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = profileNaviActivity;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S0101000_46(C2187001Abn c2187001Abn, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c2187001Abn;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S0101000_46(LunaShareCollectDialogManager lunaShareCollectDialogManager, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = lunaShareCollectDialogManager;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S0101000_46(StickPointMultiMusicView stickPointMultiMusicView, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = stickPointMultiMusicView;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S0101000_46(C2190621Ahd c2190621Ahd, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c2190621Ahd;
        this.i1 = i;
    }
}
