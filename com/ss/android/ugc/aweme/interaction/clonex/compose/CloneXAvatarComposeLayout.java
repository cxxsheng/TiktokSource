package com.ss.android.ugc.aweme.interaction.clonex.compose;

import X.C08UD;
import X.C0XNL;
import X.C1783520wP5;
import X.C1AU0;
import X.C1AUP;
import X.C2183651ARk;
import X.C2184301ATx;
import X.InterfaceC2184321ATz;
import X.RunnableC1356790lIo;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class CloneXAvatarComposeLayout extends FrameLayout implements C08UD {
    public final C2183651ARk a;
    public final ImageView b;
    public AvatarComposeLayoutManager c;
    public final C1AUP d;
    public View e;
    public Object f;
    public int g;
    public ValueAnimator h;
    public C1AU0 i;
    public InterfaceC2184321ATz j;
    public final float k;
    public final RunnableC1356790lIo l;

    /* renamed from: m, reason: collision with root package name */
    public int f10937m;

    public final AvatarComposeLayoutManager getAvatarComposeLayoutManager() {
        return this.c;
    }

    public final C2183651ARk getAvatarComposeRecyclerView() {
        return this.a;
    }

    public final InterfaceC2184321ATz getOnAvatarClickListener() {
        return this.j;
    }

    public final C1AU0 getOnCenterChangeListener() {
        return this.i;
    }

    public final View getCurrentCenterViewLock() {
        return this.c.findViewByPosition(this.g);
    }

    public final Object getCurrentCenterModelLock() {
        int itemCount = this.d.getItemCount();
        int i = this.g;
        if (itemCount <= i) {
            return null;
        }
        C1AUP c1aup = this.d;
        if (((ArrayList) c1aup.b).size() <= i) {
            return null;
        }
        return ((ArrayList) c1aup.b).get(i);
    }

    public final void setOnAvatarClickListener(InterfaceC2184321ATz interfaceC2184321ATz) {
        this.j = interfaceC2184321ATz;
    }

    public final void setOnCenterChangeListener(C1AU0 c1au0) {
        this.i = c1au0;
    }

    public final void setAvatarComposeLayoutManager(AvatarComposeLayoutManager avatarComposeLayoutManager) {
        Intrinsics.checkNotNullParameter(avatarComposeLayoutManager, "<set-?>");
        this.c = avatarComposeLayoutManager;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.clo4.com28.CloneXAvatarComposeLayout", "com_ss_android_ugc_aweme_interaction_clonex_compose_CloneXAvatarComposeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C08UD
    public final void LIZ(int i, ComposeUserModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (this.g != i) {
            this.a.LJIJJLI(i);
            return;
        }
        if (model.LJI()) {
            InterfaceC2184321ATz interfaceC2184321ATz = this.j;
            if (interfaceC2184321ATz != null) {
                interfaceC2184321ATz.LIZIZ(model);
                return;
            }
            return;
        }
        if (model.LIZJ) {
            InterfaceC2184321ATz interfaceC2184321ATz2 = this.j;
            if (interfaceC2184321ATz2 == null) {
                return;
            }
            interfaceC2184321ATz2.LIZ(model);
            return;
        }
        InterfaceC2184321ATz interfaceC2184321ATz3 = this.j;
        if (interfaceC2184321ATz3 == null) {
            return;
        }
        interfaceC2184321ATz3.LIZJ(model);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloneXAvatarComposeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        C2183651ARk c2183651ARk = new C2183651ARk(context, null);
        this.a = c2183651ARk;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        C1AUP c1aup = new C1AUP(this);
        this.d = c1aup;
        this.g = -1;
        this.k = 2.0666666f;
        this.l = new RunnableC1356790lIo(this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        imageView.setAlpha(1.0f);
        imageView.setImageResource(R.drawable.__res_0x7f081d44);
        addView(imageView, layoutParams);
        addView(c2183651ARk, -1, -1);
        AvatarComposeLayoutManager avatarComposeLayoutManager = new AvatarComposeLayoutManager(context);
        this.c = avatarComposeLayoutManager;
        c2183651ARk.setLayoutManager(avatarComposeLayoutManager);
        c2183651ARk.setAdapter(c1aup);
        C2184301ATx c2184301ATx = new C2184301ATx(this);
        c2183651ARk.addOnScrollListener(c2184301ATx);
        this.c.q = c2184301ATx;
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0lLc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.b.setPivotX(r1.getWidth() / 2);
                this.a.b.setPivotY(r1.getHeight() / 2);
            }
        });
        this.f10937m = -1;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScrollChanged l=");
        sb.append(i);
        sb.append(",t=");
        sb.append(i2);
        C1783520wP5.LIZ("CloneXAvatarComposeLayout", StringBuilderCache.release(sb));
    }
}
