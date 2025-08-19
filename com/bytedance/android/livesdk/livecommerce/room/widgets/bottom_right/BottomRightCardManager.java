package com.bytedance.android.livesdk.livecommerce.room.widgets.bottom_right;

import X.C0OTA;
import X.C0OUN;
import X.C0OV6;
import X.C0OVG;
import X.C0OX2;
import X.C0OX7;
import X.C0OXC;
import X.C0OXD;
import X.C1GVA;
import X.C2344151Gig;
import X.C2346391GmI;
import X.C277760Anr;
import X.C622130OLo;
import X.C622230OLy;
import X.C624830OVy;
import X.InterfaceC623690ORo;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.IBottomRightCardBtmInfo;
import com.bytedance.android.ec.common.api.IBottomRightCardManager;
import com.bytedance.android.ec.common.api.IGetExplainPromotion;
import com.bytedance.android.ec.common.api.IOpenSchemaProxy;
import com.bytedance.android.ec.common.api.card.CardType;
import com.bytedance.android.ec.common.api.card.ICardManager;
import com.bytedance.android.ec.common.api.card.IExternalCardController;
import com.bytedance.android.ec.common.api.card.IExternalCardControllerProvider;
import com.bytedance.android.ec.common.api.card.RequestCardParams;
import com.bytedance.android.ec.common.api.card.type.FromType;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.frontier.ContentWrapper;
import com.bytedance.android.ec.core.frontier.FormatType;
import com.bytedance.android.ec.core.frontier.OnECMessageReceiveListener;
import com.bytedance.android.ec.core.frontier.SceneInfo;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.message.ECProtobufService;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.MetricNames;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.OptCardUtil;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECPopProductInfo;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.model.LivePopMessage;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.IRelatedInfoManager$Scene;
import com.bytedance.android.livesdk.livecommerce.room.widgets.anim.BottomRightAnimController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.bottom_right.BottomRightCardManager;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.ExplainCardLiveMessageListener;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.ExplainCardWidgetController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.module.ExplainCardUIModule;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.RelatedCardMessageController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.RelatedCardWidgetController;
import com.bytedance.android.livesdk.livecommerce.utils.LiveCommerceMessageProvider;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS462S0000000_48;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class BottomRightCardManager implements IBottomRightCardManager, C0OTA, LifecycleEventObserver, ICardManager {
    public final /* synthetic */ C1GVA a;
    public final Context b;
    public final ILiveRoomInfo c;
    public final int d;
    public final C0OV6 e;
    public final BottomRightAnimController f;
    public final ExplainCardWidgetController g;
    public final RelatedCardWidgetController h;
    public IExternalCardController i;
    public final FromType j;
    public final C0OX7 k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final C2346391GmI f6868m;
    public boolean n;
    public boolean o;
    public C0OXD p;
    public RelatedCardMessageController q;
    public SceneInfo r;
    public final Lazy s;

    @Override // com.bytedance.android.ec.common.api.card.ICardManager
    public final void release() {
        this.a.release();
    }

    @Override // com.bytedance.android.ec.common.api.card.ICardManager
    public final void requestHide(CardType cardType, Runnable runnable) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        this.a.requestHide(cardType, runnable);
    }

    @Override // com.bytedance.android.ec.common.api.card.ICardManager
    public final void requestShow(RequestCardParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.requestShow(params);
    }

    @Override // X.C0OTA
    public final C0OV6 LJII() {
        return this.e;
    }

    @Override // com.bytedance.android.ec.common.api.IBottomRightCardManager
    public final void asyncInflate() {
        boolean z = C0OXC.LJFF;
        C624830OVy.LIZ(this.b);
    }

    @Override // X.C0OTA
    public final C0OVG LIZIZ() {
        return (C0OVG) this.s.getValue();
    }

    @Override // X.C0OTA
    public final ExplainCardViewModel LIZJ() {
        ExplainCardWidgetController explainCardWidgetController = this.g;
        if (explainCardWidgetController != null) {
            return explainCardWidgetController.LJIIL;
        }
        return null;
    }

    @Override // X.C0OTA
    public final Context LJ() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public final void LJIILIIL() {
        RelatedCardWidgetController relatedCardWidgetController = this.h;
        if (relatedCardWidgetController != null) {
            relatedCardWidgetController.LIZLLL(null, null, false, null, null);
        }
    }

    @Override // X.C0OTA
    public final void LJIIIZ() {
        ECLogService.INSTANCE.tag("BottomRightCardManager").i("Receive bridge event, cancel external card.");
        IExternalCardController iExternalCardController = this.i;
        if (iExternalCardController != null) {
            iExternalCardController.cancelExternalCard(true, true);
        }
    }

    @Override // X.C0OTA
    public final void LJIIJJI() {
        ExplainCardViewModel explainCardViewModel;
        QLiveData<ECUIPromotion> qLiveData;
        ExplainCardWidgetController explainCardWidgetController = this.g;
        if (explainCardWidgetController != null && (explainCardViewModel = explainCardWidgetController.LJIIL) != null && (qLiveData = explainCardViewModel.j) != null && qLiveData.getValue() != null) {
            explainCardWidgetController.LJIIJJI(true, true, null, null, null, null, null, null);
        }
    }

    @Override // com.bytedance.android.ec.common.api.IBottomRightCardManager
    public final View getView() {
        LifecycleOwner lifecycleOwner;
        if (this.n) {
            this.n = false;
            ComponentCallbacks2 activity = PluginHelper.getActivity(this.b);
            if (!(activity instanceof LifecycleOwner) || (lifecycleOwner = (LifecycleOwner) activity) == null) {
                lifecycleOwner = ECQuickUtilKt.LIZIZ;
            }
            lifecycleOwner.getLifecycle().addObserver(this);
            LJIIL();
            ExplainCardWidgetController explainCardWidgetController = this.g;
            if (explainCardWidgetController != null && explainCardWidgetController.LJIILLIIL && !explainCardWidgetController.LJIIIIZZ.isFromLive()) {
                explainCardWidgetController.LIZIZ(null, false, null, null, null, null, null);
            }
        }
        return this.k;
    }

    public final void LJIILJJIL() {
        String strRoomId;
        if (!this.o) {
            return;
        }
        UtilityKotlinExtentionsKt.LIZLLL(this.p, this.r, new ALambdaS984S0100000_48(this, 1));
        if (this.j.isFromLive()) {
            this.q = null;
            if (this.e.LJIL()) {
                C0OUN c0ounLJJIIZ = this.e.LJJIIJ().LJJIIZ();
                c0ounLJJIIZ.LJJL(null);
                c0ounLJJIIZ.LJJLI(null);
                c0ounLJJIIZ.LJJJLIIL(null);
            } else {
                C0OV6 c0ov6 = this.e;
                ILiveRoomInfo iLiveRoomInfo = this.c;
                if (iLiveRoomInfo != null) {
                    strRoomId = iLiveRoomInfo.roomId();
                } else {
                    strRoomId = null;
                }
                C0OUN c0ounLJJIIZ2 = C2344151Gig.LIZJ(c0ov6, strRoomId).LJJIIJ().LJJIIZ();
                c0ounLJJIIZ2.LJJL(null);
                c0ounLJJIIZ2.LJJLI(null);
                c0ounLJJIIZ2.LJJJLIIL(null);
            }
        }
        this.o = false;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [X.0OXD] */
    public final void LJIIL() {
        String strRoomId;
        C0OUN c0ounLJFF;
        String strRoomId2;
        String strRoomId3;
        if (this.o) {
            return;
        }
        String strRoomId4 = null;
        if (this.j.isFromStore()) {
            final WeakReference weakReference = new WeakReference(getContext());
            this.p = new OnECMessageReceiveListener(weakReference, this) { // from class: X.0OXD
                public final WeakReference<Context> LIZ;
                public final C0OTA LIZIZ;
                public long LIZJ;

                @Override // com.bytedance.android.ec.core.frontier.OnECMessageReceiveListener
                public final void onReceiveMsg(ContentWrapper content) {
                    LivePopMessage livePopMessage;
                    long jLongValue;
                    Long longOrNull;
                    String contentType;
                    String content2;
                    Intrinsics.checkNotNullParameter(content, "content");
                    if (Intrinsics.areEqual("LivePopMessage", content.getContentType())) {
                        String contentFormat = content.getMessage().getContentFormat();
                        if (!Intrinsics.areEqual(contentFormat, FormatType.JSON.getType()) && Intrinsics.areEqual(contentFormat, FormatType.PROTOBUF.getType()) && (contentType = content.getContentType()) != null && contentType.length() != 0 && (content2 = content.getMessage().getContent()) != null) {
                            Object protobuf = new ECProtobufService().getProtobuf(LivePopMessage.class, content2);
                            if (!(protobuf instanceof LivePopMessage)) {
                                protobuf = null;
                            }
                            livePopMessage = (LivePopMessage) protobuf;
                        } else {
                            livePopMessage = null;
                        }
                        String bizMsgID = content.getBizMsgID();
                        if (bizMsgID != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(bizMsgID)) != null) {
                            jLongValue = longOrNull.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        if (livePopMessage != null) {
                            if (livePopMessage.b == 0) {
                                if (this.LIZJ < jLongValue) {
                                    this.LIZJ = jLongValue;
                                    C0OV3.LIZJ(jLongValue, this.LIZ.get(), "ec_explain_card_promotion_msg_id_v2");
                                    this.LIZIZ.LJI(null, true, null, null, null, null, null);
                                    return;
                                }
                                return;
                            }
                            if (livePopMessage.b != 1) {
                                return;
                            }
                            this.LIZIZ.LJIIIIZZ(null, String.valueOf(livePopMessage.d), true);
                        }
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(weakReference, "context");
                    Intrinsics.checkNotNullParameter(this, "bottomRightCardLiveManager");
                    this.LIZ = weakReference;
                    this.LIZIZ = this;
                    LiveCommerceMessageProvider.LIZJ();
                    this.LIZJ = C0OV3.LIZ(weakReference.get(), "ec_explain_card_promotion_msg_id_v2");
                }
            };
            ILiveRoomInfo iLiveRoomInfo = this.c;
            if (iLiveRoomInfo != null) {
                strRoomId3 = iLiveRoomInfo.roomId();
            } else {
                strRoomId3 = null;
            }
            SceneInfo sceneInfo = new SceneInfo("StoreLiveRoom", strRoomId3);
            this.r = sceneInfo;
            UtilityKotlinExtentionsKt.LIZLLL(this.p, sceneInfo, AFLambdaS462S0000000_48.get$arr$(0));
        }
        if (this.j.isFromLive()) {
            if (ECLiveABUtils.INSTANCE.getENABLE_CONTROLLER_OPT() || this.e.LJIL()) {
                c0ounLJFF = this.e.LJJIIJ().LJJIIZ();
            } else {
                ILiveRoomInfo iLiveRoomInfo2 = this.c;
                if (iLiveRoomInfo2 != null) {
                    strRoomId = iLiveRoomInfo2.roomId();
                } else {
                    strRoomId = null;
                }
                c0ounLJFF = ControllerCenter.LJFF(strRoomId, this.e.LJJIIZI());
            }
            Context context = this.b;
            ILiveRoomInfo iLiveRoomInfo3 = this.c;
            if (iLiveRoomInfo3 != null) {
                strRoomId2 = iLiveRoomInfo3.roomId();
            } else {
                strRoomId2 = null;
            }
            c0ounLJFF.LJJL(new ExplainCardLiveMessageListener(context, this, strRoomId2, c0ounLJFF));
            RelatedCardWidgetController relatedCardWidgetController = this.h;
            if (relatedCardWidgetController != null) {
                this.q = new RelatedCardMessageController(relatedCardWidgetController);
                C0OV6 c0ov6 = this.e;
                ILiveRoomInfo iLiveRoomInfo4 = this.c;
                if (iLiveRoomInfo4 != null) {
                    strRoomId4 = iLiveRoomInfo4.roomId();
                }
                C2344151Gig.LIZJ(c0ov6, strRoomId4).LJJIIJ().LJJIIZ().LJJLI(this.q);
            }
        }
        this.o = true;
    }

    @Override // com.bytedance.android.ec.common.api.IBottomRightCardManager
    public final void onDestroy() throws JSONException {
        LifecycleOwner lifecycleOwner;
        LJIILJJIL();
        ECLiveHybridUtil.unregisterJsEventSubscriber("closeExplainCard", this.f6868m);
        ComponentCallbacks2 activity = PluginHelper.getActivity(this.b);
        if (!(activity instanceof LifecycleOwner) || (lifecycleOwner = (LifecycleOwner) activity) == null) {
            lifecycleOwner = ECQuickUtilKt.LIZIZ;
        }
        lifecycleOwner.getLifecycle().removeObserver(this);
        ExplainCardWidgetController explainCardWidgetController = this.g;
        if (explainCardWidgetController != null) {
            explainCardWidgetController.LJIJI = true;
            ((InterfaceC623690ORo) explainCardWidgetController.LJIILJJIL.getValue()).clearDisposable();
            Disposable disposable = explainCardWidgetController.LJIILIIL;
            if (disposable != null) {
                disposable.dispose();
            }
            explainCardWidgetController.LJIILIIL = null;
            C0OX2 c0ox2 = explainCardWidgetController.LJIILL;
            if (c0ox2 != null) {
                QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZIZ, c0ox2);
            }
            explainCardWidgetController.LJIILL = null;
            explainCardWidgetController.LJIIJJI.unbind(ExplainCardUIModule.class);
            explainCardWidgetController.LJIIL.onCleared();
        }
        RelatedCardWidgetController relatedCardWidgetController = this.h;
        if (relatedCardWidgetController != null) {
            ((InterfaceC623690ORo) relatedCardWidgetController.LJIIIZ.getValue()).clearDisposable();
            Disposable disposable2 = relatedCardWidgetController.LJIILIIL;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            relatedCardWidgetController.LJIILIIL = null;
            relatedCardWidgetController.LJIIJJI.unbind(ExplainCardUIModule.class);
            relatedCardWidgetController.LJIIL.onCleared();
        }
        IExternalCardController iExternalCardController = this.i;
        if (iExternalCardController != null) {
            IExternalCardController.DefaultImpls.onDestroy$default(iExternalCardController, false, 1, null);
        }
        this.f.onDestroy();
        release();
    }

    @Override // com.bytedance.android.ec.common.api.IBottomRightCardManager
    public final void setEventPassthroughParams(Map<String, ? extends Map<String, String>> map) {
        ExplainCardWidgetController explainCardWidgetController = this.g;
        if ((explainCardWidgetController instanceof ExplainCardWidgetController) && explainCardWidgetController != null) {
            explainCardWidgetController.LJJIFFI = map;
        }
        RelatedCardWidgetController relatedCardWidgetController = this.h;
        if ((relatedCardWidgetController instanceof RelatedCardWidgetController) && relatedCardWidgetController != null) {
            relatedCardWidgetController.LJIIJ = map;
        }
    }

    @Override // com.bytedance.android.ec.common.api.IBottomRightCardManager
    public final void setupOpenSchemaProxy(IOpenSchemaProxy iOpenSchemaProxy) {
        ExplainCardWidgetController explainCardWidgetController = this.g;
        if (explainCardWidgetController != null) {
            explainCardWidgetController.LJIIZILJ = iOpenSchemaProxy;
            explainCardWidgetController.LJIIL.h = iOpenSchemaProxy;
        }
        RelatedCardWidgetController relatedCardWidgetController = this.h;
        if (relatedCardWidgetController != null) {
            relatedCardWidgetController.LJIIL.h = iOpenSchemaProxy;
        }
    }

    @Override // X.C0OTA
    public final void LJFF(ECUIPromotion uiPromotion) {
        String promotionId;
        Intrinsics.checkNotNullParameter(uiPromotion, "uiPromotion");
        ExplainCardWidgetController explainCardWidgetController = this.g;
        if (explainCardWidgetController != null) {
            ECUIPromotion value = explainCardWidgetController.LJIIL.j.getValue();
            if (value != null) {
                promotionId = value.getPromotionId();
            } else {
                promotionId = null;
            }
            if (Intrinsics.areEqual(promotionId, uiPromotion.getPromotionId())) {
                explainCardWidgetController.LJIIL.j.postValue(uiPromotion);
            }
        }
    }

    @Override // com.bytedance.android.ec.common.api.IBottomRightCardManager
    public final void registerExternalCardControllerProvider(IExternalCardControllerProvider cardControllerProvider) {
        Intrinsics.checkNotNullParameter(cardControllerProvider, "cardControllerProvider");
        if (this.i != null) {
            return;
        }
        IExternalCardController iExternalCardControllerProvideExternalCardController = cardControllerProvider.provideExternalCardController(this.b, this.d, C622130OLo.LJIILIIL(), this.f, new IExternalCardControllerProvider.ICardViewProvider() { // from class: X.0OXG
            @Override // com.bytedance.android.ec.common.api.card.IExternalCardControllerProvider.ICardViewProvider
            public final void onExternalCardFinished() {
            }

            @Override // com.bytedance.android.ec.common.api.card.IExternalCardControllerProvider.ICardViewProvider
            public final ViewGroup getRootView() {
                return this.LIZ.k;
            }

            @Override // com.bytedance.android.ec.common.api.card.IExternalCardControllerProvider.ICardViewProvider
            public final void setBottomAreaVisibility(boolean z) {
                String strRoomId;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtRl1;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtRl12;
                if (this.LIZ.e.LJIL()) {
                    C2346411GmK c2346411GmKLJIILLIIL = this.LIZ.e.LJIILLIIL();
                    if (c2346411GmKLJIILLIIL != null && (interfaceC1162204ZtRl12 = c2346411GmKLJIILLIIL.rl1()) != null) {
                        interfaceC1162204ZtRl12.setValue(Boolean.valueOf(z));
                        return;
                    }
                    return;
                }
                BottomRightCardManager bottomRightCardManager = this.LIZ;
                C0OV6 c0ov6 = bottomRightCardManager.e;
                ILiveRoomInfo iLiveRoomInfo = bottomRightCardManager.c;
                if (iLiveRoomInfo != null) {
                    strRoomId = iLiveRoomInfo.roomId();
                } else {
                    strRoomId = null;
                }
                C2346411GmK c2346411GmKLJIILLIIL2 = C2344151Gig.LIZJ(c0ov6, strRoomId).LJIILLIIL();
                if (c2346411GmKLJIILLIIL2 == null || (interfaceC1162204ZtRl1 = c2346411GmKLJIILLIIL2.rl1()) == null) {
                    return;
                }
                interfaceC1162204ZtRl1.setValue(Boolean.valueOf(z));
            }
        }, this);
        iExternalCardControllerProvideExternalCardController.createExternalCard();
        this.i = iExternalCardControllerProvideExternalCardController;
    }

    @Override // X.C0OTA
    public final void LIZ(long j, String str) {
        ExplainCardWidgetController explainCardWidgetController = this.g;
        if (explainCardWidgetController != null) {
            explainCardWidgetController.LIZJ(j, str);
        }
    }

    @Override // X.C0OTA
    public final void LIZLLL(long j, String str) {
        ECUIPromotion value;
        ExplainCardWidgetController explainCardWidgetController = this.g;
        if (explainCardWidgetController != null && str != null && (value = explainCardWidgetController.LJIIL.j.getValue()) != null && Intrinsics.areEqual(value.getPromotionId(), str)) {
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("BottomRightCardManager");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reset card(");
            sb.append(str);
            sb.append(") show time for ");
            sb.append(j);
            sb.append(" ms");
            eCLoggerTag.i(StringBuilderCache.release(sb));
            explainCardWidgetController.LJIILIIL(j / 1000, value);
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C277760Anr.LIZ[event.ordinal()];
        if (i != 1) {
            if (i == 2 && this.j.isFromStore()) {
                LJIILJJIL();
                this.l = true;
                return;
            }
            return;
        }
        if (!this.j.isFromStore()) {
            return;
        }
        LJIIL();
        if (!this.l) {
            return;
        }
        ExplainCardWidgetController explainCardWidgetController = this.g;
        if (explainCardWidgetController != null) {
            explainCardWidgetController.LIZIZ(null, false, null, null, null, null, null);
        }
        this.l = false;
    }

    @Override // X.C0OTA
    public final void LJIIIIZZ(String str, String str2, boolean z) {
        ExplainCardWidgetController explainCardWidgetController = this.g;
        if (explainCardWidgetController != null) {
            explainCardWidgetController.LIZ(str, str2);
        }
    }

    @Override // X.C0OTA
    public final void LJIIJ(final ECUIPromotion uiPromotion, final boolean z, final String str, final Function1<? super ECUIPromotion, Unit> function1) {
        Intrinsics.checkNotNullParameter(uiPromotion, "uiPromotion");
        final ExplainCardWidgetController explainCardWidgetController = this.g;
        if (explainCardWidgetController != null) {
            explainCardWidgetController.LJFF.requestShow(new RequestCardParams(10, true, CardType.EXPLAIN_CARD, new Runnable() { // from class: X.0OtY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ExplainCardWidgetController explainCardWidgetController2 = explainCardWidgetController;
                    if (explainCardWidgetController2.LJIJI) {
                        return;
                    }
                    explainCardWidgetController2.LJFF(uiPromotion, false, true, z, str, function1);
                }
            }, new Runnable() { // from class: X.1GmE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    explainCardWidgetController.LIZ(null, null);
                }
            }));
        }
    }

    @Override // X.C0OTA
    public final void LJI(String str, boolean z, Pair pair, ECPopProductInfo eCPopProductInfo, String str2, Map map, Function1 function1) {
        String str3;
        C0OVG c0ovg = (C0OVG) this.s.getValue();
        if (c0ovg != null && this.j.isFromLive()) {
            if (!z) {
                str3 = "enter_room";
            } else {
                str3 = "message";
            }
            C622230OLy c622230OLy = new C622230OLy("livesdk_popup_card_request_show", c0ovg.LIZ);
            c622230OLy.LIZJ("from_scene", str3);
            if (c0ovg.LIZLLL) {
                c622230OLy.LJII(null);
            }
        }
        ExplainCardWidgetController explainCardWidgetController = this.g;
        if (explainCardWidgetController != null) {
            explainCardWidgetController.LIZIZ(str, z, pair, eCPopProductInfo, str2, map, function1);
        }
    }

    /* JADX WARN: Type inference failed for: r15v0, types: [X.0OX7, android.view.View] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.1GmI, com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber] */
    public BottomRightCardManager(final Context context, ILiveRoomInfo iLiveRoomInfo, LiveRoomParams liveRoomParams, IGetExplainPromotion getExplainPromotion, int i, IBottomRightCardBtmInfo btmInfo, C0OV6 roomContextController) {
        String strRoomId;
        EntryController entryControllerLJ;
        boolean z;
        String strRoomId2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(getExplainPromotion, "getExplainPromotion");
        Intrinsics.checkNotNullParameter(btmInfo, "btmInfo");
        Intrinsics.checkNotNullParameter(roomContextController, "roomContextController");
        this.a = new C1GVA();
        this.b = context;
        this.c = iLiveRoomInfo;
        this.d = i;
        this.e = roomContextController;
        BottomRightAnimController bottomRightAnimController = new BottomRightAnimController(roomContextController);
        this.f = bottomRightAnimController;
        FromType fromType = new FromType(i);
        this.j = fromType;
        ?? r3 = new IECJsEventSubscriber() { // from class: X.1GmI
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                ExplainCardWidgetController explainCardWidgetController = this.LIZ.g;
                if (explainCardWidgetController != null) {
                    explainCardWidgetController.onReceiveJsEvent(params);
                }
                RelatedCardWidgetController relatedCardWidgetController = this.LIZ.h;
                if (relatedCardWidgetController != null) {
                    relatedCardWidgetController.onReceiveJsEvent(params);
                }
            }
        };
        this.f6868m = r3;
        this.n = true;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 192));
        this.s = lazy;
        final ?? r15 = new FrameLayout(context) { // from class: X.0OX7
            @Override // android.view.ViewGroup, android.view.View
            public final void onAttachedToWindow() {
                super.onAttachedToWindow();
                if (this.a.j.isFromLive()) {
                    OptCardUtil.debug(null, "call onAttachedToWindow of card");
                    OptCardUtil optCardUtil = OptCardUtil.INSTANCE;
                    optCardUtil.setPendingCardOnMeasure(true);
                    boolean z2 = C0OXC.LJFF;
                    if (C0OXC.LJIIJ && Intrinsics.areEqual(C0OXC.LJIILLIIL, Boolean.TRUE)) {
                        optCardUtil.forceDoFrame();
                    }
                }
            }

            @Override // android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.bot14.BottomRightCardManager$1", "com_bytedance_android_livesdk_livecommerce_room_widgets_bottom_right_BottomRightCardManager$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: Type inference failed for: r0v13, types: [X.0OtZ] */
            /* JADX WARN: Type inference failed for: r0v26, types: [X.0OsS] */
            @Override // android.view.ViewGroup, android.view.View
            public final void dispatchDraw(Canvas canvas) {
                RunnableC638020OtZ runnableC638020OtZ;
                RunnableC637330OsS runnableC637330OsS;
                ECLivePerformanceMonitor eCLivePerformanceMonitorLIZLLL;
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                super.dispatchDraw(canvas);
                if (this.a.j.isFromLive()) {
                    final ExplainCardWidgetController explainCardWidgetController = this.a.g;
                    if (explainCardWidgetController != null && explainCardWidgetController.LJIIIIZZ.isFromLive()) {
                        if (explainCardWidgetController.LJIJJLI) {
                            explainCardWidgetController.LJIJJLI = false;
                            ECLivePerformanceMonitor eCLivePerformanceMonitorLIZLLL2 = explainCardWidgetController.LIZLLL();
                            if (eCLivePerformanceMonitorLIZLLL2 != null) {
                                eCLivePerformanceMonitorLIZLLL2.LJIJ(Long.valueOf(SystemClock.elapsedRealtime()), "ec_perf_duration_shopping_card", "card_visible_end");
                                String str = eCLivePerformanceMonitorLIZLLL2.LJIILIIL;
                                if (str != null) {
                                    CommerceMonitorManager.INSTANCE.stopMetricDurationMonitor(str, MetricNames.POP_CARD_VISIBLE_DURATION);
                                }
                            }
                        }
                        if (explainCardWidgetController.LJIL) {
                            explainCardWidgetController.LJIL = false;
                            ECLivePerformanceMonitor eCLivePerformanceMonitorLIZLLL3 = explainCardWidgetController.LIZLLL();
                            if (eCLivePerformanceMonitorLIZLLL3 != null) {
                                eCLivePerformanceMonitorLIZLLL3.LJIJ(Long.valueOf(SystemClock.elapsedRealtime()), "ec_perf_duration_shopping_card", "main_image_visible_end");
                                String str2 = eCLivePerformanceMonitorLIZLLL3.LJIILIIL;
                                if (str2 != null) {
                                    CommerceMonitorManager.INSTANCE.stopMetricDurationMonitor(str2, MetricNames.POP_CARD_MAIN_IMAGE_VISIBLE_DURATION);
                                }
                            }
                            explainCardWidgetController.LJJ = new Runnable() { // from class: X.0OsS
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    explainCardWidgetController.LJIIJ(false);
                                }
                            };
                        }
                        if (explainCardWidgetController.LJIJJ && (runnableC637330OsS = explainCardWidgetController.LJJ) != null) {
                            explainCardWidgetController.LJIJJ = false;
                            runnableC637330OsS.run();
                            explainCardWidgetController.LJJ = null;
                            if (explainCardWidgetController.LJJI && (eCLivePerformanceMonitorLIZLLL = explainCardWidgetController.LIZLLL()) != null) {
                                eCLivePerformanceMonitorLIZLLL.LJIJJ("ec_perf_duration_shopping_card");
                                final String str3 = eCLivePerformanceMonitorLIZLLL.LJIILIIL;
                                if (str3 != null) {
                                    UtilityKotlinExtentionsKt.LIZIZ.post(new Runnable() { // from class: X.0ZnN
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            CommerceMonitorManager.INSTANCE.reportAndRemoveDurationMonitor(str3);
                                        }
                                    });
                                }
                                eCLivePerformanceMonitorLIZLLL.LJIILIIL = null;
                            }
                        }
                        OptCardUtil.debug(null, "call dispatchDraw of card");
                    }
                    final RelatedCardWidgetController relatedCardWidgetController = this.a.h;
                    if (relatedCardWidgetController != null && relatedCardWidgetController.LJII.isFromLive()) {
                        if (relatedCardWidgetController.LJIILL) {
                            relatedCardWidgetController.LJIILL = false;
                            ECLivePerformanceMonitor eCLivePerformanceMonitorLJ = relatedCardWidgetController.LJ();
                            if (eCLivePerformanceMonitorLJ != null) {
                                eCLivePerformanceMonitorLJ.LJIJ(Long.valueOf(SystemClock.elapsedRealtime()), "ec_perf_duration_shopping_related_card", "card_visible_end");
                            }
                        }
                        if (relatedCardWidgetController.LJIILLIIL) {
                            relatedCardWidgetController.LJIILLIIL = false;
                            ECLivePerformanceMonitor eCLivePerformanceMonitorLJ2 = relatedCardWidgetController.LJ();
                            if (eCLivePerformanceMonitorLJ2 != null) {
                                eCLivePerformanceMonitorLJ2.LJIJ(Long.valueOf(SystemClock.elapsedRealtime()), "ec_perf_duration_shopping_related_card", "main_image_visible_end");
                            }
                            relatedCardWidgetController.LJIIZILJ = new Runnable() { // from class: X.0OtZ
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    relatedCardWidgetController.LJIIJJI(false);
                                }
                            };
                        }
                        if (relatedCardWidgetController.LJIILJJIL && (runnableC638020OtZ = relatedCardWidgetController.LJIIZILJ) != null) {
                            relatedCardWidgetController.LJIILJJIL = false;
                            runnableC638020OtZ.run();
                            relatedCardWidgetController.LJIIZILJ = null;
                            ECLivePerformanceMonitor eCLivePerformanceMonitorLJ3 = relatedCardWidgetController.LJ();
                            if (eCLivePerformanceMonitorLJ3 != null) {
                                eCLivePerformanceMonitorLJ3.LJIJJ("ec_perf_duration_shopping_related_card");
                            }
                        }
                        OptCardUtil.debug(null, "call dispatchDraw of card");
                    }
                }
            }

            @Override // android.widget.FrameLayout, android.view.View
            public final void onMeasure(int i2, int i3) {
                super.onMeasure(i2, i3);
                if (this.a.j.isFromLive()) {
                    OptCardUtil optCardUtil = OptCardUtil.INSTANCE;
                    if (optCardUtil.getPendingCardOnMeasure()) {
                        optCardUtil.setPendingCardOnMeasure(false);
                        OptCardUtil.debug(null, "call onMeasure of card");
                    }
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r15, new ViewGroup.LayoutParams(-2, -2));
        TimonTransmit.android_view_View_post(r15, new Runnable() { // from class: X.0OXH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view;
                int ecom_live_explain_card_click_area_extend_size = ECSettingKeys.getECOM_LIVE_EXPLAIN_CARD_CLICK_AREA_EXTEND_SIZE();
                if (ecom_live_explain_card_click_area_extend_size > 0) {
                    BottomRightCardManager bottomRightCardManager = this.a;
                    final C0OX7 c0ox7 = r15;
                    bottomRightCardManager.getClass();
                    int iLIZJ = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(ecom_live_explain_card_click_area_extend_size));
                    final Rect rect = new Rect();
                    rect.left = 0;
                    int i2 = 5;
                    View view2 = c0ox7;
                    while (view2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view2, rect);
                        if (rect.left <= iLIZJ) {
                            Object parent = view2.getParent();
                            if (parent instanceof View) {
                                view2 = (View) parent;
                            } else {
                                view2 = null;
                            }
                            i2--;
                            if (i2 <= 0) {
                                if (view2 == null) {
                                    return;
                                }
                            }
                        }
                        if (rect.left != 0) {
                            Object parent2 = view2.getParent();
                            if ((parent2 instanceof View) && (view = (View) parent2) != null) {
                                final Rect rect2 = new Rect(rect);
                                rect2.left -= iLIZJ;
                                view.setTouchDelegate(new TouchDelegate(rect, rect2, c0ox7) { // from class: X.0WlH
                                    public final Rect LIZ;
                                    public final Rect LIZIZ;
                                    public final View LIZJ;
                                    public final Rect LIZLLL;

                                    @Override // android.view.TouchDelegate
                                    public final boolean onTouchEvent(MotionEvent event) {
                                        float left;
                                        Intrinsics.checkNotNullParameter(event, "event");
                                        if (this.LIZIZ.contains((int) event.getX(), (int) event.getY())) {
                                            Rect rect3 = this.LIZ;
                                            float top = 0.0f;
                                            if (0.0f < rect3.left) {
                                                left = this.LIZLLL.left + 0.0f;
                                            } else {
                                                left = 0.0f;
                                            }
                                            if (left > rect3.right) {
                                                left -= this.LIZLLL.right;
                                            }
                                            if (0.0f < rect3.top) {
                                                top = 0.0f + this.LIZLLL.top;
                                            }
                                            if (top > rect3.bottom) {
                                                top -= this.LIZLLL.bottom;
                                            }
                                            View view3 = this.LIZJ;
                                            while (view3 != null && view3.getTouchDelegate() != this) {
                                                left -= view3.getLeft();
                                                top -= view3.getTop();
                                                Object parent3 = view3.getParent();
                                                if (!(parent3 instanceof View)) {
                                                    break;
                                                }
                                                view3 = (View) parent3;
                                            }
                                            event.offsetLocation(left, top);
                                            return this.LIZJ.dispatchTouchEvent(event);
                                        }
                                        return super.onTouchEvent(event);
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(rect2, c0ox7);
                                        Intrinsics.checkNotNullParameter(rect, "originBounds");
                                        Intrinsics.checkNotNullParameter(rect2, "bounds");
                                        Intrinsics.checkNotNullParameter(c0ox7, "delegateView");
                                        this.LIZ = rect;
                                        this.LIZIZ = rect2;
                                        this.LIZJ = c0ox7;
                                        Rect rect3 = new Rect();
                                        rect3.left = rect.left - rect2.left;
                                        rect3.right = rect2.right - rect.right;
                                        rect3.top = rect.top - rect2.top;
                                        rect3.bottom = rect2.bottom - rect.bottom;
                                        this.LIZLLL = rect3;
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
            }
        });
        this.k = r15;
        ExplainCardWidgetController explainCardWidgetController = new ExplainCardWidgetController(context, iLiveRoomInfo, liveRoomParams, getExplainPromotion, r15, bottomRightAnimController, i, btmInfo, this, (C0OVG) lazy.getValue(), roomContextController);
        this.g = explainCardWidgetController;
        if (fromType.isFromLive()) {
            if (ECLiveABUtils.INSTANCE.getENABLE_CONTROLLER_OPT() || roomContextController.LJIL()) {
                entryControllerLJ = roomContextController.LJJIIJ().LJJIIJZLJL();
            } else {
                boolean z2 = EntryController.T1;
                if (iLiveRoomInfo != null) {
                    strRoomId = iLiveRoomInfo.roomId();
                } else {
                    strRoomId = null;
                }
                entryControllerLJ = ControllerCenter.LJ(strRoomId, roomContextController.LJJIIZI());
            }
            String strLJI = entryControllerLJ.LJJLIIIJLLLLLLLZ().LJI(IRelatedInfoManager$Scene.CARRY_ON_CARD);
            if (roomContextController.LJJIIJ().LJJIIJZLJL().LJJL() != null) {
                z = true;
            } else {
                z = false;
            }
            if (strLJI != null || z) {
                this.h = new RelatedCardWidgetController(context, iLiveRoomInfo, liveRoomParams, r15, bottomRightAnimController, (C0OVG) lazy.getValue(), i, btmInfo, new ALambdaS845S0100000_14(this, 191), this, roomContextController);
            }
            LJIIL();
            if (iLiveRoomInfo != null) {
                strRoomId2 = iLiveRoomInfo.roomId();
            } else {
                strRoomId2 = null;
            }
            explainCardWidgetController.LJIIIZ = C2344151Gig.LIZJ(roomContextController, strRoomId2).LJJIIJ().LJJIIJZLJL().LJJJJJL();
            C2344151Gig.LIZJ(roomContextController, iLiveRoomInfo != null ? iLiveRoomInfo.roomId() : null).LJJIIJ().LJJIIZ().LJJJJZ(this);
        }
        ECLiveHybridUtil.registerJsEventSubscriber("closeExplainCard", r3);
    }
}
