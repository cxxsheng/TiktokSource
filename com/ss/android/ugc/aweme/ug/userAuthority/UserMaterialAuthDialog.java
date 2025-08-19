package com.ss.android.ugc.aweme.ug.userAuthority;

import X.C1022590cbm;
import X.C785030Uk6;
import Y.ACListenerS53S0100000_16;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.setting.model.PopupSetting;
import com.ss.android.ugc.aweme.ug.userAuthority.UserMaterialAuthManager;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class UserMaterialAuthDialog extends AppCompatDialog {
    public static final C1022590cbm Companion = new Object() { // from class: X.0cbm
    };
    public DmtTextView confirm;
    public DmtTextView content;
    public SmartImageView picture;
    public DmtTextView quit;
    public DmtTextView title;

    public final DmtTextView getConfirm() {
        return this.confirm;
    }

    public final DmtTextView getContent() {
        return this.content;
    }

    public final SmartImageView getPicture() {
        return this.picture;
    }

    public final DmtTextView getQuit() {
        return this.quit;
    }

    public final DmtTextView getTitle() {
        return this.title;
    }

    public final void setConfirm(DmtTextView dmtTextView) {
        this.confirm = dmtTextView;
    }

    public final void setContent(DmtTextView dmtTextView) {
        this.content = dmtTextView;
    }

    public final void setPicture(SmartImageView smartImageView) {
        this.picture = smartImageView;
    }

    public final void setQuit(DmtTextView dmtTextView) {
        this.quit = dmtTextView;
    }

    public final void setTitle(DmtTextView dmtTextView) {
        this.title = dmtTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserMaterialAuthDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final CharSequence noTrailingwhiteLines(CharSequence charSequence) {
        while (charSequence.charAt(charSequence.length() - 1) == '\n') {
            charSequence = charSequence.subSequence(0, charSequence.length() - 1);
        }
        return charSequence;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d0bd7, new FrameLayout(getContext()), false);
        setContentView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        init(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        UserMaterialAuthManager.LIZ.getClass();
        UserMaterialAuthManager.LIZJ.getClass();
        C785030Uk6 c785030Uk6 = UserMaterialAuthManager.LIZLLL;
        c785030Uk6.LIZ.storeInt(C785030Uk6.LIZ("showed_time_key"), c785030Uk6.LIZ.getInt(C785030Uk6.LIZ("showed_time_key"), 0) + 1);
        c785030Uk6.LIZ.storeLong(C785030Uk6.LIZ("last_show_time_stamp_key"), System.currentTimeMillis());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("toast_type", "copyright_permission");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ug.userAuthority.UserMaterialAuthManager", "com.ss.android.ugc.aweme.ug.userAuthority.UserMaterialAuthManager", "mobDialogShow", "()V", "0");
    }

    private final void init(View view) {
        String[] strArrLIZ;
        String strLIZ;
        PopupSetting.ButtonStruct buttonStruct;
        String strLIZ2;
        PopupSetting.ButtonStruct buttonStruct2;
        this.confirm = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bph);
        this.quit = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b1w);
        this.title = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        this.content = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content);
        this.picture = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tc0);
        UserMaterialAuthManager.LIZ.getClass();
        PopupSetting.PopupText popupText = UserMaterialAuthManager.LJ;
        if (popupText != null) {
            DmtTextView dmtTextView = this.confirm;
            String str = null;
            if (dmtTextView != null) {
                List<PopupSetting.ButtonStruct> listLIZ = popupText.LIZ();
                if (listLIZ != null && (buttonStruct2 = listLIZ.get(1)) != null) {
                    strLIZ2 = buttonStruct2.LIZ();
                } else {
                    strLIZ2 = null;
                }
                dmtTextView.setText(strLIZ2);
            }
            DmtTextView dmtTextView2 = this.quit;
            if (dmtTextView2 != null) {
                List<PopupSetting.ButtonStruct> listLIZ2 = popupText.LIZ();
                if (listLIZ2 != null && (buttonStruct = listLIZ2.get(0)) != null) {
                    strLIZ = buttonStruct.LIZ();
                } else {
                    strLIZ = null;
                }
                dmtTextView2.setText(strLIZ);
            }
            PopupSetting.UrlStruct urlStructLIZJ = popupText.LIZJ();
            if (urlStructLIZJ != null && (strArrLIZ = urlStructLIZJ.LIZ()) != null) {
                str = strArrLIZ[0];
            }
            String str2 = "";
            if (str == null) {
                str = "";
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
            lightenImageRequestBuilderLoad.into(this.picture);
            lightenImageRequestBuilderLoad.display();
            DmtTextView dmtTextView3 = this.title;
            if (dmtTextView3 != null) {
                dmtTextView3.setText(popupText.LIZLLL());
            }
            DmtTextView dmtTextView4 = this.content;
            if (dmtTextView4 != null) {
                String strLIZIZ = popupText.LIZIZ();
                if (strLIZIZ != null) {
                    str2 = strLIZIZ;
                }
                setTextViewHTML(dmtTextView4, str2);
            }
        }
        setCanceledOnTouchOutside(false);
        setCancelable(false);
        DmtTextView dmtTextView5 = this.confirm;
        if (dmtTextView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView5, new ACListenerS53S0100000_16(this, 138));
        }
        DmtTextView dmtTextView6 = this.quit;
        if (dmtTextView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView6, new ACListenerS53S0100000_16(this, 139));
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new DialogInterface.OnDismissListener() { // from class: X.0Qkv
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                UserMaterialAuthManager.LIZ.getClass();
                UserMaterialAuthManager.LIZJ.getClass();
            }
        });
    }

    private final void makeLinkClickable(SpannableStringBuilder spannableStringBuilder, final URLSpan uRLSpan) {
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0cbn
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint textPaint) {
                Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#fe2c55"));
                textPaint.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                UserMaterialAuthManager.LIZ.getClass();
                C675180QTp c675180QTp = UserMaterialAuthManager.LIZJ;
                Context context = this.a.getContext();
                String url = uRLSpan.getURL();
                Intrinsics.checkNotNullExpressionValue(url, "getURL(...)");
                c675180QTp.getClass();
                UserMaterialAuthManager.LIZIZ("more_item");
                Intent intent = new Intent();
                intent.setData(Uri.parse(url));
                if (context != null) {
                    AppBaseUtils.LIZJ(context, intent);
                }
            }
        }, spannableStringBuilder.getSpanStart(uRLSpan), spannableStringBuilder.getSpanEnd(uRLSpan), spannableStringBuilder.getSpanFlags(uRLSpan));
        spannableStringBuilder.removeSpan(uRLSpan);
    }

    private final void setTextViewHTML(TextView textView, String str) {
        Spanned spannedFromHtml = Html.fromHtml(str);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannedFromHtml);
        Iterator it = ArrayIteratorKt.iterator(spannableStringBuilder.getSpans(0, spannedFromHtml.length(), URLSpan.class));
        while (it.hasNext()) {
            URLSpan uRLSpan = (URLSpan) it.next();
            Intrinsics.checkNotNull(uRLSpan);
            makeLinkClickable(spannableStringBuilder, uRLSpan);
        }
        textView.setText(spannableStringBuilder);
        CharSequence text = textView.getText();
        Intrinsics.checkNotNull(text);
        textView.setText(noTrailingwhiteLines(text));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
