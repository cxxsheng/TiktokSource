package com.ss.android.ugc.aweme.notification.general;

import X.AnonymousClass0471;
import X.C1210870hVS;
import X.C15A2;
import X.C1866710yZG;
import X.C1867610yai;
import X.C2047507tO;
import X.C205137158q;
import X.C205154159h;
import X.C319940CZh;
import X.ViewOnClickListenerC1227904kU;
import X.ViewOnClickListenerC1321740kOH;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.GeneralNoticeCompactStyleExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.notification.ab.GeneralNoticeFilterOptimizeSettings;
import com.ss.android.ugc.aweme.notification.ab.GeneralNoticeRedDotABTest;
import com.ss.android.ugc.aweme.notification.disturb.NoticeMuteSettingDialog;
import com.ss.android.ugc.aweme.notification.general.GeneralNotificationHolder;
import com.ss.android.ugc.aweme.notification.general.view.TouchLinkTextView;
import com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeContentUI;
import com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeContentApi;
import com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTypeListApi;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.MessageExtraStruct;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes37.dex */
public final class GeneralNotificationHolder extends C15A2 {
    public static final ViewOnClickListenerC1227904kU s = ViewOnClickListenerC1227904kU.a;

    /* renamed from: t, reason: collision with root package name */
    public static final Lazy<Float> f11452t = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(525));
    public static final int u = 2;
    public final Function1<C2047507tO, Unit> c;
    public final HashMap<String, MessageExtraStruct> d;
    public final Function2<Integer, View, Unit> e;
    public final String f;
    public final IGeneralNoticeContentApi g;
    public final IGeneralNoticeTypeListApi h;
    public String i;
    public BaseNotice j;
    public Integer k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public int f11453m;
    public boolean n;
    public boolean o;
    public String p;
    public final boolean q;
    public boolean r;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0781  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x079e  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x07bc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x07c5  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x07ca  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x07de  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0805  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0826  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x082e  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x09a9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0266  */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0kOH, android.view.View$OnClickListener] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k2(final com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r36, java.lang.Boolean r37, java.util.List r38, java.lang.String r39, int r40, int r41, final java.util.Set r42, int r43, int r44, final boolean r45, java.lang.String r46, int r47, int r48, com.ss.android.ugc.aweme.base.model.UrlModel r49, int r50, java.lang.String r51) {
        /*
            Method dump skipped, instructions count: 2732
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notification.general.GeneralNotificationHolder.k2(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice, java.lang.Boolean, java.util.List, java.lang.String, int, int, java.util.Set, int, int, boolean, java.lang.String, int, int, com.ss.android.ugc.aweme.base.model.UrlModel, int, java.lang.String):void");
    }

    public final void q2() {
        ViewGroup viewGroup;
        int i;
        View view = this.itemView;
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.dqy);
            boolean z = true;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() != 0 || 1 == 0 || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.pj9).getVisibility() != 8) {
                z = false;
            }
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i2);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof Space) {
                    if (z) {
                        i = 8;
                    } else {
                        i = 0;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(i);
                }
            }
        }
    }

    public final void i2() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams;
        View view = this.itemView;
        if (view != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vha);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(UnitUtils.dp2px(12.0d));
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.BGCard));
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(gradientDrawable);
            }
            AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
            if (appCompatTextView != null) {
                appCompatTextView.setTextSize(u, 17.0f);
                appCompatTextView.setMaxLines(2);
            }
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yep);
            if (appCompatTextView2 != null) {
                appCompatTextView2.setTextSize(u, 12.0f);
                ViewExtensionKt.setMargin(appCompatTextView2, -1, -1, -1, UnitUtils.dp2px(16.0d));
            }
            AppCompatTextView appCompatTextView3 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_content);
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTextSize(u, 14.0f);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yqn);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams() != null) {
                ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
                layoutParams2.height = UnitUtils.dp2px(16.0d);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, layoutParams2);
            }
            AppCompatTextView appCompatTextView4 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xws);
            if (appCompatTextView4 != null) {
                appCompatTextView4.setTextSize(u, 15.0f);
            }
            AppCompatTextView appCompatTextView5 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.highlight_notice_label);
            if (appCompatTextView5 != null) {
                appCompatTextView5.setTextSize(u, 12.0f);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mf9);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                float fFloatValue = f11452t.getValue().floatValue();
                if (!this.r && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getVisibility() == 0 && fFloatValue != 1.0f && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams()) != null) {
                    layoutParams.width = (int) (layoutParams.width * fFloatValue);
                    layoutParams.height = (int) (layoutParams.height * fFloatValue);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, layoutParams);
                }
            }
            AppCompatTextView appCompatTextView6 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sgi);
            if (appCompatTextView6 != null) {
                appCompatTextView6.setTextSize(u, 15.0f);
            }
            AppCompatTextView appCompatTextView7 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sgk);
            if (appCompatTextView7 != null) {
                appCompatTextView7.setTextSize(1, 32.0f);
            }
            if (f11452t.getValue().floatValue() > 1.0f && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j7v)) != null) {
                ViewExtensionKt.setMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, -1, UnitUtils.dp2px(4.0d), -1, -1);
            }
        }
    }

    public static void h2(ViewGroup group, Function1 action) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(action, "action");
        int childCount = group.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(group, i);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) {
                h2((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, action);
            } else {
                action.invoke(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
        }
    }

    public final AnonymousClass0471 r2(float f, Context context) {
        int i;
        AnonymousClass0471 anonymousClass0471 = new AnonymousClass0471(context);
        if (this.q) {
            i = R.color.__res_0x7f060187;
        } else {
            i = R.color.__res_0x7f060198;
        }
        anonymousClass0471.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(anonymousClass0471.getResources(), i));
        anonymousClass0471.setTextSize(u, f);
        anonymousClass0471.setEllipsize(TextUtils.TruncateAt.END);
        anonymousClass0471.setMaxLines(1);
        return anonymousClass0471;
    }

    public final Map<String, String> p2(C205137158q c205137158q, int i) {
        String strLJIILLIIL;
        boolean z;
        C319940CZh c319940CZh;
        String strLJIIIZ;
        String strLIZ;
        String string;
        int i2;
        String strLJIIIZ2;
        C205137158q generalNoticeStruct;
        String str = this.i;
        BaseNotice baseNotice = this.j;
        String strLJIJ = null;
        if (baseNotice != null && (generalNoticeStruct = baseNotice.getGeneralNoticeStruct()) != null) {
            strLJIILLIIL = generalNoticeStruct.LJIILLIIL();
        } else {
            strLJIILLIIL = null;
        }
        boolean z2 = true;
        if (strLJIILLIIL != null && StringExtKt.isNotNullOrEmpty(strLJIILLIIL)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            strLJIILLIIL = str;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        BaseNotice baseNotice2 = this.j;
        if (baseNotice2 != null) {
            C205137158q generalNoticeStruct2 = baseNotice2.getGeneralNoticeStruct();
            if (generalNoticeStruct2 != null && (strLJIIIZ2 = generalNoticeStruct2.LJIIIZ()) != null) {
                try {
                    c319940CZh = (C319940CZh) new Gson().fromJson(strLJIIIZ2, C319940CZh.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.gen.gen5", "cloff2busmecel", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } else {
                c319940CZh = null;
            }
            String nid = baseNotice2.getNid();
            String strLJI = "";
            if (nid == null) {
                nid = "";
            }
            boolean z3 = baseNotice2.hasRead;
            C205137158q generalNoticeStruct3 = baseNotice2.getGeneralNoticeStruct();
            if (generalNoticeStruct3 != null) {
                strLJIIIZ = generalNoticeStruct3.LJIIIZ();
            } else {
                strLJIIIZ = null;
            }
            if (c319940CZh != null) {
                strLIZ = c319940CZh.LIZ();
            } else {
                strLIZ = null;
            }
            String strLJIILIIL = c205137158q.LJIILIIL();
            String strValueOf = String.valueOf(baseNotice2.getType());
            C205137158q generalNoticeStruct4 = baseNotice2.getGeneralNoticeStruct();
            if (generalNoticeStruct4 != null) {
                strLJIJ = generalNoticeStruct4.LJIJ();
            }
            String str2 = this.p;
            Integer num = this.k;
            if (num == null || (string = num.toString()) == null) {
                string = "";
            }
            Integer numValueOf = Integer.valueOf(i);
            boolean z4 = this.o;
            boolean z5 = this.n;
            if (z4) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            if (z5) {
                i2 |= 1;
            }
            String str3 = this.f;
            if (GeneralNoticeFilterOptimizeSettings.LIZ()) {
                strLJI = C1867610yai.LJI(baseNotice2);
            }
            if (!GeneralNoticeRedDotABTest.LIZ() || baseNotice2.hasRead) {
                z2 = false;
            }
            return C1867610yai.LIZIZ(strLJIILLIIL, nid, z3, strLJIIIZ, strLIZ, strLJIILIIL, strValueOf, strLJIJ, str2, string, numValueOf, i2, str3, strLJI, Boolean.valueOf(z2));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x028e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m2(X.C205137158q r25, X.ViewOnClickListenerC1321740kOH r26) {
        /*
            Method dump skipped, instructions count: 1006
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notification.general.GeneralNotificationHolder.m2(X.158q, X.0kOH):void");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, X.0Wnw] */
    public final void s2(final DmtTextView dmtTextView, final String str, final int i, final ViewOnClickListenerC1321740kOH viewOnClickListenerC1321740kOH) {
        dmtTextView.setClickable(false);
        dmtTextView.getLayoutParams().height = -2;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new ViewTreeObserver.OnPreDrawListener() { // from class: X.0Wnw
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                CharSequence charSequenceSubSequence;
                int i2;
                final GeneralNotificationHolder generalNotificationHolder = this.a;
                final DmtTextView dmtTextView2 = dmtTextView;
                ViewTreeObserver.OnPreDrawListener onPreDrawListener = objectRef.element;
                final String str2 = str;
                int i3 = i;
                View.OnClickListener onClickListener = viewOnClickListenerC1321740kOH;
                generalNotificationHolder.getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(dmtTextView2.getViewTreeObserver(), onPreDrawListener);
                int lineCount = dmtTextView2.getLineCount();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("content origin:");
                sb.append(str2);
                sb.append("，descLineCount：");
                sb.append(lineCount);
                IMLog.i("GeneralNotificationHolder", StringBuilderCache.release(sb));
                int i4 = 0;
                if (lineCount <= i3) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(generalNotificationHolder.itemView, R.id.tv_content), onClickListener);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(generalNotificationHolder.itemView, R.id.tv_content), null);
                    generalNotificationHolder.n = true;
                    Layout layout = dmtTextView2.getLayout();
                    if (layout != null) {
                        final int height = layout.getHeight();
                        int i5 = i3 - 1;
                        int lineEnd = layout.getLineEnd(i5);
                        if (str2 != null) {
                            charSequenceSubSequence = str2;
                        } else {
                            charSequenceSubSequence = "";
                        }
                        int width = dmtTextView2.getWidth();
                        int lineStart = layout.getLineStart(i5);
                        float f = width;
                        try {
                            float fMeasureText = f - dmtTextView2.getPaint().measureText(charSequenceSubSequence, lineStart, lineEnd);
                            float fMeasureText2 = dmtTextView2.getPaint().measureText("... 全文");
                            int i6 = 0;
                            while (fMeasureText < fMeasureText2) {
                                charSequenceSubSequence = charSequenceSubSequence.subSequence(i4, lineEnd - i6);
                                fMeasureText = f - dmtTextView2.getPaint().measureText(charSequenceSubSequence, lineStart, charSequenceSubSequence.length());
                                i6++;
                                i4 = 0;
                            }
                            if (i6 == 0) {
                                charSequenceSubSequence = charSequenceSubSequence.subSequence(i4, lineEnd - 1);
                            }
                            C1210870hVS c1210870hVS = new C1210870hVS();
                            dmtTextView2.setMovementMethod(c1210870hVS);
                            if (dmtTextView2 instanceof AnonymousClass0473) {
                                ((AnonymousClass0473) dmtTextView2).setLinkTouchMovementMethod(c1210870hVS);
                            }
                            SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder(charSequenceSubSequence).append((CharSequence) "... 全文");
                            spannableStringBuilderAppend.setSpan(new ClickableSpan() { // from class: X.15A0
                                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                                public final void updateDrawState(TextPaint ds) {
                                    String str3;
                                    Intrinsics.checkNotNullParameter(ds, "ds");
                                    if (!TiktokSkinHelper.isNightMode()) {
                                        str3 = "#80161823";
                                    } else {
                                        str3 = "#80FFFFFF";
                                    }
                                    ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str3));
                                    ds.setUnderlineText(false);
                                }

                                /* JADX WARN: Type inference failed for: r5v1, types: [X.0X5s, android.view.animation.Animation] */
                                @Override // android.text.style.ClickableSpan
                                public final void onClick(View widget) {
                                    String strLJIILLIIL;
                                    String strLJIIIZ;
                                    String string;
                                    int i7;
                                    boolean z;
                                    C205137158q generalNoticeStruct;
                                    Intrinsics.checkNotNullParameter(widget, "widget");
                                    GeneralNotificationHolder generalNotificationHolder2 = generalNotificationHolder;
                                    String str3 = generalNotificationHolder2.i;
                                    BaseNotice baseNotice = generalNotificationHolder2.j;
                                    String strLJIJ = null;
                                    if (baseNotice != null && (generalNoticeStruct = baseNotice.getGeneralNoticeStruct()) != null) {
                                        strLJIILLIIL = generalNoticeStruct.LJIILLIIL();
                                    } else {
                                        strLJIILLIIL = null;
                                    }
                                    if (strLJIILLIIL == null || !StringExtKt.isNotNullOrEmpty(strLJIILLIIL)) {
                                        strLJIILLIIL = str3;
                                    }
                                    GeneralNotificationHolder generalNotificationHolder3 = generalNotificationHolder;
                                    BaseNotice baseNotice2 = generalNotificationHolder3.j;
                                    if (baseNotice2 != null) {
                                        String nid = baseNotice2.getNid();
                                        String strLJI = "";
                                        if (nid == null) {
                                            nid = "";
                                        }
                                        boolean z2 = baseNotice2.hasRead;
                                        C205137158q generalNoticeStruct2 = baseNotice2.getGeneralNoticeStruct();
                                        if (generalNoticeStruct2 != null) {
                                            strLJIIIZ = generalNoticeStruct2.LJIIIZ();
                                        } else {
                                            strLJIIIZ = null;
                                        }
                                        String strValueOf = String.valueOf(baseNotice2.getType());
                                        C205137158q generalNoticeStruct3 = baseNotice2.getGeneralNoticeStruct();
                                        if (generalNoticeStruct3 != null) {
                                            strLJIJ = generalNoticeStruct3.LJIJ();
                                        }
                                        String str4 = generalNotificationHolder3.p;
                                        Integer num = generalNotificationHolder3.k;
                                        if (num == null || (string = num.toString()) == null) {
                                            string = "";
                                        }
                                        boolean z3 = generalNotificationHolder3.o;
                                        boolean z4 = generalNotificationHolder3.n;
                                        if (z3) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        if (z4) {
                                            i7 |= 1;
                                        }
                                        String str5 = generalNotificationHolder3.f;
                                        if (GeneralNoticeFilterOptimizeSettings.LIZ()) {
                                            strLJI = C1867610yai.LJI(baseNotice2);
                                        }
                                        if (GeneralNoticeRedDotABTest.LIZ() && !baseNotice2.hasRead) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        C1867610yai.LIZIZ(strLJIILLIIL, nid, z2, strLJIIIZ, null, null, strValueOf, strLJIJ, str4, string, null, i7, str5, strLJI, Boolean.valueOf(z));
                                    }
                                    dmtTextView2.setClickable(false);
                                    Layout layout2 = dmtTextView2.getLayout();
                                    if (layout2 != null) {
                                        final int height2 = layout2.getHeight();
                                        final DmtTextView dmtTextView3 = dmtTextView2;
                                        final int i8 = height;
                                        final ?? r5 = new Animation() { // from class: X.0X5s
                                            @Override // android.view.animation.Animation
                                            public final void applyTransformation(float f2, Transformation transformation) {
                                                ViewGroup.LayoutParams layoutParams = dmtTextView3.getLayoutParams();
                                                int i9 = i8;
                                                layoutParams.height = (int) (((i9 - r0) * f2) + height2);
                                                dmtTextView3.requestLayout();
                                            }

                                            {
                                                setDuration(100L);
                                                setFillAfter(true);
                                            }
                                        };
                                        final DmtTextView dmtTextView4 = dmtTextView2;
                                        final String str6 = str2;
                                        r5.setAnimationListener(new Animation.AnimationListener() { // from class: X.06Uy
                                            @Override // android.view.animation.Animation.AnimationListener
                                            public final void onAnimationRepeat(Animation animation) {
                                            }

                                            @Override // android.view.animation.Animation.AnimationListener
                                            public final void onAnimationStart(Animation animation) {
                                                dmtTextView4.setText(str6);
                                            }

                                            @Override // android.view.animation.Animation.AnimationListener
                                            public final void onAnimationEnd(Animation animation) {
                                                dmtTextView4.clearAnimation();
                                                dmtTextView4.getLayoutParams().height = -2;
                                                dmtTextView4.requestLayout();
                                            }
                                        });
                                        final DmtTextView dmtTextView5 = dmtTextView2;
                                        TimonTransmit.android_view_View_post(dmtTextView5, new Runnable() { // from class: X.0X5t
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                dmtTextView5.startAnimation(r5);
                                            }
                                        });
                                        GeneralNotificationHolder generalNotificationHolder4 = generalNotificationHolder;
                                        BaseNotice baseNotice3 = generalNotificationHolder4.j;
                                        if (baseNotice3 != null) {
                                            baseNotice3.hasRead = true;
                                        }
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(generalNotificationHolder4.itemView, R.id._3lz_res_0x7f0ac03e);
                                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                                        }
                                    }
                                }
                            }, spannableStringBuilderAppend.length() - 2, spannableStringBuilderAppend.length(), 34);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("content text:");
                            sb2.append((Object) spannableStringBuilderAppend);
                            sb2.append(",origin:");
                            sb2.append(str2);
                            IMLog.i("GeneralNotificationHolder", StringBuilderCache.release(sb2));
                            dmtTextView2.setText(spannableStringBuilderAppend);
                            dmtTextView2.setClickable(false);
                            i2 = 0;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.gen.gen5", "htehe", "java/lang/Exception", ProfileManager.VERSION);
                            CrashlyticsWrapper.logException(e);
                            i2 = 0;
                        }
                    }
                    OnPreDrawLancet.cancelCount = i2;
                    return true;
                }
                i2 = 0;
                OnPreDrawLancet.cancelCount = i2;
                return true;
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(dmtTextView.getViewTreeObserver(), (ViewTreeObserver.OnPreDrawListener) objectRef.element);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void j2(android.content.Context r10, android.widget.LinearLayout r11, X.ViewOnClickListenerC1312070k8g r12, X.C15A1 r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notification.general.GeneralNotificationHolder.j2(android.content.Context, android.widget.LinearLayout, X.0k8g, X.15A1):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00af  */
    /* JADX WARN: Type inference failed for: r0v30, types: [T, java.lang.Boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t2(X.C205137158q r13, com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r14, java.lang.String r15, java.util.Map r16) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notification.general.GeneralNotificationHolder.t2(X.158q, com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice, java.lang.String, java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x024c  */
    /* JADX WARN: Type inference failed for: r15v0, types: [X.0k8g, android.view.View$OnClickListener] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean l2(final X.C205137158q r23, final java.util.Set r24, final com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r25, X.ViewOnClickListenerC1321740kOH r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 751
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notification.general.GeneralNotificationHolder.l2(X.158q, java.util.Set, com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice, X.0kOH):boolean");
    }

    public final void u2(View view, boolean z, boolean z2, final Boolean bool, final UrlModel urlModel) {
        LinearLayout.LayoutParams layoutParams;
        int iDp2px;
        int i;
        int iIntValue = 0;
        if (this.q) {
            ViewExtensionKt.setMargin(view, -1, UnitUtils.dp2px(6.0d), -1, UnitUtils.dp2px(16.0d));
        } else {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                if (z) {
                    iDp2px = 0;
                } else {
                    iDp2px = UnitUtils.dp2px(4.0d);
                }
                layoutParams.topMargin = iDp2px;
            }
        }
        TouchLinkTextView touchLinkTextView = (TouchLinkTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2ry_res_0x7f0abade);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m_4_res_0x7f0a5954);
        int i2 = 8;
        if (z2) {
            i = 8;
        } else {
            i = 0;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m_5_res_0x7f0a5955);
        if (!z2) {
            i2 = 0;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(i2);
        touchLinkTextView.setClickable(z2);
        touchLinkTextView.setText(this.itemView.getContext().getString(R.string.__res_0x7f110b77));
        if (this.q) {
            touchLinkTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060187));
        }
        if (!z2) {
            return;
        }
        C1210870hVS c1210870hVS = new C1210870hVS();
        touchLinkTextView.setMovementMethod(c1210870hVS);
        touchLinkTextView.setLinkTouchMovementMethod(c1210870hVS);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.itemView.getContext().getString(R.string.__res_0x7f110b78, this.i));
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.059B
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.itemView.getContext(), R.color.__res_0x7f0601f2));
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                int iIntValue2;
                Intrinsics.checkNotNullParameter(widget, "widget");
                Integer num = this.a.k;
                int iIntValue3 = 0;
                if (num != null) {
                    iIntValue2 = num.intValue();
                } else {
                    iIntValue2 = 0;
                }
                NoticeMuteSettingDialog noticeMuteSettingDialog = new NoticeMuteSettingDialog(iIntValue2, this.a.i, Intrinsics.areEqual(bool, Boolean.TRUE), urlModel);
                Context context = this.a.itemView.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                noticeMuteSettingDialog.show(((FragmentActivity) context).getSupportFragmentManager(), "NoticeMuteSettingDialog");
                Pair[] pairArr = new Pair[2];
                String str = this.a.i;
                if (str == null) {
                    str = "";
                }
                pairArr[0] = TuplesKt.to("account_type", str);
                Integer num2 = this.a.k;
                if (num2 != null) {
                    iIntValue3 = num2.intValue();
                }
                pairArr[1] = TuplesKt.to("group_id", String.valueOf(iIntValue3));
                C1866710yZG.LJFF("inner_message_mute_notice_click", MapsKt__MapsKt.mutableMapOf(pairArr));
            }
        }, spannableStringBuilder.length() - 3, spannableStringBuilder.length(), 34);
        touchLinkTextView.setText(spannableStringBuilder);
        GeneralNoticeContentUI.Companion.getClass();
        ConcurrentHashMap<String, Boolean> concurrentHashMap = GeneralNoticeContentUI.pageLifeMap;
        if (!concurrentHashMap.containsKey("inner_message_mute_notice_show")) {
            concurrentHashMap.put("inner_message_mute_notice_show", Boolean.TRUE);
            Pair[] pairArr = new Pair[2];
            String str = this.i;
            if (str == null) {
                str = "";
            }
            pairArr[0] = TuplesKt.to("account_type", str);
            Integer num = this.k;
            if (num != null) {
                iIntValue = num.intValue();
            }
            pairArr[1] = TuplesKt.to("group_id", String.valueOf(iIntValue));
            C1866710yZG.LJFF("inner_message_mute_notice_show", MapsKt__MapsKt.mutableMapOf(pairArr));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GeneralNotificationHolder(View view, Function1<? super C2047507tO, Unit> callback, HashMap<String, MessageExtraStruct> messageExtraBuffer, Function2<? super Integer, ? super View, Unit> function2, String str, IGeneralNoticeContentApi iGeneralNoticeContentApi, IGeneralNoticeTypeListApi iGeneralNoticeTypeListApi) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(messageExtraBuffer, "messageExtraBuffer");
        Intrinsics.checkNotNullParameter(iGeneralNoticeContentApi, "iGeneralNoticeContentApi");
        this.c = callback;
        this.d = messageExtraBuffer;
        this.e = function2;
        this.f = str;
        this.g = iGeneralNoticeContentApi;
        this.h = iGeneralNoticeTypeListApi;
        this.f11453m = Integer.MIN_VALUE;
        this.p = "";
        this.q = GeneralNoticeCompactStyleExperiment.LIZ(str);
    }

    public final void o2(int i, int i2, int i3, int i4, Boolean bool, UrlModel urlModel, int i5) throws Throwable {
        boolean z;
        ViewGroup viewGroup;
        boolean z2;
        IGeneralNoticeTypeListApi iGeneralNoticeTypeListApi;
        boolean z3 = true;
        int i6 = 0;
        if (i > 0 && i5 == 2) {
            z = true;
        } else {
            z = false;
        }
        View view = this.itemView;
        if ((view instanceof LinearLayout) && (viewGroup = (ViewGroup) view) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.dqy);
            if (i > 0 && i4 <= 0) {
                if (C205154159h.LIZ(this.f) && (iGeneralNoticeTypeListApi = this.h) != null && iGeneralNoticeTypeListApi.getSelectedNoticeType() > 0) {
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                        return;
                    }
                    return;
                }
                if (i3 != 1 && i != i3) {
                    if (i2 == i - 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.pj9).getVisibility() != 0) {
                        z3 = false;
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        if (!z2) {
                            i6 = 8;
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i6);
                        u2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, z3, z, bool, urlModel);
                        return;
                    }
                    if (!z2) {
                        return;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d051e, viewGroup, false);
                    viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    u2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, z3, z, bool, urlModel);
                    return;
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    return;
                }
                return;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
        }
    }
}
