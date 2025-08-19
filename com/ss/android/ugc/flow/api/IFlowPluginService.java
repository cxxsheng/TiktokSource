package com.ss.android.ugc.flow.api;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes44.dex */
public interface IFlowPluginService {
    public static final Companion Companion = Companion.LIZ;

    public static final class DefaultImpls {
    }

    void addFlowRiskHandler();

    boolean banUserAuthInfo();

    void clearLocalMsg(String str, String str2);

    boolean clearUserAuthInfo();

    void connect();

    void doFlowInit(String str, boolean z, Bundle bundle, Function2<? super IFlowPluginService, ? super Bundle, Unit> function2);

    boolean expiredUserAuthInfo();

    void flowIMSDKInit(String str);

    void forceDoAuthHeartBeat();

    String getAvatar();

    Bundle getCommonTrackInfo();

    String getCvsIdKey();

    Drawable getDefaultAvatar();

    String getDefaultConversationId();

    List<String> getDetailAwemeList(String str, String str2);

    String getDisplayName();

    String getFlowAuthAccessToken();

    String getFlowAuthOpenId();

    Long getFlowLastTimestamp();

    String getFlowUserId();

    String getFlowUserSecId();

    Object getOrWaitConversationId(long j, Continuation<? super String> continuation);

    String getSecUserId();

    String getUserId();

    boolean hasAuth();

    Object hotpatch(Object obj);

    boolean isFlowAccountBanned();

    boolean isFlowIMSDKInit();

    boolean isFlowInited();

    boolean isTravelMode();

    void openNewAuthPage(Context context, Bundle bundle);

    void openPage(Context context, String str, Bundle bundle, OpenListener openListener);

    void preloadChatPageView();

    void registerAuthHeartBeatListener();

    Object saveMessageSuspend(VideoDataParam videoDataParam, Continuation<? super Unit> continuation);

    boolean sendMessage(SendMessageParam sendMessageParam);

    void setBottomSheetDialogTheme(int i);

    void setCommonTrackInfo(Bundle bundle);

    void setRedDotScene(String str);

    boolean shouldShowInFeed();

    void tryAuthDouyinOpenPlatform(String str, FragmentActivity fragmentActivity, IAuthResponseCallback iAuthResponseCallback);

    /* loaded from: classes21.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final String LIZIZ = "com.ss.android.ugc.aweme.flow";

        public final String getPLUGIN_NAME() {
            return LIZIZ;
        }
    }
}
