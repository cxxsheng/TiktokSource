package com.ss.android.ugc.aweme.search.music.choose.bullet.xbridge.idl_bridges;

import X.AbstractC1124470fG6;
import X.C1192580h1x;
import X.InterfaceC1124460fG5;
import X.InterfaceC1124480fG7;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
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
public final class XEditMusicMethod extends AbstractC1124470fG6 {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 302));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 303));

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        int iIntValue;
        JSONObject jSONObjectAnyToJsonObject;
        FragmentActivity fragmentActivity;
        InterfaceC1124460fG5 params = (InterfaceC1124460fG5) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            String strOptString = params.toJSON().optString("music");
            Number rank = params.getRank();
            if (rank != null) {
                iIntValue = rank.intValue();
            } else {
                iIntValue = 0;
            }
            if (params.getLog_extra() != null) {
                jSONObjectAnyToJsonObject = C1192580h1x.LIZIZ.anyToJsonObject(params.getLog_extra(), null);
            } else {
                jSONObjectAnyToJsonObject = null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("logExtra", jSONObjectAnyToJsonObject);
            Intrinsics.checkNotNull(strOptString);
            Object objFromJson = GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), strOptString, new TypeToken<Music>() { // from class: X.0fG9
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            Music music = (Music) objFromJson;
            SearchMusicBulletPlayerHelper searchMusicBulletPlayerHelper = (SearchMusicBulletPlayerHelper) this.e.getValue();
            if (searchMusicBulletPlayerHelper != null) {
                Context context = (Context) this.d.getValue();
                if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                    searchMusicBulletPlayerHelper.Zk1(fragmentActivity, music, iIntValue, linkedHashMap);
                }
            }
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1124480fG7.class), null, 2, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mu.cho1.bul.xb.id.xed", "h", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
