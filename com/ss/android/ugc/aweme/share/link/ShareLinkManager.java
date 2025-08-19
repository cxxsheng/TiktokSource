package com.ss.android.ugc.aweme.share.link;

import X.C1440650nU4;
import X.C19914512pA;
import X.C20648215kD;
import X.C20648415kF;
import Y.AConsumerS129S0100000_42;
import Y.AFunctionS474S0100000_42;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.ug.UGClipboardUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.link.ShortenUrlApi;
import com.ss.android.ugc.aweme.qrcode.view.LoadingDialog;
import com.ss.android.ugc.aweme.share.DefaultShortHostServiceImpl;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.config.ShareLinkConfig;
import com.ss.android.ugc.aweme.ui.ToastOpt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Maybe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS167S1100000_42;
import kotlin.jvm.internal.ALambdaS40S0500000_42;
import kotlin.jvm.internal.ALambdaS76S1000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes38.dex */
public final class ShareLinkManager {
    public static long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    public static void LIZIZ(final ShareLinkConfig config, final Context context, final Function1 onSaveListener) {
        boolean z;
        Maybe maybeSubscribeOn;
        String strReplace;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onSaveListener, "onSaveListener");
        LIZ = System.currentTimeMillis();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String longUrl = config.getLongUrl();
        boolean z2 = true;
        if (longUrl != null && longUrl.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        LoadingDialog loadingDialogShow = null;
        ?? r4 = longUrl;
        if (!z) {
            if (!StringsKt__StringsKt.contains$default((CharSequence) longUrl, (CharSequence) "utm_source", false, 2, (Object) null)) {
                C1440650nU4 c1440650nU4 = new C1440650nU4(longUrl);
                c1440650nU4.LIZLLL("utm_source", config.getChannel());
                c1440650nU4.LIZLLL("utm_campaign", "client_share");
                c1440650nU4.LIZLLL("utm_medium", "android");
                c1440650nU4.LIZLLL("app", DefaultShortHostServiceImpl.LIZ().belong());
                strReplace = c1440650nU4.LJ();
                Intrinsics.checkNotNull(strReplace);
            } else {
                Regex regex = new Regex("utm_source=\\w*_?\\w?");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("utm_source=");
                sb.append(config.getChannel());
                strReplace = regex.replace(longUrl, StringBuilderCache.release(sb));
            }
            C1440650nU4 c1440650nU42 = new C1440650nU4(strReplace);
            for (Map.Entry<String, String> entry : config.getExtraKey().entrySet()) {
                c1440650nU42.LIZLLL(entry.getKey(), entry.getValue());
            }
            String strLJ = c1440650nU42.LJ();
            Intrinsics.checkNotNullExpressionValue(strLJ, "build(...)");
            r4 = strLJ;
        }
        objectRef.element = r4;
        if (StringUtilsKt.isNonNullOrEmpty(r4)) {
            Uri uri = Uri.parse((String) objectRef.element);
            if (uri.isOpaque() || uri.getQueryParameterNames().isEmpty()) {
                LIZ(config, context, (String) objectRef.element, onSaveListener);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("uri illegal, link:");
                sb2.append((String) objectRef.element);
                CrashlyticsWrapper.log(5, "ShareLinkManager", StringBuilderCache.release(sb2));
                C20648215kD.LIZIZ(config.getMonitorModel(), "share_link_check_valid", null, 6);
                C20648415kF.LIZLLL(config.getSchemaType(), System.currentTimeMillis() - LIZ, "link", "config_cache");
                return;
            }
        }
        C20648215kD.LJ(config.getMonitorModel(), "share_link_check_valid", null, 6);
        C1440650nU4 c1440650nU43 = new C1440650nU4((String) objectRef.element);
        if (!config.getActivityInfo().isEmpty()) {
            try {
                c1440650nU43.LIZLLL("activity_info", GsonUtil.toJson(config.getActivityInfo()));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.lin.sha38", "sep", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (!config.getExtraParams().isEmpty()) {
            try {
                c1440650nU43.LIZLLL("share_extra_params", GsonUtil.toJson(config.getExtraParams()));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sha.lin.sha38", "sep", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        ?? LJ = c1440650nU43.LJ();
        Intrinsics.checkNotNullExpressionValue(LJ, "setParams(...)");
        objectRef.element = LJ;
        if (config.getWithloadDialog()) {
            loadingDialogShow = LoadingDialog.show(context, context.getResources().getString(R.string.__res_0x7f1126bd));
        }
        final HashMap map = new HashMap();
        int schemaType = config.getSchemaType();
        if (StringExtKt.isNotNullOrEmpty(config.getExtraParams().get("schema_type"))) {
            try {
                String str = config.getExtraParams().get("schema_type");
                if (str != null) {
                    schemaType = Integer.parseInt(str);
                } else {
                    schemaType = config.getSchemaType();
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sha.lin.sha38", "gpma", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(e3.getMessage());
            }
        }
        map.put("share_channel", config.getChannel());
        String enterFrom = config.getEnterFrom();
        String str2 = "";
        if (enterFrom == null) {
            enterFrom = "";
        }
        map.put("enter_from", enterFrom);
        map.put("schema_type", Integer.valueOf(schemaType));
        map.put("token_form", "link");
        String identifier = config.getIdentifier();
        if (identifier != null) {
            str2 = identifier;
        }
        map.put("object_id", str2);
        map.put("user_id", PlatformAbility.LIZIZ.getAccount().LIZ());
        CrashlyticsWrapper.log("ShareLinkManager", "config " + config);
        C20648215kD monitorModel = config.getMonitorModel();
        monitorModel.LIZJ("share_link_short_link", monitorModel.toString());
        String str3 = (String) objectRef.element;
        String belong = config.getBelong();
        C20648215kD monitorModel2 = config.getMonitorModel();
        if (ABManager.getInstance().getIntValue(true, "ec_shorten_post_optimize", 31744, 0) != 1) {
            z2 = false;
        }
        if (z2) {
            if (belong == null) {
                belong = DefaultShortHostServiceImpl.LIZ().belong();
            }
            maybeSubscribeOn = ShortenUrlApi.LIZIZ(str3, belong).map(new AFunctionS474S0100000_42(new ALambdaS76S1000000_25(str3, 7), 30)).LJIILL(TimeUnit.SECONDS).onErrorReturn(new AFunctionS474S0100000_42(new ALambdaS167S1100000_42(monitorModel2, str3, 21), 30)).LJIIJJI().subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(maybeSubscribeOn, "subscribeOn(...)");
        } else {
            if (belong == null) {
                belong = DefaultShortHostServiceImpl.LIZ().belong();
            }
            maybeSubscribeOn = ShortenUrlApi.LIZ(str3, belong).map(new AFunctionS474S0100000_42(AFLambdaS401S0000000_42.get$arr$(109), 30)).LJIILL(TimeUnit.SECONDS).onErrorReturn(new AFunctionS474S0100000_42(new ALambdaS167S1100000_42(monitorModel2, str3, 22), 30)).LJIIJJI().subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(maybeSubscribeOn, "subscribeOn(...)");
        }
        Maybe maybeObserveOn = maybeSubscribeOn.observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(maybeObserveOn, "observeOn(...)");
        final LoadingDialog loadingDialog = loadingDialogShow;
        maybeObserveOn.subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS40S0500000_42(config, (ShareLinkConfig) loadingDialogShow, (LoadingDialog) context, (Context) onSaveListener, (Function1<? super String, Unit>) map, (Map<String, ? extends Object>) 5), 96), new AConsumerS129S0100000_42((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.share.link.ShareLinkManager$shareLink$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws JSONException {
                Throwable th2 = th;
                C20648215kD.LIZIZ(config.getMonitorModel(), "share_link_short_link", null, 6);
                LoadingDialog loadingDialog2 = loadingDialog;
                if (loadingDialog2 != null) {
                    loadingDialog2.dismiss();
                }
                C19914512pA.LIZIZ(map);
                ShareLinkManager.LIZ(config, context, objectRef.element, onSaveListener);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("shorten error, link:");
                sb3.append(th2);
                CrashlyticsWrapper.log(6, "ShareLinkManager", StringBuilderCache.release(sb3));
                long jCurrentTimeMillis = System.currentTimeMillis() - ShareLinkManager.LIZ;
                int schemaType2 = config.getSchemaType();
                String message = th2.getMessage();
                if (message == null) {
                    message = "request_fail";
                }
                C20648415kF.LIZLLL(schemaType2, jCurrentTimeMillis, "link", message);
                return Unit.INSTANCE;
            }
        }, 96));
    }

    public static void LIZ(ShareLinkConfig shareLinkConfig, final Context context, String str, Function1 function1) {
        String tail;
        String strRelease;
        final int iIntValue;
        String tips = shareLinkConfig.getTips();
        if (tips == null) {
            tips = shareLinkConfig.getDesc();
        }
        String tips2 = shareLinkConfig.getTips();
        boolean z = true;
        if ((tips2 != null && tips2.length() != 0) || (tail = shareLinkConfig.getTail()) == null) {
            tail = "";
        }
        if (tips.length() <= 0) {
            z = false;
        }
        if (z && StringsKt__StringsKt.contains$default((CharSequence) tips, (CharSequence) "%s", false, 2, (Object) null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(StringsKt__StringsJVMKt.replace$default(tips, "%s", str, false, 4, (Object) null));
            sb.append(tail);
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(tips);
            sb2.append(' ');
            sb2.append(str);
            sb2.append(tail);
            strRelease = StringBuilderCache.release(sb2);
        }
        if (shareLinkConfig.getSaveToSp()) {
            ShareProxyService.extService().markLocalCommand(AppContextManager.INSTANCE.getApplicationContext(), str);
        }
        if (shareLinkConfig.getCopyToClipBoard()) {
            UGClipboardUtils uGClipboardUtils = UGClipboardUtils.INSTANCE;
            ClipData clipDataNewPlainText = ClipData.newPlainText("UrlShorter", strRelease);
            Intrinsics.checkNotNullExpressionValue(clipDataNewPlainText, "newPlainText(...)");
            UGClipboardUtils.LIZJ(uGClipboardUtils, clipDataNewPlainText, null, 6);
        }
        Integer toastId = shareLinkConfig.getToastId();
        if (toastId != null) {
            iIntValue = toastId.intValue();
            if (iIntValue != -1) {
            }
            function1.invoke(strRelease);
        }
        iIntValue = R.string.__res_0x7f111f2b;
        if (shareLinkConfig.getShowToast()) {
            final Runnable runnable = new Runnable() { // from class: X.03hJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Activity topActivity = ActivityStack.getTopActivity();
                    if (topActivity != null) {
                        Context context2 = context;
                        int i = iIntValue;
                        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                        String string = context2.getString(i);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        duxToastV2.LJFF(topActivity, new DuxToastContent.DuxToastTextContent(string), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
                    }
                }
            };
            if (shareLinkConfig.isOptToast()) {
                ToastOpt.LIZLLL(context, iIntValue, shareLinkConfig.getToastPosition(), new Function2<Context, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.share.link.ShareLinkManager$showGenSuccessToast$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Context context2, Integer num) {
                        num.intValue();
                        Intrinsics.checkNotNullParameter(context2, "<unused var>");
                        runnable.run();
                        return Unit.INSTANCE;
                    }
                });
            } else {
                runnable.run();
            }
        }
        function1.invoke(strRelease);
    }
}
