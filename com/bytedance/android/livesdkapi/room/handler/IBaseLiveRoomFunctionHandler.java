package com.bytedance.android.livesdkapi.room.handler;

import X.InterfaceC1617370s56;
import X.InterfaceC2351701Gur;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback;
import com.bytedance.android.livesdkapi.room.handler.enterroom.PreviewReportBuilder;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes48.dex */
public interface IBaseLiveRoomFunctionHandler {
    Observable<Boolean> LIZ();

    void attachWindow(Activity activity, String str, Window window, Function2<? super Boolean, ? super Integer, Unit> function2);

    void detachWindow(Activity activity, String str, Window window);

    void enterRoom(ILiveEnterRoomCallback iLiveEnterRoomCallback);

    void enterRoom(String str, Bundle bundle, String str2, Bundle bundle2, Map<String, String> map);

    Observable<? extends IFollowPair> follow(Context context, String str, String str2, long j);

    void fullDialogHoverStateChange(int i, boolean z);

    <T extends InterfaceC1617370s56> T getLogger(Class<T> cls);

    boolean insertLegalMessage(long j, String str, boolean z);

    boolean isLinkmic();

    void jetDanmaku(String str, long j, String str2, String str3);

    Observable<? extends IBaseUser> loginIn(Context context, MiddlewareLoginParams middlewareLoginParams);

    void onCouponMessage(int i, long j, String str, int i2, long j2);

    void onPermissionChange(int i, boolean z);

    void onPurchasingIntentionAction();

    Observable<Boolean> previewCompShowEvent();

    void sendLogger(String str, Map<String, String> map);

    void sendLogger(String str, Function1<? super PreviewReportBuilder, Unit> function1);

    void startVBoost(int i);

    void takeLiveRoomScreenshot(InterfaceC2351701Gur<String, String> interfaceC2351701Gur);

    void toFullScreen(Activity activity, String str, Window window);

    void toHalfScreen(Activity activity, String str, Window window);

    Observable<? extends IFollowPair> unFollow(Context context, String str, String str2, long j);
}
