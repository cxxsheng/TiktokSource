package com.bytedance.android.livesdkapi.room.controller;

import X.InterfaceC19703311wC;
import X.InterfaceC2344361Gj1;
import android.content.Context;
import com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public interface ILiveRoomController {

    /* loaded from: classes35.dex */
    public static final class DefaultImpls {
        public static void onFirstFrame(ILiveRoomController iLiveRoomController) {
        }

        public static void onFunctionHandlerAttached(ILiveRoomController iLiveRoomController, IBaseLiveRoomFunctionHandler functionHandler) {
            Intrinsics.checkNotNullParameter(functionHandler, "functionHandler");
        }

        public static void onLiveFinished(ILiveRoomController iLiveRoomController, Context context, IRoomState iRoomState) {
        }

        public static void onP0WidgetLoadFinished(ILiveRoomController iLiveRoomController) {
        }

        public static void onRoomStatusChanged(ILiveRoomController iLiveRoomController, IRoomState state) {
            Intrinsics.checkNotNullParameter(state, "state");
        }
    }

    void LIZ(IRoomEventHub iRoomEventHub);

    void LIZIZ(InterfaceC2344361Gj1 interfaceC2344361Gj1);

    void LIZJ(InterfaceC19703311wC interfaceC19703311wC);

    void LIZLLL(IBaseLiveRoomFunctionHandler iBaseLiveRoomFunctionHandler);

    @Deprecated(message = "请使用onSpecificBehaviorLoad，extraData 为上车消息携带业务参数", replaceWith = @ReplaceWith(expression = "onSpecificBehaviorLoad(behaviorClassName, isFold, isFromMsg, \"\")", imports = {"com.bytedance.android.livesdkapi.room.controller.ILiveRoomController.onSpecificBehaviorLoad"}))
    void LJ(String str, boolean z, boolean z2);

    void LJFF(IRoomState iRoomState);

    void LJII(Context context, IRoomState iRoomState);

    String businessType();

    void onActivityCreated();

    void onContextAttached(Context context);

    void onCreate();

    void onDestroy();

    void onDestroyView();

    void onEnterRoomPrepared();

    void onExitRoom();

    void onP0WidgetLoadFinished();

    void onSpecificBehaviorLoad(String str, boolean z, boolean z2, String str2);

    void onSpecificBehaviorUnload(String str, boolean z, boolean z2);

    void onSpecificViewAttached(String str);

    void onSpecificWidgetLoadFinished(String str);

    void onStart();

    void onStop();

    void onWidgetLoadFinished();
}
