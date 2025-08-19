package com.ss.android.ugc.aweme.plugin.xground.player.api;

import X.InterfaceC789150Uqk;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.plugin.xground.player.api.DependCallBack;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface XGroundPlayerDepend {
    void LIZ(boolean z, InterfaceC789150Uqk interfaceC789150Uqk);

    void cancelPublishHighlight();

    void checkRealNameAuthCode(String str, String str2, String str3, int i, int i2, String str4, String str5, Function3<? super Integer, ? super String, ? super JsonObject, Unit> function3);

    void doALog(String str, String str2, String str3, Throwable th);

    void downloadApk(Context context, String str, String str2, DependCallBack dependCallBack);

    void getAgreementUrl(String str, Function6<? super Integer, ? super String, ? super String, ? super String, ? super String, ? super String, Unit> function6);

    long getAppVersionCode();

    String getCurrentUserId();

    String getDeviceId();

    Observable<Boolean> getGameCollectState(String str);

    String getInstallId();

    long getNetworkSpeed();

    String getSessionId();

    Map<String, String> getTTokenHeaders();

    Observable<String> getToken(String str);

    int getUserAuthStatus();

    Map<String, String> getUserInfo();

    void initLiveGameEnv(Context context, String str, String str2, CompositeDisposable compositeDisposable, Function3<? super String, ? super Integer, ? super String, Unit> function3, Function2<? super String, ? super Function2<? super Boolean, ? super String, Unit>, Unit> function2);

    void isActionFinished(String str, int i, Function3<? super Integer, ? super String, ? super Boolean, Unit> function3);

    boolean isAppLogin();

    boolean isPluginInstalled();

    void joinGroup(String str, DependCallBack dependCallBack);

    void liveGamePay(String str);

    void openAuthorizeWithCallBack(FragmentActivity fragmentActivity, Bundle bundle, DependCallBack dependCallBack);

    void openCJPayWithCallBack(Context context, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, DependCallBack dependCallBack);

    void playRewardedAdWithCallback(Context context, String str, String str2, JSONObject jSONObject, DependCallBack dependCallBack);

    void postTwoFactorRealNameData(String str, String str2, String str3, String str4, int i, String str5, String str6, String str7, Function3<? super Integer, ? super String, ? super JsonObject, Unit> function3);

    void publishHighlight(Activity activity, DependHighlightInfo dependHighlightInfo, HighlightCallback highlightCallback, int i);

    void realNameExchange(FragmentActivity fragmentActivity, String str, boolean z, String str2, DependCallBack dependCallBack);

    void sendGameRoomInviteRequest(String str, String str2, CloudGameInfo cloudGameInfo, DependCallBack dependCallBack);

    void shareGame(Context context, CloudGameInfo cloudGameInfo, DependCallBack dependCallBack);

    void shareGame(Context context, String str, CloudGameInfo cloudGameInfo, DependCallBack dependCallBack);

    void showNormalPush(Activity activity, String str, String str2, Function0<Unit> function0);

    void showQueuingUpPush(CloudGameInfo cloudGameInfo, boolean z);

    void showSwitchHDPush(Activity activity, Function0<Unit> function0);

    void tryFollowUser(DependFollowInfo dependFollowInfo, DependFollowCallback dependFollowCallback);

    Observable<Boolean> updateGameCollectState(String str, boolean z);

    void uploadAction(String str, int i, Function2<? super Integer, ? super String, Unit> function2);

    public static final class DefaultImpl implements XGroundPlayerDepend {
        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final void LIZ(boolean z, InterfaceC789150Uqk interfaceC789150Uqk) {
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final void cancelPublishHighlight() {
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final void doALog(String type, String tag, String str, Throwable th) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(tag, "tag");
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final long getAppVersionCode() {
            return 0L;
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final String getCurrentUserId() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final String getDeviceId() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final String getInstallId() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final long getNetworkSpeed() {
            return 0L;
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final String getSessionId() {
            return "";
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final int getUserAuthStatus() {
            return 0;
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final boolean isAppLogin() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final boolean isPluginInstalled() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final void publishHighlight(Activity activity, DependHighlightInfo dependHighlightInfo, HighlightCallback callback, int i) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(dependHighlightInfo, "dependHighlightInfo");
            Intrinsics.checkNotNullParameter(callback, "callback");
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final void shareGame(Context context, CloudGameInfo cloudGameInfo, DependCallBack dependCallBack) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(cloudGameInfo, "cloudGameInfo");
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final void shareGame(Context context, String str, CloudGameInfo cloudGameInfo, DependCallBack dependCallBack) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(cloudGameInfo, "cloudGameInfo");
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final void showNormalPush(Activity activity, String title, String actionText, Function0<Unit> clickCallback) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(actionText, "actionText");
            Intrinsics.checkNotNullParameter(clickCallback, "clickCallback");
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final void showQueuingUpPush(CloudGameInfo cloudgameInfo, boolean z) {
            Intrinsics.checkNotNullParameter(cloudgameInfo, "cloudgameInfo");
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final void showSwitchHDPush(Activity activity, Function0<Unit> clickCallback) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(clickCallback, "clickCallback");
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final Map<String, String> getTTokenHeaders() {
            return new LinkedHashMap();
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final Map<String, String> getUserInfo() {
            return new LinkedHashMap();
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final void liveGamePay(String outOrderId) {
            Intrinsics.checkNotNullParameter(outOrderId, "outOrderId");
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final Observable<Boolean> getGameCollectState(String gameId) {
            Intrinsics.checkNotNullParameter(gameId, "gameId");
            Observable<Boolean> observableEmpty = Observable.empty();
            Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
            return observableEmpty;
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final Observable<String> getToken(String gameId) {
            Intrinsics.checkNotNullParameter(gameId, "gameId");
            Observable<String> observableJust = Observable.just("");
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final void getAgreementUrl(String gameId, Function6<? super Integer, ? super String, ? super String, ? super String, ? super String, ? super String, Unit> privacyCallback) {
            Intrinsics.checkNotNullParameter(gameId, "gameId");
            Intrinsics.checkNotNullParameter(privacyCallback, "privacyCallback");
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final Observable<Boolean> updateGameCollectState(String gameId, boolean z) {
            Intrinsics.checkNotNullParameter(gameId, "gameId");
            Observable<Boolean> observableEmpty = Observable.empty();
            Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
            return observableEmpty;
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final void joinGroup(String groupId, DependCallBack callBack) {
            Intrinsics.checkNotNullParameter(groupId, "groupId");
            Intrinsics.checkNotNullParameter(callBack, "callBack");
            DependCallBack.DefaultImpls.onResult$default(callBack, -1, null, null, 6, null);
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final void tryFollowUser(DependFollowInfo userInfo, DependFollowCallback callback) {
            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
            Intrinsics.checkNotNullParameter(callback, "callback");
            callback.onFollowResult(false, 1, "未实现");
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final void isActionFinished(String gameId, int i, Function3<? super Integer, ? super String, ? super Boolean, Unit> actionCallback) {
            Intrinsics.checkNotNullParameter(gameId, "gameId");
            Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final void uploadAction(String gameId, int i, Function2<? super Integer, ? super String, Unit> actionCallback) {
            Intrinsics.checkNotNullParameter(gameId, "gameId");
            Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final void openAuthorizeWithCallBack(FragmentActivity fragmentActivity, Bundle bundle, DependCallBack callBack) {
            Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(callBack, "callBack");
            DependCallBack.DefaultImpls.onResult$default(callBack, -1, null, null, 6, null);
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final void downloadApk(Context context, String url, String title, DependCallBack callBack) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(callBack, "callBack");
            DependCallBack.DefaultImpls.onResult$default(callBack, -1, null, null, 6, null);
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final void sendGameRoomInviteRequest(String roomId, String roomExtra, CloudGameInfo cloudgameInfo, DependCallBack callBack) {
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            Intrinsics.checkNotNullParameter(roomExtra, "roomExtra");
            Intrinsics.checkNotNullParameter(cloudgameInfo, "cloudgameInfo");
            Intrinsics.checkNotNullParameter(callBack, "callBack");
            callBack.onResult(0, "降级实现", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_success", "false")));
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final void realNameExchange(FragmentActivity fragmentActivity, String sourceFrom, boolean z, String clientKey, DependCallBack dependCallBack) {
            Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
            Intrinsics.checkNotNullParameter(sourceFrom, "sourceFrom");
            Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final void openCJPayWithCallBack(Context context, Map<String, String> requestParams, Map<String, String> map, Map<String, String> map2, DependCallBack callBack) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(requestParams, "requestParams");
            Intrinsics.checkNotNullParameter(callBack, "callBack");
            DependCallBack.DefaultImpls.onResult$default(callBack, -1, null, null, 6, null);
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final void playRewardedAdWithCallback(Context context, String str, String str2, JSONObject jSONObject, DependCallBack callBack) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(callBack, "callBack");
            DependCallBack.DefaultImpls.onResult$default(callBack, -1, null, null, 6, null);
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final void initLiveGameEnv(Context ctx, String gameId, String gameName, CompositeDisposable compositeDisposable, Function3<? super String, ? super Integer, ? super String, Unit> function3, Function2<? super String, ? super Function2<? super Boolean, ? super String, Unit>, Unit> function2) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(gameId, "gameId");
            Intrinsics.checkNotNullParameter(gameName, "gameName");
            Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final void checkRealNameAuthCode(String appID, String deviceID, String authCode, int i, int i2, String str, String str2, Function3<? super Integer, ? super String, ? super JsonObject, Unit> actionCallback) {
            Intrinsics.checkNotNullParameter(appID, "appID");
            Intrinsics.checkNotNullParameter(deviceID, "deviceID");
            Intrinsics.checkNotNullParameter(authCode, "authCode");
            Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
        public final void postTwoFactorRealNameData(String appID, String deviceID, String identityName, String identityNumber, int i, String str, String str2, String str3, Function3<? super Integer, ? super String, ? super JsonObject, Unit> actionCallback) {
            Intrinsics.checkNotNullParameter(appID, "appID");
            Intrinsics.checkNotNullParameter(deviceID, "deviceID");
            Intrinsics.checkNotNullParameter(identityName, "identityName");
            Intrinsics.checkNotNullParameter(identityNumber, "identityNumber");
            Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        }
    }
}
