package com.ss.android.ugc.aweme.poi.content.manager;

import X.C0LLN;
import X.C1GAI;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C2382801I9j;
import X.C416000GCt;
import X.C542160L7z;
import X.C706770RhA;
import X.C748360THb;
import X.C756580TfJ;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.content.settings.PoiContentSetting;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.poi.content.manager.PoiCommentDraftManager;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.edit.ImageAlbumCompat;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Images;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.ugc.aweme.images.ImageAlbum;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes10.dex */
public final class PoiCommentDraftManager {
    public static Pair<Integer, Integer> LIZ;

    public static Pair LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Pair<Integer, Integer> pair = LIZ;
        if (pair == null) {
            int iLJFF = C706770RhA.LJFF(context);
            AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
            if (iLJFF != aVScreenAdaptPresenter.LJIIIIZZ()) {
                aVScreenAdaptPresenter.LJFF(iLJFF);
            }
            C2317371Fga.LJIILJJIL.LIZ();
            int i = C2382801I9j.LIZ;
            C2317371Fga.LJIILJJIL.LIZ();
            Pair<Integer, Integer> pairLJ = C0LLN.LJ(i, C2382801I9j.LIZIZ);
            LIZ = pairLJ;
            return pairLJ;
        }
        return pair;
    }

    public static AwemeDraft LIZJ(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        C2317371Fga.LJIIL.getClass();
        C748360THb c748360THb = new C748360THb();
        boolean z = true;
        if (videoPublishEditModel.isPrivate() != 1) {
            z = false;
        }
        c748360THb.LIZ(Boolean.valueOf(z));
        AwemeDraft awemeDraftLJIIL = C2268221DjV.LIZ().LJIIZILJ().LJIIL(videoPublishEditModel, "VideoPublishFragment", "poi_comment");
        awemeDraftLJIIL.LJIIJ(System.currentTimeMillis());
        if (videoPublishEditModel.needPoiData && TextUtils.isEmpty(videoPublishEditModel.poiData)) {
            awemeDraftLJIIL.LLLLZ(C1GAI.LIZLLL(9));
        }
        return awemeDraftLJIIL;
    }

    public static List LIZ(List draftList, List originImageList) {
        String str;
        Intrinsics.checkNotNullParameter(draftList, "draftList");
        Intrinsics.checkNotNullParameter(originImageList, "originImageList");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : draftList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str2 = (String) obj;
            if (i >= 0 && i < originImageList.size()) {
                str = (String) originImageList.get(i);
            } else {
                str = "";
            }
            arrayList.add(new C542160L7z(str2, str, CollectionsKt__CollectionsKt.emptyList(), null, null));
            i = i2;
        }
        return arrayList;
    }

    public static void LJ(VideoPublishEditModel videoPublishEditModel, Function1 function1) {
        if (!C416000GCt.LIZ()) {
            AwemeDraft awemeDraftLIZJ = LIZJ(videoPublishEditModel);
            awemeDraftLIZJ.LLLLLLZ(54);
            C2268221DjV.LIZ().LJJIIZ();
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new PoiCommentDraftManager$saveDraft$2(function1, DraftServiceOld.LIZ.LJJ(DraftSaveFrom.POI_COMMENT, awemeDraftLIZJ, false, DraftVisibility.INVISIBLE), null), 3, null);
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new PoiCommentDraftManager$saveDraft$1(videoPublishEditModel, function1, null), 2, null);
    }

    public static Object LIZIZ(String str, List list, Continuation continuation) {
        boolean z;
        int length;
        String absolutePath;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Result.m1866constructorimpl(arrayList);
            safeContinuation.resumeWith(arrayList);
        } else {
            DraftPathService draftPathServiceLJ = C2268221DjV.LIZ().LJLL().LJ(str);
            File[] fileArrListFiles = draftPathServiceLJ.LIZLLL(DraftResourceType.MULTI_IMAGE).listFiles();
            if (fileArrListFiles != null) {
                length = fileArrListFiles.length;
            } else {
                length = 0;
            }
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                final String str2 = (String) obj;
                String str3 = (i + length) + '.' + FileAdapterUtils.LJIILIIL(str2, false);
                try {
                    new File(str2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.con4.man.poi182", "coporiimfil3tdr", "java/lang/Exception", ProfileManager.VERSION);
                    CreativeMonitorExperiment.LJII("POI_COMMENT_EXCEPTION", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.poi.content.manager.PoiCommentDraftManager$copyOriginImageFilesToDraft$2$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                            EventMapBuilder creativeMobEvent = eventMapBuilder;
                            Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                            creativeMobEvent.appendParam("type", "comment_path_too_long");
                            creativeMobEvent.appendParam("message", str2);
                            creativeMobEvent.builder();
                            return Unit.INSTANCE;
                        }
                    });
                }
                File fileLIZJ = draftPathServiceLJ.LIZJ(str2, str3, DraftResourceType.MULTI_IMAGE);
                if (fileLIZJ == null || (absolutePath = fileLIZJ.getAbsolutePath()) == null) {
                    absolutePath = "";
                }
                arrayList.add(absolutePath);
                i = i2;
            }
            Result.m1866constructorimpl(arrayList);
            safeContinuation.resumeWith(arrayList);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public static void LJFF(Context context, final VideoPublishEditModel videoPublishEditModel, List list, final Function1 saveDone) {
        String enterFrom;
        String creationId;
        ImageAlbumCompat imageAlbumCompat;
        List<String> draftImageList;
        Images images;
        List<String> draftImageList2;
        List list2 = list;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        Intrinsics.checkNotNullParameter(saveDone, "saveDone");
        PoiContentSetting.LIZ.getClass();
        if (!PoiContentSetting.LIZJ()) {
            saveDone.invoke(Boolean.FALSE);
            return;
        }
        EditReportModel editReportModel = videoPublishEditModel.getEditReportModel();
        ImageAlbum imageAlbum = null;
        if (editReportModel != null) {
            enterFrom = editReportModel.getEnterFrom();
        } else {
            enterFrom = null;
        }
        if (!Intrinsics.areEqual(enterFrom, "comment_shoot_page_upload") && !Intrinsics.areEqual(enterFrom, "comment_shoot_page") && !Intrinsics.areEqual(enterFrom, "comment_album_panel") && !Intrinsics.areEqual(enterFrom, "comment_album_page")) {
            C2268221DjV.LIZ().LJJIIZ();
            DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
            C756580TfJ.LIZ.execute(new Runnable() { // from class: X.0Gk3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PoiCommentDraftManager.LJ(videoPublishEditModel, saveDone);
                }
            });
            return;
        }
        EditContextModel editContextModel = videoPublishEditModel.getEditContextModel();
        if (editContextModel != null && (creationId = editContextModel.getCreationId()) != null && creationId.length() != 0) {
            Creation creation = videoPublishEditModel.getCreation();
            if (creation != null) {
                VideoComposer oldEditor = creation.getOldEditor();
                if (oldEditor != null && (images = oldEditor.getImages()) != null && (draftImageList2 = images.getDraftImageList()) != null) {
                    list2 = draftImageList2;
                } else {
                    EditComposerCompat editor = creation.getEditor();
                    if (editor != null) {
                        imageAlbum = editor.getImageAlbum();
                    }
                    if (imageAlbum instanceof ImageAlbumCompat) {
                        list2 = draftImageList;
                    }
                }
            } else if ((imageAlbum instanceof ImageAlbumCompat) && (imageAlbumCompat = (ImageAlbumCompat) imageAlbum) != null && (draftImageList = imageAlbumCompat.getDraftImageList()) != null) {
                list2 = draftImageList;
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new PoiCommentDraftManager$mergePoiDraft$1(list2, creationId, context, videoPublishEditModel, saveDone, null), 3, null);
            return;
        }
        saveDone.invoke(Boolean.FALSE);
    }
}
