package com.ss.android.ugc.gamora.editor.toolbar.util;

import X.C2268221DjV;
import X.C420420GTt;
import X.C430240GnD;
import X.C430840GoB;
import X.InterfaceC497690JWy;
import X.InterfaceC765020Tsv;
import android.app.Activity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final /* synthetic */ class SchoolQuickPublishHelper$handleClickPublish$1$preCheckList$2 extends FunctionReferenceImpl implements Function1<Function0<? extends Unit>, Unit> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ PublishData $publishData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SchoolQuickPublishHelper$handleClickPublish$1$preCheckList$2(PublishData publishData, Activity activity) {
        super(1, Intrinsics.Kotlin.class, "checkLoginState", "handleClickPublish$checkLoginState(Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/publishdata/PublishData;Landroid/app/Activity;Lkotlin/jvm/functions/Function0;)V", 0);
        this.$publishData = publishData;
        this.$activity = activity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0) {
        invoke2((Function0<Unit>) function0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Function0<Unit> p0) {
        boolean zIsLogin;
        T t2;
        String strLJJIJLIJ;
        String strLJJIL;
        InterfaceC497690JWy accountService;
        Intrinsics.checkNotNullParameter(p0, "p0");
        PublishData publishData = this.$publishData;
        Activity activity = this.$activity;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        T t3 = 0;
        if (!zIsLogin) {
            C430840GoB c430840GoB = new C430840GoB();
            c430840GoB.LIZ.putString("shoot_way", publishData.getMobData().getEditReportModel().getShootWay());
            boolean z = publishData instanceof EditModelPublishData;
            if (z) {
                strLJJIJLIJ = VideoEditPageMobHelper.LJII(((EditModelPublishData) publishData).getEditModel());
            } else if (publishData instanceof CreationDataPublishData) {
                strLJJIJLIJ = CreationReviewerExtKt.LJJIJLIJ(((CreationDataPublishData) publishData).getCreationData());
            } else {
                throw new IllegalStateException();
            }
            c430840GoB.LIZ.putString("content_source", strLJJIJLIJ);
            if (z) {
                strLJJIL = VideoEditPageMobHelper.LJIIIIZZ(((EditModelPublishData) publishData).getEditModel());
            } else if (publishData instanceof CreationDataPublishData) {
                strLJJIL = CreationReviewerExtKt.LJJIL(((CreationDataPublishData) publishData).getCreationData());
            } else {
                throw new IllegalStateException();
            }
            c430840GoB.LIZ.putString("content_type", strLJJIL);
            CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(activity, "video_edit_page", "quick_publish_school_circle", c430840GoB.LIZ));
            t2 = Unit.INSTANCE;
        } else {
            t2 = 0;
        }
        c420420GTt.LIZJ = t2;
        if (zIsLogin) {
            p0.invoke();
            t3 = Unit.INSTANCE;
        }
        c420420GTt.LIZIZ = t3;
    }
}
