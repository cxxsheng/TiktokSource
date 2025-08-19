package com.bytedance.android.livesdk.player.layout;

import X.C04YG;
import X.C0PB5;
import X.C0PL0;
import X.C670380QBd;
import X.C670390QBe;
import X.C906210Za4;
import X.InterfaceC1618680s7D;
import X.InterfaceC1702406ep;
import X.InterfaceC647460PKz;
import Y.AConsumerS102S0100000_15;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.WtnPlayCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS43S0100100_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class MiniPlayPlayerLayoutManager implements ILivePlayerLayoutManager {
    public ILivePlayerPosition b;
    public boolean e;
    public C0PB5 f;
    public boolean g;
    public final Boolean a = new SSettingKey<Boolean>() { // from class: X.0Ooy
        {
            Boolean bool = Boolean.FALSE;
        }
    }.getValue();
    public Pair<String, Long> c = new Pair<>("ts", 0L);
    public final CompositeDisposable d = new CompositeDisposable();
    public final MiniPlayPlayerLayoutManager$giftSendResultListener$1 h = new InterfaceC647460PKz() { // from class: com.bytedance.android.livesdk.player.layout.MiniPlayPlayerLayoutManager$giftSendResultListener$1
        @Override // X.InterfaceC647460PKz
        public final void LIZ(C0PL0 result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result.LIZIZ) {
                long jCurrentTimeMillis = LiveNtpUtil.currentTimeMillis();
                Observable<Long> observableInterval = Observable.interval(1L, TimeUnit.SECONDS);
                Intrinsics.checkNotNullExpressionValue(observableInterval, "interval(...)");
                RxUtilKt.LIZIZ(RxUtilKt.LJ(observableInterval).take(10L).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS43S0100100_15(this.LIZ, jCurrentTimeMillis, 24), 317), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(260), 317)), this.LIZ.d);
            }
        }
    };

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void LIZ() {
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final String getLayoutName() {
        return "小玩法投屏：画面居中布局";
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void onLayout(ByteBuffer byteBuffer, LivePlayerLayoutContext layoutContext, String from) {
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        Intrinsics.checkNotNullParameter(from, "from");
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final boolean shouldDeal(ByteBuffer byteBuffer, LivePlayerLayoutContext layoutContext) {
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        return false;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void reset() {
        this.b = null;
        IGiftCoreService iGiftCoreService = (IGiftCoreService) ServiceManager.getService(IGiftCoreService.class);
        if (iGiftCoreService != null) {
            iGiftCoreService.removeGiftSendResultListener(this.h);
        }
        this.d.clear();
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void init(ILivePlayerPosition playPosition) {
        Intrinsics.checkNotNullParameter(playPosition, "playPosition");
        this.b = playPosition;
        ALogger.i("MiniPlayPlayerLayoutManager", "init");
        IGiftCoreService iGiftCoreService = (IGiftCoreService) ServiceManager.getService(IGiftCoreService.class);
        if (iGiftCoreService != null) {
            iGiftCoreService.addGiftSendResultListener(this.h);
        }
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final boolean shouldDeal(String str, LivePlayerLayoutContext layoutContext) {
        Pair<String, Long> pair;
        long jCurrentTimeMillis;
        C0PB5 c0pb5;
        InterfaceC1618680s7D value;
        boolean zOe;
        Boolean boolValueOf;
        MutableLiveData<C906210Za4> wtnPlayEvent;
        boolean zOe2;
        C906210Za4 value2;
        ILivePlayerClient currentClient;
        C906210Za4 value3;
        InterfaceC1702406ep<InterfaceC1618680s7D> interfaceC1702406epNl1;
        IRoomEventHub eventHub;
        InterfaceC1702406ep<InterfaceC1618680s7D> interfaceC1702406epNl12;
        String strSubstring = str;
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        if (strSubstring == null) {
            return false;
        }
        InterfaceC1618680s7D value4 = null;
        if (!StringsKt__StringsKt.contains$default((CharSequence) strSubstring, (CharSequence) "ts", false, 2, (Object) null)) {
            pair = new Pair<>("ts", 0L);
        } else {
            try {
                JSONObject jSONObject = new JSONObject(strSubstring);
                long jOptLong = jSONObject.optLong("ts");
                if (jSONObject.has("tt_ntp") && jSONObject.optInt("tt_ntp") == 1) {
                    jCurrentTimeMillis = LiveNtpUtil.currentTimeMillis();
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                pair = TuplesKt.to(String.valueOf(jCurrentTimeMillis - jOptLong), Long.valueOf(jCurrentTimeMillis));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pl.lay.min104", "calculateSeiDelay", "java/lang/Exception", ProfileManager.VERSION);
                pair = new Pair<>("ts", 0L);
            }
        }
        this.c = pair;
        int videoWidth = layoutContext.getVideoWidth();
        int videoHeight = layoutContext.getVideoHeight();
        if (videoWidth == 0 || videoHeight == 0 || !layoutContext.isPortrait()) {
            return false;
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) strSubstring, (CharSequence) "key_game_in_cast", false, 2, (Object) null)) {
            try {
                String strSubstring2 = strSubstring.substring(0, 4);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                if (Intrinsics.areEqual(strSubstring2, "JSON")) {
                    strSubstring = strSubstring.substring(4);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
                JSONObject jSONObject2 = new JSONObject(JSONObjectProtectorUtils.getString(new JSONObject(strSubstring), "key_game_in_cast"));
                boolean z = JSONObjectProtectorUtils.getBoolean(jSONObject2, "key_game_in_cast");
                double dOptDouble = jSONObject2.optDouble("game_ratio");
                String strOptString = jSONObject2.optString("render_mode");
                String strOptString2 = jSONObject2.optString("wtn_push_stream");
                Intrinsics.checkNotNull(strOptString);
                Intrinsics.checkNotNull(strOptString2);
                c0pb5 = new C0PB5(strOptString, (float) dOptDouble, strOptString2, z);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.pl.lay.min104", "pasei", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            c0pb5 = null;
        }
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702406epNl12 = roomContextLIZLLL.nl1()) != null) {
            value = interfaceC1702406epNl12.getValue();
        } else {
            value = null;
        }
        if (!(value instanceof InterfaceC1618680s7D)) {
            value = null;
        }
        if (value != null) {
            zOe = value.oe(6);
        } else {
            zOe = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("in cast = ");
        if (c0pb5 != null) {
            boolValueOf = Boolean.valueOf(c0pb5.LIZ);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", last state = ");
        sb.append(this.e);
        ALogger.i("MiniPlayPlayerLayoutManager", StringBuilderCache.release(sb));
        if (c0pb5 != null) {
            C670390QBe.LIZ = c0pb5.LIZ;
            this.e = c0pb5.LIZ;
            this.f = c0pb5;
            String str2 = c0pb5.LIZLLL;
            ILivePlayerClient currentClient2 = LivePlatformPlayerManager.getCurrentClient();
            if (currentClient2 != null && (eventHub = currentClient2.getEventHub()) != null) {
                wtnPlayEvent = eventHub.getWtnPlayEvent();
            } else {
                wtnPlayEvent = null;
            }
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL2 != null && (interfaceC1702406epNl1 = roomContextLIZLLL2.nl1()) != null) {
                value4 = interfaceC1702406epNl1.getValue();
            }
            if ((value4 instanceof InterfaceC1618680s7D) && value4 != null) {
                zOe2 = value4.oe(6);
            } else {
                zOe2 = false;
            }
            if (str2.length() > 0 && this.a.booleanValue() && zOe2) {
                if (wtnPlayEvent == null || (value3 = wtnPlayEvent.getValue()) == null || value3.LIZ != 2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("switchToWtnStream, streamId ");
                    sb2.append(str2);
                    ALogger.i("MiniPlayPlayerLayoutManager", StringBuilderCache.release(sb2));
                    C670380QBd c670380QBd = new C670380QBd(str2);
                    ILivePlayerClient currentClient3 = LivePlatformPlayerManager.getCurrentClient();
                    if (currentClient3 != null) {
                        currentClient3.switchToWtnPlay(c670380QBd, new WtnPlayCallback() { // from class: X.0KG0
                            @Override // com.bytedance.android.livesdkapi.roomplayer.WtnPlayCallback
                            public final void onFail(String reason) {
                                Intrinsics.checkNotNullParameter(reason, "reason");
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("switchToWtnStream, wtn play fail, reason ");
                                sb3.append(reason);
                                ALogger.i("MiniPlayPlayerLayoutManager", StringBuilderCache.release(sb3));
                            }

                            @Override // com.bytedance.android.livesdkapi.roomplayer.WtnPlayCallback
                            public final void onSuccess(String str3, HashMap<String, Object> info) {
                                Intrinsics.checkNotNullParameter(info, "info");
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("switchToWtnStream, wtn play success, streamId ");
                                sb3.append(str3);
                                ALogger.i("MiniPlayPlayerLayoutManager", StringBuilderCache.release(sb3));
                            }
                        });
                    }
                }
            } else {
                ALogger.i("MiniPlayPlayerLayoutManager", "switchToWtnStream, cancel wtn play");
                if (wtnPlayEvent != null && (value2 = wtnPlayEvent.getValue()) != null && value2.LIZ == 2 && (currentClient = LivePlatformPlayerManager.getCurrentClient()) != null) {
                    currentClient.closeWtnPlay();
                }
            }
        }
        if (this.e || zOe) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void onLayout(String str, LivePlayerLayoutContext layoutContext, String from) {
        ILivePlayerPosition iLivePlayerPosition;
        String str2;
        int i;
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLayout, sei ");
        sb.append(str);
        ALogger.i("MiniPlayPlayerLayoutManager", StringBuilderCache.release(sb));
        if (this.e && (iLivePlayerPosition = this.b) != null) {
            C0PB5 c0pb5 = this.f;
            if (c0pb5 != null) {
                str2 = c0pb5.LIZJ;
            } else {
                str2 = null;
            }
            if (Intrinsics.areEqual(str2, "fill")) {
                i = 2;
            } else {
                i = 0;
            }
            if (iLivePlayerPosition.getScaleType() != i || iLivePlayerPosition.getGravity() != 17 || iLivePlayerPosition.getTop() != 0 || iLivePlayerPosition.getBottom() != 0 || iLivePlayerPosition.getLeft() != 0 || iLivePlayerPosition.getRight() != 0) {
                iLivePlayerPosition.setScaleType(i);
                iLivePlayerPosition.setGravity(17);
                iLivePlayerPosition.setTop(0);
                iLivePlayerPosition.setBottom(0);
                iLivePlayerPosition.setLeft(0);
                iLivePlayerPosition.setRight(0);
                iLivePlayerPosition.requestLayout(from);
                this.g = true;
            }
            if (!this.g) {
                iLivePlayerPosition.requestLayout(from);
                this.g = true;
            }
        }
    }
}
