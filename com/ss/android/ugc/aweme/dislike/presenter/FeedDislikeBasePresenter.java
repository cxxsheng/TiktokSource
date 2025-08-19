package com.ss.android.ugc.aweme.dislike.presenter;

import X.C086E;
import X.C1035290cwG;
import X.C1067490dmC;
import X.C1093350eRu;
import X.C1979607iR;
import X.C2253641D2p;
import X.C2322708wg;
import X.C8398039t;
import X.C840490WrM;
import X.InterfaceC1067480dmB;
import X.InterfaceC1659530tB6;
import X.InterfaceC1992507kW;
import Y.ACallableS16S1200000_4;
import Y.AConsumerS125S0100000_38;
import android.content.Context;
import android.os.Handler;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.keva.Keva;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.dislike.FeedDislikeHelperKt;
import com.ss.android.ugc.aweme.dislike.api.FeedDislikeApi;
import com.ss.android.ugc.aweme.dislike.presenter.FeedDislikeBasePresenter;
import com.ss.android.ugc.aweme.feed.event.DislikeEventV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.VideoTagStruct;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS125S1200000_44;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.ALambdaS71S1300000_44;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public abstract class FeedDislikeBasePresenter extends FeedKtAsyncPresenter {
    public static int u;
    public final Lazy q;
    public final Lazy r;
    public Toast s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9561t;

    public abstract String LJJJJLL();

    public FeedDislikeBasePresenter() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS342S0000000_44.get$arr$(355));
        this.r = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS320S0000000_22.get$arr$(743));
        this.f9561t = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.dislike.presenter.FeedDislikeBasePresenter$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "FeedDislikeBasePresenter$handler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public final void LJJJJLI(final Aweme aweme) {
        FeedViewPagerContext feedViewPagerContext;
        FeedViewPagerContext feedViewPagerContext2;
        InterfaceC1659530tB6 interfaceC1659530tB6 = LJJIZ().mFeedContext;
        if (interfaceC1659530tB6 != null && (feedViewPagerContext = interfaceC1659530tB6.feedViewPagerContext()) != null && feedViewPagerContext.moveViewPagerToNext(true)) {
            InterfaceC1659530tB6 interfaceC1659530tB62 = LJJIZ().mFeedContext;
            final VerticalViewPager verticalViewPagerLJFF = null;
            if (interfaceC1659530tB62 != null && (feedViewPagerContext2 = interfaceC1659530tB62.feedViewPagerContext()) != null) {
                verticalViewPagerLJFF = feedViewPagerContext2.LJFF();
            }
            if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
                verticalViewPagerLJFF.LJIIIZ(new C1979607iR() { // from class: X.086F
                    @Override // X.C1979607iR, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrollStateChanged(int i) {
                        if (i == 0) {
                            FeedDislikeBasePresenter feedDislikeBasePresenter = this.a;
                            ((Handler) feedDislikeBasePresenter.f9561t.getValue()).post(new C086E(aweme, feedDislikeBasePresenter));
                            final VerticalViewPager verticalViewPager = verticalViewPagerLJFF;
                            TimonTransmit.android_view_View_post(verticalViewPager, new Runnable() { // from class: X.086G
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    verticalViewPager.LJJIJIL(this);
                                }
                            });
                        }
                    }
                });
                return;
            }
            return;
        }
        ((Handler) this.f9561t.getValue()).post(new C086E(aweme, this));
    }

    public void LJJJJZ(Aweme aweme) {
        String uid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!FeedDislikeHelperKt.LIZIZ(aweme)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", LJJIZ().getEventType());
            eventMapBuilderNewBuilder.appendParam("enter_method", LJJJJLL());
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            User author = aweme.getAuthor();
            if (author != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", uid);
            eventMapBuilderNewBuilder.appendParam("is_new_icon_text", (String) this.r.getValue());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_dislike", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dislike.presenter.FeedDislikeBasePresenter", "com.ss.android.ugc.aweme.dislike.presenter.FeedDislikeBasePresenter", "mobDislikeClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
        }
    }

    public final void LJJJLIIL(Function1<? super Aweme, Unit> function1) {
        long id;
        String strLIZ;
        User author;
        String uid;
        long jLongValue;
        String logExtra;
        long jLongValue2;
        Long creativeId;
        Function1<? super Aweme, Unit> feedDislikeBasePresenter$onDislikeClick$1 = function1;
        Aweme aweme = LJJIZ().getAweme();
        if (aweme == null) {
            return;
        }
        long j = 0;
        ((Keva) this.q.getValue()).storeLong("dislike_cnt", ((Keva) this.q.getValue()).getLong("dislike_cnt", 0L) + 1);
        if (feedDislikeBasePresenter$onDislikeClick$1 == null) {
            feedDislikeBasePresenter$onDislikeClick$1 = new FeedDislikeBasePresenter$onDislikeClick$1(this);
        }
        String toastMsg = C840490WrM.LIZIZ();
        Intrinsics.checkNotNullParameter(toastMsg, "toastMsg");
        Aweme awemeLJJJJI = LJJIZ().LJJJJI();
        if (awemeLJJJJI != null) {
            awemeLJJJJI.setDislikeClicked(1);
            Context context = getQContext().context();
            String eventType = LJJIZ().getEventType();
            String str = "";
            if (awemeLJJJJI.isAd() && C2322708wg.LIZ != 0) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJJJI);
                if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
                    jLongValue = creativeId.longValue();
                } else {
                    jLongValue = 0;
                }
                linkedHashMap.put("creative_id", String.valueOf(jLongValue));
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJJJI);
                if (awemeRawAdLIZIZ2 == null || (logExtra = awemeRawAdLIZIZ2.getLogExtra()) == null) {
                    logExtra = "";
                }
                linkedHashMap.put("log_extra", logExtra);
                linkedHashMap.put("enter_method", LJJJJLL());
                linkedHashMap.put("dislike_ad_type", "aweme_video");
                Long l = awemeLJJJJI.authorUserId;
                if (l != null) {
                    jLongValue2 = l.longValue();
                } else {
                    jLongValue2 = 0;
                }
                linkedHashMap.put("author_id", String.valueOf(jLongValue2));
                linkedHashMap.put("event", "dislike");
                linkedHashMap.put("tag", "draw_ad");
                linkedHashMap.put("refer", "dislike_button");
                FeedDislikeApi.LIZ.getClass();
                FeedDislikeApi.Companion.LIZJ.getValue().adDislikeAweme(5, linkedHashMap).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS125S1200000_44(this, context, toastMsg, 2), 38), new AConsumerS125S0100000_38((Function1) new ALambdaS517S0200000_44(this, context, 19), 38));
            } else {
                Observable.fromCallable(new ACallableS16S1200000_4(awemeLJJJJI, this, eventType, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS71S1300000_44(awemeLJJJJI, this, context, toastMsg, 2), 38), new AConsumerS125S0100000_38((Function1) new ALambdaS517S0200000_44(this, context, 20), 38));
            }
            DislikeEventV2 dislikeEventV2 = new DislikeEventV2();
            Music music = awemeLJJJJI.getMusic();
            if (music != null) {
                id = music.getId();
            } else {
                id = 0;
            }
            dislikeEventV2.LJLIIIL = Long.valueOf(id).toString();
            C1093350eRu.LIZ.getClass();
            VideoTagStruct videoTagStructLIZJ = C1093350eRu.LIZJ(awemeLJJJJI);
            if (videoTagStructLIZJ != null) {
                j = videoTagStructLIZJ.tagId;
            }
            dislikeEventV2.LJLIIL = Long.valueOf(j).toString();
            dislikeEventV2.LJJJJIZL(awemeLJJJJI);
            String aid = awemeLJJJJI.getAid();
            if (aid == null) {
                aid = "";
            }
            dislikeEventV2.LJJIIJZLJL = aid;
            User author2 = awemeLJJJJI.getAuthor();
            if (author2 != null && (uid = author2.getUid()) != null) {
                str = uid;
            }
            dislikeEventV2.LJJJJZ = str;
            Aweme aweme2 = LJJIZ().getAweme();
            String requestId = null;
            if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
                strLIZ = C1035290cwG.LIZ(author);
            } else {
                strLIZ = null;
            }
            dislikeEventV2.LJJLIL = strLIZ;
            dislikeEventV2.LIZJ = eventType;
            dislikeEventV2.LJJJJZI = LJJJJLL();
            Aweme aweme3 = LJJIZ().getAweme();
            if (aweme3 != null) {
                requestId = aweme3.getRequestId();
            }
            dislikeEventV2.LJJJLIIL = requestId;
            dislikeEventV2.LJJLJ = CommonAdDataBaseUtils.LJIIIZ(awemeLJJJJI);
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            dislikeEventV2.LJ("confirm_type", "direct", c8398039t);
            dislikeEventV2.LJ("is_new_icon_text", (String) this.r.getValue(), c8398039t);
            int i = u + 1;
            u = i;
            dislikeEventV2.LJ("dislike_cnt", String.valueOf(i), c8398039t);
            C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
            dislikeEventV2.LJ("is_friend_watching", c2253641D2p.LJJZ(awemeLJJJJI), c8398039t);
            dislikeEventV2.LJ("friend_user_id", c2253641D2p.LJIIIZ(awemeLJJJJI, true), c8398039t);
            C1067490dmC c1067490dmC = InterfaceC1067480dmB.h1;
            VideoItemParams videoItemParamsLJJIZ = LJJIZ();
            c1067490dmC.getClass();
            dislikeEventV2.LJIJJ(C1067490dmC.LIZIZ(videoItemParamsLJJIZ), new String[0]);
            dislikeEventV2.post();
            feedDislikeBasePresenter$onDislikeClick$1.invoke(awemeLJJJJI);
        }
        LJJJJZ(aweme);
    }

    public void LJJJLL(Context context, CharSequence charSequence, int i) {
        Toast toast;
        Intrinsics.checkNotNullParameter(context, "context");
        Toast toast2 = this.s;
        if (toast2 != null) {
            toast2.cancel();
        }
        if (charSequence != null) {
            DuxToast.showText(context, charSequence);
        } else if (i != 0) {
            DuxToast.showText(context, i);
        }
        WeakReference<Toast> weakReference = DuxToast.lastShownToast;
        if (weakReference != null) {
            toast = weakReference.get();
        } else {
            toast = null;
        }
        this.s = toast;
    }
}
