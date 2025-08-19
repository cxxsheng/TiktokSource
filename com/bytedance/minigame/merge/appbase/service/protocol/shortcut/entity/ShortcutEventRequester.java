package com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCommonRequester;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ShortcutEventRequester extends AbsCommonRequester {
    public final Chain<NetResult<Unit>> reportAddShortcutSuccessEvent() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mp_id", getAppIdParam());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("result_type", "success");
        jSONObject2.put("launch_from", ((AbsCommonRequester) this).appContext.getAppInfo().getLaunchFrom());
        jSONObject2.put("location", ((AbsCommonRequester) this).appContext.getAppInfo().getLocation());
        jSONObject.put("params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        return AbsCommonRequester.requestNetApi$default(this, "reportAddShortcut", "/mgplatform/api/apps/event/report_add_desktop", "POST", null, null, jSONObject, true, (AnonymousClass2) new Function1<JSONObject, Integer>() { // from class: com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutEventRequester.reportAddShortcutSuccessEvent.2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(JSONObject jSONObject3) {
                JSONObject it = jSONObject3;
                Intrinsics.checkNotNullParameter(it, "it");
                return Integer.valueOf(it.optInt("err_no"));
            }
        }, AFLambdaS363S0000000_10.get$arr$(18), AFLambdaS364S0000000_11.get$arr$(36), 24, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutEventRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
