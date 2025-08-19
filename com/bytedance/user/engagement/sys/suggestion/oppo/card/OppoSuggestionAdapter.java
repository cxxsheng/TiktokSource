package com.bytedance.user.engagement.sys.suggestion.oppo.card;

import X.AbstractC404640Fn1;
import X.C0HAY;
import X.C0HVS;
import X.C0HVT;
import X.C0HZS;
import X.C0I03;
import X.C0I04;
import X.C0I0D;
import X.C0I0E;
import X.C0I0H;
import X.C0I0I;
import X.C0I0K;
import X.C0I0Z;
import X.C404610Fmy;
import X.C404620Fmz;
import X.C404630Fn0;
import X.C447300HZd;
import X.C457210Hpc;
import X.C463080Hz5;
import X.C463110Hz8;
import X.C463450Hzg;
import X.C463470Hzi;
import X.C463480Hzj;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.PushImpl;
import com.bytedance.push.interfaze.IPushService$PushType;
import com.bytedance.push.third.PushChannelHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.common.service.SettingsServiceImpl;
import com.bytedance.user.engagement.common.utils.GsonUtils;
import com.bytedance.user.engagement.service.SysSuggestionService;
import com.bytedance.user.engagement.service.model.ServiceCard;
import com.bytedance.user.engagement.service.model.ServiceCardLifecycle;
import com.bytedance.user.engagement.sys.suggestion.helper.UgEvent;
import com.bytedance.user.engagement.sys.suggestion.oppo.card.util.FileProviderHelper;
import com.bytedance.user.engagement.sys.suggestion.service.impl.DeviceRegisterServiceImpl;
import com.bytedance.user.engagement.sys.suggestion.service.impl.SysSuggestionChannelManagerServiceImpl;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.file.FileShareHelper;
import com.oplus.pantanal.seedling.intelligent.IntelligentData;
import com.oplus.pantanal.seedling.update.ISeedlingDataUpdate;
import com.oplus.pantanal.seedling.util.SeedlingTool;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Triple;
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
import kotlinx.coroutines.GlobalScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class OppoSuggestionAdapter implements C0I03 {
    public static final OppoSuggestionAdapter INSTANCE = new OppoSuggestionAdapter();
    public static C463480Hzj deviceTokenModel = new C463480Hzj(SysSuggestionService.SuggestionType.OPPO_SYS, false, "", "opush sdk not init");
    public static C0I0K featureProvider;

    @Override // X.C0I03
    public void donation(JSONArray data, C0I0E c0i0e) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.C0I03
    public SysSuggestionService.SuggestionType getSuggestionType() {
        return SysSuggestionService.SuggestionType.OPPO_SYS;
    }

    @Override // X.C0I03
    public boolean isAvailable() {
        if (!C457210Hpc.LIZJ()) {
            C463080Hz5.LIZ("OppoSuggestionAdapter", "OppoSuggestionAdapter isAvailable: false");
            return false;
        }
        C463080Hz5.LIZ("OppoSuggestionAdapter", "OppoSuggestionAdapter isAvailable: true, depends on super check");
        return C463470Hzi.LIZ(this);
    }

    private final void notifyColdStartLoginStatus() throws JSONException {
        String strLIZ = C463450Hzg.LIZ();
        if (!TextUtils.isEmpty(strLIZ)) {
            sendEventToSDK(new C404610Fmy(null));
        } else {
            sendEventToSDK(new C404630Fn0(null));
        }
        if (strLIZ == null) {
            strLIZ = "";
        }
        C463080Hz5.LIZ("OppoSuggestionAdapter", Intrinsics.stringPlus("set latest secUid ", strLIZ));
        SettingsServiceImpl.LIZ.LIZ().LJJLIIIJJIZ(strLIZ);
    }

    @Override // X.C0I03
    public void init() throws JSONException {
        if (C457210Hpc.LIZJ()) {
            DeviceRegisterServiceImpl deviceRegisterServiceImpl = DeviceRegisterServiceImpl.LIZ;
            deviceRegisterServiceImpl.LIZ();
            SysSuggestionChannelManagerServiceImpl sysSuggestionChannelManagerServiceImpl = SysSuggestionChannelManagerServiceImpl.LIZ;
            C0I04.LIZ.LIZ(new C0I0I() { // from class: X.0I08
                @Override // X.C0I0I
                public void onEvent(UgEvent event, String str) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    int i = C0I0B.LIZ[event.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                SysSuggestionChannelManagerServiceImpl.LIZ.LJFF(new C404630Fn0(null));
                                return;
                            }
                            return;
                        }
                        SysSuggestionChannelManagerServiceImpl.LIZ.LJFF(new C404610Fmy(null));
                        return;
                    }
                    SysSuggestionChannelManagerServiceImpl sysSuggestionChannelManagerServiceImpl2 = SysSuggestionChannelManagerServiceImpl.LIZ;
                    sysSuggestionChannelManagerServiceImpl2.LJFF(new C404630Fn0(null));
                    sysSuggestionChannelManagerServiceImpl2.LJFF(new C404610Fmy(null));
                }
            });
            if (C457210Hpc.LIZIZ()) {
                deviceRegisterServiceImpl.LJ();
            }
        }
        notifyColdStartLoginStatus();
    }

    @Override // X.C0I03
    public C463480Hzj getDeviceToken(boolean z) {
        C463080Hz5.LIZ("OppoSuggestionAdapter", Intrinsics.stringPlus("getDeviceToken oppo token:", deviceTokenModel));
        return deviceTokenModel;
    }

    @Override // X.C0I03
    public void setFeatureProvider(C0I0K provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        featureProvider = provider;
    }

    @Override // X.C0I03
    public boolean isServiceEnable(String serviceName) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        boolean zIsSupportSeedlingCard = SeedlingTool.isSupportSeedlingCard(C463110Hz8.LIZIZ());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OppoSuggestionAdapter isServiceEnable serviceName:");
        sb.append(serviceName);
        sb.append("  the result is:");
        sb.append(zIsSupportSeedlingCard);
        C463080Hz5.LIZ("OppoSuggestionAdapter", StringBuilderCache.release(sb));
        return zIsSupportSeedlingCard;
    }

    @DebugMetadata(c = "com.bytedance.user.engagement.sys.suggestion.oppo.card.OppoSuggestionAdapter$updateCardUIData$1", f = "OppoSuggestionAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.user.engagement.sys.suggestion.oppo.card.OppoSuggestionAdapter$updateCardUIData$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ ServiceCard $serviceCard;
        public final /* synthetic */ JSONObject $uiData;
        public final /* synthetic */ boolean $updateAllHost;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ServiceCard serviceCard, JSONObject jSONObject, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$serviceCard = serviceCard;
            this.$uiData = jSONObject;
            this.$updateAllHost = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$serviceCard, this.$uiData, this.$updateAllHost, continuation);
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
                C463080Hz5.LIZ("OppoSuggestionAdapter", "OppoSuggestionAdapter updateCardUIData");
                ServiceCard card = this.$serviceCard;
                JSONObject data = this.$uiData;
                boolean z = this.$updateAllHost;
                Intrinsics.checkNotNullParameter(card, "card");
                Intrinsics.checkNotNullParameter(data, "data");
                String cardInfo = card.getCardInfo();
                if (cardInfo != null) {
                    SeedlingCard seedlingCardBuild = SeedlingCard.Companion.build(cardInfo);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SeedingCardNotifyHandler updateUIData, card:");
                    sb.append(card);
                    sb.append(" \t uiData:");
                    sb.append(data);
                    C463080Hz5.LIZ("OppoSuggestionAdapter", StringBuilderCache.release(sb));
                    if (z) {
                        ISeedlingDataUpdate.DefaultImpls.updateAllCardData$default(SeedlingTool.INSTANCE, seedlingCardBuild, data, null, 4, null);
                    } else {
                        ISeedlingDataUpdate.DefaultImpls.updateData$default(SeedlingTool.INSTANCE, seedlingCardBuild, data, null, 4, null);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // X.C0I03
    public void initDeviceToken(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C463080Hz5.LIZ("OppoSuggestionAdapter", "OppoSuggestionAdapter initDeviceToken");
        if (!C457210Hpc.LIZIZ()) {
            C463080Hz5.LJ("OppoSuggestionAdapter", "OppoSuggestionAdapter isCloudSuggestionEnable false");
            return;
        }
        PushImpl pushImpl = C447300HZd.LIZ;
        C0HVS c0hvs = new C0HVS(callback);
        IPushService$PushType iPushService$PushType = IPushService$PushType.OPPO;
        pushImpl.getClass();
        PushChannelHelper pushChannelHelperLJIIJJI = PushChannelHelper.LJIIJJI(C0HAY.LIZ);
        int type = iPushService$PushType.getType();
        pushChannelHelperLJIIJJI.getClass();
        C0HZS c0hzsLIZIZ = PushChannelHelper.LJIIJJI(C0HAY.LIZ).LIZIZ(type);
        if (c0hzsLIZIZ != null && (c0hzsLIZIZ instanceof C0HVT)) {
            ((C0HVT) c0hzsLIZIZ).setPushTokenListener(c0hvs);
        }
    }

    @Override // X.C0I03
    public void setServiceCardLifecycleCallback(C0I0D lifecycleCallback) {
        Intrinsics.checkNotNullParameter(lifecycleCallback, "lifecycleCallback");
        C463080Hz5.LIZ("OppoSuggestionAdapter", "OppoSuggestionAdapter setServiceCardLifecycleCallback");
        C0I0Z.LIZ = lifecycleCallback;
        synchronized (C0I0Z.LIZJ) {
            Iterator it = ((ArrayList) C0I0Z.LIZIZ).iterator();
            while (it.hasNext()) {
                Triple triple = (Triple) it.next();
                ServiceCardLifecycle serviceCardLifecycle = (ServiceCardLifecycle) triple.getFirst();
                ServiceCard serviceCard = (ServiceCard) triple.getSecond();
                JSONObject jSONObject = (JSONObject) triple.getThird();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SeedingCardLifeCycleProxy processCachedEvents，");
                sb.append(serviceCardLifecycle.name());
                sb.append(", SeedlingCard: ");
                sb.append((Object) GsonUtils.LIZIZ(serviceCard));
                C463080Hz5.LIZ("OppoSuggestionAdapter", StringBuilderCache.release(sb));
                lifecycleCallback.onLifecycleEvent(serviceCardLifecycle, serviceCard, jSONObject);
            }
            ((ArrayList) C0I0Z.LIZIZ).clear();
        }
    }

    @Override // X.C0I03
    public void sendEventToSDK(AbstractC404640Fn1 event) throws JSONException {
        IntelligentData intelligentData;
        Intrinsics.checkNotNullParameter(event, "event");
        if (C457210Hpc.LIZLLL() && C457210Hpc.LIZJ()) {
            if (event instanceof C404630Fn0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status", "logout");
                intelligentData = new IntelligentData(System.currentTimeMillis(), 16104, "USER_LOGINOUT_EVENT", jSONObject, null, null);
            } else if (event instanceof C404610Fmy) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("status", "login");
                intelligentData = new IntelligentData(System.currentTimeMillis(), 16104, "USER_LOGINOUT_EVENT", jSONObject2, null, null);
            } else {
                if (!(event instanceof C404620Fmz) || event.LIZIZ() == null || event.LIZJ() == null) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                Integer numLIZIZ = event.LIZIZ();
                Intrinsics.checkNotNull(numLIZIZ);
                int iIntValue = numLIZIZ.intValue();
                String strLIZJ = event.LIZJ();
                Intrinsics.checkNotNull(strLIZJ);
                intelligentData = new IntelligentData(jCurrentTimeMillis, iIntValue, strLIZJ, event.LIZ(), null, null);
            }
            SeedlingTool.INSTANCE.updateIntelligentData(C463110Hz8.LIZIZ(), intelligentData);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OppoSuggestionAdapter isSettingsEnable ");
        sb.append(C457210Hpc.LIZLLL());
        sb.append(",isOppoCardEnable:");
        sb.append(C457210Hpc.LIZJ());
        sb.append(", return sendEventToSDK");
        C463080Hz5.LJ("OppoSuggestionAdapter", StringBuilderCache.release(sb));
    }

    /* renamed from: initDeviceToken$lambda-1, reason: not valid java name */
    public static final void m647initDeviceToken$lambda1(Function0 callback, String str) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        if (str != null) {
            C463080Hz5.LIZ("OppoSuggestionAdapter", Intrinsics.stringPlus("updateDeviceToken oppo token:", str));
            deviceTokenModel = new C463480Hzj(SysSuggestionService.SuggestionType.OPPO_SYS, true, str, null, 8);
            callback.invoke();
        }
    }

    @Override // X.C0I03
    public String convertUriWithCardInfo(ServiceCard card, String uriString) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(uriString, "uriString");
        C463080Hz5.LIZ("OppoSuggestionAdapter", "OppoSuggestionAdapter convertUriWithCardInfo");
        Uri.Builder builderBuildUpon = Uri.parse(uriString).buildUpon();
        String cardInfo = card.getCardInfo();
        if (cardInfo == null) {
            cardInfo = "";
        }
        builderBuildUpon.appendQueryParameter("card_info_key", cardInfo);
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "parse(uriString).buildUp… \"\")\n        }.toString()");
        return string;
    }

    @Override // X.C0I03
    public void clearPicCache(String featureName, List<String> list) {
        File[] fileArrListFiles;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        C463080Hz5.LIZ("OppoSuggestionAdapter", Intrinsics.stringPlus("OppoSuggestionAdapter clearPicCache featureName:", featureName));
        try {
            File fileLIZ = FileProviderHelper.LIZ(C463110Hz8.LIZIZ(), featureName);
            if (fileLIZ != null && (fileArrListFiles = fileLIZ.listFiles()) != null) {
                int length = fileArrListFiles.length;
                int i = 0;
                while (i < length) {
                    File file = fileArrListFiles[i];
                    i++;
                    FileShareHelper fileShareHelper = FileShareHelper.INSTANCE;
                    String path = file.getPath();
                    Intrinsics.checkNotNullExpressionValue(path, "child.path");
                    Uri shareFileUri = fileShareHelper.getShareFileUri(path, C463110Hz8.LIZIZ());
                    if (list == null || !list.contains(shareFileUri.toString())) {
                        C463080Hz5.LIZ("OppoSuggestionAdapter", Intrinsics.stringPlus("OppoSuggestionAdapter clearLocalFile :", shareFileUri));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.us.eng1.sys6.sug.opp.car.uti.FileProviderHelper", "clearLocalFile", "java/lang/Exception", ProfileManager.VERSION);
            C463080Hz5.LIZIZ("OppoSuggestionAdapter", Intrinsics.stringPlus("OppoSuggestionAdapter clearLocalFile exception: ", e.getMessage()));
        }
    }

    @Override // X.C0I03
    public void dispatchCardClick(Uri uri, Bundle bundle) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C463080Hz5.LIZ("OppoSuggestionAdapter", "OppoSuggestionAdapter dispatchCardClick");
        Context contextLIZIZ = C463110Hz8.LIZIZ();
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("content://");
            sb.append((Object) contextLIZIZ.getPackageName());
            sb.append(".card.event.provider");
            Uri uri2 = Uri.parse(StringBuilderCache.release(sb));
            bundle.putString("uri", uri.toString());
            GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(contextLIZIZ.getContentResolver(), uri2, "onCardClick", "", bundle);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.us.eng1.sys6.sug.opp.car.SeedingCardNotifyHandler", "dispatchCardClick", "java/lang/Exception", ProfileManager.VERSION);
            C463080Hz5.LIZIZ("OppoSuggestionAdapter", Intrinsics.stringPlus("onClick call exception ", e.getMessage()));
        }
    }

    @Override // X.C0I03
    public void updateCardUIData(ServiceCard serviceCard, JSONObject uiData, boolean z) {
        Intrinsics.checkNotNullParameter(serviceCard, "serviceCard");
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(serviceCard, uiData, z, null), 2, null);
    }

    @Override // X.C0I03
    public void convertPicUrlToUri(String featureName, String url, C0I0H callback) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OppoSuggestionAdapter convertPicUrlToUri featureName:");
        sb.append(featureName);
        sb.append(" and url:");
        sb.append(url);
        C463080Hz5.LIZ("OppoSuggestionAdapter", StringBuilderCache.release(sb));
        FileProviderHelper.LIZIZ(url, featureName, callback);
    }
}
