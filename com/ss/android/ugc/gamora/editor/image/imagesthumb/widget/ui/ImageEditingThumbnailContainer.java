package com.ss.android.ugc.gamora.editor.image.imagesthumb.widget.ui;

import X.C0S4R;
import X.C0SC6;
import X.C0SC9;
import X.C0SCA;
import X.C0SCC;
import X.C0SCE;
import X.C0SCF;
import X.C0SCL;
import X.C0SCN;
import X.C0SCO;
import X.C696830REw;
import X.C734710Sl8;
import X.C734720Sl9;
import X.C734770SlE;
import X.InterfaceC733950Sju;
import Y.AUListenerS202S0100000_17;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.interpolator.EaseOutInterpolator;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.transition.ITransition;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.gamora.editor.image.imagesthumb.main.ImageEditingThumbsViewModel;
import com.ss.android.ugc.gamora.editor.image.imagesthumb.widget.ui.ImageEditingThumbnailContainer;
import com.ss.android.ugc.gamora.editor.image.imagesthumb.widget.ui.ImagesThumbnailRecyclerView;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class ImageEditingThumbnailContainer extends FrameLayout {
    public final C0SCO A;
    public FrameLayout a;
    public ImagesThumbnailRecyclerView b;
    public FrameLayout c;
    public Function0<? extends InterfaceC733950Sju> d;
    public LinearLayout e;
    public LinearLayout f;
    public View g;
    public View h;
    public final C0SCE i;
    public C0SCL j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f13846m;
    public int n;
    public final Rect o;
    public final C0SCN p;
    public int q;
    public final float r;
    public C0SC9 s;

    /* renamed from: t, reason: collision with root package name */
    public C0SC6 f13847t;
    public Boolean u;
    public Vibrator v;
    public boolean w;
    public float x;
    public float y;
    public final ItemTouchHelper z;

    public final void setImageEditingThumbsViewModel(ImageEditingThumbsViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
    }

    public final C0SCE getAdapter() {
        return this.i;
    }

    public final int getCurItemPosition() {
        return this.n;
    }

    public final void setDeleteView(FrameLayout frameLayout) {
        this.a = frameLayout;
    }

    public final void setDisableAddImages(Boolean bool) {
        this.u = bool;
    }

    public final void setFakeItemViewContainer(FrameLayout frameLayout) {
        this.c = frameLayout;
    }

    public final void setStickerService(Function0<? extends InterfaceC733950Sju> function0) {
        this.d = function0;
    }

    public final void setMinItemCount(int i) {
        if (i <= 0) {
            return;
        }
        this.q = i;
    }

    public final void setOnImageItemDeletedListener(C0SC9 onImageItemDeletedListener) {
        Intrinsics.checkNotNullParameter(onImageItemDeletedListener, "onImageItemDeletedListener");
        this.s = onImageItemDeletedListener;
    }

    public final void setThumbsExpandAndCollapseListener(C0SC6 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f13847t = listener;
    }

    public final void setVibrator(Vibrator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.v = v;
    }

    public final void setOnActionCallback(C0SCC callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0SCE adapter = getAdapter();
        adapter.getClass();
        adapter.d = callback;
    }

    public final void setOnItemClickListener(C0SCA clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        C0SCE adapter = getAdapter();
        adapter.getClass();
        adapter.b = clickListener;
    }

    public final void setOnItemSwapListener(C0SCF swapListener) {
        Intrinsics.checkNotNullParameter(swapListener, "swapListener");
        C0SCE adapter = getAdapter();
        adapter.getClass();
        adapter.c = swapListener;
    }

    public final void LIZJ(final int i) {
        this.n = i;
        ImagesThumbnailRecyclerView imagesThumbnailRecyclerView = this.b;
        ImagesThumbnailRecyclerView imagesThumbnailRecyclerView2 = null;
        if (imagesThumbnailRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            imagesThumbnailRecyclerView = null;
        }
        imagesThumbnailRecyclerView.scrollToPosition(i);
        ImagesThumbnailRecyclerView imagesThumbnailRecyclerView3 = this.b;
        if (imagesThumbnailRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        } else {
            imagesThumbnailRecyclerView2 = imagesThumbnailRecyclerView3;
        }
        TimonTransmit.android_view_View_post(imagesThumbnailRecyclerView2, new Runnable() { // from class: X.0SCI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0SCE adapter = this.a.getAdapter();
                int i2 = i;
                adapter.notifyItemChanged(i2, Integer.valueOf(i2));
            }
        });
    }

    public final void setImageThumbsExpandHintVisible(boolean z) {
        LinearLayout linearLayout = null;
        if (z) {
            if (this.p.LIZ.getBoolean("av_image_thumbs_guide_view_visibility", true)) {
                LinearLayout linearLayout2 = this.f;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageThumbsExpandHint");
                } else {
                    linearLayout = linearLayout2;
                }
                linearLayout.setVisibility(0);
                this.p.LIZ.storeBoolean("av_image_thumbs_guide_view_visibility", false);
                return;
            }
            return;
        }
        LinearLayout linearLayout3 = this.f;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageThumbsExpandHint");
        } else {
            linearLayout = linearLayout3;
        }
        linearLayout.setVisibility(4);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [X.0SC2] */
    public final void LIZ(float f) {
        final C0SCL c0scl = null;
        if (f < 0.0f) {
            LinearLayout linearLayout = this.e;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerViewContainer");
                linearLayout = null;
            }
            if (linearLayout.getAlpha() == 0.0f) {
                setImageThumbsExpandHintVisible(false);
                setVisibility(0);
                LinearLayout linearLayout2 = this.e;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerViewContainer");
                    linearLayout2 = null;
                }
                linearLayout2.setVisibility(0);
                C0SC6 c0sc6 = this.f13847t;
                if (c0sc6 != null) {
                    c0sc6.LIZ(false);
                }
                C0SCL c0scl2 = this.j;
                if (c0scl2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("verticalViewTransition");
                } else {
                    c0scl = c0scl2;
                }
                final C696830REw c696830REw = new C696830REw();
                c0scl.LIZ.setAlpha(0.0f);
                TimonTransmit.android_view_View_post(c0scl.LIZ, new Runnable() { // from class: X.0SCJ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(c0scl.LIZJ);
                        duration.setInterpolator(new EaseOutInterpolator());
                        duration.addUpdateListener(new AUListenerS202S0100000_17(c0scl, 14));
                        final ITransition iTransition = c696830REw;
                        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0SCM
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                ITransition iTransition2 = iTransition;
                                if (iTransition2 != null) {
                                    iTransition2.onShowEnd();
                                }
                            }
                        });
                        duration.start();
                    }
                });
                return;
            }
            return;
        }
        LinearLayout linearLayout3 = this.e;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerViewContainer");
            linearLayout3 = null;
        }
        if (linearLayout3.getAlpha() != 1.0f) {
            return;
        }
        C0SCL c0scl3 = this.j;
        if (c0scl3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("verticalViewTransition");
        } else {
            c0scl = c0scl3;
        }
        final ?? r3 = new C696830REw() { // from class: X.0SC2
            @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
            public final void LIZ() {
                this.LIZ.setImageThumbsExpandHintVisible(true);
                LinearLayout linearLayout4 = this.LIZ.e;
                if (linearLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerViewContainer");
                    linearLayout4 = null;
                }
                linearLayout4.setVisibility(8);
                this.LIZ.setVisibility(8);
                C0SC6 c0sc62 = this.LIZ.f13847t;
                if (c0sc62 != null) {
                    c0sc62.LIZ(true);
                }
            }
        };
        c0scl.getClass();
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(c0scl.LIZLLL);
        duration.addUpdateListener(new AUListenerS202S0100000_17(c0scl, 13));
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0SCK
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ITransition iTransition = r3;
                if (iTransition != null) {
                    iTransition.LIZ();
                }
            }
        });
        duration.start();
    }

    public final boolean LIZIZ(MotionEvent motionEvent) {
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        ViewGroup viewGroupLJIJJ;
        float fLIZJ;
        C734710Sl8 c734710Sl8LJJIIZI;
        Function0<? extends InterfaceC733950Sju> function0 = this.d;
        ViewGroup viewGroupLJIJJ2 = null;
        if (function0 != null) {
            interfaceC733950SjuInvoke = function0.invoke();
        } else {
            interfaceC733950SjuInvoke = null;
        }
        float rawX = motionEvent.getRawX();
        float fLJFF = 0.0f;
        if (C0S4R.LIZ()) {
            if (interfaceC733950SjuInvoke != null && (c734710Sl8LJJIIZI = interfaceC733950SjuInvoke.LJJIIZI()) != null) {
                fLIZJ = c734710Sl8LJJIIZI.LJII(rawX);
            } else {
                fLIZJ = 0.0f;
            }
        } else {
            if (interfaceC733950SjuInvoke != null) {
                viewGroupLJIJJ = interfaceC733950SjuInvoke.LJIJJ();
            } else {
                viewGroupLJIJJ = null;
            }
            fLIZJ = C734770SlE.LIZJ(rawX, viewGroupLJIJJ);
        }
        float rawY = motionEvent.getRawY();
        if (C0S4R.LIZ()) {
            if (interfaceC733950SjuInvoke != null) {
                C734710Sl8 c734710Sl8LJJIIZI2 = interfaceC733950SjuInvoke.LJJIIZI();
                if (c734710Sl8LJJIIZI2 != null) {
                    C734720Sl9 c734720Sl9 = c734710Sl8LJJIIZI2.LIZIZ;
                    if (c734720Sl9 != null) {
                        fLJFF = c734720Sl9.LJII;
                    }
                    fLJFF = rawY - fLJFF;
                }
            } else {
                return false;
            }
        } else {
            if (interfaceC733950SjuInvoke != null) {
                viewGroupLJIJJ2 = interfaceC733950SjuInvoke.LJIJJ();
            }
            fLJFF = C734770SlE.LJFF(rawY, viewGroupLJIJJ2);
            if (interfaceC733950SjuInvoke == null) {
                return false;
            }
        }
        List<BaseSticker> listLJLLI = interfaceC733950SjuInvoke.LJLLI();
        if (listLJLLI != null) {
            if ((listLJLLI instanceof Collection) && listLJLLI.isEmpty()) {
                return false;
            }
            Iterator<T> it = listLJLLI.iterator();
            while (it.hasNext()) {
                if (((BaseSticker) it.next()).LJJLIL(fLIZJ, fLJFF)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r6.k
            if (r0 == 0) goto L58
            int r0 = r7.getAction()
            if (r0 == 0) goto L44
            r3 = 1
            if (r0 != r3) goto L58
            float r1 = r7.getX()
            float r0 = r6.x
            float r1 = r1 - r0
            float r2 = r7.getY()
            float r0 = r6.y
            float r2 = r2 - r0
            float r0 = r2 - r1
            float r1 = java.lang.Math.abs(r0)
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L58
            float r1 = java.lang.Math.abs(r2)
            int r0 = r6.f13846m
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L58
            r6.LIZ(r2)
        L39:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto L7c
            boolean r5 = r0.booleanValue()
            goto L5d
        L44:
            boolean r0 = r6.LIZIZ(r7)
            if (r0 == 0) goto L4c
            r3 = 0
            goto L39
        L4c:
            float r0 = r7.getX()
            r6.x = r0
            float r0 = r7.getY()
            r6.y = r0
        L58:
            boolean r3 = super.onInterceptTouchEvent(r7)
            goto L39
        L5d:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L6f
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L6f
            if (r0 == 0) goto L7b
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L6f
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L6f
            if (r0 == 0) goto L7b
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L6f
            return r5
        L6f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.ga.ed.ima.ima78.w.ui.ima79"
            java.lang.String r0 = "com_ss_android_ugc_gamora_editor_image_imagesthumb_widget_ui_ImageEditingThumbnailContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L7b:
            return r5
        L7c:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.image.imagesthumb.widget.ui.ImageEditingThumbnailContainer.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r6.k
            if (r0 == 0) goto L6d
            int r0 = r7.getAction()
            r3 = 1
            if (r0 == 0) goto L44
            if (r0 != r3) goto L6d
            float r1 = r7.getX()
            float r0 = r6.x
            float r1 = r1 - r0
            float r2 = r7.getY()
            float r0 = r6.y
            float r2 = r2 - r0
            float r0 = r2 - r1
            float r1 = java.lang.Math.abs(r0)
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L6d
            float r1 = java.lang.Math.abs(r2)
            int r0 = r6.f13846m
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L6d
            r6.LIZ(r2)
        L39:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto L91
            boolean r5 = r0.booleanValue()
            goto L72
        L44:
            float r0 = r7.getX()
            r6.x = r0
            float r0 = r7.getY()
            r6.y = r0
            com.ss.android.ugc.gamora.editor.image.imagesthumb.widget.ui.ImagesThumbnailRecyclerView r0 = r6.b
            if (r0 != 0) goto L5a
            java.lang.String r0 = "mRecyclerView"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        L5a:
            float r2 = r6.x
            float r1 = r6.y
            android.graphics.RectF r0 = r0.a
            boolean r0 = r0.contains(r2, r1)
            if (r0 == 0) goto L6d
            boolean r0 = r6.LIZIZ(r7)
            if (r0 != 0) goto L6d
            goto L39
        L6d:
            boolean r3 = super.onTouchEvent(r7)
            goto L39
        L72:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L84
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L84
            if (r0 == 0) goto L90
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L84
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L84
            if (r0 == 0) goto L90
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L84
            return r5
        L84:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.ga.ed.ima.ima78.w.ui.ima79"
            java.lang.String r0 = "com_ss_android_ugc_gamora_editor_image_imagesthumb_widget_ui_ImageEditingThumbnailContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L90:
            return r5
        L91:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.image.imagesthumb.widget.ui.ImageEditingThumbnailContainer.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditingThumbnailContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C0SCE c0sce = new C0SCE(this);
        this.i = c0sce;
        this.o = new Rect();
        this.p = new C0SCN();
        this.q = 2;
        this.r = 50.0f;
        this.z = new ItemTouchHelper(new ItemTouchHelper.Callback() { // from class: X.0SCG
            public boolean LIZJ;
            public boolean LIZLLL;

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                return ItemTouchHelper.Callback.makeMovementFlags(51, 0);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                this.LJ.getClass();
                ImageEditingThumbnailContainer imageEditingThumbnailContainer = this.LJ;
                if (imageEditingThumbnailContainer.l) {
                    FrameLayout frameLayout = imageEditingThumbnailContainer.A.LIZIZ.a;
                    if (frameLayout != null) {
                        frameLayout.setVisibility(4);
                    }
                    viewHolder.itemView.setVisibility(0);
                    ImageEditingThumbnailContainer imageEditingThumbnailContainer2 = this.LJ;
                    FrameLayout frameLayout2 = imageEditingThumbnailContainer2.c;
                    if (frameLayout2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout2, imageEditingThumbnailContainer2.h);
                    }
                    super.clearView(recyclerView, viewHolder);
                    if (this.LIZJ) {
                        if (this.LIZLLL) {
                            Context context2 = this.LJ.getContext();
                            String string = this.LJ.getResources().getString(R.string.__res_0x7f114dd1);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(this.LJ.q)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            CreativeStyleToastFactory.LIZJ(context2, str);
                            this.LJ.i.LLLLIL(viewHolder);
                            return;
                        }
                        return;
                    }
                } else {
                    int adapterPosition = viewHolder.getAdapterPosition();
                    ImagesThumbnailRecyclerView imagesThumbnailRecyclerView = this.LJ.b;
                    if (imagesThumbnailRecyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                        imagesThumbnailRecyclerView = null;
                    }
                    RecyclerView.Adapter adapter = imagesThumbnailRecyclerView.getAdapter();
                    if (adapter != null) {
                        adapter.notifyItemChanged(adapterPosition);
                    }
                }
                this.LJ.i.LLLLIL(viewHolder);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i) throws Throwable {
                ImageEditingThumbnailContainer imageEditingThumbnailContainer = this.LJ;
                if (imageEditingThumbnailContainer.l && i != 0 && viewHolder != null) {
                    C0SCO c0sco = imageEditingThumbnailContainer.A;
                    FrameLayout frameLayout = c0sco.LIZIZ.a;
                    Intrinsics.checkNotNull(frameLayout);
                    frameLayout.setVisibility(0);
                    FrameLayout frameLayout2 = c0sco.LIZIZ.a;
                    Intrinsics.checkNotNull(frameLayout2);
                    frameLayout2.setBackgroundColor(ResourcesCompat.getColor(c0sco.LIZIZ.getResources(), R.color.__res_0x7f060b7a, null));
                    FrameLayout frameLayout3 = c0sco.LIZIZ.a;
                    Intrinsics.checkNotNull(frameLayout3);
                    SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout3, R.id.s1__res_0x7f0a7d5f);
                    FrameLayout frameLayout4 = c0sco.LIZIZ.a;
                    Intrinsics.checkNotNull(frameLayout4);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout4, R.id.s2a);
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0833df);
                    lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                    lightenImageRequestBuilderLoad.into(smartImageView);
                    lightenImageRequestBuilderLoad.display();
                    if (textView != null) {
                        textView.setText(c0sco.LIZIZ.getResources().getText(R.string.__res_0x7f114dd2));
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id.lim);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    ImageEditingThumbnailContainer imageEditingThumbnailContainer2 = this.LJ;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(imageEditingThumbnailContainer2.getContext()), R.layout.__res_0x7f0d0288, imageEditingThumbnailContainer2, false);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(imageEditingThumbnailContainer2.getContext()), R.layout.__res_0x7f0d0289, imageEditingThumbnailContainer2, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
                    ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2.setVisibility(0);
                    SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.lim);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams());
                    Context context2 = imageEditingThumbnailContainer2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    int iDip2Px = (int) UIUtils.dip2Px(context2, imageEditingThumbnailContainer2.r);
                    Context context3 = imageEditingThumbnailContainer2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    int iDip2Px2 = (int) UIUtils.dip2Px(context3, imageEditingThumbnailContainer2.r);
                    Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTag();
                    Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.String");
                    AVFrescoHelper.bindImage(simpleDraweeView, Uri.fromFile(new File((String) tag)).toString(), iDip2Px, iDip2Px2);
                    viewGroup.setVisibility(4);
                    FrameLayout frameLayout5 = imageEditingThumbnailContainer2.c;
                    if (frameLayout5 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout5, imageEditingThumbnailContainer2.h);
                    }
                    FrameLayout frameLayout6 = imageEditingThumbnailContainer2.c;
                    if (frameLayout6 != null) {
                        frameLayout6.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    }
                    imageEditingThumbnailContainer2.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    this.LJ.LIZJ(viewHolder.getLayoutPosition());
                }
                C0SCE c0sce2 = this.LJ.i;
                if (viewHolder == null) {
                    return;
                }
                c0sce2.getClass();
                c0sce2.e = Integer.valueOf(viewHolder.getAdapterPosition());
                C0SCC c0scc = c0sce2.d;
                if (c0scc != null) {
                    c0scc.action();
                }
                C0SCO c0sco2 = this.LJ.A;
                c0sco2.getClass();
                int adapterPosition = viewHolder.getAdapterPosition();
                if (adapterPosition != -1) {
                    c0sco2.LIZ = Integer.valueOf(adapterPosition);
                }
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                Intrinsics.checkNotNullParameter(target, "target");
                C0SCE c0sce2 = this.LJ.i;
                c0sce2.getClass();
                int adapterPosition = viewHolder.getAdapterPosition();
                int adapterPosition2 = target.getAdapterPosition();
                ((ArrayList) c0sce2.a).add(adapterPosition2, ((ArrayList) c0sce2.a).remove(adapterPosition));
                c0sce2.notifyItemMoved(adapterPosition, adapterPosition2);
                C0SCF c0scf = c0sce2.c;
                if (c0scf != null) {
                    c0scf.LIZIZ();
                    return true;
                }
                return true;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v35, types: [android.widget.LinearLayout] */
            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void onChildDraw(Canvas c, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
                int i2;
                boolean z2;
                SmartImageView smartImageView;
                boolean z3;
                Intrinsics.checkNotNullParameter(c, "c");
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                if (z) {
                    this.LJ.getClass();
                }
                ImageEditingThumbnailContainer imageEditingThumbnailContainer = this.LJ;
                if (imageEditingThumbnailContainer.l) {
                    TextView textView = null;
                    if (z) {
                        View view = imageEditingThumbnailContainer.h;
                        if (view != null && view.getParent() != null) {
                            viewHolder.itemView.setVisibility(4);
                            View view2 = this.LJ.h;
                            if (view2 != null) {
                                view2.setVisibility(0);
                            }
                        }
                        View view3 = this.LJ.h;
                        if (view3 != null) {
                            view3.setScaleX(1.2f);
                        }
                        View view4 = this.LJ.h;
                        if (view4 != null) {
                            view4.setScaleY(1.2f);
                        }
                    } else {
                        View view5 = imageEditingThumbnailContainer.h;
                        if (view5 != null) {
                            view5.setScaleX(1.0f);
                        }
                        View view6 = this.LJ.h;
                        if (view6 != null) {
                            view6.setScaleY(1.0f);
                        }
                        if (this.LIZJ && !this.LIZLLL) {
                            this.LJ.getClass();
                            C0SCO c0sco = this.LJ.A;
                            c0sco.getClass();
                            Integer num = c0sco.LIZ;
                            if (num != null) {
                                int iIntValue = num.intValue();
                                int layoutPosition = viewHolder.getLayoutPosition();
                                ImageEditingThumbnailContainer imageEditingThumbnailContainer2 = c0sco.LIZIZ;
                                if (layoutPosition == imageEditingThumbnailContainer2.i.getItemCount() - 1) {
                                    i2 = layoutPosition - 1;
                                } else {
                                    i2 = layoutPosition;
                                }
                                imageEditingThumbnailContainer2.n = i2;
                                C0SCE c0sce2 = c0sco.LIZIZ.i;
                                ((ArrayList) c0sce2.a).remove(layoutPosition);
                                c0sce2.notifyDataSetChanged();
                                ImageEditingThumbnailContainer imageEditingThumbnailContainer3 = c0sco.LIZIZ;
                                imageEditingThumbnailContainer3.LIZJ(imageEditingThumbnailContainer3.n);
                                C0SC9 c0sc9 = c0sco.LIZIZ.s;
                                if (c0sc9 != null) {
                                    c0sc9.LIZ(iIntValue);
                                }
                                FrameLayout frameLayout = c0sco.LIZIZ.a;
                                if (frameLayout != null) {
                                    frameLayout.setVisibility(4);
                                }
                                ImageEditingThumbnailContainer imageEditingThumbnailContainer4 = c0sco.LIZIZ;
                                ?? r0 = imageEditingThumbnailContainer4.e;
                                if (r0 == 0) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerViewContainer");
                                } else {
                                    textView = r0;
                                }
                                TimonTransmit.android_view_View_post(textView, new C0SC1(imageEditingThumbnailContainer4));
                            }
                            ImageEditingThumbnailContainer imageEditingThumbnailContainer5 = this.LJ;
                            FrameLayout frameLayout2 = imageEditingThumbnailContainer5.c;
                            if (frameLayout2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout2, imageEditingThumbnailContainer5.h);
                                return;
                            }
                            return;
                        }
                    }
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewHolder.itemView, iArr);
                    float measuredWidth = iArr[0] + (viewHolder.itemView.getMeasuredWidth() / 2.0f);
                    float measuredHeight = iArr[1] + (viewHolder.itemView.getMeasuredHeight() / 2.0f);
                    ImageEditingThumbnailContainer imageEditingThumbnailContainer6 = this.LJ;
                    int[] iArr2 = new int[2];
                    FrameLayout frameLayout3 = imageEditingThumbnailContainer6.a;
                    Intrinsics.checkNotNull(frameLayout3);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(frameLayout3, iArr2);
                    int i3 = iArr2[0];
                    int i4 = iArr2[1];
                    FrameLayout frameLayout4 = imageEditingThumbnailContainer6.a;
                    Intrinsics.checkNotNull(frameLayout4);
                    int measuredWidth2 = frameLayout4.getMeasuredWidth() + i3;
                    FrameLayout frameLayout5 = imageEditingThumbnailContainer6.a;
                    Intrinsics.checkNotNull(frameLayout5);
                    int measuredHeight2 = frameLayout5.getMeasuredHeight() + i4;
                    if (measuredHeight >= i4 && measuredHeight <= measuredHeight2 && measuredWidth >= i3 && measuredWidth <= measuredWidth2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        if (z) {
                            this.LIZJ = true;
                            if (this.LJ.getAdapter().getItemCount() <= this.LJ.q) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            this.LIZLLL = z3;
                        }
                        if (!this.LIZLLL) {
                            C0SCO c0sco2 = this.LJ.A;
                            FrameLayout frameLayout6 = c0sco2.LIZIZ.a;
                            Intrinsics.checkNotNull(frameLayout6);
                            frameLayout6.setBackgroundColor(ResourcesCompat.getColor(c0sco2.LIZIZ.getResources(), R.color.__res_0x7f060b79, null));
                            FrameLayout frameLayout7 = c0sco2.LIZIZ.a;
                            Intrinsics.checkNotNull(frameLayout7);
                            SmartImageView smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout7, R.id.s1__res_0x7f0a7d5f);
                            FrameLayout frameLayout8 = c0sco2.LIZIZ.a;
                            Intrinsics.checkNotNull(frameLayout8);
                            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout8, R.id.s2a);
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0833e0);
                            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                            lightenImageRequestBuilderLoad.into(smartImageView2);
                            lightenImageRequestBuilderLoad.display();
                            Intrinsics.checkNotNull(textView2);
                            textView2.setText(c0sco2.LIZIZ.getResources().getText(R.string.__res_0x7f114dd3));
                        }
                    } else {
                        if (z) {
                            this.LIZJ = false;
                        }
                        C0SCO c0sco3 = this.LJ.A;
                        FrameLayout frameLayout9 = c0sco3.LIZIZ.a;
                        Intrinsics.checkNotNull(frameLayout9);
                        frameLayout9.setBackgroundColor(ResourcesCompat.getColor(c0sco3.LIZIZ.getResources(), R.color.__res_0x7f060b7a, null));
                        FrameLayout frameLayout10 = c0sco3.LIZIZ.a;
                        if (frameLayout10 != null) {
                            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout10, R.id.s1__res_0x7f0a7d5f);
                        } else {
                            smartImageView = null;
                        }
                        FrameLayout frameLayout11 = c0sco3.LIZIZ.a;
                        if (frameLayout11 != null) {
                            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout11, R.id.s2a);
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.__res_0x7f0833df);
                        lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
                        lightenImageRequestBuilderLoad2.into(smartImageView);
                        lightenImageRequestBuilderLoad2.display();
                        if (textView != null) {
                            textView.setText(c0sco3.LIZIZ.getResources().getText(R.string.__res_0x7f114dd2));
                        }
                    }
                    super.onChildDraw(c, recyclerView, viewHolder, f, f2, i, z);
                    if (!this.LJ.o.contains(iArr[0], iArr[1])) {
                        ImageEditingThumbnailContainer imageEditingThumbnailContainer7 = this.LJ;
                        if (!imageEditingThumbnailContainer7.w) {
                            Vibrator vibrator = imageEditingThumbnailContainer7.v;
                            if (vibrator != null) {
                                try {
                                    vibrator.vibrate(30L);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.ima.ima78.w.ui.ima79", "vib1", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                            this.LJ.w = true;
                            return;
                        }
                        return;
                    }
                    ImageEditingThumbnailContainer imageEditingThumbnailContainer8 = this.LJ;
                    imageEditingThumbnailContainer8.w = false;
                    View view7 = imageEditingThumbnailContainer8.h;
                    if (view7 != null) {
                        view7.setX(imageEditingThumbnailContainer8.getLeft() + viewHolder.itemView.getX() + UIUtils.dip2Px(16.0f));
                    }
                    View view8 = this.LJ.h;
                    if (view8 != null) {
                        view8.setY(r0.getTop() + viewHolder.itemView.getY() + UIUtils.dip2Px(28.0f));
                        return;
                    }
                    return;
                }
                Context context2 = imageEditingThumbnailContainer.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                float fDip2Px = UIUtils.dip2Px(context2, 8.0f);
                if (z) {
                    viewHolder.itemView.setScaleX(1.2f);
                    viewHolder.itemView.setScaleY(1.2f);
                } else {
                    viewHolder.itemView.setScaleX(1.0f);
                    viewHolder.itemView.setScaleY(1.0f);
                }
                if (f2 <= fDip2Px) {
                    fDip2Px = -fDip2Px;
                    if (f2 >= fDip2Px) {
                        fDip2Px = f2;
                    }
                }
                super.onChildDraw(c, recyclerView, viewHolder, f, fDip2Px, i, z);
            }
        });
        this.A = new C0SCO(this);
        final View viewInflate = FrameLayout.inflate(getContext(), R.layout.__res_0x7f0d028c, this);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d0289, this, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.lh7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.lh8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        LinearLayout linearLayout = this.e;
        ImagesThumbnailRecyclerView imagesThumbnailRecyclerView = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerViewContainer");
            linearLayout = null;
        }
        this.j = new C0SCL(linearLayout, (int) UIUtils.dip2Px(50.0f));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.lit);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ImagesThumbnailRecyclerView imagesThumbnailRecyclerView2 = (ImagesThumbnailRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.b = imagesThumbnailRecyclerView2;
        if (imagesThumbnailRecyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            imagesThumbnailRecyclerView2 = null;
        }
        imagesThumbnailRecyclerView2.setItemViewCacheSize(35);
        ImagesThumbnailRecyclerView imagesThumbnailRecyclerView3 = this.b;
        if (imagesThumbnailRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            imagesThumbnailRecyclerView3 = null;
        }
        imagesThumbnailRecyclerView3.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.08mj
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildAdapterPosition(view) == -1) {
                    return;
                }
                Context context2 = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                int iDip2Px = (int) UIUtils.dip2Px(context2, 8.0f);
                Context context3 = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                int iDip2Px2 = (int) UIUtils.dip2Px(context3, 0.0f);
                Context context4 = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                outRect.set(0, iDip2Px2, iDip2Px, (int) UIUtils.dip2Px(context4, 16.0f));
            }
        });
        ImagesThumbnailRecyclerView imagesThumbnailRecyclerView4 = this.b;
        if (imagesThumbnailRecyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            imagesThumbnailRecyclerView4 = null;
        }
        imagesThumbnailRecyclerView4.setAdapter(c0sce);
        ImagesThumbnailRecyclerView imagesThumbnailRecyclerView5 = this.b;
        if (imagesThumbnailRecyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        } else {
            imagesThumbnailRecyclerView = imagesThumbnailRecyclerView5;
        }
        imagesThumbnailRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.f13846m = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        TimonTransmit.android_view_View_post(viewInflate, new Runnable() { // from class: X.0SCH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ImageEditingThumbnailContainer imageEditingThumbnailContainer = this.a;
                imageEditingThumbnailContainer.o.set(0, UIUtils.getScreenHeight(imageEditingThumbnailContainer.getContext()) - ((int) UIUtils.dip2Px(210.0f)), viewInflate.getRight() - ((int) UIUtils.dip2Px(56.0f)), UIUtils.getScreenHeight(this.a.getContext()));
            }
        });
    }
}
