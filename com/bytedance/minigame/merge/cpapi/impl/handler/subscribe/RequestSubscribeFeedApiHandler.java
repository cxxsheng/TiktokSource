package com.bytedance.minigame.merge.cpapi.impl.handler.subscribe;

import X.AbstractC2300911Ev8;
import X.C0JDC;
import X.C2300921Ev9;
import X.C2300971EvE;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedModel;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedService;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes47.dex */
public final class RequestSubscribeFeedApiHandler extends AbstractC2300911Ev8 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestSubscribeFeedApiHandler(IApiRuntime apiRuntime, ApiInfoEntity appInfoEntity) {
        super(apiRuntime, appInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(appInfoEntity, "appInfoEntity");
    }

    @Override // X.AbstractC2300911Ev8
    public void handleApi(C2300921Ev9 paramParser, ApiInvokeInfo apiInvokeInfo) {
        Unit unit;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = paramParser.LIZJ;
            if (jSONArray != null) {
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    String string = JSONArrayProtectorUtils.getString(jSONArray, i);
                    Intrinsics.checkNotNullExpressionValue(string, "it.getString(index)");
                    arrayList.add(string);
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.cp.im.ha.sub.req9", "hapi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        ((SubscribeFeedService) getContext().getService(SubscribeFeedService.class)).showCpSubscribeFeedDialog(getContext().getCurrentActivity(), new C0JDC() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.subscribe.RequestSubscribeFeedApiHandler.handleApi.2
            @Override // X.C0JDC
            public void onDialogShowResult(int i2, String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                switch (i2) {
                    case 0:
                        RequestSubscribeFeedApiHandler requestSubscribeFeedApiHandler = RequestSubscribeFeedApiHandler.this;
                        C2300971EvE c2300971EvE = new C2300971EvE();
                        c2300971EvE.LIZ.put("success", Boolean.TRUE);
                        c2300971EvE.LIZ.put("errNo", 0);
                        c2300971EvE.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "ok");
                        requestSubscribeFeedApiHandler.callbackOk(c2300971EvE.LIZ);
                        break;
                    case 1:
                        RequestSubscribeFeedApiHandler requestSubscribeFeedApiHandler2 = RequestSubscribeFeedApiHandler.this;
                        C2300971EvE c2300971EvE2 = new C2300971EvE();
                        c2300971EvE2.LIZ.put("success", Boolean.FALSE);
                        c2300971EvE2.LIZ.put("errNo", 0);
                        c2300971EvE2.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "ok");
                        requestSubscribeFeedApiHandler2.callbackOk(c2300971EvE2.LIZ);
                        break;
                    case 3:
                        RequestSubscribeFeedApiHandler.this.callbackHostPermissionControl();
                        break;
                    case 4:
                        RequestSubscribeFeedApiHandler.this.callbackNoPermission();
                        break;
                    case 5:
                        RequestSubscribeFeedApiHandler.this.callbackNotLogin();
                        break;
                    case 6:
                        RequestSubscribeFeedApiHandler.this.callbackInvalidType();
                        break;
                    case 7:
                        RequestSubscribeFeedApiHandler.this.callbackInvalidParams();
                        break;
                    case 8:
                        RequestSubscribeFeedApiHandler.this.callbackNetworkError();
                        break;
                    case 9:
                        RequestSubscribeFeedApiHandler.this.callbackServiceError(errMsg);
                        break;
                    case 10:
                        RequestSubscribeFeedApiHandler.this.callbackInternalError(errMsg);
                        break;
                    case 11:
                        RequestSubscribeFeedApiHandler.this.callbackFrequencyControl();
                        break;
                }
            }
        }, paramParser.LIZ, new SubscribeFeedModel(arrayList, paramParser.LIZIZ, paramParser.LIZLLL, null));
    }
}
