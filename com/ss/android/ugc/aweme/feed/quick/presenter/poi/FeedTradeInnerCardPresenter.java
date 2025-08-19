package com.ss.android.ugc.aweme.feed.quick.presenter.poi;

import X.AbstractC1321470kNq;
import X.C028L;
import X.C08F2;
import X.C08F4;
import X.C1002310c54;
import X.C1006140cBF;
import X.C1025120cfr;
import X.C1674800tZj;
import X.C16DC;
import X.C16DE;
import X.C16DJ;
import X.C16DK;
import X.C813820VpR;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.net.Uri;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.commerce.base.number.NumberFormatUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.event.UpdateDataEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.sdk.SchemaConfig;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiFeedDouInnerCardConf;
import com.ss.android.ugc.aweme.poi.model.PoiSpuStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTradeAwemeListDouItemStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS153S0110000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class FeedTradeInnerCardPresenter extends FeedKtAsyncPresenter {
    public PoiFeedDouInnerCardConf q;
    public BulletContainerView r;
    public ConstraintLayout s;

    /* renamed from: t, reason: collision with root package name */
    public PoiFeedParam f10057t;
    public final C1674800tZj u = new IBulletLifeCycle.Base() { // from class: X.0tZj
        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadFail(Uri uri, Throwable e) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(e, "e");
            BulletContainerView bulletContainerView = this.a.r;
            if (bulletContainerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("poiLynxLayout");
                bulletContainerView = null;
            }
            bulletContainerView.setVisibility(8);
        }
    };
    public final C08F2 v = new AnimatorListenerAdapter() { // from class: X.08F2
        public DelegateAnimatorListener _d_p;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            String aid;
            Intrinsics.checkNotNullParameter(animation, "animation");
            if (this.a.LJJJ() && this.a.LJJIZ().feedItemFragment != null && this.a.LJJIZ().feedItemFragment.isAdded() && !this.a.LJJIZ().feedItemFragment.isDetached()) {
                QContext qContext = this.a.getQContext();
                C1025120cfr feedItemFragment = this.a.LJJIZ().feedItemFragment;
                Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                QLiveData<String> qLiveData = ((FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment)).T2;
                Aweme awemeLJJIJLIJ = this.a.LJJIJLIJ();
                if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
                    aid = "";
                }
                qLiveData.setValue(aid);
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        PoiFeedDouInnerCardConf poiFeedDouInnerCardConf = this.q;
        if (poiFeedDouInnerCardConf != null && Intrinsics.areEqual(poiFeedDouInnerCardConf.getCanCloseCard(), Boolean.TRUE) && this.s != null) {
            getQuery().LJJ(new ALambdaS873S0100000_42(this, 205));
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [X.16DC] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.08F3] */
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        C1025120cfr c1025120cfr;
        VideoItemParams videoItemParamsLJJIZ;
        C1025120cfr c1025120cfr2;
        FeedParam feedParamLJJ;
        PoiFeedParam poiFeedParam;
        FeedParam feedParamLJJ2;
        PoiFeedParam poiFeedParam2;
        PoiFeedDouInnerCardConf mTradeInnerCardConf;
        Number openTimeMS;
        Integer mTradeInnerFeedUIExp;
        C16DC c16dc;
        PoiFeedDouInnerCardConf poiFeedDouInnerCardConf = this.q;
        if (poiFeedDouInnerCardConf != null && Intrinsics.areEqual(poiFeedDouInnerCardConf.getCanCloseCard(), Boolean.TRUE)) {
            VideoItemParams videoItemParamsLJJIZ2 = LJJIZ();
            if (videoItemParamsLJJIZ2 != null && (c1025120cfr = videoItemParamsLJJIZ2.feedItemFragment) != null && c1025120cfr.isAdded() && (videoItemParamsLJJIZ = LJJIZ()) != null && (c1025120cfr2 = videoItemParamsLJJIZ.feedItemFragment) != null && !c1025120cfr2.isDetached()) {
                C16DE c16de = (C16DE) ViewModelProviders.of(getQContext().activity()).get(C16DE.class);
                VideoItemParams videoItemParamsLJJIZ3 = LJJIZ();
                final ?? r5 = new C08F4() { // from class: X.08F3
                    @Override // X.C08F4
                    public final void LIZ() {
                        C1025120cfr c1025120cfr3;
                        VideoItemParams videoItemParamsLJJIZ4;
                        C1025120cfr c1025120cfr4;
                        String aid;
                        VideoItemParams videoItemParamsLJJIZ5 = this.LIZ.LJJIZ();
                        if (videoItemParamsLJJIZ5 != null && (c1025120cfr3 = videoItemParamsLJJIZ5.feedItemFragment) != null && c1025120cfr3.isAdded() && (videoItemParamsLJJIZ4 = this.LIZ.LJJIZ()) != null && (c1025120cfr4 = videoItemParamsLJJIZ4.feedItemFragment) != null && !c1025120cfr4.isDetached()) {
                            QContext qContext = this.LIZ.getQContext();
                            C1025120cfr feedItemFragment = this.LIZ.LJJIZ().feedItemFragment;
                            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                            QLiveData<String> qLiveData = ((FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment)).H2;
                            Aweme awemeLJJIJLIJ = this.LIZ.LJJIJLIJ();
                            if (awemeLJJIJLIJ != null) {
                                aid = awemeLJJIJLIJ.getAid();
                            } else {
                                aid = null;
                            }
                            qLiveData.postValue(aid);
                        }
                    }
                };
                PoiFeedDouInnerCardConf poiFeedDouInnerCardConf2 = this.q;
                c16de.getClass();
                C16DC c16dc2 = c16de.a;
                if (c16dc2 != null) {
                    c16dc2.cancel();
                }
                if (videoItemParamsLJJIZ3 != null && (feedParamLJJ = videoItemParamsLJJIZ3.LJJ()) != null && (poiFeedParam = feedParamLJJ.getPoiFeedParam()) != null && poiFeedParam.getMTradeInnerCardConf() != null && videoItemParamsLJJIZ3 != null && (feedParamLJJ2 = videoItemParamsLJJIZ3.LJJ()) != null && (poiFeedParam2 = feedParamLJJ2.getPoiFeedParam()) != null && (mTradeInnerCardConf = poiFeedParam2.getMTradeInnerCardConf()) != null && Intrinsics.areEqual(mTradeInnerCardConf.getCanCloseCard(), Boolean.TRUE)) {
                    if (poiFeedDouInnerCardConf2 == null || (openTimeMS = poiFeedDouInnerCardConf2.getOpenTimeMS()) == null) {
                        openTimeMS = 5000L;
                    }
                    final long jLongValue = openTimeMS.longValue();
                    c16de.a = new CountDownTimer(jLongValue, r5) { // from class: X.16DC
                        public final C08F4 LIZ;
                        public AsyncContext _async_context;

                        @Override // android.os.CountDownTimer
                        public final void onTick(long j) {
                        }

                        @Override // android.os.CountDownTimer
                        public final void onFinish() {
                            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                            try {
                                this.LIZ.LIZ();
                            } finally {
                                CallbackContextCarrier.restore(zReplay);
                            }
                        }

                        {
                            Intrinsics.checkNotNullParameter(r5, "listener");
                            this.LIZ = r5;
                        }
                    };
                    if (poiFeedParam2 == null || (((mTradeInnerFeedUIExp = poiFeedParam2.getMTradeInnerFeedUIExp()) != null && mTradeInnerFeedUIExp.intValue() == 0) || !Intrinsics.areEqual(poiFeedParam2.getMIsInnerFeedAutoPopUp(), Boolean.TRUE))) {
                        C16DC c16dc3 = c16de.a;
                        if (c16dc3 != null) {
                            CallbackContextCarrier.captureAndSet(c16dc3);
                            c16dc3.start();
                            return;
                        }
                        return;
                    }
                    if (C16DJ.LIZ || (c16dc = c16de.a) == null) {
                        return;
                    }
                    CallbackContextCarrier.captureAndSet(c16dc);
                    c16dc.start();
                    return;
                }
                return;
            }
            return;
        }
        getQuery().LJJ(new ALambdaS873S0100000_42(this, 204));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJI(int i) {
        C16DJ.LIZIZ = false;
    }

    @Subscribe
    public final void hideWithAnim(C813820VpR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getQuery().LJJ(new ALambdaS873S0100000_42(this, 206));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        QContext qContext = getQContext();
        C1025120cfr feedItemFragment = LJJIZ().feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
        if (LJJJ()) {
            QLiveData<Boolean> qLiveData = feedItemFragmentVM.G2;
            C1025120cfr feedItemFragment2 = LJJIZ().feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
            qLiveData.observe(feedItemFragment2, new AbstractC1321470kNq<Boolean>() { // from class: X.16DB
                @Override // X.AbstractC1321470kNq
                public final void LIZ(Boolean bool) {
                    this.a.getQuery().LJJ(new ALambdaS153S0110000_42(bool.booleanValue(), this.a, 0));
                }
            });
        }
    }

    public final String LJJJJLI(int i) {
        if (i % 100 == 0) {
            return String.valueOf(i / 100);
        }
        if (i % 10 == 0) {
            return NumberFormatUtilKt.LIZ(i / 100, 1);
        }
        return NumberFormatUtilKt.LIZ(i / 100, 2);
    }

    @Subscribe
    public final void startTimerWhenAutoList(C16DK event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!C16DJ.LIZIZ) {
            C16DC c16dc = ((C16DE) ViewModelProviders.of(getQContext().activity()).get(C16DE.class)).a;
            if (c16dc != null) {
                CallbackContextCarrier.captureAndSet(c16dc);
                c16dc.start();
            }
            C16DJ.LIZIZ = true;
        }
    }

    public final void LJJJJLL(Aweme aweme, PoiFeedParam poiFeedParam) {
        String str;
        String backendTypeCode;
        String city;
        String str2;
        String aid;
        String authorUid;
        String awemeId;
        String mTradeOuterGroupType;
        Integer mTradeIsNameL3;
        PoiStruct poiStruct;
        PoiStruct poiStruct2;
        PoiStruct poiStruct3;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "dou_discount_video_page");
        String str3 = "";
        if (aweme == null || (poiStruct3 = aweme.getPoiStruct()) == null || (str = poiStruct3.poiId) == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str);
        if (aweme == null || (poiStruct2 = aweme.getPoiStruct()) == null || (backendTypeCode = poiStruct2.getBackendTypeCode()) == null) {
            backendTypeCode = "";
        }
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", backendTypeCode);
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        String string = null;
        if (awemeLJJIJLIJ != null && (poiStruct = awemeLJJIJLIJ.getPoiStruct()) != null) {
            city = poiStruct.getCity();
        } else {
            city = null;
        }
        if (StringsKt__StringsJVMKt.equals(city, C1006140cBF.LIZJ(), true)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str2);
        if (poiFeedParam != null && (mTradeIsNameL3 = poiFeedParam.getMTradeIsNameL3()) != null) {
            string = mTradeIsNameL3.toString();
        }
        eventMapBuilderNewBuilder.appendParam("is_name_l3", string);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (poiFeedParam == null || (awemeId = poiFeedParam.getAwemeId()) == null) {
            awemeId = "";
        }
        eventMapBuilderNewBuilder.appendParam("outer_group_id", awemeId);
        if (poiFeedParam != null && (mTradeOuterGroupType = poiFeedParam.getMTradeOuterGroupType()) != null) {
            str3 = mTradeOuterGroupType;
        }
        eventMapBuilderNewBuilder.appendParam("outer_group_type", str3);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("inner_store_poi_card_show", mapBuilder);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        boolean z;
        VideoItemParams videoItemParams;
        final Aweme aweme;
        final PoiTradeAwemeListDouItemStruct listDouItemStruct;
        final PoiSpuStruct poiSpuStruct;
        String str;
        final String str2;
        PoiFeedParam poiFeedParam;
        PoiFeedDouInnerCardConf mTradeInnerCardConf;
        String poiCardSchema;
        String str3;
        String str4;
        String backendTypeCode;
        String city;
        String str5;
        String string;
        String awemeId;
        String mTradeOuterGroupType;
        String serviceType;
        String poiCardSchema2;
        PoiExtJsonStruct poiExtJsonStruct;
        Integer mTradeIsNameL3;
        PoiStruct poiStruct;
        VideoItemParams videoItemParams2;
        FeedParam feedParamLJJ;
        PoiTradeAwemeListDouItemStruct listDouItemStruct2;
        UrlModel poiHeadImagedefault;
        List<String> urlList;
        UrlModel urlModel;
        List<String> urlList2;
        Intrinsics.checkNotNullParameter(view, "view");
        EventBusWrapper.register(this);
        if (qModel != null && ((z = qModel instanceof VideoItemParams)) && (videoItemParams = (VideoItemParams) qModel) != null && (aweme = videoItemParams.getAweme()) != null) {
            PoiBizStruct poiBizStruct = aweme.getPoiBizStruct();
            if (poiBizStruct != null) {
                listDouItemStruct = poiBizStruct.getListDouItemStruct();
            } else {
                listDouItemStruct = null;
            }
            PoiBizStruct poiBizStruct2 = aweme.getPoiBizStruct();
            if (poiBizStruct2 != null) {
                poiSpuStruct = poiBizStruct2.getPoiSpuStruct();
            } else {
                poiSpuStruct = null;
            }
            PoiStruct poiStruct2 = aweme.getPoiStruct();
            String str6 = "";
            if (poiStruct2 != null && (urlModel = poiStruct2.coverItem) != null && (urlList2 = urlModel.getUrlList()) != null) {
                if (urlList2.size() <= 0) {
                    str = "";
                } else {
                    str = urlList2.get(0);
                }
            } else {
                str = null;
            }
            PoiBizStruct poiBizStruct3 = aweme.getPoiBizStruct();
            if (poiBizStruct3 != null && (listDouItemStruct2 = poiBizStruct3.getListDouItemStruct()) != null && (poiHeadImagedefault = listDouItemStruct2.getPoiHeadImagedefault()) != null && (urlList = poiHeadImagedefault.getUrlList()) != null) {
                if (urlList.size() <= 0) {
                    str2 = "";
                } else {
                    str2 = urlList.get(0);
                }
            } else {
                str2 = null;
            }
            if (!TextUtils.isEmpty(str)) {
                str2 = str;
            }
            if (z && (videoItemParams2 = (VideoItemParams) qModel) != null && (feedParamLJJ = videoItemParams2.LJJ()) != null) {
                poiFeedParam = feedParamLJJ.getPoiFeedParam();
            } else {
                poiFeedParam = null;
            }
            this.f10057t = poiFeedParam;
            if (poiFeedParam != null) {
                mTradeInnerCardConf = poiFeedParam.getMTradeInnerCardConf();
            } else {
                mTradeInnerCardConf = null;
            }
            this.q = mTradeInnerCardConf;
            if (mTradeInnerCardConf != null && (poiCardSchema = mTradeInnerCardConf.getPoiCardSchema()) != null && !StringsKt__StringsKt.isBlank(poiCardSchema)) {
                PoiFeedParam poiFeedParam2 = this.f10057t;
                List<String> list = C028L.LIZ;
                Pair[] pairArr = new Pair[12];
                PoiStruct poiStruct3 = aweme.getPoiStruct();
                if (poiStruct3 != null) {
                    str3 = poiStruct3.poiId;
                } else {
                    str3 = null;
                }
                pairArr[0] = TuplesKt.to("id", str3);
                pairArr[1] = TuplesKt.to("enter_from", "dou_discount_video_page");
                PoiStruct poiStruct4 = aweme.getPoiStruct();
                if (poiStruct4 == null || (str4 = poiStruct4.poiId) == null) {
                    str4 = "";
                }
                pairArr[2] = TuplesKt.to("poi_id", str4);
                PoiStruct poiStruct5 = aweme.getPoiStruct();
                if (poiStruct5 == null || (backendTypeCode = poiStruct5.getBackendTypeCode()) == null) {
                    backendTypeCode = "";
                }
                pairArr[3] = TuplesKt.to("poi_backend_type", backendTypeCode);
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ != null && (poiStruct = awemeLJJIJLIJ.getPoiStruct()) != null) {
                    city = poiStruct.getCity();
                } else {
                    city = null;
                }
                if (StringsKt__StringsJVMKt.equals(city, C1006140cBF.LIZJ(), true)) {
                    str5 = ProfileManager.VERSION;
                } else {
                    str5 = "0";
                }
                pairArr[4] = TuplesKt.to("poi_device_samecity", str5);
                if (poiFeedParam2 != null && (mTradeIsNameL3 = poiFeedParam2.getMTradeIsNameL3()) != null) {
                    string = mTradeIsNameL3.toString();
                } else {
                    string = null;
                }
                pairArr[5] = TuplesKt.to("is_name_l3", string);
                String aid = aweme.getAid();
                if (aid == null) {
                    aid = "";
                }
                pairArr[6] = TuplesKt.to("group_id", aid);
                String authorUid = aweme.getAuthorUid();
                if (authorUid == null) {
                    authorUid = "";
                }
                pairArr[7] = TuplesKt.to("author_id", authorUid);
                if (poiFeedParam2 == null || (awemeId = poiFeedParam2.getAwemeId()) == null) {
                    awemeId = "";
                }
                pairArr[8] = TuplesKt.to("outer_group_id", awemeId);
                if (poiFeedParam2 == null || (mTradeOuterGroupType = poiFeedParam2.getMTradeOuterGroupType()) == null) {
                    mTradeOuterGroupType = "";
                }
                pairArr[9] = TuplesKt.to("outer_group_type", mTradeOuterGroupType);
                pairArr[10] = TuplesKt.to("enter_method", "inner_store_card_click");
                PoiStruct poiStruct6 = aweme.getPoiStruct();
                if (poiStruct6 == null || (poiExtJsonStruct = poiStruct6.poiJsonStruct) == null || (serviceType = poiExtJsonStruct.getServiceType()) == null) {
                    serviceType = "";
                }
                pairArr[11] = TuplesKt.to("service_type", serviceType);
                final String strLIZ = C028L.LIZ("//poi/detail", MapsKt__MapsKt.mapOf(pairArr), null, 12);
                if (strLIZ == null) {
                    strLIZ = "";
                }
                if (StringsKt__StringsKt.isBlank(strLIZ)) {
                    return;
                }
                PoiFeedDouInnerCardConf poiFeedDouInnerCardConf = this.q;
                if (poiFeedDouInnerCardConf != null && (poiCardSchema2 = poiFeedDouInnerCardConf.getPoiCardSchema()) != null) {
                    str6 = poiCardSchema2;
                }
                final Uri uriOldToNew = BulletUriBuilder.oldToNew(str6);
                final BulletContext orCreateContext = BulletContextManager.Companion.getInstance().getOrCreateContext("default_bid", uriOldToNew, null, true, new SchemaConfig());
                getQuery().LJJ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.feed.quick.presenter.poi.FeedTradeInnerCardPresenter$onAsyncBind$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                        int iIntValue;
                        String bizZone;
                        String rankText;
                        String distance;
                        String poiName;
                        String spuName;
                        int iLongValue;
                        boolean zBooleanValue;
                        String str7;
                        String backendTypeCode2;
                        String city2;
                        String str8;
                        int iIntValue2;
                        String aid2;
                        String authorUid2;
                        String awemeId2;
                        String mTradeOuterGroupType2;
                        Integer mTradeIsNameL32;
                        PoiStruct poiStruct7;
                        PoiStruct poiStruct8;
                        PoiStruct poiStruct9;
                        Boolean canCloseCard;
                        Long price;
                        Integer avgPrice;
                        FeedTradeInnerCardPresenter feedTradeInnerCardPresenter = this.this$0;
                        feedTradeInnerCardPresenter.r = (BulletContainerView) feedTradeInnerCardPresenter.getQuery().LJIIJ(R.id.t_z).LJJIJIL();
                        FeedTradeInnerCardPresenter feedTradeInnerCardPresenter2 = this.this$0;
                        feedTradeInnerCardPresenter2.s = (ConstraintLayout) feedTradeInnerCardPresenter2.getQuery().LJIIJ(R.id._039_res_0x7f0ab039).LJJIJIL();
                        BulletContainerView bulletContainerView = this.this$0.r;
                        ConstraintLayout constraintLayout = null;
                        if (bulletContainerView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("poiLynxLayout");
                            bulletContainerView = null;
                        }
                        Uri uri = uriOldToNew;
                        BulletContext bulletContext = orCreateContext;
                        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                        contextProviderFactory.registerHolder(LynxInitDataWrapper.class, null);
                        bulletContainerView.loadUri(uri, null, bulletContext, contextProviderFactory, this.this$0.u);
                        BulletContainerView bulletContainerView2 = this.this$0.r;
                        if (bulletContainerView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("poiLynxLayout");
                            bulletContainerView2 = null;
                        }
                        JSONObject jSONObject = new JSONObject();
                        FeedTradeInnerCardPresenter feedTradeInnerCardPresenter3 = this.this$0;
                        PoiTradeAwemeListDouItemStruct poiTradeAwemeListDouItemStruct = listDouItemStruct;
                        String str9 = str2;
                        PoiSpuStruct poiSpuStruct2 = poiSpuStruct;
                        String str10 = strLIZ;
                        Aweme aweme2 = aweme;
                        if (poiTradeAwemeListDouItemStruct != null && (avgPrice = poiTradeAwemeListDouItemStruct.getAvgPrice()) != null) {
                            iIntValue = avgPrice.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        jSONObject.put("avg_price", feedTradeInnerCardPresenter3.LJJJJLI(iIntValue));
                        String str11 = "";
                        if (poiTradeAwemeListDouItemStruct == null || (bizZone = poiTradeAwemeListDouItemStruct.getBizZone()) == null) {
                            bizZone = "";
                        }
                        jSONObject.put("biz_poi_zone", bizZone);
                        if (poiTradeAwemeListDouItemStruct == null || (rankText = poiTradeAwemeListDouItemStruct.getRankText()) == null) {
                            rankText = "";
                        }
                        jSONObject.put("board_name", rankText);
                        if (poiTradeAwemeListDouItemStruct == null || (distance = poiTradeAwemeListDouItemStruct.getDistance()) == null) {
                            distance = "";
                        }
                        jSONObject.put("distance_text", distance);
                        if (str9 == null) {
                            str9 = "";
                        }
                        jSONObject.put("poi_image_cover", str9);
                        if (poiTradeAwemeListDouItemStruct == null || (poiName = poiTradeAwemeListDouItemStruct.getPoiName()) == null) {
                            poiName = "";
                        }
                        jSONObject.put("poi_name", poiName);
                        if (poiSpuStruct2 == null || (spuName = poiSpuStruct2.getSpuName()) == null) {
                            spuName = "";
                        }
                        jSONObject.put("spu_name", spuName);
                        if (poiSpuStruct2 != null && (price = poiSpuStruct2.getPrice()) != null) {
                            iLongValue = (int) price.longValue();
                        } else {
                            iLongValue = 0;
                        }
                        jSONObject.put("spu_price", feedTradeInnerCardPresenter3.LJJJJLI(iLongValue));
                        PoiFeedDouInnerCardConf poiFeedDouInnerCardConf2 = feedTradeInnerCardPresenter3.q;
                        if (poiFeedDouInnerCardConf2 != null && (canCloseCard = poiFeedDouInnerCardConf2.getCanCloseCard()) != null) {
                            zBooleanValue = canCloseCard.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        jSONObject.put("can_close", zBooleanValue);
                        jSONObject.put("poi_detail_schema", str10);
                        if (aweme2 == null || (poiStruct9 = aweme2.getPoiStruct()) == null || (str7 = poiStruct9.poiId) == null) {
                            str7 = "";
                        }
                        jSONObject.put("poi_id", str7);
                        if (aweme2 == null || (poiStruct8 = aweme2.getPoiStruct()) == null || (backendTypeCode2 = poiStruct8.getBackendTypeCode()) == null) {
                            backendTypeCode2 = "";
                        }
                        jSONObject.put("poi_backend_type", backendTypeCode2);
                        Aweme awemeLJJIJLIJ2 = feedTradeInnerCardPresenter3.LJJIJLIJ();
                        if (awemeLJJIJLIJ2 != null && (poiStruct7 = awemeLJJIJLIJ2.getPoiStruct()) != null) {
                            city2 = poiStruct7.getCity();
                        } else {
                            city2 = null;
                        }
                        if (StringsKt__StringsJVMKt.equals(city2, C1006140cBF.LIZJ(), true)) {
                            str8 = ProfileManager.VERSION;
                        } else {
                            str8 = "0";
                        }
                        jSONObject.put("poi_device_samecity", str8);
                        PoiFeedParam poiFeedParam3 = feedTradeInnerCardPresenter3.f10057t;
                        if (poiFeedParam3 != null && (mTradeIsNameL32 = poiFeedParam3.getMTradeIsNameL3()) != null) {
                            iIntValue2 = mTradeIsNameL32.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        jSONObject.put("is_name_l3", iIntValue2);
                        if (aweme2 == null || (aid2 = aweme2.getAid()) == null) {
                            aid2 = "";
                        }
                        jSONObject.put("group_id", aid2);
                        if (aweme2 == null || (authorUid2 = aweme2.getAuthorUid()) == null) {
                            authorUid2 = "";
                        }
                        jSONObject.put("author_id", authorUid2);
                        PoiFeedParam poiFeedParam4 = feedTradeInnerCardPresenter3.f10057t;
                        if (poiFeedParam4 == null || (awemeId2 = poiFeedParam4.getAwemeId()) == null) {
                            awemeId2 = "";
                        }
                        jSONObject.put("outer_group_id", awemeId2);
                        PoiFeedParam poiFeedParam5 = feedTradeInnerCardPresenter3.f10057t;
                        if (poiFeedParam5 != null && (mTradeOuterGroupType2 = poiFeedParam5.getMTradeOuterGroupType()) != null) {
                            str11 = mTradeOuterGroupType2;
                        }
                        jSONObject.put("outer_group_type", str11);
                        bulletContainerView2.onEvent(new UpdateDataEvent(jSONObject));
                        PoiFeedDouInnerCardConf poiFeedDouInnerCardConf3 = this.this$0.q;
                        if (poiFeedDouInnerCardConf3 != null && Intrinsics.areEqual(poiFeedDouInnerCardConf3.getCanCloseCard(), Boolean.TRUE)) {
                            ConstraintLayout constraintLayout2 = this.this$0.s;
                            if (constraintLayout2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("poiLynxContainer");
                                constraintLayout2 = null;
                            }
                            constraintLayout2.animate().cancel();
                            ConstraintLayout constraintLayout3 = this.this$0.s;
                            if (constraintLayout3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("poiLynxContainer");
                            } else {
                                constraintLayout = constraintLayout3;
                            }
                            constraintLayout.setAlpha(0.0f);
                        } else {
                            this.this$0.getQuery().LJJ(new ALambdaS873S0100000_42(this.this$0, 207));
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }
}
