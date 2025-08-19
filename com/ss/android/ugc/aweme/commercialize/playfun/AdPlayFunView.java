package com.ss.android.ugc.aweme.commercialize.playfun;

import X.AnonymousClass1941;
import X.AnonymousClass1948;
import X.C0XNL;
import X.C12YW;
import X.C193T;
import X.C194B;
import X.C21415818kj;
import X.C215201193s;
import X.ViewOnLayoutChangeListenerC215207193y;
import android.animation.Animator;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.playfun.AdPlayFunView;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import com.ss.android.ugc.aweme.commercialize.service.SendTrackServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemePlayFunModel;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdPlayFunView extends FrameLayout implements View.OnTouchListener {
    public FrameLayout a;
    public SmartImageView b;
    public SmartImageView c;
    public DmtTextView d;
    public View e;
    public C193T f;
    public C215201193s g;
    public C194B h;
    public boolean i;
    public Aweme j;
    public AwemePlayFunModel k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public final GestureDetector f9200m;
    public boolean n;
    public boolean o;
    public final ViewOnLayoutChangeListenerC215207193y p;
    public final AnonymousClass1948 q;

    public final View getIntroLl() {
        return this.l;
    }

    public final C193T getMAdNewButton() {
        return this.f;
    }

    public final String getCurrentState() {
        return getStateContext().LIZJ;
    }

    public final C215201193s getStateContext() {
        C215201193s c215201193s = this.g;
        if (c215201193s != null) {
            return c215201193s;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stateContext");
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        View view = this.l;
        if (view != null) {
            view.addOnLayoutChangeListener(this.p);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getStateContext().LJII();
        View view = this.l;
        if (view != null) {
            view.removeOnLayoutChangeListener(this.p);
        }
    }

    public final void LIZ() {
        setVisibility(8);
        Aweme aweme = this.j;
        if (aweme == null) {
            return;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        C12YW.LJFF(awemeRawAdLIZIZ, "othershow_fail", C12YW.LIZ(awemeRawAdLIZIZ, ""));
        C21415818kj.LIZLLL(this.j, false, "display", null, null);
    }

    public final void LIZIZ() {
        if (this.i) {
            C215201193s stateContext = getStateContext();
            stateContext.LIZJ = "IdleState";
            AnonymousClass1941 anonymousClass1941 = stateContext.LJIJ.get("IdleState");
            if (anonymousClass1941 != null) {
                anonymousClass1941.LIZ();
            }
        }
        C21415818kj.LIZLLL(this.j, true, "display", null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00df  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onFinishInflate() {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.playfun.AdPlayFunView.onFinishInflate():void");
    }

    public final void setStateContext(C215201193s c215201193s) {
        Intrinsics.checkNotNullParameter(c215201193s, "<set-?>");
        this.g = c215201193s;
    }

    public final void setIntroLl(View view) {
        this.l = view;
        getStateContext().LJIIIZ = view;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.playfun.AdPlayFunView", "com_ss_android_ugc_aweme_commercialize_playfun_AdPlayFunView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setMAdNewButton(C193T c193t) {
        float f;
        this.f = c193t;
        getStateContext().LJIIJ = c193t;
        if (this.f == null) {
            f = 86.0f;
        } else {
            f = 36.0f;
        }
        C194B c194b = this.h;
        C194B c194b2 = null;
        if (c194b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playFunParam");
            c194b = null;
        }
        float fDip2Px = UIUtils.dip2Px(getContext(), f);
        C194B c194b3 = this.h;
        if (c194b3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playFunParam");
        } else {
            c194b2 = c194b3;
        }
        c194b.LIZLLL = fDip2Px / c194b2.LIZ;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        GestureDetector gestureDetector = this.f9200m;
        Intrinsics.checkNotNull(motionEvent);
        return gestureDetector.onTouchEvent(motionEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.193y] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1948] */
    public AdPlayFunView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f9200m = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.193r
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C215201193s stateContext = this.a.getStateContext();
                AnonymousClass1941 anonymousClass1941 = stateContext.LJIJ.get(stateContext.LIZJ);
                if (anonymousClass1941 != null) {
                    return anonymousClass1941.LIZIZ();
                }
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                String str;
                AwemeRawAd awemeRawAdLIZIZ;
                long jLongValue;
                Intrinsics.checkNotNullParameter(e, "e");
                AdPlayFunView adPlayFunView = this.a;
                Aweme aweme = adPlayFunView.j;
                if (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null) {
                    Aweme aweme2 = adPlayFunView.j;
                    Intrinsics.checkNotNull(aweme2);
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
                    Intrinsics.checkNotNull(awemeRawAdLIZIZ2);
                    if (Intrinsics.areEqual(adPlayFunView.getStateContext().LIZJ, "EggShowState")) {
                        str = "egg";
                    } else {
                        str = "hanging";
                    }
                    Aweme aweme3 = adPlayFunView.j;
                    String strLIZIZ = null;
                    if (aweme3 != null) {
                        awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3);
                    } else {
                        awemeRawAdLIZIZ = null;
                    }
                    C12YW.LJFF(awemeRawAdLIZIZ, "click", C12YW.LIZ(awemeRawAdLIZIZ, str));
                    ((SendTrackServiceImpl) C21400218iD.LJIIIIZZ()).LJ(awemeRawAdLIZIZ2.getClickTrackUrlList(), awemeRawAdLIZIZ2.getLogExtra(), C0G0D.LJII(awemeRawAdLIZIZ2.getCreativeId()));
                    C1554270qRK c1554270qRK = new C1554270qRK();
                    c1554270qRK.LJ(adPlayFunView.j);
                    c1554270qRK.LJIJ(awemeRawAdLIZIZ2.getOpenUrl());
                    c1554270qRK.LJIILLIIL(awemeRawAdLIZIZ2.getMicroAppUrl());
                    InterfaceC1572150quA interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ();
                    if (interfaceC1572150quALIZ != null) {
                        strLIZIZ = interfaceC1572150quALIZ.LIZIZ(awemeRawAdLIZIZ2.getOpenUrl());
                    }
                    c1554270qRK.LJIIZILJ(strLIZIZ);
                    c1554270qRK.LJJIFFI(awemeRawAdLIZIZ2.getWebUrl());
                    c1554270qRK.LJJI(awemeRawAdLIZIZ2.getWebTitle());
                    Long creativeId = awemeRawAdLIZIZ2.getCreativeId();
                    long jLongValue2 = 0;
                    if (creativeId != null) {
                        jLongValue = creativeId.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    c1554270qRK.LJI(jLongValue);
                    c1554270qRK.LJIILL(awemeRawAdLIZIZ2.getLogExtra());
                    Long groupId = awemeRawAdLIZIZ2.getGroupId();
                    if (groupId != null) {
                        jLongValue2 = groupId.longValue();
                    }
                    c1554270qRK.LJIILIIL(jLongValue2);
                    c1554270qRK.LJIL("draw_ad");
                    c1554270qRK.LJIJJLI("fancy");
                    C1554520qRj c1554520qRj = c1554270qRK.LIZ;
                    IAdRouterTaskFactoryService iAdRouterTaskFactoryServiceLIZLLL = C21400218iD.LIZLLL();
                    Context context2 = adPlayFunView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    ((AdRouterTaskFactoryServiceImpl) iAdRouterTaskFactoryServiceLIZLLL).LJIIJJI(c1554520qRj, context2).execute();
                }
                C215201193s stateContext = this.a.getStateContext();
                AnonymousClass1941 anonymousClass1941 = stateContext.LJIJ.get(stateContext.LIZJ);
                if (anonymousClass1941 != null) {
                    return anonymousClass1941.LIZIZ();
                }
                return false;
            }
        });
        this.p = new View.OnLayoutChangeListener() { // from class: X.193y
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                C215202193t c215202193t;
                C215201193s stateContext = this.a.getStateContext();
                if (Intrinsics.areEqual(stateContext.LIZJ, "WidgetShowState")) {
                    AnonymousClass1941 anonymousClass1941 = stateContext.LJIJ.get("WidgetShowState");
                    if ((anonymousClass1941 instanceof C215202193t) && (c215202193t = (C215202193t) anonymousClass1941) != null) {
                        C215201193s c215201193s = c215202193t.LIZ;
                        if (c215201193s.LJIIJJI) {
                            Animator animatorLIZ = C676860Qa1.LIZ(c215201193s.LIZ().y, c215202193t.LIZ.LJFF);
                            c215202193t.LIZJ = animatorLIZ;
                            animatorLIZ.start();
                        }
                    }
                }
            }
        };
        this.q = new DummyImageDisplayListener() { // from class: X.1948
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                if (view == null) {
                    return;
                }
                this.LIZIZ.LIZ();
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                if (view == null) {
                    return;
                }
                this.LIZIZ.LIZIZ();
            }
        };
    }
}
