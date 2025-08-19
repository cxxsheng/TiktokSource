package com.ss.android.ugc.aweme.minigame_api.merge.depend;

import android.app.Activity;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.minigame_api.merge.listener.IMiniGameDialogFailCallback;
import com.ss.android.ugc.aweme.minigame_api.merge.listener.MiniGameFollowAwemeUserHostCallback;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public interface IMiniGameEProjectDepend {
    void followAwemeUser(String str, MiniGameFollowAwemeUserHostCallback miniGameFollowAwemeUserHostCallback);

    void noticeVenusUpdateInfo(int i, JSONObject jSONObject);

    void showMiniGameUserInfoDialog(String str, Activity activity, IMiniGameDialogFailCallback iMiniGameDialogFailCallback, DialogInterface.OnShowListener onShowListener, DialogInterface.OnDismissListener onDismissListener);
}
