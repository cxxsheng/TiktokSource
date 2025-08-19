package com.ss.android.ugc.appdownload.impl.method;

import X.AbstractC19764712Eo;
import X.C1122090fCG;
import X.C19590611e1;
import X.C19590711e2;
import X.C19765112Es;
import X.InterfaceC19764612En;
import X.InterfaceC19764812Ep;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.appdownload.impl.settings.DownloaderControllerConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AbilityGetDownloadAppListMethodIDL extends AbstractC19764712Eo {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(47));

    @DebugMetadata(c = "com.ss.android.ugc.appdownload.impl.method.AbilityGetDownloadAppListMethodIDL$handle$1", f = "AbilityGetDownloadAppListMethodIDL.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.appdownload.impl.method.AbilityGetDownloadAppListMethodIDL$handle$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CompletionBlock<InterfaceC19764812Ep> $callback;
        public final /* synthetic */ List<String> $sceneList;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CompletionBlock<InterfaceC19764812Ep> completionBlock, List<String> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$callback = completionBlock;
            this.$sceneList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbilityGetDownloadAppListMethodIDL.this.new AnonymousClass1(this.$callback, this.$sceneList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            JSONObject jSONObject;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Downloader downloader = Downloader.getInstance((Context) AbilityGetDownloadAppListMethodIDL.this.d.getValue());
                List<DownloadInfo> allDownloadInfo = downloader.getAllDownloadInfo();
                InterfaceC19764812Ep interfaceC19764812Ep = (InterfaceC19764812Ep) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC19764812Ep.class);
                if (allDownloadInfo != null && allDownloadInfo.size() != 0) {
                    List<String> list = this.$sceneList;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : allDownloadInfo) {
                        if (list.contains(((DownloadInfo) obj2).getMonitorScene())) {
                            arrayList.add(obj2);
                        }
                    }
                    AbilityGetDownloadAppListMethodIDL abilityGetDownloadAppListMethodIDL = AbilityGetDownloadAppListMethodIDL.this;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        DownloadInfo downloadInfo = (DownloadInfo) it.next();
                        InterfaceC19764612En interfaceC19764612En = (InterfaceC19764612En) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC19764612En.class);
                        try {
                            jSONObject = new JSONObject(downloadInfo.getExtra());
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.app5.im.met.AbilityGetDownloadAppListMethodIDL$handle$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                            jSONObject = new JSONObject();
                        }
                        interfaceC19764612En.setId(String.valueOf(downloadInfo.getId()));
                        interfaceC19764612En.setLogExtra(jSONObject.optString("log_extra"));
                        interfaceC19764612En.setOpenUrl(jSONObject.optString("open_url"));
                        interfaceC19764612En.setDownloadUrl(downloadInfo.getUrl());
                        interfaceC19764612En.setPackageName(downloadInfo.getPackageName());
                        interfaceC19764612En.setAppName(downloadInfo.getTitle());
                        interfaceC19764612En.setAppIcon(downloadInfo.getIconUrl());
                        interfaceC19764612En.setStatus(Boxing.boxInt(downloadInfo.getStatus()));
                        interfaceC19764612En.setTotalBytes(Boxing.boxLong(downloadInfo.getTotalBytes()));
                        interfaceC19764612En.setCurrentBytes(Boxing.boxLong(downloadInfo.getCurBytes()));
                        long j = 1000;
                        interfaceC19764612En.setDownloadStartTime(Boxing.boxLong(downloadInfo.getDownloadStartTimeStamp() / j));
                        interfaceC19764612En.setInstalledTime(Boxing.boxLong(downloadInfo.getInstalledTimeStamp() / j));
                        interfaceC19764612En.setProgress(Boxing.boxInt(downloadInfo.getDownloadProcess()));
                        interfaceC19764612En.setCanResume(Boxing.boxBoolean(downloader.canResume(downloadInfo.getId())));
                        interfaceC19764612En.setMonitorScene(downloadInfo.getMonitorScene());
                        Object[] objArr = new Object[1];
                        Intrinsics.checkNotNull(downloadInfo);
                        abilityGetDownloadAppListMethodIDL.getClass();
                        float fLIZ = C19590711e2.LIZ(downloadInfo);
                        Float fLIZ2 = C1122090fCG.LIZ(downloadInfo);
                        if (fLIZ2 != null && fLIZ2.floatValue() >= 0.0f) {
                            fLIZ = C19590611e1.LIZ(fLIZ, fLIZ2.floatValue());
                        }
                        objArr[0] = Boxing.boxFloat(fLIZ);
                        String str = String.format("%.6f", Arrays.copyOf(objArr, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        interfaceC19764612En.setFloatProgress(str);
                        arrayList2.add(interfaceC19764612En);
                    }
                    interfaceC19764812Ep.setInfos(arrayList2);
                    CompletionBlock.DefaultImpls.onSuccess$default(this.$callback, interfaceC19764812Ep, null, 2, null);
                    return Unit.INSTANCE;
                }
                CompletionBlock.DefaultImpls.onSuccess$default(this.$callback, interfaceC19764812Ep, null, 2, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        DownloaderControllerConfig downloaderControllerConfig = C19765112Es.LIZ;
        SettingsManager settingsManager = SettingsManager.getInstance();
        DownloaderControllerConfig downloaderControllerConfig2 = C19765112Es.LIZ;
        DownloaderControllerConfig downloaderControllerConfig3 = (DownloaderControllerConfig) settingsManager.getValueSafely("downloader_controller_config", DownloaderControllerConfig.class, downloaderControllerConfig2);
        if (downloaderControllerConfig3 != null) {
            downloaderControllerConfig2 = downloaderControllerConfig3;
        }
        List<String> monitorList = downloaderControllerConfig2.getMonitorList();
        if (monitorList == null || monitorList.isEmpty()) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "monitor scene list is null", null, 4, null);
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(callback, monitorList, null), 3, null);
        }
    }
}
