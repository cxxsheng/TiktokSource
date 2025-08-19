package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related;

import X.AbstractC2347601GoF;
import X.C0OQW;
import X.C0ORU;
import X.C0OTQ;
import X.C0OV6;
import X.C0OVG;
import X.C0OWG;
import X.C0OX1;
import X.C0OX7;
import X.C0OY9;
import X.C1630880sQt;
import X.C2344151Gig;
import X.C2346411GmK;
import X.C623660ORl;
import X.C623840OSd;
import X.InterfaceC1702306eo;
import X.InterfaceC2346301Gm9;
import X.InterfaceC621790OKg;
import X.InterfaceC623680ORn;
import X.InterfaceC623690ORo;
import X.InterfaceC624370OUe;
import X.RunnableC638020OtZ;
import Y.AActionS423S0200000_51;
import Y.AConsumerS101S0100000_14;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.common.api.IBottomRightCardBtmInfo;
import com.bytedance.android.ec.common.api.IGetExplainPromotion;
import com.bytedance.android.ec.common.api.card.CardType;
import com.bytedance.android.ec.common.api.card.ICardManager;
import com.bytedance.android.ec.common.api.card.RequestCardParams;
import com.bytedance.android.ec.common.api.card.type.FromType;
import com.bytedance.android.ec.common.api.jump.EcomEntranceForm;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.OptCardUtil;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.promotion.ECUICampaign;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECCurrentPromotion;
import com.bytedance.android.ec.model.response.ECJumpDestination;
import com.bytedance.android.ec.model.response.ECPopProductInfo;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECLocalError;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.model.ProductInfo;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.ExtraController;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.IRelatedInfoManager$Scene;
import com.bytedance.android.livesdk.livecommerce.room.widgets.anim.BottomRightAnimController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.module.ExplainCardUIModule;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.RelatedCardWidgetController;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS102S0210000_14;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS590S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class RelatedCardWidgetController implements InterfaceC2346301Gm9 {
    public final Context LIZ;
    public final ILiveRoomInfo LIZIZ;
    public final BottomRightAnimController LIZJ;
    public final C0OVG LIZLLL;
    public final Function0<Unit> LJ;
    public final ICardManager LJFF;
    public final C0OV6 LJI;
    public final FromType LJII;
    public C0OX1 LJIIIIZZ;
    public final Lazy LJIIIZ;
    public Map<String, ? extends Map<String, String>> LJIIJ;
    public final QUIManager LJIIJJI;
    public final ExplainCardViewModel LJIIL;
    public Disposable LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public RunnableC638020OtZ LJIIZILJ;

    public static boolean LJIIIZ() {
        C0OWG c0owgLIZ;
        Lazy<HashSet<String>> lazy = ExtraController.f6860m;
        if (ControllerCenter.LJI(null, null).LJJJI() || ((c0owgLIZ = C623840OSd.LIZ()) != null && c0owgLIZ.isDialogShowing())) {
            return true;
        }
        return false;
    }

    public final ECLivePerformanceMonitor LJ() {
        String strRoomId;
        InterfaceC1702306eo<ECLivePerformanceMonitor> interfaceC1702306eoEl1;
        if (!this.LJII.isFromLive()) {
            return null;
        }
        C0OV6 c0ov6 = this.LJI;
        ILiveRoomInfo iLiveRoomInfo = this.LIZIZ;
        if (iLiveRoomInfo != null) {
            strRoomId = iLiveRoomInfo.roomId();
        } else {
            strRoomId = null;
        }
        C2346411GmK c2346411GmKLJIILLIIL = C2344151Gig.LIZJ(c0ov6, strRoomId).LJIILLIIL();
        if (c2346411GmKLJIILLIIL == null || (interfaceC1702306eoEl1 = c2346411GmKLJIILLIIL.el1()) == null) {
            return null;
        }
        return interfaceC1702306eoEl1.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.lifecycle.LifecycleOwner LJFF() {
        /*
            r3 = this;
            com.bytedance.android.ec.common.api.card.type.FromType r0 = r3.LJII
            boolean r0 = r0.isFromLive()
            r2 = 0
            if (r0 == 0) goto L2e
            X.0OV6 r1 = r3.LJI
            com.bytedance.android.ec.model.live.model.ILiveRoomInfo r0 = r3.LIZIZ
            if (r0 == 0) goto L13
            java.lang.String r2 = r0.roomId()
        L13:
            X.0OV6 r0 = X.C2344151Gig.LIZJ(r1, r2)
            X.1GmK r0 = r0.LJIILLIIL()
            if (r0 == 0) goto L2b
            X.06eo r0 = r0.ml1()
            if (r0 == 0) goto L2b
            java.lang.Object r1 = r0.getValue()
            X.1GLq r1 = (X.C2335031GLq) r1
        L29:
            if (r1 != 0) goto L2d
        L2b:
            X.0O0c r1 = com.bytedance.android.ec.core.utils.ECQuickUtilKt.LIZIZ
        L2d:
            return r1
        L2e:
            android.content.Context r0 = r3.LIZ
            android.app.Activity r1 = com.bytedance.android.ec.sdk.plugin.PluginHelper.getActivity(r0)
            boolean r0 = r1 instanceof androidx.lifecycle.LifecycleOwner
            if (r0 == 0) goto L2b
            androidx.lifecycle.LifecycleOwner r1 = (androidx.lifecycle.LifecycleOwner) r1
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.RelatedCardWidgetController.LJFF():androidx.lifecycle.LifecycleOwner");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIIZZ() {
        /*
            r3 = this;
            com.bytedance.android.ec.common.api.card.type.FromType r0 = r3.LJII
            boolean r0 = r0.isFromLive()
            if (r0 == 0) goto L2d
            boolean r0 = X.C0OWY.LIZJ()
            r2 = 1
            if (r0 == 0) goto L17
            com.bytedance.android.ec.adapter.api.message.model.RoomCartIcons r0 = X.C2347221Gnd.LIZLLL
            boolean r0 = X.C0OXY.LJ()
            if (r0 == 0) goto L2c
        L17:
            com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeHelper r0 = com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeHelper.LIZ
            r0.getClass()
            com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeConfig r0 = com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeHelper.LIZIZ()
            java.lang.Integer r1 = r0.getEnableShoppingCardAnimationDegrade()
            java.lang.String r0 = "shopping_card_animation_degrade"
            int r0 = com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeHelper.LIZ(r1, r0)
            if (r0 != r2) goto L2d
        L2c:
            return r2
        L2d:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.RelatedCardWidgetController.LJIIIIZZ():boolean");
    }

    public final void LJIIJJI(boolean z) {
        if (!z) {
            UtilityKotlinExtentionsKt.LIZIZ.post(new Runnable() { // from class: X.0Oth
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIIJ(true);
                }
            });
        }
        UtilityKotlinExtentionsKt.LIZIZ.post(new Runnable() { // from class: X.0OX9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final ECUIPromotion value;
                Integer numValueOf;
                ECJumpDestination jumpDestination;
                String strRoomId;
                IECLocalService eCLocalService;
                final RelatedCardWidgetController relatedCardWidgetController = this.a;
                final ExplainCardViewModel explainCardViewModel = relatedCardWidgetController.LJIIL;
                if (!relatedCardWidgetController.LJII.isFromLive()) {
                    ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("RelatedCardWidgetController");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("not from live ");
                    sb.append(relatedCardWidgetController.LJII);
                    sb.append(", so return ");
                    eCLoggerTag.i(StringBuilderCache.release(sb));
                    return;
                }
                if (RelatedCardWidgetController.LJIIIZ()) {
                    ECLogService.INSTANCE.tag("RelatedCardWidgetController").i("isFiltered, so not do preload ");
                    return;
                }
                if (ECAppInfoService.INSTANCE.isDebugOrLocalTest() && (eCLocalService = ECLocalService.INSTANCE.getInstance()) != null && eCLocalService.isExplainedPreloadPdp()) {
                    ECUIPromotion value2 = explainCardViewModel.j.getValue();
                    if (value2 == null) {
                        return;
                    }
                    ECLocalError.i$default(ECLocalError.INSTANCE, "EXPLAIN_CARD_WIDGET_CONTROLLER_TOAST", "debug讲解卡预加载商详", null, null, 12, null);
                    RelatedCardWidgetController.LJIILIIL(explainCardViewModel, value2);
                    return;
                }
                if (!C02YA.LIZ() || (value = explainCardViewModel.j.getValue()) == null) {
                    return;
                }
                ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("RelatedCardWidgetController");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("jumpDestination blank(");
                ECJumpDestination jumpDestination2 = value.getJumpDestination();
                Map<String, String> reportParams = null;
                if (jumpDestination2 != null) {
                    numValueOf = Integer.valueOf(jumpDestination2.getBlank());
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                sb2.append(')');
                eCLoggerTag2.i(StringBuilderCache.release(sb2));
                ECJumpDestination jumpDestination3 = value.getJumpDestination();
                if ((jumpDestination3 == null || jumpDestination3.getBlank() != 0) && ((jumpDestination = value.getJumpDestination()) == null || jumpDestination.getButton() != 0)) {
                    return;
                }
                ILiveRoomInfo iLiveRoomInfo = relatedCardWidgetController.LIZIZ;
                if (iLiveRoomInfo != null) {
                    strRoomId = iLiveRoomInfo.roomId();
                } else {
                    strRoomId = null;
                }
                String promotionId = value.getPromotionId();
                String productId = value.getProductId();
                String eventItemType = value.getEventItemType();
                InterfaceC622080OLj interfaceC622080OLj = (InterfaceC622080OLj) ECSdk.INSTANCE.getService(InterfaceC622080OLj.class);
                if (interfaceC622080OLj == null) {
                    return;
                }
                ECRoomState eCRoomStateLJJJJZ = C2344151Gig.LIZJ(relatedCardWidgetController.LJI, strRoomId).LJJJJZ();
                if (eCRoomStateLJJJJZ != null) {
                    reportParams = eCRoomStateLJJJJZ.getReportParams();
                }
                interfaceC622080OLj.LIZJ(reportParams, promotionId, productId, eventItemType, new Function4<Boolean, Float, Float, String, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.RelatedCardWidgetController$tryPreloadPDPData$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Float f, Float f2, String str) {
                        String str2;
                        String strRelease;
                        String promotionId2;
                        ECUIPromotion value3;
                        boolean zBooleanValue = bool.booleanValue();
                        Float f3 = f;
                        Float f4 = f2;
                        String str3 = str;
                        boolean z2 = false;
                        if (zBooleanValue) {
                            RelatedCardWidgetController relatedCardWidgetController2 = relatedCardWidgetController;
                            ECUIPromotion eCUIPromotion = value;
                            relatedCardWidgetController2.getClass();
                            String scheme = null;
                            C2346411GmK c2346411GmKLJIILLIIL = ControllerCenter.LIZLLL(null, null).LJIILLIIL();
                            if (c2346411GmKLJIILLIIL != null && c2346411GmKLJIILLIIL.rl1().getValue().booleanValue()) {
                                ECUIPromotion value4 = c2346411GmKLJIILLIIL.hl1().getValue();
                                if (value4 != null) {
                                    promotionId2 = value4.getPromotionId();
                                } else {
                                    promotionId2 = null;
                                }
                                if (Intrinsics.areEqual(promotionId2, eCUIPromotion.getPromotionId()) && (value3 = c2346411GmKLJIILLIIL.hl1().getValue()) != null && value3.getStatus() == 1) {
                                    ECUIPromotion value5 = c2346411GmKLJIILLIIL.hl1().getValue();
                                    if (value5 != null) {
                                        scheme = value5.getScheme();
                                    }
                                    if (Intrinsics.areEqual(scheme, eCUIPromotion.getScheme()) && !RelatedCardWidgetController.LJIIIZ()) {
                                        z2 = true;
                                    }
                                }
                            }
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        if (z2) {
                            str2 = "Yes";
                        } else {
                            str2 = "No";
                        }
                        sb3.append(str2);
                        sb3.append("端智能讲解卡预加载商详");
                        String strRelease2 = StringBuilderCache.release(sb3);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(strRelease2);
                        sb4.append(" \n概率为");
                        sb4.append(f3);
                        sb4.append(",阈值为");
                        sb4.append(f4);
                        if (zBooleanValue) {
                            strRelease = "";
                        } else {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(",error:");
                            sb5.append(str3);
                            strRelease = StringBuilderCache.release(sb5);
                        }
                        sb4.append(strRelease);
                        String strRelease3 = StringBuilderCache.release(sb4);
                        ECLogService.INSTANCE.tag("RelatedCardWidgetController").i(strRelease3);
                        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
                            ECLocalError.i$default(ECLocalError.INSTANCE, "EXPLAIN_CARD_WIDGET_CONTROLLER_TOAST", strRelease3, null, null, 12, null);
                        }
                        if (z2) {
                            RelatedCardWidgetController relatedCardWidgetController3 = relatedCardWidgetController;
                            ExplainCardViewModel explainCardViewModel2 = explainCardViewModel;
                            ECUIPromotion eCUIPromotion2 = value;
                            relatedCardWidgetController3.getClass();
                            RelatedCardWidgetController.LJIILIIL(explainCardViewModel2, eCUIPromotion2);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        });
    }

    @Override // X.InterfaceC2346301Gm9
    public final void LIZIZ(String str) {
        ECUIPromotion value = this.LJIIL.j.getValue();
        if (value != null && Intrinsics.areEqual(value.getPromotionId(), str)) {
            LJIIL(true, true, null, null, null, null);
        }
    }

    public final void LJIIJ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call onCardLoadFinish isShow=");
        sb.append(z);
        String strRoomId = null;
        OptCardUtil.debug(null, StringBuilderCache.release(sb));
        if (this.LJII.isFromLive()) {
            C0OV6 c0ov6 = this.LJI;
            ILiveRoomInfo iLiveRoomInfo = this.LIZIZ;
            if (iLiveRoomInfo != null) {
                strRoomId = iLiveRoomInfo.roomId();
            }
            C2344151Gig.LIZJ(c0ov6, strRoomId).LJJIIJ().LJJIIJZLJL().LL();
        }
    }

    @Override // X.InterfaceC2346301Gm9
    public void onReceiveJsEvent(JSONObject params) {
        ECUICampaign eCUICampaign;
        Intrinsics.checkNotNullParameter(params, "params");
        ECUIPromotion value = this.LJIIL.j.getValue();
        if (value != null) {
            int iOptInt = params.optInt("campaignType", -1);
            if (iOptInt == -1 || (value.isCampaign && (eCUICampaign = value.campaign) != null && iOptInt == eCUICampaign.campaignType)) {
                LIZ(value.getProductId(), null);
            }
        }
    }

    public final void LJIILJJIL(ECUIPromotion eCUIPromotion) {
        long iesec_xt_live_card_show_duration;
        if (!(!eCUIPromotion.isAuction())) {
            return;
        }
        if (ECExperiments.getIESEC_XT_LIVE_CARD_DURATION_ENABLE()) {
            iesec_xt_live_card_show_duration = ECExperiments.getIESEC_XT_LIVE_CARD_SHOW_DURATION();
        } else {
            iesec_xt_live_card_show_duration = eCUIPromotion.showDuration;
        }
        if (iesec_xt_live_card_show_duration <= 0) {
            return;
        }
        Disposable disposable = this.LJIILIIL;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposableSubscribe = C1630880sQt.LIZ(0L, 1L, TimeUnit.SECONDS).take(iesec_xt_live_card_show_duration + 1).observeOn(AndroidSchedulers.mainThread()).doOnComplete(new AActionS423S0200000_51(this, eCUIPromotion, 1)).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS899S0100000_15(eCUIPromotion, 725), 32));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.LJIILIIL = C623660ORl.LIZ(disposableSubscribe, (InterfaceC623690ORo) this.LJIIIZ.getValue());
    }

    @Override // X.InterfaceC2346301Gm9
    public final void LIZ(final String str, final String str2) {
        this.LJFF.requestHide(CardType.RELATED_CARD, new Runnable() { // from class: com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.RelatedCardWidgetController$cancelCard$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String productId;
                try {
                    String str3 = str;
                    String promotionId = null;
                    if (str3 != null) {
                        RelatedCardWidgetController relatedCardWidgetController = this;
                        if (Long.parseLong(str3) <= 0) {
                            ECUIPromotion value = relatedCardWidgetController.LJIIL.j.getValue();
                            if (value != null) {
                                productId = value.getProductId();
                            } else {
                                productId = null;
                            }
                            if (!Intrinsics.areEqual(str3, productId)) {
                                return;
                            }
                        }
                    }
                    String str4 = str2;
                    if (str4 != null) {
                        RelatedCardWidgetController relatedCardWidgetController2 = this;
                        if (Long.parseLong(str4) <= 0) {
                            ECUIPromotion value2 = relatedCardWidgetController2.LJIIL.j.getValue();
                            if (value2 != null) {
                                promotionId = value2.getPromotionId();
                            }
                            if (!Intrinsics.areEqual(str4, promotionId)) {
                                return;
                            }
                        }
                    }
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.pro30.rel6.RelatedCardWidgetController$cancelCard$1", "ru", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
                RelatedCardWidgetController.LJII(this, AFLambdaS322S0000000_24.get$arr$(5), 1);
            }
        });
    }

    public static void LJIILIIL(ExplainCardViewModel explainCardViewModel, ECUIPromotion eCUIPromotion) {
        Context contextLJJIJL = ControllerCenter.LIZLLL(null, null).LJJIJL();
        if (contextLJJIJL != null) {
            UtilityKotlinExtentionsKt.LIZLLL(explainCardViewModel.fl1(contextLJJIJL, "", false), eCUIPromotion, new ALambdaS590S0200000_14(contextLJJIJL, explainCardViewModel, 11));
        }
    }

    @Override // X.InterfaceC2346301Gm9
    public final void LIZJ(String promotionId, ProductInfo productInfo) {
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(productInfo, "productInfo");
        ECUIPromotion value = this.LJIIL.j.getValue();
        if (value != null && Intrinsics.areEqual(value.getPromotionId(), promotionId)) {
            String str = productInfo.title;
            if (str != null) {
                value.title = str;
            }
            String str2 = productInfo.cover;
            if (str2 != null) {
                value.setCover(str2);
            }
            this.LJIIL.j.postValue(value);
        }
    }

    public static void LJII(final RelatedCardWidgetController relatedCardWidgetController, Function0 function0, int i) {
        final String promotionId;
        final Function0 function02 = function0;
        final Function0 function03 = null;
        if ((i & 2) != 0) {
            function02 = null;
        }
        relatedCardWidgetController.LJIILJJIL = false;
        relatedCardWidgetController.LJIILL = false;
        relatedCardWidgetController.LJIILLIIL = false;
        relatedCardWidgetController.LJIIZILJ = null;
        BottomRightAnimController bottomRightAnimController = relatedCardWidgetController.LIZJ;
        ECUIPromotion value = relatedCardWidgetController.LJIIL.j.getValue();
        if (value == null || (promotionId = value.getPromotionId()) == null) {
            promotionId = "";
        }
        final View viewRootView = relatedCardWidgetController.LJIIJJI.rootView();
        final ALambdaS951S0100000_14 aLambdaS951S0100000_14 = new ALambdaS951S0100000_14(relatedCardWidgetController, 27);
        bottomRightAnimController.LIZLLL(new AbstractC2347601GoF(promotionId, viewRootView, aLambdaS951S0100000_14) { // from class: X.0OWx
            @Override // X.AbstractC2347601GoF
            public final void LIZJ() {
            }

            @Override // X.AbstractC2347601GoF
            public final void LIZIZ() {
                Function0<Unit> function04 = function03;
                if (function04 != null) {
                    function04.invoke();
                }
            }

            @Override // X.AbstractC2347601GoF
            public final void LIZ() {
                C0OX1 c0ox1;
                relatedCardWidgetController.LJIIL.j.postValue(null);
                if (relatedCardWidgetController.LJIIL.gl1()) {
                    C2346411GmK c2346411GmKLJIILLIIL = ControllerCenter.LIZLLL(null, null).LJIILLIIL();
                    if (c2346411GmKLJIILLIIL != null) {
                        if (!c2346411GmKLJIILLIIL.isCleared()) {
                            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtRl1 = c2346411GmKLJIILLIIL.rl1();
                            if (interfaceC1162204ZtRl1 != null) {
                                interfaceC1162204ZtRl1.setValue(Boolean.FALSE);
                            }
                            if (C0OXC.LJIIIZ) {
                                c0ox1.LJII(false);
                            }
                        }
                    } else if (C0OXC.LJIIIZ && (c0ox1 = relatedCardWidgetController.LJIIIIZZ) != null) {
                        c0ox1.LJII(false);
                    }
                }
                RelatedCardWidgetController relatedCardWidgetController2 = relatedCardWidgetController;
                Disposable disposable = relatedCardWidgetController2.LJIILIIL;
                if (disposable != null) {
                    disposable.dispose();
                }
                relatedCardWidgetController2.LJIILIIL = null;
                Function0<Unit> function04 = function02;
                if (function04 != null) {
                    function04.invoke();
                }
            }
        });
    }

    public final void LJI(final ECUIPromotion eCUIPromotion, boolean z, final boolean z2, Function1<? super ECUIPromotion, Unit> function1) {
        String strRoomId;
        String promotionId;
        InterfaceC621790OKg interfaceC621790OKgLJJIJLIJ;
        ECLivePerformanceMonitor eCLivePerformanceMonitorLJ = LJ();
        if (eCLivePerformanceMonitorLJ != null) {
            eCLivePerformanceMonitorLJ.LJIJI(Long.valueOf(SystemClock.elapsedRealtime()), "ec_perf_duration_shopping_related_card", CollectionsKt__CollectionsJVMKt.listOf("render_start"));
        }
        if (!z2 && eCUIPromotion == null) {
            UtilityKotlinExtentionsKt.LIZIZ.post(new Runnable() { // from class: X.0Otg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIIJ(false);
                }
            });
        }
        if (eCUIPromotion != null) {
            this.LJ.invoke();
            C0OV6 c0ov6 = this.LJI;
            ILiveRoomInfo iLiveRoomInfo = this.LIZIZ;
            if (iLiveRoomInfo != null) {
                strRoomId = iLiveRoomInfo.roomId();
            } else {
                strRoomId = null;
            }
            C0OV6 c0ov6LIZJ = C2344151Gig.LIZJ(c0ov6, strRoomId);
            if (!z2 && this.LJII.isFromLive() && (interfaceC621790OKgLJJIJLIJ = c0ov6LIZJ.LJJIJLIJ()) != null) {
                interfaceC621790OKgLJJIJLIJ.LIZIZ(eCUIPromotion.getPromotionId());
            }
            final String str = "";
            if (this.LJII.isFromLive()) {
                C0OTQ c0otqLJJIL = c0ov6LIZJ.LJJIL();
                String productId = eCUIPromotion.getProductId();
                if (productId == null) {
                    productId = "";
                }
                c0otqLJJIL.getClass();
                c0otqLJJIL.LIZLLL = productId;
            }
            ECUIPromotion value = this.LJIIL.j.getValue();
            if (value != null) {
                promotionId = value.getPromotionId();
            } else {
                promotionId = null;
            }
            if (Intrinsics.areEqual(promotionId, eCUIPromotion.getProductId())) {
                if (z) {
                    this.LJIIL.j.postValue(eCUIPromotion);
                } else {
                    LJIILJJIL(eCUIPromotion);
                }
            } else {
                if (value != null) {
                    LJII(this, null, 3);
                }
                final ALambdaS540S0200000_15 aLambdaS540S0200000_15 = new ALambdaS540S0200000_15(this, eCUIPromotion, 65);
                OptCardUtil.debug(null, "call showExplainCard");
                this.LJIILJJIL = false;
                this.LJIILL = false;
                this.LJIILLIIL = false;
                this.LJIIZILJ = null;
                final ExplainCardViewModel explainCardViewModel = this.LJIIL;
                BottomRightAnimController bottomRightAnimController = this.LIZJ;
                String promotionId2 = eCUIPromotion.getPromotionId();
                if (promotionId2 != null) {
                    str = promotionId2;
                }
                final View viewRootView = this.LJIIJJI.rootView();
                final ALambdaS102S0210000_14 aLambdaS102S0210000_14 = new ALambdaS102S0210000_14(explainCardViewModel, this, z2, 1);
                bottomRightAnimController.LIZLLL(new AbstractC2347601GoF(str, viewRootView, aLambdaS102S0210000_14) { // from class: X.0OXA
                    @Override // X.AbstractC2347601GoF
                    public final void LIZJ() {
                    }

                    @Override // X.AbstractC2347601GoF
                    public final void LIZIZ() {
                        Function0<Unit> function0 = aLambdaS540S0200000_15;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        explainCardViewModel.v.postValue(new C0ORT<>(Unit.INSTANCE));
                        OptCardUtil.debug(null, "call anim start; set promotion state");
                        explainCardViewModel.j.postValue(eCUIPromotion);
                    }

                    @Override // X.AbstractC2347601GoF
                    public final void LIZ() {
                        OptCardUtil.debug(null, "call animEnd");
                        explainCardViewModel.x.postValue(new C0ORT<>(Unit.INSTANCE));
                        ECLivePerformanceMonitor eCLivePerformanceMonitorLJ2 = this.LJ();
                        if (eCLivePerformanceMonitorLJ2 != null) {
                            if (z2) {
                                eCLivePerformanceMonitorLJ2.LJIJ(Long.valueOf(SystemClock.elapsedRealtime()), "ec_perf_duration_shopping_related_card", "render_end");
                                eCLivePerformanceMonitorLJ2.LIZ("ec_perf_duration_shopping_card", "is_use_related_card", ProfileManager.VERSION);
                                String str2 = eCLivePerformanceMonitorLJ2.LJIILIIL;
                                if (str2 != null) {
                                    CommerceMonitorManager.INSTANCE.setCategory(str2, "is_use_related_card", ProfileManager.VERSION);
                                }
                                eCLivePerformanceMonitorLJ2.LJIJJ("ec_perf_duration_shopping_related_card");
                            } else {
                                eCLivePerformanceMonitorLJ2.LJIJI(Long.valueOf(SystemClock.elapsedRealtime()), "ec_perf_duration_shopping_related_card", CollectionsKt__CollectionsJVMKt.listOf("render_end"));
                            }
                        }
                        if (!this.LJII.isFromLive()) {
                            this.LJIIJJI(z2);
                        } else {
                            if (z2) {
                                this.LJIIJJI(true);
                                return;
                            }
                            RelatedCardWidgetController relatedCardWidgetController = this;
                            relatedCardWidgetController.LJIILL = true;
                            relatedCardWidgetController.LJIILJJIL = true;
                        }
                    }
                });
                C0OVG c0ovg = this.LIZLLL;
                if (c0ovg != null) {
                    c0ovg.LIZIZ(eCUIPromotion.getPromotionId(), this.LJII.isFromLive(), z2, false, true);
                }
            }
        } else {
            LIZ(null, null);
        }
        if (function1 != null) {
            function1.invoke(eCUIPromotion);
        }
    }

    public final void LIZLLL(final String str, final Function1<? super ECUIPromotion, Unit> function1, final boolean z, final Pair<Long, Long> pair, final ECPopProductInfo eCPopProductInfo) {
        this.LJFF.requestShow(new RequestCardParams(30, true, CardType.RELATED_CARD, new Runnable() { // from class: X.0OXJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIL(z, false, str, function1, pair, eCPopProductInfo);
            }
        }, new Runnable() { // from class: X.1GmF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ(null, null);
            }
        }));
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(boolean r22, boolean r23, java.lang.String r24, kotlin.jvm.functions.Function1<? super com.bytedance.android.ec.model.promotion.ECUIPromotion, kotlin.Unit> r25, kotlin.Pair<java.lang.Long, java.lang.Long> r26, com.bytedance.android.ec.model.response.ECPopProductInfo r27) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.RelatedCardWidgetController.LJIIL(boolean, boolean, java.lang.String, kotlin.jvm.functions.Function1, kotlin.Pair, com.bytedance.android.ec.model.response.ECPopProductInfo):void");
    }

    public RelatedCardWidgetController(Context context, ILiveRoomInfo iLiveRoomInfo, LiveRoomParams liveRoomParams, C0OX7 rootView, BottomRightAnimController animController, C0OVG c0ovg, int i, IBottomRightCardBtmInfo btmInfo, Function0 onRealShowRelated, ICardManager cardManager, C0OV6 roomContextController) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(animController, "animController");
        Intrinsics.checkNotNullParameter(btmInfo, "btmInfo");
        Intrinsics.checkNotNullParameter(onRealShowRelated, "onRealShowRelated");
        Intrinsics.checkNotNullParameter(cardManager, "cardManager");
        Intrinsics.checkNotNullParameter(roomContextController, "roomContextController");
        this.LIZ = context;
        this.LIZIZ = iLiveRoomInfo;
        this.LIZJ = animController;
        this.LIZLLL = c0ovg;
        this.LJ = onRealShowRelated;
        this.LJFF = cardManager;
        this.LJI = roomContextController;
        this.LJII = new FromType(i);
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(39));
        QUIManager qUIManager = new QUIManager();
        this.LJIIJJI = qUIManager;
        ExplainCardViewModel explainCardViewModel = new ExplainCardViewModel(new IGetExplainPromotion() { // from class: com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.RelatedCardWidgetController$explainCardVM$1
            @Override // com.bytedance.android.ec.common.api.IGetExplainPromotion
            public final void getExplainCardPromotion(String str, boolean z, Pair<Long, Long> pair, ECPopProductInfo eCPopProductInfo, String str2, Map<String, String> map, Function1<? super ECCurrentPromotion, Unit> callback) {
                String strRoomId;
                String strRoomId2;
                String strBroadcastId;
                String strBroadcastSecId;
                String strLIZJ;
                Intrinsics.checkNotNullParameter(callback, "callback");
                RelatedCardWidgetController relatedCardWidgetController = this.LIZ;
                C0OV6 c0ov6 = relatedCardWidgetController.LJI;
                ILiveRoomInfo iLiveRoomInfo2 = relatedCardWidgetController.LIZIZ;
                String groupId = null;
                if (iLiveRoomInfo2 != null) {
                    strRoomId = iLiveRoomInfo2.roomId();
                } else {
                    strRoomId = null;
                }
                String strLJI = C2344151Gig.LIZJ(c0ov6, strRoomId).LJJIIJ().LJJIIJZLJL().LJJLIIIJLLLLLLLZ().LJI(IRelatedInfoManager$Scene.CARRY_ON_CARD);
                ILiveRoomInfo iLiveRoomInfo3 = this.LIZ.LIZIZ;
                if (iLiveRoomInfo3 != null) {
                    strRoomId2 = iLiveRoomInfo3.roomId();
                } else {
                    strRoomId2 = null;
                }
                String strLJJIIZI = this.LIZ.LJI.LJJIIZI();
                ILiveRoomInfo iLiveRoomInfo4 = this.LIZ.LIZIZ;
                if (iLiveRoomInfo4 != null) {
                    strBroadcastId = iLiveRoomInfo4.broadcastId();
                } else {
                    strBroadcastId = null;
                }
                ILiveRoomInfo iLiveRoomInfo5 = this.LIZ.LIZIZ;
                if (iLiveRoomInfo5 != null) {
                    strBroadcastSecId = iLiveRoomInfo5.broadcastSecId();
                } else {
                    strBroadcastSecId = null;
                }
                ILiveRoomInfo iLiveRoomInfo6 = this.LIZ.LIZIZ;
                if (iLiveRoomInfo6 instanceof InterfaceC624370OUe) {
                    strLIZJ = ((InterfaceC624370OUe) iLiveRoomInfo6).LIZJ(EcomEntranceForm.LivePopupRelated.INSTANCE.getValue());
                } else {
                    strLIZJ = null;
                }
                ILiveRoomInfo iLiveRoomInfo7 = this.LIZ.LIZIZ;
                if (iLiveRoomInfo7 instanceof InterfaceC624370OUe) {
                    groupId = ((InterfaceC624370OUe) iLiveRoomInfo7).getGroupId();
                }
                Observable observableLJIIJ = C0OY9.LJIIJ(strRoomId2, strLJJIIZI, strBroadcastId, strBroadcastSecId, strLIZJ, strLJI, groupId, false);
                Intrinsics.checkNotNullExpressionValue(observableLJIIJ, "getRelatedPopPromotion(...)");
                Disposable disposableSubscribe = SchedulerUtilKt.io2main(observableLJIIJ).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(callback, (Function1<? super byte[], Unit>) 226), 32), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(callback, (Function1<? super byte[], Unit>) 227), 32));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                C623660ORl.LIZ(disposableSubscribe, (InterfaceC623690ORo) this.LIZ.LJIIIZ.getValue());
            }
        }, new FromType(0), iLiveRoomInfo, liveRoomParams, btmInfo, EcomEntranceForm.LivePopupRelated.INSTANCE, roomContextController);
        explainCardViewModel.i = new ALambdaS845S0100000_14(this, 213);
        explainCardViewModel.A = new C0OQW() { // from class: X.1GnU
            @Override // X.C0OQW
            public final void LIZ() {
                this.LIZ.LJIILLIIL = true;
            }
        };
        this.LJIIL = explainCardViewModel;
        ExplainCardUIModule explainCardUIModule = new ExplainCardUIModule(explainCardViewModel);
        Context context2 = rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        qUIManager.init((QUIModule) explainCardUIModule, context2, true);
        qUIManager.bind(ExplainCardUIModule.class, new InterfaceC623680ORn(this) { // from class: X.1Gn0
            public final ExplainCardViewModel a;
            public final LifecycleOwner b;

            @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
            public final int modelType() {
                return 0;
            }

            @Override // X.InterfaceC623680ORn
            public final ExplainCardViewModel Mb1() {
                return this.a;
            }

            @Override // X.InterfaceC623680ORn
            public final LifecycleOwner getLifecycleOwner() {
                return this.b;
            }

            {
                this.a = this.LJIIL;
                this.b = this.LJFF();
            }
        });
        explainCardViewModel.k.observe(LJFF(), new C0ORU(new ALambdaS523S0200000_51(explainCardViewModel, this, 13)));
        View viewRootView = qUIManager.rootView();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(viewRootView.getLayoutParams());
        layoutParams.gravity = 80;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewRootView, layoutParams);
        rootView.addView(viewRootView);
    }
}
