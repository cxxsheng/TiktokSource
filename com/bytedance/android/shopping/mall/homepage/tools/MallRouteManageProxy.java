package com.bytedance.android.shopping.mall.homepage.tools;

import X.C0N31;
import X.C591760N2t;
import X.InterfaceC590720MzT;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MallRouteManageProxy implements C0N31 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MallRouteManageProxy$routerService$2) new Function0<C0N31>() { // from class: com.bytedance.android.shopping.mall.homepage.tools.MallRouteManageProxy$routerService$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C0N31 invoke() {
            return C591760N2t.LIZIZ.IHybridHostRouterService();
        }
    });

    static {
        new Object() { // from class: X.0N32
        };
    }

    @Override // X.C0N31
    public final boolean LIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (LIZLLL(uri.toString())) {
            return ((C0N31) this.LIZ.getValue()).LIZ(uri);
        }
        return false;
    }

    public static boolean LIZLLL(String str) {
        Object objCreateFailure;
        List<String> listLIZIZ;
        MallServiceUtil.LIZ.getClass();
        if (MallServiceUtil.LIZ() == null) {
            return true;
        }
        if (str != null) {
            try {
                String host = Uri.parse(str).getHost();
                objCreateFailure = null;
                if (host != null) {
                    InterfaceC590720MzT interfaceC590720MzTLIZ = MallServiceUtil.LIZ();
                    if (interfaceC590720MzTLIZ != null && (listLIZIZ = interfaceC590720MzTLIZ.LIZIZ()) != null && listLIZIZ.contains(host)) {
                        return true;
                    }
                    objCreateFailure = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.t.mal55", "pluch", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        MallServiceUtil.LIZ.getClass();
        InterfaceC590720MzT interfaceC590720MzTLIZ2 = MallServiceUtil.LIZ();
        if (interfaceC590720MzTLIZ2 != null) {
            return interfaceC590720MzTLIZ2.checkPluginReady();
        }
        return false;
    }

    @Override // X.C0N31
    public final void LIZIZ(final Context context, final String str, final Map<String, Object> map) {
        LJ(context, str, new Function0<Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.tools.MallRouteManageProxy$openSchema$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                ((C0N31) this.this$0.LIZ.getValue()).LIZIZ(context, str, map);
                return Unit.INSTANCE;
            }
        }, (MallRouteManageProxy$openSchema$2) new Function0<Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.tools.MallRouteManageProxy$openSchema$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.C0N31
    public final boolean LIZJ(Context activity, Uri uri, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (LIZLLL(String.valueOf(uri))) {
            return ((C0N31) this.LIZ.getValue()).LIZJ(activity, uri, z);
        }
        return false;
    }

    @Override // X.C0N31
    public final void openSchemaWithAnimation(final Context context, final String str, final Bundle animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        LJ(context, str, new Function0<Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.tools.MallRouteManageProxy.openSchemaWithAnimation.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                ((C0N31) MallRouteManageProxy.this.LIZ.getValue()).openSchemaWithAnimation(context, str, animation);
                return Unit.INSTANCE;
            }
        }, (AnonymousClass2) new Function0<Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.tools.MallRouteManageProxy.openSchemaWithAnimation.2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJ(Context context, String str, final Function0 function0, final Function0 function02) {
        if (LIZLLL(str)) {
            function0.invoke();
            return;
        }
        MallServiceUtil.LIZ.getClass();
        InterfaceC590720MzT interfaceC590720MzTLIZ = MallServiceUtil.LIZ();
        if (interfaceC590720MzTLIZ != null) {
            C591760N2t.LIZIZ.getIHybridHostAppInfo().isDebug();
            if (context != null) {
                interfaceC590720MzTLIZ.LIZ(context, new Function2<String, Boolean, Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.tools.MallRouteManageProxy$pluginCheckAndInstall$1$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(String str2, Boolean bool) {
                        bool.booleanValue();
                        Intrinsics.checkNotNullParameter(str2, "<unused var>");
                        function0.invoke();
                        return Unit.INSTANCE;
                    }
                }, new Function2<String, Boolean, Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.tools.MallRouteManageProxy$pluginCheckAndInstall$1$2$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(String str2, Boolean bool) {
                        bool.booleanValue();
                        Intrinsics.checkNotNullParameter(str2, "<unused var>");
                        function02.invoke();
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }
}
