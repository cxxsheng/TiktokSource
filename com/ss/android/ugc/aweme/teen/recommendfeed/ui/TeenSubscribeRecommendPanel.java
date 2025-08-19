package com.ss.android.ugc.aweme.teen.recommendfeed.ui;

import X.C0XUE;
import X.C1304650jwi;
import X.C1305840jyd;
import X.C2241808jd;
import X.C2282608qD;
import X.InterfaceC1512505pI;
import Y.AObjectS165S0100000_28;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.widget.BaseRecyclerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.DiggChangeEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeAndBlockEvent;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.model.TeenRecommendAuthorAndWorks;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.model.TeenRecommendAuthorVideo;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.viewmodel.TeenSubscribeRecommendViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS42S0001000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.ALambdaS965S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class TeenSubscribeRecommendPanel implements InterfaceC1512505pI {
    public final View a;
    public final TeenSubscribeFeedFragment b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final View f;
    public final BaseRecyclerView g;
    public C2241808jd h;

    public final TeenSubscribeRecommendViewModel LIZ() {
        return (TeenSubscribeRecommendViewModel) this.c.getValue();
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        C2241808jd c2241808jd = this.h;
        if (c2241808jd != null) {
            c2241808jd.showLoadMoreLoading();
        }
        LIZ().loadMore();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSubscribeEvent(SubscribeAndBlockEvent event) {
        String uid;
        Intrinsics.checkNotNullParameter(event, "event");
        List<TeenRecommendAuthorAndWorks> value = LIZ().w.getValue();
        if (value != null) {
            for (TeenRecommendAuthorAndWorks teenRecommendAuthorAndWorks : value) {
                User author = teenRecommendAuthorAndWorks.getAuthor();
                if (author != null) {
                    uid = author.getUid();
                } else {
                    uid = null;
                }
                if (Intrinsics.areEqual(uid, event.getUid())) {
                    boolean subscribe = event.getSubscribe();
                    boolean block = event.getBlock();
                    User author2 = teenRecommendAuthorAndWorks.getAuthor();
                    if (author2 != null) {
                        author2.setMinorSubscribeStatus(subscribe ? 1 : 0);
                    }
                    User author3 = teenRecommendAuthorAndWorks.getAuthor();
                    if (author3 != null) {
                        author3.setMinorBlockStatus(block ? 1 : 0);
                    }
                    ArrayList<Aweme> awemeList = teenRecommendAuthorAndWorks.getAwemeList();
                    if (awemeList != null) {
                        Iterator<Aweme> it = awemeList.iterator();
                        while (it.hasNext()) {
                            Aweme next = it.next();
                            User author4 = next.getAuthor();
                            if (author4 != null) {
                                author4.setMinorSubscribeStatus(subscribe ? 1 : 0);
                            }
                            User author5 = next.getAuthor();
                            if (author5 != null) {
                                author5.setMinorBlockStatus(block ? 1 : 0);
                            }
                        }
                    }
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onChangeDiggEvent(DiggChangeEvent event) {
        String uid;
        Intrinsics.checkNotNullParameter(event, "event");
        String authorUid = event.getAweme().getAuthorUid();
        String aid = event.getAweme().getAid();
        List<TeenRecommendAuthorAndWorks> value = LIZ().w.getValue();
        if (value != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
            int i = 0;
            for (Object obj : value) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                TeenRecommendAuthorAndWorks teenRecommendAuthorAndWorks = (TeenRecommendAuthorAndWorks) obj;
                User author = teenRecommendAuthorAndWorks.getAuthor();
                if (author != null) {
                    uid = author.getUid();
                } else {
                    uid = null;
                }
                if (Intrinsics.areEqual(uid, authorUid)) {
                    ArrayList<TeenRecommendAuthorVideo> videoList = teenRecommendAuthorAndWorks.getVideoList();
                    if (videoList != null) {
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(videoList, 10));
                        Iterator<TeenRecommendAuthorVideo> it = videoList.iterator();
                        while (it.hasNext()) {
                            TeenRecommendAuthorVideo next = it.next();
                            if (Intrinsics.areEqual(next.getAwemeId(), aid)) {
                                if (event.getType()) {
                                    next.setDiggCount(next.getDiggCount() + 1);
                                } else {
                                    next.setDiggCount(next.getDiggCount() - 1);
                                }
                                C2241808jd c2241808jd = this.h;
                                if (c2241808jd != null) {
                                    c2241808jd.notifyItemChanged(i2, event);
                                }
                            }
                            arrayList2.add(Unit.INSTANCE);
                        }
                    }
                    ArrayList<Aweme> awemeList = teenRecommendAuthorAndWorks.getAwemeList();
                    if (awemeList != null) {
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(awemeList, 10));
                        Iterator<Aweme> it2 = awemeList.iterator();
                        while (it2.hasNext()) {
                            Aweme next2 = it2.next();
                            if (Intrinsics.areEqual(next2.getAid(), aid) && !Intrinsics.areEqual(event.getAweme(), next2)) {
                                ModelExtKt.LJIILIIL(next2, event.getType());
                            }
                            arrayList3.add(Unit.INSTANCE);
                        }
                    }
                }
                arrayList.add(Unit.INSTANCE);
                i = i2;
            }
        }
    }

    public TeenSubscribeRecommendPanel(View rootView, TeenSubscribeFeedFragment fragment) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = rootView;
        this.b = fragment;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 890));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 888));
        this.d = lazy;
        this.e = C0XUE.LIZJ(C1305840jyd.class, new ALambdaS859S0100000_28(this, 889));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.z7t);
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        BaseRecyclerView baseRecyclerView = (BaseRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.z7s);
        this.g = baseRecyclerView;
        int statusBarHeight = StatusBarUtil.getStatusBarHeight();
        if (statusBarHeight > 0) {
            UiExtKt.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS42S0001000_28(statusBarHeight, 12));
        }
        final C2241808jd c2241808jd = new C2241808jd();
        this.h = c2241808jd;
        c2241808jd.LLLLLLLLLL();
        c2241808jd.b = UiExtKt.LJII(R.color.__res_0x7f060097);
        c2241808jd.o = new InterfaceC1512505pI() { // from class: X.0jwS
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                List<TeenRecommendAuthorAndWorks> value = this.a.LIZ().w.getValue();
                if (value != null && !value.isEmpty()) {
                    this.a.loadMore();
                } else {
                    c2241808jd.LLLLLLLLLL();
                }
            }
        };
        c2241808jd.B = new ALambdaS912S0100000_28(this, 570);
        c2241808jd.C = new ALambdaS941S0100000_4(this, 105);
        c2241808jd.D = new ALambdaS965S0100000_28(this, 50);
        baseRecyclerView.setAdapter(this.h);
        baseRecyclerView.setLayoutManager(new LinearLayoutManager(fragment.getContext()));
        final View viewInflate = LayoutInflater.from(fragment.getContext()).inflate(R.layout.__res_0x7f0d3670, (ViewGroup) null);
        C2241808jd c2241808jd2 = this.h;
        if (c2241808jd2 != null) {
            c2241808jd2.LLLZ(viewInflate);
        }
        TimonTransmit.android_view_View_post(viewInflate, new Runnable() { // from class: X.03Oa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
                if (layoutParams == null) {
                    return;
                }
                layoutParams.width = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, layoutParams);
            }
        });
        EventBusWrapper.register(this);
        LIZ().u.observe(fragment.getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 215));
        LIZ().v.observe(fragment.getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 216));
        ((C1304650jwi) lazy.getValue()).d.observe(fragment.getViewLifecycleOwner(), new C2282608qD(new ALambdaS912S0100000_28(this, 571)));
    }
}
