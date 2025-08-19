package com.ss.android.ugc.aweme.basic.interceptor;

import X.C0GAM;
import X.C1001440c3f;
import X.C1022420cbV;
import X.C980830bWQ;
import X.C989900bl3;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbyOpenSubPageHandler;
import com.bytedance.locallife.aweme.groupon.struct.RSState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.router.util.Util;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes17.dex */
public final class NearbyEnterWithUndertakeInterceptor implements IInterceptor {
    public static boolean b;
    public final boolean a;

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "NearbyEnterWithUndertakeInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public NearbyEnterWithUndertakeInterceptor() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        this.a = ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    public static void LIZ(NearbyPageType nearbyPageType) {
        if (C989900bl3.LJIILJJIL(nearbyPageType)) {
            PoiServiceImpl.LLJJJJLIIL().LJLJL();
            EventBusWrapper.post(new C1001440c3f(null));
            NearbyOpenSubPageHandler nearbyOpenSubPageHandlerLJIIJ = C989900bl3.LJIIJ(nearbyPageType);
            if (nearbyOpenSubPageHandlerLJIIJ != null) {
                nearbyOpenSubPageHandlerLJIIJ.LIZ();
            }
        }
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        Intrinsics.checkNotNullParameter(routeIntent, "routeIntent");
        return Intrinsics.areEqual("//nearby/enter_nearby_with_undertake", Util.getRealRouteUrl(routeIntent.getOriginUrl()));
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.basic.interceptor.NearbyEnterWithUndertakeInterceptor$onInterceptRoute$5", f = "NearbyEnterWithUndertakeInterceptor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.basic.interceptor.NearbyEnterWithUndertakeInterceptor$onInterceptRoute$5, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ NearbyPageType $pageType;
        public final /* synthetic */ NearbyOpenSubPageHandler $subPageHandler;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(NearbyPageType nearbyPageType, NearbyOpenSubPageHandler nearbyOpenSubPageHandler, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$pageType = nearbyPageType;
            this.$subPageHandler = nearbyOpenSubPageHandler;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass5(this.$pageType, this.$subPageHandler, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            NearbyOpenSubPageHandler nearbyOpenSubPageHandler;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (C980830bWQ.LIZJ(this.$pageType) && (nearbyOpenSubPageHandler = this.$subPageHandler) != null) {
                    nearbyOpenSubPageHandler.LJ(this.$pageType, true, false);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static void LIZJ(NearbyPageType nearbyPageType, String str) {
        C1022420cbV c1022420cbV = C1022420cbV.LIZ;
        RSState rSState = RSState.PRE_OPEN;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_enterFrom_");
        sb.append(nearbyPageType.getEnterFrom());
        C1022420cbV.LIZ.LIZ(rSState, StringBuilderCache.release(sb), MapsKt__MapsKt.emptyMap());
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x0278 A[Catch: all -> 0x02a8, TryCatch #2 {all -> 0x02a8, blocks: (B:120:0x021c, B:122:0x0226, B:123:0x0230, B:128:0x024d, B:131:0x0254, B:137:0x0261, B:142:0x026c, B:143:0x0270, B:145:0x0278, B:147:0x0280, B:149:0x028a, B:151:0x0290, B:153:0x0296, B:154:0x029a, B:136:0x025d, B:155:0x02a2, B:127:0x0243, B:125:0x023a), top: B:209:0x021c, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02a2 A[Catch: all -> 0x02a8, TRY_LEAVE, TryCatch #2 {all -> 0x02a8, blocks: (B:120:0x021c, B:122:0x0226, B:123:0x0230, B:128:0x024d, B:131:0x0254, B:137:0x0261, B:142:0x026c, B:143:0x0270, B:145:0x0278, B:147:0x0280, B:149:0x028a, B:151:0x0290, B:153:0x0296, B:154:0x029a, B:136:0x025d, B:155:0x02a2, B:127:0x0243, B:125:0x023a), top: B:209:0x021c, inners: #0 }] */
    @Override // com.bytedance.router.interceptor.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptRoute(final android.content.Context r22, com.bytedance.router.RouteIntent r23) {
        /*
            Method dump skipped, instructions count: 904
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.basic.interceptor.NearbyEnterWithUndertakeInterceptor.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
    }

    public static String LIZIZ(NearbyPageType nearbyPageType, String str, String str2) {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://");
        int i = C0GAM.LIZ[nearbyPageType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("land_tab?tabid=homepage_nearby&enter_from=");
                sb2.append(str);
                sb2.append("&enter_method=");
                sb2.append(str2);
                strRelease = StringBuilderCache.release(sb2);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("land_tab?tabid=homepage_groupon&enter_from=");
                sb3.append(str);
                sb3.append("&enter_method=");
                sb3.append(str2);
                sb3.append("&route_cid=\"NearbyEnterWithUndertakeInterceptor_handleSubPagePreOpenFinish\"");
                strRelease = StringBuilderCache.release(sb3);
            }
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("groupbuy/page?enter_from=");
            sb4.append(str);
            sb4.append("&enter_method=");
            sb4.append(str2);
            strRelease = StringBuilderCache.release(sb4);
        }
        sb.append(strRelease);
        return StringBuilderCache.release(sb);
    }
}
