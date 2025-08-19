package com.ss.android.ugc.aweme.shortvideo.scan.record.tools;

import X.C0RBE;
import X.C698520RLj;
import android.app.Activity;
import com.ss.android.ugc.aweme.services.external.IScanExtService;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class ScanToolsComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public ScanToolsComponent$sceneActions$1$2(Object obj) {
        super(0, obj, ScanToolsComponent.class, "jumpToSearchHistory", "jumpToSearchHistory()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ScanToolsComponent scanToolsComponent = (ScanToolsComponent) this.receiver;
        scanToolsComponent.getClass();
        Activity activity = (Activity) scanToolsComponent.j.getValue(scanToolsComponent, ScanToolsComponent.l[2]);
        IScanExtService.Builder builder = new IScanExtService.Builder();
        builder.pageType("history");
        builder.supportPublish(C0RBE.LIZIZ(scanToolsComponent.getShortVideoContext()) ? 1 : 0);
        String enterFrom = scanToolsComponent.getShortVideoContext().getEditReportModel().getEnterFrom();
        if (enterFrom.length() <= 0) {
            enterFrom = scanToolsComponent.getShortVideoContext().LJJ().c;
        }
        builder.enterFrom(enterFrom);
        builder.enterFromSecond(scanToolsComponent.getShortVideoContext().LJJ().b);
        builder.groupId(scanToolsComponent.getShortVideoContext().m6);
        String str = scanToolsComponent.getShortVideoContext().LJJ().k;
        if (str == null) {
            str = "scan";
        }
        builder.scanTabName(str);
        builder.searchFrom("history_pic");
        builder.clickSearchAt(System.currentTimeMillis());
        scanToolsComponent.getShortVideoContext();
        C698520RLj.LIZ(activity, builder);
        ScanMobHelper.LJII(scanToolsComponent.getShortVideoContext().LJJ().k);
    }
}
