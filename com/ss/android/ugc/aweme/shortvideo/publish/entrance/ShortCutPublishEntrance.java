package com.ss.android.ugc.aweme.shortvideo.publish.entrance;

import X.C0GHI;
import X.C0GUX;
import X.C0TEP;
import X.C1G59;
import X.C20786516Fo;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C416000GCt;
import X.C426320Ggt;
import X.C701690RXo;
import X.C749650TMa;
import X.C756580TfJ;
import X.InterfaceC744940T3x;
import X.InterfaceC746200T8t;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditGameModel;
import com.ss.android.ugc.aweme.shortvideo.mob.PublishMob;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.RealStartPublishServiceFrom;
import com.ss.android.ugc.aweme.shortvideo.publish.SavePhotoStickerManager;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.social.SocialData;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS29S0102000_17;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes11.dex */
public class ShortCutPublishEntrance extends BasePublishEntrance {
    public final RealStartPublishServiceFrom LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final int LJFF;
    public final int LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;
    public long LJIILJJIL;
    public final long LJIILL;

    public boolean LIZ() {
        return !getModel().isSimpleShootMode;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0230  */
    @Override // com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void realPublish() {
        /*
            Method dump skipped, instructions count: 689
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.publish.entrance.ShortCutPublishEntrance.realPublish():void");
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance
    public void toMainActivity() {
        Long lValueOf;
        String strLJJIIZI;
        FragmentActivity fragmentActivity;
        FragmentActivity context = getContext();
        if (context.isFinishing() && !this.LJIIJ && !this.LJIIJJI && !this.LJIILIIL) {
            VideoPublishEditModelExt.LJJJJZI(getModel(), 7, (context.isFinishing() ? 1 : 0) + ((this.LJIIJ ? 1 : 0) * 10) + ((this.LJIIJJI ? 1 : 0) * 100) + ((this.LJIILIIL ? 1 : 0) * 1000), this.LJIILJJIL);
            return;
        }
        if (this.LJIIJJI && context.isFinishing()) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
                context = fragmentActivity;
            } else {
                C1G59.LJIILIIL(C0GHI.LIZIZ, "curActivity is not FragmentActivity");
            }
        }
        ((C20786516Fo) C2317371Fga.LIZJ).LJIIIZ(context, getModel().mStickerID);
        RuntimeBehaviorManager.LIZIZ();
        getModel().music = C701690RXo.LJ().LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set model music: ");
        AVMusic aVMusic = getModel().music;
        if (aVMusic != null) {
            lValueOf = Long.valueOf(aVMusic.id);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        StringBuilderCache.release(sb);
        C701690RXo.LJ().LJI(null, false);
        PublishMob.LJIJJ(getModel());
        PublishMob.LJJ(getModel());
        PublishMob.LJJIII(getModel());
        if (TextUtils.isEmpty(this.LIZJ)) {
            strLJJIIZI = VideoPublishEditModelExtKt.LJJIIZI(getModel());
        } else {
            strLJJIIZI = this.LIZJ;
            if (strLJJIIZI == null) {
                strLJJIIZI = "";
            }
        }
        InterfaceC744940T3x interfaceC744940T3xLIZ = new C0TEP(getModel(), null).LIZ();
        PublishMob.LJJIJ(getContext(), interfaceC744940T3xLIZ, strLJJIIZI, false, new ALambdaS491S0200000_18(interfaceC744940T3xLIZ, this, 53));
        VideoPublishEditModelExt.LJJJJZI(getModel(), 6, 0, this.LJIILJJIL);
        C749650TMa c749650TMa = C749650TMa.LIZ;
        RealStartPublishServiceFrom realStartPublishServiceFrom = this.LIZ;
        InterfaceC746200T8t interfaceC746200T8tLIZ = PublishExtKt.LIZ(getModel());
        interfaceC746200T8tLIZ.LIZJ(this.LJ, this.LJI, this.LIZLLL, this.LJII, getModel().isImageEditMode());
        MicroAppModel microAppModel = getModel().microAppModel;
        int i = this.LJFF;
        AVMusic aVMusic2 = getModel().miniAppShareBgm;
        int i2 = getModel().miniAppShareBgmStatusCode;
        EditGameModel editGameModel = getModel().getEditGameModel();
        Intrinsics.checkNotNullExpressionValue(editGameModel, "getEditGameModel(...)");
        interfaceC746200T8tLIZ.LIZLLL(microAppModel, i, aVMusic2, i2, editGameModel);
        interfaceC746200T8tLIZ.LIZIZ("return_shoot_page_when_publish_directly", this.LJIILIIL);
        Bundle bundleBuild = interfaceC746200T8tLIZ.build();
        List<AwemeDraft> publishDraftList = getPublishDraftList();
        c749650TMa.getClass();
        C749650TMa.LJIIL(realStartPublishServiceFrom, context, bundleBuild, publishDraftList);
        AVExternalServiceImpl.LIZ().publishService().anchorMonitoringMob(getModel().getEditContextModel().getCreationId(), getModel().getEditReportModel().getEnterFrom(), getModel().getEditReportModel().getShootWay(), getModel().getCommerceModel(), getModel().microAppModel, getModel().getPOIModel(), getModel().getEditReportModel().getNonCommerceAnchor(), "publish_story");
        if (getModel().isSaveLocal()) {
            Pair<Integer, Integer> pairLJJLIIIJ = MobUtilsKt.LJJLIIIJ(getModel());
            CreativeMonitorExperiment.LJII("download", new ALambdaS29S0102000_17(this, pairLJJLIIIJ.getFirst().intValue(), pairLJJLIIIJ.getSecond().intValue(), 1));
        }
        if (getModel().isDuet()) {
            PublishMob.LJJIFFI(getModel(), getModel().getStructList());
        }
        if (this.LJIIJJI) {
            AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getApplicationService().getClass();
            if (MainActivity.class.isInstance(context)) {
                return;
            }
        }
        AVPerformance.a.step("tool_performance_click_to_publish", "toMainActivity");
        if (this.LJIIJ || this.LJIILIIL) {
            return;
        }
        if (this.LJIIIZ) {
            C2268221DjV.LIZ().LJJIFFI().exitRecordFragment(false, false);
        } else {
            context.finish();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.publish.entrance.ShortCutPublishEntrance$saveDraftBeforePublish$1", f = "ShortCutPublishEntrance.kt", i = {0, 1, 1}, l = {268, 459}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$onComplete$iv"}, s = {"L$0", "L$0", "L$1"})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.publish.entrance.ShortCutPublishEntrance$saveDraftBeforePublish$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Runnable $onFinish;
        public /* synthetic */ Object L$0;
        public Object L$1;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Runnable runnable, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$onFinish = runnable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = ShortCutPublishEntrance.this.new AnonymousClass1(this.$onFinish, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                r17 = this;
                r1 = r18
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                r4 = r17
                int r0 = r4.label
                r10 = 0
                r5 = 2
                r7 = 1
                if (r0 == 0) goto L33
                if (r0 == r7) goto L62
                if (r0 != r5) goto L93
                java.lang.Object r12 = r4.L$1
                java.lang.Object r8 = r4.L$0
                kotlinx.coroutines.CoroutineScope r8 = (kotlinx.coroutines.CoroutineScope) r8
                kotlin.ResultKt.throwOnFailure(r1)
            L1c:
                java.lang.Runnable r1 = r4.$onFinish
                java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r12)
                if (r0 == 0) goto L30
                kotlinx.coroutines.android.HandlerDispatcher r9 = X.C0MDO.LIZ
                com.ss.android.ugc.aweme.shortvideo.publish.entrance.ShortCutPublishEntrance$saveDraftBeforePublish$1$3$1 r11 = new com.ss.android.ugc.aweme.shortvideo.publish.entrance.ShortCutPublishEntrance$saveDraftBeforePublish$1$3$1
                r11.<init>(r1, r10)
                r12 = 2
                r13 = r10
                kotlinx.coroutines.BuildersKt.launch$default(r8, r9, r10, r11, r12, r13)
            L30:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L33:
                kotlin.ResultKt.throwOnFailure(r1)
                java.lang.Object r8 = r4.L$0
                kotlinx.coroutines.CoroutineScope r8 = (kotlinx.coroutines.CoroutineScope) r8
                X.0Tsv r0 = X.C2268221DjV.LIZ()
                r0.LJJLIIIJL()
                com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService r6 = X.C0GGK.LIZIZ
                com.ss.android.ugc.aweme.shortvideo.publish.entrance.ShortCutPublishEntrance r0 = com.ss.android.ugc.aweme.shortvideo.publish.entrance.ShortCutPublishEntrance.this
                com.ss.android.ugc.aweme.draft.model.AwemeDraft r2 = r0.getDraft()
                com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r1 = com.ss.android.ugc.aweme.draft.model.DraftSaveFrom.PUBLISH
                r0 = 372(0x174, float:5.21E-43)
                kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = kotlin.jvm.internal.AFLambdaS362S0000000_9.get$arr$(r0)
                kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = (kotlin.jvm.internal.AFLambdaS362S0000000_9) r0
                com.ss.android.ugc.aweme.services.external.draft.model.VisibleSaveRequest r0 = com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt.visibleSave(r1, r0)
                r4.L$0 = r8
                r4.label = r7
                java.lang.Object r12 = r6.mo961updateDraft0E7RQCE(r2, r0, r4)
                if (r12 != r3) goto L6f
                return r3
            L62:
                java.lang.Object r8 = r4.L$0
                kotlinx.coroutines.CoroutineScope r8 = (kotlinx.coroutines.CoroutineScope) r8
                kotlin.ResultKt.throwOnFailure(r1)
                kotlin.Result r1 = (kotlin.Result) r1
                java.lang.Object r12 = r1.m1875unboximpl()
            L6f:
                kotlinx.coroutines.android.HandlerDispatcher r2 = X.C0MDO.LIZ
                com.ss.android.ugc.aweme.shortvideo.publish.entrance.ShortCutPublishEntrance r15 = com.ss.android.ugc.aweme.shortvideo.publish.entrance.ShortCutPublishEntrance.this
                java.lang.Runnable r1 = r4.$onFinish
                boolean r0 = kotlin.Result.m1872isFailureimpl(r12)
                if (r0 != 0) goto L1c
                if (r12 == 0) goto L1c
                com.ss.android.ugc.aweme.shortvideo.publish.entrance.ShortCutPublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onComplete$1 r11 = new com.ss.android.ugc.aweme.shortvideo.publish.entrance.ShortCutPublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onComplete$1
                r13 = r10
                r14 = r8
                r16 = r1
                r11.<init>(r12, r13, r14, r15, r16)
                r4.L$0 = r8
                r4.L$1 = r12
                r4.label = r5
                java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r11, r4)
                if (r0 != r3) goto L1c
                return r3
            L93:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.publish.entrance.ShortCutPublishEntrance.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance
    public final void saveDraftBeforePublish(final Runnable onFinish, Runnable runnable, String str) {
        String strLJJIIZI;
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BasePublishEntrance [saveDraftBeforePublish]: creation id = ");
        sb.append(getModel().getEditContextModel().getCreationId());
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(this.LIZJ)) {
            strLJJIIZI = VideoPublishEditModelExtKt.LJJIIZI(getModel());
        } else {
            strLJJIIZI = this.LIZJ;
            if (strLJJIIZI == null) {
                strLJJIIZI = "";
            }
        }
        getModel().getEditReportModel().setEnterFrom(strLJJIIZI);
        getModel().getEditReportModel().setShootPreviousTab(C2317371Fga.LJJIII.getShootMobService().getShootPreviousTab());
        setDraft(PublishExtKt.LIZIZ(getModel(), "to_publish"));
        getDraftList().add(getDraft());
        transformDraftIfNeed();
        C749650TMa c749650TMa = C749650TMa.LIZ;
        String strLJJIJIIJI = getDraft().LJJIJIIJI();
        c749650TMa.getClass();
        C749650TMa.LJIIJ(strLJJIJIIJI);
        if (C416000GCt.LIZ()) {
            GlobalScope globalScope = GlobalScope.INSTANCE;
            C2268221DjV.LIZ().LJJIIZ();
            DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
            BuildersKt__Builders_commonKt.launch$default(globalScope, C756580TfJ.LIZIZ, null, new AnonymousClass1(onFinish, null), 2, null);
            return;
        }
        C426320Ggt<VideoPublishEditModel> c426320Ggt = new C426320Ggt<>(DraftSaveFrom.PUBLISH, getDraft(), getModel(), DraftVisibility.VISIBLE);
        C2268221DjV.LIZ().LJJIIZ();
        DraftServiceOld.LIZ.LJIJJLI(false, c426320Ggt, new IDraftSaveCallback() { // from class: com.ss.android.ugc.aweme.shortvideo.publish.entrance.ShortCutPublishEntrance.saveDraftBeforePublish.2
            @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
            public final void onDraftSaveSuccess() {
                C2317371Fga.LJJIII.LJLJL().LIZJ().LJ(ShortCutPublishEntrance.this.getDraft());
                C2317371Fga.LJJIII.LJLJL().LIZJ().LIZ(ShortCutPublishEntrance.this.getContext(), ShortCutPublishEntrance.this.getDraft());
                new SavePhotoStickerManager(ShortCutPublishEntrance.this.getContext(), new C0GUX(ShortCutPublishEntrance.this.getContext(), ShortCutPublishEntrance.this.getModel())).LIZ(ShortCutPublishEntrance.this.getDraft());
                for (AwemeDraft awemeDraft : ShortCutPublishEntrance.this.getDraftList()) {
                    if (!TextUtils.equals(ShortCutPublishEntrance.this.getDraft().LJJIII(), awemeDraft.LJJIII())) {
                        if (C416000GCt.LIZ()) {
                            GlobalScope globalScope2 = GlobalScope.INSTANCE;
                            C2268221DjV.LIZ().LJJIIZ();
                            DraftServiceOld draftServiceOld2 = DraftServiceOld.LIZ;
                            BuildersKt__Builders_commonKt.launch$default(globalScope2, C756580TfJ.LIZIZ, null, new ShortCutPublishEntrance$saveDraftBeforePublish$2$onDraftSaveSuccess$1(awemeDraft, null), 2, null);
                        } else {
                            C2317371Fga.LJJIII.LJJIIZ();
                            DraftServiceOld.LIZ.LIZ(DraftSaveFrom.PUBLISH, awemeDraft, false, null);
                        }
                    }
                }
                onFinish.run();
            }

            @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
            public final void onDraftSaveFailed(String str2) {
                onFinish.run();
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortCutPublishEntrance(FragmentActivity context, Bundle inputBundle, VideoPublishEditModel model, RealStartPublishServiceFrom from, boolean z, String str) {
        SocialData socialData;
        boolean z2;
        super(context, model);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inputBundle, "inputBundle");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = from;
        this.LIZIZ = z;
        this.LIZJ = str;
        this.LJIIIIZZ = true;
        this.LJIIL = true;
        this.LJIILJJIL = System.currentTimeMillis();
        this.LIZLLL = inputBundle.getBoolean("extra_enter_from_live", false);
        this.LJ = inputBundle.getBoolean("enter_record_from_other_platform", false);
        this.LJFF = context.getTaskId();
        this.LJI = inputBundle.getInt("extra_stick_point_type", 0);
        model.isSyncToDaily = inputBundle.getBoolean("is_sync_daily", false);
        this.LJII = inputBundle.getBoolean("silent_publish", false);
        this.LJIIIIZZ = inputBundle.getBoolean("new_comer_publish_story", true);
        this.LJIIIZ = Intrinsics.areEqual(model.getRecordModel().isFromFragmentRecordPage(), Boolean.TRUE);
        SocialData socialData2 = model.getSocialData();
        if ((socialData2 != null && socialData2.getExtraSocialExpressType() == 2) || ((socialData = model.getSocialData()) != null && socialData.getExtraSocialExpressType() == 8)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LJIIJ = z2;
        this.LJIIJJI = inputBundle.getBoolean("isAsyncPublish", false);
        Boolean resetBizContext = model.getEditContextModel().getResetBizContext();
        this.LJIIL = resetBizContext != null ? resetBizContext.booleanValue() : true;
        this.LJIILIIL = inputBundle.getBoolean("return_shoot_page_when_publish_directly", false);
        this.LJIILL = inputBundle.getLong("EXTRA_STEP_PRE_ACTION_TIME_STAMP", System.currentTimeMillis());
    }
}
