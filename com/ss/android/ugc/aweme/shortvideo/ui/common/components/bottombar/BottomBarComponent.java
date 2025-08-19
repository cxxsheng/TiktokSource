package com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar;

import X.C0MDL;
import X.C0TC3;
import X.C0TD2;
import X.C1386230m4I;
import X.C1386300m4P;
import X.C1386310m4Q;
import X.C1386450m4e;
import X.C1776250wDM;
import X.C1G59;
import X.C2274291DtI;
import X.C2317371Fga;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C718210Rzc;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC746870TBi;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.performance.StoryPublishButtonText;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.reedit.ReeditApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.FriendsDailyUtils;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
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
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* loaded from: classes24.dex */
public final class BottomBarComponent extends UISlotComponent<C0TC3, BottomBarScene, C1386310m4Q, C1386450m4e> implements C0TC3, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;
    public InterfaceC746870TBi f;
    public final PublishData g;
    public final CoroutineScope h;
    public Job i;
    public boolean j;
    public final Function0<C1386310m4Q> k;
    public final Function0<C1386450m4e> l;

    /* renamed from: m, reason: collision with root package name */
    public final String f12594m;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1386310m4Q> getDefaultStates() {
        return this.k;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.f12594m;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1386450m4e> getSceneActions() {
        return this.l;
    }

    @Override // X.C0TC3
    public final void CY0() {
        setState(new ALambdaS913S0100000_29(this, 533));
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        whenReady(this, InterfaceC746870TBi.class, new ALambdaS913S0100000_29(this, 535));
    }

    public final DraftAndPublishApi u0() {
        return (DraftAndPublishApi) this.c.getValue(this, n[1]);
    }

    public final PublishPageParams x0() {
        return (PublishPageParams) this.b.getValue(this, n[0]);
    }

    @Override // X.C0TC3
    public final void G0() {
        FriendsDailyUtils.INSTANCE.getClass();
        if (!FriendsDailyUtils.LIZ()) {
            return;
        }
        setState(new ALambdaS913S0100000_29(this, 536));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        try {
            CoroutineScopeKt.cancel$default(this.h, null, 1, null);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.com7.bo.bot19", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        super.onStop();
        try {
            setState(AFLambdaS387S0000000_29.get$arr$(182));
            Job job = this.i;
            Unit unit = null;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.com7.bo.bot19", "osto", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final C1386300m4P s0() {
        int i;
        boolean zZ0 = z0();
        if (CreativeLoginDSLKt.LJFF() && z0()) {
            i = 1;
        } else {
            i = 0;
        }
        return new C1386300m4P(zZ0, i, StoryPublishButtonText.LIZ(), ContextCompat.getDrawable(C2274291DtI.LJFF(this), R.drawable.__res_0x7f080cbf), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(C2274291DtI.LJFF(this), R.color.__res_0x7f061b97));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BottomBarComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(BottomBarComponent.class, "draftAndPublishApi", "getDraftAndPublishApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/draftandpublish/DraftAndPublishApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(BottomBarComponent.class, "reeditApi", "getReeditApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/reedit/ReeditApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(BottomBarComponent.class, "quickStoryPublishApi", "getQuickStoryPublishApi()Lcom/ss/android/ugc/aweme/social/camera/component/QuickStoryPublishApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (z0() && this.j) {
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
            if (!C718210Rzc.LIZ(this.g).fromDraft() && C1386230m4I.LIZ() < 0 && jCurrentTimeMillis - C1386230m4I.LIZJ() > 86400000) {
                this.j = false;
                this.i = BuildersKt__Builders_commonKt.launch$default(this.h, C0MDL.LIZ, null, new AnonymousClass1(null), 2, null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0077 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean z0() {
        /*
            r3 = this;
            boolean r0 = com.ss.android.ugc.aweme.setting.performance.CreationEditQuickPublishShootWayExp.LIZ()
            r2 = 1
            if (r0 == 0) goto L10
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r3.g
            boolean r0 = X.C0TEN.LIZLLL(r0)
            r0 = r0 ^ 1
            return r0
        L10:
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r3.g
            boolean r0 = X.C0T54.LIZIZ(r0)
            if (r0 != 0) goto L37
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r3.g
            boolean r0 = X.C0T54.LIZJ(r0)
            if (r0 != 0) goto L37
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r3.g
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.BottomBarComponent.z0():boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f7  */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, X.0m4g] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1386470m4g t0() {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.BottomBarComponent.t0():X.0m4g");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.BottomBarComponent$onResume$1", f = "BottomBarComponent.kt", i = {}, l = {148, 153}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.BottomBarComponent$onResume$1, reason: invalid class name */
    /* loaded from: classes9.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BottomBarComponent.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        BottomBarComponent.this.setState(AFLambdaS387S0000000_29.get$arr$(181));
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(0L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            BottomBarComponent.this.setState(AFLambdaS387S0000000_29.get$arr$(180));
            BottomBarComponent.this.getClass();
            CreativeMonitorExperiment.LJII("new_story_publish_toast", AFLambdaS371S0000000_16.get$arr$(306));
            this.label = 2;
            if (DelayKt.delay(PageSessionHandleDelay.DEFAULT, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            BottomBarComponent.this.setState(AFLambdaS387S0000000_29.get$arr$(181));
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomBarComponent(BasePublishRootScene parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.c = C680170QfM.LIZIZ(diContainer, DraftAndPublishApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, ReeditApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, C0TD2.class);
        this.g = x0().a;
        this.h = CoroutineScopeKt.MainScope();
        this.j = true;
        this.k = new ALambdaS860S0100000_29(this, 707);
        this.l = new ALambdaS860S0100000_29(this, 709);
        this.f12594m = "BottomBarComponent";
    }
}
