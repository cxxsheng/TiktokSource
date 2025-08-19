package com.bytedance.minigame.merge.app.minigame.live.module.living.view;

import X.C0XNL;
import X.C496360JRv;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class GLiveMessageRecyclerView extends RecyclerView {
    public final float mFadeEdgeStrength;

    public boolean com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveMessageRecyclerView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        return 0.0f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveMessageRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        return this.mFadeEdgeStrength;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GLiveMessageRecyclerView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        getContext();
        this.mFadeEdgeStrength = C496360JRv.LIZIZ(20.0f);
        setEdgeEffectFactory(new RecyclerView.EdgeEffectFactory() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLiveMessageRecyclerView.1
            @Override // androidx.recyclerview.widget.RecyclerView.EdgeEffectFactory
            public EdgeEffect createEdgeEffect(RecyclerView view, int i) {
                Intrinsics.checkNotNullParameter(view, "view");
                final Context context2 = GLiveMessageRecyclerView.this.getContext();
                return new EdgeEffect(context2) { // from class: com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLiveMessageRecyclerView$1$createEdgeEffect$1
                    @Override // android.widget.EdgeEffect
                    public boolean draw(Canvas canvas) {
                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                        return false;
                    }
                };
            }
        });
    }

    public static boolean com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveMessageRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(GLiveMessageRecyclerView gLiveMessageRecyclerView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(gLiveMessageRecyclerView.com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveMessageRecyclerView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, gLiveMessageRecyclerView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.mod.liv114.v.GLiveMessageRecyclerView", "com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveMessageRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GLiveMessageRecyclerView(Context context, AttributeSet attr) {
        super(context, attr);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        getContext();
        this.mFadeEdgeStrength = C496360JRv.LIZIZ(20.0f);
        setEdgeEffectFactory(new RecyclerView.EdgeEffectFactory() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLiveMessageRecyclerView.1
            @Override // androidx.recyclerview.widget.RecyclerView.EdgeEffectFactory
            public EdgeEffect createEdgeEffect(RecyclerView view, int i) {
                Intrinsics.checkNotNullParameter(view, "view");
                final Context context2 = GLiveMessageRecyclerView.this.getContext();
                return new EdgeEffect(context2) { // from class: com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLiveMessageRecyclerView$1$createEdgeEffect$1
                    @Override // android.widget.EdgeEffect
                    public boolean draw(Canvas canvas) {
                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                        return false;
                    }
                };
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GLiveMessageRecyclerView(Context context, AttributeSet attr, int i) {
        super(context, attr, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        getContext();
        this.mFadeEdgeStrength = C496360JRv.LIZIZ(20.0f);
        setEdgeEffectFactory(new RecyclerView.EdgeEffectFactory() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLiveMessageRecyclerView.1
            @Override // androidx.recyclerview.widget.RecyclerView.EdgeEffectFactory
            public EdgeEffect createEdgeEffect(RecyclerView view, int i2) {
                Intrinsics.checkNotNullParameter(view, "view");
                final Context context2 = GLiveMessageRecyclerView.this.getContext();
                return new EdgeEffect(context2) { // from class: com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLiveMessageRecyclerView$1$createEdgeEffect$1
                    @Override // android.widget.EdgeEffect
                    public boolean draw(Canvas canvas) {
                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                        return false;
                    }
                };
            }
        });
    }
}
