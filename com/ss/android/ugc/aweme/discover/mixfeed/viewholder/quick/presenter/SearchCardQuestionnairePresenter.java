package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter;

import X.C883300YeD;
import X.C883320YeF;
import X.C883330YeG;
import X.C883380YeL;
import X.InterfaceC884060YfR;
import Y.AConsumerS108S0100000_21;
import Y.AObjectS159S0100000_21;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.dragon.reader.lib.utils.RxUtilsKt;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.viewmodel.QuestionnaireStatusEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchCardQuestionnairePresenter extends SearchCardBasePresenter {
    public final WeakReference<InterfaceC884060YfR> l;

    /* renamed from: m, reason: collision with root package name */
    public final String f9463m;
    public C883380YeL n;
    public DetailPageStatusSubscriber o;
    public SearchCardStaggerModel p;
    public final AObjectS159S0100000_21 q;

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter
    public final void a0() {
        Disposable disposable;
        Disposable disposable2;
        DetailPageStatusSubscriber detailPageStatusSubscriber = this.o;
        if (detailPageStatusSubscriber != null) {
            EventCenter.unregisterJsEventSubscriber("event_search_inner_flow_page", detailPageStatusSubscriber);
        }
        DetailPageStatusSubscriber detailPageStatusSubscriber2 = this.o;
        if (detailPageStatusSubscriber2 != null && detailPageStatusSubscriber2.e != null) {
            if (detailPageStatusSubscriber2 != null) {
                disposable = detailPageStatusSubscriber2.e;
            } else {
                disposable = null;
            }
            if (!RxUtilsKt.LIZ(disposable)) {
                DetailPageStatusSubscriber detailPageStatusSubscriber3 = this.o;
                if (detailPageStatusSubscriber3 != null && (disposable2 = detailPageStatusSubscriber3.e) != null) {
                    disposable2.dispose();
                }
                DetailPageStatusSubscriber detailPageStatusSubscriber4 = this.o;
                if (detailPageStatusSubscriber4 != null) {
                    detailPageStatusSubscriber4.e = null;
                }
            }
        }
        this.o = null;
    }

    public final void c0() {
        String aid;
        String desc;
        String nickname;
        int iIntValue;
        C883380YeL c883380YeL;
        MutableLiveData<C883300YeD> mutableLiveData;
        C883300YeD value;
        Function0<Integer> function0;
        Aweme aweme;
        User author;
        Aweme aweme2;
        Aweme aweme3;
        SearchCardStaggerModel searchCardStaggerModel = this.p;
        QuestionnaireStatusEnum questionnaireStatusEnum = null;
        if (searchCardStaggerModel != null && (aweme3 = searchCardStaggerModel.f8617m) != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        SearchCardStaggerModel searchCardStaggerModel2 = this.p;
        if (searchCardStaggerModel2 != null && (aweme2 = searchCardStaggerModel2.f8617m) != null) {
            desc = aweme2.getDesc();
        } else {
            desc = null;
        }
        SearchCardStaggerModel searchCardStaggerModel3 = this.p;
        if (searchCardStaggerModel3 != null && (aweme = searchCardStaggerModel3.f8617m) != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        SearchCardStaggerModel searchCardStaggerModel4 = this.p;
        if (searchCardStaggerModel4 != null && (function0 = searchCardStaggerModel4.f9459Y) != null) {
            iIntValue = function0.invoke().intValue();
        } else {
            iIntValue = -1;
        }
        C883330YeG c883330YeG = new C883330YeG(aid, desc, nickname, iIntValue);
        C883380YeL c883380YeL2 = this.n;
        if (c883380YeL2 != null && (mutableLiveData = c883380YeL2.a) != null && (value = mutableLiveData.getValue()) != null) {
            questionnaireStatusEnum = value.LIZ;
        }
        if (questionnaireStatusEnum == QuestionnaireStatusEnum.SHOWING && (c883380YeL = this.n) != null) {
            c883380YeL.a.setValue(new C883300YeD(QuestionnaireStatusEnum.SHOWED, c883330YeG));
        }
        EventBusWrapper.post(new C883320YeF(2, "close_recom_words", 0));
    }

    public final void d0() {
        String aid;
        String desc;
        int iIntValue;
        Function0<Integer> function0;
        Aweme aweme;
        User author;
        Aweme aweme2;
        Aweme aweme3;
        SearchCardStaggerModel searchCardStaggerModel = this.p;
        String nickname = null;
        if (searchCardStaggerModel != null && (aweme3 = searchCardStaggerModel.f8617m) != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        SearchCardStaggerModel searchCardStaggerModel2 = this.p;
        if (searchCardStaggerModel2 != null && (aweme2 = searchCardStaggerModel2.f8617m) != null) {
            desc = aweme2.getDesc();
        } else {
            desc = null;
        }
        SearchCardStaggerModel searchCardStaggerModel3 = this.p;
        if (searchCardStaggerModel3 != null && (aweme = searchCardStaggerModel3.f8617m) != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        }
        SearchCardStaggerModel searchCardStaggerModel4 = this.p;
        if (searchCardStaggerModel4 != null && (function0 = searchCardStaggerModel4.f9459Y) != null) {
            iIntValue = function0.invoke().intValue();
        } else {
            iIntValue = -1;
        }
        C883330YeG c883330YeG = new C883330YeG(aid, desc, nickname, iIntValue);
        C883380YeL c883380YeL = this.n;
        if (c883380YeL != null) {
            c883380YeL.a.setValue(new C883300YeD(QuestionnaireStatusEnum.SHOWING, c883330YeG));
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        Disposable disposable;
        Disposable disposable2;
        MutableLiveData<Boolean> mutableLiveData;
        super.onUnBind();
        C883380YeL c883380YeL = this.n;
        if (c883380YeL != null && (mutableLiveData = c883380YeL.b) != null) {
            mutableLiveData.removeObserver(this.q);
        }
        DetailPageStatusSubscriber detailPageStatusSubscriber = this.o;
        if (detailPageStatusSubscriber != null) {
            EventCenter.unregisterJsEventSubscriber("event_search_inner_flow_page", detailPageStatusSubscriber);
        }
        DetailPageStatusSubscriber detailPageStatusSubscriber2 = this.o;
        if (detailPageStatusSubscriber2 != null && detailPageStatusSubscriber2.e != null) {
            if (detailPageStatusSubscriber2 != null) {
                disposable = detailPageStatusSubscriber2.e;
            } else {
                disposable = null;
            }
            if (!RxUtilsKt.LIZ(disposable)) {
                DetailPageStatusSubscriber detailPageStatusSubscriber3 = this.o;
                if (detailPageStatusSubscriber3 != null && (disposable2 = detailPageStatusSubscriber3.e) != null) {
                    disposable2.dispose();
                }
                DetailPageStatusSubscriber detailPageStatusSubscriber4 = this.o;
                if (detailPageStatusSubscriber4 != null) {
                    detailPageStatusSubscriber4.e = null;
                }
            }
        }
        this.o = null;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter
    public final void Y(SearchCardStaggerModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        try {
            AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS546S0200000_21(this, model, 51));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mix.vie.q.pre.SearchCardQuestionnairePresenter", "obisaf", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static final class DetailPageStatusSubscriber implements JsEventSubscriber {
        public WeakReference<SearchCardStaggerModel> a;
        public WeakReference<String> b;
        public WeakReference<C883380YeL> c;
        public WeakReference<InterfaceC884060YfR> d;
        public Disposable e;

        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            this.e = Flowable.LJJIL(1500L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).LJJIJ(new AConsumerS108S0100000_21(new ALambdaS494S0200000_21(this, jsEvent, 23), 4));
        }
    }

    public SearchCardQuestionnairePresenter(WeakReference<InterfaceC884060YfR> uiCallback, String scene) {
        Intrinsics.checkNotNullParameter(uiCallback, "uiCallback");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.l = uiCallback;
        this.f9463m = scene;
        this.q = new AObjectS159S0100000_21(this, 207);
    }
}
