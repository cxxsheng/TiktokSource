package com.ss.android.ugc.aweme.main;

import X.C0M1D;
import X.C1229440hzP;
import X.InterfaceC1659530tB6;
import X.InterfaceC2209471BSs;
import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class MobTabMisclickComponent extends AbsFeedComponent {
    public long j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MobTabMisclickComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStart() {
        if (System.currentTimeMillis() - C1229440hzP.LIZ < PageSessionHandleDelay.DEFAULT) {
            C1229440hzP.LIZ(this.a.feedDataContext().getCurrentItem(), "video_shoot_page");
        }
        if (System.currentTimeMillis() - C1229440hzP.LIZIZ < PageSessionHandleDelay.DEFAULT) {
            C1229440hzP.LIZ(this.a.feedDataContext().getCurrentItem(), "challenge");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobTabMisclickComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C0M1D.LIZ(LJJLIIJ()).x7(new InterfaceC2209471BSs() { // from class: X.19dl
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(java.lang.String r7, java.lang.String r8, boolean r9, boolean r10) {
                /*
                    r6 = this;
                    java.lang.String r1 = "HOME"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r1)
                    if (r0 == 0) goto L11
                    com.ss.android.ugc.aweme.main.MobTabMisclickComponent r2 = r6.a
                    long r0 = java.lang.System.currentTimeMillis()
                    r2.j = r0
                L10:
                    return
                L11:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r1)
                    if (r0 == 0) goto L10
                    long r4 = java.lang.System.currentTimeMillis()
                    com.ss.android.ugc.aweme.main.MobTabMisclickComponent r3 = r6.a
                    long r0 = r3.j
                    long r4 = r4 - r0
                    r1 = 3000(0xbb8, double:1.482E-320)
                    int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                    if (r0 >= 0) goto L10
                    X.0tB6 r0 = r3.a
                    com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r0 = r0.feedDataContext()
                    com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.getCurrentItem()
                    com.ss.android.ugc.aweme.main.MobTabMisclickComponent r0 = r6.a
                    r0.getClass()
                    if (r8 == 0) goto L3e
                    int r0 = r8.hashCode()
                    switch(r0) {
                        case -1382453013: goto L44;
                        case 2358804: goto L4f;
                        case 2614219: goto L5a;
                        case 1570034309: goto L65;
                        case 1817586351: goto L70;
                        default: goto L3e;
                    }
                L3e:
                    java.lang.String r0 = ""
                L40:
                    X.C1229440hzP.LIZ(r1, r0)
                    return
                L44:
                    java.lang.String r0 = "NOTIFICATION"
                    boolean r0 = r8.equals(r0)
                    if (r0 == 0) goto L3e
                    java.lang.String r0 = "homepage_message"
                    goto L40
                L4f:
                    java.lang.String r0 = "MALL"
                    boolean r0 = r8.equals(r0)
                    if (r0 == 0) goto L3e
                    java.lang.String r0 = "homepage_mall"
                    goto L40
                L5a:
                    java.lang.String r0 = "USER"
                    boolean r0 = r8.equals(r0)
                    if (r0 == 0) goto L3e
                    java.lang.String r0 = "personal_homepage"
                    goto L40
                L65:
                    java.lang.String r0 = "FAMILIAR"
                    boolean r0 = r8.equals(r0)
                    if (r0 == 0) goto L3e
                    java.lang.String r0 = "homepage_familiar"
                    goto L40
                L70:
                    java.lang.String r0 = "HOTSPOT"
                    boolean r0 = r8.equals(r0)
                    if (r0 == 0) goto L3e
                    java.lang.String r0 = "challenge"
                    goto L40
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C21627419dl.LIZ(java.lang.String, java.lang.String, boolean, boolean):void");
            }

            @Override // X.InterfaceC2209471BSs
            public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle2) {
                LIZ(str, str2, z, z2);
            }
        });
    }
}
