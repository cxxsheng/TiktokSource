package com.ss.android.ugc.aweme.profile.tab.adapter.draftbox;

import X.AbstractC1331410kds;
import Y.ACListenerS46S0100000_9;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleKt;
import com.GlobalProxyLancet;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.tab.adapter.awemelist.widget.FixRatioRoundFrameLayout;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SingleDraftBoxViewHolder extends AbstractC1331410kds<AwemeDraft> {
    public final View f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f11845m;
    public View n;
    public ImageView o;
    public final Lazy p;
    public LifecycleCoroutineScope q;

    @Override // X.InterfaceC1332560kfj
    public final void K0() {
    }

    public final Context k2() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Context) value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleDraftBoxViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.f = view;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS840S0100000_9(this, 81));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS840S0100000_9(this, 82));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS840S0100000_9(this, 84));
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS840S0100000_9(this, 85));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS840S0100000_9(this, 80));
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS840S0100000_9(this, 86));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 83));
    }

    public final void j2(final AwemeDraft awemeDraft, final int i, FragmentActivity fragmentActivity) {
        LifecycleCoroutineScope coroutineScope;
        Lifecycle lifecycle;
        if (fragmentActivity != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
            coroutineScope = LifecycleKt.getCoroutineScope(lifecycle);
        } else {
            coroutineScope = null;
        }
        this.q = coroutineScope;
        if (awemeDraft != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS46S0100000_9(this, 13));
            this.itemView.setContentDescription(k2().getString(R.string.__res_0x7f11264d));
            FixRatioRoundFrameLayout fixRatioRoundFrameLayout = (FixRatioRoundFrameLayout) this.l.getValue();
            if (fixRatioRoundFrameLayout != null) {
                fixRatioRoundFrameLayout.setRadius(DuxUnitExtensionKt.LJ(4));
            }
            TextView textView = (TextView) this.i.getValue();
            if (textView != null) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                textView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(12));
            }
            TextView textView2 = (TextView) this.j.getValue();
            if (textView2 != null) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                textView2.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(14));
            }
            ProfileLargeFontModeUtil.LIZ.getClass();
            if (ProfileLargeFontModeUtil.LJIL()) {
                View view = (View) this.l.getValue();
                if (view != null) {
                    int iLJIILL = ProfileLargeFontModeUtil.LJIILL(96);
                    Lazy lazy = PandaViewUtils.LIZ;
                    PandaViewUtils.LJIILLIIL(-1, iLJIILL, view);
                }
                View view2 = (View) this.k.getValue();
                if (view2 != null) {
                    PandaViewUtils.LJIILLIIL(ProfileLargeFontModeUtil.LJIILL(28), -1, view2);
                }
            }
            Worker.postMain(new Runnable(awemeDraft, i) { // from class: X.0GSE
                public CallbackRunnable _d_p;
                public final /* synthetic */ AwemeDraft b;

                /* JADX WARN: Removed duplicated region for block: B:36:0x007c  */
                /* JADX WARN: Removed duplicated region for block: B:38:0x0096  */
                /* JADX WARN: Removed duplicated region for block: B:40:0x009a  */
                /* JADX WARN: Removed duplicated region for block: B:42:0x00d4  */
                /* JADX WARN: Removed duplicated region for block: B:46:0x00e0  */
                /* JADX WARN: Removed duplicated region for block: B:64:0x0187  */
                /* JADX WARN: Removed duplicated region for block: B:66:0x018f  */
                /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() throws java.lang.Throwable {
                    /*
                        Method dump skipped, instructions count: 414
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0GSE.run():void");
                }
            });
        }
    }
}
