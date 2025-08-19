package com.ss.android.ugc.aweme.im.sdk.chat.widget.dialog;

import X.C1866710yZG;
import X.C574480MYh;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.utils.TouchAnimationUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes23.dex */
public final class XDownloadCheckDialog extends BottomSheetDialogFragment {
    public static final C574480MYh Companion = new C574480MYh();
    public Function0<Void> clickCallback;
    public TextView guideText;
    public String versionName;

    @JvmStatic
    public static final void tryToInstallAndOpenX(Function0<Void> function0, Context context, int i) {
        Companion.getClass();
        C574480MYh.LIZ(function0, context);
    }

    public XDownloadCheckDialog() {
        this.versionName = "";
    }

    public final void onDialogShow() {
        Object parent;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2;
        View view3 = getView();
        Object parent2 = null;
        if (view3 != null) {
            parent = view3.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            parent2 = view2.getParent();
        }
        if ((parent2 instanceof View) && (view = (View) parent2) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2686));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f12089a);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putString("version_name_key", this.versionName);
    }

    private final void setTransparentStatusBar(Window window) {
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.05Iv
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.onDialogShow();
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setSoftInputMode(16);
        }
        setTransparentStatusBar(dialogOnCreateDialog.getWindow());
        return dialogOnCreateDialog;
    }

    public XDownloadCheckDialog(Function0<Void> function0, String str) {
        this();
        this.clickCallback = function0;
        this.versionName = str;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws JSONException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("progress", "dialog_show");
        jSONObject.put("app_name", "多闪");
        jSONObject.put("result", "success");
        C1866710yZG.LJI("im_download_dialog", jSONObject);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        boolean z;
        String string;
        Spannable spannableNewSpannable;
        String string2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        String str = "";
        if (bundle != null && (string2 = bundle.getString("version_name_key", "")) != null) {
            str = string2;
        }
        if (str.length() > 0) {
            this.versionName = str;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d17be, viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._5ar_res_0x7f0acb18);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2684));
        TouchAnimationUtils.LIZIZ(0.75f, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.close), new ACListenerS40S0100000_2(this, 2685));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kd__res_0x7f0a46c3);
        this.guideText = textView;
        if (textView != null) {
            final Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext();
            String str2 = this.versionName;
            if (context == null) {
                spannableNewSpannable = null;
            } else {
                String string3 = context.getString(R.string.__res_0x7f114d3c);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = context.getString(R.string.__res_0x7f114d3f);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                if (str2 != null && str2.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    string = context.getString(R.string.__res_0x7f114d3e, string3, string4);
                } else {
                    string = context.getString(R.string.__res_0x7f114d3d, str2, string3, string4);
                }
                Intrinsics.checkNotNull(string);
                spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(string);
                final int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498d");
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, string3, 0, false, 6, (Object) null);
                final String str3 = "https://maya.ppkankan01.com/static/appPermission/";
                spannableNewSpannable.setSpan(new ClickableSpan(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, str3, context) { // from class: X.0FRy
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
                        if (C1373505Ja.LIZIZ(widget, 1200)) {
                            return;
                        }
                        C16ET c16etLIZ = C1726060uuP.LIZ("//webview/", "x_download");
                        if (!(this.c instanceof Activity)) {
                            c16etLIZ.LIZJ.addFlags(268435456);
                        }
                        c16etLIZ.LIZJ.putExtra("url", this.b);
                        c16etLIZ.LJFF = "smart_router";
                        c16etLIZ.LIZIZ();
                    }

                    {
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.a = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                        this.b = str3;
                        this.c = context;
                    }
                }, iIndexOf$default, string3.length() + iIndexOf$default, 33);
                int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) string, string4, 0, false, 6, (Object) null);
                final String str4 = "https://maya.ppkankan01.com/static/privacy/";
                spannableNewSpannable.setSpan(new ClickableSpan(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, str4, context) { // from class: X.0FRy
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
                        if (C1373505Ja.LIZIZ(widget, 1200)) {
                            return;
                        }
                        C16ET c16etLIZ = C1726060uuP.LIZ("//webview/", "x_download");
                        if (!(this.c instanceof Activity)) {
                            c16etLIZ.LIZJ.addFlags(268435456);
                        }
                        c16etLIZ.LIZJ.putExtra("url", this.b);
                        c16etLIZ.LJFF = "smart_router";
                        c16etLIZ.LIZIZ();
                    }

                    {
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.a = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                        this.b = str4;
                        this.c = context;
                    }
                }, iIndexOf$default2, string4.length() + iIndexOf$default2, 33);
            }
            textView.setText(spannableNewSpannable);
        }
        TextView textView2 = this.guideText;
        if (textView2 != null) {
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
