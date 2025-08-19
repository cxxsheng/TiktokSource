package com.ss.android.ugc.aweme.commercialize.depend;

import X.C199E;
import X.InterfaceC215339199a;
import android.content.Context;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.commercialize.egg.ICommerceEggDependProvider;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class CommerceEggDependProviderImpl implements ICommerceEggDependProvider {
    public static CommerceEggDependProviderImpl LIZIZ() {
        return new CommerceEggDependProviderImpl();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.199E] */
    @Override // com.ss.android.ugc.aweme.commercialize.egg.ICommerceEggDependProvider
    public final C199E LIZ() {
        return new InterfaceC215339199a() { // from class: X.199E
            @Override // X.InterfaceC215339199a
            public final void LIZJ() {
                C1572940qvR.LIZIZ("result_ad", "close", null, "egg").LIZIZ();
            }

            @Override // X.InterfaceC215339199a
            public final C19CA LIZ(Context context, String materialUrl) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(materialUrl, "materialUrl");
                return new C19CA(context, materialUrl);
            }

            @Override // X.InterfaceC215339199a
            public final boolean LIZIZ(Context context, String openUrl) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(openUrl, "openUrl");
                return AbstractC1566370qkq.LJIILLIIL(context, openUrl, false, null);
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x0014  */
            @Override // X.InterfaceC215339199a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL(android.content.Context r7, com.ss.android.ugc.aweme.commercialize.model.EasterEggInfo r8) {
                /*
                    r6 = this;
                    java.lang.String r0 = "context"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    r5 = 0
                    if (r8 != 0) goto L58
                    r0 = 1
                L9:
                    java.lang.String r4 = ""
                    r3 = 0
                    if (r0 == 0) goto L43
                    r2 = r4
                    if (r8 != 0) goto L49
                L11:
                    r1 = r4
                    if (r8 != 0) goto L4d
                    r0 = r4
                    if (r8 != 0) goto L51
                L17:
                    boolean r0 = X.AbstractC1566370qkq.LJIILLIIL(r7, r0, r5, r3)
                    if (r0 != 0) goto L42
                    X.0qKh r0 = com.ss.android.ugc.aweme.landpage.IAdLandPageService.Companion
                    r0.getClass()
                    com.ss.android.ugc.aweme.landpage.IAdLandPageService r0 = X.C1550160qKh.LIZ()
                    boolean r0 = r0.openLynxSchema(r7, r1)
                    if (r0 != 0) goto L42
                    com.ss.android.ugc.aweme.ad.container.api.IAdContainerService r1 = com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider.LIZ()
                    X.0qRM r0 = new X.0qRM
                    r0.<init>()
                    r0.LIZ = r7
                    r0.LJIIIZ = r2
                    r0.LIZIZ = r4
                    X.0qRL r0 = r0.LIZ()
                    r1.LJIIL(r0)
                L42:
                    return
                L43:
                    if (r8 == 0) goto L56
                    java.lang.String r2 = r8.getWebUrl()
                L49:
                    java.lang.String r1 = r8.getLynxUrl()
                L4d:
                    java.lang.String r0 = r8.getOpenUrl()
                L51:
                    java.lang.String r4 = r8.getWebTitle()
                    goto L17
                L56:
                    r2 = r3
                    goto L11
                L58:
                    r0 = 0
                    goto L9
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C199E.LIZLLL(android.content.Context, com.ss.android.ugc.aweme.commercialize.model.EasterEggInfo):void");
            }

            @Override // X.InterfaceC215339199a
            public final boolean LJ(Context context, String webUrl, Map map) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(webUrl, "webUrl");
                return AdContainerServiceProvider.LIZ().LJIIL(new C1554280qRL(context, webUrl, "", false, map, false, null, null, 4064));
            }
        };
    }
}
