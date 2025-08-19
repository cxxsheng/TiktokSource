package com.ss.android.ugc.aweme.social.camera.component;

import X.C0TQY;
import X.C0TSG;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C420420GTt;
import X.C430240GnD;
import X.C677850Qbc;
import X.C680160QfL;
import X.C763260Tq5;
import X.InterfaceC497690JWy;
import X.InterfaceC730710Seg;
import X.InterfaceC765020Tsv;
import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.social.ISocialBrandService;
import com.ss.android.ugc.aweme.setting.performance.CreationEditQuickPublishText;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService;
import com.ss.android.ugc.aweme.tools.external.api.forward.ShareFromType;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniBottomBarPublishQuickStoryComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniBottomBarPublishQuickStoryComponent$sceneActions$1$1(Object obj) {
        super(0, obj, InfiniBottomBarPublishQuickStoryComponent.class, "quickPublishClick", "quickPublishClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        boolean zIsLogin;
        String uiVersion;
        InterfaceC497690JWy accountService;
        InfiniBottomBarPublishQuickStoryComponent infiniBottomBarPublishQuickStoryComponent = (InfiniBottomBarPublishQuickStoryComponent) this.receiver;
        if (!infiniBottomBarPublishQuickStoryComponent.t0().c3()) {
            infiniBottomBarPublishQuickStoryComponent.s0("publish_click_intercept");
            return;
        }
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        if (!zIsLogin) {
            Activity activityLJ = C2274291DtI.LJ(infiniBottomBarPublishQuickStoryComponent);
            Bundle bundle = new Bundle();
            bundle.putString("login_title", C2274291DtI.LJ(infiniBottomBarPublishQuickStoryComponent).getString(R.string.__res_0x7f116b6a, CreationEditQuickPublishText.INSTANCE.value()));
            CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(activityLJ, "video_edit_page", "", bundle)), new ALambdaS849S0100000_18(infiniBottomBarPublishQuickStoryComponent, 309));
            return;
        }
        if (infiniBottomBarPublishQuickStoryComponent.getCreationData().getPublishModel().getChapter() != null && (!r0.getChapterDetails().isEmpty())) {
            Activity activityLJ2 = C2274291DtI.LJ(infiniBottomBarPublishQuickStoryComponent);
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = ISocialBrandService.DefaultImpls.replaceBrand$default(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).socialBrandService(), R.string.__res_0x7f117312, (Map) null, 2, (Object) null);
            CreativeStyleToastFactory.LIZ(activityLJ2, c677850Qbc).show();
            return;
        }
        C0TQY.LJ(0, 0, infiniBottomBarPublishQuickStoryComponent.getCreationData(), System.currentTimeMillis());
        C680160QfL c680160QfL = infiniBottomBarPublishQuickStoryComponent.d;
        KProperty<?>[] kPropertyArr = InfiniBottomBarPublishQuickStoryComponent.n;
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) c680160QfL.getValue(infiniBottomBarPublishQuickStoryComponent, kPropertyArr[2]);
        if (interfaceC730710Seg != null) {
            interfaceC730710Seg.LJJIJLIJ();
        }
        if (CreationReviewerExtKt.LLJL(infiniBottomBarPublishQuickStoryComponent.getCreationData())) {
            infiniBottomBarPublishQuickStoryComponent.t0().rg();
            ((C0TSG) infiniBottomBarPublishQuickStoryComponent.f.getValue(infiniBottomBarPublishQuickStoryComponent, kPropertyArr[4])).As();
            return;
        }
        DynamicLayout dynamicLayoutLJJJJIZL = CreationReviewerExtKt.LJJJJIZL(infiniBottomBarPublishQuickStoryComponent.getCreationData());
        if (dynamicLayoutLJJJJIZL != null) {
            uiVersion = dynamicLayoutLJJJJIZL.getUiVersion();
        } else {
            uiVersion = null;
        }
        if (Intrinsics.areEqual(uiVersion, "non_postscript") && !Intrinsics.areEqual(CreationReviewerExtKt.LJLI(infiniBottomBarPublishQuickStoryComponent.getCreationData()), ShareFromType.SHARE_COMMENT.getType())) {
            IToolsExternalBusinessService iToolsExternalBusinessServiceLJJJJZI = ToolsExternalBusinessServiceImpl.LJJJJZI();
            Activity activityLJ3 = C2274291DtI.LJ(infiniBottomBarPublishQuickStoryComponent);
            C763260Tq5 c763260Tq5 = new C763260Tq5();
            c763260Tq5.LIZLLL = infiniBottomBarPublishQuickStoryComponent.getCreationData().getPublishModel().getText();
            c763260Tq5.LJIIL = MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "video_edit_page"));
            c763260Tq5.LJII = new ALambdaS902S0100000_18(infiniBottomBarPublishQuickStoryComponent, 408);
            c763260Tq5.LJIIJJI = true;
            iToolsExternalBusinessServiceLJJJJZI.LJIIIIZZ(activityLJ3, c763260Tq5, null);
            return;
        }
        infiniBottomBarPublishQuickStoryComponent.x0();
    }
}
