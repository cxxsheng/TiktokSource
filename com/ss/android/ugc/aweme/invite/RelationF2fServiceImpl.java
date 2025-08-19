package com.ss.android.ugc.aweme.invite;

import X.C21330218Sr;
import X.C385001Uv;
import X.InterfaceC21437418oD;
import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.face2face.Face2FaceAddFriendActivity;
import com.ss.android.ugc.aweme.face2face.shake.FamiliarShakeManager;
import com.ss.android.ugc.aweme.face2face.shake.MotionKitGlobalConfig;
import com.ss.android.ugc.aweme.face2face.v2.F2FActivityV2;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes40.dex */
public final class RelationF2fServiceImpl implements InterfaceC21437418oD {
    public static final RelationF2fServiceImpl LIZ = new RelationF2fServiceImpl();

    @Override // X.InterfaceC21437418oD
    public final void f2fService() {
    }

    @Override // X.InterfaceC21437418oD
    public final List<IInterceptor> LIZJ() {
        if (C385001Uv.LJ("ab_repo_cold_boot").LIZ("f2f_route_interceptor_toggle", "com/ss/android/ugc/aweme/face2face/setting/F2fRouteInterceptorToggle", "ExpGroup2", true)) {
            return CollectionsKt__CollectionsJVMKt.listOf(new IInterceptor() { // from class: X.0mYM
                @Override // com.bytedance.router.interceptor.IInterceptor
                public final String getName() {
                    return "F2fRouteInterceptor";
                }

                @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
                public final /* synthetic */ int getPriority() {
                    return IInterceptor.CC.$default$getPriority(this);
                }

                @Override // com.bytedance.router.interceptor.IInterceptor
                public final boolean matchInterceptRules(RouteIntent routeIntent) {
                    String host;
                    if (routeIntent != null) {
                        host = routeIntent.getHost();
                    } else {
                        host = null;
                    }
                    return Intrinsics.areEqual(host, "radar");
                }

                @Override // com.bytedance.router.interceptor.IInterceptor
                public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                    if (!C1381380lwT.LIZ()) {
                        return true;
                    }
                    Activity topActivity = ActivityStack.getTopActivity();
                    if (topActivity == null || topActivity.isFinishing() || (!(ActivityStack.getPreviousActivity() instanceof Face2FaceAddFriendActivity) && !(ActivityStack.getPreviousActivity() instanceof F2FActivityV2))) {
                        return false;
                    }
                    topActivity.finish();
                    return true;
                }
            });
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC21437418oD
    public final void LIZ(boolean z) {
        C21330218Sr c21330218Sr = (C21330218Sr) MotionKitGlobalConfig.LIZ.getValue();
        if (c21330218Sr != null && c21330218Sr.LIZ()) {
            return;
        }
        int i = FamiliarShakeManager.LIZ;
        FamiliarShakeManager.LJFF(z);
    }

    @Override // X.InterfaceC21437418oD
    public final void LIZIZ(PushSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new RelationF2fServiceImpl$onUserSettingsLoaded$1(settings, null), 2, null);
    }
}
