package com.bytedance.ug.sdk.luckydog.api.depend.container.model;

import X.C1IF7;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class ShareInfo {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public C1IF7 LJII;
    public boolean LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public JSONObject LJIIJJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareInfo{mChannel='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", mStrategy='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", mContentType='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", mTitle='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", mText='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append(", mImageUrl='");
        sb.append(this.LJFF);
        sb.append('\'');
        sb.append(", mTargetUrl='");
        sb.append(this.LJI);
        sb.append('\'');
        sb.append(", mTokenShareInfo=");
        sb.append(this.LJII);
        sb.append(", mIsShowPanel=");
        sb.append(this.LJIIIIZZ);
        sb.append(", mVideoUrl='");
        sb.append(this.LJIIIZ);
        sb.append('\'');
        sb.append(", mPanelId='");
        sb.append(this.LJIIJ);
        sb.append('\'');
        sb.append(", mExtra=");
        sb.append(this.LJIIJJI);
        sb.append(", mRawData=");
        sb.append((Object) null);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static ShareInfo extract(JSONObject jSONObject) {
        ShareInfo shareInfo = new ShareInfo();
        if (jSONObject == null) {
            return shareInfo;
        }
        String strOptString = jSONObject.optString("channel");
        String strOptString2 = jSONObject.optString("strategy");
        String strOptString3 = jSONObject.optString("content_type");
        String strOptString4 = jSONObject.optString(MiPushMessage.KEY_TITLE);
        String strOptString5 = jSONObject.optString("abstract");
        String strOptString6 = jSONObject.optString("target_url");
        String strOptString7 = jSONObject.optString("video_url");
        String strOptString8 = jSONObject.optString("image_url");
        String strOptString9 = jSONObject.optString("panel_id");
        boolean zOptBoolean = jSONObject.optBoolean("show_panel");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("token");
        if (jSONObjectOptJSONObject != null) {
            C1IF7 c1if7 = new C1IF7();
            c1if7.LIZ = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_TITLE);
            c1if7.LIZIZ = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_DESC);
            c1if7.LIZJ = jSONObjectOptJSONObject.optString("tips");
            shareInfo.LJII = c1if7;
        }
        shareInfo.LJIIJJI = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
        shareInfo.LIZ = strOptString;
        shareInfo.LIZIZ = strOptString2;
        shareInfo.LIZJ = strOptString3;
        shareInfo.LIZLLL = strOptString4;
        shareInfo.LJ = strOptString5;
        shareInfo.LJI = strOptString6;
        shareInfo.LJFF = strOptString8;
        shareInfo.LJIIIZ = strOptString7;
        shareInfo.LJIIIIZZ = zOptBoolean;
        shareInfo.LJIIJ = strOptString9;
        return shareInfo;
    }
}
