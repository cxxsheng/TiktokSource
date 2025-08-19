package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.ui;

import X.C0S3X;
import X.C0XNL;
import X.C288270BBm;
import X.InterfaceC286370B4e;
import Y.ACListenerS43S0100000_6;
import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public final class LiveNoticeModifyContentLayout extends RelativeLayout {
    public final View a;
    public final TextStickerEditText b;
    public final int c;

    public final void setDismissListener(InterfaceC286370B4e listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.ru.ui.LiveNoticeModifyContentLayout", "com_ss_android_ugc_gamora_editor_v2_sticker_interact2_runtime_ui_LiveNoticeModifyContentLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveNoticeModifyContentLayout(final Context context, AttributeSet attributeSet) throws Throwable {
        Activity activity;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = 40;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d032e, this, false);
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hw1);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fpt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextStickerEditText textStickerEditText = (TextStickerEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = textStickerEditText;
        addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        InputFilter inputFilter = new InputFilter() { // from class: X.0BBk
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                if (i3 == this.a.c) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f112173, context);
                }
                if (charSequence != null) {
                    return new Regex("\n").replace(charSequence, "");
                }
                return null;
            }
        };
        textStickerEditText.addTextChangedListener(new C288270BBm() { // from class: X.0BBl
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string;
                String string2;
                if (editable == null || (string2 = editable.toString()) == null || (string = StringsKt__StringsKt.trim((CharSequence) string2).toString()) == null) {
                    string = "";
                }
                if (TextUtils.isEmpty(string)) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f112172, context);
                }
            }
        });
        textStickerEditText.setFilters(new InputFilter[]{inputFilter, new InputFilter.LengthFilter(40)});
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS43S0100000_6(this, 612));
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            C0S3X.LIZ(activity);
        }
    }
}
