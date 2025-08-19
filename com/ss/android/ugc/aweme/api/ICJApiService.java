package com.ss.android.ugc.aweme.api;

import X.C1532430ps6;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.webkit.WebView;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.PluginInfoData;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.PluginState;
import com.bytedance.caijing.sdk.infra.base.core.support.CJCallback;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.ttcjpaysdk.code.skm.api.bean.CodeVerifyData;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface ICJApiService {
    void LIZ(Intent intent);

    boolean LIZIZ(Context context, CodeVerifyData codeVerifyData);

    void LIZJ(String str, CJCallback<PluginState> cJCallback, String str2);

    void LIZLLL(Object obj);

    void LJ(Intent intent);

    C1532430ps6 LJFF();

    List<IInterceptor> LJI();

    void LJII();

    boolean LJIIIIZZ(AppCompatActivity appCompatActivity);

    PluginInfoData LJIIIZ();

    void initCJSDK(String str);

    boolean isCJPluginReady();

    boolean isStdUIDebugMode();

    boolean isVerifyDebuggable();

    boolean isVerifyDefaultMode();

    void preLoadOptConfigFromAB();

    void receiveQrCodeScanImg(Bitmap bitmap, List<? extends PointF> list, JSONObject jSONObject);

    boolean shouldOverrideUrlLoading(WebView webView, String str, Function0<Unit> function0);
}
