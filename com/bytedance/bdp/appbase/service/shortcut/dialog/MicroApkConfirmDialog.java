package com.bytedance.bdp.appbase.service.shortcut.dialog;

import X.C456080Hnn;
import X.C614702Le;
import X.InterfaceC1658606Ur;
import Y.ACListenerS48S0100000_11;
import android.app.Activity;
import android.app.Application;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.TouchDelegate;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.network.BdpAppNetService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.shortcut.dialog.MicroApkConfirmDialog;
import com.bytedance.bdp.appbase.service.shortcut.dialog.MicroApkConfirmFeatureDialog;
import com.bytedance.bdp.appbase.service.shortcut.dialog.MicroApkConfirmFeatureDialog$Companion$show$1$1;
import com.bytedance.bdp.appbase.service.shortcut.dialog.MicroApkConfirmPermissionDialog;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.bdp.bdpbase.util.TTCodeHolder;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS156S0101000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class MicroApkConfirmDialog extends WindowAdapterDialog {
    public static final C456080Hnn Companion = new C456080Hnn();
    public final List<C614702Le> agreementList;
    public final BdpAppContext appContext;
    public String developer;
    public final InterfaceC1658606Ur listener;

    public final List<C614702Le> getAgreementList() {
        return this.agreementList;
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final InterfaceC1658606Ur getListener() {
        return this.listener;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog, android.app.Dialog
    public void onStart() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        INVOKESPECIAL_com_bytedance_bdp_appbase_service_shortcut_dialog_MicroApkConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = null;
        if (window != null) {
            window.setBackgroundDrawable(null);
        }
        Window window2 = getWindow();
        if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, MessageConstant.MessageType.MESSAGE_ALARM);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window3, 512);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window4, 1024);
        }
        Window window5 = getWindow();
        if (window5 != null) {
            window5.setWindowAnimations(R.style.__res_0x7f120979);
        }
        Window window6 = getWindow();
        if (window6 != null) {
            window6.setBackgroundDrawableResource(R.drawable.__res_0x7f0809e5);
        }
        Window window7 = getWindow();
        if (window7 != null && (attributes = window7.getAttributes()) != null) {
            attributes.gravity = 80;
            attributes.width = WindowAdapterUtil.getScreenAvailableWidth(getContext());
            attributes.height = -2;
        }
        Window window8 = getWindow();
        if (window8 != null) {
            window8.setAttributes(attributes);
        }
    }

    public final JSONObject getAboutInfo() {
        String appId = BdpAppInfoUtil.getInstance().getAppId();
        String appId2 = this.appContext.getAppInfo().getAppId();
        if (appId2 == null) {
            appId2 = "";
        }
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getInst().getService(Bdp…ass.java).hostApplication");
        TTCode code = TTCodeHolder.getCode(hostApplication);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://ma.zijieapi.com/api/apps/about?aid=");
        sb.append(appId);
        sb.append("&appid=");
        sb.append(appId2);
        sb.append("&ttcode=");
        sb.append(code.code);
        BdpResponse bdpResponse = ((BdpAppNetService) BdpManager.getInst().getService(BdpAppNetService.class)).get(getContext(), StringBuilderCache.release(sb), null, BdpRequest.FromSource.shortcut, this.appContext.getAppInfo().getSchemeInfo());
        if (!bdpResponse.isSuccessful()) {
            return null;
        }
        String strOptString = new JSONObject(bdpResponse.getStringBody()).optString("data");
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        return new JSONObject(SafetyUtil.AESDecrypt(code.i, code.v, strOptString));
    }

    private final void initContent() {
        String strOptString;
        ((TextView) findViewById(R.id.q5p)).setTypeface(Typeface.defaultFromStyle(1));
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_microapp_config");
        if (settings == null || (strOptString = settings.optString("bg_icon_url")) == null) {
            strOptString = "http://p3-microapp.byteimg.com/tos-cn-i-0kx55v6lq7/8e133350497d4f289ec377e7bcdd9379.png~tplv-0kx55v6lq7-2.png";
        }
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), new BdpLoadImageOptions(strOptString, findViewById(R.id.q49)));
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(this.appContext.getAppInfo().getIcon(), findViewById(R.id.q45));
        bdpLoadImageOptions.bitmapAngle = UIUtils.dip2Px(getContext(), 10.0f);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), bdpLoadImageOptions);
        String appName = this.appContext.getAppInfo().getAppName();
        StringBuilder sb = new StringBuilder();
        final int i = 0;
        String strSubstring = appName.substring(0, Math.min(appName.length(), 5));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        if (appName.length() > 5) {
            sb.append("…");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        ((TextView) findViewById(R.id.q46)).setText(string);
        ((TextView) findViewById(R.id.q5e)).setText(getContext().getString(R.string.__res_0x7f110cb3, this.appContext.getAppInfo().getAppName()));
        ((TextView) findViewById(R.id.q48)).setText(getContext().getString(R.string.__res_0x7f110cbe, this.appContext.getAppInfo().getVersion()));
        String string2 = getContext().getString(R.string.__res_0x7f110cb6);
        Intrinsics.checkNotNullExpressionValue(string2, "context.getString(R.stri…k_permission_and_feature)");
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string2);
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0JKD
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"));
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                TextView textView;
                Intrinsics.checkNotNullParameter(widget, "widget");
                C1804890wxY.LJI(this.a.getAppContext(), "permission");
                if ((widget instanceof TextView) && (textView = (TextView) widget) != null) {
                    textView.setHighlightColor(0);
                }
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(this.a.getContext(), 400.0f));
                C0JKC c0jkc = MicroApkConfirmPermissionDialog.Companion;
                Activity currentActivity = this.a.getAppContext().getCurrentActivity();
                Intrinsics.checkNotNull(currentActivity);
                Window window = this.a.getWindow();
                if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                    iRoundToInt = RangesKt___RangesKt.coerceAtLeast(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight(), iRoundToInt);
                }
                BdpAppContext appContext = this.a.getAppContext();
                c0jkc.getClass();
                Intrinsics.checkNotNullParameter(appContext, "appContext");
                if (currentActivity != null && !currentActivity.isFinishing()) {
                    BdpPool.runOnMain(new ALambdaS156S0101000_11(appContext, iRoundToInt, 0));
                }
            }
        }, 0, 4, 17);
        spannableStringBuilder.setSpan(foregroundColorSpan, 0, 4, 17);
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0JKF
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"));
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                TextView textView;
                Intrinsics.checkNotNullParameter(widget, "widget");
                C1804890wxY.LJI(this.a.getAppContext(), "feature");
                if ((widget instanceof TextView) && (textView = (TextView) widget) != null) {
                    textView.setHighlightColor(0);
                }
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(this.a.getContext(), 400.0f));
                C1356605Cn c1356605Cn = MicroApkConfirmFeatureDialog.Companion;
                Activity currentActivity = this.a.getAppContext().getCurrentActivity();
                Intrinsics.checkNotNull(currentActivity);
                Window window = this.a.getWindow();
                if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                    iRoundToInt = RangesKt___RangesKt.coerceAtLeast(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight(), iRoundToInt);
                }
                MicroApkConfirmDialog microApkConfirmDialog = this.a;
                String developer = microApkConfirmDialog.developer;
                BdpAppContext appContext = microApkConfirmDialog.getAppContext();
                c1356605Cn.getClass();
                Intrinsics.checkNotNullParameter(developer, "developer");
                Intrinsics.checkNotNullParameter(appContext, "appContext");
                if (currentActivity != null && !currentActivity.isFinishing()) {
                    BdpPool.runOnMain(new MicroApkConfirmFeatureDialog$Companion$show$1$1(appContext, iRoundToInt, developer));
                }
            }
        }, 7, 11, 17);
        spannableStringBuilder.setSpan(foregroundColorSpan, 7, 11, 17);
        TextView textView = (TextView) findViewById(R.id.q5h);
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        View checkBox = findViewById(R.id.q4__res_0x7f0a7140);
        TextView textView2 = (TextView) findViewById(R.id.q43);
        TextView textView3 = (TextView) findViewById(R.id.q4__res_0x7f0a7142);
        Intrinsics.checkNotNullExpressionValue(checkBox, "checkBox");
        expandClickArea(checkBox, MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(getContext(), 8.0f)));
        if (this.agreementList.isEmpty()) {
            checkBox.setVisibility(8);
            textView2.setVisibility(8);
            textView3.setEnabled(true);
            return;
        }
        String string3 = getContext().getString(R.string.__res_0x7f110ca8);
        Intrinsics.checkNotNullExpressionValue(string3, "context.getString(R.stri…_micro_apk_agreement_str)");
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(string3);
        List<C614702Le> list = this.agreementList;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C614702Le) it.next()).LIZ);
        }
        Iterator it2 = arrayList2.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str = (String) next;
            arrayList.add(TuplesKt.to(Integer.valueOf(StringsKt__StringsKt.getLastIndex(sb2) + 1), Integer.valueOf(StringsKt__StringsKt.getLastIndex(sb2) + str.length() + 1)));
            sb2.append(str);
            if (i2 < CollectionsKt__CollectionsKt.getLastIndex(this.agreementList)) {
                sb2.append("、");
            }
            i2 = i3;
        }
        String string4 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(string4);
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            int i4 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) next2;
            spannableStringBuilder2.setSpan(new ClickableSpan() { // from class: X.0JKH
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"));
                    ds.setUnderlineText(false);
                }

                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    TextView textView4;
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    if ((widget instanceof TextView) && (textView4 = (TextView) widget) != null) {
                        textView4.setHighlightColor(0);
                    }
                    ((UserPrivacyAgreementService) this.a.getAppContext().getService(UserPrivacyAgreementService.class)).openAgreementActivity(this.a.getAppContext().getCurrentActivity(), this.a.getAgreementList().get(i).LIZIZ);
                }
            }, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), 17);
            spannableStringBuilder2.setSpan(foregroundColorSpan, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), 17);
            i = i4;
        }
        textView2.setText(spannableStringBuilder2);
        textView2.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_appbase_service_shortcut_dialog_MicroApkConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(WindowAdapterDialog windowAdapterDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(windowAdapterDialog);
        }
        super.onStart();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0595);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.q4_), new ACListenerS48S0100000_11(this, 5));
        final Button button = (Button) findViewById(R.id.q4__res_0x7f0a7142);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS48S0100000_11(this, 6));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) findViewById(R.id.q4__res_0x7f0a7140), new CompoundButton.OnCheckedChangeListener() { // from class: X.0JKL
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                C1804890wxY.LJFF(this.a.getAppContext(), z);
                button.setEnabled(z);
            }
        });
        setCanceledOnTouchOutside(true);
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS842S0100000_11(this, 254));
        initContent();
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, new DialogInterface.OnCancelListener() { // from class: X.0JKJ
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                C1804890wxY.LJII(this.a.getAppContext(), "cancel");
                this.a.getListener().cancel();
            }
        });
    }

    public final void setDynamicContent(JSONObject jSONObject) {
        if (jSONObject != null) {
            boolean zOptBoolean = jSONObject.optBoolean("is_corp");
            String corpName = jSONObject.optString("corp_name");
            String strOptString = jSONObject.optString("id_name");
            if (zOptBoolean) {
                if (!TextUtils.isEmpty(corpName)) {
                    Intrinsics.checkNotNullExpressionValue(corpName, "corpName");
                    this.developer = corpName;
                }
            } else if (!TextUtils.isEmpty(strOptString)) {
                String string = getContext().getString(R.string.__res_0x7f110cc4);
                Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.string.bdpapp_m_personal)");
                this.developer = string;
            }
            ((TextView) findViewById(R.id.q44)).setText(getContext().getString(R.string.__res_0x7f110cad, this.developer));
        }
    }

    private final void expandClickArea(final View view, final int i) {
        View view2;
        Object parent = view.getParent();
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.045M
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view3;
                    Rect rect = new Rect();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view, rect);
                    int i2 = rect.top;
                    int i3 = i;
                    rect.top = i2 - i3;
                    rect.left -= i3;
                    rect.bottom += i3;
                    rect.right += i3;
                    Object parent2 = view.getParent();
                    if ((parent2 instanceof View) && (view3 = (View) parent2) != null) {
                        view3.setTouchDelegate(new TouchDelegate(rect, view));
                    }
                }
            });
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public MicroApkConfirmDialog(BdpAppContext appContext, List<? extends C614702Le> agreementList, InterfaceC1658606Ur listener) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(agreementList, "agreementList");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Activity currentActivity = appContext.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        super(currentActivity, R.style.__res_0x7f12067e);
        this.appContext = appContext;
        this.agreementList = agreementList;
        this.listener = listener;
        this.developer = "";
    }
}
