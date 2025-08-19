package com.ss.android.ugc.aweme.teen.commonfeed.quick.longdesc.listener;

import X.C1313000kAB;
import X.InterfaceC1313010kAC;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenScrollMentionTextView;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.longdesc.base.TeenLongDescContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenExpandDescEventListener implements InterfaceC1313010kAC {
    public static final TeenExpandDescEventListener LIZIZ = new TeenExpandDescEventListener();

    @Override // X.InterfaceC1313010kAC
    public final boolean LIZ(C1313000kAB event, TeenLongDescContext context) {
        Object tag;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(context, "context");
        CharSequence charSequence = context.LIZIZ().LJ;
        CharSequence charSequence2 = context.LIZIZ().LJFF;
        FrameLayout frameLayout = context.LIZJ().LIZJ;
        if (charSequence != null && charSequence2 != null) {
            if (frameLayout == null || (tag = frameLayout.getTag(((Number) context.LIZIZ().LIZJ.getValue()).intValue())) == null) {
                tag = Boolean.FALSE;
            }
            if (Intrinsics.areEqual(tag, Boolean.FALSE)) {
                LIZJ(context, charSequence, true);
            } else {
                LIZJ(context, charSequence2, false);
                return true;
            }
        }
        return true;
    }

    public static void LIZIZ(TeenScrollMentionTextView teenScrollMentionTextView, View view, boolean z) {
        if (z) {
            teenScrollMentionTextView.setCanScroll(true);
            teenScrollMentionTextView.setLastLineFadeEnable(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(teenScrollMentionTextView, new ACListenerS40S0100000_2(view, 4120));
        } else {
            teenScrollMentionTextView.setCanScroll(false);
            teenScrollMentionTextView.setLastLineFadeEnable(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(teenScrollMentionTextView, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(final com.ss.android.ugc.aweme.teen.commonfeed.quick.longdesc.base.TeenLongDescContext r18, final java.lang.CharSequence r19, final boolean r20) {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.commonfeed.quick.longdesc.listener.TeenExpandDescEventListener.LIZJ(com.ss.android.ugc.aweme.teen.commonfeed.quick.longdesc.base.TeenLongDescContext, java.lang.CharSequence, boolean):void");
    }
}
