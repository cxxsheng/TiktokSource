package com.ss.android.ugc.aweme.following.ui.view;

import X.C0XNL;
import X.C1211340hWD;
import X.C808420Vgj;
import X.C808730VhE;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.os.Trace;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.vcd.Vcd;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes52.dex */
public class VcdBottomFloatHintView extends RelativeLayout {
    public DmtTextView a;
    public RemoteImageView b;
    public Context c;
    public int d;
    public String e;
    public Function0<Unit> f;

    public final void LIZJ() {
        if (!TextUtils.isEmpty(this.e)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.e);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("vcd_relation_acquire_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.ui.view.VcdBottomFloatHintView", "com.ss.android.ugc.aweme.following.ui.view.VcdBottomFloatHintView", "reportShow", "()V", "0");
        }
        if (AccountService.LIZLLL().userService().getCurUser().getAwemeHotsoonAuth() > 0) {
            Vcd.LIZ().reportGuide(LIZ(11));
        } else {
            Vcd.LIZ().reportGuide(LIZ(1));
        }
    }

    public final int LIZ(int i) {
        int i2;
        int i3 = this.d;
        if (i3 != 2) {
            if (i3 != 3) {
                i2 = 0;
            } else {
                i2 = 3000;
            }
        } else {
            i2 = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        }
        return i2 + i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.ui.v.VcdBottomFloatHintView", "com_ss_android_ugc_aweme_following_ui_view_VcdBottomFloatHintView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(final String str) {
        this.a.setText("");
        final SpannableString spannableString = new SpannableString(this.c.getString(R.string.__res_0x7f110731));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C808730VhE(this), 0, spannableString.length(), 33);
        DmtTextView dmtTextView = this.a;
        C1211340hWD c1211340hWD = C1211340hWD.LIZIZ;
        if (c1211340hWD == null) {
            c1211340hWD = new C1211340hWD();
            C1211340hWD.LIZIZ = c1211340hWD;
        } else if (c1211340hWD.LIZ != 0) {
            c1211340hWD = new C1211340hWD();
        }
        dmtTextView.setMovementMethod(c1211340hWD);
        this.a.setText(str);
        this.a.append(spannableString);
        final String string = this.a.getText().toString();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(this.a.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0e1S
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.d.a.getViewTreeObserver(), this);
                Layout layout = this.d.a.getLayout();
                String strSubstring = "";
                int i = 0;
                int i2 = 0;
                while (i < this.d.a.getLineCount()) {
                    try {
                        int lineEnd = layout.getLineEnd(i);
                        strSubstring = string.substring(i2, lineEnd);
                        i++;
                        i2 = lineEnd;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fol.ui.v.VcdBottomFloatHintView$3", "com_ss_android_ugc_aweme_following_ui_view_VcdBottomFloatHintView$3__onPreDraw$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                if (strSubstring.length() > 0 && strSubstring.length() < 3) {
                    this.d.a.setText(str);
                    this.d.a.append("\n");
                    this.d.a.append(spannableString);
                }
                String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC1076950e1S.class.getName());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("predraw false ");
                sb.append(strCheckClassName);
                Trace.beginSection(StringBuilderCache.release(sb));
                OnPreDrawLancet.cancelCount++;
                C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("predraw false ");
                sb2.append(strCheckClassName);
                ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
                if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                    OnPreDrawLancet.cancelCount = 0;
                    int i3 = OnPreDrawLancet.reportCount;
                    OnPreDrawLancet.reportCount = i3 + 1;
                    if (i3 % ReportExperiment.MASK_REPORT == 0) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("OnPreDrawLancet ");
                        sb3.append(strCheckClassName);
                        Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                        FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                    }
                }
                Trace.endSection();
                return false;
            }
        });
    }

    public VcdBottomFloatHintView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        this.c = context;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d442c, this, true);
        this.a = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3p0_res_0x7f0ac0e1);
        this.b = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.m5u);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_close), new ACListenerS43S0100000_6(this, 468));
        LIZIZ("授权你在抖音火山版的关系链，方可查看完整关注列表。");
    }

    public final void LIZLLL(C808420Vgj c808420Vgj, Function0 function0) {
        UrlModel urlModel = new UrlModel();
        this.d = 3;
        this.e = "personal_homepage";
        if (c808420Vgj.LIZIZ() != null) {
            urlModel.setUrlList(Arrays.asList(c808420Vgj.LIZIZ().LIZIZ()));
            urlModel.setUri(c808420Vgj.LIZIZ().LIZ());
        }
        FrescoHelper.LJIIJJI(urlModel, this.b);
        if (!TextUtils.isEmpty(c808420Vgj.LIZJ())) {
            LIZIZ(c808420Vgj.LIZJ());
        }
        this.f = function0;
    }
}
