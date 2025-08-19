package com.ss.android.ugc.aweme.sticker.aigc;

import X.C0RBX;
import X.C0RKN;
import X.C420520GUd;
import X.C522300KTp;
import X.C620802Nn;
import X.C700330RSi;
import com.GlobalProxyLancet;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes9.dex */
public final class AIGCSyncEffectProcessorImpl implements C0RKN {
    public final ObjectContainer LIZ;
    public final IEffectController LIZIZ;

    @Override // X.C0RKN
    public final void LIZLLL() {
        C620802Nn.LIZ(new ALambdaS847S0100000_16(this, 770));
    }

    @Override // X.C0RKN
    public final void LIZ() {
        ObjectContainer objectContainer = this.LIZ;
        if (objectContainer != null) {
            ObjectContainerExtensionsKt.LIZIZ(objectContainer, C0RBX.class, AFLambdaS371S0000000_16.get$arr$(352));
        }
    }

    @Override // X.C0RKN
    public final void LIZJ(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        ObjectContainer objectContainer = this.LIZ;
        if (objectContainer != null) {
            ObjectContainerExtensionsKt.LIZIZ(objectContainer, C0RBX.class, new ALambdaS900S0100000_16(session, 781));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0085  */
    @Override // X.C0RKN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.aigc.AIGCSyncEffectProcessorImpl.LIZIZ(java.lang.String):void");
    }

    public AIGCSyncEffectProcessorImpl(ObjectContainer objectContainer, IEffectController effectProcessor) {
        Intrinsics.checkNotNullParameter(effectProcessor, "effectProcessor");
        this.LIZ = objectContainer;
        this.LIZIZ = effectProcessor;
    }

    @Override // X.C0RKN
    public final void LJ(String effectId, String key) {
        ShortVideoContext shortVideoContext;
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(key, "key");
        String strLIZIZ = new C522300KTp(C420520GUd.LIZ, effectId, key).LIZIZ();
        ObjectContainer objectContainer = this.LIZ;
        if (objectContainer != null && (shortVideoContext = (ShortVideoContext) objectContainer.LJIILIIL(null, ShortVideoContext.class)) != null) {
            shortVideoContext.S4 = strLIZIZ;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AIGCSyncEffectProcessorImpl$handlePhotoCaptured$1(this, key, effectId, strLIZIZ, null), 2, null);
    }
}
