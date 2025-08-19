package kotlin.jvm.internal;

import X.AbstractC1478190oSc;
import X.C0CHE;
import X.C1408540meH;
import X.C1428350nAE;
import X.C1460720o0R;
import X.C1464410o6O;
import X.C1465310o7q;
import X.C1465630o8M;
import X.C1465830o8g;
import X.C1478200oSd;
import X.C1478230oSg;
import X.C1929207aJ;
import X.C1929307aK;
import X.InterfaceC1162704Zy;
import android.content.Context;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.AudienceInteractPlayBehavior;
import com.bytedance.android.live.broadcastgame.AudienceMagicBoxBehavior;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils;
import com.bytedance.android.live.broadcastgame.xplay.XplayLog;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ALambdaS19S0300100_30 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS19S0300100_30 aLambdaS19S0300100_30, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check entrance visible failed, ");
        sb.append(th);
        C1465310o7q.LJIIJ("MagicBoxBehavior", StringBuilderCache.release(sb));
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS19S0300100_30.j3;
        C1464410o6O c1464410o6OLIZIZ = ((AudienceMagicBoxBehavior) aLambdaS19S0300100_30.l2).LIZIZ((C1465830o8g) aLambdaS19S0300100_30.l0);
        C1465630o8M c1465630o8MLIZJ = ((AudienceMagicBoxBehavior) aLambdaS19S0300100_30.l2).LIZJ();
        Intrinsics.checkNotNull(th);
        OpenPlatformMonitorUtils.LJFF(c1464410o6OLIZIZ, c1465630o8MLIZJ, 1, false, false, jElapsedRealtime, Integer.valueOf(C1428350nAE.LIZ(th)), "入口可见性请求失败，不展示入口", null, 272);
        ((Function0) aLambdaS19S0300100_30.l1).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS19S0300100_30 aLambdaS19S0300100_30, Object obj) {
        InterfaceC1162704Zy<C0CHE> interfaceC1162704ZyIl1;
        long roomId;
        String ownerUserIdString;
        C1465830o8g c1465830o8g = (C1465830o8g) obj;
        if (c1465830o8g != null) {
            ((AudienceInteractPlayBehavior) aLambdaS19S0300100_30.l2).LJ(c1465830o8g);
            ((AudienceInteractPlayBehavior) aLambdaS19S0300100_30.l2).getClass();
            if (!LiveFlavorUtils.isDouyin) {
                C1465310o7q.LJFF("MagicBoxBehaviorV2", "not support game type");
                ((Function1) aLambdaS19S0300100_30.l1).invoke("not support game type");
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start show toolbar icon, business type: ");
                sb.append(c1465830o8g.LJIILLIIL);
                sb.append(", hideUserEntrance: ");
                sb.append(c1465830o8g.LJIL);
                C1465310o7q.LJFF("MagicBoxBehaviorV2", StringBuilderCache.release(sb));
                ((AudienceInteractPlayBehavior) aLambdaS19S0300100_30.l2).d = c1465830o8g;
                if (Intrinsics.areEqual(c1465830o8g.LJJ, Boolean.TRUE)) {
                    Disposable disposable = ((AudienceInteractPlayBehavior) aLambdaS19S0300100_30.l2).g;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    Function1<? super C1465830o8g, Unit> function1 = ((AudienceInteractPlayBehavior) aLambdaS19S0300100_30.l2).h;
                    if (function1 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sonicPluginMessageReceiver");
                        function1 = null;
                    }
                    function1.invoke(c1465830o8g);
                } else {
                    ((AudienceInteractPlayBehavior) aLambdaS19S0300100_30.l2).LJFF();
                }
                if (!c1465830o8g.LJIL) {
                    ((AudienceInteractPlayBehavior) aLambdaS19S0300100_30.l2).b.lambda$put$1("revenue_interact", Boolean.valueOf(c1465830o8g.LJJIFFI));
                    ((Function0) aLambdaS19S0300100_30.l0).invoke();
                    final long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS19S0300100_30.j3;
                    OpenPlatformMonitorUtils openPlatformMonitorUtils = OpenPlatformMonitorUtils.LIZ;
                    AudienceInteractPlayBehavior audienceInteractPlayBehavior = (AudienceInteractPlayBehavior) aLambdaS19S0300100_30.l2;
                    openPlatformMonitorUtils.LJIIJ(audienceInteractPlayBehavior.LIZJ(audienceInteractPlayBehavior.d), ((AudienceInteractPlayBehavior) aLambdaS19S0300100_30.l2).LIZLLL(), jElapsedRealtime);
                    C1460720o0R.LJ(Long.valueOf(c1465830o8g.LJFF), c1465830o8g.LJIIIIZZ, c1465830o8g.LJIILIIL);
                    final AudienceInteractPlayBehavior audienceInteractPlayBehavior2 = (AudienceInteractPlayBehavior) aLambdaS19S0300100_30.l2;
                    audienceInteractPlayBehavior2.getClass();
                    if (C1408540meH.LIZ.getValue().booleanValue()) {
                        try {
                            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0oBU
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() throws JSONException {
                                    JSONObject jSONObject = new JSONObject();
                                    long j = jElapsedRealtime;
                                    jSONObject.put("service", "ttlive_open_platform_audience_entrance_show");
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("duration", j);
                                    jSONObject.put("metric", jSONObject2);
                                    Context context = audienceInteractPlayBehavior2.a;
                                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                    String strLIZ = C0HQN.LIZ(context, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("storageEntranceShowDuration, path ");
                                    sb2.append(strLIZ);
                                    XplayLog.LIZJ("MagicBoxBehaviorV2", StringBuilderCache.release(sb2));
                                }
                            });
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.aud40", "storageEntranceShowDuration", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    ((IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class)).cacheEntranceVisibility(c1465830o8g.LIZ, 1);
                    ((IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class)).consumeCacheOpenPlatformMessage(c1465830o8g.LIZ, ((AudienceInteractPlayBehavior) aLambdaS19S0300100_30.l2).b);
                    AudienceInteractPlayBehavior audienceInteractPlayBehavior3 = (AudienceInteractPlayBehavior) aLambdaS19S0300100_30.l2;
                    Room room = audienceInteractPlayBehavior3.c;
                    if (room != null) {
                        roomId = room.getRoomId();
                    } else {
                        roomId = 0;
                    }
                    Room room2 = ((AudienceInteractPlayBehavior) aLambdaS19S0300100_30.l2).c;
                    if (room2 == null || (ownerUserIdString = room2.getOwnerUserIdString()) == null) {
                        ownerUserIdString = "";
                    }
                    audienceInteractPlayBehavior3.f = C1478230oSg.LIZ(new C1478200oSd(ownerUserIdString, c1465830o8g.LIZ, roomId, c1465830o8g.LJFF, false, c1465830o8g.LJIIIIZZ));
                    AbstractC1478190oSc abstractC1478190oSc = ((AudienceInteractPlayBehavior) aLambdaS19S0300100_30.l2).f;
                    if (abstractC1478190oSc != null && abstractC1478190oSc.LIZIZ.LIZJ()) {
                        abstractC1478190oSc.LJ();
                    }
                }
                C1929207aJ.w.getClass();
                C1929207aJ c1929207aJLIZ = C1929307aK.LIZ();
                if (c1929207aJLIZ != null && (interfaceC1162704ZyIl1 = c1929207aJLIZ.il1()) != null) {
                    interfaceC1162704ZyIl1.setValue(new C0CHE(c1465830o8g.LIZ, c1465830o8g.LJIIIIZZ, c1465830o8g.LJIIIZ));
                }
            }
        } else {
            ((Function1) aLambdaS19S0300100_30.l1).invoke("ENTRANCE_INVISIBLE");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS19S0300100_30) (LINE:84017155) kotlin.jvm.internal.ALambdaS19S0300100_30.j3 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS19S0300100_30) (LINE:84017157) kotlin.jvm.internal.ALambdaS19S0300100_30.l2 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS19S0300100_30, kotlin.jvm.internal.Lambda] */
    public ALambdaS19S0300100_30(long j, long j2, AudienceMagicBoxBehavior audienceMagicBoxBehavior, C1465830o8g c1465830o8g, Function0<Unit> function0) {
        long j3;
        Object obj;
        lambda.$t = function0;
        lambda.j3 = j3;
        lambda.l2 = obj;
        lambda.l0 = audienceMagicBoxBehavior;
        lambda.l1 = c1465830o8g;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0000: IPUT (r8 I:int), (r2 I:kotlin.jvm.internal.ALambdaS19S0300100_30) (LINE:84082688) kotlin.jvm.internal.ALambdaS19S0300100_30.$t int, block:B:2:0x0000 */
    public ALambdaS19S0300100_30(AudienceInteractPlayBehavior audienceInteractPlayBehavior, AudienceInteractPlayBehavior audienceInteractPlayBehavior2, Function1<? super String, Unit> function1, Function0<Unit> function0, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l2 = audienceInteractPlayBehavior;
        this.l1 = audienceInteractPlayBehavior2;
        this.l0 = function1;
        this.j3 = function0;
    }
}
