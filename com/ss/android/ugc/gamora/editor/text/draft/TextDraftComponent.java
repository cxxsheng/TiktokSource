package com.ss.android.ugc.gamora.editor.text.draft;

import X.C0GGK;
import X.C0S1H;
import X.C2268221DjV;
import X.C416000GCt;
import X.C426320Ggt;
import X.C535310KsI;
import X.C680150QfK;
import X.C680170QfM;
import X.C701690RXo;
import X.C701970RYq;
import X.C750130TNw;
import X.C756580TfJ;
import X.InterfaceC383470Ety;
import X.InterfaceC497690JWy;
import X.InterfaceC680210QfQ;
import X.InterfaceC709620Rll;
import X.InterfaceC716520Rwt;
import X.InterfaceC720000S5z;
import X.InterfaceC765020Tsv;
import android.app.Activity;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback;
import com.ss.android.ugc.aweme.services.external.draft.model.InvisibleSaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
import com.ss.android.ugc.aweme.services.external.draft.model.VisibleSaveRequest;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.text.ab.TextModeIsOpenSnapshotAsyncNotInPublish;
import com.ss.android.ugc.gamora.editor.text.content.TextContentData;
import com.ss.android.ugc.gamora.editor.text.draft.TextDraftComponent;
import com.ss.android.ugc.gamora.editor.text.util.TextUtil;
import com.ss.android.ugc.tools.utils.FileUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes9.dex */
public final class TextDraftComponent extends LogicComponent<InterfaceC709620Rll> implements InterfaceC709620Rll, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final Activity b;
    public final C680150QfK c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final String g;
    public final TextDraftComponent h;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.h;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC720000S5z s0() {
        return (InterfaceC720000S5z) this.d.getValue();
    }

    public final VideoPublishEditModel t0() {
        return (VideoPublishEditModel) this.c.getValue(this, i[0]);
    }

    public final Keva u0() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TextDraftComponent.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        i = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC709620Rll
    public final void kb0() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("origin_text_save_edit_header_for_user_");
        String str = this.g;
        if (str == null) {
            str = "";
        }
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        if (Intrinsics.areEqual(u0().getString(strRelease, ""), t0().getEditContextModel().getCreationId())) {
            u0().erase(strRelease);
        }
    }

    @Override // X.InterfaceC709620Rll
    public final void mw0() {
        t0().getEditReportModel().setFlashMobStruct(null);
        t0().getEditReportModel().setFlashMobExtraData(null);
        if (t0().fromDraft() && !t0().isFromCrash()) {
            return;
        }
        VideoPublishEditModel videoPublishEditModelT0 = t0();
        EditOriginTextModel originTextModel = videoPublishEditModelT0.getOriginTextModel();
        if (originTextModel != null && originTextModel.isFromSaveEdit() && !videoPublishEditModelT0.isFromCrash()) {
            final String draftPrimaryKey = videoPublishEditModelT0.getDraftPrimaryKey();
            C2268221DjV.LIZ().LJJIIZ();
            DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
            C756580TfJ.LIZ.execute(new Runnable() { // from class: X.0GZp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2268221DjV.LIZ().LJJIIZ();
                    DraftServiceOld draftServiceOld2 = DraftServiceOld.LIZ;
                    AwemeDraft awemeDraftQueryDraft = draftServiceOld2.queryDraft(draftPrimaryKey);
                    if (awemeDraftQueryDraft != null) {
                        TextDraftComponent textDraftComponent = this;
                        C2268221DjV.LIZ().LJJIIZ();
                        draftServiceOld2.LIZJ(awemeDraftQueryDraft, "origin_text_delete_draft", true, true);
                        if (textDraftComponent.b.isFinishing()) {
                            C701690RXo.LJ().LJI(C421870GZi.LIZ, C701690RXo.LJ().LIZJ);
                        }
                    }
                }
            });
            kb0();
            return;
        }
        C2268221DjV.LIZ().LJJJJJ().clearCheckPoint();
    }

    @Override // X.InterfaceC709620Rll
    public final void Ms0() {
        int duration;
        View viewMe0 = s0().me0();
        if (viewMe0 == null) {
            return;
        }
        t0().setFromDraft(true);
        VideoPublishEditModel videoPublishEditModelMakeCopy = VideoPublishEditModel.makeCopy(t0());
        C0S1H c0s1h = (C0S1H) ((InterfaceC716520Rwt) this.e.getValue()).Ll().getValue();
        if (c0s1h != null) {
            duration = c0s1h.getDuration();
        } else {
            duration = 5000;
        }
        videoPublishEditModelMakeCopy.setPreviewInfo(new C701970RYq(0, 0, 15).LIZ(new EditVideoSegment("", null, new VideoFileInfo(0, 0, duration, 30, 0, -1, -1, -1, 30, false, 0, 0))));
        if (TextModeIsOpenSnapshotAsyncNotInPublish.LIZ()) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new TextDraftComponent$saveDraft$1(viewMe0, videoPublishEditModelMakeCopy, this, C701690RXo.LJ().LIZ, null), 2, null);
            return;
        }
        String str = (String) TextUtil.LIZLLL(viewMe0, videoPublishEditModelMakeCopy.getEditContextModel().getCreationId()).getFirst();
        if (!FileUtils.LIZJ(str)) {
            C535310KsI.LIZIZ("saveDraft makeSnapShot error");
        }
        videoPublishEditModelMakeCopy.setVideoCoverPath(str);
        Intrinsics.checkNotNull(videoPublishEditModelMakeCopy);
        A0(videoPublishEditModelMakeCopy, C701690RXo.LJ().LIZ, false);
        kb0();
    }

    @Override // X.InterfaceC709620Rll
    public final void mS() {
        String content;
        String content2;
        int duration;
        EditOriginTextModel originTextModel = t0().getOriginTextModel();
        if (originTextModel != null && (content = originTextModel.getContent()) != null && content.length() != 0 && (content2 = ((TextContentData) GsonProtectorUtils.fromJson(new Gson(), content, TextContentData.class)).getContent()) != null && content2.length() != 0) {
            VideoPublishEditModel videoPublishEditModelMakeCopy = VideoPublishEditModel.makeCopy(t0());
            String creationId = videoPublishEditModelMakeCopy.getEditContextModel().getCreationId();
            C0S1H c0s1h = (C0S1H) ((InterfaceC716520Rwt) this.e.getValue()).Ll().getValue();
            if (c0s1h != null) {
                duration = c0s1h.getDuration();
            } else {
                duration = 5000;
            }
            String str = "";
            videoPublishEditModelMakeCopy.setPreviewInfo(new C701970RYq(0, 0, 15).LIZ(new EditVideoSegment("", null, new VideoFileInfo(0, 0, duration, 30, 0, -1, -1, -1, 30, false, 0, 0))));
            if (TextModeIsOpenSnapshotAsyncNotInPublish.LIZ()) {
                View viewMe0 = s0().me0();
                if (viewMe0 == null) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new TextDraftComponent$saveEdit$1(viewMe0, videoPublishEditModelMakeCopy, this, C701690RXo.LJ().LIZ, creationId, null), 2, null);
                return;
            }
            View viewMe02 = s0().me0();
            if (viewMe02 != null) {
                String str2 = (String) TextUtil.LIZLLL(viewMe02, creationId).getFirst();
                if (!FileUtils.LIZJ(str2)) {
                    C535310KsI.LIZIZ("saveDraft makeSnapShot error");
                }
                videoPublishEditModelMakeCopy.setVideoCoverPath(str2);
            }
            Intrinsics.checkNotNull(videoPublishEditModelMakeCopy);
            A0(videoPublishEditModelMakeCopy, C701690RXo.LJ().LIZ, true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("origin_text_save_edit_header_for_user_");
            String str3 = this.g;
            if (str3 != null) {
                str = str3;
            }
            sb.append(str);
            u0().storeString(StringBuilderCache.release(sb), creationId);
        }
    }

    @Override // X.InterfaceC709620Rll
    public final void zs0(String str, boolean z) {
        if (t0().fromDraft() && !t0().isFromCrash()) {
            return;
        }
        if (str != null && str.length() != 0) {
            x0(str, z);
        } else {
            s0().m40(new ALambdaS86S0110000_16(this, z, 48));
        }
    }

    public TextDraftComponent(Activity activity, ObjectContainer diContainer) {
        String secUid;
        InterfaceC497690JWy accountService;
        User curUser;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = diContainer;
        this.b = activity;
        this.c = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.d = GamoraAlsExtKt.LIZ(this, InterfaceC720000S5z.class);
        this.e = GamoraAlsExtKt.LIZ(this, InterfaceC716520Rwt.class);
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(834));
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null && (curUser = accountService.getCurUser()) != null) {
            secUid = curUser.getSecUid();
        } else {
            secUid = null;
        }
        this.g = secUid;
        this.h = this;
    }

    public final void x0(String str, boolean z) {
        String content;
        View viewMe0;
        if (str != null && str.length() != 0 && (content = ((TextContentData) GsonProtectorUtils.fromJson(new Gson(), str, TextContentData.class)).getContent()) != null && content.length() != 0) {
            VideoPublishEditModel videoPublishEditModelMakeCopy = VideoPublishEditModel.makeCopy(t0());
            if (!TextModeIsOpenSnapshotAsyncNotInPublish.LIZ()) {
                if (z && (viewMe0 = s0().me0()) != null) {
                    String str2 = (String) TextUtil.LIZLLL(viewMe0, videoPublishEditModelMakeCopy.getEditContextModel().getCreationId()).getFirst();
                    videoPublishEditModelMakeCopy.setVideoCoverPath(str2);
                    if (!FileUtils.LIZJ(str2)) {
                        C535310KsI.LIZIZ("realAutoSave makeSnapShot error");
                    }
                }
                Intrinsics.checkNotNull(videoPublishEditModelMakeCopy);
                z0(videoPublishEditModelMakeCopy, str);
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new TextDraftComponent$realAutoSave$1(z, this, videoPublishEditModelMakeCopy, str, null), 2, null);
        }
    }

    public final void z0(VideoPublishEditModel videoPublishEditModel, String str) {
        int duration;
        C0S1H c0s1h = (C0S1H) ((InterfaceC716520Rwt) this.e.getValue()).Ll().getValue();
        if (c0s1h != null) {
            duration = c0s1h.getDuration();
        } else {
            duration = 5000;
        }
        videoPublishEditModel.setPreviewInfo(new C701970RYq(0, 0, 15).LIZ(new EditVideoSegment("", null, new VideoFileInfo(0, 0, duration, 30, 0, -1, -1, -1, 30, false, 0, 0))));
        EditOriginTextModel originTextModel = videoPublishEditModel.getOriginTextModel();
        if (originTextModel != null) {
            originTextModel.setContent(str);
        }
        EditOriginTextModel originTextModel2 = videoPublishEditModel.getOriginTextModel();
        if (originTextModel2 != null && originTextModel2.isFromSaveEdit() && !videoPublishEditModel.isFromCrash()) {
            A0(videoPublishEditModel, C701690RXo.LJ().LIZ, true);
        } else {
            C2268221DjV.LIZ().LJJJJJ().saveCheckPoint(videoPublishEditModel, videoPublishEditModel.getEditContextModel().getCreationId(), 1, false);
        }
    }

    public static void A0(final VideoPublishEditModel videoPublishEditModel, final AVMusic aVMusic, final boolean z) {
        C2268221DjV.LIZ().LJJIIZ();
        DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
        C756580TfJ.LIZ.execute(new Runnable() { // from class: com.ss.android.ugc.gamora.editor.text.draft.TextDraftComponent$saveOriginTextModel$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    AwemeDraft awemeDraftLJ = C750130TNw.LJ(videoPublishEditModel, "originTextModelForRestore");
                    awemeDraftLJ.LLLLJI(aVMusic);
                    if (z) {
                        if (C416000GCt.LIZ()) {
                            return;
                        }
                        awemeDraftLJ.LLLLLLZ(53);
                        C2268221DjV.LIZ().LJJIIZ();
                        DraftServiceOld draftServiceOld2 = DraftServiceOld.LIZ;
                        DraftSaveFrom draftSaveFrom = DraftSaveFrom.TEXT_CLICK_SAVE;
                        Intrinsics.checkNotNull(awemeDraftLJ);
                        draftServiceOld2.LJJ(draftSaveFrom, awemeDraftLJ, false, DraftVisibility.INVISIBLE);
                        return;
                    }
                    if (!C416000GCt.LIZ()) {
                        C426320Ggt<VideoPublishEditModel> c426320Ggt = new C426320Ggt<>(DraftSaveFrom.TEXT_CLICK_SAVE, awemeDraftLJ, videoPublishEditModel, DraftVisibility.VISIBLE);
                        C2268221DjV.LIZ().LJJIIZ();
                        DraftServiceOld.LIZ.LJIJJLI(true, c426320Ggt, new IDraftSaveCallback() { // from class: X.0GCu
                            @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                            public final void onDraftSaveFailed(String str) {
                            }

                            @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                            public final void onDraftSaveSuccess() {
                            }
                        });
                        return;
                    }
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnonymousClass2(awemeDraftLJ, null), 2, null);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.tex.dr.TextDraftComponent$saveOriginTextModel$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }

            @DebugMetadata(c = "com.ss.android.ugc.gamora.editor.text.draft.TextDraftComponent$saveOriginTextModel$1$1", f = "TextDraftComponent.kt", i = {}, l = {255}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.ss.android.ugc.gamora.editor.text.draft.TextDraftComponent$saveOriginTextModel$1$1, reason: invalid class name */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends AwemeDraft>>, Object> {
                public final /* synthetic */ AwemeDraft $draft;
                public int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(AwemeDraft awemeDraft, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$draft = awemeDraft;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.$draft, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends AwemeDraft>> continuation) {
                    return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objMo961updateDraft0E7RQCE;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i != 0) {
                        if (i == 1) {
                            ResultKt.throwOnFailure(obj);
                            objMo961updateDraft0E7RQCE = ((Result) obj).m1875unboximpl();
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        C2268221DjV.LIZ().LJJLIIIJL();
                        DraftSaveService draftSaveService = C0GGK.LIZIZ;
                        AwemeDraft awemeDraft = this.$draft;
                        Intrinsics.checkNotNull(awemeDraft);
                        InvisibleSaveRequest invisibleSaveRequestInvisibleSave = SaveRequestKt.invisibleSave(DraftSaveFrom.TEXT_CLICK_SAVE, AFLambdaS362S0000000_9.get$arr$(588));
                        this.label = 1;
                        objMo961updateDraft0E7RQCE = draftSaveService.mo961updateDraft0E7RQCE(awemeDraft, invisibleSaveRequestInvisibleSave, this);
                        if (objMo961updateDraft0E7RQCE == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Result.m1865boximpl(objMo961updateDraft0E7RQCE);
                }
            }

            @DebugMetadata(c = "com.ss.android.ugc.gamora.editor.text.draft.TextDraftComponent$saveOriginTextModel$1$2", f = "TextDraftComponent.kt", i = {}, l = {269}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.ss.android.ugc.gamora.editor.text.draft.TextDraftComponent$saveOriginTextModel$1$2, reason: invalid class name */
            public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                public final /* synthetic */ AwemeDraft $draft;
                public int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(AwemeDraft awemeDraft, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.$draft = awemeDraft;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass2(this.$draft, continuation);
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
                        if (i == 1) {
                            ResultKt.throwOnFailure(obj);
                            ((Result) obj).m1875unboximpl();
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        C2268221DjV.LIZ().LJJLIIIJL();
                        DraftSaveService draftSaveService = C0GGK.LIZIZ;
                        AwemeDraft awemeDraft = this.$draft;
                        Intrinsics.checkNotNull(awemeDraft);
                        VisibleSaveRequest visibleSaveRequestVisibleSave = SaveRequestKt.visibleSave(DraftSaveFrom.TEXT_CLICK_SAVE, AFLambdaS362S0000000_9.get$arr$(589));
                        this.label = 1;
                        if (draftSaveService.mo961updateDraft0E7RQCE(awemeDraft, visibleSaveRequestVisibleSave, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
            }
        });
    }
}
