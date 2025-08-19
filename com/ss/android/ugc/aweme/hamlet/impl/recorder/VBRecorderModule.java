package com.ss.android.ugc.aweme.hamlet.impl.recorder;

import X.C12R8;
import X.C19762912Dw;
import X.C538250Kx2;
import X.InterfaceC1757820vjd;
import X.InterfaceC1775540wCD;
import X.InterfaceC19763012Dx;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.callback.TimonMediaCallback;
import com.bytedance.timon.permission.storage.constant.ResultCode;
import com.bytedance.timon.permission.storage.constant.TimonMediaType;
import com.ss.android.ugc.aweme.hamlet.impl.cache.HamletCacheManager;
import com.ss.android.ugc.aweme.hamlet.impl.recorder.VBRecorderModule;
import com.ss.android.ugc.aweme.hamlet.impl.util.HamletPool;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridgeModule;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeContext;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeManager;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeMethod;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeParam;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS1022S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class VBRecorderModule implements IVBridgeModule, InterfaceC1775540wCD {
    public final String CERT;
    public final String tunnel;

    @Override // X.InterfaceC1775540wCD
    public void onRecordCancel(String str) {
    }

    @Override // X.InterfaceC1775540wCD
    public void onRecordEvent(String str, String str2, JSONObject jSONObject) {
    }

    @Override // X.InterfaceC1775540wCD
    public void onRecordStart(String str, JSONObject jSONObject) {
    }

    public void onRecorderTypeChanged(String str, JSONObject jSONObject) {
    }

    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridgeModule
    public String getBridgeTunnel() {
        return this.tunnel;
    }

    public VBRecorderModule(String tunnel) {
        Intrinsics.checkNotNullParameter(tunnel, "tunnel");
        this.tunnel = tunnel;
        this.CERT = "bpea-hamlet-insert-album";
    }

    @VBridgeMethod(callName = "cancelRecord")
    public final void cancelRecord(@VBridgeParam VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = HamletPool.LIZ;
        HamletPool.LIZJ(new Runnable() { // from class: X.12Dz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19762912Dw.LIZ.LIZIZ();
            }
        });
    }

    @VBridgeMethod(callName = "snapshot")
    public final void snapshot(@VBridgeParam final VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HamletPool.LIZJ(new Runnable() { // from class: X.12Dy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                File fileLIZJ = C19762912Dw.LIZJ();
                VBRecorderModule vBRecorderModule = this.a;
                String path = fileLIZJ.getPath();
                Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                vBRecorderModule.snapShotImpl(path, context);
            }
        });
    }

    @VBridgeMethod(callName = "startRecord")
    public final void startRecord(@VBridgeParam final VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HamletPool.LIZJ(new Runnable() { // from class: X.12E0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Map<HamletCacheManager.ResType, AbstractC19801112So> map = HamletCacheManager.LIZ;
                String path = HamletCacheManager.LJFF(HamletCacheManager.ResType.MEDIA).getPath();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hamlet_recording_");
                sb.append(System.currentTimeMillis());
                sb.append(".mp4");
                File file = new File(path, StringBuilderCache.release(sb));
                VBRecorderModule vBRecorderModule = this.a;
                String path2 = file.getPath();
                Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
                final VBridgeContext vBridgeContext = context;
                vBRecorderModule.startRecordImpl(path2, new InterfaceC19763012Dx() { // from class: X.12E1
                    @Override // X.InterfaceC19763012Dx
                    public final void LIZ(Integer num, String str) throws JSONException {
                        VBridgeContext vBridgeContext2 = vBridgeContext;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("result", num);
                        jSONObject.put("msg", str);
                        vBridgeContext2.callBackResult(jSONObject);
                    }
                });
            }
        });
    }

    @VBridgeMethod(callName = "stopRecord")
    public final void stopRecord(@VBridgeParam final VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HamletPool.LIZJ(new Runnable() { // from class: X.0yyp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final VBridgeContext vBridgeContext = context;
                C19762912Dw.LJIIIIZZ(false, new C0BK8() { // from class: X.0yyo
                    @Override // X.C0BK8
                    public final void LIZ(Integer num, String str) throws JSONException {
                        VBridgeContext vBridgeContext2 = vBridgeContext;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("result", num);
                        jSONObject.put("msg", str);
                        vBridgeContext2.callBackResult(jSONObject);
                    }
                });
            }
        });
    }

    public final void startRecordImpl(String str, InterfaceC19763012Dx interfaceC19763012Dx) {
        C19762912Dw.LIZ.LJII(str, this, interfaceC19763012Dx);
    }

    public final void snapShotImpl(String str, final VBridgeContext vBridgeContext) {
        C19762912Dw.LJI(new InterfaceC1757820vjd() { // from class: X.0yyn
            @Override // X.InterfaceC1757820vjd
            public final void onCancel(String str2) {
            }

            @Override // X.InterfaceC1757820vjd
            public final void LIZ(int i, int i2, String str2, boolean z) throws JSONException {
                if (z && str2 != null) {
                    VBridgeContext vBridgeContext2 = vBridgeContext;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str2);
                    jSONObject.put("result", 0);
                    vBridgeContext2.callBackResult(jSONObject);
                    return;
                }
                VBridgeContext vBridgeContext3 = vBridgeContext;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, (Object) null);
                jSONObject2.put("result", -1);
                jSONObject2.put("msg", "snapshot failed.");
                vBridgeContext3.callBackResult(jSONObject2);
            }
        }, str);
    }

    @Override // X.InterfaceC1775540wCD
    public void onRecordError(Integer num, String str) {
        callRemote("recordResult", MapsKt__MapsKt.mapOf(TuplesKt.to("msg", str), TuplesKt.to("result", -1), TuplesKt.to("biz_code", num)), null);
        C19762912Dw.LJ(this);
    }

    @Override // X.InterfaceC1775540wCD
    public void onRecordResult(String str, String str2) {
        callRemote("recordResult", MapsKt__MapsKt.mapOf(TuplesKt.to("url", str2), TuplesKt.to("msg", "success"), TuplesKt.to("result", 0)), null);
        C19762912Dw.LJ(this);
    }

    private final void callRemote(String str, Map<String, ? extends Object> map, VBridgeCallback vBridgeCallback) {
        VBridgeManager.call(this.tunnel, str, map, vBridgeCallback);
    }

    @VBridgeMethod(callName = "saveToAlbum")
    public final void saveToAlbum(@VBridgeParam final VBridgeContext context, @VBridgeParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) final String path, @VBridgeParam("type") final String type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(type, "type");
        HamletPool.LIZJ(new Runnable() { // from class: com.ss.android.ugc.aweme.hamlet.impl.recorder.VBRecorderModule.saveToAlbum.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                TimonMediaType timonMediaType;
                WorldActivity worldActivity = C12R8.LIZJ;
                if (worldActivity != null && !worldActivity.isFinishing()) {
                    if (path.length() == 0) {
                        VBridgeContext vBridgeContext = context;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("result", -1);
                        jSONObject.put("msg", "path is empty.");
                        vBridgeContext.callBackResult(jSONObject);
                    }
                    if (Intrinsics.areEqual(type, "image")) {
                        timonMediaType = TimonMediaType.IMAGE;
                    } else {
                        timonMediaType = TimonMediaType.VIDEO;
                    }
                    C538250Kx2 c538250Kx2 = new C538250Kx2(timonMediaType);
                    c538250Kx2.LJ = path;
                    TimonMedia.ExtraInfo extraInfo = new TimonMedia.ExtraInfo(this.CERT, true, false, null, false);
                    extraInfo.LIZIZ = new ALambdaS1022S0100000_37(context, 1);
                    WorldActivity worldActivity2 = C12R8.LIZJ;
                    if (worldActivity2 != null) {
                        final VBridgeContext vBridgeContext2 = context;
                        final String str = path;
                        TimonMedia.insertAlbum(worldActivity2, c538250Kx2, extraInfo, new TimonMediaCallback<Uri>() { // from class: X.12Dv
                            @Override // com.bytedance.timon.permission.storage.callback.TimonMediaCallback
                            public final void LIZ(int i, Uri uri, String str2) throws JSONException {
                                if (i == ResultCode.RESULT_OK.getValue() && uri != null) {
                                    VBridgeContext vBridgeContext3 = vBridgeContext2;
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("result", 0);
                                    vBridgeContext3.callBackResult(jSONObject2);
                                    Map<HamletCacheManager.ResType, AbstractC19801112So> map = HamletCacheManager.LIZ;
                                    HamletCacheManager.LJII(str, HamletCacheManager.ResType.MEDIA);
                                    return;
                                }
                                VBridgeContext vBridgeContext4 = vBridgeContext2;
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("result", -4);
                                jSONObject3.put("msg", "save file failed.");
                                vBridgeContext4.callBackResult(jSONObject3);
                            }
                        });
                        return;
                    }
                    return;
                }
                VBridgeContext vBridgeContext3 = context;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("result", -2);
                jSONObject2.put("msg", "activity is null or finished.");
                vBridgeContext3.callBackResult(jSONObject2);
            }
        });
    }
}
