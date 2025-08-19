package com.ss.android.ugc.aweme.aweme_luckydog_api;

import X.InterfaceC779850Ubk;
import android.app.Application;
import android.content.Context;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public interface ILuckyDogServiceProvider {
    void LIZ(BulletContainerView bulletContainerView, String str, ContextProviderFactory contextProviderFactory, IBulletLifeCycle.Base base);

    void LIZIZ(int i, int i2, int i3);

    BulletContainerView LIZJ(Context context);

    void LIZLLL(boolean z);

    void LJ();

    void LJFF(String str, String str2);

    void LJI();

    void LJII(Function1<? super Boolean, Unit> function1);

    void LJIIIIZZ(InterfaceC779850Ubk interfaceC779850Ubk);

    boolean LJIIIZ(ScanResult scanResult);

    boolean LJIIJ();

    void LJIIJJI();

    void LJIIL(Context context, Function1<? super BulletContainerView, Unit> function1);

    void LJIILIIL(Application application, InterfaceC779850Ubk interfaceC779850Ubk, String str);

    void agreePrivacyPolicy();

    boolean isInitialized();

    void updateAppSettings(JSONObject jSONObject);
}
