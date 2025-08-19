package com.ss.android.ugc.aweme.ai.lynx;

import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.ug.Log;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.lynx.tasm.TemplateData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class AiInputLynxCard {
    public final Context LIZ;
    public final Uri LIZIZ;
    public final TemplateData LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public final Object LIZ(Continuation<? super Boolean> continuation) {
        if (BulletSdk.INSTANCE.isDefaultBidReady()) {
            Log.i("InputLynxCard", "isDefaultBidReady");
            return Boxing.boxBoolean(true);
        }
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new AiInputLynxCard$initEnv$2(this, null), continuation);
    }

    public final void LIZIZ(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ((AnnieXLynxView) this.LJ.getValue()).sendEvent(eventName, jSONObject, true);
    }

    public AiInputLynxCard(Context context, Uri schema, TemplateData templateData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        this.LIZ = context;
        this.LIZIZ = schema;
        this.LIZJ = templateData;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 850));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 21));
    }
}
