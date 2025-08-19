package com.bytedance.im.core.internal.utils;

import com.bytedance.im.core.exp.ImSdkNewMsgNotifyOptAB;
import com.bytedance.im.core.internal.link.handler.notify.ProcessNotifyResult;
import com.bytedance.im.core.internal.link.handler.notify.utils.ProcessNotifyWithAsyncDbUtils;
import com.bytedance.im.core.internal.link.handler.notify.utils.ProcessThreadNotifyWithAsyncDbUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.proto.NewMessageNotify;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class NewMsgNotifyOptUtils extends MultiInstanceBaseObject {
    public volatile int a;
    public volatile int b;
    public volatile int c;
    public volatile int d;
    public volatile int e;
    public volatile int f;
    public volatile int g;

    public static final class DiscontinuousMessageSource {
        static {
            new DiscontinuousMessageSource();
        }
    }

    public final long g3() {
        return ImSdkNewMsgNotifyOptAB.LIZ(this.imSdkContext).LIZ();
    }

    public final int h3() {
        if (isPigeon()) {
            return 0;
        }
        return ImSdkNewMsgNotifyOptAB.LIZ(this.imSdkContext).LIZIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewMsgNotifyOptUtils(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final int j3(int i, int i2, ProcessNotifyResult processNotifyResult, NewMessageNotify newMessageNotify) {
        if (newMessageNotify.thread_version != null) {
            ((ProcessNotifyWithAsyncDbUtils) getInstance(ProcessThreadNotifyWithAsyncDbUtils.class)).j3(i2, processNotifyResult, newMessageNotify);
        } else {
            ((ProcessNotifyWithAsyncDbUtils) getInstance(ProcessNotifyWithAsyncDbUtils.class)).j3(i2, processNotifyResult, newMessageNotify);
        }
        if (i >= h3()) {
            processNotifyResult.LIZIZ = true;
            logi("version discontinuous process and pull recent link");
            return 0;
        }
        processNotifyResult.LIZJ = true;
        logi("version discontinuous process");
        return i + 1;
    }

    public final synchronized void i3(int i, int i2, ProcessNotifyResult result, NewMessageNotify notify) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(notify, "notify");
        switch (i) {
            case 0:
                this.a = j3(this.a, i2, result, notify);
                break;
            case 1:
                this.b = j3(this.b, i2, result, notify);
                break;
            case 2:
                this.c = j3(this.c, i2, result, notify);
                break;
            case 3:
                this.d = j3(this.d, i2, result, notify);
                break;
            case 4:
                this.e = j3(this.e, i2, result, notify);
                break;
            case 5:
                this.f = j3(this.f, i2, result, notify);
                break;
            case 6:
                this.g = j3(this.g, i2, result, notify);
                break;
        }
    }
}
