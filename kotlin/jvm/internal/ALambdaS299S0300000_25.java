package kotlin.jvm.internal;

import X.AbstractBinderC1112620ewz;
import X.C016Y;
import X.C1010403qV;
import X.C1100580edZ;
import X.C1103020ehV;
import X.C1103550eiM;
import X.C1103580eiP;
import X.C1103610eiS;
import X.C1103650eiW;
import X.C1103890eiu;
import X.C1103920eix;
import X.C1107550eoo;
import X.C1110350etK;
import X.C1110930euG;
import X.C1111590evK;
import X.C1113650eye;
import X.C1126450fJI;
import X.C1127330fKi;
import X.C1129790fOg;
import X.C1130160fPH;
import X.C1132190fSY;
import X.C1132250fSe;
import X.C1132830fTa;
import X.C1132950fTm;
import X.C1132980fTp;
import X.C1132990fTq;
import X.C1133650fUu;
import X.C1136690fZo;
import X.C1137930fbo;
import X.C1143070fk6;
import X.C1143210fkK;
import X.C1690690tzM;
import X.C319980CZl;
import X.C779860Ubl;
import X.C853790XUo;
import X.C856600XcF;
import X.C963110b3q;
import X.InterfaceC1102410egW;
import X.InterfaceC1107450eoe;
import X.InterfaceC1110690ets;
import X.InterfaceC1113720eyl;
import X.InterfaceC1132230fSc;
import X.InterfaceC1133380fUT;
import Y.ACallableS412S0100000_25;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import cn.everphohto.template_base.process.clip.CutClipActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.ies.cutsame.cut_android.TemplateSource;
import com.bytedance.ies.cutsameconsumer.templatemodel.CanvasConfig;
import com.bytedance.ies.cutsameconsumer.templatemodel.TemplateModel;
import com.bytedance.ies.cutsameconsumer.templatemodel.TextSegment;
import com.bytedance.ies.cutsameconsumer.templatemodel.VideoSegment;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.callback.IExecuteCallback;
import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ecom.pigeon.base.utils.PigeonUtils;
import com.ss.android.ecom.pigeon.conv.channel.IGlobalPigeonMessageObserver;
import com.ss.android.ecom.pigeon.conv.init.IMProxyBridgeImpl;
import com.ss.android.ecom.pigeon.depend.http.dto.PigeonHttpResponse;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyHttpCallback;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dylite_assistant.DyliteAssistantServiceDowngradeImpl;
import com.ss.android.ugc.aweme.dylite_assistant.trigger.DyliteAssistantPopViewTask;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.goldbooster.api.IncentiveFeedPopupManager;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.normalize.NormalizedExtendData;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskCacheImpl;
import com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskExecutor;
import com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskHelper;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.coin.manager.BaseCoinManager;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import com.ss.android.ugc.cut_ui_impl.core.TemplateService;
import com.ss.android.ugc.cut_ui_impl.process.clip.view.CenterMaskView;
import com.ss.android.ugc.pendant.atom.impl.task.PendantTaskTrigger;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceViewBlock;
import com.ss.android.ugc.pendant_base.normalize.component.NormalizedExtendComponent;
import com.ss.android.ugc.pendant_base.normalize.component.NormalizedPendantAdapter;
import com.ss.android.ugc.pendant_base.watch_video_task.WatchVideoTaskComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public class ALambdaS299S0300000_25 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS299S0300000_25(C1110350etK c1110350etK, C1110930euG c1110930euG, InterfaceC1110690ets interfaceC1110690ets, int i) {
        super(0);
        this.$t = i;
        this.l2 = c1110350etK;
        this.l0 = c1110930euG;
        this.l1 = interfaceC1110690ets;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS299S0300000_25(C1132250fSe c1132250fSe, C1132190fSY c1132190fSY, C1133650fUu c1133650fUu, int i) {
        super(0);
        this.$t = i;
        this.l2 = c1132250fSe;
        this.l0 = c1132190fSY;
        this.l1 = c1133650fUu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS299S0300000_25(CutClipActivity cutClipActivity, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, int i) {
        super(0);
        this.$t = i;
        this.l2 = cutClipActivity;
        this.l0 = booleanRef;
        this.l1 = booleanRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS299S0300000_25(IMProxyHttpCallback iMProxyHttpCallback, IMProxyBridgeImpl iMProxyBridgeImpl, PigeonHttpResponse pigeonHttpResponse, int i) {
        super(0);
        this.$t = i;
        this.l0 = iMProxyHttpCallback;
        this.l2 = iMProxyBridgeImpl;
        this.l1 = pigeonHttpResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS299S0300000_25(ActivityPopupTask activityPopupTask, C1143210fkK c1143210fkK, C856600XcF c856600XcF, int i) {
        super(0);
        this.$t = i;
        this.l2 = activityPopupTask;
        this.l0 = c1143210fkK;
        this.l1 = c856600XcF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS299S0300000_25(ActivityPopupTask activityPopupTask, Activity activity, DialogInterface dialogInterface, int i) {
        super(0);
        this.$t = i;
        this.l2 = activityPopupTask;
        this.l1 = activity;
        this.l0 = dialogInterface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS299S0300000_25(ActivityPopupTask activityPopupTask, DialogInterface dialogInterface, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l2 = activityPopupTask;
        this.l0 = dialogInterface;
        this.l1 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS299S0300000_25(BaseCoinManager baseCoinManager, C1107550eoo c1107550eoo, CoinPendantView coinPendantView, int i) {
        super(0);
        this.$t = i;
        this.l2 = baseCoinManager;
        this.l0 = c1107550eoo;
        this.l1 = coinPendantView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS299S0300000_25(PendantTaskTrigger pendantTaskTrigger, PendantTaskTrigger pendantTaskTrigger2, ITask iTask, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = pendantTaskTrigger;
        this.l1 = pendantTaskTrigger2;
        this.l0 = iTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS299S0300000_25(NormalizedExtendComponent normalizedExtendComponent, NormalizedExtendData normalizedExtendData, InterfaceC1133380fUT interfaceC1133380fUT, int i) {
        super(0);
        this.$t = i;
        this.l2 = normalizedExtendComponent;
        this.l0 = normalizedExtendData;
        this.l1 = interfaceC1133380fUT;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS299S0300000_25 aLambdaS299S0300000_25) {
        ((C1132250fSe) aLambdaS299S0300000_25.l2).LLLLLL(((C1133650fUu) aLambdaS299S0300000_25.l1).LJIJI(), (C1132190fSY) aLambdaS299S0300000_25.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS299S0300000_25 aLambdaS299S0300000_25) {
        InterfaceC1132230fSc interfaceC1132230fSc = ((WatchVideoTaskComponent) aLambdaS299S0300000_25.l2).f;
        if (interfaceC1132230fSc != null) {
            NormalizedExtendData normalizedExtendData = (NormalizedExtendData) aLambdaS299S0300000_25.l0;
            final Function0 function0 = (Function0) aLambdaS299S0300000_25.l1;
            interfaceC1132230fSc.LLLLZ(normalizedExtendData, new C1126450fJI() { // from class: X.0fWl
                public final C1135010fX6 LIZ = new InterfaceC1133320fUN() { // from class: X.0fX6
                    @Override // X.InterfaceC1133320fUN
                    public final void LJFF(int i) {
                    }

                    @Override // X.InterfaceC1133320fUN
                    public final void onFailed() {
                        ALog.i("WatchVideoTaskComponent", "showNormalExtend onFailed");
                    }

                    @Override // X.InterfaceC1133320fUN
                    public final void LIZIZ(boolean z) {
                        ALog.i("WatchVideoTaskComponent", "showNormalExtend onAnimationStart");
                    }

                    @Override // X.InterfaceC1133320fUN
                    public final void LIZJ(boolean z) {
                        ALog.i("WatchVideoTaskComponent", "showNormalExtend onAnimationEnd");
                        Keva keva = C1135400fXj.LIZ;
                        String curUserId = AccountProxyService.userService().getCurUserId();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("last_show_time_");
                        sb.append(curUserId);
                        C1135400fXj.LIZ.storeLong(StringBuilderCache.release(sb), C1114080ezL.LIZ());
                    }
                };

                @Override // X.C1126450fJI, X.InterfaceC1133380fUT
                public final InterfaceC1133320fUN LJ() {
                    return this.LIZ;
                }

                @Override // X.C1126450fJI, X.InterfaceC1133320fUN
                public final void onFailed() {
                    ALog.i("WatchVideoTaskComponent", "showNormal onFailed");
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }

                @Override // X.C1126450fJI, X.InterfaceC1133320fUN
                public final void LIZIZ(boolean z) {
                    ALog.i("WatchVideoTaskComponent", "showNormal onAnimationStart");
                }

                @Override // X.C1126450fJI, X.InterfaceC1133320fUN
                public final void LIZJ(boolean z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("showNormal onAnimationEnd: ");
                    sb.append(z);
                    ALog.i("WatchVideoTaskComponent", StringBuilderCache.release(sb));
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(ALambdaS299S0300000_25 aLambdaS299S0300000_25) {
        return new C1111590evK((C1110350etK) aLambdaS299S0300000_25.l2, (C1110930euG) aLambdaS299S0300000_25.l0, (InterfaceC1110690ets) aLambdaS299S0300000_25.l1);
    }

    public static final Object invoke$3(ALambdaS299S0300000_25 aLambdaS299S0300000_25) {
        return new C1111590evK((C1110350etK) aLambdaS299S0300000_25.l2, (C1110930euG) aLambdaS299S0300000_25.l0, (InterfaceC1110690ets) aLambdaS299S0300000_25.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS299S0300000_25 aLambdaS299S0300000_25) {
        ((ActivityPopupTask) aLambdaS299S0300000_25.l2).LJFF((DialogInterface) aLambdaS299S0300000_25.l0, true, (Activity) aLambdaS299S0300000_25.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS299S0300000_25 aLambdaS299S0300000_25) {
        TimonTransmit.android_view_View_removeCallbacks(((CutClipActivity) aLambdaS299S0300000_25.l2)._$_findCachedViewById(R.id.dv8), ((CutClipActivity) aLambdaS299S0300000_25.l2).p);
        ((CenterMaskView) ((CutClipActivity) aLambdaS299S0300000_25.l2)._$_findCachedViewById(R.id.dv8)).LIZIZ();
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS299S0300000_25.l0;
        CutClipActivity cutClipActivity = (CutClipActivity) aLambdaS299S0300000_25.l2;
        booleanRef.element = cutClipActivity.j;
        ((Ref.BooleanRef) aLambdaS299S0300000_25.l1).element = false;
        cutClipActivity.X3();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS299S0300000_25 aLambdaS299S0300000_25) {
        C1130160fPH c1130160fPH = ((EnhanceViewBlock) aLambdaS299S0300000_25.l2).k;
        if (c1130160fPH != null) {
            C1129790fOg c1129790fOg = new C1129790fOg(false, false, null, null, null, null, 255);
            final LottieAnimationView lottieAnimationView = (LottieAnimationView) aLambdaS299S0300000_25.l0;
            final View view = (View) aLambdaS299S0300000_25.l1;
            c1130160fPH.LIZ(c1129790fOg, new AnimatorListenerAdapter() { // from class: X.03fM
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view2 = view;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    lottieAnimationView.setVisibility(8);
                }
            });
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS299S0300000_25 aLambdaS299S0300000_25) {
        C1132950fTm c1132950fTmLJI;
        C1132980fTp c1132980fTpLIZJ = ((C1132990fTq) aLambdaS299S0300000_25.l1).LIZJ();
        if (c1132980fTpLIZJ != null && (c1132950fTmLJI = c1132980fTpLIZJ.LJI()) != null) {
            c1132950fTmLJI.LJIIIZ();
        }
        final NormalizedPendantAdapter normalizedPendantAdapter = (NormalizedPendantAdapter) aLambdaS299S0300000_25.l2;
        final C1132990fTq c1132990fTq = (C1132990fTq) aLambdaS299S0300000_25.l1;
        final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS299S0300000_25.l0;
        InterfaceC1133380fUT interfaceC1133380fUT = new InterfaceC1133380fUT() { // from class: X.0fU8
            @Override // X.InterfaceC1133320fUN
            public final void LIZIZ(boolean z) {
            }

            @Override // X.InterfaceC1133380fUT
            public final InterfaceC1133320fUN LIZLLL() {
                return null;
            }

            @Override // X.InterfaceC1133380fUT
            public final InterfaceC1133320fUN LJ() {
                return null;
            }

            @Override // X.InterfaceC1133320fUN
            public final void LJFF(int i) {
            }

            @Override // X.InterfaceC1133320fUN
            public final void onFailed() {
                normalizedPendantAdapter.b(c1132990fTq, objectRef.element);
                normalizedPendantAdapter.LLZZZIL(c1132990fTq, null);
            }

            @Override // X.InterfaceC1133320fUN
            public final void LIZJ(boolean z) {
                normalizedPendantAdapter.b(c1132990fTq, objectRef.element);
                normalizedPendantAdapter.LLZZZIL(c1132990fTq, null);
            }
        };
        normalizedPendantAdapter.getClass();
        NormalizedExtendData normalizedExtendDataLIZIZ = C1132830fTa.LIZIZ(c1132990fTq, null, true);
        if (normalizedExtendDataLIZIZ != null) {
            normalizedPendantAdapter.LLLLZLL(normalizedExtendDataLIZIZ, interfaceC1133380fUT);
        } else {
            interfaceC1133380fUT.onFailed();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS299S0300000_25 aLambdaS299S0300000_25) {
        String str;
        String str2 = null;
        NormalizedExtendData normalizedExtendDataLJI = C1132830fTa.LJI((C1132990fTq) aLambdaS299S0300000_25.l1, null, true);
        WatchVideoTaskComponent watchVideoTaskComponent = (WatchVideoTaskComponent) aLambdaS299S0300000_25.l2;
        InterfaceC1132230fSc interfaceC1132230fSc = watchVideoTaskComponent.f;
        if (interfaceC1132230fSc != null) {
            C1127330fKi c1127330fKi = watchVideoTaskComponent.e;
            if (c1127330fKi != null) {
                str = c1127330fKi.LIZIZ;
            } else {
                str = null;
            }
            interfaceC1132230fSc.LJIJI(str);
        }
        InterfaceC1132230fSc interfaceC1132230fSc2 = ((WatchVideoTaskComponent) aLambdaS299S0300000_25.l2).f;
        if (interfaceC1132230fSc2 != null) {
            if (normalizedExtendDataLJI != null) {
                str2 = normalizedExtendDataLJI.LIZIZ;
            }
            final Function0 function0 = (Function0) aLambdaS299S0300000_25.l0;
            interfaceC1132230fSc2.LLI(str2, new C1010403qV() { // from class: X.0fWw
                @Override // X.C1010403qV, X.InterfaceC1133320fUN
                public final void onFailed() {
                    ALog.i("WatchVideoTaskComponent", "hideExtend onFailed");
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }

                @Override // X.C1010403qV, X.InterfaceC1133320fUN
                public final void LIZJ(boolean z) {
                    ALog.i("WatchVideoTaskComponent", "hideExtend onFailed");
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS299S0300000_25 aLambdaS299S0300000_25) {
        IMProxyHttpCallback iMProxyHttpCallback = (IMProxyHttpCallback) aLambdaS299S0300000_25.l0;
        IMProxyBridgeImpl iMProxyBridgeImpl = (IMProxyBridgeImpl) aLambdaS299S0300000_25.l2;
        byte[] body = ((PigeonHttpResponse) aLambdaS299S0300000_25.l1).getBody();
        if (body == null) {
            body = new byte[0];
        }
        iMProxyHttpCallback.onResponse(iMProxyBridgeImpl.LIZ.createHttpResponseBuilder().code(CameraPositionSearchWaitTime.DEFAULT).msg("").data(body).build(), "", "", CameraPositionSearchWaitTime.DEFAULT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS299S0300000_25 aLambdaS299S0300000_25) {
        IMessageModel iMessageModelMapMessage = ((C1100580edZ) aLambdaS299S0300000_25.l2).LIZ.mapMessage((IMProxyMessage) aLambdaS299S0300000_25.l0);
        Iterator it = ((C1100580edZ) aLambdaS299S0300000_25.l2).LIZIZ.iterator();
        while (it.hasNext()) {
            IGlobalPigeonMessageObserver iGlobalPigeonMessageObserver = (IGlobalPigeonMessageObserver) it.next();
            PigeonUtils pigeonUtils = PigeonUtils.INSTANCE;
            Map map = (Map) aLambdaS299S0300000_25.l1;
            pigeonUtils.getClass();
            iGlobalPigeonMessageObserver.onUpdateMessage(iMessageModelMapMessage, PigeonUtils.LIZIZ(iMessageModelMapMessage, map));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS299S0300000_25 aLambdaS299S0300000_25) {
        BaseCoinManager baseCoinManager = (BaseCoinManager) aLambdaS299S0300000_25.l2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C1107550eoo) aLambdaS299S0300000_25.l0).LJ());
        sb.append(';');
        sb.append(((C1107550eoo) aLambdaS299S0300000_25.l0).LIZJ());
        baseCoinManager.onShowBubbleEvent(StringBuilderCache.release(sb));
        InterfaceC1107450eoe interfaceC1107450eoe = ((BaseCoinManager) aLambdaS299S0300000_25.l2).q;
        if (interfaceC1107450eoe != null) {
            interfaceC1107450eoe.LIZJ(((C1107550eoo) aLambdaS299S0300000_25.l0).LIZIZ() * 1000, new ALambdaS832S0100000_1((CoinPendantView) aLambdaS299S0300000_25.l1, 530));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$16(kotlin.jvm.internal.ALambdaS299S0300000_25 r9) {
        /*
            java.lang.Object r1 = r9.l2
            com.ss.android.ugc.pendant_base.normalize.component.NormalizedExtendComponent r1 = (com.ss.android.ugc.pendant_base.normalize.component.NormalizedExtendComponent) r1
            boolean r0 = r1.b
            if (r0 == 0) goto L70
            r8 = 0
            X.0fPj r0 = r1.LLLLL(r8)
            r7 = 0
            r3 = 1
            if (r0 != 0) goto L73
            java.lang.Object r0 = r9.l2
            com.ss.android.ugc.pendant_base.normalize.component.NormalizedExtendComponent r0 = (com.ss.android.ugc.pendant_base.normalize.component.NormalizedExtendComponent) r0
            java.util.List r0 = r0.LLLLLIL()
            if (r0 == 0) goto L73
            java.util.Iterator r2 = r0.iterator()
        L1f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L73
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0fUY r0 = (X.C1133430fUY) r0
            X.0fXG r0 = r0.c
            if (r0 == 0) goto L1f
            android.view.ViewGroup r0 = r0.b
            if (r0 == 0) goto L1f
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L1f
            if (r1 == 0) goto L73
            r6 = 0
        L3d:
            java.lang.Object r0 = r9.l2
            com.ss.android.ugc.pendant_base.normalize.component.NormalizedExtendComponent r0 = (com.ss.android.ugc.pendant_base.normalize.component.NormalizedExtendComponent) r0
            X.0fPj r5 = r0.LLLLL(r3)
            X.0fUY r5 = (X.C1133430fUY) r5
            if (r5 == 0) goto L70
            java.lang.Object r4 = r9.l0
            com.ss.android.ugc.aweme.normalize.NormalizedExtendData r4 = (com.ss.android.ugc.aweme.normalize.NormalizedExtendData) r4
            java.lang.Object r1 = r9.l2
            com.ss.android.ugc.pendant_base.normalize.component.NormalizedExtendComponent r1 = (com.ss.android.ugc.pendant_base.normalize.component.NormalizedExtendComponent) r1
            int r3 = r1.h
            X.0fUZ r2 = new X.0fUZ
            java.lang.Object r0 = r9.l1
            X.0fUT r0 = (X.InterfaceC1133380fUT) r0
            r2.<init>()
            X.0fXG r1 = r5.c
            if (r1 == 0) goto L70
            r0 = 8388611(0x800003, float:1.1754948E-38)
            if (r3 == r0) goto L68
            r0 = 3
            if (r3 != r0) goto L69
        L68:
            r8 = 1
        L69:
            if (r4 == 0) goto L6d
            X.0fU4 r7 = r4.LIZ
        L6d:
            r1.LJ(r6, r8, r7, r2)
        L70:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L73:
            r6 = 1
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS299S0300000_25.invoke$16(kotlin.jvm.internal.ALambdaS299S0300000_25):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS299S0300000_25 aLambdaS299S0300000_25) {
        ALog.i("DyliteAssistantPopViewTask", "onShow is called.");
        ((C856600XcF) aLambdaS299S0300000_25.l1).LJ();
        ((IGoldBoosterService) ((DyliteAssistantPopViewTask) aLambdaS299S0300000_25.l2).b.getValue()).eraseLuckyBagBottomStyle();
        C853790XUo.LIZIZ("DyliteAssistantPopViewTask", true);
        DyliteAssistantServiceDowngradeImpl.LIZ().storeTipsShowCounts();
        C1136690fZo assistantModel = (C1136690fZo) aLambdaS299S0300000_25.l0;
        Intrinsics.checkNotNullParameter(assistantModel, "assistantModel");
        if (C016Y.LIZ()) {
            Task.callInBackground(new ACallableS412S0100000_25(assistantModel, 47));
        }
        C1137930fbo.LIZJ(true, null, (C1136690fZo) aLambdaS299S0300000_25.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$8(kotlin.jvm.internal.ALambdaS299S0300000_25 r7) {
        /*
            java.lang.Object r5 = r7.l2
            com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask r5 = (com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask) r5
            java.lang.Object r2 = r7.l1
            android.app.Activity r2 = (android.app.Activity) r2
            kotlin.jvm.internal.ALambdaS299S0300000_25 r6 = new kotlin.jvm.internal.ALambdaS299S0300000_25
            java.lang.Object r1 = r7.l0
            android.content.DialogInterface r1 = (android.content.DialogInterface) r1
            r0 = 7
            r6.<init>(r5, r1, r2, r0)
            r5.getClass()
            if (r2 == 0) goto L34
            com.bytedance.ies.ugc.appcontext.AppMonitor r3 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r0 = r3.getCurrentActivity()
            if (r0 == 0) goto L34
            android.app.Activity r0 = r3.getCurrentActivity()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L34
            X.0fkK r0 = r5.c
            r1 = 1
            if (r0 == 0) goto L3a
            boolean r0 = r0.LIZ()
            if (r0 != 0) goto L3a
        L34:
            r6.invoke()
        L37:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3a:
            android.app.Activity r0 = r3.getCurrentActivity()
            if (r0 == 0) goto L47
            boolean r0 = r0.isTaskRoot()
            if (r0 != r1) goto L47
            goto L34
        L47:
            io.reactivex.disposables.Disposable r0 = r5.k
            if (r0 == 0) goto L4e
            r0.dispose()
        L4e:
            io.reactivex.Observable r1 = r3.getActivityResumedOb()
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r4 = r1.observeOn(r0)
            kotlin.jvm.internal.ALambdaS248S0300000_25 r1 = new kotlin.jvm.internal.ALambdaS248S0300000_25
            r0 = 5
            r1.<init>(r2, r6, r5, r0)
            Y.AConsumerS112S0100000_25 r3 = new Y.AConsumerS112S0100000_25
            r0 = 66
            r3.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS498S0200000_25 r2 = new kotlin.jvm.internal.ALambdaS498S0200000_25
            r0 = 27
            r2.<init>(r6, r5, r0)
            Y.AConsumerS112S0100000_25 r1 = new Y.AConsumerS112S0100000_25
            r0 = 66
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r4.subscribe(r3, r1)
            r5.k = r0
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS299S0300000_25.invoke$8(kotlin.jvm.internal.ALambdaS299S0300000_25):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS299S0300000_25 aLambdaS299S0300000_25) {
        CutClipActivity cutClipActivity = (CutClipActivity) aLambdaS299S0300000_25.l2;
        AbstractBinderC1112620ewz abstractBinderC1112620ewz = cutClipActivity.f5114m;
        if (abstractBinderC1112620ewz != null) {
            abstractBinderC1112620ewz.report(1019, String.valueOf(cutClipActivity.n), null, null, null, null, null);
        }
        TimonTransmit.android_view_View_postDelayed(((CutClipActivity) aLambdaS299S0300000_25.l2)._$_findCachedViewById(R.id.dv8), ((CutClipActivity) aLambdaS299S0300000_25.l2).p, PageSessionHandleDelay.DEFAULT);
        if (((Ref.BooleanRef) aLambdaS299S0300000_25.l0).element) {
            if (((Ref.BooleanRef) aLambdaS299S0300000_25.l1).element) {
                ((CutClipActivity) aLambdaS299S0300000_25.l2).LIZLLL();
            } else {
                AbstractBinderC1112620ewz abstractBinderC1112620ewz2 = ((CutClipActivity) aLambdaS299S0300000_25.l2).f5114m;
                if (abstractBinderC1112620ewz2 != null) {
                    abstractBinderC1112620ewz2.report(1023, null, null, null, null, null, null);
                }
                ((CutClipActivity) aLambdaS299S0300000_25.l2).X3();
            }
        } else if (((Ref.BooleanRef) aLambdaS299S0300000_25.l1).element) {
            ((CutClipActivity) aLambdaS299S0300000_25.l2).X3();
        } else {
            AbstractBinderC1112620ewz abstractBinderC1112620ewz3 = ((CutClipActivity) aLambdaS299S0300000_25.l2).f5114m;
            if (abstractBinderC1112620ewz3 != null) {
                abstractBinderC1112620ewz3.report(1024, null, null, null, null, null, null);
            }
            ((CutClipActivity) aLambdaS299S0300000_25.l2).LIZLLL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS299S0300000_25 aLambdaS299S0300000_25) {
        String str;
        C1103580eiP c1103580eiP;
        String strLJFF;
        C1103920eix c1103920eix;
        C1103580eiP c1103580eiP2;
        C1103550eiM c1103550eiM;
        Integer numLJIIIZ;
        ALog.i("VideoTaskExecutor", "resume task");
        if (VideoTaskExecutor.LJII == null) {
            VideoTaskExecutor.LJII = (IExecuteCallback) aLambdaS299S0300000_25.l1;
        }
        Gson gson = C1103610eiS.LIZ;
        C1103650eiW c1103650eiWLIZIZ = C1103610eiS.LIZIZ((ActionTaskModel) aLambdaS299S0300000_25.l0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resume task:uid:");
        if (c1103650eiWLIZIZ != null) {
            str = c1103650eiWLIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        ALog.i("VideoTaskExecutor", StringBuilderCache.release(sb));
        if (c1103650eiWLIZIZ != null && (c1103580eiP2 = c1103650eiWLIZIZ.LIZ) != null && (c1103550eiM = c1103580eiP2.LIZJ) != null && (numLJIIIZ = c1103550eiM.LJIIIZ()) != null && numLJIIIZ.intValue() == 0) {
            ALog.i("VideoTaskExecutor", "resume task not need cache");
            IExecuteCallback iExecuteCallback = VideoTaskExecutor.LJII;
            if (iExecuteCallback != null) {
                iExecuteCallback.onOpenResult((ActionTaskModel) aLambdaS299S0300000_25.l0, false, VideoTaskExecutor.LJFF, true);
            }
        } else {
            VideoTaskCacheImpl videoTaskCacheImpl = VideoTaskCacheImpl.LIZ;
            ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25((ActionTaskModel) aLambdaS299S0300000_25.l0, 341);
            videoTaskCacheImpl.getClass();
            if (VideoTaskCacheImpl.LJFF(c1103650eiWLIZIZ, aLambdaS856S0100000_25)) {
                ALog.i("VideoTaskExecutor", "resume task success");
                ((VideoTaskExecutor) aLambdaS299S0300000_25.l2).LIZIZ = (ActionTaskModel) aLambdaS299S0300000_25.l0;
                if (c1103650eiWLIZIZ != null) {
                    c1103580eiP = c1103650eiWLIZIZ.LIZ;
                } else {
                    c1103580eiP = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("task origin：");
                if (c1103580eiP != null && (c1103920eix = c1103580eiP.LIZIZ) != null) {
                    strLJFF = c1103920eix.LJFF();
                } else {
                    strLJFF = null;
                }
                sb2.append(strLJFF);
                ALog.i("VideoTaskExecutor", StringBuilderCache.release(sb2));
                if (c1103580eiP != null) {
                    c1103580eiP.LIZIZ(ITask.State.INIT);
                }
                C1103890eiu.LJI(C1103890eiu.LIZLLL(c1103580eiP));
                new VideoTaskHelper().LIZJ(c1103580eiP);
                if (c1103580eiP != null) {
                    ((VideoTaskExecutor) aLambdaS299S0300000_25.l2).LIZ((ActionTaskModel) aLambdaS299S0300000_25.l0, c1103580eiP);
                }
                IExecuteCallback iExecuteCallback2 = VideoTaskExecutor.LJII;
                if (iExecuteCallback2 != null) {
                    iExecuteCallback2.onOpenResult((ActionTaskModel) aLambdaS299S0300000_25.l0, true, null, true);
                }
            } else {
                IExecuteCallback iExecuteCallback3 = VideoTaskExecutor.LJII;
                if (iExecuteCallback3 != null) {
                    iExecuteCallback3.onOpenResult((ActionTaskModel) aLambdaS299S0300000_25.l0, false, VideoTaskExecutor.LJFF, false);
                }
                ALog.i("VideoTaskExecutor", "resume task fail");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS299S0300000_25 aLambdaS299S0300000_25) {
        String strLIZIZ;
        int widthNative;
        CanvasConfig canvasConfigLIZ;
        CanvasConfig canvasConfigLIZ2;
        CanvasConfig canvasConfigLIZ3;
        TemplateSource templateSource = ((TemplateService.TemplateSourceBinder) aLambdaS299S0300000_25.l1).e;
        if (templateSource != null) {
            TemplateService.TemplateSourceBinder.StickyPrepareListener stickyPrepareListener = (TemplateService.TemplateSourceBinder.StickyPrepareListener) aLambdaS299S0300000_25.l2;
            TemplateModel templateModel = (TemplateModel) aLambdaS299S0300000_25.l0;
            TemplateService.TemplateSourceStatus templateSourceStatus = TemplateService.TemplateSourceStatus.PRE_SUCCESS;
            stickyPrepareListener.getClass();
            Intrinsics.checkNotNullParameter(templateSourceStatus, "<set-?>");
            stickyPrepareListener.LJIIIIZZ = templateSourceStatus;
            List<VideoSegment> videoSegment = templateSource.LLJJIJIIJIL();
            Intrinsics.checkNotNullExpressionValue(videoSegment, "videoSegment");
            ArrayList<MediaItem> arrayListLIZLLL = C1113650eye.LIZLLL(videoSegment);
            stickyPrepareListener.LIZ = arrayListLIZLLL;
            List<TextSegment> textSegments = templateSource.LLJJIJI();
            Intrinsics.checkNotNullExpressionValue(textSegments, "textSegments");
            ArrayList<TextItem> arrayListLIZJ = C1113650eye.LIZJ(textSegments);
            stickyPrepareListener.LIZIZ = arrayListLIZJ;
            if (templateModel == null || (canvasConfigLIZ3 = templateModel.LIZ()) == null || (strLIZIZ = canvasConfigLIZ3.LIZIZ()) == null) {
                strLIZIZ = "";
            }
            stickyPrepareListener.LJ = strLIZIZ;
            int heightNative = 0;
            if (templateModel != null && (canvasConfigLIZ2 = templateModel.LIZ()) != null) {
                canvasConfigLIZ2.LIZ();
                widthNative = (int) CanvasConfig.getWidthNative(canvasConfigLIZ2.LIZ);
            } else {
                widthNative = 0;
            }
            stickyPrepareListener.LJFF = widthNative;
            if (templateModel != null && (canvasConfigLIZ = templateModel.LIZ()) != null) {
                canvasConfigLIZ.LIZ();
                heightNative = (int) CanvasConfig.getHeightNative(canvasConfigLIZ.LIZ);
            }
            stickyPrepareListener.LJI = heightNative;
            Iterator it = ((ArrayList) stickyPrepareListener.LJII).iterator();
            while (it.hasNext()) {
                InterfaceC1113720eyl interfaceC1113720eyl = (InterfaceC1113720eyl) it.next();
                interfaceC1113720eyl.LLILLL(arrayListLIZLLL, arrayListLIZJ);
                interfaceC1113720eyl.LLJILJILJ(widthNative, heightNative);
                interfaceC1113720eyl.LJLIIIL(widthNative, heightNative, strLIZIZ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS299S0300000_25 aLambdaS299S0300000_25) throws JSONException {
        String key;
        Double dValueOf;
        PopupStruct popupStructLJIIIZ;
        C779860Ubl.LIZ("gold_popup_v2", "onShowed");
        ActivityPopupTask activityPopupTask = (ActivityPopupTask) aLambdaS299S0300000_25.l2;
        activityPopupTask.g.mobShowSuccessEvent(activityPopupTask.h, Integer.valueOf(activityPopupTask.i ? 1 : 0), ((ActivityPopupTask) aLambdaS299S0300000_25.l2).j);
        ((ActivityPopupTask) aLambdaS299S0300000_25.l2).getClass();
        String reportPopUrl = null;
        if (Intrinsics.areEqual(C1143070fk6.LIZJ, "feed_ecommerce_video_or_live")) {
            C1143210fkK c1143210fkK = C1143070fk6.LIZIZ;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("phase", "show");
            if (c1143210fkK != null && (popupStructLJIIIZ = c1143210fkK.LJIIIZ()) != null) {
                key = popupStructLJIIIZ.getKey();
            } else {
                key = null;
            }
            jSONObject.put("pop_key", key);
            if (c1143210fkK != null) {
                dValueOf = Double.valueOf(c1143210fkK.LJII());
            } else {
                dValueOf = null;
            }
            jSONObject.put("pop_delay", dValueOf);
            jSONObject.put("enter_from", C1143070fk6.LIZJ);
            jSONObject.put("ec_type", "");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dynamic_popup_monitor", jSONObject, "com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask", "com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask", "sendPopupSuccessEvent", "()V", "0");
        }
        ActivityPopupTask activityPopupTask2 = (ActivityPopupTask) aLambdaS299S0300000_25.l2;
        PopupStruct popupStructLJIIIZ2 = ((C1143210fkK) aLambdaS299S0300000_25.l0).LJIIIZ();
        activityPopupTask2.getClass();
        ActivityPopupTask.LJIIL(null, popupStructLJIIIZ2);
        if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
        }
        C963110b3q c963110b3q = IncentiveFeedPopupManager.LIZ;
        PopupStruct popupStructLJIIIZ3 = ((C1143210fkK) aLambdaS299S0300000_25.l0).LJIIIZ();
        if (popupStructLJIIIZ3 != null) {
            reportPopUrl = popupStructLJIIIZ3.getReportPopUrl();
        }
        IncentiveFeedPopupManager.LJFF(reportPopUrl);
        ((C856600XcF) aLambdaS299S0300000_25.l1).LJ();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS299S0300000_25 aLambdaS299S0300000_25) {
        boolean zBooleanValue;
        boolean zOperateRule;
        InterfaceC1102410egW interfaceC1102410egW;
        C1103550eiM c1103550eiMLIZLLL;
        C319980CZl c319980CZlLJIIL;
        Function0<Boolean> function0LIZJ;
        boolean zBooleanValue2;
        ArrayList<C1103020ehV> arrayList = ((PendantTaskTrigger) aLambdaS299S0300000_25.l2).getMBoundTask().get((ITask) aLambdaS299S0300000_25.l1);
        if (arrayList != null) {
            PendantTaskTrigger pendantTaskTrigger = (PendantTaskTrigger) aLambdaS299S0300000_25.l2;
            ITask iTask = (ITask) aLambdaS299S0300000_25.l1;
            Function1 function1 = (Function1) aLambdaS299S0300000_25.l0;
            boolean defaultRuleValue = pendantTaskTrigger.getDefaultRuleValue();
            StringBuilder sb = new StringBuilder();
            Iterator<C1103020ehV> it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (true) {
                zBooleanValue = false;
                if (!it.hasNext()) {
                    break;
                }
                C1103020ehV next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C1103020ehV c1103020ehV = next;
                Boolean bool = (Boolean) c1103020ehV.LIZIZ.LIZ;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                }
                defaultRuleValue = pendantTaskTrigger.operateRule(defaultRuleValue, zBooleanValue);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(' ');
                sb2.append(c1103020ehV.LIZIZ);
                sb2.append(" -> ");
                sb2.append(c1103020ehV.LIZIZ.LIZ);
                sb2.append(" \n");
                sb.append(StringBuilderCache.release(sb2));
            }
            String tag = pendantTaskTrigger.getTAG();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("videomatch detail:");
            sb3.append((Object) sb);
            ALog.d(tag, StringBuilderCache.release(sb3));
            StringBuilder sb4 = new StringBuilder();
            ArrayList<C1103020ehV> arrayList2 = pendantTaskTrigger.getMOtherBoundTask().get(iTask);
            if (arrayList2 != null) {
                Iterator<C1103020ehV> it2 = arrayList2.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                zOperateRule = true;
                while (it2.hasNext()) {
                    C1103020ehV next2 = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                    C1103020ehV c1103020ehV2 = next2;
                    Boolean bool2 = (Boolean) c1103020ehV2.LIZIZ.LIZ;
                    if (bool2 != null) {
                        zBooleanValue2 = bool2.booleanValue();
                    } else {
                        zBooleanValue2 = false;
                    }
                    zOperateRule = pendantTaskTrigger.operateRule(zOperateRule, zBooleanValue2);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(' ');
                    sb5.append(c1103020ehV2.LIZIZ);
                    sb5.append(" -> ");
                    sb5.append(c1103020ehV2.LIZIZ.LIZ);
                    sb5.append(" \n");
                    sb4.append(StringBuilderCache.release(sb5));
                }
            } else {
                zOperateRule = false;
            }
            String tag2 = pendantTaskTrigger.getTAG();
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("mLastMatch ");
            sb6.append(pendantTaskTrigger.getMLastMatchRule());
            sb6.append("，otherMatch detail:");
            sb6.append((Object) sb4);
            ALog.d(tag2, StringBuilderCache.release(sb6));
            if (defaultRuleValue || (zOperateRule && (!(iTask instanceof InterfaceC1102410egW) || (interfaceC1102410egW = (InterfaceC1102410egW) iTask) == null || (c1103550eiMLIZLLL = interfaceC1102410egW.LIZLLL()) == null || (c319980CZlLJIIL = c1103550eiMLIZLLL.LJIIL()) == null || (function0LIZJ = c319980CZlLJIIL.LIZJ()) == null || function0LIZJ.invoke().booleanValue()))) {
                zBooleanValue = true;
            }
            if (!Intrinsics.areEqual(pendantTaskTrigger.getMLastMatchRule(), Boolean.valueOf(zBooleanValue))) {
                function1.invoke(Boolean.valueOf(zBooleanValue));
            }
            pendantTaskTrigger.setMLastMatchRule(Boolean.valueOf(zBooleanValue));
        } else {
            ((Function1) aLambdaS299S0300000_25.l0).invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS299S0300000_25(C1132990fTq c1132990fTq, C1132990fTq c1132990fTq2, NormalizedPendantAdapter normalizedPendantAdapter, Ref.ObjectRef<InterfaceC1133380fUT> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l1 = c1132990fTq;
        this.l2 = c1132990fTq2;
        this.l0 = normalizedPendantAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS299S0300000_25(C1132990fTq c1132990fTq, C1132990fTq c1132990fTq2, WatchVideoTaskComponent watchVideoTaskComponent, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = c1132990fTq;
        this.l2 = c1132990fTq2;
        this.l0 = watchVideoTaskComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS299S0300000_25(C856600XcF c856600XcF, DyliteAssistantPopViewTask dyliteAssistantPopViewTask, C1136690fZo c1136690fZo, int i) {
        super(0);
        this.$t = i;
        this.l1 = c856600XcF;
        this.l2 = dyliteAssistantPopViewTask;
        this.l0 = c1136690fZo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS299S0300000_25(TemplateService.TemplateSourceBinder templateSourceBinder, TemplateService.TemplateSourceBinder.StickyPrepareListener stickyPrepareListener, TemplateModel templateModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = templateSourceBinder;
        this.l2 = stickyPrepareListener;
        this.l0 = templateModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS299S0300000_25(IExecuteCallback iExecuteCallback, ActionTaskModel actionTaskModel, VideoTaskExecutor videoTaskExecutor, int i) {
        super(0);
        this.$t = i;
        this.l1 = iExecuteCallback;
        this.l0 = actionTaskModel;
        this.l2 = videoTaskExecutor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS299S0300000_25(EnhanceViewBlock enhanceViewBlock, LottieAnimationView lottieAnimationView, View view, int i) {
        super(0);
        this.$t = i;
        this.l2 = enhanceViewBlock;
        this.l0 = lottieAnimationView;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS299S0300000_25(C1100580edZ c1100580edZ, C1100580edZ<IMessageModel> c1100580edZ2, IMProxyMessage iMProxyMessage, Map<String, Map<String, String>> map) {
        super(0);
        this.$t = map;
        this.l2 = c1100580edZ;
        this.l0 = c1100580edZ2;
        this.l1 = iMProxyMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS299S0300000_25(WatchVideoTaskComponent watchVideoTaskComponent, WatchVideoTaskComponent watchVideoTaskComponent2, NormalizedExtendData normalizedExtendData, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = watchVideoTaskComponent;
        this.l0 = watchVideoTaskComponent2;
        this.l1 = normalizedExtendData;
    }
}
