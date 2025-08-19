package com.ss.android.ugc.aweme.profile.tab.adapter.draftbox;

import X.AbstractC1331410kds;
import Y.ACListenerS46S0100000_9;
import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleKt;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.profile.tab.adapter.draftbox.DraftBoxViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DraftBoxViewHolder extends AbstractC1331410kds<AwemeDraft> {
    public final View f;
    public final boolean g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final View k;
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11843m;
    public final Lazy n;
    public LifecycleCoroutineScope o;

    @Override // X.InterfaceC1332560kfj
    public final void K0() {
    }

    public final Context k2() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Context) value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftBoxViewHolder(View view, boolean z) {
        View viewInflate;
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.f = view;
        this.g = z;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS840S0100000_9(this, 74));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS840S0100000_9(this, 75));
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS840S0100000_9(this, 76));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 77));
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ghh);
        if (viewStub != null) {
            viewStub.setLayoutResource(R.layout.__res_0x7f0d2bd1);
            viewInflate = viewStub.inflate();
        } else {
            viewInflate = null;
        }
        this.k = viewInflate;
    }

    public final void j2(final AwemeDraft awemeDraft, final int i, FragmentActivity fragmentActivity) {
        LifecycleCoroutineScope coroutineScope;
        Lifecycle lifecycle;
        if (fragmentActivity != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
            coroutineScope = LifecycleKt.getCoroutineScope(lifecycle);
        } else {
            coroutineScope = null;
        }
        this.o = coroutineScope;
        if (awemeDraft != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS46S0100000_9(this, 12));
            Worker.postMain(new Runnable(awemeDraft, i) { // from class: X.0GSG
                public CallbackRunnable _d_p;
                public final /* synthetic */ AwemeDraft b;

                /* JADX WARN: Removed duplicated region for block: B:57:0x011a  */
                /* JADX WARN: Removed duplicated region for block: B:61:0x0128  */
                /* JADX WARN: Removed duplicated region for block: B:65:0x013d  */
                /* JADX WARN: Removed duplicated region for block: B:69:0x014d  */
                /* JADX WARN: Removed duplicated region for block: B:83:0x0187  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 413
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0GSG.run():void");
                }
            });
            this.itemView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.0Wqg
                @Override // android.view.View.AccessibilityDelegate
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                    String string;
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setText(null);
                    DraftBoxViewHolder draftBoxViewHolder = this.LIZ;
                    if (draftBoxViewHolder.f11843m) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.LIZ.k2().getString(R.string.__res_0x7f11264d));
                        sb.append(',');
                        sb.append(this.LIZ.l);
                        sb.append("个草稿");
                        string = StringBuilderCache.release(sb);
                    } else {
                        string = draftBoxViewHolder.k2().getString(R.string.__res_0x7f11264d);
                        Intrinsics.checkNotNull(string);
                    }
                    info.setContentDescription(string);
                    info.setClassName(null);
                    info.setCollectionItemInfo(null);
                    info.setCheckable(false);
                    info.setChecked(false);
                    info.setEnabled(true);
                }
            });
        }
    }
}
