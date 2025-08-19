package com.ss.android.ugc.aweme.search.music.choose.bullet.xbridge.idl_bridges;

import X.AbstractC1124600fGJ;
import X.InterfaceC1124630fGM;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.IXContextProvider;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.search.music.choose.bullet.SearchMusicBulletPlayerHelper;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class XShootMethod extends AbstractC1124600fGJ {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 307));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 308));

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
        Context context;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            JSONObject json = params.toJSON();
            String strOptString = json.optString("music");
            JSONObject jSONObjectOptJSONObject = json.optJSONObject("music_extra");
            JSONObject jSONObjectOptJSONObject2 = json.optJSONObject("log_extra");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("musicExtra", jSONObjectOptJSONObject);
            linkedHashMap.put("logExtra", jSONObjectOptJSONObject2);
            if (jSONObjectOptJSONObject != null) {
                Intrinsics.checkNotNull(strOptString);
                Object objFromJson = GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), strOptString, new TypeToken<Music>() { // from class: X.0fGL
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                Music music = (Music) objFromJson;
                music.setId(jSONObjectOptJSONObject.optLong("id"));
                SearchMusicBulletPlayerHelper searchMusicBulletPlayerHelper = (SearchMusicBulletPlayerHelper) this.e.getValue();
                if (searchMusicBulletPlayerHelper != null) {
                    IXContextProvider iXContextProvider = (IXContextProvider) this.d.getValue();
                    if (iXContextProvider != null) {
                        context = (Context) iXContextProvider.provideInstance();
                    } else {
                        context = null;
                    }
                    if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                        searchMusicBulletPlayerHelper.Yk1(fragmentActivity, music, linkedHashMap);
                    }
                }
            }
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1124630fGM.class), null, 2, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mu.cho1.bul.xb.id.xsh", "h", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
