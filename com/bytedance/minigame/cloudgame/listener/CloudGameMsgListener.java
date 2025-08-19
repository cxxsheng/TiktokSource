package com.bytedance.minigame.cloudgame.listener;

import X.C0J7C;
import X.C0JL6;
import X.C489900J2z;
import X.InterfaceC490030J3m;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService;
import com.bytedance.minigame.merge.appbase.service.protocol.share.constant.ShareAppMsgError;
import com.bytedance.minigame.merge.appbase.service.protocol.share.entity.ShareAppMessageEntity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.minigame.merge.miniapp.cloudminigame.base.CloudFileType;
import com.minigame.merge.miniapp.cloudminigame.base.IBatManManger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS234S0300000_11;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class CloudGameMsgListener {
    public final BdpAppContext LIZ;
    public final C0J7C LIZIZ;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x0a89, code lost:
    
        if (r13.equals("hideKeyboard") == false) goto L375;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0074 A[Catch: Exception -> 0x0afe, TRY_LEAVE, TryCatch #2 {Exception -> 0x0afe, blocks: (B:3:0x000c, B:6:0x002e, B:9:0x004a, B:11:0x0074), top: B:395:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0a93 A[Catch: Exception -> 0x0afc, TryCatch #4 {Exception -> 0x0afc, blocks: (B:15:0x00a7, B:211:0x0615, B:21:0x00e9, B:23:0x00ff, B:24:0x0104, B:382:0x0ad7, B:147:0x0472, B:111:0x033e, B:113:0x0346, B:115:0x0385, B:117:0x038d, B:119:0x039f, B:260:0x077d, B:122:0x03a9, B:124:0x03b1, B:126:0x03be, B:128:0x03c6, B:130:0x041e, B:132:0x0426, B:134:0x0430, B:136:0x0438, B:138:0x0451, B:140:0x045b, B:141:0x045f, B:144:0x0468, B:149:0x047a, B:152:0x0484, B:154:0x048c, B:156:0x0496, B:159:0x04a0, B:161:0x04a8, B:163:0x04ba, B:165:0x04c2, B:167:0x04db, B:169:0x04e3, B:171:0x04f9, B:173:0x0501, B:175:0x050d, B:177:0x0532, B:179:0x054c, B:181:0x0550, B:183:0x0558, B:185:0x056c, B:187:0x0574, B:189:0x058a, B:191:0x0592, B:193:0x059c, B:195:0x05a4, B:197:0x05b0, B:198:0x05b5, B:200:0x05f5, B:202:0x05fb, B:205:0x0602, B:206:0x0605, B:208:0x060b, B:213:0x063c, B:215:0x0644, B:217:0x064e, B:219:0x0656, B:221:0x0667, B:223:0x066f, B:225:0x068b, B:227:0x0690, B:229:0x0698, B:231:0x06a2, B:233:0x06aa, B:235:0x06bc, B:238:0x06c6, B:240:0x06ce, B:242:0x06e2, B:244:0x06ea, B:246:0x070a, B:248:0x0712, B:250:0x074e, B:251:0x0753, B:253:0x0759, B:255:0x0761, B:257:0x0773, B:262:0x0792, B:264:0x079a, B:266:0x07ac, B:268:0x07b4, B:270:0x07c5, B:272:0x07cd, B:274:0x07e9, B:276:0x07ee, B:278:0x07f6, B:281:0x080a, B:283:0x0810, B:284:0x0816, B:286:0x0826, B:288:0x082e, B:290:0x0842, B:292:0x084a, B:294:0x085a, B:296:0x0862, B:298:0x0874, B:300:0x0886, B:302:0x0896, B:304:0x089e, B:306:0x08c6, B:308:0x08ce, B:310:0x08d6, B:312:0x08ec, B:314:0x08f4, B:316:0x08fe, B:318:0x0906, B:320:0x0910, B:322:0x0918, B:324:0x0954, B:326:0x095c, B:328:0x0964, B:330:0x096c, B:332:0x0976, B:334:0x097e, B:336:0x098e, B:337:0x0993, B:339:0x0997, B:341:0x099f, B:343:0x09a5, B:344:0x09ac, B:346:0x09ef, B:348:0x09f7, B:350:0x0a09, B:352:0x0a11, B:354:0x0a1a, B:356:0x0a22, B:358:0x0a2c, B:360:0x0a34, B:362:0x0a52, B:364:0x0a5a, B:366:0x0a64, B:368:0x0a6c, B:370:0x0a7a, B:371:0x0a7f, B:373:0x0a83, B:375:0x0a8b, B:377:0x0a93, B:380:0x0aa8), top: B:399:0x0072 }] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0JLA, com.bytedance.unbridge.UNBridgeContext] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r30) {
        /*
            Method dump skipped, instructions count: 3118
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.cloudgame.listener.CloudGameMsgListener.LIZIZ(java.lang.String):void");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0J7C] */
    public CloudGameMsgListener(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
        this.LIZIZ = new InterfaceC490030J3m() { // from class: X.0J7C
            @Override // X.InterfaceC490030J3m
            public final void call(String eventName, JSONObject jSONObject) throws JSONException {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                JSONObject jSONObjectLIZLLL = C19865212hD.LIZLLL(eventName, C19865212hD.LIZ(), jSONObject);
                IBatManManger iBatManMangerLIZ = C489900J2z.LIZ();
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "callbackJson.toString()");
                iBatManMangerLIZ.sendMessage(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        };
    }

    public final void LIZJ(final C0JL6 c0jl6, final Function2<? super Boolean, ? super String, Unit> function2) {
        JSONObject jsonObjectCustomField;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shareAppMessage is start...shareInfo:");
        sb.append(c0jl6);
        BdpLogger.i("XGroundOpenPlatformListener", StringBuilderCache.release(sb));
        JSONObject jSONObject = c0jl6.LIZJ;
        SchemaInfo schemeInfo = this.LIZ.getAppInfo().getSchemeInfo();
        if (schemeInfo != null && (jsonObjectCustomField = schemeInfo.getJsonObjectCustomField(MiPushMessage.KEY_EXTRA)) != null) {
            String extraLaunchFrom = jsonObjectCustomField.optString("extra_game_launch_from");
            Intrinsics.checkNotNullExpressionValue(extraLaunchFrom, "extraLaunchFrom");
            if (extraLaunchFrom.length() > 0 && jSONObject != null) {
                jSONObject.put("extra_game_launch_from", extraLaunchFrom);
            }
        }
        ((ShareService) this.LIZ.getService(ShareService.class)).shareAppMessage(new ShareAppMessageEntity(c0jl6.LIZLLL, c0jl6.LIZ, c0jl6.LIZIZ, c0jl6.LJI, c0jl6.LJFF, c0jl6.LJ, c0jl6.LJII, c0jl6.LJIIIIZZ, c0jl6.LJIIIZ, c0jl6.LJIIJJI, jSONObject), c0jl6.toString(), new ExtendDataFetchListener<SandboxJsonObject, ShareAppMsgError>() { // from class: X.0JL4
            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public final void onCommonError(ExtendDataFetchResult<SandboxJsonObject, ShareAppMsgError> operateResult) throws JSONException {
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                BdpLogger.e("XGroundOpenPlatformListener", "shareAppMessage onCommonError");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("callback_id", c0jl6.LJIIJ);
                jSONObject2.put("code", -1017);
                jSONObject2.put("failMsg", "fail, onCommonError");
                Function2<Boolean, String, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(Boolean.FALSE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                }
                ToastUtils toastUtils = ToastUtils.INSTANCE;
                Context applicationContext = this.LIZ.getApplicationContext().getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "appContext.applicationContext.applicationContext");
                toastUtils.showToast(applicationContext, "分享失败", 0);
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public final void onSuccess(SandboxJsonObject sandboxJsonObject) throws JSONException {
                SandboxJsonObject data = sandboxJsonObject;
                Intrinsics.checkNotNullParameter(data, "data");
                BdpLogger.i("XGroundOpenPlatformListener", "shareAppMessage onSuccess");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("callback_id", c0jl6.LJIIJ);
                jSONObject2.put("code", 0);
                jSONObject2.put("data", data.toJson());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onCloudFileTransfer callback: true, ");
                sb2.append(jSONObject2);
                BdpLogger.i("XGroundOpenPlatformListener", StringBuilderCache.release(sb2));
                Function2<Boolean, String, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(Boolean.TRUE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                }
                ToastUtils toastUtils = ToastUtils.INSTANCE;
                Context applicationContext = this.LIZ.getApplicationContext().getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "appContext.applicationContext.applicationContext");
                toastUtils.showToast(applicationContext, "分享成功", 0);
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public final void onBusinessError(Enum r11, ExtendDataFetchResult operateResult) throws JSONException {
                ShareAppMsgError failType = (ShareAppMsgError) r11;
                Intrinsics.checkNotNullParameter(failType, "failType");
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("shareAppMessage onBusinessError, ");
                sb2.append(failType);
                BdpLogger.e("XGroundOpenPlatformListener", StringBuilderCache.release(sb2));
                switch (C1805940wzF.LIZ[failType.ordinal()]) {
                    case 1:
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("callback_id", c0jl6.LJIIJ);
                        jSONObject2.put("code", -1003);
                        jSONObject2.put("failMsg", "fail, channel is invalid");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("onCloudFileTransfer callback: false, ");
                        sb3.append(jSONObject2);
                        BdpLogger.e("XGroundOpenPlatformListener", StringBuilderCache.release(sb3));
                        Function2<Boolean, String, Unit> function22 = function2;
                        if (function22 != null) {
                            function22.invoke(Boolean.FALSE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                        }
                        ToastUtils toastUtils = ToastUtils.INSTANCE;
                        Context applicationContext = this.LIZ.getApplicationContext().getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "appContext.applicationContext.applicationContext");
                        toastUtils.showToast(applicationContext, "分享失败，不支持渠道", 0);
                        break;
                    case 2:
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("callback_id", c0jl6.LJIIJ);
                        jSONObject3.put("code", -1004);
                        jSONObject3.put("failMsg", "fail, can not share without user operate");
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("onCloudFileTransfer callback: false, ");
                        sb4.append(jSONObject3);
                        BdpLogger.e("XGroundOpenPlatformListener", StringBuilderCache.release(sb4));
                        Function2<Boolean, String, Unit> function23 = function2;
                        if (function23 != null) {
                            function23.invoke(Boolean.FALSE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                        }
                        ToastUtils toastUtils2 = ToastUtils.INSTANCE;
                        Context applicationContext2 = this.LIZ.getApplicationContext().getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext2, "appContext.applicationContext.applicationContext");
                        toastUtils2.showToast(applicationContext2, "分享失败，不支持自动分享", 0);
                        break;
                    case 3:
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("callback_id", c0jl6.LJIIJ);
                        jSONObject4.put("code", -1005);
                        jSONObject4.put("failMsg", "fail, file is not exist");
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("onCloudFileTransfer callback: false, ");
                        sb5.append(jSONObject4);
                        BdpLogger.e("XGroundOpenPlatformListener", StringBuilderCache.release(sb5));
                        Function2<Boolean, String, Unit> function24 = function2;
                        if (function24 != null) {
                            function24.invoke(Boolean.FALSE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4));
                        }
                        ToastUtils toastUtils3 = ToastUtils.INSTANCE;
                        Context applicationContext3 = this.LIZ.getApplicationContext().getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext3, "appContext.applicationContext.applicationContext");
                        toastUtils3.showToast(applicationContext3, "分享失败，文件不存在", 0);
                        break;
                    case 4:
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("callback_id", c0jl6.LJIIJ);
                        jSONObject5.put("code", -1006);
                        jSONObject5.put("failMsg", "fail, file is not readable");
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("onCloudFileTransfer callback: false, ");
                        sb6.append(jSONObject5);
                        BdpLogger.e("XGroundOpenPlatformListener", StringBuilderCache.release(sb6));
                        Function2<Boolean, String, Unit> function25 = function2;
                        if (function25 != null) {
                            function25.invoke(Boolean.FALSE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5));
                        }
                        ToastUtils toastUtils4 = ToastUtils.INSTANCE;
                        Context applicationContext4 = this.LIZ.getApplicationContext().getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext4, "appContext.applicationContext.applicationContext");
                        toastUtils4.showToast(applicationContext4, "分享失败，文件不可读", 0);
                        break;
                    case 5:
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("callback_id", c0jl6.LJIIJ);
                        jSONObject6.put("code", -1007);
                        jSONObject6.put("failMsg", "fail, file is too short");
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("onCloudFileTransfer callback: false, ");
                        sb7.append(jSONObject6);
                        BdpLogger.e("XGroundOpenPlatformListener", StringBuilderCache.release(sb7));
                        Function2<Boolean, String, Unit> function26 = function2;
                        if (function26 != null) {
                            function26.invoke(Boolean.FALSE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject6));
                        }
                        ToastUtils toastUtils5 = ToastUtils.INSTANCE;
                        Context applicationContext5 = this.LIZ.getApplicationContext().getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext5, "appContext.applicationContext.applicationContext");
                        toastUtils5.showToast(applicationContext5, "分享失败，文件太短了", 0);
                        break;
                    case 6:
                        JSONObject jSONObject7 = new JSONObject();
                        jSONObject7.put("callback_id", c0jl6.LJIIJ);
                        jSONObject7.put("code", -1008);
                        jSONObject7.put("failMsg", "fail, auth deny");
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("onCloudFileTransfer callback: false, ");
                        sb8.append(jSONObject7);
                        BdpLogger.e("XGroundOpenPlatformListener", StringBuilderCache.release(sb8));
                        Function2<Boolean, String, Unit> function27 = function2;
                        if (function27 != null) {
                            function27.invoke(Boolean.FALSE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject7));
                        }
                        ToastUtils toastUtils6 = ToastUtils.INSTANCE;
                        Context applicationContext6 = this.LIZ.getApplicationContext().getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext6, "appContext.applicationContext.applicationContext");
                        toastUtils6.showToast(applicationContext6, "分享失败，校验失败", 0);
                        break;
                    case 7:
                        JSONObject jSONObject8 = new JSONObject();
                        jSONObject8.put("callback_id", c0jl6.LJIIJ);
                        jSONObject8.put("code", -1009);
                        jSONObject8.put("failMsg", "fail, can not share without record screen permission");
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("onCloudFileTransfer callback: false, ");
                        sb9.append(jSONObject8);
                        BdpLogger.e("XGroundOpenPlatformListener", StringBuilderCache.release(sb9));
                        Function2<Boolean, String, Unit> function28 = function2;
                        if (function28 != null) {
                            function28.invoke(Boolean.FALSE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject8));
                        }
                        ToastUtils toastUtils7 = ToastUtils.INSTANCE;
                        Context applicationContext7 = this.LIZ.getApplicationContext().getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext7, "appContext.applicationContext.applicationContext");
                        toastUtils7.showToast(applicationContext7, "分享失败，没有权限", 0);
                        break;
                    case 8:
                        JSONObject jSONObject9 = new JSONObject();
                        jSONObject9.put("callback_id", c0jl6.LJIIJ);
                        jSONObject9.put("code", -1010);
                        jSONObject9.put("failMsg", "fail, do not support both sticker id and cut id");
                        Function2<Boolean, String, Unit> function29 = function2;
                        if (function29 != null) {
                            function29.invoke(Boolean.FALSE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject9));
                        }
                        ToastUtils toastUtils8 = ToastUtils.INSTANCE;
                        Context applicationContext8 = this.LIZ.getApplicationContext().getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext8, "appContext.applicationContext.applicationContext");
                        toastUtils8.showToast(applicationContext8, "分享失败，模版id不支持", 0);
                        break;
                    case 9:
                        JSONObject jSONObject10 = new JSONObject();
                        jSONObject10.put("callback_id", c0jl6.LJIIJ);
                        jSONObject10.put("code", -1011);
                        jSONObject10.put("failMsg", "fail, sticker id is invalid");
                        Function2<Boolean, String, Unit> function210 = function2;
                        if (function210 != null) {
                            function210.invoke(Boolean.FALSE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject10));
                        }
                        ToastUtils toastUtils9 = ToastUtils.INSTANCE;
                        Context applicationContext9 = this.LIZ.getApplicationContext().getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext9, "appContext.applicationContext.applicationContext");
                        toastUtils9.showToast(applicationContext9, "分享失败，贴纸id不支持", 0);
                        break;
                    case 10:
                        JSONObject jSONObject11 = new JSONObject();
                        jSONObject11.put("callback_id", c0jl6.LJIIJ);
                        jSONObject11.put("code", -1012);
                        jSONObject11.put("failMsg", "fail, cut id is invalid");
                        Function2<Boolean, String, Unit> function211 = function2;
                        if (function211 != null) {
                            function211.invoke(Boolean.FALSE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject11));
                        }
                        ToastUtils toastUtils10 = ToastUtils.INSTANCE;
                        Context applicationContext10 = this.LIZ.getApplicationContext().getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext10, "appContext.applicationContext.applicationContext");
                        toastUtils10.showToast(applicationContext10, "分享失败，cut id不支持", 0);
                        break;
                    case 11:
                        JSONObject jSONObject12 = new JSONObject();
                        jSONObject12.put("callback_id", c0jl6.LJIIJ);
                        jSONObject12.put("code", -1013);
                        jSONObject12.put("failMsg", "fail, can not get cut id info");
                        Function2<Boolean, String, Unit> function212 = function2;
                        if (function212 != null) {
                            function212.invoke(Boolean.FALSE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject12));
                        }
                        ToastUtils toastUtils11 = ToastUtils.INSTANCE;
                        Context applicationContext11 = this.LIZ.getApplicationContext().getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext11, "appContext.applicationContext.applicationContext");
                        toastUtils11.showToast(applicationContext11, "分享失败，cut id 获取失败", 0);
                        break;
                    case 12:
                        JSONObject jSONObject13 = new JSONObject();
                        jSONObject13.put("callback_id", c0jl6.LJIIJ);
                        jSONObject13.put("code", -1014);
                        jSONObject13.put("failMsg", "fail, permission denied");
                        Function2<Boolean, String, Unit> function213 = function2;
                        if (function213 != null) {
                            function213.invoke(Boolean.FALSE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject13));
                        }
                        ToastUtils toastUtils12 = ToastUtils.INSTANCE;
                        Context applicationContext12 = this.LIZ.getApplicationContext().getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext12, "appContext.applicationContext.applicationContext");
                        toastUtils12.showToast(applicationContext12, "分享失败，权限拒绝了", 0);
                        break;
                    case 13:
                        JSONObject jSONObject14 = new JSONObject();
                        jSONObject14.put("callback_id", c0jl6.LJIIJ);
                        jSONObject14.put("code", -1015);
                        jSONObject14.put("failMsg", "fail, img not support error?");
                        Function2<Boolean, String, Unit> function214 = function2;
                        if (function214 != null) {
                            function214.invoke(Boolean.FALSE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject14));
                        }
                        ToastUtils toastUtils13 = ToastUtils.INSTANCE;
                        Context applicationContext13 = this.LIZ.getApplicationContext().getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext13, "appContext.applicationContext.applicationContext");
                        toastUtils13.showToast(applicationContext13, "分享失败，不支持", 0);
                        break;
                    default:
                        JSONObject jSONObject15 = new JSONObject();
                        jSONObject15.put("callback_id", c0jl6.LJIIJ);
                        jSONObject15.put("code", -1016);
                        jSONObject15.put("failMsg", "fail, unknown error");
                        Function2<Boolean, String, Unit> function215 = function2;
                        if (function215 != null) {
                            function215.invoke(Boolean.FALSE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject15));
                        }
                        ToastUtils toastUtils14 = ToastUtils.INSTANCE;
                        Context applicationContext14 = this.LIZ.getApplicationContext().getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext14, "appContext.applicationContext.applicationContext");
                        toastUtils14.showToast(applicationContext14, "分享失败", 0);
                        break;
                }
            }
        });
    }

    public final void LIZ(String[] urls, String str, Function2<? super Boolean, ? super String, Unit> function2) {
        boolean z;
        CloudFileType cloudFileType;
        Intrinsics.checkNotNullParameter(urls, "urls");
        boolean z2 = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCloudFileTransfer urls:");
        sb.append(urls);
        sb.append(", extra:");
        sb.append(str);
        BdpLogger.i("XGroundOpenPlatformListener", StringBuilderCache.release(sb));
        C0JL6 c0jl6 = new C0JL6(0);
        if (str != null && str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            BdpLogger.d("ShareParams", "extraStr is null");
        } else {
            try {
                JSONObject jSONObject = new JSONObject(str);
                c0jl6.LIZ = jSONObject.optString(MiPushMessage.KEY_TITLE);
                c0jl6.LIZIZ = jSONObject.optString("desc");
                c0jl6.LIZJ = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
                c0jl6.LIZLLL = jSONObject.optString("channel");
                c0jl6.LJ = jSONObject.optString("query");
                c0jl6.LJFF = jSONObject.optString("templateId");
                c0jl6.LJI = jSONObject.optString("imageUrl");
                c0jl6.LJIIJ = jSONObject.optString("callback_id");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.clo1.lis2.ShareParams$Companion", "toShareParams", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("json error ");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                sb2.append(Unit.INSTANCE);
                BdpLogger.e("ShareParams", StringBuilderCache.release(sb2));
            }
        }
        if (urls.length != 0) {
            z2 = false;
        }
        if (z2 && !Intrinsics.areEqual(c0jl6.LIZLLL, UGCMonitor.TYPE_VIDEO) && !Intrinsics.areEqual(c0jl6.LIZLLL, "picture")) {
            LIZJ(c0jl6, function2);
            return;
        }
        if (Intrinsics.areEqual(c0jl6.LIZLLL, UGCMonitor.TYPE_VIDEO)) {
            cloudFileType = CloudFileType.Video;
        } else {
            cloudFileType = CloudFileType.Image;
        }
        C489900J2z.LIZ().LJIIIZ(urls, cloudFileType, new ALambdaS234S0300000_11(c0jl6, (C0JL6) function2, (Function2<? super Boolean, ? super String, Unit>) this, (CloudGameMsgListener) 4), new ALambdaS331S0300000_11(c0jl6, (C0JL6) function2, (Function2<? super Boolean, ? super String, Unit>) this, (CloudGameMsgListener) 94));
    }
}
