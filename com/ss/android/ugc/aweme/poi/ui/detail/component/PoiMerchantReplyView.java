package com.ss.android.ugc.aweme.poi.ui.detail.component;

import X.C08XZ;
import X.C0XNL;
import X.C16GR;
import X.C1909360zg3;
import X.C1HGI;
import X.C1IWM;
import X.C2226408h9;
import X.C2227308hI;
import X.InterfaceC2159008Rd;
import X.InterfaceC2159308Rg;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.poi.model.feed.RateCommonTag;
import com.ss.android.ugc.aweme.poi.model.feed.RateCommonTagType;
import com.ss.android.ugc.aweme.poi.model.feed.RateReplyStruct;
import com.ss.android.ugc.aweme.poi.model.feed.RateReplyUserInfo;
import com.ss.android.ugc.aweme.poi.model.feed.RateTag;
import com.ss.android.ugc.aweme.poi.model.feed.ReplyGroup;
import com.ss.android.ugc.aweme.poi.ugc.PoiUgcUiHelperKt;
import com.ss.android.ugc.aweme.views.MentionTextView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS22S0001000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiMerchantReplyView extends FrameLayout {
    public static final /* synthetic */ int y = 0;
    public final AttributeSet a;
    public LinearLayout b;
    public TextView c;
    public TextView d;
    public SmartAvatarImageView e;
    public DmtTextView f;
    public LinearLayout g;
    public MentionTextView h;
    public LinearLayout i;
    public DmtTextView j;
    public DmtTextView k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public SpannableStringBuilder f11763m;
    public SpannableStringBuilder n;
    public boolean o;
    public InterfaceC2159008Rd p;
    public InterfaceC2159308Rg q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f11764t;
    public int u;
    public boolean v;
    public C1909360zg3 w;
    public C08XZ x;

    public final AttributeSet getAttrs() {
        return this.a;
    }

    public final TextView getMerchantReplyText() {
        return this.c;
    }

    public final void LJ() {
        ViewGroup.LayoutParams layoutParams;
        float fMeasureText;
        int width;
        ViewGroup.LayoutParams layoutParams2;
        int height;
        TextPaint paint;
        ViewGroup.LayoutParams layoutParams3 = null;
        if (this.o) {
            TextView textView = this.c;
            if (textView != null) {
                textView.setText(this.f11763m);
            }
            SpannableStringBuilder spannableStringBuilder = this.f11763m;
            if (spannableStringBuilder != null) {
                StaticLayout staticLayoutLIZLLL = LIZLLL(spannableStringBuilder);
                int lineCount = staticLayoutLIZLLL.getLineCount() - 1;
                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(staticLayoutLIZLLL.getLineStart(lineCount), staticLayoutLIZLLL.getLineEnd(lineCount));
                Intrinsics.checkNotNullExpressionValue(charSequenceSubSequence, "subSequence(...)");
                TextView textView2 = this.c;
                if (textView2 != null && (paint = textView2.getPaint()) != null) {
                    fMeasureText = paint.measureText(charSequenceSubSequence, 0, charSequenceSubSequence.length());
                } else {
                    fMeasureText = 0.0f;
                }
                int i = this.l;
                TextView textView3 = this.d;
                if (textView3 != null) {
                    width = textView3.getWidth();
                } else {
                    width = 0;
                }
                if (i + width + fMeasureText > this.r) {
                    LinearLayout linearLayout = this.b;
                    if (linearLayout != null) {
                        layoutParams2 = linearLayout.getLayoutParams();
                    } else {
                        layoutParams2 = null;
                    }
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams2;
                    layoutParams4.setMargins(0, 0, 0, 0);
                    layoutParams4.gravity = 8388691;
                    LinearLayout linearLayout2 = this.b;
                    if (linearLayout2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams4);
                    }
                    TextView textView4 = this.c;
                    if (textView4 != null) {
                        layoutParams3 = textView4.getLayoutParams();
                    }
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                    LinearLayout linearLayout3 = this.b;
                    if (linearLayout3 != null) {
                        height = linearLayout3.getHeight();
                    } else {
                        height = 0;
                    }
                    marginLayoutParams.setMargins(0, 0, 0, height);
                    TextView textView5 = this.c;
                    if (textView5 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView5, marginLayoutParams);
                    }
                } else {
                    LinearLayout linearLayout4 = this.b;
                    if (linearLayout4 != null) {
                        layoutParams3 = linearLayout4.getLayoutParams();
                    }
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) layoutParams3;
                    layoutParams5.setMargins((int) (fMeasureText + this.l), 0, 0, 0);
                    layoutParams5.gravity = 8388691;
                    LinearLayout linearLayout5 = this.b;
                    if (linearLayout5 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout5, layoutParams5);
                    }
                }
            }
            TextView textView6 = this.d;
            if (textView6 != null) {
                textView6.setText(getContext().getResources().getString(R.string.__res_0x7f1169ac));
                return;
            }
            return;
        }
        TextView textView7 = this.c;
        if (textView7 != null) {
            textView7.setText(this.n);
        }
        TextView textView8 = this.c;
        if (textView8 != null) {
            layoutParams = textView8.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams2.setMargins(0, 0, 0, 0);
        TextView textView9 = this.c;
        if (textView9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView9, marginLayoutParams2);
        }
        LinearLayout linearLayout6 = this.b;
        if (linearLayout6 != null) {
            layoutParams3 = linearLayout6.getLayoutParams();
        }
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) layoutParams3;
        layoutParams6.setMargins(0, 0, 0, 0);
        layoutParams6.gravity = 8388693;
        LinearLayout linearLayout7 = this.b;
        if (linearLayout7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout7, layoutParams6);
        }
        TextView textView10 = this.d;
        if (textView10 == null) {
            return;
        }
        textView10.setText(getContext().getResources().getString(R.string.__res_0x7f116997));
    }

    public final void setOnExpandListener(InterfaceC2159008Rd listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.p = listener;
    }

    public final void setOnReplyEntryClickListener(InterfaceC2159308Rg listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.q = listener;
    }

    public final StaticLayout LIZLLL(SpannableStringBuilder spannableStringBuilder) {
        TextPaint textPaint;
        int length = spannableStringBuilder.length();
        TextView textView = this.c;
        if (textView == null || (textPaint = textView.getPaint()) == null) {
            textPaint = new TextPaint();
        }
        int breakStrategy = 0;
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(spannableStringBuilder, 0, length, textPaint, this.r);
        TextView textView2 = this.c;
        if (textView2 != null) {
            breakStrategy = textView2.getBreakStrategy();
        }
        StaticLayout staticLayoutBuild = builderObtain.setBreakStrategy(breakStrategy).build();
        Intrinsics.checkNotNull(staticLayoutBuild);
        return staticLayoutBuild;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.de.com3.PoiMerchantReplyView", "com_ss_android_ugc_aweme_poi_ui_detail_component_PoiMerchantReplyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiMerchantReplyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = attributeSet;
        this.l = DimensUtilKt.getDp(5);
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06024c);
        this.f11764t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06024c);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060237);
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060227);
    }

    public final SpannableStringBuilder LIZIZ(String str, String str2) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        spannableStringBuilder.setSpan(new StyleSpan(1), 0, str.length(), 17);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(this.s), 0, str.length(), 17);
        spannableStringBuilder.append((CharSequence) str2);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f11764t), str.length(), spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public final void LIZJ(C1909360zg3 c1909360zg3, C08XZ c08xz) {
        if (this.v) {
            return;
        }
        this.w = c1909360zg3;
        this.x = c08xz;
        this.v = true;
        if (c08xz != null && c08xz.LIZIZ == 1) {
            if (c1909360zg3 != null && c1909360zg3.LIZ()) {
                LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d289b, this);
            } else {
                LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d289c, this);
            }
            this.e = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nsj);
            this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.user_name);
            this.g = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zz5);
            this.h = (MentionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v1r);
            this.i = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v18);
            this.j = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v19);
            this.k = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.h2x);
            return;
        }
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2892, this);
        setPadding(DimensUtilKt.getDp(8), DimensUtilKt.getDp(8), DimensUtilKt.getDp(8), DimensUtilKt.getDp(8));
        this.b = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.h1__res_0x7f0a37b7);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qr3);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.h1__res_0x7f0a37b9);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(this.a, new int[]{R.attr.__res_0x7f040174, R.attr.__res_0x7f040428, R.attr.__res_0x7f040461, R.attr.__res_0x7f0405a3, R.attr.__res_0x7f040a0b});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        typedArrayObtainStyledAttributes.getInt(2, 2);
        this.s = typedArrayObtainStyledAttributes.getColor(4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06024c));
        this.f11764t = typedArrayObtainStyledAttributes.getColor(1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06024c));
        int color = typedArrayObtainStyledAttributes.getColor(3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060237));
        TextView textView = this.d;
        if (textView != null) {
            textView.setTextColor(color);
        }
        this.u = typedArrayObtainStyledAttributes.getColor(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060227));
        setBackground(DrawableDslKt.shapeDrawable(new ALambdaS891S0100000_7(this, 545)));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void LIZ(C2226408h9 c2226408h9, Boolean bool, String prefixText, String truncatedText, String text, boolean z, PoiUgcFeedItem poiUgcFeedItem) {
        boolean z2;
        String strLIZIZ;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        C1IWM c1iwm;
        C1IWM c1iwm2;
        int width;
        int screenWidth;
        int dp;
        List<RateReplyStruct> replyList;
        RateReplyStruct rateReplyStruct;
        UrlModel avatar;
        String strLIZIZ2;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
        C1IWM c1iwm3;
        C1IWM c1iwm4;
        String text2;
        ViewGroup.LayoutParams layoutParams;
        boolean z3;
        int screenWidth2;
        int dp2;
        boolean z4;
        float desiredWidth;
        TextPaint paint;
        String string;
        Long replyCntNum;
        List<RateTag> userTags;
        Long replyCntNum2;
        String nickName;
        Intrinsics.checkNotNullParameter(prefixText, "prefixText");
        Intrinsics.checkNotNullParameter(truncatedText, "truncatedText");
        Intrinsics.checkNotNullParameter(text, "text");
        C08XZ c08xz = this.x;
        boolean z5 = true;
        if (c08xz != null && c08xz.LIZIZ == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        String strLIZIZ3 = null;
        if (z2) {
            ReplyGroup replyGroup = poiUgcFeedItem.getReplyGroup();
            if (replyGroup != null && (replyList = replyGroup.getReplyList()) != null && (rateReplyStruct = (RateReplyStruct) CollectionsKt___CollectionsKt.getOrNull(replyList, 0)) != null) {
                setVisibility(0);
                RateReplyUserInfo replierUserInfo = rateReplyStruct.getReplierUserInfo();
                if (replierUserInfo != null) {
                    avatar = replierUserInfo.getAvatar();
                } else {
                    avatar = null;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatar));
                lightenImageRequestBuilderLoad.with(getContext());
                lightenImageRequestBuilderLoad.callerId("poi_ugc_reply_avatar");
                lightenImageRequestBuilderLoad.into(this.e);
                lightenImageRequestBuilderLoad.display();
                DmtTextView dmtTextView = this.f;
                if (dmtTextView != null) {
                    RateReplyUserInfo replierUserInfo2 = rateReplyStruct.getReplierUserInfo();
                    if (replierUserInfo2 != null) {
                        nickName = replierUserInfo2.getNickName();
                    } else {
                        nickName = null;
                    }
                    dmtTextView.setText(nickName);
                }
                ReplyGroup replyGroup2 = poiUgcFeedItem.getReplyGroup();
                long jLongValue = 0;
                if (replyGroup2 != null && (replyCntNum2 = replyGroup2.getReplyCntNum()) != null && replyCntNum2.longValue() > 1) {
                    LinearLayout linearLayout = this.i;
                    if (linearLayout != null) {
                        linearLayout.setVisibility(0);
                    }
                } else {
                    LinearLayout linearLayout2 = this.i;
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(8);
                    }
                }
                LinearLayout linearLayout3 = this.g;
                if (linearLayout3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout3);
                }
                RateReplyUserInfo replierUserInfo3 = rateReplyStruct.getReplierUserInfo();
                if (replierUserInfo3 != null && (userTags = replierUserInfo3.getUserTags()) != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(userTags, 10));
                    Iterator<T> it = userTags.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((RateTag) it.next()).getCellMode());
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        RateCommonTag rateCommonTag = (RateCommonTag) it2.next();
                        if (rateCommonTag != null) {
                            if (rateCommonTag.getContentType() == RateCommonTagType.IMAGE.getValue()) {
                                LinearLayout linearLayout4 = this.g;
                                if (linearLayout4 != null) {
                                    Context context = getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    linearLayout4.addView(PoiUgcUiHelperKt.LIZ(context, rateCommonTag, new LinkedHashMap()));
                                }
                            } else {
                                LinearLayout linearLayout5 = this.g;
                                if (linearLayout5 != null) {
                                    Context context2 = getContext();
                                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                    linearLayout5.addView(PoiUgcUiHelperKt.LIZJ(context2, rateCommonTag, new LinkedHashMap(), false));
                                }
                            }
                        }
                    }
                }
                SmartAvatarImageView smartAvatarImageView = this.e;
                if (smartAvatarImageView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartAvatarImageView, new ACListenerS42S0100000_4(rateReplyStruct, 474));
                }
                DmtTextView dmtTextView2 = this.f;
                if (dmtTextView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS42S0100000_4(rateReplyStruct, 475));
                }
                DmtTextView dmtTextView3 = this.j;
                if (dmtTextView3 != null) {
                    Context context3 = getContext();
                    if (context3 != null) {
                        Object[] objArr = new Object[1];
                        ReplyGroup replyGroup3 = poiUgcFeedItem.getReplyGroup();
                        if (replyGroup3 != null && (replyCntNum = replyGroup3.getReplyCntNum()) != null) {
                            jLongValue = replyCntNum.longValue();
                        }
                        objArr[0] = C1HGI.LIZIZ(jLongValue);
                        string = context3.getString(R.string.__res_0x7f11699c, objArr);
                    } else {
                        string = null;
                    }
                    dmtTextView3.setText(string);
                }
                EmojiViewHelper.checkEmoji(this.h);
                String str = "";
                if (rateReplyStruct.isLongReply() == null) {
                    C1909360zg3 c1909360zg3 = this.w;
                    if (c1909360zg3 != null && c1909360zg3.LIZ()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        screenWidth2 = UIUtils.getScreenWidth(getContext()) - DimensUtilKt.getDp(16);
                        dp2 = DimensUtilKt.getDp(82);
                    } else {
                        screenWidth2 = UIUtils.getScreenWidth(getContext());
                        dp2 = DimensUtilKt.getDp(28) * 2;
                    }
                    int i = screenWidth2 - dp2;
                    MentionTextView mentionTextView = this.h;
                    String text3 = rateReplyStruct.getText();
                    if (text3 == null) {
                        text3 = "";
                    }
                    StaticLayout staticLayoutLIZ = C16GR.LIZ(i, mentionTextView, new SpannableStringBuilder(text3));
                    if (staticLayoutLIZ != null && staticLayoutLIZ.getLineCount() > 3) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    rateReplyStruct.setLongReply(Boolean.valueOf(z4));
                    if (z4) {
                        MentionTextView mentionTextView2 = this.h;
                        String text4 = rateReplyStruct.getText();
                        MentionTextView mentionTextView3 = this.h;
                        if (mentionTextView3 != null && (paint = mentionTextView3.getPaint()) != null) {
                            desiredWidth = Layout.getDesiredWidth("...", paint);
                        } else {
                            desiredWidth = 0.0f;
                        }
                        rateReplyStruct.setTruncatedText(C16GR.LIZIZ(mentionTextView2, staticLayoutLIZ, text4, i, desiredWidth + DimensUtilKt.getDp(28), 3, "..."));
                    }
                }
                Boolean boolIsLongReply = rateReplyStruct.isLongReply();
                Boolean bool2 = Boolean.TRUE;
                if (Intrinsics.areEqual(boolIsLongReply, bool2)) {
                    DmtTextView dmtTextView4 = this.k;
                    if (dmtTextView4 != null) {
                        layoutParams = dmtTextView4.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.setMargins(0, 0, 0, 0);
                    DmtTextView dmtTextView5 = this.k;
                    if (dmtTextView5 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView5, marginLayoutParams);
                    }
                    DmtTextView dmtTextView6 = this.k;
                    if (dmtTextView6 != null) {
                        dmtTextView6.setVisibility(0);
                    }
                } else {
                    DmtTextView dmtTextView7 = this.k;
                    if (dmtTextView7 != null) {
                        dmtTextView7.setVisibility(8);
                    }
                }
                MentionTextView mentionTextView4 = this.h;
                if (mentionTextView4 != null) {
                    if (Intrinsics.areEqual(rateReplyStruct.isLongReply(), bool2)) {
                        str = text2;
                        mentionTextView4.setText(str);
                    } else {
                        str = text2;
                        mentionTextView4.setText(str);
                    }
                }
                DmtTextView dmtTextView8 = this.k;
                if (dmtTextView8 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView8, new ACListenerS18S0200000_4(this, rateReplyStruct, 306));
                }
                LinearLayout linearLayout6 = this.i;
                if (linearLayout6 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout6, new ACListenerS18S0200000_4(this, poiUgcFeedItem, 307));
                }
                C1909360zg3 c1909360zg32 = this.w;
                if (c1909360zg32 != null && !c1909360zg32.LIZ()) {
                    if (c2226408h9 != null && (c1iwm4 = c2226408h9.LIZLLL) != null) {
                        strLIZIZ2 = c1iwm4.LIZIZ();
                    } else {
                        strLIZIZ2 = null;
                    }
                    if (!TextUtils.isEmpty(strLIZIZ2)) {
                        if (c2226408h9 != null && (c1iwm3 = c2226408h9.LIZLLL) != null) {
                            strLIZIZ3 = c1iwm3.LIZIZ();
                        }
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZIZ3);
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060227);
                    }
                    setBackground(DrawableDslKt.shapeDrawable(new ALambdaS22S0001000_7(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22, 6)));
                    return;
                }
                return;
            }
            setVisibility(8);
            return;
        }
        this.o = z;
        this.f11763m = LIZIZ(prefixText, text);
        this.n = LIZIZ(prefixText, truncatedText);
        EmojiViewHelper.checkEmoji(this.c);
        SpannableStringBuilder spannableStringBuilder = this.f11763m;
        if (spannableStringBuilder != null) {
            TextView textView = this.c;
            if (textView != null && textView.getWidth() == 0) {
                C1909360zg3 c1909360zg33 = this.w;
                if (c1909360zg33 == null || !c1909360zg33.LIZ()) {
                    z5 = false;
                }
                if (z5) {
                    screenWidth = UIUtils.getScreenWidth(getContext()) - DimensUtilKt.getDp(62);
                    dp = DimensUtilKt.getDp(24);
                } else {
                    screenWidth = UIUtils.getScreenWidth(getContext());
                    dp = DimensUtilKt.getDp(24) * 2;
                }
                width = screenWidth - dp;
            } else {
                TextView textView2 = this.c;
                if (textView2 != null) {
                    width = textView2.getWidth();
                } else {
                    width = 0;
                }
            }
            this.r = width;
            LIZLLL(spannableStringBuilder);
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                LinearLayout linearLayout7 = this.b;
                if (linearLayout7 != null) {
                    linearLayout7.setVisibility(0);
                }
                LinearLayout linearLayout8 = this.b;
                if (linearLayout8 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout8, new ACListenerS42S0100000_4(this, 473));
                }
                LJ();
            } else {
                TextView textView3 = this.c;
                if (textView3 != null) {
                    textView3.setText(this.f11763m);
                }
                LinearLayout linearLayout9 = this.b;
                if (linearLayout9 != null) {
                    linearLayout9.setVisibility(8);
                }
            }
        }
        if (c2226408h9 != null && (c1iwm2 = c2226408h9.LIZLLL) != null) {
            strLIZIZ = c1iwm2.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if (!TextUtils.isEmpty(strLIZIZ)) {
            if (c2226408h9 != null && (c1iwm = c2226408h9.LIZLLL) != null) {
                strLIZIZ3 = c1iwm.LIZIZ();
            }
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZIZ3);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060227);
        }
        setBackground(DrawableDslKt.shapeDrawable(new ALambdaS22S0001000_7(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, 7)));
    }
}
