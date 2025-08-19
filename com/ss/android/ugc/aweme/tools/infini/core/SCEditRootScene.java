package com.ss.android.ugc.aweme.tools.infini.core;

import X.AbstractC2274071Dsw;
import X.C0RSY;
import X.C0S3Y;
import X.C1115050f0u;
import X.C702800Ral;
import X.C706840RhH;
import X.C717940RzB;
import X.C718040RzL;
import X.C757550Tgs;
import X.C760850TmC;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.property.CoverAutoCutFrameExp;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.publish.PublishPageAnimation;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.manager.AutoCutManager;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.singlecreation.SCreationPageTag;
import com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.ActivityEventComponent;
import com.ss.android.ugc.aweme.tools.infini.utils.EditLayoutViewIds;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.android.ugc.tools.performance.ALSComponentMonitor;
import com.ss.android.ugc.tools.performance.ProgressPerformanceMonitor;
import java.util.HashMap;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SCEditRootScene extends AbstractC2274071Dsw {
    public final SCreationPageTag h;
    public InfiniEditPageScene i;
    public boolean j;
    public final ProgressPerformanceMonitor k;
    public ActivityEventComponent l;

    /* renamed from: m, reason: collision with root package name */
    public ObjectContainer f13210m;
    public CreationData n;
    public InfiniComposer o;
    public final C0S3Y p;

    @Override // X.AbstractC2274071Dsw
    public final PublishPageAnimation.AnimPair LLJJJIL() {
        return null;
    }

    @Override // X.AbstractC2274071Dsw
    public final PublishPageAnimation.AnimPair LLJJL() {
        return null;
    }

    @Override // X.AbstractC2274071Dsw
    public final SCreationPageTag LLJJJ() {
        return this.h;
    }

    @Override // X.AbstractC2274071Dsw
    public final boolean LLJLLIL() {
        CreationData creationData = this.n;
        if (creationData != null && C706840RhH.LIZIZ(creationData)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC2274071Dsw, com.bytedance.scene.Scene
    public final void onStop() {
        super.onStop();
        ALSComponentMonitor.LIZIZ("infini");
    }

    @Override // X.AbstractC2274071Dsw
    public final void finish() {
        ActivityEventComponent activityEventComponent = this.l;
        if (activityEventComponent != null) {
            activityEventComponent.getClass();
            new C718040RzL(activityEventComponent).onFinish();
        }
        super.finish();
    }

    @Override // X.AbstractC2274071Dsw, com.bytedance.scene.Scene
    public final void onStart() {
        EditReportModel editReportModel;
        super.onStart();
        CreationData creationData = this.n;
        if (creationData != null) {
            editReportModel = creationData.getEditReportModel();
        } else {
            editReportModel = null;
        }
        C702800Ral.LIZIZ(editReportModel);
    }

    public SCEditRootScene() {
        LLL(AFLambdaS408S0000000_49.get$arr$(52));
        this.h = SCreationPageTag.EDIT;
        this.j = true;
        this.k = new ProgressPerformanceMonitor("INFINI_EDIT_ACTIVITY_INIT", String.valueOf(-604212185));
        this.p = new C0S3Y();
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroy() {
        super.onDestroy();
        C760850TmC.LIZIZ.LIZIZ();
        C757550Tgs.LIZ();
        C1115050f0u.LIZIZ();
        if (CoverAutoCutFrameExp.LIZ()) {
            AutoCutManager autoCutManager = AutoCutManager.LIZ;
            AutoCutManager.LJFF.setEmpty();
            AutoCutManager.LJII.setEmpty();
            ((HashMap) AutoCutManager.LJIIL.getValue()).clear();
            AutoCutManager.LIZLLL = false;
            AutoCutManager.LJIIIIZZ = null;
            AutoCutManager.LIZJ = false;
        }
        C717940RzB.LIZ = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0049  */
    @Override // X.AbstractC2274071Dsw, com.bytedance.scene.Scene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() {
        /*
            r3 = this;
            super.onResume()
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r3.n
            if (r0 == 0) goto L16
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            if (r0 == 0) goto L16
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniTimeStampData r0 = r0.getTimeStamp()
            if (r0 == 0) goto L16
            r0.recordActivityResume()
        L16:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r1 = r3.n
            r0 = 0
            if (r1 == 0) goto L1f
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r1.getEditReportModel()
        L1f:
            X.C702800Ral.LIZ(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r3.n
            if (r0 == 0) goto L5b
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            if (r0 == 0) goto L5b
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r3.n
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getDraftId()
            if (r0 > 0) goto L49
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r3.n
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.realFromDraft()
            if (r0 == 0) goto L5b
        L49:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r3.n
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r0.getEditContextModel()
            java.lang.String r1 = r0.getCreationId()
            java.lang.String r0 = "INE"
            com.ss.android.ugc.aweme.draft.DraftMonitorLog.LJIILL(r1, r0)
        L5b:
            boolean r0 = r3.j
            if (r0 == 0) goto L6e
            r0 = 0
            r3.j = r0
            android.content.Intent r2 = new android.content.Intent
            r2.<init>()
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r1 = r3.n
            java.lang.String r0 = "ACTIVITY_RESUME"
            com.ss.android.ugc.aweme.draft.DraftMonitorLog.LIZLLL(r2, r1, r0)
        L6e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.core.SCEditRootScene.onResume():void");
    }

    @Override // X.AbstractC2274071Dsw
    public final void onTrimMemory(int i) {
        this.p.onTrimMemory(i);
    }

    @Override // X.AbstractC2274071Dsw, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        InfiniEditPageScene infiniEditPageScene = this.i;
        if (infiniEditPageScene != null) {
            infiniEditPageScene.saveInstanceState(outState);
        }
    }

    @Override // X.AbstractC2274071Dsw
    public final boolean LLJZIJLIL(Bundle bundle) {
        ActivityEventComponent activityEventComponent;
        if (bundle != null && (activityEventComponent = this.l) != null) {
            activityEventComponent.getClass();
            new C718040RzL(activityEventComponent).onNewIntent(new Intent().putExtras(bundle));
            return true;
        }
        return true;
    }

    @Override // X.AbstractC2274071Dsw
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        ActivityEventComponent activityEventComponent = this.l;
        if (activityEventComponent != null) {
            activityEventComponent.getClass();
            new C718040RzL(activityEventComponent).onConfigurationChanged(newConfig);
        }
    }

    @Override // X.AbstractC2274071Dsw
    public final boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        ActivityEventComponent activityEventComponent = this.l;
        if (activityEventComponent == null) {
            return false;
        }
        activityEventComponent.getClass();
        return new C718040RzL(activityEventComponent).onTouchEvent(ev);
    }

    /* JADX WARN: Removed duplicated region for block: B:229:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01e2  */
    @Override // X.AbstractC2274071Dsw, com.bytedance.scene.Scene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityCreated(android.os.Bundle r26) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.core.SCEditRootScene.onActivityCreated(android.os.Bundle):void");
    }

    @Override // X.AbstractC2274071Dsw
    public final boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        ActivityEventComponent activityEventComponent = this.l;
        if (activityEventComponent == null) {
            return false;
        }
        activityEventComponent.getClass();
        return new C718040RzL(activityEventComponent).onKeyLongPress(i, keyEvent);
    }

    @Override // X.AbstractC2274071Dsw
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        ActivityEventComponent activityEventComponent = this.l;
        if (activityEventComponent == null) {
            return false;
        }
        activityEventComponent.getClass();
        return new C718040RzL(activityEventComponent).onKeyDown(i, keyEvent);
    }

    @Override // X.AbstractC2274071Dsw
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (getActivity() == null) {
            return;
        }
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            largeTransaction.LJ(activityRequireActivity, intent, null);
        }
        ActivityEventComponent activityEventComponent = this.l;
        if (activityEventComponent != null) {
            activityEventComponent.getClass();
            new C718040RzL(activityEventComponent).onActivityResult(i, i2, intent);
        }
    }

    @Override // X.AbstractC2274071Dsw, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        int iLIZ = EditLayoutViewIds.LIZ("activity_infini_edit");
        if (C0RSY.LIZ(iLIZ, "SCEditRootScene")) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            View viewLIZIZ = C0RSY.LIZIZ(activityRequireActivity, iLIZ, "SCEditRootScene");
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewLIZIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, iLIZ, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
