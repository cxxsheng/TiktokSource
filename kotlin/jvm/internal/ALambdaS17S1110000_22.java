package kotlin.jvm.internal;

import X.C902140ZKn;
import X.C928510aA2;
import X.InterfaceC948580agP;
import com.bytedance.android.dynamic.UtilsOpenKt;
import com.bytedance.android.dynamic.UtilsReportKt;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.relax.relaxframework.TapEvent;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ALambdaS17S1110000_22 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S1110000_22 aLambdaS17S1110000_22, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.put("type", aLambdaS17S1110000_22.s0);
        jSONObject.put("enter_page", aLambdaS17S1110000_22.z2);
        jSONObject.putOpt("is_jsb", (Boolean) aLambdaS17S1110000_22.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS17S1110000_22 aLambdaS17S1110000_22, Object obj) {
        Throwable th = (Throwable) obj;
        String str = aLambdaS17S1110000_22.s0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadAdAweme, request failed, error: ");
        sb.append(th.getMessage());
        ALog.e(str, StringBuilderCache.release(sb));
        boolean z = aLambdaS17S1110000_22.z2;
        Aweme aweme = (Aweme) aLambdaS17S1110000_22.l1;
        String message = th.getMessage();
        if (message == null) {
            message = "request failed";
        }
        C928510aA2.LIZIZ(1, z, aweme, null, false, message, "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS17S1110000_22 aLambdaS17S1110000_22, Object obj) {
        String enterMethod;
        String str;
        String anchorId;
        Intrinsics.checkNotNullParameter((TapEvent) obj, "<unused var>");
        UtilsOpenKt.LIZ.invoke(aLambdaS17S1110000_22.s0);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from_merge", "live_trend");
        InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS17S1110000_22.l1;
        String str2 = "";
        if (interfaceC948580agP == null || (enterMethod = interfaceC948580agP.getEnterMethod()) == null) {
            enterMethod = "";
        }
        linkedHashMap.put("enter_method", enterMethod);
        InterfaceC948580agP interfaceC948580agP2 = (InterfaceC948580agP) aLambdaS17S1110000_22.l1;
        if (interfaceC948580agP2 != null && (anchorId = interfaceC948580agP2.getAnchorId()) != null) {
            str2 = anchorId;
        }
        linkedHashMap.put("anchor_id", str2);
        if (aLambdaS17S1110000_22.z2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_anchor", str);
        UtilsReportKt.LIZ("livesdk_paidlive_activity_create_click", linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS17S1110000_22 aLambdaS17S1110000_22, Object obj) {
        String currentResolution;
        ILivePlayerClient client;
        if (AudienceVideoResolutionManager.LJI) {
            C902140ZKn c902140ZKn = new C902140ZKn(aLambdaS17S1110000_22.s0, "lock_screen_delay", AudienceVideoResolutionManager.LJI);
            if (aLambdaS17S1110000_22.z2) {
                AudienceVideoResolutionManager audienceVideoResolutionManager = AudienceVideoResolutionManager.LIZ;
                LivePlayerView livePlayerView = (LivePlayerView) aLambdaS17S1110000_22.l1;
                if (livePlayerView == null || (client = livePlayerView.getClient()) == null || (currentResolution = client.getCurrentResolution()) == null) {
                    currentResolution = "origin";
                }
                AudienceVideoResolutionManager.LJIIIIZZ = currentResolution;
                AudienceVideoResolutionManager audienceVideoResolutionManager2 = AudienceVideoResolutionManager.LIZ;
                LivePlayerView livePlayerView2 = (LivePlayerView) aLambdaS17S1110000_22.l1;
                audienceVideoResolutionManager2.getClass();
                AudienceVideoResolutionManager.LJJIIJ(livePlayerView2, c902140ZKn);
            } else {
                RxBus.LIZJ().LIZ(c902140ZKn);
            }
            AudienceVideoResolutionManager audienceVideoResolutionManager3 = AudienceVideoResolutionManager.LIZ;
            AudienceVideoResolutionManager.LJII = true;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS17S1110000_22 r4, java.lang.Object r5) {
        /*
            java.lang.Long r5 = (java.lang.Long) r5
            boolean r0 = com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LJI
            if (r0 != 0) goto L70
            boolean r0 = r4.z2
            r2 = 0
            if (r0 == 0) goto L23
            java.lang.Object r0 = r4.l1
            com.bytedance.android.livesdkapi.roomplayer.LivePlayerView r0 = (com.bytedance.android.livesdkapi.roomplayer.LivePlayerView) r0
            if (r0 == 0) goto L6e
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r0 = r0.getClient()
            if (r0 == 0) goto L6e
            java.lang.String r1 = r0.getCurrentResolution()
        L1b:
            java.lang.String r0 = com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LJIIIIZZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L46
        L23:
            boolean r0 = r4.z2
            if (r0 != 0) goto L70
            com.bytedance.android.live.platformplayer.LivePlatformPlayerManager r0 = com.bytedance.android.live.platformplayer.LivePlatformPlayerManager.INSTANCE
            if (r0 == 0) goto L6c
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r0 = com.bytedance.android.live.platformplayer.LivePlatformPlayerManager.getCurrentClient()
            if (r0 == 0) goto L6c
            java.lang.String r1 = r0.getCurrentResolution()
        L35:
            com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager r0 = com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LIZ
            r0.getClass()
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality r0 = com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LIZLLL
            if (r0 == 0) goto L40
            java.lang.String r2 = r0.sdkKey
        L40:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 != 0) goto L70
        L46:
            X.0ZKn r3 = new X.0ZKn
            java.lang.String r2 = r4.s0
            java.lang.String r1 = "unlock_delay"
            boolean r0 = com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LJI
            r3.<init>(r2, r1, r0)
            boolean r0 = r4.z2
            if (r0 == 0) goto L64
            com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager r1 = com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LIZ
            java.lang.Object r0 = r4.l1
            com.bytedance.android.livesdkapi.roomplayer.LivePlayerView r0 = (com.bytedance.android.livesdkapi.roomplayer.LivePlayerView) r0
            r1.getClass()
            com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LJJIIJ(r0, r3)
        L61:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L64:
            com.bytedance.android.livesdk.rxbus.RxBus r0 = com.bytedance.android.livesdk.rxbus.RxBus.LIZJ()
            r0.LIZ(r3)
            goto L61
        L6c:
            r1 = r2
            goto L35
        L6e:
            r1 = r2
            goto L1b
        L70:
            com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager r0 = com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LIZ
            r0.getClass()
            io.reactivex.disposables.Disposable r0 = com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LJIIL
            if (r0 == 0) goto L61
            r0.dispose()
            goto L61
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS17S1110000_22.invoke$3(kotlin.jvm.internal.ALambdaS17S1110000_22, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S1110000_22(String str, InterfaceC948580agP interfaceC948580agP, boolean z, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = interfaceC948580agP;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S1110000_22(String str, boolean z, Boolean bool, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.z2 = z;
        this.l1 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S1110000_22(String str, boolean z, LivePlayerView livePlayerView, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.z2 = z;
        this.l1 = livePlayerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S1110000_22(String str, boolean z, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.z2 = z;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S1110000_22(boolean z, LivePlayerView livePlayerView, String str, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = livePlayerView;
        this.s0 = str;
    }
}
