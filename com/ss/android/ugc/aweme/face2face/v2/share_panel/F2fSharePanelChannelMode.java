package com.ss.android.ugc.aweme.face2face.v2.share_panel;

import X.C0W6H;
import X.C1081400e8d;
import X.C1085200eEl;
import X.C1384720m1r;
import X.C1389490m9Y;
import X.C14A2;
import X.C19452010wl;
import X.InterfaceC1081140e8D;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.face2face.experiment.SharePanelF2fEntranceExp;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

/* loaded from: classes24.dex */
public final class F2fSharePanelChannelMode extends ShareChannelModel {
    public final Lazy u = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(280));
    public final ChannelKey v = ChannelKey.f2f;
    public final int w = 1;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.v;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return F2fSharePanelChannelItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.w;
    }

    public final C1384720m1r LJJIIJZLJL() {
        return (C1384720m1r) this.u.getValue();
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        String strLJIJJ = C0W6H.LIZIZ().LJIJJ();
        if (strLJIJJ == null || strLJIJJ.length() <= 0) {
            strLJIJJ = "面对面";
        }
        return new C1085200eEl(strLJIJJ, "");
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        if (!((Boolean) SharePanelF2fEntranceExp.LIZ.getValue()).booleanValue()) {
            return false;
        }
        if (C19452010wl.LIZIZ.LJFF().LJI(C1081400e8d.LIZ(this))) {
            return true;
        }
        if (!C1389490m9Y.LIZ(C1081400e8d.LIZ(this)) || C14A2.LIZ() || C14A2.LIZIZ(AppMonitor.INSTANCE.getCurrentActivity())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0025 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1HEQ LJIJJ() {
        /*
            r6 = this;
            X.0m1r r0 = r6.LJJIIJZLJL()
            r5 = 0
            if (r0 == 0) goto L1a
            com.ss.android.ugc.aweme.sharer.model.VisualMode r1 = r6.n
            com.ss.android.ugc.aweme.sharer.model.VisualMode r0 = com.ss.android.ugc.aweme.sharer.model.VisualMode.night
            if (r1 != r0) goto L1a
            X.0m1r r0 = r6.LJJIIJZLJL()
            if (r0 == 0) goto L49
            java.lang.String r0 = r0.LIZJ()
        L17:
            if (r0 == 0) goto L49
            goto L25
        L1a:
            X.0m1r r0 = r6.LJJIIJZLJL()
            if (r0 == 0) goto L49
            java.lang.String r0 = r0.LIZLLL()
            goto L17
        L25:
            android.net.Uri r1 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L2d
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L2d
            goto L40
        L2d:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.fac1.v2.sha66.f2f"
            java.lang.String r0 = "gfil1duxstyic"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L40:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L47
            r5 = r1
        L47:
            android.net.Uri r5 = (android.net.Uri) r5
        L49:
            java.lang.String r4 = "default"
            if (r5 == 0) goto L56
            X.1HEQ r3 = new X.1HEQ
            r0 = 2131238122(0x7f081cea, float:1.8092514E38)
            r3.<init>(r0, r0, r4, r5)
            return r3
        L56:
            X.1HEQ r3 = new X.1HEQ
            r2 = 2131100078(0x7f0601ae, float:1.7812527E38)
            r1 = 2131100077(0x7f0601ad, float:1.7812525E38)
            r0 = 2131243209(0x7f0830c9, float:1.8102831E38)
            r3.<init>(r4, r0, r2, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.face2face.v2.share_panel.F2fSharePanelChannelMode.LJIJJ():X.1HEQ");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0025 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // X.InterfaceC1088310eJm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1HEQ getIcon() {
        /*
            r6 = this;
            X.0m1r r0 = r6.LJJIIJZLJL()
            r5 = 0
            if (r0 == 0) goto L1a
            com.ss.android.ugc.aweme.sharer.model.VisualMode r1 = r6.n
            com.ss.android.ugc.aweme.sharer.model.VisualMode r0 = com.ss.android.ugc.aweme.sharer.model.VisualMode.night
            if (r1 != r0) goto L1a
            X.0m1r r0 = r6.LJJIIJZLJL()
            if (r0 == 0) goto L56
            java.lang.String r0 = r0.LIZ()
        L17:
            if (r0 == 0) goto L56
            goto L25
        L1a:
            X.0m1r r0 = r6.LJJIIJZLJL()
            if (r0 == 0) goto L56
            java.lang.String r0 = r0.LIZIZ()
            goto L17
        L25:
            android.net.Uri r1 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L2d
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L2d
            goto L40
        L2d:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.fac1.v2.sha66.f2f"
            java.lang.String r0 = "gic"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L40:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L47
            r5 = r1
        L47:
            android.net.Uri r5 = (android.net.Uri) r5
            if (r5 == 0) goto L56
            X.1HEQ r3 = new X.1HEQ
            java.lang.String r1 = "default"
            r0 = 2131238122(0x7f081cea, float:1.8092514E38)
            r3.<init>(r0, r0, r1, r5)
            return r3
        L56:
            X.1HEQ r3 = new X.1HEQ
            r2 = 2131243208(0x7f0830c8, float:1.810283E38)
            r1 = 2131243207(0x7f0830c7, float:1.8102827E38)
            java.lang.String r0 = ".png"
            r3.<init>(r0, r2, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.face2face.v2.share_panel.F2fSharePanelChannelMode.getIcon():X.1HEQ");
    }
}
