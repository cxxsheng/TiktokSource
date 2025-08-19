package com.ss.android.ugc.aweme.openplatform.share;

import X.C20843916ag;
import X.C502410JgK;
import X.C967100bAH;
import Y.AConsumerS129S0100000_42;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.ugc.aweme.commerce.Anchor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS110S1200000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class OpenPlatformVideoAnchorPublishCallback implements PublishCallback {
    public static final C20843916ag Companion = new Object() { // from class: X.16ag
    };

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "OpenPlatformVideoAnchorPublishCallback";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onNoClickProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdateV2(String str, float f) {
        PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onFinish(EndResult result, PublishModel model) {
        String strOptString;
        Object objCreateFailure;
        String aid;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        PublishCallback.DefaultImpls.onFinish(this, result, model);
        if (result instanceof C502410JgK) {
            CreateBaseAwemeResponse createBaseAwemeResponse = ((C502410JgK) result).LIZ;
            if (createBaseAwemeResponse instanceof CreateAwemeResponse) {
                Intrinsics.checkNotNull(createBaseAwemeResponse, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse");
                Aweme aweme = ((CreateAwemeResponse) createBaseAwemeResponse).aweme;
                Anchor anchor = model.getEditModel().getCommerceModel().getAnchor();
                String str = "";
                if (anchor != null) {
                    try {
                        String content = anchor.getContent();
                        if (content == null) {
                            content = "";
                        }
                        JSONObject jSONObject = new JSONObject(content);
                        strOptString = new JSONObject(jSONObject.optString(MiPushMessage.KEY_EXTRA)).optString("ttgame_showcase_mgr_game_id", "");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        try {
                            if (StringsKt__StringsKt.isBlank(strOptString) && (strOptString = anchor.getId()) == null) {
                                strOptString = "";
                            }
                            if (StringsKt__StringsKt.isBlank(strOptString)) {
                                SchemaInfo schemaInfo = SchemaInfo.Companion.parse(jSONObject.optString("schema", ""));
                                if (schemaInfo != null) {
                                    String appId = schemaInfo.getAppId();
                                    if (appId != null) {
                                        str = appId;
                                    }
                                }
                            } else {
                                str = strOptString;
                            }
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            th = th;
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.sha.ope165", "gancmpidfpubmod", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                            str = strOptString;
                            Result.m1865boximpl(objCreateFailure);
                            if (!((C967100bAH) VideoAnchorCheck.LIZIZ.getValue()).LIZIZ()) {
                                return;
                            } else {
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        strOptString = str;
                    }
                    Result.m1865boximpl(objCreateFailure);
                }
                if (!((C967100bAH) VideoAnchorCheck.LIZIZ.getValue()).LIZIZ() && aweme != null && (aid = aweme.getAid()) != null && !StringsKt__StringsKt.isBlank(aid) && (!StringsKt__StringsKt.isBlank(str))) {
                    Observable.timer(((C967100bAH) r1.getValue()).LIZ(), TimeUnit.SECONDS).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS110S1200000_28(aweme, this, str, 4), 78), new AConsumerS129S0100000_42((Function1) AFLambdaS383S0000000_25.get$arr$(460), 78));
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    @Deprecated(message = "请使用onStageUpdateV2")
    public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
        PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
    }

    public final void reportVideoBindStatus(String str, String str2, String str3, boolean z) {
        String str4;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", str);
        linkedHashMap.put("group_id", str2);
        linkedHashMap.put("author_id", str3);
        if (z) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        linkedHashMap.put("bind_status", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_author_bind_status_verify", linkedHashMap, "com.ss.android.ugc.aweme.openplatform.share.OpenPlatformVideoAnchorPublishCallback", "com.ss.android.ugc.aweme.openplatform.share.OpenPlatformVideoAnchorPublishCallback", "reportVideoBindStatus", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "0");
    }
}
