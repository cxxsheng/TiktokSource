package kotlin.jvm.internal;

import X.AbstractC19782212Lh;
import X.C09YC;
import X.C11SP;
import X.C12IV;
import X.C19613611hj;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.gamecp.base.core.service.depend.IGameJSBCallerListener;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.gamebind.TencentGameBindManager;
import com.bytedance.android.gamecp.business.gamedetail.GamePromoteDetailDialogManager;
import com.bytedance.android.gamecp.business.instantplay.GameCpInstantPlayService;
import com.bytedance.android.gamecp.common.utils.OpenMobileGameUtil;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS6S3200000_39 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS6S3200000_39 aLambdaS6S3200000_39, Object obj) {
        C12IV c12iv = (C12IV) aLambdaS6S3200000_39.l4;
        Aweme aweme = (Aweme) aLambdaS6S3200000_39.l3;
        String str = aLambdaS6S3200000_39.s1;
        String str2 = aLambdaS6S3200000_39.s2;
        String str3 = aLambdaS6S3200000_39.s0;
        c12iv.getClass();
        C12IV.LIZJ(aweme, str, str2, str3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S3200000_39 aLambdaS6S3200000_39, Object obj) {
        final String str;
        Map<String, String> map = ((C09YC) ((AbstractC19782212Lh) obj).LIZ).a;
        if (map != null) {
            str = map.get(ProfileManager.VERSION);
        } else {
            str = null;
        }
        ((GameCpInstantPlayService) aLambdaS6S3200000_39.l4).getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interaction play openMobileGame: ");
        sb.append(str);
        C19613611hj.LIZIZ("GameCpInstantPlayService", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            OpenMobileGameUtil.GameStatus gameStatusLIZIZ = OpenMobileGameUtil.LIZIZ((Context) aLambdaS6S3200000_39.l3, "", str);
            final GameCpInstantPlayService gameCpInstantPlayService = (GameCpInstantPlayService) aLambdaS6S3200000_39.l4;
            final String str2 = aLambdaS6S3200000_39.s1;
            final String str3 = aLambdaS6S3200000_39.s2;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.gamecp.business.instantplay.GameCpInstantPlayService$openInteractionMobileGame$dispose$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    gameCpInstantPlayService.LIZ(PlayType.INTERACTION_PLAY, str2, str3, str, SchemeLaunchStatus.SCHEME_LAUNCH_SUCCESS);
                    return Unit.INSTANCE;
                }
            };
            final GameCpInstantPlayService gameCpInstantPlayService2 = (GameCpInstantPlayService) aLambdaS6S3200000_39.l4;
            final String str4 = aLambdaS6S3200000_39.s1;
            final String str5 = aLambdaS6S3200000_39.s2;
            final String str6 = aLambdaS6S3200000_39.s0;
            OpenMobileGameUtil.LIZLLL(str, "", gameStatusLIZIZ, 3, function0, new Function1<Context, Unit>() { // from class: com.bytedance.android.gamecp.business.instantplay.GameCpInstantPlayService$openInteractionMobileGame$dispose$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Context context) {
                    Context it = context;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Bundle bundle = new Bundle();
                    bundle.putString("game_id", str6);
                    bundle.putString("promoter_id", HostProxy.getHostService().getUserService().user().getCurrentUserId());
                    HashMap map2 = new HashMap();
                    map2.put("previous_page", "qr_code");
                    bundle.putSerializable("track_previous_route", map2);
                    GamePromoteDetailDialogManager.LIZ.getClass();
                    GamePromoteDetailDialogManager.LIZLLL(it, bundle, false);
                    gameCpInstantPlayService2.LIZ(PlayType.INTERACTION_PLAY, str4, str5, str, SchemeLaunchStatus.SCHEME_LAUNCH_FAILED);
                    return Unit.INSTANCE;
                }
            });
        } else {
            ToastUtil.LIZIZ("链接为空", 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S3200000_39 aLambdaS6S3200000_39, Object obj) throws JSONException {
        Disposable disposable;
        GamecpSubscriberJsEvent gamecpSubscriberJsEvent = (GamecpSubscriberJsEvent) obj;
        Disposable disposable2 = TencentGameBindManager.LIZIZ;
        boolean zAreEqual = false;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = TencentGameBindManager.LIZIZ) != null) {
            disposable.dispose();
        }
        TencentGameBindManager.LIZJ = null;
        Map<String, Object> map = gamecpSubscriberJsEvent.LIZIZ;
        if (map != null) {
            zAreEqual = Intrinsics.areEqual(map.get("success"), Boolean.TRUE);
        }
        if (zAreEqual) {
            GameCPLogger.LIZ("TencentGameBindManager", "bind success with event");
            ((IGameJSBCallerListener) aLambdaS6S3200000_39.l4).onSuccess(null);
            String str = aLambdaS6S3200000_39.s2;
            String str2 = aLambdaS6S3200000_39.s0;
            JSONObject jSONObjectLIZ = TencentGameBindManager.LIZ(aLambdaS6S3200000_39.s1);
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS6S3200000_39.l3;
            try {
                jSONObjectLIZ.put("way", objectRef.element);
                jSONObjectLIZ.put("bind_way", objectRef.element);
                jSONObjectLIZ.put("jump_type", "choose");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam8.TencentGameBindManager$showPlatformPage$2", "inv1", "org/json/JSONException", ProfileManager.VERSION);
            }
            C11SP.LIZ("doulink_tx_bind_succeed", str, str2, jSONObjectLIZ);
        } else {
            GameCPLogger.LIZ("TencentGameBindManager", "cancel bind with event");
            ((IGameJSBCallerListener) aLambdaS6S3200000_39.l4).onError("取消绑定");
        }
        ((Ref.ObjectRef) aLambdaS6S3200000_39.l3).element = null;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S3200000_39(GameCpInstantPlayService gameCpInstantPlayService, Context context, String str, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.l4 = gameCpInstantPlayService;
        this.l3 = context;
        this.s1 = str;
        this.s2 = str2;
        this.s0 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S3200000_39(C12IV c12iv, Aweme aweme, String str, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.l4 = c12iv;
        this.l3 = aweme;
        this.s1 = str;
        this.s2 = str2;
        this.s0 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S3200000_39(IGameJSBCallerListener iGameJSBCallerListener, IGameJSBCallerListener iGameJSBCallerListener2, String str, String str2, String str3, Ref.ObjectRef<String> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l4 = iGameJSBCallerListener;
        this.s2 = iGameJSBCallerListener2;
        this.s0 = str;
        this.s1 = str2;
        this.l3 = str3;
    }
}
