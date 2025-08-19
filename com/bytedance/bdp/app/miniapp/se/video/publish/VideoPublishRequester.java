package com.bytedance.bdp.app.miniapp.se.video.publish;

import X.AbstractC478080IiB;
import X.C478040Ii7;
import X.C478070IiA;
import X.C478090IiC;
import X.C479180Ijx;
import X.C479190Ijy;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.account.UserInfoManager;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishInfo;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS611S0200000_35;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class VideoPublishRequester extends AbstractC478080IiB<VideoPublishInfo> {
    public static final /* synthetic */ int LIZJ = 0;

    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public final String getHostSessionParam() throws ReqParamError {
        String str = ((UserInfoManager) this.LIZ.getService(UserInfoManager.class)).getHostClientUserInfo().sessionId;
        if (str != null && str.length() > 0) {
            return str;
        }
        throw new ReqParamError("host session is empty");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPublishRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // X.AbstractC478080IiB
    public final C478070IiA LJ(VideoPublishInfo videoPublishInfo) {
        VideoPublishInfo videoPublishInfo2 = videoPublishInfo;
        Intrinsics.checkNotNullParameter(videoPublishInfo2, "<this>");
        String appId = BdpAppInfoUtil.getInstance().getAppId();
        Intrinsics.checkNotNullExpressionValue(appId, "getInstance().appId");
        C478090IiC c478090IiC = new C478090IiC(Long.parseLong(appId), videoPublishInfo2.getAppInfo().getAppId());
        c478090IiC.LIZLLL = videoPublishInfo2.getExtraInfo().getMicroAppAnchorInfo().getAnchorTitle();
        c478090IiC.LJ = videoPublishInfo2.getExtraInfo().getMicroAppAnchorInfo().getAnchorPath();
        c478090IiC.LJFF = videoPublishInfo2.getExtraInfo().getMicroAppAnchorInfo().getAnchorPath();
        c478090IiC.LJI = videoPublishInfo2.getExtraInfo().getMicroAppAnchorInfo().getAnchorDescription();
        c478090IiC.LJII = UGCMonitor.TYPE_VIDEO;
        c478090IiC.LJIIJ = videoPublishInfo2.getExtraInfo().toJSON();
        return new C478070IiA(c478090IiC);
    }

    public final NetResult<C478040Ii7> LJFF(VideoPublishInfo params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Chain map = Chain.Companion.create().map(new ALambdaS611S0200000_35(this, params, 15)).join(new ALambdaS948S0100000_11(this, 192)).map(AFLambdaS424S0000000_11.get$arr$(87));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(88);
        return (NetResult) map.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hon
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        }).getOrNull(6000L, TimeUnit.MILLISECONDS);
    }

    @Override // X.AbstractC478080IiB
    public final VideoPublishInfo LIZJ(VideoPublishInfo videoPublishInfo, C479190Ijy videoMessageModel) throws JSONException {
        JSONObject jSONObject;
        VideoPublishInfo originParams = videoPublishInfo;
        Intrinsics.checkNotNullParameter(originParams, "originParams");
        Intrinsics.checkNotNullParameter(videoMessageModel, "videoMessageModel");
        C479180Ijx c479180Ijx = videoMessageModel.LIZIZ;
        try {
            String str = c479180Ijx.LIZJ;
            if (str == null) {
                str = "{}";
            }
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.vi.pu.vid182", "merser1vimeres1", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("anchor");
        if (jSONObjectOptJSONObject != null) {
            if (!TextUtils.isEmpty(c479180Ijx.LIZ)) {
                jSONObjectOptJSONObject.put(MiPushMessage.KEY_TITLE, c479180Ijx.LIZ);
            }
            if (!TextUtils.isEmpty(c479180Ijx.LIZIZ)) {
                jSONObjectOptJSONObject.put(MiPushMessage.KEY_DESC, c479180Ijx.LIZIZ);
            }
        }
        return originParams.copy(originParams.appInfo, originParams.from, originParams.title, originParams.videoPath, originParams.taskIds, originParams.videoDuration, originParams.textStickers, originParams.hashtagStickers, originParams.mentionStickers, originParams.customStickers, originParams.mentionTitleMarkers, originParams.hashtagTitleMarkers, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }
}
