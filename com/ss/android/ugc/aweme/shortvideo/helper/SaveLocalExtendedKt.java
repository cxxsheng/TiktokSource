package com.ss.android.ugc.aweme.shortvideo.helper;

import X.C05CX;
import X.C0SA7;
import X.C2268221DjV;
import X.C416000GCt;
import X.C750130TNw;
import X.InterfaceC730080Sdf;
import android.app.Activity;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.services.external.draft.FunExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.helper.SaveLocalExtendedKt;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.dialog.SaveSettingsDialogKt;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creative.SaveLocalModel;
import java.util.List;
import java.util.UUID;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS13S0400100_17;
import kotlin.jvm.internal.ALambdaS1S1001100_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes10.dex */
public final class SaveLocalExtendedKt {
    public static final RotateAnimation LIZ() {
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        rotateAnimation.setDuration(666L);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setRepeatMode(1);
        return rotateAnimation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Object] */
    public static final AwemeDraft LIZIZ(VideoPublishEditModel videoPublishEditModel) throws Throwable {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        InterfaceC730080Sdf interfaceC730080SdfLJJIJL = C2268221DjV.LIZ().LJJIJL();
        AwemeDraft awemeDraftLIZLLL = C750130TNw.LIZLLL(videoPublishEditModel);
        String json = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), awemeDraftLIZLLL);
        String strLJJIII = awemeDraftLIZLLL.LJJIII();
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getCreationId(...)");
        String strLIZIZ = interfaceC730080SdfLJJIJL.LIZIZ(strLJJIII, null);
        Intrinsics.checkNotNull(json);
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(json, strLJJIII, string, false, 4, (Object) null);
        FileUtils.LJ(strLIZIZ, interfaceC730080SdfLJJIJL.LIZIZ(string, null));
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? FromJson = GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), strReplace$default, (Class<??>) AwemeDraft.class);
        AwemeDraft awemeDraft = (AwemeDraft) FromJson;
        awemeDraft.LJIIIIZZ(string);
        objectRef.element = FromJson;
        awemeDraft.LLLLLLZ(52);
        AwemeDraft awemeDraft2 = (AwemeDraft) objectRef.element;
        DraftSaveFrom draftSaveFrom = DraftSaveFrom.SAVE_LOCAL;
        awemeDraft2.LLLII(draftSaveFrom.getUniqueCode());
        if (C416000GCt.LIZ()) {
            Result result = (Result) FunExtKt.syncGet(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new SaveLocalExtendedKt$createTempDraft$1(objectRef, null));
            if (result != null) {
                Result.m1872isFailureimpl(result.m1875unboximpl());
            }
            return (AwemeDraft) objectRef.element;
        }
        C2268221DjV.LIZ().LJJIIZ();
        DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
        T element = objectRef.element;
        Intrinsics.checkNotNullExpressionValue(element, "element");
        draftServiceOld.LJJ(draftSaveFrom, (AwemeDraft) element, false, DraftVisibility.INVISIBLE);
        return (AwemeDraft) objectRef.element;
    }

    public static final void LJFF(VideoPublishEditModel videoPublishEditModel, VideoPublishEditModel videoPublishEditModel2) {
        videoPublishEditModel.setSaveLocalModel(videoPublishEditModel2.getSaveLocalModel());
        videoPublishEditModel.hasOriginModelEditWhenSaveLocal = videoPublishEditModel2.hasOriginModelEditWhenSaveLocal;
        videoPublishEditModel.isCommonVideo = videoPublishEditModel2.isCommonVideo;
        videoPublishEditModel.setFromDraft(videoPublishEditModel2.fromDraft());
        videoPublishEditModel.setQuickSaveType(videoPublishEditModel2.getQuickSaveType());
    }

    public static final void LJ(final int i, final long j, final Activity activity, final VideoPublishEditModel editModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0S8U
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                boolean z;
                VideoPublishEditModel videoPublishEditModel = editModel;
                Activity activity2 = activity;
                int i2 = i;
                long j2 = j;
                C0GHI c0ghi = C0GHI.LIZIZ;
                C1G59.LJIILIIL(c0ghi, "start saveToLocalUseTask");
                EditContextModel editContextModel = videoPublishEditModel.getEditContextModel();
                Intrinsics.checkNotNull(editContextModel);
                String creationId = editContextModel.getCreationId();
                SaveLocalModel saveLocalModel = videoPublishEditModel.getSaveLocalModel();
                if (saveLocalModel != null && !saveLocalModel.getNeedMockSuccess()) {
                    z = true;
                } else {
                    z = false;
                }
                AwemeDraft awemeDraftLIZIZ = SaveLocalExtendedKt.LIZIZ(videoPublishEditModel);
                if (awemeDraftLIZIZ == null) {
                    C1G59.LJIILIIL(c0ghi, "copy draft failed");
                    int quickSaveType = videoPublishEditModel.getQuickSaveType();
                    if (creationId == null) {
                        creationId = "";
                    }
                    ThreadExtensionKt.LIZLLL(0L, AFLambdaS309S0000000_12.get$arr$(424));
                    if (z) {
                        EventBusWrapper.post(new C709130Rky(quickSaveType, j2, creationId, true));
                        return;
                    }
                    return;
                }
                awemeDraftLIZIZ.LJIIJ(System.currentTimeMillis());
                ALambdaS1S1001100_13 aLambdaS1S1001100_13 = null;
                VideoPublishEditModel videoPublishEditModelLIZJ = C750130TNw.LIZJ(awemeDraftLIZIZ, null);
                Intrinsics.checkNotNull(videoPublishEditModelLIZJ);
                SaveLocalExtendedKt.LJFF(videoPublishEditModelLIZJ, videoPublishEditModel);
                int quickSaveType2 = videoPublishEditModelLIZJ.getQuickSaveType();
                if (z) {
                    aLambdaS1S1001100_13 = new ALambdaS1S1001100_13(creationId, j2, quickSaveType2, 1);
                }
                AVServiceImpl.LIZIZ().saveLocalService().LIZ(activity2, i2, creationId, videoPublishEditModelLIZJ, new C526620KeH(awemeDraftLIZIZ, aLambdaS1S1001100_13));
            }
        });
    }

    public static final void LIZJ(VideoPublishEditModel editModel, FragmentActivity activity, long j, List positions, Function0 loadingAction) {
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        Intrinsics.checkNotNullParameter(positions, "positions");
        Intrinsics.checkNotNullParameter(loadingAction, "loadingAction");
        C0SA7 c0sa7 = new C0SA7("multi_photo", 68, editModel, null, 24);
        SaveLocalModel saveLocalModel = editModel.getSaveLocalModel();
        if (positions.size() == 1) {
            str = "image_collection_current_image";
        } else {
            str = "image_collection";
        }
        saveLocalModel.setSaveLocalCreationType(str);
        editModel.getSaveLocalModel().setNeedMockSuccess(true);
        SaveSettingsDialogKt.LIZ(activity, c0sa7, new ALambdaS13S0400100_17(editModel, (VideoPublishEditModel) activity, (Activity) j, (long) positions, (List<Integer>) loadingAction, (Function0<C05CX>) 0));
    }

    public static final void LIZLLL(VideoPublishEditModel editModel, FragmentActivity activity, long j, Function0 loadingAction, Function3 onSaveInfo) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        Intrinsics.checkNotNullParameter(loadingAction, "loadingAction");
        Intrinsics.checkNotNullParameter(onSaveInfo, "onSaveInfo");
        C0SA7 c0sa7 = new C0SA7("slideshow", 68, editModel, null, 24);
        editModel.getSaveLocalModel().setSaveLocalCreationType("image_collection_video");
        editModel.getSaveLocalModel().setNeedMockSuccess(!ABManager.getInstance().getBooleanValue(true, "save_local_time_consuming_content_dont_mock_success", 31744, false));
        SaveSettingsDialogKt.LIZ(activity, c0sa7, new ALambdaS13S0400100_17(editModel, (VideoPublishEditModel) activity, (FragmentActivity) j, (long) loadingAction, (Function0<C05CX>) onSaveInfo, (Function3<? super Boolean, ? super Boolean, ? super Function0<Unit>, Unit>) 1));
    }
}
