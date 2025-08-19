package com.ss.android.ugc.aweme.commercialize.button;

import X.C146D;
import X.C1566690qlM;
import X.C1569170qpM;
import X.C1569180qpN;
import X.C1673830tYA;
import X.C192F;
import X.C195J;
import X.C21401518iQ;
import X.C215173192q;
import X.C215175192s;
import X.C951690alQ;
import X.InterfaceC1575050qyq;
import X.InterfaceC944310aZW;
import Y.AObjectS181S0100000_44;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.base.ui.RemoteRoundImageView;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.views.AdProgressButton;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class AdNewNativeButtonComponent extends BaseAdFeedComponent {
    public ViewGroup A;
    public RemoteRoundImageView B;
    public TextView C;
    public TextView D;
    public AdProgressButton E;
    public C215173192q F;
    public C195J G;
    public final C1569180qpN H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public InterfaceC1575050qyq f9129J;
    public C215175192s K;
    public String L;
    public final AObjectS181S0100000_44 M;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.NATIVE_NEW_BUTTON;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        C1673830tYA<C192F> c1673830tYA;
        super.LJJJJJL();
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            C195J c195j = null;
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                c195j = (C195J) viewModelProviderLIZ.get(C195J.class);
            }
            this.G = c195j;
            if (c195j != null && (c1673830tYA = c195j.a) != null) {
                c1673830tYA.observe(fragment, this.M, false);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        InterfaceC1575050qyq interfaceC1575050qyq;
        super.LJJJJL();
        if (!TextUtils.isEmpty(this.L)) {
            AppDownloadServiceDelegate.LJIIL().getDownloadDepend().getDownloader().unbind(this.L, hashCode());
            this.L = null;
        }
        C215175192s c215175192s = this.K;
        if (c215175192s != null && (interfaceC1575050qyq = this.f9129J) != null) {
            interfaceC1575050qyq.LIZ(c215175192s);
        }
        this.A = null;
        this.K = null;
        this.F = null;
        this.f9129J = null;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        ViewGroup viewGroup;
        C1673830tYA<C192F> c1673830tYA;
        super.LJJJJLI();
        C195J c195j = this.G;
        if (c195j != null && (c1673830tYA = c195j.a) != null) {
            c1673830tYA.removeObserver(this.M);
        }
        AdProgressButton adProgressButton = this.E;
        if (adProgressButton != null) {
            adProgressButton.k = false;
            adProgressButton.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(adProgressButton.getContext().getResources(), R.color.__res_0x7f0609af);
            adProgressButton.i = 0;
            adProgressButton.invalidate();
        }
        C215175192s c215175192s = this.K;
        if (c215175192s != null && (viewGroup = c215175192s.b) != null) {
            viewGroup.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0150  */
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 741
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.button.AdNewNativeButtonComponent.LJJIJLIJ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdNewNativeButtonComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.H = new C1569180qpN(provider);
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(provider, 159));
        this.M = new AObjectS181S0100000_44(this, 70);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIL(C21401518iQ command) {
        ViewGroup viewGroup;
        C1673830tYA<C192F> c1673830tYA;
        C192F value;
        Intrinsics.checkNotNullParameter(command, "command");
        super.LJJIL(command);
        if (command.LIZ) {
            ViewGroup viewGroup2 = this.A;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
                return;
            }
            return;
        }
        C195J c195j = this.G;
        if ((c195j != null && (c1673830tYA = c195j.a) != null && (value = c1673830tYA.getValue()) != null && value.LIZ) || (viewGroup = this.A) == null) {
            return;
        }
        viewGroup.setVisibility(0);
    }

    public final void onClickEvent(String str) {
        C1569180qpN c1569180qpN = this.H;
        C1569170qpM c1569170qpM = new C1569170qpM();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("click_type", str);
        jSONObject.put("sub_refer", "new_native_button");
        c1569170qpM.LJII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        c1569180qpN.LJJJLZIJ(new C1566690qlM(c1569170qpM, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI(java.lang.String r19) {
        /*
            r18 = this;
            r0 = r19
            r1 = r18
            super.LJJJJI(r0)
            X.146D r2 = r1.a
            r10 = 0
            r14 = 0
            r0 = 1
            int r0 = X.AnonymousClass1916.LIZ(r2, r0, r10)
            r4 = -1
            if (r0 != r4) goto L1d
            X.192q r0 = r1.F
            if (r0 == 0) goto Laf
            int r0 = r0.LJFF
        L19:
            int r5 = r0 * 1000
            if (r5 >= 0) goto L1e
        L1d:
            r5 = 0
        L1e:
            com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM r3 = r1.d
            r0 = 1
            if (r3 == 0) goto L42
            X.0Je7 r6 = new X.0Je7
            X.146D r2 = r1.a
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r2.getAweme()
            if (r2 == 0) goto Lad
            java.lang.String r7 = r2.getAid()
        L31:
            long r8 = (long) r5
            kotlin.jvm.internal.ALambdaS981S0100000_44 r11 = new kotlin.jvm.internal.ALambdaS981S0100000_44
            r2 = 17
            r11.<init>(r1, r2)
            r12 = 0
            r13 = 20
            r6.<init>(r7, r8, r10, r11, r12, r13)
            r3.Yk1(r6, r0)
        L42:
            X.192q r3 = r1.F
            if (r3 == 0) goto Lab
            int r2 = r3.LJI
        L48:
            long r12 = (long) r2
            r7 = 1000(0x3e8, double:4.94E-321)
            long r12 = r12 * r7
            boolean r2 = r1.f
            if (r2 == 0) goto L96
            r5 = 0
            int r2 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r2 <= 0) goto L9d
            if (r3 == 0) goto L9b
            int r2 = r3.LJFF
        L5a:
            long r2 = (long) r2
            long r2 = r2 * r7
            X.146D r6 = r1.a
            r5 = 1
            int r5 = X.AnonymousClass1916.LIZ(r6, r5, r10)
            if (r5 != r4) goto L70
            X.192q r4 = r1.F
            if (r4 == 0) goto L99
            int r4 = r4.LJFF
        L6b:
            int r4 = r4 * 1000
            if (r4 < 0) goto L70
            r10 = r4
        L70:
            long r4 = (long) r10
            long r2 = r2 - r4
            long r12 = r12 - r2
            com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM r3 = r1.d
            if (r3 == 0) goto L96
            X.0Je7 r10 = new X.0Je7
            X.146D r2 = r1.a
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r2.getAweme()
            if (r2 == 0) goto L97
            java.lang.String r11 = r2.getAid()
        L85:
            kotlin.jvm.internal.ALambdaS981S0100000_44 r15 = new kotlin.jvm.internal.ALambdaS981S0100000_44
            r2 = 16
            r15.<init>(r1, r2)
            r16 = 0
            r17 = 20
            r10.<init>(r11, r12, r14, r15, r16, r17)
            r3.Yk1(r10, r0)
        L96:
            return
        L97:
            r11 = 0
            goto L85
        L99:
            r4 = 0
            goto L6b
        L9b:
            r2 = 0
            goto L5a
        L9d:
            com.ss.android.ugc.aweme.commercialize.views.AdProgressButton r1 = r1.E
            if (r1 == 0) goto L96
            r1.k = r0
            int r0 = r1.d
            r1.h = r0
            r1.invalidate()
            return
        Lab:
            r2 = 0
            goto L48
        Lad:
            r7 = 0
            goto L31
        Laf:
            r0 = 0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.button.AdNewNativeButtonComponent.LJJJJI(java.lang.String):void");
    }
}
