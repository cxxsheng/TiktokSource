package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor;

import X.AbstractC623770ORw;
import X.AbstractC623850OSe;
import X.C0OML;
import X.C0OMM;
import X.C0OPM;
import X.C0OQC;
import X.C0OQW;
import X.C0ORT;
import X.C0OS0;
import X.C0OUP;
import X.C0OV6;
import X.C0OV9;
import X.C0OVD;
import X.C0OWG;
import X.C0OXC;
import X.C0OXX;
import X.C0OY9;
import X.C0OYD;
import X.C1184810gpQ;
import X.C2214471Bf0;
import X.C2214481Bf1;
import X.C2345541Gkv;
import X.C622280OMd;
import X.C623200OPr;
import X.C623620ORh;
import X.C623660ORl;
import X.C623800ORz;
import X.C623840OSd;
import X.C623950OSo;
import X.C623980OSr;
import X.C623990OSs;
import X.C624110OTe;
import X.C624470OUo;
import X.InterfaceC19884712kM;
import X.InterfaceC623520OQx;
import X.InterfaceC624230OTq;
import X.InterfaceC624370OUe;
import X.RunnableC623760ORv;
import Y.AConsumerS101S0100000_14;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.common.api.IBottomRightCardBtmInfo;
import com.bytedance.android.ec.common.api.IGetExplainPromotion;
import com.bytedance.android.ec.common.api.IOpenSchemaProxy;
import com.bytedance.android.ec.common.api.card.type.FromType;
import com.bytedance.android.ec.common.api.jump.EcomEntranceForm;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.common.api.jump.model.BaseParamsKt;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PageParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.promotion.ECUICampaign;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.ec.model.response.ECPopProductInfo;
import com.bytedance.android.ec.model.response.ECPromotionPriceResponse;
import com.bytedance.android.ec.model.response.PromotionPriceInfo;
import com.bytedance.android.livesdk.livecommerce.define.PromotionUpdateQueryFromType;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import com.bytedance.android.livesdk.livecommerce.promotion.card.DefaultPromotionSimpleSku;
import com.bytedance.android.livesdk.livecommerce.room.controller.CoreRequests;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS4S3600000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ExplainCardViewModel extends AbstractC623770ORw {
    public static final /* synthetic */ int G = 0;
    public C0OQW A;
    public C0OPM B;
    public final Lazy C;
    public int D;
    public RunnableC623760ORv E;
    public final Function2<String, BtmModel, Boolean> F;
    public final IGetExplainPromotion b;
    public final FromType c;
    public final ILiveRoomInfo d;
    public final LiveRoomParams e;
    public final IBottomRightCardBtmInfo f;
    public final C0OV6 g;
    public IOpenSchemaProxy h;
    public Function0<? extends Map<String, ? extends Map<String, String>>> i;
    public final QLiveData<ECUIPromotion> j;
    public final QLiveData<C0ORT<Unit>> k;
    public IPromotionJumpDispatcher l;

    /* renamed from: m, reason: collision with root package name */
    public C0OML f6869m;
    public C0OML n;
    public IPromotionJumpDispatcher o;
    public final C0OV9 p;
    public final boolean q;
    public boolean r;
    public final QLiveData<C0ORT<Unit>> s;

    /* renamed from: t, reason: collision with root package name */
    public String f6870t;
    public long u;
    public final QLiveData<C0ORT<Unit>> v;
    public final QLiveData<C623620ORh> w;
    public final QLiveData<C0ORT<Unit>> x;
    public final QLiveData<C0ORT<ECHotAtmosphere>> y;
    public final QLiveData<String> z;

    public final boolean gl1() {
        return this.c.isFromLive();
    }

    public final C0OUP dl1() {
        return this.g.LJJIIJ().LJJIIZ().LJJIZ();
    }

    public final InterfaceC624230OTq el1() {
        return (InterfaceC624230OTq) this.C.getValue();
    }

    @Override // X.AbstractC623770ORw, com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        RunnableC623760ORv runnableC623760ORv = this.E;
        if (runnableC623760ORv != null) {
            QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZIZ, runnableC623760ORv);
            this.E = null;
        }
    }

    public final PromotionParams Yk1(ECUIPromotion promotion) {
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        return (PromotionParams) BaseParamsKt.orEmpty(this.n).buildParams(Reflection.getOrCreateKotlinClass(PromotionParams.class), new PromotionParams.Factory(promotion));
    }

    public final PromotionParams al1(ECUIPromotion promotion) {
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        return (PromotionParams) BaseParamsKt.orEmpty(this.f6869m).buildParams(Reflection.getOrCreateKotlinClass(PromotionParams.class), new PromotionParams.Factory(promotion));
    }

    public final void Zk1(String str, boolean z) {
        AbstractC623850OSe abstractC623850OSe;
        if (this.f6869m == null) {
            AbsBaseParams absBaseParamsOrEmpty = BaseParamsKt.orEmpty(this.e);
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(PageParams.class);
            String str2 = "c0.d0";
            EcomEntranceForm.LivePopupCard livePopupCard = EcomEntranceForm.LivePopupCard.INSTANCE;
            if (z) {
                abstractC623850OSe = C623990OSs.LIZIZ;
            } else {
                abstractC623850OSe = C623980OSr.LIZIZ;
            }
            JSONObject jSONObject = null;
            this.f6869m = (C0OML) absBaseParamsOrEmpty.buildParams(orCreateKotlinClass, new PageParams.Factory(str2, str, livePopupCard, abstractC623850OSe, "live_button", jSONObject, jSONObject, 96)).buildParams(Reflection.getOrCreateKotlinClass(C0OML.class), new C0OMM(this.c, new ALambdaS845S0100000_14(this, 208), new ALambdaS845S0100000_14(this, 209)));
        }
    }

    public final void jl1(final String promotionId, Function1<? super ECUICampaign, Unit> receiver) {
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        C0OV9 c0ov9 = this.p;
        c0ov9.getClass();
        c0ov9.LIZ.getClass();
        Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0OVB
            /* JADX WARN: Type inference failed for: r2v1, types: [X.0OVA] */
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<C620970OHc> emitter) {
                PromotionUpdateQueryFromType promotionUpdateQueryFromType;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                try {
                    String str = promotionId;
                    ?? r2 = new InterfaceC1902420zUr<C620970OHc>() { // from class: X.0OVA
                        @Override // X.InterfaceC1902420zUr
                        public final void onError(Throwable th) {
                            SingleEmitter<C620970OHc> singleEmitter = emitter;
                            if (th == null) {
                                th = new Throwable();
                            }
                            singleEmitter.tryOnError(th);
                        }

                        @Override // X.InterfaceC1902420zUr
                        public final void onSuccess(C620970OHc c620970OHc) {
                            SingleEmitter<C620970OHc> singleEmitter = emitter;
                            if (c620970OHc == null) {
                                c620970OHc = new C620970OHc();
                            }
                            singleEmitter.onSuccess(c620970OHc);
                        }
                    };
                    PromotionUpdateQueryFromType.Companion.getClass();
                    C0OWG c0owgLIZIZ = C623840OSd.LIZIZ(null, null);
                    if (c0owgLIZIZ != null && c0owgLIZIZ.isDialogShowing()) {
                        promotionUpdateQueryFromType = PromotionUpdateQueryFromType.FROM_CARD_WITH_LIST_OPEN;
                    } else {
                        promotionUpdateQueryFromType = PromotionUpdateQueryFromType.FROM_CARD_WITH_LIST_CLOSE;
                    }
                    CoreRequests.LJIIJ(str, r2, promotionUpdateQueryFromType.getValue());
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.wid.pro30.re.dat.rem.ExplainCardRemoteDataSource$queryPromotionCampaign$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                    emitter.tryOnError(th);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(singleCreate).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(receiver, (Function1<? super byte[], Unit>) 209), 29), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(receiver, (Function1<? super byte[], Unit>) 210), 29));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C623660ORl.LIZ(disposableSubscribe, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0ORv, java.lang.Runnable] */
    public final void kl1(final Context context, final BtmModel btmModel) {
        if (btmModel == null || this.g.LJJIIJ().LJJIIJZLJL().LJJLIIIIJ() >= 1) {
            return;
        }
        if (EComABUtils.enableLivePopCardOpenList() == 1) {
            int i = this.D;
            if (i < 0 || i > 0) {
                this.D = i - 1;
                this.g.LJJIIJ().LJJIJL().LLJLILLLLZIIL(context, "live_pop_card_explore", new C624110OTe("live_pop_card_explore", false, false), new C2345541Gkv((String) null, false, (String) (0 == true ? 1 : 0), BtmSDK.INSTANCE.createJumpSourceBtmToken(btmModel), (C622280OMd) (0 == true ? 1 : 0), (JSONObject) (0 == true ? 1 : 0), 111), false, new C623950OSo(false), null, null);
                return;
            }
            return;
        }
        if (EComABUtils.enableLivePopCardOpenList() != 2) {
            return;
        }
        int i2 = this.D;
        if (i2 >= 0 && i2 <= 0) {
            return;
        }
        this.D = i2 - 1;
        RunnableC623760ORv runnableC623760ORv = this.E;
        if (runnableC623760ORv != null) {
            QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZIZ, runnableC623760ORv);
        }
        ?? r3 = new Runnable() { // from class: X.0ORv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.g.LJJIIJ().LJJIJL().LLJLILLLLZIIL(context, "live_pop_card_explore", new C624110OTe("live_pop_card_explore", false, false), new C2345541Gkv((String) null, false, (String) null, BtmSDK.INSTANCE.createJumpSourceBtmToken(btmModel), (C622280OMd) null, (JSONObject) null, 111), false, new C623950OSo(true), null, null);
            }
        };
        UtilityKotlinExtentionsKt.LIZIZ.postDelayed(r3, EComABUtils.enableLivePopCardOpenListDelayTime());
        this.E = r3;
    }

    public final IPromotionJumpDispatcher fl1(Context context, String str, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.l == null) {
            Zk1(str, z);
            this.l = C0OS0.LIZ(this, new ExplainCardViewModel$getDispatcherListener$1(this, str), DefaultPromotionSimpleSku.INSTANCE);
        }
        return this.l;
    }

    public final void il1(final String productId, final String promotionId, Function1<? super PromotionPriceInfo, Unit> receiver) {
        final InterfaceC624370OUe roomInfo;
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        ILiveRoomInfo iLiveRoomInfo = this.d;
        if ((iLiveRoomInfo instanceof InterfaceC624370OUe) && (roomInfo = (InterfaceC624370OUe) iLiveRoomInfo) != null) {
            C0OV9 c0ov9 = this.p;
            c0ov9.getClass();
            Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
            c0ov9.LIZ.getClass();
            final String strRoomId = roomInfo.roomId();
            final String strBroadcastId = roomInfo.broadcastId();
            final String strBroadcastSecId = roomInfo.broadcastSecId();
            Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.data.remote.ExplainCardRemoteDataSource$queryPriceInfoByPriceApi$1
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<C623800ORz> emitter) {
                    PromotionUpdateQueryFromType promotionUpdateQueryFromType;
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    final String str = strBroadcastId;
                    final String str2 = strBroadcastSecId;
                    final String str3 = strRoomId;
                    final String strLIZ = roomInfo.LIZ();
                    final String strLIZJ = roomInfo.LIZJ("live_popup_card");
                    final String str4 = productId;
                    final String str5 = promotionId;
                    C0OVD c0ovd = PromotionUpdateQueryFromType.Companion;
                    String str6 = strRoomId;
                    String strLIZ2 = roomInfo.LIZ();
                    c0ovd.getClass();
                    C0OWG c0owgLIZIZ = C623840OSd.LIZIZ(str6, strLIZ2);
                    if (c0owgLIZIZ != null && c0owgLIZIZ.isDialogShowing()) {
                        promotionUpdateQueryFromType = PromotionUpdateQueryFromType.FROM_CARD_WITH_LIST_OPEN;
                    } else {
                        promotionUpdateQueryFromType = PromotionUpdateQueryFromType.FROM_CARD_WITH_LIST_CLOSE;
                    }
                    final int value = promotionUpdateQueryFromType.getValue();
                    String str7 = C0OY9.LIZ;
                    C0OY9.LIZIZ(C0OYD.LJIIJJI, new InterfaceC19884712kM<ECPromotionPriceResponse>() { // from class: X.0OXe
                        public final /* synthetic */ String LJFF = "3";

                        @Override // X.InterfaceC19884712kM
                        public final C21386718g2<ECPromotionPriceResponse> execute() {
                            FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                            if (C624970OWm.LJII()) {
                                filterNullArrayList.add(C19884912kO.LIZ("author_open_id", str));
                            } else {
                                filterNullArrayList.add(C19884912kO.LIZ("author_id", str));
                            }
                            filterNullArrayList.add(C19884912kO.LIZ("sec_author_id", str2));
                            filterNullArrayList.add(C19884912kO.LIZ("room_id", str3));
                            filterNullArrayList.add(C19884912kO.LIZ("room_unique_key", strLIZ));
                            filterNullArrayList.add(C19884912kO.LIZ("entrance_info", strLIZJ));
                            filterNullArrayList.add(C19884912kO.LIZ("op_type", this.LJFF));
                            filterNullArrayList.add(C19884912kO.LIZ("product_ids", str4));
                            filterNullArrayList.add(C19884912kO.LIZ("promotion_ids", str5));
                            filterNullArrayList.add(C19884912kO.LIZ("use_new_price", String.valueOf(1)));
                            filterNullArrayList.add(C19884912kO.LIZ("request_status", String.valueOf(value)));
                            Map<String, String> mapLIZ = C19884412kJ.LIZ(filterNullArrayList);
                            SsResponse<String> ssResponseLJ = C0OY9.LJ(C0OYD.LJIIJJI, filterNullArrayList);
                            return C0OY9.LIZJ((ECApiData) C0OY9.LJII(ssResponseLJ, ECPromotionPriceResponse.class), mapLIZ, ssResponseLJ);
                        }
                    }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(emitter, (SingleEmitter<C624470OUo>) 212), 30), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(emitter, (SingleEmitter<C624470OUo>) 213), 30));
                }
            });
            Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
            Disposable disposableSubscribe = SchedulerUtilKt.io2main(singleCreate).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(receiver, (Function1<? super byte[], Unit>) 207), 29), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(receiver, (Function1<? super byte[], Unit>) 208), 29));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C623660ORl.LIZ(disposableSubscribe, this);
        }
    }

    public final void hl1(String str, boolean z, Pair<Long, Long> pair, ECPopProductInfo eCPopProductInfo, String str2, Map<String, String> map, Function1<? super ECUIPromotion, Unit> receiver) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        this.b.getExplainCardPromotion(str, z, pair, eCPopProductInfo, str2, map, new ALambdaS487S0200000_14((Function1) receiver, (Function1<? super ECUIPromotion, Unit>) this, (ExplainCardViewModel) 41));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplainCardViewModel(IGetExplainPromotion getExplainPromotion, FromType from, ILiveRoomInfo iLiveRoomInfo, LiveRoomParams liveRoomParams, IBottomRightCardBtmInfo btmInfo, EcomEntranceForm ecomEntranceForm, C0OV6 roomContextController) {
        QLiveData<ECUIPromotion> qLiveData;
        QLiveData<C0ORT<Unit>> qLiveData2;
        QLiveData<C0ORT<Unit>> qLiveData3;
        super(0);
        Intrinsics.checkNotNullParameter(getExplainPromotion, "getExplainPromotion");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(btmInfo, "btmInfo");
        Intrinsics.checkNotNullParameter(ecomEntranceForm, "ecomEntranceForm");
        Intrinsics.checkNotNullParameter(roomContextController, "roomContextController");
        this.b = getExplainPromotion;
        this.c = from;
        this.d = iLiveRoomInfo;
        this.e = liveRoomParams;
        this.f = btmInfo;
        this.g = roomContextController;
        boolean z = C0OXC.LJIIIIZZ;
        if (z) {
            qLiveData = new C1184810gpQ<>();
        } else {
            qLiveData = new QLiveData<>();
        }
        this.j = qLiveData;
        this.k = new QLiveData<>();
        this.p = new C0OV9();
        this.q = C623200OPr.LIZ;
        this.s = new QLiveData<>();
        if (z) {
            qLiveData2 = new C1184810gpQ<>();
        } else {
            qLiveData2 = new QLiveData<>();
        }
        this.v = qLiveData2;
        this.w = new QLiveData<>();
        if (z) {
            qLiveData3 = new C1184810gpQ<>();
        } else {
            qLiveData3 = new QLiveData<>();
        }
        this.x = qLiveData3;
        this.y = new QLiveData<>();
        this.z = new QLiveData<>();
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 210));
        this.D = EComABUtils.enableLivePopCardOpenListFrequency();
        this.F = new ALambdaS951S0100000_14(this, 21);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v1, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r24v1, types: [org.json.JSONObject] */
    public static void bl1(ExplainCardViewModel explainCardViewModel, Context context, String clickArea, String str, BtmItemBuilder btmItemBuilder, String str2, View view, C0OXX c0oxx, int i) {
        C0OXX c0oxxLIZIZ;
        String str3 = str2;
        BtmItemBuilder btmItemBuilder2 = btmItemBuilder;
        Function0 function0 = null;
        if ((i & 16) != 0) {
            btmItemBuilder2 = null;
        }
        if ((i & 32) != 0) {
            str3 = null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        if (c0oxx != null) {
            function0 = null;
            c0oxx.LIZIZ("click_auction_v2", null, true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_area", clickArea)), null, null);
        }
        if (SystemClock.uptimeMillis() - explainCardViewModel.u < 1500) {
            if (c0oxx != null && (c0oxxLIZIZ = c0oxx.LIZIZ("click_auction_v2", "click_frequency_limit", false, null, null, null)) != null) {
                c0oxxLIZIZ.LIZLLL(false);
                return;
            }
            return;
        }
        explainCardViewModel.u = SystemClock.uptimeMillis();
        ECUIPromotion value = explainCardViewModel.j.getValue();
        if (value == null) {
            return;
        }
        if (explainCardViewModel.o == null) {
            if (explainCardViewModel.n == null) {
                explainCardViewModel.n = (C0OML) BaseParamsKt.orEmpty(explainCardViewModel.e).buildParams(Reflection.getOrCreateKotlinClass(PageParams.class), new PageParams.Factory("c0.d0", str3, C0OQC.LIZIZ, C623980OSr.LIZIZ, "live_button", function0, function0, 96)).buildParams(Reflection.getOrCreateKotlinClass(C0OML.class), new C0OMM(explainCardViewModel.c, function0, new ALambdaS845S0100000_14(explainCardViewModel, 207)));
            }
            explainCardViewModel.o = C0OS0.LIZ(explainCardViewModel, new ExplainCardViewModel$getDispatcherListener$1(explainCardViewModel, str3), DefaultPromotionSimpleSku.INSTANCE);
        }
        UtilityKotlinExtentionsKt.LIZLLL(explainCardViewModel.o, value, new ALambdaS4S3600000_14(explainCardViewModel, (ExplainCardViewModel) c0oxx, (InterfaceC623520OQx) clickArea, str, (String) btmItemBuilder2, (BtmItemBuilder) view, (View) str3, (String) context, (Context) null, (Function0<Unit>) 0));
        C2214481Bf1.LIZ.getClass();
        C2214471Bf0 c2214471Bf0LIZ = C2214481Bf1.LIZ("Live");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("explain_card_");
        sb.append(clickArea);
        String strRelease = StringBuilderCache.release(sb);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("promotion_id", value.getPromotionId());
        c2214471Bf0LIZ.LIZLLL(linkedHashMap, "explain_card", strRelease);
    }

    public static void cl1(ExplainCardViewModel explainCardViewModel, ExplainCardViewModel explainCardViewModel2, Context context, String clickArea, String str, BtmItemBuilder btmItemBuilder, String str2, View view, InterfaceC623520OQx interfaceC623520OQx, Function0 function0, int i) {
        QLiveData<ECUIPromotion> qLiveData;
        ECUIPromotion value;
        String str3 = str2;
        BtmItemBuilder btmItemBuilder2 = btmItemBuilder;
        Function0 function02 = null;
        if ((i & 32) != 0) {
            btmItemBuilder2 = null;
        }
        if ((i & 64) != 0) {
            str3 = null;
        }
        if ((i & 512) == 0) {
            function02 = function0;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        if (SystemClock.uptimeMillis() - explainCardViewModel.u >= 1500) {
            explainCardViewModel.u = SystemClock.uptimeMillis();
            if (explainCardViewModel2 != null && (qLiveData = explainCardViewModel2.j) != null && (value = qLiveData.getValue()) != null) {
                UtilityKotlinExtentionsKt.LIZLLL(explainCardViewModel2.fl1(context, str3, false), value, new ALambdaS4S3600000_14(explainCardViewModel2, (ExplainCardViewModel) interfaceC623520OQx, (InterfaceC623520OQx) clickArea, str, (String) btmItemBuilder2, (BtmItemBuilder) view, (View) context, (Context) str3, (String) function02, (Function0<Unit>) 1));
                C2214481Bf1.LIZ.getClass();
                C2214471Bf0 c2214471Bf0LIZ = C2214481Bf1.LIZ("Live");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("explain_card_");
                sb.append(clickArea);
                String strRelease = StringBuilderCache.release(sb);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("promotion_id", value.getPromotionId());
                c2214471Bf0LIZ.LIZLLL(linkedHashMap, "explain_card", strRelease);
            }
        }
    }
}
