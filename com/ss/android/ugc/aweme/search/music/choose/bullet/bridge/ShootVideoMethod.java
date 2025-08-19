package com.ss.android.ugc.aweme.search.music.choose.bullet.bridge;

import X.AbstractC1506330pC0;
import X.InterfaceC537170KvI;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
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
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class ShootVideoMethod extends AbstractC1506330pC0 {
    public final Lazy a;
    public final Lazy b;
    public final String c;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShootVideoMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(contextProviderFactory, 300));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 301));
        this.c = "shoot";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            String strOptString = params.optString("music");
            JSONObject jSONObjectOptJSONObject = params.optJSONObject("music_extra");
            JSONObject jSONObjectOptJSONObject2 = params.optJSONObject("log_extra");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("musicExtra", jSONObjectOptJSONObject);
            linkedHashMap.put("logExtra", jSONObjectOptJSONObject2);
            if (jSONObjectOptJSONObject != null) {
                Intrinsics.checkNotNull(strOptString);
                Object objFromJson = GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), strOptString, new TypeToken<Music>() { // from class: X.0fGG
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                Music music = (Music) objFromJson;
                music.setId(jSONObjectOptJSONObject.optLong("id"));
                SearchMusicBulletPlayerHelper searchMusicBulletPlayerHelper = (SearchMusicBulletPlayerHelper) this.b.getValue();
                if (searchMusicBulletPlayerHelper != null) {
                    IContextProvider iContextProvider = (IContextProvider) this.a.getValue();
                    Context context = null;
                    if (iContextProvider != null) {
                        context = (Context) iContextProvider.provideInstance();
                    }
                    if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                        searchMusicBulletPlayerHelper.Yk1(fragmentActivity, music, linkedHashMap);
                    }
                }
            }
            iReturn.onSuccess(new JSONArray());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mu.cho1.bul.br.sho99", "h", "java/lang/Exception", ProfileManager.VERSION);
            iReturn.onFailed(0, e.getMessage());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
