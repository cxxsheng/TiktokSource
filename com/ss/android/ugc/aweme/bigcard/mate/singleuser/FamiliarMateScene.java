package com.ss.android.ugc.aweme.bigcard.mate.singleuser;

import X.InterfaceC19365210il;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateCardProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.profile.model.RecLargeCardUserExtra;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.recuser.core.model.RecUserRepository;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

/* loaded from: classes33.dex */
public final class FamiliarMateScene implements InterfaceC19365210il {
    public static Aweme LIZJ;
    public static final FamiliarMateScene LIZ = new FamiliarMateScene();
    public static int LIZIZ = -1;
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS336S0000000_38.get$arr$(67));

    @Override // X.InterfaceC19365210il
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC19365210il
    public final int getAwemeType() {
        return ReportExperiment.REPORT_RANDOM_MAX;
    }

    @Override // X.InterfaceC19365210il
    public final RelationItemViewMobParams getMobParams() {
        return (RelationItemViewMobParams) LIZLLL.getValue();
    }

    @Override // X.InterfaceC19365210il
    public final void onViewHolderSelected(int i) {
        LIZIZ = i;
    }

    @Override // X.InterfaceC19365210il
    public final User LIZ(boolean z) {
        FamiliarFeedMateCardProvider familiarFeedMateCardProvider = FamiliarFeedMateCardProvider.LIZ;
        ArrayList arrayList = new ArrayList();
        while (true) {
            int i = FamiliarFeedMateCardProvider.LJ;
            if (i < 0) {
                break;
            }
            List<User> list = FamiliarFeedMateCardProvider.LIZJ;
            if (i >= ((ArrayList) list).size()) {
                break;
            }
            int i2 = FamiliarFeedMateCardProvider.LJ;
            FamiliarFeedMateCardProvider.LJ = i2 + 1;
            User user = (User) CollectionsKt___CollectionsKt.getOrNull(list, i2);
            if (user != null && !CollectionsKt___CollectionsKt.contains(FamiliarFeedMateCardProvider.LIZIZ, user.getUid())) {
                FamiliarFeedMateCardProvider.LJI(1);
                user.setRecLargeCardUserExtra(new RecLargeCardUserExtra(i2, z, "default"));
                arrayList.add(user);
                break;
            }
        }
        if (z && ((ArrayList) FamiliarFeedMateCardProvider.LIZJ).size() - FamiliarFeedMateCardProvider.LJ <= 5) {
            Lazy lazy = FamiliarFeedMateCardProvider.LJIIIZ;
            if (((RecUserRepository) lazy.getValue()).LIZLLL()) {
                ((RecUserRepository) lazy.getValue()).LJ();
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((User) it.next()).getNickname());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCardNextUsers: result nicknameList=");
        sb.append(arrayList2);
        sb.append(", mIndex=");
        sb.append(FamiliarFeedMateCardProvider.LJ);
        sb.append(", mUserList.size=");
        sb.append(((ArrayList) FamiliarFeedMateCardProvider.LIZJ).size());
        RelationLog.i("FamiliarFeedMateCardProvider", StringBuilderCache.release(sb));
        FamiliarFeedMateCardProvider.LIZLLL = 0;
        return (User) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
    }
}
