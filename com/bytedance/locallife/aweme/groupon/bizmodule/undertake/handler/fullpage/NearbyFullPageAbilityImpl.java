package com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.fullpage;

import X.C0IRL;
import X.C1002130c4m;
import X.C490510J5i;
import X.InterfaceC1178070geY;
import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.api.TriggerCloseHalfType;
import com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct;
import com.bytedance.locallife.groupon.basic.utils.MainThreadPostUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS548S0200000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes14.dex */
public final class NearbyFullPageAbilityImpl implements InterfaceC1178070geY {
    public final NearbyPageType LIZ;
    public final NearbyOpenSubPageStruct LIZIZ;
    public boolean LIZJ;

    @Override // X.InterfaceC1178070geY
    public final void LIZ() {
    }

    @Override // X.InterfaceC1178070geY
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1178070geY
    public final void LJFF() {
    }

    @Override // X.InterfaceC1178070geY
    public final void LJIIL() {
    }

    @Override // X.InterfaceC1178070geY
    public final void onClose() {
    }

    @Override // X.InterfaceC1178070geY
    public final void onCreated() {
    }

    @Override // X.InterfaceC1178070geY
    public final void onResume() {
    }

    @Override // X.InterfaceC1178070geY
    public final NearbyOpenSubPageStruct LJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1178070geY
    public final void LIZJ(TriggerCloseHalfType triggerType, boolean z) {
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
    }

    public NearbyFullPageAbilityImpl(NearbyOpenSubPageStruct nearbyOpenSubPageStruct, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = nearbyOpenSubPageStruct;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, android.view.ViewGroup, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, android.view.View, java.lang.Object] */
    @Override // X.InterfaceC1178070geY
    public final boolean LIZIZ(Activity activity, boolean z) {
        ?? r1;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.LIZJ) {
            return false;
        }
        this.LIZJ = true;
        ?? FindViewById = activity.findViewById(R.id.r00);
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        if (!(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) || (r1 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) == 0) {
            return false;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = r1;
        if (FindViewById != 0 && Intrinsics.areEqual(FindViewById.getParent(), (Object) r1)) {
            for (View view : ViewGroupKt.getChildren(r1)) {
                if (!Intrinsics.areEqual(view, (Object) FindViewById)) {
                    view.setVisibility(4);
                }
            }
            objectRef.element = FindViewById;
        }
        final C1002130c4m c1002130c4m = new C1002130c4m(objectRef, activity);
        final ALambdaS548S0200000_23 aLambdaS548S0200000_23 = new ALambdaS548S0200000_23(this, c1002130c4m, 11);
        if (!z) {
            aLambdaS548S0200000_23.invoke();
            return true;
        }
        C0IRL c0irl = new C0IRL() { // from class: X.0Jev
            @Override // X.C0IRL
            public final void LIZIZ() {
                c1002130c4m.actualClose();
            }

            @Override // X.C0IRL
            public final void LIZ() {
                final Function0<Unit> function0 = aLambdaS548S0200000_23;
                ((Handler) MainThreadPostUtils.LIZ.getValue()).post(new Runnable() { // from class: X.0JaQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        function0.invoke();
                    }
                });
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).setTag(R.id.r23, c0irl);
        C490510J5i.LIZIZ(activity, c0irl);
        activity.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        return true;
    }
}
