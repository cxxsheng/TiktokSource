package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet;

import X.AbstractC1506330pC0;
import X.C1166420gLl;
import X.C2194581Ao1;
import X.InterfaceC537170KvI;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class PlayMusicStatusMethod extends AbstractC1506330pC0 {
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
    public PlayMusicStatusMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(contextProviderFactory, 158));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 159));
        this.c = "playMusicStatus";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        Object id;
        int iIntValue;
        Pair<Integer, Long> value;
        C2194581Ao1 c2194581Ao1Cl1;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            JSONObject jSONObject = new JSONObject();
            MusicPlayHelper musicPlayHelper = (MusicPlayHelper) this.b.getValue();
            if (musicPlayHelper == null || (c2194581Ao1Cl1 = musicPlayHelper.cl1()) == null || (id = c2194581Ao1Cl1.getId()) == null) {
                id = 0L;
            }
            jSONObject.put("playing_music_id", id);
            MusicPlayHelper musicPlayHelper2 = (MusicPlayHelper) this.b.getValue();
            if (musicPlayHelper2 != null && (value = musicPlayHelper2.b.getValue()) != null) {
                iIntValue = value.getFirst().intValue();
            } else {
                iIntValue = 0;
            }
            jSONObject.put("playing_music_status", iIntValue);
            iReturn.onSuccess(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.bul.pla134", "h", "java/lang/Exception", ProfileManager.VERSION);
            C1166420gLl.LIZ(e, "PlayMusicStatusMethod");
            iReturn.onFailed(0, e.getMessage());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
