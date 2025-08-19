package com.ixigua.xgmediachooser.chooser.view.buckets;

import X.C0XNL;
import X.C1775640wCN;
import X.C1775760wCZ;
import X.InterfaceC1775750wCY;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MediaChooserBucketsRecyclerView extends RecyclerView {
    public C1775760wCZ a;

    public final void LJIJJLI() throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f010393);
        animationLoadAnimation.setInterpolator(new PathInterpolator(0.26f, 0.0f, 0.6f, 0.2f));
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0wCW
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                this.a.setVisibility(8);
            }
        });
        startAnimation(animationLoadAnimation);
    }

    public final void setBucketUpdatedListener(InterfaceC1775750wCY interfaceC1775750wCY) {
        C1775760wCZ c1775760wCZ = this.a;
        if (c1775760wCZ != null) {
            c1775760wCZ.b = interfaceC1775750wCY;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setBuckInfoList(List<C1775640wCN> list) {
        ArrayList arrayList;
        C1775760wCZ c1775760wCZ = this.a;
        if (c1775760wCZ != null) {
            if (list != null) {
                arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((C1775640wCN) obj).LIZIZ > 0) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
            c1775760wCZ.a = arrayList;
            c1775760wCZ.notifyDataSetChanged();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaChooserBucketsRecyclerView(Context context, AttributeSet attributes) {
        super(context, attributes);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        setLayoutManager(new LinearLayoutManager(context, 1, false));
        C1775760wCZ c1775760wCZ = new C1775760wCZ();
        this.a = c1775760wCZ;
        setAdapter(c1775760wCZ);
    }
}
