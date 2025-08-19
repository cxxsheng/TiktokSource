package kotlin.jvm.internal;

import O.O;
import X.C0JA4;
import X.C19865212hD;
import X.C489900J2z;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.unicorn.ObjectSerializer;
import com.he.jsbinding.JsScopedContext;
import com.minigame.merge.miniapp.cloudminigame.base.IBatManManger;
import com.tt.miniapp.livecast.core.ILiveCastStateListener;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS62S1000000_11 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS62S1000000_11(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS62S1000000_11 aLambdaS62S1000000_11, Object obj) {
        C0JA4 it = (C0JA4) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onLiveCastStop(aLambdaS62S1000000_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS62S1000000_11 aLambdaS62S1000000_11, Object obj) {
        return new JSONObject(aLambdaS62S1000000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS62S1000000_11 aLambdaS62S1000000_11, Object obj) {
        ILiveCastStateListener it = (ILiveCastStateListener) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onLiveCastStop(aLambdaS62S1000000_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS62S1000000_11 aLambdaS62S1000000_11, Object obj) {
        Flow it = (Flow) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addToFavorites ");
        sb.append(aLambdaS62S1000000_11.s0);
        it.appendTrace(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS62S1000000_11 aLambdaS62S1000000_11, Object obj) {
        Flow it = (Flow) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeFromFavorites ");
        sb.append(aLambdaS62S1000000_11.s0);
        it.appendTrace(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS62S1000000_11 aLambdaS62S1000000_11, Object obj) throws Event {
        Flow create = (Flow) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadXPluginFileData meta not exist xPluginId:");
        sb.append(aLambdaS62S1000000_11.s0);
        throw new Event(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS62S1000000_11 aLambdaS62S1000000_11, Object obj) {
        ObjectSerializer sendToJSC = (ObjectSerializer) obj;
        Intrinsics.checkNotNullParameter(sendToJSC, "$this$sendToJSC");
        sendToJSC.key("uniqueId").value(aLambdaS62S1000000_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS62S1000000_11 aLambdaS62S1000000_11, Object obj) throws JSONException {
        String text = (String) obj;
        Intrinsics.checkNotNullParameter(text, "text");
        JSONObject jSONObjectLJI = C19865212hD.LJI("onClipboardChange", new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("text", text), TuplesKt.to("listenerId", aLambdaS62S1000000_11.s0))));
        IBatManManger iBatManMangerLIZ = C489900J2z.LIZ();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJI);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "resultJson.toString()");
        iBatManMangerLIZ.sendMessage(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS62S1000000_11 aLambdaS62S1000000_11, Object obj) {
        String value;
        MatchResult it = (MatchResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        MatchGroup matchGroup = it.getGroups().get(1);
        if (matchGroup != null) {
            value = matchGroup.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        sb.append('\"');
        sb.append(aLambdaS62S1000000_11.s0);
        sb.append('\"');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS62S1000000_11 aLambdaS62S1000000_11, Object obj) {
        JsScopedContext ctx = (JsScopedContext) obj;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            ctx.eval(O.C("var pageStacks = getCurrentPages(); var currentPages = pageStacks[pageStacks.length-1];currentPages.setData(", aLambdaS62S1000000_11.s0, ");"), (String) null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.deb.rem.RemoteDebugAppData$receiveIdeAppDataChange$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("RemoteDebugAppData", e);
        }
        return Unit.INSTANCE;
    }
}
