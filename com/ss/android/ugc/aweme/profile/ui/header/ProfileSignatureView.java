package com.ss.android.ugc.aweme.profile.ui.header;

import X.C00EL;
import X.C0XNL;
import X.C10R8;
import X.C10R9;
import X.C10RA;
import X.C1210970hVc;
import X.C1366905Gm;
import X.C2180508Zk;
import Y.AComparatorS55S0000000_1;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.settings.ProfileClearMob;
import com.ss.android.ugc.aweme.profile.ui.header.ProfileSignatureView;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.ugc.aweme.HintBar;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS105S0110000_38;
import kotlin.jvm.internal.ALambdaS75S0110000_4;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class ProfileSignatureView extends DmtTextView {
    public static final int x;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public String e;
    public C10R9 f;
    public float g;
    public final Lazy h;
    public int i;
    public C10RA j;
    public SpannableStringBuilder k;
    public List<? extends TextExtraStruct> l;

    /* renamed from: m, reason: collision with root package name */
    public String f11916m;
    public HintBar n;
    public String o;
    public final String p;
    public final Lazy q;
    public boolean r;
    public C1366905Gm s;

    /* renamed from: t, reason: collision with root package name */
    public C1366905Gm f11917t;
    public boolean u;
    public final int v;
    public int w;

    public ProfileSignatureView() {
        throw null;
    }

    public final C1366905Gm getExpandSpan() {
        return this.f11917t;
    }

    public final int getFoldingToLine() {
        return this.w;
    }

    public final HintBar getHintBar() {
        return this.n;
    }

    public final C10RA getMOnSpanClickListener() {
        return this.j;
    }

    public final String getSignature() {
        return this.e;
    }

    public final C1366905Gm getTextSpan() {
        return this.s;
    }

    public final String getUid() {
        return this.o;
    }

    static {
        int i = C00EL.LIZ;
        x = C00EL.LIZ;
    }

    private final Keva getKeva() {
        return (Keva) this.q.getValue();
    }

    public final String getMMoreBtnText() {
        return (String) this.h.getValue();
    }

    public final void setHintBar(HintBar hintBar) {
        this.n = hintBar;
    }

    public final void setMOnSpanClickListener(C10RA c10ra) {
        this.j = c10ra;
    }

    public final void setMobShow(boolean z) {
        this.c = z;
    }

    public final void setRiskWarning(String str) {
        this.f11916m = str;
    }

    public final void setSignatureClickable(boolean z) {
        this.u = z;
    }

    public final void setUid(String str) {
        this.o = str;
    }

    public final void setExpandSpan(C1366905Gm c1366905Gm) {
        Intrinsics.checkNotNullParameter(c1366905Gm, "<set-?>");
        this.f11917t = c1366905Gm;
    }

    public final void setListener(C10R9 l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.f = l;
    }

    public final void setTextSpan(C1366905Gm c1366905Gm) {
        Intrinsics.checkNotNullParameter(c1366905Gm, "<set-?>");
        this.s = c1366905Gm;
    }

    public final void LJJIII(boolean z) {
        if (!this.c) {
            C10R9 c10r9 = this.f;
            if (c10r9 != null) {
                c10r9.LIZ(z);
            }
            this.c = true;
        }
    }

    public final void setFoldingToLine(int i) {
        if (i < 0) {
            this.w = this.v;
        } else {
            this.w = i;
        }
    }

    public final void setSignature(int i) {
        LJJIIJZLJL(getContext().getString(i), CollectionsKt__CollectionsKt.emptyList());
    }

    public final void setVisible(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        setVisibility(i);
    }

    public static Pair LJJIIJ(String str) {
        if (str == null) {
            return null;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 2) {
            return null;
        }
        return TuplesKt.to(listSplit$default.get(0), Long.valueOf(Long.parseLong((String) listSplit$default.get(1))));
    }

    public final boolean LJJI(Boolean bool) {
        if (this.n == null || bool == null) {
            return false;
        }
        if (!Intrinsics.areEqual(this.o, this.p) && !bool.booleanValue()) {
            return false;
        }
        String str = this.f11916m;
        if ((str != null && str.length() != 0) || x <= 0) {
            return false;
        }
        return true;
    }

    public final void LJJII(View view) {
        this.a = false;
        setMovementMethod(C1210970hVc.LIZIZ);
        setText(LJJ(this.e, false, true, Boolean.TRUE));
        List<? extends TextExtraStruct> list = this.l;
        if (list != null) {
            setTextExtraList(list);
        }
        this.b = true;
        C10R9 c10r9 = this.f;
        if (c10r9 != null) {
            c10r9.LIZIZ(view);
        }
    }

    public final void LJJIIZ(float f) {
        this.s = new C1366905Gm(f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary), new ALambdaS75S0110000_4(false, this, 12));
        this.f11917t = new C1366905Gm(f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060198), new ALambdaS105S0110000_38(false, this, 20));
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.he.ProfileSignatureView", "com_ss_android_ugc_aweme_profile_ui_header_ProfileSignatureView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final List<TextExtraStruct> LJJIFFI(int i) {
        ArrayList arrayList = new ArrayList();
        List<? extends TextExtraStruct> list = this.l;
        if (list != null) {
            for (TextExtraStruct textExtraStruct : list) {
                if (textExtraStruct.getStart() < i) {
                    if (textExtraStruct.getStart() < i && textExtraStruct.getEnd() >= i) {
                        TextExtraStruct textExtraStruct2 = new TextExtraStruct();
                        textExtraStruct2.setStart(textExtraStruct.getStart());
                        textExtraStruct2.setEnd(i);
                        textExtraStruct2.setHashTagName(textExtraStruct.getHashTagName());
                        textExtraStruct2.setUserId(textExtraStruct.getUserId());
                        textExtraStruct2.setSecUid(textExtraStruct.getSecUid());
                        textExtraStruct2.setType(textExtraStruct.getType());
                        textExtraStruct2.setCommerce(textExtraStruct.isCommerce());
                        arrayList.add(textExtraStruct2);
                    } else {
                        arrayList.add(textExtraStruct);
                    }
                }
            }
        }
        return arrayList;
    }

    public final void setTextExtraList(List<? extends TextExtraStruct> list) {
        SpannableStringBuilder spannableStringBuilder;
        int start;
        int end;
        if (list != null && !list.isEmpty()) {
            CharSequence text = getText();
            if (!(text instanceof SpannableStringBuilder) || (spannableStringBuilder = (SpannableStringBuilder) text) == null) {
                spannableStringBuilder = new SpannableStringBuilder(getText());
            }
            if (TextUtils.isEmpty(String.valueOf(this.k))) {
                return;
            }
            int length = spannableStringBuilder.length();
            for (final TextExtraStruct textExtraStruct : list) {
                if (textExtraStruct.getStart() <= textExtraStruct.getEnd() && textExtraStruct.getStart() <= length && textExtraStruct.getEnd() >= 0) {
                    if (textExtraStruct.getStart() < 0) {
                        start = 0;
                    } else {
                        start = textExtraStruct.getStart();
                    }
                    if (textExtraStruct.getEnd() > length) {
                        end = length;
                    } else {
                        end = textExtraStruct.getEnd();
                    }
                    if (end > start) {
                        if (textExtraStruct.getType() == 0) {
                            this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0601f2);
                        }
                        final C10RA c10ra = this.j;
                        final int i = this.i;
                        spannableStringBuilder.setSpan(new C10R8(this, c10ra, textExtraStruct, i) { // from class: X.10R7
                            public final C10RA a;
                            public final TextExtraStruct b;
                            public final int c;
                            public final /* synthetic */ ProfileSignatureView d;

                            @Override // android.text.style.ClickableSpan
                            public final void onClick(View widget) {
                                TextExtraStruct textExtraStruct2;
                                C10RA c10ra2;
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                if (!NoDoubleClickUtils.isDoubleClick(widget) && (textExtraStruct2 = this.b) != null && (c10ra2 = this.a) != null) {
                                    Intrinsics.checkNotNull(textExtraStruct2);
                                    c10ra2.onClick(widget, textExtraStruct2);
                                }
                            }

                            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                            public final void updateDrawState(TextPaint ds) {
                                Intrinsics.checkNotNullParameter(ds, "ds");
                                ds.setTextSize(this.d.getTextSize());
                                ds.setColor(this.c);
                            }

                            {
                                Intrinsics.checkNotNullParameter(textExtraStruct, "struct");
                                this.d = this;
                                this.a = c10ra;
                                this.b = textExtraStruct;
                                this.c = i;
                                this.getPaint().setColor(i);
                            }
                        }, start, end, 33);
                    }
                }
            }
            this.k = spannableStringBuilder;
            setText(spannableStringBuilder);
        }
    }

    public ProfileSignatureView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void LJJIIJZLJL(String str, List<? extends TextExtraStruct> textExtraStructList) {
        List<? extends TextExtraStruct> list;
        Intrinsics.checkNotNullParameter(textExtraStructList, "textExtraStructList");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
        if (!TextUtils.equals(str, this.e) || (list = this.l) == null || textExtraStructList.size() != list.size() || !Intrinsics.areEqual(CollectionsKt___CollectionsKt.sortedWith(textExtraStructList, new AComparatorS55S0000000_1(31)), CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS55S0000000_1(32)))) {
            this.b = false;
            this.d = false;
            this.e = str;
            this.l = textExtraStructList;
            setMovementMethod(C1210970hVc.LIZIZ);
            setText(LJJ(str, false, false, null));
            setTextExtraList(textExtraStructList);
            this.c = false;
            this.r = false;
        }
        if (!this.b) {
            final int i = this.w;
            if (i < 0) {
                this.a = false;
                LJJIII(false);
                return;
            } else {
                if (!this.d) {
                    ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                    if (viewTreeObserver == null) {
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.10R6
                        /* JADX WARN: Removed duplicated region for block: B:46:0x01cb  */
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onGlobalLayout() {
                            /*
                                Method dump skipped, instructions count: 568
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C10R6.onGlobalLayout():void");
                        }
                    });
                    return;
                }
                LJJIII(this.a);
                return;
            }
        }
        LJJIII(false);
    }

    public ProfileSignatureView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.g = -1.0f;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 638));
        this.p = AccountProxyService.userService().getCurUserId();
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(453));
        ProfileLargeFontModeUtil.LIZ.getClass();
        this.s = new C1366905Gm(ProfileLargeFontModeUtil.LJIILIIL(14), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary), new ALambdaS888S0100000_4(this, 654));
        this.f11917t = new C1366905Gm(ProfileLargeFontModeUtil.LJIILIIL(14), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060198), new ALambdaS922S0100000_38(this, 779));
        this.v = 4;
        this.w = 4;
        setHighlightColor(0);
    }

    public final SpannableStringBuilder LJIL(SpannableStringBuilder spannableStringBuilder, HintBar hintBar, Drawable drawable) {
        String[] strArr;
        Pair pairLJJIIJ;
        Object first;
        Object first2;
        Object first3;
        Drawable drawable2;
        if (hintBar != null && drawable != null && x > 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.add(5, 1);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            long timeInMillis = calendar.getTimeInMillis();
            Keva keva = getKeva();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("contact_risk_hint_uid_and_time_");
            sb.append(this.p);
            String[] stringArray = keva.getStringArray(StringBuilderCache.release(sb), new String[0]);
            Intrinsics.checkNotNull(stringArray);
            if (!Intrinsics.areEqual(this.o, this.p)) {
                int i = 0;
                for (String str : stringArray) {
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_"}, false, 0, 6, (Object) null);
                    if (listSplit$default.size() == 2 && !Intrinsics.areEqual(this.o, listSplit$default.get(0)) && timeInMillis - Long.parseLong((String) listSplit$default.get(1)) < 86400000) {
                        i++;
                    }
                }
                if (i >= x) {
                    return spannableStringBuilder;
                }
            }
            int length = spannableStringBuilder.length();
            if (length > 0) {
                spannableStringBuilder.append("\n");
            }
            int length2 = spannableStringBuilder.length();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(' ');
            sb2.append(hintBar.getText());
            spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb2));
            int length3 = spannableStringBuilder.length();
            DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060198));
            C2180508Zk c2180508Zk = new C2180508Zk(drawable, (int) UIUtils.dip2Px(getContext(), 4.0f));
            ProfileLargeFontModeUtil.LIZ.getClass();
            drawable.setBounds(0, 0, ProfileLargeFontModeUtil.LJIILIIL(16), ProfileLargeFontModeUtil.LJIILIIL(16));
            spannableStringBuilder.setSpan(c2180508Zk, length2, length2 + 1, 33);
            spannableStringBuilder.setSpan(new LeadingMarginSpan.Standard(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), length2, length3, 33);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060198)), length2, length3, 33);
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ProfileLargeFontModeUtil.LJIILIIL(13)), length2, length3, 33);
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.10R4
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                }

                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    String url;
                    String url2;
                    String remindType;
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    HintBar hintBar2 = this.a.getHintBar();
                    String text = null;
                    if (hintBar2 != null && (url = hintBar2.getUrl()) != null && url.length() != 0) {
                        Context context = this.a.getContext();
                        HintBar hintBar3 = this.a.getHintBar();
                        if (hintBar3 != null) {
                            url2 = hintBar3.getUrl();
                        } else {
                            url2 = null;
                        }
                        SmartRouter.buildRoute(context, url2).open();
                        String uid = this.a.getUid();
                        ProfileSignatureView profileSignatureView = this.a;
                        String str2 = profileSignatureView.p;
                        HintBar hintBar4 = profileSignatureView.getHintBar();
                        if (hintBar4 != null) {
                            remindType = hintBar4.getRemindType();
                        } else {
                            remindType = null;
                        }
                        HintBar hintBar5 = this.a.getHintBar();
                        if (hintBar5 != null) {
                            text = hintBar5.getText();
                        }
                        if (!((Boolean) ProfileClearMob.LIZ.getValue()).booleanValue()) {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("author_id", uid);
                            eventMapBuilderNewBuilder.appendParam("target_id", str2);
                            eventMapBuilderNewBuilder.appendParam("remind_type", remindType);
                            eventMapBuilderNewBuilder.appendParam("notice_text", text);
                            eventMapBuilderNewBuilder.appendParam("enter", "true");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_risk_remind_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.statistics.ProfileStatistics", "com.ss.android.ugc.aweme.profile.statistics.ProfileStatistics", "mobContactRiskHintClick$profile_release", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
                        }
                    }
                }
            }, length, spannableStringBuilder.length(), 33);
            String url = hintBar.getUrl();
            if (url != null && url.length() != 0 && (drawable2 = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082aea)) != null) {
                DrawableCompat.wrap(drawable2);
                DrawableCompat.setTint(drawable2.mutate(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060198));
                C2180508Zk c2180508Zk2 = new C2180508Zk(drawable2, 0);
                drawable2.setBounds(0, 0, ProfileLargeFontModeUtil.LJIILIIL(14), ProfileLargeFontModeUtil.LJIILIIL(14));
                spannableStringBuilder.append(" ");
                spannableStringBuilder.setSpan(c2180508Zk2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            }
            if (!Intrinsics.areEqual(this.o, this.p)) {
                LinkedList linkedList = new LinkedList();
                int length4 = stringArray.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length4) {
                        break;
                    }
                    Pair pairLJJIIJ2 = LJJIIJ(stringArray[i2]);
                    String str2 = this.o;
                    if (pairLJJIIJ2 != null) {
                        first3 = pairLJJIIJ2.getFirst();
                    } else {
                        first3 = null;
                    }
                    if (Intrinsics.areEqual(str2, first3)) {
                        if (pairLJJIIJ2 != null) {
                            first = pairLJJIIJ2.getFirst();
                        }
                    } else {
                        i2++;
                    }
                }
                first = null;
                for (String str3 : stringArray) {
                    Pair pairLJJIIJ3 = LJJIIJ(str3);
                    if (pairLJJIIJ3 != null) {
                        first2 = pairLJJIIJ3.getFirst();
                    } else {
                        first2 = null;
                    }
                    if (!Intrinsics.areEqual(first, first2)) {
                        if (linkedList.size() >= x) {
                            linkedList.pollLast();
                        }
                        linkedList.offerLast(str3);
                    }
                }
                if (linkedList.size() >= x) {
                    linkedList.pollLast();
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.o);
                sb3.append('_');
                sb3.append(System.currentTimeMillis());
                linkedList.offerFirst(StringBuilderCache.release(sb3));
                Keva keva2 = getKeva();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("contact_risk_hint_uid_and_time_");
                sb4.append(this.p);
                keva2.storeStringArray(StringBuilderCache.release(sb4), (String[]) linkedList.toArray(new String[0]));
            }
            if (!Intrinsics.areEqual(this.o, this.p)) {
                Map<String, ?> all = getKeva().getAll();
                Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
                for (Map.Entry<String, ?> entry : all.entrySet()) {
                    Object value = entry.getValue();
                    if (!(value instanceof String[]) || (strArr = (String[]) value) == null || strArr.length == 0 || (pairLJJIIJ = LJJIIJ(strArr[0])) == null || timeInMillis - ((Number) pairLJJIIJ.getSecond()).longValue() > 86400000) {
                        getKeva().erase(entry.getKey());
                    }
                }
            }
            if (!this.r) {
                this.r = true;
                C10R9 c10r9 = this.f;
                if (c10r9 != null) {
                    c10r9.LIZJ(hintBar);
                }
            }
        }
        return spannableStringBuilder;
    }

    public final SpannableStringBuilder LJJ(CharSequence charSequence, boolean z, boolean z2, Boolean bool) {
        SpannableStringBuilder spannableStringBuilder;
        if (charSequence == null) {
            return new SpannableStringBuilder("");
        }
        if (!(charSequence instanceof SpannableStringBuilder) || (spannableStringBuilder = (SpannableStringBuilder) charSequence) == null) {
            spannableStringBuilder = new SpannableStringBuilder(charSequence);
        }
        if (this.u) {
            if (!ArraysKt___ArraysKt.contains((C1366905Gm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C1366905Gm.class), this.s)) {
                spannableStringBuilder.setSpan(this.s, 0, charSequence.length(), 17);
            }
        }
        if (z) {
            if (!ArraysKt___ArraysKt.contains((C1366905Gm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C1366905Gm.class), this.f11917t)) {
                spannableStringBuilder.append((CharSequence) getMMoreBtnText());
                spannableStringBuilder.setSpan(this.f11917t, charSequence.length(), charSequence.length() + getMMoreBtnText().length(), 17);
            }
        }
        if (z2) {
            String str = this.f11916m;
            Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f08300d);
            if (str != null && str.length() != 0 && drawable != null) {
                int length = spannableStringBuilder.length();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("\n ");
                sb.append(str);
                spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
                int length2 = spannableStringBuilder.length();
                DrawableCompat.setTint(drawable, ResUtilKt.getColor(R.color.__res_0x7f060198));
                C2180508Zk c2180508Zk = new C2180508Zk(drawable, (int) UIUtils.dip2Px(getContext(), 4.0f));
                ProfileLargeFontModeUtil.LIZ.getClass();
                drawable.setBounds(0, 0, ProfileLargeFontModeUtil.LJIILIIL(16), ProfileLargeFontModeUtil.LJIILIIL(16));
                spannableStringBuilder.setSpan(c2180508Zk, length + 1, length + 2, 33);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(ResUtilKt.getColor(R.color.__res_0x7f060198)), length, length2, 33);
                spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ProfileLargeFontModeUtil.LJIILIIL(13)), length, length2, 33);
            }
        }
        if (LJJI(bool)) {
            LJIL(spannableStringBuilder, this.n, ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f08300d));
        }
        Object[] spans = spannableStringBuilder.getSpans(0, charSequence.length(), C10R8.class);
        Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
        for (Object obj : spans) {
            ((ClickableSpan) obj).updateDrawState(getPaint());
        }
        return spannableStringBuilder;
    }
}
