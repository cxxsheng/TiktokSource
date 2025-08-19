package com.bytedance.xbridge.cn.gen;

import X.AbstractC1062230ddi;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hunter.jsb.IntAdapter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.CommentJumpUtils;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class xbridge3_Creator_openCommentPanel {
    public static IDLXBridgeMethod create() {
        return new AbstractC1062230ddi() { // from class: X.0ddh
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                Aweme aweme;
                String string;
                String string2;
                InterfaceC1062240ddj params = (InterfaceC1062240ddj) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                JSONObject jSONObject = new JSONObject(params.getComment());
                Map map = null;
                try {
                    GsonBuilder gsonBuilder = new GsonBuilder();
                    gsonBuilder.registerTypeAdapter(Integer.TYPE, new IntAdapter());
                    Comment comment = (Comment) GsonProtectorUtils.fromJson(gsonBuilder.create(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), Comment.class);
                    if (comment != null) {
                        JSONObject jSONObject2 = new JSONObject(params.getAweme());
                        try {
                            GsonBuilder gsonBuilder2 = new GsonBuilder();
                            gsonBuilder2.registerTypeAdapter(Integer.TYPE, new IntAdapter());
                            aweme = (Aweme) GsonProtectorUtils.fromJson(gsonBuilder2.create(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), Aweme.class);
                        } catch (JsonSyntaxException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.com4.js.ope144", "tra2taw", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                            e.getMessage();
                            aweme = null;
                        }
                        Object obj = params.getExtra().get("sentence");
                        if (obj != null) {
                            string = obj.toString();
                        } else {
                            string = null;
                        }
                        Object obj2 = params.getExtra().get("log_extra");
                        if (obj2 instanceof Map) {
                            map = (Map) obj2;
                        }
                        if (params.getForceOpenReply()) {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", "discussion_forum");
                            eventMapBuilderNewBuilder.appendParam("enter_method", "click_reply_button");
                            eventMapBuilderNewBuilder.appendParam("comment_category", "reply");
                            if (map != null) {
                                for (Map.Entry entry : map.entrySet()) {
                                    eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
                                }
                            }
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_text", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.jsb.OpenCommentPanelMethod", "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.jsb.OpenCommentPanelMethod", "handle", "(Lcom/bytedance/sdk/xbridge/cn/registry/core/IBDXBridgeContext;Lcom/ss/android/ugc/aweme/hotspot/hotsearch/comment/jsb/AbsOpenCommentPanelMethodIDL$OpenCommentPanelParamModel;Lcom/bytedance/sdk/xbridge/cn/registry/core/model/idl/CompletionBlock;)V", "0");
                        }
                        String previousPage = params.getPreviousPage();
                        CommentListScene commentListScene = CommentListScene.HYBRID;
                        String enterMethod = params.getEnterMethod();
                        boolean forceOpenReply = params.getForceOpenReply();
                        String str = "";
                        if (string == null) {
                            string = "";
                        }
                        Object obj3 = params.getExtra().get("sentence_id");
                        if (obj3 != null && (string2 = obj3.toString()) != null) {
                            str = string2;
                        }
                        CommentJumpUtils.LIZ(previousPage, commentListScene, comment, enterMethod, forceOpenReply, aweme, string, str, null, map);
                    }
                } catch (JsonSyntaxException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.hot.hot1.com4.js.ope144", "transformToComment", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    e2.getMessage();
                }
            }
        };
    }
}
