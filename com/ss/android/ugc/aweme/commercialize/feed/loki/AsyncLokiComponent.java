package com.ss.android.ugc.aweme.commercialize.feed.loki;

import X.AbstractC1673680tXv;
import X.AnonymousClass1920;
import X.AnonymousClass1921;
import X.C1036230cxm;
import X.C146D;
import X.C1565690qjk;
import X.C1573050qvc;
import X.C1673240tXD;
import X.C1673510tXe;
import X.C1673720tXz;
import X.C1673790tY6;
import X.C1673830tYA;
import X.C1675180taL;
import X.C1804620wx7;
import X.C191T;
import X.C191W;
import X.C191Z;
import X.C192H;
import X.C19818112Zc;
import X.C20288214Jx;
import X.C21404318is;
import X.C215125190u;
import X.C951690alQ;
import X.C951810alc;
import X.InterfaceC1673490tXc;
import X.InterfaceC21422818lr;
import X.InterfaceC21510018zv;
import X.InterfaceC215144191n;
import X.InterfaceC21538919Ay;
import X.InterfaceC787820Uob;
import X.InterfaceC944310aZW;
import X.InterfaceC951730alU;
import X.ViewOnLayoutChangeListenerC929350aBO;
import X.ViewOnLayoutChangeListenerC929360aBP;
import Y.AObjectS168S0100000_31;
import Y.AObjectS170S0100000_33;
import Y.AObjectS181S0100000_44;
import Y.AObjectS87S0200000_33;
import Y.AObjectS95S0200000_44;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.gecko.AdGeckoUtils;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.bytedance.ies.android.loki_api.host.IHostResourceLoadDepend;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.ui.krypton.LynxKryptonHelper;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.ad.base.component.async.CoroutineAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.base.settings.CoroutineComponentOptAB;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.ad.feed.setting.WeakStyleComponentShowPositionExp;
import com.ss.android.ugc.aweme.commercialize.experiment.EnableAsyncLokiUnbindLog;
import com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.FeedAdPreloadData;
import com.ss.android.ugc.aweme.playable.feed.service.IPlayableVideoService;
import com.ss.android.ugc.aweme.playable.feed.service.PlayableVideoServiceImpl;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class AsyncLokiComponent extends CoroutineAdFeedComponent implements InterfaceC787820Uob {
    public volatile InterfaceC215144191n G;
    public volatile C191Z H;
    public final AObjectS170S0100000_33 H0;
    public volatile ViewGroup I;

    /* renamed from: J, reason: collision with root package name */
    public volatile ViewGroup f9149J;
    public volatile ViewGroup K;
    public volatile HashSet<String> L;
    public final AsyncLokiComponent$feedComponentLifecycle$1 L0;
    public final CopyOnWriteArrayList<AbstractC1673680tXv> M;
    public volatile int N;

    /* renamed from: O, reason: collision with root package name */
    public volatile int f9150O;
    public final ViewOnLayoutChangeListenerC929360aBP P;
    public final C1565690qjk P0;
    public final ViewOnLayoutChangeListenerC929350aBO Q;
    public int R;
    public int S;
    public final AObjectS181S0100000_44 T;
    public final AObjectS170S0100000_33 U;
    public final AObjectS95S0200000_44 V;
    public final C1673510tXe V0;
    public final AObjectS181S0100000_44 W;

    /* renamed from: X, reason: collision with root package name */
    public final AObjectS168S0100000_31 f9151X;

    /* renamed from: Y, reason: collision with root package name */
    public final AObjectS87S0200000_33 f9152Y;
    public final AObjectS87S0200000_33 Z;
    public final C1673240tXD b1;
    public final C1673240tXD g1;
    public final C191T p1;
    public final C191W u1;
    public final C1036230cxm v1;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return CommonFeedComponentEnum.LokiComponent;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, X.InterfaceC21423018lt
    public final Set<InterfaceC21422818lr> LJJ() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new C21404318is());
        return linkedHashSet;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.async.CoroutineAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        super.LJJJJL();
        if (!CoroutineComponentOptAB.LIZLLL()) {
            LJLIIL();
        }
    }

    public final void LJLIIL() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup viewGroup = this.K;
        if (viewGroup != null) {
            viewGroup.removeOnLayoutChangeListener(this.Q);
        }
        ViewGroup viewGroup2 = this.f9149J;
        if (viewGroup2 != null) {
            viewGroup2.removeOnLayoutChangeListener(this.P);
        }
        this.N = 0;
        this.f9150O = 0;
        ViewGroup viewGroup3 = this.f9149J;
        if (viewGroup3 != null) {
            layoutParams = viewGroup3.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = this.f9150O;
            }
        } else {
            layoutParams = null;
        }
        ViewGroup viewGroup4 = this.f9149J;
        if (viewGroup4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup4, layoutParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.async.CoroutineAdFeedComponent
    public final Unit LJJLJLI(C951810alc c951810alc) {
        this.g1.onChanged(c951810alc);
        return Unit.INSTANCE;
    }

    public static void LJLI(String str) {
        if (((Boolean) EnableAsyncLokiUnbindLog.LIZ.getValue()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AsyncLokiComponent suspendOnUnBind after ");
            sb.append(str);
            AdALogHelper.LIZIZ("BaseAdFeedComponent", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, X.InterfaceC21423018lt
    public final void LJIIZILJ(InterfaceC951730alU interfaceC951730alU) {
        C1673720tXz c1673720tXz;
        C1673830tYA<Function2<Boolean, String, Unit>> c1673830tYA;
        Function2<Boolean, String, Unit> value;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(this.a.getFragment(), null, true);
        if (viewModelProviderLIZ != null && (c1673720tXz = (C1673720tXz) viewModelProviderLIZ.get(C1673720tXz.class)) != null && (c1673830tYA = c1673720tXz.f) != null && (value = c1673830tYA.getValue()) != null) {
            value.invoke(Boolean.TRUE, "success");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    @Override // com.ss.android.ugc.aweme.ad.base.component.async.CoroutineAdFeedComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJLIL(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent$suspendOnPause$1
            if (r0 == 0) goto L3d
            r4 = r6
            com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent$suspendOnPause$1 r4 = (com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent$suspendOnPause$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3d
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L2f
            if (r1 != r0) goto L43
            java.lang.Object r2 = r4.L$0
            com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent r2 = (com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent) r2
            kotlin.ResultKt.throwOnFailure(r3)
        L26:
            r1 = 0
            java.lang.String r0 = "viewDisappeared"
            r2.LJLIIIL(r0, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2f:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r5
            r4.label = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != r2) goto L3b
            return r2
        L3b:
            r2 = r5
            goto L26
        L3d:
            com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent$suspendOnPause$1 r4 = new com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent$suspendOnPause$1
            r4.<init>(r5, r6)
            goto L12
        L43:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent.LJJLIL(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    @Override // com.ss.android.ugc.aweme.ad.base.component.async.CoroutineAdFeedComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJLL(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent$suspendOnResume$1
            if (r0 == 0) goto L3d
            r4 = r6
            com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent$suspendOnResume$1 r4 = (com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent$suspendOnResume$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3d
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L2f
            if (r1 != r0) goto L43
            java.lang.Object r2 = r4.L$0
            com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent r2 = (com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent) r2
            kotlin.ResultKt.throwOnFailure(r3)
        L26:
            r1 = 0
            java.lang.String r0 = "viewAppeared"
            r2.LJLIIIL(r0, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2f:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r5
            r4.label = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != r2) goto L3b
            return r2
        L3b:
            r2 = r5
            goto L26
        L3d:
            com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent$suspendOnResume$1 r4 = new com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent$suspendOnResume$1
            r4.<init>(r5, r6)
            goto L12
        L43:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent.LJJLL(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010c  */
    @Override // com.ss.android.ugc.aweme.ad.base.component.async.CoroutineAdFeedComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJLIIIJLJLI(kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent.LJJLIIIJLJLI(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ec  */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.Collection] */
    @Override // com.ss.android.ugc.aweme.ad.base.component.async.CoroutineAdFeedComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJZ(kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent.LJJZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0121  */
    @Override // com.ss.android.ugc.aweme.ad.base.component.async.CoroutineAdFeedComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJZZI(kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent.LJJZZI(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e1  */
    @Override // com.ss.android.ugc.aweme.ad.base.component.async.CoroutineAdFeedComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJZZIII(kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent.LJJZZIII(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v39, types: [X.0aBP] */
    /* JADX WARN: Type inference failed for: r0v40, types: [X.0aBO] */
    /* JADX WARN: Type inference failed for: r0v49, types: [com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent$feedComponentLifecycle$1] */
    /* JADX WARN: Type inference failed for: r0v50, types: [X.0qjk] */
    /* JADX WARN: Type inference failed for: r0v51, types: [X.0tXe] */
    /* JADX WARN: Type inference failed for: r0v56, types: [X.0cxm] */
    public AsyncLokiComponent(final C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        int i = 0;
        LJJLIIIJJIZ(new AnonymousClass1920(this, AFLambdaS379S0000000_21.get$arr$(4), AFLambdaS391S0000000_33.get$arr$(83), i, 4));
        LJJLIIIJJIZ(new AnonymousClass1920(this, AFLambdaS391S0000000_33.get$arr$(86), null, i, 6));
        int i2 = 4;
        LJJLIIIJJIZ(new AnonymousClass1920(this, new ALambdaS915S0100000_31(this, 139), AFLambdaS403S0000000_44.get$arr$(122), i, i2));
        LJJLIIIJJIZ(new AnonymousClass1920(this, new ALambdaS915S0100000_31(this, 140), AFLambdaS403S0000000_44.get$arr$(123), i, i2));
        LJJLIIIJJIZ(new AnonymousClass1920(this, new ALambdaS917S0100000_33(this, 183), AFLambdaS403S0000000_44.get$arr$(124), this.E));
        LJJLIIIJJIZ(new AnonymousClass1920(this, new ALambdaS915S0100000_31(this, 135), AFLambdaS391S0000000_33.get$arr$(76), this.E));
        LJJLIIIJJIZ(new AnonymousClass1920(this, new ALambdaS917S0100000_33(this, 176), null, this.E, 2));
        LJJLIIIJJIZ(new AnonymousClass1921(this, AFLambdaS356S0000000_4.get$arr$(212), AFLambdaS403S0000000_44.get$arr$(BuildConfig.VERSION_CODE), this.E));
        Function1 function1 = null;
        int i3 = 0;
        int i4 = 6;
        LJJLIIIJJIZ(new AnonymousClass1920(this, AFLambdaS389S0000000_31.get$arr$(98), function1, i3, i4));
        LJJLIIIJJIZ(new AnonymousClass1920(this, new ALambdaS917S0100000_33(this, 177), function1, i3, i4));
        LJJLIIIJJIZ(new AnonymousClass1920(this, AFLambdaS356S0000000_4.get$arr$(213), function1, i3, i4));
        int i5 = 4;
        LJJLIIIJJIZ(new AnonymousClass1920(this, new ALambdaS917S0100000_33(this, 178), AFLambdaS391S0000000_33.get$arr$(77), i3, i5));
        LJJLIIIJJIZ(new AnonymousClass1920(this, new ALambdaS915S0100000_31(this, 136), AFLambdaS391S0000000_33.get$arr$(78), i3, i5));
        LJJLIIIJJIZ(new AnonymousClass1920(this, new ALambdaS915S0100000_31(this, 137), AFLambdaS391S0000000_33.get$arr$(79), i3, i5));
        LJJLIIIJJIZ(new AnonymousClass1920(this, new ALambdaS917S0100000_33(this, 179), AFLambdaS391S0000000_33.get$arr$(80), i3, i5));
        LJJLIIIJJIZ(new AnonymousClass1920(this, new ALambdaS917S0100000_33(this, 180), AFLambdaS391S0000000_33.get$arr$(81), i3, i5));
        LJJLIIIJJIZ(new AnonymousClass1920(this, new ALambdaS917S0100000_33(this, 181), AFLambdaS391S0000000_33.get$arr$(82), i3, i5));
        LJJLIIIJJIZ(new AnonymousClass1920(this, new ALambdaS917S0100000_33(this, 182), AFLambdaS391S0000000_33.get$arr$(84), i3, i5));
        LJJLIIIJJIZ(new AnonymousClass1920(this, new ALambdaS915S0100000_31(this, 138), AFLambdaS391S0000000_33.get$arr$(85), i3, i5));
        this.L = new HashSet<>();
        this.M = new CopyOnWriteArrayList<>();
        this.P = new View.OnLayoutChangeListener() { // from class: X.0aBP
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
                Rect rect;
                Object parent;
                Rect rect2;
                FrameLayout.LayoutParams layoutParams;
                View view2;
                ViewGroup viewGroup = this.a.f9149J;
                if (viewGroup != null) {
                    rect = C547970LUi.LIZ(viewGroup);
                } else {
                    rect = new Rect();
                }
                ViewGroup viewGroup2 = this.a.K;
                ViewGroup.LayoutParams layoutParams2 = null;
                if (viewGroup2 != null) {
                    parent = viewGroup2.getParent();
                } else {
                    parent = null;
                }
                if ((parent instanceof ViewGroup) && (view2 = (View) parent) != null) {
                    rect2 = C547970LUi.LIZ(view2);
                } else {
                    rect2 = new Rect();
                }
                int i14 = rect2.bottom - rect.bottom;
                if (i14 == this.a.N) {
                    return;
                }
                this.a.N = i14;
                ViewGroup viewGroup3 = this.a.K;
                if (viewGroup3 != null) {
                    layoutParams2 = viewGroup3.getLayoutParams();
                }
                if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                    layoutParams.bottomMargin = this.a.N;
                    ViewGroup viewGroup4 = this.a.K;
                    if (viewGroup4 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup4, layoutParams);
                    }
                }
            }
        };
        this.Q = new View.OnLayoutChangeListener() { // from class: X.0aBO
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
                ViewGroup.LayoutParams layoutParams;
                int height = 0;
                if (view != null && this.a.f9150O == view.getHeight()) {
                    return;
                }
                AsyncLokiComponent asyncLokiComponent = this.a;
                if (view != null) {
                    height = view.getHeight();
                }
                asyncLokiComponent.f9150O = height;
                ViewGroup viewGroup = this.a.f9149J;
                if (viewGroup != null && (layoutParams = viewGroup.getLayoutParams()) != null) {
                    layoutParams.height = this.a.f9150O;
                    ViewGroup viewGroup2 = this.a.f9149J;
                    if (viewGroup2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams);
                    }
                }
            }
        };
        this.T = new AObjectS181S0100000_44(this, 105);
        this.U = new AObjectS170S0100000_33(this, 82);
        this.V = new AObjectS95S0200000_44(this, provider, 8);
        this.W = new AObjectS181S0100000_44(this, 106);
        this.f9151X = new AObjectS168S0100000_31(this, 40);
        this.f9152Y = new AObjectS87S0200000_33(provider, this, 7);
        this.Z = new AObjectS87S0200000_33(provider, this, 6);
        this.H0 = new AObjectS170S0100000_33(provider, 83);
        this.L0 = new ILokiComponentLifeCycle() { // from class: com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent$feedComponentLifecycle$1
            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void onLoadTemplateFinish(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void onPageStart(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void onStartLoadTemplate(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LIZIZ(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                Lazy lazy = ComponentTraceHelper.LIZ;
                Aweme aweme = provider.getAweme();
                this.getClass();
                ComponentTraceHelper.LJFF(aweme, CommonFeedComponentEnum.LokiComponent, 201, null);
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LIZLLL(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                Lazy lazy = ComponentTraceHelper.LIZ;
                Aweme aweme = provider.getAweme();
                this.getClass();
                ComponentTraceHelper.LJFF(aweme, CommonFeedComponentEnum.LokiComponent, 211, null);
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LJFF(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                InterfaceC215144191n interfaceC215144191n = this.G;
                if (interfaceC215144191n != null) {
                    interfaceC215144191n.LIZIZ(lokiComponent.LJIIIZ().getComponentId());
                }
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LIZ(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                InterfaceC215144191n interfaceC215144191n = this.G;
                if (interfaceC215144191n != null) {
                    interfaceC215144191n.LIZIZ(lokiComponent.LJIIIZ().getComponentId());
                }
                Lazy lazy = ComponentTraceHelper.LIZ;
                Aweme aweme = provider.getAweme();
                this.getClass();
                ComponentTraceHelper.LJFF(aweme, CommonFeedComponentEnum.LokiComponent, 210, null);
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LJ(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                InterfaceC215144191n interfaceC215144191n = this.G;
                if (interfaceC215144191n != null) {
                    interfaceC215144191n.LIZ(lokiComponent.LJIIIZ().getComponentId());
                }
                Lazy lazy = ComponentTraceHelper.LIZ;
                Aweme aweme = provider.getAweme();
                this.getClass();
                ComponentTraceHelper.LJFF(aweme, CommonFeedComponentEnum.LokiComponent, 207, null);
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void onRenderSuccess(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                Iterator<AbstractC1673680tXv> it = this.M.iterator();
                while (it.hasNext()) {
                    AbstractC1673680tXv next = it.next();
                    if (next.LJIIIIZZ(lokiComponent)) {
                        next.LJ(lokiComponent);
                    }
                }
                Lazy lazy = ComponentTraceHelper.LIZ;
                Aweme aweme = provider.getAweme();
                this.getClass();
                ComponentTraceHelper.LJFF(aweme, CommonFeedComponentEnum.LokiComponent, 205, null);
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LIZJ(InterfaceC21510018zv lokiComponent) {
                AdFeedUIControlVM adFeedUIControlVM;
                C1673830tYA<Integer> c1673830tYA;
                C191Z c191z;
                ILokiBus iLokiBusLIZ;
                C1573050qvc c1573050qvc;
                C1673830tYA<C20288214Jx> c1673830tYA2;
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(provider.getFragment(), null, true);
                if (viewModelProviderLIZ != null && (c1573050qvc = (C1573050qvc) viewModelProviderLIZ.get(C1573050qvc.class)) != null && (c1673830tYA2 = c1573050qvc.a) != null) {
                    c1673830tYA2.postValue(new C20288214Jx("AsyncLokiComponent", lokiComponent.LJIIIZ().getComponentId()));
                }
                AsyncLokiComponent asyncLokiComponent = this;
                if (asyncLokiComponent.f) {
                    String componentId = lokiComponent.LJIIIZ().getComponentId();
                    synchronized (asyncLokiComponent.L) {
                        if (asyncLokiComponent.L.contains(componentId) && (c191z = asyncLokiComponent.H) != null && (iLokiBusLIZ = c191z.LIZ()) != null) {
                            iLokiBusLIZ.LIZ("viewAppeared", componentId, null);
                        }
                    }
                }
                Iterator<AbstractC1673680tXv> it = this.M.iterator();
                while (it.hasNext()) {
                    AbstractC1673680tXv next = it.next();
                    if (next.LJIIIIZZ(lokiComponent)) {
                        next.LJFF(lokiComponent);
                    }
                }
                C192H.LIZIZ(provider.getAweme(), "loki", lokiComponent.LJIIIZ().getTemplateUrl());
                C1675180taL c1675180taLLIZ = WeakStyleComponentShowPositionExp.LIZ();
                if (c1675180taLLIZ != null && c1675180taLLIZ.LIZ() && Intrinsics.areEqual(lokiComponent.LJIIIZ().getType(), "2838") && (adFeedUIControlVM = this.c) != null && (c1673830tYA = adFeedUIControlVM.a) != null) {
                    c1673830tYA.postValue(7);
                }
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void onStartLoad(InterfaceC21510018zv lokiComponent) {
                Object obj;
                View viewRenderView;
                LynxView lynxView;
                Map<String, String> videoModelMap;
                FeedAdPreloadData feedAdPreloadData;
                ViewModelProvider viewModelProviderLIZ;
                C1673720tXz c1673720tXz;
                C1673830tYA<String> c1673830tYA;
                Number number;
                IComponentView iComponentViewLJIIJ;
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                Iterator<AbstractC1673680tXv> it = this.M.iterator();
                while (it.hasNext()) {
                    AbstractC1673680tXv next = it.next();
                    if (next.LJIIIIZZ(lokiComponent)) {
                        next.LJI(lokiComponent);
                    }
                }
                AsyncLokiComponent asyncLokiComponent = this;
                asyncLokiComponent.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("ad_type", Integer.valueOf(AwemeRawAdExtensions.LJIIJ(asyncLokiComponent.a.getAweme()) ? 1 : 0));
                linkedHashMap.put("is_real_user", Integer.valueOf(CommonAdDataBaseUtils.LJJLIIIJ(asyncLokiComponent.a.getAweme()) ? 1 : 0));
                lokiComponent.setGlobalProps(linkedHashMap);
                Map<String, Object> hostData = lokiComponent.LJIIIZ().getHostData();
                if (hostData != null) {
                    obj = hostData.get("font_scale_type");
                } else {
                    obj = null;
                }
                if ((obj instanceof Number) && (number = (Number) obj) != null && number.intValue() == 1 && (iComponentViewLJIIJ = lokiComponent.LJIIJ()) != null) {
                    iComponentViewLJIIJ.updateFontScale(CommonAdUtilsKt.LIZLLL());
                }
                String scene = lokiComponent.LJIIIZ().getScene();
                if (scene != null && (viewModelProviderLIZ = C951690alQ.LIZ(provider.getFragment(), null, true)) != null && (c1673720tXz = (C1673720tXz) viewModelProviderLIZ.get(C1673720tXz.class)) != null && (c1673830tYA = c1673720tXz.b) != null) {
                    c1673830tYA.postValue(scene);
                }
                this.S++;
                if (Intrinsics.areEqual("full_screen_container", lokiComponent.LJIIIZ().getScene())) {
                    IComponentView iComponentViewLJIIJ2 = lokiComponent.LJIIJ();
                    if (iComponentViewLJIIJ2 != null) {
                        viewRenderView = iComponentViewLJIIJ2.renderView();
                    } else {
                        viewRenderView = null;
                    }
                    if ((viewRenderView instanceof LynxView) && (lynxView = (LynxView) viewRenderView) != null) {
                        C146D c146d = provider;
                        AsyncLokiComponent asyncLokiComponent2 = this;
                        IPlayableVideoService iPlayableVideoServiceLJ = PlayableVideoServiceImpl.LJ();
                        LynxKryptonHelper lynxKryptonHelperLIZ = C1804620wx7.LIZ(lynxView);
                        if (lynxKryptonHelperLIZ != null) {
                            Class<?> clsLIZ = iPlayableVideoServiceLJ.LIZ();
                            Context context = c146d.getContext();
                            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(c146d.getAweme());
                            if (awemeRawAdLIZIZ != null && (feedAdPreloadData = awemeRawAdLIZIZ.getFeedAdPreloadData()) != null) {
                                videoModelMap = feedAdPreloadData.getVideoModelMap();
                            } else {
                                videoModelMap = null;
                            }
                            lynxKryptonHelperLIZ.registerService(clsLIZ, iPlayableVideoServiceLJ.LIZJ(context, videoModelMap, asyncLokiComponent2.v1));
                        }
                    }
                }
                Lazy lazy = ComponentTraceHelper.LIZ;
                Aweme aweme = provider.getAweme();
                this.getClass();
                ComponentTraceHelper.LJFF(aweme, CommonFeedComponentEnum.LokiComponent, 202, null);
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LJII(InterfaceC21510018zv lokiComponent, JSONObject extra) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                Intrinsics.checkNotNullParameter(extra, "extra");
                Lazy lazy = ComponentTraceHelper.LIZ;
                Aweme aweme = provider.getAweme();
                this.getClass();
                ComponentTraceHelper.LJFF(aweme, CommonFeedComponentEnum.LokiComponent, 204, null);
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LJI(InterfaceC21510018zv lokiComponent, C1673790tY6 error) {
                AwemeRawAd awemeRawAdLIZIZ;
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                Intrinsics.checkNotNullParameter(error, "error");
                IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                Aweme aweme = provider.getAweme();
                if (aweme != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "othershow_fail", null);
                c19818112ZcLJ.LIZLLL("feed_downgrade", "refer");
                c19818112ZcLJ.LIZJ(Boolean.TRUE, "is_loki");
                c19818112ZcLJ.LIZJ(lokiComponent.LJIIIZ().getComponentId(), "loki_component_id");
                c19818112ZcLJ.LIZJ(lokiComponent.LJIIIZ().getTemplateUrl(), "url");
                c19818112ZcLJ.LIZJ(error.LIZJ, "fail_reason");
                c19818112ZcLJ.LJIIIZ();
                HashSet<String> hashSet = this.L;
                AsyncLokiComponent asyncLokiComponent = this;
                synchronized (hashSet) {
                    asyncLokiComponent.L.remove(lokiComponent.LJIIIZ().getComponentId());
                }
                Iterator<AbstractC1673680tXv> it = this.M.iterator();
                while (it.hasNext()) {
                    AbstractC1673680tXv next = it.next();
                    if (next.LJIIIIZZ(lokiComponent)) {
                        next.LIZJ(lokiComponent, error);
                    }
                }
                Lazy lazy = ComponentTraceHelper.LIZ;
                Aweme aweme2 = provider.getAweme();
                this.getClass();
                ComponentTraceHelper.LJFF(aweme2, CommonFeedComponentEnum.LokiComponent, 208, new ALambdaS917S0100000_33(error, 184));
            }
        };
        this.P0 = new IHostResourceLoadDepend() { // from class: X.0qjk
            @Override // com.bytedance.ies.android.loki_api.host.IHostResourceLoadDepend
            public final String LIZ(String str) {
                if (Intrinsics.areEqual(str, "full_screen_container")) {
                    return C1565670qji.LIZ();
                }
                if (Intrinsics.areEqual(str, "reward_ad")) {
                    return AdGeckoUtils.LIZ();
                }
                return null;
            }

            @Override // com.bytedance.ies.android.loki_api.host.IHostResourceLoadDepend
            public final void LIZIZ(String str, C1575060qyr callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
            }
        };
        this.V0 = new InterfaceC1673490tXc() { // from class: X.0tXe
            @Override // X.InterfaceC1673490tXc
            public final C191Z LIZIZ() {
                return this.H;
            }

            @Override // X.InterfaceC1673490tXc
            public final InterfaceC1673630tXq LIZ() {
                final AsyncLokiComponent asyncLokiComponent = this;
                final C146D c146d = provider;
                return new InterfaceC1673630tXq() { // from class: X.0tXd
                    @Override // X.InterfaceC1673630tXq
                    public final void LIZIZ() {
                        asyncLokiComponent.LIZIZ();
                    }

                    @Override // X.InterfaceC1673630tXq
                    public final void LIZ(InterfaceC21510018zv lokiComponent) {
                        C1673220tXB c1673220tXB;
                        C1673830tYA<Boolean> c1673830tYA;
                        C1673830tYA<Integer> c1673830tYA2;
                        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                        AsyncLokiComponent asyncLokiComponent2 = asyncLokiComponent;
                        int i6 = asyncLokiComponent2.R + 1;
                        asyncLokiComponent2.R = i6;
                        if (i6 >= asyncLokiComponent2.S) {
                            AdFeedUIControlVM adFeedUIControlVM = asyncLokiComponent2.c;
                            if (adFeedUIControlVM != null && (c1673830tYA2 = adFeedUIControlVM.a) != null) {
                                c1673830tYA2.postValue(2);
                            }
                            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(c146d.getFragment(), null, true);
                            if (viewModelProviderLIZ != null && (c1673220tXB = (C1673220tXB) viewModelProviderLIZ.get(C1673220tXB.class)) != null && (c1673830tYA = c1673220tXB.a) != null) {
                                c1673830tYA.postValue(Boolean.TRUE);
                            }
                        }
                    }
                };
            }
        };
        this.b1 = new C1673240tXD(this, 2);
        this.g1 = new C1673240tXD(this, 1);
        this.p1 = new C191T(provider);
        this.u1 = new C191W(provider);
        this.v1 = new InterfaceC21538919Ay() { // from class: X.0cxm
            @Override // X.InterfaceC21538919Ay
            public final void sendEvent(String eventName, Map map) {
                AwemeRawAd awemeRawAdLIZIZ;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                Aweme aweme = provider.getAweme();
                if (aweme != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, eventName, null);
                c19818112ZcLJ.LIZLLL("lynx_resource", "refer");
                c19818112ZcLJ.LIZ(map);
                c19818112ZcLJ.LJIIIZ();
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:154:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0110  */
    /* JADX WARN: Type inference failed for: r1v12, types: [X.0qp9] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJL(kotlin.coroutines.Continuation<? super kotlin.Unit> r35) {
        /*
            Method dump skipped, instructions count: 1200
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent.LJL(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC787820Uob
    public final void S1(int i, ConvertPageType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        LJLIIIL("onEnterConvertPage", null);
    }

    public final void LJLIIIL(String str, JSONObject jSONObject) {
        ILokiBus iLokiBusLIZ;
        synchronized (this.L) {
            Iterator<String> it = this.L.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                String next = it.next();
                C191Z c191z = this.H;
                if (c191z != null && (iLokiBusLIZ = c191z.LIZ()) != null) {
                    iLokiBusLIZ.LIZ(str, next, jSONObject);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
    @Override // com.ss.android.ugc.aweme.ad.base.component.async.CoroutineAdFeedComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJLJ(java.lang.String r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent$suspendOnPausePlay$1
            if (r0 == 0) goto L40
            r4 = r7
            com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent$suspendOnPausePlay$1 r4 = (com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent$suspendOnPausePlay$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L40
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L30
            if (r1 != r0) goto L46
            java.lang.Object r6 = r4.L$1
            java.lang.Object r0 = r4.L$0
            com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent r0 = (com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent) r0
            kotlin.ResultKt.throwOnFailure(r3)
        L28:
            X.0tXD r0 = r0.b1
            r0.onChanged(r6)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L30:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r5
            r4.L$1 = r6
            r4.label = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != r2) goto L3e
            return r2
        L3e:
            r0 = r5
            goto L28
        L40:
            com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent$suspendOnPausePlay$1 r4 = new com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent$suspendOnPausePlay$1
            r4.<init>(r5, r7)
            goto L12
        L46:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent.LJJLJ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0072  */
    @Override // com.ss.android.ugc.aweme.ad.base.component.async.CoroutineAdFeedComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJLIIIJLLLLLLLZ(boolean r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent$suspendOnEnterClear$1
            if (r0 == 0) goto L72
            r5 = r9
            com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent$suspendOnEnterClear$1 r5 = (com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent$suspendOnEnterClear$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L72
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r2 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r4 = 2
            r0 = 1
            if (r1 == 0) goto L30
            if (r1 == r0) goto L26
            if (r1 != r4) goto L78
            kotlin.ResultKt.throwOnFailure(r2)
        L25:
            return r2
        L26:
            boolean r8 = r5.Z$0
            java.lang.Object r3 = r5.L$0
            com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent r3 = (com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent) r3
            kotlin.ResultKt.throwOnFailure(r2)
            goto L3f
        L30:
            kotlin.ResultKt.throwOnFailure(r2)
            r5.L$0 = r7
            r5.Z$0 = r8
            r5.label = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != r6) goto L3e
            return r6
        L3e:
            r3 = r7
        L3f:
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r0 = "value"
            org.json.JSONObject r1 = r1.put(r0, r8)
            java.lang.String r0 = "onEnterClear"
            r3.LJLIIIL(r0, r1)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.experiment.LokiComponentsEnterClearHandleAB.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L80
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent$suspendOnEnterClear$2 r1 = new com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent$suspendOnEnterClear$2
            r0 = 0
            r1.<init>(r3, r8, r0)
            r5.L$0 = r0
            r5.label = r4
            java.lang.Object r2 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r5)
            if (r2 != r6) goto L25
            return r6
        L72:
            com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent$suspendOnEnterClear$1 r5 = new com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent$suspendOnEnterClear$1
            r5.<init>(r7, r9)
            goto L12
        L78:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L80:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent.LJJLIIIJLLLLLLLZ(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ce  */
    @Override // com.ss.android.ugc.aweme.ad.base.component.async.CoroutineAdFeedComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJLIIJ(X.InterfaceC374620Efh r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent.LJJLIIJ(X.0Efh, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC787820Uob
    public final void Gg(int i, long j, ConvertPageType type) {
        String str;
        Intrinsics.checkNotNullParameter(type, "type");
        switch (C215125190u.LIZ[type.ordinal()]) {
            case 1:
                str = "landing_page";
                break;
            case 2:
                str = "personal_page";
                break;
            case 3:
                str = "ad_profile_page";
                break;
            case 4:
                str = "live_page";
                break;
            case 5:
                str = "goods_detail_page";
                break;
            case 6:
                str = "other_app_page";
                break;
            case 7:
                str = "chat_room";
                break;
            case 8:
                str = "poi_page";
                break;
            case 9:
                str = "sku_page";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        LJLIIIL("onLeaveConvertPage", new JSONObject().put("page", str));
    }
}
