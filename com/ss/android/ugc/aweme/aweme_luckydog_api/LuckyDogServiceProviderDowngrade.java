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
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LuckyDogServiceProviderDowngrade implements ILuckyDogServiceProvider {
    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final void LIZ(BulletContainerView bulletContainerView, String schema, ContextProviderFactory contextProviderFactory, IBulletLifeCycle.Base base) {
        Intrinsics.checkNotNullParameter(schema, "schema");
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final void LIZIZ(int i, int i2, int i3) {
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final BulletContainerView LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final void LIZLLL(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final void LJFF(String activityId, String tabId) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final void LJI() {
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final void LJII(Function1<? super Boolean, Unit> result) {
        Intrinsics.checkNotNullParameter(result, "result");
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final void LJIIIIZZ(InterfaceC779850Ubk luckyDogCallback) {
        Intrinsics.checkNotNullParameter(luckyDogCallback, "luckyDogCallback");
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final boolean LJIIIZ(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final boolean LJIIJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final void LJIILIIL(Application application, InterfaceC779850Ubk interfaceC779850Ubk, String str) {
        Intrinsics.checkNotNullParameter(application, "application");
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final void agreePrivacyPolicy() {
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final boolean isInitialized() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final void updateAppSettings(JSONObject settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final void LJIIL(Context context, Function1<? super BulletContainerView, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.invoke(null);
    }
}
