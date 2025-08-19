package com.bytedance.android.livesdkapi.room.controller;

import com.bytedance.android.livesdkapi.depend.live.vs.IVideoEventHub;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public interface ILiveMergeRoomController extends ILiveRoomController {
    void onPause();

    void onResume();

    /* loaded from: classes35.dex */
    public static final class DefaultImpls {
        public static void onActivityCreated(ILiveMergeRoomController iLiveMergeRoomController) {
        }

        public static void onCreate(ILiveMergeRoomController iLiveMergeRoomController) {
        }

        public static void onDestroy(ILiveMergeRoomController iLiveMergeRoomController) {
        }

        public static void onDestroyView(ILiveMergeRoomController iLiveMergeRoomController) {
        }

        public static void onEnterRoomPrepared(ILiveMergeRoomController iLiveMergeRoomController) {
        }

        public static void onExitRoom(ILiveMergeRoomController iLiveMergeRoomController) {
        }

        public static void onStart(ILiveMergeRoomController iLiveMergeRoomController) {
        }

        public static void onStop(ILiveMergeRoomController iLiveMergeRoomController) {
        }

        public static void onWidgetLoadFinished(ILiveMergeRoomController iLiveMergeRoomController) {
        }

        public static void onFirstFrame(ILiveMergeRoomController iLiveMergeRoomController) {
            ILiveRoomController.DefaultImpls.onFirstFrame(iLiveMergeRoomController);
        }

        public static void onP0WidgetLoadFinished(ILiveMergeRoomController iLiveMergeRoomController) {
            ILiveRoomController.DefaultImpls.onP0WidgetLoadFinished(iLiveMergeRoomController);
        }

        public static void onRoomEventHubAttached(ILiveMergeRoomController iLiveMergeRoomController, IRoomEventHub eventHub) {
            Intrinsics.checkNotNullParameter(eventHub, "eventHub");
        }

        public static void onSpecificViewAttached(ILiveMergeRoomController iLiveMergeRoomController, String viewClassName) {
            Intrinsics.checkNotNullParameter(viewClassName, "viewClassName");
        }

        public static void onSpecificWidgetLoadFinished(ILiveMergeRoomController iLiveMergeRoomController, String widgetClassName) {
            Intrinsics.checkNotNullParameter(widgetClassName, "widgetClassName");
        }

        public static void onVideoEventHubAttached(ILiveMergeRoomController iLiveMergeRoomController, IVideoEventHub eventHub) {
            Intrinsics.checkNotNullParameter(eventHub, "eventHub");
        }
    }
}
