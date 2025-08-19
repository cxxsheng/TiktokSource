package com.ss.android.ugc.aweme.im.format.utils;

import X.C052X;
import Y.ACListenerS16S0200000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes23.dex */
public final class FormatFunDescDialog extends DialogFragment {
    public static final C052X Companion = new Object() { // from class: X.052X
    };
    public String avatarName;
    public String avatarUid;
    public final CompositeDisposable cd = new CompositeDisposable();
    public FrameLayout closeButton;
    public View contentView;
    public TextView descTextView;
    public Button iknowButton;
    public TextView protocalTextView;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.cd.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        setNavigationBarColor(R.color.__res_0x7f060c4f);
    }

    private final void initData() {
        updateDesc(this.avatarName);
        updateProtocol();
        FrameLayout frameLayout = this.closeButton;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS16S0200000_2(frameLayout, this, 673));
        }
        Button button = this.iknowButton;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS16S0200000_2(button, this, 674));
        }
        TextView textView = this.protocalTextView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(textView, this, 675));
        }
    }

    private final void initWindow() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.width = -1;
                attributes.gravity = 80;
                attributes.height = -2;
            }
            if (window != null) {
                window.setAttributes(attributes);
                window.setDimAmount(0.5f);
            }
        }
    }

    private final void updateProtocol() {
        Context context = getContext();
        if (context != null) {
            String string = context.getString(R.string.__res_0x7f119774);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            SpannableString spannableString = new SpannableString(string);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D")), 4, string.length(), 33);
            TextView textView = this.protocalTextView;
            if (textView != null) {
                textView.setText(spannableString);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f1207db);
    }

    @JvmStatic
    public static final FormatFunDescDialog newInstance(Bundle bundle) {
        Companion.getClass();
        FormatFunDescDialog formatFunDescDialog = new FormatFunDescDialog();
        if (bundle == null) {
            bundle = new Bundle();
        }
        formatFunDescDialog.setArguments(bundle);
        return formatFunDescDialog;
    }

    private final void setNavigationBarColor(int i) {
        Window window;
        Window window2;
        Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, Integer.MIN_VALUE);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, i);
        }
    }

    private final void updateDesc(String str) {
        String string;
        if (str == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('@');
        sb.append(str);
        sb.append(' ');
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        Context context = getContext();
        if (context != null) {
            string = context.getString(R.string.__res_0x7f119775);
        } else {
            string = null;
        }
        sb2.append(string);
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.052y
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setUnderlineText(false);
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"));
                ds.bgColor = 0;
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View view) {
                Long longOrNull;
                Intrinsics.checkNotNullParameter(view, "view");
                String str2 = this.a.avatarUid;
                if (str2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
                    long jLongValue = longOrNull.longValue();
                    C1711360uWh c1711360uWh = C1711360uWh.LIZ;
                    Context context2 = view.getContext();
                    c1711360uWh.getClass();
                    if (context2 != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("aweme://user/profile/");
                        sb3.append(jLongValue);
                        sb3.append("?extra_previous_page_position=format_im");
                        SmartRouter.buildRoute(context2, StringBuilderCache.release(sb3)).open();
                    }
                }
                if (this.a.getFragmentManager() != null) {
                    this.a.dismissAllowingStateLoss();
                }
            }
        }, 0, strRelease.length(), 33);
        TextView textView = this.descTextView;
        if (textView != null) {
            textView.setMovementMethod(new LinkMovementMethod());
        }
        TextView textView2 = this.descTextView;
        if (textView2 != null) {
            textView2.setText(spannableString);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initWindow();
        initData();
    }

    public final void setParams(String avatarName, String avatarUid) {
        Intrinsics.checkNotNullParameter(avatarName, "avatarName");
        Intrinsics.checkNotNullParameter(avatarUid, "avatarUid");
        this.avatarName = avatarName;
        this.avatarUid = avatarUid;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1228, viewGroup, false);
        this.contentView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.descTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.desc);
        this.protocalTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t4__res_0x7f0a8400);
        this.closeButton = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cya);
        this.iknowButton = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cja);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
