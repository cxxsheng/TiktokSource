package com.ss.android.ugc.aweme.poi.content.service;

import X.C01ZR;
import X.C0KNM;
import X.C0KNO;
import X.C0KNV;
import X.C1002310c54;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C427220GiL;
import X.C432050Gq8;
import X.C701690RXo;
import X.C739390Ssg;
import X.C751360TSp;
import X.C756580TfJ;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import bolts.TaskCompletionSource;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.content.settings.PoiContentSetting;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageStickerItemModel;
import com.ss.android.ugc.aweme.images.ImageTextStickerParam;
import com.ss.android.ugc.aweme.photo.PhotoContext;
import com.ss.android.ugc.aweme.poi.content.PoiImageEditingActivity;
import com.ss.android.ugc.aweme.poi.content.PoiRecordActivity;
import com.ss.android.ugc.aweme.poi.content.manager.PoiCommentDraftManager;
import com.ss.android.ugc.aweme.poi.content.service.LocalLifeServiceImpl;
import com.ss.android.ugc.aweme.poi.content.utils.PoiEditModelParser;
import com.ss.android.ugc.aweme.poi.utils.PoiConstantsKt;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService;
import com.ss.android.ugc.aweme.services.external.poi.content.PoiCreation;
import com.ss.android.ugc.aweme.services.external.poi.content.PoiImageEditConfig;
import com.ss.android.ugc.aweme.servicimpl.TabConfig;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.image.VEImagePublishEditPresenter;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS0S2011000_9;
import kotlin.jvm.internal.ALambdaS0S4100000_9;
import kotlin.jvm.internal.ALambdaS22S0600000_12;
import kotlin.jvm.internal.ALambdaS33S2100000_9;
import kotlin.jvm.internal.ALambdaS580S0200000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class LocalLifeServiceImpl implements ILocalLifeService {
    @Override // com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService
    public final void clearCommentDirtyDraft() {
        Object objCreateFailure;
        Keva repo;
        long j;
        int iLJII;
        try {
            repo = Keva.getRepo("poi_repo");
            j = repo.getLong("poi_last_clear_draft_time", 0L);
            PoiContentSetting.LIZ.getClass();
            C0KNV c0knv = (C0KNV) SettingsManager.getInstance().getValueSafely("poi_content_setting", C0KNV.class, null);
            if (c0knv != null) {
                iLJII = c0knv.LJII();
            } else {
                iLJII = 30;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.con4.se.loc5", "clecom1dir7dr", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (System.currentTimeMillis() - j < TimeUnit.DAYS.toMillis(iLJII)) {
            return;
        }
        Intrinsics.checkNotNull(repo);
        final List listLIZJ = LIZJ(repo);
        LIZ(repo, listLIZJ);
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0GUy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                File file = new File(C2268221DjV.LIZ().LIZ().getFileProvider().LIZJ(null));
                if (file.exists() && file.isDirectory()) {
                    ArrayList<String> publishingDraftKey = PublishScheduler.getPublishingDraftKey();
                    File[] fileArrListFiles = file.listFiles();
                    if (fileArrListFiles != null) {
                        LocalLifeServiceImpl localLifeServiceImpl = this.a;
                        List<String> list = listLIZJ;
                        ArrayList arrayList = new ArrayList();
                        for (File file2 : fileArrListFiles) {
                            localLifeServiceImpl.getClass();
                            if (file2 != null && file2.exists() && file2.isDirectory()) {
                                String name = file2.getName();
                                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                if (StringsKt__StringsJVMKt.endsWith$default(name, "_poicomment", false, 2, null) && !list.contains(file2.getName()) && !publishingDraftKey.contains(file2.getName())) {
                                    arrayList.add(file2);
                                }
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            File file3 = (File) it.next();
                            C2268221DjV.LIZ().LJJIIZ();
                            DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
                            AwemeDraft awemeDraftQueryDraft = draftServiceOld.queryDraft(file3.getName());
                            if (awemeDraftQueryDraft != null && awemeDraftQueryDraft.LJLJLLL() == 54) {
                                draftServiceOld.LIZJ(awemeDraftQueryDraft, "poi_comment", true, true);
                            }
                        }
                    }
                }
            }
        });
        repo.storeLong("poi_last_clear_draft_time", System.currentTimeMillis());
        objCreateFailure = Integer.valueOf(((ArrayList) listLIZJ).size());
        Result.m1866constructorimpl(objCreateFailure);
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            LJ(((Number) objCreateFailure).intValue(), null);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            LJ(0, thM1869exceptionOrNullimpl);
        }
    }

    public static List LIZJ(Keva keva) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        String string = keva.getString("poi_draft_queue", "");
        if (string != null && string.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return arrayList;
        }
        try {
            JSONArray jSONArray = new JSONArray(string);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("key");
                    if (!C432050Gq8.LIZJ(strOptString)) {
                        strOptString = null;
                    }
                    if (strOptString != null) {
                        arrayList.add(strOptString);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.con4.se.loc5", "gcom1idliinqu", "java/lang/Exception", ProfileManager.VERSION);
            CreativeMonitorExperiment.LIZLLL(null, 1, e.toString());
        }
        return arrayList;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.poi.content.service.LocalLifeServiceImpl$createNewDraft$1", f = "LocalLifeServiceImpl.kt", i = {}, l = {206}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.poi.content.service.LocalLifeServiceImpl$createNewDraft$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ List<String> $imageList;
        public final /* synthetic */ Function1<Boolean, Unit> $onComplete;
        public final /* synthetic */ String $toCommentId;
        public int label;
        public final /* synthetic */ LocalLifeServiceImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(List<String> list, String str, Context context, Function1<? super Boolean, Unit> function1, LocalLifeServiceImpl localLifeServiceImpl, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$imageList = list;
            this.$toCommentId = str;
            this.$context = context;
            this.$onComplete = function1;
            this.this$0 = localLifeServiceImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$imageList, this.$toCommentId, this.$context, this.$onComplete, this.this$0, continuation);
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
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                List<String> list = this.$imageList;
                String str = this.$toCommentId;
                this.label = 1;
                obj = PoiCommentDraftManager.LIZIZ(str, list, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ArrayList arrayList = (ArrayList) obj;
            List<String> list2 = this.$imageList;
            if (list2 != null && !list2.isEmpty()) {
                List<ImageEditBean> imageAlbumItems = C751360TSp.LIZJ(this.$context, PoiCommentDraftManager.LIZ(arrayList, this.$imageList), PoiCommentDraftManager.LIZLLL(this.$context)).getImageAlbumItems();
                VideoPublishEditModel videoPublishEditModel = new VideoPublishEditModel();
                String str2 = this.$toCommentId;
                videoPublishEditModel.setImageAlbumData(new ImageAlbumData(imageAlbumItems, null, null, null));
                videoPublishEditModel.getEditContextModel().setCreationId(str2);
                final AwemeDraft awemeDraftLIZJ = PoiCommentDraftManager.LIZJ(videoPublishEditModel);
                awemeDraftLIZJ.LLLLLLZ(54);
                ExecutorService executorService = C756580TfJ.LIZ;
                final Function1<Boolean, Unit> function1 = this.$onComplete;
                final LocalLifeServiceImpl localLifeServiceImpl = this.this$0;
                final String str3 = this.$toCommentId;
                final List<String> list3 = this.$imageList;
                executorService.execute(new Runnable() { // from class: X.0GET
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.lang.Runnable
                    public final void run() {
                        Object objCreateFailure;
                        String musicId;
                        AwemeDraft awemeDraft = awemeDraftLIZJ;
                        try {
                            C2268221DjV.LIZ().LJJIIZ();
                            objCreateFailure = DraftServiceOld.LIZ.LJJ(DraftSaveFrom.LOCAL_LIFE, awemeDraft, false, DraftVisibility.INVISIBLE);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.con4.se.LocalLifeServiceImpl$createNewDraft$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Function1<Boolean, Unit> function12 = function1;
                        LocalLifeServiceImpl localLifeServiceImpl2 = localLifeServiceImpl;
                        String str4 = str3;
                        List<String> list4 = list3;
                        AwemeDraft awemeDraft2 = awemeDraftLIZJ;
                        String musicId2 = null;
                        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                            if (function12 != null) {
                                function12.invoke(Boolean.FALSE);
                            }
                            int size = list4.size();
                            AVMusic aVMusicLJJZ = awemeDraft2.LJJZ();
                            if (aVMusicLJJZ != null) {
                                musicId = aVMusicLJJZ.getMusicId();
                            } else {
                                musicId = null;
                            }
                            localLifeServiceImpl2.getClass();
                            CreativeMonitorExperiment.LJII("poi_comment_draft_pic_action", new ALambdaS0S2011000_9(false, size, musicId, str4, 0));
                        }
                        Function1<Boolean, Unit> function13 = function1;
                        LocalLifeServiceImpl localLifeServiceImpl3 = localLifeServiceImpl;
                        String str5 = str3;
                        List<String> list5 = list3;
                        AwemeDraft awemeDraft3 = awemeDraftLIZJ;
                        if (Result.m1873isSuccessimpl(objCreateFailure)) {
                            Pair pair = (Pair) objCreateFailure;
                            if (function13 != 0) {
                                function13.invoke(pair.getFirst());
                            }
                            boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
                            int size2 = list5.size();
                            AVMusic aVMusicLJJZ2 = awemeDraft3.LJJZ();
                            if (aVMusicLJJZ2 != null) {
                                musicId2 = aVMusicLJJZ2.getMusicId();
                            }
                            localLifeServiceImpl3.getClass();
                            CreativeMonitorExperiment.LJII("poi_comment_draft_pic_action", new ALambdaS0S2011000_9(zBooleanValue, size2, musicId2, str5, 0));
                        }
                    }
                });
            } else {
                Function1<Boolean, Unit> function12 = this.$onComplete;
                if (function12 != null) {
                    function12.invoke(Boxing.boxBoolean(false));
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.poi.content.service.LocalLifeServiceImpl$updateImageInDraft$1", f = "LocalLifeServiceImpl.kt", i = {}, l = {264}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.poi.content.service.LocalLifeServiceImpl$updateImageInDraft$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes2.dex */
    public static final class C2433031 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $creationId;
        public final /* synthetic */ String $id;
        public final /* synthetic */ String $imagePath;
        public final /* synthetic */ Function1<Boolean, Unit> $onUpdate;
        public int label;
        public final /* synthetic */ LocalLifeServiceImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2433031(String str, String str2, LocalLifeServiceImpl localLifeServiceImpl, String str3, Function1<? super Boolean, Unit> function1, Continuation<? super C2433031> continuation) {
            super(2, continuation);
            this.$imagePath = str;
            this.$creationId = str2;
            this.this$0 = localLifeServiceImpl;
            this.$id = str3;
            this.$onUpdate = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2433031(this.$imagePath, this.$creationId, this.this$0, this.$id, this.$onUpdate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String absolutePath;
            Object orThrow = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(orThrow);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(orThrow);
                if (FileUtils.LIZ(this.$imagePath)) {
                    String str = this.$imagePath;
                    Intrinsics.checkNotNull(str);
                    String str2 = this.$creationId;
                    this.label = 1;
                    SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                    String strLJIILIIL = FileAdapterUtils.LJIILIIL(str, false);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(UUID.randomUUID());
                    sb.append('.');
                    sb.append(strLJIILIIL);
                    File fileLIZJ = C2268221DjV.LIZ().LJLL().LJ(str2).LIZJ(str, StringBuilderCache.release(sb), DraftResourceType.MULTI_IMAGE);
                    if (fileLIZJ == null || (absolutePath = fileLIZJ.getAbsolutePath()) == null) {
                        absolutePath = "";
                    }
                    Result.m1866constructorimpl(absolutePath);
                    safeContinuation.resumeWith(absolutePath);
                    orThrow = safeContinuation.getOrThrow();
                    if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(this);
                    }
                    if (orThrow == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    LocalLifeServiceImpl localLifeServiceImpl = this.this$0;
                    String str3 = this.$id;
                    String str4 = this.$creationId;
                    Function1<Boolean, Unit> function1 = this.$onUpdate;
                    localLifeServiceImpl.getClass();
                    ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS33S2100000_9(str4, str3, (String) function1, (Function1<? super Boolean, Unit>) 8));
                    return Unit.INSTANCE;
                }
            }
            String str5 = (String) orThrow;
            if (str5.length() == 0) {
                LocalLifeServiceImpl localLifeServiceImpl2 = this.this$0;
                String str6 = this.$id;
                String str7 = this.$creationId;
                Function1<Boolean, Unit> function12 = this.$onUpdate;
                localLifeServiceImpl2.getClass();
                ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS33S2100000_9(str7, str6, (String) function12, (Function1<? super Boolean, Unit>) 8));
                return Unit.INSTANCE;
            }
            ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS0S4100000_9(this.$creationId, this.$id, this.$imagePath, str5, (String) this.$onUpdate, (Function1<? super Boolean, Unit>) 1));
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(java.lang.String r4) {
        /*
            r3 = 0
            if (r4 == 0) goto L3e
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r2 = "."
            r0 = 2
            java.lang.String r2 = kotlin.text.StringsKt.substringAfterLast$default(r4, r2, r3, r0, r3)
            if (r2 == 0) goto L19
            int r0 = r2.hashCode()
            java.lang.String r3 = "tiff"
            switch(r0) {
                case 97669: goto L9c;
                case 98880: goto L90;
                case 102340: goto L87;
                case 104085: goto L7e;
                case 111145: goto L75;
                case 114276: goto L6a;
                case 114833: goto L61;
                case 3000872: goto L58;
                case 3006482: goto L4f;
                case 3559925: goto L48;
                case 3645340: goto L3f;
                default: goto L19;
            }
        L19:
            java.lang.String r3 = "jpeg"
        L1b:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "data:image/"
            r2.append(r0)
            r2.append(r3)
            java.lang.String r0 = ";base64,"
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r1.append(r0)
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.FileUtils.LIZLLL(r4)
            r1.append(r0)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L3e:
            return r3
        L3f:
            java.lang.String r3 = "webp"
            boolean r0 = r2.equals(r3)
            if (r0 != 0) goto L1b
            goto L19
        L48:
            boolean r0 = r2.equals(r3)
            if (r0 != 0) goto L1b
            goto L19
        L4f:
            java.lang.String r3 = "avif"
            boolean r0 = r2.equals(r3)
            if (r0 != 0) goto L1b
            goto L19
        L58:
            java.lang.String r3 = "apng"
            boolean r0 = r2.equals(r3)
            if (r0 != 0) goto L1b
            goto L19
        L61:
            java.lang.String r0 = "tif"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L1b
            goto L19
        L6a:
            java.lang.String r0 = "svg"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L19
            java.lang.String r3 = "svg+xml"
            goto L1b
        L75:
            java.lang.String r3 = "png"
            boolean r0 = r2.equals(r3)
            if (r0 != 0) goto L1b
            goto L19
        L7e:
            java.lang.String r0 = "ico"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L99
            goto L19
        L87:
            java.lang.String r3 = "gif"
            boolean r0 = r2.equals(r3)
            if (r0 != 0) goto L1b
            goto L19
        L90:
            java.lang.String r0 = "cur"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L99
            goto L19
        L99:
            java.lang.String r3 = "x-icon"
            goto L1b
        L9c:
            java.lang.String r3 = "bmp"
            boolean r0 = r2.equals(r3)
            if (r0 != 0) goto L1b
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.content.service.LocalLifeServiceImpl.LIZIZ(java.lang.String):java.lang.String");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.poi.content.service.LocalLifeServiceImpl$openPoiImageEditingActivity$1", f = "LocalLifeServiceImpl.kt", i = {0}, l = {125}, m = "invokeSuspend", n = {"timeMap"}, s = {"L$3"})
    /* renamed from: com.ss.android.ugc.aweme.poi.content.service.LocalLifeServiceImpl$openPoiImageEditingActivity$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes10.dex */
    public static final class C2433021 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Activity $activity;
        public final /* synthetic */ PoiImageEditConfig $config;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public int label;
        public final /* synthetic */ LocalLifeServiceImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2433021(PoiImageEditConfig poiImageEditConfig, Activity activity, LocalLifeServiceImpl localLifeServiceImpl, Continuation<? super C2433021> continuation) {
            super(2, continuation);
            this.$config = poiImageEditConfig;
            this.$activity = activity;
            this.this$0 = localLifeServiceImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2433021(this.$config, this.$activity, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objCreateFailure;
            Function0<Unit> onIntentFailure;
            PoiImageEditConfig poiImageEditConfig;
            Activity activity;
            LocalLifeServiceImpl localLifeServiceImpl;
            HashMap map;
            ArrayList<String> arrayList;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        map = (HashMap) this.L$3;
                        localLifeServiceImpl = (LocalLifeServiceImpl) this.L$2;
                        activity = (Activity) this.L$1;
                        poiImageEditConfig = (PoiImageEditConfig) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    poiImageEditConfig = this.$config;
                    activity = this.$activity;
                    localLifeServiceImpl = this.this$0;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long startTime = jCurrentTimeMillis - poiImageEditConfig.getStartTime();
                    C2317371Fga.LJ();
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    map = new HashMap();
                    map.put("data_transform_duration", Boxing.boxLong(startTime));
                    map.put("init_ve_sdk_duration", Boxing.boxLong(jCurrentTimeMillis2));
                    map.put("start_open_edit_time", Boxing.boxLong(poiImageEditConfig.getStartTime()));
                    PoiEditModelParser poiEditModelParser = new PoiEditModelParser(activity, poiImageEditConfig, map);
                    this.L$0 = poiImageEditConfig;
                    this.L$1 = activity;
                    this.L$2 = localLifeServiceImpl;
                    this.L$3 = map;
                    this.label = 1;
                    obj = poiEditModelParser.LIZ(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) obj;
                map.put("start_poi_image_edit_activity_time", Boxing.boxLong(System.currentTimeMillis()));
                if (poiImageEditConfig.getSkipEditPage()) {
                    localLifeServiceImpl.LIZLLL(activity, videoPublishEditModel, poiImageEditConfig);
                } else {
                    Intent intent = new Intent(activity, (Class<?>) PoiImageEditingActivity.class);
                    Intrinsics.checkNotNull(videoPublishEditModel, "null cannot be cast to non-null type java.io.Serializable");
                    intent.putExtra("args", (Serializable) videoPublishEditModel);
                    intent.putExtra("extra_image_auto_play", poiImageEditConfig.getAutoPlay());
                    intent.putExtra("extra_need_load_music", poiImageEditConfig.getNeedLoadMusic());
                    intent.putExtra("extra_auto_play_music", poiImageEditConfig.getAutoPlayMusic());
                    intent.putExtra("extra_show_music_controller", poiImageEditConfig.getShowMusicController());
                    intent.putExtra("extra_initial_image_index", poiImageEditConfig.getInitialPosition());
                    intent.putExtra("extra_show_setting", poiImageEditConfig.getShowSetting());
                    List<String> draftList = poiImageEditConfig.getDraftList();
                    if (draftList instanceof ArrayList) {
                        arrayList = (ArrayList) draftList;
                    } else {
                        arrayList = null;
                    }
                    intent.putStringArrayListExtra("key.draft.contribute.image.path", arrayList);
                    intent.putExtra("extra_enter_edit_time_map", map);
                    intent.putExtra("extra_enter_edit_content_source", poiImageEditConfig.getContentSource());
                    intent.putExtra("extra_enter_edit_transfer_event_name", poiImageEditConfig.getTransferEditEventName());
                    intent.putExtra("extra_poi_hide_edit_toolbar", poiImageEditConfig.getHideEditToolbar());
                    intent.putExtra("extra_music_panel_source", poiImageEditConfig.getMusicPanelSource());
                    intent.putExtra("extra_business_scene", poiImageEditConfig.getBusinessScene());
                    intent.putExtra("extra_poi_edit_page_toast", poiImageEditConfig.getEditPageToast());
                    Function0<Unit> onIntentReady = poiImageEditConfig.getOnIntentReady();
                    if (onIntentReady != null) {
                        onIntentReady.invoke();
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, poiImageEditConfig.getRequestCode());
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.con4.se.LocalLifeServiceImpl$openPoiImageEditingActivity$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            PoiImageEditConfig poiImageEditConfig2 = this.$config;
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null && (onIntentFailure = poiImageEditConfig2.getOnIntentFailure()) != null) {
                onIntentFailure.invoke();
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService
    public final void openPoiImageEditingActivity(Activity activity, PoiImageEditConfig config) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C2433021(config, activity, this, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService
    public final void startPoiRecordActivity(Activity activity, PoiCreation poiCreation) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(poiCreation, "poiCreation");
        Intent intent = new Intent(activity, (Class<?>) PoiRecordActivity.class);
        intent.putExtra("poi_creation", poiCreation);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 10008);
    }

    public static void LJ(int i, Throwable th) {
        boolean z;
        Pair[] pairArr = new Pair[3];
        if (th == null) {
            z = true;
        } else {
            z = false;
        }
        pairArr[0] = TuplesKt.to("update_status", C427220GiL.LIZ(z));
        pairArr[1] = TuplesKt.to("comment_cnt", String.valueOf(i));
        pairArr[2] = TuplesKt.to("cache_strategy", "4");
        C1002310c54.LIZJ("poi_comment_draft_clean_cache", MapsKt__MapsKt.mapOf(pairArr));
    }

    @Override // com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService
    public final void reportCommentPicShow(String str, Map<String, String> params) {
        String str2;
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual(str, C739390Ssg.LIZJ(TabConfig.RECORD_ALBUM.getTagResId()))) {
            str2 = "comment_pic_album_show";
        } else if (!Intrinsics.areEqual(str, C739390Ssg.LIZJ(TabConfig.PHOTO_SHORT.getTagResId()))) {
            return;
        } else {
            str2 = "comment_pic_shoot_show";
        }
        C1002310c54.LIZJ(str2, params);
    }

    public static void LIZ(Keva keva, List list) {
        Object obj;
        Map map;
        if (((ArrayList) list).isEmpty()) {
            return;
        }
        if (PoiContentSetting.LIZ.enableTransferImgKeva()) {
            Set<String> setKeySet = keva.getAll().keySet();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : setKeySet) {
                String str = (String) obj2;
                Intrinsics.checkNotNull(str);
                if (StringsKt__StringsJVMKt.startsWith$default(str, "poi_rate_draft_img_info_", false, 2, null)) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!r6.contains(next)) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                String str2 = (String) it2.next();
                Intrinsics.checkNotNull(str2);
                keva.erase(PoiConstantsKt.genImgInfoKevaKey(str2));
            }
            return;
        }
        String string = keva.getString("poi_draft_image_info_list", "");
        if (C432050Gq8.LIZJ(string)) {
            try {
                List listLIZLLL = C01ZR.LIZLLL(new JSONArray(string));
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = ((ArrayList) listLIZLLL).iterator();
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    if ((next2 instanceof Map) && (map = (Map) next2) != null) {
                        obj = map.get("to_comment_id");
                    } else {
                        obj = null;
                    }
                    if (CollectionsKt___CollectionsKt.contains(list, obj)) {
                        arrayList3.add(next2);
                    }
                }
                keva.storeString("poi_draft_image_info_list", FormatExtensionKtKt.toJSONString(arrayList3));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.con4.se.loc5", "cledir7drinke", "java/lang/Throwable", ProfileManager.VERSION);
                CreativeMonitorExperiment.LIZIZ(4, null, th.toString());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService
    public final ArrayList<Task<String>> getCompressAndGetBase64Tasks(final ArrayList<String> imagePaths, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(imagePaths, "imagePaths");
        final ArrayList<Task<String>> arrayList = new ArrayList<>();
        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.poi.content.service.LocalLifeServiceImpl.getCompressAndGetBase64Tasks.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                IExternalService execute = iExternalService;
                Intrinsics.checkNotNullParameter(execute, "$this$execute");
                ArrayList<String> arrayList2 = imagePaths;
                ArrayList<Task<String>> arrayList3 = arrayList;
                final int i3 = i;
                final int i4 = i2;
                final LocalLifeServiceImpl localLifeServiceImpl = this;
                Iterator<String> it = arrayList2.iterator();
                while (it.hasNext()) {
                    final String next = it.next();
                    final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                    arrayList3.add(taskCompletionSource.getTask());
                    Task.callInBackground(new Callable() { // from class: X.0KNY
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            Object objCreateFailure;
                            String str;
                            String str2 = next;
                            int i5 = i3;
                            int i6 = i4;
                            TaskCompletionSource<String> taskCompletionSource2 = taskCompletionSource;
                            LocalLifeServiceImpl localLifeServiceImpl2 = localLifeServiceImpl;
                            try {
                                if (BdFileSystem.getInputStream(AppContextManager.INSTANCE.getApplicationContext(), Uri.parse(str2)) != null) {
                                    PhotoContext photoContextLIZ = C527120Kf5.LIZ(str2, new C523270KXi() { // from class: X.0KTo
                                        @Override // X.C523270KXi, X.InterfaceC527130Kf6
                                        public final String LIZIZ() {
                                            String str3;
                                            Locale locale = Locale.getDefault();
                                            Object[] objArr = new Object[3];
                                            objArr[0] = this.LIZ;
                                            objArr[1] = String.valueOf(System.currentTimeMillis());
                                            if (this.LIZIZ == Bitmap.CompressFormat.JPEG) {
                                                str3 = ".jpeg";
                                            } else {
                                                str3 = ".png";
                                            }
                                            objArr[2] = str3;
                                            String str4 = String.format(locale, "%s/IMG_GROUP_%s%s", Arrays.copyOf(objArr, 3));
                                            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                                            return str4;
                                        }

                                        @Override // X.C523270KXi, X.InterfaceC527130Kf6
                                        public final String LIZ() {
                                            String str3;
                                            Locale locale = Locale.getDefault();
                                            Object[] objArr = new Object[3];
                                            objArr[0] = this.LIZ;
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append(UUID.randomUUID());
                                            sb.append("_random");
                                            objArr[1] = StringBuilderCache.release(sb);
                                            if (this.LIZIZ == Bitmap.CompressFormat.JPEG) {
                                                str3 = ".jpeg";
                                            } else {
                                                str3 = ".png";
                                            }
                                            objArr[2] = str3;
                                            String str4 = String.format(locale, "%s/IMG_GROUP_%s%s", Arrays.copyOf(objArr, 3));
                                            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                                            return str4;
                                        }
                                    }, i5, i6);
                                    if (photoContextLIZ != null) {
                                        str = photoContextLIZ.mPhotoLocalPath;
                                    } else {
                                        str = null;
                                    }
                                    localLifeServiceImpl2.getClass();
                                    taskCompletionSource2.LIZJ(LocalLifeServiceImpl.LIZIZ(str));
                                    objCreateFailure = Unit.INSTANCE;
                                } else {
                                    objCreateFailure = Boolean.valueOf(taskCompletionSource2.trySetResult(null));
                                }
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.con4.se.LocalLifeServiceImpl$getCompressAndGetBase64Tasks$1$1$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            TaskCompletionSource<String> taskCompletionSource3 = taskCompletionSource;
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                taskCompletionSource3.trySetResult(null);
                                CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                                CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl);
                            }
                            return Result.m1865boximpl(objCreateFailure);
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        });
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService
    public final boolean updateVideoContextImageIndex(BaseShortVideoContext videoContext, int i, int i2) {
        Intrinsics.checkNotNullParameter(videoContext, "videoContext");
        try {
            if (videoContext instanceof VideoPublishEditModel) {
                List<ImageEditBean> imageAlbumItems = ((VideoPublishEditModel) videoContext).getImageAlbumData().getImageAlbumItems();
                if (imageAlbumItems.isEmpty() || i < 0 || i >= imageAlbumItems.size() || i >= imageAlbumItems.size()) {
                    return false;
                }
                Intrinsics.checkNotNull(imageAlbumItems, "null cannot be cast to non-null type kotlin.collections.MutableList<com.ss.android.ugc.aweme.images.ImageEditBean>");
                TypeIntrinsics.asMutableList(imageAlbumItems);
                imageAlbumItems.add(i2, imageAlbumItems.remove(i));
                return true;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.con4.se.loc5", "uvicon5imind", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(Activity activity, VideoPublishEditModel videoPublishEditModel, PoiImageEditConfig poiImageEditConfig) {
        String str;
        boolean z;
        String strJoinToString$default;
        List<String> textList;
        Intent intent = new Intent();
        intent.putExtra("extra_images_chosen_music", C701690RXo.LJ().LIZ);
        if (videoPublishEditModel.getImageAlbumData() == null) {
            activity.setResult(0, intent);
            activity.finish();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = videoPublishEditModel.getImageAlbumData().getImageAlbumItems().iterator();
        while (true) {
            str = "";
            if (!it.hasNext()) {
                break;
            }
            ImageEditBean imageEditBean = (ImageEditBean) it.next();
            C0KNM c0knm = new C0KNM();
            c0knm.LIZIZ = imageEditBean.getOriginalImageInfo().getFilePath();
            c0knm.LIZLLL = Boolean.valueOf(imageEditBean.getHdrInfo().getEnableHDRNet());
            boolean z2 = true;
            if (imageEditBean.getFilterInfo().getFilterId().length() > 0) {
                z = true;
            } else {
                z = false;
            }
            c0knm.LJ = Boolean.valueOf(z);
            imageEditBean.hasCropped();
            if (videoPublishEditModel.getBeautyModel().getUseBeauty() == 0) {
                z2 = false;
            }
            c0knm.LJFF = Boolean.valueOf(z2);
            c0knm.LJII = VideoPublishEditModelExtKt.LJIJJ(videoPublishEditModel);
            ArrayList<ImageStickerItemModel> stickers = imageEditBean.getStickerInfo().getStickers();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(stickers, 10));
            Iterator<ImageStickerItemModel> it2 = stickers.iterator();
            while (it2.hasNext()) {
                ImageStickerItemModel next = it2.next();
                int type = next.getType();
                String filePath = next.getFilePath();
                if (filePath == null) {
                    filePath = "";
                }
                ImageTextStickerParam textParam = next.getTextParam();
                if (textParam != null && (textList = textParam.getTextList()) != null) {
                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(textList, "\n", null, null, 0, null, null, 62, null);
                } else {
                    strJoinToString$default = null;
                }
                arrayList2.add(new C0KNO(type, filePath, strJoinToString$default));
            }
            c0knm.LIZJ = arrayList2;
            c0knm.LJIIIIZZ = Intrinsics.areEqual(poiImageEditConfig.getContentSource(), "shoot");
            arrayList.add(c0knm);
        }
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        VEImagePublishEditPresenter vEImagePublishEditPresenter = new VEImagePublishEditPresenter((LifecycleOwner) activity, false, false, 14);
        String creationId = videoPublishEditModel.getEditContextModel().getCreationId();
        if (creationId != null) {
            str = creationId;
        }
        vEImagePublishEditPresenter.LIZ(videoPublishEditModel, str, new ALambdaS22S0600000_12(this, (LocalLifeServiceImpl) activity, (Activity) videoPublishEditModel, (VideoPublishEditModel) poiImageEditConfig, (PoiImageEditConfig) intent, (Intent) arrayList, (ArrayList<C0KNM>) 9), new ALambdaS580S0200000_2(activity, intent, 9));
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x0293, code lost:
    
        r4 = r1.optJSONArray("poi_draft_image_info");
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0299, code lost:
    
        if (r4 == null) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x029b, code lost:
    
        r3 = r4.length();
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x02a4, code lost:
    
        if (r2 >= r3) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02a6, code lost:
    
        r6 = r4.optJSONObject(r2);
        r1 = new com.ss.android.ugc.aweme.services.external.poi.content.XBridgeBeanPoiGetPresetData();
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x02af, code lost:
    
        r1.setId(r6.optString("id"));
        r1.setImagePath(r6.optString(com.tt.miniapphost.AppbrandHostConstants.Schema_RESERVED_FIELD.PATH));
        r1.setOriginFilePath(r6.optString("original_path"));
        r1.setBase64(r6.optString("base64"));
        r1.setUri(r6.optString("uri"));
        r1.setRawUri(r6.optString("raw_uri"));
        r12 = r6.optJSONArray("custom_stickers_uri");
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x02e7, code lost:
    
        if (r12 != null) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02e9, code lost:
    
        r12 = new org.json.JSONArray();
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x02ee, code lost:
    
        r11 = new java.util.ArrayList();
        r10 = r12.length();
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x02f8, code lost:
    
        if (r9 >= r10) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x02fa, code lost:
    
        r7 = r12.optString(r5);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, "optString(...)");
        r11.add(r7);
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0309, code lost:
    
        r1.setCustomStickersUri(r11);
        r1.setFromShoot(r6.optBoolean("is_from_shoot"));
        r11 = r6.optDouble("latitude");
        r9 = r6.optDouble("longitude");
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0325, code lost:
    
        if (r11 == 0.0d) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x032b, code lost:
    
        if (java.lang.Double.isNaN(r11) != false) goto L314;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x032f, code lost:
    
        if (r9 == 0.0d) goto L315;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0335, code lost:
    
        if (java.lang.Double.isNaN(r9) != false) goto L316;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0337, code lost:
    
        r1.setLatitude(java.lang.Double.valueOf(r11));
        r1.setLongitude(java.lang.Double.valueOf(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0345, code lost:
    
        r19.add(r1);
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x034e, code lost:
    
        r4 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0351, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.p.con4.se.loc5", "gimlibqu", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r0 = com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LIZ;
        com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.logException(r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0366 A[Catch: all -> 0x0443, TryCatch #3 {all -> 0x0443, blocks: (B:144:0x0360, B:146:0x0366, B:147:0x036c, B:149:0x0370, B:152:0x0377, B:153:0x0397, B:155:0x039d, B:158:0x03ae, B:161:0x03b7, B:164:0x03c0, B:167:0x03c9, B:171:0x03e0, B:172:0x03ee, B:174:0x03f4, B:176:0x0403, B:177:0x0407, B:178:0x0416, B:180:0x041c, B:183:0x0428, B:184:0x042c, B:186:0x043d, B:187:0x043f), top: B:270:0x0360 }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0157 A[Catch: all -> 0x0461, TryCatch #2 {all -> 0x0461, blocks: (B:53:0x0151, B:55:0x0157, B:56:0x015d, B:58:0x0161, B:61:0x0168, B:62:0x018d, B:64:0x0193, B:67:0x01a4, B:70:0x01ad, B:73:0x01b6, B:76:0x01bf, B:80:0x01d6, B:81:0x01e4, B:83:0x01ea, B:85:0x01f9, B:86:0x01fd, B:87:0x020c, B:89:0x0212, B:92:0x021e, B:93:0x0222, B:95:0x0233, B:96:0x0235), top: B:268:0x0151 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0161 A[Catch: all -> 0x0461, TryCatch #2 {all -> 0x0461, blocks: (B:53:0x0151, B:55:0x0157, B:56:0x015d, B:58:0x0161, B:61:0x0168, B:62:0x018d, B:64:0x0193, B:67:0x01a4, B:70:0x01ad, B:73:0x01b6, B:76:0x01bf, B:80:0x01d6, B:81:0x01e4, B:83:0x01ea, B:85:0x01f9, B:86:0x01fd, B:87:0x020c, B:89:0x0212, B:92:0x021e, B:93:0x0222, B:95:0x0233, B:96:0x0235), top: B:268:0x0151 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0231  */
    @Override // com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.util.List<com.ss.android.ugc.aweme.services.external.poi.content.XBridgeBeanPoiGetPresetData>, com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext> draftConvertPoiGetPresetDataModel(com.ss.android.ugc.aweme.draft.model.AwemeDraft r43, java.lang.String r44, boolean r45) {
        /*
            Method dump skipped, instructions count: 1672
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.content.service.LocalLifeServiceImpl.draftConvertPoiGetPresetDataModel(com.ss.android.ugc.aweme.draft.model.AwemeDraft, java.lang.String, boolean):kotlin.Pair");
    }

    @Override // com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService
    public final void createNewDraft(Context context, List<String> list, String str, Function1<? super Boolean, Unit> function1) {
        if (context == null || list == null || list.isEmpty() || str == null || str.length() == 0) {
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(list, str, context, function1, this, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService
    public final void updateImageInDraft(String str, String str2, String str3, Function1<? super Boolean, Unit> onUpdate) {
        Intrinsics.checkNotNullParameter(onUpdate, "onUpdate");
        if (str == null || str.length() == 0 || str3 == null || str3.length() == 0) {
            onUpdate.invoke(Boolean.FALSE);
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new C2433031(str2, str3, this, str, onUpdate, null), 3, null);
        }
    }
}
