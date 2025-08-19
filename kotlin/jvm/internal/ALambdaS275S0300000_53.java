package kotlin.jvm.internal;

import X.C0JX0;
import X.C19500911Bc;
import com.ss.android.ugc.aweme.dsp.anchor.FeedCreateMusicPlaylistFragment;
import com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateResponse;
import com.ss.android.ugc.aweme.profile.api.ProfileTipsResponse;
import com.ss.android.ugc.aweme.profile.ui.ProfileTipManager;
import com.ss.android.ugc.aweme.profile.ui.RefreshType;
import com.ss.android.ugc.aweme.profile.viewmodel.MyProfileGuideState;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes50.dex */
public class ALambdaS275S0300000_53 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS275S0300000_53 aLambdaS275S0300000_53, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum(CreationDslKt.album(new ALambdaS268S0300000_46((FeedCreateMusicPlaylistFragment) aLambdaS275S0300000_53.l2, (MusicPlaylistCreateResponse) aLambdaS275S0300000_53.l1, (C0JX0) aLambdaS275S0300000_53.l0, 4)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS930S0100000_46((FeedCreateMusicPlaylistFragment) aLambdaS275S0300000_53.l2, 198)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(new ALambdaS922S0100000_38((C0JX0) aLambdaS275S0300000_53.l0, 263)));
        creation.setCallback(CreationDslKt.callback(AFLambdaS413S0000000_53.get$arr$(272)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS275S0300000_53 aLambdaS275S0300000_53, Object obj) {
        MyProfileGuideState updateState = (MyProfileGuideState) obj;
        Intrinsics.checkNotNullParameter(updateState, "$this$updateState");
        ProfileTipManager profileTipManager = (ProfileTipManager) aLambdaS275S0300000_53.l2;
        RefreshType refreshType = (RefreshType) aLambdaS275S0300000_53.l0;
        List<C19500911Bc> listLJJLIIJ = ((ProfileTipsResponse) aLambdaS275S0300000_53.l1).LJJLIIJ();
        long jLJJLIIIJLLLLLLLZ = ((ProfileTipsResponse) aLambdaS275S0300000_53.l1).LJJLIIIJLLLLLLLZ();
        profileTipManager.getClass();
        if (refreshType == RefreshType.NONE) {
            return updateState.copy(updateState.hasGuideShowed, updateState.postListHasLoaded, updateState.avatarHasLoaded, updateState.hasSurveyDetermined, updateState.surveyData, updateState.safeInfoNoticeMsg, updateState.currentDownloadSetting, updateState.vcdGuideLoaded, updateState.vcdGuideData, updateState.hasPermissionPopUp, updateState.needCheckI18nRecommendUserDialog, updateState.shouldShowFavoritePrivacy, updateState.hasEntered, Boolean.TRUE, Boolean.FALSE, listLJJLIIJ, jLJJLIIIJLLLLLLLZ);
        }
        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(updateState.getProfileTip());
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10)), 16));
        for (Object obj2 : listFilterNotNull) {
            linkedHashMap.put(Integer.valueOf(((C19500911Bc) obj2).LIZJ()), obj2);
        }
        List listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(listLJJLIIJ);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull2, 10)), 16));
        for (Object obj3 : listFilterNotNull2) {
            linkedHashMap2.put(Integer.valueOf(((C19500911Bc) obj3).LIZJ()), obj3);
        }
        List<C19500911Bc> list = CollectionsKt___CollectionsKt.toList(MapsKt__MapsKt.plus(linkedHashMap, linkedHashMap2).values());
        Boolean bool = Boolean.TRUE;
        return updateState.copy(updateState.hasGuideShowed, updateState.postListHasLoaded, updateState.avatarHasLoaded, updateState.hasSurveyDetermined, updateState.surveyData, updateState.safeInfoNoticeMsg, updateState.currentDownloadSetting, updateState.vcdGuideLoaded, updateState.vcdGuideData, updateState.hasPermissionPopUp, updateState.needCheckI18nRecommendUserDialog, updateState.shouldShowFavoritePrivacy, updateState.hasEntered, bool, bool, list, jLJJLIIIJLLLLLLLZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS275S0300000_53(ProfileTipManager profileTipManager, RefreshType refreshType, ProfileTipsResponse profileTipsResponse, int i) {
        super(1);
        this.$t = i;
        this.l2 = profileTipManager;
        this.l0 = refreshType;
        this.l1 = profileTipsResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS275S0300000_53(FeedCreateMusicPlaylistFragment feedCreateMusicPlaylistFragment, MusicPlaylistCreateResponse musicPlaylistCreateResponse, C0JX0 c0jx0, int i) {
        super(1);
        this.$t = i;
        this.l2 = feedCreateMusicPlaylistFragment;
        this.l1 = musicPlaylistCreateResponse;
        this.l0 = c0jx0;
    }
}
