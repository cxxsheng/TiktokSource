package com.oplus.pantanal.seedling.intent;

import X.C0H58;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public interface IIntentResultCallBack {
    public static final a Companion = a.LIZ;

    public static final class DefaultImpls {
        @Deprecated(message = "不推荐使用此方法获取决策是否成功的状态，重复发送时可能会导致返回失败状态，推荐实现onIntentResultCodeCallBack方法")
        public static void onIntentResult(IIntentResultCallBack iIntentResultCallBack, String action, int i, boolean z) {
            Intrinsics.checkNotNullParameter(iIntentResultCallBack, "this");
            Intrinsics.checkNotNullParameter(action, "action");
            C0H58.LJ("onIntentResult is Deprecated,please use onIntentResultCodeCallBack first");
        }

        public static void onIntentResultCodeCallBack(IIntentResultCallBack iIntentResultCallBack, String action, int i, int i2) {
            Intrinsics.checkNotNullParameter(iIntentResultCallBack, "this");
            Intrinsics.checkNotNullParameter(action, "action");
            C0H58.LIZ("onIntentResultCodeCallBack");
        }
    }

    public static final class a {
        public static final /* synthetic */ a LIZ = new a();
    }

    @Deprecated(message = "不推荐使用此方法获取决策是否成功的状态，重复发送时可能会导致返回失败状态，推荐实现onIntentResultCodeCallBack方法")
    void onIntentResult(String str, int i, boolean z);

    void onIntentResultCodeCallBack(String str, int i, int i2);
}
