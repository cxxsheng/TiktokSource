package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet;

import X.AbstractC1506330pC0;
import X.InterfaceC537170KvI;
import Y.AConsumerS99S0100000_12;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.music.fullsong.service.FullSongServiceImpl;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class MusicLyricMethod extends AbstractC1506330pC0 {
    public final String a;
    public Disposable b;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = null;
        super.release();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicLyricMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "loadMusicLyrics";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Disposable disposable;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            Disposable disposable2 = this.b;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.b) != null) {
                disposable.dispose();
            }
            String strOptString = params.optString("music");
            if (strOptString != null && strOptString.length() != 0) {
                Object objFromJson = GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), strOptString, new TypeToken<Music>() { // from class: X.0Kgs
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                this.b = FullSongServiceImpl.LIZJ().LIZIZ((Music) objFromJson).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(iReturn, 220), 20), new AConsumerS99S0100000_12((Function1) new ALambdaS888S0100000_4(iReturn, 177), 20));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.sea.j.bul.mus114", "h", "java/lang/Throwable", ProfileManager.VERSION);
            iReturn.onFailed(0, th.getMessage());
        }
    }
}
