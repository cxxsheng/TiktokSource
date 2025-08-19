package com.ss.android.ugc.aweme.projectscreen_impl.inner.component;

import X.C1175704c4;
import X.C1690660tzJ;
import X.C20848816bT;
import X.C2264801Ddz;
import X.InterfaceC1659530tB6;
import X.InterfaceC23545094i;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CastFeedControlComponent extends AbsFeedComponent {
    public final C2264801Ddz j;
    public final ICastInnerService k;
    public final ICastService l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC23545094i f11927m;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "CastFeedControlComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        LJJZ(C2264801Ddz.LIZJ.getValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CastFeedControlComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = C2264801Ddz.LIZ;
        this.k = ICastInnerService.LIZ.getInstance();
        this.l = ICastService.LIZ.getInstance();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        C2264801Ddz c2264801Ddz = C2264801Ddz.LIZ;
        LJJZ(C2264801Ddz.LIZJ.getValue());
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003d, code lost:
    
        if (r0.LIZ == true) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJZ(java.lang.Boolean r5) {
        /*
            r4 = this;
            android.util.LruCache<java.lang.String, java.lang.String> r0 = com.ss.android.ugc.aweme.projectscreen_impl.exp.CastSettingHelper.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.getCurrentAweme()
            r3 = 0
            if (r0 == 0) goto L49
            int r0 = r0.getAwemeType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L11:
            boolean r0 = com.ss.android.ugc.aweme.projectscreen_impl.exp.CastSettingHelper.LJ(r0)
            if (r0 != 0) goto L3f
            java.lang.String r1 = r4.getEventType()
            java.lang.String r0 = "homepage_follow"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L4b
            X.094g r1 = X.C23542094f.b
            androidx.fragment.app.FragmentActivity r0 = r4.LJJLIIJ()
            r1.getClass()
            X.094f r0 = X.C23543094g.LIZ(r0)
            androidx.lifecycle.MutableLiveData<X.094k> r0 = r0.a
            java.lang.Object r0 = r0.getValue()
            X.094k r0 = (X.C23547094k) r0
            if (r0 == 0) goto L4b
            boolean r1 = r0.LIZ
            r0 = 1
            if (r1 != r0) goto L4b
        L3f:
            X.094i r0 = r4.f11927m
            if (r0 == 0) goto L48
            r0.LIZ()
            r4.f11927m = r3
        L48:
            return
        L49:
            r0 = r3
            goto L11
        L4b:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L8c
            X.0tB6 r0 = r4.a
            androidx.fragment.app.Fragment r0 = r0.getFragmentP()
            if (r0 == 0) goto L5f
            android.view.View r3 = r0.getView()
        L5f:
            boolean r0 = r3 instanceof android.view.ViewGroup
            if (r0 == 0) goto L8b
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            if (r3 == 0) goto L8b
            X.0tB6 r0 = r4.a
            android.content.Context r2 = r0.getContextP()
            if (r2 != 0) goto L70
            return
        L70:
            X.094i r0 = r4.f11927m
            if (r0 != 0) goto L81
            com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService r1 = r4.k
            java.lang.String r0 = r4.getEventType()
            X.094i r0 = r1.LJI(r2, r3, r0)
            r4.f11927m = r0
            return
        L81:
            com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService r1 = r4.k
            java.lang.String r0 = r4.getEventType()
            r1.LJI(r2, r3, r0)
            return
        L8b:
            return
        L8c:
            X.094i r0 = r4.f11927m
            if (r0 == 0) goto L95
            r0.LIZ()
            r4.f11927m = r3
        L95:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.projectscreen_impl.inner.component.CastFeedControlComponent.LJJZ(java.lang.Boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        C20848816bT<Boolean> c20848816bT;
        Fragment fragmentP = this.a.getFragmentP();
        if (fragmentP == null) {
            return;
        }
        if (this.j != null && (c20848816bT = C2264801Ddz.LJ) != null) {
            c20848816bT.observe(fragmentP, new C1175704c4(new ALambdaS477S0200000_4(this, fragmentP, 106)));
        }
        this.j.getClass();
        C2264801Ddz.LIZJ.observe(fragmentP, new C1175704c4(new ALambdaS888S0100000_4(this, 658)));
    }
}
