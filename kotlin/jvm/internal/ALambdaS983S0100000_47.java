package kotlin.jvm.internal;

import X.C1C09;
import X.C1C0C;
import X.C2218281Bl9;
import X.C2218291BlA;
import X.C2218311BlC;
import X.C2218641Blj;
import X.C2221301Bq1;
import X.C2221321Bq3;
import X.C2221531BqO;
import X.C2222001Br9;
import X.C2222011BrA;
import X.C2227861C1l;
import X.C2227891C1o;
import X.C2227951C1u;
import X.C2227971C1w;
import X.C342801Ep;
import X.C817760Vvn;
import X.RunnableC2217791BkM;
import Y.ACListenerS566S0100000_47;
import Y.AConsumerS134S0100000_47;
import Y.AFunctionS478S0100000_47;
import android.app.Application;
import android.view.View;
import android.webkit.WebView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import com.bytedance.bdp.app.miniapp.se.security.censor.InfoCensorServiceImpl;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.CancelEvent;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.cpapi.impl.handler.net.sse.CreateEventSourceTaskApiHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.forest.model.Response;
import com.bytedance.gkfs.UtilsKt$traceTime$1$1;
import com.bytedance.gkfs.io.GkFSChunkReader;
import com.bytedance.gkfs.storage.GkFSChunkStorage;
import com.bytedance.gkfs.storage.GkFSChunkStorageInfo;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.canvas.KryptonLoaderService;
import com.minigame.merge.miniapp.business.rank.RankListRequester;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeDialog;
import com.ss.android.ugc.aweme.bullet.transcode.mob.TranscodeMoreOptionsItemClickEvent;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLandingPageOptimize;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchWebTranscodingOptimizeEnableAB;
import com.ss.android.ugc.aweme.setting.ui.DiskDeepCleanActivity;
import com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.tt.miniapp.jsworker.preload.ImageRecordCache;
import com.tt.miniapp.jsworker.preload.ImageReqRecord;
import com.tt.miniapp.jsworker.preload.PreloadImageConfig;
import com.tt.miniapp.jsworker.preload.WebImageCachePool;
import com.tt.miniapp.trust.BdpTrustUITextConfigV3Helper;
import com.tt.miniapphost.ad.banner.pangle.BdpPangleAdService;
import com.tt.miniapphost.ad.banner.pangle.MicroAppPangleHelper;
import com.tt.miniapphost.ad.mannor.BdpMannorAdService;
import com.tt.miniapphost.ad.mannor.MicroAppMannorHelper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class ALambdaS983S0100000_47 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS983S0100000_47(RunnableC2217791BkM runnableC2217791BkM, int i) {
        super(2);
        this.$t = i;
        this.l0 = runnableC2217791BkM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS983S0100000_47(CreateEventSourceTaskApiHandler createEventSourceTaskApiHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = createEventSourceTaskApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS983S0100000_47(KryptonLoaderService.StreamDelegate streamDelegate, int i) {
        super(2);
        this.$t = i;
        this.l0 = streamDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS983S0100000_47(RankListRequester rankListRequester, int i) {
        super(2);
        this.$t = i;
        this.l0 = rankListRequester;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS983S0100000_47(DiskManagerActivity diskManagerActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = diskManagerActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS983S0100000_47(DiskDeepCleanActivity diskDeepCleanActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = diskDeepCleanActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS983S0100000_47(BdpTrustUITextConfigV3Helper.GetTaskTemplatesListener getTaskTemplatesListener, int i) {
        super(2);
        this.$t = i;
        this.l0 = getTaskTemplatesListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS983S0100000_47(BdpAppContext bdpAppContext, int i) {
        super(2);
        this.$t = i;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS983S0100000_47(ArrayList arrayList, ArrayList<C2227891C1o> arrayList2) {
        super(2);
        this.$t = arrayList2;
        this.l0 = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS983S0100000_47(InfoCensorServiceImpl infoCensorServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = infoCensorServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS983S0100000_47(Application application, int i) {
        super(2);
        this.$t = i;
        this.l0 = application;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS983S0100000_47(SearchSynthesisBulletActivity searchSynthesisBulletActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchSynthesisBulletActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS983S0100000_47(GkFSChunkReader gkFSChunkReader, int i) {
        super(2);
        this.$t = i;
        this.l0 = gkFSChunkReader;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS983S0100000_47 aLambdaS983S0100000_47, Object obj, Object obj2) {
        Exception e = (Exception) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(e, "e");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loader_loadUrlWithStreamDelegate error, msg=");
        sb.append(e.getMessage());
        BdpLogger.e("KryptonLoaderServiceImpl", StringBuilderCache.release(sb), e);
        ((KryptonLoaderService.StreamDelegate) aLambdaS983S0100000_47.l0).onError(e.getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS983S0100000_47 aLambdaS983S0100000_47, Object obj, Object obj2) {
        Exception e = (Exception) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(e, "e");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loader_loadUrlWithStreamDelegate error, msg=");
        sb.append(e.getMessage());
        BdpLogger.e("KryptonLoaderServiceImpl", StringBuilderCache.release(sb), e);
        ((KryptonLoaderService.StreamDelegate) aLambdaS983S0100000_47.l0).onError(e.getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS983S0100000_47 aLambdaS983S0100000_47, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        ((BdpTrustUITextConfigV3Helper.GetTaskTemplatesListener) aLambdaS983S0100000_47.l0).fail(-1, tr.getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS983S0100000_47 aLambdaS983S0100000_47, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        final PuppetValue puppetValueSuspendChain = map.suspendChain();
        ((BdpPangleAdService) BdpManager.getInst().getService(BdpPangleAdService.class)).initPangleAd((Application) aLambdaS983S0100000_47.l0, new BdpPangleAdService.PangleInitCallback() { // from class: com.tt.miniapphost.ad.banner.pangle.MicroAppPangleHelper$Companion$initTTAdSdk$2$1
            @Override // com.tt.miniapphost.ad.banner.pangle.BdpPangleAdService.PangleInitCallback
            public void onSuccess() {
                BdpLogger.i("MicroAppPangleHelper", "init pangle ad success!");
                MicroAppPangleHelper.hasInitSuccess = Boolean.TRUE;
                puppetValueSuspendChain.resume(new MicroAppPangleHelper.Companion.InitResult(true, null));
            }

            @Override // com.tt.miniapphost.ad.banner.pangle.BdpPangleAdService.PangleInitCallback
            public void onFailed(int i, String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init pangle ad failed: ");
                sb.append(i);
                sb.append(", ");
                sb.append(reason);
                BdpLogger.e("MicroAppPangleHelper", StringBuilderCache.release(sb));
                puppetValueSuspendChain.resume(new MicroAppPangleHelper.Companion.InitResult(false, reason));
            }
        });
        return (MicroAppPangleHelper.Companion.InitResult) puppetValueSuspendChain.suspend();
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS983S0100000_47 aLambdaS983S0100000_47, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        final PuppetValue puppetValueSuspendChain = map.suspendChain();
        ((BdpMannorAdService) BdpManager.getInst().getService(BdpMannorAdService.class)).initMannorAd((BdpAppContext) aLambdaS983S0100000_47.l0, new BdpMannorAdService.MannorInitCallback() { // from class: com.tt.miniapphost.ad.mannor.MicroAppMannorHelper$Companion$initMannorSdk$2$1
            @Override // com.tt.miniapphost.ad.mannor.BdpMannorAdService.MannorInitCallback
            public void onSuccess() {
                BdpLogger.i("MicroAppMannorHelper", "init mannor sdk success!");
                MicroAppMannorHelper.hasInitSuccess = Boolean.TRUE;
                puppetValueSuspendChain.resume(new MicroAppMannorHelper.Companion.InitResult(true, null));
            }

            @Override // com.tt.miniapphost.ad.mannor.BdpMannorAdService.MannorInitCallback
            public void onFailed(int i, String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init mannor sdk failed: ");
                sb.append(i);
                sb.append(", ");
                sb.append(reason);
                BdpLogger.e("MicroAppMannorHelper", StringBuilderCache.release(sb));
                puppetValueSuspendChain.resume(new MicroAppMannorHelper.Companion.InitResult(false, reason));
            }
        });
        return (MicroAppMannorHelper.Companion.InitResult) puppetValueSuspendChain.suspend();
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS983S0100000_47 aLambdaS983S0100000_47, Object obj, Object obj2) throws CancelEvent {
        Flow catchCancel = (Flow) obj;
        CancelEvent it = (CancelEvent) obj2;
        Intrinsics.checkNotNullParameter(catchCancel, "$this$catchCancel");
        Intrinsics.checkNotNullParameter(it, "it");
        String str = ((CreateEventSourceTaskApiHandler) aLambdaS983S0100000_47.l0).LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("taskId=");
        sb.append(((CreateEventSourceTaskApiHandler) aLambdaS983S0100000_47.l0).LIZJ);
        sb.append(" cancel");
        BdpLogger.d(str, StringBuilderCache.release(sb));
        throw it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS983S0100000_47 aLambdaS983S0100000_47, Object obj, Object obj2) {
        Response response = (Response) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.isSucceed() && str != null && str.length() != 0) {
            ((RunnableC2217791BkM) aLambdaS983S0100000_47.l0).f = str;
        } else {
            C2218291BlA c2218291BlA = C2218291BlA.LIZ;
            String str2 = ((RunnableC2217791BkM) aLambdaS983S0100000_47.l0).a;
            c2218291BlA.getClass();
            C2218291BlA.LJIJJ(1, 6, str2, "转码脚本下载失败，转码失败");
        }
        ((RunnableC2217791BkM) aLambdaS983S0100000_47.l0).d.countDown();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS983S0100000_47 aLambdaS983S0100000_47, Object obj, Object obj2) {
        Response response = (Response) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.isSucceed() && str != null && str.length() != 0) {
            ((RunnableC2217791BkM) aLambdaS983S0100000_47.l0).e = str;
        } else {
            C2218291BlA c2218291BlA = C2218291BlA.LIZ;
            String str2 = ((RunnableC2217791BkM) aLambdaS983S0100000_47.l0).a;
            c2218291BlA.getClass();
            C2218291BlA.LJIJJ(1, 6, str2, "转码脚本下载失败，转码失败");
        }
        ((RunnableC2217791BkM) aLambdaS983S0100000_47.l0).d.countDown();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS983S0100000_47 aLambdaS983S0100000_47, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        SearchSynthesisBulletActivity searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) aLambdaS983S0100000_47.l0;
        searchSynthesisBulletActivity.getClass();
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(searchSynthesisBulletActivity);
        duxAlertDialogBuilder.title(C817760Vvn.LJFF(R.string.__res_0x7f117899));
        duxAlertDialogBuilder.message(C817760Vvn.LJFF(R.string.__res_0x7f117859));
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f117880);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, strLJFF, new ACListenerS566S0100000_47(searchSynthesisBulletActivity, 0), (ButtonStyleController.TextColorType) null, 4, (Object) null);
        String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f11794b);
        Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
        duxAlertDialogBuilder.positiveButton(strLJFF2, new ALambdaS965S0100000_28(searchSynthesisBulletActivity, 0));
        duxAlertDialogBuilder.show();
        C2218641Blj.LJI(((SearchSynthesisBulletActivity) aLambdaS983S0100000_47.l0).d.LJIIIZ);
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS983S0100000_47 aLambdaS983S0100000_47, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(obj, "<unused var>");
        Intrinsics.checkNotNullParameter(obj2, "<unused var>");
        DiskDeepCleanActivity diskDeepCleanActivity = (DiskDeepCleanActivity) aLambdaS983S0100000_47.l0;
        diskDeepCleanActivity.Y3();
        Observable.just("").subscribeOn(Schedulers.io()).map(new AFunctionS478S0100000_47((Function1) new ALambdaS269S0300000_47(diskDeepCleanActivity, new Ref.IntRef(), new Ref.IntRef(), 11), 12)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(diskDeepCleanActivity, 81), 23), new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(diskDeepCleanActivity, 82), 23));
        if (!C342801Ep.LIZ) {
            C2222001Br9.LIZ.getClass();
            C2222001Br9.LIZLLL = 0.0d;
            C2222001Br9.LJ = 0.0d;
            C2222001Br9.LJFF = 0.0d;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS983S0100000_47 aLambdaS983S0100000_47, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(obj, "<unused var>");
        Intrinsics.checkNotNullParameter(obj2, "<unused var>");
        DiskDeepCleanActivity diskDeepCleanActivity = (DiskDeepCleanActivity) aLambdaS983S0100000_47.l0;
        diskDeepCleanActivity.Y3();
        Observable.just("").subscribeOn(Schedulers.io()).map(new AFunctionS478S0100000_47((Function1) new ALambdaS931S0100000_47(diskDeepCleanActivity, 83), 12)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(diskDeepCleanActivity, 84), 23), new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(diskDeepCleanActivity, 85), 23));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS983S0100000_47 aLambdaS983S0100000_47, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(obj, "<unused var>");
        Intrinsics.checkNotNullParameter(obj2, "<unused var>");
        DiskManagerActivity diskManagerActivity = (DiskManagerActivity) aLambdaS983S0100000_47.l0;
        diskManagerActivity.Y3();
        Observable.just("").subscribeOn(Schedulers.io()).map(new AFunctionS478S0100000_47((Function1) new ALambdaS931S0100000_47(diskManagerActivity, 98), 13)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(diskManagerActivity, 99), 24), new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(diskManagerActivity, 100), 24));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS983S0100000_47 aLambdaS983S0100000_47, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        String url = (String) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Intrinsics.checkNotNullParameter(url, "url");
        final PreloadImageConfig preloadImageConfig = new PreloadImageConfig(url);
        final ImageReqRecord imageReqRecord = new ImageReqRecord(preloadImageConfig.cacheUrl, System.currentTimeMillis());
        ImageRecordCache orCreateAppImageRecordCache = WebImageCachePool.getOrCreateAppImageRecordCache((BdpAppContext) aLambdaS983S0100000_47.l0);
        if (orCreateAppImageRecordCache != null) {
            synchronized (orCreateAppImageRecordCache.prefetchRecordList) {
                orCreateAppImageRecordCache.prefetchRecordList.add(imageReqRecord);
            }
        }
        return Chain.Companion.create().map(new ALambdaS119S1300000_47(url, imageReqRecord, orCreateAppImageRecordCache, preloadImageConfig, 2)).certain(new Function3<Flow, Boolean, Throwable, Boolean>() { // from class: com.tt.miniapp.jsworker.preload.WebImageCachePool$downloadImages$2$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Boolean invoke(Flow flow, Boolean bool, Throwable th) {
                Flow certain = flow;
                Boolean bool2 = bool;
                Throwable th2 = th;
                Intrinsics.checkNotNullParameter(certain, "$this$certain");
                imageReqRecord.finishTime = System.currentTimeMillis();
                boolean zBooleanValue = false;
                if (th2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("downloadImage url:");
                    sb.append(preloadImageConfig.url);
                    sb.append(" error:");
                    BdpLogger.e("WebImageCachePool", StringBuilderCache.release(sb), th2);
                    return Boolean.FALSE;
                }
                if (bool2 != null) {
                    zBooleanValue = bool2.booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS983S0100000_47 aLambdaS983S0100000_47, Object obj, Object obj2) {
        ArrayList<C1C0C> arrayList;
        String string;
        JSONObject jSONObject;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObject2;
        JSONArray jSONArrayOptJSONArray2;
        List<C1C0C> list;
        Flow map = (Flow) obj;
        NetResult result = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        int i = result.errInfo.errCode;
        if (i == 0) {
            C1C09 c1c09 = (C1C09) result.data;
            String string2 = null;
            if (c1c09 != null && (list = c1c09.LIZIZ) != null) {
                arrayList = new ArrayList<>(list);
            } else {
                arrayList = null;
            }
            ArrayList<String> arrayList2 = new ArrayList<>();
            C1C09 c1c092 = (C1C09) result.data;
            if (c1c092 != null && (jSONObject2 = c1c092.LIZ) != null && (jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("styleDetail")) != null) {
                string = jSONArrayOptJSONArray2.toString();
            } else {
                string = null;
            }
            arrayList2.add(string);
            C1C09 c1c093 = (C1C09) result.data;
            if (c1c093 != null && (jSONObject = c1c093.LIZ) != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("cConfig")) != null) {
                string2 = jSONArrayOptJSONArray.toString();
            }
            arrayList2.add(string2);
            ((BdpTrustUITextConfigV3Helper.GetTaskTemplatesListener) aLambdaS983S0100000_47.l0).success(arrayList, arrayList2);
        } else {
            ((BdpTrustUITextConfigV3Helper.GetTaskTemplatesListener) aLambdaS983S0100000_47.l0).fail(Integer.valueOf(i), result.errInfo.msg);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS983S0100000_47 aLambdaS983S0100000_47, Object obj, Object obj2) {
        List<C2227891C1o> list;
        Flow map = (Flow) obj;
        NetResult result = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        C2227971C1w c2227971C1w = (C2227971C1w) result.data;
        if (c2227971C1w != null && (list = c2227971C1w.LIZ) != null) {
            ArrayList arrayList = new ArrayList();
            for (C2227891C1o c2227891C1o : list) {
                C2227951C1u c2227951C1u = c2227891C1o.LIZIZ;
                if (c2227951C1u != null && Intrinsics.areEqual(c2227951C1u.LIZ, Boolean.TRUE)) {
                    arrayList.add(c2227891C1o);
                }
            }
            ((ArrayList) aLambdaS983S0100000_47.l0).addAll(arrayList);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS983S0100000_47 aLambdaS983S0100000_47, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        C2227861C1l it = (C2227861C1l) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        RankListRequester rankListRequester = (RankListRequester) aLambdaS983S0100000_47.l0;
        rankListRequester.getClass();
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("requestRankListData");
        rankListRequester.stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = rankListRequester.buildTask("requestRankListData");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
            builderBuildTask.onIO();
        }
        builderBuildTask.lifecycleOnlyDestroy(rankListRequester.LIZ);
        chainCreate.runOnTask(builderBuildTask);
        return chainCreate.map(new ALambdaS356S0300000_47(rankListRequester, reqInfoCollect, it, 5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS983S0100000_47 aLambdaS983S0100000_47, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        SearchSynthesisBulletActivity searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) aLambdaS983S0100000_47.l0;
        searchSynthesisBulletActivity.getClass();
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(searchSynthesisBulletActivity);
        duxAlertDialogBuilder.title(C817760Vvn.LJFF(R.string.__res_0x7f117899));
        duxAlertDialogBuilder.message(C817760Vvn.LJFF(R.string.__res_0x7f117859));
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f117880);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, strLJFF, new ACListenerS566S0100000_47(searchSynthesisBulletActivity, 1), (ButtonStyleController.TextColorType) null, 4, (Object) null);
        String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f11794b);
        Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
        duxAlertDialogBuilder.positiveButton(strLJFF2, new ALambdaS965S0100000_28(searchSynthesisBulletActivity, 1));
        duxAlertDialogBuilder.show();
        C2218641Blj.LJI(((SearchSynthesisBulletActivity) aLambdaS983S0100000_47.l0).d.LJIIIZ);
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS983S0100000_47 aLambdaS983S0100000_47, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(obj, "<unused var>");
        Intrinsics.checkNotNullParameter(obj2, "<unused var>");
        final DiskManagerActivity diskManagerActivity = (DiskManagerActivity) aLambdaS983S0100000_47.l0;
        diskManagerActivity.Y3();
        diskManagerActivity.y1 = false;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("TimeoutHandlerThread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "DiskManagerActivity_cleanCache_handler");
        final long longValue = ABManager.getInstance().getLongValue(true, "clean_cache_timeout_duration", 31744, 60000L);
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        final Ref.DoubleRef doubleRef = new Ref.DoubleRef();
        C2222011BrA.LIZ.getClass();
        doubleRef.element = C2222011BrA.LJFF;
        final Ref.DoubleRef doubleRef2 = new Ref.DoubleRef();
        Observable.just("").subscribeOn(Schedulers.io()).map(new AFunctionS478S0100000_47((Function1) new Function1<String, String>() { // from class: com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity$cleanCache$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:122:0x01d9  */
            /* JADX WARN: Removed duplicated region for block: B:124:0x01e5  */
            /* JADX WARN: Removed duplicated region for block: B:70:0x012c A[Catch: Exception -> 0x01bc, TRY_LEAVE, TryCatch #2 {Exception -> 0x01bc, blocks: (B:60:0x00f6, B:64:0x010d, B:65:0x0111, B:68:0x011c, B:70:0x012c), top: B:136:0x011c }] */
            /* JADX WARN: Removed duplicated region for block: B:72:0x0135  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x0137  */
            /* JADX WARN: Removed duplicated region for block: B:74:0x0138  */
            /* JADX WARN: Removed duplicated region for block: B:81:0x015f A[Catch: Exception -> 0x01b4, TryCatch #7 {Exception -> 0x01b4, blocks: (B:79:0x014d, B:81:0x015f, B:83:0x0172, B:87:0x017b, B:88:0x017f, B:90:0x0185, B:92:0x018b, B:96:0x0194, B:97:0x0198, B:99:0x019e, B:101:0x01a4), top: B:146:0x014d }] */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ java.lang.String invoke(java.lang.String r28) {
                /*
                    Method dump skipped, instructions count: 578
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity$cleanCache$1.invoke(java.lang.Object):java.lang.Object");
            }
        }, 13)).timeout(ABManager.getInstance().getLongValue(true, "clean_cache_wait_duration", 31744, 5L), TimeUnit.MINUTES).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS519S0200000_47(diskManagerActivity, pthreadHandlerThreadV2, 28), 24), new AConsumerS134S0100000_47((Function1) new ALambdaS269S0300000_47(booleanRef, pthreadHandlerThreadV2, diskManagerActivity, 12), 24));
        if (!C342801Ep.LIZ) {
            C2222011BrA.LIZLLL = 0.0d;
            C2222011BrA.LJ = 0.0d;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS983S0100000_47 r15, java.lang.Object r16, java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS983S0100000_47.invoke$2(kotlin.jvm.internal.ALambdaS983S0100000_47, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS983S0100000_47 aLambdaS983S0100000_47, Object obj, Object obj2) {
        Object obj3;
        ((Number) obj).intValue();
        C2221531BqO c2221531BqO = (C2221531BqO) obj2;
        UtilsKt$traceTime$1$1 utilsKt$traceTime$1$1 = new UtilsKt$traceTime$1$1(System.currentTimeMillis());
        if (((GkFSChunkReader) aLambdaS983S0100000_47.l0).LIZLLL.get(c2221531BqO.LIZ) == null) {
            GkFSChunkReader gkFSChunkReader = (GkFSChunkReader) aLambdaS983S0100000_47.l0;
            try {
                GkFSChunkStorageInfo gkFSChunkStorageInfoLIZIZ = GkFSChunkStorage.LIZIZ(c2221531BqO.LIZ);
                InputStream inputStreamInvoke = gkFSChunkStorageInfoLIZIZ.LIZLLL.invoke();
                Throwable th = null;
                try {
                    C2221321Bq3 c2221321Bq3LIZ = C2221301Bq1.LIZ(gkFSChunkStorageInfoLIZIZ.LJIIIIZZ, inputStreamInvoke);
                    CloseableKt.closeFinally(inputStreamInvoke, null);
                    gkFSChunkReader.LIZLLL.putIfAbsent(c2221531BqO.LIZ, TuplesKt.to(gkFSChunkStorageInfoLIZIZ, c2221321Bq3LIZ));
                    Result.m1866constructorimpl(gkFSChunkStorageInfoLIZIZ);
                    obj3 = gkFSChunkStorageInfoLIZIZ;
                } finally {
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.gkfs.io.GkFSChunkReader$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
                obj3 = objCreateFailure;
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj3);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("read chunk content failed, cause by ");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                String strRelease = StringBuilderCache.release(sb);
                ((GkFSChunkReader) aLambdaS983S0100000_47.l0).LIZJ(0, strRelease, new IOException(strRelease, thM1869exceptionOrNullimpl));
            }
            Result.m1865boximpl(obj3);
        }
        ((GkFSChunkReader) aLambdaS983S0100000_47.l0).LJ.LIZJ += ((Number) utilsKt$traceTime$1$1.invoke()).longValue();
        ((GkFSChunkReader) aLambdaS983S0100000_47.l0).LJ.LIZIZ += ((Number) utilsKt$traceTime$1$1.invoke()).longValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS983S0100000_47 aLambdaS983S0100000_47, Object obj, Object obj2) {
        View viewRealView;
        String url;
        IKitViewService kitView;
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        BulletContainerView bulletContainerView = ((SearchSynthesisBulletActivity) aLambdaS983S0100000_47.l0).getBulletContainerView();
        WebView webView = null;
        if (bulletContainerView != null && (kitView = bulletContainerView.getKitView()) != null) {
            viewRealView = kitView.realView();
        } else {
            viewRealView = null;
        }
        if (viewRealView instanceof WebView) {
            webView = (WebView) viewRealView;
        }
        if (SearchWebTranscodingOptimizeEnableAB.LIZ()) {
            String curUserId = ((SearchSynthesisBulletActivity) aLambdaS983S0100000_47.l0).r4().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
            if (webView == null || (url = webView.getUrl()) == null) {
                url = "";
            }
            if (url.length() != 0) {
                Set<String> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(C2218311BlC.LIZJ(curUserId));
                mutableSet.add(url);
                Keva repo = Keva.getRepo("keva_transcode");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("key_transcode_user_close_urls");
                sb.append(curUserId);
                repo.storeStringSet(StringBuilderCache.release(sb), mutableSet);
            }
            if (!SearchLandingPageOptimize.LIZ()) {
                ((SearchSynthesisBulletActivity) aLambdaS983S0100000_47.l0).d.LJIL = false;
            }
        }
        ((SearchSynthesisBulletActivity) aLambdaS983S0100000_47.l0).d.LJIIL = true;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) aLambdaS983S0100000_47.l0;
        C2218281Bl9 c2218281Bl9 = searchSynthesisBulletActivity.d;
        c2218281Bl9.LJIILL = false;
        c2218281Bl9.LJIJJLI = true;
        c2218281Bl9.LJIILJJIL = false;
        searchSynthesisBulletActivity.l5();
        if (webView != null) {
            webView.reload();
        }
        TranscodeDialog transcodeDialog = TranscodeDialog.LIZ;
        SearchSynthesisBulletActivity context = (SearchSynthesisBulletActivity) aLambdaS983S0100000_47.l0;
        transcodeDialog.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        DuxToast.showText(context, "当前页已退出阅读模式");
        JSONObject jSONObject = ((SearchSynthesisBulletActivity) aLambdaS983S0100000_47.l0).d.LJIIIZ;
        if (jSONObject != null) {
            TranscodeMoreOptionsItemClickEvent transcodeMoreOptionsItemClickEvent = new TranscodeMoreOptionsItemClickEvent();
            transcodeMoreOptionsItemClickEvent.LJIL(jSONObject.optString("search_id"));
            transcodeMoreOptionsItemClickEvent.LJJ(jSONObject.optString("search_result_id"));
            transcodeMoreOptionsItemClickEvent.LJJI(C2218641Blj.LIZ(jSONObject));
            transcodeMoreOptionsItemClickEvent.appendCustomParams("close_change", "close_page");
            transcodeMoreOptionsItemClickEvent.appendCustomParams("toutiao_web_function_type", "transcode_off");
            transcodeMoreOptionsItemClickEvent.post();
        }
        dialog.dismiss();
        return Unit.INSTANCE;
    }
}
