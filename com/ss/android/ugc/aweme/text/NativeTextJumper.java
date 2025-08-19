package com.ss.android.ugc.aweme.text;

import X.C2268221DjV;
import X.C760480Tlb;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.launcher.InfiniGoNextLauncher;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.UUID;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS100S1200000_18;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class NativeTextJumper {
    public static void LIZIZ(Context context, String resourcePath, C760480Tlb data, CreationData creationData) {
        Activity topActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        TEImageFactory.ImageInfo imageInfo = TEImageFactory.getImageInfo(context.getContentResolver(), resourcePath);
        InfiniComposer infiniComposer = new InfiniComposer();
        infiniComposer.setEnterFrom("native_text");
        Intrinsics.checkNotNull(imageInfo);
        infiniComposer.pack(new ALambdaS100S1200000_18(resourcePath, imageInfo, data, 4));
        infiniComposer.audio(AFLambdaS375S0000000_18.get$arr$(177));
        creationData.setRestoreType(0);
        creationData.getEditorData().setEnterFrom("native_text");
        creationData.getPublishModel().setCoverImagePath(resourcePath);
        if (context instanceof Activity) {
            topActivity = (Activity) context;
        } else {
            topActivity = ActivityStack.getTopActivity();
        }
        if (topActivity != null) {
            C2268221DjV.LIZ().LJJIIJ().LJIILL(topActivity, infiniComposer, creationData, null);
        }
    }

    public static void LIZ(NativeTextJumper nativeTextJumper, Context context, String resourcePath, Bitmap bitmap, ShortVideoContext shortVideoContext, C760480Tlb data) {
        CreationData creationData;
        Activity topActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
        Intrinsics.checkNotNullParameter(data, "data");
        TEImageFactory.ImageInfo imageInfo = TEImageFactory.getImageInfo(context.getContentResolver(), resourcePath);
        InfiniComposer infiniComposer = new InfiniComposer();
        infiniComposer.setEnterFrom("native_text");
        try {
            Result.m1866constructorimpl(infiniComposer.audio(new ALambdaS893S0100000_9(shortVideoContext, 694)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tex.NativeTextJumper", "fillAudio", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        Intrinsics.checkNotNull(imageInfo);
        infiniComposer.pack(new ALambdaS100S1200000_18(resourcePath, imageInfo, data, 4));
        InfiniComposer.Companion.setFirstFrameUltraBitmap("native_text", bitmap);
        if (shortVideoContext != null) {
            creationData = new InfiniGoNextLauncher(shortVideoContext).LIZ(infiniComposer, null, "native_text", false);
        } else {
            creationData = new CreationData();
            creationData.setRestoreType(0);
            EditContextModel editContextModel = creationData.getEditContextModel();
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            editContextModel.setCreationId(string);
            creationData.getEditorData().setEnterFrom("native_text");
            creationData.getPublishModel().setCoverImagePath(resourcePath);
            creationData.getEditReportModel().setEnterMethod("");
            creationData.getEditReportModel().setShootWay(null);
            creationData.setPOIModel(null);
            EditReportModel editReportModel = creationData.getEditReportModel();
            if (editReportModel != null && editReportModel.getPublishNoLanding()) {
                Creation creation = creationData.getCreation();
                if (creation == null) {
                    creation = CreationDslKt.creation(AFLambdaS375S0000000_18.get$arr$(176));
                    creationData.setCreation(creation);
                }
                creation.setPublish(CreationDslKt.publish(new ALambdaS896S0100000_12(shortVideoContext, 975)));
                creationData.getEditReportModel().setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
            }
        }
        if (context instanceof Activity) {
            topActivity = (Activity) context;
        } else {
            topActivity = ActivityStack.getTopActivity();
        }
        if (topActivity != null) {
            C2268221DjV.LIZ().LJJIIJ().LJIILL(topActivity, infiniComposer, creationData, null);
        }
    }
}
