package com.ss.android.ugc.aweme.servicimpl;

import X.C0S6X;
import X.C0S8B;
import X.C0TEP;
import X.C1G59;
import X.C530450KkS;
import X.C533750Kpm;
import X.C701330RWe;
import X.C739390Ssg;
import X.C749400TLb;
import X.C755690Tds;
import X.C755790Te2;
import X.InterfaceC679930Qey;
import Y.ACallableS109S0200000_12;
import Y.ACallableS50S0300000_12;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.servicimpl.IMStoryServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.mob.PublishMob;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.story.shootvideo.send.IMStoryPublisher;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS425S0000000_12;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class IMStoryServiceImpl implements C0S6X {
    public static InterfaceC679930Qey LIZ;

    @Override // X.C0S6X
    public final void LIZIZ(Activity activity) {
        if (activity != null) {
            TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0KfK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        InterfaceC679930Qey interfaceC679930Qey = IMStoryServiceImpl.LIZ;
                        if (interfaceC679930Qey != null) {
                            interfaceC679930Qey.dismiss();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.IMStoryServiceImpl$dismissIMStorySendProgressDialog$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        C1G59.LJI(C530450KkS.LIZIZ, "IMStoryServiceImpl sendMsg dismiss dialog error " + e);
                    }
                    IMStoryServiceImpl.LIZ = null;
                }
            });
        }
    }

    @Override // X.C0S6X
    public final void LJ(FragmentActivity activity, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.setResult(7, intent);
        activity.finish();
    }

    @Override // X.C0S6X
    public final void LIZ(Context context, CreationData creationData) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (LIZ == null) {
            if (C701330RWe.LJJIJ(creationData.getEditReportModel().getShootWay())) {
                strLIZJ = C739390Ssg.LIZJ(R.string.__res_0x7f116cb7);
            } else {
                strLIZJ = C739390Ssg.LIZJ(R.string.__res_0x7f114439);
            }
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ.LIZJ = strLIZJ;
            InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(context, 1302, creativeStyleProgressBuilder);
            interfaceC679930QeyLIZ.show();
            LIZ = interfaceC679930QeyLIZ;
        }
    }

    @Override // X.C0S6X
    public final void LIZLLL(Context context, VideoPublishEditModel mModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        PublishMob.LJJIJ(context, new C0TEP(mModel, null).LIZ(), mModel.getEditReportModel().getEnterFrom(), false, new ALambdaS900S0100000_16(mModel, 362));
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0Te4] */
    @Override // X.C0S6X
    public final void LJII(final Activity activity, VideoPublishEditModel mModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        PublishModel publishModel = mModel.getPublishModel();
        UploadSaveModel uploadSaveModelLIZ = C749400TLb.LIZ(mModel.getPublishModel().getSaveModel(), 4, false);
        if (uploadSaveModelLIZ != null) {
            uploadSaveModelLIZ.setWaterMark(false);
            if (C701330RWe.LJJIJ(mModel.getEditReportModel().getShootWay())) {
                uploadSaveModelLIZ.setSaveLocal(false);
            }
        } else {
            uploadSaveModelLIZ = null;
        }
        publishModel.setSaveModel(uploadSaveModelLIZ);
        final IMStoryPublisher iMStoryPublisher = new IMStoryPublisher(activity, mModel);
        final ?? r2 = new Runnable() { // from class: X.0Te4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ(activity);
            }
        };
        final C755690Tds c755690TdsLIZ = new C533750Kpm(iMStoryPublisher.LIZIZ.getEditContextModel().getVideoType()).LIZ(iMStoryPublisher.LIZIZ);
        List<C755690Tds<SynthetiseResult>> list = IMStoryPublisher.LJ;
        Intrinsics.checkNotNull(c755690TdsLIZ);
        ((ArrayList) list).add(c755690TdsLIZ);
        Futures.LIZ(c755690TdsLIZ, new FutureCallback<SynthetiseResult>() { // from class: X.0Tdy
            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onFailure(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                Task.call(new ACallableS50S0300000_12(r2, iMStoryPublisher, t2, 8), Task.UI_THREAD_EXECUTOR);
                ((ArrayList) IMStoryPublisher.LJ).remove(c755690TdsLIZ);
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onSuccess(SynthetiseResult synthetiseResult) {
                Object obj;
                Map<String, Object> map = iMStoryPublisher.LIZIZ.mutiData;
                Object obj2 = null;
                if (map != null) {
                    obj = map.get("from_long_press_panel");
                } else {
                    obj = null;
                }
                if (obj instanceof Boolean) {
                    obj2 = obj;
                }
                if (Intrinsics.areEqual(obj2, Boolean.TRUE)) {
                    C559490LqC.LIZIZ(30L);
                }
                ((ArrayList) IMStoryPublisher.LJ).remove(c755690TdsLIZ);
                String outputFile = iMStoryPublisher.LIZIZ.getOutputFile();
                Intrinsics.checkNotNullExpressionValue(outputFile, "getOutputFile(...)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("{\"video_path\":\"");
                sb.append(outputFile);
                sb.append("\"}");
                EventBusWrapper.post(new C755920TeF(StringBuilderCache.release(sb)));
                Task.call(new ACallableS109S0200000_12(r2, iMStoryPublisher, 24), Task.UI_THREAD_EXECUTOR);
            }
        });
    }

    @Override // X.C0S6X
    public final void LJIIIIZZ(Activity activity, VideoPublishEditModel mModel, C0S8B c0s8b) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        LJFF(activity, AFLambdaS425S0000000_12.get$arr$(38), mModel, c0s8b);
    }

    @Override // X.C0S6X
    public final void LJI(Context context, VideoPublishEditModel mModel, boolean z) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        if (LIZ == null && context != null) {
            if (!z && !C701330RWe.LJJIJ(mModel.getEditReportModel().getShootWay())) {
                strLIZJ = C739390Ssg.LIZJ(R.string.__res_0x7f114439);
            } else {
                strLIZJ = C739390Ssg.LIZJ(R.string.__res_0x7f116cb7);
            }
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ.LIZJ = strLIZJ;
            InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(context, 1302, creativeStyleProgressBuilder);
            interfaceC679930QeyLIZ.show();
            LIZ = interfaceC679930QeyLIZ;
        }
    }

    @Override // X.C0S6X
    public final void LIZJ(FragmentActivity activity, Intent intent, String str, IImPublishShareService.IPublishShareCallBack iPublishShareCallBack) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        IMProxy.get().getShootPublishShare().showSharePanelWhenPublish(activity, intent, str, null, iPublishShareCallBack);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0Te5, java.lang.Runnable] */
    @Override // X.C0S6X
    public final void LJFF(final Activity activity, Function2<? super Integer, ? super ImageEditBean, Boolean> imageFilter, VideoPublishEditModel mModel, IImPublishShareService.IPublishShareCallBack<Boolean> iPublishShareCallBack) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(imageFilter, "imageFilter");
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        C1G59.LJIILIIL(C530450KkS.LIZIZ, "IMStoryServiceImpl >>> startSend");
        PublishModel publishModel = mModel.getPublishModel();
        UploadSaveModel uploadSaveModelLIZ = C749400TLb.LIZ(mModel.getPublishModel().getSaveModel(), 4, false);
        if (uploadSaveModelLIZ != null) {
            uploadSaveModelLIZ.setWaterMark(false);
            if (C701330RWe.LJJIJ(mModel.getEditReportModel().getShootWay())) {
                uploadSaveModelLIZ.setSaveLocal(false);
            }
        } else {
            uploadSaveModelLIZ = null;
        }
        publishModel.setSaveModel(uploadSaveModelLIZ);
        if (mModel.isEditPageIMShare()) {
            IMStoryPublisher iMStoryPublisher = new IMStoryPublisher(activity, mModel);
            ?? r3 = new Runnable() { // from class: X.0Te5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ(activity);
                }
            };
            iMStoryPublisher.LIZLLL = true;
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) IMStoryPublisher.LJFF;
            copyOnWriteArrayList.add(new C755790Te2(iMStoryPublisher, r3, iPublishShareCallBack));
            if (copyOnWriteArrayList.size() == 1) {
                iMStoryPublisher.LJIIJJI(imageFilter, r3, iPublishShareCallBack);
                return;
            }
            return;
        }
        new IMStoryPublisher(activity, mModel).LJIIJJI(imageFilter, new Runnable() { // from class: X.0Te6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ(activity);
            }
        }, iPublishShareCallBack);
    }
}
