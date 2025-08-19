package com.ss.android.ugc.aweme.c2recommend.view;

import X.C0XNL;
import X.C1044620dBJ;
import X.InterfaceC678470Qcc;
import Y.ACListenerS29S0200000_16;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.suggest.CommentExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.Params;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes16.dex */
public final class C2TopSearchBar extends ConstraintLayout {
    public final String a;
    public final String b;
    public final DuxImageView c;
    public final DuxTextView d;
    public final View e;
    public final DuxTextView f;
    public Word g;
    public boolean h;
    public final List<InterfaceC678470Qcc> i;

    private final Word getValidWord() {
        String word;
        Word word2 = this.g;
        if (word2 == null || (word = word2.getWord()) == null || word.length() == 0) {
            return null;
        }
        return this.g;
    }

    public final void H1() {
        Word validWord = getValidWord();
        if (validWord == null) {
            return;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_click", D1(validWord), "com.ss.android.ugc.aweme.c2recommend.view.C2TopSearchBar", "com.ss.android.ugc.aweme.c2recommend.view.C2TopSearchBar", "mobTrendingWordsClick", "()V", "0");
    }

    public final void L1() {
        if (this.h) {
            setBackgroundResource(R.drawable.__res_0x7f081ecd);
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF");
            DrawableCompat.setTint(this.c.getDrawable(), iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            this.d.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            this.e.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14FFFFFF"));
            this.f.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
            return;
        }
        setBackgroundResource(R.drawable.__res_0x7f081ece);
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823");
        DrawableCompat.setTint(this.c.getDrawable(), iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
        this.d.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
        this.e.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F161823"));
        this.f.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
    }

    private final void setDarkMode(boolean z) {
        if (this.h ^ z) {
            this.h = z;
            L1();
        }
    }

    public final void I1(Word word) {
        String word2;
        this.g = word;
        DuxTextView duxTextView = this.d;
        if (word == null || (word2 = word.getWord()) == null) {
            word2 = "";
        }
        if (StringsKt__StringsKt.isBlank(word2)) {
            word2 = "搜你想看的";
        }
        duxTextView.setText(word2);
        Word validWord = getValidWord();
        if (validWord != null) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_show", D1(validWord), "com.ss.android.ugc.aweme.c2recommend.view.C2TopSearchBar", "com.ss.android.ugc.aweme.c2recommend.view.C2TopSearchBar", "mobTrendingWordsShow", "()V", "0");
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2r.v.C2TopSearchBar", "com_ss_android_ugc_aweme_c2recommend_view_C2TopSearchBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final Map<String, String> D1(Word word) {
        String sarFrom;
        CommentExtraInfo extraInfo;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.a);
        eventMapBuilderNewBuilder.appendParam("words_source", this.b);
        eventMapBuilderNewBuilder.appendParam("words_content", word.getWord());
        eventMapBuilderNewBuilder.appendParam("words_position", "0");
        eventMapBuilderNewBuilder.appendParam("search_position", this.a);
        C1044620dBJ.LIZ("group_id", word.getId(), eventMapBuilderNewBuilder);
        C1044620dBJ.LIZ("impr_id", word.getImprId(), eventMapBuilderNewBuilder);
        Params params = word.getParams();
        if (params != null && (extraInfo = params.getExtraInfo()) != null) {
            sarFrom = extraInfo.getSarFrom();
        } else {
            sarFrom = null;
        }
        C1044620dBJ.LIZ("sar_from", sarFrom, eventMapBuilderNewBuilder);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    public final void E1(boolean z) {
        setDarkMode(z);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS29S0200000_16(this, this, 28));
        DuxTextView duxTextView = this.f;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS29S0200000_16(duxTextView, this, 29));
        this.f.setContentDescription(getContext().getString(R.string.__res_0x7f110f25, this.f.getText()));
        this.d.setContentDescription(getContext().getString(R.string.__res_0x7f110f27, this.d.getText()));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2TopSearchBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2TopSearchBar(android.content.Context r8, android.util.AttributeSet r9, int r10) {
        /*
            r7 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r7.<init>(r8, r9, r10)
            java.lang.String r0 = "homepage_square"
            r7.a = r0
            java.lang.String r0 = "homepage_square_search_bar_inner"
            r7.b = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r7.i = r0
            r0 = 2131562803(0x7f0d1133, float:1.8751045E38)
            android.view.ViewGroup.inflate(r8, r0, r7)
            r0 = 2131383413(0x7f0a5475, float:1.8387199E38)
            android.view.View r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            java.lang.String r1 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r1)
            com.bytedance.dux.image.DuxImageView r5 = (com.bytedance.dux.image.DuxImageView) r5
            r7.c = r5
            r0 = 2131407725(0x7f0ab36d, float:1.843651E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
            com.bytedance.dux.text.DuxTextView r4 = (com.bytedance.dux.text.DuxTextView) r4
            r7.d = r4
            r0 = 2131411752(0x7f0ac328, float:1.8444677E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r7.e = r0
            r0 = 2131407724(0x7f0ab36c, float:1.8436508E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            com.bytedance.dux.text.DuxTextView r3 = (com.bytedance.dux.text.DuxTextView) r3
            r7.f = r3
            android.text.TextPaint r0 = r3.getPaint()
            r2 = 1
            r0.setFakeBoldText(r2)
            r7.L1()
            com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService r0 = com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService.LIZ()
            if (r0 == 0) goto Lc9
            com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r0 = r0.getFontMode()
            if (r0 == 0) goto Lc9
            int[] r1 = X.C951390akw.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            if (r1 == r2) goto Lb3
            r0 = 2
            if (r1 != r0) goto Lc9
            r0 = 18
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r6 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r0 = 17
        L8e:
            float r1 = (float) r0
            r4.setTextSize(r2, r1)
            float r0 = r4.getTextSize()
            int r0 = (int) r0
            r4.setLineHeight(r0)
            r3.setTextSize(r2, r1)
            float r0 = r3.getTextSize()
            int r0 = (int) r0
            r3.setLineHeight(r0)
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            if (r0 == 0) goto Ldf
            r0.width = r6
            r0.height = r6
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r5, r0)
            return
        Lb3:
            r0 = 20
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r6 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r0 = 19
            goto L8e
        Lc9:
            r0 = 16
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r6 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r0 = 15
            goto L8e
        Ldf:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2recommend.view.C2TopSearchBar.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
