package com.ss.android.ugc.aweme.aigc.net.server;

import X.C419220GPd;
import Y.AConsumerS97S0100000_9;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.aigc.ab.AigcRequestUseKmp;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiGenerationTaskQueryScene;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public final class AigcGenerationQueryServerImpl {
    public static final /* synthetic */ int LIZ = 0;

    public static final class InnerAigcGenerationQueryServerApi {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(113));
        public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(114));
    }

    public static void LIZIZ(List taskQuery, String str, Function1 onSuccess, Function1 onError, boolean z) {
        Intrinsics.checkNotNullParameter(taskQuery, "taskQuery");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        if (!AigcRequestUseKmp.LIZ()) {
            Lazy lazy = InnerAigcGenerationQueryServerApi.LIZ;
            C419220GPd c419220GPd = new C419220GPd(taskQuery, str, z, null, null, null);
            if (!AigcRequestUseKmp.LIZ()) {
                Intrinsics.checkNotNull(Single.fromObservable(((IGenerationQueryRetrofitApi) InnerAigcGenerationQueryServerApi.LIZ.getValue()).queryTask2(FormatExtensionKtKt.toJSONString(c419220GPd.LJ()), true, c419220GPd.LIZJ(), c419220GPd.LJFF())).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9(onSuccess, 5), new AConsumerS97S0100000_9(onError, 5)));
                return;
            } else {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AigcGenerationQueryServerImpl$InnerAigcGenerationQueryServerApi$queryTaskInfoUseNew$1(c419220GPd, onSuccess, onError, null), 3, null);
                return;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AigcGenerationQueryServerImpl$queryTaskInfoNew$1(taskQuery, str, z, onSuccess, onError, null), 3, null);
    }

    public static void LIZ(List taskQuery, AiGenerationTaskQueryScene aiGenerationTaskQueryScene, String str, String str2, String str3, Function1 onSuccess, Function1 onError, int i) {
        Boolean bool;
        boolean zBooleanValue;
        String str4 = str2;
        String str5 = str;
        String str6 = str3;
        AiGenerationTaskQueryScene queryScene = aiGenerationTaskQueryScene;
        if ((i & 2) != 0) {
            queryScene = AiGenerationTaskQueryScene.AiGenerationTaskQuerySceneDefault;
        }
        if ((i & 4) != 0) {
            str5 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str6 = null;
        }
        if ((i & 128) != 0) {
            bool = Boolean.FALSE;
        } else {
            bool = null;
        }
        Intrinsics.checkNotNullParameter(taskQuery, "taskQuery");
        Intrinsics.checkNotNullParameter(queryScene, "queryScene");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        if (AigcRequestUseKmp.LIZ()) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AigcGenerationQueryServerImpl$queryTaskInfo$1(taskQuery, str5, bool, queryScene, str4, str6, onSuccess, onError, null), 3, null);
            return;
        }
        Lazy lazy = InnerAigcGenerationQueryServerApi.LIZ;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        C419220GPd c419220GPd = new C419220GPd(taskQuery, str5, zBooleanValue, queryScene, str4, str6);
        if (AigcRequestUseKmp.LIZ()) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AigcGenerationQueryServerImpl$InnerAigcGenerationQueryServerApi$queryTaskInfo$1(c419220GPd, onSuccess, onError, null), 3, null);
            return;
        }
        IGenerationQueryRetrofitApi iGenerationQueryRetrofitApi = (IGenerationQueryRetrofitApi) InnerAigcGenerationQueryServerApi.LIZ.getValue();
        String jSONString = FormatExtensionKtKt.toJSONString(c419220GPd.LJ());
        AiGenerationTaskQueryScene aiGenerationTaskQuerySceneLIZIZ = c419220GPd.LIZIZ();
        if (aiGenerationTaskQuerySceneLIZIZ == null) {
            aiGenerationTaskQuerySceneLIZIZ = AiGenerationTaskQueryScene.AiGenerationTaskQuerySceneDefault;
        }
        Intrinsics.checkNotNull(Single.fromObservable(iGenerationQueryRetrofitApi.queryTask(jSONString, true, aiGenerationTaskQuerySceneLIZIZ.getValue(), c419220GPd.LIZJ(), c419220GPd.LIZ(), c419220GPd.LIZLLL(), c419220GPd.LJFF())).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9(onSuccess, 5), new AConsumerS97S0100000_9(onError, 5)));
    }
}
