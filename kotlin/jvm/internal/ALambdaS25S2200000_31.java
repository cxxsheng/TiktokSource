package kotlin.jvm.internal;

import X.AbstractC1535220pwb;
import X.C1524050pea;
import X.C1527410pk0;
import X.C1535480px1;
import X.C1571470qt4;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.argus.plugin.SecLinkPluginHandler;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.bullet.forest.ForestResourceInfo;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.component.DynamicComponentFetcher;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.payment.feedrefresh.preload.IAPEntBillOpenWithDataComponent;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS25S2200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes26.dex */
public class ALambdaS25S2200000_31 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS25S2200000_31 aLambdaS25S2200000_31, Object obj) throws JSONException {
        C1524050pea rewritePayload = (C1524050pea) obj;
        Intrinsics.checkNotNullParameter(rewritePayload, "rewritePayload");
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS25S2200000_31.l2;
        SecLinkPluginHandler secLinkPluginHandler = (SecLinkPluginHandler) aLambdaS25S2200000_31.l3;
        String str = aLambdaS25S2200000_31.s1;
        String str2 = aLambdaS25S2200000_31.s0;
        secLinkPluginHandler.getClass();
        ?? LIZ = C1571470qt4.LIZ(str, -1, "", str2, "argus", null);
        Intrinsics.checkNotNullExpressionValue(LIZ, "buildSecLink(\n          …        BIZ_TAG\n        )");
        objectRef.element = LIZ;
        Object obj2 = ((Ref.ObjectRef) aLambdaS25S2200000_31.l2).element;
        if (obj2 != null) {
            rewritePayload.LIZ.put("url", obj2);
        } else {
            rewritePayload.getClass();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS25S2200000_31 aLambdaS25S2200000_31, Object obj) throws JSONException {
        C1524050pea rewritePayload = (C1524050pea) obj;
        Intrinsics.checkNotNullParameter(rewritePayload, "rewritePayload");
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS25S2200000_31.l2;
        SecLinkPluginHandler secLinkPluginHandler = (SecLinkPluginHandler) aLambdaS25S2200000_31.l3;
        String str = aLambdaS25S2200000_31.s1;
        String str2 = aLambdaS25S2200000_31.s0;
        secLinkPluginHandler.getClass();
        ?? LIZ = C1571470qt4.LIZ(str, -1, "", str2, "argus", null);
        Intrinsics.checkNotNullExpressionValue(LIZ, "buildSecLink(\n          …        BIZ_TAG\n        )");
        objectRef.element = LIZ;
        Object obj2 = ((Ref.ObjectRef) aLambdaS25S2200000_31.l2).element;
        if (obj2 != null) {
            rewritePayload.LIZ.put("url", obj2);
        } else {
            rewritePayload.getClass();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS25S2200000_31 aLambdaS25S2200000_31, Object obj) {
        Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.isSucceed()) {
            ((Function1) aLambdaS25S2200000_31.l3).invoke(new ForestResourceInfo(Uri.parse(aLambdaS25S2200000_31.s0), response));
        } else {
            Function1 function1 = (Function1) aLambdaS25S2200000_31.l2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Forest load ");
            sb.append(aLambdaS25S2200000_31.s1);
            sb.append(" failed, msg=");
            sb.append(response.getErrorInfo());
            function1.invoke(new IllegalStateException(StringBuilderCache.release(sb)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS25S2200000_31 aLambdaS25S2200000_31, Object obj) {
        final Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.isSucceed()) {
            final DynamicComponentFetcher.LoadedHandler loadedHandler = (DynamicComponentFetcher.LoadedHandler) aLambdaS25S2200000_31.l2;
            final C1527410pk0 c1527410pk0 = (C1527410pk0) aLambdaS25S2200000_31.l3;
            final String str = aLambdaS25S2200000_31.s1;
            final String str2 = aLambdaS25S2200000_31.s0;
            Callable callable = new Callable() { // from class: X.0pk1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    try {
                        byte[] bArrProvideBytes = response.provideBytes();
                        if (bArrProvideBytes != null && bArrProvideBytes.length != 0) {
                            loadedHandler.onComponentLoaded(bArrProvideBytes, null);
                        } else {
                            C1527410pk0 c1527410pk02 = c1527410pk0;
                            Response response2 = response;
                            c1527410pk02.getClass();
                            if (C1526560pid.LJIIJJI(response2) != null) {
                                C1527410pk0 c1527410pk03 = c1527410pk0;
                                String str3 = str;
                                DynamicComponentFetcher.LoadedHandler loadedHandler2 = loadedHandler;
                                String str4 = str2;
                                c1527410pk03.getClass();
                                ForestLoader.loadAsync$default(ForestLoader.INSTANCE, null, str3, c1527410pk03.a, Scene.LYNX_COMPONENT, c1527410pk03.b, null, false, null, new ALambdaS25S2200000_31(str4, loadedHandler2, c1527410pk03, str3, 3), 225, null);
                                HybridLogger.INSTANCE.i(c1527410pk0.d, "reload dynamic resource", null, null);
                            } else {
                                loadedHandler.onComponentLoaded(null, new Throwable("Forest stream empty"));
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.res2.for2.ForestDynamicComponentProvider$loadResource$1$resolveCb$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                        loadedHandler.onComponentLoaded(null, th);
                    }
                    return Unit.INSTANCE;
                }
            };
            if (Intrinsics.areEqual(str2, ProfileManager.VERSION)) {
                callable.call();
            } else {
                Task.call(callable, Task.BACKGROUND_EXECUTOR);
            }
        } else {
            ((DynamicComponentFetcher.LoadedHandler) aLambdaS25S2200000_31.l2).onComponentLoaded(null, new IllegalStateException(response.getErrorInfo().toString()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS25S2200000_31 aLambdaS25S2200000_31, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(aLambdaS25S2200000_31.s0, ((BulletCardView) aLambdaS25S2200000_31.l3).getSessionId())) {
            IBulletLifeCycle iBulletLifeCycle = (IBulletLifeCycle) aLambdaS25S2200000_31.l2;
            if (iBulletLifeCycle != null) {
                Uri uri = Uri.parse(aLambdaS25S2200000_31.s1);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(url)");
                iBulletLifeCycle.onLoadFail(uri, it);
            }
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            String sessionId = ((BulletCardView) aLambdaS25S2200000_31.l3).getSessionId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load template error. url: ");
            sb.append(aLambdaS25S2200000_31.s1);
            bulletLogger.printCoreReject(sessionId, StringBuilderCache.release(sb), "XLynxKit", it, LogLevel.E);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS25S2200000_31 aLambdaS25S2200000_31, Object obj) {
        C1535480px1 createDialogHolder = (C1535480px1) obj;
        Intrinsics.checkNotNullParameter(createDialogHolder, "$this$createDialogHolder");
        createDialogHolder.LIZ("liveSaaS");
        String schema = aLambdaS25S2200000_31.s0;
        Intrinsics.checkNotNullParameter(schema, "schema");
        createDialogHolder.LIZJ.putString("__x_inner_schema", schema);
        String str = aLambdaS25S2200000_31.s1;
        if (str != null) {
            createDialogHolder.LIZJ.putString("__x_session_id", str);
        }
        createDialogHolder.LJ((FragmentActivity) aLambdaS25S2200000_31.l2);
        final IAPEntBillOpenWithDataComponent iAPEntBillOpenWithDataComponent = (IAPEntBillOpenWithDataComponent) aLambdaS25S2200000_31.l3;
        createDialogHolder.LJFF = new AbstractC1535220pwb() { // from class: X.0q2j
            @Override // X.AbstractC1535220pwb
            public final void LIZLLL(String schema2, IContainer container) {
                Intrinsics.checkNotNullParameter(schema2, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                onLynxFirstScreen();
                ALog.w(iAPEntBillOpenWithDataComponent.LJL(), "AnnieXLifeCycle: onFirstScreen");
            }

            @Override // X.AbstractC1535220pwb
            public final void LJI(String schema2, IContainer container, Throwable throwable) {
                Intrinsics.checkNotNullParameter(schema2, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                onLoadFail(null, schema2, throwable.getMessage());
            }
        };
        createDialogHolder.LJIIIZ = true;
        createDialogHolder.LIZJ.putBoolean("bundle_annie_x_flow", true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S2200000_31(String str, BulletCardView bulletCardView, IBulletLifeCycle iBulletLifeCycle, String str2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l3 = bulletCardView;
        this.l2 = iBulletLifeCycle;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S2200000_31(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, SecLinkPluginHandler secLinkPluginHandler, String str, String str2) {
        super(1);
        this.$t = str2;
        this.l2 = objectRef;
        this.l3 = objectRef2;
        this.s1 = secLinkPluginHandler;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S2200000_31(Function1 function1, Function1<? super ResourceInfo, Unit> function12, String str, Function1<? super Throwable, Unit> function13, String str2) {
        super(1);
        this.$t = str2;
        this.l3 = function1;
        this.s0 = function12;
        this.l2 = str;
        this.s1 = function13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S2200000_31(String str, DynamicComponentFetcher.LoadedHandler loadedHandler, C1527410pk0 c1527410pk0, String str2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = loadedHandler;
        this.l3 = c1527410pk0;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S2200000_31(String str, String str2, FragmentActivity fragmentActivity, IAPEntBillOpenWithDataComponent iAPEntBillOpenWithDataComponent, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = fragmentActivity;
        this.l3 = iAPEntBillOpenWithDataComponent;
    }
}
