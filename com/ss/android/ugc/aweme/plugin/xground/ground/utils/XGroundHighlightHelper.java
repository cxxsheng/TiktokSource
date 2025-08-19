package com.ss.android.ugc.aweme.plugin.xground.ground.utils;

import X.HandlerC502420JgL;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.plugin.xground.ground.ui.CloudGameActivity;
import com.ss.android.ugc.aweme.plugin.xground.player.api.DependHighlightInfo;
import com.ss.android.ugc.aweme.plugin.xground.player.api.HighlightCallback;
import com.ss.android.ugc.aweme.plugin.xground.player.api.HighlightPublishStatus;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.ALambdaS34S0301000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class XGroundHighlightHelper {
    public static final Companion LIZ = new Companion();
    public static HandlerC502420JgL LIZIZ;

    public static final class Companion {
        public final synchronized void LIZIZ(HighlightPublishStatus highlightPublishStatus) {
            HandlerC502420JgL handlerC502420JgL = XGroundHighlightHelper.LIZIZ;
            if (handlerC502420JgL != null) {
                Message messageObtainMessage = handlerC502420JgL.obtainMessage(1, highlightPublishStatus);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                handlerC502420JgL.sendMessage(messageObtainMessage);
                if (highlightPublishStatus != HighlightPublishStatus.Running) {
                    XGroundHighlightHelper.LIZIZ = null;
                }
            }
        }

        public final void LIZ(final Activity activity, DependHighlightInfo dependHighlightInfo, final HighlightCallback highlightCallback, final int i) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(dependHighlightInfo, "dependHighlightInfo");
            Intrinsics.checkNotNullParameter(highlightCallback, "highlightCallback");
            try {
                final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0JgL
                    @Override // android.os.Handler
                    public final void handleMessage(Message message) {
                        try {
                            StackCarrier.replay(message);
                            LJI(message);
                        } finally {
                            StackCarrier.restore();
                        }
                    }

                    public final void LJI(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        if (msg.what == 1) {
                            Object obj = msg.obj;
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.plugin.xground.player.api.HighlightPublishStatus");
                            HighlightPublishStatus highlightPublishStatus = (HighlightPublishStatus) obj;
                            HighlightCallback highlightCallback2 = highlightCallback;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onHighlightCallback status: ");
                            sb.append(highlightPublishStatus);
                            ALog.d("XGroundHighlightHelper", StringBuilderCache.release(sb));
                            if (highlightCallback2 != null) {
                                highlightCallback2.onHighlightPublishStatusChanged(highlightPublishStatus);
                            }
                            if (highlightPublishStatus != HighlightPublishStatus.Running) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("handleMessage status ：");
                                sb2.append(highlightPublishStatus);
                                sb2.append(", enterFrom: ");
                                sb2.append(i);
                                ALog.d("XGroundHighlightHelper", StringBuilderCache.release(sb2));
                                if (i == 1) {
                                    Intent intent = new Intent(activity, (Class<?>) CloudGameActivity.class);
                                    intent.addFlags(536870912);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                                }
                            }
                        }
                    }
                };
                QmiHandler.setName2(transmitHandler, "XGroundHighlightHelper$Companion_publishHighlight");
                XGroundHighlightHelper.LIZIZ = (HandlerC502420JgL) transmitHandler;
                ALog.d("XGroundHighlightHelper", "publishHighlight start");
                String[] pictureUrls = dependHighlightInfo.getPictureUrls();
                String[] videoUrls = dependHighlightInfo.getVideoUrls();
                if ((pictureUrls == null || pictureUrls.length == 0) && (videoUrls == null || videoUrls.length == 0)) {
                    ALog.w("XGroundHighlightHelper", "Highlight content is null");
                    LIZIZ(HighlightPublishStatus.Failed);
                    return;
                }
                Creation creation = CreationDslKt.creation(new ALambdaS34S0301000_12(pictureUrls, videoUrls, i, dependHighlightInfo, 1));
                AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
                Context applicationContext = activity.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                asyncServiceAsyncSpi.withDialog(applicationContext);
                asyncServiceAsyncSpi.execute(new ALambdaS485S0200000_12(activity, creation, 230));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.xg.gro4.ut.xgr4", "pubhig1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("publishHighlight error: ");
                sb.append(e);
                ALog.d("XGroundHighlightHelper", StringBuilderCache.release(sb));
            }
        }
    }
}
