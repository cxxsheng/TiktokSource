package com.bytedance.bdp.app.miniapp.se.game;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.ThreadPools;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapphost.util.JsonBuilder;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MoreGameManager extends ContextService<BdpAppContext> {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public MoreGameManager(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    public String jump2Game(String str, String str2, String str3, String str4, String str5) throws JSONException {
        JsonBuilder jsonBuilder;
        if (TextUtils.isEmpty(str)) {
            return MGUtil.mkMsg(false, "location is required");
        }
        JSONObject readContent = ((MGDataManager) getAppContext().getService(MGDataManager.class)).getReadContent();
        if (readContent == null) {
            return MGUtil.mkMsg(false, "cannot get data");
        }
        final MGMetaInfoDataEntity mGMetaInfoDataEntityStr2AppMetaInfoData = MGUtil.str2AppMetaInfoData(readContent.optString("originInfo"));
        if (mGMetaInfoDataEntityStr2AppMetaInfoData == null) {
            return MGUtil.mkMsg(false, "cannot rebuild originInfo");
        }
        JSONObject jSONObjectOptJSONObject = readContent.optJSONObject("targetInfoMap");
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has(str2)) {
            final MGMetaInfoDataEntity mGMetaInfoDataEntityStr2AppMetaInfoData2 = MGUtil.str2AppMetaInfoData(jSONObjectOptJSONObject.optString(str2));
            if (mGMetaInfoDataEntityStr2AppMetaInfoData2 == null) {
                return MGUtil.mkMsg(false, "cannot rebuild targetInfo");
            }
            JSONObject launchOption = ((MGDataManager) getAppContext().getService(MGDataManager.class)).getLaunchOption(str2);
            if (TextUtils.isEmpty(str3)) {
                str3 = launchOption.optString("versionType");
            }
            mGMetaInfoDataEntityStr2AppMetaInfoData2.g = str3;
            JsonBuilder jsonBuilder2 = new JsonBuilder(launchOption);
            if (!TextUtils.isEmpty(str4)) {
                jsonBuilder2.put("query", str4);
            }
            if (!TextUtils.isEmpty(str5)) {
                jsonBuilder = new JsonBuilder(str5);
            } else {
                jsonBuilder = new JsonBuilder(launchOption.optJSONObject("extraData"));
            }
            jsonBuilder.put("location", str);
            jsonBuilder2.put("extraData", jsonBuilder.build());
            final BdpAppContext appContext = getAppContext();
            final JSONObject jSONObjectBuild = jsonBuilder2.build();
            if (TextUtils.isEmpty(mGMetaInfoDataEntityStr2AppMetaInfoData2.a)) {
                return MGUtil.mkMsg(false, "error src or dest appInfo");
            }
            ThreadUtil.runOnWorkThread(new Runnable() { // from class: X.0Iyw
                public CallbackRunnable _d_p;
                public final /* synthetic */ boolean c = false;

                /* JADX WARN: Removed duplicated region for block: B:33:0x00d9  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r17 = this;
                        r2 = r17
                        com.bytedance.bdp.app.miniapp.se.game.MGMetaInfoDataEntity r1 = r2
                        java.lang.String r8 = r1.a
                        com.bytedance.bdp.app.miniapp.se.game.MGMetaInfoDataEntity r0 = r3
                        java.lang.String r10 = r0.a
                        java.lang.String r0 = r1.g
                        com.bytedance.bdp.bdpbase.schema.SchemaInfo$VersionType r7 = com.bytedance.bdp.bdpbase.schema.SchemaInfo.VersionType.valueOf(r0)
                        boolean r0 = r2.c
                        if (r0 == 0) goto L2a
                        com.bytedance.bdp.app.miniapp.se.game.MGMetaInfoDataEntity r0 = r3
                        boolean r0 = r0.d
                        if (r0 == 0) goto Ld9
                        com.bytedance.bdp.bdpbase.schema.SchemaInfo$VersionType r7 = com.bytedance.bdp.bdpbase.schema.SchemaInfo.VersionType.latest
                        java.lang.String r1 = r7.name()
                        com.bytedance.bdp.app.miniapp.se.game.MGMetaInfoDataEntity r0 = r2
                        java.lang.String r0 = r0.g
                        boolean r0 = r1.equals(r0)
                        if (r0 == 0) goto Ld9
                    L2a:
                        org.json.JSONObject r3 = r5
                        if (r3 != 0) goto L43
                        com.bytedance.bdp.appbase.context.BdpAppContext r1 = r4
                        java.lang.Class<com.bytedance.bdp.app.miniapp.se.game.MGDataManager> r0 = com.bytedance.bdp.app.miniapp.se.game.MGDataManager.class
                        com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
                        com.bytedance.bdp.app.miniapp.se.game.MGDataManager r0 = (com.bytedance.bdp.app.miniapp.se.game.MGDataManager) r0
                        org.json.JSONObject r3 = r0.getLaunchOption(r8)
                        if (r3 != 0) goto L43
                        org.json.JSONObject r3 = new org.json.JSONObject
                        r3.<init>()
                    L43:
                        java.lang.String r6 = "extraData"
                        org.json.JSONObject r5 = r3.optJSONObject(r6)
                        if (r5 != 0) goto L50
                        org.json.JSONObject r5 = new org.json.JSONObject
                        r5.<init>()
                    L50:
                        com.tt.miniapphost.util.JsonBuilder r4 = new com.tt.miniapphost.util.JsonBuilder
                        r4.<init>()
                        com.bytedance.bdp.app.miniapp.se.game.MGMetaInfoDataEntity r0 = r3
                        java.lang.String r1 = r0.a
                        java.lang.String r0 = "appId"
                        r4.put(r0, r1)
                        r4.put(r6, r5)
                        org.json.JSONObject r0 = r4.build()
                        java.lang.String r13 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
                        java.lang.String r0 = "startPage"
                        java.lang.String r11 = r3.optString(r0)
                        java.lang.String r0 = "query"
                        java.lang.String r12 = r3.optString(r0)
                        com.bytedance.bdp.app.miniapp.se.game.MGMetaInfoDataEntity r0 = r2
                        java.lang.String r0 = r0.j
                        boolean r0 = android.text.TextUtils.isEmpty(r0)
                        if (r0 == 0) goto Ld4
                        java.lang.String r0 = "path"
                        java.lang.String r3 = r3.optString(r0)
                    L85:
                        boolean r0 = android.text.TextUtils.isEmpty(r3)
                        if (r0 != 0) goto Lc2
                        boolean r0 = android.text.TextUtils.isEmpty(r11)
                        if (r0 == 0) goto L92
                        r11 = r3
                    L92:
                        r0 = 63
                        int r1 = r3.indexOf(r0)
                        boolean r0 = android.text.TextUtils.isEmpty(r12)
                        if (r0 == 0) goto Lc2
                        if (r1 < 0) goto Lc2
                        int r0 = r3.length()
                        if (r1 >= r0) goto Lc2
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "http://"
                        r1.append(r0)
                        r1.append(r3)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        android.net.Uri r0 = android.net.Uri.parse(r0)
                        org.json.JSONObject r0 = com.tt.miniapp.util.PageUtil.getQueryObject(r0)
                        java.lang.String r12 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
                    Lc2:
                        com.bytedance.bdp.app.miniapp.se.game.MGMetaInfoDataEntity r0 = r2
                        boolean r15 = r0.e
                        boolean r0 = r0.f
                        com.bytedance.bdp.appbase.context.BdpAppContext r9 = r4
                        java.lang.String r14 = r7.name()
                        r16 = r0
                        com.tt.miniapp.process.bridge.InnerHostProcessBridge.jumpToApp(r8, r9, r10, r11, r12, r13, r14, r15, r16)
                        return
                    Ld4:
                        com.bytedance.bdp.app.miniapp.se.game.MGMetaInfoDataEntity r0 = r2
                        java.lang.String r3 = r0.j
                        goto L85
                    Ld9:
                        com.bytedance.bdp.bdpbase.schema.SchemaInfo$VersionType r7 = com.bytedance.bdp.bdpbase.schema.SchemaInfo.VersionType.current
                        goto L2a
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC488470Iyw.run():void");
                }
            }, ThreadPools.defaults());
            ((ForeBackgroundService) appContext.getService(ForeBackgroundService.class)).pauseBackgroundOverLimitTimeStrategy();
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("realJumpTarget: [");
                sb.append(mGMetaInfoDataEntityStr2AppMetaInfoData.a);
                sb.append(" / ");
                sb.append(mGMetaInfoDataEntityStr2AppMetaInfoData.b);
                sb.append("] => [");
                sb.append(mGMetaInfoDataEntityStr2AppMetaInfoData2.a);
                sb.append(" / ");
                sb.append(mGMetaInfoDataEntityStr2AppMetaInfoData2.b);
                sb.append("](");
                sb.append(mGMetaInfoDataEntityStr2AppMetaInfoData2.g);
                sb.append(")");
                BdpLogger.d("_MG_Jump", StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("jumping to ");
            sb2.append(mGMetaInfoDataEntityStr2AppMetaInfoData2.a);
            return MGUtil.mkMsg(true, StringBuilderCache.release(sb2));
        }
        return MGUtil.mkMsg(false, "cannot get targetInfo");
    }
}
