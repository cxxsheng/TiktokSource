package kotlin.jvm.internal;

import X.AbstractC19830312ba;
import X.C0PLD;
import X.C1095850eVw;
import X.C11QV;
import X.C11TD;
import X.C11U6;
import X.C124V;
import X.C12Z0;
import X.C19542011Qx;
import X.C19545211Sd;
import X.C19597211f5;
import X.C19616211i9;
import X.C19619511ig;
import X.C19633411kv;
import X.C19672811rH;
import X.C19674411rX;
import X.C197412125n;
import X.C19758012Bz;
import X.C19817512Yw;
import X.C1EWE;
import X.C598702Fa;
import X.C598902Fc;
import X.C847040X4p;
import X.InterfaceC19817812Yz;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.GameOrientation;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel;
import com.bytedance.android.gamecp.business.comment.edit.help.CommentRouterHelper;
import com.bytedance.android.gamecp.business.compress.AirCompressOpt;
import com.bytedance.android.gamecp.business.download.GameCenterStrategy;
import com.bytedance.android.gamecp.business.gamedetail.page.root.GameDetailPreRequestTriggerFrom;
import com.bytedance.android.gamecp.business.gamedetail.page.root.GameDetailPreRequestUtil;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.service.depend.GameDownloadInfo;
import com.bytedance.android.gamecp.live_impl.GamePromoteRoomController;
import com.bytedance.android.livesdkapi.minigame.IPushStream;
import com.bytedance.android.livesdkapi.minigame.PushParams;
import com.bytedance.android.livesdkapi.minigame.RoomCreatedCallback;
import com.bytedance.android.livesdkapi.minigame.RoomParams;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.float_view.CloudGameDefaultFloatContainer;
import com.bytedance.gamecp.cloudgame_impl.float_view.FloatViewAdsorbState;
import com.bytedance.gamecp.cloudgame_impl.float_view.ICloudGameFloatLayout;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.model.LiveCloudGameState;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGDirectPlayCardProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContextProvider;
import com.bytedance.ies.sve_list.ListWidget;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.api.IActionCallback;
import com.bytedance.minigame.merge.app.minigame.live.api.IBdpLiveConst;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.abtest.bean.DownloadComplianceKeysButtonTextChange;
import com.ss.android.ugc.aweme.minigame.merge.bdp.service.live.LiveStreamProxyImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS158S0400000_39 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S0400000_39(C19619511ig c19619511ig, JSONObject jSONObject, GameDetailPreRequestTriggerFrom gameDetailPreRequestTriggerFrom, C19633411kv c19633411kv, int i) {
        super(0);
        this.$t = i;
        this.l2 = c19619511ig;
        this.l0 = jSONObject;
        this.l1 = gameDetailPreRequestTriggerFrom;
        this.l3 = c19633411kv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS158S0400000_39(Ref.ObjectRef objectRef, Ref.ObjectRef<AbstractC19830312ba> objectRef2, ToolbarMatchInterface toolbarMatchInterface, GamePromoteRoomController gamePromoteRoomController, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = objectRef;
        this.l1 = objectRef2;
        this.l3 = toolbarMatchInterface;
        this.l0 = gamePromoteRoomController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS158S0400000_39(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, Ref.ObjectRef<String> objectRef3, Ref.ObjectRef<String> objectRef4, Ref.ObjectRef<String> objectRef5) {
        super(0);
        this.$t = objectRef5;
        this.l0 = objectRef;
        this.l2 = objectRef2;
        this.l1 = objectRef3;
        this.l3 = objectRef4;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS158S0400000_39 aLambdaS158S0400000_39) {
        ((ListWidget) aLambdaS158S0400000_39.l3).getClass();
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS158S0400000_39 aLambdaS158S0400000_39) {
        return super/*com.bytedance.ies.sve_core.PureWidget*/.connectStore((C19674411rX) aLambdaS158S0400000_39.l2, (Function1) aLambdaS158S0400000_39.l0, (Function2) aLambdaS158S0400000_39.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS158S0400000_39 aLambdaS158S0400000_39) {
        ((Ref.ObjectRef) aLambdaS158S0400000_39.l0).element = "去汽水听完整版";
        ((Ref.ObjectRef) aLambdaS158S0400000_39.l2).element = "打开汽水听完整版";
        if (DownloadComplianceKeysButtonTextChange.LIZ()) {
            ((Ref.ObjectRef) aLambdaS158S0400000_39.l1).element = "下载听完整版";
            ((Ref.ObjectRef) aLambdaS158S0400000_39.l3).element = "下载听完整版";
        } else {
            ((Ref.ObjectRef) aLambdaS158S0400000_39.l1).element = "去听完整版";
            ((Ref.ObjectRef) aLambdaS158S0400000_39.l3).element = "去听完整版";
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS158S0400000_39 aLambdaS158S0400000_39) {
        int iIntValue;
        Activity activityLIZ = C0PLD.LIZ((Context) aLambdaS158S0400000_39.l1);
        C19616211i9 c19616211i9 = new C19616211i9();
        String str = null;
        if (!(activityLIZ instanceof Context)) {
            activityLIZ = null;
        }
        c19616211i9.LIZ = activityLIZ;
        GamePromoteCommentViewModel gamePromoteCommentViewModel = (GamePromoteCommentViewModel) aLambdaS158S0400000_39.l0;
        if (gamePromoteCommentViewModel != null) {
            str = gamePromoteCommentViewModel.h;
        }
        c19616211i9.LIZIZ = str;
        c19616211i9.LIZLLL = gamePromoteCommentViewModel;
        Integer numLIZJ = ((C19597211f5) aLambdaS158S0400000_39.l2).LIZJ();
        if (numLIZJ != null) {
            iIntValue = numLIZJ.intValue() * 10;
        } else {
            iIntValue = 0;
        }
        c19616211i9.LJ = iIntValue;
        c19616211i9.LJFF = "floating_window";
        CommentRouterHelper.LIZIZ(c19616211i9.LIZ(), new ALambdaS870S0100000_39((Function0) aLambdaS158S0400000_39.l3, (Function0<Unit>) 22));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS158S0400000_39 aLambdaS158S0400000_39) {
        ((C19545211Sd) aLambdaS158S0400000_39.l0).LJJZZIII = ((GameDownloadInfo) aLambdaS158S0400000_39.l1).getStatus();
        ProgressData progressDataLIZLLL = C11U6.LIZLLL(((GameDownloadInfo) aLambdaS158S0400000_39.l1).getCurrentBytes(), ((GameDownloadInfo) aLambdaS158S0400000_39.l1).getRealCurrentBytes(), ((GameDownloadInfo) aLambdaS158S0400000_39.l1).getTotalBytes(), (C19545211Sd) aLambdaS158S0400000_39.l0, ((GameDownloadInfo) aLambdaS158S0400000_39.l1).getExtra());
        C19542011Qx c19542011Qx = ((C19545211Sd) aLambdaS158S0400000_39.l0).LJLJJLL;
        c19542011Qx.LIZLLL = 0L;
        c19542011Qx.LJ = 0L;
        c19542011Qx.LJIIJ = progressDataLIZLLL;
        ((C11QV) aLambdaS158S0400000_39.l2).LJJLIIIIJ(progressDataLIZLLL);
        if (!C11TD.LJ(((GameDownloadInfo) aLambdaS158S0400000_39.l1).getExtra())) {
            ExecutorService executorService = (ExecutorService) ((GameCenterStrategy) aLambdaS158S0400000_39.l3).LIZIZ.getValue();
            final C19545211Sd c19545211Sd = (C19545211Sd) aLambdaS158S0400000_39.l0;
            executorService.submit(new Runnable() { // from class: X.11Qc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Lazy lazy = AirCompressOpt.LIZ;
                    AirCompressOpt.LIZIZ(c19545211Sd.LJLJJLL.LIZ, 2);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS158S0400000_39 aLambdaS158S0400000_39) {
        Object obj = ((Ref.ObjectRef) aLambdaS158S0400000_39.l2).element;
        if (obj == null) {
            ((ToolbarMatchInterface) aLambdaS158S0400000_39.l1).setExtraDataAfterCheck(((GamePromoteRoomController) aLambdaS158S0400000_39.l3).LJIILJJIL());
        } else {
            ((ToolbarMatchInterface) aLambdaS158S0400000_39.l1).setExtraDataAfterCheck(obj);
        }
        if (((GamePromoteRoomController) aLambdaS158S0400000_39.l3).LJIIZILJ() && !HostProxy.getHostService().getLiveService().isAnchor()) {
            ((GamePromoteRoomController) aLambdaS158S0400000_39.l3).LJIILL();
        }
        ((Function0) aLambdaS158S0400000_39.l0).invoke();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkThenLoad ");
        sb.append(((GamePromoteRoomController) aLambdaS158S0400000_39.l3).j);
        C1EWE.LIZIZ(4, "game-promote-controller", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS158S0400000_39 aLambdaS158S0400000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call start, proxy=");
        sb.append(((LiveStreamProxyImpl) aLambdaS158S0400000_39.l3).LIZ);
        AppBrandLogger.i("GLive.host.stream", StringBuilderCache.release(sb));
        IPushStream iPushStream = ((LiveStreamProxyImpl) aLambdaS158S0400000_39.l3).LIZ;
        if (iPushStream != null) {
            RoomParams roomParams = (RoomParams) aLambdaS158S0400000_39.l1;
            PushParams pushParams = (PushParams) aLambdaS158S0400000_39.l2;
            final IActionCallback iActionCallback = (IActionCallback) aLambdaS158S0400000_39.l0;
            iPushStream.start(roomParams, pushParams, new RoomCreatedCallback() { // from class: X.11Io
                @Override // com.bytedance.android.livesdkapi.minigame.RoomCreatedCallback
                public final void onRoomCreated(boolean z, Integer num) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onRoomCreatedResult:");
                    sb2.append(z);
                    String strRelease = StringBuilderCache.release(sb2);
                    int iIntValue = 0;
                    AppBrandLogger.i("GLive.host.stream", strRelease);
                    if (!z) {
                        if (num != null && IBdpLiveConst.INSTANCE.getCODE_LIVE_CR_FOR_AUTH().contains(num)) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = -127;
                        }
                    }
                    iActionCallback.onResult(iIntValue);
                }
            });
        } else {
            ((IActionCallback) aLambdaS158S0400000_39.l0).onResult(-255);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS158S0400000_39 aLambdaS158S0400000_39) {
        T t2;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS158S0400000_39.l0;
        if (DownloadComplianceKeysButtonTextChange.LIZ()) {
            t2 = "下载汽水听完整版";
        } else if (DownloadComplianceKeysButtonTextChange.LIZIZ()) {
            t2 = "去听完整版";
        } else {
            t2 = "去汽水听完整版";
        }
        objectRef.element = t2;
        ((Ref.ObjectRef) aLambdaS158S0400000_39.l2).element = "打开汽水听完整版";
        if (DownloadComplianceKeysButtonTextChange.LIZ()) {
            ((Ref.ObjectRef) aLambdaS158S0400000_39.l1).element = "下载听完整版";
            ((Ref.ObjectRef) aLambdaS158S0400000_39.l3).element = "下载听完整版";
        } else {
            ((Ref.ObjectRef) aLambdaS158S0400000_39.l1).element = "去听完整版";
            ((Ref.ObjectRef) aLambdaS158S0400000_39.l3).element = "去听完整版";
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS158S0400000_39 aLambdaS158S0400000_39) throws Throwable {
        ((CloudGameDefaultFloatContainer) aLambdaS158S0400000_39.l3).LIZJ((GameOrientation) aLambdaS158S0400000_39.l0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((CloudGameDefaultFloatContainer) aLambdaS158S0400000_39.l3).getContext()), R.layout.__res_0x7f0d136c, (CloudGameDefaultFloatContainer) aLambdaS158S0400000_39.l3, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            CloudGameDefaultFloatContainer cloudGameDefaultFloatContainer = (CloudGameDefaultFloatContainer) aLambdaS158S0400000_39.l3;
            GameOrientation gameOrientation = (GameOrientation) aLambdaS158S0400000_39.l0;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            cloudGameDefaultFloatContainer.getClass();
            layoutParams.topMargin = ICloudGameFloatLayout.LIZIZ(gameOrientation);
            layoutParams.leftMargin = cloudGameDefaultFloatContainer.getOffset();
            cloudGameDefaultFloatContainer.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rjo);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2((Function0) aLambdaS158S0400000_39.l1, 1066));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.va3);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2((Function0) aLambdaS158S0400000_39.l2, 1067));
            }
        }
        CloudGameDefaultFloatContainer cloudGameDefaultFloatContainer2 = (CloudGameDefaultFloatContainer) aLambdaS158S0400000_39.l3;
        cloudGameDefaultFloatContainer2.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        cloudGameDefaultFloatContainer2.setFloatViewAdsorbState(FloatViewAdsorbState.ADSORB_LEFT);
        CloudGameDefaultFloatContainer cloudGameDefaultFloatContainer3 = (CloudGameDefaultFloatContainer) aLambdaS158S0400000_39.l3;
        cloudGameDefaultFloatContainer3.LJ(cloudGameDefaultFloatContainer3.getFloatViewAdsorbState());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS158S0400000_39 aLambdaS158S0400000_39) {
        boolean z;
        int iCoerceAtMost;
        int iCoerceAtLeast;
        CGCoreProvider cGCoreProvider;
        CGRuntimeContextProvider cGRuntimeContextProvider;
        C124V c124vLJJJLIIL;
        CGDirectPlayCardProvider cGDirectPlayCardProvider = (CGDirectPlayCardProvider) aLambdaS158S0400000_39.l3;
        Context context = (Context) aLambdaS158S0400000_39.l0;
        CloudGameStartParam cloudGameStartParam = (CloudGameStartParam) aLambdaS158S0400000_39.l1;
        IXPlayApiForLive iXPlayApiForLive = (IXPlayApiForLive) aLambdaS158S0400000_39.l2;
        cGDirectPlayCardProvider.getClass();
        if (iXPlayApiForLive != null) {
            GameOrientation gameOrientation = cloudGameStartParam.LJIIL;
            if (gameOrientation == GameOrientation.LANDSCAPE) {
                z = true;
            } else {
                z = false;
            }
            Pair pairLIZ = C847040X4p.LIZ(context, gameOrientation);
            int iIntValue = ((Number) pairLIZ.getFirst()).intValue();
            int iIntValue2 = ((Number) pairLIZ.getSecond()).intValue();
            if (z) {
                iCoerceAtMost = RangesKt___RangesKt.coerceAtLeast(iIntValue2, iIntValue);
                iCoerceAtLeast = RangesKt___RangesKt.coerceAtMost(iIntValue, iIntValue2);
            } else {
                iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iIntValue, iIntValue2);
                iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iIntValue2, iIntValue);
            }
            C1095850eVw c1095850eVw = cGDirectPlayCardProvider.c;
            Pair<Integer, Integer> pair = new Pair<>(Integer.valueOf(iCoerceAtMost), Integer.valueOf(iCoerceAtLeast));
            c1095850eVw.getClass();
            c1095850eVw.LIZ = pair;
            C19758012Bz c19758012Bz = cGDirectPlayCardProvider.a;
            if (c19758012Bz != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (c124vLJJJLIIL = cGRuntimeContextProvider.LJJJLIIL()) != null) {
                c124vLJJJLIIL.LIZJ(LiveCloudGameState.INIT);
            }
            C19758012Bz c19758012Bz2 = cGDirectPlayCardProvider.a;
            if (c19758012Bz2 != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz2.LIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null) {
                cGCoreProvider.LJJL(context, false, iCoerceAtMost, iCoerceAtLeast, ((C197412125n) cGDirectPlayCardProvider.h.getValue()).LIZ(), false);
            }
        }
        ((CGDirectPlayCardProvider) aLambdaS158S0400000_39.l3).LJJJJZI((Context) aLambdaS158S0400000_39.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x015e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$11(kotlin.jvm.internal.ALambdaS158S0400000_39 r13) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS158S0400000_39.invoke$11(kotlin.jvm.internal.ALambdaS158S0400000_39):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS158S0400000_39 aLambdaS158S0400000_39) {
        C19633411kv c19633411kvLJIIJJI;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        boolean z = GameDetailPreRequestUtil.LIZ;
        C19619511ig c19619511ig = (C19619511ig) aLambdaS158S0400000_39.l2;
        JSONObject jSONObject = (JSONObject) aLambdaS158S0400000_39.l0;
        try {
            c19633411kvLJIIJJI = GameDetailPreRequestUtil.LJIIJJI(c19619511ig, new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)), (GameDetailPreRequestTriggerFrom) aLambdaS158S0400000_39.l1);
            if (c19633411kvLJIIJJI != null) {
                GameDetailPreRequestUtil.LJIILL(GameDetailPreRequestUtil.LJFF(c19619511ig), c19633411kvLJIIJJI);
                String strLJ = GameDetailPreRequestUtil.LJ(c19619511ig);
                GameDetailPreRequestUtil.LJIILL(strLJ, c19633411kvLJIIJJI);
                GameDetailPreRequestUtil.LJIILJJIL(strLJ, c19633411kvLJIIJJI.LIZ);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.pag.roo.gam5", "sacainth", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            c19633411kvLJIIJJI = null;
        }
        boolean z2 = GameDetailPreRequestUtil.LIZ;
        C19619511ig c19619511ig2 = (C19619511ig) aLambdaS158S0400000_39.l2;
        C19633411kv c19633411kv = (C19633411kv) aLambdaS158S0400000_39.l3;
        if (c19633411kvLJIIJJI != null && c19633411kv != null && c19633411kvLJIIJJI.LJ != null && c19633411kv.LJ != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("game_id", c19619511ig2.LIZ);
            linkedHashMap.put(Scene.SCENE_SERVICE, String.valueOf(c19619511ig2.LJIIJ));
            linkedHashMap.put("room_id", c19633411kv.LIZLLL);
            linkedHashMap.put("video_id", c19633411kv.LIZJ);
            linkedHashMap.put("real_video_id", c19633411kvLJIIJJI.LIZJ);
            linkedHashMap.put("real_room_id", c19633411kvLJIIJJI.LIZLLL);
            List listLIZ = C598702Fa.LIZ("", c19633411kv.LJ, c19633411kvLJIIJJI.LJ);
            try {
                JSONArray jSONArray = new JSONArray();
                JSONArray jSONArray2 = new JSONArray();
                JSONArray jSONArray3 = new JSONArray();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("added", jSONArray);
                jSONObject2.put("modified", jSONArray2);
                jSONObject2.put("deleted", jSONArray3);
                Iterator it = ((ArrayList) listLIZ).iterator();
                while (it.hasNext()) {
                    C598902Fc c598902Fc = (C598902Fc) it.next();
                    List list = (List) GameDetailPreRequestUtil.LJIIL.getValue();
                    Intrinsics.checkNotNullExpressionValue(list, "<get-diffFilterKeys>(...)");
                    try {
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it2 = list.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (StringsKt__StringsKt.contains$default((CharSequence) c598902Fc.LIZ, (CharSequence) it2.next(), false, 2, (Object) null)) {
                                        break;
                                    }
                                }
                            }
                        }
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, c598902Fc.LIZ);
                        boolean z3 = GameDetailPreRequestUtil.LIZ;
                        jSONObject3.put("old", GameDetailPreRequestUtil.LJIJ(c598902Fc.LIZJ));
                        jSONObject3.put("new", GameDetailPreRequestUtil.LJIJ(c598902Fc.LIZLLL));
                        if (Intrinsics.areEqual(c598902Fc.LIZIZ, "added")) {
                            jSONArray.put(jSONObject3);
                        } else if (Intrinsics.areEqual(c598902Fc.LIZIZ, "modified")) {
                            jSONArray2.put(jSONObject3);
                        } else if (Intrinsics.areEqual(c598902Fc.LIZIZ, "deleted")) {
                            jSONArray3.put(jSONObject3);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.pag.roo.gam5", "con1difjstr", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                        linkedHashMap.put("diff_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        GameDetailPreRequestUtil.LJIJI("dygame_tech_game_detail_use_preload_data_has_diff", linkedHashMap);
                        return Unit.INSTANCE;
                    }
                }
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            } catch (Throwable th3) {
                th = th3;
            }
            linkedHashMap.put("diff_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            GameDetailPreRequestUtil.LJIJI("dygame_tech_game_detail_use_preload_data_has_diff", linkedHashMap);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S0400000_39(CGDirectPlayCardProvider cGDirectPlayCardProvider, Context context, CloudGameStartParam cloudGameStartParam, IXPlayApiForLive iXPlayApiForLive, int i) {
        super(0);
        this.$t = i;
        this.l3 = cGDirectPlayCardProvider;
        this.l0 = context;
        this.l1 = cloudGameStartParam;
        this.l2 = iXPlayApiForLive;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S0400000_39(LiveStreamProxyImpl liveStreamProxyImpl, RoomParams roomParams, PushParams pushParams, IActionCallback iActionCallback, int i) {
        super(0);
        this.$t = i;
        this.l3 = liveStreamProxyImpl;
        this.l1 = roomParams;
        this.l2 = pushParams;
        this.l0 = iActionCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS158S0400000_39(CloudGameDefaultFloatContainer cloudGameDefaultFloatContainer, CloudGameDefaultFloatContainer cloudGameDefaultFloatContainer2, GameOrientation gameOrientation, Function0<Unit> function0, Function0<Unit> function02) {
        super(0);
        this.$t = function02;
        this.l3 = cloudGameDefaultFloatContainer;
        this.l0 = cloudGameDefaultFloatContainer2;
        this.l1 = gameOrientation;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S0400000_39(ListWidget listWidget, C19674411rX c19674411rX, C19672811rH c19672811rH, Function1 function1, int i) {
        super(0);
        this.$t = i;
        this.l3 = listWidget;
        this.l2 = c19674411rX;
        this.l0 = c19672811rH;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S0400000_39(RecyclerViewItemWidget recyclerViewItemWidget, C19674411rX c19674411rX, Function1 function1, Function2 function2, int i) {
        super(0);
        this.$t = i;
        this.l3 = recyclerViewItemWidget;
        this.l2 = c19674411rX;
        this.l0 = function1;
        this.l1 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS158S0400000_39(C19817512Yw c19817512Yw, C19817512Yw c19817512Yw2, IBDXBridgeContext iBDXBridgeContext, InterfaceC19817812Yz interfaceC19817812Yz, CompletionBlock<C12Z0> completionBlock) {
        super(0);
        this.$t = completionBlock;
        this.l3 = c19817512Yw;
        this.l0 = c19817512Yw2;
        this.l2 = iBDXBridgeContext;
        this.l1 = interfaceC19817812Yz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS158S0400000_39(Context context, Context context2, GamePromoteCommentViewModel gamePromoteCommentViewModel, C19597211f5 c19597211f5, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = context;
        this.l0 = context2;
        this.l2 = gamePromoteCommentViewModel;
        this.l3 = c19597211f5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S0400000_39(C19545211Sd c19545211Sd, GameDownloadInfo gameDownloadInfo, C11QV c11qv, GameCenterStrategy gameCenterStrategy, int i) {
        super(0);
        this.$t = i;
        this.l0 = c19545211Sd;
        this.l1 = gameDownloadInfo;
        this.l2 = c11qv;
        this.l3 = gameCenterStrategy;
    }
}
