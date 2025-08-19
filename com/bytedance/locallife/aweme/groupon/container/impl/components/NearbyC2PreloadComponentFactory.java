package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C975920bOV;
import X.C981240bX5;
import X.InterfaceC973680bKt;
import X.InterfaceC980940bWb;
import X.InterfaceC988370bia;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.UtilsKt;
import com.bytedance.locallife.aweme.groupon.container.api.NearbyPageConfig;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.task.PreloadDiamondTask;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2PreloadComponentFactory implements INearbyC2ComponentFactory {
    public static NearbyC2PreloadComponentFactory LIZJ() {
        return new NearbyC2PreloadComponentFactory();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final String getId() {
        return "com.ss.android.ugc.aweme.container.c2.c2_impl.components.NearbyC2PreloadComponent";
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final int priority() {
        return C981240bX5.LIZ();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final boolean LIZIZ(InterfaceC973680bKt nearbyC2Context) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        return C975920bOV.LIZ(nearbyC2Context.getPageType());
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final InterfaceC988370bia LIZ(final InterfaceC973680bKt nearbyC2Context, final InterfaceC980940bWb pageAbility) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        return new AbstractC981210bX2(nearbyC2Context, pageAbility) { // from class: X.0biV
            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void onDestroy() {
            }

            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void onStop() {
                super.onStop();
                C974340bLx c974340bLx = C974340bLx.LIZ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                Lazy lazy = UtilsKt.LIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("keva_repo_nearby_preload_record", 1).storeLong("last_enter_groupon_timestamps", jCurrentTimeMillis);
            }

            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void onCreate() {
                if (this.a.getPageType() == NearbyPageType.TAB_GROUP_BUY) {
                    PreloadDiamondTask.a.getClass();
                    PreloadDiamondTask.f = true;
                }
                C974340bLx c974340bLx = C974340bLx.LIZ;
                C974340bLx.LIZ(this.c, this.e);
                Context contextLJIILIIL = LJIILIIL();
                if (contextLJIILIIL != null) {
                    C990190blW.LIZLLL.LJIIIIZZ(this.c, this.e);
                    C990210blY.LIZLLL.LJIIIIZZ(this.c, this.e);
                    C989950bl8.LIZLLL.LJIIIIZZ(this.c, this.e);
                    DuxFontHelper.INSTANCE.getFont(contextLJIILIIL, "DouyinSansBold.otf", new DuxFontHelper.Callback() { // from class: X.0QMy
                        @Override // com.bytedance.dux.font.DuxFontHelper.Callback
                        public final void onFailed(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                        }

                        @Override // com.bytedance.dux.font.DuxFontHelper.Callback
                        public final void onSuccess(Typeface result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                        }
                    }, "dux_typeface", 6000L);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(nearbyC2Context, pageAbility);
                Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
                Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
            }

            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void onViewCreated(View view, Bundle bundle) {
                Boolean boolValueOf;
                Intrinsics.checkNotNullParameter(view, "view");
                super.onViewCreated(view, bundle);
                C976390bPG c976390bPG = NearbyPageConfig.Companion;
                NearbyPageType nearbyPageType = this.e;
                c976390bPG.getClass();
                NearbyPageConfig nearbyPageConfigLIZ = C976390bPG.LIZ(nearbyPageType);
                if (nearbyPageConfigLIZ != null) {
                    boolValueOf = Boolean.valueOf(nearbyPageConfigLIZ.needRequestDiamond());
                } else {
                    boolValueOf = null;
                }
                if (C547560LSt.LIZLLL(boolValueOf, true)) {
                    C990330blk c990330blk = PreloadDiamondTask.a;
                    Context contextLJIILIIL = LJIILIIL();
                    c990330blk.getClass();
                    C990330blk.LIZJ(contextLJIILIIL);
                    if (LJIILIIL() != null) {
                        C990330blk.LIZIZ(true);
                        C990330blk.LIZ(true);
                    }
                    C1000950c2s c1000950c2s = C1000950c2s.LIZ;
                    NearbyPageType nearbyPageType2 = this.e;
                    c1000950c2s.getClass();
                    C1000950c2s.LIZIZ(nearbyPageType2);
                }
            }
        };
    }
}
