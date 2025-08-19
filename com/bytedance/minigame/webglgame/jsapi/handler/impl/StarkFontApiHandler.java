package com.bytedance.minigame.webglgame.jsapi.handler.impl;

import X.C473750IbC;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.webglgame.StarkWebGLFontMgr;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class StarkFontApiHandler extends AbsAsyncApiHandler {
    public IApiRuntime apiRuntime;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        StarkWebGLFontMgr.INSTANCE.loadFont(this.apiRuntime.getAppContext().getApplicationContext(), new StarkWebGLFontMgr.LoadFontListener() { // from class: com.bytedance.minigame.webglgame.jsapi.handler.impl.StarkFontApiHandler.handleApi.1
            @Override // com.bytedance.minigame.webglgame.StarkWebGLFontMgr.LoadFontListener
            public void onFailed(String errMsg) throws JSONException {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load font failed, errMsg -->");
                sb.append(errMsg);
                BdpLogger.e("StarkFontApiHandler", StringBuilderCache.release(sb));
                StarkFontApiHandler.this.callbackFail(errMsg, -1);
                C473750IbC.LJ(StarkFontApiHandler.this.apiRuntime.getAppContext(), "failed", errMsg, "", "", "", System.currentTimeMillis() - jCurrentTimeMillis, false);
            }

            @Override // com.bytedance.minigame.webglgame.StarkWebGLFontMgr.LoadFontListener
            public void onSuccess(StarkWebGLFontMgr.FontData font, boolean z) throws JSONException {
                Intrinsics.checkNotNullParameter(font, "font");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load font success, fileUrl -->");
                sb.append(font.getFontUrl());
                sb.append(",fileName -->");
                sb.append(font.getFontName());
                sb.append(",fileMd5 -->");
                sb.append(font.getFontMd5());
                sb.append(",useCache -->");
                sb.append(z);
                BdpLogger.i("StarkFontApiHandler", StringBuilderCache.release(sb));
                if (font.getFontFile().exists()) {
                    byte[] bytes = FilesKt__FileReadWriteKt.readBytes(font.getFontFile());
                    StarkFontApiHandler starkFontApiHandler = StarkFontApiHandler.this;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("fontData", bytes);
                    jSONObject.put("length", bytes.length);
                    starkFontApiHandler.callbackOk(new SandboxJsonObject(jSONObject));
                } else {
                    StarkFontApiHandler.this.callbackFail("font file not exists", -1);
                }
                C473750IbC.LJ(StarkFontApiHandler.this.apiRuntime.getAppContext(), "success", "", font.getFontName(), font.getFontUrl(), font.getFontMd5(), System.currentTimeMillis() - jCurrentTimeMillis, z);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StarkFontApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.apiRuntime = apiRuntime;
    }
}
