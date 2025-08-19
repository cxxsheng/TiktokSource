package com.ss.android.ugc.aweme.search.videosummary;

import X.C0Z8X;
import X.InterfaceC1214770hbk;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.search.VideoSummary;
import com.ss.android.ugc.aweme.feed.model.search.VideoSummaryPrefix;
import com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS51S1300000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class VideoSummaryHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(MaxLinesEllipsizeEndTextView view, VideoSummary videoSummary, Function0 function0) {
        String descIcon;
        Bitmap bitmapLIZJ;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(videoSummary, "videoSummary");
        String content = videoSummary.getContent();
        if (content == null) {
            content = "";
        }
        view.setText(content);
        if (content.length() > 0) {
            ViewExtensionsKt.LJIIIIZZ(view);
        }
        if (C0Z8X.LIZ(view.getContext())) {
            VideoSummaryPrefix prefix = videoSummary.getPrefix();
            if (prefix != null) {
                descIcon = prefix.getDescIconDark();
            } else {
                return;
            }
        } else {
            VideoSummaryPrefix prefix2 = videoSummary.getPrefix();
            if (prefix2 != null) {
                descIcon = prefix2.getDescIcon();
            } else {
                return;
            }
        }
        if (descIcon != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final ALambdaS51S1300000_21 aLambdaS51S1300000_21 = new ALambdaS51S1300000_21(view, (MaxLinesEllipsizeEndTextView) content, (String) function0, (Function0<Unit>) videoSummary, (VideoSummary) 1);
            final Uri uri = Uri.parse(descIcon);
            InterfaceC1214770hbk interfaceC1214770hbkLIZ = Lighten.LIZ();
            if (interfaceC1214770hbkLIZ != null && (bitmapLIZJ = interfaceC1214770hbkLIZ.LIZJ(uri)) != null && !bitmapLIZJ.isRecycled()) {
                Bitmap bitmapCopy = bitmapLIZJ.copy(bitmapLIZJ.getConfig(), bitmapLIZJ.isMutable());
                Intrinsics.checkNotNullExpressionValue(bitmapCopy, "copy(...)");
                aLambdaS51S1300000_21.invoke(bitmapCopy);
            } else {
                LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(uri);
                lightenImageRequestBuilderLIZJ.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLIZJ.with(context);
                lightenImageRequestBuilderLIZJ.loadBitmap(new DummyImageLoadListener() { // from class: X.0Y2Z
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        if (bitmap != null) {
                            Function1<Bitmap, Unit> function1 = aLambdaS51S1300000_21;
                            if (function1 != null) {
                                function1.invoke(bitmap);
                            }
                            InterfaceC1214770hbk interfaceC1214770hbkLIZ2 = Lighten.LIZ();
                            if (interfaceC1214770hbkLIZ2 != null) {
                                interfaceC1214770hbkLIZ2.LJ(bitmap, uri);
                            }
                        }
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                        String message;
                        StackTraceElement[] stackTrace;
                        JSONObject jSONObject = new JSONObject();
                        if (th != null) {
                            try {
                                message = th.getMessage();
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.videosummary.VideoSummaryHelper$loadBitmap$1", "ofai", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th2));
                            }
                        } else {
                            message = null;
                        }
                        jSONObject.put(PushMessageHelper.ERROR_MESSAGE, String.valueOf(message));
                        if (th != null) {
                            stackTrace = th.getStackTrace();
                        } else {
                            stackTrace = null;
                        }
                        Result.m1866constructorimpl(jSONObject.put("error_stack", String.valueOf(stackTrace)));
                        C1185030gpm.LIZJ("search_video_summary_desc_icon_failed", jSONObject, null, null);
                    }
                });
            }
        }
    }
}
