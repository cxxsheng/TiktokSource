package com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit;

import X.C0XNL;
import X.C1373670lk2;
import X.C1897560zN1;
import X.C1897580zN3;
import X.InterfaceC1897500zMv;
import X.InterfaceC1897590zN4;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.VideoSmartChapterType;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ChapterSmartActionView extends LinearLayout {
    public InterfaceC1897590zN4 a;
    public final LinearLayout b;
    public final ViewGroup c;
    public InterfaceC1897500zMv d;
    public C1897580zN3 e;

    public final InterfaceC1897590zN4 getOnSmartActionListener() {
        return this.a;
    }

    private final Drawable getAddBtnDrawable() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            return ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f08051e);
        }
        callScope.getCallResult();
        throw new KotlinNothingValueException();
    }

    public final void setOnSmartActionListener(InterfaceC1897590zN4 interfaceC1897590zN4) {
        this.a = interfaceC1897590zN4;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha3.edi.ChapterSmartActionView", "com_ss_android_ugc_aweme_shortvideo_edit_chapter_edit_ChapterSmartActionView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.d = (InterfaceC1897500zMv) diContainer.LJII(null, InterfaceC1897500zMv.class);
        diContainer.LJII(null, ChapterMob.class);
        C1897580zN3 c1897580zN3 = (C1897580zN3) diContainer.LJII(null, C1897580zN3.class);
        this.e = c1897580zN3;
        if (c1897580zN3.LJ == VideoSmartChapterType.Invalid) {
            this.b.setAlpha(0.5f);
            C1373670lk2.LJ(this.b, 300, new ALambdaS868S0100000_37(this, 382));
        } else {
            C1897560zN1.LIZ(this.b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterSmartActionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0199, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cos);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3v_res_0x7f0a04fe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.c = viewGroup;
        if (viewGroup != null) {
            viewGroup.setBackground(getAddBtnDrawable());
        }
        C1897560zN1.LIZ(viewGroup);
        if (linearLayout != null) {
            C1373670lk2.LJ(linearLayout, 300, new ALambdaS868S0100000_37(this, 380));
        }
        if (viewGroup != null) {
            C1373670lk2.LJ(viewGroup, 300, new ALambdaS868S0100000_37(this, 381));
        }
    }
}
