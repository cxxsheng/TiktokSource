package com.bytedance.gamecp.cloudgame_impl.dialog;

import X.C2481309hA;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class CGBaseCommonDialog extends DialogFragment {
    public View dividingLine;
    public boolean mIsCancelable;
    public TextView mainButton;
    public TextView minorButton;
    public Function1<? super String, Unit> onHighlightClick;
    public Function0<Unit> onMainButtonClick;
    public Function0<Unit> onResume;
    public Function0<Unit> onSubButtonClick;
    public TextView tvContent;
    public TextView tvTitle;
    public String title = "";
    public String content = "";
    public String mainButtonText = "";
    public String subButtonText = "";
    public List<C2481309hA> highlights = new ArrayList();

    public final Function0<Unit> getOnResume() {
        return this.onResume;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        Function0<Unit> function0 = this.onResume;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void initAction() {
        TextView textView = this.mainButton;
        if (textView != null) {
            String str = this.mainButtonText;
            if (StringsKt__StringsKt.isBlank(str)) {
                str = "确定";
            }
            textView.setText(str);
        }
        TextView textView2 = this.minorButton;
        if (textView2 != null) {
            String str2 = this.subButtonText;
            if (StringsKt__StringsKt.isBlank(str2)) {
                str2 = "取消";
            }
            textView2.setText(str2);
        }
        TextView textView3 = this.mainButton;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(this, 1060));
        }
        TextView textView4 = this.minorButton;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS40S0100000_2(this, 1061));
        }
        TextView textView5 = this.minorButton;
        if (textView5 != null) {
            UtilityKotlinExtentionsKt.LJIIJJI(textView5, !StringsKt__StringsKt.isBlank(this.subButtonText));
        }
        View view = this.dividingLine;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIIJJI(view, !StringsKt__StringsKt.isBlank(this.subButtonText));
        }
    }

    private final void initContent() {
        Object objCreateFailure;
        try {
            objCreateFailure = buildHighlightSpan(this.content, this.highlights);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.di.cgb", "incon2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        CharSequence charSequence = (CharSequence) objCreateFailure;
        if (charSequence == null) {
            charSequence = this.content;
        }
        TextView textView = this.tvContent;
        if (textView != null) {
            textView.setText(charSequence);
        }
        TextView textView2 = this.tvContent;
        if (textView2 != null) {
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
        }
        TextView textView3 = this.tvContent;
        if (textView3 != null) {
            TimonTransmit.android_view_View_post(textView3, new Runnable() { // from class: X.052t
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Layout layout;
                    TextView textView4 = this.a.tvContent;
                    LinearLayout.LayoutParams layoutParams = null;
                    if (textView4 != null && (layout = textView4.getLayout()) != null) {
                        if (layout.getLineCount() <= 2) {
                            TextView textView5 = this.a.tvContent;
                            if (textView5 != null) {
                                textView5.setGravity(17);
                                return;
                            }
                            return;
                        }
                        TextView textView6 = this.a.tvContent;
                        if (textView6 != null) {
                            textView6.setGravity(8388611);
                        }
                        TextView textView7 = this.a.tvTitle;
                        if (textView7 == null) {
                            return;
                        }
                        ViewGroup.LayoutParams layoutParams2 = textView7.getLayoutParams();
                        if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                            layoutParams = (LinearLayout.LayoutParams) layoutParams2;
                        }
                        if (textView7.getText().length() > 6) {
                            if (layoutParams != null) {
                                layoutParams.gravity = 8388611;
                            }
                        } else if (layoutParams != null) {
                            layoutParams.gravity = 17;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView7, layoutParams);
                    }
                }
            });
        }
    }

    private final void initTitle() {
        Typeface typeface;
        TextPaint paint;
        TextPaint paint2;
        String str = this.title;
        if (StringsKt__StringsKt.isBlank(str)) {
            str = "通知";
        }
        TextView textView = this.tvTitle;
        if (textView != null) {
            textView.setText(str);
        }
        Object objCreateFailure = null;
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                TextView textView2 = this.tvTitle;
                if (textView2 != null && (paint2 = textView2.getPaint()) != null) {
                    typeface = paint2.getTypeface();
                } else {
                    typeface = null;
                }
                TextView textView3 = this.tvTitle;
                if (textView3 != null && (paint = textView3.getPaint()) != null) {
                    paint.setTypeface(Typeface.create(typeface, LivePhotoEditExperiments.DEFAULT, false));
                }
                TextView textView4 = this.tvTitle;
                if (textView4 != null) {
                    textView4.postInvalidate();
                    objCreateFailure = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.di.cgb", "intit", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
            return;
        }
        TextView textView5 = this.tvTitle;
        if (textView5 != null) {
            textView5.setTypeface(null, 1);
        }
    }

    public final void setIsCancel(boolean z) {
        this.mIsCancelable = z;
    }

    public final void setOnResume(Function0<Unit> function0) {
        this.onResume = function0;
    }

    public final CGBaseCommonDialog setContent(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.content = content;
        return this;
    }

    public final CGBaseCommonDialog setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        return this;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1207f4);
        setCancelable(this.mIsCancelable);
    }

    private final void initView(View view) {
        this.tvTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
        this.tvContent = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_content);
        this.mainButton = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cqy);
        this.minorButton = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ck0);
        this.dividingLine = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._369_res_0x7f0ac397);
        initTitle();
        initContent();
        initAction();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    public final CGBaseCommonDialog setContentHighlight(List<C2481309hA> highlights, Function1<? super String, Unit> onClick) {
        Intrinsics.checkNotNullParameter(highlights, "highlights");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.highlights = highlights;
        this.onHighlightClick = onClick;
        return this;
    }

    public final CGBaseCommonDialog setMainButton(String mainButtonText, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(mainButtonText, "mainButtonText");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.mainButtonText = mainButtonText;
        this.onMainButtonClick = onClick;
        return this;
    }

    public final CGBaseCommonDialog setSubButton(String subButtonText, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(subButtonText, "subButtonText");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.subButtonText = subButtonText;
        this.onSubButtonClick = onClick;
        return this;
    }

    private final CharSequence buildHighlightSpan(String str, List<C2481309hA> list) {
        if (list == null || list.isEmpty()) {
            return str;
        }
        SpannableString spannableString = new SpannableString(str);
        for (final C2481309hA c2481309hA : list) {
            String str2 = c2481309hA.a;
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, str2, 0, false, 6, (Object) null);
            int length = str2.length() + iIndexOf$default;
            if (iIndexOf$default != -1) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.052u
                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        Function1<? super String, Unit> function1 = this.a.onHighlightClick;
                        if (function1 != null) {
                            function1.invoke(c2481309hA.b);
                        }
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        super.updateDrawState(ds);
                        ds.setUnderlineText(false);
                        ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.__res_0x7f060c9d));
                    }
                }, iIndexOf$default, length, 33);
            }
        }
        return spannableString;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(this.mIsCancelable);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1365, viewGroup, false);
    }
}
