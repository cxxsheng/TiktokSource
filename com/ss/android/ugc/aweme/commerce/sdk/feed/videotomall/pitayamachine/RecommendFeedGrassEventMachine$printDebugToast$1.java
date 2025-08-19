package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine;

import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class RecommendFeedGrassEventMachine$printDebugToast$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ JSONObject $message;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendFeedGrassEventMachine$printDebugToast$1(JSONObject jSONObject) {
        super(0);
        this.$message = jSONObject;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(AppContextManager.INSTANCE.getApplicationContext(), String.valueOf(this.$message), 0));
        return Unit.INSTANCE;
    }
}
