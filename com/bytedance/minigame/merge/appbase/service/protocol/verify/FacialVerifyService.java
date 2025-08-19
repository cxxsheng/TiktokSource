package com.bytedance.minigame.merge.appbase.service.protocol.verify;

import android.app.Activity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class FacialVerifyService extends ContextService<BdpAppContext> {

    /* loaded from: classes30.dex */
    public interface ResultCallback {
        void onResult(int i, String str);
    }

    public abstract void startFacialRecognitionVerify(String str, String str2, ResultCallback resultCallback);

    public abstract void startFeedbackFacialRecognitionVerify(String str, String str2, String str3, boolean z, String str4, Activity activity, ResultCallback resultCallback);

    public abstract void startPayFacialRecognitionVerify(String str, String str2, String str3, String str4, ResultCallback resultCallback);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacialVerifyService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
