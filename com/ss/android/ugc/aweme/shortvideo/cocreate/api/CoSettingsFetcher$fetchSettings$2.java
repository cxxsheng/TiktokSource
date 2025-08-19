package com.ss.android.ugc.aweme.shortvideo.cocreate.api;

import X.C2325508x8;
import X.C414930G8q;
import X.C748050TFw;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreateMobParam;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoSettingDataStruct;
import com.ss.android.ugc.aweme.shortvideo.cocreate.util.CoCreateMob;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.cocreate.api.CoSettingsFetcher$fetchSettings$2", f = "ICoSettingsFetcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class CoSettingsFetcher$fetchSettings$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CoSettingDataStruct>, Object> {
    public final /* synthetic */ CoCreateMobParam $mobParam;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ CoSettingsFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoSettingsFetcher$fetchSettings$2(CoCreateMobParam coCreateMobParam, CoSettingsFetcher coSettingsFetcher, Continuation<? super CoSettingsFetcher$fetchSettings$2> continuation) {
        super(2, continuation);
        this.$mobParam = coCreateMobParam;
        this.this$0 = coSettingsFetcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CoSettingsFetcher$fetchSettings$2 coSettingsFetcher$fetchSettings$2 = new CoSettingsFetcher$fetchSettings$2(this.$mobParam, this.this$0, continuation);
        coSettingsFetcher$fetchSettings$2.L$0 = obj;
        return coSettingsFetcher$fetchSettings$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CoSettingDataStruct> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iIntValue;
        T tLJJLIIIJLJLI;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            CoCreateMobParam coCreateMobParam = this.$mobParam;
            String string = null;
            try {
                ICoSettingsApi.LIZ.getClass();
                String API_URL_PREFIX_SI = C414930G8q.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
                ICoSettingsApi iCoSettingsApi = (ICoSettingsApi) CreativeNetworkFactory.LIZ(API_URL_PREFIX_SI, ICoSettingsApi.class, 1314, null);
                String str = coCreateMobParam.a;
                if (str == null) {
                    str = "";
                }
                Integer num = coCreateMobParam.e;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                ?? Body = iCoSettingsApi.fetchSettings(str, iIntValue).execute().body();
                objectRef2.element = Body;
                CoSettingsResponse coSettingsResponse = (CoSettingsResponse) Body;
                if (coSettingsResponse != null) {
                    tLJJLIIIJLJLI = coSettingsResponse.LJJLIIIJLJLI();
                } else {
                    tLJJLIIIJLJLI = 0;
                }
                objectRef.element = tLJJLIIIJLJLI;
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.coc.api.CoSettingsFetcher$fetchSettings$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            T t2 = objectRef.element;
            if (t2 != 0) {
                CoCreateMobParam coCreateMobParam2 = this.$mobParam;
                CoSettingsFetcher coSettingsFetcher = this.this$0;
                CoCreateMob.LJI(ProfileManager.VERSION, null, coCreateMobParam2);
                coSettingsFetcher.getClass();
                Keva keva = C748050TFw.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("COSETTINGS_CACHE_KEY");
                String curUserId = AccountProxyService.get().userService().getCurUserId();
                Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                sb.append(curUserId);
                keva.storeString(StringBuilderCache.release(sb), C2325508x8.LIZJ(t2));
                return t2;
            }
            CoCreateMobParam coCreateMobParam3 = this.$mobParam;
            CoSettingsFetcher coSettingsFetcher2 = this.this$0;
            CoSettingsResponse coSettingsResponse2 = (CoSettingsResponse) objectRef2.element;
            if (coSettingsResponse2 != null) {
                string = coSettingsResponse2.toString();
            }
            CoCreateMob.LJI("0", string, coCreateMobParam3);
            return coSettingsFetcher2.LIZJ();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
