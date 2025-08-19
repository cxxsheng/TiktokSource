package com.ss.android.ugc.aweme.sidebar.component.wallet;

import X.C0WYJ;
import X.C0WYK;
import X.C0WYL;
import X.C849860XFl;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarDataViewModel;
import com.ss.android.ugc.aweme.sidebar.component.assetinfo.AssetInfoComponent;
import java.lang.reflect.Type;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class WalletAssetInfoComponent extends AssetInfoComponent<C0WYK> {
    public SmartImageView D;
    public C0WYJ E;
    public SideBarWalletViewModel F;
    public final Lazy G;
    public final Lazy H;

    @Override // com.ss.android.ugc.aweme.sidebar.component.assetinfo.AssetInfoComponent
    public final Type LJJLIIIJILLIZJL() {
        Type type = new TypeToken<C0WYK>() { // from class: X.0WYM
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return type;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WalletAssetInfoComponent(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(sContext, 772));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(sContext, 773));
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.assetinfo.AssetInfoComponent
    public final void LJJLI(C0WYL c0wyl, boolean z) {
        int iLIZJ;
        Keva kevaAl1;
        C0WYK data = (C0WYK) c0wyl;
        Intrinsics.checkNotNullParameter(data, "data");
        C0WYJ c0wyjLJFF = data.LJFF();
        if (c0wyjLJFF != null) {
            if (z) {
                HomeSideBarDataViewModel homeSideBarDataViewModel = this.p;
                iLIZJ = 1;
                if (homeSideBarDataViewModel != null && (kevaAl1 = homeSideBarDataViewModel.al1()) != null) {
                    iLIZJ = kevaAl1.getInt("wallet_eye_state", 1);
                }
            } else {
                iLIZJ = c0wyjLJFF.LIZJ();
            }
            LJJLIIIJL(c0wyjLJFF, iLIZJ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    @Override // com.ss.android.ugc.aweme.sidebar.component.assetinfo.AssetInfoComponent
    /* renamed from: LJJLIIIJJIZ, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJL(X.C0WYK r7, boolean r8) {
        /*
            r6 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0WYJ r0 = r7.LJFF()
            r2 = 1
            if (r8 == 0) goto L5a
            com.ss.android.ugc.aweme.sidebar.HomeSideBarDataViewModel r0 = r6.p
            if (r0 == 0) goto L65
            com.bytedance.keva.Keva r1 = r0.al1()
            if (r1 == 0) goto L65
            java.lang.String r0 = "wallet_eye_state"
            int r0 = r1.getInt(r0, r2)
        L1c:
            if (r0 != 0) goto L65
            X.0WYK r5 = r7.LJ()
            java.util.List r0 = r5.LIZ()
            if (r0 == 0) goto L61
            java.util.Iterator r4 = r0.iterator()
        L2c:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L61
            java.lang.Object r3 = r4.next()
            X.0WY6 r3 = (X.C0WY6) r3
            kotlin.text.Regex r2 = new kotlin.text.Regex
            java.lang.String r0 = "(\\d+.\\d+)|(\\+\\d+.\\d+)|(\\-\\d+.\\d+)|(\\d+)|(\\+\\d+)|(\\-\\d+)|(¥\\d+.\\d+)|(\\+¥\\d+.\\d+)|(\\-¥\\d+.\\d+)|(¥\\d+)|(\\+¥\\d+)|(\\-¥\\d+)"
            r2.<init>(r0)
            java.lang.String r1 = r3.LJII()
            if (r1 != 0) goto L47
            java.lang.String r1 = ""
        L47:
            java.lang.String r0 = "**"
            java.lang.String r0 = r2.replace(r1, r0)
            r3.LJIIIZ(r0)
            int r0 = r3.LIZLLL()
            if (r0 != 0) goto L2c
            r3.LJIIIIZZ()
            goto L2c
        L5a:
            if (r0 == 0) goto L65
            int r0 = r0.LIZJ()
            goto L1c
        L61:
            super.LJJL(r5, r8)
            return
        L65:
            super.LJJL(r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.component.wallet.WalletAssetInfoComponent.LJJL(X.0WYK, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0138  */
    /* JADX WARN: Type inference failed for: r1v13, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJL(X.C0WYJ r8, int r9) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.component.wallet.WalletAssetInfoComponent.LJJLIIIJL(X.0WYJ, int):void");
    }
}
