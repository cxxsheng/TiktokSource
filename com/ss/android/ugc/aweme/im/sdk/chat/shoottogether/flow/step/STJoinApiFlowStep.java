package com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step;

import X.AbstractC570130MHo;
import X.C0L8R;
import X.C0MH5;
import X.C0MH8;
import X.C0MHB;
import X.C0MHC;
import X.C1723450uqC;
import X.C20433414qf;
import X.C570030MHe;
import X.InterfaceC570150MHq;
import X.InterfaceC570160MHr;
import X.RunnableC570010MHc;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.STShootResult;
import com.ss.android.ugc.aweme.im.ShootTogetherResponse;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatMobServiceLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.AIGroupItem;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.JoinCallbackArgs;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.base.FlowModuleTag;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.context.STAIModelResult;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STJoinApiFlowStep;
import com.ss.android.ugc.aweme.im.sdk.model.ShootTogetherMob;
import com.ss.android.ugc.aweme.im.sdk.view.DmtStatusViewDialog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes6.dex */
public final class STJoinApiFlowStep extends AbstractC570130MHo {
    public DmtStatusViewDialog LIZIZ;
    public final RunnableC570010MHc LIZJ = new Runnable() { // from class: X.0MHc
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            STJoinApiFlowStep sTJoinApiFlowStep = this.a;
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            Intrinsics.checkNotNullExpressionValue(validTopActivity, "getValidTopActivity(...)");
            sTJoinApiFlowStep.LIZIZ = new DmtStatusViewDialog(validTopActivity);
            DmtStatusViewDialog dmtStatusViewDialog = this.a.LIZIZ;
            if (dmtStatusViewDialog != null) {
                dmtStatusViewDialog.setCanceledOnTouchOutside(false);
            }
            DmtStatusViewDialog dmtStatusViewDialog2 = this.a.LIZIZ;
            if (dmtStatusViewDialog2 != null) {
                dmtStatusViewDialog2.setCancelable(false);
            }
            DmtStatusViewDialog dmtStatusViewDialog3 = this.a.LIZIZ;
            if (dmtStatusViewDialog3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dmtStatusViewDialog3);
            }
        }
    };

    @Override // X.AbstractC570130MHo
    public final FlowModuleTag LIZ() {
        return FlowModuleTag.JOIN_SHOOT_TOGETHER;
    }

    @Override // X.AbstractC570130MHo
    public final void LIZIZ(final C0MHC flowContext, Object obj) {
        C0MHB c0mhb;
        String str;
        final AIGroupItem aIGroupItem;
        UrlModel urlModel;
        EncryptUrlModel encryptUrlModel;
        int i;
        int iIntValue;
        Integer width;
        STShootResult sTShootResult;
        STShootResult sTShootResult2;
        STAIModelResult sTAIModelResult;
        Intrinsics.checkNotNullParameter(flowContext, "flowContext");
        if (flowContext instanceof C0MHB) {
            c0mhb = (C0MHB) flowContext;
        } else {
            c0mhb = null;
        }
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        if (c0mhb != null) {
            str = c0mhb.LJ;
        } else {
            str = null;
        }
        final Conversation conversationLJII = c20433414qfLIZ.LJII(str);
        if (conversationLJII == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(FlowModuleTag.JOIN_SHOOT_TOGETHER.getValue());
            sb.append(" no conversation");
            LIZJ(c0mhb, StringBuilderCache.release(sb), null);
            return;
        }
        if (c0mhb != null) {
            aIGroupItem = c0mhb.LJFF;
            if (aIGroupItem != null) {
                if (aIGroupItem.isLoraTemplate()) {
                    STAIModelResult sTAIModelResult2 = c0mhb.LJII;
                    if (sTAIModelResult2 != null && sTAIModelResult2.getModelId() != null) {
                        String str2 = c0mhb.LJIIIIZZ;
                        if (str2 != null && str2.length() != 0) {
                            IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(FlowModuleTag.JOIN_SHOOT_TOGETHER.getValue());
                            sb2.append("lora shootTogether, start");
                            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                            IAIGCLoraService iAIGCLoraServiceAigcLoraService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aigcLoraService();
                            String jSONString = FormatExtensionKtKt.toJSONString(new JoinCallbackArgs(Long.valueOf(conversationLJII.getConversationShortId()), c0mhb.LJIIJJI, Integer.valueOf(AppContextManager.INSTANCE.getAppId()), new ShootTogetherMob(c0mhb.LIZIZ, c0mhb.LIZJ)));
                            C0MHB c0mhb2 = (C0MHB) flowContext;
                            AIGroupItem aIGroupItem2 = c0mhb2.LJFF;
                            if (aIGroupItem2 == null || !aIGroupItem2.isLoraTemplate() ? (sTShootResult2 = c0mhb2.LJI) == null || sTShootResult2.getHandler() == null : (sTAIModelResult = c0mhb2.LJII) == null || sTAIModelResult.getHandler() == null) {
                                GoldBoosterKtxKt.getMainThreadHandler().postDelayed(this.LIZJ, 800L);
                            }
                            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(ImThreadManager.LJ()), null, null, new STJoinApiFlowStep$processFlow$1(iAIGCLoraServiceAigcLoraService, aIGroupItem, str2, sTAIModelResult2, jSONString, flowContext, this, c0mhb, conversationLJII, null), 3, null);
                            return;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(FlowModuleTag.JOIN_SHOOT_TOGETHER.getValue());
                        sb3.append(" no taskId");
                        LIZJ(c0mhb, StringBuilderCache.release(sb3), null);
                        return;
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(FlowModuleTag.JOIN_SHOOT_TOGETHER.getValue());
                    sb4.append(" no loraResource");
                    LIZJ(c0mhb, StringBuilderCache.release(sb4), null);
                    return;
                }
                if (c0mhb != null && (sTShootResult = c0mhb.LJI) != null) {
                    urlModel = sTShootResult.getUrlModel();
                } else {
                    urlModel = null;
                }
                if (urlModel instanceof EncryptUrlModel) {
                    encryptUrlModel = (EncryptUrlModel) urlModel;
                    if (encryptUrlModel != null) {
                        Integer height = null;
                        IMModuleTag iMModuleTag2 = IMModuleTag.SHOOT_TOGETHER;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(FlowModuleTag.JOIN_SHOOT_TOGETHER.getValue());
                        sb5.append(", gan join, start");
                        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb5), null);
                        long conversationShortId = conversationLJII.getConversationShortId();
                        String conversationId = conversationLJII.getConversationId();
                        if (conversationLJII.isGroupChat()) {
                            i = IMEnum.ConversationType.GROUP_CHAT;
                        } else {
                            i = IMEnum.ConversationType.SINGLE_CHAT;
                        }
                        Integer numValueOf = Integer.valueOf(i);
                        Long l = c0mhb.LJIIJJI;
                        Integer num = c0mhb.LJIIL;
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = -1;
                        }
                        Integer numValueOf2 = Integer.valueOf(iIntValue);
                        String str3 = c0mhb.LJIILIIL;
                        String oid = encryptUrlModel.getOid();
                        String skey = encryptUrlModel.getSkey();
                        String md5 = encryptUrlModel.getMd5();
                        STShootResult sTShootResult3 = c0mhb.LJI;
                        if (sTShootResult3 != null) {
                            width = sTShootResult3.getWidth();
                        } else {
                            width = null;
                        }
                        STShootResult sTShootResult4 = c0mhb.LJI;
                        if (sTShootResult4 != null) {
                            height = sTShootResult4.getHeight();
                        }
                        final C0MH5 c0mh5 = new C0MH5(conversationShortId, 2, null, null, conversationId, numValueOf, l, numValueOf2, str3, null, null, new C0L8R(oid, skey, md5, width, height), new ShootTogetherMob(c0mhb.LIZIZ, c0mhb.LIZJ));
                        final long jCurrentTimeMillis = System.currentTimeMillis();
                        final C0MHB c0mhb3 = c0mhb;
                        CommonNetApiUtil.LJII(c0mh5, new C0MH8() { // from class: X.0MHa
                            @Override // X.C0MH8
                            public final void LIZ(C404710Fn8 data) {
                                Intrinsics.checkNotNullParameter(data, "data");
                                IMModuleTag iMModuleTag3 = IMModuleTag.SHOOT_TOGETHER;
                                StringBuilder sb6 = StringBuilderCache.get();
                                this.LIZ.getClass();
                                sb6.append(FlowModuleTag.JOIN_SHOOT_TOGETHER.getValue());
                                sb6.append(", apiCallback, data = ");
                                sb6.append(data);
                                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb6), null);
                            }
                        }, new Observer<ShootTogetherResponse>() { // from class: X.0MHY
                            @Override // io.reactivex.Observer
                            public final void onComplete() {
                            }

                            @Override // io.reactivex.Observer
                            public final void onSubscribe(Disposable d) {
                                Intrinsics.checkNotNullParameter(d, "d");
                            }

                            @Override // io.reactivex.Observer
                            public final void onError(Throwable e) {
                                Object rawResponse;
                                BaseResponse baseResponse;
                                Integer numValueOf3;
                                Integer numValueOf4;
                                Integer numValueOf5;
                                ApiServerException apiServerException;
                                Intrinsics.checkNotNullParameter(e, "e");
                                IMModuleTag iMModuleTag3 = IMModuleTag.SHOOT_TOGETHER;
                                StringBuilder sb6 = StringBuilderCache.get();
                                this.a.getClass();
                                sb6.append(FlowModuleTag.JOIN_SHOOT_TOGETHER.getValue());
                                sb6.append(", gan join, onError = ");
                                sb6.append(e);
                                String strRelease = StringBuilderCache.release(sb6);
                                Integer numValueOf6 = null;
                                IMLog2.LJIIJ(iMModuleTag3, strRelease, null);
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                if ((e instanceof ApiServerException) && (apiServerException = (ApiServerException) e) != null) {
                                    rawResponse = apiServerException.getRawResponse();
                                } else {
                                    rawResponse = null;
                                }
                                if (rawResponse instanceof BaseResponse) {
                                    baseResponse = (BaseResponse) rawResponse;
                                } else {
                                    baseResponse = null;
                                }
                                List<InterfaceC393770FPg> list = C398700FdR.LIZ;
                                String strValueOf = String.valueOf(c0mh5.LIZ());
                                String conversationId2 = conversationLJII.getConversationId();
                                if (baseResponse != null) {
                                    numValueOf3 = Integer.valueOf(baseResponse.error_code);
                                    numValueOf4 = Integer.valueOf(baseResponse.status_code);
                                } else {
                                    numValueOf3 = null;
                                    numValueOf4 = null;
                                }
                                C398700FdR.LIZ("im/mix_photo_game/", strValueOf, false, conversationId2, numValueOf3, numValueOf4, Long.valueOf(jCurrentTimeMillis2), null);
                                C0MHB c0mhb4 = c0mhb3;
                                String str4 = c0mhb4.LIZIZ;
                                String str5 = c0mhb4.LIZJ;
                                String conversationId3 = conversationLJII.getConversationId();
                                String styleId = aIGroupItem.getStyleId();
                                if (baseResponse != null) {
                                    numValueOf5 = Integer.valueOf(baseResponse.error_code);
                                    numValueOf6 = Integer.valueOf(baseResponse.status_code);
                                } else {
                                    numValueOf5 = null;
                                }
                                C398700FdR.LIZJ(str4, str5, "join", false, conversationId3, "0", styleId, "task", numValueOf5, numValueOf6, Long.valueOf(jCurrentTimeMillis2));
                                STJoinApiFlowStep sTJoinApiFlowStep = this.a;
                                C0MHB c0mhb5 = c0mhb3;
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append(", gan join, onError = ");
                                sb7.append(e);
                                sTJoinApiFlowStep.LIZJ(c0mhb5, StringBuilderCache.release(sb7), e);
                            }

                            @Override // io.reactivex.Observer
                            public final void onNext(ShootTogetherResponse shootTogetherResponse) {
                                ChatMobServiceLogic chatMobServiceLogic;
                                C570240MHz c570240MHzLJIILLIIL;
                                ShootTogetherResponse t2 = shootTogetherResponse;
                                Intrinsics.checkNotNullParameter(t2, "t");
                                IMModuleTag iMModuleTag3 = IMModuleTag.SHOOT_TOGETHER;
                                StringBuilder sb6 = StringBuilderCache.get();
                                this.a.getClass();
                                sb6.append(FlowModuleTag.JOIN_SHOOT_TOGETHER.getValue());
                                sb6.append(", gan join, onNext = ");
                                sb6.append(t2);
                                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb6), null);
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                List<InterfaceC393770FPg> list = C398700FdR.LIZ;
                                C398700FdR.LIZ("im/mix_photo_game/", String.valueOf(c0mh5.LIZ()), true, conversationLJII.getConversationId(), null, null, Long.valueOf(jCurrentTimeMillis2), null);
                                C0MHB c0mhb4 = c0mhb3;
                                C398700FdR.LIZJ(c0mhb4.LIZIZ, c0mhb4.LIZJ, "join", true, conversationLJII.getConversationId(), "0", aIGroupItem.getStyleId(), "task", null, null, Long.valueOf(jCurrentTimeMillis2));
                                STJoinApiFlowStep.LIZLLL(this.a, (C0MHB) flowContext, t2, 4);
                                FragmentActivity fragmentActivityLIZ = flowContext.LIZ();
                                if (fragmentActivityLIZ != null && (chatMobServiceLogic = (ChatMobServiceLogic) RipsDslKt.getRipsService(fragmentActivityLIZ, ChatMobServiceLogic.class, RipsScene.ChatRoom)) != null && (c570240MHzLJIILLIIL = chatMobServiceLogic.LJIILLIIL()) != null) {
                                    c570240MHzLJIILLIIL.LIZLLL(2, t2);
                                }
                            }
                        });
                        return;
                    }
                } else {
                    encryptUrlModel = null;
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(FlowModuleTag.JOIN_SHOOT_TOGETHER.getValue());
                sb6.append(" no ganResource, urlModel = ");
                sb6.append(encryptUrlModel);
                LIZJ(c0mhb, StringBuilderCache.release(sb6), null);
                return;
            }
        } else {
            aIGroupItem = null;
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(FlowModuleTag.JOIN_SHOOT_TOGETHER.getValue());
        sb7.append(" no template = ");
        sb7.append(aIGroupItem);
        LIZJ(c0mhb, StringBuilderCache.release(sb7), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(C0MHB c0mhb, String str, Throwable th) {
        Function0<Unit> handler;
        InterfaceC570150MHq handler2;
        Throwable th2;
        if (c0mhb != null) {
            STShootResult sTShootResult = c0mhb.LJI;
            if (sTShootResult != null && (handler2 = sTShootResult.getHandler()) != null) {
                if (th == 0) {
                    th2 = new Throwable(str);
                } else {
                    th2 = th;
                }
                handler2.onApiError(th2);
            }
            STAIModelResult sTAIModelResult = c0mhb.LJII;
            if (sTAIModelResult != null && (handler = sTAIModelResult.getHandler()) != null) {
                handler.invoke();
            }
        }
        InterfaceC570160MHr interfaceC570160MHr = this.LIZ;
        if (interfaceC570160MHr != null) {
            if (th != 0) {
                str = th;
            }
            interfaceC570160MHr.LIZIZ(this, str);
        }
    }

    public static void LIZLLL(STJoinApiFlowStep sTJoinApiFlowStep, C0MHB c0mhb, ShootTogetherResponse shootTogetherResponse, int i) {
        HashMap<String, C570030MHe> map;
        C570030MHe c570030MHe;
        Function0<Unit> function0;
        InterfaceC570150MHq handler;
        AIGroupItem aIGroupItem;
        Function0<Unit> handler2;
        if ((i & 2) != 0) {
            shootTogetherResponse = null;
        }
        sTJoinApiFlowStep.getClass();
        if (c0mhb != null && (aIGroupItem = c0mhb.LJFF) != null && aIGroupItem.isLoraTemplate()) {
            STAIModelResult sTAIModelResult = c0mhb.LJII;
            if (sTAIModelResult != null && (handler2 = sTAIModelResult.getHandler()) != null) {
                handler2.invoke();
            }
            STAIModelResult sTAIModelResult2 = c0mhb.LJII;
            if (sTAIModelResult2 != null) {
                sTAIModelResult2.setHandler(null);
            }
        } else if (shootTogetherResponse != null) {
            if (c0mhb != null) {
                STShootResult sTShootResult = c0mhb.LJI;
                if (sTShootResult != null && (handler = sTShootResult.getHandler()) != null) {
                    handler.onNext(shootTogetherResponse);
                }
                STShootResult sTShootResult2 = c0mhb.LJI;
                if (sTShootResult2 != null) {
                    sTShootResult2.setHandler(null);
                }
                map = c0mhb.LJIIIZ;
                if (map != null && (c570030MHe = (C570030MHe) TypeIntrinsics.asMutableMap(map).remove(null)) != null && (function0 = c570030MHe.LIZIZ) != null) {
                    function0.invoke();
                }
            }
        } else if (c0mhb != null) {
            map = c0mhb.LJIIIZ;
            if (map != null) {
                function0.invoke();
            }
        }
        InterfaceC570160MHr interfaceC570160MHr = sTJoinApiFlowStep.LIZ;
        if (interfaceC570160MHr != null) {
            interfaceC570160MHr.LIZ(sTJoinApiFlowStep, null);
        }
    }
}
