package com.ss.android.ugc.aweme.effect;

import X.C0XNL;
import X.C2182671ANq;
import X.C674970QSu;
import X.C676810QZw;
import X.InterfaceC741640SwJ;
import X.ViewOnTouchListenerC2182661ANp;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.effect.VEEffectSeekLayout;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* loaded from: classes42.dex */
public class VEEffectSeekLayout extends RelativeLayout {
    public static final /* synthetic */ int l = 0;
    public VEEffectSeekBar a;
    public TextView b;
    public TextView c;
    public FrameLayout d;
    public final int e;
    public ArrayList<EffectPointModel> f;
    public final int g;
    public int h;
    public InterfaceC741640SwJ i;
    public final int j;
    public ViewOnTouchListenerC2182661ANp k;

    public ArrayList<EffectPointModel> getEffectPointModels() {
        return this.f;
    }

    public int getCursorPosition() {
        return LJ(this.d, 1);
    }

    public int getCursorOffsetTime() {
        return (int) ((((int) UIUtils.dip2Px(getContext(), 21.0f)) / C2182671ANq.LIZ) * this.h);
    }

    public void setOnCursorSeekListener(InterfaceC741640SwJ interfaceC741640SwJ) {
        this.i = interfaceC741640SwJ;
    }

    public void setNormalColor(int i) {
        this.a.setNormalColor(i);
    }

    public void setOverlayColor(int i) {
        this.a.setOverlayColor(i);
    }

    public final int LIZLLL(int i) {
        float fDip2Px;
        if (i == 1) {
            fDip2Px = UIUtils.dip2Px(getContext(), 4.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(getContext(), 30.0f);
        }
        return (int) fDip2Px;
    }

    public void setStartTime(int i) {
        if (i > this.h - getCursorOffsetTime()) {
            i = this.h;
        }
        this.c.setText(LJFF(i));
    }

    public final EffectPointModel LIZJ(final String str) {
        try {
            ArrayList<EffectPointModel> arrayList = this.f;
            Predicate predicate = new Predicate() { // from class: X.1ANr
                @Override // com.google.common.base.Predicate
                public final boolean apply(Object obj) {
                    String str2 = str;
                    EffectPointModel effectPointModel = (EffectPointModel) obj;
                    if (effectPointModel != null && effectPointModel.getUuid().equals(str2)) {
                        return true;
                    }
                    return false;
                }
            };
            Iterator<EffectPointModel> it = arrayList.iterator();
            Preconditions.checkNotNull(it);
            Preconditions.checkNotNull(predicate);
            while (it.hasNext()) {
                EffectPointModel next = it.next();
                if (predicate.apply(next)) {
                    return next;
                }
            }
            throw new NoSuchElementException();
        } catch (NoSuchElementException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ef.vee", "finmodbuu", "java/util/NoSuchElementException", ProfileManager.VERSION);
            return null;
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ef.vee", "com_ss_android_ugc_aweme_effect_VEEffectSeekLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setVideoDuration(int i) {
        VEEffectSeekBar vEEffectSeekBar = this.a;
        if (vEEffectSeekBar != null) {
            this.h = i;
            vEEffectSeekBar.setDuration(i);
            this.b.setText(LJFF(i));
        }
        if (!C676810QZw.LIZ(this.f)) {
            Iterator<EffectPointModel> it = this.f.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }

    public static String LJFF(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((int) Math.floor(i / 1000.0d));
        sb.append("");
        String strRelease = StringBuilderCache.release(sb);
        if (strRelease.length() < 2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("0");
            sb2.append(strRelease);
            strRelease = StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("00:");
        sb3.append(strRelease);
        return StringBuilderCache.release(sb3);
    }

    public final void LJI(int i) {
        CukaieManifest.LJFF().d(String.format(Locale.getDefault(), "VEEffectSeekLayout->setSelectPosition0: time: %d, type: %d", Integer.valueOf(i), 1));
        int iLIZLLL = LIZLLL(1);
        int i2 = C2182671ANq.LIZ - iLIZLLL;
        int i3 = (int) ((i / this.h) * i2);
        CukaieManifest.LJFF().d(String.format(Locale.getDefault(), "VEEffectSeekLayout->setSelectPosition1: offset: %d, oX: %d, left: %d, initMargin: %d", Integer.valueOf(iLIZLLL), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(this.e)));
        if (i3 >= i2) {
            i3 = i2 + this.e;
        }
        if (i3 <= 0) {
            i3 = -this.e;
        }
        CukaieManifest.LJFF().d(String.format(Locale.getDefault(), "VEEffectSeekLayout->setSelectPosition2: left: %d", Integer.valueOf(i3)));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.d.getLayoutParams();
        marginLayoutParams.setMargins(i3, 0, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, marginLayoutParams);
        setStartTime(i);
    }

    public final void LIZIZ(int i, boolean z) {
        boolean z2;
        VEEffectSeekBar vEEffectSeekBar = this.a;
        if (vEEffectSeekBar.f9687m != z) {
            vEEffectSeekBar.f9687m = z;
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && vEEffectSeekBar.l != i) {
            vEEffectSeekBar.l = i;
        } else if (!z2) {
            return;
        }
        vEEffectSeekBar.invalidate();
    }

    public final int LJ(FrameLayout frameLayout, int i) {
        CukaieManifest.LJFF().d(String.format(Locale.getDefault(), "VEEffectSeekLayout->getSeekPosition0: type: %d", Integer.valueOf(i)));
        if (frameLayout != null) {
            int left = frameLayout.getLeft();
            float f = left - this.j;
            int i2 = C2182671ANq.LIZ;
            int i3 = (int) ((f / i2) * this.h);
            int iLIZLLL = LIZLLL(i);
            int i4 = (int) ((iLIZLLL / i2) * this.h);
            CukaieManifest.LJFF().d(String.format(Locale.getDefault(), "VEEffectSeekLayout->getSeekPosition1: start: %d, time: %d, offset: %d, oX: %d, duration: %d", Integer.valueOf(left), Integer.valueOf(i3), Integer.valueOf(iLIZLLL), Integer.valueOf(i4), Integer.valueOf(this.h)));
            if (i3 < 0) {
                i3 = 0;
            } else {
                int i5 = this.h;
                if (i3 > i5 - i4) {
                    i3 = i5;
                }
            }
            CukaieManifest.LJFF().d(String.format(Locale.getDefault(), "VEEffectSeekLayout->getSeekPosition2: time: %d", Integer.valueOf(i3)));
            return i3;
        }
        CukaieManifest.LJFF().d(String.format("VEEffectSeekLayout->getSeekPosition3: time: 0", new Object[0]));
        return 0;
    }

    public VEEffectSeekLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.g = UIUtils.px2dip(context, UIUtils.getScreenWidth(context));
        int iDip2Px = (int) UIUtils.dip2Px(context, 0.0f);
        this.e = iDip2Px;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040454, R.attr.__res_0x7f040498, R.attr.__res_0x7f040499, R.attr.__res_0x7f04060b, R.attr.__res_0x7f04060e, R.attr.__res_0x7f040829, R.attr.__res_0x7f04090b, R.attr.__res_0x7f04090c, R.attr.__res_0x7f04094b, R.attr.__res_0x7f040a00, R.attr.__res_0x7f040c36, R.attr.__res_0x7f040c5f, R.attr.__res_0x7f040cf5});
            this.j = Math.round(typedArrayObtainStyledAttributes.getDimension(5, 0.0f));
            typedArrayObtainStyledAttributes.recycle();
        }
        int i = Build.VERSION.SDK_INT;
        setLayoutDirection(0);
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d0323, this);
        this.f = new ArrayList<>();
        this.a = (VEEffectSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hkb);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._18z_res_0x7f0ab73e);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yr8);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wbg);
        this.d = frameLayout;
        frameLayout.setImportantForAccessibility(1);
        this.d.setFocusable(true);
        this.d.setFocusableInTouchMode(true);
        this.d.setClickable(true);
        if (i >= 26) {
            this.d.setFocusedByDefault(true);
        }
        ViewCompat.setAccessibilityDelegate(this.d, new AccessibilityDelegateCompat() { // from class: X.1CVk
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                if (Build.VERSION.SDK_INT >= 24) {
                    accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SET_PROGRESS);
                }
                if (this.a.isEnabled()) {
                    accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD);
                    accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD);
                }
                accessibilityNodeInfoCompat.setRangeInfo(new C0FNB(AccessibilityNodeInfo.RangeInfo.obtain(1, 0.0f, this.a.getWidth(), this.a.getX())));
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View view, int i2, Bundle bundle) {
                if (!this.a.isEnabled()) {
                    return false;
                }
                if (i2 != 4096) {
                    if (i2 != 8192) {
                        if (i2 != 16908349) {
                            return super.performAccessibilityAction(view, i2, bundle);
                        }
                        if (Build.VERSION.SDK_INT < 24 || bundle == null || !bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                            return false;
                        }
                        float f = bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE");
                        ViewOnTouchListenerC2182661ANp viewOnTouchListenerC2182661ANp = this.a.k;
                        if (viewOnTouchListenerC2182661ANp != null) {
                            viewOnTouchListenerC2182661ANp.LIZIZ(f);
                        }
                        return true;
                    }
                    ViewOnTouchListenerC2182661ANp viewOnTouchListenerC2182661ANp2 = this.a.k;
                    if (viewOnTouchListenerC2182661ANp2 != null) {
                        viewOnTouchListenerC2182661ANp2.LIZIZ(Math.min(r0.getWidth(), this.a.d.getX() - Math.round(this.a.getWidth() / 10.0f)));
                    }
                    return true;
                }
                VEEffectSeekLayout vEEffectSeekLayout = this.a;
                ViewOnTouchListenerC2182661ANp viewOnTouchListenerC2182661ANp3 = vEEffectSeekLayout.k;
                if (viewOnTouchListenerC2182661ANp3 != null) {
                    viewOnTouchListenerC2182661ANp3.LIZIZ(Math.max(0.0f, vEEffectSeekLayout.d.getX() + Math.round(this.a.getWidth() / 10.0f)));
                }
                return true;
            }
        });
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04095b});
        int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
        typedArrayObtainStyledAttributes2.recycle();
        this.a.setNormalColor(color);
        ViewOnTouchListenerC2182661ANp viewOnTouchListenerC2182661ANp = new ViewOnTouchListenerC2182661ANp(this, this.d);
        this.k = viewOnTouchListenerC2182661ANp;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.d, viewOnTouchListenerC2182661ANp);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.d.getLayoutParams();
        marginLayoutParams.setMargins(-iDip2Px, 0, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, marginLayoutParams);
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._11c_res_0x7f0ab60f)).setImageDrawable(C674970QSu.LIZIZ(0, -1, 1, (int) UIUtils.dip2Px(getContext(), 2.0f)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b3g).setBackground(C674970QSu.LIZIZ(-1, 0, (int) UIUtils.dip2Px(getContext(), 1.0f), 0));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hkc);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        int i2 = this.j;
        layoutParams.rightMargin = i2;
        layoutParams.leftMargin = i2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
    }

    public final void LIZ(int i, long j, int i2, String str, boolean z) {
        EffectPointModel effectPointModel = new EffectPointModel();
        effectPointModel.setIndex(i);
        effectPointModel.setUuid(str);
        int i3 = (int) j;
        effectPointModel.setUiStartPoint(i3);
        effectPointModel.setUiEndPoint(i3);
        effectPointModel.setSelectedColor(i2);
        effectPointModel.setFromEnd(z);
        this.f.add(effectPointModel);
        VEEffectSeekBar vEEffectSeekBar = this.a;
        vEEffectSeekBar.f = this.f;
        vEEffectSeekBar.g = z;
        vEEffectSeekBar.postInvalidate();
    }
}
