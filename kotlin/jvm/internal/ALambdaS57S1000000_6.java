package kotlin.jvm.internal;

import X.C2359291HGy;
import X.C274780Aj3;
import X.C286750B5q;
import X.C307040Btz;
import X.C307280BuN;
import X.C941030aUE;
import X.InterfaceC307300BuP;
import android.app.Dialog;
import android.content.SharedPreferences;
import android.util.Pair;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager;
import com.bytedance.android.livesdk.chatroom.multitask.LiveInnerIndependentManager;
import com.bytedance.android.livesdk.live.listprovider.FeedCacheListProvider;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.personalfeed.PersonalizedFeedUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class ALambdaS57S1000000_6 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS57S1000000_6 aLambdaS57S1000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS57S1000000_6 aLambdaS57S1000000_6, Object obj) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S1000000_6(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS57S1000000_6 aLambdaS57S1000000_6, Object obj) {
        SharedPreferences.Editor edit = (SharedPreferences.Editor) obj;
        Intrinsics.checkNotNullParameter(edit, "$this$edit");
        edit.remove(aLambdaS57S1000000_6.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS57S1000000_6 aLambdaS57S1000000_6, Object obj) {
        return LiveSeiUtil.INSTANCE.getRawSeiJsonObject(aLambdaS57S1000000_6.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS57S1000000_6 aLambdaS57S1000000_6, Object obj) {
        LinkSecurityManager.LJ(aLambdaS57S1000000_6.s0, "timer", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS57S1000000_6 aLambdaS57S1000000_6, Object obj) {
        C286750B5q value = (C286750B5q) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        return TuplesKt.to(aLambdaS57S1000000_6.s0, value);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS57S1000000_6 aLambdaS57S1000000_6, Object obj) {
        JSONObject rawSeiJsonObject;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = aLambdaS57S1000000_6.s0;
        if (str == null || (rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(str)) == null) {
            return new JSONObject(aLambdaS57S1000000_6.s0);
        }
        return rawSeiJsonObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS57S1000000_6 aLambdaS57S1000000_6, Object obj) {
        JSONObject rawSeiJsonObject;
        String str = (String) obj;
        if (str == null || (rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(str)) == null) {
            return new JSONObject(aLambdaS57S1000000_6.s0);
        }
        return rawSeiJsonObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS57S1000000_6 aLambdaS57S1000000_6, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("click_position", aLambdaS57S1000000_6.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS57S1000000_6 aLambdaS57S1000000_6, Object obj) {
        InterfaceC307300BuP interfaceC307300BuPLIZ = C307040Btz.LIZ();
        if (interfaceC307300BuPLIZ != null) {
            interfaceC307300BuPLIZ.LJFF();
        }
        RxBus.LIZJ().LIZ(new C307280BuN(aLambdaS57S1000000_6.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS57S1000000_6 aLambdaS57S1000000_6, Object obj) {
        JSONObject rawSeiJsonObject;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = aLambdaS57S1000000_6.s0;
        if (str == null || (rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(str)) == null) {
            return new JSONObject(aLambdaS57S1000000_6.s0);
        }
        return rawSeiJsonObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS57S1000000_6 aLambdaS57S1000000_6, Object obj) {
        FeedCacheListProvider.LIZ.put(aLambdaS57S1000000_6.s0, (Pair) obj);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pre request finished for ");
        sb.append(aLambdaS57S1000000_6.s0);
        ALogger.i("FeedCacheListProvider", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS57S1000000_6 aLambdaS57S1000000_6, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send reach report fail, strategy_id: ");
        sb.append(aLambdaS57S1000000_6.s0);
        sb.append(", fail msg: ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.e("NewStartLiveFragmentTag", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS57S1000000_6 aLambdaS57S1000000_6, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Collecting unread room result, extra: ");
        sb.append(aLambdaS57S1000000_6.s0);
        sb.append(", statusCode: ");
        sb.append(((C941030aUE) obj).statusCode);
        sb.append('.');
        PersonalizedFeedUtils.logI("DrawRoomPersonalizedContext", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS57S1000000_6 aLambdaS57S1000000_6, Object obj) {
        Dialog it = (Dialog) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LiveInnerIndependentManager.LIZIZ = true;
        LiveInnerIndependentManager liveInnerIndependentManager = LiveInnerIndependentManager.LIZ;
        String type = aLambdaS57S1000000_6.s0;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "TYPE_GUIDE_DIALOG")) {
            C2359291HGy.LIZLLL().sendLog("livesdk_live_session_guide_show", new HashMap(), C274780Aj3.class, Room.class);
        } else if (Intrinsics.areEqual(type, "TYPE_CLOSE_DIALOG")) {
            C2359291HGy.LIZLLL().sendLog("livesdk_livesession_close_guide_show", new HashMap(), C274780Aj3.class, Room.class);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS57S1000000_6 aLambdaS57S1000000_6, Object obj) {
        Dialog it = (Dialog) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LiveInnerIndependentManager liveInnerIndependentManager = LiveInnerIndependentManager.LIZ;
        String type = aLambdaS57S1000000_6.s0;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "TYPE_GUIDE_DIALOG")) {
            C2359291HGy.LIZLLL().sendLog("livesdk_live_session_guide_click", new HashMap(), C274780Aj3.class, Room.class);
        } else if (Intrinsics.areEqual(type, "TYPE_CLOSE_DIALOG")) {
            C2359291HGy.LIZLLL().sendLog("livesdk_livesession_close_guide_click", new HashMap(), C274780Aj3.class, Room.class);
        }
        return Unit.INSTANCE;
    }
}
