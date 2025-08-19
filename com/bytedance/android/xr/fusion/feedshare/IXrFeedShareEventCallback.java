package com.bytedance.android.xr.fusion.feedshare;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public interface IXrFeedShareEventCallback {
    View getGameListView();

    View getMicrophoneViewExternal();

    void onActivityInfoChanged(IXrtcHostFeedShareComponent.XrTogetherFeedActivityInfo xrTogetherFeedActivityInfo, IXrtcHostFeedShareComponent.XrTogetherFeedActivityCallback xrTogetherFeedActivityCallback);

    void onApplyFeedShareResult(boolean z);

    void onClickStartFeedShare(Object obj);

    void onCurrentSelectPageChanged(String str, HashMap<String, String> map);

    void onEnterCleanModeEvent(boolean z);

    void onFeedShareDebugInfoShow(String str);

    void onFeedShareFinish();

    void onFeedShareFragmentDestroy(Fragment fragment);

    void onFeedShareFragmentHide(Fragment fragment, boolean z, boolean z2, Function0<Unit> function0);

    void onFeedShareFragmentInit(Fragment fragment);

    void onFeedShareFragmentShow(Fragment fragment, boolean z, Function0<Unit> function0);

    void onFeedShareFragmentShowInvisible(Fragment fragment);

    void onFeedShareVideoPause();

    void onFeedVideoTypeChange(boolean z);

    void onFirstInsertAwemeGet(String str, String str2, IXrtcHostFeedShareComponent.XrTogetherFeedActivityCallback xrTogetherFeedActivityCallback);

    void onInitRoomABAbility(FeedShareRoomABInfo feedShareRoomABInfo);

    void onRequestLandscape();

    void onRequestPortrait(Function0<Unit> function0);

    void onScreenUserChange(long j);

    void onSwitchPanel(boolean z);

    void onVideoFirstFrameShow();

    void switchToFloat(String str);

    void updatePinchMode(boolean z);

    void updateTextureViewVisible(boolean z);
}
