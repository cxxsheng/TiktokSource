package com.ss.android.ugc.aweme.goldbooster.popup.activity;

import X.C1144970fnA;
import X.InterfaceC1145030fnG;
import X.InterfaceC1145050fnI;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.AdsUriJumperServiceImpl;
import com.ss.android.ugc.aweme.app.IAdsUriJumperService;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.DismissReason;
import com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.goldbooster_api.popup.JumpActionParams;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupAction;
import com.ss.android.ugc.aweme.goldbooster_api.popup.UpdatePendantInfoParams;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PopupActionExecutor {
    public final Context LIZ;
    public final List<PopupAction> LIZIZ;
    public final InterfaceC1145050fnI LIZJ;
    public final IGoldBoosterDialog LIZLLL;

    public final void LIZ(final PopupAction popupAction) {
        InterfaceC1145030fnG requestActionExecutor;
        int type = popupAction.getType();
        if (type != 10001) {
            switch (type) {
                case 0:
                    requestActionExecutor = new C1144970fnA(this.LIZ, popupAction);
                    break;
                case 1:
                    requestActionExecutor = new ReserveActionExecutor(this.LIZ, popupAction);
                    break;
                case 2:
                    requestActionExecutor = new RequestActionExecutor(this.LIZ, popupAction);
                    break;
                case 3:
                    final Context context = this.LIZ;
                    requestActionExecutor = new InterfaceC1145030fnG(context, popupAction) { // from class: X.0fnC
                        public final Context LIZ;
                        public final PopupAction LIZIZ;

                        {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(popupAction, "action");
                            this.LIZ = context;
                            this.LIZIZ = popupAction;
                        }

                        @Override // X.InterfaceC1145030fnG
                        public final void LIZ(Function1<? super String, Unit> onSuccess, Function1<? super String, Unit> onFailed) {
                            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                            Intrinsics.checkNotNullParameter(onFailed, "onFailed");
                            if (this.LIZIZ.getType() == 3 && (this.LIZIZ.getParams() instanceof JumpActionParams)) {
                                IAdsUriJumperService iAdsUriJumperServiceLIZ = AdsUriJumperServiceImpl.LIZ();
                                Context context2 = this.LIZ;
                                C1144960fn9 params = this.LIZIZ.getParams();
                                Intrinsics.checkNotNull(params, "null cannot be cast to non-null type com.ss.android.ugc.aweme.goldbooster_api.popup.JumpActionParams");
                                iAdsUriJumperServiceLIZ.startAdsAppActivity(context2, ((JumpActionParams) params).getJumpLink(), null);
                                onSuccess.invoke(this.LIZIZ.getSuccessAction());
                            }
                        }
                    };
                    break;
                case 4:
                    final Context context2 = this.LIZ;
                    final InterfaceC1145050fnI interfaceC1145050fnI = this.LIZJ;
                    requestActionExecutor = new InterfaceC1145030fnG(context2, popupAction, interfaceC1145050fnI) { // from class: X.0fnE
                        public final PopupAction LIZ;
                        public final InterfaceC1145050fnI LIZIZ;

                        @Override // X.InterfaceC1145030fnG
                        public final void LIZ(Function1<? super String, Unit> onSuccess, Function1<? super String, Unit> onFailed) {
                            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                            Intrinsics.checkNotNullParameter(onFailed, "onFailed");
                            if (this.LIZ.getType() == 4) {
                                this.LIZIZ.dismiss(DismissReason.CloseAction);
                                onSuccess.invoke(this.LIZ.getSuccessAction());
                            }
                        }

                        {
                            Intrinsics.checkNotNullParameter(context2, "context");
                            Intrinsics.checkNotNullParameter(popupAction, "action");
                            Intrinsics.checkNotNullParameter(interfaceC1145050fnI, "popup");
                            this.LIZ = popupAction;
                            this.LIZIZ = interfaceC1145050fnI;
                        }
                    };
                    break;
                case 5:
                    final Context context3 = this.LIZ;
                    final InterfaceC1145050fnI interfaceC1145050fnI2 = this.LIZJ;
                    requestActionExecutor = new InterfaceC1145030fnG(context3, popupAction, interfaceC1145050fnI2) { // from class: X.0fnD
                        public final Context LIZ;
                        public final PopupAction LIZIZ;
                        public final InterfaceC1145050fnI LIZJ;

                        @Override // X.InterfaceC1145030fnG
                        public final void LIZ(Function1<? super String, Unit> onSuccess, Function1<? super String, Unit> onFailed) {
                            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                            Intrinsics.checkNotNullParameter(onFailed, "onFailed");
                            if (this.LIZIZ.getType() == 5 && (this.LIZIZ.getParams() instanceof JumpActionParams)) {
                                IAdsUriJumperService iAdsUriJumperServiceLIZ = AdsUriJumperServiceImpl.LIZ();
                                Context context4 = this.LIZ;
                                C1144960fn9 params = this.LIZIZ.getParams();
                                Intrinsics.checkNotNull(params, "null cannot be cast to non-null type com.ss.android.ugc.aweme.goldbooster_api.popup.JumpActionParams");
                                iAdsUriJumperServiceLIZ.startAdsAppActivity(context4, ((JumpActionParams) params).getJumpLink(), null);
                                C1144960fn9 params2 = this.LIZIZ.getParams();
                                Intrinsics.checkNotNull(params2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.goldbooster_api.popup.JumpActionParams");
                                if (Intrinsics.areEqual(((JumpActionParams) params2).getClosePopup(), Boolean.TRUE)) {
                                    this.LIZJ.dismiss(DismissReason.CloseAction);
                                }
                            }
                        }

                        {
                            Intrinsics.checkNotNullParameter(context3, "context");
                            Intrinsics.checkNotNullParameter(popupAction, "action");
                            Intrinsics.checkNotNullParameter(interfaceC1145050fnI2, "popup");
                            this.LIZ = context3;
                            this.LIZIZ = popupAction;
                            this.LIZJ = interfaceC1145050fnI2;
                        }
                    };
                    break;
                case 6:
                    final Context context4 = this.LIZ;
                    final InterfaceC1145050fnI interfaceC1145050fnI3 = this.LIZJ;
                    requestActionExecutor = new InterfaceC1145030fnG(context4, popupAction, interfaceC1145050fnI3) { // from class: X.0fn6
                        public final PopupAction LIZ;

                        @Override // X.InterfaceC1145030fnG
                        public final void LIZ(Function1<? super String, Unit> onSuccess, Function1<? super String, Unit> onFailed) {
                            UpdatePendantInfoParams updatePendantInfoParams;
                            InterfaceC1132210fSa interfaceC1132210fSa;
                            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                            Intrinsics.checkNotNullParameter(onFailed, "onFailed");
                            if (this.LIZ.getType() == 6) {
                                C1144960fn9 params = this.LIZ.getParams();
                                if ((params instanceof UpdatePendantInfoParams) && (updatePendantInfoParams = (UpdatePendantInfoParams) params) != null) {
                                    C1130120fPD rewardInfo = updatePendantInfoParams.getRewardInfo();
                                    if (rewardInfo != null && (interfaceC1132210fSa = (InterfaceC1132210fSa) GoldPendantService.INSTANCE.query(InterfaceC1132210fSa.class)) != null) {
                                        interfaceC1132210fSa.LJII(rewardInfo.LIZ());
                                    }
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("rewardInfo = ");
                                    sb.append(rewardInfo);
                                    ALog.i("UpdatePendantInfoActionExecutor", StringBuilderCache.release(sb));
                                }
                                onSuccess.invoke(this.LIZ.getSuccessAction());
                            }
                        }

                        {
                            Intrinsics.checkNotNullParameter(context4, "context");
                            Intrinsics.checkNotNullParameter(popupAction, "action");
                            Intrinsics.checkNotNullParameter(interfaceC1145050fnI3, "popup");
                            this.LIZ = popupAction;
                        }
                    };
                    break;
                default:
                    return;
            }
        } else {
            final InterfaceC1145050fnI interfaceC1145050fnI4 = this.LIZJ;
            requestActionExecutor = new InterfaceC1145030fnG(popupAction, interfaceC1145050fnI4) { // from class: X.0fnF
                public final PopupAction LIZ;
                public final InterfaceC1145050fnI LIZIZ;

                {
                    Intrinsics.checkNotNullParameter(popupAction, "action");
                    Intrinsics.checkNotNullParameter(interfaceC1145050fnI4, "popup");
                    this.LIZ = popupAction;
                    this.LIZIZ = interfaceC1145050fnI4;
                }

                @Override // X.InterfaceC1145030fnG
                public final void LIZ(Function1<? super String, Unit> onSuccess, Function1<? super String, Unit> onFailed) {
                    Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                    Intrinsics.checkNotNullParameter(onFailed, "onFailed");
                    if (this.LIZ.getType() == 10001) {
                        this.LIZIZ.dismiss(DismissReason.Callback);
                        onSuccess.invoke(this.LIZ.getSuccessAction());
                    }
                }
            };
        }
        requestActionExecutor.LIZ(new ALambdaS498S0200000_25(this, popupAction, 28), new ALambdaS498S0200000_25(this, popupAction, 29));
    }

    public PopupActionExecutor(Context context, List<PopupAction> list, InterfaceC1145050fnI popup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(popup, "popup");
        this.LIZ = context;
        this.LIZIZ = list;
        this.LIZJ = popup;
        this.LIZLLL = GoldBoosterDialogDowngradeImpl.LIZ();
    }
}
