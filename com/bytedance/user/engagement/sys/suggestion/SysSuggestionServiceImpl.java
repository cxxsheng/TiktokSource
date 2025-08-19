package com.bytedance.user.engagement.sys.suggestion;

import X.C0I03;
import X.C0I0D;
import X.C0I0E;
import X.C0I0G;
import X.C0I0H;
import X.C0I0J;
import X.C0I0K;
import X.C0I0L;
import X.C404620Fmz;
import X.C463080Hz5;
import X.C463110Hz8;
import X.C463140HzB;
import X.C463390Hza;
import X.C463400Hzb;
import X.C463450Hzg;
import X.C463680I0d;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.suggestion.oppo.card.BaseCardStrategy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.user.engagement.common.service.SettingsServiceImpl;
import com.bytedance.user.engagement.common.settings.OnlineSettings;
import com.bytedance.user.engagement.common.utils.GsonUtils;
import com.bytedance.user.engagement.service.SysSuggestionService;
import com.bytedance.user.engagement.service.model.ReportAction;
import com.bytedance.user.engagement.service.model.ServiceCard;
import com.bytedance.user.engagement.service.model.ServiceCardLifecycle;
import com.bytedance.user.engagement.sys.suggestion.service.impl.DeviceRegisterServiceImpl;
import com.bytedance.user.engagement.sys.suggestion.service.impl.SysSuggestionChannelManagerServiceImpl;
import com.ss.android.common.util.ToolUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class SysSuggestionServiceImpl implements SysSuggestionService {
    public static final SysSuggestionServiceImpl INSTANCE = new SysSuggestionServiceImpl();
    public static final AtomicBoolean mStartEd = new AtomicBoolean(false);

    @Override // com.bytedance.user.engagement.service.SysSuggestionService
    public String getSecUid() {
        try {
            String strLIZ = C463450Hzg.LIZ();
            if (TextUtils.isEmpty(strLIZ)) {
                return SettingsServiceImpl.LIZ.LIZ().LLLIIL();
            }
            return strLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.us.eng1.sys6.sug.SysSuggestionServiceImpl", "getSecUid", "java/lang/Exception", ProfileManager.VERSION);
            C463080Hz5.LIZJ("SysSuggestionServiceImpl", Intrinsics.stringPlus("runWithCatch error occurred: ", e.getMessage()), e);
            EnsureManager.ensureNotReachHere(e, Intrinsics.stringPlus("SysSuggestionServiceImpl", e.getMessage()));
            return null;
        }
    }

    @Override // com.bytedance.user.engagement.service.SysSuggestionService
    public void init() {
        try {
            if (!ToolUtils.isMainProcess(C463110Hz8.LIZIZ())) {
                C463080Hz5.LIZ("SysSuggestionServiceImpl", "[init]cur is not main process,do nothing");
            } else {
                SysSuggestionChannelManagerServiceImpl.LIZ.LIZLLL();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.us.eng1.sys6.sug.SysSuggestionServiceImpl", "in", "java/lang/Exception", ProfileManager.VERSION);
            C463080Hz5.LIZJ("SysSuggestionServiceImpl", Intrinsics.stringPlus("runWithCatch error occurred: ", e.getMessage()), e);
            EnsureManager.ensureNotReachHere(e, Intrinsics.stringPlus("SysSuggestionServiceImpl", e.getMessage()));
        }
    }

    @Override // com.bytedance.user.engagement.service.SysSuggestionService
    public JSONObject getCardSuggestionDonationData(HashMap<String, String> requestParams) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        try {
            return C463390Hza.LIZ.LIZIZ(requestParams);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.us.eng1.sys6.sug.SysSuggestionServiceImpl", "gcarsug2dond", "java/lang/Exception", ProfileManager.VERSION);
            C463080Hz5.LIZJ("SysSuggestionServiceImpl", Intrinsics.stringPlus("runWithCatch error occurred: ", e.getMessage()), e);
            EnsureManager.ensureNotReachHere(e, Intrinsics.stringPlus("SysSuggestionServiceImpl", e.getMessage()));
            return null;
        }
    }

    @Override // com.bytedance.user.engagement.service.SysSuggestionService
    public boolean isSysSuggestionEnable(SysSuggestionService.SuggestionType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            return SysSuggestionChannelManagerServiceImpl.LIZ.LJ(type);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.us.eng1.sys6.sug.SysSuggestionServiceImpl", "isSysSuggestionEnable", "java/lang/Exception", ProfileManager.VERSION);
            C463080Hz5.LIZJ("SysSuggestionServiceImpl", Intrinsics.stringPlus("runWithCatch error occurred: ", e.getMessage()), e);
            EnsureManager.ensureNotReachHere(e, Intrinsics.stringPlus("SysSuggestionServiceImpl", e.getMessage()));
            return false;
        }
    }

    @Override // com.bytedance.user.engagement.service.SysSuggestionService
    public void sendEvent(C404620Fmz event) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            SysSuggestionChannelManagerServiceImpl.LIZ.LJFF(event);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.us.eng1.sys6.sug.SysSuggestionServiceImpl", "sene", "java/lang/Exception", ProfileManager.VERSION);
            C463080Hz5.LIZJ("SysSuggestionServiceImpl", Intrinsics.stringPlus("runWithCatch error occurred: ", e.getMessage()), e);
            EnsureManager.ensureNotReachHere(e, Intrinsics.stringPlus("SysSuggestionServiceImpl", e.getMessage()));
        }
    }

    @Override // com.bytedance.user.engagement.service.SysSuggestionService
    public boolean isServiceEnable(String serviceName) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        try {
            SysSuggestionChannelManagerServiceImpl sysSuggestionChannelManagerServiceImpl = SysSuggestionChannelManagerServiceImpl.LIZ;
            Iterator it = SysSuggestionChannelManagerServiceImpl.LIZIZ().iterator();
            if (it.hasNext()) {
                return ((C0I03) it.next()).isServiceEnable(serviceName);
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.us.eng1.sys6.sug.SysSuggestionServiceImpl", "isServiceEnable", "java/lang/Exception", ProfileManager.VERSION);
            C463080Hz5.LIZJ("SysSuggestionServiceImpl", Intrinsics.stringPlus("runWithCatch error occurred: ", e.getMessage()), e);
            EnsureManager.ensureNotReachHere(e, Intrinsics.stringPlus("SysSuggestionServiceImpl", e.getMessage()));
            return false;
        }
    }

    @Override // com.bytedance.user.engagement.service.SysSuggestionService
    public C0I0L requestCardShowData(C463400Hzb messageBodyRequest) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(messageBodyRequest, "messageBodyRequest");
        try {
            C463080Hz5.LIZ("SysSuggestionServiceImpl", Intrinsics.stringPlus("[requestDonationData] CardInfo:", messageBodyRequest));
            C0I0L c0i0lLIZLLL = C463390Hza.LIZ.LIZLLL(messageBodyRequest);
            if (c0i0lLIZLLL == null) {
                strLIZIZ = null;
            } else {
                strLIZIZ = GsonUtils.LIZIZ(c0i0lLIZLLL);
            }
            C463080Hz5.LIZ("SysSuggestionServiceImpl", Intrinsics.stringPlus("[requestDonationData] messageBody: ", strLIZIZ));
            return c0i0lLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.us.eng1.sys6.sug.SysSuggestionServiceImpl", "requestCardShowData", "java/lang/Exception", ProfileManager.VERSION);
            C463080Hz5.LIZJ("SysSuggestionServiceImpl", Intrinsics.stringPlus("runWithCatch error occurred: ", e.getMessage()), e);
            EnsureManager.ensureNotReachHere(e, Intrinsics.stringPlus("SysSuggestionServiceImpl", e.getMessage()));
            return null;
        }
    }

    @Override // com.bytedance.user.engagement.service.SysSuggestionService
    public void setServiceCardConfiguration(C0I0G configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        try {
            configuration.LIZIZ();
            C0I0J provider = new C0I0K() { // from class: X.0I0J
            };
            SysSuggestionChannelManagerServiceImpl sysSuggestionChannelManagerServiceImpl = SysSuggestionChannelManagerServiceImpl.LIZ;
            Intrinsics.checkNotNullParameter(provider, "provider");
            Iterator it = SysSuggestionChannelManagerServiceImpl.LIZIZ().iterator();
            while (it.hasNext()) {
                ((C0I03) it.next()).setFeatureProvider(provider);
            }
            configuration.LIZ();
            C463680I0d lifecycleCallback = new C0I0D() { // from class: X.0I0d
                @Override // X.C0I0D
                public void onLifecycleEvent(ServiceCardLifecycle lifecycle, ServiceCard serviceCard, JSONObject jSONObject) throws JSONException {
                    Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                    Intrinsics.checkNotNullParameter(serviceCard, "serviceCard");
                    switch (C463650I0a.LIZ[lifecycle.ordinal()]) {
                        case 1:
                            C463690I0e.LIZJ(serviceCard, jSONObject);
                            return;
                        case 2:
                            String serviceId = serviceCard.getServiceId();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onCreate for serviceId = ");
                            sb.append(serviceId);
                            sb.append(", indexId = ");
                            sb.append(serviceCard.getIndexId());
                            C463150HzC.LIZ(4, "OppoSeedlingCard", StringBuilderCache.release(sb));
                            BaseCardStrategy baseCardStrategyLIZIZ = C463690I0e.LIZIZ(serviceCard);
                            if (baseCardStrategyLIZIZ != null) {
                                baseCardStrategyLIZIZ.LIZIZ(serviceCard, "on create");
                                return;
                            }
                            return;
                        case 3:
                            String serviceId2 = serviceCard.getServiceId();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onHide for  serviceId = ");
                            sb2.append(serviceId2);
                            sb2.append(", indexId = ");
                            sb2.append(serviceCard.getIndexId());
                            C463150HzC.LIZ(4, "OppoSeedlingCard", StringBuilderCache.release(sb2));
                            BaseCardStrategy baseCardStrategyLIZIZ2 = C463690I0e.LIZIZ(serviceCard);
                            if (baseCardStrategyLIZIZ2 != null) {
                                baseCardStrategyLIZIZ2.LIZLLL(serviceCard, jSONObject);
                                return;
                            }
                            return;
                        case 4:
                            String serviceId3 = serviceCard.getServiceId();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("onShow for  serviceId = ");
                            sb3.append(serviceId3);
                            sb3.append(", indexId = ");
                            sb3.append(serviceCard.getIndexId());
                            C463150HzC.LIZ(4, "OppoSeedlingCard", StringBuilderCache.release(sb3));
                            BaseCardStrategy baseCardStrategyLIZIZ3 = C463690I0e.LIZIZ(serviceCard);
                            if (baseCardStrategyLIZIZ3 != null) {
                                baseCardStrategyLIZIZ3.LJFF(serviceCard, jSONObject);
                                return;
                            }
                            return;
                        case 5:
                            return;
                        case 6:
                            String serviceId4 = serviceCard.getServiceId();
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("onUpdateData for  serviceId = ");
                            sb4.append(serviceId4);
                            sb4.append(", indexId = ");
                            sb4.append(serviceCard.getIndexId());
                            C463150HzC.LIZ(4, "OppoSeedlingCard", StringBuilderCache.release(sb4));
                            BaseCardStrategy baseCardStrategyLIZIZ4 = C463690I0e.LIZIZ(serviceCard);
                            if (baseCardStrategyLIZIZ4 != null) {
                                baseCardStrategyLIZIZ4.LIZJ(serviceCard, jSONObject);
                                return;
                            }
                            return;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                }
            };
            SysSuggestionChannelManagerServiceImpl sysSuggestionChannelManagerServiceImpl2 = SysSuggestionChannelManagerServiceImpl.LIZ;
            Intrinsics.checkNotNullParameter(lifecycleCallback, "lifecycleCallback");
            Iterator it2 = SysSuggestionChannelManagerServiceImpl.LIZIZ().iterator();
            while (it2.hasNext()) {
                ((C0I03) it2.next()).setServiceCardLifecycleCallback(lifecycleCallback);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.us.eng1.sys6.sug.SysSuggestionServiceImpl", "setServiceCardConfiguration", "java/lang/Exception", ProfileManager.VERSION);
            C463080Hz5.LIZJ("SysSuggestionServiceImpl", Intrinsics.stringPlus("runWithCatch error occurred: ", e.getMessage()), e);
            EnsureManager.ensureNotReachHere(e, Intrinsics.stringPlus("SysSuggestionServiceImpl", e.getMessage()));
        }
    }

    @DebugMetadata(c = "com.bytedance.user.engagement.sys.suggestion.SysSuggestionServiceImpl$startSuggestionInner$1", f = "SysSuggestionServiceImpl.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.user.engagement.sys.suggestion.SysSuggestionServiceImpl$startSuggestionInner$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ boolean $foreRequest;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$foreRequest = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$foreRequest, continuation);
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
                if (!this.$foreRequest) {
                    long jLIZIZ = SettingsServiceImpl.LIZ.LIZIZ().LJZI().LIZIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("delay ");
                    sb.append(jLIZIZ);
                    sb.append(" start for app status");
                    C463080Hz5.LIZ("SysSuggestionServiceImpl", StringBuilderCache.release(sb));
                    this.label = 1;
                    if (DelayKt.delay(jLIZIZ, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            C463080Hz5.LIZ("SysSuggestionServiceImpl", "start now");
            OnlineSettings onlineSettingsLIZIZ = SettingsServiceImpl.LIZ.LIZIZ();
            if (onlineSettingsLIZIZ.LJZI().LIZJ()) {
                C463390Hza.LIZ.LJ(this.$foreRequest);
            } else {
                C463080Hz5.LIZ("SysSuggestionServiceImpl", "[requestDonationData]not start client suggestion because settings of enableClientSuggestion is false");
            }
            if (onlineSettingsLIZIZ.LJZI().LJ()) {
                DeviceRegisterServiceImpl.LIZ.LJ();
            } else {
                C463080Hz5.LIZ("SysSuggestionServiceImpl", "[requestDonationData]not start cloud suggestion because settings of enableCloudSuggestion is false");
            }
            return Unit.INSTANCE;
        }
    }

    private final <T> T runWithCatch(T t2, Function0<? extends T> function0) {
        try {
            t2 = function0.invoke();
            return t2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.us.eng1.sys6.sug.SysSuggestionServiceImpl", "runWithCatch", "java/lang/Exception", ProfileManager.VERSION);
            C463080Hz5.LIZJ("SysSuggestionServiceImpl", Intrinsics.stringPlus("runWithCatch error occurred: ", e.getMessage()), e);
            EnsureManager.ensureNotReachHere(e, Intrinsics.stringPlus("SysSuggestionServiceImpl", e.getMessage()));
            return t2;
        }
    }

    @Override // com.bytedance.user.engagement.service.SysSuggestionService
    public void startSuggestion(C463140HzB deviceInfo, boolean z) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        try {
            INSTANCE.startSuggestionInner(deviceInfo, z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.us.eng1.sys6.sug.SysSuggestionServiceImpl", "startSuggestion", "java/lang/Exception", ProfileManager.VERSION);
            C463080Hz5.LIZJ("SysSuggestionServiceImpl", Intrinsics.stringPlus("runWithCatch error occurred: ", e.getMessage()), e);
            EnsureManager.ensureNotReachHere(e, Intrinsics.stringPlus("SysSuggestionServiceImpl", e.getMessage()));
        }
    }

    private final void startSuggestionInner(C463140HzB c463140HzB, boolean z) {
        if (!C463110Hz8.LIZ.LJFF(c463140HzB)) {
            C463080Hz5.LJ("SysSuggestionServiceImpl", "[startSuggestion]do nothing because injectDeviceInfo return false");
            return;
        }
        if (!z && !mStartEd.compareAndSet(false, true)) {
            C463080Hz5.LIZ("SysSuggestionServiceImpl", "has started is true and forceRequest is false,not invoke startSuggestion");
        } else if (!ToolUtils.isMainProcess(C463110Hz8.LIZIZ())) {
            C463080Hz5.LIZ("SysSuggestionServiceImpl", "not started suggestion because cur is not main process");
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(z, null), 2, null);
        }
    }

    @Override // com.bytedance.user.engagement.service.SysSuggestionService
    public void clearPicCache(String featureName, List<String> list) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        try {
            SysSuggestionChannelManagerServiceImpl sysSuggestionChannelManagerServiceImpl = SysSuggestionChannelManagerServiceImpl.LIZ;
            Iterator it = SysSuggestionChannelManagerServiceImpl.LIZIZ().iterator();
            while (it.hasNext()) {
                ((C0I03) it.next()).clearPicCache(featureName, list);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.us.eng1.sys6.sug.SysSuggestionServiceImpl", "clearPicCache", "java/lang/Exception", ProfileManager.VERSION);
            C463080Hz5.LIZJ("SysSuggestionServiceImpl", Intrinsics.stringPlus("runWithCatch error occurred: ", e.getMessage()), e);
            EnsureManager.ensureNotReachHere(e, Intrinsics.stringPlus("SysSuggestionServiceImpl", e.getMessage()));
        }
    }

    @Override // com.bytedance.user.engagement.service.SysSuggestionService
    public String convertUriWithCardInfo(ServiceCard card, String uriString) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(uriString, "uriString");
        try {
            SysSuggestionChannelManagerServiceImpl sysSuggestionChannelManagerServiceImpl = SysSuggestionChannelManagerServiceImpl.LIZ;
            Iterator it = SysSuggestionChannelManagerServiceImpl.LIZIZ().iterator();
            if (it.hasNext()) {
                return ((C0I03) it.next()).convertUriWithCardInfo(card, uriString);
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.us.eng1.sys6.sug.SysSuggestionServiceImpl", "convertUriWithCardInfo", "java/lang/Exception", ProfileManager.VERSION);
            C463080Hz5.LIZJ("SysSuggestionServiceImpl", Intrinsics.stringPlus("runWithCatch error occurred: ", e.getMessage()), e);
            EnsureManager.ensureNotReachHere(e, Intrinsics.stringPlus("SysSuggestionServiceImpl", e.getMessage()));
            return "";
        }
    }

    @Override // com.bytedance.user.engagement.service.SysSuggestionService
    public void dispatchCardClick(Uri uri, Bundle bundle) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        try {
            SysSuggestionChannelManagerServiceImpl sysSuggestionChannelManagerServiceImpl = SysSuggestionChannelManagerServiceImpl.LIZ;
            Iterator it = SysSuggestionChannelManagerServiceImpl.LIZIZ().iterator();
            if (it.hasNext()) {
                ((C0I03) it.next()).dispatchCardClick(uri, bundle);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.us.eng1.sys6.sug.SysSuggestionServiceImpl", "dispatchCardClick", "java/lang/Exception", ProfileManager.VERSION);
            C463080Hz5.LIZJ("SysSuggestionServiceImpl", Intrinsics.stringPlus("runWithCatch error occurred: ", e.getMessage()), e);
            EnsureManager.ensureNotReachHere(e, Intrinsics.stringPlus("SysSuggestionServiceImpl", e.getMessage()));
        }
    }

    @Override // com.bytedance.user.engagement.service.SysSuggestionService
    public void donation(JSONArray data, C0I0E c0i0e) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            if (SettingsServiceImpl.LIZ.LIZIZ().LJZI().LIZJ()) {
                SysSuggestionChannelManagerServiceImpl.LIZ.LIZ(data);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.us.eng1.sys6.sug.SysSuggestionServiceImpl", "donation", "java/lang/Exception", ProfileManager.VERSION);
            C463080Hz5.LIZJ("SysSuggestionServiceImpl", Intrinsics.stringPlus("runWithCatch error occurred: ", e.getMessage()), e);
            EnsureManager.ensureNotReachHere(e, Intrinsics.stringPlus("SysSuggestionServiceImpl", e.getMessage()));
        }
    }

    @Override // com.bytedance.user.engagement.service.SysSuggestionService
    public void onSysSuggestionClick(String schema, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        try {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SysSuggestionServiceImpl$onSysSuggestionClick$1$1(schema, jSONObject, null), 2, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.us.eng1.sys6.sug.SysSuggestionServiceImpl", "osys2sug2cl", "java/lang/Exception", ProfileManager.VERSION);
            C463080Hz5.LIZJ("SysSuggestionServiceImpl", Intrinsics.stringPlus("runWithCatch error occurred: ", e.getMessage()), e);
            EnsureManager.ensureNotReachHere(e, Intrinsics.stringPlus("SysSuggestionServiceImpl", e.getMessage()));
        }
    }

    @Override // com.bytedance.user.engagement.service.SysSuggestionService
    public void convertPicUrlToUri(String featureName, String url, C0I0H callback) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            SysSuggestionChannelManagerServiceImpl sysSuggestionChannelManagerServiceImpl = SysSuggestionChannelManagerServiceImpl.LIZ;
            Iterator it = SysSuggestionChannelManagerServiceImpl.LIZIZ().iterator();
            while (it.hasNext()) {
                ((C0I03) it.next()).convertPicUrlToUri(featureName, url, callback);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.us.eng1.sys6.sug.SysSuggestionServiceImpl", "convertPicUrlToUri", "java/lang/Exception", ProfileManager.VERSION);
            C463080Hz5.LIZJ("SysSuggestionServiceImpl", Intrinsics.stringPlus("runWithCatch error occurred: ", e.getMessage()), e);
            EnsureManager.ensureNotReachHere(e, Intrinsics.stringPlus("SysSuggestionServiceImpl", e.getMessage()));
        }
    }

    @Override // com.bytedance.user.engagement.service.SysSuggestionService
    public void reportSysSuggestionAction(ReportAction action, Uri schema, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(schema, "schema");
        try {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SysSuggestionServiceImpl$reportSysSuggestionAction$1$1(action, schema, jSONObject, null), 2, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.us.eng1.sys6.sug.SysSuggestionServiceImpl", "reportSysSuggestionAction", "java/lang/Exception", ProfileManager.VERSION);
            C463080Hz5.LIZJ("SysSuggestionServiceImpl", Intrinsics.stringPlus("runWithCatch error occurred: ", e.getMessage()), e);
            EnsureManager.ensureNotReachHere(e, Intrinsics.stringPlus("SysSuggestionServiceImpl", e.getMessage()));
        }
    }

    @Override // com.bytedance.user.engagement.service.SysSuggestionService
    public void updateCardUIData(ServiceCard card, JSONObject uiData, boolean z) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        try {
            SysSuggestionChannelManagerServiceImpl sysSuggestionChannelManagerServiceImpl = SysSuggestionChannelManagerServiceImpl.LIZ;
            Iterator it = SysSuggestionChannelManagerServiceImpl.LIZIZ().iterator();
            while (it.hasNext()) {
                ((C0I03) it.next()).updateCardUIData(card, uiData, z);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.us.eng1.sys6.sug.SysSuggestionServiceImpl", "updateCardUIData", "java/lang/Exception", ProfileManager.VERSION);
            C463080Hz5.LIZJ("SysSuggestionServiceImpl", Intrinsics.stringPlus("runWithCatch error occurred: ", e.getMessage()), e);
            EnsureManager.ensureNotReachHere(e, Intrinsics.stringPlus("SysSuggestionServiceImpl", e.getMessage()));
        }
    }
}
