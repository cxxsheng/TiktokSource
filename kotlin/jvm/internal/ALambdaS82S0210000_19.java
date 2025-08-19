package kotlin.jvm.internal;

import X.C0VEK;
import X.C774090UIa;
import android.os.Bundle;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity;
import com.ss.android.ugc.aweme.account.shared.reader.AccountManagerReader;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceViewBlock;
import com.ss.android.ugc.pendant_base.enhance_pendant.VideoPendantCircleStyle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes13.dex */
public class ALambdaS82S0210000_19 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS82S0210000_19 aLambdaS82S0210000_19) {
        if (aLambdaS82S0210000_19.z2) {
            ((AccountManagerReader) aLambdaS82S0210000_19.l1).LIZ((C0VEK) aLambdaS82S0210000_19.l0);
        } else {
            ((AccountManagerReader) aLambdaS82S0210000_19.l1).LIZLLL("com.ss.android.ugc.aweme", (C0VEK) aLambdaS82S0210000_19.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS82S0210000_19 aLambdaS82S0210000_19) {
        ((EnhanceViewBlock) aLambdaS82S0210000_19.l1).LLJZ((VideoPendantCircleStyle) aLambdaS82S0210000_19.l0);
        int i = C774090UIa.LIZ[((VideoPendantCircleStyle) aLambdaS82S0210000_19.l0).ordinal()];
        if (i != 1) {
            if (i == 2) {
                EnhanceViewBlock enhanceViewBlock = (EnhanceViewBlock) aLambdaS82S0210000_19.l1;
                boolean z = aLambdaS82S0210000_19.z2;
                enhanceViewBlock.getClass();
                GoldBoosterKtxKt.LIZ(new ALambdaS18S0120000_19(enhanceViewBlock, true, z, 2));
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            EnhanceViewBlock enhanceViewBlock2 = (EnhanceViewBlock) aLambdaS82S0210000_19.l1;
            boolean z2 = aLambdaS82S0210000_19.z2;
            enhanceViewBlock2.getClass();
            GoldBoosterKtxKt.LIZ(new ALambdaS18S0120000_19(enhanceViewBlock2, false, z2, 2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS82S0210000_19 r17) throws org.json.JSONException {
        /*
            r3 = r17
            java.lang.Object r8 = r3.l1
            com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity r8 = (com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity) r8
            java.lang.Object r5 = r3.l0
            android.os.Bundle r5 = (android.os.Bundle) r5
            boolean r1 = r3.z2
            r8.getClass()
            com.ss.android.ugc.aweme.profile.model.User r7 = X.C800460VLl.LIZJ()
            java.lang.String r4 = r7.getNickname()
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r7.getAvatarThumb()
            r2 = 1
            java.lang.String r6 = ""
            r12 = 0
            if (r0 == 0) goto L48
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r7.getAvatarThumb()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto L48
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L48
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r7.getAvatarThumb()
            if (r0 == 0) goto L48
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto L48
            java.lang.Object r0 = r0.get(r12)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L49
        L48:
            r0 = r6
        L49:
            com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsDataManager.LJIILIIL(r4, r0)
            r8.J4(r5)
            r8.E4(r5)
            if (r1 == 0) goto Lf2
            com.ss.android.ugc.aweme.profile.model.User r0 = X.C800460VLl.LIZJ()
            X.C800460VLl.LJIIIZ(r0, r2)
        L5b:
            kotlin.Lazy<com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor> r0 = com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor.LJI
            com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor r0 = X.C793460Uxh.LIZ()
            X.0V6U r0 = r0.LIZIZ
            r0.LIZIZ()
            java.lang.String r0 = "need_restart"
            boolean r0 = r5.getBoolean(r0)
            if (r0 != 0) goto L77
            com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor r0 = X.C793460Uxh.LIZ()
            X.0V6U r0 = r0.LIZIZ
            r0.LIZJ(r2)
        L77:
            java.lang.String r4 = "not_login_success_toast"
            if (r1 != 0) goto Lf0
            boolean r0 = r5.getBoolean(r4, r12)
            if (r0 != 0) goto Lf0
            r1 = 1
        L82:
            android.content.Intent r0 = r8.getIntent()
            r0.putExtra(r4, r1)
            if (r1 == 0) goto Lcf
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.account.business.experiment.AccountLoginThreadOptToastSettings.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Lcf
            com.bytedance.dux.toast.DuxToastV2 r7 = com.bytedance.dux.toast.DuxToastV2.INSTANCE
            r0 = 2131822757(0x7f1108a5, float:1.9278294E38)
            java.lang.String r4 = r8.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            java.lang.Object[] r1 = new java.lang.Object[r2]
            com.ss.android.ugc.aweme.profile.model.User r0 = X.C800460VLl.LIZJ()
            java.lang.String r0 = r0.getNickname()
            if (r0 == 0) goto Lb4
            r6 = r0
        Lb4:
            r1[r12] = r6
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r2)
            java.lang.String r9 = java.lang.String.format(r4, r0)
            java.lang.String r0 = "format(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)
            r10 = 0
            r16 = 252(0xfc, float:3.53E-43)
            r11 = r10
            r13 = r12
            r14 = r10
            r15 = r12
            r17 = r10
            com.bytedance.dux.toast.DuxToastV2.makeShowSystemToast$default(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
        Lcf:
            X.C800150VKg.LIZJ()
            com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity.H4()
            r8.finish()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.account.ui.theme.LoginShowThemeHelperV2.LIZ
            r8.c4()
            com.ss.android.ugc.aweme.account.ui.theme.LoginShowThemeHelperV2.LJFF()
            java.lang.Object r1 = r3.l1
            com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity r1 = (com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity) r1
            r1.k = r2
            java.lang.Object r0 = r3.l0
            android.os.Bundle r0 = (android.os.Bundle) r0
            r1.t4(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lf0:
            r1 = 0
            goto L82
        Lf2:
            com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity.F4()
            goto L5b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS82S0210000_19.invoke$0(kotlin.jvm.internal.ALambdaS82S0210000_19):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0210000_19(boolean z, AccountManagerReader accountManagerReader, C0VEK c0vek, int i) {
        super(0);
        this.$t = i;
        this.z2 = z;
        this.l1 = accountManagerReader;
        this.l0 = c0vek;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0210000_19(EnhanceViewBlock enhanceViewBlock, VideoPendantCircleStyle videoPendantCircleStyle, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = enhanceViewBlock;
        this.l0 = videoPendantCircleStyle;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0210000_19(BaseDYLoginActivity baseDYLoginActivity, Bundle bundle, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseDYLoginActivity;
        this.l0 = bundle;
        this.z2 = z;
    }
}
