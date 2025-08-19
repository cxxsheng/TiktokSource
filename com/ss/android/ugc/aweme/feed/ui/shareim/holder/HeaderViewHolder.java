package com.ss.android.ugc.aweme.feed.ui.shareim.holder;

import X.C1065603zP;
import X.C976403l1;
import X.InterfaceC1064403zD;
import X.InterpolatorC836940Wld;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class HeaderViewHolder extends C1065603zP {
    public final View d;

    @Override // X.C1065603zP
    public final void j2(LifecycleOwner lifecycleOwner) {
        this.b = lifecycleOwner;
        KeyEvent.Callback callback = this.d;
        if ((callback instanceof InterfaceC1064403zD) && lifecycleOwner != null) {
            ((InterfaceC1064403zD) callback).LIZIZ(lifecycleOwner);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HeaderViewHolder(View headerView) {
        super(headerView);
        Intrinsics.checkNotNullParameter(headerView, "headerView");
        this.d = headerView;
        if (headerView instanceof InterfaceC1064403zD) {
            InterfaceC1064403zD interfaceC1064403zD = (InterfaceC1064403zD) headerView;
            interfaceC1064403zD.LIZ(new Function4<View, Boolean, Runnable, String, Unit>() { // from class: com.ss.android.ugc.aweme.feed.ui.shareim.holder.HeaderViewHolder.1
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(View view, Boolean bool, Runnable runnable, String str) {
                    View view2 = view;
                    Intrinsics.checkNotNullParameter(view2, "view");
                    HeaderViewHolder.this.i2(view2, bool.booleanValue(), runnable);
                    return Unit.INSTANCE;
                }
            });
            interfaceC1064403zD.LIZJ(new Function4<View, Boolean, Boolean, AnimatorListenerAdapter, Unit>() { // from class: com.ss.android.ugc.aweme.feed.ui.shareim.holder.HeaderViewHolder.2
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(View view, Boolean bool, Boolean bool2, AnimatorListenerAdapter animatorListenerAdapter) {
                    View view2 = view;
                    boolean zBooleanValue = bool.booleanValue();
                    boolean zBooleanValue2 = bool2.booleanValue();
                    AnimatorListenerAdapter animatorListenerAdapter2 = animatorListenerAdapter;
                    if (view2 != null) {
                        HeaderViewHolder holder = HeaderViewHolder.this;
                        if (zBooleanValue2) {
                            InterpolatorC836940Wld interpolatorC836940Wld = C976403l1.LIZ;
                            Intrinsics.checkNotNullParameter(holder, "holder");
                            if (C976403l1.LIZIZ.isRunning()) {
                                C976403l1.LIZIZ.cancel();
                            }
                            if (zBooleanValue) {
                                view2.setVisibility(0);
                                Animator animatorLIZIZ = C976403l1.LIZIZ(holder);
                                if (animatorListenerAdapter2 != null) {
                                    TimonTransmit.android_animation_Animator_addListener(animatorLIZIZ, animatorListenerAdapter2);
                                }
                                C976403l1.LIZ(CollectionsKt__CollectionsKt.mutableListOf(animatorLIZIZ, ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.ALPHA, 1.0f)));
                            } else {
                                view2.setVisibility(0);
                                view2.setAlpha(1.0f);
                            }
                        } else {
                            InterpolatorC836940Wld interpolatorC836940Wld2 = C976403l1.LIZ;
                            Intrinsics.checkNotNullParameter(holder, "holder");
                            if (C976403l1.LIZIZ.isRunning()) {
                                C976403l1.LIZIZ.cancel();
                            }
                            if (zBooleanValue) {
                                view2.setVisibility(8);
                                Animator animatorLIZIZ2 = C976403l1.LIZIZ(holder);
                                if (animatorListenerAdapter2 != null) {
                                    TimonTransmit.android_animation_Animator_addListener(animatorLIZIZ2, animatorListenerAdapter2);
                                }
                                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.ALPHA, 0.0f);
                                view2.setVisibility(0);
                                C976403l1.LIZ(CollectionsKt__CollectionsKt.mutableListOf(objectAnimatorOfFloat, animatorLIZIZ2));
                            } else {
                                view2.setVisibility(8);
                                view2.setAlpha(0.0f);
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
