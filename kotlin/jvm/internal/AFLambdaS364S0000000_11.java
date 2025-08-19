package kotlin.jvm.internal;

import X.C0IUB;
import X.C0IUC;
import X.C0IUD;
import X.C0IUF;
import X.C0IUX;
import X.C0JA4;
import X.C472370IXo;
import X.C479010Ijg;
import X.InterfaceC472570IYi;
import android.content.Intent;
import android.os.Process;
import android.text.TextWatcher;
import android.util.Pair;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.CancelEvent;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.module.AppBaseModule;
import com.bytedance.bdp.appbase.request.contextservice.CpDownloadService;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.saas.BdpSaasService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameStartUpManager;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedSettingInfoModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedStatusModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedTemplateModel;
import com.bytedance.minigame.stark.container.StarkInitializer;
import com.bytedance.salamander.adapter.SLThread;
import com.bytedance.unisus.proto.logging.Log;
import com.bytedance.unisus.proto.plugin.PackageInfo;
import com.bytedance.unisus.unicorn.ObjectSerializer;
import com.he.jsbinding.JsScopedContext;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.cpu.JatoController;
import com.tt.miniapp.livecast.core.ILiveCastStateListener;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.process.manager.base.StartProcessKey;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.MatchResult;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AFLambdaS364S0000000_11 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(94);
    public final int $t;

    public static AFLambdaS364S0000000_11 get$arr$(int i) {
        AFLambdaS364S0000000_11 aFLambdaS364S0000000_11 = (AFLambdaS364S0000000_11) arr$.get(i);
        if (aFLambdaS364S0000000_11 != null) {
            return aFLambdaS364S0000000_11;
        }
        arr$.compareAndSet(i, null, new AFLambdaS364S0000000_11(i));
        return (AFLambdaS364S0000000_11) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS364S0000000_11(int i) {
        super(1);
        this.$t = i;
    }

    public final Log.LogLevel invoke$0(ByteBuffer byteBuffer) {
        byte b = byteBuffer.get();
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        if (b != 4) {
                            return Log.LogLevel.LOG_DEBUG;
                        }
                        return Log.LogLevel.LOG_FATAL;
                    }
                    return Log.LogLevel.LOG_ERROR;
                }
                return Log.LogLevel.LOG_WARN;
            }
            return Log.LogLevel.LOG_INFO;
        }
        return Log.LogLevel.LOG_DEBUG;
    }

    public final PackageInfo.Type invoke$1(ByteBuffer byteBuffer) {
        byte b = byteBuffer.get();
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        if (b != 4) {
                            if (b != 5) {
                                return PackageInfo.Type.Debug;
                            }
                            return PackageInfo.Type.Odr;
                        }
                        return PackageInfo.Type.Preview;
                    }
                    return PackageInfo.Type.Meta;
                }
                return PackageInfo.Type.Cloud;
            }
            return PackageInfo.Type.Embed;
        }
        return PackageInfo.Type.Debug;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        return ((AppBaseModule) obj).toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        return aFLambdaS364S0000000_11.invoke$0((ByteBuffer) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        return aFLambdaS364S0000000_11.invoke$1((ByteBuffer) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        Pair p = (Pair) obj;
        Intrinsics.checkNotNullParameter(p, "p");
        return (int[]) p.second;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        MiniAppPkgInfo it = (MiniAppPkgInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isMain);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        MiniAppPkgInfo it = (MiniAppPkgInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isMain);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        Flow it = (Flow) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setStartTraceLines(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) throws CancelEvent {
        Flow create = (Flow) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        throw new CancelEvent("aweme_deep_clean_degrade");
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        BdpTitleBar.DrawableStyle it = (BdpTitleBar.DrawableStyle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        Pair p = (Pair) obj;
        Intrinsics.checkNotNullParameter(p, "p");
        return (int[]) p.second;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        BdpTitleBar.TransparentMode it = (BdpTitleBar.TransparentMode) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        Flow it = (Flow) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setStartTraceLines(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        Map res = (Map) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        AbsBdpTitleBar.DrawableStyle it = (AbsBdpTitleBar.DrawableStyle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        return SubscribeFeedStatusModel.Companion.parse((JSONObject) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        return SubscribeFeedTemplateModel.Companion.parseTemplate((JSONObject) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        return SubscribeFeedSettingInfoModel.Companion.parse((JSONObject) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        return SubscribeFeedStatusModel.Companion.parse((JSONObject) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        return SubscribeFeedTemplateModel.Companion.parseTemplate((JSONObject) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        InterfaceC472570IYi it = (InterfaceC472570IYi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onLaunchSuccess();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        TextWatcher it = (TextWatcher) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        InterfaceC472570IYi it = (InterfaceC472570IYi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onFirstPaint();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        C0JA4 it = (C0JA4) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onLiveCastPause();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        C0JA4 it = (C0JA4) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onLiveCastResume();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        C0JA4 it = (C0JA4) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onLiveCastStart();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        CpDownloadService.DownloadResult it = (CpDownloadService.DownloadResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        CpDownloadService.DownloadState it = (CpDownloadService.DownloadState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        C0IUX it = (C0IUX) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onReset();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        MatchResult it = (MatchResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        ILiveCastStateListener it = (ILiveCastStateListener) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onLiveCastPause();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        ILiveCastStateListener it = (ILiveCastStateListener) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onLiveCastResume();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        ILiveCastStateListener it = (ILiveCastStateListener) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onLiveCastStart();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        AppbrandSinglePage it = (AppbrandSinglePage) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onActivityDestroy();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        AppbrandSinglePage page = (AppbrandSinglePage) obj;
        Intrinsics.checkNotNullParameter(page, "page");
        page.setMarginTabHeight(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        JsScopedContext it = (JsScopedContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        JatoController.resetCoreBind();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        BdpTitleBar.DrawableStyle it = (BdpTitleBar.DrawableStyle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        C0IUD r = (C0IUD) obj;
        Intrinsics.checkNotNullParameter(r, "r");
        boolean z = false;
        if (!(r instanceof C0IUC) && !(r instanceof C0IUB) && (r instanceof C0IUF)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        Intent intent = (Intent) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.putExtras(MiniGameStartUpManager.INSTANCE.getProcessExtra().getBundle());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        Intent intent = (Intent) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.putExtras(MiniGameStartUpManager.INSTANCE.getProcessExtra().getBundle());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        String name = ((File) obj).getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "it.name");
        return Boolean.valueOf(StringsKt__StringsJVMKt.endsWith$default(name, ".json", false, 2, null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        Function1<? super Boolean, ? extends Object> block = (Function1) obj;
        Intrinsics.checkNotNullParameter(block, "block");
        SLThread.Companion companion = SLThread.LIZ;
        if (companion.inMainThread()) {
            block.invoke(Boolean.FALSE);
        } else {
            companion.runOnMainThread(block, 0.0d);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        MatchResult it = (MatchResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt__StringsJVMKt.replace$default(it.getValue(), it.getGroupValues().get(1), "", false, 4, (Object) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        MatchResult matchResult = (MatchResult) obj;
        Intrinsics.checkNotNullParameter(matchResult, "matchResult");
        return StringsKt__StringsJVMKt.repeat(" ", matchResult.getValue().length());
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        HashMap it = (HashMap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.put("err_msg", "newList中有重复内容");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        HashMap it = (HashMap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.put("err_msg", "新列表的首位和当前观看的首位一致");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        ObjectSerializer value = (ObjectSerializer) obj;
        Intrinsics.checkNotNullParameter(value, "$this$value");
        value.key(BgAudioManagerClient.API_CALLBACK_ERRMSG).value("traceEventSync:ok");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        Flow it = (Flow) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BdpTask bdpTaskCurThreadTask = BdpPool.curThreadTask();
        if (bdpTaskCurThreadTask == null) {
            if (BdpPool.isOnMain()) {
                BdpTask.Builder builder = new BdpTask.Builder();
                builder.onMain();
                builder.runnable(AFLambdaS307S0000000_11.get$arr$(195));
                bdpTaskCurThreadTask = builder.build();
            } else {
                bdpTaskCurThreadTask = null;
            }
        }
        it.LJIJJ = bdpTaskCurThreadTask;
        it.setStartTraceLines(0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020 A[PHI: r2 r3
      0x0020: PHI (r2v0 java.util.List<java.lang.Integer>) = (r2v2 java.util.List<java.lang.Integer>), (r2v3 java.util.List<java.lang.Integer>) binds: [B:7:0x0016, B:5:0x0010] A[DONT_GENERATE, DONT_INLINE]
      0x0020: PHI (r3v2 boolean) = (r3v4 boolean), (r3v5 boolean) binds: [B:7:0x0016, B:5:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$63(kotlin.jvm.internal.AFLambdaS364S0000000_11 r3, java.lang.Object r4) {
        /*
            org.json.JSONObject r4 = (org.json.JSONObject) r4
            if (r4 == 0) goto L27
            java.lang.String r0 = "guide_enabled"
            boolean r3 = r4.optBoolean(r0)
            java.lang.String r0 = "ban_reasons"
            java.util.List r2 = com.tt.miniapp.settings.data.MiniAppSettingsHelper.optListInt(r4, r0)
            if (r2 != 0) goto L20
        L12:
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
            if (r4 != 0) goto L20
            r1 = 3000(0xbb8, float:4.204E-42)
        L1a:
            X.0IU8 r0 = new X.0IU8
            r0.<init>(r3, r2, r1)
            return r0
        L20:
            java.lang.String r0 = "show_delay_time"
            int r1 = r4.optInt(r0)
            goto L1a
        L27:
            r3 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS364S0000000_11.invoke$63(kotlin.jvm.internal.AFLambdaS364S0000000_11, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        String strOptString;
        int iOptInt;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject = (JSONObject) obj;
        String strOptString2 = null;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null) {
            strOptString = jSONObjectOptJSONObject.optString("raw_json");
            strOptString2 = jSONObjectOptJSONObject.optString("signature");
            iOptInt = jSONObjectOptJSONObject.optInt("auth_status");
        } else {
            strOptString = null;
            iOptInt = 3;
        }
        return new C479010Ijg(strOptString, strOptString2, iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        MatchResult it = (MatchResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.getGroupValues().get(1));
        sb.append((char) 8203);
        sb.append(it.getGroupValues().get(2));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            BdpLogger.i("XGroundPlayerListener", "set screen orientation success");
        } else {
            BdpLogger.e("XGroundPlayerListener", "set screen orientation fail");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        MatchResult it = (MatchResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(": \"");
        sb.append(StringsKt__StringsKt.trim((CharSequence) it.getGroupValues().get(1)).toString());
        sb.append('\"');
        sb.append(it.getGroupValues().get(2));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        Intent intent = (Intent) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.putExtra(StartProcessKey.EntryType.key, new PreloadEntryType.OuterInit("getBdpIpc").name);
        intent.putExtra(StartProcessKey.StartTime.key, System.currentTimeMillis());
        intent.putExtra(StartProcessKey.TriggerProcessId.key, Process.myPid());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        Intent intent = (Intent) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.putExtra(StartProcessKey.EntryType.key, PreloadEntryType.Launch.INSTANCE.name);
        intent.putExtra(StartProcessKey.StartTime.key, System.currentTimeMillis());
        intent.putExtra(StartProcessKey.TriggerProcessId.key, Process.myPid());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        Intent intent = (Intent) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.putExtra(StartProcessKey.EntryType.key, new PreloadEntryType.OuterInit("startMonitor").name);
        intent.putExtra(StartProcessKey.StartTime.key, System.currentTimeMillis());
        intent.putExtra(StartProcessKey.TriggerProcessId.key, Process.myPid());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        ObjectSerializer objectSerializer = (ObjectSerializer) obj;
        Intrinsics.checkNotNullParameter(objectSerializer, "$this$null");
        BdpHostInfo hostInfo = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo();
        String appName = hostInfo.getAppName();
        Intrinsics.checkNotNullExpressionValue(appName, "info.appName");
        objectSerializer.key("appName").value(appName);
        String versionCode = hostInfo.getVersionCode();
        Intrinsics.checkNotNullExpressionValue(versionCode, "info.versionCode");
        objectSerializer.key("version").value(versionCode);
        String appId = hostInfo.getAppId();
        Intrinsics.checkNotNullExpressionValue(appId, "info.appId");
        objectSerializer.key("aid").value(appId);
        String channel = hostInfo.getChannel();
        Intrinsics.checkNotNullExpressionValue(channel, "info.channel");
        objectSerializer.key("channel").value(channel);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) throws JSONException {
        JSONObject config = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        Iterator<String> itKeys = config.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj2 = config.get(next);
            String tag = StarkInitializer.INSTANCE.getTAG();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("settings: update config, key: ");
            sb.append(next);
            sb.append(", value: ");
            sb.append(obj2);
            BdpLogger.d(tag, StringBuilderCache.release(sb));
            C472370IXo.LIZJ(C472370IXo.LJFF, obj2, next);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        ObjectSerializer objectSerializer = (ObjectSerializer) obj;
        Intrinsics.checkNotNullParameter(objectSerializer, "$this$null");
        BdpHostInfo hostInfo = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo();
        String appName = hostInfo.getAppName();
        Intrinsics.checkNotNullExpressionValue(appName, "info.appName");
        objectSerializer.key("appName").value(appName);
        String versionCode = hostInfo.getVersionCode();
        Intrinsics.checkNotNullExpressionValue(versionCode, "info.versionCode");
        objectSerializer.key("version").value(versionCode);
        String appId = hostInfo.getAppId();
        Intrinsics.checkNotNullExpressionValue(appId, "info.appId");
        objectSerializer.key("aid").value(appId);
        String channel = hostInfo.getChannel();
        Intrinsics.checkNotNullExpressionValue(channel, "info.channel");
        objectSerializer.key("channel").value(channel);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        BdpTitleBar create = (BdpTitleBar) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        return new BdpTitleBar.TitleBarConfig(get$arr$(17), get$arr$(18), get$arr$(19), get$arr$(20), get$arr$(21), get$arr$(22), get$arr$(23), get$arr$(24), get$arr$(25), new ALambdaS895S0100000_11(create, 11));
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        MatchResult it = (MatchResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.getGroupValues().get(1));
        sb.append('\"');
        sb.append(it.getGroupValues().get(2));
        sb.append('\"');
        sb.append(it.getGroupValues().get(3));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        BdpTitleBar create = (BdpTitleBar) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        return new BdpTitleBar.TitleBarConfig(get$arr$(17), get$arr$(18), get$arr$(19), get$arr$(20), get$arr$(21), get$arr$(22), get$arr$(23), get$arr$(24), get$arr$(25), new ALambdaS895S0100000_11(create, 153));
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS364S0000000_11 aFLambdaS364S0000000_11, Object obj) {
        ObjectSerializer objectSerializer = (ObjectSerializer) obj;
        Intrinsics.checkNotNullParameter(objectSerializer, "$this$null");
        BdpHostInfo hostInfo = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo();
        String appName = hostInfo.getAppName();
        Intrinsics.checkNotNullExpressionValue(appName, "info.appName");
        objectSerializer.key("appName").value(appName);
        String versionCode = hostInfo.getVersionCode();
        Intrinsics.checkNotNullExpressionValue(versionCode, "info.versionCode");
        objectSerializer.key("version").value(versionCode);
        String appId = hostInfo.getAppId();
        Intrinsics.checkNotNullExpressionValue(appId, "info.appId");
        objectSerializer.key("aid").value(appId);
        String channel = hostInfo.getChannel();
        Intrinsics.checkNotNullExpressionValue(channel, "info.channel");
        objectSerializer.key("channel").value(channel);
        if (((BdpSaasService) BdpManager.getInst().getService(BdpSaasService.class)).isSaas()) {
            objectSerializer.key("isSaas").value(String.valueOf(((BdpSaasService) BdpManager.getInst().getService(BdpSaasService.class)).isSaas()));
        }
        return Unit.INSTANCE;
    }
}
