package com.ss.android.ugc.aweme.commercialize.feed;

import X.AnonymousClass1980;
import X.RunnableC19840912dI;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class FeedLandPageClickUploadExp implements WeakHandler.IHandler {
    public static final WeakHandler HANDLER;
    public static final FeedLandPageClickUploadExp INSTANCE = new FeedLandPageClickUploadExp();
    public static RunnableC19840912dI mContentLoadedCallback;

    @JvmStatic
    public static final void clearDelayedPostMessage() {
        QmiHandler.removeMessages2(HANDLER, 1048577);
        mContentLoadedCallback = null;
    }

    @JvmStatic
    public static final void onLandPageContentLoaded() {
        RunnableC19840912dI runnableC19840912dI = mContentLoadedCallback;
        if (runnableC19840912dI != null) {
            runnableC19840912dI.run();
        }
        mContentLoadedCallback = null;
    }

    static {
        WeakHandler weakHandler = new WeakHandler(INSTANCE);
        QmiHandler.setName2(weakHandler, "FeedLandPageClickUploadExp_<clinit>_HANDLER");
        HANDLER = weakHandler;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        Bundle data;
        if (message == null || message.what != 1048577 || (data = message.getData()) == null) {
            return;
        }
        try {
            String string = data.getString("refer");
            Serializable serializable = data.getSerializable("aweme_raw_data");
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.AwemeRawAd");
            AnonymousClass1980.LJJJJJ(AppContextManager.INSTANCE.getApplicationContext(), (AwemeRawAd) serializable, string);
            message.setData(null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.fee113", "hms", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void logFeedRawAdClick(Context context, Aweme aweme, String str) {
        Integer numValueOf;
        if (context == null) {
            return;
        }
        int leftSlideClickDuration = 0;
        if (aweme != null && aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null && (numValueOf = Integer.valueOf(awemeRawAdLIZIZ.getLeftSlideClickType())) != null) {
                if (numValueOf.intValue() == 0) {
                    AnonymousClass1980.LJJJJLI(context, aweme, str, null);
                    return;
                }
                if (numValueOf.intValue() == 1) {
                    return;
                }
                if (numValueOf.intValue() == 2) {
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ2 != null) {
                        leftSlideClickDuration = awemeRawAdLIZIZ2.getLeftSlideClickDuration();
                    }
                    WeakHandler weakHandler = HANDLER;
                    QmiHandler.removeMessages2(weakHandler, 1048577);
                    try {
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 1048577;
                        Bundle bundle = new Bundle();
                        bundle.putString("refer", str);
                        bundle.putSerializable("aweme_raw_data", AwemeRawAdExtensions.LIZIZ(aweme));
                        messageObtain.setData(bundle);
                        weakHandler.sendMessageDelayed(messageObtain, leftSlideClickDuration * 1000);
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.fee113", "lferaadcl", "java/lang/Throwable", ProfileManager.VERSION);
                        AnonymousClass1980.LJJJJLI(context, aweme, str, null);
                        return;
                    }
                }
                if (numValueOf.intValue() == 3) {
                    mContentLoadedCallback = new RunnableC19840912dI(aweme, str);
                    return;
                }
            }
            AnonymousClass1980.LJJJJLI(context, aweme, str, null);
        }
    }
}
