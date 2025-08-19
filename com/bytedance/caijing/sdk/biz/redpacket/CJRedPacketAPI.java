package com.bytedance.caijing.sdk.biz.redpacket;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.ttcjpaysdk.base.service.ILynxCardCallbackAdapter;
import com.bytedance.caijing.sdk.biz.common.api.OnRedPacketAnimationCallback;
import com.bytedance.caijing.sdk.biz.redpacket.api.CJFaceLiveListener;
import com.bytedance.caijing.sdk.biz.redpacket.api.CJFaceLiveParams;
import com.bytedance.caijing.sdk.biz.redpacket.api.CJRedPacketApiService;
import com.bytedance.caijing.sdk.biz.redpacket.api.ICJLynxComponent;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.env.CJHostService;
import com.bytedance.caijing.sdk.infra.base.api.env.IHostEnvController;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.PluginState;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.core.support.CJCallback;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public final class CJRedPacketAPI implements CJRedPacketApiService {
    public static final CJRedPacketAPI b = new CJRedPacketAPI();
    public final /* synthetic */ CJRedPacketApiService a = (CJRedPacketApiService) CJServiceManager.INSTANCE.getServiceNonNull(CJRedPacketApiService.class);

    @Override // com.bytedance.caijing.sdk.biz.pay.api.CJCommonApiService
    public final void cacheDataMap(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.a.cacheDataMap(key, value);
    }

    @Override // com.bytedance.caijing.sdk.biz.pay.api.CJCommonApiService
    public final void fadeInOrOutAnimation(View view, boolean z, Activity activity, OnRedPacketAnimationCallback onRedPacketAnimationCallback, long j) {
        this.a.fadeInOrOutAnimation(view, z, activity, onRedPacketAnimationCallback, j);
    }

    @Override // com.bytedance.caijing.sdk.biz.pay.api.CJCommonApiService
    public final void fakeBold(Paint textPaint, float f) {
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        this.a.fakeBold(textPaint, f);
    }

    @Override // com.bytedance.caijing.sdk.biz.pay.api.CJCommonApiService
    public final void fakeBold(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        this.a.fakeBold(textView);
    }

    @Override // com.bytedance.caijing.sdk.biz.pay.api.CJCommonApiService
    public final int getAppVersionCode(Context context) {
        return this.a.getAppVersionCode(context);
    }

    @Override // com.bytedance.caijing.sdk.biz.redpacket.api.CJRedPacketApiService
    public final ICJLynxComponent getCJLynxComponent(Context context, String schema, Object initialData, ILynxCardCallbackAdapter iLynxCardCallbackAdapter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(initialData, "initialData");
        return this.a.getCJLynxComponent(context, schema, initialData, iLynxCardCallbackAdapter);
    }

    @Override // com.bytedance.caijing.sdk.biz.pay.api.CJCommonApiService
    public final Typeface getNumberNoiseReductionFontTypeface(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a.getNumberNoiseReductionFontTypeface(context);
    }

    @Override // com.bytedance.caijing.sdk.biz.pay.api.CJCommonApiService
    public final void heightChangeAnimation(View view, int i, OnRedPacketAnimationCallback onRedPacketAnimationCallback, long j) {
        this.a.heightChangeAnimation(view, i, onRedPacketAnimationCallback, j);
    }

    @Override // com.bytedance.caijing.sdk.biz.pay.api.CJCommonApiService
    public final boolean isJailBroken() {
        return this.a.isJailBroken();
    }

    @Override // com.bytedance.caijing.sdk.biz.pay.api.CJCommonApiService
    public final void loadImage(Activity activity, String str, ImageView imageView) {
        this.a.loadImage(activity, str, imageView);
    }

    @Override // com.bytedance.caijing.sdk.biz.pay.api.CJCommonApiService
    public void onReceiveSettingsPushEvent(JSONObject jSONObject) {
        this.a.onReceiveSettingsPushEvent(jSONObject);
    }

    @Override // com.bytedance.caijing.sdk.biz.redpacket.api.CJRedPacketApiService
    public final void registerFace(CJFaceLiveParams params, CJFaceLiveListener callBack) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.a.registerFace(params, callBack);
    }

    @Override // com.bytedance.caijing.sdk.biz.pay.api.CJCommonApiService
    public final void setNumberNoiseReductionFontTypeface(Context context, TextView tv) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tv, "tv");
        this.a.setNumberNoiseReductionFontTypeface(context, tv);
    }

    @Override // com.bytedance.caijing.sdk.biz.redpacket.api.CJRedPacketApiService
    public final void unregisterFace() {
        this.a.unregisterFace();
    }

    static {
        CJServiceManager cJServiceManager = CJServiceManager.INSTANCE;
        final ALogService aLogService = (ALogService) cJServiceManager.getServiceNonNull(ALogService.class);
        IHostEnvController envController = ((CJHostService) cJServiceManager.getServiceNonNull(CJHostService.class)).getEnvController();
        if (envController != null) {
            envController.ensureCJPluginEnvReady("RedPacketAPI", new CJCallback<PluginState>() { // from class: com.bytedance.caijing.sdk.biz.redpacket.CJRedPacketAPI.1
                @Override // com.bytedance.caijing.sdk.infra.base.core.support.CJCallback
                public final void onResult(CJResult<PluginState> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    aLogService.i("getRedPacketServiceImpl", String.valueOf(result));
                }
            });
        }
    }
}
