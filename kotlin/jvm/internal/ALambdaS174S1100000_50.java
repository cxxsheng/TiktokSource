package kotlin.jvm.internal;

import X.AbstractC2383301IBh;
import X.C0IV2;
import X.C1095770eVo;
import X.C1139780fen;
import X.C1526580pif;
import X.C1527070pjS;
import X.C16KL;
import X.C1881870yxi;
import X.C1F00;
import X.C1F0X;
import X.C1F6D;
import X.C1FOJ;
import X.C1G53;
import X.C2302161Ex9;
import X.C2303441EzD;
import X.C2305631F6o;
import X.C2305661F6r;
import X.C2305681F6t;
import X.C2305691F6u;
import X.C2313261FZx;
import X.C2313271FZy;
import X.C2315271FdC;
import X.C2324941Fsn;
import X.C2325021Fsv;
import X.C2325971FuS;
import X.C2377521HvP;
import X.C743850Szs;
import X.C784920Ujv;
import X.C950870ak6;
import X.C956230ask;
import X.InterfaceC1101290eei;
import X.InterfaceC2306071F8g;
import X.InterfaceC2326041FuZ;
import X.InterfaceC2326081Fud;
import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import androidx.core.view.MotionEventCompat;
import com.airbnb.lottie.LottieComposition;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.android.btm.impl.util.BtmFormatUtils;
import com.bytedance.android.ecom.bcm.track.impl.setting.Setting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeLynxKitInitParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.salamander.anniex.SLAnnieXMonitor;
import com.im.platform.PlatformAbility;
import com.lynx.tasm.LynxError;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.BehaviorAIDelegate;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.content.HistoryReceiveTextDataItem;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.sessionlist.IBusinessSessionProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import com.ss.android.ugc.aweme.setting.CameraPositionConfig;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.specact.interactVideo.LottieViewEntrance;
import com.ss.android.ugc.aweme.specact.pendant.view.OptimizedLottieAnimationView;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobRecListModule;
import com.ss.android.ugc.aweme.template.MusicBeatTemplateAnchor;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.InfiniCameraPositionTagContainerView;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class ALambdaS174S1100000_50 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1100000_50(C2305691F6u c2305691F6u, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c2305691F6u;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1100000_50(InterfaceC2326041FuZ interfaceC2326041FuZ, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC2326041FuZ;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1100000_50(InterfaceC2326081Fud interfaceC2326081Fud, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC2326081Fud;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1100000_50(PageFinder pageFinder, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = pageFinder;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1100000_50(CubeLynxKitInitParams cubeLynxKitInitParams, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = cubeLynxKitInitParams;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1100000_50(FlashMobRecListModule flashMobRecListModule, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = flashMobRecListModule;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1100000_50(MusicBeatTemplateAnchor musicBeatTemplateAnchor, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = musicBeatTemplateAnchor;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1100000_50(InfiniCameraPositionTagContainerView infiniCameraPositionTagContainerView, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniCameraPositionTagContainerView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1100000_50(String str, C2303441EzD c2303441EzD, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c2303441EzD;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1100000_50(String str, SLAnnieXMonitor sLAnnieXMonitor, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = sLAnnieXMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1100000_50(String str, LynxError lynxError, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = lynxError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1100000_50(String str, BehaviorAIDelegate behaviorAIDelegate, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = behaviorAIDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1100000_50(String str, List list, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS174S1100000_50(String str, String str2, Function1<? super CLS, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l1 = str2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) {
        ((Boolean) obj).booleanValue();
        ((Function1) aLambdaS174S1100000_50.l1).invoke(C2377521HvP.LIZ(C1F6D.LJ(aLambdaS174S1100000_50.s0)));
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) {
        C2324941Fsn saveHistoryData = (C2324941Fsn) obj;
        Intrinsics.checkNotNullParameter(saveHistoryData, "$this$saveHistoryData");
        HistoryReceiveTextDataItem historyReceiveTextDataItem = (HistoryReceiveTextDataItem) ((InterfaceC2326081Fud) aLambdaS174S1100000_50.l1);
        return historyReceiveTextDataItem.copy(aLambdaS174S1100000_50.s0, historyReceiveTextDataItem.textPos, historyReceiveTextDataItem.id, historyReceiveTextDataItem.cardId, historyReceiveTextDataItem.limitLine);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) {
        InterfaceC2326081Fud interfaceC2326081Fud = (InterfaceC2326081Fud) obj;
        if (interfaceC2326081Fud instanceof HistoryReceiveTextDataItem) {
            ((InterfaceC2326041FuZ) aLambdaS174S1100000_50.l1).LJIL(new ALambdaS174S1100000_50(interfaceC2326081Fud, aLambdaS174S1100000_50.s0, 15));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) {
        PlatformAbility.LIZIZ.getBizSession().LIZLLL((Context) aLambdaS174S1100000_50.l1, (IBusinessSessionProxy) obj, aLambdaS174S1100000_50.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) {
        PlatformAbility.LIZIZ.getBizSession().LIZLLL((Context) aLambdaS174S1100000_50.l1, (IBusinessSessionProxy) obj, aLambdaS174S1100000_50.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) {
        IAnnieXLifeCycle it = (IAnnieXLifeCycle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onLoadFailed((AnnieXLynxView) aLambdaS174S1100000_50.l1, aLambdaS174S1100000_50.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.put("finder", C1F00.LIZIZ((PageFinder) aLambdaS174S1100000_50.l1));
        jSONObject.put("type", "pageId null");
        jSONObject.put("page", aLambdaS174S1100000_50.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) {
        IAnnieXLifeCycle it = (IAnnieXLifeCycle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPageStart((AnnieXLynxView) aLambdaS174S1100000_50.l1, aLambdaS174S1100000_50.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) {
        IAnnieXLifeCycle it = (IAnnieXLifeCycle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onReceivedError((AnnieXLynxView) aLambdaS174S1100000_50.l1, aLambdaS174S1100000_50.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) {
        AVChallenge aVChallenge = (AVChallenge) obj;
        if (aVChallenge != null) {
            ReadTextEffectScene readTextEffectScene = (ReadTextEffectScene) aLambdaS174S1100000_50.l1;
            readTextEffectScene.P2.put(aLambdaS174S1100000_50.s0, aVChallenge);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C2315271FdC) aLambdaS174S1100000_50.l1).LJ.put(aLambdaS174S1100000_50.s0, Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        Regex regex = BtmFormatUtils.LIZ;
        jSONObject.put("btm", BtmFormatUtils.LJII(((BtmItem) aLambdaS174S1100000_50.l1).getBtm()));
        jSONObject.put("page_name", aLambdaS174S1100000_50.s0);
        jSONObject.put("finder", C1F00.LIZIZ(((BtmItem) aLambdaS174S1100000_50.l1).getPageFinder()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) {
        C1095770eVo result = (C1095770eVo) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        C2305681F6t.LIZ.getClass();
        C2305681F6t.LIZJ = result;
        ((C2305691F6u) aLambdaS174S1100000_50.l1).getClass();
        C2305681F6t.LIZLLL.LIZ(C2305681F6t.LIZIZ, aLambdaS174S1100000_50.s0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("async parseSettingsWithV2Response: ");
        sb.append(aLambdaS174S1100000_50.s0);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.d("HybridSettings", msg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) {
        InterfaceC2306071F8g interfaceC2306071F8g = ((FlashMobRecListModule) aLambdaS174S1100000_50.l1).LIZJ;
        String str = aLambdaS174S1100000_50.s0;
        Intrinsics.checkNotNull(str);
        interfaceC2306071F8g.LIZ(str);
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchFlashMobRecList error : ");
        sb.append(((Throwable) obj).getMessage());
        c743850Szs.LJFF("FlashMobRec", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((AbstractC2383301IBh) aLambdaS174S1100000_50.l1).LIZIZ());
        creativeMobEvent.appendParam("data_type", ((AbstractC2383301IBh) aLambdaS174S1100000_50.l1).LJIILIIL());
        creativeMobEvent.appendParam("tag", aLambdaS174S1100000_50.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceivedError ");
        sb.append(aLambdaS174S1100000_50.s0);
        sb.append(" : ");
        sb.append((LynxError) aLambdaS174S1100000_50.l1);
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceivedError ");
        sb.append(aLambdaS174S1100000_50.s0);
        sb.append(" : ");
        sb.append((LynxError) aLambdaS174S1100000_50.l1);
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start load ");
        sb.append(((C956230ask) aLambdaS174S1100000_50.l1).LIZ.LIZ);
        sb.append(", ");
        sb.append(aLambdaS174S1100000_50.s0);
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start rebind, hit cache ");
        sb.append(((C956230ask) aLambdaS174S1100000_50.l1).LIZ.LIZ);
        sb.append(", ");
        sb.append(aLambdaS174S1100000_50.s0);
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) {
        ((C2302161Ex9) obj).getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("expr hash:");
        sb.append(aLambdaS174S1100000_50.s0.hashCode());
        sb.append(" words:");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default((List) aLambdaS174S1100000_50.l1, null, null, null, 0, null, AFLambdaS410S0000000_50.get$arr$(36), 31, null));
        StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("business session plugin load failed, ");
        sb.append(Log.getStackTraceString(throwable));
        IMLog.LIZ(StringBuilderCache.release(sb));
        String str = aLambdaS174S1100000_50.s0;
        Function1 function1 = (Function1) aLambdaS174S1100000_50.l1;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        function1.invoke(null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("name = ");
        sb2.append(str);
        sb2.append(", apiTime = ");
        sb2.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
        IMLog.LIZ(StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) {
        List<? extends InterfaceC1101290eei> it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C2325971FuS.LJFF(aLambdaS174S1100000_50.s0, "load_more_history_end");
        ((BehaviorAIDelegate) aLambdaS174S1100000_50.l1).LJII().LJIILJJIL(it);
        String str = aLambdaS174S1100000_50.s0;
        BehaviorAIDelegate behaviorAIDelegate = (BehaviorAIDelegate) aLambdaS174S1100000_50.l1;
        String strLIZJ = C2325021Fsv.LIZJ(behaviorAIDelegate.LJIILLIIL);
        String str2 = "";
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        C2325971FuS.LIZJ(strLIZJ, str, "enter_from");
        String strLJFF = C2325021Fsv.LJFF(behaviorAIDelegate.LJIILLIIL);
        if (strLJFF == null) {
            strLJFF = "";
        }
        C2325971FuS.LIZJ(strLJFF, str, "previous_page");
        String strLIZIZ = C2325021Fsv.LIZIZ(behaviorAIDelegate.LJIILLIIL);
        if (strLIZIZ != null) {
            str2 = strLIZIZ;
        }
        C2325971FuS.LIZJ(str2, str, "enter_bot_method");
        C2325971FuS.LIZJ(C2325021Fsv.LJ(behaviorAIDelegate.LJIILLIIL), str, "page_name");
        C2325971FuS.LIZLLL(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) {
        String strLJII;
        LottieComposition it = (LottieComposition) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((LottieViewEntrance) aLambdaS174S1100000_50.l1).LJIIJJI(aLambdaS174S1100000_50.s0);
        LottieViewEntrance lottieViewEntrance = (LottieViewEntrance) aLambdaS174S1100000_50.l1;
        OptimizedLottieAnimationView optimizedLottieAnimationView = lottieViewEntrance.r;
        if (optimizedLottieAnimationView != null) {
            ViewExtensionsKt.LJIIIIZZ(optimizedLottieAnimationView);
            optimizedLottieAnimationView.setRepeatCount(-1);
            optimizedLottieAnimationView.setRepeatMode(1);
            C1FOJ c1foj = lottieViewEntrance.a.LJII;
            if (c1foj != null) {
                strLJII = c1foj.LJII();
            } else {
                strLJII = null;
            }
            optimizedLottieAnimationView.setImageAssetDelegate(new C1139780fen(strLJII));
            optimizedLottieAnimationView.setComposition(it);
            OptimizedLottieAnimationView optimizedLottieAnimationView2 = lottieViewEntrance.r;
            if (optimizedLottieAnimationView2 != null) {
                optimizedLottieAnimationView2.playAnimation();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) {
        C1881870yxi c1881870yxi = (C1881870yxi) obj;
        Context context = ((InfiniCameraPositionTagContainerView) aLambdaS174S1100000_50.l1).getContext();
        InfiniCameraPositionTagContainerView infiniCameraPositionTagContainerView = (InfiniCameraPositionTagContainerView) aLambdaS174S1100000_50.l1;
        boolean z = infiniCameraPositionTagContainerView.s instanceof C1G53;
        String str = aLambdaS174S1100000_50.s0;
        String creationId = infiniCameraPositionTagContainerView.a.getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(creationId, "toString(...)");
        }
        C2313271FZy c2313271FZy = new C2313271FZy(creationId, infiniCameraPositionTagContainerView.a.LJ().getUuid(), c1881870yxi, new C2313261FZx("shoot_position_tag_page", "video_edit_page", str, Integer.valueOf(z ? 1 : 0)));
        String createPageSchema = CameraPositionConfig.INSTANCE.getConfig().getCreatePageSchema();
        if (createPageSchema != null && createPageSchema.length() != 0) {
            ThreadExtensionKt.LIZIZ(new ALambdaS575S0200000_50(context, c2313271FZy, 69));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) {
        String strJoinToString$default;
        ((C2302161Ex9) obj).getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("expr hash:");
        sb.append(aLambdaS174S1100000_50.s0.hashCode());
        sb.append(" commands:");
        List list = (List) aLambdaS174S1100000_50.l1;
        if (list != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, AFLambdaS410S0000000_50.get$arr$(37), 31, null);
        } else {
            strJoinToString$default = null;
        }
        sb.append(strJoinToString$default);
        StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) {
        ((Boolean) obj).booleanValue();
        JSONObject jSONObjectLJ = C1F6D.LJ(aLambdaS174S1100000_50.s0);
        String strLIZ = C1F6D.LIZ(C1F6D.LJI("rawMessage", jSONObjectLJ, C1F6D.LIZLLL()));
        String strLJIIJ = C1F6D.LJIIJ(jSONObjectLJ, "root_cause");
        JSONObject jSONObjectLJI = C1F6D.LJI("context", jSONObjectLJ, C1F6D.LIZLLL());
        C2305631F6o c2305631F6o = new C2305631F6o();
        C2305661F6r c2305661F6r = new C2305661F6r();
        if (strLIZ.length() > 0) {
            c2305661F6r.LIZ = strLIZ;
            c2305631F6o.LIZIZ = c2305661F6r;
        }
        if (strLJIIJ.length() > 0) {
            c2305631F6o.LIZLLL = strLJIIJ;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayListLJIIIIZZ = C1F6D.LJIIIIZZ(jSONObjectLJI);
        int i = 0;
        while (true) {
            Intrinsics.checkNotNullParameter(arrayListLJIIIIZZ, "<this>");
            if (i < arrayListLJIIIIZZ.size()) {
                Object obj2 = arrayListLJIIIIZZ.get(i);
                Intrinsics.checkNotNullExpressionValue(obj2, "contextKeys[i]");
                String str = (String) obj2;
                JSONObject obj3 = C1F6D.LJI(str, jSONObjectLJI, C1F6D.LIZLLL());
                C950870ak6.LIZ.getClass();
                Intrinsics.checkNotNullParameter(obj3, "obj");
                linkedHashMap.put(str, String.valueOf(obj3));
                i++;
            } else {
                c2305631F6o.LJ = linkedHashMap;
                c2305631F6o.LIZJ = System.currentTimeMillis();
                ((SLAnnieXMonitor) aLambdaS174S1100000_50.l1).LJIIL(c2305631F6o, null);
                return null;
            }
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) {
        String str;
        String string;
        BcmRawChain bcmRawChain = (BcmRawChain) obj;
        if (Setting.LIZ.LJIIJ().LIZIZ() == 1 && (!bcmRawChain.getList().isEmpty()) && (str = aLambdaS174S1100000_50.s0) != null && str.length() != 0) {
            if (bcmRawChain.getList().get(0).getBtm() != null && (!Intrinsics.areEqual(r1.getBtm(), ((C2303441EzD) aLambdaS174S1100000_50.l1).LIZ()))) {
                String str2 = aLambdaS174S1100000_50.s0;
                String second = "";
                if (str2 != null) {
                    try {
                        BtmSetting btmSetting = BtmSetting.LIZLLL;
                        if (btmSetting.LIZIZ().LIZJ().LJIIL()) {
                            ConcurrentHashMap<String, Pair<String, String>> concurrentHashMap = C0IV2.LIZ;
                            Pair<String, String> pair = concurrentHashMap.get(str2);
                            if (pair == null) {
                                if (btmSetting.LIZIZ().LIZJ().LJJI() != 1) {
                                    string = "";
                                } else {
                                    AtomicLong atomicLong = C1F0X.LIZ;
                                    string = UUID.randomUUID().toString();
                                    Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
                                }
                                second = C1F0X.LIZ(string, null);
                                concurrentHashMap.put(str2, new Pair<>(string, second));
                            } else {
                                second = pair.getSecond();
                            }
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.bt.im.pag.PreDefinedBtmShowIdManager", "getPreDefinedBtmShowIdByToken", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                if (second.length() > 0) {
                    BcmRawChain.Item item = new BcmRawChain.Item();
                    item.setBtm(((C2303441EzD) aLambdaS174S1100000_50.l1).LIZ());
                    item.LIZJ = second;
                    bcmRawChain.getList().add(0, item);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS174S1100000_50 aLambdaS174S1100000_50, Object obj) {
        PoiSetting poiSettingLIZ;
        IPoiService iPoiServiceLLJJJJLIIL;
        C1526580pif newInstance = (C1526580pif) obj;
        Intrinsics.checkNotNullParameter(newInstance, "$this$newInstance");
        newInstance.LJIILL = ((CubeLynxKitInitParams) aLambdaS174S1100000_50.l1).getEnableSyncFlush();
        newInstance.LJIJJLI = Boolean.TRUE;
        if (((CubeLynxKitInitParams) aLambdaS174S1100000_50.l1).getFontScale() != null) {
            newInstance.LJIIJJI = ((CubeLynxKitInitParams) aLambdaS174S1100000_50.l1).getFontScale();
        }
        newInstance.LJIILLIIL = ((CubeLynxKitInitParams) aLambdaS174S1100000_50.l1).getReadResourceInfoInMainThread();
        newInstance.LJIIZILJ = ((CubeLynxKitInitParams) aLambdaS174S1100000_50.l1).getRenderTemplateInMainThread();
        C1527070pjS c1527070pjS = new C1527070pjS();
        CubeLynxKitInitParams cubeLynxKitInitParams = (CubeLynxKitInitParams) aLambdaS174S1100000_50.l1;
        c1527070pjS.LIZ = Boolean.valueOf(cubeLynxKitInitParams.getLynxAsyncLayoutParam().getPresetSafePoint());
        c1527070pjS.LIZIZ = Integer.valueOf(cubeLynxKitInitParams.getLynxAsyncLayoutParam().getThreadStrategy());
        newInstance.LIZ = c1527070pjS;
        newInstance.LJIIJ = Integer.valueOf(((CubeLynxKitInitParams) aLambdaS174S1100000_50.l1).getLayoutParams().widthSpec());
        newInstance.LJIIIZ = Integer.valueOf(((CubeLynxKitInitParams) aLambdaS174S1100000_50.l1).getLayoutParams().heightSpec());
        newInstance.LJIJ = new ALambdaS934S0100000_50((CubeLynxKitInitParams) aLambdaS174S1100000_50.l1, 94);
        if ((Intrinsics.areEqual(aLambdaS174S1100000_50.s0, "poi_detail") || Intrinsics.areEqual(aLambdaS174S1100000_50.s0, "poi_detail_ng")) && (poiSettingLIZ = C16KL.LIZ()) != null && (poiSettingLIZ.LJIIZILJ() & 4) != 0) {
            String groupName = ((CubeLynxKitInitParams) aLambdaS174S1100000_50.l1).getLynxGroupModel().getGroupName();
            boolean shareGroup = ((CubeLynxKitInitParams) aLambdaS174S1100000_50.l1).getLynxGroupModel().getShareGroup();
            boolean enableCanvas = ((CubeLynxKitInitParams) aLambdaS174S1100000_50.l1).getLynxGroupModel().getEnableCanvas();
            String[] jsPaths = ((CubeLynxKitInitParams) aLambdaS174S1100000_50.l1).getLynxGroupModel().getJsPaths();
            Intrinsics.checkNotNullParameter(groupName, "groupName");
            newInstance.LIZIZ(groupName, shareGroup, enableCanvas, jsPaths, false);
        }
        if (Intrinsics.areEqual(aLambdaS174S1100000_50.s0, "goods_detail") && (iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL()) != null && iPoiServiceLLJJJJLIIL.LLILZLL()) {
            String groupName2 = ((CubeLynxKitInitParams) aLambdaS174S1100000_50.l1).getLynxGroupModel().getGroupName();
            boolean shareGroup2 = ((CubeLynxKitInitParams) aLambdaS174S1100000_50.l1).getLynxGroupModel().getShareGroup();
            boolean enableCanvas2 = ((CubeLynxKitInitParams) aLambdaS174S1100000_50.l1).getLynxGroupModel().getEnableCanvas();
            String[] jsPaths2 = ((CubeLynxKitInitParams) aLambdaS174S1100000_50.l1).getLynxGroupModel().getJsPaths();
            Intrinsics.checkNotNullParameter(groupName2, "groupName");
            newInstance.LIZIZ(groupName2, shareGroup2, enableCanvas2, jsPaths2, false);
        }
        if (Intrinsics.areEqual(aLambdaS174S1100000_50.s0, "poi_feed_card")) {
            newInstance.LIZJ(((CubeLynxKitInitParams) aLambdaS174S1100000_50.l1).getLynxGroupModel().getGroupName(), ((CubeLynxKitInitParams) aLambdaS174S1100000_50.l1).getLynxGroupModel().getShareGroup(), ((CubeLynxKitInitParams) aLambdaS174S1100000_50.l1).getLynxGroupModel().getEnableCanvas(), ((CubeLynxKitInitParams) aLambdaS174S1100000_50.l1).getLynxGroupModel().getJsPaths(), ((CubeLynxKitInitParams) aLambdaS174S1100000_50.l1).getLynxGroupModel().getEnableDynamicV8(), ((CubeLynxKitInitParams) aLambdaS174S1100000_50.l1).getLynxGroupModel().getEnableCanvasOptimize(), Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$24(kotlin.jvm.internal.ALambdaS174S1100000_50 r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS174S1100000_50.invoke$24(kotlin.jvm.internal.ALambdaS174S1100000_50, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1100000_50(C956230ask c956230ask, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c956230ask;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1100000_50(AnnieXLynxView annieXLynxView, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = annieXLynxView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1100000_50(Context context, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1100000_50(BtmItem btmItem, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = btmItem;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1100000_50(AbstractC2383301IBh abstractC2383301IBh, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = abstractC2383301IBh;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1100000_50(C2315271FdC c2315271FdC, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c2315271FdC;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1100000_50(LottieViewEntrance lottieViewEntrance, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = lottieViewEntrance;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1100000_50(ReadTextEffectScene readTextEffectScene, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = readTextEffectScene;
        this.s0 = str;
    }
}
