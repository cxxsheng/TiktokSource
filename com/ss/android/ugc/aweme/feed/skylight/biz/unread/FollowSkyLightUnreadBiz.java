package com.ss.android.ugc.aweme.feed.skylight.biz.unread;

import X.AbstractC202437142u;
import X.AnonymousClass1422;
import X.AnonymousClass1428;
import X.AnonymousClass1429;
import X.C083000Cr;
import X.C08CP;
import X.C0G06;
import X.C10W6;
import X.C140P;
import X.C141A;
import X.C141B;
import X.C141T;
import X.C141Y;
import X.C142A;
import X.C142I;
import X.C142L;
import X.C142P;
import X.C142S;
import X.C143G;
import X.C202386140v;
import X.C202393141c;
import X.C202396141f;
import X.C202410141t;
import X.C202424142h;
import X.C224900n6;
import X.C2255108lm;
import X.C2397141Ilx;
import X.C514250JzQ;
import X.C556160Lkp;
import X.C782100UfN;
import X.C788130Up6;
import X.InterpolatorC836940Wld;
import Y.AActionS600S0100000_40;
import Y.AConsumerS127S0100000_40;
import Y.AFunctionS472S0100000_40;
import Y.AObjectS177S0100000_40;
import Y.AUListenerS224S0100000_40;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.FollowSkyLightUnreadDotUnderTakeStyle;
import com.ss.android.ugc.aweme.feed.skylight.SkyLightReq;
import com.ss.android.ugc.aweme.feed.skylight.biz.unread.FollowSkyLightUnreadBiz;
import com.ss.android.ugc.aweme.feed.skylight.container.ui.SecType;
import com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger;
import com.ss.android.ugc.aweme.follow.preload.FollowFeedRequestViewModel;
import com.ss.android.ugc.aweme.live.feedpage.SkylightUnreadApi;
import com.ss.android.ugc.aweme.live.feedpage.SkylightUnreadResp;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class FollowSkyLightUnreadBiz extends AnonymousClass1429<SkylightUnreadResp> {
    public static final /* synthetic */ int LJIIIZ = 0;
    public C202386140v LJ;
    public boolean LJI;
    public Disposable LJII;
    public final CompositeDisposable LIZIZ = new CompositeDisposable();
    public List<? extends C141Y> LIZJ = CollectionsKt__CollectionsKt.emptyList();
    public List<? extends C141Y> LIZLLL = CollectionsKt__CollectionsKt.emptyList();
    public final MutableLiveData<Boolean> LJFF = new MutableLiveData<>(Boolean.FALSE);
    public final long LJIIIIZZ = C083000Cr.LIZ;

    @Override // X.C141R
    public final SkyLightReq LJIILL() {
        return SkyLightReq.UnreadApi;
    }

    @Override // X.C141R
    public final List<C141Y> currentData() {
        return this.LIZJ;
    }

    @Override // X.C141R
    public final List<SecType> LJIIJ() {
        return CollectionsKt__CollectionsJVMKt.listOf(C202393141c.LJFF);
    }

    @Override // X.AnonymousClass1429, X.C141R
    public final void LIZLLL() {
        this.LIZ = null;
        this.LIZIZ.dispose();
    }

    @Override // X.C141R
    public final boolean LJIIIZ() {
        return !this.LIZJ.isEmpty();
    }

    public final boolean LJIJJ() {
        Boolean value = this.LJFF.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    public final void LJJ() {
        if (!C224900n6.LIZ) {
            return;
        }
        this.LIZIZ.add(LJIL(false).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 124), 46), new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 125), 46), new AActionS600S0100000_40(this, 1)));
    }

    public final boolean LJJI() {
        AbstractC202437142u abstractC202437142u;
        Object next;
        C202386140v c202386140v;
        MutableLiveData<Boolean> mutableLiveData;
        ValueAnimator valueAnimatorOfFloat;
        AnonymousClass1422 anonymousClass1422;
        List listLJ;
        Object next2;
        C202396141f c202396141f = this.LIZ;
        SkylightUnreadResp skylightUnreadResp = null;
        if (c202396141f != null && (anonymousClass1422 = c202396141f.LIZJ) != null && (listLJ = anonymousClass1422.LJ(C202393141c.LJFF)) != null) {
            Iterator it = listLJ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    if (((RecyclerView.ViewHolder) next2).getAdapterPosition() != -1) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            abstractC202437142u = (AbstractC202437142u) next2;
        } else {
            abstractC202437142u = null;
        }
        Iterator<T> it2 = this.LIZJ.iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (((C141Y) next).LIZIZ()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C141Y c141y = (C141Y) next;
        if (c141y != null) {
            skylightUnreadResp = c141y.LIZJ;
        }
        if (abstractC202437142u != null && skylightUnreadResp != null) {
            C142P c142p = C142P.LIZ;
            boolean z = C142P.LJII;
            C142P.LJII = false;
            if ((z || LJIJJLI(skylightUnreadResp)) && (c202386140v = this.LJ) != null && (mutableLiveData = c202386140v.b) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                if ((!skylightUnreadResp.i) && (abstractC202437142u instanceof C142I) && (valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f)) != null) {
                    valueAnimatorOfFloat.setDuration(250L);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS224S0100000_40(abstractC202437142u, 0));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.142B
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            Object next3;
                            SkylightUnreadResp skylightUnreadResp2;
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            FollowSkyLightUnreadBiz followSkyLightUnreadBiz = this.a;
                            if (followSkyLightUnreadBiz.LJI) {
                                followSkyLightUnreadBiz.LJI = false;
                            }
                            Iterator<T> it3 = followSkyLightUnreadBiz.LIZJ.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    next3 = it3.next();
                                    if (((C141Y) next3).LIZIZ()) {
                                        break;
                                    }
                                } else {
                                    next3 = null;
                                    break;
                                }
                            }
                            C141Y c141y2 = (C141Y) next3;
                            if (c141y2 != null && (skylightUnreadResp2 = c141y2.LIZJ) != null) {
                                skylightUnreadResp2.i = true;
                            }
                        }
                    });
                    valueAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(0.65f, 0.0f, 0.35f, 1.0f));
                    valueAnimatorOfFloat.start();
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C141R
    public final void LJIIL(List<? extends C141Y> currentShowingData) {
        Intrinsics.checkNotNullParameter(currentShowingData, "currentShowingData");
        this.LIZLLL = currentShowingData;
    }

    @Override // X.C141R
    public final Observable<C141T> LJIIJJI(C141A requestModel) {
        boolean z;
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        if (C224900n6.LIZ) {
            if (C202410141t.LIZ && (!C202410141t.LJI || !C2397141Ilx.LIZIZ.LJJLIIJ().LIZLLL())) {
                z = true;
            } else {
                z = false;
            }
            return LJIL(z);
        }
        return null;
    }

    public final void LJJIFFI(boolean z) {
        this.LJFF.setValue(Boolean.valueOf(z));
        if (z) {
            Disposable disposable = this.LJII;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposableSubscribe = Observable.timer(this.LJIIIIZZ, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 117), 46), new AConsumerS127S0100000_40((Function1) FollowSkyLightUnreadBiz$delayDismiss$2.INSTANCE, 46));
            this.LIZIZ.add(disposableSubscribe);
            this.LJII = disposableSubscribe;
        }
    }

    public static Observable LJIL(boolean z) {
        Observable<SkylightUnreadResp> observableFetchUnreadList;
        if (!z) {
            SkylightUnreadApi.LIZ.getClass();
            SkylightUnreadApi skylightUnreadApiLIZ = C0G06.LIZ();
            String str = "";
            String uid = C10W6.LIZJ().getUid();
            if (uid == null) {
                uid = "";
            }
            String uid2 = C10W6.LIZJ().getUid();
            if (uid2 != null) {
                str = uid2;
            }
            observableFetchUnreadList = skylightUnreadApiLIZ.fetchUnreadList(uid, str, 1, true, false);
        } else {
            SkylightUnreadApi.LIZ.getClass();
            SkylightUnreadApi skylightUnreadApiLIZ2 = C0G06.LIZ();
            String curUserId = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
            String curSecUserId = AccountProxyService.userService().getCurSecUserId();
            Intrinsics.checkNotNullExpressionValue(curSecUserId, "getCurSecUserId(...)");
            observableFetchUnreadList = skylightUnreadApiLIZ2.fetchUnreadList(curUserId, curSecUserId, 1, true, true);
        }
        Observable<R> map = observableFetchUnreadList.subscribeOn(Schedulers.io()).onErrorReturn(new AFunctionS472S0100000_40(AFLambdaS398S0000000_40.get$arr$(61), 13)).map(new AFunctionS472S0100000_40(AFLambdaS398S0000000_40.get$arr$(62), 13));
        Intrinsics.checkNotNull(map);
        return map;
    }

    @Override // X.C141R
    public final void LJI(C202396141f skyLightContext) {
        Intrinsics.checkNotNullParameter(skyLightContext, "skyLightContext");
        this.LIZ = skyLightContext;
        FragmentActivity fragmentActivityLIZ = C202396141f.LIZ(skyLightContext.LIZ);
        if (fragmentActivityLIZ != null) {
            C202386140v c202386140vLIZ = C2255108lm.LIZ(fragmentActivityLIZ);
            this.LJ = c202386140vLIZ;
            c202386140vLIZ.i.observe(skyLightContext.LIZIZ, new C514250JzQ(new ALambdaS924S0100000_40(this, 118)));
            c202386140vLIZ.h.observe(skyLightContext.LIZIZ, new C514250JzQ(new ALambdaS924S0100000_40(this, 119)));
            if (FollowSkyLightUnreadDotUnderTakeStyle.LIZJ) {
                c202386140vLIZ.j.observe(skyLightContext.LIZIZ, new C514250JzQ(new ALambdaS924S0100000_40(this, 120)));
            }
            C556160Lkp.LIZ.LJJJI(C08CP.LIZ(new ALambdaS924S0100000_40(skyLightContext, BuildConfig.VERSION_CODE)), new AObjectS177S0100000_40(this, 49));
            if (FollowSkyLightUnreadDotUnderTakeStyle.LIZ()) {
                this.LJFF.observe(skyLightContext.LIZIZ, new C514250JzQ(new ALambdaS924S0100000_40(this, 122)));
                c202386140vLIZ.c.observe(skyLightContext.LIZIZ, new C514250JzQ(new ALambdaS924S0100000_40(this, 123)));
            }
        }
    }

    public final boolean LJIJJLI(SkylightUnreadResp resp) {
        boolean z;
        List<User> userList;
        User user;
        List<Long> notSeenItemIdList;
        FragmentActivity fragmentActivityLIZ;
        Intrinsics.checkNotNullParameter(resp, "resp");
        ArrayList arrayList = new ArrayList();
        C202396141f c202396141f = this.LIZ;
        if (c202396141f != null && (fragmentActivityLIZ = C202396141f.LIZ(c202396141f.LIZ)) != null) {
            boolean z2 = FollowFeedRequestViewModel.g;
            arrayList.addAll(StringsKt__StringsKt.split$default((CharSequence) C782100UfN.LIZ(fragmentActivityLIZ).e, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
        }
        if (resp.LJJLL() > 1) {
            z = true;
        } else if (resp.LJJLL() == 1 && (userList = resp.getUserList()) != null && (user = (User) CollectionsKt___CollectionsKt.getOrNull(userList, 0)) != null && (notSeenItemIdList = user.getNotSeenItemIdList()) != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(notSeenItemIdList, 10));
            Iterator<T> it = notSeenItemIdList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Long) it.next()).toString());
            }
            z = !CollectionsKt___CollectionsKt.minus((Iterable) arrayList2, (Iterable) arrayList).isEmpty();
        } else {
            z = false;
        }
        if (!arrayList.isEmpty()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("has_update", Boolean.valueOf(z));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("red_point_insert", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.skylight.biz.unread.FollowSkyLightUnreadBiz", "com.ss.android.ugc.aweme.feed.skylight.biz.unread.FollowSkyLightUnreadBiz", "hasSpecialFollowUpdate", "(Lcom/ss/android/ugc/aweme/live/feedpage/SkylightUnreadResp;)Z", "0");
        }
        if (!resp.LJJZ() || resp.LJJLJ() || !z) {
            return false;
        }
        return true;
    }

    @Override // X.C141R
    public final void LJIIZILJ(C141Y wrapper, C202424142h viewHolderAttr) {
        Context context;
        LifecycleOwner lifecycleOwner;
        Long lAu0;
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        Intrinsics.checkNotNullParameter(viewHolderAttr, "viewHolderAttr");
        if (FollowSkyLightUnreadDotUnderTakeStyle.LIZ()) {
            LJJIFFI(false);
        }
        if (Intrinsics.areEqual(C142S.LIZ, "most_visit") && !C142S.LJFF) {
            C202396141f c202396141f = this.LIZ;
            if (c202396141f != null && (lifecycleOwner = c202396141f.LIZIZ) != null) {
                C788130Up6.LIZ.getClass();
                C140P c140p = (C140P) C788130Up6.LJFF(C140P.class, lifecycleOwner);
                if (c140p != null && (lAu0 = c140p.Au0()) != null) {
                    long jLongValue = lAu0.longValue();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("last_dot_time", System.currentTimeMillis() - jLongValue);
                    eventMapBuilderNewBuilder.appendParam("notice_type", C142S.LIZ);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("consume_follow_yellow_dot", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.skylight.biz.unread.FollowSkyLightUnreadBiz", "com.ss.android.ugc.aweme.feed.skylight.biz.unread.FollowSkyLightUnreadBiz", "mobClickFromYellowDot", "()V", "0");
                }
            }
            C142S.LJFF = true;
        }
        C202396141f c202396141f2 = this.LIZ;
        if (c202396141f2 != null && (context = c202396141f2.LIZ) != null) {
            AnonymousClass1428.LIZ(context, wrapper);
        }
    }

    @Override // X.C141R
    public final C142A LJ(C142A statBean, C141Y c141y) {
        String value;
        boolean z;
        long jLJJLL;
        SkylightUnreadResp skylightUnreadResp;
        List<User> userList;
        String uid;
        List<User> userList2;
        User user;
        SkylightUnreadResp skylightUnreadResp2;
        SkylightUnreadResp skylightUnreadResp3;
        List<User> userList3;
        SkylightUnreadResp skylightUnreadResp4;
        Intrinsics.checkNotNullParameter(statBean, "statBean");
        if (c141y != null && (skylightUnreadResp4 = c141y.LIZJ) != null && skylightUnreadResp4.LJJZ()) {
            value = SkyLightLogger.ModuleName.SPECIAL_FOLLOW.getValue();
        } else {
            value = SkyLightLogger.ModuleName.RECENT_UPDATE.getValue();
        }
        Intrinsics.checkNotNullParameter(value, "<set-?>");
        statBean.LJ = value;
        if (c141y != null && (skylightUnreadResp3 = c141y.LIZJ) != null && (userList3 = skylightUnreadResp3.getUserList()) != null && userList3.size() == 1) {
            z = true;
        } else {
            z = false;
        }
        statBean.LJFF = Boolean.valueOf(!z);
        Map<String, Object> map = statBean.LJIIJ;
        if (c141y != null && (skylightUnreadResp2 = c141y.LIZJ) != null) {
            jLJJLL = skylightUnreadResp2.LJJLL();
        } else {
            jLJJLL = 0;
        }
        map.put("user_cnt", Long.valueOf(jLJJLL));
        if (c141y != null && (skylightUnreadResp = c141y.LIZJ) != null && (userList = skylightUnreadResp.getUserList()) != null && userList.size() == 1) {
            SkylightUnreadResp skylightUnreadResp5 = c141y.LIZJ;
            if (skylightUnreadResp5 != null && (userList2 = skylightUnreadResp5.getUserList()) != null && (user = userList2.get(0)) != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            statBean.LIZJ = uid;
            statBean.LJIIIIZZ = SkyLightLogger.NoticeType.SPECIAL_FOLLOW.getValue();
        }
        return statBean;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01f9  */
    @Override // X.C141R
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C142F LJFF(X.C141Y r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.skylight.biz.unread.FollowSkyLightUnreadBiz.LJFF(X.141Y, boolean):X.142F");
    }

    @Override // X.C141R
    public final RecyclerView.ViewHolder LJII(ViewGroup parent, int i, C143G c143g) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return C142L.LIZ(parent, 12, c143g, C202393141c.LJFF, this);
    }

    @Override // X.C141R
    public final C141B LJIILIIL(SkyLightReq reqApi, Object resp, C141A param) {
        String str;
        boolean z;
        Intrinsics.checkNotNullParameter(reqApi, "reqApi");
        Intrinsics.checkNotNullParameter(resp, "resp");
        Intrinsics.checkNotNullParameter(param, "param");
        if (resp instanceof SkylightUnreadResp) {
            SkylightUnreadResp skylightUnreadResp = (SkylightUnreadResp) resp;
            if (skylightUnreadResp.h == null) {
                if (AnonymousClass1428.LIZIZ(skylightUnreadResp)) {
                    C141Y c141y = new C141Y();
                    c141y.LIZ = 12;
                    if (LJIJJ() && LJIJJLI(skylightUnreadResp) && !this.LJI) {
                        z = true;
                    } else {
                        z = false;
                    }
                    skylightUnreadResp.i = z;
                    c141y.LIZJ = skylightUnreadResp;
                    this.LIZJ = CollectionsKt__CollectionsJVMKt.listOf(c141y);
                } else {
                    this.LIZJ = CollectionsKt__CollectionsKt.emptyList();
                }
            }
            C141B c141b = new C141B();
            List<? extends C141Y> list = this.LIZJ;
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            c141b.LIZJ = list;
            c141b.LIZ = SkyLightReq.UnreadApi;
            String str2 = C202393141c.LJFF.LIZJ;
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            c141b.LIZIZ = str2;
            BaseResponse.ServerTimeExtra serverTimeExtra = skylightUnreadResp.extra;
            if (serverTimeExtra == null || (str = serverTimeExtra.logid) == null) {
                str = "";
            }
            c141b.LIZLLL = str;
            c141b.LJ = skylightUnreadResp.h;
            return c141b;
        }
        return null;
    }
}
