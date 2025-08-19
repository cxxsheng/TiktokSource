package com.ss.android.ugc.aweme.emoji.xemoji.generate;

import X.C0HQ8;
import X.C1341930kuq;
import X.C1739920vGl;
import X.C1741630vJW;
import X.C1849320y7D;
import X.InterfaceC1866720yZH;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.xrtc.proxy.IMXRtcProxyImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.model.AIEmojiRouteParam;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.im.service.service.IExternalMiscService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes44.dex */
public final class XEmojiGenerateHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(300));

    public static void LIZ(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (C1741630vJW.LIZLLL) {
            if (C0HQ8.LJIILL(C1739920vGl.LIZ().LIZ.getString("xmoji_generate_photo_path", ""))) {
                Intent intentPutExtras = new Intent(context, (Class<?>) XEmojiComposeActivity.class).putExtras(bundle);
                Intrinsics.checkNotNullExpressionValue(intentPutExtras, "putExtras(...)");
                String string = C1739920vGl.LIZ().LIZ.getString("xmoji_generate_photo_path", "");
                C1739920vGl c1739920vGlLIZ = C1739920vGl.LIZ();
                Pair pair = new Pair(Integer.valueOf(c1739920vGlLIZ.LIZ.getInt("xmoji_generate_photo_width", -3)), Integer.valueOf(c1739920vGlLIZ.LIZ.getInt("xmoji_generate_photo_height", -3)));
                Integer num = (Integer) pair.getFirst();
                Integer num2 = (Integer) pair.getSecond();
                if (C0HQ8.LJIILL(string) && ((num == null || num.intValue() != -3) && (num2 == null || num2.intValue() != -3))) {
                    intentPutExtras.putExtra("xmoji_photo_path", string);
                    Intrinsics.checkNotNull(num);
                    intentPutExtras.putExtra("xmoji_surface_width", num.intValue());
                    Intrinsics.checkNotNull(num2);
                    intentPutExtras.putExtra("xmoji_surface_height", num2.intValue());
                    intentPutExtras.putExtra("skip_record", true);
                    if (!(context instanceof Activity)) {
                        intentPutExtras.addFlags(268435456);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intentPutExtras);
                    return;
                }
            }
            C1741630vJW.LJ(false);
        }
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null) {
            iExternalService.asyncService("xemoji_record", new C1341930kuq(context, bundle));
            return;
        }
        ALambdaS520S0200000_48 aLambdaS520S0200000_48 = new ALambdaS520S0200000_48(context, bundle, 19);
        final XEmojiGenerateHelper$generate$4$2 xEmojiGenerateHelper$generate$4$2 = (XEmojiGenerateHelper$generate$4$2) new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.emoji.xemoji.generate.XEmojiGenerateHelper$generate$4$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                CrashlyticsWrapper.log(6, "XEmojiGenerateHelper", "loadPluginAsync load fail}");
                return Unit.INSTANCE;
            }
        };
        AsyncService asyncServiceFrom = AsyncService.Companion.from(IExternalService.class);
        if (context instanceof Activity) {
            asyncServiceFrom.withDialog(context);
        }
        asyncServiceFrom.onLoadFinish(new Function2<Boolean, Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.emoji.xemoji.generate.XEmojiGenerateHelper$loadPluginAsync$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Throwable th) {
                String message;
                Throwable th2 = th;
                if (!bool.booleanValue()) {
                    Function0<Unit> function0 = xEmojiGenerateHelper$generate$4$2;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loadPluginAsync load fail, throwable:");
                    if (th2 != null) {
                        message = th2.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    CrashlyticsWrapper.log(6, "XEmojiGenerateHelper", StringBuilderCache.release(sb));
                }
                return Unit.INSTANCE;
            }
        });
        asyncServiceFrom.execute((Handler) LIZ.getValue(), new ALambdaS896S0100000_12((Function1) aLambdaS520S0200000_48, (Function1<? super Long, Unit>) 267));
    }

    public static void LIZIZ(Context context, String str, boolean z, AIEmojiRouteParam aIEmojiRouteParam) {
        String str2;
        IExternalExperimentService experimentService;
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin;
        IExternalMiscService miscService;
        Intrinsics.checkNotNullParameter(context, "context");
        IIMXRtcProxy iIMXRtcProxyLJJJLZIJ = IMXRtcProxyImpl.LJJJLZIJ();
        if (iIMXRtcProxyLJJJLZIJ != null && iIMXRtcProxyLJJJLZIJ.LJIIJJI()) {
            UIUtils.displayToast(context, R.string.__res_0x7f11b994);
            return;
        }
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin2 = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        if (iIMServiceCreateIIMServicebyMonsterPlugin2 != null && (experimentService = iIMServiceCreateIIMServicebyMonsterPlugin2.getExperimentService()) != null && experimentService.LJJJJZI() && (iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false)) != null && (miscService = iIMServiceCreateIIMServicebyMonsterPlugin.getMiscService()) != null && miscService.isLiveTalkRoomFloatWindowShowing()) {
            UIUtils.displayToast(context, R.string.__res_0x7f11babd);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("enter_method", str);
        String str3 = ProfileManager.VERSION;
        if (!z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        bundle.putString("is_retake", str2);
        bundle.putSerializable("route_param", aIEmojiRouteParam);
        bundle.putSerializable("publish_no_landing_stack", PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("enter_method", str);
        if (!z) {
            str3 = "0";
        }
        c1849320y7DLJI.LJJIFFI("is_retake", str3);
        mobEvent.onEventV3("enter_xmoji_generate", c1849320y7DLJI.builder());
        LIZ(context, bundle);
    }
}
