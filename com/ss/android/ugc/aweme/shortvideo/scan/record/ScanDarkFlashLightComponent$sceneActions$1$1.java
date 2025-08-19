package com.ss.android.ugc.aweme.shortvideo.scan.record;

import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class ScanDarkFlashLightComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public ScanDarkFlashLightComponent$sceneActions$1$1(Object obj) {
        super(0, obj, ScanDarkFlashLightComponent.class, "onLightClick", "onLightClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        String str;
        ScanDarkFlashLightComponent scanDarkFlashLightComponent = (ScanDarkFlashLightComponent) this.receiver;
        scanDarkFlashLightComponent.s0(!scanDarkFlashLightComponent.i);
        String str2 = ((ShortVideoContext) scanDarkFlashLightComponent.j.getValue(scanDarkFlashLightComponent, ScanDarkFlashLightComponent.q[1])).LJJ().k;
        if (str2 == null) {
            str2 = "";
        }
        if (scanDarkFlashLightComponent.i) {
            str = "on";
        } else {
            str = "off";
        }
        ScanMobHelper.LJIJJLI(str2, str, false);
    }
}
