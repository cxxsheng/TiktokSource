package com.ss.android.ugc.aweme.feed.danmaku;

import X.AbstractC2339708zQ;
import X.C0X9Y;
import X.C0XAI;
import X.C1743760vMx;
import Y.AObjectS158S0100000_20;
import Y.AObserverS242S0100000_12;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.o.common.alphavideo.AlphaVideoView;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DanmakuActivityLayerPresenter extends AbstractC2339708zQ {
    public C0XAI b;
    public ViewGroup c;
    public volatile AlphaVideoView d;
    public boolean e;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        AlphaVideoView alphaVideoView = this.d;
        if (alphaVideoView != null) {
            ViewExtensionsKt.makeGone(alphaVideoView);
        }
        AlphaVideoView alphaVideoView2 = this.d;
        if (alphaVideoView2 != null) {
            alphaVideoView2.LIZJ();
        }
        this.e = false;
        super.onUnBind();
    }

    @Override // X.AbstractC2339708zQ
    public final void T(C0XAI model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.b = model;
        this.c = (ViewGroup) getQuery().find(R.id.fm2).viewNullable();
    }

    public static C1743760vMx U(File file) {
        File file2 = new File(file, "config.json");
        File file3 = new File(file, "output.mp4");
        if (file2.exists() && file3.exists()) {
            return new C1743760vMx(file3.getAbsolutePath(), file2.getAbsolutePath());
        }
        return null;
    }

    @Override // X.AbstractC2339708zQ
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ((C0X9Y) ViewModelProviders.of(fragment).get(C0X9Y.class)).c.observe(getQContext().lifecycleOwner(), new AObserverS242S0100000_12(this, 1), false);
        ((C0X9Y) ViewModelProviders.of(fragment).get(C0X9Y.class)).d.observe(getQContext().lifecycleOwner(), new AObserverS242S0100000_12(this, 2));
        final ALambdaS904S0100000_20 aLambdaS904S0100000_20 = new ALambdaS904S0100000_20(this, 129);
        C0XAI c0xai = this.b;
        if (c0xai != null) {
            c0xai.wA0(getQContext().lifecycleOwner(), new Observer() { // from class: X.01WP
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    if (!((Boolean) obj).booleanValue()) {
                        aLambdaS904S0100000_20.invoke(Unit.INSTANCE);
                    }
                }
            });
        }
        C0XAI c0xai2 = this.b;
        if (c0xai2 != null) {
            c0xai2.vR(getQContext().lifecycleOwner(), new AObjectS158S0100000_20((Function1) aLambdaS904S0100000_20, 21));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object V(X.C848190X9a r7, kotlin.coroutines.Continuation<? super X.C1743760vMx> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.feed.danmaku.DanmakuActivityLayerPresenter$alphaVideoTestLoader$1
            if (r0 == 0) goto L4b
            r5 = r8
            com.ss.android.ugc.aweme.feed.danmaku.DanmakuActivityLayerPresenter$alphaVideoTestLoader$1 r5 = (com.ss.android.ugc.aweme.feed.danmaku.DanmakuActivityLayerPresenter$alphaVideoTestLoader$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4b
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L25
            if (r0 != r3) goto L59
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            if (r1 == 0) goto L51
            return r1
        L25:
            kotlin.ResultKt.throwOnFailure(r1)
            java.io.File r2 = new java.io.File
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r6.getQContext()
            android.content.Context r0 = r0.context()
            java.io.File r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r0)
            X.0Kfm r0 = r7.LIZ
            java.lang.String r0 = r0.LIZIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r2.<init>(r1, r0)
            r5.label = r3
            X.0vMx r1 = U(r2)
            if (r1 != r4) goto L22
            return r4
        L4b:
            com.ss.android.ugc.aweme.feed.danmaku.DanmakuActivityLayerPresenter$alphaVideoTestLoader$1 r5 = new com.ss.android.ugc.aweme.feed.danmaku.DanmakuActivityLayerPresenter$alphaVideoTestLoader$1
            r5.<init>(r6, r8)
            goto L12
        L51:
            java.util.concurrent.CancellationException r1 = new java.util.concurrent.CancellationException
            java.lang.String r0 = "Test File Not Found"
            r1.<init>(r0)
            throw r1
        L59:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.DanmakuActivityLayerPresenter.V(X.0X9a, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
