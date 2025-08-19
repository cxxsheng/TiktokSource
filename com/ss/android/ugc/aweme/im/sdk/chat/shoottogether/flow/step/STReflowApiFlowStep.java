package com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step;

import X.AbstractC570130MHo;
import X.C0L8R;
import X.C0MH5;
import X.C0MH8;
import X.C0MHB;
import X.C0MHC;
import X.C1723450uqC;
import X.C20433414qf;
import X.C569930MGu;
import X.InterfaceC570150MHq;
import X.InterfaceC570160MHr;
import X.RunnableC570020MHd;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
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
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STReflowApiFlowStep;
import com.ss.android.ugc.aweme.im.sdk.model.ShootTogetherMob;
import com.ss.android.ugc.aweme.im.sdk.view.DmtStatusViewDialog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes6.dex */
public final class STReflowApiFlowStep extends AbstractC570130MHo {
    public DmtStatusViewDialog LIZIZ;
    public final RunnableC570020MHd LIZJ = new Runnable() { // from class: X.0MHd
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            STReflowApiFlowStep sTReflowApiFlowStep = this.a;
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            Intrinsics.checkNotNullExpressionValue(validTopActivity, "getValidTopActivity(...)");
            sTReflowApiFlowStep.LIZIZ = new DmtStatusViewDialog(validTopActivity);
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
        return FlowModuleTag.REFLOW_API;
    }

    public final void LIZJ() {
        QmiHandler.removeCallbacks2(GoldBoosterKtxKt.getMainThreadHandler(), this.LIZJ);
        DmtStatusViewDialog dmtStatusViewDialog = this.LIZIZ;
        if (dmtStatusViewDialog != null) {
            dmtStatusViewDialog.dismiss();
        }
        this.LIZIZ = null;
    }

    @Override // X.AbstractC570130MHo
    public final void LIZIZ(final C0MHC flowContext, final Object obj) {
        C569930MGu c569930MGu;
        String str;
        final AIGroupItem aIGroupItem;
        UrlModel urlModel;
        EncryptUrlModel encryptUrlModel;
        int i;
        Integer width;
        Intrinsics.checkNotNullParameter(flowContext, "flowContext");
        Integer height = null;
        if (flowContext instanceof C569930MGu) {
            c569930MGu = (C569930MGu) flowContext;
        } else {
            c569930MGu = null;
        }
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        if (c569930MGu != null) {
            str = c569930MGu.LJ;
        } else {
            str = null;
        }
        final Conversation conversationLJII = c20433414qfLIZ.LJII(str);
        if (conversationLJII == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(FlowModuleTag.REFLOW_API.getValue());
            sb.append(" no conversation");
            LIZLLL(c569930MGu, StringBuilderCache.release(sb), null);
            return;
        }
        if (c569930MGu != null && (aIGroupItem = c569930MGu.LJFF) != null) {
            String str2 = c569930MGu.LJIJ;
            if (str2 == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(FlowModuleTag.REFLOW_API.getValue());
                sb2.append(" no token");
                LIZLLL(c569930MGu, StringBuilderCache.release(sb2), null);
                return;
            }
            if (aIGroupItem.isLoraTemplate()) {
                IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
                StringBuilder sb3 = StringBuilderCache.get();
                FlowModuleTag flowModuleTag = FlowModuleTag.REFLOW_API;
                sb3.append(flowModuleTag.getValue());
                sb3.append("lora shootTogether, start");
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
                STAIModelResult sTAIModelResult = c569930MGu.LJII;
                if (sTAIModelResult != null && sTAIModelResult.getModelId() != null) {
                    GoldBoosterKtxKt.getMainThreadHandler().postDelayed(this.LIZJ, 800L);
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(ImThreadManager.LJ()), null, null, new STReflowApiFlowStep$processFlow$1(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aigcLoraService(), aIGroupItem, sTAIModelResult, FormatExtensionKtKt.toJSONString(new JoinCallbackArgs(Long.valueOf(conversationLJII.getConversationShortId()), c569930MGu.LJIIJJI, Integer.valueOf(AppContextManager.INSTANCE.getAppId()), new ShootTogetherMob(c569930MGu.LIZIZ, c569930MGu.LIZJ))), str2, this, c569930MGu, obj, conversationLJII, null), 3, null);
                    return;
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(flowModuleTag.getValue());
                    sb4.append(" no loraResource");
                    LIZLLL(c569930MGu, StringBuilderCache.release(sb4), null);
                    return;
                }
            }
            STShootResult sTShootResult = c569930MGu.LJI;
            if (sTShootResult != null) {
                urlModel = sTShootResult.getUrlModel();
            } else {
                urlModel = null;
            }
            if (urlModel instanceof EncryptUrlModel) {
                encryptUrlModel = (EncryptUrlModel) urlModel;
                if (encryptUrlModel != null) {
                    IMModuleTag iMModuleTag2 = IMModuleTag.SHOOT_TOGETHER;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(FlowModuleTag.REFLOW_API.getValue());
                    sb5.append(", gan shootTogether, start");
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb5), null);
                    GoldBoosterKtxKt.getMainThreadHandler().postDelayed(this.LIZJ, 800L);
                    long conversationShortId = conversationLJII.getConversationShortId();
                    String conversationId = conversationLJII.getConversationId();
                    if (conversationLJII.isGroupChat()) {
                        i = IMEnum.ConversationType.GROUP_CHAT;
                    } else {
                        i = IMEnum.ConversationType.SINGLE_CHAT;
                    }
                    int memberCount = aIGroupItem.getMemberCount();
                    String styleId = aIGroupItem.getStyleId();
                    String oid = encryptUrlModel.getOid();
                    String skey = encryptUrlModel.getSkey();
                    String md5 = encryptUrlModel.getMd5();
                    STShootResult sTShootResult2 = c569930MGu.LJI;
                    if (sTShootResult2 != null) {
                        width = sTShootResult2.getWidth();
                    } else {
                        width = null;
                    }
                    STShootResult sTShootResult3 = c569930MGu.LJI;
                    if (sTShootResult3 != null) {
                        height = sTShootResult3.getHeight();
                    }
                    final C0MH5 c0mh5 = new C0MH5(conversationShortId, 6, str2, null, conversationId, Integer.valueOf(i), null, Integer.valueOf(memberCount), styleId, null, null, new C0L8R(oid, skey, md5, width, height), new ShootTogetherMob(c569930MGu.LIZIZ, c569930MGu.LIZJ));
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    final C569930MGu c569930MGu2 = c569930MGu;
                    CommonNetApiUtil.LJII(c0mh5, new C0MH8() { // from class: X.0MHb
                        @Override // X.C0MH8
                        public final void LIZ(C404710Fn8 data) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            IMModuleTag iMModuleTag3 = IMModuleTag.SHOOT_TOGETHER;
                            StringBuilder sb6 = StringBuilderCache.get();
                            this.LIZ.getClass();
                            sb6.append(FlowModuleTag.REFLOW_API.getValue());
                            sb6.append(", apiCallback, data = ");
                            sb6.append(data);
                            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb6), null);
                        }
                    }, new Observer<ShootTogetherResponse>() { // from class: X.0MHW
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
                            Integer numValueOf;
                            Integer numValueOf2;
                            Integer numValueOf3;
                            ApiServerException apiServerException;
                            Intrinsics.checkNotNullParameter(e, "e");
                            IMModuleTag iMModuleTag3 = IMModuleTag.SHOOT_TOGETHER;
                            StringBuilder sb6 = StringBuilderCache.get();
                            this.a.getClass();
                            sb6.append(FlowModuleTag.REFLOW_API.getValue());
                            sb6.append(", shootTogether, onError = ");
                            sb6.append(e);
                            String strRelease = StringBuilderCache.release(sb6);
                            Integer numValueOf4 = null;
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
                                numValueOf = Integer.valueOf(baseResponse.error_code);
                                numValueOf2 = Integer.valueOf(baseResponse.status_code);
                            } else {
                                numValueOf = null;
                                numValueOf2 = null;
                            }
                            C398700FdR.LIZ("im/mix_photo_game/", strValueOf, false, conversationId2, numValueOf, numValueOf2, Long.valueOf(jCurrentTimeMillis2), null);
                            C569930MGu c569930MGu3 = c569930MGu2;
                            String str3 = c569930MGu3.LIZIZ;
                            String str4 = c569930MGu3.LIZJ;
                            String conversationId3 = conversationLJII.getConversationId();
                            String styleId2 = aIGroupItem.getStyleId();
                            if (baseResponse != null) {
                                numValueOf3 = Integer.valueOf(baseResponse.error_code);
                                numValueOf4 = Integer.valueOf(baseResponse.status_code);
                            } else {
                                numValueOf3 = null;
                            }
                            C398700FdR.LIZJ(str3, str4, "reflow", false, conversationId3, "0", styleId2, "task", numValueOf3, numValueOf4, Long.valueOf(jCurrentTimeMillis2));
                            this.a.LIZJ();
                            STReflowApiFlowStep sTReflowApiFlowStep = this.a;
                            C0MHB c0mhb = (C0MHB) flowContext;
                            String message = e.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            sTReflowApiFlowStep.LIZLLL(c0mhb, message, e);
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
                            sb6.append(FlowModuleTag.REFLOW_API.getValue());
                            sb6.append(", shootTogether, onNext = ");
                            sb6.append(t2);
                            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb6), null);
                            this.a.LIZJ();
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            List<InterfaceC393770FPg> list = C398700FdR.LIZ;
                            C569930MGu c569930MGu3 = c569930MGu2;
                            C398700FdR.LIZJ(c569930MGu3.LIZIZ, c569930MGu3.LIZJ, "reflow", true, conversationLJII.getConversationId(), "0", aIGroupItem.getStyleId(), "task", null, null, Long.valueOf(jCurrentTimeMillis2));
                            C398700FdR.LIZ("im/mix_photo_game/", String.valueOf(c0mh5.LIZ()), true, conversationLJII.getConversationId(), null, null, Long.valueOf(jCurrentTimeMillis2), null);
                            this.a.LJ(c569930MGu2, t2, obj);
                            FragmentActivity fragmentActivityLIZ = flowContext.LIZ();
                            if (fragmentActivityLIZ != null && (chatMobServiceLogic = (ChatMobServiceLogic) RipsDslKt.getRipsService(fragmentActivityLIZ, ChatMobServiceLogic.class, RipsScene.ChatRoom)) != null && (c570240MHzLJIILLIIL = chatMobServiceLogic.LJIILLIIL()) != null) {
                                c570240MHzLJIILLIIL.LIZLLL(1, t2);
                            }
                        }
                    });
                    return;
                }
            } else {
                encryptUrlModel = null;
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(FlowModuleTag.REFLOW_API.getValue());
            sb6.append(" no ganResource, urlModel = ");
            sb6.append(encryptUrlModel);
            LIZLLL(c569930MGu, StringBuilderCache.release(sb6), null);
            return;
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(FlowModuleTag.REFLOW_API.getValue());
        sb7.append(" no template");
        LIZLLL(c569930MGu, StringBuilderCache.release(sb7), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(C0MHB c0mhb, String str, Throwable th) {
        InterfaceC570150MHq handler;
        Throwable th2;
        Function0<Unit> handler2;
        if (c0mhb != null) {
            STAIModelResult sTAIModelResult = c0mhb.LJII;
            if (sTAIModelResult != null && (handler2 = sTAIModelResult.getHandler()) != null) {
                handler2.invoke();
            }
            STShootResult sTShootResult = c0mhb.LJI;
            if (sTShootResult != null && (handler = sTShootResult.getHandler()) != null) {
                if (th == 0) {
                    th2 = new Throwable(str);
                } else {
                    th2 = th;
                }
                handler.onApiError(th2);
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

    public final void LJ(C569930MGu c569930MGu, ShootTogetherResponse shootTogetherResponse, Object obj) {
        InterfaceC570150MHq handler;
        STAIModelResult sTAIModelResult;
        Function0<Unit> handler2;
        if (c569930MGu != null && (sTAIModelResult = c569930MGu.LJII) != null && (handler2 = sTAIModelResult.getHandler()) != null) {
            handler2.invoke();
        }
        if (c569930MGu != null) {
            STAIModelResult sTAIModelResult2 = c569930MGu.LJII;
            if (sTAIModelResult2 != null) {
                sTAIModelResult2.setHandler(null);
            }
            Function0<Unit> function0 = c569930MGu.LJIJJ;
            if (function0 != null) {
                function0.invoke();
            }
            c569930MGu.LJIJJ = null;
        }
        if (shootTogetherResponse != null && c569930MGu != null) {
            STShootResult sTShootResult = c569930MGu.LJI;
            if (sTShootResult != null && (handler = sTShootResult.getHandler()) != null) {
                handler.onNext(shootTogetherResponse);
            }
            STShootResult sTShootResult2 = c569930MGu.LJI;
            if (sTShootResult2 != null) {
                sTShootResult2.setHandler(null);
            }
        }
        InterfaceC570160MHr interfaceC570160MHr = this.LIZ;
        if (interfaceC570160MHr != null) {
            interfaceC570160MHr.LIZ(this, obj);
        }
    }
}
