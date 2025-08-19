package com.bytedance.android.xr.xrsdk_api.base.env;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.bytedance.android.xr.xrsdk_api.business.XRSceneEnv$XRScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public interface IXrEnvApi {
    boolean canChatRoomJoinerInvite();

    void checkInviteActivityFinished();

    Dialog createChatRoomPersonalDialog(Context context, Long l, int i, Boolean bool, View.OnClickListener onClickListener);

    void destroyChatRoomPersonalDialog();

    XRSceneEnv$XRScene detectCurrentScene(Activity activity);

    void isBroadcastScene(Function1<? super Boolean, Unit> function1);

    Object provideResourceFinder();

    void refreshChatRoomPersonalDialog();
}
