package com.bytedance.minigame.merge.app.minigame.business.social.rank;

import X.C483820IrR;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppSchemaParseHelper;
import com.bytedance.minigame.merge.netapi.apt.miniGame.service.AbsRankRequester;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class RankRequester extends AbsRankRequester {
    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public String getPlatformSessionParam() throws ReqParamError {
        String strLIZJ = C483820IrR.LIZJ(getAppIdParam());
        if (strLIZJ != null) {
            return strLIZJ;
        }
        throw new ReqParamError("platform session is empty");
    }

    @Override // com.bytedance.minigame.merge.netapi.apt.miniGame.service.AbsRankRequester
    public String getQuery_GetRank_ScopeToken() {
        JSONArray jSONArrayOptJSONArray;
        String extra = MiniAppSchemaParseHelper.INSTANCE.getExtra(((AbsRankRequester) this).appContext.getAppInfo().getSchemeInfo());
        if (extra != null && extra.length() != 0 && (jSONArrayOptJSONArray = new JSONObject(extra).optJSONArray("rankScopes")) != null && jSONArrayOptJSONArray.length() > 0) {
            return jSONArrayOptJSONArray.optJSONObject(0).optString("scopeToken");
        }
        return "";
    }

    @Override // com.bytedance.minigame.merge.netapi.apt.miniGame.service.AbsRankRequester
    public String getQuery_GetRank_ScopeType() {
        JSONArray jSONArrayOptJSONArray;
        String extra = MiniAppSchemaParseHelper.INSTANCE.getExtra(((AbsRankRequester) this).appContext.getAppInfo().getSchemeInfo());
        if (extra != null && extra.length() != 0 && (jSONArrayOptJSONArray = new JSONObject(extra).optJSONArray("rankScopes")) != null && jSONArrayOptJSONArray.length() > 0) {
            return jSONArrayOptJSONArray.optJSONObject(0).optString("scopeType");
        }
        return "";
    }

    @Override // com.bytedance.minigame.merge.netapi.apt.miniGame.service.AbsRankRequester
    public String getRankScopesParam() {
        JSONArray jSONArrayOptJSONArray;
        String extra = MiniAppSchemaParseHelper.INSTANCE.getExtra(((AbsRankRequester) this).appContext.getAppInfo().getSchemeInfo());
        if (TextUtils.isEmpty(extra) || (jSONArrayOptJSONArray = new JSONObject(extra).optJSONArray("rankScopes")) == null) {
            return null;
        }
        return jSONArrayOptJSONArray.toString();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RankRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
