package com.ss.android.ugc.aweme.social.camera.component;

import X.AbstractC1386380m4X;
import X.AbstractC2274651Dts;
import X.C0MDL;
import X.C0TD2;
import X.C1386230m4I;
import X.C1386260m4L;
import X.C1386280m4N;
import X.C1386290m4O;
import X.C1386300m4P;
import X.C1386420m4b;
import X.C1776250wDM;
import X.C1G59;
import X.C2274291DtI;
import X.C2317371Fga;
import X.C680160QfL;
import X.C680170QfM;
import X.C718210Rzc;
import X.C763150Tpu;
import X.InterfaceC1386370m4W;
import X.InterfaceC1386410m4a;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC763140Tpt;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.performance.StoryPublishButtonText;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes24.dex */
public final class PublishQuickStoryComponent extends UISlotComponent<InterfaceC763140Tpt, C1386260m4L, C1386290m4O, C1386280m4N> implements InterfaceC763140Tpt, InterfaceC680210QfQ, InterfaceC1882870yzK, InterfaceC1386370m4W {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer a;
    public final PublishData b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final Function0<C1386290m4O> e;
    public final Function0<C1386280m4N> f;
    public final String g;
    public final CoroutineScope h;
    public Job i;
    public boolean j;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1386290m4O> getDefaultStates() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.g;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1386280m4N> getSceneActions() {
        return this.f;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PublishQuickStoryComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PublishQuickStoryComponent.class, "draftAndPublishApi", "getDraftAndPublishApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/draftandpublish/DraftAndPublishApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PublishQuickStoryComponent.class, "quickStoryPublishApi", "getQuickStoryPublishApi()Lcom/ss/android/ugc/aweme/social/camera/component/QuickStoryPublishApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        InterfaceC1386410m4a interfaceC1386410m4aLJ = C763150Tpu.LIZIZ.LJ();
        if (interfaceC1386410m4aLJ != null) {
            interfaceC1386410m4aLJ.LIZLLL("publish", "child_create", C718210Rzc.LIZ(this.b).getEditReportModel().getShootWay());
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        try {
            CoroutineScopeKt.cancel$default(this.h, null, 1, null);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.cam1.com3.PublishQuickStoryComponent", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        super.onStop();
        try {
            setState(AFLambdaS387S0000000_29.get$arr$(189));
            Job job = this.i;
            Unit unit = null;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.cam1.com3.PublishQuickStoryComponent", "tryDismissBubble", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final C1386300m4P s0() {
        int i;
        boolean zT0 = t0();
        if (CreativeLoginDSLKt.LJFF() && t0()) {
            i = 1;
        } else {
            i = 0;
        }
        return new C1386300m4P(zT0, i, StoryPublishButtonText.LIZ(), ContextCompat.getDrawable(C2274291DtI.LJFF(this), R.drawable.__res_0x7f080cbf), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(C2274291DtI.LJFF(this), R.color.__res_0x7f061b97));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (t0() && this.j) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (C1386230m4I.LIZIZ() != 0) {
                C1386230m4I.LIZLLL(0);
                Keva keva = C1386230m4I.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("friends_daily_last_guide_version");
                sb.append(C2317371Fga.LJIJI.getCurrentUserID());
                keva.storeInt(StringBuilderCache.release(sb), 0);
            }
            C1G59.LJIILIIL(C1776250wDM.LIZIZ, "friends daily bubble: ");
            if (!C718210Rzc.LIZ(this.b).fromDraft() && C1386230m4I.LIZ() < 0 && jCurrentTimeMillis - C1386230m4I.LIZJ() > 86400000) {
                this.j = false;
                this.i = BuildersKt__Builders_commonKt.launch$default(this.h, C0MDL.LIZ, null, new PublishQuickStoryComponent$tryShowBubble$1(this, null), 2, null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0077 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean t0() {
        /*
            r3 = this;
            boolean r0 = com.ss.android.ugc.aweme.setting.performance.CreationEditQuickPublishShootWayExp.LIZ()
            r2 = 1
            if (r0 == 0) goto L10
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r3.b
            boolean r0 = X.C0TEN.LIZLLL(r0)
            r0 = r0 ^ 1
            return r0
        L10:
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r3.b
            boolean r0 = X.C0T54.LIZIZ(r0)
            if (r0 != 0) goto L37
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r3.b
            boolean r0 = X.C0T54.LIZJ(r0)
            if (r0 != 0) goto L37
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r3.b
            com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r0 = X.C718210Rzc.LIZ(r0)
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            java.lang.String r1 = r0.getShootWay()
            if (r1 == 0) goto L37
            int r0 = r1.hashCode()
            switch(r0) {
                case -1731750228: goto L66;
                case -728228373: goto L5d;
                case 3094784: goto L6f;
                case 377239212: goto L54;
                case 598119234: goto L4b;
                case 669986889: goto L42;
                case 1423060837: goto L39;
                default: goto L37;
            }
        L37:
            r0 = 0
            return r0
        L39:
            java.lang.String r0 = "mv_page"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L77
            goto L37
        L42:
            java.lang.String r0 = "direct_shoot"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L77
            goto L37
        L4b:
            java.lang.String r0 = "draft_again"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L77
            goto L37
        L54:
            java.lang.String r0 = "ai_anchor"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L77
            goto L37
        L5d:
            java.lang.String r0 = "prop_page"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L77
            goto L37
        L66:
            java.lang.String r0 = "single_song"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L77
            goto L37
        L6f:
            java.lang.String r0 = "duet"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L37
        L77:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.camera.component.PublishQuickStoryComponent.t0():boolean");
    }

    @Override // X.InterfaceC1386370m4W
    public void onEvent(AbstractC1386380m4X event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1386420m4b) {
            setState(new ALambdaS913S0100000_29(this, 554));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishQuickStoryComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = ((PublishPageParams) C680170QfM.LIZ(diContainer, PublishPageParams.class).getValue(this, k[0])).a;
        this.c = C680170QfM.LIZIZ(diContainer, DraftAndPublishApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, C0TD2.class);
        this.e = new ALambdaS860S0100000_29(this, 725);
        this.f = new ALambdaS860S0100000_29(this, 727);
        this.g = "BottomBarPublishQuickStoryComponent";
        this.h = CoroutineScopeKt.MainScope();
        this.j = true;
    }
}
