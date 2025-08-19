package kotlin.jvm.internal;

import X.C11I7;
import X.C1B5U;
import X.C1BOO;
import X.C2190661Ahh;
import X.C2208461BOv;
import X.C806920VeJ;
import android.content.Context;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerInfo;
import com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesState;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.dsp.collect.MixCollectionInfo;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicCollectListResponse;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicMixedCollectionsResponse;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailResponse;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent;
import com.ss.android.ugc.aweme.homepage.tab.ab.HpHomeDataProcessOptExp;
import com.ss.android.ugc.aweme.miniluna.idl.media.GetTrackResponse;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.FlatMixedItemInfo;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.GetCreatedPlaylistsResponse;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.GetMixCollectionResponse;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.NetPlaylist;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class AFLambdaS460S0000000_46 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(12);
    public final int $t;

    public static AFLambdaS460S0000000_46 get$arr$(int i) {
        AFLambdaS460S0000000_46 aFLambdaS460S0000000_46 = (AFLambdaS460S0000000_46) arr$.get(i);
        if (aFLambdaS460S0000000_46 != null) {
            return aFLambdaS460S0000000_46;
        }
        arr$.compareAndSet(i, null, new AFLambdaS460S0000000_46(i));
        return (AFLambdaS460S0000000_46) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS460S0000000_46(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS460S0000000_46 aFLambdaS460S0000000_46, Object obj, Object obj2) {
        Context context = (Context) obj;
        C2FeedConfig config = (C2FeedConfig) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS460S0000000_46 aFLambdaS460S0000000_46, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS460S0000000_46 aFLambdaS460S0000000_46, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS460S0000000_46 aFLambdaS460S0000000_46, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS460S0000000_46 aFLambdaS460S0000000_46, Object obj, Object obj2) {
        return Integer.valueOf((int) (((GameStickerInfo) obj).getStickerRecordId() - ((GameStickerInfo) obj2).getStickerRecordId()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS460S0000000_46 aFLambdaS460S0000000_46, Object obj, Object obj2) {
        MusicCollectListResponse t1 = (MusicCollectListResponse) obj;
        MusicMixedCollectionsResponse t2 = (MusicMixedCollectionsResponse) obj2;
        Intrinsics.checkNotNullParameter(t1, "t1");
        Intrinsics.checkNotNullParameter(t2, "t2");
        return TuplesKt.to(t1, t2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS460S0000000_46 aFLambdaS460S0000000_46, Object obj, Object obj2) {
        MusicCollectListResponse t1 = (MusicCollectListResponse) obj;
        MusicMixedCollectionsResponse t2 = (MusicMixedCollectionsResponse) obj2;
        Intrinsics.checkNotNullParameter(t1, "t1");
        Intrinsics.checkNotNullParameter(t2, "t2");
        return TuplesKt.to(t1, t2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS460S0000000_46 aFLambdaS460S0000000_46, Object obj, Object obj2) {
        return Integer.valueOf(((C1B5U) obj2).LIZ.getPriority() - ((C1B5U) obj).LIZ.getPriority());
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS460S0000000_46 aFLambdaS460S0000000_46, Object obj, Object obj2) {
        GetTrackResponse t1 = (GetTrackResponse) obj;
        MusicPlaylistDetailResponse t2 = (MusicPlaylistDetailResponse) obj2;
        Intrinsics.checkNotNullParameter(t1, "t1");
        Intrinsics.checkNotNullParameter(t2, "t2");
        return TuplesKt.to(t1, t2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS460S0000000_46 aFLambdaS460S0000000_46, Object obj, Object obj2) {
        final C1BOO newData = (C1BOO) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(newData, "newData");
        if (Intrinsics.areEqual(HpHomeDataProcessOptExp.LIZ().LIZLLL(), Boolean.TRUE)) {
            C2208461BOv c2208461BOv = C2208461BOv.LIZ;
            C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("applyAsyncProcessNewData start, newData ");
            sb.append(newData);
            c806920VeJ.LIZLLL("HomeTabDataSource", StringBuilderCache.release(sb));
            AtomicInteger atomicInteger = C2208461BOv.LJIIIZ;
            if (iIntValue != atomicInteger.get()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("applyAsyncProcessNewData version ");
                sb2.append(iIntValue);
                sb2.append(", homeTabDataVersion ");
                sb2.append(atomicInteger.get());
                sb2.append(", ignore.");
                c806920VeJ.LIZLLL("HomeTabDataSource", StringBuilderCache.release(sb2));
            } else if (C2208461BOv.LJI()) {
                c806920VeJ.LIZLLL("HomeTabDataSource", "applyAsyncProcessNewData has new data, ignore.");
            } else {
                c806920VeJ.LIZLLL("HomeTabDataSource", "applyAsyncProcessNewData start hotSwitchAfterDataProcess");
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BOz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2208461BOv c2208461BOv2 = C2208461BOv.LIZ;
                        C2208461BOv.LIZIZ = newData;
                        C2208461BOv.LJIIIZ.incrementAndGet();
                        C1BOW c1bow = C1BOW.LIZ;
                        C1BOO data = C2208461BOv.LIZIZ;
                        c1bow.getClass();
                        Intrinsics.checkNotNullParameter(data, "data");
                        c1bow.refresh();
                        C1BOW.LIZIZ = data;
                        c1bow.LJIJJLI(null, null);
                        C2208461BOv c2208461BOv3 = C2208461BOv.LIZ;
                        C2208461BOv.LJI = null;
                        C2208461BOv.LJII = null;
                        C2208461BOv.LJFF = -1;
                        C2208461BOv.LJIIIIZZ = null;
                        C2208461BOv.LJIIIZ();
                        List listLIZ = C2208281BOd.LIZ();
                        List<MultiTabChangeEvent> list = C2208361BOl.LIZ;
                        C2208361BOl.LJFF(listLIZ, MultiTabChangeEvent.Reason.DATA_PROCESS_FINISH, new C781740Uen(null, null, 3), C2208461BOv.LJ, null, 16);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS460S0000000_46 aFLambdaS460S0000000_46, Object obj, Object obj2) {
        ProfileNaviMultipleRolesState execute = (ProfileNaviMultipleRolesState) obj;
        Async it = (Async) obj2;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        Intrinsics.checkNotNullParameter(it, "it");
        return execute.copy(execute.enterMultiRoles, execute.allActions, execute.selectedAction, execute.lastAction, execute.allRoles, execute.searchedRoles, execute.selectedRoles, execute.backgrounds, execute.selectedBg, execute.resetBg, execute.rolesChangeFinished, execute.enterFrom, execute.enterMethod, execute.enterRoles, execute.changeClothes, execute.backgroundKey, execute.actionPoseKey, execute.landingFriendPageFlag, execute.isEditorFinish, execute.changeFriendsVisible, execute.changeBackgroundVisible, execute.switchDefaultActionToast, execute.exclusiveGroups, execute.mentions, execute.hashtags, new C11I7<>(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS460S0000000_46 aFLambdaS460S0000000_46, Object obj, Object obj2) {
        Pair pair;
        GetCreatedPlaylistsResponse t1 = (GetCreatedPlaylistsResponse) obj;
        GetMixCollectionResponse t2 = (GetMixCollectionResponse) obj2;
        Intrinsics.checkNotNullParameter(t1, "t1");
        Intrinsics.checkNotNullParameter(t2, "t2");
        int i = t1.status_code;
        if (i == 0) {
            if (t2.status_code == 0) {
                MusicMixedCollectionsResponse musicMixedCollectionsResponse = new MusicMixedCollectionsResponse();
                musicMixedCollectionsResponse.setMixedPlaylist(new ArrayList<>());
                List<NetPlaylist> listLJJLIIIJLJLI = t1.LJJLIIIJLJLI();
                if (listLJJLIIIJLJLI != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJLIIIJLJLI, 10));
                    Iterator<T> it = listLJJLIIIJLJLI.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new MixCollectionInfo("playlist", null, C2190661Ahh.LJII((NetPlaylist) it.next())));
                    }
                    ArrayList<MixCollectionInfo> mixedPlaylist = musicMixedCollectionsResponse.getMixedPlaylist();
                    if (mixedPlaylist != null) {
                        mixedPlaylist.addAll(arrayList);
                    }
                }
                List<FlatMixedItemInfo> listLJJLIIIJLJLI2 = t2.LJJLIIIJLJLI();
                if (listLJJLIIIJLJLI2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it2 = listLJJLIIIJLJLI2.iterator();
                    while (it2.hasNext()) {
                        NetPlaylist playlist = ((FlatMixedItemInfo) it2.next()).getPlaylist();
                        if (playlist != null) {
                            arrayList2.add(new MixCollectionInfo("playlist", null, C2190661Ahh.LJII(playlist)));
                        }
                    }
                    ArrayList<MixCollectionInfo> mixedPlaylist2 = musicMixedCollectionsResponse.getMixedPlaylist();
                    if (mixedPlaylist2 != null) {
                        mixedPlaylist2.addAll(arrayList2);
                    }
                }
                return musicMixedCollectionsResponse;
            }
            pair = TuplesKt.to(Integer.valueOf(t2.status_code), t2.message);
        } else {
            pair = TuplesKt.to(Integer.valueOf(i), t1.message);
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        String str = (String) pair.getSecond();
        MusicMixedCollectionsResponse musicMixedCollectionsResponse2 = new MusicMixedCollectionsResponse();
        musicMixedCollectionsResponse2.status_code = iIntValue;
        musicMixedCollectionsResponse2.message = str;
        return musicMixedCollectionsResponse2;
    }
}
