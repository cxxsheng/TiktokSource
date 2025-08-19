package com.ss.android.ugc.aweme.shortvideo.scan.record.question;

import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class ScanFlashLightComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public ScanFlashLightComponent$sceneActions$1$1(Object obj) {
        super(0, obj, ScanFlashLightComponent.class, "onLightClick", "onLightClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        String str;
        ScanFlashLightComponent scanFlashLightComponent = (ScanFlashLightComponent) this.receiver;
        scanFlashLightComponent.s0(!scanFlashLightComponent.j);
        String str2 = ((ShortVideoContext) scanFlashLightComponent.k.getValue(scanFlashLightComponent, ScanFlashLightComponent.l[2])).LJJ().k;
        if (str2 == null) {
            str2 = "";
        }
        if (scanFlashLightComponent.j) {
            str = "on";
        } else {
            str = "off";
        }
        ScanMobHelper.LJIJJLI(str2, str, false);
    }
}
