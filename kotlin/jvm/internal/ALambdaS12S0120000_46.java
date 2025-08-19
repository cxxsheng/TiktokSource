package kotlin.jvm.internal;

import X.C2188301Adt;
import X.C2189391Afe;
import com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesState;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.dsp.anchor.FeedMusicPlaylistDetailFragmentViewModel;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicMixedCollectionsResponse;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectStatus;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.MusicPlaylistChangeDispatcher;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.PlaylistChangeActionEnum;
import com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes42.dex */
public class ALambdaS12S0120000_46 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;
    public boolean z2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS12S0120000_46 aLambdaS12S0120000_46, Object obj) {
        MusicMixedCollectionsResponse musicMixedCollectionsResponse = (MusicMixedCollectionsResponse) obj;
        if (aLambdaS12S0120000_46.z1 && !aLambdaS12S0120000_46.z2) {
            ((C2189391Afe) aLambdaS12S0120000_46.l0).d.postValue(Boolean.FALSE);
        }
        ((C2189391Afe) aLambdaS12S0120000_46.l0).c.postValue(musicMixedCollectionsResponse);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS12S0120000_46 aLambdaS12S0120000_46, Object obj) {
        if (aLambdaS12S0120000_46.z1) {
            ((BaseMusicCardPlaylistViewModel) aLambdaS12S0120000_46.l0).f.postValue(1);
        } else if (aLambdaS12S0120000_46.z2) {
            ((BaseMusicCardPlaylistViewModel) aLambdaS12S0120000_46.l0).c.postValue(Boolean.TRUE);
        }
        ((BaseMusicCardPlaylistViewModel) aLambdaS12S0120000_46.l0).h.postValue(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS12S0120000_46 aLambdaS12S0120000_46, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        if (aLambdaS12S0120000_46.z1 && !aLambdaS12S0120000_46.z2) {
            ((C2189391Afe) aLambdaS12S0120000_46.l0).d.postValue(Boolean.FALSE);
        }
        ((C2189391Afe) aLambdaS12S0120000_46.l0).n.postValue(Boolean.TRUE);
        C2188301Adt c2188301Adt = C2188301Adt.LIZIZ;
        String simpleName = ((C2189391Afe) aLambdaS12S0120000_46.l0).getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        Intrinsics.checkNotNull(th);
        c2188301Adt.getClass();
        c2188301Adt.LJFF(simpleName, -1, false, false, C2188301Adt.LJ(th), -1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S0120000_46 aLambdaS12S0120000_46, Object obj) {
        ProfileNaviMultipleRolesState setState = (ProfileNaviMultipleRolesState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Set<UserStruct> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(setState.getSelectedRoles());
        boolean z = aLambdaS12S0120000_46.z1;
        boolean z2 = aLambdaS12S0120000_46.z2;
        UserStruct userStruct = (UserStruct) aLambdaS12S0120000_46.l0;
        if (z) {
            if (z2) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : mutableSet) {
                    if (!Intrinsics.areEqual(((UserStruct) obj2).getUid(), userStruct.getUid())) {
                        arrayList.add(obj2);
                    }
                }
                mutableSet.add(userStruct);
            } else {
                mutableSet.clear();
                mutableSet.add(userStruct);
            }
        } else {
            CollectionsKt__MutableCollectionsKt.removeAll(mutableSet, new ALambdaS926S0100000_42(userStruct, 106));
        }
        return setState.copy(setState.enterMultiRoles, setState.allActions, setState.selectedAction, setState.lastAction, setState.allRoles, setState.searchedRoles, mutableSet, setState.backgrounds, setState.selectedBg, setState.resetBg, setState.rolesChangeFinished, setState.enterFrom, setState.enterMethod, setState.enterRoles, setState.changeClothes, setState.backgroundKey, setState.actionPoseKey, setState.landingFriendPageFlag, setState.isEditorFinish, setState.changeFriendsVisible, setState.changeBackgroundVisible, setState.switchDefaultActionToast, setState.exclusiveGroups, setState.mentions, setState.hashtags, setState.fetchExtraUsers);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S0120000_46 aLambdaS12S0120000_46, Object obj) {
        int i = -1;
        if (((BaseResponse) obj).status_code != 0) {
            ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS12S0120000_46.l0).j.postValue(Boolean.valueOf(aLambdaS12S0120000_46.z2));
            ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS12S0120000_46.l0).n.postValue(-1);
        } else {
            FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel = (FeedMusicPlaylistDetailFragmentViewModel) aLambdaS12S0120000_46.l0;
            SongListInfo songListInfo = feedMusicPlaylistDetailFragmentViewModel.l;
            if (songListInfo != null) {
                boolean z = aLambdaS12S0120000_46.z1;
                songListInfo.setCollected(z);
                if (songListInfo.getCollectedCount() != -1) {
                    long collectedCount = songListInfo.getCollectedCount();
                    if (z) {
                        i = 1;
                    }
                    songListInfo.setCollectedCount(collectedCount + i);
                }
                Lazy lazy = MusicPlaylistChangeDispatcher.LIZ;
                MusicPlaylistChangeDispatcher.LIZ(feedMusicPlaylistDetailFragmentViewModel.d, songListInfo, PlaylistChangeActionEnum.COLLECT_STATUS_CHANGE);
            }
            if (aLambdaS12S0120000_46.z1) {
                FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel2 = (FeedMusicPlaylistDetailFragmentViewModel) aLambdaS12S0120000_46.l0;
                MusicLoggerUtil.LJIJ(feedMusicPlaylistDetailFragmentViewModel2.l, feedMusicPlaylistDetailFragmentViewModel2.d, feedMusicPlaylistDetailFragmentViewModel2.o, feedMusicPlaylistDetailFragmentViewModel2.p, feedMusicPlaylistDetailFragmentViewModel2.x, feedMusicPlaylistDetailFragmentViewModel2.y);
            } else {
                FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel3 = (FeedMusicPlaylistDetailFragmentViewModel) aLambdaS12S0120000_46.l0;
                MusicLoggerUtil.LJIIL(feedMusicPlaylistDetailFragmentViewModel3.l, feedMusicPlaylistDetailFragmentViewModel3.d, feedMusicPlaylistDetailFragmentViewModel3.o, feedMusicPlaylistDetailFragmentViewModel3.p, feedMusicPlaylistDetailFragmentViewModel3.x, feedMusicPlaylistDetailFragmentViewModel3.y);
            }
            if (aLambdaS12S0120000_46.z1) {
                ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS12S0120000_46.l0).n.postValue(Integer.valueOf(CollectStatus.COLLECTED.getStatusValue()));
            } else {
                ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS12S0120000_46.l0).n.postValue(Integer.valueOf(CollectStatus.UNCOLLECTED.getStatusValue()));
            }
        }
        FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel4 = (FeedMusicPlaylistDetailFragmentViewModel) aLambdaS12S0120000_46.l0;
        SongListInfo songListInfo2 = feedMusicPlaylistDetailFragmentViewModel4.l;
        if (songListInfo2 != null) {
            feedMusicPlaylistDetailFragmentViewModel4.r.postValue(Long.valueOf(songListInfo2.getCollectedCount()));
        }
        ((FeedMusicPlaylistDetailFragmentViewModel) aLambdaS12S0120000_46.l0).s.postValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S0120000_46(FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedMusicPlaylistDetailFragmentViewModel;
        this.z2 = z;
        this.z1 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S0120000_46(boolean z, boolean z2, C2189391Afe c2189391Afe, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.z2 = z2;
        this.l0 = c2189391Afe;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S0120000_46(boolean z, BaseMusicCardPlaylistViewModel baseMusicCardPlaylistViewModel, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = baseMusicCardPlaylistViewModel;
        this.z2 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S0120000_46(boolean z, boolean z2, UserStruct userStruct, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.z2 = z2;
        this.l0 = userStruct;
    }
}
