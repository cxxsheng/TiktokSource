package com.bytedance.caijing.sdk.infra.base.api.container;

import android.app.Activity;
import android.app.Application;
import android.net.Uri;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes26.dex */
public interface IBulletService extends ICJService {

    public interface IPreRenderCallback {
        void onFail(String str);

        void onSuccess();
    }

    String anniexDispatchFlow(Application application, String str, Uri uri);

    IAnnieXRouterHelper getAnnieXRouterHelper();

    IBulletHelper getBulletHelper();

    void preRender(String str, Activity activity, long j, IPreRenderCallback iPreRenderCallback);
}
