package com.ss.android.ugc.aweme.shortvideo.scan.record.tools;

import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class ScanToolsComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public ScanToolsComponent$sceneActions$1$1(Object obj) {
        super(0, obj, ScanToolsComponent.class, "onLightClick", "onLightClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        String str;
        ScanToolsComponent scanToolsComponent = (ScanToolsComponent) this.receiver;
        scanToolsComponent.s0(!scanToolsComponent.h);
        String str2 = scanToolsComponent.getShortVideoContext().LJJ().k;
        if (str2 == null) {
            str2 = "";
        }
        if (scanToolsComponent.h) {
            str = "on";
        } else {
            str = "off";
        }
        ScanMobHelper.LJIJJLI(str2, str, true);
    }
}
