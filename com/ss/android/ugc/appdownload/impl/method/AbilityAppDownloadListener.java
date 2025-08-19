package com.ss.android.ugc.appdownload.impl.method;

import X.AbstractC19763812Ef;
import X.C1122090fCG;
import X.C19590611e1;
import X.C19590711e2;
import X.C19763712Ee;
import X.C19764012Eh;
import X.C709802j7;
import X.C8298035x;
import X.InterfaceC19763412Eb;
import X.InterfaceC19763612Ed;
import X.InterfaceC19764512Em;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventListener;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.appdownload.api.AppDownloadServiceManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.diversion.api.IDiversionAppService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.util.Arrays;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AbilityAppDownloadListener extends AbsAppDownloadEventListener implements IDownloadListener {
    public final CompletionBlock<InterfaceC19763612Ed> a;
    public final boolean b;
    public final InterfaceC19763412Eb c;
    public String d;
    public Float e;
    public final C19764012Eh f;

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstStart(DownloadInfo downloadInfo) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstSuccess(DownloadInfo downloadInfo) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventListener, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    public final String getNotifyProcessName() throws Throwable {
        String strLIZ = C709802j7.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getCurrentProcessName(...)");
        return strLIZ;
    }

    public final void LIZ(DownloadInfo downloadInfo) {
        if (this.e == null && downloadInfo != null && downloadInfo.getExtra() != null) {
            Float fLIZ = C1122090fCG.LIZ(downloadInfo);
            if (fLIZ == null) {
                fLIZ = Float.valueOf(-1.0f);
            }
            this.e = fLIZ;
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPrepare(DownloadInfo downloadInfo) {
        LIZ(downloadInfo);
        C19764012Eh c19764012Eh = this.f;
        if (c19764012Eh != null) {
            c19764012Eh.LIZIZ = Long.valueOf(System.currentTimeMillis());
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.appdownload.impl.method.AbilityAppDownloadListener$onSuccessed$2", f = "AbilityAppDownloadListener.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.appdownload.impl.method.AbilityAppDownloadListener$onSuccessed$2, reason: invalid class name */
    /* loaded from: classes19.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ DownloadInfo $entity;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DownloadInfo downloadInfo, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$entity = downloadInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$entity, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                DownloadInfo downloadInfo = this.$entity;
                if (downloadInfo != null) {
                    AppDownloadServiceManager.INSTANCE.getAppDownloadService().startInstall(downloadInfo.getId());
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onCanceled(DownloadInfo downloadInfo) throws JSONException {
        Integer numValueOf;
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        if (downloadInfo != null) {
            numValueOf = Integer.valueOf(downloadInfo.getId());
        } else {
            numValueOf = null;
        }
        jSONObject.put("id", String.valueOf(numValueOf));
        jSONObject.put("status", "download_canceled");
        EventCenter.enqueueEvent(new Event("ability_download_app_event", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
        C19763712Ee.LJI(downloadInfo, null, "download_canceled");
        C19764012Eh c19764012Eh = this.f;
        if (c19764012Eh != null) {
            AbstractC19763812Ef.LJ(AbstractC19763812Ef.LIZLLL(c19764012Eh, downloadInfo, "download_canceled", null, 4));
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPause(DownloadInfo downloadInfo) throws JSONException {
        Integer numValueOf;
        LIZ(downloadInfo);
        float fLIZ = C19590711e2.LIZ(downloadInfo);
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        if (downloadInfo != null) {
            numValueOf = Integer.valueOf(downloadInfo.getId());
        } else {
            numValueOf = null;
        }
        jSONObject.put("id", String.valueOf(numValueOf));
        jSONObject.put("status", "download_paused");
        Object[] objArr = new Object[1];
        Float f = this.e;
        if (f != null && f.floatValue() >= 0.0f) {
            fLIZ = C19590611e1.LIZ(fLIZ, f.floatValue());
        }
        objArr[0] = Float.valueOf(fLIZ);
        String str = String.format("%.6f", Arrays.copyOf(objArr, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        jSONObject.put("float_progress", str);
        EventCenter.enqueueEvent(new Event("ability_download_app_event", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
        C19763712Ee.LJI(downloadInfo, null, "download_paused");
        C19764012Eh c19764012Eh = this.f;
        if (c19764012Eh != null) {
            AbstractC19763812Ef.LJ(AbstractC19763812Ef.LIZLLL(c19764012Eh, downloadInfo, "download_paused", null, 4));
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onStart(DownloadInfo downloadInfo) throws JSONException {
        Integer numValueOf;
        LIZ(downloadInfo);
        InterfaceC19763612Ed interfaceC19763612Ed = (InterfaceC19763612Ed) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC19763612Ed.class);
        if (downloadInfo != null) {
            numValueOf = Integer.valueOf(downloadInfo.getId());
        } else {
            numValueOf = null;
        }
        String strValueOf = String.valueOf(numValueOf);
        this.d = strValueOf;
        interfaceC19763612Ed.setId(strValueOf);
        CompletionBlock.DefaultImpls.onSuccess$default(this.a, interfaceC19763612Ed, null, 2, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", this.d);
        jSONObject.put("status", "download_start");
        EventCenter.enqueueEvent(new Event("ability_download_app_event", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
        C19763712Ee.LJI(downloadInfo, null, "download_start");
        C19764012Eh c19764012Eh = this.f;
        if (c19764012Eh != null) {
            c19764012Eh.LIZLLL = downloadInfo;
            AbstractC19763812Ef.LJ(AbstractC19763812Ef.LIZLLL(c19764012Eh, downloadInfo, "download_start", null, 4));
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onProgress(DownloadInfo downloadInfo) throws JSONException {
        Integer numValueOf;
        Long lValueOf;
        LIZ(downloadInfo);
        float fLIZ = C19590711e2.LIZ(downloadInfo);
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        Long lValueOf2 = null;
        if (downloadInfo != null) {
            numValueOf = Integer.valueOf(downloadInfo.getId());
        } else {
            numValueOf = null;
        }
        jSONObject.put("id", String.valueOf(numValueOf));
        if (downloadInfo != null) {
            lValueOf = Long.valueOf(downloadInfo.getCurBytes());
        } else {
            lValueOf = null;
        }
        jSONObject.put("current_bytes", String.valueOf(lValueOf));
        if (downloadInfo != null) {
            lValueOf2 = Long.valueOf(downloadInfo.getTotalBytes());
        }
        jSONObject.put("total_bytes", String.valueOf(lValueOf2));
        jSONObject.put("status", "download_active");
        Object[] objArr = new Object[1];
        Float f = this.e;
        if (f != null && f.floatValue() >= 0.0f) {
            fLIZ = C19590611e1.LIZ(fLIZ, f.floatValue());
        }
        objArr[0] = Float.valueOf(fLIZ);
        String str = String.format("%.6f", Arrays.copyOf(objArr, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        jSONObject.put("float_progress", str);
        EventCenter.enqueueEvent(new Event("ability_download_app_event", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onSuccessed(DownloadInfo downloadInfo) throws JSONException {
        Integer numValueOf;
        String packageName;
        Map<String, ? extends Object> map;
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        if (downloadInfo != null) {
            numValueOf = Integer.valueOf(downloadInfo.getId());
        } else {
            numValueOf = null;
        }
        jSONObject.put("id", String.valueOf(numValueOf));
        jSONObject.put("status", "download_finished");
        EventCenter.enqueueEvent(new Event("ability_download_app_event", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
        if (downloadInfo != null && downloadInfo.isAutoInstall()) {
            try {
                Map<String, Object> ugRouteOutCustomsInfo = this.c.getUgRouteOutCustomsInfo();
                if (ugRouteOutCustomsInfo != null && !ugRouteOutCustomsInfo.isEmpty()) {
                    String strValueOf = String.valueOf(ugRouteOutCustomsInfo.get("cert_id"));
                    Object obj = ugRouteOutCustomsInfo.get("biz_report_params");
                    if (obj instanceof Map) {
                        map = (Map) obj;
                    } else {
                        map = null;
                    }
                    RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertIdOnce(strValueOf, map, null);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.app5.im.met.abi2", "norouou", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (this.b && !ActivityStack.isAppBackGround()) {
            IDiversionAppService.LIZ.getClass();
            IDiversionAppService iDiversionAppServiceLIZ = C8298035x.LIZ();
            if (downloadInfo == null || (packageName = downloadInfo.getPackageName()) == null) {
                packageName = "";
            }
            if (!iDiversionAppServiceLIZ.LIZIZ(packageName)) {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass2(downloadInfo, null), 3, null);
            }
        }
        C19763712Ee.LJI(downloadInfo, null, "download_finished");
        C19764012Eh c19764012Eh = this.f;
        if (c19764012Eh != null) {
            c19764012Eh.LIZLLL = downloadInfo;
            AbstractC19763812Ef.LJ(AbstractC19763812Ef.LIZLLL(c19764012Eh, downloadInfo, "download_finished", null, 4));
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) throws JSONException {
        Integer numValueOf;
        Integer numValueOf2;
        String message;
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        String extraInfo = null;
        if (downloadInfo != null) {
            numValueOf = Integer.valueOf(downloadInfo.getId());
        } else {
            numValueOf = null;
        }
        jSONObject.put("id", String.valueOf(numValueOf));
        jSONObject.put("status", "download_failed");
        EventCenter.enqueueEvent(new Event("ability_download_app_event", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
        C19763712Ee.LJI(downloadInfo, baseException, "download_failed");
        C19764012Eh c19764012Eh = this.f;
        if (c19764012Eh != null) {
            EventMapBuilder eventMapBuilderLIZLLL = AbstractC19763812Ef.LIZLLL(c19764012Eh, downloadInfo, "download_failed", null, 4);
            if (baseException != null) {
                numValueOf2 = Integer.valueOf(baseException.getErrorCode());
            } else {
                numValueOf2 = null;
            }
            eventMapBuilderLIZLLL.appendParam("error_code", numValueOf2);
            if (baseException != null) {
                message = baseException.getMessage();
            } else {
                message = null;
            }
            eventMapBuilderLIZLLL.appendParam("error_msg", message);
            if (baseException != null) {
                extraInfo = baseException.getExtraInfo();
            }
            eventMapBuilderLIZLLL.appendParam("error_extra", extraInfo);
            AbstractC19763812Ef.LJ(eventMapBuilderLIZLLL);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0146  */
    @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventListener, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAppInstalled(android.content.Context r13, java.lang.String r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.appdownload.impl.method.AbilityAppDownloadListener.onAppInstalled(android.content.Context, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.12Eh] */
    public AbilityAppDownloadListener(CompletionBlock<InterfaceC19763612Ed> callback, boolean z, final InterfaceC19763412Eb params) {
        C19764012Eh c19764012Eh;
        String pkg_name;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = callback;
        this.b = z;
        this.c = params;
        if (ABManager.getInstance().getBooleanValue(true, "apk_download_common_mob", 31744, false) && (pkg_name = params.getPkg_name()) != null && LoaderUtil.INSTANCE.isNotNullOrEmpty(pkg_name)) {
            c19764012Eh = new AbstractC19763812Ef(params) { // from class: X.12Eh
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(params);
                    Intrinsics.checkNotNullParameter(params, "param");
                }
            };
        } else {
            c19764012Eh = null;
        }
        this.f = c19764012Eh;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventListener, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    public final void onAppInstallError(int i, String str, String str2, String str3) {
        super.onAppInstallError(i, str, str2, str3);
        C19764012Eh c19764012Eh = this.f;
        if ((c19764012Eh instanceof InterfaceC19764512Em) && c19764012Eh != null) {
            c19764012Eh.LIZJ(i, str2);
        }
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventListener, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    public void onAppDownloadEvent(int i, String str, int i2, long j) {
        super.onAppDownloadEvent(i, str, i2, j);
        if (i == 1) {
            C19764012Eh c19764012Eh = this.f;
            if ((c19764012Eh instanceof InterfaceC19764512Em) && c19764012Eh != null) {
                c19764012Eh.LIZIZ(str);
            }
        }
    }
}
