package com.ss.android.ugc.aweme.poi.photodraweeview.indicator;

import X.C041T;
import X.C0XNL;
import X.C1002310c54;
import X.C1488660ojV;
import X.C16GR;
import X.C1909360zg3;
import X.C1914650zoa;
import X.C2226408h9;
import X.C790550Ut0;
import X.RunnableC207519162g;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.photodraweeview.IIndicatorView;
import com.bytedance.photodraweeview.OnPageSelectedListener;
import com.bytedance.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiDiggBuryCountView;
import com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcCellTagView;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.RateDiggHint;
import com.ss.android.ugc.aweme.poi.model.feed.PoiSimpleUserStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.poi.model.feed.RateTag;
import com.ss.android.ugc.aweme.poi.model.feed.UserInfo;
import com.ss.android.ugc.aweme.poi.photodraweeview.indicator.PoiUgcRateDecorateView;
import com.ss.android.ugc.aweme.poi.ugc.util.PoiUgcCommentMobHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.views.MentionTextView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class PoiUgcRateDecorateView extends ConstraintLayout implements IIndicatorView {
    public PoiDiggBuryCountView A;
    public ViewStub B;
    public FrameLayout C;
    public PoiUgcCellTagView D;
    public Boolean E;
    public Boolean F;
    public String G;
    public String H;
    public Drawable I;

    /* renamed from: J, reason: collision with root package name */
    public Drawable f11730J;
    public Drawable K;
    public Drawable L;
    public String M;
    public PoiUgcFeedItem a;
    public PoiDetail b;
    public C2226408h9 c;
    public Map<String, String> d;
    public int e;
    public int f;
    public int g;
    public Function3<? super Boolean, ? super PoiUgcFeedItem, ? super Integer, Unit> h;
    public boolean i;
    public C790550Ut0 j;
    public C1909360zg3 k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Function0<Unit> f11731m;
    public final Function0<Unit> n;
    public final Lazy o;
    public final View p;
    public DmtTextView q;
    public View r;
    public LinearLayout s;

    /* renamed from: t, reason: collision with root package name */
    public DmtTextView f11732t;
    public PoiUgcCellTagView u;
    public MentionTextView v;
    public LinearLayout w;
    public FrameLayout x;
    public PoiDiggBuryCountView y;
    public FrameLayout z;

    @Override // com.bytedance.photodraweeview.IIndicatorView
    public final void Bg(TransitionPagerAdapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionListener
    public final void onTransitionChanged(int i, float f) {
    }

    private final Drawable getDiggBuryBackground() {
        return DrawableDslKt.shapeDrawable(AFLambdaS359S0000000_7.get$arr$(345));
    }

    private final List<RateTag> getScorePrefixTags() {
        return (List) this.o.getValue();
    }

    public final void I1() {
        FrameLayout frameLayout;
        FrameLayout frameLayout2 = this.C;
        if (frameLayout2 != null && frameLayout2.getVisibility() == 0 && (frameLayout = this.C) != null) {
            frameLayout.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable getLikeFillIcon() {
        /*
            r4 = this;
            android.view.View r0 = r4.p
            if (r0 != 0) goto L7
            android.graphics.drawable.Drawable r0 = r4.I
            return r0
        L7:
            X.08h9 r0 = r4.c
            r3 = 0
            if (r0 == 0) goto L72
            X.1IWM r0 = r0.LIZLLL
            if (r0 == 0) goto L72
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.LIZLLL()
            if (r0 == 0) goto L72
            X.08h9 r0 = r4.c
            if (r0 == 0) goto L72
            X.1IWM r0 = r0.LIZLLL
            if (r0 == 0) goto L72
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.LJ()
            if (r0 == 0) goto L72
            com.bytedance.lighten.loader.SmartImageView r2 = new com.bytedance.lighten.loader.SmartImageView
            android.view.View r0 = r4.p
            if (r0 == 0) goto L70
            android.content.Context r0 = r0.getContext()
        L2e:
            r2.<init>(r0)
            boolean r0 = X.C1914650zoa.LIZIZ()
            if (r0 == 0) goto L61
            X.08h9 r0 = r4.c
            if (r0 == 0) goto L6e
            X.1IWM r0 = r0.LIZLLL
            if (r0 == 0) goto L6e
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.LIZLLL()
        L43:
            X.08hE r0 = X.C2227308hI.LIZ(r0)
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r0)
            android.view.View r0 = r4.p
            if (r0 == 0) goto L53
            android.content.Context r3 = r0.getContext()
        L53:
            r1.with(r3)
            r1.into(r2)
            r1.display()
            android.graphics.drawable.Drawable r0 = r2.getDrawable()
            return r0
        L61:
            X.08h9 r0 = r4.c
            if (r0 == 0) goto L6e
            X.1IWM r0 = r0.LIZLLL
            if (r0 == 0) goto L6e
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.LJ()
            goto L43
        L6e:
            r0 = r3
            goto L43
        L70:
            r0 = r3
            goto L2e
        L72:
            android.graphics.drawable.Drawable r0 = r4.I
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.photodraweeview.indicator.PoiUgcRateDecorateView.getLikeFillIcon():android.graphics.drawable.Drawable");
    }

    public final void D1() {
        String content;
        String str;
        Context context;
        float desiredWidth;
        String content2;
        float desiredWidth2;
        TextPaint paint;
        TextPaint paint2;
        PoiUgcFeedItem poiUgcFeedItem = this.a;
        if (poiUgcFeedItem != null && (content = poiUgcFeedItem.getContent()) != null && content.length() != 0) {
            MentionTextView mentionTextView = this.v;
            if (mentionTextView != null) {
                mentionTextView.setVisibility(0);
            }
            PoiUgcFeedItem poiUgcFeedItem2 = this.a;
            if (poiUgcFeedItem2 != null && this.F == null) {
                View view = this.p;
                if (view != null) {
                    context = view.getContext();
                } else {
                    context = null;
                }
                int screenWidth = UIUtils.getScreenWidth(context) - (DimensUtilKt.getDp(16) * 2);
                StaticLayout staticLayoutLIZ = C16GR.LIZ(screenWidth, this.v, poiUgcFeedItem2.getContent());
                if (staticLayoutLIZ != null) {
                    if (staticLayoutLIZ.getLineCount() > 2) {
                        Boolean bool = Boolean.TRUE;
                        this.F = bool;
                        this.E = bool;
                        MentionTextView mentionTextView2 = this.v;
                        String content3 = poiUgcFeedItem2.getContent();
                        MentionTextView mentionTextView3 = this.v;
                        if (mentionTextView3 != null && (paint2 = mentionTextView3.getPaint()) != null) {
                            desiredWidth = Layout.getDesiredWidth("... 全文 ", paint2);
                        } else {
                            desiredWidth = 0.0f;
                        }
                        this.G = C16GR.LIZIZ(mentionTextView2, staticLayoutLIZ, content3, screenWidth, desiredWidth, 2, "... 全文 ");
                        if (staticLayoutLIZ.getLineCount() >= 4) {
                            MentionTextView mentionTextView4 = this.v;
                            String content4 = poiUgcFeedItem2.getContent();
                            MentionTextView mentionTextView5 = this.v;
                            if (mentionTextView5 != null && (paint = mentionTextView5.getPaint()) != null) {
                                desiredWidth2 = Layout.getDesiredWidth("... 全文 ", paint);
                            } else {
                                desiredWidth2 = 0.0f;
                            }
                            content2 = C16GR.LIZIZ(mentionTextView4, staticLayoutLIZ, content4, screenWidth, desiredWidth2, 4, "... ");
                        } else {
                            content2 = poiUgcFeedItem2.getContent();
                        }
                        this.H = content2;
                    } else {
                        this.F = Boolean.FALSE;
                    }
                }
            }
            Boolean bool2 = this.F;
            Boolean bool3 = Boolean.FALSE;
            if (Intrinsics.areEqual(bool2, bool3)) {
                MentionTextView mentionTextView6 = this.v;
                if (mentionTextView6 != null) {
                    mentionTextView6.setText(poiUgcFeedItem.getContent());
                    return;
                }
                return;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Boolean bool4 = this.E;
            Boolean bool5 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool4, bool5)) {
                str = this.G;
            } else {
                str = this.H;
            }
            if (str == null) {
                str = "";
            }
            spannableStringBuilder.append((CharSequence) str);
            if (Intrinsics.areEqual(this.E, bool5)) {
                spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.16EM
                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        super.updateDrawState(ds);
                        ds.setUnderlineText(false);
                        ds.setFakeBoldText(true);
                        ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FACE15"));
                    }

                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        PoiUgcRateDecorateView poiUgcRateDecorateView = this.a;
                        poiUgcRateDecorateView.E = Boolean.FALSE;
                        poiUgcRateDecorateView.D1();
                        Map mutableMap = MapsKt__MapsKt.toMutableMap(this.a.d);
                        mutableMap.put("comment_pic_status", "pic");
                        C1002310c54.LIZJ("click_poi_comment_more_content", mutableMap);
                    }
                }, str.length() - 3, str.length(), 17);
            }
            if (Intrinsics.areEqual(this.E, bool3)) {
                spannableStringBuilder.append((CharSequence) " 收起 ");
                spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.16EN
                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        PoiUgcRateDecorateView poiUgcRateDecorateView = this.a;
                        poiUgcRateDecorateView.E = Boolean.TRUE;
                        poiUgcRateDecorateView.D1();
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        super.updateDrawState(ds);
                        ds.setUnderlineText(false);
                        ds.setFakeBoldText(true);
                        ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FACE15"));
                    }
                }, str.length(), spannableStringBuilder.length(), 17);
            }
            MentionTextView mentionTextView7 = this.v;
            if (mentionTextView7 != null) {
                mentionTextView7.setMovementMethod(LinkMovementMethod.getInstance());
            }
            MentionTextView mentionTextView8 = this.v;
            if (mentionTextView8 == null) {
                return;
            }
            mentionTextView8.setText(spannableStringBuilder);
        }
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageSelected(int i) {
        OnPageSelectedListener.DefaultImpls.onPageSelected(this, i);
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageUnselected(int i) {
        OnPageSelectedListener.DefaultImpls.onPageUnselected(this, i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PoiUgcRateDecorateView(Context context) {
        this(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionListener
    public final void onTransitionBegin(int i) {
        C790550Ut0 c790550Ut0;
        if (i != 0 && i != 2 && i != 3) {
            return;
        }
        setVisibility(8);
        if (i != 0 || (c790550Ut0 = this.j) == null) {
            return;
        }
        c790550Ut0.LIZ("animation_start");
    }

    @Override // com.bytedance.photodraweeview.IIndicatorView
    public final void Ey(TransitionPagerAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        View view = this.p;
        if (view != null) {
            view.setVisibility(8);
        }
        FrameLayout frameLayout = this.C;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        TimonTransmit.android_view_View_removeCallbacks(this, new RunnableC207519162g(this.f11731m));
        TimonTransmit.android_view_View_removeCallbacks(this, new RunnableC207519162g(this.n));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho1.ind1.PoiUgcRateDecorateView", "com_ss_android_ugc_aweme_poi_photodraweeview_indicator_PoiUgcRateDecorateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionListener
    public final void onTransitionEnd(int i) {
        if (i != 0 && i != 1) {
            return;
        }
        setVisibility(0);
        if (i != 0) {
            return;
        }
        C790550Ut0 c790550Ut0 = this.j;
        if (c790550Ut0 != null) {
            c790550Ut0.LIZ("animation_end");
        }
        C790550Ut0 c790550Ut02 = this.j;
        if (c790550Ut02 != null) {
            c790550Ut02.LIZIZ();
        }
        View view = this.p;
        if (view == null) {
            return;
        }
        view.setVisibility(0);
    }

    public final void L1(String str) {
        Long itemId;
        String str2;
        String uid;
        int iIntValue;
        PoiSimpleUserStruct basicInfo;
        Map mutableMap = MapsKt__MapsKt.toMutableMap(this.d);
        mutableMap.put("disappear_type", str);
        PoiUgcFeedItem poiUgcFeedItem = PoiUgcCommentMobHelper.LIZIZ;
        if (poiUgcFeedItem != null) {
            PoiUgcFeedItem poiUgcFeedItem2 = this.a;
            if (poiUgcFeedItem2 != null) {
                itemId = poiUgcFeedItem2.getItemId();
            } else {
                itemId = null;
            }
            if (Intrinsics.areEqual(itemId, poiUgcFeedItem.getItemId())) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            mutableMap.put("is_hint_rate", str2);
            mutableMap.put("hint_rate_id", String.valueOf(poiUgcFeedItem.getItemId()));
            UserInfo userInfo = poiUgcFeedItem.getUserInfo();
            String str3 = "";
            if (userInfo == null || (basicInfo = userInfo.getBasicInfo()) == null || (uid = basicInfo.getUid()) == null) {
                uid = "";
            }
            mutableMap.put("hint_rate_author_id", uid);
            Integer orderIndex = poiUgcFeedItem.getOrderIndex();
            if (orderIndex != null) {
                iIntValue = orderIndex.intValue();
            } else {
                iIntValue = 0;
            }
            mutableMap.put("hint_rate_order", String.valueOf(iIntValue + 1));
            mutableMap.put("comment_pic_status", "pic");
            if (C041T.LIZ(PoiUgcCommentMobHelper.LIZJ)) {
                String str4 = PoiUgcCommentMobHelper.LIZJ;
                if (str4 != null) {
                    str3 = str4;
                }
                mutableMap.put("hint_comment_status", str3);
            }
        }
        C1002310c54.LIZJ("close_poi_comment_click_hint", mutableMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H1(com.ss.android.ugc.aweme.poi.ugc.model.OperationType r13) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.photodraweeview.indicator.PoiUgcRateDecorateView.H1(com.ss.android.ugc.aweme.poi.ugc.model.OperationType):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PoiUgcRateDecorateView(Context context, int i) {
        this(context, (Object) null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void P1(View view, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = i;
        }
    }

    @Override // com.bytedance.photodraweeview.IIndicatorView
    public final void Gp(int i, TransitionPagerAdapter<?> adapter) {
        PoiDetail poiDetail;
        RateDiggHint rateDiggHint;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        PoiUgcFeedItem poiUgcFeedItem = this.a;
        if (poiUgcFeedItem != null && !poiUgcFeedItem.getCanDelete() && (poiDetail = this.b) != null && (rateDiggHint = poiDetail.getRateDiggHint()) != null && Intrinsics.areEqual(rateDiggHint.getShowDiggHint(), Boolean.TRUE) && !C1488660ojV.LIZIZ()) {
            TimonTransmit.android_view_View_postDelayed(this, new RunnableC207519162g(this.f11731m), PageSessionHandleDelay.DEFAULT);
        }
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageSelected(int i, boolean z) {
        DmtTextView dmtTextView = this.q;
        if (dmtTextView != null) {
            String str = String.format("%d/%d", Arrays.copyOf(new Object[]{Integer.valueOf(i + 1), Integer.valueOf(this.g)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            dmtTextView.setText(str);
        }
        if (z) {
            C1002310c54.LIZJ("slide_poi_comment_pic", this.d);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiUgcRateDecorateView(Context context, Object obj) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new LinkedHashMap();
        this.i = true;
        this.f11731m = new ALambdaS873S0100000_42(this, 476);
        this.n = new ALambdaS873S0100000_42(this, 475);
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(451));
        this.M = "icon_like_sel.json";
        this.p = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d296e, this);
    }

    public final void E1(PoiUgcFeedItem feedItem, PoiDetail poiDetail, C2226408h9 c2226408h9, Map mobParams, int i, int i2, int i3, Function3 function3, boolean z, C790550Ut0 perfMonitor, C1909360zg3 c1909360zg3) {
        boolean z2;
        boolean z3;
        boolean z4;
        List<RateTag> scoreTags;
        String nickName;
        PoiSimpleUserStruct basicInfo;
        Resources resources;
        LinearLayout linearLayout;
        FrameLayout frameLayout;
        PoiDiggBuryCountView poiDiggBuryCountView;
        FrameLayout frameLayout2;
        PoiDiggBuryCountView poiDiggBuryCountView2;
        int i4;
        FrameLayout frameLayout3;
        FrameLayout frameLayout4;
        Intrinsics.checkNotNullParameter(feedItem, "feedItem");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(perfMonitor, "perfMonitor");
        this.a = feedItem;
        this.b = poiDetail;
        this.c = c2226408h9;
        this.d = mobParams;
        this.e = i;
        this.f = i2;
        this.g = i3;
        this.h = function3;
        this.i = z;
        this.j = perfMonitor;
        this.k = c1909360zg3;
        View view = this.p;
        if (view != null) {
            this.q = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sgd);
            this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xz__res_0x7f0a9c9d);
            this.s = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.container);
            View viewInflate = LayoutInflater.from(view.getContext()).inflate(R.layout.__res_0x7f0d296f, (ViewGroup) null);
            if (viewInflate instanceof LinearLayout) {
                linearLayout = (LinearLayout) viewInflate;
            } else {
                linearLayout = null;
            }
            this.w = linearLayout;
            LinearLayout linearLayout2 = this.s;
            if (linearLayout2 != null) {
                linearLayout2.addView(linearLayout);
            }
            LinearLayout linearLayout3 = this.w;
            if (linearLayout3 != null) {
                frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout3, R.id.f6f);
            } else {
                frameLayout = null;
            }
            this.x = frameLayout;
            LinearLayout linearLayout4 = this.w;
            if (linearLayout4 != null) {
                poiDiggBuryCountView = (PoiDiggBuryCountView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout4, R.id.f62);
            } else {
                poiDiggBuryCountView = null;
            }
            this.y = poiDiggBuryCountView;
            LinearLayout linearLayout5 = this.w;
            if (linearLayout5 != null) {
                frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout5, R.id.cs3);
            } else {
                frameLayout2 = null;
            }
            this.z = frameLayout2;
            LinearLayout linearLayout6 = this.w;
            if (linearLayout6 != null) {
                poiDiggBuryCountView2 = (PoiDiggBuryCountView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout6, R.id.cs8);
            } else {
                poiDiggBuryCountView2 = null;
            }
            this.A = poiDiggBuryCountView2;
            this.f11732t = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.osw);
            this.u = (PoiUgcCellTagView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u6z);
            this.v = (MentionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content);
            this.B = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ver);
            this.D = (PoiUgcCellTagView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wxy);
            DmtTextView dmtTextView = this.q;
            if (dmtTextView != null) {
                dmtTextView.setTextColor(-1);
                String str = String.format("%d/%d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f + 1), Integer.valueOf(this.g)}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                dmtTextView.setText(str);
                dmtTextView.setTextSize(12.0f);
                dmtTextView.setBackground(DrawableDslKt.shapeDrawable(AFLambdaS359S0000000_7.get$arr$(348)));
            }
            View view2 = this.r;
            if (view2 != null) {
                view2.setBackground(DrawableDslKt.shapeDrawable(AFLambdaS393S0000000_35.get$arr$(55)));
            }
            FrameLayout frameLayout5 = this.x;
            if (frameLayout5 != null) {
                frameLayout5.setBackground(getDiggBuryBackground());
            }
            if (C1914650zoa.LIZIZ() && (frameLayout4 = this.x) != null) {
                int dp = DimensUtilKt.getDp(10);
                frameLayout4.setPadding(frameLayout4.getPaddingLeft(), dp, frameLayout4.getPaddingRight(), dp);
                P1(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout4, R.id.trn), DimensUtilKt.getDp(Double.valueOf(-0.5d)));
                P1(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout4, R.id.trk), DimensUtilKt.getDp(Double.valueOf(-0.5d)));
                P1(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout4, R.id.trj), DimensUtilKt.getDp(Double.valueOf(-0.5d)));
            }
            PoiDiggBuryCountView poiDiggBuryCountView3 = this.y;
            if (poiDiggBuryCountView3 != null) {
                poiDiggBuryCountView3.setTextCountColor(-1);
                poiDiggBuryCountView3.setGravity(17);
                poiDiggBuryCountView3.setTextCountSize(14.0f);
                poiDiggBuryCountView3.setIconSize(DimensUtilKt.getDp(20));
            }
            FrameLayout frameLayout6 = this.z;
            if (frameLayout6 != null) {
                frameLayout6.setBackground(getDiggBuryBackground());
            }
            if (C1914650zoa.LIZIZ() && (frameLayout3 = this.z) != null) {
                int dp2 = DimensUtilKt.getDp(10);
                frameLayout3.setPadding(frameLayout3.getPaddingLeft(), dp2, frameLayout3.getPaddingRight(), dp2);
                P1(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout3, R.id.trn), DimensUtilKt.getDp(Double.valueOf(-0.5d)));
                P1(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout3, R.id.trk), DimensUtilKt.getDp(Double.valueOf(-0.5d)));
                P1(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout3, R.id.trj), DimensUtilKt.getDp(Double.valueOf(-0.5d)));
            }
            FrameLayout frameLayout7 = this.z;
            if (frameLayout7 != null) {
                if (this.i) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                frameLayout7.setVisibility(i4);
            }
            PoiDiggBuryCountView poiDiggBuryCountView4 = this.A;
            if (poiDiggBuryCountView4 != null) {
                poiDiggBuryCountView4.setTextCountColor(-1);
                poiDiggBuryCountView4.setGravity(17);
                poiDiggBuryCountView4.setTextCountSize(14.0f);
                poiDiggBuryCountView4.setIconSize(DimensUtilKt.getDp(20));
                if (!C1914650zoa.LIZIZ()) {
                    poiDiggBuryCountView4.setIconMarginTop(DimensUtilKt.getDp(Double.valueOf(1.5d)));
                }
            }
            LinearLayout linearLayout7 = this.s;
            if (linearLayout7 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout7, new View.OnClickListener() { // from class: X.04hd
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        ViewEventTracker.onViewClick(view3);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view3);
                        } else {
                            OperateMonitor.onClick(view3, ViewOnClickListenerC1210204hd.class.getName());
                            LIZ(this, view3);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1210204hd viewOnClickListenerC1210204hd, View view3) {
                        String simpleName;
                        viewOnClickListenerC1210204hd.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1210204hd.toString());
                                sb.append(',');
                                if (view3 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view3.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho1.ind1.PoiUgcRateDecorateView$initComponentView$7", "com_ss_android_ugc_aweme_poi_photodraweeview_indicator_PoiUgcRateDecorateView$initComponentView$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
        if (C1914650zoa.LIZIZ() && (resources = getContext().getResources()) != null) {
            this.I = ResourcesCompat.getDrawable(resources, R.drawable.__res_0x7f084d4a, null);
            this.f11730J = ResourcesCompat.getDrawable(resources, R.drawable.__res_0x7f084d4e, null);
            this.K = ResourcesCompat.getDrawable(resources, R.drawable.__res_0x7f084d41, null);
            this.L = ResourcesCompat.getDrawable(resources, R.drawable.__res_0x7f084d3d, null);
            this.M = "poi_ugc_comment_digg_v2.json";
        } else {
            this.I = ResourcesCompat.getDrawable(getContext().getResources(), R.drawable.__res_0x7f084de6, null);
            this.f11730J = ResourcesCompat.getDrawable(getContext().getResources(), R.drawable.__res_0x7f084de7, null);
            this.K = ResourcesCompat.getDrawable(getContext().getResources(), R.drawable.__res_0x7f084de5, null);
            this.L = ResourcesCompat.getDrawable(getContext().getResources(), R.drawable.__res_0x7f084de4, null);
        }
        PoiUgcFeedItem poiUgcFeedItem = this.a;
        if (poiUgcFeedItem != null) {
            C1909360zg3 c1909360zg32 = this.k;
            if (c1909360zg32 != null && c1909360zg32.LIZJ == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z5 = !z2;
            DmtTextView dmtTextView2 = this.f11732t;
            if (dmtTextView2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("@ ");
                UserInfo userInfo = poiUgcFeedItem.getUserInfo();
                if (userInfo != null && (basicInfo = userInfo.getBasicInfo()) != null) {
                    nickName = basicInfo.getNickName();
                } else {
                    nickName = null;
                }
                sb.append(nickName);
                dmtTextView2.setText(StringBuilderCache.release(sb));
            }
            PoiUgcCellTagView poiUgcCellTagView = this.u;
            if (poiUgcCellTagView != null) {
                ArrayList arrayList = new ArrayList();
                List<RateTag> contentTags = poiUgcFeedItem.getContentTags();
                if (contentTags == null) {
                    contentTags = CollectionsKt__CollectionsKt.emptyList();
                }
                arrayList.addAll(contentTags);
                if ((!arrayList.isEmpty()) && (((scoreTags = poiUgcFeedItem.getScoreTags()) == null || scoreTags.isEmpty()) && z5)) {
                    z4 = false;
                    arrayList.addAll(0, getScorePrefixTags());
                } else {
                    z4 = false;
                }
                poiUgcCellTagView.LIZLLL(arrayList, this.d, z4);
            }
            PoiUgcCellTagView poiUgcCellTagView2 = this.D;
            if (poiUgcCellTagView2 != null) {
                ArrayList arrayList2 = new ArrayList();
                List<RateTag> scoreTags2 = poiUgcFeedItem.getScoreTags();
                if (scoreTags2 == null) {
                    scoreTags2 = CollectionsKt__CollectionsKt.emptyList();
                }
                arrayList2.addAll(scoreTags2);
                if ((!arrayList2.isEmpty()) && z5) {
                    z3 = false;
                    arrayList2.addAll(0, getScorePrefixTags());
                } else {
                    z3 = false;
                }
                poiUgcCellTagView2.LIZLLL(arrayList2, this.d, z3);
            }
            D1();
            H1(null);
        }
        C1002310c54.LIZJ("show_comment_pic_like_or_dislike", mobParams);
    }
}
