package com.tt.miniapp.rtc;

import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.tt.miniapp.rtc.apihandler.OperateRtcRoomContextApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class RtcOperateListener {
    public final OperateRtcRoomContextApiHandler apiHandler;
    public final RtcOperateListener previousListener;

    public RtcOperateListener() {
        this(null, null);
    }

    public void onSuccess() {
        OperateRtcRoomContextApiHandler operateRtcRoomContextApiHandler = this.apiHandler;
        if (operateRtcRoomContextApiHandler != null) {
            operateRtcRoomContextApiHandler.callbackOk();
        }
        RtcOperateListener rtcOperateListener = this.previousListener;
        if (rtcOperateListener != null) {
            rtcOperateListener.onSuccess();
        }
    }

    public void onCommonError(ResultType error) {
        Intrinsics.checkNotNullParameter(error, "error");
        RtcOperateListener rtcOperateListener = this.previousListener;
        if (rtcOperateListener != null) {
            rtcOperateListener.onCommonError(error);
        }
        OperateRtcRoomContextApiHandler operateRtcRoomContextApiHandler = this.apiHandler;
        if (operateRtcRoomContextApiHandler != null) {
            operateRtcRoomContextApiHandler.callbackData(operateRtcRoomContextApiHandler.buildCommonError(BaseOperateResult.Companion.createSpecifyCommonError(error, null)));
        }
    }

    public RtcOperateListener(OperateRtcRoomContextApiHandler operateRtcRoomContextApiHandler, RtcOperateListener rtcOperateListener) {
        this.apiHandler = operateRtcRoomContextApiHandler;
        this.previousListener = rtcOperateListener;
    }

    public void onDefaultApiFail(int i, String errMsg) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        OperateRtcRoomContextApiHandler operateRtcRoomContextApiHandler = this.apiHandler;
        if (operateRtcRoomContextApiHandler != null) {
            operateRtcRoomContextApiHandler.callbackData(operateRtcRoomContextApiHandler.buildInternalError(errMsg));
        }
    }

    public final void onFail(int i, String errMsg) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        RtcOperateListener rtcOperateListener = this.previousListener;
        if (rtcOperateListener != null) {
            rtcOperateListener.onFail(i, errMsg);
        }
        if (!callbackCommonFail(i, errMsg)) {
            onDefaultApiFail(i, errMsg);
        }
    }

    private final boolean callbackCommonFail(int i, String str) {
        OperateRtcRoomContextApiHandler operateRtcRoomContextApiHandler = this.apiHandler;
        if (operateRtcRoomContextApiHandler == null) {
            return false;
        }
        if (i != 21100) {
            if (i != 21101) {
                switch (i) {
                    case 21110:
                        operateRtcRoomContextApiHandler.callbackContextDestroyed();
                        break;
                    case 21111:
                        operateRtcRoomContextApiHandler.callbackExitJoinRoomTask();
                        break;
                    case 21112:
                        operateRtcRoomContextApiHandler.callbackOperateFail(str);
                        break;
                    case 21113:
                        operateRtcRoomContextApiHandler.callbackJoinRoomFirst();
                        break;
                }
                return false;
            }
            operateRtcRoomContextApiHandler.callbackTokenInvalid();
            return true;
        }
        operateRtcRoomContextApiHandler.callbackAlreadyInRoom(str);
        return true;
    }
}
