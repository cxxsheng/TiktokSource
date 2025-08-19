package kotlin.jvm.internal;

import X.C0JX2;
import X.C0K53;
import X.C0K54;
import X.C0KVA;
import X.C0KVD;
import X.C0KVF;
import X.C0KVI;
import X.C0LDI;
import X.C1723450uqC;
import X.C1736770vBg;
import X.C20433414qf;
import X.C2201271Ayo;
import X.C504940JkP;
import X.C533330Kp6;
import X.C541790L6o;
import X.C581710Mkw;
import X.InterfaceC1747610vTA;
import X.InterfaceC1760420vnp;
import X.InterfaceC508501rk;
import X.InterfaceC535770Kt2;
import X.InterfaceC541800L6p;
import Y.AActionS576S0100000_12;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.classroom_host_impl.bridge.file_download.AbsDownloadController;
import com.bytedance.ies.ugc.classroom_host_impl.bridge.file_download.MediaDownloadController;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.im.mangguo.answer.IMGuessFacialFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.external.ability.AVInfoServiceImpl;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.net.IMFacialRequestViewModel;
import com.ss.android.ugc.aweme.im.business.mangguo.answer.response.RecognizeSenseAnswerUploadResponse;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic$refreshRequester$1;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.refresh.IncentiveChatRefreshTask;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.setting.FacialGuessCardData;
import com.ss.android.ugc.aweme.im.setting.FacialGuessMessageCard;
import com.ss.android.ugc.aweme.im.setting.SpringFacialSettings;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcMob;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.services.external.ability.IAVInfoService;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumPermissionCallback;
import com.ss.android.ugc.aweme.shortvideo.sticker.AsyncAIEffectUtils;
import com.ss.android.ugc.aweme.tools.infini.im.IMRecognizeSenseEditComponent;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.VEUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Completable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ALambdaS141S1200000_12 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1200000_12(Activity activity, Effect effect, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = activity;
        this.l2 = effect;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1200000_12(BaseShareContext baseShareContext, ShareDataWrapService shareDataWrapService, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseShareContext;
        this.l2 = shareDataWrapService;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS141S1200000_12(String str, String str2, MediaDownloadController mediaDownloadController, CompletionBlock<InterfaceC508501rk> completionBlock) {
        super(0);
        this.$t = completionBlock;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = mediaDownloadController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1200000_12(String str, CloudAlbumServiceImpl cloudAlbumServiceImpl, ICloudAlbumPermissionCallback iCloudAlbumPermissionCallback, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = cloudAlbumServiceImpl;
        this.l1 = iCloudAlbumPermissionCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS141S1200000_12(String str, String str2, CloudAlbumServiceImpl cloudAlbumServiceImpl, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = cloudAlbumServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS141S1200000_12(List list, List<Pair<String, String>> list2, Function0<Unit> function0, String str) {
        super(0);
        this.$t = str;
        this.l1 = list;
        this.l2 = list2;
        this.s0 = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS141S1200000_12 aLambdaS141S1200000_12) {
        ((IMRecognizeSenseEditComponent) aLambdaS141S1200000_12.l2).u0((Effect) aLambdaS141S1200000_12.l1, aLambdaS141S1200000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS141S1200000_12 aLambdaS141S1200000_12) {
        ((IMRecognizeSenseEditComponent) aLambdaS141S1200000_12.l2).u0((Effect) aLambdaS141S1200000_12.l1, aLambdaS141S1200000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS141S1200000_12 aLambdaS141S1200000_12) throws JSONException {
        VEUtils.getVideoFrames(aLambdaS141S1200000_12.s0, (int[]) aLambdaS141S1200000_12.l1, (InterfaceC1760420vnp) aLambdaS141S1200000_12.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS141S1200000_12 aLambdaS141S1200000_12) {
        Intent intent = new Intent();
        C0LDI.LIZ(intent, (BaseShareContext) aLambdaS141S1200000_12.l1, (ShareDataWrapService) aLambdaS141S1200000_12.l2, aLambdaS141S1200000_12.s0);
        return intent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS141S1200000_12 aLambdaS141S1200000_12) {
        ((AVInfoServiceImpl) aLambdaS141S1200000_12.l2).LIZ.getValue();
        IAVInfoService.IGetInfoCallback iGetInfoCallback = (IAVInfoService.IGetInfoCallback) aLambdaS141S1200000_12.l1;
        if (iGetInfoCallback != null) {
            iGetInfoCallback.finish(Integer.valueOf(VEUtils.checkAudioFile(aLambdaS141S1200000_12.s0)));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS141S1200000_12 aLambdaS141S1200000_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPageBtmWithSchemaFailedMultiMatched\n");
        sb.append("schema: ");
        sb.append(aLambdaS141S1200000_12.s0);
        sb.append('\n');
        sb.append("matchCounts: ");
        sb.append(((Ref.IntRef) aLambdaS141S1200000_12.l1).element);
        sb.append('\n');
        sb.append("pageBtm: ");
        sb.append((String) ((Ref.ObjectRef) aLambdaS141S1200000_12.l2).element);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS141S1200000_12 aLambdaS141S1200000_12) {
        EcMob.LJIIIZ("agree_to_both", aLambdaS141S1200000_12.s0, true);
        ((CloudAlbumServiceImpl) aLambdaS141S1200000_12.l2).putCloudAlbumSetting(true);
        ((CloudAlbumServiceImpl) aLambdaS141S1200000_12.l2).setEverphotoAuthVersion(2);
        ((ICloudAlbumPermissionCallback) aLambdaS141S1200000_12.l1).onSyncSuccess();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS141S1200000_12 aLambdaS141S1200000_12) {
        IMFacialRequestViewModel iMFacialRequestViewModelLIZ = C0K54.LIZ((IMGuessFacialFragment) aLambdaS141S1200000_12.l2);
        if (iMFacialRequestViewModelLIZ != null) {
            iMFacialRequestViewModelLIZ.Yk1((C0K53) aLambdaS141S1200000_12.l1, new ALambdaS137S1100000_12((IMGuessFacialFragment) aLambdaS141S1200000_12.l2, aLambdaS141S1200000_12.s0, 2), new ALambdaS896S0100000_12((IMGuessFacialFragment) aLambdaS141S1200000_12.l2, 77));
        } else {
            IMGuessFacialFragment iMGuessFacialFragment = (IMGuessFacialFragment) aLambdaS141S1200000_12.l2;
            IMLog2.LIZJ(IMModuleTag.RECOGNIZE_SENSE, " viewModel is null");
            IMGuessFacialFragment.XV(iMGuessFacialFragment);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS141S1200000_12 aLambdaS141S1200000_12) {
        AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(aLambdaS141S1200000_12.s0, "");
        absDownloadTaskWith.savePath(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(((MediaDownloadController) aLambdaS141S1200000_12.l2).LIZJ()).getAbsolutePath());
        absDownloadTaskWith.name(((MediaDownloadController) aLambdaS141S1200000_12.l2).LIZLLL);
        absDownloadTaskWith.retryCount(3);
        absDownloadTaskWith.monitorScene("aweme_classroom_media");
        absDownloadTaskWith.mainThreadListener(((MediaDownloadController) aLambdaS141S1200000_12.l2).LIZIZ);
        int iDownload = absDownloadTaskWith.download();
        CompletionBlock completionBlock = (CompletionBlock) aLambdaS141S1200000_12.l1;
        MediaDownloadController mediaDownloadController = (MediaDownloadController) aLambdaS141S1200000_12.l2;
        Pair[] pairArr = {TuplesKt.to("downloadId", Integer.valueOf(iDownload))};
        mediaDownloadController.getClass();
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, AbsDownloadController.LIZ(pairArr), null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS141S1200000_12 aLambdaS141S1200000_12) {
        AsyncAIEffectUtils asyncAIEffectUtils = AsyncAIEffectUtils.LIZ;
        InterfaceC535770Kt2 loadingActivityService = ((C0JX2) AsyncAIEffectUtils.LJIIJJI.getValue()).getLoadingActivityService();
        Activity topActivity = (Activity) aLambdaS141S1200000_12.l1;
        if (topActivity == null) {
            topActivity = ActivityStack.getTopActivity();
        }
        Intrinsics.checkNotNull(topActivity);
        Bundle bundle = new Bundle();
        Effect effect = (Effect) aLambdaS141S1200000_12.l2;
        String str = aLambdaS141S1200000_12.s0;
        bundle.putString("sticker_id", effect.getEffect_id());
        bundle.putString("loading_state", str);
        bundle.putString("origin_path", AsyncAIEffectUtils.LJFF);
        loadingActivityService.u7(topActivity, bundle);
        AsyncAIEffectUtils.LJIIIIZZ = 0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS141S1200000_12 aLambdaS141S1200000_12) throws Throwable {
        String enterFrom = aLambdaS141S1200000_12.s0;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EcMob.LJIIIZ("agree_to_upload", enterFrom, true);
        ((CloudAlbumServiceImpl) aLambdaS141S1200000_12.l2).setEverphotoAuthVersion(1);
        CloudAlbumServiceImpl cloudAlbumServiceImpl = (CloudAlbumServiceImpl) aLambdaS141S1200000_12.l2;
        final Function1 function1 = (Function1) aLambdaS141S1200000_12.l1;
        InterfaceC541800L6p interfaceC541800L6p = new InterfaceC541800L6p() { // from class: X.0L6k
            @Override // X.InterfaceC541800L6p
            public final void onSyncSuccess() {
                C501180JeL.LIZ("CloudAlbumServiceImpl user grant uploadpermission, sync everphotoauth version success");
            }

            @Override // X.InterfaceC541800L6p
            public final void LIZIZ() {
                function1.invoke(Boolean.TRUE);
                C501180JeL.LIZ("CloudAlbumServiceImpl user grant uploadpermission, sync everphotoauth version start");
            }

            @Override // X.InterfaceC541800L6p
            public final void LIZ(Throwable th) {
                C541760L6l.LIZ(th);
            }
        };
        cloudAlbumServiceImpl.getClass();
        Completable.fromAction(new AActionS576S0100000_12(cloudAlbumServiceImpl, 4)).subscribeOn(Schedulers.io()).subscribe(new C541790L6o(interfaceC541800L6p));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS141S1200000_12 r19) {
        /*
            com.ss.android.ugc.aweme.cache.LocalImageCache r0 = com.ss.android.ugc.aweme.cache.LocalImageCache.LJIIIIZZ
            r0.getClass()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.cache.LocalImageCache.LJIIJJI
            java.lang.Object r7 = r0.getValue()
            java.lang.String r7 = (java.lang.String) r7
            if (r7 == 0) goto Le7
            int r0 = r7.length()
            if (r0 <= 0) goto Le7
            r0 = 1
            r12 = 0
            if (r0 == 0) goto Le7
            r3 = r19
            java.lang.Object r0 = r3.l1
            java.util.List r0 = (java.util.List) r0
            java.lang.String r6 = r3.s0
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r11 = r0.iterator()
        L2a:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto Lb2
            java.lang.Object r0 = r11.next()
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r14 = r0.getFirst()
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Object r10 = r0.getSecond()
            java.lang.String r10 = (java.lang.String) r10
            com.ss.android.ugc.aweme.cache.LocalImageCache r0 = com.ss.android.ugc.aweme.cache.LocalImageCache.LJIIIIZZ
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> L92
            r4.<init>(r10)     // Catch: java.lang.Throwable -> L92
            long r1 = r4.length()     // Catch: java.lang.Throwable -> L92
            r8 = 0
            int r0 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r0 <= 0) goto L90
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L92
            r1.append(r7)     // Catch: java.lang.Throwable -> L92
            r1.append(r6)     // Catch: java.lang.Throwable -> L92
            r0 = 95
            r1.append(r0)     // Catch: java.lang.Throwable -> L92
            java.lang.String r0 = r4.getName()     // Catch: java.lang.Throwable -> L92
            r1.append(r0)     // Catch: java.lang.Throwable -> L92
            java.lang.String r15 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L92
            com.ss.android.ugc.tools.utils.FileUtils.LJFF(r10, r15)     // Catch: java.lang.Throwable -> L92
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L92
            r1.<init>(r15)     // Catch: java.lang.Throwable -> L92
            boolean r0 = r1.exists()     // Catch: java.lang.Throwable -> L92
            if (r0 == 0) goto L90
            long r16 = r1.length()     // Catch: java.lang.Throwable -> L92
            int r0 = (r16 > r8 ? 1 : (r16 == r8 ? 0 : -1))
            if (r0 <= 0) goto L90
            com.ss.android.ugc.aweme.cache.LocalUrlModel r13 = new com.ss.android.ugc.aweme.cache.LocalUrlModel     // Catch: java.lang.Throwable -> L92
            long r18 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L92
            r13.<init>(r14, r15, r16, r18)     // Catch: java.lang.Throwable -> L92
        L8c:
            kotlin.Result.m1866constructorimpl(r13)     // Catch: java.lang.Throwable -> L92
            goto La5
        L90:
            r13 = r12
            goto L8c
        L92:
            r8 = move-exception
            java.lang.String r4 = "c.s.a.u.aw.ca.LocalImageCache$put$2"
            java.lang.String r2 = "inv1"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, r4, r2, r1, r0)
            java.lang.Object r13 = kotlin.ResultKt.createFailure(r8)
            kotlin.Result.m1866constructorimpl(r13)
        La5:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r13)
            if (r0 != 0) goto L2a
            if (r13 == 0) goto L2a
            r5.add(r13)
            goto L2a
        Lb2:
            java.util.Iterator r2 = r5.iterator()
        Lb6:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lc8
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.cache.LocalUrlModel r1 = (com.ss.android.ugc.aweme.cache.LocalUrlModel) r1
            com.ss.android.ugc.aweme.cache.LocalImageCache r0 = com.ss.android.ugc.aweme.cache.LocalImageCache.LJIIIIZZ
            r0.LJIIIIZZ(r1)
            goto Lb6
        Lc8:
            com.ss.android.ugc.aweme.cache.LocalImageCache r0 = com.ss.android.ugc.aweme.cache.LocalImageCache.LJIIIIZZ
            java.lang.Object r2 = r3.l2
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            r0.getClass()
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            android.os.Looper r1 = android.os.Looper.myLooper()
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lea
            r2.invoke()
        Le7:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lea:
            java.util.concurrent.Executor r1 = bolts.Task.UI_THREAD_EXECUTOR
            X.0Jex r0 = new X.0Jex
            r0.<init>(r2)
            r1.execute(r0)
            goto Le7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS141S1200000_12.invoke$4(kotlin.jvm.internal.ALambdaS141S1200000_12):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS141S1200000_12 aLambdaS141S1200000_12) {
        SessionInteract sessionInteract = ((LabelTabSessionListLogic) aLambdaS141S1200000_12.l1).getSessionInteracts().get(aLambdaS141S1200000_12.s0);
        if (sessionInteract != null) {
            sessionInteract.LJIIL();
            Integer numValueOf = null;
            TraceLog traceLog = new TraceLog(System.currentTimeMillis());
            traceLog.LIZIZ("RefreshRequester_refreshByInteractId", true);
            IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("opID", Long.valueOf(traceLog.LIZ));
            pairArr[1] = TuplesKt.to("id", sessionInteract.a);
            pairArr[2] = TuplesKt.to(MiPushMessage.KEY_TITLE, sessionInteract.LJIIJ().getTitle());
            UnreadState unreadStateLIZIZ = sessionInteract.LJIIJ().LIZIZ();
            if (unreadStateLIZIZ != null) {
                numValueOf = Integer.valueOf(unreadStateLIZIZ.LIZLLL());
            }
            pairArr[3] = TuplesKt.to("unreadCount", numValueOf);
            IMLog2.LJIIJ(iMModuleTag, "RefreshRequester_refreshByInteractId refresh One Item", MapsKt__MapsKt.mapOf(pairArr));
            NoticeSessionUtilsKt.runOnMain((LabelTabSessionListLogic$refreshRequester$1) aLambdaS141S1200000_12.l2, new ALambdaS537S0200000_12((LabelTabSessionListLogic) aLambdaS141S1200000_12.l1, traceLog, 42));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS141S1200000_12 aLambdaS141S1200000_12) {
        IMModuleTag iMModuleTag = IMModuleTag.INCENTIVE_CHAT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("incentive chat refresh, setRefreshStatusTimer, time over, batch refresh, conversationId=");
        sb.append(aLambdaS141S1200000_12.s0);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("incentive chat refresh, setRefreshStatusTimer, terminateTime=");
        sb2.append(((C504940JkP) aLambdaS141S1200000_12.l1).LIZJ());
        sb2.append(", getServerTime=");
        sb2.append(C581710Mkw.LIZ());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        List<SessionInteract> list = ((IncentiveChatRefreshTask) aLambdaS141S1200000_12.l2).c;
        String str = aLambdaS141S1200000_12.s0;
        Iterator it = ((ArrayList) list).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            SessionInteract sessionInteract = (SessionInteract) next;
            if ((sessionInteract instanceof IMSessionInteract) && Intrinsics.areEqual(((IMSessionInteract) sessionInteract).LJIJI().getConversationId(), str)) {
                if (next != null) {
                    ((IncentiveChatRefreshTask) aLambdaS141S1200000_12.l2).a.batchRefresh(CollectionsKt__CollectionsJVMKt.listOf(next), "incentive_refresh_indicator_state");
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS141S1200000_12 aLambdaS141S1200000_12) throws JSONException {
        String cardSchema;
        String str;
        String nickname;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Long l;
        String string;
        String str9;
        Long l2;
        List<String> urlList;
        UrlModel avatarThumb;
        List<String> urlList2;
        FacialGuessCardData result;
        IMUser.Companion companion = IMUser.Companion;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        IMUser iMUserFromUser = companion.fromUser(platformAbility.getAccount().getCurUser());
        FacialGuessMessageCard facialGuessCardData = SpringFacialSettings.LIZ().getFacialGuessCardData();
        String str10 = null;
        if (facialGuessCardData != null && (result = facialGuessCardData.getResult()) != null) {
            cardSchema = result.getCardSchema();
        } else {
            cardSchema = null;
        }
        IMUser iMUser = ((IMGuessFacialFragment) aLambdaS141S1200000_12.l2).C2;
        if (iMUser != null && (avatarThumb = iMUser.getAvatarThumb()) != null && (urlList2 = avatarThumb.getUrlList()) != null) {
            str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList2, 0);
        } else {
            str = null;
        }
        IMUser iMUser2 = ((IMGuessFacialFragment) aLambdaS141S1200000_12.l2).C2;
        if (iMUser2 != null) {
            nickname = iMUser2.getNickname();
        } else {
            nickname = null;
        }
        C0KVI c0kvi = new C0KVI(str, nickname);
        UrlModel avatarThumb2 = iMUserFromUser.getAvatarThumb();
        if (avatarThumb2 != null && (urlList = avatarThumb2.getUrlList()) != null) {
            str2 = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0);
        } else {
            str2 = null;
        }
        C0KVI c0kvi2 = new C0KVI(str2, iMUserFromUser.getNickname());
        C0KVA c0kva = ((IMGuessFacialFragment) aLambdaS141S1200000_12.l2).y2;
        if (c0kva != null) {
            str3 = c0kva.LJFF;
        } else {
            str3 = null;
        }
        C0KVD c0kvd = new C0KVD(str3, null);
        C0KVD c0kvd2 = new C0KVD(aLambdaS141S1200000_12.s0, null);
        boolean z = ((IMGuessFacialFragment) aLambdaS141S1200000_12.l2).GV().f;
        String str11 = ProfileManager.VERSION;
        if (!z) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        C0KVF c0kvf = new C0KVF(c0kvi, c0kvi2, c0kvd, c0kvd2, str4);
        if (cardSchema != null) {
            IMLog2.LJIIJ(IMModuleTag.RECOGNIZE_SENSE, "openIMHunterPag", null);
            InterfaceC1747610vTA hunter = platformAbility.getHunter();
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            C533330Kp6 c533330Kp6 = ((IMGuessFacialFragment) aLambdaS141S1200000_12.l2).f;
            if (c533330Kp6 != null) {
                str5 = c533330Kp6.LIZJ;
            } else {
                str5 = null;
            }
            Conversation conversationLJII = c20433414qfLIZ.LJII(str5);
            C533330Kp6 c533330Kp62 = ((IMGuessFacialFragment) aLambdaS141S1200000_12.l2).f;
            if (c533330Kp62 != null) {
                str6 = c533330Kp62.LIZJ;
            } else {
                str6 = null;
            }
            String jSONString = FormatExtensionKtKt.toJSONString((RecognizeSenseAnswerUploadResponse) aLambdaS141S1200000_12.l1);
            JSONObject jSONObject = FormatExtensionKtKt.toJSONObject(c0kvf);
            IMGuessFacialFragment iMGuessFacialFragment = (IMGuessFacialFragment) aLambdaS141S1200000_12.l2;
            C533330Kp6 c533330Kp63 = iMGuessFacialFragment.f;
            if (c533330Kp63 == null || !Intrinsics.areEqual(c533330Kp63.LJIIIIZZ, Boolean.TRUE)) {
                str11 = "0";
            }
            jSONObject.put("isOutside", str11);
            C533330Kp6 c533330Kp64 = iMGuessFacialFragment.f;
            if (c533330Kp64 != null) {
                str7 = c533330Kp64.LJIIJJI;
            } else {
                str7 = null;
            }
            jSONObject.put("mango_reflow_channel", str7);
            C533330Kp6 c533330Kp65 = iMGuessFacialFragment.f;
            if (c533330Kp65 != null) {
                str8 = c533330Kp65.LJIIIZ;
            } else {
                str8 = null;
            }
            jSONObject.put("activity_enter_from", str8);
            C533330Kp6 c533330Kp66 = iMGuessFacialFragment.f;
            if (c533330Kp66 != null) {
                l = c533330Kp66.LJI;
            } else {
                l = null;
            }
            jSONObject.put("message_id", l);
            C533330Kp6 c533330Kp67 = iMGuessFacialFragment.f;
            if (c533330Kp67 != null && (l2 = c533330Kp67.LJ) != null) {
                string = l2.toString();
            } else {
                string = null;
            }
            jSONObject.put("exercise_conversation_short_id", string);
            hunter.LJFF(cardSchema, conversationLJII, str6, null, jSONString, jSONObject, null);
            C2201271Ayo.LIZJ("open_answer_result_preview_h5", "", "", null, null, null, 56);
            C533330Kp6 c533330Kp68 = ((IMGuessFacialFragment) aLambdaS141S1200000_12.l2).f;
            if (c533330Kp68 != null) {
                str9 = c533330Kp68.LIZJ;
                str10 = c533330Kp68.LJII;
            } else {
                str9 = null;
            }
            C1736770vBg.LJIILL(str9, str10);
            FragmentActivity activity = ((IMGuessFacialFragment) aLambdaS141S1200000_12.l2).getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1200000_12(String str, C504940JkP c504940JkP, IncentiveChatRefreshTask incentiveChatRefreshTask, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = c504940JkP;
        this.l2 = incentiveChatRefreshTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1200000_12(String str, int[] iArr, InterfaceC1760420vnp interfaceC1760420vnp, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = iArr;
        this.l2 = interfaceC1760420vnp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1200000_12(String str, Ref.IntRef intRef, Ref.ObjectRef objectRef, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = intRef;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS141S1200000_12(AVInfoServiceImpl aVInfoServiceImpl, AVInfoServiceImpl aVInfoServiceImpl2, IAVInfoService.IGetInfoCallback<Integer> iGetInfoCallback, String str) {
        super(0);
        this.$t = str;
        this.l2 = aVInfoServiceImpl;
        this.l1 = aVInfoServiceImpl2;
        this.s0 = iGetInfoCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1200000_12(IMGuessFacialFragment iMGuessFacialFragment, C0K53 c0k53, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = iMGuessFacialFragment;
        this.l1 = c0k53;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1200000_12(IMRecognizeSenseEditComponent iMRecognizeSenseEditComponent, String str, Effect effect, int i) {
        super(0);
        this.$t = i;
        this.l2 = iMRecognizeSenseEditComponent;
        this.s0 = str;
        this.l1 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1200000_12(IMGuessFacialFragment iMGuessFacialFragment, String str, RecognizeSenseAnswerUploadResponse recognizeSenseAnswerUploadResponse, int i) {
        super(0);
        this.$t = i;
        this.l2 = iMGuessFacialFragment;
        this.s0 = str;
        this.l1 = recognizeSenseAnswerUploadResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1200000_12(LabelTabSessionListLogic labelTabSessionListLogic, String str, LabelTabSessionListLogic$refreshRequester$1 labelTabSessionListLogic$refreshRequester$1, int i) {
        super(0);
        this.$t = i;
        this.l1 = labelTabSessionListLogic;
        this.s0 = str;
        this.l2 = labelTabSessionListLogic$refreshRequester$1;
    }
}
