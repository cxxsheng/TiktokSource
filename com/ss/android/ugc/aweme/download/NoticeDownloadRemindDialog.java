package com.ss.android.ugc.aweme.download;

import X.C1373105Iw;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes23.dex */
public final class NoticeDownloadRemindDialog extends BottomSheetDialogFragment {
    public static final C1373105Iw Companion = new Object() { // from class: X.05Iw
    };
    public Function0<Void> clickCallback;
    public String appName = "";
    public String developer = "";
    public String versionName = "";
    public String appPermission = "";
    public String privacyPolicy = "";
    public String contentIconUrl = "";
    public String appIconUrl = "";

    public final void setDownloadClickListener(Function0<Void> function0) {
        this.clickCallback = function0;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public BottomSheetDialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new BottomSheetDialog(context, R.style.__res_0x7f120673);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putString("app_name_key", this.appName);
        outState.putString("developer_key", this.developer);
        outState.putString("version_name_key", this.versionName);
        outState.putString("privacy_policy_key", this.privacyPolicy);
        outState.putString("content_icon_url_key", this.contentIconUrl);
        outState.putString("app_permission_key", this.appPermission);
        outState.putString("app_icon_url_key", this.appIconUrl);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.close), new ACListenerS40S0100000_2(this, 1903));
        if (bundle == null || (string = bundle.getString("app_name_key", this.appName)) == null) {
            string = this.appName;
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kec)).setText(string);
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gev);
        ImFrescoUtils imFrescoUtils = ImFrescoUtils.INSTANCE;
        if (bundle == null || (string2 = bundle.getString("content_icon_url_key", this.contentIconUrl)) == null) {
            string2 = this.contentIconUrl;
        }
        imFrescoUtils.bindImage(simpleDraweeView, string2, "NoticeDownloadRemindDialog0");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kd__res_0x7f0a46c3);
        Context context = getContext();
        if (bundle == null || (string3 = bundle.getString("developer_key", this.developer)) == null) {
            string3 = this.developer;
        }
        if (bundle == null || (string4 = bundle.getString("app_permission_key", this.appPermission)) == null) {
            string4 = this.appPermission;
        }
        if (bundle == null || (string5 = bundle.getString("privacy_policy_key", this.privacyPolicy)) == null) {
            string5 = this.privacyPolicy;
        }
        if (bundle == null || (string6 = bundle.getString("version_name_key", this.versionName)) == null) {
            string6 = this.versionName;
        }
        textView.setText(createXDownloadDialogContentSpan(context, string3, string4, string5, string6));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        SimpleDraweeView simpleDraweeView2 = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gex);
        if (bundle == null || (string7 = bundle.getString("app_icon_url_key", this.appIconUrl)) == null) {
            string7 = this.appIconUrl;
        }
        imFrescoUtils.bindImage(simpleDraweeView2, string7, "NoticeDownloadRemindDialog1");
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gey)).setText(getString(R.string.__res_0x7f110b3a, string));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gew), new ACListenerS40S0100000_2(this, 1904));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d04ee, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final Spannable createXDownloadDialogContentSpan(final Context context, String str, final String str2, final String str3, String str4) {
        if (context == null) {
            return null;
        }
        String string = context.getString(R.string.__res_0x7f110b37);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getString(R.string.__res_0x7f110b39);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = context.getString(R.string.__res_0x7f110b38, str, str4, string, string2);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(string3);
        final int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498d");
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string3, string, 0, false, 6, (Object) null);
        spannableNewSpannable.setSpan(new ClickableSpan(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, str2, context) { // from class: X.05Iu
            public final int a;
            public final String b;
            public final Context c;

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(this.a);
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                if (NoDoubleClickUtils.isDoubleClick(widget)) {
                    return;
                }
                C1496205mf.LIZ(this.b, "notice_download");
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.c, "//webview/");
                if (!(this.c instanceof Activity)) {
                    smartRouteBuildRoute.addFlags(268435456);
                }
                smartRouteBuildRoute.withParam("url", this.b);
                smartRouteBuildRoute.open();
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                this.a = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                this.b = str2;
                this.c = context;
            }
        }, iIndexOf$default, string.length() + iIndexOf$default, 33);
        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) string3, string2, 0, false, 6, (Object) null);
        spannableNewSpannable.setSpan(new ClickableSpan(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, str3, context) { // from class: X.05Iu
            public final int a;
            public final String b;
            public final Context c;

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(this.a);
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                if (NoDoubleClickUtils.isDoubleClick(widget)) {
                    return;
                }
                C1496205mf.LIZ(this.b, "notice_download");
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.c, "//webview/");
                if (!(this.c instanceof Activity)) {
                    smartRouteBuildRoute.addFlags(268435456);
                }
                smartRouteBuildRoute.withParam("url", this.b);
                smartRouteBuildRoute.open();
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                this.a = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                this.b = str3;
                this.c = context;
            }
        }, iIndexOf$default2, string2.length() + iIndexOf$default2, 33);
        return spannableNewSpannable;
    }
}
