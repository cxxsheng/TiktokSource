package kotlin.jvm.internal;

import X.C075S;
import X.C0UDL;
import X.C1017570cTg;
import X.C1147990fs2;
import X.C1234120i6x;
import X.C1237070iBi;
import X.C1240040iGV;
import X.C1240050iGW;
import X.C1240950iHy;
import X.C1242290iK8;
import X.C1242330iKC;
import X.C1246130iQK;
import X.C1251570iZ6;
import X.C1318500kJ3;
import X.C2188271Adq;
import X.C2194581Ao1;
import X.C502780Jgv;
import X.C941030aUE;
import X.C997103oM;
import X.InterfaceC1162304Zu;
import X.InterfaceC1237080iBj;
import X.InterfaceC1240020iGT;
import X.InterfaceC1241110iIE;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Debug;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.aweme.storage.disk.DiskTrace;
import com.aweme.storage.disk.DiskTraceABConfig;
import com.bytedance.android.ec.host.api.core.api.IECRouterService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastGetPlayInfoCallback;
import com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast.ReplayCastSourceUIDepend;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftMemoryHelper;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.disktracing.DiskAccessKey;
import com.bytedance.ies.ugc.disktracing.DiskMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.jump.ui.UIMessage;
import com.bytedance.timon.douyin.netransdetect.NetSensitiveContentCacheSystem;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.application.MutableTaskList;
import com.ss.android.ugc.aweme.application.base.AwemeAppTaskProvider;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.cache.store.FileDataDepository;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dpf.scenario.MainThreadJankScenario;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailViewModel;
import com.ss.android.ugc.aweme.experiment.MallDeeplinkFinderABV2;
import com.ss.android.ugc.aweme.feed.cache.loader.store.provider.FeedCacheProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.netdetector.fetchfeed.FetchFeedDetectorManager;
import com.ss.android.ugc.aweme.feed.netdetector.fetchfeed.NoNetDetectHelper;
import com.ss.android.ugc.aweme.following.special.SpecialFollowCommitResponse;
import com.ss.android.ugc.aweme.following.special.SpecialFollowServiceImpl;
import com.ss.android.ugc.aweme.lego.landing.LandingPageChecker;
import com.ss.android.ugc.aweme.legoImp.task.ECMallSubsidyBootTask;
import com.ss.android.ugc.aweme.requesttask.p0.FetchUnifiedSettingRequest;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.network.observer.NetworkState;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ALambdaS500S0200000_27 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS500S0200000_27(C1240040iGV c1240040iGV, C1240050iGW c1240050iGW, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1240040iGV;
        this.l0 = c1240050iGW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS500S0200000_27(C1242330iKC c1242330iKC, Map map, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1242330iKC;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS500S0200000_27(C1251570iZ6 c1251570iZ6, TokenCert tokenCert, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1251570iZ6;
        this.l0 = tokenCert;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS500S0200000_27(Activity activity, Uri uri, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS500S0200000_27(Uri uri, Activity activity, int i) {
        super(1);
        this.$t = i;
        this.l1 = uri;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS500S0200000_27(ReplayCastSourceUIDepend replayCastSourceUIDepend, ILiveCastGetPlayInfoCallback iLiveCastGetPlayInfoCallback, int i) {
        super(1);
        this.$t = i;
        this.l1 = replayCastSourceUIDepend;
        this.l0 = iLiveCastGetPlayInfoCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS500S0200000_27(UIMessage uIMessage, InterfaceC1237080iBj interfaceC1237080iBj, int i) {
        super(1);
        this.$t = i;
        this.l1 = uIMessage;
        this.l0 = interfaceC1237080iBj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS500S0200000_27(NetSensitiveContentCacheSystem netSensitiveContentCacheSystem, C1246130iQK c1246130iQK, int i) {
        super(1);
        this.$t = i;
        this.l1 = netSensitiveContentCacheSystem;
        this.l0 = c1246130iQK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS500S0200000_27(Aweme aweme, C1318500kJ3 c1318500kJ3, int i) {
        super(1);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = c1318500kJ3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS500S0200000_27(FetchFeedDetectorManager fetchFeedDetectorManager, Integer num, int i) {
        super(1);
        this.$t = i;
        this.l1 = fetchFeedDetectorManager;
        this.l0 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS500S0200000_27(SpecialFollowServiceImpl specialFollowServiceImpl, SpecialFollowServiceImpl specialFollowServiceImpl2, Function1<? super Result<SpecialFollowCommitResponse>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = specialFollowServiceImpl;
        this.l0 = specialFollowServiceImpl2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS500S0200000_27(Set set, Set<String> set2, FileDataDepository fileDataDepository) {
        super(1);
        this.$t = fileDataDepository;
        this.l0 = set;
        this.l1 = set2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS500S0200000_27(AtomicLong atomicLong, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = atomicLong;
        this.l0 = context;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS500S0200000_27 aLambdaS500S0200000_27, Object obj) {
        String aid;
        String str = (String) obj;
        Aweme aweme = (Aweme) aLambdaS500S0200000_27.l0;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(str, aid)) {
            ((C1318500kJ3) aLambdaS500S0200000_27.l1).LJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS500S0200000_27 aLambdaS500S0200000_27, Object obj) {
        IECRouterService iECRouterService = (IECRouterService) obj;
        C502780Jgv.LIZ.onLogAdEvent("DouyinAdsCommands", "ECRouter open");
        if (iECRouterService != null) {
            Activity activity = (Activity) aLambdaS500S0200000_27.l0;
            Intrinsics.checkNotNull(activity);
            iECRouterService.open(activity, (Uri) aLambdaS500S0200000_27.l1, true, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS500S0200000_27 aLambdaS500S0200000_27, Object obj) {
        String reason = (String) obj;
        Intrinsics.checkNotNullParameter(reason, "reason");
        ((C1251570iZ6) aLambdaS500S0200000_27.l1).getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearClipBoardText, clearPrimaryClip: writeToken:");
        sb.append((TokenCert) aLambdaS500S0200000_27.l0);
        sb.append(", reason:");
        sb.append(reason);
        C1147990fs2.LIZLLL("LuckyHostClipboardConfig", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS500S0200000_27 aLambdaS500S0200000_27, Object obj) {
        String reason = (String) obj;
        Intrinsics.checkNotNullParameter(reason, "reason");
        ((C1251570iZ6) aLambdaS500S0200000_27.l1).getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearClipBoardText, setPrimaryClip: writeToken:");
        sb.append((TokenCert) aLambdaS500S0200000_27.l0);
        sb.append(", reason:");
        sb.append(reason);
        C1147990fs2.LIZLLL("LuckyHostClipboardConfig", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS500S0200000_27 aLambdaS500S0200000_27, Object obj) {
        String reason = (String) obj;
        Intrinsics.checkNotNullParameter(reason, "reason");
        ((C1251570iZ6) aLambdaS500S0200000_27.l1).getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setClipBoardText, getPrimaryClip: readToken:");
        sb.append((TokenCert) aLambdaS500S0200000_27.l0);
        sb.append(", reason:");
        sb.append(reason);
        C1147990fs2.LIZLLL("LuckyHostClipboardConfig", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS500S0200000_27 aLambdaS500S0200000_27, Object obj) {
        String reason = (String) obj;
        Intrinsics.checkNotNullParameter(reason, "reason");
        ((C1251570iZ6) aLambdaS500S0200000_27.l1).getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setClipBoardText, setPrimaryClip: writeToken:");
        sb.append((TokenCert) aLambdaS500S0200000_27.l0);
        sb.append(", reason:");
        sb.append(reason);
        C1147990fs2.LIZLLL("LuckyHostClipboardConfig", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS500S0200000_27 aLambdaS500S0200000_27, Object obj) {
        InterfaceC1241110iIE interfaceC1241110iIE;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Boolean boolValueOf = Boolean.valueOf(!((Set) aLambdaS500S0200000_27.l0).contains(it));
        FileDataDepository fileDataDepository = (FileDataDepository) aLambdaS500S0200000_27.l1;
        if (boolValueOf.booleanValue() && (interfaceC1241110iIE = fileDataDepository.LIZJ) != null) {
            interfaceC1241110iIE.LIZIZ(it);
        }
        return boolValueOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS500S0200000_27 aLambdaS500S0200000_27, Object obj) {
        ((MainThreadJankScenario) aLambdaS500S0200000_27.l1).LJJJIL().LJ("on_main_thread_jank_release", null);
        ((MainThreadJankScenario) aLambdaS500S0200000_27.l1).LJJJIL().LJFF(Boolean.FALSE, "during_main_thread_jank");
        MainThreadJankScenario mainThreadJankScenario = (MainThreadJankScenario) aLambdaS500S0200000_27.l1;
        mainThreadJankScenario.onEvent(mainThreadJankScenario.a, 0, "onMainThreadJankRelease", (Map) aLambdaS500S0200000_27.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS500S0200000_27 aLambdaS500S0200000_27, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((MusicPlaylistDetailViewModel) aLambdaS500S0200000_27.l1).r.postValue(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f116074));
        ((MusicPlaylistDetailViewModel) aLambdaS500S0200000_27.l1).el1((C2194581Ao1) aLambdaS500S0200000_27.l0, false, C2188271Adq.LIZ(0, it));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$19(kotlin.jvm.internal.ALambdaS500S0200000_27 r4, java.lang.Object r5) {
        /*
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r0 = r5.length()
            r3 = 1
            if (r0 <= 0) goto L2c
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.feed.cache.loader.store.provider.FeedCacheProvider r0 = (com.ss.android.ugc.aweme.feed.cache.loader.store.provider.FeedCacheProvider) r0
            java.lang.Object r2 = r4.l0
            java.util.List r2 = (java.util.List) r2
            r0.getClass()
            int r1 = r2.size()
            int r0 = r0.LIZIZ
            if (r1 >= r0) goto L2c
            boolean r0 = r2.add(r5)
            if (r0 == 0) goto L2c
        L27:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            return r0
        L2c:
            r3 = 0
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS500S0200000_27.invoke$19(kotlin.jvm.internal.ALambdaS500S0200000_27, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS500S0200000_27 aLambdaS500S0200000_27, Object obj) {
        String aid;
        String str = (String) obj;
        Aweme aweme = (Aweme) aLambdaS500S0200000_27.l0;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(str, aid)) {
            C1318500kJ3 c1318500kJ3 = (C1318500kJ3) aLambdaS500S0200000_27.l1;
            if (c1318500kJ3.LJII) {
                c1318500kJ3.LJFF(false);
            } else {
                c1318500kJ3.LJFF(true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS500S0200000_27 aLambdaS500S0200000_27, Object obj) {
        if (((EntryController) aLambdaS500S0200000_27.l1).LJJJJLI() != null) {
            Disposable disposableLJJJJLI = ((EntryController) aLambdaS500S0200000_27.l1).LJJJJLI();
            if (disposableLJJJJLI != null) {
                disposableLJJJJLI.dispose();
            }
            ((EntryController) aLambdaS500S0200000_27.l1).LLIILZL(null);
            ((EntryController) aLambdaS500S0200000_27.l1).LJJZ((Map) aLambdaS500S0200000_27.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS500S0200000_27 aLambdaS500S0200000_27, Object obj) {
        InterfaceC1237080iBj interfaceC1237080iBj;
        String str = (String) obj;
        InterfaceC1237080iBj interfaceC1237080iBj2 = (InterfaceC1237080iBj) aLambdaS500S0200000_27.l0;
        WeakReference<InterfaceC1237080iBj> weakReference = C1237070iBi.LIZLLL;
        if (weakReference != null) {
            interfaceC1237080iBj = weakReference.get();
        } else {
            interfaceC1237080iBj = null;
        }
        if (Intrinsics.areEqual(interfaceC1237080iBj2, interfaceC1237080iBj)) {
            C1237070iBi.LIZLLL = null;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("state reset type=");
            sb.append(interfaceC1237080iBj.type());
            StringBuilderCache.release(sb);
        }
        Function1<? super String, Unit> function1 = ((UIMessage) aLambdaS500S0200000_27.l1).LJII;
        if (function1 != null) {
            function1.invoke(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS500S0200000_27 aLambdaS500S0200000_27, Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        C1242330iKC c1242330iKC = new C1242330iKC((C1242290iK8) entry.getValue(), (String) entry.getKey(), (String) entry.getKey());
        ((C1242330iKC) aLambdaS500S0200000_27.l1).LIZ.add(c1242330iKC);
        ((Map) aLambdaS500S0200000_27.l0).put(entry.getKey(), c1242330iKC);
        return c1242330iKC;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS500S0200000_27 aLambdaS500S0200000_27, Object obj) {
        Integer numValueOf;
        String str = (String) obj;
        NetSensitiveContentCacheSystem netSensitiveContentCacheSystem = (NetSensitiveContentCacheSystem) aLambdaS500S0200000_27.l1;
        C1246130iQK c1246130iQK = (C1246130iQK) aLambdaS500S0200000_27.l0;
        if (c1246130iQK != null) {
            numValueOf = Integer.valueOf(c1246130iQK.LIZ());
        } else {
            numValueOf = null;
        }
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("apiId", String.valueOf(numValueOf)));
        netSensitiveContentCacheSystem.getClass();
        NetSensitiveContentCacheSystem.LIZIZ("bluetooth", str, mapMapOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS500S0200000_27 aLambdaS500S0200000_27, Object obj) {
        if (AppMonitor.INSTANCE.isAppBackground() && !DiskTrace.LIZJ && ((AtomicLong) aLambdaS500S0200000_27.l1).get() != -1) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            if ((jCurrentTimeMillis - C997103oM.LIZ.LJIIIIZZ) / 60000 >= 5) {
                if (DiskTrace.LIZLLL == -1) {
                    DiskTrace.LIZLLL = Keva.getRepo("ab_repo_cold_boot").getLong("KEY_DISK_CHECK_TIME", 0L);
                }
                if (jCurrentTimeMillis - DiskTrace.LIZLLL >= 86400000) {
                    DiskTrace.LIZJ = true;
                    Keva.getRepo("ab_repo_cold_boot").storeLong("KEY_DISK_CHECK_TIME", jCurrentTimeMillis);
                    final Context context = (Context) aLambdaS500S0200000_27.l0;
                    final AtomicLong atomicLong = (AtomicLong) aLambdaS500S0200000_27.l1;
                    Task.call(new Callable() { // from class: X.0jiy
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            int i;
                            try {
                                DiskMonitor diskMonitor = C1296150jj0.LIZIZ;
                                if (diskMonitor != null) {
                                    diskMonitor.LJ(true);
                                }
                                if (((Boolean) DiskTraceABConfig.LJ.getValue()).booleanValue()) {
                                    String[] strArrLIZIZ = C1296150jj0.LIZIZ.LIZIZ(context);
                                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                    DiskTrace diskTrace = DiskTrace.LIZ;
                                    Intrinsics.checkNotNull(strArrLIZIZ);
                                    List list = ArraysKt___ArraysKt.toList(strArrLIZIZ);
                                    long j = atomicLong.get();
                                    if (((Boolean) DiskTraceABConfig.LJFF.getValue()).booleanValue()) {
                                        i = 5;
                                    } else {
                                        i = 4;
                                    }
                                    diskTrace.LIZIZ(i, list, j, jCurrentTimeMillis2);
                                    C1296150jj0.LIZ(context);
                                    DiskMonitor diskMonitor2 = C1296150jj0.LIZIZ;
                                    if (diskMonitor2 != null) {
                                        diskMonitor2.LJ(false);
                                    }
                                } else {
                                    ArrayList<DiskAccessKey> arrayListLIZJ = C1296150jj0.LIZIZ.LIZJ(context);
                                    Context context2 = context;
                                    Intrinsics.checkNotNull(arrayListLIZJ);
                                    C1296120jix.LIZIZ(context2, arrayListLIZJ);
                                    HashMap<String, Long> mapLIZIZ = C710802jH.LIZIZ(context);
                                    Context context3 = context;
                                    Intrinsics.checkNotNull(arrayListLIZJ);
                                    Intrinsics.checkNotNull(mapLIZIZ);
                                    JSONObject jSONObjectLIZJ = C1296120jix.LIZJ(context3, arrayListLIZJ, mapLIZIZ);
                                    DiskMonitor diskMonitor3 = C1296150jj0.LIZIZ;
                                    if (diskMonitor3 != null) {
                                        diskMonitor3.LJ(false);
                                    }
                                    long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                                    DiskTrace diskTrace2 = DiskTrace.LIZ;
                                    long j2 = atomicLong.get();
                                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ);
                                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                    diskTrace2.LIZIZ(3, C1296120jix.LJIIJ(((Number) DiskTraceABConfig.LIZIZ.getValue()).intValue(), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString), j2, jCurrentTimeMillis3);
                                    DiskMonitor diskMonitor4 = C1296150jj0.LIZIZ;
                                    if (diskMonitor4 != null) {
                                        diskMonitor4.LJ(true);
                                    }
                                    C1296150jj0.LIZ(context);
                                    DiskMonitor diskMonitor5 = C1296150jj0.LIZIZ;
                                    if (diskMonitor5 != null) {
                                        diskMonitor5.LJ(false);
                                    }
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.aw.sto1.dis4.DiskTrace$init$3$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("error", Log.getStackTraceString(th));
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("expire_data_fail", eventMapBuilderNewBuilder.builder(), "com.aweme.storage.disk.DiskTrace", "com.aweme.storage.disk.DiskTrace$init$3$1", "call", "()V", "0");
                            }
                            return Unit.INSTANCE;
                        }
                    }, Task.BACKGROUND_EXECUTOR);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS500S0200000_27 aLambdaS500S0200000_27, Object obj) {
        LandingPageChecker landingPageChecker;
        Integer numValueOf;
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AwemeAppTaskProvider) aLambdaS500S0200000_27.l1).getClass();
        if (!MallDeeplinkFinderABV2.LIZ() && (landingPageChecker = LandingPageChecker.getInstance()) != null && (numValueOf = Integer.valueOf(landingPageChecker.getLandingPage())) != null && (numValueOf.intValue() == 201 || numValueOf.intValue() == 202)) {
            ((MutableTaskList) aLambdaS500S0200000_27.l0).add(new ECMallSubsidyBootTask(null, null));
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS500S0200000_27 aLambdaS500S0200000_27, Object obj) {
        String requestId;
        boolean zIsRefreshClear;
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processItem: ");
        sb.append(it.getAid());
        StringBuilderCache.release(sb);
        C1240040iGV c1240040iGV = (C1240040iGV) aLambdaS500S0200000_27.l1;
        InterfaceC1240020iGT interfaceC1240020iGT = c1240040iGV.LIZ;
        List<String> list = c1240040iGV.LIZIZ;
        FeedItemList feedItemList = ((C1240050iGW) aLambdaS500S0200000_27.l0).LIZ;
        if (feedItemList != null) {
            requestId = feedItemList.getRequestId();
        } else {
            requestId = null;
        }
        FeedItemList feedItemList2 = ((C1240050iGW) aLambdaS500S0200000_27.l0).LIZ;
        if (feedItemList2 != null) {
            zIsRefreshClear = feedItemList2.isRefreshClear();
        } else {
            zIsRefreshClear = false;
        }
        interfaceC1240020iGT.LLFFF(it, list, requestId, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("isRefreshClear", Boolean.valueOf(zIsRefreshClear))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS500S0200000_27 aLambdaS500S0200000_27, Object obj) {
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("mem_pss_total", String.valueOf(memoryInfo.getTotalPss()));
        linkedHashMap.put("mem_java", memoryInfo.getMemoryStat("summary.java-heap"));
        linkedHashMap.put("mem_native", memoryInfo.getMemoryStat("summary.native-heap"));
        linkedHashMap.put("mem_graphics", memoryInfo.getMemoryStat("summary.graphics"));
        ((GiftMemoryHelper) aLambdaS500S0200000_27.l1).LIZIZ = linkedHashMap;
        Function0 function0 = (Function0) aLambdaS500S0200000_27.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS500S0200000_27 aLambdaS500S0200000_27, Object obj) {
        String strOptString;
        JSONObject jSONObjectOptJSONObject = new JSONObject((String) obj).optJSONObject("video_info");
        if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("data")) != null && strOptString.length() != 0) {
            Video video = ((Aweme) aLambdaS500S0200000_27.l0).getVideo();
            if (video != null) {
                video.setVideoModelStr(strOptString);
            }
            ((Function1) aLambdaS500S0200000_27.l1).invoke(Boolean.TRUE);
        } else {
            C1240950iHy.LIZIZ.error("OfflineDownloadManager", "checkUrlValid() request fallback api error. newVideoModelString is null or empty.", null);
            ((Function1) aLambdaS500S0200000_27.l1).invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS500S0200000_27 aLambdaS500S0200000_27, Object obj) {
        String str = (String) obj;
        Integer numValueOf = null;
        if (StringsKt__StringsJVMKt.startsWith$default(str, "+", false, 2, null)) {
            str = (String) StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"+"}, false, 0, 6, (Object) null).get(1);
        }
        NetSensitiveContentCacheSystem netSensitiveContentCacheSystem = (NetSensitiveContentCacheSystem) aLambdaS500S0200000_27.l1;
        C1246130iQK c1246130iQK = (C1246130iQK) aLambdaS500S0200000_27.l0;
        if (c1246130iQK != null) {
            numValueOf = Integer.valueOf(c1246130iQK.LIZ());
        }
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("apiId", String.valueOf(numValueOf)));
        netSensitiveContentCacheSystem.getClass();
        NetSensitiveContentCacheSystem.LIZIZ("phone_number", str, mapMapOf);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Boolean] */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS500S0200000_27 aLambdaS500S0200000_27, Object obj) {
        IECRouterService iECRouterService = (IECRouterService) obj;
        C502780Jgv.LIZ.onLogAdEvent("DouyinAdsCommands", "ECRouter open");
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue() && validTopActivity != null) {
            if (iECRouterService != null) {
                iECRouterService.open(validTopActivity, (Uri) aLambdaS500S0200000_27.l1, true, false);
            }
        } else if (iECRouterService != null) {
            Activity activity = (Activity) aLambdaS500S0200000_27.l0;
            Intrinsics.checkNotNull(activity);
            iECRouterService.open(activity, (Uri) aLambdaS500S0200000_27.l1, true, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS500S0200000_27 aLambdaS500S0200000_27, Object obj) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String strLIZ;
        C075S c075s;
        C941030aUE c941030aUE = (C941030aUE) obj;
        String str = null;
        if (c941030aUE != null && (c075s = (C075S) c941030aUE.data) != null) {
            strLIZ = c075s.LIZ();
        } else {
            strLIZ = null;
        }
        if (strLIZ != null) {
            try {
                byte[] bArrDecode = Base64.decode(strLIZ, 0);
                Charset charset = Charsets.UTF_8;
                byte[] bytes = "vs_show_zxcvbnm_98765431".getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "AES");
                byte[] bytes2 = "vs_asdfdbcxzxs74".getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                IvParameterSpec ivParameterSpec = new IvParameterSpec(bytes2);
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
                cipher.init(2, secretKeySpec, ivParameterSpec);
                byte[] bArrDoFinal = cipher.doFinal(bArrDecode);
                Intrinsics.checkNotNull(bArrDoFinal);
                str = new String(bArrDoFinal, charset);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vs_.ba.uti.rep72", "aedec1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DecryptUtil.decrypt() :\n ");
                sb.append(e);
                ALogger.e("OPEN_LIVE_GAME", StringBuilderCache.release(sb));
            }
        }
        Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), str, (Class<Object>) Episode.class);
        InterfaceC1162304Zu interfaceC1162304Zu = ((ReplayCastSourceUIDepend) aLambdaS500S0200000_27.l1).LJFF;
        if (interfaceC1162304Zu != null) {
            interfaceC1162304Zu.setValue(objFromJson);
        }
        ((ReplayCastSourceUIDepend) aLambdaS500S0200000_27.l1).LIZIZ((ILiveCastGetPlayInfoCallback) aLambdaS500S0200000_27.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS500S0200000_27 aLambdaS500S0200000_27, Object obj) {
        NetworkState networkState;
        ((Number) obj).longValue();
        FetchFeedDetectorManager fetchFeedDetectorManager = (FetchFeedDetectorManager) aLambdaS500S0200000_27.l1;
        Integer num = (Integer) aLambdaS500S0200000_27.l0;
        synchronized (fetchFeedDetectorManager) {
            if (C1234120i6x.LIZ() || C1234120i6x.LIZIZ()) {
                C0UDL c0udl = fetchFeedDetectorManager.LIZIZ;
                if (c0udl != null && Intrinsics.areEqual(Integer.valueOf(c0udl.hashCode()), num) && (networkState = fetchFeedDetectorManager.LIZJ) != null) {
                    if (C1234120i6x.LIZIZ()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("isNoFeed timerToCheckFeedNull timeout and feed request is null. detectNetworkState:");
                        sb.append(networkState);
                        StringBuilderCache.release(sb);
                        FetchFeedDetectorManager.FeedNullNetNotifyUIHelper feedNullNetNotifyUIHelper = fetchFeedDetectorManager.LJFF;
                        NetworkState networkState2 = fetchFeedDetectorManager.LIZJ;
                        HashMap<String, HashMap<String, Object>> map = fetchFeedDetectorManager.LIZLLL;
                        if (feedNullNetNotifyUIHelper.LIZ(false) && C1234120i6x.LIZIZ() && C1234120i6x.LIZ()) {
                            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0i6z
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Handler handler;
                                    HandlerC1234280i7D handlerC1234280i7D = NoNetDetectHelper.LJII;
                                    if (handlerC1234280i7D != null && handlerC1234280i7D.r != null) {
                                        synchronized (NoNetDetectHelper.LJIIIIZZ) {
                                            Message messageObtain = Message.obtain();
                                            messageObtain.what = 0;
                                            messageObtain.obj = new NoNetDetectHelper.NoNetDetectThrowException("Detector can't find net");
                                            HandlerC1234280i7D handlerC1234280i7D2 = NoNetDetectHelper.LJII;
                                            if (handlerC1234280i7D2 != null && (handler = handlerC1234280i7D2.r) != null) {
                                                try {
                                                    handler.sendMessage(messageObtain);
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.net5.fet2.non6", "thr2nonet1", "java/lang/Exception", ProfileManager.VERSION);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                                }
                                            }
                                        }
                                    }
                                }
                            });
                            C1017570cTg.LIZ(FetchFeedDetectorManager.FeedNullNetNotifyUIHelper.ActionType.SHOW_NO_NET_SCREEN, networkState2, map);
                        }
                    } else if (C1234120i6x.LIZ()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("isInFirstOrLastRecommendFeed timerToCheckFeedNull timeout and feed request is null. detectNetworkState:");
                        sb2.append(networkState);
                        StringBuilderCache.release(sb2);
                        final FetchFeedDetectorManager.FeedNullNetNotifyUIHelper feedNullNetNotifyUIHelper2 = fetchFeedDetectorManager.LJFF;
                        final List<Function1<Boolean, Unit>> showTopNoticeBarUnits = fetchFeedDetectorManager.LJI;
                        NetworkState networkState3 = fetchFeedDetectorManager.LIZJ;
                        HashMap<String, HashMap<String, Object>> map2 = fetchFeedDetectorManager.LIZLLL;
                        feedNullNetNotifyUIHelper2.getClass();
                        Intrinsics.checkNotNullParameter(showTopNoticeBarUnits, "showTopNoticeBarUnits");
                        if (feedNullNetNotifyUIHelper2.LIZ(false) && C1234120i6x.LIZ()) {
                            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.083G
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    feedNullNetNotifyUIHelper2.LIZIZ.set(true);
                                    Iterator<T> it = showTopNoticeBarUnits.iterator();
                                    while (it.hasNext()) {
                                        ((Function1) it.next()).invoke(Boolean.TRUE);
                                    }
                                }
                            });
                            C1017570cTg.LIZ(FetchFeedDetectorManager.FeedNullNetNotifyUIHelper.ActionType.SHOW_BAR, networkState3, map2);
                        }
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("nothing timerToCheckFeedNull timeout and feed request is null. detectNetworkState:");
                        sb3.append(networkState);
                        StringBuilderCache.release(sb3);
                    }
                }
                fetchFeedDetectorManager.LJ = null;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$24(kotlin.jvm.internal.ALambdaS500S0200000_27 r3, java.lang.Object r4) {
        /*
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            if (r0 == 0) goto L87
            r0 = r4
            com.ss.android.ugc.aweme.base.api.exceptions.ApiException r0 = (com.ss.android.ugc.aweme.base.api.exceptions.ApiException) r0
            int r1 = r0.getErrorCode()
        Ld:
            java.lang.Object r0 = r3.l1
            com.ss.android.ugc.aweme.following.special.SpecialFollowServiceImpl r0 = (com.ss.android.ugc.aweme.following.special.SpecialFollowServiceImpl) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            r0.getClass()
            if (r2 == 0) goto L84
            int r1 = r2.intValue()
            r0 = 4
            if (r1 == r0) goto L84
            int r1 = r2.intValue()
            r0 = 5
            if (r1 != r0) goto L56
            java.lang.String r1 = "服务器出错啦，请稍后重试"
        L2a:
            java.lang.Object r0 = r3.l1
            com.ss.android.ugc.aweme.following.special.SpecialFollowServiceImpl r0 = (com.ss.android.ugc.aweme.following.special.SpecialFollowServiceImpl) r0
            r0.LIZLLL(r1)
            android.content.Context r0 = X.C817760Vvn.LIZ()
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r0, r1)
            r0.show()
            java.lang.Object r1 = r3.l0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            if (r1 == 0) goto L53
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            kotlin.Result r0 = kotlin.Result.m1865boximpl(r0)
            r1.invoke(r0)
        L53:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L56:
            int r1 = r2.intValue()
            r0 = 2075(0x81b, float:2.908E-42)
            if (r1 != r0) goto L61
            java.lang.String r1 = "特别关注人数已达上限，请取消部分后重试"
            goto L2a
        L61:
            int r1 = r2.intValue()
            r0 = 3002307(0x2dcfc3, float:4.207128E-39)
            if (r1 != r0) goto L6d
            java.lang.String r1 = "朋友不能特别关注"
            goto L2a
        L6d:
            int r1 = r2.intValue()
            r0 = 3002308(0x2dcfc4, float:4.20713E-39)
            if (r1 != r0) goto L79
            java.lang.String r1 = "未关注的人不能特别关注，请先关注 Ta "
            goto L2a
        L79:
            int r1 = r2.intValue()
            r0 = 2149(0x865, float:3.011E-42)
            if (r1 != r0) goto L84
            java.lang.String r1 = "操作太快啦，请稍后重试"
            goto L2a
        L84:
            java.lang.String r1 = "服务器开小差啦，请稍后重试"
            goto L2a
        L87:
            r1 = -1
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS500S0200000_27.invoke$24(kotlin.jvm.internal.ALambdaS500S0200000_27, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$25(kotlin.jvm.internal.ALambdaS500S0200000_27 r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS500S0200000_27.invoke$25(kotlin.jvm.internal.ALambdaS500S0200000_27, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS500S0200000_27(GiftMemoryHelper giftMemoryHelper, GiftMemoryHelper giftMemoryHelper2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = giftMemoryHelper;
        this.l0 = giftMemoryHelper2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS500S0200000_27(MainThreadJankScenario mainThreadJankScenario, MainThreadJankScenario mainThreadJankScenario2, Map<String, ? extends Object> map) {
        super(1);
        this.$t = map;
        this.l1 = mainThreadJankScenario;
        this.l0 = mainThreadJankScenario2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS500S0200000_27(Function1 function1, Function1<? super Boolean, Unit> function12, Aweme aweme) {
        super(1);
        this.$t = aweme;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS500S0200000_27(MusicPlaylistDetailViewModel musicPlaylistDetailViewModel, C2194581Ao1 c2194581Ao1, int i) {
        super(1);
        this.$t = i;
        this.l1 = musicPlaylistDetailViewModel;
        this.l0 = c2194581Ao1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS500S0200000_27(EntryController entryController, EntryController entryController2, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l1 = entryController;
        this.l0 = entryController2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS500S0200000_27(AwemeAppTaskProvider awemeAppTaskProvider, MutableTaskList mutableTaskList, int i) {
        super(1);
        this.$t = i;
        this.l1 = awemeAppTaskProvider;
        this.l0 = mutableTaskList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS500S0200000_27(FetchUnifiedSettingRequest fetchUnifiedSettingRequest, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = fetchUnifiedSettingRequest;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS500S0200000_27(FeedCacheProvider feedCacheProvider, FeedCacheProvider feedCacheProvider2, List<String> list) {
        super(1);
        this.$t = list;
        this.l1 = feedCacheProvider;
        this.l0 = feedCacheProvider2;
    }
}
