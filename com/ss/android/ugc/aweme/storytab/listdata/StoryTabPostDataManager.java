package com.ss.android.ugc.aweme.storytab.listdata;

import X.C1232390i4A;
import X.C19311410a5;
import X.C19357610hX;
import X.C1D04;
import X.C1D0C;
import X.C1D0F;
import X.C1D0G;
import X.C1D0H;
import X.C1D0I;
import X.C1D0J;
import X.C1D0P;
import X.C1D0Q;
import X.C1D0R;
import X.C2253271D1e;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.UserItem;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.ApplyMateEvent;
import com.ss.android.ugc.aweme.storytab.data.Story24FeedListResp;
import com.ss.android.ugc.aweme.storytab.logic.publish.StoryTabPublishManager;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.ALambdaS97S1000000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes44.dex */
public final class StoryTabPostDataManager {
    public static final /* synthetic */ int LJI = 0;
    public final User LIZ;
    public final StoryFeedPageLoader LJ;
    public final C1D0G LIZIZ = new C1D0G();
    public final MutableLiveData<C1D0I> LIZJ = new MutableLiveData<>();
    public final MutableLiveData<C1D0Q> LIZLLL = new MutableLiveData<>();
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(344));

    public static List LJ() {
        List<C1D04> listLIZIZ = StoryTabPublishManager.LIZIZ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
        for (C1D04 c1d04 : listLIZIZ) {
            C1D0C c1d0c = new C1D0C(null, null);
            c1d0c.LIZJ = c1d04;
            arrayList.add(c1d0c);
        }
        return arrayList;
    }

    public final boolean LJI() {
        Iterator it = ((ArrayList) this.LIZIZ.LIZ).iterator();
        int iLIZ = 0;
        while (it.hasNext()) {
            iLIZ += ((C1D0J) it.next()).LIZ();
        }
        if (iLIZ != 0) {
            return false;
        }
        return true;
    }

    public final boolean LJII() {
        String uid;
        if (AccountProxyService.userService().isLogin()) {
            User user = this.LIZ;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            if (Intrinsics.areEqual(uid, AccountProxyService.userService().getCurUserId())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final List<Aweme> LIZLLL() {
        C1D0F c1d0f;
        ArrayList arrayList = new ArrayList();
        for (C1D0J c1d0j : this.LIZIZ.LIZ) {
            if ((c1d0j instanceof C1D0F) && (c1d0f = (C1D0F) c1d0j) != null) {
                List<C1D0C> list = c1d0f.LIZ;
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    Aweme aweme = ((C1D0C) it.next()).LIZ;
                    if (aweme != null) {
                        arrayList2.add(aweme);
                    }
                }
                arrayList.addAll(arrayList2);
            }
        }
        return arrayList;
    }

    public final void LJIIJJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh, isLoading:");
        sb.append(this.LIZLLL.getValue() instanceof C1D0R);
        C2253271D1e.LJ("post_data", StringBuilderCache.release(sb));
        if (this.LIZLLL.getValue() instanceof C1D0R) {
            return;
        }
        this.LIZLLL.postValue(new C1D0R());
        if (LJII() && LJI() && LJII()) {
            List listLJ = LJ();
            ArrayList arrayList = (ArrayList) listLJ;
            if (!arrayList.isEmpty()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("refresh notifyPublishItemLoaded first:");
                sb2.append(arrayList.size());
                C2253271D1e.LJ("post_data", StringBuilderCache.release(sb2));
                this.LIZLLL.setValue(new C1D0P(true));
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(listLJ);
                this.LIZIZ.LIZLLL(C1D0H.LIZ(arrayList2));
                LJIIJ(this);
            }
        }
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.LJFF.getValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new StoryTabPostDataManager$refresh$1(this, null), 2, null);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDislikeUserEvent(C19357610hX event) {
        String uid;
        Intrinsics.checkNotNullParameter(event, "event");
        User user = event.LIZ;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        LJIIIIZZ(uid);
    }

    public StoryTabPostDataManager(User user) {
        this.LIZ = user;
        this.LJ = new StoryFeedPageLoader(user);
    }

    public final void LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C1D0G c1d0g = this.LIZIZ;
        c1d0g.getClass();
        boolean zLIZ = c1d0g.LIZ(new ALambdaS932S0100000_48(aweme, 457));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deletePost, aid:");
        sb.append(aweme.getAid());
        sb.append(", ret:");
        sb.append(zLIZ);
        C2253271D1e.LJ("post_operate", StringBuilderCache.release(sb));
        if (zLIZ) {
            LJIIJ(this);
        }
    }

    public final void LJIIIIZZ(String str) {
        String uid;
        if (str != null) {
            User user = this.LIZ;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            if (Intrinsics.areEqual(str, uid)) {
                RelationLog.i("story_tab_data_rec", "clearAddMate for aweme");
                Iterator<Aweme> it = LIZLLL().iterator();
                while (it.hasNext()) {
                    it.next().showAddMateBtn = false;
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDislikeUserEvent(ApplyMateEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<T> it = event.LIZ().iterator();
        while (it.hasNext()) {
            LJIIIIZZ(((C19311410a5) it.next()).LIZLLL());
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDislikeUserEvent(C1232390i4A event) {
        String uid;
        Intrinsics.checkNotNullParameter(event, "event");
        User user = event.LIZ;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        LJIIIIZZ(uid);
    }

    public static void LJIIJ(StoryTabPostDataManager storyTabPostDataManager) {
        boolean z;
        int size;
        C1D0F c1d0f;
        List<C1D0C> list;
        C1D0F c1d0f2;
        List<C1D0C> list2;
        C1D0F c1d0f3;
        List<C1D0C> list3;
        C1D0C c1d0c;
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) storyTabPostDataManager.LIZIZ.LIZ);
        MutableLiveData<C1D0I> mutableLiveData = storyTabPostDataManager.LIZJ;
        C1D0I c1d0i = new C1D0I(mutableList);
        C1D0J c1d0j = (C1D0J) CollectionsKt___CollectionsKt.firstOrNull((List) storyTabPostDataManager.LIZIZ.LIZ);
        boolean z2 = false;
        if (c1d0j != null && (c1d0j instanceof C1D0F) && (c1d0f3 = (C1D0F) c1d0j) != null && (list3 = c1d0f3.LIZ) != null && (c1d0c = (C1D0C) CollectionsKt___CollectionsKt.firstOrNull((List) list3)) != null && c1d0c.LIZIZ != null) {
            z = true;
        } else {
            z = false;
        }
        c1d0i.LIZIZ = z;
        List<C1D0J> list4 = storyTabPostDataManager.LIZIZ.LIZ;
        if (list4 != null) {
            Iterator it = ((ArrayList) list4).iterator();
            boolean z3 = false;
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    C1D0J c1d0j2 = (C1D0J) it.next();
                    boolean z4 = c1d0j2 instanceof C1D0F;
                    if (z4 && (c1d0f2 = (C1D0F) c1d0j2) != null && (list2 = c1d0f2.LIZ) != null) {
                        size = list2.size();
                    } else {
                        size = 0;
                    }
                    i += size;
                    if (i > SettingsManager.getInstance().getIntValue("not_mate_can_see_story_count", 3)) {
                        break;
                    }
                    if (z4 && (c1d0f = (C1D0F) c1d0j2) != null && (list = c1d0f.LIZ) != null) {
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext()) {
                            Aweme aweme = ((C1D0C) it2.next()).LIZ;
                            if (aweme != null && aweme.isStrangerStory == 1) {
                                z3 = true;
                            }
                        }
                    }
                } else {
                    z2 = z3;
                    break;
                }
            }
        }
        c1d0i.LIZJ = z2;
        mutableLiveData.setValue(c1d0i);
    }

    public final boolean LIZIZ(String publishId, boolean z) {
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        C1D0G c1d0g = this.LIZIZ;
        c1d0g.getClass();
        boolean zLIZ = c1d0g.LIZ(new ALambdaS97S1000000_48(publishId, 5));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deletePublishItem , publishId:");
        sb.append(publishId);
        sb.append(", ret:");
        sb.append(zLIZ);
        C2253271D1e.LJ("post_operate", StringBuilderCache.release(sb));
        if (zLIZ && z) {
            LJIIJ(this);
        }
        return zLIZ;
    }

    public static List LIZJ(List list, List list2) {
        boolean z;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (list2 != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C1D0C(null, (UserItem) it.next()));
                }
                return arrayList;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new C1D0C((Aweme) it2.next(), null));
        }
        return arrayList2;
    }

    public final void LJIIIZ(Object obj, boolean z) {
        Object obj2;
        if (Result.m1872isFailureimpl(obj)) {
            obj2 = null;
        } else {
            obj2 = obj;
        }
        Story24FeedListResp story24FeedListResp = (Story24FeedListResp) obj2;
        if (Result.m1873isSuccessimpl(obj) && story24FeedListResp != null) {
            this.LIZLLL.setValue(new C1D0P(!story24FeedListResp.getHasMore()));
            ArrayList arrayList = new ArrayList();
            if (LJII() && z) {
                C1D0C c1d0c = new C1D0C(null, null);
                c1d0c.LIZLLL = true;
                arrayList.add(0, c1d0c);
                C2253271D1e.LJ("post_data", "refresh result, add shootItem");
            }
            if (LJII() && z && LJII()) {
                List listLJ = LJ();
                arrayList.addAll(listLJ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("refresh result, add publish:");
                sb.append(((ArrayList) listLJ).size());
                C2253271D1e.LJ("post_data", StringBuilderCache.release(sb));
            }
            arrayList.addAll(LIZJ(story24FeedListResp.getAwemeList(), story24FeedListResp.LJJLIIIJLLLLLLLZ()));
            List<? extends C1D0J> listLIZ = C1D0H.LIZ(arrayList);
            if (z) {
                this.LIZIZ.LIZLLL(listLIZ);
            } else {
                this.LIZIZ.LIZJ(listLIZ);
            }
            LJIIJ(this);
            return;
        }
        MutableLiveData<C1D0Q> mutableLiveData = this.LIZLLL;
        final Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl == null) {
            thM1869exceptionOrNullimpl = new RuntimeException("resp null");
        }
        mutableLiveData.setValue(new C1D0Q(thM1869exceptionOrNullimpl) { // from class: X.1D0O
            public final Throwable LIZ;

            public final String toString() {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("error:");
                sb2.append(this.LIZ.getMessage());
                return StringBuilderCache.release(sb2);
            }

            {
                Intrinsics.checkNotNullParameter(thM1869exceptionOrNullimpl, "error");
                this.LIZ = thM1869exceptionOrNullimpl;
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0124, code lost:
    
        if (r8 > 0) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF(X.C1D0C r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 575
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.storytab.listdata.StoryTabPostDataManager.LJFF(X.1D0C, boolean):boolean");
    }
}
