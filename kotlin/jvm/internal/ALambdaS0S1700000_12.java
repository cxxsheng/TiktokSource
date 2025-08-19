package kotlin.jvm.internal;

import X.C0LD6;
import X.C0LEE;
import X.C0LFF;
import X.C1776250wDM;
import X.C1G59;
import X.C542480L9f;
import X.InterfaceC544500LGz;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.openplatform.share.handler.InfiniShareHelperKt;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.BizData;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Canvas;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.social.VideoComposerServiceImpl;
import com.ss.android.ugc.aweme.social.VideoComposerServiceImpl$mobStreamDownloadMonitor$1;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.VEFileDownloadListenerWrapper;
import com.ss.ugc.aweme.creation.publish.Anchor;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes5.dex */
public class ALambdaS0S1700000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1700000_12 aLambdaS0S1700000_12, Object obj) {
        Canvas canvas;
        VideoComposer it = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Disposable disposable = ((ShareDataWrapService) aLambdaS0S1700000_12.l6).LIZIZ.LJJLIIIJ;
        if (disposable != null && disposable.isDisposed()) {
            ALog.i("OpenPlatform_SHARE_ShareToDailyHandler", "canceled");
        } else {
            if (((ShareDataWrapService) aLambdaS0S1700000_12.l6).LIZIZ.LJJJJLI != 0 && (canvas = it.getCanvas()) != null) {
                canvas.background(new ALambdaS896S0100000_12((ShareDataWrapService) aLambdaS0S1700000_12.l6, 663));
            }
            InfiniShareHelperKt.LJIIIIZZ(it, ((ShareDataWrapService) aLambdaS0S1700000_12.l6).LIZIZ.LJJJJIZL);
            ((C0LD6) aLambdaS0S1700000_12.l7).LJIIIZ(30, it, (ShareDataWrapService) aLambdaS0S1700000_12.l6);
            BizData bizData = it.getBizData();
            if (bizData != null) {
                bizData.setCategoryDA(29);
            }
            IVideoComposerService iVideoComposerServiceVideoComposerService = ((ShareDataWrapService) aLambdaS0S1700000_12.l6).LIZ.videoComposerService();
            ((BaseShareContext) aLambdaS0S1700000_12.l5).setEnterIntoType(BaseShareContext.EnterIntoType.ENTER_INTO_EDIT);
            InterfaceC544500LGz interfaceC544500LGz = (InterfaceC544500LGz) aLambdaS0S1700000_12.l4;
            if (interfaceC544500LGz != null) {
                interfaceC544500LGz.LIZJ((ShareDataWrapService) aLambdaS0S1700000_12.l6);
            }
            iVideoComposerServiceVideoComposerService.preview((FragmentActivity) aLambdaS0S1700000_12.l1, it, new ALambdaS44S1300000_12((BaseShareContext) aLambdaS0S1700000_12.l5, aLambdaS0S1700000_12.s0, (ShareDataWrapService) aLambdaS0S1700000_12.l6, (ShareImageToStoryModel) aLambdaS0S1700000_12.l2, 12), new ALambdaS485S0200000_12((Function1) aLambdaS0S1700000_12.l3, (Function1<? super C0LFF, Unit>) aLambdaS0S1700000_12.l6, (ShareDataWrapService) 223));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1700000_12 aLambdaS0S1700000_12, Object obj) {
        Canvas canvas;
        VideoComposer it = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Disposable disposable = ((ShareDataWrapService) aLambdaS0S1700000_12.l6).LIZIZ.LJJLIIIJ;
        if (disposable != null && disposable.isDisposed()) {
            ALog.i("OpenPlatform_SHARE_ShareToDailyHandler", "canceled");
        } else {
            if (((ShareDataWrapService) aLambdaS0S1700000_12.l6).LIZIZ.LJJJJLI != 0 && (canvas = it.getCanvas()) != null) {
                canvas.background(new ALambdaS896S0100000_12((ShareDataWrapService) aLambdaS0S1700000_12.l6, 664));
            }
            ((C0LD6) aLambdaS0S1700000_12.l7).LJIIIZ(30, it, (ShareDataWrapService) aLambdaS0S1700000_12.l6);
            InfiniShareHelperKt.LJIIIIZZ(it, ((ShareDataWrapService) aLambdaS0S1700000_12.l6).LIZIZ.LJJJJIZL);
            BizData bizData = it.getBizData();
            if (bizData != null) {
                bizData.setCategoryDA(29);
            }
            IVideoComposerService iVideoComposerServiceVideoComposerService = ((ShareDataWrapService) aLambdaS0S1700000_12.l6).LIZ.videoComposerService();
            ((BaseShareContext) aLambdaS0S1700000_12.l4).setEnterIntoType(BaseShareContext.EnterIntoType.ENTER_INTO_EDIT);
            InterfaceC544500LGz interfaceC544500LGz = (InterfaceC544500LGz) aLambdaS0S1700000_12.l3;
            if (interfaceC544500LGz != null) {
                interfaceC544500LGz.LIZJ((ShareDataWrapService) aLambdaS0S1700000_12.l6);
            }
            iVideoComposerServiceVideoComposerService.preview((FragmentActivity) aLambdaS0S1700000_12.l1, it, new ALambdaS44S1300000_12((ShareVideoToStoryModel) aLambdaS0S1700000_12.l5, (BaseShareContext) aLambdaS0S1700000_12.l4, (ShareDataWrapService) aLambdaS0S1700000_12.l6, aLambdaS0S1700000_12.s0, 13), new ALambdaS485S0200000_12((Function1) aLambdaS0S1700000_12.l2, (Function1<? super C0LFF, Unit>) aLambdaS0S1700000_12.l6, (ShareDataWrapService) 224));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S1700000_12 aLambdaS0S1700000_12, Object obj) throws JSONException {
        Aweme awemeLJIIJ;
        ShareVideoToStoryModel shareVideoToStoryModel = (ShareVideoToStoryModel) obj;
        Intrinsics.checkNotNullParameter(shareVideoToStoryModel, "shareVideoToStoryModel");
        BaseShareContext baseShareContext = (BaseShareContext) aLambdaS0S1700000_12.l5;
        ShareDataWrapService shareDataWrapService = (ShareDataWrapService) aLambdaS0S1700000_12.l6;
        C0LD6 c0ld6 = (C0LD6) aLambdaS0S1700000_12.l7;
        shareVideoToStoryModel.setShareFromType("15");
        shareVideoToStoryModel.setShootEnterFrom("open_platform_share_daily");
        String str = baseShareContext.mClientKey;
        if (str == null) {
            str = "open_platform_outside";
        }
        shareVideoToStoryModel.setEnterFrom(str);
        shareVideoToStoryModel.setUseGradientBackground(Boolean.TRUE);
        String str2 = shareDataWrapService.LIZIZ.LJJJJL;
        if (str2 != null && str2.length() > 0) {
            shareVideoToStoryModel.setBackgroundImageUrlList(CollectionsKt__CollectionsKt.mutableListOf(str2));
        }
        C0LFF c0lff = shareDataWrapService.LIZIZ;
        c0ld6.getClass();
        shareVideoToStoryModel.setHashTagStickerConfigs(C0LD6.LJIJJLI(c0lff));
        com.ss.ugc.aweme.canvas.Canvas canvas = new com.ss.ugc.aweme.canvas.Canvas(new ArrayList(), null, null, null, 0.0f, null, null, null, null, null, "", null, null, new ArrayList(), null, null);
        canvas.setMinScale(Float.valueOf(C0LEE.LJIIJ().getMinScale()));
        canvas.setMaxScale(Float.valueOf(C0LEE.LJIIJ().getMaxScale()));
        shareVideoToStoryModel.setCanvas(canvas);
        Anchor anchorLJIL = C0LD6.LJIL(shareDataWrapService);
        if (anchorLJIL != null) {
            shareVideoToStoryModel.setAnchor(anchorLJIL);
        }
        C0LFF c0lff2 = ((ShareDataWrapService) aLambdaS0S1700000_12.l6).LIZIZ;
        if ((c0lff2.LJFF & 255) != 5 || (awemeLJIIJ = c0lff2.LJJJLIIL) == null) {
            awemeLJIIJ = ToolsExternalBusinessServiceImpl.LJJJJZI().LJIIJ(shareVideoToStoryModel);
        }
        IToolsExternalBusinessService iToolsExternalBusinessServiceLJJJJZI = ToolsExternalBusinessServiceImpl.LJJJJZI();
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS0S1700000_12.l1;
        final ShareDataWrapService shareDataWrapService2 = (ShareDataWrapService) aLambdaS0S1700000_12.l6;
        final Function1 function1 = (Function1) aLambdaS0S1700000_12.l2;
        iToolsExternalBusinessServiceLJJJJZI.LJJJJL(fragmentActivity, null, awemeLJIIJ, new VideoShareToDailyListener() { // from class: X.0LD5
            @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
            public final boolean onAllReady() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
            public final void onProgress(int i) {
            }

            @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
            public final void onStart() {
            }

            @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
            public final void onAnyFail() {
                C0LFF c0lff3 = shareDataWrapService2.LIZIZ;
                c0lff3.LJJIL = 20023;
                function1.invoke(c0lff3);
            }

            @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
            public final void onBeforeCompose(Object obj2) {
                VideoShareToDailyListener.DefaultImpls.onBeforeCompose(this, obj2);
            }
        }, shareVideoToStoryModel, shareVideoToStoryModel.getEnterFrom(), new ALambdaS0S1700000_12((ShareDataWrapService) aLambdaS0S1700000_12.l6, (ShareDataWrapService) aLambdaS0S1700000_12.l7, (C0LD6) aLambdaS0S1700000_12.l5, (BaseShareContext) aLambdaS0S1700000_12.l4, (InterfaceC544500LGz) aLambdaS0S1700000_12.l1, (FragmentActivity) shareVideoToStoryModel, (ShareVideoToStoryModel) aLambdaS0S1700000_12.s0, (String) aLambdaS0S1700000_12.l3, (Function1<? super C0LFF, Unit>) 1), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S1700000_12 aLambdaS0S1700000_12, Object obj) {
        Integer num = (Integer) obj;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasOnOpenResult : ");
        sb.append(num);
        C1G59.LJIILJJIL(c1776250wDM, "doCloudCompilerAndSilentPublish", StringBuilderCache.release(sb));
        if (num != null) {
            if (num.intValue() == 2) {
                Function2 function2 = (Function2) aLambdaS0S1700000_12.l5;
                if (function2 != null) {
                    function2.invoke("-1111", "-1111");
                }
                VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper = (VEFileDownloadListenerWrapper) aLambdaS0S1700000_12.l2;
                Intrinsics.checkNotNull(vEFileDownloadListenerWrapper);
                MutableLiveData<Integer> mutableLiveData = vEFileDownloadListenerWrapper.LJFF;
                ComponentCallbacks2 componentCallbacks2 = (Activity) aLambdaS0S1700000_12.l1;
                Intrinsics.checkNotNull(componentCallbacks2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                mutableLiveData.removeObservers((LifecycleOwner) componentCallbacks2);
                VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper2 = (VEFileDownloadListenerWrapper) aLambdaS0S1700000_12.l2;
                Intrinsics.checkNotNull(vEFileDownloadListenerWrapper2);
                MutableLiveData<Integer> mutableLiveData2 = vEFileDownloadListenerWrapper2.LJI;
                ComponentCallbacks2 componentCallbacks22 = (Activity) aLambdaS0S1700000_12.l1;
                Intrinsics.checkNotNull(componentCallbacks22, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                mutableLiveData2.removeObservers((LifecycleOwner) componentCallbacks22);
                C542480L9f.LIZIZ(aLambdaS0S1700000_12.s0);
                ((VideoComposerServiceImpl) aLambdaS0S1700000_12.l7).getClass();
                CreativeMonitorExperiment.LJII("share_to_story_stream_download_monitor", new VideoComposerServiceImpl$mobStreamDownloadMonitor$1(false, 1));
            } else if (num.intValue() == 1) {
                VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper3 = (VEFileDownloadListenerWrapper) aLambdaS0S1700000_12.l2;
                Intrinsics.checkNotNull(vEFileDownloadListenerWrapper3);
                MutableLiveData<Integer> mutableLiveData3 = vEFileDownloadListenerWrapper3.LJFF;
                ComponentCallbacks2 componentCallbacks23 = (Activity) aLambdaS0S1700000_12.l1;
                Intrinsics.checkNotNull(componentCallbacks23, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                mutableLiveData3.removeObservers((LifecycleOwner) componentCallbacks23);
                VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper4 = (VEFileDownloadListenerWrapper) aLambdaS0S1700000_12.l2;
                Intrinsics.checkNotNull(vEFileDownloadListenerWrapper4);
                MutableLiveData<Integer> mutableLiveData4 = vEFileDownloadListenerWrapper4.LJI;
                ComponentCallbacks2 componentCallbacks24 = (Activity) aLambdaS0S1700000_12.l1;
                Intrinsics.checkNotNull(componentCallbacks24, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                mutableLiveData4.removeObservers((LifecycleOwner) componentCallbacks24);
                if (ABManager.getInstance().getBooleanValue(true, "quick_share_to_story_fix_publish_error_thread", 31744, false)) {
                    ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
                    final VideoComposerServiceImpl videoComposerServiceImpl = (VideoComposerServiceImpl) aLambdaS0S1700000_12.l7;
                    final VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS0S1700000_12.l3;
                    final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS0S1700000_12.l4;
                    final VideoComposer videoComposer = (VideoComposer) aLambdaS0S1700000_12.l6;
                    final Activity activity = (Activity) aLambdaS0S1700000_12.l1;
                    final Function2 function22 = (Function2) aLambdaS0S1700000_12.l5;
                    iOExecutor.execute(new Runnable() { // from class: X.0Jfs
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws NumberFormatException {
                            VideoComposerServiceImpl videoComposerServiceImpl2 = videoComposerServiceImpl;
                            VideoPublishEditModel videoPublishEditModel2 = videoPublishEditModel;
                            Intent intent = objectRef.element;
                            VideoComposer videoComposer2 = videoComposer;
                            Activity activity2 = activity;
                            Function2<String, String, Unit> function23 = function22;
                            videoComposerServiceImpl2.getClass();
                            VideoComposerServiceImpl.LIZLLL(videoPublishEditModel2, intent, videoComposer2, activity2, function23);
                        }
                    });
                } else {
                    ThreadExtensionKt.LIZIZ(new ALambdaS8S0600000_12((VideoComposerServiceImpl) aLambdaS0S1700000_12.l7, (VideoComposerServiceImpl) aLambdaS0S1700000_12.l3, (VideoPublishEditModel) aLambdaS0S1700000_12.l4, (Ref.ObjectRef<Intent>) aLambdaS0S1700000_12.l6, (VideoComposer) aLambdaS0S1700000_12.l1, (Activity) aLambdaS0S1700000_12.l5, (Function2<? super String, ? super String, Unit>) 1));
                }
                ((VideoComposerServiceImpl) aLambdaS0S1700000_12.l7).getClass();
                CreativeMonitorExperiment.LJII("share_to_story_stream_download_monitor", new VideoComposerServiceImpl$mobStreamDownloadMonitor$1(true, 0));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S1700000_12(ShareDataWrapService shareDataWrapService, ShareDataWrapService shareDataWrapService2, FragmentActivity fragmentActivity, BaseShareContext baseShareContext, C0LD6 c0ld6, Function1<? super C0LFF, Unit> function1, InterfaceC544500LGz interfaceC544500LGz, String str, Function1<? super C0LFF, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l6 = shareDataWrapService;
        this.l1 = shareDataWrapService2;
        this.l5 = fragmentActivity;
        this.l7 = baseShareContext;
        this.l2 = c0ld6;
        this.l4 = function1;
        this.s0 = interfaceC544500LGz;
        this.l3 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S1700000_12(ShareDataWrapService shareDataWrapService, ShareDataWrapService shareDataWrapService2, C0LD6 c0ld6, BaseShareContext baseShareContext, InterfaceC544500LGz interfaceC544500LGz, FragmentActivity fragmentActivity, String str, ShareImageToStoryModel shareImageToStoryModel, Function1<? super C0LFF, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l6 = shareDataWrapService;
        this.l7 = shareDataWrapService2;
        this.l5 = c0ld6;
        this.l4 = baseShareContext;
        this.l1 = interfaceC544500LGz;
        this.s0 = fragmentActivity;
        this.l2 = str;
        this.l3 = shareImageToStoryModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S1700000_12(Function2 function2, Function2<? super String, ? super String, Unit> function22, VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper, Activity activity, String str, VideoComposerServiceImpl videoComposerServiceImpl, VideoPublishEditModel videoPublishEditModel, Ref.ObjectRef<Intent> objectRef, VideoComposer videoComposer) {
        super(1);
        this.$t = videoComposer;
        this.l5 = function2;
        this.l2 = function22;
        this.l1 = vEFileDownloadListenerWrapper;
        this.s0 = activity;
        this.l7 = str;
        this.l3 = videoComposerServiceImpl;
        this.l4 = videoPublishEditModel;
        this.l6 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S1700000_12(ShareDataWrapService shareDataWrapService, ShareDataWrapService shareDataWrapService2, C0LD6 c0ld6, BaseShareContext baseShareContext, InterfaceC544500LGz interfaceC544500LGz, FragmentActivity fragmentActivity, ShareVideoToStoryModel shareVideoToStoryModel, String str, Function1<? super C0LFF, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l6 = shareDataWrapService;
        this.l7 = shareDataWrapService2;
        this.l4 = c0ld6;
        this.l3 = baseShareContext;
        this.l1 = interfaceC544500LGz;
        this.l5 = fragmentActivity;
        this.s0 = shareVideoToStoryModel;
        this.l2 = str;
    }
}
