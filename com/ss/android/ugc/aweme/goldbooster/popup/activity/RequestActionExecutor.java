package com.ss.android.ugc.aweme.goldbooster.popup.activity;

import X.C0WJ2;
import X.C1139710feg;
import X.C1143240fkN;
import X.C1144960fn9;
import X.InterfaceC1145030fnG;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.goldbooster.api.LuckyCatApi;
import com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupAction;
import com.ss.android.ugc.aweme.goldbooster_api.popup.RequestActionParams;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS248S0300000_25;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class RequestActionExecutor implements InterfaceC1145030fnG {
    public final PopupAction LIZ;
    public final IGoldBoosterDialog LIZIZ;

    public RequestActionExecutor(Context context, PopupAction action) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = action;
        this.LIZIZ = GoldBoosterDialogDowngradeImpl.LIZ();
    }

    @Override // X.InterfaceC1145030fnG
    public final void LIZ(Function1<? super String, Unit> onSuccess, Function1<? super String, Unit> onFailed) {
        JsonObject jsonObject;
        String strRelease;
        Observable<C1139710feg<JsonElement>> observablePost;
        Observable<C1139710feg<JsonElement>> observableSubscribeOn;
        Observable<C1139710feg<JsonElement>> observableObserveOn;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        if (this.LIZ.getType() == 2 && (this.LIZ.getParams() instanceof RequestActionParams)) {
            C1144960fn9 params = this.LIZ.getParams();
            Intrinsics.checkNotNull(params, "null cannot be cast to non-null type com.ss.android.ugc.aweme.goldbooster_api.popup.RequestActionParams");
            RequestActionParams requestActionParams = (RequestActionParams) params;
            Uri uri = Uri.parse(requestActionParams.getUrl());
            HashMap map = new HashMap();
            for (String str : uri.getQueryParameterNames()) {
                map.put(str, uri.getQueryParameter(str));
            }
            String path = uri.getPath();
            if (path != null) {
                JsonObject jsonObject2 = new JsonObject();
                if (requestActionParams.getJsonElement() != null) {
                    try {
                        JsonElement jsonElement = requestActionParams.getJsonElement();
                        if (jsonElement == null || (jsonObject = jsonElement.getAsJsonObject()) == null) {
                            jsonObject = new JsonObject();
                        }
                        jsonObject2 = jsonObject;
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.po.act.req12", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                if (uri.getHost() != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(uri.getScheme());
                    sb.append("://");
                    sb.append(uri.getHost());
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = null;
                }
                int method = requestActionParams.getMethod();
                if (method != 0) {
                    if (method != 1) {
                        onFailed.invoke(this.LIZ.getFailAction());
                        C0WJ2 currentDialogInfo = this.LIZIZ.getCurrentDialogInfo();
                        if (currentDialogInfo != null) {
                            GoldBoosterDialogDowngradeImpl.LIZ().mobClickFailureEvent(String.valueOf(this.LIZ.getType()), null, "request method invalid", currentDialogInfo);
                            return;
                        }
                        return;
                    }
                    LuckyCatApi.LIZ.getClass();
                    observablePost = C1143240fkN.LIZ(strRelease).post(path, map, jsonObject2);
                } else {
                    LuckyCatApi.LIZ.getClass();
                    observablePost = C1143240fkN.LIZ(strRelease).get(path, map);
                }
                if (observablePost == null || (observableSubscribeOn = observablePost.subscribeOn(Schedulers.io())) == null || (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) == null) {
                    return;
                }
                observableObserveOn.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS248S0300000_25(this, (RequestActionExecutor) onFailed, onSuccess, (Function1<? super String, Unit>) 6), 69), new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(this, (RequestActionExecutor) onFailed, (Function1<? super String, Unit>) 31), 69));
            }
        }
    }
}
