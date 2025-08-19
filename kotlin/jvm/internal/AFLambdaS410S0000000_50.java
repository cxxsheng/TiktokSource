package kotlin.jvm.internal;

import X.C0M06;
import X.C1280500jJl;
import X.C1656880t6p;
import X.C1919010zvc;
import X.C19785612Mp;
import X.C1F0D;
import X.C1F1T;
import X.C1F5K;
import X.C1FAD;
import X.C1FB0;
import X.C1FRN;
import X.C1FRO;
import X.C1FTA;
import X.C1FU7;
import X.C1FV0;
import X.C1FV6;
import X.C1FVW;
import X.C1G0P;
import X.C1GEV;
import X.C1GEW;
import X.C2286851EWi;
import X.C2301701EwP;
import X.C2301721EwR;
import X.C2301741EwT;
import X.C2301891Ewi;
import X.C2301901Ewj;
import X.C2302151Ex8;
import X.C2306651FAm;
import X.C2311721FTz;
import X.C2311871FUo;
import X.C2312041FVf;
import X.C2316521FfD;
import X.C2319321Fjj;
import X.C2323701Fqn;
import X.C527070Kf0;
import X.C784920Ujv;
import X.C937270aOA;
import X.InterfaceC1101290eei;
import X.InterfaceC2302191ExC;
import X.InterfaceC2314811FcS;
import X.InterfaceC546960LQl;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.bcm.impl.chain.ChainUtilsKt;
import com.bytedance.android.bst.impl.boundview.BSTNode;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.util.BtmFormatUtils;
import com.bytedance.android.ec.core.toolbox.text.SpannableStringBuilderEnv;
import com.bytedance.android.gamecp.common.ui.popup.manager.LivePopupInfo;
import com.bytedance.android.live.schema.poll.RedirectPollHelper;
import com.bytedance.android.livesdk.popup.manager.LivePopupInfo;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.mediaimport.view.internal.bindhandler.SelectionViewHolderThumbnailLoader;
import com.bytedance.creativex.mediaimport.view.internal.bindhandler.ViewHolderAnimatorHandler;
import com.bytedance.creativex.mediaimport.view.internal.bindhandler.ViewHolderSelectedHandler;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxInitConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig;
import com.bytedance.ies.ugc.aweme.cube.impl.CubeInstance$cubeTiming$1$1;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.larus.business.markdown.api.model.MarkwonPerformance;
import com.lynx.tasm.LynxViewBuilder;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ttve.nativePort.TENativeLibsLoader;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.awemeservice.AwemeCollectEventDispatcherServiceImp;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.cache.LocalUrlModel;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.MallBubbleGlobalRecord;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.MallBubbleMessage;
import com.ss.android.ugc.aweme.commerce.sdk.bubble.MallBubbleManager;
import com.ss.android.ugc.aweme.commerce.sdk.bubble.api.MallBubbleTriggerResponse;
import com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabAbility;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.live.dsl.LiveLocalLiveDSLSourceProvider;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.channel.snackbar.conditions.PlayCompletedCondition;
import com.ss.android.ugc.aweme.plugin.experiment.PluginPreDownloadBeforeHostOptV2;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.property.AICreationSuperPreload;
import com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.specact.f2.GlobalPopupManager;
import com.ss.android.ugc.aweme.specact.f2.utils.NativeState;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.local.LocalVideoUrlModel;
import com.ss.android.ugc.effectmanager.EffectConfiguration;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.RemoteAssetModel;
import com.ss.android.ugc.tools.view.base.TransitionViewState;
import com.ss.ugc.effectplatform.DownloadABTest;
import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import okio.internal.ResourceFileSystem;
import okio.internal.ZipEntry;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class AFLambdaS410S0000000_50 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(102);
    public final int $t;

    public static AFLambdaS410S0000000_50 get$arr$(int i) {
        AFLambdaS410S0000000_50 aFLambdaS410S0000000_50 = (AFLambdaS410S0000000_50) arr$.get(i);
        if (aFLambdaS410S0000000_50 != null) {
            return aFLambdaS410S0000000_50;
        }
        arr$.compareAndSet(i, null, new AFLambdaS410S0000000_50(i));
        return (AFLambdaS410S0000000_50) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            case 72:
                return invoke$72(this, obj);
            case 73:
                return invoke$73(this, obj);
            case 74:
                return invoke$74(this, obj);
            case 75:
                return invoke$75(this, obj);
            case 76:
                return invoke$76(this, obj);
            case 77:
                return invoke$77(this, obj);
            case 78:
                return invoke$78(this, obj);
            case 79:
                return invoke$79(this, obj);
            case 80:
                return invoke$80(this, obj);
            case 81:
                return invoke$81(this, obj);
            case 82:
                return invoke$82(this, obj);
            case 83:
                return invoke$83(this, obj);
            case 84:
                return invoke$84(this, obj);
            case 85:
                return invoke$85(this, obj);
            case 86:
                return invoke$86(this, obj);
            case 87:
                return invoke$87(this, obj);
            case 88:
                return invoke$88(this, obj);
            case 89:
                return invoke$89(this, obj);
            case 90:
                return invoke$90(this, obj);
            case 91:
                return invoke$91(this, obj);
            case 92:
                return invoke$92(this, obj);
            case 93:
                return invoke$93(this, obj);
            case 94:
                return invoke$94(this, obj);
            case 95:
                return invoke$95(this, obj);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj);
            case 97:
                return invoke$97(this, obj);
            case 98:
                return invoke$98(this, obj);
            case 99:
                return invoke$99(this, obj);
            case 100:
                return invoke$100(this, obj);
            case 101:
                return invoke$101(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS410S0000000_50(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        return (String) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        return ((C1F1T) obj).LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        return ((C2302151Ex8) obj).LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        return ((LocalVideoUrlModel) obj).getSourceId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        BcmRawChain bcmRawChain = (BcmRawChain) obj;
        ChainUtilsKt.LIZ(bcmRawChain);
        return bcmRawChain.toJSON();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        return Boolean.valueOf(!((BSTNode) obj).LIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        SpannableStringBuilderEnv italic = (SpannableStringBuilderEnv) obj;
        Intrinsics.checkNotNullParameter(italic, "$this$italic");
        italic.append("x");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        ZipEntry it = (ZipEntry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        LynxViewBuilder LynxViewBuilderParams = (LynxViewBuilder) obj;
        Intrinsics.checkNotNullParameter(LynxViewBuilderParams, "$this$LynxViewBuilderParams");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        LynxViewBuilder LynxViewBuilderParams = (LynxViewBuilder) obj;
        Intrinsics.checkNotNullParameter(LynxViewBuilderParams, "$this$LynxViewBuilderParams");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        log.LIZIZ = "abandoned card";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        C2323701Fqn it = (C2323701Fqn) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZJ.destroy();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        log.LIZIZ = "abandoned card";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        if (((C1G0P) obj) == null) {
            return Unit.INSTANCE;
        }
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        Regex regex = BtmFormatUtils.LIZ;
        String strLJ = BtmFormatUtils.LJ(((C1F0D) obj).LIZ);
        if (strLJ == null) {
            return "";
        }
        return strLJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C2311721FTz(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        C1FV6 handler = (C1FV6) obj;
        Intrinsics.checkNotNullParameter(handler, "handler");
        return Boolean.valueOf(handler instanceof SelectionViewHolderThumbnailLoader);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        C1FV6 handler = (C1FV6) obj;
        Intrinsics.checkNotNullParameter(handler, "handler");
        return Boolean.valueOf(handler instanceof ViewHolderSelectedHandler);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        C1FV6 handler = (C1FV6) obj;
        Intrinsics.checkNotNullParameter(handler, "handler");
        return Boolean.valueOf(handler instanceof ViewHolderSelectedHandler);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        String simpleName = ((InterfaceC2302191ExC) obj).getClass().getSimpleName();
        Intrinsics.checkExpressionValueIsNotNull(simpleName, "it::class.java.simpleName");
        return simpleName;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        IHunterAbility it = (IHunterAbility) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onDestroy();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        IHunterAbility it = (IHunterAbility) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onJSRuntimeReady();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        IHunterAbility it = (IHunterAbility) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onDestroy();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        IHunterAbility it = (IHunterAbility) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onLoadSuccess(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        SpannableStringBuilderEnv spannableStringBuilderEnv = (SpannableStringBuilderEnv) obj;
        Intrinsics.checkNotNullParameter(spannableStringBuilderEnv, "<this>");
        spannableStringBuilderEnv.append(" ");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        LocalUrlModel it = (LocalUrlModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        LocalUrlModel it = (LocalUrlModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        LocalUrlModel it = (LocalUrlModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        IMomentPost tryProxyByDraft = (IMomentPost) obj;
        Intrinsics.checkNotNullParameter(tryProxyByDraft, "$this$tryProxyByDraft");
        return tryProxyByDraft.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        SpannableStringBuilderEnv italic = (SpannableStringBuilderEnv) obj;
        Intrinsics.checkNotNullParameter(italic, "$this$italic");
        italic.append("x");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        C1FV0 listViewConfig = (C1FV0) obj;
        Intrinsics.checkNotNullParameter(listViewConfig, "listViewConfig");
        listViewConfig.LJIIIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        C1FU7 configure = (C1FU7) obj;
        Intrinsics.checkNotNullParameter(configure, "configure");
        configure.LIZJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        C2312041FVf config = (C2312041FVf) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        config.LIZIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        C2311871FUo viewConfigure = (C2311871FUo) obj;
        Intrinsics.checkNotNullParameter(viewConfigure, "viewConfigure");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        C1FVW listConfig = (C1FVW) obj;
        Intrinsics.checkNotNullParameter(listConfig, "listConfig");
        listConfig.LIZ = 3;
        listConfig.LJIJJLI = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        InterfaceC546960LQl it = (InterfaceC546960LQl) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return get$arr$(69);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        C1FV0 it = (C1FV0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        C1FU7 previewSelectorConfigure = (C1FU7) obj;
        Intrinsics.checkNotNullParameter(previewSelectorConfigure, "previewSelectorConfigure");
        previewSelectorConfigure.LJI = R.drawable.__res_0x7f080b7c;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        C2312041FVf config = (C2312041FVf) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        config.LIZIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        C1FV6 handler = (C1FV6) obj;
        Intrinsics.checkNotNullParameter(handler, "handler");
        return Boolean.valueOf(handler instanceof ViewHolderAnimatorHandler);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        SpannableStringBuilderEnv italic = (SpannableStringBuilderEnv) obj;
        Intrinsics.checkNotNullParameter(italic, "$this$italic");
        italic.LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        MarkwonPerformance it = (MarkwonPerformance) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        GlobalPopupManager.LJFF("GlobalPopupManager [registerDelayCompensate]: 弹窗不满足展示时机，延迟补偿回调");
        GlobalPopupManager.LJIIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        RemoteAssetModel it = (RemoteAssetModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        ZipEntry entry = (ZipEntry) obj;
        Intrinsics.checkNotNullParameter(entry, "entry");
        return Boolean.valueOf(ResourceFileSystem.Companion.keepPath(entry.getCanonicalPath()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        SpannableStringBuilderEnv size = (SpannableStringBuilderEnv) obj;
        Intrinsics.checkNotNullParameter(size, "$this$size");
        size.LIZ(get$arr$(10));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        LivePopupInfo.State it = (LivePopupInfo.State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isAtLeast(LivePopupInfo.State.SHOWING));
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        C937270aOA.LIZLLL("RedirectPollHelper", "updatePollConfig");
        RedirectPollHelper.LIZJ();
        C1F5K c1f5k = RedirectPollHelper.LIZLLL;
        if (c1f5k != null) {
            c1f5k.LIZJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) throws JSONException {
        String str = BtmPageRecorder.LIZ;
        ((JSONObject) obj).putOpt("page_info_map_size", Integer.valueOf(BtmPageRecorder.LJIIIZ.size()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        LivePopupInfo.State it = (LivePopupInfo.State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isAtLeast(LivePopupInfo.State.SHOWING));
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        boolean z;
        TransitionViewState it = (TransitionViewState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it != TransitionViewState.PRE_SHOW && it != TransitionViewState.HIDDEN) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        boolean z;
        TransitionViewState it = (TransitionViewState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it == TransitionViewState.PRE_SHOW) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        C1GEV it = (C1GEV) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CoroutineScope coroutineScope = C0M06.LIZ;
        BuildersKt__Builders_commonKt.launch$default(C0M06.LIZ, null, null, new CubeInstance$cubeTiming$1$1(it, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        LynxLoadConfig updateLynxLoadConfig = (LynxLoadConfig) obj;
        Intrinsics.checkNotNullParameter(updateLynxLoadConfig, "$this$updateLynxLoadConfig");
        updateLynxLoadConfig.setReadResOnMainThread(true);
        updateLynxLoadConfig.setRenderTemplateOnMainThread(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        C1GEW it = (C1GEW) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CoroutineScope coroutineScope = C527070Kf0.LIZ;
        BuildersKt__Builders_commonKt.launch$default(C527070Kf0.LIZ, null, null, new com.bytedance.locallife.cube.impl.CubeInstance$cubeTiming$1$1(it, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        com.bytedance.locallife.cube.api.config.LynxLoadConfig updateLynxLoadConfig = (com.bytedance.locallife.cube.api.config.LynxLoadConfig) obj;
        Intrinsics.checkNotNullParameter(updateLynxLoadConfig, "$this$updateLynxLoadConfig");
        updateLynxLoadConfig.setReadResOnMainThread(true);
        updateLynxLoadConfig.setRenderTemplateOnMainThread(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        com.bytedance.locallife.cube.api.config.LynxLoadConfig updateLynxLoadConfig = (com.bytedance.locallife.cube.api.config.LynxLoadConfig) obj;
        Intrinsics.checkNotNullParameter(updateLynxLoadConfig, "$this$updateLynxLoadConfig");
        updateLynxLoadConfig.setReadResOnMainThread(true);
        updateLynxLoadConfig.setRenderTemplateOnMainThread(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        LocalUrlModel it = (LocalUrlModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String path = it.getPath();
        boolean z = false;
        if (path != null && StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) "local_images", false, 2, (Object) null)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        boolean z;
        InterfaceC1101290eei it = (InterfaceC1101290eei) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!(it instanceof C2301701EwP) && !(it instanceof C2301721EwR)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        LynxLoadConfig updateLynxLoadConfig = (LynxLoadConfig) obj;
        Intrinsics.checkNotNullParameter(updateLynxLoadConfig, "$this$updateLynxLoadConfig");
        updateLynxLoadConfig.setReadResOnMainThread(true);
        updateLynxLoadConfig.setRenderTemplateOnMainThread(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        boolean z;
        TransitionViewState it = (TransitionViewState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it != TransitionViewState.PRE_SHOW && it != TransitionViewState.HIDDEN) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        boolean z;
        TransitionViewState it = (TransitionViewState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it == TransitionViewState.PRE_SHOW) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        SpannableStringBuilderEnv size = (SpannableStringBuilderEnv) obj;
        Intrinsics.checkNotNullParameter(size, "$this$size");
        size.LIZ(get$arr$(6));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        if (AppMonitor.INSTANCE.isAppBackground() && PluginPreDownloadBeforeHostOptV2.LIZ().LIZIZ()) {
            C2319321Fjj.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        LynxLoadConfig updateLynxLoadConfig = (LynxLoadConfig) obj;
        Intrinsics.checkNotNullParameter(updateLynxLoadConfig, "$this$updateLynxLoadConfig");
        updateLynxLoadConfig.setReadResOnMainThread(true);
        updateLynxLoadConfig.setRenderTemplateOnMainThread(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        SpannableStringBuilderEnv size = (SpannableStringBuilderEnv) obj;
        Intrinsics.checkNotNullParameter(size, "$this$size");
        size.LIZ(get$arr$(8));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        EffectConfiguration.Builder builder = (EffectConfiguration.Builder) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.effectNetWorker(new C19785612Mp());
        builder.JsonConverter(C1280500jJl.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        String str = ((LocalVideoUrlModel) obj).localPath;
        boolean z = false;
        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "local_videos", false, 2, (Object) null)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        C2301741EwT postState = (C2301741EwT) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C2301741EwT.LIZ(postState, null, false, true, 0, null, 247);
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        C2301741EwT postState = (C2301741EwT) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C2301741EwT.LIZ(postState, null, false, false, 0, new UIEvent(Boolean.TRUE), 191);
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        C2301741EwT postState = (C2301741EwT) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C2301741EwT.LIZ(postState, null, false, false, 0, new UIEvent(Boolean.FALSE), 191);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        boolean z;
        TransitionViewState it = (TransitionViewState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it != TransitionViewState.PRE_SHOW && it != TransitionViewState.PRE_HIDE) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        boolean z;
        TransitionViewState it = (TransitionViewState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it == TransitionViewState.PRE_SHOW) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        C1F0D c1f0d = (C1F0D) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(btm=");
        Regex regex = BtmFormatUtils.LIZ;
        sb.append(BtmFormatUtils.LJ(c1f0d.LIZ));
        sb.append(", event=");
        sb.append(c1f0d.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        LynxLoadConfig updateLynxLoadConfig = (LynxLoadConfig) obj;
        Intrinsics.checkNotNullParameter(updateLynxLoadConfig, "$this$updateLynxLoadConfig");
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        if (iPoiServiceLLJJJJLIIL != null && iPoiServiceLLJJJJLIIL.LJIL()) {
            updateLynxLoadConfig.setReadResOnMainThread(false);
            updateLynxLoadConfig.setRenderTemplateOnMainThread(true);
        } else {
            updateLynxLoadConfig.setReadResOnMainThread(true);
            updateLynxLoadConfig.setRenderTemplateOnMainThread(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        EffectPlatformBuilder effectplatform = (EffectPlatformBuilder) obj;
        Intrinsics.checkNotNullParameter(effectplatform, "$this$effectplatform");
        if (AICreationSuperPreload.LIZ()) {
            AICreationEffectDownloader.LIZ.getClass();
            final String[] strArr = {AICreationEffectDownloader.LIZIZ, "huafeng"};
            effectplatform.setEffectFetcher(new InterfaceC2314811FcS(strArr) { // from class: X.1Fcz
                public final C2314861FcX LIZ = AlgorithmResourceManager.Companion.getInstance().LIZJ();
                public final DownloadABTest LIZIZ;

                {
                    this.LIZIZ = new DownloadABTest(strArr);
                }

                @Override // X.InterfaceC2314811FcS
                public final C2314901Fcb<C2316131Fea> fetchEffect(C2301681EwN arguments) {
                    Intrinsics.checkNotNullParameter(arguments, "arguments");
                    TENativeLibsLoader.loadLibrary();
                    arguments.LIZLLL = this.LIZIZ;
                    return this.LIZ.fetchEffect(arguments);
                }
            });
            effectplatform.setInsertHead(true);
            effectplatform.setInsertHeadPanels(strArr);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        C2311871FUo it = (C2311871FUo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJI.LJI = get$arr$(61);
        it.LJII.LIZJ = get$arr$(62);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        EffectConfiguration create = (EffectConfiguration) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        String absolutePath = create.getEffectDir().getAbsolutePath();
        Intrinsics.checkNotNull(absolutePath);
        if (StringsKt__StringsKt.contains$default((CharSequence) absolutePath, (CharSequence) "files/effect", false, 2, (Object) null) && create.getDraftList() == null && C2316521FfD.f != null) {
            create.setDraftList(C2316521FfD.LJJLIIIJLJLI());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        final C1FRN it = (C1FRN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C1FRO[]{new C1FRO(it) { // from class: X.1FRQ
            public C0ME3 b;

            @Override // X.C1FRO
            public final void LIZIZ() {
                if (EventBusWrapper.isRegistered(this)) {
                    EventBusWrapper.unregister(this);
                }
            }

            @Override // X.C1FRO
            public final void LIZJ() {
                if (!EventBusWrapper.isRegistered(this)) {
                    EventBusWrapper.register(this);
                }
            }

            @Override // X.C1FRO
            public final void LJ(C0ME3 archContext) {
                Intrinsics.checkNotNullParameter(archContext, "archContext");
                this.b = archContext;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "component");
            }

            @Subscribe
            public final void onVideoEvent(C21629419e5 event) {
                String str;
                Aweme awemeById;
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.LIZ == 13) {
                    Object obj2 = event.LIZIZ;
                    if ((obj2 instanceof String) && (str = (String) obj2) != null && (awemeById = AwemeService.LJIJI().getAwemeById(str)) != null && awemeById.getUserDigg() == 1) {
                        LIZ();
                    }
                }
            }
        }, new C1FRO(it) { // from class: X.1FRS
            public Function0<Unit> b;
            public C0ME3 c;

            @Override // X.C1FRO
            public final void LIZIZ() {
                Function0<Unit> function0 = this.b;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // X.C1FRO
            public final void LIZJ() {
                this.b = AwemeCollectEventDispatcherServiceImp.LIZJ().LIZ(new InterfaceC1121400fB9() { // from class: X.1FRT
                    @Override // X.InterfaceC1121400fB9
                    public final void po(IAwemeCollectEventDispatcher.CollectEventReason collectEventReason, Aweme aweme, boolean z) {
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        if (z) {
                            LIZ();
                        }
                    }
                }, ProcessLifecycleOwner.Companion.get());
            }

            @Override // X.C1FRO
            public final void LJ(C0ME3 archContext) {
                Intrinsics.checkNotNullParameter(archContext, "archContext");
                this.c = archContext;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "container");
            }
        }, new PlayCompletedCondition(it)});
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        LynxInitConfig updateLynxInitConfig = (LynxInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateLynxInitConfig, "$this$updateLynxInitConfig");
        updateLynxInitConfig.setShareGroup(true);
        updateLynxInitConfig.setGroupName("poi_inner_detail_group");
        updateLynxInitConfig.setEnableCanvas(true);
        updateLynxInitConfig.setEnableCanvasOptimize(true);
        updateLynxInitConfig.setEnableDynamicV8(true);
        updateLynxInitConfig.setWidthSpecMode(1073741824);
        ScreenUtil screenUtil = ScreenUtil.INSTANCE;
        updateLynxInitConfig.setWidthSize(screenUtil.getScreenWidth());
        updateLynxInitConfig.setHeightSpecMode(1073741824);
        updateLynxInitConfig.setHeightSize(screenUtil.getScreenHeight());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        LynxLoadConfig updateLynxLoadConfig = (LynxLoadConfig) obj;
        Intrinsics.checkNotNullParameter(updateLynxLoadConfig, "$this$updateLynxLoadConfig");
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        if (iPoiServiceLLJJJJLIIL != null && iPoiServiceLLJJJJLIIL.LJIL()) {
            updateLynxLoadConfig.setReadResOnMainThread(false);
            updateLynxLoadConfig.setRenderTemplateOnMainThread(true);
        } else {
            updateLynxLoadConfig.setReadResOnMainThread(true);
            updateLynxLoadConfig.setRenderTemplateOnMainThread(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        String reason = (String) obj;
        Intrinsics.checkNotNullParameter(reason, "reason");
        WeakReference<LifecycleOwner> weakReference = GlobalPopupManager.LIZ;
        NativeState nativeState = NativeState.RESOURCE_ERROR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("本地弹窗失败 - ");
        sb.append(reason);
        nativeState.setDesc(StringBuilderCache.release(sb));
        GlobalPopupManager.LJIIJ(nativeState);
        GlobalPopupManager.LJII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        C2286851EWi configSlidesParams = (C2286851EWi) obj;
        Intrinsics.checkNotNullParameter(configSlidesParams, "$this$configSlidesParams");
        C2301891Ewi c2301891Ewi = C2301901Ewj.LIZ;
        if (C2301901Ewj.LIZJ) {
            C2301891Ewi c2301891Ewi2 = C2301901Ewj.LIZ;
            configSlidesParams.LIZLLL = c2301891Ewi2.LIZJ();
            configSlidesParams.LIZJ = c2301891Ewi2.LIZLLL();
            configSlidesParams.LJFF = c2301891Ewi2.LJI();
            configSlidesParams.LJ = c2301891Ewi2.LJ();
            configSlidesParams.LIZIZ = c2301891Ewi2.LJIIIIZZ();
            configSlidesParams.LIZ = Float.valueOf(c2301891Ewi2.LJII());
        }
        float f = C1656880t6p.LIZ;
        if (C1656880t6p.LIZIZ) {
            configSlidesParams.LJI = C1656880t6p.LIZ;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        C2286851EWi configSlidesParams = (C2286851EWi) obj;
        Intrinsics.checkNotNullParameter(configSlidesParams, "$this$configSlidesParams");
        C2301891Ewi c2301891Ewi = C2301901Ewj.LIZ;
        if (C2301901Ewj.LIZIZ) {
            C2301891Ewi c2301891Ewi2 = C2301901Ewj.LIZ;
            configSlidesParams.LIZLLL = c2301891Ewi2.LIZJ();
            configSlidesParams.LIZJ = c2301891Ewi2.LIZLLL();
            configSlidesParams.LJFF = c2301891Ewi2.LJI();
            configSlidesParams.LJ = c2301891Ewi2.LJ();
            configSlidesParams.LIZIZ = c2301891Ewi2.LJIIIIZZ();
            configSlidesParams.LIZ = Float.valueOf(c2301891Ewi2.LJII());
        }
        float f = C1919010zvc.LIZ;
        if (C1919010zvc.LIZIZ) {
            configSlidesParams.LJI = C1919010zvc.LIZ;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        List<C1FAD> list = (List) obj;
        Intrinsics.checkNotNull(list);
        for (C1FAD c1fad : list) {
            Iterator it = ((ArrayList) LiveLocalLiveDSLSourceProvider.LIZIZ).iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (Intrinsics.areEqual(((C1FAD) it.next()).LIZ, c1fad.LIZ)) {
                    if (i >= 0) {
                        ((ArrayList) LiveLocalLiveDSLSourceProvider.LIZIZ).set(i, c1fad);
                    }
                } else {
                    i++;
                }
            }
            ((ArrayList) LiveLocalLiveDSLSourceProvider.LIZIZ).add(c1fad);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("templateLoadState id:");
            sb.append(c1fad.LIZ);
            sb.append(" result:");
            sb.append(c1fad.LIZJ);
            sb.append(" version:");
            sb.append(c1fad.LIZIZ);
            ALog.i("LiveLocalLiveDSLSourceProvider", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        C1FTA record = (C1FTA) obj;
        Intrinsics.checkNotNullParameter(record, "record");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("routeNode: ");
        sb.append(record.LIZ.LIZIZ());
        sb.append(", time: ");
        sb.append(record.LIZJ);
        sb.append(", diff: ");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(record.LIZIZ, null, null, null, 0, null, AFLambdaS399S0000000_41.get$arr$(78), 31, null));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        C1FTA record = (C1FTA) obj;
        Intrinsics.checkNotNullParameter(record, "record");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("routeNode: ");
        sb.append(record.LIZ.LIZIZ());
        sb.append(", time: ");
        sb.append(record.LIZJ);
        sb.append(", diff: ");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(record.LIZIZ, null, null, null, 0, null, AFLambdaS399S0000000_41.get$arr$(79), 31, null));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS410S0000000_50 aFLambdaS410S0000000_50, Object obj) {
        Object obj2;
        String str;
        String str2;
        MallBubbleTriggerResponse mallBubbleTriggerResponse = (MallBubbleTriggerResponse) obj;
        if (mallBubbleTriggerResponse.isSuccess()) {
            if (C1FB0.LIZ == null) {
                C1FB0.LIZ = new MallBubbleGlobalRecord(0L, "", 0, 0, 0L);
            }
            MallBubbleGlobalRecord mallBubbleGlobalRecord = C1FB0.LIZ;
            if (mallBubbleGlobalRecord != null) {
                mallBubbleGlobalRecord.setLastTriggerSuccessTime(System.currentTimeMillis() / 1000);
            }
            Map<String, Object> extra = mallBubbleTriggerResponse.getExtra();
            Object obj3 = null;
            if (extra != null) {
                obj2 = extra.get("bubble_show_more_ab_res");
            } else {
                obj2 = null;
            }
            if ((obj2 instanceof String) && (str2 = (String) obj2) != null) {
                C2306651FAm.LIZ = str2;
            }
            Map<String, Object> extra2 = mallBubbleTriggerResponse.getExtra();
            if (extra2 != null) {
                obj3 = extra2.get("global_bubble_priority");
            }
            if ((obj3 instanceof String) && (str = (String) obj3) != null && str.length() > 0) {
                try {
                    MallTabAbility.LIZIZ.LJ(str);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ho.mal6", "sebubcom28pri2", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                    Result.m1866constructorimpl(ResultKt.createFailure(e));
                }
            }
            MallBubbleMessage bubbleMsg = mallBubbleTriggerResponse.getBubbleMsg();
            if (bubbleMsg != null) {
                MallBubbleManager.LIZ.getClass();
                MallBubbleManager.LJIIIZ(bubbleMsg);
            }
        } else {
            ALog.e("mall_message", "/bubble/trigger fail.");
        }
        return Unit.INSTANCE;
    }
}
