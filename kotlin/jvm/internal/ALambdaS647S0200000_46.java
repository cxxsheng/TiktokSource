package kotlin.jvm.internal;

import X.AbstractC2204671BAg;
import X.C0IIE;
import X.C0ME3;
import X.C1AE2;
import X.C1AFH;
import X.C2187861AdB;
import X.C2188451Ae8;
import X.C2189291AfU;
import X.C2191221Aib;
import X.C2194421Anl;
import X.C2194521Anv;
import X.C2194531Anw;
import X.C2196101AqT;
import X.C2197541Asn;
import X.C2209401BSl;
import X.C962050b28;
import X.InterfaceC2205021BBp;
import android.os.Bundle;
import com.bytedance.ies.fluent2.builder.LogConfig;
import com.bytedance.ies.fluent2.cache.ChangeEvent;
import com.bytedance.ies.fluent2.cache.CommitFilterException;
import com.bytedance.ies.fluent2.cache.ListCache;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.C2FeedArguments;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaPlayParams;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaNewStyle6Dialog;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.MusicPlaylistAddSongViewModel;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.PlaylistAddSongFragment;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.c2card.live.LiveCardUtilsForJingXuan;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.MLChannelRepository;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.tetris.page.manager.RouteManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS647S0200000_46;

/* loaded from: classes42.dex */
public class ALambdaS647S0200000_46 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS647S0200000_46(ListCache listCache, ListCache<V> listCache2, C1AFH c1afh) {
        super(3);
        this.$t = c1afh;
        this.l1 = listCache;
        this.l0 = listCache2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS647S0200000_46(RouteManager routeManager, Bundle bundle, int i) {
        super(3);
        this.$t = i;
        this.l1 = routeManager;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS647S0200000_46(PlaylistAddSongFragment playlistAddSongFragment, C2187861AdB c2187861AdB, int i) {
        super(3);
        this.$t = i;
        this.l1 = playlistAddSongFragment;
        this.l0 = c2187861AdB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS647S0200000_46(C962050b28 c962050b28, MLVideoChannelType mLVideoChannelType, int i) {
        super(3);
        this.$t = i;
        this.l0 = c962050b28;
        this.l1 = mLVideoChannelType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS647S0200000_46(GuideUseLunaNewStyle6Dialog guideUseLunaNewStyle6Dialog, C2197541Asn c2197541Asn, int i) {
        super(3);
        this.$t = i;
        this.l1 = guideUseLunaNewStyle6Dialog;
        this.l0 = c2197541Asn;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS647S0200000_46 aLambdaS647S0200000_46, Object obj, Object obj2, Object obj3) {
        C2209401BSl toNode = (C2209401BSl) obj3;
        Intrinsics.checkNotNullParameter(toNode, "toNode");
        ((RouteManager) aLambdaS647S0200000_46.l1).LIZ.LIZ((C2209401BSl) obj, (C2209401BSl) obj2, toNode, (Bundle) aLambdaS647S0200000_46.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS647S0200000_46 aLambdaS647S0200000_46, Object obj, Object obj2, Object obj3) {
        C2209401BSl toNode = (C2209401BSl) obj3;
        Intrinsics.checkNotNullParameter(toNode, "toNode");
        ((RouteManager) aLambdaS647S0200000_46.l1).LIZ.LIZ((C2209401BSl) obj, (C2209401BSl) obj2, toNode, (Bundle) aLambdaS647S0200000_46.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS647S0200000_46 aLambdaS647S0200000_46, Object obj, Object obj2, Object obj3) {
        final List events = (List) obj;
        final Function0 function0 = (Function0) obj2;
        final Function1 function1 = (Function1) obj3;
        Intrinsics.checkNotNullParameter(events, "events");
        Executor executor = C1AE2.LIZIZ;
        final ListCache listCache = (ListCache) aLambdaS647S0200000_46.l1;
        final C1AFH c1afh = (C1AFH) aLambdaS647S0200000_46.l0;
        executor.execute(new Runnable() { // from class: X.1AFI
            @Override // java.lang.Runnable
            public final void run() {
                ALambdaS647S0200000_46.m3143lambda$semisugar$invoke$lambda0$0$0(listCache, events, c1afh, function1, function0);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS647S0200000_46 aLambdaS647S0200000_46, Object obj, Object obj2, Object obj3) {
        C2196101AqT c2196101AqT;
        String str = (String) obj;
        Integer num = (Integer) obj2;
        Long l = (Long) obj3;
        if (str != null) {
            GuideUseLunaNewStyle6Dialog guideUseLunaNewStyle6Dialog = (GuideUseLunaNewStyle6Dialog) aLambdaS647S0200000_46.l1;
            c2196101AqT = new C2196101AqT(str, guideUseLunaNewStyle6Dialog.getRecSongTypeString(), guideUseLunaNewStyle6Dialog.getCollectSongIdList(), num, l, (C2197541Asn) aLambdaS647S0200000_46.l0, null, 64);
        } else {
            c2196101AqT = null;
        }
        ((GuideUseLunaNewStyle6Dialog) aLambdaS647S0200000_46.l1).doDiversionAction("similar_songs", c2196101AqT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS647S0200000_46 aLambdaS647S0200000_46, Object obj, Object obj2, Object obj3) {
        C2FeedArguments.Builder assembleC2FeedForHomeTab = (C2FeedArguments.Builder) obj;
        C0ME3 pageContext = (C0ME3) obj2;
        Intrinsics.checkNotNullParameter(assembleC2FeedForHomeTab, "$this$assembleC2FeedForHomeTab");
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter((InterfaceC2205021BBp) obj3, "<unused var>");
        assembleC2FeedForHomeTab.LIZJ.b = IPadUIService.LIZ.getInstance().LJIIIIZZ().LIZ();
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(new LiveCardUtilsForJingXuan.SmallLandscapeCardPlatformCardGenerator(), new LiveCardUtilsForJingXuan.SmallPortraitCardPlatformCardGenerator(), new LiveCardUtilsForJingXuan.BigCardPlatformCardGenerator());
        AFLambdaS405S0000000_46 bundle = AFLambdaS405S0000000_46.get$arr$(232);
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Bundle bundle2 = new Bundle();
        bundle.invoke(bundle2);
        assembleC2FeedForHomeTab.LJFF = bundle2;
        assembleC2FeedForHomeTab.LIZ = new ALambdaS268S0300000_46((C962050b28) aLambdaS647S0200000_46.l0, pageContext, (MLVideoChannelType) aLambdaS647S0200000_46.l1, 34);
        assembleC2FeedForHomeTab.LIZIZ = new ALambdaS256S0300000_33(arrayListArrayListOf, (ArrayList<AbstractC2204671BAg>) aLambdaS647S0200000_46.l0, (C962050b28) pageContext, (C0ME3) 20);
        assembleC2FeedForHomeTab.LIZLLL = new MLChannelRepository();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS647S0200000_46 aLambdaS647S0200000_46, Object obj, Object obj2, Object obj3) {
        String id;
        String str;
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData;
        String str2;
        MiniLunaPlayParams miniLunaPlayParams;
        C2194421Anl c2194421Anl;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        int iIntValue = ((Number) obj3).intValue();
        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV = ((PlaylistAddSongFragment) aLambdaS647S0200000_46.l1).GV();
        if (musicPlaylistAddSongViewModelGV != null && musicPlaylistAddSongViewModelGV.e) {
            String str3 = "";
            if (zBooleanValue) {
                PlaylistAddSongFragment playlistAddSongFragment = (PlaylistAddSongFragment) aLambdaS647S0200000_46.l1;
                C2187861AdB c2187861AdB = (C2187861AdB) aLambdaS647S0200000_46.l0;
                playlistAddSongFragment.getClass();
                C2194521Anv c2194521Anv = c2187861AdB.LIZIZ;
                if ((c2194521Anv instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194521Anv) != null && (lunaOriginData = mDLunaDataSource.getLunaOriginData()) != null) {
                    NetMediaType netMediaTypeLJII = C2194531Anw.LJII(lunaOriginData);
                    HashMap map = new HashMap();
                    map.put("group_type", C2188451Ae8.LIZ(netMediaTypeLJII));
                    map.put("group_id", lunaOriginData.getPlayableId());
                    map.put("song_id", lunaOriginData.getOriginalID());
                    map.put("from_group_type", "playlist");
                    MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV2 = playlistAddSongFragment.GV();
                    if (musicPlaylistAddSongViewModelGV2 == null || (str2 = musicPlaylistAddSongViewModelGV2.c) == null) {
                        str2 = "";
                    }
                    map.put("from_group_id", str2);
                    map.put("media_type", netMediaTypeLJII.getServerValue());
                    map.put("status", C0IIE.LIZIZ(zBooleanValue2));
                    String requestId = lunaOriginData.getRequestId();
                    if (requestId != null) {
                        str3 = requestId;
                    }
                    map.put("request_id", str3);
                    MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(playlistAddSongFragment.e, DspType.MINI);
                    C2191221Aib c2191221Aib = playlistAddSongFragment.p;
                    if (c2191221Aib == null || (c2194421Anl = c2191221Aib.LIZLLL) == null || (miniLunaPlayParams = c2194421Anl.LJIIJJI()) == null) {
                        miniLunaPlayParams = new MiniLunaPlayParams(null, "", "", "", "", "", "", false, null, null, null, null, null, null, null);
                    }
                    MiniLunaLoggerUtil.LJIIJJI(miniLunaCommonParamsLIZ, miniLunaPlayParams, iIntValue, map);
                    MiniLunaLoggerUtil.LJIIIIZZ(miniLunaCommonParamsLIZ, miniLunaPlayParams, map);
                }
            } else {
                PlaylistAddSongFragment playlistAddSongFragment2 = (PlaylistAddSongFragment) aLambdaS647S0200000_46.l1;
                C2187861AdB c2187861AdB2 = (C2187861AdB) aLambdaS647S0200000_46.l0;
                playlistAddSongFragment2.getClass();
                C2194521Anv c2194521Anv2 = c2187861AdB2.LIZIZ;
                if (c2194521Anv2 == null || (id = c2194521Anv2.getId()) == null) {
                    id = "";
                }
                MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV3 = playlistAddSongFragment2.GV();
                if (musicPlaylistAddSongViewModelGV3 != null && (str = musicPlaylistAddSongViewModelGV3.c) != null) {
                    str3 = str;
                }
                MiniLunaLoggerUtil.LJIJ(id, zBooleanValue2, str3, c2187861AdB2.LJIIIZ, c2187861AdB2.LJI, C2189291AfU.LIZ(playlistAddSongFragment2.e, DspType.MINI));
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: lambda$semisugar$invoke$lambda-0$0$0, reason: not valid java name */
    public static void m3143lambda$semisugar$invoke$lambda0$0$0(ListCache this$0, List events, C1AFH source, Function1 function1, Function0 function0) {
        Throwable second;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(events, "$events");
        Intrinsics.checkNotNullParameter(source, "$source");
        Function2<? super List<? extends ChangeEvent<V>>, Object, Boolean> function2 = this$0.LIZLLL;
        if (function2 != 0 && !function2.invoke(events, source.LIZ).booleanValue()) {
            LogConfig<V> logConfig = this$0.LIZIZ;
            if (logConfig != 0) {
                logConfig.LIZ(this$0.LJIIIIZZ(), Intrinsics.stringPlus("刷新中，禁止操作，操作来源：", source));
            }
            if (function1 != null) {
                function1.invoke(new CommitFilterException());
                return;
            }
            return;
        }
        List<V> list = CollectionsKt___CollectionsKt.toMutableList(this$0.LIZJ);
        if (this$0.LJI(events, source)) {
            this$0.LJIJI(events, function0, source);
            return;
        }
        Intrinsics.checkNotNullParameter(list, "list");
        this$0.LIZJ = list;
        if (function1 == null) {
            return;
        }
        Pair<C1AFH, Throwable> pair = this$0.LJI.LIZIZ;
        if (pair == null) {
            second = null;
        } else {
            second = pair.getSecond();
        }
        function1.invoke(second);
    }
}
