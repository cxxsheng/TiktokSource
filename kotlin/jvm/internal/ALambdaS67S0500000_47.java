package kotlin.jvm.internal;

import X.C06UI;
import X.C06UJ;
import X.C2226501ByP;
import X.C2226631Byc;
import X.C2226651Bye;
import X.C492110JBm;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.bdp.app.miniapp.lynx.OneBullet;
import com.bytedance.bdp.app.miniapp.lynx.view.MiniAppBulletPopup;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.impl.handler.entity.GamePanelModel;
import com.minigame.merge.miniapp.view.RecommendGameView;
import com.tt.miniapp.lynx.IBulletLifecycleListener;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class ALambdaS67S0500000_47 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS67S0500000_47 aLambdaS67S0500000_47) {
        ((RecommendGameView) aLambdaS67S0500000_47.l4).LIZLLL((List) ((Ref.ObjectRef) aLambdaS67S0500000_47.l2).element, (C06UJ) aLambdaS67S0500000_47.l0, (C06UI) aLambdaS67S0500000_47.l1, (GamePanelModel) aLambdaS67S0500000_47.l3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS67S0500000_47 aLambdaS67S0500000_47) {
        SchemaService companion = SchemaService.Companion.getInstance();
        Uri uri = Uri.parse(((C2226501ByP) aLambdaS67S0500000_47.l0).LJFF);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(bdpBulletContext.schema)");
        final boolean zAreEqual = Intrinsics.areEqual(new BooleanParam(companion.generateSchemaData(null, uri), "show_on_success", Boolean.FALSE).getValue(), Boolean.TRUE);
        final C2226631Byc c2226631Byc = new C2226631Byc((C2226501ByP) aLambdaS67S0500000_47.l0, null);
        RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
        final C2226501ByP c2226501ByP = (C2226501ByP) aLambdaS67S0500000_47.l0;
        final MiniAppBulletPopup miniAppBulletPopup = (MiniAppBulletPopup) aLambdaS67S0500000_47.l4;
        final IBulletLifecycleListener iBulletLifecycleListener = (IBulletLifecycleListener) aLambdaS67S0500000_47.l1;
        final C2226651Bye c2226651Bye = (C2226651Bye) aLambdaS67S0500000_47.l3;
        Bundle bundle = new Bundle();
        bundle.putString("__x_session_id", c2226501ByP.LIZ);
        routerOpenConfig.setBundle(bundle);
        routerOpenConfig.setUiLifecycleListener(new IBulletUILifecycleListener() { // from class: X.1ByV
            public boolean a;

            @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
            public final void onLoadSuccess(IBulletUIComponent component) {
                Intrinsics.checkNotNullParameter(component, "component");
                BdpLogger.d(miniAppBulletPopup.LIZIZ(), "onLoadSuccess", c2226501ByP.LIZ());
            }

            public final void LIZ(String str) {
                BdpLogger.d(miniAppBulletPopup.LIZIZ(), "close reason=", str, c2226501ByP.LIZ());
                C2226341By9.LIZ.LJI(c2226501ByP.LIZ);
                boolean z = OneBullet.LIZ;
                OneBullet.LJI(c2226631Byc);
                IBulletLifecycleListener iBulletLifecycleListener2 = iBulletLifecycleListener;
                if (iBulletLifecycleListener2 != null) {
                    iBulletLifecycleListener2.onClose(c2226501ByP.LIZ);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
            public final void onClose(IBulletUIComponent component) {
                Intrinsics.checkNotNullParameter(component, "component");
                BdpLogger.i(miniAppBulletPopup.LIZIZ(), "onClose", c2226501ByP.LIZ());
                LIZ("onClose");
            }

            @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
            public final void onOpen(IBulletUIComponent component) throws JSONException {
                Intrinsics.checkNotNullParameter(component, "component");
                this.a = true;
                BdpLogger.d(miniAppBulletPopup.LIZIZ(), "onOpen", c2226501ByP.LIZ());
                boolean z = OneBullet.LIZ;
                OneBullet.LJ("ma_publish_to_tma_event", c2226631Byc, c2226501ByP.LIZ);
                OneBullet.LJ("ma_publish_to_client_event", c2226631Byc, c2226501ByP.LIZ);
                IBulletLifecycleListener iBulletLifecycleListener2 = iBulletLifecycleListener;
                if (iBulletLifecycleListener2 != null) {
                    iBulletLifecycleListener2.onOpen();
                }
                C2226341By9.LJ(C2226341By9.LIZ, c2226501ByP.LIZIZ, null, "onOpen", 6);
                C2226341By9.LJFF(c2226651Bye.LIZ);
            }

            @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
            public final void onLoadFailed(IBulletUIComponent iBulletUIComponent, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                BdpLogger.e(miniAppBulletPopup.LIZIZ(), "onLoadFailed", c2226501ByP.LIZ(), throwable);
                IBulletLifecycleListener iBulletLifecycleListener2 = iBulletLifecycleListener;
                if (iBulletLifecycleListener2 != null) {
                    iBulletLifecycleListener2.onLoadFailed(throwable);
                }
                if (zAreEqual && !this.a) {
                    LIZ("onLoadFailed");
                }
            }
        });
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(c2226501ByP.LJIIIZ);
        routerOpenConfig.setGlobalProps(linkedHashMap);
        boolean zLIZJ = ((MiniAppBulletPopup) aLambdaS67S0500000_47.l4).LIZJ((Activity) aLambdaS67S0500000_47.l2, (C2226651Bye) aLambdaS67S0500000_47.l3, routerOpenConfig);
        String strLIZIZ = ((MiniAppBulletPopup) aLambdaS67S0500000_47.l4).LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realOpenBullet result=");
        sb.append(zLIZJ);
        BdpLogger.i(strLIZIZ, StringBuilderCache.release(sb));
        if (zLIZJ) {
            IBulletLifecycleListener iBulletLifecycleListener2 = ((C2226651Bye) aLambdaS67S0500000_47.l3).LIZJ;
            if (iBulletLifecycleListener2 != null) {
                iBulletLifecycleListener2.onLoadSuccess(((C2226501ByP) aLambdaS67S0500000_47.l0).LIZ);
            }
        } else {
            IBulletLifecycleListener iBulletLifecycleListener3 = ((C2226651Bye) aLambdaS67S0500000_47.l3).LIZJ;
            if (iBulletLifecycleListener3 != null) {
                iBulletLifecycleListener3.onLoadFailed("load fail");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS67S0500000_47(RecommendGameView recommendGameView, RecommendGameView recommendGameView2, Ref.ObjectRef<List<C492110JBm>> objectRef, C06UJ c06uj, C06UI c06ui, GamePanelModel gamePanelModel) {
        super(0);
        this.$t = gamePanelModel;
        this.l4 = recommendGameView;
        this.l2 = recommendGameView2;
        this.l0 = objectRef;
        this.l1 = c06uj;
        this.l3 = c06ui;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS67S0500000_47(C2226501ByP c2226501ByP, MiniAppBulletPopup miniAppBulletPopup, Activity activity, C2226651Bye c2226651Bye, IBulletLifecycleListener iBulletLifecycleListener, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2226501ByP;
        this.l4 = miniAppBulletPopup;
        this.l2 = activity;
        this.l3 = c2226651Bye;
        this.l1 = iBulletLifecycleListener;
    }
}
