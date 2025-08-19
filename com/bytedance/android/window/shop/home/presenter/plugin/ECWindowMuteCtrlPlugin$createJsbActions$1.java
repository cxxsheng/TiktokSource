package com.bytedance.android.window.shop.home.presenter.plugin;

import com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public /* synthetic */ class ECWindowMuteCtrlPlugin$createJsbActions$1 extends FunctionReferenceImpl implements Function1<JSONObject, Unit> {
    public ECWindowMuteCtrlPlugin$createJsbActions$1(Object obj) {
        super(1, obj, ECWindowMuteCtrlPlugin.class, "onReceiveActionMute", "onReceiveActionMute(Lorg/json/JSONObject;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
        invoke2(jSONObject);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(JSONObject p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ECWindowMuteCtrlPlugin eCWindowMuteCtrlPlugin = (ECWindowMuteCtrlPlugin) this.receiver;
        if (ECWindowJsbPlugin.LJI(eCWindowMuteCtrlPlugin.b.i.getSecAuthorId(), p0)) {
            if (p0.optBoolean("mute_window", false)) {
                eCWindowMuteCtrlPlugin.b.N.LJII(false);
                eCWindowMuteCtrlPlugin.b.N.LJI(true);
            } else {
                eCWindowMuteCtrlPlugin.b.N.LJIIIZ(false);
                eCWindowMuteCtrlPlugin.b.N.LIZ();
            }
        }
    }
}
