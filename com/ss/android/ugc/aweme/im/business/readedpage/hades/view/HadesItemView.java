package com.ss.android.ugc.aweme.im.business.readedpage.hades.view;

import X.C0XNL;
import X.C1707120uPr;
import X.C1720340ulB;
import X.InterfaceC1707260uQ5;
import X.InterfaceC1707270uQ6;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class HadesItemView extends RelativeLayout implements InterfaceC1707270uQ6 {
    public boolean a;
    public InterfaceC1707260uQ5 b;
    public String c;
    public String d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;

    @Override // X.InterfaceC1707270uQ6
    public final View realView() {
        return this;
    }

    @Override // X.InterfaceC1707270uQ6
    public final String type() {
        return LiveAudienceAvatarConfig.DEFAULT;
    }

    @Override // X.InterfaceC1707270uQ6
    public final boolean LIZ() {
        return this.a;
    }

    public final String getContentStr() {
        return this.d;
    }

    public final String getCurrentEmojiKey() {
        return this.c;
    }

    public final DmtTextView getContentExtraNumTextView() {
        return (DmtTextView) this.g.getValue();
    }

    public final DmtTextView getContentTextView() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final View getDividerView() {
        return (View) this.h.getValue();
    }

    public final RemoteImageView getEmojiIconView() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RemoteImageView) value;
    }

    @Override // X.InterfaceC1707270uQ6
    public final void LIZJ() {
        ViewGroup viewGroup;
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this);
        }
    }

    @Override // X.InterfaceC1707270uQ6
    public final void LIZIZ(boolean z) {
        this.a = z;
    }

    public final void setCurrentEmojiKey(String str) {
        this.c = str;
    }

    @Override // X.InterfaceC1707270uQ6
    public final void LJ(InterfaceC1707260uQ5 operator) {
        Intrinsics.checkNotNullParameter(operator, "operator");
        this.b = operator;
    }

    public final void setContentStr(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.d = str;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.readedpage.had.v.HadesItemView", "com_ss_android_ugc_aweme_im_business_readedpage_hades_view_HadesItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HadesItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = "";
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS865S0100000_34(this, 714));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS865S0100000_34(this, 712));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS865S0100000_34(this, 711));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS865S0100000_34(this, 713));
    }

    @Override // X.InterfaceC1707270uQ6
    public final void LIZLLL(String emojiKey, List<C1707120uPr> items, boolean z) {
        C1720340ulB c1720340ulB;
        Intrinsics.checkNotNullParameter(emojiKey, "emojiKey");
        Intrinsics.checkNotNullParameter(items, "items");
        C1707120uPr c1707120uPr = (C1707120uPr) CollectionsKt___CollectionsKt.firstOrNull((List) items);
        if (c1707120uPr != null) {
            c1720340ulB = c1707120uPr.LIZJ;
        } else {
            c1720340ulB = null;
        }
        int size = items.size();
        if (c1720340ulB != null && size > 0) {
            this.c = emojiKey;
            setVisibility(0);
            InterfaceC1707260uQ5 interfaceC1707260uQ5 = this.b;
            if (interfaceC1707260uQ5 != null) {
                interfaceC1707260uQ5.LJ(this, c1720340ulB, items, size, z);
                return;
            }
            return;
        }
        this.c = null;
        setVisibility(8);
    }
}
