package com.ss.android.ugc.aweme.closefriends.moment3.page.component;

import X.AbstractC1403370mVw;
import X.C1299060jnh;
import X.C1403030mVO;
import X.C1405340mZ7;
import X.C508240Jpj;
import X.InterfaceC1404200mXH;
import Y.AObjectS166S0100000_29;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.MomentPageLoadMoreStatus;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentStageChangeEvent;
import com.ss.android.ugc.aweme.widget.SwipeBackLayout;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentPullWidgetComponent extends AbstractC1403370mVw {
    public C1299060jnh e;
    public final AObjectS166S0100000_29 f;

    /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIFFJFJJ() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel r0 = r6.LJIILIIL()
            X.03m5 r0 = r0.d41()
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentPageFloorFloorType r0 = com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentPageFloorFloorType.FEED
            r4 = 0
            if (r1 != r0) goto L91
            X.0jnh r2 = r6.e
            r5 = 0
            if (r2 == 0) goto L8f
            com.ss.android.ugc.aweme.widget.SwipeBackLayout r0 = r2.LIZIZ
            if (r0 == 0) goto L8d
            float r0 = r0.z
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
        L20:
            com.ss.android.ugc.aweme.widget.SwipeBackLayout r0 = r2.LIZIZ
            if (r0 == 0) goto L8b
            float r0 = r0.A
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
        L2a:
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
        L2e:
            r3 = 0
            if (r1 == 0) goto L87
            java.lang.Object r0 = r1.getFirst()
            java.lang.Float r0 = (java.lang.Float) r0
            if (r0 == 0) goto L87
            float r2 = r0.floatValue()
        L3d:
            java.lang.Object r0 = r1.getSecond()
            java.lang.Float r0 = (java.lang.Float) r0
            if (r0 == 0) goto L49
            float r3 = r0.floatValue()
        L49:
            X.0mVi r0 = r6.c
            X.0mVH r1 = r0.LJJLI()
            X.0FvX r0 = new X.0FvX
            r0.<init>(r5, r2, r3)
            boolean r0 = r1.uE(r0)
            r3 = 1
            if (r0 != 0) goto L91
            X.0mVH r0 = r6.LJJLI()
            X.03m4 r0 = r0.Zh()
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.aweme.closefriends.moment3.feed.model.MomentPageLoadMoreStatus r0 = com.ss.android.ugc.aweme.closefriends.moment3.feed.model.MomentPageLoadMoreStatus.LOADING_FINISH
            if (r1 != r0) goto L91
            X.0jnh r2 = r6.e
            if (r2 == 0) goto L86
            com.ss.android.ugc.aweme.widget.SwipeBackLayout$DragEdge r1 = com.ss.android.ugc.aweme.widget.SwipeBackLayout.DragEdge.BOTTOM
            java.lang.String r0 = "dragEdge"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r0 = r2.LIZJ()
            if (r0 == 0) goto L83
            com.ss.android.ugc.aweme.widget.SwipeBackLayout r0 = r2.LIZIZ
            if (r0 == 0) goto L83
            r0.setDragEdge(r1)
        L83:
            r2.LIZIZ(r3)
        L86:
            return
        L87:
            r2 = 0
            if (r1 == 0) goto L49
            goto L3d
        L8b:
            r0 = r5
            goto L2a
        L8d:
            r1 = r5
            goto L20
        L8f:
            r1 = r5
            goto L2e
        L91:
            X.0jnh r0 = r6.e
            if (r0 == 0) goto L86
            r0.LIZIZ(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.moment3.page.component.MomentPullWidgetComponent.LLIFFJFJJ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentPullWidgetComponent(C1405340mZ7 mExtHelper) {
        super(mExtHelper);
        Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
        this.f = new AObjectS166S0100000_29(this, 81);
    }

    @Override // X.AbstractC1403370mVw
    public final void LLI(LifecycleOwner lifecycleOwner) {
        MutableLiveData<MomentStageChangeEvent> mutableLiveData;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C1403030mVO c1403030mVOLIZIZ = LJIIIIZZ().LIZJ().LIZIZ();
        if (c1403030mVOLIZIZ != null && (mutableLiveData = c1403030mVOLIZIZ.a) != null) {
            mutableLiveData.observe(lifecycleOwner(), new C508240Jpj(new ALambdaS913S0100000_29(this, 258)));
        }
        LJIILIIL().ds().observe(lifecycleOwner(), new C508240Jpj(new ALambdaS913S0100000_29(this, 255)), true);
        LJJLI().Zh().observe(lifecycleOwner(), new C508240Jpj(new ALambdaS913S0100000_29(this, 256)));
        LJIILIIL().d41().observe(lifecycleOwner(), new C508240Jpj(new ALambdaS913S0100000_29(this, 257)));
    }

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        C1299060jnh c1299060jnh;
        SwipeBackLayout swipeBackLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AppCompatActivity appCompatActivityActivity = activity();
        if (appCompatActivityActivity != null) {
            c1299060jnh = new C1299060jnh(appCompatActivityActivity);
        } else {
            c1299060jnh = null;
        }
        this.e = c1299060jnh;
        if (c1299060jnh != null) {
            c1299060jnh.LIZ(new ALambdaS860S0100000_29(this, 192));
        }
        C1299060jnh c1299060jnh2 = this.e;
        if (c1299060jnh2 != null) {
            InterfaceC1404200mXH interfaceC1404200mXH = new InterfaceC1404200mXH() { // from class: X.0mX1
                @Override // X.InterfaceC1404200mXH
                public final boolean LIZ(float f, float f2, int i) {
                    if (!this.LIZ.LJJLI().uE(new C409920FvX(Integer.valueOf(i), f, f2)) && this.LIZ.LJJLI().Zh().getValue() == MomentPageLoadMoreStatus.LOADING_FINISH) {
                        return false;
                    }
                    return true;
                }
            };
            if (c1299060jnh2.LIZJ() && (swipeBackLayout = c1299060jnh2.LIZIZ) != null) {
                swipeBackLayout.setChildScrollableListener(interfaceC1404200mXH);
            }
        }
    }
}
