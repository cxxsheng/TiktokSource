package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog;

import X.AbstractC995830buc;
import X.C547560LSt;
import X.C972830bJW;
import X.C983220baH;
import X.C987810bhg;
import X.C989900bl3;
import X.C994220bs1;
import X.C995440btz;
import X.C995480bu3;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.locallife.aweme.groupon.api.NearbyHalfType;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfDialogMobHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfScreenFmpManager;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.NumberOperationKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes17.dex */
public final class BulletLoadCallback extends AbstractC995830buc {
    public final C994220bs1 a;
    public final NearbyPageType b;
    public long c;
    public int d;
    public ILynxClientDelegate e;

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final ILynxClientDelegate getLynxClient() {
        return this.e;
    }

    @Override // X.AbstractC995830buc
    public final BulletLoadCallback LJJIIZI(int i) {
        this.d = i;
        return this;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
        this.e = iLynxClientDelegate;
    }

    public BulletLoadCallback(C994220bs1 openBuilder, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(openBuilder, "openBuilder");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.a = openBuilder;
        this.b = pageType;
        this.e = new ILynxClientDelegate.Base() { // from class: com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.BulletLoadCallback$lynxClient$1
            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onTimingSetup(final Map<String, Object> map) {
                super.onTimingSetup(map);
                final Ref.LongRef longRef = new Ref.LongRef();
                longRef.element = System.currentTimeMillis();
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "BulletLoadCallback$lynxClient$1_onTimingSetup");
                final BulletLoadCallback bulletLoadCallback = this.a;
                transmitHandler.postDelayed(new Runnable() { // from class: X.0buZ
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Removed duplicated region for block: B:22:0x0042  */
                    /* JADX WARN: Removed duplicated region for block: B:25:0x0052  */
                    /* JADX WARN: Removed duplicated region for block: B:30:0x0060 A[PHI: r2
                      0x0060: PHI (r2v1 long) = (r2v0 long), (r2v3 long), (r2v3 long) binds: [B:28:0x005d, B:16:0x002e, B:18:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            r7 = this;
                            java.util.Map<java.lang.String, java.lang.Object> r1 = r1
                            r6 = 0
                            if (r1 == 0) goto L63
                            java.lang.String r0 = "setup_timing"
                            java.lang.Object r1 = r1.get(r0)
                        Lb:
                            boolean r0 = r1 instanceof java.util.HashMap
                            if (r0 == 0) goto L12
                            r6 = r1
                            java.util.HashMap r6 = (java.util.HashMap) r6
                        L12:
                            r4 = 0
                            if (r6 == 0) goto L5b
                            java.lang.String r0 = "load_app_end"
                            java.lang.Object r0 = r6.get(r0)
                            if (r0 == 0) goto L5b
                            java.lang.Number r0 = com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.NumberOperationKt.LIZ(r0)
                            if (r0 == 0) goto L5b
                            long r2 = r0.longValue()
                        L28:
                            java.lang.String r0 = "draw_end"
                            java.lang.Object r0 = r6.get(r0)
                            if (r0 == 0) goto L60
                            java.lang.Number r0 = com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.NumberOperationKt.LIZ(r0)
                            if (r0 == 0) goto L60
                            long r0 = r0.longValue()
                        L3a:
                            long r1 = java.lang.Math.max(r2, r0)
                            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                            if (r0 <= 0) goto L46
                            kotlin.jvm.internal.Ref$LongRef r0 = r2
                            r0.element = r1
                        L46:
                            X.0bJW<com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfScreenFmpManager> r0 = com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfScreenFmpManager.LJIIJ
                            com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.BulletLoadCallback r0 = r3
                            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r0.b
                            com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfScreenFmpManager r3 = X.C983220baH.LIZ(r0)
                            if (r3 == 0) goto L5a
                            kotlin.jvm.internal.Ref$LongRef r0 = r2
                            long r1 = r0.element
                            r0 = 1
                            r3.LIZIZ(r0, r1)
                        L5a:
                            return
                        L5b:
                            r2 = 0
                            if (r6 == 0) goto L60
                            goto L28
                        L60:
                            r0 = 0
                            goto L3a
                        L63:
                            r1 = r6
                            goto Lb
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC995800buZ.run():void");
                    }
                }, 5000L);
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onFirstScreen(IKitViewService iKitViewService) {
                long jCurrentTimeMillis;
                NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ;
                Integer style;
                NearbyHalfScreenStruct halfScreen;
                NearbyHalfScreenStruct halfScreen2;
                String contentUrl;
                NearbyHalfScreenStruct halfScreen3;
                BulletLoadCallback bulletLoadCallback = this.a;
                NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ = bulletLoadCallback.a.LJFF;
                if (nearbyBottomDialogStructLJIIIZ == null) {
                    nearbyBottomDialogStructLJIIIZ = C989900bl3.LJIIIZ(bulletLoadCallback.b);
                }
                if (this.a.c > 0) {
                    jCurrentTimeMillis = System.currentTimeMillis() - this.a.c;
                } else {
                    jCurrentTimeMillis = 0;
                }
                BulletLoadCallback bulletLoadCallback2 = this.a;
                C995440btz c995440btzLIZ = C995480bu3.LIZ(bulletLoadCallback2.a.LIZJ, new ALambdaS496S0200000_23(nearbyBottomDialogStructLJIIIZ, bulletLoadCallback2, 6));
                C972830bJW<NearbyHalfDialogMobHelper> c972830bJW = NearbyHalfDialogMobHelper.LIZJ;
                NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ2 = C987810bhg.LIZ(this.a.b);
                String id = null;
                if (nearbyHalfDialogMobHelperLIZ2 != null) {
                    NearbyBottomDialogStruct nearbyBottomDialogStruct = this.a.a.LJFF;
                    if (nearbyBottomDialogStruct != null && (halfScreen3 = nearbyBottomDialogStruct.getHalfScreen()) != null) {
                        contentUrl = halfScreen3.getContentUrl();
                    } else {
                        contentUrl = null;
                    }
                    nearbyHalfDialogMobHelperLIZ2.LIZLLL(c995440btzLIZ, jCurrentTimeMillis, contentUrl, null, Integer.valueOf(this.a.d));
                }
                BulletLoadCallback bulletLoadCallback3 = this.a;
                bulletLoadCallback3.c = 0L;
                if (bulletLoadCallback3.d == 1 && (nearbyHalfDialogMobHelperLIZ = C987810bhg.LIZ(bulletLoadCallback3.b)) != null) {
                    if (nearbyBottomDialogStructLJIIIZ != null && (halfScreen2 = nearbyBottomDialogStructLJIIIZ.getHalfScreen()) != null) {
                        style = halfScreen2.getStyle();
                    } else {
                        style = null;
                    }
                    int iLIZIZ = C547560LSt.LIZIZ(0, style);
                    if (nearbyBottomDialogStructLJIIIZ != null && (halfScreen = nearbyBottomDialogStructLJIIIZ.getHalfScreen()) != null) {
                        id = halfScreen.getId();
                    }
                    String str = "";
                    if (id != null) {
                        str = id;
                    }
                    NearbyHalfDialogMobHelper.LJIIIIZZ(nearbyHalfDialogMobHelperLIZ, 1, iLIZIZ, str, "redirect", null, null, 48);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
                Integer num;
                super.onTimingUpdate(map, map2, str);
                Object obj = null;
                if (map != null) {
                    obj = map.get("__lynx_timing_actual_fmp");
                }
                if (obj instanceof HashMap) {
                    HashMap map3 = (HashMap) obj;
                    int iIntValue = 0;
                    if (map3 != null && (!map3.isEmpty())) {
                        Object obj2 = map3.get("draw_end");
                        if (obj2 != null && (num = NumberOperationKt.toInt(obj2)) != null) {
                            iIntValue = num.intValue();
                        }
                        C972830bJW<NearbyHalfScreenFmpManager> c972830bJW = NearbyHalfScreenFmpManager.LJIIJ;
                        NearbyHalfScreenFmpManager nearbyHalfScreenFmpManagerLIZ = C983220baH.LIZ(this.a.b);
                        if (nearbyHalfScreenFmpManagerLIZ != null) {
                            nearbyHalfScreenFmpManagerLIZ.LIZIZ(2, iIntValue);
                        }
                    }
                }
            }
        };
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onLoadStart(uri, iBulletContainer);
        C972830bJW<NearbyHalfScreenFmpManager> c972830bJW = NearbyHalfScreenFmpManager.LJIIJ;
        NearbyHalfScreenFmpManager nearbyHalfScreenFmpManagerLIZ = C983220baH.LIZ(this.b);
        if (nearbyHalfScreenFmpManagerLIZ != null) {
            nearbyHalfScreenFmpManagerLIZ.LJFF(NearbyHalfType.COMMON_HALF);
        }
        this.c = System.currentTimeMillis();
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        KitType kitType;
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onLoadUriSuccess(uri, iKitViewService);
        if (iKitViewService != null) {
            kitType = iKitViewService.getKitType();
        } else {
            kitType = null;
        }
        if (kitType == KitType.WEB) {
            C972830bJW<NearbyHalfScreenFmpManager> c972830bJW = NearbyHalfScreenFmpManager.LJIIJ;
            NearbyHalfScreenFmpManager nearbyHalfScreenFmpManagerLIZ = C983220baH.LIZ(this.b);
            if (nearbyHalfScreenFmpManagerLIZ != null) {
                nearbyHalfScreenFmpManagerLIZ.LIZIZ(0, System.currentTimeMillis());
            }
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ;
        Integer style;
        NearbyHalfScreenStruct halfScreen;
        NearbyHalfScreenStruct halfScreen2;
        String contentUrl;
        NearbyHalfScreenStruct halfScreen3;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ = this.a.LJFF;
        if (nearbyBottomDialogStructLJIIIZ == null) {
            nearbyBottomDialogStructLJIIIZ = C989900bl3.LJIIIZ(this.b);
        }
        C995440btz c995440btzLIZ = C995480bu3.LIZ(this.a.LIZJ, new ALambdaS496S0200000_23(nearbyBottomDialogStructLJIIIZ, this, 7));
        C972830bJW<NearbyHalfDialogMobHelper> c972830bJW = NearbyHalfDialogMobHelper.LIZJ;
        NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ2 = C987810bhg.LIZ(this.b);
        String id = null;
        if (nearbyHalfDialogMobHelperLIZ2 != null) {
            if (nearbyBottomDialogStructLJIIIZ != null && (halfScreen3 = nearbyBottomDialogStructLJIIIZ.getHalfScreen()) != null) {
                contentUrl = halfScreen3.getContentUrl();
            } else {
                contentUrl = null;
            }
            String str = "";
            if (contentUrl != null) {
                str = contentUrl;
            }
            nearbyHalfDialogMobHelperLIZ2.LIZLLL(c995440btzLIZ, 0L, str, e.getMessage(), Integer.valueOf(this.d));
        }
        if (this.d == 1 && (nearbyHalfDialogMobHelperLIZ = C987810bhg.LIZ(this.b)) != null) {
            if (nearbyBottomDialogStructLJIIIZ != null && (halfScreen2 = nearbyBottomDialogStructLJIIIZ.getHalfScreen()) != null) {
                style = halfScreen2.getStyle();
            } else {
                style = null;
            }
            int iLIZIZ = C547560LSt.LIZIZ(0, style);
            if (nearbyBottomDialogStructLJIIIZ != null && (halfScreen = nearbyBottomDialogStructLJIIIZ.getHalfScreen()) != null) {
                id = halfScreen.getId();
            }
            NearbyHalfDialogMobHelper.LJIIIIZZ(nearbyHalfDialogMobHelperLIZ, 0, iLIZIZ, C547560LSt.LJFF(id), "redirect", e.getMessage(), null, 32);
        }
        C972830bJW<NearbyHalfScreenFmpManager> c972830bJW2 = NearbyHalfScreenFmpManager.LJIIJ;
        NearbyHalfScreenFmpManager nearbyHalfScreenFmpManagerLIZ = C983220baH.LIZ(this.b);
        if (nearbyHalfScreenFmpManagerLIZ != null) {
            nearbyHalfScreenFmpManagerLIZ.LJI();
        }
    }
}
