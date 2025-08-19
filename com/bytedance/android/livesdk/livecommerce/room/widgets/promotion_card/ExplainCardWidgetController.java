package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card;

import X.AbstractC2347601GoF;
import X.C0OQW;
import X.C0ORU;
import X.C0OUP;
import X.C0OV6;
import X.C0OVG;
import X.C0OWG;
import X.C0OX1;
import X.C0OX2;
import X.C0OX7;
import X.C0OXC;
import X.C0OXL;
import X.C1630880sQt;
import X.C2346411GmK;
import X.C623660ORl;
import X.C623840OSd;
import X.InterfaceC1702306eo;
import X.InterfaceC2346721Gmp;
import X.InterfaceC623680ORn;
import X.InterfaceC623690ORo;
import X.RunnableC637330OsS;
import Y.AActionS423S0200000_51;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS71S0200000_14;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.common.api.IBottomRightCardBtmInfo;
import com.bytedance.android.ec.common.api.IGetExplainPromotion;
import com.bytedance.android.ec.common.api.IOpenSchemaProxy;
import com.bytedance.android.ec.common.api.card.CardType;
import com.bytedance.android.ec.common.api.card.ICardManager;
import com.bytedance.android.ec.common.api.card.RequestCardParams;
import com.bytedance.android.ec.common.api.card.type.FromType;
import com.bytedance.android.ec.common.api.jump.EcomEntranceForm;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.OptCardUtil;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.promotion.ECUICampaign;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECJumpDestination;
import com.bytedance.android.ec.model.response.ECPopProductInfo;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECLocalError;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.ExtraController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PreviewClickEntryController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.anim.BottomRightAnimController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.ExplainCardWidgetController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.module.ExplainCardUIModule;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.ALambdaS590S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ExplainCardWidgetController implements InterfaceC2346721Gmp {
    public static final Lazy<Boolean> LJJIII = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(19));
    public final Context LIZ;
    public final ILiveRoomInfo LIZIZ;
    public final ViewGroup LIZJ;
    public final BottomRightAnimController LIZLLL;
    public final IBottomRightCardBtmInfo LJ;
    public final ICardManager LJFF;
    public final C0OVG LJI;
    public final C0OV6 LJII;
    public final FromType LJIIIIZZ;
    public C0OXC LJIIIZ;
    public C0OX1 LJIIJ;
    public final QUIManager LJIIJJI;
    public final ExplainCardViewModel LJIIL;
    public Disposable LJIILIIL;
    public final Lazy LJIILJJIL;
    public C0OX2 LJIILL;
    public boolean LJIILLIIL;
    public IOpenSchemaProxy LJIIZILJ;
    public int LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public RunnableC637330OsS LJJ;
    public boolean LJJI;
    public Map<String, ? extends Map<String, String>> LJJIFFI;
    public final Lazy LJJII;

    public static boolean LJIIIIZZ() {
        C0OWG c0owgLIZ;
        Lazy<HashSet<String>> lazy = ExtraController.f6860m;
        if (ControllerCenter.LJI(null, null).LJJJI() || ((c0owgLIZ = C623840OSd.LIZ()) != null && c0owgLIZ.isDialogShowing())) {
            return true;
        }
        return false;
    }

    public final ECLivePerformanceMonitor LIZLLL() {
        InterfaceC1702306eo<ECLivePerformanceMonitor> interfaceC1702306eoEl1;
        InterfaceC1702306eo<ECLivePerformanceMonitor> interfaceC1702306eoEl12;
        if (!this.LJIIIIZZ.isFromLive()) {
            return null;
        }
        if (this.LJII.LJIL()) {
            C2346411GmK c2346411GmKLJIILLIIL = this.LJII.LJIILLIIL();
            if (c2346411GmKLJIILLIIL == null || (interfaceC1702306eoEl12 = c2346411GmKLJIILLIIL.el1()) == null) {
                return null;
            }
            return interfaceC1702306eoEl12.getValue();
        }
        C2346411GmK c2346411GmKLJIILLIIL2 = ControllerCenter.LIZLLL(null, null).LJIILLIIL();
        if (c2346411GmKLJIILLIIL2 == null || (interfaceC1702306eoEl1 = c2346411GmKLJIILLIIL2.el1()) == null) {
            return null;
        }
        return interfaceC1702306eoEl1.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJII() {
        /*
            r3 = this;
            com.bytedance.android.ec.common.api.card.type.FromType r0 = r3.LJIIIIZZ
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.ExplainCardWidgetController.LJII():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.lifecycle.LifecycleOwner LJ() {
        /*
            r2 = this;
            com.bytedance.android.ec.common.api.card.type.FromType r0 = r2.LJIIIIZZ
            boolean r0 = r0.isFromLive()
            r1 = 0
            if (r0 == 0) goto L48
            com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils r0 = com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils.INSTANCE
            boolean r0 = r0.getENABLE_CONTROLLER_OPT()
            if (r0 == 0) goto L2a
            X.0OV6 r0 = r2.LJII
        L13:
            X.1GmK r0 = r0.LJIILLIIL()
            if (r0 == 0) goto L27
            X.06eo r0 = r0.ml1()
            if (r0 == 0) goto L27
            java.lang.Object r1 = r0.getValue()
            X.1GLq r1 = (X.C2335031GLq) r1
        L25:
            if (r1 != 0) goto L29
        L27:
            X.0O0c r1 = com.bytedance.android.ec.core.utils.ECQuickUtilKt.LIZIZ
        L29:
            return r1
        L2a:
            X.0OV6 r0 = r2.LJII
            boolean r0 = r0.LJIL()
            if (r0 == 0) goto L35
            X.0OV6 r0 = r2.LJII
            goto L13
        L35:
            com.bytedance.android.ec.model.live.model.ILiveRoomInfo r0 = r2.LIZIZ
            if (r0 == 0) goto L3d
            java.lang.String r1 = r0.roomId()
        L3d:
            X.0OV6 r0 = r2.LJII
            java.lang.String r0 = r0.LJJIIZI()
            X.0OV6 r0 = com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter.LIZLLL(r1, r0)
            goto L13
        L48:
            android.content.Context r0 = r2.LIZ
            android.app.Activity r1 = com.bytedance.android.ec.sdk.plugin.PluginHelper.getActivity(r0)
            boolean r0 = r1 instanceof androidx.lifecycle.LifecycleOwner
            if (r0 == 0) goto L27
            androidx.lifecycle.LifecycleOwner r1 = (androidx.lifecycle.LifecycleOwner) r1
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.ExplainCardWidgetController.LJ():androidx.lifecycle.LifecycleOwner");
    }

    public final void LJIIJ(boolean z) {
        if (!z) {
            UtilityKotlinExtentionsKt.LIZIZ.post(new Runnable() { // from class: X.0OsV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIIIZ(true);
                }
            });
        }
        UtilityKotlinExtentionsKt.LIZIZ.post(new Runnable() { // from class: X.0OX8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final ECUIPromotion value;
                Integer numValueOf;
                ECJumpDestination jumpDestination;
                String strRoomId;
                IECLocalService eCLocalService;
                final ExplainCardWidgetController explainCardWidgetController = this.a;
                final ExplainCardViewModel explainCardViewModel = explainCardWidgetController.LJIIL;
                if (explainCardViewModel != null) {
                    if (!explainCardWidgetController.LJIIIIZZ.isFromLive()) {
                        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("BottomRightCardManager");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("not from live ");
                        sb.append(explainCardWidgetController.LJIIIIZZ);
                        sb.append(", so return ");
                        eCLoggerTag.i(StringBuilderCache.release(sb));
                        return;
                    }
                    if (ExplainCardWidgetController.LJIIIIZZ()) {
                        ECLogService.INSTANCE.tag("BottomRightCardManager").i("isFiltered, so not do preload ");
                        return;
                    }
                    if (ECAppInfoService.INSTANCE.isDebugOrLocalTest() && (eCLocalService = ECLocalService.INSTANCE.getInstance()) != null && eCLocalService.isExplainedPreloadPdp()) {
                        ECUIPromotion value2 = explainCardViewModel.j.getValue();
                        if (value2 == null) {
                            return;
                        }
                        ECLocalError.i$default(ECLocalError.INSTANCE, "EXPLAIN_CARD_WIDGET_CONTROLLER_TOAST", "debug讲解卡预加载商详", null, null, 12, null);
                        explainCardWidgetController.LJIIL(explainCardViewModel, value2);
                        return;
                    }
                    if (!C02YA.LIZ() || (value = explainCardViewModel.j.getValue()) == null) {
                        return;
                    }
                    ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("BottomRightCardManager");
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
                    ILiveRoomInfo iLiveRoomInfo = explainCardWidgetController.LIZIZ;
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
                    if (ECLiveABUtils.INSTANCE.getENABLE_CONTROLLER_OPT()) {
                        ECRoomState eCRoomStateLJJJJZ = explainCardWidgetController.LJII.LJJJJZ();
                        if (eCRoomStateLJJJJZ != null) {
                            reportParams = eCRoomStateLJJJJZ.getReportParams();
                        }
                    } else if (explainCardWidgetController.LJII.LJIL()) {
                        ECRoomState eCRoomStateLJJJJZ2 = explainCardWidgetController.LJII.LJJJJZ();
                        if (eCRoomStateLJJJJZ2 != null) {
                            reportParams = eCRoomStateLJJJJZ2.getReportParams();
                        }
                    } else {
                        ECRoomState eCRoomStateLJJJJZ3 = ControllerCenter.LIZLLL(strRoomId, explainCardWidgetController.LJII.LJJIIZI()).LJJJJZ();
                        if (eCRoomStateLJJJJZ3 != null) {
                            reportParams = eCRoomStateLJJJJZ3.getReportParams();
                        }
                    }
                    interfaceC622080OLj.LIZJ(reportParams, promotionId, productId, eventItemType, new Function4<Boolean, Float, Float, String, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.ExplainCardWidgetController$tryPreloadPDPData$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(4);
                        }

                        @Override // kotlin.jvm.functions.Function4
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Float f, Float f2, String str) {
                            String str2;
                            String strRelease;
                            C2346411GmK c2346411GmKLJIILLIIL;
                            String promotionId2;
                            ECUIPromotion value3;
                            boolean zBooleanValue = bool.booleanValue();
                            Float f3 = f;
                            Float f4 = f2;
                            String str3 = str;
                            boolean z2 = false;
                            if (zBooleanValue) {
                                ExplainCardWidgetController explainCardWidgetController2 = explainCardWidgetController;
                                ECUIPromotion eCUIPromotion = value;
                                String scheme = null;
                                if (explainCardWidgetController2.LJII.LJIL()) {
                                    c2346411GmKLJIILLIIL = explainCardWidgetController2.LJII.LJIILLIIL();
                                } else {
                                    c2346411GmKLJIILLIIL = ControllerCenter.LIZLLL(null, null).LJIILLIIL();
                                }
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
                                        if (Intrinsics.areEqual(scheme, eCUIPromotion.getScheme()) && !ExplainCardWidgetController.LJIIIIZZ()) {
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
                            ECLogService.INSTANCE.tag("BottomRightCardManager").i(strRelease3);
                            if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
                                ECLocalError.i$default(ECLocalError.INSTANCE, "EXPLAIN_CARD_WIDGET_CONTROLLER_TOAST", strRelease3, null, null, 12, null);
                            }
                            if (z2) {
                                explainCardWidgetController.LJIIL(explainCardViewModel, value);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        });
    }

    @Override // X.InterfaceC2346721Gmp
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

    public final void LJIIIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call onCardLoadFinish isShow=");
        sb.append(z);
        String strRelease = StringBuilderCache.release(sb);
        String strRoomId = null;
        OptCardUtil.debug(null, strRelease);
        if (this.LJIIIIZZ.isFromLive()) {
            if (ECLiveABUtils.INSTANCE.getENABLE_CONTROLLER_OPT()) {
                this.LJII.LJJIIJ().LJJIIJZLJL().LL();
                return;
            }
            if (this.LJII.LJIL()) {
                this.LJII.LJJIIJ().LJJIIJZLJL().LL();
                return;
            }
            boolean z2 = EntryController.T1;
            ILiveRoomInfo iLiveRoomInfo = this.LIZIZ;
            if (iLiveRoomInfo != null) {
                strRoomId = iLiveRoomInfo.roomId();
            }
            ControllerCenter.LJ(strRoomId, this.LJII.LJJIIZI()).LL();
        }
    }

    @Override // X.InterfaceC2346721Gmp
    public final void LIZ(final String str, final String str2) {
        this.LJFF.requestHide(CardType.EXPLAIN_CARD, new Runnable() { // from class: com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.ExplainCardWidgetController$cancelExplainCard$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String productId;
                try {
                    String str3 = str;
                    String promotionId = null;
                    if (str3 != null) {
                        ExplainCardWidgetController explainCardWidgetController = this;
                        if (Long.parseLong(str3) > 0) {
                            ECUIPromotion value = explainCardWidgetController.LJIIL.j.getValue();
                            if (value != null) {
                                productId = value.getProductId();
                            } else {
                                productId = null;
                            }
                            if (!Intrinsics.areEqual(str3, productId)) {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    String str4 = str2;
                    if (str4 != null) {
                        ExplainCardWidgetController explainCardWidgetController2 = this;
                        if (Long.parseLong(str4) > 0) {
                            ECUIPromotion value2 = explainCardWidgetController2.LJIIL.j.getValue();
                            if (value2 != null) {
                                promotionId = value2.getPromotionId();
                            }
                            if (!Intrinsics.areEqual(str4, promotionId)) {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.pro30.ExplainCardWidgetController$cancelExplainCard$1", "ru", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
                ExplainCardWidgetController explainCardWidgetController3 = this;
                explainCardWidgetController3.LJI(str2, new ALambdaS854S0100000_23(explainCardWidgetController3, 12), AFLambdaS322S0000000_24.get$arr$(4));
            }
        });
    }

    public final void LJIIL(ExplainCardViewModel explainCardViewModel, ECUIPromotion eCUIPromotion) {
        Context contextLJJIJL;
        if (this.LJII.LJIL()) {
            contextLJJIJL = this.LJII.LJJIJL();
        } else {
            contextLJJIJL = ControllerCenter.LIZLLL(null, null).LJJIJL();
        }
        if (contextLJJIJL != null) {
            UtilityKotlinExtentionsKt.LIZLLL(explainCardViewModel.fl1(contextLJJIJL, "", false), eCUIPromotion, new ALambdaS590S0200000_14(contextLJJIJL, explainCardViewModel, 10));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0OX2, java.lang.Runnable] */
    public final void LIZJ(final long j, String str) {
        ECUIPromotion value;
        long jLongValue;
        long jLongValue2;
        if (str != null && (value = this.LJIIL.j.getValue()) != null && Intrinsics.areEqual(value.getPromotionId(), str)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long showTimestamp = value.showTimestamp;
            Intrinsics.checkNotNullExpressionValue(showTimestamp, "showTimestamp");
            long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(jCurrentTimeMillis - showTimestamp.longValue(), 0L);
            ECLogService eCLogService = ECLogService.INSTANCE;
            ECLogService.ECLogger eCLoggerTag = eCLogService.tag("BottomRightCardManager");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("extend card(");
            sb.append(str);
            sb.append(") show time for ");
            sb.append(j);
            sb.append(" ms, current exposure ");
            sb.append(jCoerceAtLeast);
            eCLoggerTag.i(StringBuilderCache.release(sb));
            Long lValueOf = Long.valueOf(value.showDuration);
            if (lValueOf != null) {
                jLongValue = lValueOf.longValue();
            } else {
                jLongValue = 0;
            }
            ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
            if (jCoerceAtLeast > (jLongValue * 1000) - eCLiveABUtils.getEC_LIVE_CARD_HOT_ATMOSPHERE_EXTEND_TIME()) {
                Long lValueOf2 = Long.valueOf(value.showDuration);
                if (lValueOf2 != null) {
                    jLongValue2 = lValueOf2.longValue();
                } else {
                    jLongValue2 = 0;
                }
                if ((jLongValue2 * 1000) - jCoerceAtLeast < eCLiveABUtils.getEC_LIVE_CARD_HOT_ATMOSPHERE_EXTEND_TIME() || jCoerceAtLeast >= value.showDuration) {
                    final ALambdaS576S0200000_51 aLambdaS576S0200000_51 = new ALambdaS576S0200000_51(this, value, 30);
                    Disposable disposable = this.LJIILIIL;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    if (j > 0) {
                        C0OX2 c0ox2 = this.LJIILL;
                        if (c0ox2 != null) {
                            QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZIZ, c0ox2);
                        }
                        ?? r1 = new Runnable() { // from class: X.0OX2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("BottomRightCardManager");
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("hide explain card after extend ");
                                sb2.append(j);
                                sb2.append("ms");
                                eCLoggerTag2.i(StringBuilderCache.release(sb2));
                                aLambdaS576S0200000_51.invoke();
                            }
                        };
                        this.LJIILL = r1;
                        UtilityKotlinExtentionsKt.LIZIZ.postDelayed(r1, j);
                    } else {
                        aLambdaS576S0200000_51.invoke();
                    }
                    ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("BottomRightCardManager");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("real extend time ");
                    sb2.append(j);
                    eCLoggerTag2.i(StringBuilderCache.release(sb2));
                }
            }
        }
    }

    public final void LJIILIIL(long j, ECUIPromotion eCUIPromotion) {
        if (!(!eCUIPromotion.isAuction())) {
            return;
        }
        if (j <= 0) {
            if (ECExperiments.getIESEC_XT_LIVE_CARD_DURATION_ENABLE()) {
                j = ECExperiments.getIESEC_XT_LIVE_CARD_SHOW_DURATION();
            } else {
                j = eCUIPromotion.showDuration;
            }
        }
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("BottomRightCardManager");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(hashCode());
        sb.append(") start card timer for ");
        sb.append(j);
        sb.append(" s");
        eCLoggerTag.i(StringBuilderCache.release(sb));
        if (j <= 0) {
            return;
        }
        Disposable disposable = this.LJIILIIL;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposableSubscribe = C1630880sQt.LIZ(0L, 1L, TimeUnit.SECONDS).take(j + 1).observeOn(AndroidSchedulers.mainThread()).doOnComplete(new AActionS423S0200000_51(this, eCUIPromotion, 0)).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(eCUIPromotion, 722), 313));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.LJIILIIL = C623660ORl.LIZ(disposableSubscribe, (InterfaceC623690ORo) this.LJIILJJIL.getValue());
    }

    public final void LJI(String str, final Function0<Unit> function0, final Function0<Unit> function02) {
        final String promotionId;
        C0OXL c0oxl = (C0OXL) this.LJJII.getValue();
        if (c0oxl != null) {
            c0oxl.LIZ();
        }
        C0OUP c0oupLJJIZ = this.LJII.LJJIIJ().LJJIIZ().LJJIZ();
        if (c0oupLJJIZ != null) {
            c0oupLJJIZ.LJI();
        }
        this.LJIJJ = false;
        this.LJIJJLI = false;
        this.LJIL = false;
        this.LJJ = null;
        final ExplainCardViewModel explainCardViewModel = this.LJIIL;
        BottomRightAnimController bottomRightAnimController = this.LIZLLL;
        ECUIPromotion value = explainCardViewModel.j.getValue();
        if (value == null || (promotionId = value.getPromotionId()) == null) {
            promotionId = "";
        }
        final View viewRootView = this.LJIIJJI.rootView();
        final ALambdaS590S0200000_14 aLambdaS590S0200000_14 = new ALambdaS590S0200000_14(explainCardViewModel, this, 9);
        bottomRightAnimController.LIZLLL(new AbstractC2347601GoF(promotionId, viewRootView, aLambdaS590S0200000_14) { // from class: X.0OWz
            @Override // X.AbstractC2347601GoF
            public final void LIZJ() {
            }

            @Override // X.AbstractC2347601GoF
            public final void LIZIZ() {
                Function0<Unit> function03 = function0;
                if (function03 != null) {
                    function03.invoke();
                }
            }

            @Override // X.AbstractC2347601GoF
            public final void LIZ() {
                C2346411GmK c2346411GmKLJIILLIIL;
                C0OX1 c0ox1;
                explainCardViewModel.j.postValue(null);
                if (explainCardViewModel.gl1()) {
                    if (this.LJII.LJIL()) {
                        c2346411GmKLJIILLIIL = this.LJII.LJIILLIIL();
                    } else {
                        c2346411GmKLJIILLIIL = ControllerCenter.LIZLLL(null, null).LJIILLIIL();
                    }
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
                    } else if (C0OXC.LJIIIZ && (c0ox1 = this.LJIIJ) != null) {
                        c0ox1.LJII(false);
                    }
                }
                ExplainCardWidgetController explainCardWidgetController = this;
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
                Function0<Unit> function03 = function02;
                if (function03 != null) {
                    function03.invoke();
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(final com.bytedance.android.ec.model.promotion.ECUIPromotion r22, boolean r23, final boolean r24, boolean r25, java.lang.String r26, kotlin.jvm.functions.Function1<? super com.bytedance.android.ec.model.promotion.ECUIPromotion, kotlin.Unit> r27) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.ExplainCardWidgetController.LJFF(com.bytedance.android.ec.model.promotion.ECUIPromotion, boolean, boolean, boolean, java.lang.String, kotlin.jvm.functions.Function1):void");
    }

    public final void LIZIZ(final String str, final boolean z, final Pair pair, final ECPopProductInfo eCPopProductInfo, final String str2, final Map map, final Function1 function1) {
        this.LJFF.requestShow(new RequestCardParams(10, true, CardType.EXPLAIN_CARD, new Runnable() { // from class: X.0OXF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ECLivePerformanceMonitor eCLivePerformanceMonitorLIZLLL;
                if (z && (eCLivePerformanceMonitorLIZLLL = this.LIZLLL()) != null) {
                    eCLivePerformanceMonitorLIZLLL.LJIJJLI(true, Boolean.TRUE, this.LJIIIIZZ, null, null);
                }
                this.LJIIJJI(z, false, str, function1, pair, eCPopProductInfo, str2, map);
            }
        }, new Runnable() { // from class: X.1GmD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ(null, null);
            }
        }));
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(boolean r20, boolean r21, java.lang.String r22, kotlin.jvm.functions.Function1<? super com.bytedance.android.ec.model.promotion.ECUIPromotion, kotlin.Unit> r23, kotlin.Pair<java.lang.Long, java.lang.Long> r24, com.bytedance.android.ec.model.response.ECPopProductInfo r25, java.lang.String r26, java.util.Map<java.lang.String, java.lang.String> r27) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.ExplainCardWidgetController.LJIIJJI(boolean, boolean, java.lang.String, kotlin.jvm.functions.Function1, kotlin.Pair, com.bytedance.android.ec.model.response.ECPopProductInfo, java.lang.String, java.util.Map):void");
    }

    public ExplainCardWidgetController(Context context, ILiveRoomInfo iLiveRoomInfo, LiveRoomParams liveRoomParams, IGetExplainPromotion getExplainPromotion, C0OX7 rootView, BottomRightAnimController animController, int i, IBottomRightCardBtmInfo btmInfo, ICardManager cardManager, C0OVG c0ovg, C0OV6 roomContextController) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(getExplainPromotion, "getExplainPromotion");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(animController, "animController");
        Intrinsics.checkNotNullParameter(btmInfo, "btmInfo");
        Intrinsics.checkNotNullParameter(cardManager, "cardManager");
        Intrinsics.checkNotNullParameter(roomContextController, "roomContextController");
        this.LIZ = context;
        this.LIZIZ = iLiveRoomInfo;
        this.LIZJ = rootView;
        this.LIZLLL = animController;
        this.LJ = btmInfo;
        this.LJFF = cardManager;
        this.LJI = c0ovg;
        this.LJII = roomContextController;
        FromType fromType = new FromType(i);
        this.LJIIIIZZ = fromType;
        QUIManager qUIManager = new QUIManager();
        this.LJIIJJI = qUIManager;
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(38));
        this.LJIILLIIL = true;
        this.LJJI = true;
        this.LJJII = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 202));
        final ExplainCardViewModel explainCardViewModel = new ExplainCardViewModel(getExplainPromotion, fromType, iLiveRoomInfo, liveRoomParams, btmInfo, EcomEntranceForm.LivePopupCard.INSTANCE, roomContextController);
        explainCardViewModel.h = this.LJIIZILJ;
        explainCardViewModel.i = new ALambdaS846S0100000_15(this, 492);
        explainCardViewModel.A = new C0OQW() { // from class: X.1GnT
            @Override // X.C0OQW
            public final void LIZ() {
                this.LIZ.LJIL = true;
            }
        };
        PreviewClickEntryController previewClickEntryControllerLJJIJIL = roomContextController.LJJIIJ().LJJIJIL();
        previewClickEntryControllerLJJIJIL.LJJIJL(explainCardViewModel);
        previewClickEntryControllerLJJIJIL.LJJIJIL("explain_card", rootView);
        ExplainCardUIModule explainCardUIModule = new ExplainCardUIModule(explainCardViewModel);
        Context context2 = rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        qUIManager.init((QUIModule) explainCardUIModule, context2, true);
        qUIManager.bind(ExplainCardUIModule.class, new InterfaceC623680ORn(explainCardViewModel, this) { // from class: X.1Gmz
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
                this.a = explainCardViewModel;
                this.b = this.LJ();
            }
        });
        explainCardViewModel.k.observe(LJ(), new C0ORU(new ALambdaS523S0200000_51(explainCardViewModel, this, 12)));
        if (fromType.isFromLive()) {
            explainCardViewModel.z.observe(LJ(), new AObjectS71S0200000_14(this, explainCardViewModel, 0));
        }
        this.LJIIL = explainCardViewModel;
        View viewRootView = qUIManager.rootView();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(viewRootView.getLayoutParams());
        layoutParams.gravity = 80;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewRootView, layoutParams);
        rootView.addView(viewRootView);
    }
}
