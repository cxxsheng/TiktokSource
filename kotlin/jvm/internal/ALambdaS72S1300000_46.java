package kotlin.jvm.internal;

import X.C1297240jkl;
import X.C1297660jlR;
import X.C1920200zxX;
import X.C1BJV;
import X.C21575419Oz;
import X.C2190471AhO;
import X.C2194581Ao1;
import X.C2195511ApW;
import X.InterfaceC2207861BMn;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviState;
import com.ss.android.ugc.aweme.apibean.AddToPlaylistResponse;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dataextra.FetchDataSourceExtraResponse;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.risk.RiskInfoUpdateService;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.DspMusicItemStruct;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.MusicPlaylistChangeDispatcher;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.PlaylistChangeActionEnum;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.playlet.cinema.common.PlayletCinemaRequestType;
import com.ss.android.ugc.aweme.playlet.cinema.preload.PlayletCinemaTabDataPreload;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes42.dex */
public class ALambdaS72S1300000_46 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS72S1300000_46 aLambdaS72S1300000_46, Object obj) {
        QLiveData<Bitmap> qLiveData;
        Bitmap bitmap = (Bitmap) obj;
        C2AcViewModel c2AcViewModel = (C2AcViewModel) aLambdaS72S1300000_46.l1;
        if (c2AcViewModel != null && (qLiveData = c2AcViewModel.h) != null) {
            qLiveData.setValue(bitmap);
        }
        C1BJV c1bjv = C1BJV.LIZ;
        String str = aLambdaS72S1300000_46.s0;
        InterfaceC2207861BMn interfaceC2207861BMn = (InterfaceC2207861BMn) aLambdaS72S1300000_46.l3;
        Context context = (Context) aLambdaS72S1300000_46.l2;
        c1bjv.getClass();
        C1BJV.LIZLLL(str, interfaceC2207861BMn, context, false, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS72S1300000_46 aLambdaS72S1300000_46, Object obj) {
        C1920200zxX riskInfo = (C1920200zxX) obj;
        Intrinsics.checkNotNullParameter(riskInfo, "riskInfo");
        ((C2194581Ao1) aLambdaS72S1300000_46.l1).setRiskInfo(riskInfo);
        DspPlaylist dspPlaylist = (DspPlaylist) aLambdaS72S1300000_46.l2;
        String musicId = aLambdaS72S1300000_46.s0;
        dspPlaylist.getClass();
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        dspPlaylist.LJIIJ().put(musicId, riskInfo);
        ((C2195511ApW) ((RiskInfoUpdateService) aLambdaS72S1300000_46.l3).b.getValue()).LIZIZ(new ALambdaS518S0200000_46((C2194581Ao1) aLambdaS72S1300000_46.l1, riskInfo, 52));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS72S1300000_46 aLambdaS72S1300000_46, Object obj) {
        C21575419Oz.LIZ("/aweme/v1/series/tab/window/", aLambdaS72S1300000_46.s0, true, (Map) aLambdaS72S1300000_46.l1, 0, String.valueOf(((PlayletCinemaRequestType) aLambdaS72S1300000_46.l2).getValue()), System.currentTimeMillis() - ((Ref.LongRef) aLambdaS72S1300000_46.l3).element, "", "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS72S1300000_46 aLambdaS72S1300000_46, Object obj) {
        C21575419Oz.LIZ("/aweme/v1/series/tab/window/", aLambdaS72S1300000_46.s0, false, (Map) aLambdaS72S1300000_46.l1, 0, String.valueOf(((PlayletCinemaRequestType) aLambdaS72S1300000_46.l2).getValue()), System.currentTimeMillis() - ((Ref.LongRef) aLambdaS72S1300000_46.l3).element, "", "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS72S1300000_46 aLambdaS72S1300000_46, Object obj) {
        String str;
        FetchDataSourceExtraResponse fetchDataSourceExtraResponse = (FetchDataSourceExtraResponse) obj;
        if (fetchDataSourceExtraResponse.status_code == 0) {
            Function1 function1 = (Function1) aLambdaS72S1300000_46.l2;
            int riskResult = fetchDataSourceExtraResponse.getRiskResult();
            BaseResponse.ServerTimeExtra serverTimeExtra = fetchDataSourceExtraResponse.extra;
            if (serverTimeExtra == null || (str = serverTimeExtra.logid) == null) {
                str = "";
            }
            function1.invoke(new C1920200zxX(riskResult, str, System.currentTimeMillis()));
        } else {
            ((Function1) aLambdaS72S1300000_46.l1).invoke(new Throwable());
        }
        ((RiskInfoUpdateService) aLambdaS72S1300000_46.l3).LJJJLZIJ().remove(aLambdaS72S1300000_46.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS72S1300000_46 aLambdaS72S1300000_46, Object obj) {
        String str;
        AddToPlaylistResponse addToPlaylistResponse = (AddToPlaylistResponse) obj;
        ((C2190471AhO) aLambdaS72S1300000_46.l3).f.postValue(new Triple<>((SongListInfo) aLambdaS72S1300000_46.l2, addToPlaylistResponse.LJJLIIIJLJLI(), Boolean.valueOf(!r2.n)));
        ((C2190471AhO) aLambdaS72S1300000_46.l3).Zk1(aLambdaS72S1300000_46.s0, (List) aLambdaS72S1300000_46.l1, true);
        C2190471AhO c2190471AhO = (C2190471AhO) aLambdaS72S1300000_46.l3;
        if (!c2190471AhO.n) {
            String str2 = aLambdaS72S1300000_46.s0;
            String str3 = c2190471AhO.k;
            if (((SongListInfo) aLambdaS72S1300000_46.l2).getSongCount() <= 0) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            MusicLoggerUtil.LJJIIZ(str2, str3, str, "dsp_collection", ((C2190471AhO) aLambdaS72S1300000_46.l3).l, Integer.valueOf(((List) aLambdaS72S1300000_46.l1).size()), false, null, null, 448);
        }
        SongListInfo songListInfo = addToPlaylistResponse.b;
        if (songListInfo != null) {
            String str4 = aLambdaS72S1300000_46.s0;
            Lazy lazy = MusicPlaylistChangeDispatcher.LIZ;
            MusicPlaylistChangeDispatcher.LIZ(str4, songListInfo, PlaylistChangeActionEnum.BASE_INFO);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS72S1300000_46 aLambdaS72S1300000_46, Object obj) {
        ((Ref.LongRef) aLambdaS72S1300000_46.l3).element = System.currentTimeMillis();
        boolean z = PlayletCinemaTabDataPreload.LIZ;
        if (TextUtils.equals(aLambdaS72S1300000_46.s0, "homepage_playlet_cinema") && ((PlayletCinemaRequestType) aLambdaS72S1300000_46.l2) == PlayletCinemaRequestType.INIT && ((Ref.LongRef) aLambdaS72S1300000_46.l3).element <= PlayletCinemaTabDataPreload.LIZIZ) {
            C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ("homepage_playlet_cinema");
            if (c1297660jlRLIZIZ.LJIILJJIL == null) {
                c1297660jlRLIZIZ.LJIILJJIL = Boolean.TRUE;
            }
            ((Map) aLambdaS72S1300000_46.l1).put("is_cache", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS72S1300000_46 aLambdaS72S1300000_46, Object obj) {
        ProfileNaviState setStateImmediate = (ProfileNaviState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        Boolean bool = (Boolean) aLambdaS72S1300000_46.l2;
        if (bool == null) {
            if (aLambdaS72S1300000_46.s0 == null) {
                return setStateImmediate.copy((List) aLambdaS72S1300000_46.l3, setStateImmediate.selfUserConfig, setStateImmediate.otherUserConfig, (Boolean) aLambdaS72S1300000_46.l1, setStateImmediate.isNightMode, setStateImmediate.isFirstCreate, setStateImmediate.userStuffResponse, setStateImmediate.fontEndSchema, setStateImmediate.skipCreatedRedirection, setStateImmediate.enterFrom, setStateImmediate.applyKey);
            }
            return setStateImmediate.copy((List) aLambdaS72S1300000_46.l3, setStateImmediate.selfUserConfig, setStateImmediate.otherUserConfig, (Boolean) aLambdaS72S1300000_46.l1, setStateImmediate.isNightMode, setStateImmediate.isFirstCreate, setStateImmediate.userStuffResponse, aLambdaS72S1300000_46.s0, setStateImmediate.skipCreatedRedirection, setStateImmediate.enterFrom, setStateImmediate.applyKey);
        }
        if (aLambdaS72S1300000_46.s0 == null) {
            return setStateImmediate.copy((List) aLambdaS72S1300000_46.l3, setStateImmediate.selfUserConfig, setStateImmediate.otherUserConfig, (Boolean) aLambdaS72S1300000_46.l1, bool.booleanValue(), setStateImmediate.isFirstCreate, setStateImmediate.userStuffResponse, setStateImmediate.fontEndSchema, setStateImmediate.skipCreatedRedirection, setStateImmediate.enterFrom, setStateImmediate.applyKey);
        }
        return setStateImmediate.copy((List) aLambdaS72S1300000_46.l3, setStateImmediate.selfUserConfig, setStateImmediate.otherUserConfig, (Boolean) aLambdaS72S1300000_46.l1, bool.booleanValue(), setStateImmediate.isFirstCreate, setStateImmediate.userStuffResponse, aLambdaS72S1300000_46.s0, setStateImmediate.skipCreatedRedirection, setStateImmediate.enterFrom, setStateImmediate.applyKey);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS72S1300000_46(Ref.LongRef longRef, Ref.LongRef longRef2, String str, PlayletCinemaRequestType playletCinemaRequestType, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l3 = longRef;
        this.s0 = longRef2;
        this.l2 = str;
        this.l1 = playletCinemaRequestType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS72S1300000_46(Function1 function1, Function1<? super C1920200zxX, Unit> function12, Function1<? super Throwable, Unit> function13, RiskInfoUpdateService riskInfoUpdateService, String str) {
        super(1);
        this.$t = str;
        this.l2 = function1;
        this.l1 = function12;
        this.l3 = function13;
        this.s0 = riskInfoUpdateService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS72S1300000_46(C2190471AhO c2190471AhO, C2190471AhO c2190471AhO2, SongListInfo songListInfo, String str, List<DspMusicItemStruct> list) {
        super(1);
        this.$t = list;
        this.l3 = c2190471AhO;
        this.l2 = c2190471AhO2;
        this.s0 = songListInfo;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS72S1300000_46(C2194581Ao1 c2194581Ao1, DspPlaylist dspPlaylist, String str, RiskInfoUpdateService riskInfoUpdateService, int i) {
        super(1);
        this.$t = i;
        this.l1 = c2194581Ao1;
        this.l2 = dspPlaylist;
        this.s0 = str;
        this.l3 = riskInfoUpdateService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS72S1300000_46(String str, String str2, PlayletCinemaRequestType playletCinemaRequestType, Ref.LongRef longRef, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.s0 = str;
        this.l2 = str2;
        this.l3 = playletCinemaRequestType;
        this.l1 = longRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS72S1300000_46(Boolean bool, Boolean bool2, String str, List<UserStruct> list, Boolean bool3) {
        super(1);
        this.$t = bool3;
        this.l2 = bool;
        this.s0 = bool2;
        this.l3 = str;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS72S1300000_46(C2AcViewModel c2AcViewModel, String str, InterfaceC2207861BMn interfaceC2207861BMn, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = c2AcViewModel;
        this.s0 = str;
        this.l3 = interfaceC2207861BMn;
        this.l2 = context;
    }
}
