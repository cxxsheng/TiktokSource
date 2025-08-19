package com.ss.android.ugc.aweme.homepage.caption;

import X.C0XYC;
import X.C0XYD;
import X.C1BUJ;
import X.InterfaceC853700XUf;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.caption.popview.HomePageCaptionTrigger;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class HomeCaptionAbility implements InterfaceC853700XUf {
    public static final List<String> k = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{CaptionBusiness.SIDE_BAR_ENTRANCE_CAPTION.getId(), "caption"});
    public final FragmentActivity a;
    public final Lazy b;
    public final Lazy c;
    public C0XYD d;
    public C0XYC e;
    public boolean f;
    public boolean g;
    public String h;
    public String i;
    public C0XYD j;

    @Override // X.InterfaceC853700XUf
    public final C0XYD Tr() {
        return this.j;
    }

    @Override // X.InterfaceC853700XUf
    public final boolean lk() {
        return PopViewManager.LJIIIZ(HomePageCaptionTrigger.LIZ);
    }

    public final void LIZ() {
        this.d = null;
        this.e = null;
        this.f = false;
        this.g = true;
    }

    @Override // X.InterfaceC853700XUf
    public final void rl0() {
        C0XYD c0xyd = this.j;
        if (c0xyd != null) {
            c0xyd.LIZIZ();
        }
        this.j = null;
    }

    @Override // X.InterfaceC853700XUf
    public final boolean tZ() {
        String componentId;
        C0XYD c0xyd = this.d;
        if (c0xyd != null) {
            componentId = c0xyd.getComponentId();
        } else {
            componentId = null;
        }
        return Intrinsics.areEqual("homepage_search_caption", componentId);
    }

    public HomeCaptionAbility(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 442));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 443));
    }

    @Override // X.InterfaceC853700XUf
    public final void R00(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (this.f) {
            PopViewManager.LIZ(HomePageCaptionTrigger.LIZ);
            C1BUJ c1buj = C1BUJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("forceHideCaption from:");
            sb.append(from);
            c1buj.LIZLLL("HomeCaptionAbility", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // X.InterfaceC853700XUf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.homepage.caption.HideCaptionResult hideCaption(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            java.lang.String r0 = "componentId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "businessId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            r1 = 0
            if (r0 != 0) goto L1f
            X.0XYD r0 = r2.d
            if (r0 == 0) goto L55
            java.lang.String r0 = r0.getComponentId()
        L19:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L57
        L1f:
            X.0XYD r0 = r2.d
            if (r0 == 0) goto L31
            X.0XUW r0 = r0.LIZLLL()
            if (r0 == 0) goto L31
            com.ss.android.ugc.aweme.homepage.caption.CaptionBusiness r0 = r0.LIZLLL
            if (r0 == 0) goto L31
            java.lang.String r1 = r0.getId()
        L31:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r0 == 0) goto L57
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "cid:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ",bizId:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.R00(r0)
            com.ss.android.ugc.aweme.homepage.caption.HideCaptionResult r0 = com.ss.android.ugc.aweme.homepage.caption.HideCaptionResult.SUCCESS
            return r0
        L55:
            r0 = r1
            goto L19
        L57:
            java.lang.String r0 = r2.h
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L6a
            java.lang.String r0 = r2.i
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.homepage.caption.HideCaptionResult r0 = com.ss.android.ugc.aweme.homepage.caption.HideCaptionResult.HAS_DISMISS_BEFORE
            return r0
        L6a:
            com.ss.android.ugc.aweme.homepage.caption.HideCaptionResult r0 = com.ss.android.ugc.aweme.homepage.caption.HideCaptionResult.PARAMS_NOT_MATCH
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.caption.HomeCaptionAbility.hideCaption(java.lang.String, java.lang.String):com.ss.android.ugc.aweme.homepage.caption.HideCaptionResult");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0092  */
    @Override // X.InterfaceC853700XUf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void de1(final java.lang.String r7, final X.C0XUW r8, X.C0XUX r9) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.caption.HomeCaptionAbility.de1(java.lang.String, X.0XUW, X.0XUX):void");
    }
}
