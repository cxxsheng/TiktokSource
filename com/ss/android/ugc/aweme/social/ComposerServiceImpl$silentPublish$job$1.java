package com.ss.android.ugc.aweme.social;

import X.C2317371Fga;
import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.PublishSettingCompat;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.publish.SilentPublishCallback;
import com.ss.android.ugc.aweme.services.composer.publish.SilentPublishJob;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.publish.entrance.EditorComposerPublishEntrance;
import com.ss.android.ugc.aweme.social.util.ComposerMobUtilKt;
import com.ss.ugc.aweme.EditComposerBasicInfo;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.LandingStrategy;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creation.publish.PublishSettings;
import com.ss.ugc.aweme.creative.PublishModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.ComposerServiceImpl$silentPublish$job$1", f = "ComposerServiceImpl.kt", i = {0}, l = {949}, m = "invokeSuspend", n = {"intent"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class ComposerServiceImpl$silentPublish$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SilentPublishJob.ActionHandler $actionHandler;
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ BizData $bizData;
    public final /* synthetic */ Creation $creation;
    public final /* synthetic */ long $curTime;
    public final /* synthetic */ EditComposerCompat $editor;
    public final /* synthetic */ PublishComposer $publish;
    public final /* synthetic */ SilentPublishCallback $spCallback;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ComposerServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerServiceImpl$silentPublish$job$1(ComposerServiceImpl composerServiceImpl, Activity activity, Creation creation, EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizData bizData, long j, SilentPublishCallback silentPublishCallback, SilentPublishJob.ActionHandler actionHandler, Continuation<? super ComposerServiceImpl$silentPublish$job$1> continuation) {
        super(2, continuation);
        this.this$0 = composerServiceImpl;
        this.$activity = activity;
        this.$creation = creation;
        this.$editor = editComposerCompat;
        this.$publish = publishComposer;
        this.$bizData = bizData;
        this.$curTime = j;
        this.$spCallback = silentPublishCallback;
        this.$actionHandler = actionHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ComposerServiceImpl$silentPublish$job$1 composerServiceImpl$silentPublish$job$1 = new ComposerServiceImpl$silentPublish$job$1(this.this$0, this.$activity, this.$creation, this.$editor, this.$publish, this.$bizData, this.$curTime, this.$spCallback, this.$actionHandler, continuation);
        composerServiceImpl$silentPublish$job$1.L$0 = obj;
        return composerServiceImpl$silentPublish$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, android.content.Intent] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        boolean zAreEqual;
        Integer shootCameraSource;
        boolean z;
        boolean zBooleanValue;
        boolean z2;
        boolean z3;
        String enterFrom;
        String reactId;
        BizDataCompat bizDataCompat;
        PublishSettingCompat publishSettingCompat;
        Boolean boolIsStory;
        Boolean notSaveDraft;
        PublishSettingCompat publishSettingCompat2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Boolean notResetPublishInfo = null;
        if (i != 0) {
            if (i == 1) {
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            C2317371Fga.LJ();
            objectRef = new Ref.ObjectRef();
            objectRef.element = new Intent();
            Deferred[] deferredArr = {BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new ComposerServiceImpl$silentPublish$job$1$intentAsync$1(objectRef, this.this$0, this.$activity, this.$creation, this.$spCallback, this.$actionHandler, null), 3, null), BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new ComposerServiceImpl$silentPublish$job$1$userAsyncTask$1(this.$spCallback, this.$actionHandler, null), 3, null)};
            this.L$0 = objectRef;
            this.label = 1;
            if (AwaitKt.awaitAll(deferredArr, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        ComposerServiceImpl composerServiceImpl = this.this$0;
        Activity activity = this.$activity;
        Intent intent = (Intent) objectRef.element;
        Creation creation = this.$creation;
        composerServiceImpl.getClass();
        VideoPublishEditModel videoPublishEditModelLJIIJ = ComposerServiceImpl.LJIIJ(activity, intent, creation);
        EditComposerCompat editComposerCompat = this.$editor;
        PublishComposer publishComposer = this.$publish;
        PublishModel publishModel = videoPublishEditModelLJIIJ.getPublishModel();
        EditComposerBasicInfo basicInfo = editComposerCompat.getBasicInfo();
        if (basicInfo != null) {
            zAreEqual = Intrinsics.areEqual(basicInfo.isStory(), Boxing.boxBoolean(true));
        } else {
            zAreEqual = false;
        }
        publishModel.setFromShortCutPublish(zAreEqual);
        videoPublishEditModelLJIIJ.getEditReportModel().setSilentPublish(true);
        PublishModel publishModel2 = videoPublishEditModelLJIIJ.getPublishModel();
        PublishSettings settings = publishComposer.getSettings();
        if ((settings instanceof PublishSettingCompat) && (publishSettingCompat2 = (PublishSettingCompat) settings) != null) {
            shootCameraSource = publishSettingCompat2.getShootCameraSource();
        } else {
            shootCameraSource = null;
        }
        publishModel2.setShootCameraSource(shootCameraSource);
        Activity activity2 = this.$activity;
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) activity2;
        EditComposerBasicInfo basicInfo2 = this.$editor.getBasicInfo();
        if (basicInfo2 != null && (notSaveDraft = basicInfo2.getNotSaveDraft()) != null && notSaveDraft.booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        EditComposerBasicInfo basicInfo3 = this.$editor.getBasicInfo();
        if (basicInfo3 != null && (boolIsStory = basicInfo3.isStory()) != null) {
            zBooleanValue = boolIsStory.booleanValue();
        } else {
            zBooleanValue = false;
        }
        PublishSettings settings2 = this.$publish.getSettings();
        if ((settings2 instanceof PublishSettingCompat) && (publishSettingCompat = (PublishSettingCompat) settings2) != null) {
            z2 = !publishSettingCompat.getDisableSaveLocal();
        } else {
            z2 = true;
        }
        LandingStrategy landingStrategy = this.$publish.getLandingStrategy();
        if (landingStrategy != null && landingStrategy.getNoLanding()) {
            z3 = false;
        } else {
            z3 = true;
        }
        BizData bizData = this.$bizData;
        if (bizData != null) {
            enterFrom = bizData.getEnterFrom();
        } else {
            enterFrom = null;
        }
        BizData bizData2 = this.$bizData;
        if ((bizData2 instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData2) != null) {
            notResetPublishInfo = bizDataCompat.getNotResetPublishInfo();
        }
        new EditorComposerPublishEntrance(fragmentActivity, videoPublishEditModelLJIIJ, z, zBooleanValue, z2, z3, enterFrom, notResetPublishInfo, new ALambdaS896S0100000_12(this.$spCallback, 829)).realPublish();
        ComposerMobUtilKt.LIZ("publish", this.$creation, 1, "", System.currentTimeMillis() - this.$curTime);
        BizData bizData3 = this.$creation.getBizData();
        if (bizData3 != null && (reactId = bizData3.getReactId()) != null) {
            this.this$0.getClass();
            ComposerServiceImpl.LJIILL(reactId, true);
        }
        return Unit.INSTANCE;
    }
}
