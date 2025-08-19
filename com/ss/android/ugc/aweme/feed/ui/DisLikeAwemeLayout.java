package com.ss.android.ugc.aweme.feed.ui;

import X.AbstractC1363490lTc;
import X.C0XNL;
import X.C1140190ffS;
import X.C1363470lTa;
import X.C1363710lTy;
import X.C21629419e5;
import X.InterfaceC1969707gq;
import X.InterfaceC2166308Ty;
import X.InterfaceC2238708j8;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS66S0100000_29;
import Y.ATListenerS254S0000000_29;
import Y.ATListenerS635S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.similarvideo.model.HasSimilarVideoResult;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public class DisLikeAwemeLayout extends FrameLayout implements InterfaceC2238708j8<C21629419e5>, InterfaceC1969707gq, WeakHandler.IHandler {
    public static final float r;
    public static boolean s;
    public View a;
    public Context b;
    public InterfaceC2166308Ty c;
    public RecyclerView d;
    public View e;
    public AbstractC1363490lTc f;
    public TextView g;
    public RemoteImageView h;
    public LinearLayout i;
    public View j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public final WeakHandler f10090m;
    public HasSimilarVideoResult n;
    public Exception o;
    public boolean p;
    public final boolean q;

    @Override // X.InterfaceC2238708j8
    public void onInternalEvent(C21629419e5 c21629419e5) {
    }

    public RecyclerView.Adapter getAdapter() {
        return this.f;
    }

    static {
        int i = C1363470lTa.LIZ;
        r = C1363470lTa.LIZIZ;
        s = false;
    }

    public final void LIZ() {
        ObjectAnimator objectAnimatorOfFloat;
        final int i = 1;
        final int i2 = 0;
        if (this.a == null && getChildCount() == 0) {
            View.inflate(this.b, R.layout.__res_0x7f0d05d8, this);
            this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f8i);
            this.d = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xz5);
            this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xz6);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.divide_line);
            this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iqr);
            this.i = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qjy);
            boolean z = C1363470lTa.LIZJ;
            if (z) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.d.getLayoutParams());
                layoutParams.gravity = 17;
                layoutParams.topMargin = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, layoutParams);
            } else {
                TextView textView = this.g;
                if (textView.getVisibility() != 0) {
                    textView.setVisibility(0);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS66S0100000_29(this, 28));
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.j, new ATListenerS254S0000000_29(0));
            this.j.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iqt);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iqi);
            this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.l, new ATListenerS635S0100000_29(this, 7));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.l, new ACListenerS42S0100000_4(this, 289));
            this.h = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wr5);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iqj);
            this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
            if (z) {
                this.d.setLayoutManager(new WrapLinearLayoutManager(this.b, 1));
                final int i3 = 16;
                this.d.addItemDecoration(new RecyclerView.ItemDecoration(i, i3) { // from class: X.05SG
                    public final int a;
                    public final int b;

                    {
                        this.a = i;
                        this.b = i3;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                        int iDp2px;
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                        if (layoutManager == null) {
                            return;
                        }
                        if (parent.getChildAdapterPosition(view) == layoutManager.getItemCount() - 1) {
                            iDp2px = 0;
                        } else {
                            iDp2px = UnitUtils.dp2px(this.b);
                        }
                        int i4 = this.a;
                        if (i4 != 0) {
                            if (i4 == 1) {
                                outRect.bottom = iDp2px;
                                return;
                            }
                            return;
                        }
                        outRect.right = iDp2px;
                    }
                });
            } else {
                this.d.setLayoutManager(new WrapLinearLayoutManager(this.b, 0));
                final int i4 = 12;
                this.d.addItemDecoration(new RecyclerView.ItemDecoration(i2, i4) { // from class: X.05SG
                    public final int a;
                    public final int b;

                    {
                        this.a = i2;
                        this.b = i4;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                        int iDp2px;
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                        if (layoutManager == null) {
                            return;
                        }
                        if (parent.getChildAdapterPosition(view) == layoutManager.getItemCount() - 1) {
                            iDp2px = 0;
                        } else {
                            iDp2px = UnitUtils.dp2px(this.b);
                        }
                        int i42 = this.a;
                        if (i42 != 0) {
                            if (i42 == 1) {
                                outRect.bottom = iDp2px;
                                return;
                            }
                            return;
                        }
                        outRect.right = iDp2px;
                    }
                });
            }
            this.d.setItemAnimator(new DefaultItemAnimator());
            AbstractC1363490lTc maskLayerOptionsAdapter = BusinessComponentServiceUtils.getMaskLayerOptionsAdapter(this.b);
            this.f = maskLayerOptionsAdapter;
            ((C1363710lTy) maskLayerOptionsAdapter).c = this.c;
            this.d.setAdapter(maskLayerOptionsAdapter);
            UnitUtils.dp2px(210.0d);
            UnitUtils.dp2px(60.0d);
            this.b.getResources().getDisplayMetrics();
        }
        s = false;
        if (QmiHandler.hasMessages2(this.f10090m, 1)) {
            QmiHandler.removeMessages2(this.f10090m, 1);
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.a, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat2.setDuration(150L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.i, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat3.setDuration(200L);
        if (this.q) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.i, "translationY", 0.0f, r);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.i, "translationY", r, 0.0f);
        }
        objectAnimatorOfFloat.setDuration(250L);
        if (!C1363470lTa.LIZJ) {
            objectAnimatorOfFloat.setInterpolator(new C1140190ffS());
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat);
        animatorSet.start();
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0lTY
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.a.d.setVisibility(8);
                this.a.e.setVisibility(8);
                this.a.j.setVisibility(8);
                this.a.l.setVisibility(8);
                this.a.k.setVisibility(8);
                this.a.setVisibility(8);
                super.onAnimationEnd(animator);
            }
        });
    }

    public void setActivity(Activity activity) {
        this.b = activity;
    }

    public void setInDislikeMode(boolean z) {
        this.p = z;
    }

    public void setListener(InterfaceC2166308Ty interfaceC2166308Ty) {
        this.c = interfaceC2166308Ty;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (this.p) {
            requestDisallowInterceptTouchEvent(true);
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            zOnTouchEvent = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.DisLikeAwemeLayout", "com_ss_android_ugc_aweme_feed_ui_DisLikeAwemeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (getVisibility() != 0) {
            return;
        }
        if (message != null && message.what == 1) {
            s = true;
            HasSimilarVideoResult hasSimilarVideoResult = this.n;
            if (hasSimilarVideoResult != null) {
                LIZIZ(this.n.getCover(), hasSimilarVideoResult.LJJLIIIJLJLI());
                this.n = null;
            } else if (this.o != null) {
                LIZIZ(null, false);
            }
        }
        Object obj = message.obj;
        if (obj instanceof Exception) {
            this.o = (Exception) obj;
            if (s) {
                LIZIZ(null, false);
                return;
            }
            return;
        }
        if (obj instanceof HasSimilarVideoResult) {
            HasSimilarVideoResult hasSimilarVideoResult2 = (HasSimilarVideoResult) obj;
            this.n = hasSimilarVideoResult2;
            if (s) {
                LIZIZ(this.n.getCover(), hasSimilarVideoResult2.LJJLIIIJLJLI());
                this.n = null;
            }
        }
    }

    public DisLikeAwemeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.q = true;
        this.b = context;
        boolean z = context instanceof Activity;
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "DisLikeAwemeLayout_<init>_mHandler");
        this.f10090m = weakHandler;
    }

    public final void LIZIZ(UrlModel urlModel, final boolean z) {
        s = false;
        if (z) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_from", (String) null);
            eventMapBuilder.appendParam("group_id", "");
            eventMapBuilder.appendParam("action_type", "show");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("similar_videos", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.DisLikeAwemeLayout", "com.ss.android.ugc.aweme.feed.ui.DisLikeAwemeLayout", "startShowResult", "(ZLcom/ss/android/ugc/aweme/base/model/UrlModel;)V", "0");
            if (urlModel != null) {
                FrescoHelper.LJIIJJI(urlModel, this.h);
            } else {
                this.h.setImageResource(R.drawable.__res_0x7f080ecf);
            }
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.j, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0lTZ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.b.j.setVisibility(8);
                if (z) {
                    this.b.l.setAlpha(0.0f);
                    this.b.l.setVisibility(0);
                } else {
                    this.b.k.setAlpha(0.0f);
                    this.b.k.setVisibility(0);
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        if (z) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.l, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat2.setDuration(200L);
            animatorSet.play(objectAnimatorOfFloat).before(objectAnimatorOfFloat2);
        } else {
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.k, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat3.setDuration(200L);
            animatorSet.play(objectAnimatorOfFloat).before(objectAnimatorOfFloat3);
        }
        animatorSet.start();
    }
}
