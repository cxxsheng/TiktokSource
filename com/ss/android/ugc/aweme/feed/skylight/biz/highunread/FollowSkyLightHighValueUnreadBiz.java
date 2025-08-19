package com.ss.android.ugc.aweme.feed.skylight.biz.highunread;

import X.AbstractC202437142u;
import X.AnonymousClass1422;
import X.AnonymousClass1429;
import X.C0G06;
import X.C140Q;
import X.C140W;
import X.C141A;
import X.C141T;
import X.C141Y;
import X.C142A;
import X.C142L;
import X.C143G;
import X.C19470910zo;
import X.C19471010zp;
import X.C202395141e;
import X.C202396141f;
import X.C202407141q;
import X.C202409141s;
import X.C202410141t;
import X.C202424142h;
import X.C224900n6;
import X.C2397141Ilx;
import Y.AFunctionS472S0100000_40;
import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.keva.Keva;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.skylight.SkyLightReq;
import com.ss.android.ugc.aweme.feed.skylight.biz.highunread.FollowSkyLightHighValueUnreadBiz;
import com.ss.android.ugc.aweme.feed.skylight.container.ui.SecType;
import com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger;
import com.ss.android.ugc.aweme.live.feedpage.SkylightUnreadApi;
import com.ss.android.ugc.aweme.live.feedpage.SkylightUnreadResp;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.aweme.utils.IUnwatchStateMachine;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FollowSkyLightHighValueUnreadBiz extends AnonymousClass1429<SkylightUnreadResp> {
    public List<? extends C141Y> LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    public List<? extends C141Y> LIZJ = CollectionsKt__CollectionsKt.emptyList();

    @Override // X.C141R
    public final boolean LJIIIZ() {
        return false;
    }

    @Override // X.C141R
    public final List<C141Y> currentData() {
        return this.LIZIZ;
    }

    @Override // X.C141R
    public final List<SecType> LJIIJ() {
        return CollectionsKt__CollectionsJVMKt.listOf(C202407141q.LJFF);
    }

    @Override // X.C141R
    public final SkyLightReq LJIILL() {
        if (C202410141t.LIZ) {
            if (C224900n6.LIZ) {
                return SkyLightReq.UnreadApi;
            }
            return SkyLightReq.HighValueUnreadApi;
        }
        return null;
    }

    @Override // X.C141R
    public final void LJIIL(List<? extends C141Y> currentShowingData) {
        Intrinsics.checkNotNullParameter(currentShowingData, "currentShowingData");
        this.LIZJ = currentShowingData;
    }

    @Override // X.C141R
    public final void LJI(C202396141f skyLightContext) {
        Intrinsics.checkNotNullParameter(skyLightContext, "skyLightContext");
        this.LIZ = skyLightContext;
        C140Q c140q = C140Q.b;
        FragmentActivity fragmentActivityLIZ = C202396141f.LIZ(skyLightContext.LIZ);
        Intrinsics.checkNotNull(fragmentActivityLIZ);
        c140q.LIZ(fragmentActivityLIZ, new C140W<String>() { // from class: X.1413
            @Override // X.C140W
            public final void LJJIII(String uid) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                this.a.LJIJJ(uid);
            }

            @Override // X.C140W
            public final void LJJIL(String uid, Collection<C19470910zo<String>> items) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                Intrinsics.checkNotNullParameter(items, "items");
                this.a.LJIJJ(uid);
            }

            @Override // X.C140W
            public final void LJJJJL(IUnwatchStateMachine.WatchedScene scene, String uid) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(uid, "uid");
                this.a.LJIJJ(uid);
            }

            @Override // X.C140W
            public final void LJJLIIIJLJLI(String uid, Collection<C19470910zo<String>> items) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                Intrinsics.checkNotNullParameter(items, "items");
                this.a.LJIJJ(uid);
            }

            @Override // X.C140W
            public final void LJJJJI(IUnwatchStateMachine.WatchedScene scene, C19470910zo<String> item) {
                Object uid;
                User user;
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(item, "item");
                if (scene == IUnwatchStateMachine.WatchedScene.SkyLightHighValueRecentUpdateUnreadFeed) {
                    Iterator<T> it = this.a.LIZIZ.iterator();
                    while (true) {
                        uid = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        C202395141e c202395141e = ((C141Y) next).LIZLLL;
                        if (c202395141e != null && (user = c202395141e.LIZ) != null) {
                            uid = user.getUid();
                        }
                        if (Intrinsics.areEqual(uid, item.LIZIZ)) {
                            uid = next;
                            break;
                        }
                    }
                    C141Y c141y = (C141Y) uid;
                    if (c141y != null) {
                        this.a.LJIJJLI(c141y, false);
                    }
                }
                this.a.LJIJJ(item.LIZIZ);
            }
        });
    }

    @Override // X.C141R
    public final Observable<C141T> LJIIJJI(C141A requestModel) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        if (!C224900n6.LIZ && C202410141t.LIZ) {
            if (!C202410141t.LJI || !C2397141Ilx.LIZIZ.LJJLIIJ().LIZLLL()) {
                SkylightUnreadApi.LIZ.getClass();
                SkylightUnreadApi skylightUnreadApiLIZ = C0G06.LIZ();
                String curUserId = AccountProxyService.userService().getCurUserId();
                Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                String curSecUserId = AccountProxyService.userService().getCurSecUserId();
                Intrinsics.checkNotNullExpressionValue(curSecUserId, "getCurSecUserId(...)");
                return skylightUnreadApiLIZ.fetchUnreadList(curUserId, curSecUserId, 1, false, true).subscribeOn(Schedulers.io()).onErrorReturn(new AFunctionS472S0100000_40(AFLambdaS398S0000000_40.get$arr$(56), 10)).map(new AFunctionS472S0100000_40(AFLambdaS398S0000000_40.get$arr$(57), 10));
            }
            return null;
        }
        return null;
    }

    public final void LJIJJ(String str) {
        String uid;
        User user;
        List<? extends C141Y> list = this.LIZIZ;
        Iterator<? extends C141Y> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            C202395141e c202395141e = it.next().LIZLLL;
            if (c202395141e != null && (user = c202395141e.LIZ) != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            if (Intrinsics.areEqual(uid, str)) {
                if (i >= 0) {
                    C141Y c141y = list.get(i);
                    C141Y c141y2 = new C141Y();
                    c141y2.LIZ = c141y.LIZ;
                    c141y2.LIZLLL = c141y.LIZLLL;
                    List<? extends C141Y> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                    mutableList.remove(i);
                    mutableList.add(i, c141y2);
                    if (Intrinsics.areEqual(list, this.LIZIZ)) {
                        this.LIZIZ = mutableList;
                        ThreadUtils.LIZIZ(new Runnable() { // from class: X.1425
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                AnonymousClass1422 anonymousClass1422;
                                FollowSkyLightHighValueUnreadBiz followSkyLightHighValueUnreadBiz = this.a;
                                C202396141f c202396141f = followSkyLightHighValueUnreadBiz.LIZ;
                                if (c202396141f != null && (anonymousClass1422 = c202396141f.LIZJ) != null) {
                                    anonymousClass1422.LIZLLL(followSkyLightHighValueUnreadBiz, null);
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            }
            i++;
        }
    }

    @Override // X.AnonymousClass1429, X.C141R
    public final boolean LJIIIIZZ(List<String> uids) {
        boolean z;
        String uid;
        AnonymousClass1422 anonymousClass1422;
        String uid2;
        User user;
        User user2;
        Intrinsics.checkNotNullParameter(uids, "uids");
        Iterator<? extends C141Y> it = this.LIZIZ.iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            C202395141e c202395141e = it.next().LIZLLL;
            if (c202395141e != null && (user2 = c202395141e.LIZ) != null) {
                uid = user2.getUid();
            } else {
                uid = null;
            }
            if (!(uids instanceof Collection) || !uids.isEmpty()) {
                Iterator<String> it2 = uids.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual(it2.next(), uid)) {
                        z = true;
                        List<? extends C141Y> list = this.LIZIZ;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            C141Y c141y = (C141Y) obj;
                            if (!(uids instanceof Collection) || !uids.isEmpty()) {
                                for (String str : uids) {
                                    C202395141e c202395141e2 = c141y.LIZLLL;
                                    if (c202395141e2 != null && (user = c202395141e2.LIZ) != null) {
                                        uid2 = user.getUid();
                                    } else {
                                        uid2 = null;
                                    }
                                    if (!(!Intrinsics.areEqual(str, uid2))) {
                                        break;
                                    }
                                }
                            }
                            arrayList.add(obj);
                        }
                        this.LIZIZ = arrayList;
                        C202396141f c202396141f = this.LIZ;
                        if (c202396141f != null && (anonymousClass1422 = c202396141f.LIZJ) != null) {
                            anonymousClass1422.LIZLLL(this, null);
                        }
                    }
                }
            }
        }
        return z;
    }

    @Override // X.C141R
    public final C142A LJ(C142A statBean, C141Y c141y) {
        String uid;
        C202395141e c202395141e;
        User user;
        Intrinsics.checkNotNullParameter(statBean, "statBean");
        String value = SkyLightLogger.ModuleName.LIVE.getValue();
        Intrinsics.checkNotNullParameter(value, "<set-?>");
        statBean.LJ = value;
        if (c141y != null && (c202395141e = c141y.LIZLLL) != null && (user = c202395141e.LIZ) != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        statBean.LIZJ = uid;
        statBean.LJIIIZ = UGCMonitor.TYPE_VIDEO;
        statBean.LJIIIIZZ = "video_update";
        return statBean;
    }

    public final void LJIJJLI(C141Y c141y, boolean z) {
        Boolean boolValueOf;
        String uid;
        User user;
        C202395141e c202395141e = c141y.LIZLLL;
        Boolean boolValueOf2 = null;
        if (c202395141e != null) {
            boolValueOf = Boolean.valueOf(c202395141e.LIZIZ);
        } else {
            boolValueOf = null;
        }
        C202395141e c202395141e2 = c141y.LIZLLL;
        if (c202395141e2 != null) {
            c202395141e2.LIZIZ = true;
            boolValueOf2 = Boolean.valueOf(c202395141e2.LIZIZ);
        }
        if (!Intrinsics.areEqual(boolValueOf, boolValueOf2) && z) {
            C202395141e c202395141e3 = c141y.LIZLLL;
            if (c202395141e3 == null || (user = c202395141e3.LIZ) == null || (uid = user.getUid()) == null) {
                uid = "";
            }
            LJIJJ(uid);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [X.10zp] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    @Override // X.C141R
    public final void LJIIZILJ(C141Y wrapper, C202424142h viewHolderAttr) {
        String uid;
        String uid2;
        User user;
        String secUid;
        User user2;
        ?? EmptyList;
        User user3;
        User user4;
        User user5;
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        Intrinsics.checkNotNullParameter(viewHolderAttr, "viewHolderAttr");
        Keva keva = C202409141s.LIZ;
        keva.storeLong("key_skylight_unread_last_click_time", System.currentTimeMillis());
        keva.storeLong("key_skylight_unread_last_show_time", 0L);
        int size = 0;
        keva.storeInt("key_skylight_unread_show_without_click_days", 0);
        C202395141e c202395141e = wrapper.LIZLLL;
        String str = "";
        if (c202395141e == null || (user5 = c202395141e.LIZ) == null || (uid = user5.getUid()) == null) {
            uid = "";
        }
        if (uid.length() > 0) {
            Set<C19470910zo<String>> setQuery = C140Q.b.query(uid);
            if (setQuery != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : setQuery) {
                    if (((C19470910zo) obj).LIZJ) {
                        arrayList.add(obj);
                    }
                }
                size = arrayList.size();
            }
            Context context = null;
            if (size > 0) {
                List<? extends C141Y> list = this.LIZJ;
                if (list != null) {
                    EmptyList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C202395141e c202395141e2 = ((C141Y) it.next()).LIZLLL;
                        if (c202395141e2 != null && (user4 = c202395141e2.LIZ) != null) {
                            EmptyList.add(user4);
                        }
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                C202395141e c202395141e3 = wrapper.LIZLLL;
                if (c202395141e3 != null && (user3 = c202395141e3.LIZ) != null) {
                    ?? r2 = C19471010zp.LIZIZ;
                    int iIndexOf = EmptyList.indexOf(user3);
                    C202396141f c202396141f = this.LIZ;
                    Intrinsics.checkNotNull(c202396141f);
                    r2.LJ(c202396141f.LIZ, iIndexOf, EmptyList);
                } else {
                    return;
                }
            } else {
                C202395141e c202395141e4 = wrapper.LIZLLL;
                if (c202395141e4 == null || (user2 = c202395141e4.LIZ) == null || (uid2 = user2.getUid()) == null) {
                    uid2 = "";
                }
                C202395141e c202395141e5 = wrapper.LIZLLL;
                if (c202395141e5 != null && (user = c202395141e5.LIZ) != null && (secUid = user.getSecUid()) != null) {
                    str = secUid;
                }
                C202396141f c202396141f2 = this.LIZ;
                if (c202396141f2 != null) {
                    context = c202396141f2.LIZ;
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//user/profile");
                smartRouteBuildRoute.withParam("uid", uid2);
                smartRouteBuildRoute.withParam("sec_user_id", str);
                smartRouteBuildRoute.withParam("enter_from", "homepage_follow");
                smartRouteBuildRoute.open();
            }
            LJIJJLI(wrapper, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01b9  */
    @Override // X.C141R
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C142F LJFF(X.C141Y r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.skylight.biz.highunread.FollowSkyLightHighValueUnreadBiz.LJFF(X.141Y, boolean):X.142F");
    }

    @Override // X.C141R
    public final RecyclerView.ViewHolder LJII(ViewGroup parent, int i, C143G c143g) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        RecyclerView.ViewHolder viewHolderLIZ = C142L.LIZ(parent, 15, c143g, C202407141q.LJFF, this);
        Intrinsics.checkNotNull(viewHolderLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.skylight.container.adapter.holder.base.AbsSkyLightViewHolder");
        AbstractC202437142u abstractC202437142u = (AbstractC202437142u) viewHolderLIZ;
        abstractC202437142u.k = true;
        return abstractC202437142u;
    }

    @Override // X.AnonymousClass1429, X.C141R
    public final void LJIILJJIL(C141Y c141y, C202424142h viewHolderAttr, C142A statBean) {
        Intrinsics.checkNotNullParameter(viewHolderAttr, "viewHolderAttr");
        Intrinsics.checkNotNullParameter(statBean, "statBean");
        super.LJIILJJIL(c141y, viewHolderAttr, statBean);
        Keva keva = C202409141s.LIZ;
        if (!DateUtils.isSameDay(keva.getLong("key_skylight_unread_last_show_time", 0L)) && !DateUtils.isSameDay(keva.getLong("key_skylight_unread_last_click_time", 0L))) {
            keva.storeLong("key_skylight_unread_last_show_time", System.currentTimeMillis());
            keva.storeInt("key_skylight_unread_show_without_click_days", keva.getInt("key_skylight_unread_show_without_click_days", 0) + 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d9  */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List<? extends X.141Y>] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    @Override // X.C141R
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C141B LJIILIIL(com.ss.android.ugc.aweme.feed.skylight.SkyLightReq r13, java.lang.Object r14, X.C141A r15) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.skylight.biz.highunread.FollowSkyLightHighValueUnreadBiz.LJIILIIL(com.ss.android.ugc.aweme.feed.skylight.SkyLightReq, java.lang.Object, X.141A):X.141B");
    }
}
