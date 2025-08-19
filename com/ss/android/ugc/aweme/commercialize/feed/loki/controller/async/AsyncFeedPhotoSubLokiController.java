package com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async;

import X.AbstractC1673680tXv;
import X.C08OV;
import X.C146D;
import X.C1572910qvO;
import X.C1673100tWz;
import X.C1673220tXB;
import X.C1673720tXz;
import X.C1673740tY1;
import X.C1673790tY6;
import X.C1673830tYA;
import X.C951690alQ;
import X.C961880b1r;
import X.InterfaceC1673490tXc;
import X.InterfaceC21510018zv;
import Y.AObjectS86S0200000_31;
import Y.AObjectS87S0200000_33;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class AsyncFeedPhotoSubLokiController extends AbstractC1673680tXv {
    public final Handler d;
    public final ConcurrentHashMap<Runnable, C961880b1r> e;
    public final AObjectS87S0200000_33 f;
    public final AObjectS86S0200000_31 g;

    @Override // X.AbstractC1673680tXv
    public final boolean LJIIIIZZ(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        return true;
    }

    @Override // X.AbstractC1673680tXv
    public final void LJ(InterfaceC21510018zv lokiComponent) throws JSONException {
        C1673830tYA<Boolean> c1673830tYA;
        C1572910qvO c1572910qvO;
        QArchLiveData<C1673100tWz> qArchLiveData;
        IComponentView iComponentViewLJIIJ;
        C1572910qvO c1572910qvO2;
        QArchLiveData<C1673100tWz> qArchLiveData2;
        C1673100tWz value;
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        C1673740tY1 c1673740tY1LIZ = C08OV.LIZ(this.a.getFragment(), 6);
        if (c1673740tY1LIZ != null && (c1673830tYA = c1673740tY1LIZ.d) != null && Intrinsics.areEqual(c1673830tYA.getValue(), Boolean.TRUE)) {
            JSONObject jSONObjectLIZIZ = null;
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(this.a.getFragment(), null, true);
            if (viewModelProviderLIZ != null && (c1572910qvO = (C1572910qvO) viewModelProviderLIZ.get(C1572910qvO.class)) != null && (qArchLiveData = c1572910qvO.x) != null && qArchLiveData.getValue() != null && (iComponentViewLJIIJ = lokiComponent.LJIIJ()) != null) {
                ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(this.a.getFragment(), null, true);
                if (viewModelProviderLIZ2 != null && (c1572910qvO2 = (C1572910qvO) viewModelProviderLIZ2.get(C1572910qvO.class)) != null && (qArchLiveData2 = c1572910qvO2.x) != null && (value = qArchLiveData2.getValue()) != null) {
                    jSONObjectLIZIZ = value.LIZIZ();
                }
                iComponentViewLJIIJ.sendEvent("onPageChangeEvent", jSONObjectLIZIZ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // X.AbstractC1673680tXv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(final X.InterfaceC21510018zv r11) {
        /*
            r10 = this;
            java.lang.String r0 = "lokiComponent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.bytedance.ies.android.loki_api.model.LokiComponentData r0 = r11.LJIIIZ()
            java.util.Map r1 = r0.getHostData()
            r9 = 0
            if (r1 == 0) goto L23
            java.lang.String r0 = "loki_ignore_show_seconds"
            java.lang.Object r1 = r1.get(r0)
            boolean r0 = r1 instanceof java.lang.Boolean
            if (r0 == 0) goto L23
        L1a:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L25
            return
        L23:
            r1 = r9
            goto L1a
        L25:
            com.bytedance.ies.android.loki_api.model.LokiComponentData r0 = r11.LJIIIZ()
            java.util.Map r2 = r0.getHostData()
            java.lang.String r8 = "1"
            java.lang.String r7 = "java/lang/Throwable"
            java.lang.String r6 = "olokcom2stlo"
            java.lang.String r5 = "c.s.a.u.aw.com1.f.lok.con2.asy.asy9"
            if (r2 == 0) goto L84
            java.lang.String r1 = "valid_show_position"
            java.lang.Object r0 = r2.get(r1)
            if (r0 == 0) goto L84
            java.lang.Object r1 = r2.get(r1)     // Catch: java.lang.Throwable -> L56
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Number"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)     // Catch: java.lang.Throwable -> L56
            java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.lang.Throwable -> L56
            int r0 = r1.intValue()     // Catch: java.lang.Throwable -> L56
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L56
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L56
            goto L61
        L56:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r2)
        L61:
            r0 = -1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto L6d
            r2 = r1
        L6d:
            java.lang.Number r2 = (java.lang.Number) r2
            int r3 = r2.intValue()
            if (r3 < 0) goto L84
            X.0tXY r2 = new X.0tXY
            r2.<init>()
            java.util.concurrent.ConcurrentHashMap<java.lang.Runnable, X.0b1r> r1 = r10.e
            X.0b1r r0 = new X.0b1r
            r0.<init>(r3)
            r1.put(r2, r0)
        L84:
            X.146D r0 = r10.a
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r0.getAweme()
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJL(r4)
            if (r0 == 0) goto Lcc
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lb1
            r2.<init>()     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r1 = "video_count"
            if (r4 == 0) goto Laa
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r4.images     // Catch: java.lang.Throwable -> Lb1
            if (r0 == 0) goto Laa
            int r0 = r0.size()     // Catch: java.lang.Throwable -> Lb1
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Lb1
        Laa:
            r2.put(r1, r9)     // Catch: java.lang.Throwable -> Lb1
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> Lb1
            goto Lbc
        Lb1:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r2)
        Lbc:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r2)
            if (r0 == 0) goto Lc7
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
        Lc7:
            java.lang.String r0 = "slides_video_info"
            r3.put(r0, r2)
        Lcc:
            r11.setGlobalProps(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncFeedPhotoSubLokiController.LJI(X.18zv):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    @Override // X.AbstractC1673680tXv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.InterfaceC374620Efh r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncFeedPhotoSubLokiController$onLifecycle$1
            if (r0 == 0) goto L62
            r4 = r7
            com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncFeedPhotoSubLokiController$onLifecycle$1 r4 = (com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncFeedPhotoSubLokiController$onLifecycle$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L62
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L52
            if (r1 != r0) goto L68
            java.lang.Object r6 = r4.L$1
            X.0Efh r6 = (X.InterfaceC374620Efh) r6
            java.lang.Object r1 = r4.L$0
            com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncFeedPhotoSubLokiController r1 = (com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncFeedPhotoSubLokiController) r1
            kotlin.ResultKt.throwOnFailure(r3)
        L2a:
            boolean r0 = r6 instanceof X.C1673460tXZ
            if (r0 == 0) goto L3e
            Y.AObjectS86S0200000_31 r1 = r1.g
            X.0tXZ r6 = (X.C1673460tXZ) r6
            int r0 = r6.LIZ
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            r1.onChanged(r0)
        L3b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3e:
            boolean r0 = r6 instanceof X.C215149191s
            if (r0 == 0) goto L48
            java.util.concurrent.ConcurrentHashMap<java.lang.Runnable, X.0b1r> r0 = r1.e
            r0.clear()
            goto L3b
        L48:
            boolean r0 = r6 instanceof X.C1673100tWz
            if (r0 == 0) goto L3b
            Y.AObjectS87S0200000_33 r0 = r1.f
            r0.onChanged(r6)
            goto L3b
        L52:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r5
            r4.L$1 = r6
            r4.label = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != r2) goto L60
            return r2
        L60:
            r1 = r5
            goto L2a
        L62:
            com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncFeedPhotoSubLokiController$onLifecycle$1 r4 = new com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncFeedPhotoSubLokiController$onLifecycle$1
            r4.<init>(r5, r7)
            goto L12
        L68:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncFeedPhotoSubLokiController.LIZIZ(X.0Efh, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.AbstractC1673680tXv
    public final void LIZJ(InterfaceC21510018zv lokiComponent, C1673790tY6 error) {
        C1673220tXB c1673220tXB;
        C1673720tXz c1673720tXz;
        C1673830tYA<Boolean> c1673830tYA;
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        Intrinsics.checkNotNullParameter(error, "error");
        super.LIZJ(lokiComponent, error);
        Fragment fragment = this.a.getFragment();
        if (fragment != null && CommonAdDataBaseUtils.LJL(this.a.getAweme())) {
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(this.a.getFragment(), null, true);
            if (viewModelProviderLIZ != null && (c1673720tXz = (C1673720tXz) viewModelProviderLIZ.get(C1673720tXz.class)) != null && (c1673830tYA = c1673720tXz.a) != null) {
                c1673830tYA.setValue(Boolean.TRUE);
            }
            ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ2 != null && (c1673220tXB = (C1673220tXB) viewModelProviderLIZ2.get(C1673220tXB.class)) != null) {
                C1673830tYA<Boolean> c1673830tYA2 = c1673220tXB.a;
                Boolean bool = Boolean.TRUE;
                c1673830tYA2.setValue(bool);
                c1673220tXB.b.setValue(new Pair<>(bool, bool));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncFeedPhotoSubLokiController(C146D provider, InterfaceC1673490tXc lokiProvider, Function1<? super InterfaceC21510018zv, Boolean> isEnterClearedProvider) {
        super(provider, lokiProvider, isEnterClearedProvider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        Intrinsics.checkNotNullParameter(isEnterClearedProvider, "isEnterClearedProvider");
        this.d = provider.LJIIIIZZ(0, null);
        this.e = new ConcurrentHashMap<>();
        this.f = new AObjectS87S0200000_33(lokiProvider, this, 10);
        this.g = new AObjectS86S0200000_31(provider, lokiProvider, 1);
    }
}
