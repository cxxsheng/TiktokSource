package com.ss.android.ugc.aweme.external.ecom;

import X.C0L46;
import X.C0L48;
import X.C2293861Ejl;
import X.C518020KDd;
import X.C567980M9h;
import X.InterfaceC679930Qey;
import Y.ACListenerS43S0100000_6;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.external.ecom.ShareCommodityServiceImpl;
import com.ss.android.ugc.aweme.familiar.canvas.StorySourceType;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IStickPointVideoService;
import com.ss.android.ugc.aweme.services.external.ecom.IShareCommodityService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposerDslKt;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS10S0101100_12;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS27S0200100_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS588S0200000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class ShareCommodityServiceImpl implements IShareCommodityService {
    public static InterfaceC679930Qey LIZIZ;
    public static final ShareCommodityServiceImpl LIZ = new ShareCommodityServiceImpl();
    public static C567980M9h LIZJ = new C567980M9h();

    public static void LIZ() {
        try {
            try {
                try {
                    InterfaceC679930Qey interfaceC679930Qey = LIZIZ;
                    if (interfaceC679930Qey != null) {
                        interfaceC679930Qey.dismiss();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ext.eco.sha72", "disdiwtrcat1", "java/lang/Exception", ProfileManager.VERSION);
                    ToolsLogUtil.d(C518020KDd.LIZIZ, e.toString());
                }
            } catch (IllegalArgumentException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ext.eco.sha72", "disdiwtrcat1", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                ToolsLogUtil.d(C518020KDd.LIZIZ, e2.toString());
            }
        } finally {
            LIZIZ = null;
        }
    }

    public static void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC679930Qey interfaceC679930Qey = LIZIZ;
        if (interfaceC679930Qey != null && interfaceC679930Qey.isShowing()) {
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                if (!activity.isFinishing() && !activity.isDestroyed()) {
                    LIZ();
                    return;
                }
                return;
            }
            LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ecom.IShareCommodityService
    public final void getVideoPublishModelBySilent(Activity context, Bundle editConfigParams, Function1<Object, Unit> callBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editConfigParams, "editConfigParams");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        LIZLLL(context, editConfigParams, new ALambdaS27S0200100_12(context, (Activity) callBack, (Function1<Object, Unit>) System.currentTimeMillis(), 3L));
    }

    @Override // com.ss.android.ugc.aweme.services.external.ecom.IShareCommodityService
    public final void getVideoPublishModelByPreview(Activity context, Bundle editConfigParams, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editConfigParams, "editConfigParams");
        if (LIZJ.LIZIZ()) {
            LIZJ = new C567980M9h();
        }
        InterfaceC679930Qey interfaceC679930Qey = LIZIZ;
        if (interfaceC679930Qey == null || !interfaceC679930Qey.isShowing()) {
            InterfaceC679930Qey interfaceC679930Qey2 = LIZIZ;
            if (interfaceC679930Qey2 == null) {
                CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                creativeStyleProgressBuilder.LIZ.LIZJ = context.getString(R.string.__res_0x7f112123);
                creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
                creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS43S0100000_6(context, 462);
                InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(context, 1227, creativeStyleProgressBuilder);
                interfaceC679930QeyLIZ.show();
                LIZIZ = interfaceC679930QeyLIZ;
            } else {
                interfaceC679930Qey2.show();
            }
        }
        LIZLLL(context, editConfigParams, new ALambdaS10S0101100_12(System.currentTimeMillis(), context, i, 0));
    }

    public static void LIZLLL(final Activity context, Bundle editConfigParams, Function1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editConfigParams, "editConfigParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = editConfigParams.getInt("publish_type", 0);
        String string = editConfigParams.getString("video_path", null);
        String[] stringArray = editConfigParams.getStringArray("image_paths");
        String[] stringArray2 = editConfigParams.getStringArray("product_images");
        String string2 = editConfigParams.getString(MiPushMessage.KEY_TOPIC, "");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (string != null && string.length() != 0) {
            arrayList.add(string);
            arrayList3.add(string);
        }
        if (stringArray != null) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, stringArray);
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, stringArray);
        }
        if (stringArray2 != null) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, stringArray2);
        }
        String string3 = editConfigParams.getString("content_title", "");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = editConfigParams.getString(MiPushMessage.KEY_CONTENT, "");
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        long j = editConfigParams.getLong("rank_good", 5L);
        String string5 = editConfigParams.getString("product_price", "");
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        String string6 = editConfigParams.getString("product_sales", "0");
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        String string7 = editConfigParams.getString("product_title", "");
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        String string8 = editConfigParams.getString("product_id", "");
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        String string9 = editConfigParams.getString("activity_extra_json", "");
        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
        String string10 = editConfigParams.getString("shaidan_source_page", "");
        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
        Intrinsics.checkNotNull(string2);
        C0L48 c0l48 = new C0L48(string3, string4, j, string5, string6, string7, string8, i, string9, string10, arrayList2, arrayList3, arrayList, string2);
        if (c0l48.LJIIL.isEmpty()) {
            return;
        }
        int i2 = c0l48.LJII;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        Lazy lazy = CommodityShareVideoComposerKt.LIZ;
                        VideoComposer videoComposer = VideoComposerDslKt.videoComposer(new ALambdaS485S0200000_12(context, c0l48, 90));
                        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
                        videoComposer.music(new ALambdaS896S0100000_12(c0l48, 289));
                        videoComposer.m963import(new ALambdaS896S0100000_12(c0l48, 290));
                        CommodityShareVideoComposerKt.LIZ(videoComposer, c0l48);
                        callback.invoke(videoComposer);
                        return;
                    }
                    StorySourceType.Companion.getClass();
                    LIZJ(context, c0l48, StorySourceType.SHARE_COMMODITY_TYPE, new ALambdaS235S0300000_12(context, (Activity) c0l48, (C0L48) callback, (Function1<? super VideoComposer, Unit>) 23));
                    return;
                }
                StorySourceType.Companion.getClass();
                LIZJ(context, c0l48, StorySourceType.SHARE_SELF_VIDEO, new ALambdaS485S0200000_12(context, (Activity) callback, (Function1<? super AsyncAVService, Unit>) 93));
                return;
            }
            Lazy lazy2 = CommodityShareVideoComposerKt.LIZ;
            VideoComposer videoComposer2 = VideoComposerDslKt.videoComposer(new ALambdaS485S0200000_12(context, c0l48, 90));
            Intrinsics.checkNotNullParameter(videoComposer2, "videoComposer");
            videoComposer2.images(new ALambdaS896S0100000_12(c0l48, 288));
            videoComposer2.music(AFLambdaS365S0000000_12.get$arr$(253));
            CommodityShareVideoComposerKt.LIZ(videoComposer2, c0l48);
            callback.invoke(videoComposer2);
            return;
        }
        List<String> list = c0l48.LJIIL;
        final ALambdaS235S0300000_12 aLambdaS235S0300000_12 = new ALambdaS235S0300000_12(context, (Activity) c0l48, (C0L48) callback, (Function1<? super VideoComposer, Unit>) 24);
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService == null) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        iExternalService.stickPointService().synthesisVideo(list, new IStickPointVideoService.SynthesisVideoCallback() { // from class: X.0JfL
            @Override // com.ss.android.ugc.aweme.services.external.IStickPointVideoService.SynthesisVideoCallback
            public final void onComplete(IStickPointVideoService.SynthesisVideoResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                C518020KDd c518020KDd = C518020KDd.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stickPoint duration : ");
                sb.append((System.currentTimeMillis() - jCurrentTimeMillis) / 1000);
                ToolsLogUtil.d(c518020KDd, StringBuilderCache.release(sb));
                aLambdaS235S0300000_12.invoke(result);
            }

            @Override // com.ss.android.ugc.aweme.services.external.IStickPointVideoService.SynthesisVideoCallback
            public final void onError(int i3, String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                ShareCommodityServiceImpl.LIZIZ(context);
                Context context2 = context;
                CreativeStyleToastFactory.LIZJ(context2, context2.getString(R.string.__res_0x7f118609));
                try {
                    TerminalMonitor.monitorStatusRate("aweme_commerce_share_order_build_preview_model", -1, new JSONObject());
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ext.eco.ShareCommodityServiceImpl$doSynthesisVideo$1$1", "oer", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }, LIZJ);
    }

    public static void LIZJ(Activity activity, C0L48 c0l48, StorySourceType storySourceType, Function1 function1) {
        int[] iArrLJIIIIZZ = C2293861Ejl.LJIIIIZZ(c0l48.LJIIL.get(0));
        if (iArrLJIIIIZZ[0] == -1) {
            return;
        }
        C0L46 c0l46 = new C0L46(c0l48);
        c0l46.LIZIZ = false;
        String str = c0l48.LJIIL.get(0);
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c0l46.LIZJ = str;
        c0l46.LIZLLL = iArrLJIIIIZZ[0];
        c0l46.LJ = iArrLJIIIIZZ[1];
        c0l46.LJIIIZ = storySourceType.getType();
        CommodityShareVideoComposerKt.LIZJ(activity, c0l46, new ALambdaS588S0200000_12(activity, (Activity) function1, (Function1<? super VideoComposer, Unit>) 5));
    }
}
