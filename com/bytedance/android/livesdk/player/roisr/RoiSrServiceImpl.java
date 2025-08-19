package com.bytedance.android.livesdk.player.roisr;

import X.C0ZP4;
import X.C670280QAt;
import X.C903370ZPg;
import X.C907680ZcR;
import X.C907690ZcS;
import X.C907700ZcT;
import Y.AObjectS67S0200000_6;
import android.graphics.RectF;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class RoiSrServiceImpl implements IRoiSrService {
    public static final C907700ZcT Companion = new Object() { // from class: X.0ZcT
    };
    public Boolean enable;
    public int lastResult;
    public final RoiSrServiceImpl$playerEventObserver$1 playerEventObserver;
    public String targetScene;
    public boolean forceClose = new SSettingKey<C903370ZPg>() { // from class: X.0ZPh
        {
            new C903370ZPg();
            new C903370ZPg();
        }
    }.getValue().LIZIZ;
    public long defaultColor = 522267903;
    public boolean checkLinkState = true;

    private final void registerPlayerCreateEvent() {
        LivePlayer.playerService().registerPlayerEventObserver(this.playerEventObserver);
    }

    @Override // com.bytedance.android.livesdk.player.roisr.IRoiSrService
    public void init() {
        registerPlayerCreateEvent();
        registerLogFilter();
        ALogger.d("RoiSrServiceImpl", "init");
    }

    private final void registerLogFilter() {
        if (C907690ZcS.LIZ.getValue().LIZIZ) {
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, AFLambdaS320S0000000_22.get$arr$(562));
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.android.livesdk.player.roisr.RoiSrServiceImpl$playerEventObserver$1] */
    public RoiSrServiceImpl() {
        ServiceManager.registerService(IRoiSrService.class, this);
        this.playerEventObserver = new ILivePlayerEventObserver() { // from class: com.bytedance.android.livesdk.player.roisr.RoiSrServiceImpl$playerEventObserver$1
            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onRelease() {
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onStallEnd() {
                ILivePlayerEventObserver.DefaultImpls.onStallEnd(this);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onStallStart() {
                ILivePlayerEventObserver.DefaultImpls.onStallStart(this);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onStreamTrafficOverUsed(ILivePlayerClient iLivePlayerClient) {
                ILivePlayerEventObserver.DefaultImpls.onStreamTrafficOverUsed(this, iLivePlayerClient);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LIZIZ(State curState) {
                Intrinsics.checkNotNullParameter(curState, "curState");
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LIZLLL(LivePlayerClient player) {
                Intrinsics.checkNotNullParameter(player, "player");
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LIZJ(ILivePlayerClient player) {
                String str;
                Intrinsics.checkNotNullParameter(player, "player");
                this.LIZ.lazyInit();
                if (!Intrinsics.areEqual(this.LIZ.enable, Boolean.TRUE)) {
                    return;
                }
                if (Intrinsics.areEqual("*", this.LIZ.targetScene) || ((str = this.LIZ.targetScene) != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) player.context().LIZIZ.LIZ(), false, 2, (Object) null))) {
                    if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
                        this.LIZ.registerPlayerEvent(player);
                    } else {
                        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS547S0200000_22(this.LIZ, player, 107));
                    }
                }
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LJ(ILivePlayerClient iLivePlayerClient, JSONObject jSONObject) {
                ILivePlayerEventObserver.DefaultImpls.LIZIZ(iLivePlayerClient, jSONObject);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onStreamPreparePlay(ILivePlayerClient iLivePlayerClient, LiveRequest liveRequest) {
                ILivePlayerEventObserver.DefaultImpls.onStreamPreparePlay(this, iLivePlayerClient, liveRequest);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LIZ(State state, String str, C0ZP4 c0zp4) {
                ILivePlayerEventObserver.DefaultImpls.LIZ(state, str, c0zp4);
            }
        };
        this.lastResult = -1;
    }

    public final void lazyInit() {
        long jLongValue;
        Long longOrNull;
        List listSplit$default;
        int iIntValue;
        if (this.enable == null) {
            C907680ZcR value = C907690ZcS.LIZ.getValue();
            Boolean boolValueOf = Boolean.valueOf(value.LIZ);
            this.enable = boolValueOf;
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                String str = value.LIZLLL;
                if (str != null && LoaderUtil.INSTANCE.isNotNullOrEmpty(str) && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
                    Iterator it = listSplit$default.iterator();
                    while (it.hasNext()) {
                        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) it.next());
                        if (intOrNull != null) {
                            iIntValue = intOrNull.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        arrayList.add(Integer.valueOf(iIntValue));
                    }
                    RectF rectF = C670280QAt.LIZ;
                    ArrayList arrayList2 = (ArrayList) C670280QAt.LIZIZ;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                }
                String str2 = value.LJ;
                if (str2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2, 16)) != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = this.defaultColor;
                }
                this.defaultColor = jLongValue;
                this.targetScene = value.LIZJ;
                this.checkLinkState = value.LJFF;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lazyInit:");
            sb.append(this.enable);
            sb.append(',');
            RectF rectF2 = C670280QAt.LIZ;
            sb.append(C670280QAt.LIZIZ);
            sb.append(',');
            sb.append(this.targetScene);
            ALogger.d("RoiSrServiceImpl", StringBuilderCache.release(sb));
        }
    }

    public final void registerPlayerEvent(ILivePlayerClient iLivePlayerClient) {
        iLivePlayerClient.getEventHub().getSeiUpdate().observeForever(new AObjectS67S0200000_6(this, new WeakReference(iLivePlayerClient), 8));
    }

    @Override // com.bytedance.android.livesdk.player.roisr.IRoiSrService
    public void forceClose(boolean z) {
        this.forceClose = z;
        if (z) {
            ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
            RectF rectF = C670280QAt.LIZ;
            update(currentClient, false, C670280QAt.LIZ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("forceClose ");
        sb.append(this.enable);
        ALogger.d("RoiSrServiceImpl", StringBuilderCache.release(sb));
    }

    public final boolean regionCheck(RectF rectF) {
        float f = rectF.left;
        if (f < 0.0f) {
            return false;
        }
        float f2 = rectF.top;
        if (f2 < 0.0f || f > 1.0f || f2 > 1.0f || rectF.right > 1.0f || rectF.bottom > 1.0f || rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSeiUpdate(final java.lang.String r9, final java.lang.ref.WeakReference<com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient> r10) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.roisr.RoiSrServiceImpl.onSeiUpdate(java.lang.String, java.lang.ref.WeakReference):void");
    }

    @Override // com.bytedance.android.livesdk.player.roisr.IRoiSrService
    public void update(ILivePlayerClient iLivePlayerClient, boolean z, RectF region) {
        Intrinsics.checkNotNullParameter(region, "region");
        update(iLivePlayerClient, z, region, Long.valueOf(this.defaultColor));
    }

    public final void updateRoiSr(ILivePlayerClient iLivePlayerClient, boolean z, RectF rectF, Long l) {
        long jLongValue;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = this.defaultColor;
        }
        int iUpdateRoiSr = iLivePlayerClient.updateRoiSr(z, rectF, jLongValue);
        if (iUpdateRoiSr == 0 || iUpdateRoiSr != this.lastResult) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iLivePlayerClient.identifier());
            sb.append(" update region ");
            sb.append(rectF);
            sb.append("  result ");
            sb.append(iUpdateRoiSr);
            ALogger.d("RoiSrServiceImpl", StringBuilderCache.release(sb));
        }
        this.lastResult = iUpdateRoiSr;
    }

    @Override // com.bytedance.android.livesdk.player.roisr.IRoiSrService
    public void update(ILivePlayerClient iLivePlayerClient, boolean z, RectF region, Long l) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(region, "region");
        if (iLivePlayerClient != null && iLivePlayerClient.isSrUsed()) {
            updateRoiSr(iLivePlayerClient, z, region, l);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update reject: ");
        sb.append(iLivePlayerClient);
        sb.append(',');
        sb.append(z);
        sb.append(',');
        sb.append(region);
        sb.append(',');
        sb.append(l);
        sb.append(',');
        if (iLivePlayerClient != null) {
            boolValueOf = Boolean.valueOf(iLivePlayerClient.isSrUsed());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        ALogger.d("RoiSrServiceImpl", StringBuilderCache.release(sb));
    }
}
