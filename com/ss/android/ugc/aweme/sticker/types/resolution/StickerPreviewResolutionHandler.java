package com.ss.android.ugc.aweme.sticker.types.resolution;

import X.C017L;
import X.C0R8K;
import X.C0RFV;
import X.C0ROC;
import X.C1G59;
import X.C2061807vh;
import X.C418520GMl;
import X.C700190RRu;
import X.C700320RSh;
import X.C700330RSi;
import X.C704590Rde;
import X.InterfaceC692890Qzs;
import X.InterfaceC700130RRo;
import X.InterfaceC700170RRs;
import Y.AComparatorS799S0100000_16;
import Y.AConsumerS103S0100000_16;
import Y.AObjectS154S0100000_16;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.RetakeVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.aweme.sticker.view.api.StickerViewState;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.VEDisplaySettings;
import com.ss.android.vesdk.VESize;
import io.reactivex.Observable;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public final class StickerPreviewResolutionHandler implements InterfaceC700170RRs {
    public final InterfaceC700130RRo a;
    public final ShortVideoContext b;
    public final Function1<VEDisplaySettings, Unit> c;
    public final Function2<Integer, Integer, Unit> d;
    public final Lazy e;
    public String f;
    public C0ROC g;

    @Override // X.InterfaceC700170RRs
    public final int getPriority() {
        return C700190RRu.LIZ();
    }

    public final C2061807vh LIZIZ() {
        return (C2061807vh) this.e.getValue();
    }

    public final void LIZJ() {
        Observable<StickerViewState> observableLJLIL;
        C0ROC c0roc = this.g;
        if (c0roc != null) {
            c0roc.nF(new AObjectS154S0100000_16(this, 18));
        }
        C0ROC c0roc2 = this.g;
        if (c0roc2 != null && (observableLJLIL = c0roc2.LJLIL()) != null) {
            observableLJLIL.subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 878), 61));
        }
    }

    public final void LJII() {
        boolean z;
        boolean z2;
        RetakeVideoContext retakeVideoContext;
        String str;
        String recordDowngradeResolution;
        List<String> listLIZIZ;
        String effect_id;
        List<String> listLIZ;
        C2061807vh c2061807vhLIZIZ = LIZIZ();
        if (c2061807vhLIZIZ != null && Intrinsics.areEqual(c2061807vhLIZIZ.LIZJ(), Boolean.TRUE)) {
            C2061807vh c2061807vhLIZIZ2 = LIZIZ();
            if (c2061807vhLIZIZ2 != null && (listLIZ = c2061807vhLIZIZ2.LIZ()) != null && listLIZ.contains(this.f)) {
                return;
            }
            C2061807vh c2061807vhLIZIZ3 = LIZIZ();
            String str2 = null;
            if (c2061807vhLIZIZ3 != null && (listLIZIZ = c2061807vhLIZIZ3.LIZIZ()) != null) {
                Effect currentEffect = this.a.getCurrentEffect();
                if (currentEffect != null) {
                    effect_id = currentEffect.getEffect_id();
                } else {
                    effect_id = null;
                }
                if (CollectionsKt___CollectionsKt.contains(listLIZIZ, effect_id)) {
                    return;
                }
            }
            if (!this.b.LJLLLL() && !this.b.LJJIIJ()) {
                Intrinsics.checkNotNullExpressionValue(this.b.LJI(), "getCurShootingSegments(...)");
                if ((!r1.isEmpty()) && this.b.LJII() > 0 && (recordDowngradeResolution = this.b.getEditReportModel().getRecordDowngradeResolution()) != null && !StringsKt__StringsKt.isBlank(recordDowngradeResolution)) {
                    z = true;
                } else {
                    z = false;
                }
                CameraComponentModel cameraComponentModel = this.b.b;
                if (cameraComponentModel.k && (retakeVideoContext = cameraComponentModel.C) != null && (str = retakeVideoContext.j) != null && !StringsKt__StringsKt.isBlank(str)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z || z2) {
                    String recordDowngradeResolution2 = this.b.getEditReportModel().getRecordDowngradeResolution();
                    if (recordDowngradeResolution2 == null) {
                        RetakeVideoContext retakeVideoContext2 = this.b.b.C;
                        if (retakeVideoContext2 != null) {
                            str2 = retakeVideoContext2.j;
                        }
                    } else {
                        str2 = recordDowngradeResolution2;
                    }
                    int[] iArrLJIIL = C704590Rde.LJIIL(str2);
                    if (iArrLJIIL != null) {
                        int[] iArrLJIIJJI = C704590Rde.LJIIJJI();
                        C418520GMl c418520GMl = C418520GMl.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("backToRecord updateDowngradeResolutionIfNeeded size: ");
                        sb.append(Arrays.toString(iArrLJIIL));
                        sb.append(", origin_size: ");
                        sb.append(Arrays.toString(iArrLJIIJJI));
                        C1G59.LJIILJJIL(c418520GMl, "StickerResolution", StringBuilderCache.release(sb));
                        VESize vESize = new VESize(iArrLJIIL[0], iArrLJIIL[1]);
                        Function1<VEDisplaySettings, Unit> function1 = this.c;
                        VEDisplaySettings.Builder builder = new VEDisplaySettings.Builder();
                        builder.setRenderSize(vESize);
                        VEDisplaySettings vEDisplaySettingsBuild = builder.build();
                        Intrinsics.checkNotNullExpressionValue(vEDisplaySettingsBuild, "build(...)");
                        function1.invoke(vEDisplaySettingsBuild);
                        this.d.invoke(Integer.valueOf(vESize.width), Integer.valueOf(vESize.height));
                    }
                }
            }
        }
    }

    public static String LIZ(String str) {
        List<String> listLIZ = C017L.LIZ();
        if (listLIZ != null) {
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(listLIZ, new AComparatorS799S0100000_16(new Function2<String, String, Integer>() { // from class: com.ss.android.ugc.aweme.sticker.types.resolution.StickerPreviewResolutionHandler$findDowngradeResolution$videoSizeCategory$1
                /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
                @Override // kotlin.jvm.functions.Function2
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Integer invoke(java.lang.String r18, java.lang.String r19) {
                    /*
                        r17 = this;
                        r11 = r19
                        r5 = r18
                        java.lang.String r5 = (java.lang.String) r5
                        java.lang.String r11 = (java.lang.String) r11
                        r7 = 0
                        if (r5 != 0) goto L12
                        if (r11 != 0) goto L12
                    Ld:
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
                        return r0
                    L12:
                        if (r5 != 0) goto L18
                        if (r11 == 0) goto L18
                        r7 = -1
                        goto Ld
                    L18:
                        if (r5 == 0) goto L1e
                        if (r11 != 0) goto L1e
                        r7 = 1
                        goto Ld
                    L1e:
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
                        java.lang.String r3 = "x"
                        r2 = 2
                        r1 = 0
                        boolean r0 = kotlin.text.StringsKt.contains$default(r5, r3, r7, r2, r1)
                        if (r0 == 0) goto L75
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r11)
                        boolean r0 = kotlin.text.StringsKt.contains$default(r11, r3, r7, r2, r1)
                        if (r0 == 0) goto L75
                        java.lang.String[] r6 = new java.lang.String[]{r3}     // Catch: java.lang.Throwable -> L64
                        r9 = 6
                        r10 = 0
                        r8 = r7
                        java.util.List r0 = kotlin.text.StringsKt.split$default(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L64
                        java.lang.Object r0 = r0.get(r7)     // Catch: java.lang.Throwable -> L64
                        java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L64
                        int r1 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> L64
                        java.lang.String[] r12 = new java.lang.String[]{r3}     // Catch: java.lang.Throwable -> L64
                        r13 = r7
                        r14 = r7
                        r15 = r9
                        r16 = r10
                        java.util.List r0 = kotlin.text.StringsKt.split$default(r11, r12, r13, r14, r15, r16)     // Catch: java.lang.Throwable -> L64
                        java.lang.Object r0 = r0.get(r7)     // Catch: java.lang.Throwable -> L64
                        java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L64
                        int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> L64
                        int r1 = r1 - r0
                        r7 = r1
                        goto Ld
                    L64:
                        r4 = move-exception
                        java.lang.String r3 = "java/lang/Throwable"
                        java.lang.String r2 = "1"
                        java.lang.String r1 = "c.s.a.u.aw.st.ty.res11.StickerPreviewResolutionHandler$findDowngradeResolution$videoSizeCategory$1"
                        java.lang.String r0 = "inv1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                        int r7 = r5.compareTo(r11)
                        goto Ld
                    L75:
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r11)
                        int r7 = r5.compareTo(r11)
                        goto Ld
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.types.resolution.StickerPreviewResolutionHandler$findDowngradeResolution$videoSizeCategory$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                }
            }, 1));
            int i = 1;
            if (listSortedWith != null && !listSortedWith.isEmpty()) {
                C418520GMl c418520GMl = C418520GMl.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("findDowngradeResolution sorted categoryList ");
                sb.append(Arrays.toString(listSortedWith.toArray(new String[0])));
                C1G59.LJIILJJIL(c418520GMl, "StickerResolution", StringBuilderCache.release(sb));
                int iIndexOf = listSortedWith.indexOf(str);
                if (iIndexOf >= 0) {
                    while (true) {
                        int i2 = iIndexOf - i;
                        if (i2 < 0) {
                            break;
                        }
                        String str2 = (String) listSortedWith.get(i2);
                        if (!Intrinsics.areEqual(str, str2)) {
                            return str2;
                        }
                        i++;
                    }
                }
            }
        }
        return str;
    }

    public final void LJ(Effect effect) {
        String effect_id;
        C2061807vh c2061807vhLIZIZ = LIZIZ();
        if (c2061807vhLIZIZ != null && Intrinsics.areEqual(c2061807vhLIZIZ.LIZJ(), Boolean.TRUE)) {
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("modifyStickerChosen sticker:");
            if (effect != null) {
                effect_id = effect.getEffect_id();
            } else {
                effect_id = null;
            }
            sb.append(effect_id);
            C1G59.LJIILJJIL(c418520GMl, "StickerResolution", StringBuilderCache.release(sb));
            if (effect != null && (!StringsKt__StringsKt.isBlank(effect.getEffect_id()))) {
                LJI(new C700330RSi(effect, 0, RequestSource.RECOVER, false, null), LIZIZ());
            } else {
                LJFF(new C700320RSh(null, 0, RequestSource.RECOVER, null, null, 32), LIZIZ());
            }
        }
    }

    @Override // X.InterfaceC700170RRs
    public final StickerHandleResponse LJJIJLIJ(C0RFV chain, C0R8K session) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(chain, "chain");
        C2061807vh c2061807vhLIZIZ = LIZIZ();
        if (c2061807vhLIZIZ != null && Intrinsics.areEqual(c2061807vhLIZIZ.LIZJ(), Boolean.TRUE)) {
            if (session instanceof C700330RSi) {
                LJI(session, LIZIZ());
            } else if (session instanceof C700320RSh) {
                LJFF(session, LIZIZ());
            }
            return chain.LIZ(session);
        }
        return chain.LIZ(session);
    }

    public final boolean LIZLLL(C0R8K c0r8k, C2061807vh c2061807vh) {
        boolean zAreEqual;
        String effect_id;
        if (c2061807vh != null) {
            zAreEqual = Intrinsics.areEqual(c2061807vh.LIZJ(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        String effect_id2 = null;
        if (!zAreEqual) {
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sticker:");
            Effect effectLIZ = c0r8k.LIZ();
            if (effectLIZ != null) {
                effect_id2 = effectLIZ.getEffect_id();
            }
            sb.append(effect_id2);
            sb.append(" resolution downgrade experiment not open");
            C1G59.LJIILJJIL(c418520GMl, "StickerResolution", StringBuilderCache.release(sb));
            return true;
        }
        List<String> listLIZ = c2061807vh.LIZ();
        if (listLIZ != null && listLIZ.contains(this.f)) {
            C418520GMl c418520GMl2 = C418520GMl.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sticker:");
            Effect effectLIZ2 = c0r8k.LIZ();
            if (effectLIZ2 != null) {
                effect_id2 = effectLIZ2.getEffect_id();
            }
            sb2.append(effect_id2);
            sb2.append(" category:");
            sb2.append(this.f);
            sb2.append(" resolution downgrade block by category");
            C1G59.LJIILJJIL(c418520GMl2, "StickerResolution", StringBuilderCache.release(sb2));
            return true;
        }
        List<String> listLIZIZ = c2061807vh.LIZIZ();
        if (listLIZIZ != null) {
            Effect effectLIZ3 = c0r8k.LIZ();
            if (effectLIZ3 != null) {
                effect_id = effectLIZ3.getEffect_id();
            } else {
                effect_id = null;
            }
            if (CollectionsKt___CollectionsKt.contains(listLIZIZ, effect_id)) {
                C418520GMl c418520GMl3 = C418520GMl.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("sticker:");
                Effect effectLIZ4 = c0r8k.LIZ();
                if (effectLIZ4 != null) {
                    effect_id2 = effectLIZ4.getEffect_id();
                }
                sb3.append(effect_id2);
                sb3.append(" resolution downgrade block by effect id");
                C1G59.LJIILJJIL(c418520GMl3, "StickerResolution", StringBuilderCache.release(sb3));
                return true;
            }
        }
        if (!this.b.LJLLLL() && !this.b.LJJIIJ()) {
            return false;
        }
        C418520GMl c418520GMl4 = C418520GMl.LIZIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("sticker:");
        Effect effectLIZ5 = c0r8k.LIZ();
        if (effectLIZ5 != null) {
            effect_id2 = effectLIZ5.getEffect_id();
        }
        sb4.append(effect_id2);
        sb4.append(" resolution downgrade block by duet mode");
        C1G59.LJIILJJIL(c418520GMl4, "StickerResolution", StringBuilderCache.release(sb4));
        return true;
    }

    public final void LJFF(C0R8K session, C2061807vh c2061807vh) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (LIZLLL(session, c2061807vh)) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue(this.b.LJI(), "getCurShootingSegments(...)");
        if ((!(!r1.isEmpty()) || this.b.LJII() <= 0) && !this.b.b.k) {
            int[] iArrLJIIJJI = C704590Rde.LJIIJJI();
            if (iArrLJIIJJI == null) {
                return;
            }
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sticker canceled render&output resolution back to:");
            String string = Arrays.toString(iArrLJIIJJI);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            sb.append(string);
            C1G59.LJIILJJIL(c418520GMl, "StickerResolution", StringBuilderCache.release(sb));
            VESize vESize = new VESize(iArrLJIIJJI[0], iArrLJIIJJI[1]);
            Function1<VEDisplaySettings, Unit> function1 = this.c;
            VEDisplaySettings.Builder builder = new VEDisplaySettings.Builder();
            builder.setRenderSize(vESize);
            VEDisplaySettings vEDisplaySettingsBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(vEDisplaySettingsBuild, "build(...)");
            function1.invoke(vEDisplaySettingsBuild);
            this.d.invoke(Integer.valueOf(vESize.width), Integer.valueOf(vESize.height));
            this.b.getEditReportModel().setRecordDowngradeResolution(null);
            return;
        }
        C418520GMl c418520GMl2 = C418520GMl.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sticker canceled already record clips do nothing, isRetake:");
        sb2.append(this.b.b.k);
        C1G59.LJIILJJIL(c418520GMl2, "StickerResolution", StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(X.C0R8K r14, X.C2061807vh r15) {
        /*
            Method dump skipped, instructions count: 527
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.types.resolution.StickerPreviewResolutionHandler.LJI(X.0R8K, X.07vh):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StickerPreviewResolutionHandler(ObjectContainer objectContainer, C0ROC c0roc, LifecycleOwner lifecycleOwner, InterfaceC700130RRo stickerDataManager, ShortVideoContext shortVideoContext, Function1<? super VEDisplaySettings, Unit> changeVEDisplaySettings, Function2<? super Integer, ? super Integer, Unit> changeVEEncodeSettings) {
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(changeVEDisplaySettings, "changeVEDisplaySettings");
        Intrinsics.checkNotNullParameter(changeVEEncodeSettings, "changeVEEncodeSettings");
        this.a = stickerDataManager;
        this.b = shortVideoContext;
        this.c = changeVEDisplaySettings;
        this.d = changeVEEncodeSettings;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(943));
        this.f = "";
        if (c0roc != null) {
            this.g = c0roc;
            LIZJ();
        }
        ObjectContainerExtensionsKt.LIZIZ(objectContainer, InterfaceC692890Qzs.class, new ALambdaS489S0200000_16(lifecycleOwner, this, 303));
    }
}
