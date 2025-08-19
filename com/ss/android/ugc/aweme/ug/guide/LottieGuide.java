package com.ss.android.ugc.aweme.ug.guide;

import X.C14FC;
import X.InterfaceC1345240l0B;
import X.InterfaceC1965107g6;
import android.content.Context;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.bugreport.BugReportCrashUtil;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.ug.guide.GuideView;
import com.ss.android.ugc.aweme.ug.guide.LottieGuide;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class LottieGuide extends C14FC implements InterfaceC1345240l0B {
    public final ViewGroup b;
    public final InterfaceC1965107g6 c;
    public final String d;
    public final boolean e;
    public final int f;
    public final String g;
    public final String h;
    public final DialogShowingManager i;
    public View j;
    public AnimationImageView k;
    public GuideView l;

    /* renamed from: m, reason: collision with root package name */
    public SwipeUpGuideStrengthenLayout f13663m;
    public RemoteImageView n;

    static {
        new Object() { // from class: X.14FB
        };
    }

    @Override // X.InterfaceC1345240l0B
    public final boolean isShowing() {
        View view = this.j;
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1345240l0B
    public final void dismiss() {
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            final View view = this.j;
            if (view != null) {
                view.animate().alpha(0.0f).setDuration(300L).withEndAction(new Runnable() { // from class: X.14F9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        view.setVisibility(8);
                        AnimationImageView animationImageView = this.k;
                        if (animationImageView != null) {
                            animationImageView.cancelAnimation();
                        }
                        LottieGuide lottieGuide = this;
                        lottieGuide.k = null;
                        GuideView guideView = lottieGuide.l;
                        if (guideView != null) {
                            guideView.LIZ();
                        }
                        LottieGuide lottieGuide2 = this;
                        lottieGuide2.l = null;
                        lottieGuide2.i.setSwipeUpGuideShowing(false);
                    }
                }).start();
                return;
            }
            return;
        }
        String stackTraceString = Log.getStackTraceString(new Throwable("execute UI not in main Thread"));
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error_stack", stackTraceString);
            jSONObject.put(PushMessageHelper.ERROR_TYPE, "UI_not_in_main");
            TerminalMonitor.monitorCommonLog("aweme_error_find_bug", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ug.gu.lot12", "dis", "java/lang/Exception", ProfileManager.VERSION);
            BugReportCrashUtil.LIZ(stackTraceString);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0178  */
    @Override // X.InterfaceC1345240l0B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void show() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ug.guide.LottieGuide.show():void");
    }

    @Override // X.InterfaceC1345240l0B
    public final void LIZ(String text) {
        TextView textView;
        Intrinsics.checkNotNullParameter(text, "text");
        View view = this.j;
        if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3bt_res_0x7f0abea1)) != null) {
            textView.setText(text);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieGuide(ViewGroup viewContainer, InterfaceC1965107g6 interfaceC1965107g6, String source, boolean z, boolean z2, int i, String str, String str2) {
        super(viewContainer);
        Intrinsics.checkNotNullParameter(viewContainer, "viewContainer");
        Intrinsics.checkNotNullParameter(source, "source");
        this.b = viewContainer;
        this.c = interfaceC1965107g6;
        this.d = source;
        this.e = z;
        this.f = i;
        this.g = str;
        this.h = str2;
        DialogShowingManager.Companion companion = DialogShowingManager.Companion;
        Context context = viewContainer.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.i = companion.getInstance(context);
    }
}
