package com.tt.miniapp.event.origin;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.util.MiniAppSchemaParseHelper;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.game.DiversionTool;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class OriginHelper extends ContextService<BdpAppContext> {
    public volatile JSONObject sOrigin;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    private JSONObject buildOrigin() throws JSONException {
        IAppInfo appInfo = getAppContext().getAppInfo();
        if (appInfo == null) {
            BdpLogger.e("OriginHelper", "null appInfo or empty schema");
            return null;
        }
        SchemaInfo schemeInfo = appInfo.getSchemeInfo();
        if (schemeInfo == null) {
            BdpLogger.e("OriginHelper", "null schema");
            return null;
        }
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("schema: ");
            sb.append(schemeInfo);
            BdpLogger.d("OriginHelper", StringBuilderCache.release(sb));
        }
        String customField = schemeInfo.getCustomField("origin_entrance");
        if (TextUtils.isEmpty(customField)) {
            JSONObject jSONObject = new JSONObject();
            String location = MiniAppSchemaParseHelper.INSTANCE.getLocation(appInfo.getSchemeInfo());
            jSONObject.put("oe_launch_from", CharacterUtils.null2Empty(appInfo.getLaunchFrom()));
            jSONObject.put("oe_location", CharacterUtils.null2Empty(location));
            jSONObject.put("oe_group_id", CharacterUtils.null2Empty(((DiversionTool) getAppContext().getService(DiversionTool.class)).getGroupId()));
            return jSONObject;
        }
        return new JSONObject(customField);
    }

    public JSONObject buildOriginJsonForJump() throws JSONException {
        IAppInfo appInfo = getAppContext().getAppInfo();
        if (appInfo == null) {
            BdpLogger.e("OriginHelper", "null appInfo or empty schema");
            return null;
        }
        SchemaInfo schemeInfo = appInfo.getSchemeInfo();
        if (schemeInfo == null) {
            BdpLogger.e("OriginHelper", "null schema");
            return null;
        }
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("schema: ");
            sb.append(schemeInfo);
            BdpLogger.d("OriginHelper", StringBuilderCache.release(sb));
        }
        JSONObject jSONObject = new JSONObject();
        String location = MiniAppSchemaParseHelper.INSTANCE.getLocation(appInfo.getSchemeInfo());
        try {
            jSONObject.put("oe_launch_from", CharacterUtils.null2Empty(appInfo.getLaunchFrom()));
            jSONObject.put("oe_location", CharacterUtils.null2Empty(location));
            jSONObject.put("oe_group_id", CharacterUtils.null2Empty(((DiversionTool) getAppContext().getService(DiversionTool.class)).getGroupId()));
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.ev.ori5.ori6", "buorijfoju", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("OriginHelper", e);
            return jSONObject;
        }
    }

    public JSONObject getOriginJson() {
        if (this.sOrigin != null) {
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cache OriginJson: ");
                sb.append(this.sOrigin);
                BdpLogger.d("OriginHelper", StringBuilderCache.release(sb));
            }
            return this.sOrigin;
        }
        synchronized (OriginHelper.class) {
            if (this.sOrigin != null) {
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("cache OriginJson: ");
                    sb2.append(this.sOrigin);
                    BdpLogger.d("OriginHelper", StringBuilderCache.release(sb2));
                }
                return this.sOrigin;
            }
            try {
                this.sOrigin = buildOrigin();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.ev.ori5.ori6", "gorij", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("OriginHelper", "buildOriginFailed", e);
                this.sOrigin = null;
            }
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("OriginHelper", "getOriginJson: " + this.sOrigin);
            }
            if (this.sOrigin == null) {
                return null;
            }
            return this.sOrigin;
        }
    }

    public OriginHelper(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    public String addOriginIfNeeded(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return addOriginIfNeeded(Uri.parse(str)).toString();
    }

    private Uri addOriginIfNeeded(Uri uri) {
        JSONObject jSONObjectBuildOriginJsonForJump;
        if (uri.getQueryParameter("origin_entrance") != null || (jSONObjectBuildOriginJsonForJump = buildOriginJsonForJump()) == null) {
            return uri;
        }
        SchemaInfo.Builder builder = new SchemaInfo.Builder(uri);
        builder.customField("origin_entrance", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectBuildOriginJsonForJump));
        return Uri.parse(builder.build().toSchema());
    }
}
