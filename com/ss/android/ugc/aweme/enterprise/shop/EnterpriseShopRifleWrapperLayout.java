package com.ss.android.ugc.aweme.enterprise.shop;

import X.C0XNL;
import X.C1329350kaY;
import X.InterfaceC1329400kad;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class EnterpriseShopRifleWrapperLayout extends FrameLayout {
    public Map<Integer, View> a;
    public final String b;
    public IRifleContainerHandler c;
    public InterfaceC1329400kad d;
    public boolean e;
    public int f;
    public boolean g;
    public float h;
    public boolean i;
    public int j;

    public final int getCurrentStatus() {
        return this.f;
    }

    public final int getCurrentVideoHeight() {
        return this.j;
    }

    public final boolean getHasAlreadyActionDown() {
        return this.i;
    }

    public final float getTouchEventStartY() {
        return this.h;
    }

    public final void setCurrentStatus(int i) {
        this.f = i;
    }

    public final void setCurrentVideoHeight(int i) {
        this.j = i;
    }

    public final void setHasAlreadyActionDown(boolean z) {
        this.i = z;
    }

    public final void setInHomepage(boolean z) {
        this.g = z;
    }

    public final void setLynxScrollToTopStatus(boolean z) {
        this.e = z;
    }

    public final void setTouchEventStartY(float f) {
        this.h = f;
    }

    public final void LIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IRifleContainerHandler iRifleContainerHandler = this.c;
        if (iRifleContainerHandler != null) {
            iRifleContainerHandler.onEvent(eventName, null);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.sho1.EnterpriseShopRifleWrapperLayout", "com_ss_android_ugc_aweme_enterprise_shop_EnterpriseShopRifleWrapperLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int iLIZ;
        int i = this.f;
        boolean zOnInterceptTouchEvent = true;
        if (i != 4 && this.g && motionEvent != null) {
            if (i != 3 ? !(i == 1 || i == 2) : !this.e) {
                zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            } else {
                InterfaceC1329400kad interfaceC1329400kad = this.d;
                if (interfaceC1329400kad != null) {
                    iLIZ = interfaceC1329400kad.LIZ();
                } else {
                    iLIZ = C1329350kaY.LIZJ;
                }
                float y = motionEvent.getY() + iLIZ;
                int action = motionEvent.getAction();
                if (action == 0) {
                    this.h = y;
                    this.j = iLIZ;
                    this.i = true;
                } else if (action == 2) {
                    if (this.f == 3 && this.e) {
                        if (y - this.h < 10.0f) {
                            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
                        }
                    } else {
                        int i2 = C1329350kaY.LIZIZ;
                        if (C1329350kaY.LIZJ(y - this.h)) {
                        }
                    }
                } else if (action == 1) {
                    this.i = false;
                    int i3 = C1329350kaY.LIZIZ;
                    if (C1329350kaY.LIZJ(y - this.h)) {
                        zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
                    }
                }
                zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            }
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.sho1.EnterpriseShopRifleWrapperLayout", "com_ss_android_ugc_aweme_enterprise_shop_EnterpriseShopRifleWrapperLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterpriseShopRifleWrapperLayout(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = "EnterpriseShop";
        this.e = true;
        this.f = 1;
        this.g = true;
        this.j = 230;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0fc9, this, true);
    }
}
