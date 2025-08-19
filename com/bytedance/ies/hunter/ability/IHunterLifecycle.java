package com.bytedance.ies.hunter.ability;

import android.os.Bundle;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import kotlin.Deprecated;

/* loaded from: classes47.dex */
public interface IHunterLifecycle {
    @Deprecated(message = "废弃，不建议使用")
    void LLIZ(Bundle bundle);

    IAnnieXLifeCycle getAnnieXLifecycle();

    IBulletLifeCycle getBulletLifecycle();

    IBulletPerfClient getBulletPerfClient();

    void onDestroy();

    void onHunterBind(HunterContext hunterContext);

    void onHunterBindEnd(HunterBindParams hunterBindParams);

    void onHunterBindStart(HunterBindParams hunterBindParams);

    void onHunterCreateViewEnd(HunterCreateViewParams hunterCreateViewParams);

    void onHunterCreateViewStart(HunterCreateViewParams hunterCreateViewParams);

    void onHunterLoadEnd(HunterLoadParams hunterLoadParams);

    void onHunterLoadStart(HunterLoadParams hunterLoadParams);

    @Deprecated(message = "废弃，不建议使用")
    void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory);

    void onHunterProcessEnd(HunterProcessParams hunterProcessParams);

    void onHunterProcessStart(HunterProcessParams hunterProcessParams);

    void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper);

    void onHunterProcessUri(IHunterUri iHunterUri);

    void onJSRuntimeReady();

    void onLoadFail(Throwable th);

    void onLoadSuccess(String str);
}
