package com.ss.android.ugc.aweme.closefriends.recorder.beauty;

import X.C1374600llX;
import X.C1771850w6G;
import X.InterfaceC1374590llW;
import com.bytedance.creativex.litecam.effect.composer.LiteCamComposerInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyExtraBeautify;
import com.ss.android.ugc.aweme.services.camera.IMomentCameraBeautyController;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentCameraBeautyController implements IMomentCameraBeautyController {
    public final InterfaceC1374590llW LIZ;
    public final List<C1374600llX> LIZIZ;
    public final List<LiteCamComposerInfo> LIZJ;

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCameraBeautyController
    public final void clearBeauty() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear beauty, ");
        sb.append(((ArrayList) this.LIZJ).size());
        C1771850w6G.LJI("moment_beauty", StringBuilderCache.release(sb));
        this.LIZ.removeNodes(this.LIZJ);
        ((ArrayList) this.LIZJ).clear();
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCameraBeautyController
    public final void applyBeauty() {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            C1374600llX c1374600llX = (C1374600llX) it.next();
            ArrayList arrayList2 = new ArrayList();
            Effect effect = c1374600llX.LIZ;
            List<ComposerBeautyExtraBeautify.ItemsBean> list = c1374600llX.LIZIZ;
            if (list != null) {
                for (ComposerBeautyExtraBeautify.ItemsBean itemsBean : list) {
                    int iMax = Math.max(Math.min(itemsBean.getMax(), itemsBean.getValue()), itemsBean.getMin());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(effect.getUnzipPath());
                    sb.append(':');
                    sb.append(itemsBean.getTag());
                    sb.append(':');
                    sb.append(iMax / 100.0f);
                    String strRelease = StringBuilderCache.release(sb);
                    String extra = effect.getExtra();
                    if (extra == null) {
                        extra = "";
                    }
                    arrayList2.add(new LiteCamComposerInfo(strRelease, extra, effect.getEffectId()));
                }
            }
            arrayList.addAll(arrayList2);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("apply beauty,effectSize:");
        sb2.append(((ArrayList) this.LIZIZ).size());
        sb2.append(", ");
        sb2.append(((ArrayList) this.LIZJ).size());
        sb2.append(" -> ");
        sb2.append(arrayList.size());
        C1771850w6G.LJI("moment_beauty", StringBuilderCache.release(sb2));
        if (((ArrayList) this.LIZJ).isEmpty()) {
            this.LIZ.LJJJI(arrayList);
        } else {
            this.LIZ.replaceNodes(this.LIZJ, arrayList, 10000);
        }
        ((ArrayList) this.LIZJ).clear();
        ((ArrayList) this.LIZJ).addAll(arrayList);
    }

    public MomentCameraBeautyController(InterfaceC1374590llW composerApi) {
        Intrinsics.checkNotNullParameter(composerApi, "composerApi");
        this.LIZ = composerApi;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x003f A[SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCameraBeautyController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setBeautyEffects(java.util.List<? extends com.ss.android.ugc.effectmanager.effect.model.Effect> r15) {
        /*
            r14 = this;
            java.lang.String r0 = "effects"
            r2 = r15
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setBeautyEffects, "
            r1.append(r0)
            r3 = 0
            r6 = 0
            r0 = 83
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r8 = kotlin.jvm.internal.AFLambdaS362S0000000_9.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r8 = (kotlin.jvm.internal.AFLambdaS362S0000000_9) r8
            r9 = 31
            r4 = r3
            r5 = r3
            r7 = r3
            r10 = r3
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r8 = "moment_beauty"
            X.C1771850w6G.LJI(r8, r0)
            java.util.List<X.0llX> r0 = r14.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.clear()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r13 = r2.iterator()
        L3f:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto Lcd
            java.lang.Object r9 = r13.next()
            com.ss.android.ugc.effectmanager.effect.model.Effect r9 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r9
            com.google.gson.Gson r11 = com.ss.android.ugc.aweme.tools.beauty.utils.BeautyGsonUtils.LIZ()
            java.lang.String r0 = r9.getComposerParams()
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            r0 = r0 ^ 1
            r12 = 0
            java.lang.String r10 = "transform beauty info error,"
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Exception"
            java.lang.String r4 = "gefcom6parli"
            java.lang.String r3 = "c.s.a.u.aw.clo.rec1.bea.mom13"
            if (r0 == 0) goto L83
            X.0llV r0 = new X.0llV     // Catch: java.lang.Exception -> L7c
            r0.<init>()     // Catch: java.lang.Exception -> L7c
            java.lang.reflect.Type r1 = r0.getType()     // Catch: java.lang.Exception -> L7c
            java.lang.String r0 = r9.getComposerParams()     // Catch: java.lang.Exception -> L7c
            java.lang.Object r2 = r11.fromJson(r0, r1)     // Catch: java.lang.Exception -> L7c
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Exception -> L7c
            if (r2 == 0) goto L8b
            goto L85
        L7c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            X.C1771850w6G.LIZLLL(r8, r10, r0)
        L83:
            r2 = r12
            goto L8b
        L85:
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto Lbd
        L8b:
            java.lang.String r0 = r9.getExtra()
            if (r0 == 0) goto Lbb
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 != 0) goto Lbb
            java.lang.String r1 = r9.getExtra()     // Catch: java.lang.Exception -> Lb4
            java.lang.Class<com.ss.android.ugc.aweme.beauty.ComposerBeautyExtra> r0 = com.ss.android.ugc.aweme.beauty.ComposerBeautyExtra.class
            java.lang.Object r0 = r11.fromJson(r1, r0)     // Catch: java.lang.Exception -> Lb4
            com.ss.android.ugc.aweme.beauty.ComposerBeautyExtra r0 = (com.ss.android.ugc.aweme.beauty.ComposerBeautyExtra) r0     // Catch: java.lang.Exception -> Lb4
            java.lang.String r1 = r0.getBeautify()     // Catch: java.lang.Exception -> Lb4
            java.lang.Class<com.ss.android.ugc.aweme.beauty.ComposerBeautyExtraBeautify> r0 = com.ss.android.ugc.aweme.beauty.ComposerBeautyExtraBeautify.class
            java.lang.Object r0 = r11.fromJson(r1, r0)     // Catch: java.lang.Exception -> Lb4
            com.ss.android.ugc.aweme.beauty.ComposerBeautyExtraBeautify r0 = (com.ss.android.ugc.aweme.beauty.ComposerBeautyExtraBeautify) r0     // Catch: java.lang.Exception -> Lb4
            java.util.List r2 = r0.getItems()     // Catch: java.lang.Exception -> Lb4
            goto Lbb
        Lb4:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            X.C1771850w6G.LIZLLL(r8, r10, r0)
        Lbb:
            if (r2 == 0) goto L3f
        Lbd:
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L3f
            X.0llX r0 = new X.0llX
            r0.<init>(r9, r2)
            r7.add(r0)
            goto L3f
        Lcd:
            java.util.List<X.0llX> r0 = r14.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.addAll(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.recorder.beauty.MomentCameraBeautyController.setBeautyEffects(java.util.List):void");
    }
}
