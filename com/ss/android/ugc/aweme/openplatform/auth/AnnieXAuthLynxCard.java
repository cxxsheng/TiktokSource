package com.ss.android.ugc.aweme.openplatform.auth;

import X.AbstractC1526600pih;
import X.C1314010kBo;
import X.C1558520qYB;
import X.C2334721GKl;
import X.C535900KtF;
import X.C894320Yvz;
import X.InterfaceC2334751GKo;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateData;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AnnieXAuthLynxCard implements InterfaceC2334751GKo {
    public static volatile boolean LJ;
    public static volatile boolean LJFF;
    public final Context LIZ;
    public final Uri LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    @Override // X.InterfaceC2334751GKo
    public final void release() {
        LIZLLL().destroy();
    }

    public final AnnieXLynxView LIZLLL() {
        return (AnnieXLynxView) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC2334751GKo
    public final String getSessionId() {
        return LIZLLL().getSessionId();
    }

    @Override // X.InterfaceC2334751GKo
    public final View LIZ() {
        LIZLLL().markOpenTime((AnnieXLynxModel) this.LIZJ.getValue(), null);
        LIZLLL().LJJIFFI(new AbstractC1526600pih() { // from class: X.0qYC
            @Override // X.AbstractC1526600pih
            public final String LIZ() {
                return "open_platform";
            }
        });
        return LIZLLL();
    }

    @Override // X.InterfaceC2334751GKo
    public final Object LIZIZ(Continuation<? super Boolean> continuation) {
        if (BulletSdk.INSTANCE.isDefaultBidReady()) {
            C535900KtF.LJ("AnnieXAuthLynxCard", "isDefaultBidReady");
            return Boxing.boxBoolean(true);
        }
        if (C1314010kBo.LIZ().LJFF()) {
            C1558520qYB.LIZ(this.LIZ, "initEnv_main", false);
            return Boxing.boxBoolean(true);
        }
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new AnnieXAuthLynxCard$initEnv$2(this, null), continuation);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.util.concurrent.atomic.AtomicBoolean] */
    @Override // X.InterfaceC2334751GKo
    public final void LIZJ(final C2334721GKl c2334721GKl) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new AtomicBoolean(false);
        LIZLLL().load((AnnieXLynxModel) this.LIZJ.getValue(), null, new C894320Yvz() { // from class: X.0qYE
            @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
                InterfaceC1558600qYJ interfaceC1558600qYJ = c2334721GKl;
                if (interfaceC1558600qYJ != null) {
                    interfaceC1558600qYJ.LIZIZ();
                }
            }

            @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                InterfaceC1558600qYJ interfaceC1558600qYJ = c2334721GKl;
                if (interfaceC1558600qYJ != null) {
                    interfaceC1558600qYJ.LIZ(uri);
                }
            }

            @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                if (objectRef.element.get()) {
                    C535900KtF.LIZJ("BulletAuthLynxCard", "onLoadFailed hasCallbackLoadFailed", e);
                    return;
                }
                objectRef.element.set(true);
                InterfaceC1558600qYJ interfaceC1558600qYJ = c2334721GKl;
                if (interfaceC1558600qYJ != null) {
                    interfaceC1558600qYJ.onLoadFail(uri, e);
                }
            }

            @Override // X.C894320Yvz
            public final void LIZ(AnnieXLynxView annieXLynxView, int i, String str) {
                if (objectRef.element.get()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onLoadFailed hasCallbackLoadFailed, errorCode = ");
                    sb.append(i);
                    sb.append(", errorMsg = ");
                    sb.append(str);
                    C535900KtF.LIZJ("BulletAuthLynxCard", StringBuilderCache.release(sb), null);
                    return;
                }
                objectRef.element.set(true);
                InterfaceC1558600qYJ interfaceC1558600qYJ = c2334721GKl;
                if (interfaceC1558600qYJ != null) {
                    Uri originalUri = ((AnnieXLynxModel) this.LIZJ.getValue()).getOriginalUri();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("errorCode=");
                    sb2.append(i);
                    sb2.append(" errorMsg=");
                    sb2.append(str);
                    interfaceC1558600qYJ.onLoadFail(originalUri, new Throwable(StringBuilderCache.release(sb2)));
                }
            }
        });
    }

    @Override // X.InterfaceC2334751GKo
    public final void updateGlobalProps(Map<String, ? extends Object> props) {
        Intrinsics.checkNotNullParameter(props, "props");
        try {
            AnnieXLynxView annieXLynxViewLIZLLL = LIZLLL();
            TemplateData templateDataFromMap = TemplateData.fromMap(props);
            Intrinsics.checkNotNullExpressionValue(templateDataFromMap, "fromMap(...)");
            annieXLynxViewLIZLLL.updateGlobalProps(templateDataFromMap);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.aut.AnnieXAuthLynxCard", "uglpro7", "java/lang/Throwable", ProfileManager.VERSION);
            C535900KtF.LIZLLL("AnnieXAuthLynxCard", th);
        }
    }

    @Override // X.InterfaceC2334751GKo
    public final void sendEvent(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        LIZLLL().sendEvent(eventName, jSONObject, true);
    }

    public AnnieXAuthLynxCard(Context context, Uri authSchema) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(authSchema, "authSchema");
        this.LIZ = context;
        this.LIZIZ = authSchema;
        if (C1314010kBo.LIZ().LIZLLL()) {
            C1558520qYB.LIZ(context, "AnnieXAuthLynxCard_init", true);
        }
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 704));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 397));
    }

    @Override // X.InterfaceC2334751GKo
    public final void updateScreenMetrics(int i, int i2) {
        try {
            LIZLLL().updateScreenMetrics(i, i2);
            C535900KtF.LJ("BulletAuthLynxCard", "横屏更新lynx宽高 updateLayout: width = " + i + ", height = " + i2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.aut.AnnieXAuthLynxCard", "updateScreenMetrics", "java/lang/Throwable", ProfileManager.VERSION);
            C535900KtF.LIZLLL("BulletAuthLynxCard", th);
        }
    }
}
