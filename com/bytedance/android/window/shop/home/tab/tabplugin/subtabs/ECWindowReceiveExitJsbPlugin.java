package com.bytedance.android.window.shop.home.tab.tabplugin.subtabs;

import X.C612140Nsv;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECWindowReceiveExitJsbPlugin extends ECWindowJsbPlugin {
    public final String b;
    public final Activity c;

    @Override // com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin
    public final List<C612140Nsv> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new C612140Nsv("ecom.window.close_window", new ECWindowReceiveExitJsbPlugin$createJsbActions$1(this)));
    }

    public final void onReceiveCloseEvent(JSONObject jSONObject) {
        if (!ECWindowJsbPlugin.LJI(this.b, jSONObject)) {
            return;
        }
        this.c.finish();
    }

    public ECWindowReceiveExitJsbPlugin(String secAuthorId, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.b = secAuthorId;
        this.c = activity;
    }
}
