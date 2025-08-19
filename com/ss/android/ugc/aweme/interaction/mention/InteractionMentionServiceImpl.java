package com.ss.android.ugc.aweme.interaction.mention;

import X.C2238541Ccj;
import X.C2239511CeI;
import X.C2243951ClS;
import X.C2244061Cld;
import X.C2244151Clm;
import X.C2244161Cln;
import X.InterfaceC1062900den;
import X.InterfaceC2238521Cch;
import X.InterfaceC2243931ClQ;
import Y.AFunctionS7S1100100_48;
import android.content.Context;
import com.ss.android.ugc.aweme.friends.model.SugFriendsResponse;
import com.ss.android.ugc.aweme.friends.model.SummonFriendItem;
import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import com.ss.android.ugc.aweme.interaction.api.mention.IInteractionMentionService;
import com.ss.android.ugc.aweme.interaction.api.mention.IMentionView;
import com.ss.android.ugc.aweme.interaction.mention.api.MentionFriendApi;
import com.ss.android.ugc.aweme.interaction.mention.api.MentionSearchApi;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes44.dex */
public final class InteractionMentionServiceImpl implements IInteractionMentionService {
    public static volatile InteractionMentionServiceImpl LIZ;

    public static InteractionMentionServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (InteractionMentionServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new InteractionMentionServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IInteractionMentionService
    public final Observable<SummonFriendList> LIZLLL(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Observable<SummonFriendList> observableLIZ = MentionFriendApi.LIZ(keyword, null, "90280");
        Intrinsics.checkNotNullExpressionValue(observableLIZ, "queryFriendsWithSugForComment(...)");
        return observableLIZ;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IInteractionMentionService
    public final InterfaceC2238521Cch LJ(Context context, C2238541Ccj param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return new C2239511CeI(context, param);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IInteractionMentionService
    public final SummonFriendList LIZ(String str, List list) throws JSONException {
        int size;
        MentionFriendApi.SugFriendsService sugFriendsService = MentionFriendApi.LIZ;
        SugFriendsResponse sugFriendsResponseBody = MentionFriendApi.LIZ.searchSugFriendsForPublish(str, C2244151Clm.LIZJ(list), 20L).execute().body();
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        SummonFriendList summonFriendListLIZ = C2244151Clm.LIZ(str, 20L, size, sugFriendsResponseBody);
        Intrinsics.checkNotNullExpressionValue(summonFriendListLIZ, "searchFriendsWithSugForPublish(...)");
        return summonFriendListLIZ;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IInteractionMentionService
    public final InterfaceC2243931ClQ getMentionPresenterForPublish(int i, String groupId, IMentionView view) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(view, "view");
        if (i == 1) {
            C2244161Cln c2244161Cln = new C2244161Cln(view);
            C2244061Cld strategy = C2243951ClS.LIZ(1, groupId, "publish");
            Intrinsics.checkNotNullParameter(strategy, "strategy");
            c2244161Cln.LIZ = strategy;
            strategy.LIZIZ(c2244161Cln);
            return c2244161Cln;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IInteractionMentionService
    public final Observable<SummonFriendList> LIZIZ(boolean z, String str, SummonFriendList summonFriendList, long j) throws JSONException {
        List<SummonFriendItem> items;
        Observable<SummonFriendList> observableObserveOn;
        MentionSearchApi.SugService sugService = MentionSearchApi.LIZ;
        if (summonFriendList == null) {
            items = null;
        } else {
            items = summonFriendList.getItems();
        }
        String strLIZJ = C2244151Clm.LIZJ(items);
        if (z) {
            observableObserveOn = MentionSearchApi.LIZ.searchFilterBlackList(str, strLIZJ, j).map(new AFunctionS7S1100100_48(summonFriendList, str, j, 2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        } else {
            observableObserveOn = MentionSearchApi.LIZ.searchNotFilterBlackList(str, strLIZJ, j).map(new AFunctionS7S1100100_48(summonFriendList, str, j, 3)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        }
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "queryUser(...)");
        return observableObserveOn;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IInteractionMentionService
    public final InterfaceC1062900den LIZJ(int i, int i2, String groupId, IMentionView view) {
        C2244061Cld strategy;
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(view, "view");
        if (i == 1) {
            C2244161Cln c2244161Cln = new C2244161Cln(view);
            if (i2 != 1) {
                if (i2 != 2 && i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            strategy = C2243951ClS.LIZ(4, groupId, "forward");
                        }
                    } else {
                        strategy = C2243951ClS.LIZ(2, groupId, "profile_user");
                    }
                } else {
                    strategy = C2243951ClS.LIZ(0, "", "");
                }
            } else {
                strategy = C2243951ClS.LIZ(2, groupId, "comment_user");
            }
            Intrinsics.checkNotNullParameter(strategy, "strategy");
            c2244161Cln.LIZ = strategy;
            strategy.LIZIZ(c2244161Cln);
            return c2244161Cln;
        }
        return null;
    }
}
