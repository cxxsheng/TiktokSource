package com.ss.android.ugc.aweme.school.detail.ui.card;

import X.C0XNL;
import X.C2025607pr;
import X.C2025707ps;
import X.C858850Xfs;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.j;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.school.detail.ui.MaxLinesEllipsizeEndTextView;
import com.ss.android.ugc.aweme.social.at.CommonTextExtraFilter;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.view.CommentTextView;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SchoolFlowCardDescView extends FrameLayout {
    public final MaxLinesEllipsizeEndTextView a;
    public Aweme b;
    public C858850Xfs c;
    public final String d;
    public Function0<Unit> e;
    public final String f;

    private final String getDesc() {
        Aweme aweme = this.b;
        if (aweme != null) {
            return aweme.getOriginTextDesc();
        }
        return null;
    }

    private final List<TextExtraStruct> getTextExtra() {
        Aweme aweme = this.b;
        boolean z = false;
        if (aweme != null && aweme.isPureText()) {
            z = true;
        }
        if (z) {
            Aweme aweme2 = this.b;
            if (aweme2 == null) {
                return null;
            }
            return aweme2.getOriginTextExtra();
        }
        Aweme aweme3 = this.b;
        if (aweme3 == null) {
            return null;
        }
        return aweme3.getTextExtra();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sch.de.ui.car.SchoolFlowCardDescView", "com_ss_android_ugc_aweme_school_detail_ui_card_SchoolFlowCardDescView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SchoolFlowCardDescView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = "school_detail";
        this.f = "...";
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d45a2, this, true);
        this.a = (MaxLinesEllipsizeEndTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_desc);
    }

    public final void LIZ(Aweme aweme, C858850Xfs item, Function0 onSingleTap) {
        String desc;
        List<TextExtraStruct> textExtra;
        Integer numValueOf;
        int lineHeight;
        List<TextExtraStruct> textExtra2;
        String aid;
        ImageSpan imageSpan;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(onSingleTap, "onSingleTap");
        this.b = aweme;
        this.c = item;
        this.e = onSingleTap;
        if (aweme != null && !aweme.isHashTag()) {
            this.b.convertChallengeToHashTag();
        }
        Aweme aweme2 = this.b;
        if (aweme2 == null || (desc = aweme2.getDesc()) == null) {
            desc = "";
        }
        Aweme aweme3 = this.b;
        if (aweme3 != null) {
            textExtra = j.LIZ(aweme3);
        } else {
            textExtra = null;
        }
        C858850Xfs c858850Xfs = this.c;
        if (c858850Xfs != null) {
            numValueOf = Integer.valueOf(c858850Xfs.LIZIZ);
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 1) {
                MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView = this.a;
                if (maxLinesEllipsizeEndTextView != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.f);
                    sb.append(" 全文");
                    maxLinesEllipsizeEndTextView.setEndText(StringBuilderCache.release(sb));
                }
                MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView2 = this.a;
                if (maxLinesEllipsizeEndTextView2 != null) {
                    maxLinesEllipsizeEndTextView2.setMaxLines(4);
                }
            } else if (numValueOf.intValue() == 3) {
                MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView3 = this.a;
                if (maxLinesEllipsizeEndTextView3 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.f);
                    sb2.append(" 全文");
                    maxLinesEllipsizeEndTextView3.setEndText(StringBuilderCache.release(sb2));
                }
                MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView4 = this.a;
                if (maxLinesEllipsizeEndTextView4 != null) {
                    maxLinesEllipsizeEndTextView4.setMaxLines(6);
                }
                String desc2 = getDesc();
                if (desc2 != null) {
                    desc = desc2;
                }
                textExtra = getTextExtra();
            } else if (numValueOf.intValue() == 2) {
                MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView5 = this.a;
                if (maxLinesEllipsizeEndTextView5 != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(this.f);
                    sb3.append(" 完整图文");
                    maxLinesEllipsizeEndTextView5.setEndText(StringBuilderCache.release(sb3));
                }
                MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView6 = this.a;
                if (maxLinesEllipsizeEndTextView6 != null) {
                    maxLinesEllipsizeEndTextView6.setMaxLines(4);
                }
                MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView7 = this.a;
                if (maxLinesEllipsizeEndTextView7 != null) {
                    final Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082aea);
                    if (drawable != null) {
                        DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601f2));
                        imageSpan = new ImageSpan(drawable) { // from class: X.08b1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(drawable, 2);
                                Intrinsics.checkNotNullParameter(drawable, "drawable");
                            }

                            @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                            public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
                                Intrinsics.checkNotNullParameter(paint, "paint");
                                Rect bounds = getDrawable().getBounds();
                                Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
                                if (fontMetricsInt != null) {
                                    Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                                    Intrinsics.checkNotNullExpressionValue(fontMetricsInt2, "getFontMetricsInt(...)");
                                    int i3 = fontMetricsInt2.bottom - fontMetricsInt2.top;
                                    int i4 = (bounds.bottom - bounds.top) / 2;
                                    int i5 = i3 / 4;
                                    int i6 = i4 - i5;
                                    int i7 = -(i4 + i5);
                                    fontMetricsInt.ascent = i7;
                                    fontMetricsInt.top = i7;
                                    fontMetricsInt.bottom = i6;
                                    fontMetricsInt.descent = i6;
                                }
                                return bounds.right;
                            }

                            @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                            public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
                                Intrinsics.checkNotNullParameter(canvas, "canvas");
                                Intrinsics.checkNotNullParameter(paint, "paint");
                                Drawable drawable2 = getDrawable();
                                canvas.save();
                                Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
                                Intrinsics.checkNotNullExpressionValue(fontMetricsInt, "getFontMetricsInt(...)");
                                int i6 = i5 - drawable2.getBounds().bottom;
                                int i7 = ((ImageSpan) this).mVerticalAlignment;
                                if (i7 == 1) {
                                    i6 -= fontMetricsInt.descent;
                                } else if (i7 == 2) {
                                    i6 = ((((fontMetricsInt.descent + i4) + i4) + fontMetricsInt.ascent) / 2) - (drawable2.getBounds().bottom / 2);
                                }
                                canvas.translate(f, i6);
                                drawable2.draw(canvas);
                                canvas.restore();
                            }
                        };
                    } else {
                        imageSpan = null;
                    }
                    maxLinesEllipsizeEndTextView7.setEndImageSpan(imageSpan);
                }
            }
        }
        Context context = getContext();
        MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView8 = this.a;
        if (maxLinesEllipsizeEndTextView8 != null) {
            lineHeight = maxLinesEllipsizeEndTextView8.getLineHeight();
        } else {
            lineHeight = 0;
        }
        SpannableString spannableString = new SpannableString(EmojiViewHelper.convertToEmojiSpan(context, desc, lineHeight));
        if (!TextUtils.isEmpty(spannableString)) {
            MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView9 = this.a;
            if (maxLinesEllipsizeEndTextView9 != null) {
                maxLinesEllipsizeEndTextView9.setText(spannableString);
            }
            MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView10 = this.a;
            if (maxLinesEllipsizeEndTextView10 != null) {
                maxLinesEllipsizeEndTextView10.setVisibility(0);
            }
            MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView11 = this.a;
            if (maxLinesEllipsizeEndTextView11 != null) {
                maxLinesEllipsizeEndTextView11.setSpanSize(UnitUtils.sp2px(15.0d));
            }
            MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView12 = this.a;
            if (maxLinesEllipsizeEndTextView12 != null) {
                maxLinesEllipsizeEndTextView12.setOutSetSpanColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601f2));
            }
            if (this.b != null) {
                MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView13 = this.a;
                if (maxLinesEllipsizeEndTextView13 != null) {
                    maxLinesEllipsizeEndTextView13.setClickEndTextCallBack(new ALambdaS855S0100000_24(this, 691));
                }
                MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView14 = this.a;
                if (maxLinesEllipsizeEndTextView14 != null) {
                    ViewExtensionFunctionsKt.onDebounceClick(500L, maxLinesEllipsizeEndTextView14, new ALambdaS908S0100000_24(this, 604));
                }
                MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView15 = this.a;
                if (maxLinesEllipsizeEndTextView15 != null) {
                    maxLinesEllipsizeEndTextView15.setSpanClickListener(new CommentTextView.OnSpanClickListener() { // from class: X.0dil
                        /* JADX WARN: Removed duplicated region for block: B:47:0x0174  */
                        @Override // com.ss.android.ugc.aweme.view.CommentTextView.OnSpanClickListener
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onClick(android.view.View r21, com.ss.android.ugc.aweme.model.TextExtraStruct r22) {
                            /*
                                Method dump skipped, instructions count: 571
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1065360dil.onClick(android.view.View, com.ss.android.ugc.aweme.model.TextExtraStruct):void");
                        }
                    });
                }
            }
            MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView16 = this.a;
            if (maxLinesEllipsizeEndTextView16 != null) {
                maxLinesEllipsizeEndTextView16.setTextExtraList(textExtra, new CommonTextExtraFilter(true));
            }
            MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView17 = this.a;
            if (maxLinesEllipsizeEndTextView17 != null) {
                maxLinesEllipsizeEndTextView17.setMovementMethod(LinkMovementMethod.getInstance());
            }
            MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView18 = this.a;
            if (maxLinesEllipsizeEndTextView18 != null) {
                maxLinesEllipsizeEndTextView18.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.SDQuaternary));
            }
        } else {
            MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView19 = this.a;
            if (maxLinesEllipsizeEndTextView19 != null) {
                maxLinesEllipsizeEndTextView19.setText("");
            }
            MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView20 = this.a;
            if (maxLinesEllipsizeEndTextView20 != null) {
                maxLinesEllipsizeEndTextView20.setVisibility(8);
            }
        }
        if (aweme != null && (textExtra2 = aweme.getTextExtra()) != null && textExtra2.size() > 0) {
            for (TextExtraStruct textExtraStruct : textExtra2) {
                if (textExtraStruct.getType() == 1) {
                    Intrinsics.checkNotNull(textExtraStruct);
                    String hashTagName = textExtraStruct.getHashTagName();
                    if (hashTagName != null && hashTagName.length() != 0) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", "school_detail");
                        eventMapBuilderNewBuilder.appendParam("hashtag", textExtraStruct.getHashTagName());
                        eventMapBuilderNewBuilder.appendParam("tag_id", textExtraStruct.getCid());
                        if (aweme == null || (aid = aweme.getAid()) == null) {
                            aid = "";
                        }
                        eventMapBuilderNewBuilder.appendParam("group_id", aid);
                        SchoolService schoolService = SchoolService.INSTANCE;
                        C2025607pr c2025607pr = new C2025607pr();
                        c2025607pr.LIZ = "school_detail";
                        schoolService.LJ(null, new C2025707ps(c2025607pr), new ALambdaS941S0100000_4(eventMapBuilderNewBuilder, 83));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("challenge_title_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.school.detail.ui.card.SchoolFlowCardDescView", "com.ss.android.ugc.aweme.school.detail.ui.card.SchoolFlowCardDescView", "reportChallengeTitleShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/model/TextExtraStruct;)V", "0");
                    }
                }
            }
        }
    }
}
