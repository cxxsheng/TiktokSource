package com.bytedance.ies.argus.repository;

import X.C0KYS;
import X.C1524830pfq;
import X.InterfaceC395501Yw;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.argus.api.interfaces.ArgusGeckoResponse;
import com.bytedance.ies.argus.repository.ArgusGeckoLoader;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.ttm.player.MediaPlayer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.ies.argus.repository.GeckoConfigFetcherKt$asyncFetchCdnConfig$1", f = "GeckoConfigFetcher.kt", i = {}, l = {32}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes26.dex */
public final class GeckoConfigFetcherKt$asyncFetchCdnConfig$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ArgusConfigType $configType;
    public final /* synthetic */ boolean $retry;
    public final /* synthetic */ ArgusConfigManager $this_asyncFetchCdnConfig;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeckoConfigFetcherKt$asyncFetchCdnConfig$1(boolean z, ArgusConfigType argusConfigType, ArgusConfigManager argusConfigManager, Continuation<? super GeckoConfigFetcherKt$asyncFetchCdnConfig$1> continuation) {
        super(2, continuation);
        this.$retry = z;
        this.$configType = argusConfigType;
        this.$this_asyncFetchCdnConfig = argusConfigManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GeckoConfigFetcherKt$asyncFetchCdnConfig$1(this.$retry, this.$configType, this.$this_asyncFetchCdnConfig, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        final String strAddCommonParamsForCDNMultiVersionURL;
        String strLIZIZ;
        Object next;
        String value;
        Object next2;
        String value2;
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
            if (this.$retry) {
                this.label = 1;
                if (DelayKt.delay(5000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        int i2 = C1524830pfq.LIZ[this.$configType.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                str = "https://lf-normal-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/argus/security/policy/container_config/gecko.config.json";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            str = "https://lf-normal-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/argus/security/policy/global_config/gecko.config.json";
        }
        if (IConditionCallKt.enableArgusFetchCdnConfigInternal()) {
            Lazy lazy = ArgusGeckoLoader.LIZ;
            boolean z = this.$retry;
            ALambdaS504S0200000_31 aLambdaS504S0200000_31 = new ALambdaS504S0200000_31(this.$this_asyncFetchCdnConfig, this.$configType, 24);
            try {
                if (!z) {
                    strLIZIZ = GeckoXAdapter.Companion.addCommonParamsForCDNMultiVersionURL(str);
                } else {
                    strLIZIZ = ArgusGeckoLoader.LIZIZ(str);
                }
                Call<String> call = ((ArgusGeckoLoader.INetworkApi) ArgusGeckoLoader.LIZ().create(ArgusGeckoLoader.INetworkApi.class)).get(strLIZIZ);
                if (call == null) {
                    ArgusGeckoResponse argusGeckoResponse = new ArgusGeckoResponse(false, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR);
                    argusGeckoResponse.LIZLLL = "getRemoteResourceV2 error: retrofit call is null";
                    argusGeckoResponse.LJIIIIZZ = "v2";
                    aLambdaS504S0200000_31.invoke(argusGeckoResponse);
                } else {
                    SsResponse<String> ssResponseExecute = call.execute();
                    JSONObject jSONObject = new JSONObject(ssResponseExecute.body());
                    ArgusGeckoResponse argusGeckoResponse2 = new ArgusGeckoResponse(true, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR);
                    argusGeckoResponse2.LJFF = strLIZIZ;
                    argusGeckoResponse2.LJII = z;
                    argusGeckoResponse2.LIZJ = jSONObject;
                    List<Header> listHeaders = ssResponseExecute.headers();
                    Intrinsics.checkNotNullExpressionValue(listHeaders, "resp.headers()");
                    Iterator<T> it = listHeaders.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (StringsKt__StringsJVMKt.equals(((Header) next).getName(), "x-gecko-proxy-pkgid", true)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    Header header = (Header) next;
                    if (header != null) {
                        value = header.getValue();
                    } else {
                        value = null;
                    }
                    argusGeckoResponse2.LJ = value;
                    List<Header> listHeaders2 = ssResponseExecute.headers();
                    Intrinsics.checkNotNullExpressionValue(listHeaders2, "resp.headers()");
                    Iterator<T> it2 = listHeaders2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next2 = it2.next();
                            if (StringsKt__StringsJVMKt.equals(((Header) next2).getName(), "x-tt-logid", true)) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    Header header2 = (Header) next2;
                    if (header2 != null) {
                        value2 = header2.getValue();
                    } else {
                        value2 = null;
                    }
                    argusGeckoResponse2.LJI = value2;
                    argusGeckoResponse2.LJIIIIZZ = "v2";
                    aLambdaS504S0200000_31.invoke(argusGeckoResponse2);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.ar.rep.ArgusGeckoLoader", "getRemoteResourceV2", "java/lang/Exception", ProfileManager.VERSION);
                ArgusGeckoResponse argusGeckoResponse3 = new ArgusGeckoResponse(false, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getRemoteResourceV2 error: ");
                sb.append(e);
                argusGeckoResponse3.LIZLLL = StringBuilderCache.release(sb);
                argusGeckoResponse3.LJIIIIZZ = "v2";
                aLambdaS504S0200000_31.invoke(argusGeckoResponse3);
            }
        } else {
            Lazy lazy2 = ArgusGeckoLoader.LIZ;
            final boolean z2 = this.$retry;
            final ALambdaS504S0200000_31 aLambdaS504S0200000_312 = new ALambdaS504S0200000_31(this.$this_asyncFetchCdnConfig, this.$configType, 25);
            try {
                XBaseRuntime.INSTANCE.getClass();
                IHostNetworkDepend iHostNetworkDepend = XBaseRuntime.LJIIIZ;
                if (iHostNetworkDepend == null) {
                    aLambdaS504S0200000_312.invoke(new ArgusGeckoResponse(false, "host network depend is null", "v1", ReportExperiment.MASK_REPORT));
                } else {
                    if (!z2) {
                        strAddCommonParamsForCDNMultiVersionURL = GeckoXAdapter.Companion.addCommonParamsForCDNMultiVersionURL(str);
                    } else {
                        strAddCommonParamsForCDNMultiVersionURL = ArgusGeckoLoader.LIZIZ(str);
                    }
                    InterfaceC395501Yw interfaceC395501Yw = new InterfaceC395501Yw(strAddCommonParamsForCDNMultiVersionURL, aLambdaS504S0200000_312, z2) { // from class: X.0pft
                        public final ArgusGeckoResponse LIZ;
                        public final /* synthetic */ Function1<ArgusGeckoResponse, Unit> LIZIZ;

                        {
                            this.LIZIZ = aLambdaS504S0200000_312;
                            ArgusGeckoResponse argusGeckoResponse4 = new ArgusGeckoResponse(false, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR);
                            argusGeckoResponse4.LJFF = strAddCommonParamsForCDNMultiVersionURL;
                            argusGeckoResponse4.LJII = z2;
                            argusGeckoResponse4.LJIIIIZZ = "v1";
                            this.LIZ = argusGeckoResponse4;
                        }

                        @Override // X.InterfaceC395501Yw
                        public final void LIZ(JSONObject body, LinkedHashMap<String, String> responseHeader, Integer num, int i3) {
                            Intrinsics.checkNotNullParameter(body, "body");
                            Intrinsics.checkNotNullParameter(responseHeader, "responseHeader");
                            ArgusGeckoResponse argusGeckoResponse4 = this.LIZ;
                            argusGeckoResponse4.LIZ = true;
                            argusGeckoResponse4.LIZJ = body;
                            argusGeckoResponse4.LJ = responseHeader.get("x-gecko-proxy-pkgid");
                            argusGeckoResponse4.LJI = responseHeader.get("x-tt-logid");
                            this.LIZIZ.invoke(argusGeckoResponse4);
                        }

                        @Override // X.InterfaceC395501Yw
                        public final void LIZJ(Integer num, LinkedHashMap<String, String> linkedHashMap, Throwable throwable, int i3) {
                            String str2;
                            Intrinsics.checkNotNullParameter(throwable, "throwable");
                            ArgusGeckoResponse argusGeckoResponse4 = this.LIZ;
                            argusGeckoResponse4.LIZ = false;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("code=");
                            sb2.append(num);
                            sb2.append(",msg=");
                            sb2.append(throwable.getMessage());
                            argusGeckoResponse4.LIZLLL = StringBuilderCache.release(sb2);
                            if (linkedHashMap != null) {
                                str2 = linkedHashMap.get("x-tt-logid");
                            } else {
                                str2 = null;
                            }
                            argusGeckoResponse4.LJI = str2;
                            this.LIZIZ.invoke(argusGeckoResponse4);
                        }

                        @Override // X.InterfaceC395501Yw
                        public final Unit LIZIZ(JSONObject jSONObject2, LinkedHashMap<String, String> linkedHashMap, String str2, Throwable th, Integer num, int i3) {
                            C521700KRh.LIZ(jSONObject2, linkedHashMap, str2, th);
                            return null;
                        }
                    };
                    C0KYS c0kys = C0KYS.LIZ;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    c0kys.getClass();
                    C0KYS.LJII(strAddCommonParamsForCDNMultiVersionURL, linkedHashMap, interfaceC395501Yw, iHostNetworkDepend, true, false, -1);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.ar.rep.ArgusGeckoLoader", "getRemoteResource", "java/lang/Exception", ProfileManager.VERSION);
                ArgusGeckoResponse argusGeckoResponse4 = new ArgusGeckoResponse(false, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getRemoteResource error: ");
                sb2.append(e2);
                argusGeckoResponse4.LIZLLL = StringBuilderCache.release(sb2);
                argusGeckoResponse4.LJIIIIZZ = "v1";
                aLambdaS504S0200000_312.invoke(argusGeckoResponse4);
            }
        }
        return Unit.INSTANCE;
    }
}
