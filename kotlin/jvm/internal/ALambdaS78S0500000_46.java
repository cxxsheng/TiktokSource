package kotlin.jvm.internal;

import X.C1013230cMg;
import X.InterfaceC2186311Aag;
import X.InterfaceC2210901BYf;
import com.ss.android.ugc.aweme.homepage.edit.pintop.MFPinTopComponent;
import com.ss.android.ugc.aweme.homepage.edit.pintop.component.PzPinTopTask;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* loaded from: classes42.dex */
public class ALambdaS78S0500000_46 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS78S0500000_46 r10, java.lang.Object r11, java.lang.Object r12, java.lang.Object r13) {
        /*
            r9 = r13
            r8 = r12
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r1 = r11.booleanValue()
            X.1BYj r8 = (X.AbstractC2210941BYj) r8
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r0 = "modifyConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r2 = 0
            if (r1 == 0) goto L27
            java.lang.Object r1 = r10.l3
            X.1BYf r1 = (X.InterfaceC2210901BYf) r1
            com.ss.android.ugc.aweme.homepage.edit.PinTopFailedReason r0 = com.ss.android.ugc.aweme.homepage.edit.PinTopFailedReason.INTERCEPT_BY_OTHER
            r1.LJ(r0, r2)
            java.lang.Object r0 = r10.l4
            com.ss.android.ugc.aweme.homepage.edit.pintop.MFPinTopComponent r0 = (com.ss.android.ugc.aweme.homepage.edit.pintop.MFPinTopComponent) r0
            r0.LLFZ()
        L24:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L27:
            X.1BYN r0 = X.C1BYN.LIZ
            r0.getClass()
            boolean r0 = X.C1BYN.LIZIZ(r8)
            if (r0 != 0) goto L43
            java.lang.Object r1 = r10.l3
            X.1BYf r1 = (X.InterfaceC2210901BYf) r1
            com.ss.android.ugc.aweme.homepage.edit.PinTopFailedReason r0 = com.ss.android.ugc.aweme.homepage.edit.PinTopFailedReason.BUSINESS_MODIFY_CONFIG_ERROR
            r1.LJ(r0, r2)
            java.lang.Object r0 = r10.l4
            com.ss.android.ugc.aweme.homepage.edit.pintop.MFPinTopComponent r0 = (com.ss.android.ugc.aweme.homepage.edit.pintop.MFPinTopComponent) r0
            r0.LLFZ()
            goto L24
        L43:
            java.lang.Object r0 = r10.l4
            com.ss.android.ugc.aweme.homepage.edit.pintop.MFPinTopComponent r0 = (com.ss.android.ugc.aweme.homepage.edit.pintop.MFPinTopComponent) r0
            androidx.fragment.app.FragmentActivity r2 = r0.getActivity()
            com.ss.android.ugc.aweme.homepage.edit.pintop.MFPinTopComponent$tryShowPinTopComponentInternal$1$1$onFinish$1$1 r3 = new com.ss.android.ugc.aweme.homepage.edit.pintop.MFPinTopComponent$tryShowPinTopComponentInternal$1$1$onFinish$1$1
            java.lang.Object r4 = r10.l4
            com.ss.android.ugc.aweme.homepage.edit.pintop.MFPinTopComponent r4 = (com.ss.android.ugc.aweme.homepage.edit.pintop.MFPinTopComponent) r4
            java.lang.Object r5 = r10.l2
            X.0cMg r5 = (X.C1013230cMg) r5
            java.lang.Object r6 = r10.l3
            X.1BYf r6 = (X.InterfaceC2210901BYf) r6
            java.lang.Object r7 = r10.l1
            com.ss.android.ugc.aweme.homepage.edit.pintop.component.PzPinTopTask r7 = (com.ss.android.ugc.aweme.homepage.edit.pintop.component.PzPinTopTask) r7
            java.lang.Object r10 = r10.l0
            java.util.Map r10 = (java.util.Map) r10
            r3.<init>()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            boolean r0 = r8 instanceof X.C1BYS
            if (r0 != 0) goto Lad
            boolean r0 = r8 instanceof X.C1BYR
            if (r0 == 0) goto L93
            X.1BYR r8 = (X.C1BYR) r8
            android.view.View r0 = r8.LIZLLL
            if (r0 != 0) goto Lad
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r8.LIZJ
        L79:
            if (r0 == 0) goto Lad
            X.08hE r0 = X.C2227308hI.LIZ(r0)
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r0)
            r1.LIZLLL = r2
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            r1.bitmapConfig(r0)
            X.0K4g r0 = new X.0K4g
            r0.<init>()
            r1.download(r0)
            goto L24
        L93:
            boolean r0 = r8 instanceof X.C1BYQ
            if (r0 == 0) goto La0
            X.1BYQ r8 = (X.C1BYQ) r8
            android.view.View r0 = r8.LJ
            if (r0 != 0) goto Lad
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r8.LIZLLL
            goto L79
        La0:
            boolean r0 = r8 instanceof X.C1BYP
            if (r0 == 0) goto Lad
            X.1BYP r8 = (X.C1BYP) r8
            android.view.View r0 = r8.LJFF
            if (r0 != 0) goto Lad
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r8.LJ
            goto L79
        Lad:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r3.invoke(r0)
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS78S0500000_46.invoke$0(kotlin.jvm.internal.ALambdaS78S0500000_46, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS78S0500000_46 r8, java.lang.Object r9, java.lang.Object r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS78S0500000_46.invoke$1(kotlin.jvm.internal.ALambdaS78S0500000_46, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS78S0500000_46(ProfileNaviEditorViewModel profileNaviEditorViewModel, ProfileNaviEditorViewModel profileNaviEditorViewModel2, Function0<Unit> function0, InterfaceC2186311Aag interfaceC2186311Aag, Function0<Unit> function02, Function0<Unit> function03) {
        super(3);
        this.$t = function03;
        this.l4 = profileNaviEditorViewModel;
        this.l0 = profileNaviEditorViewModel2;
        this.l2 = function0;
        this.l1 = interfaceC2186311Aag;
        this.l3 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS78S0500000_46(InterfaceC2210901BYf interfaceC2210901BYf, InterfaceC2210901BYf interfaceC2210901BYf2, MFPinTopComponent mFPinTopComponent, C1013230cMg c1013230cMg, PzPinTopTask pzPinTopTask, Map<String, Object> map) {
        super(3);
        this.$t = map;
        this.l3 = interfaceC2210901BYf;
        this.l4 = interfaceC2210901BYf2;
        this.l2 = mFPinTopComponent;
        this.l1 = c1013230cMg;
        this.l0 = pzPinTopTask;
    }
}
