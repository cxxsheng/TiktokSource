package kotlin.jvm.internal;

import X.C491900JAr;
import android.app.Activity;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl;
import com.bytedance.bdp.app.miniapp.se.favorite.FavoriteServiceImpl;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget;
import com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.ServiceCallback;
import com.bytedance.minigame.webglgame.launch.UnityGameWebGLPrePackageLoadLauncher;
import com.tt.miniapp.favorite.FavoriteGuideModel;
import com.tt.miniapp.favorite.FavoriteGuideWidgetService;
import java.util.ArrayList;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public class ALambdaS12S3200000_11 extends Lambda implements Function2 {
    public final int $t;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S3200000_11 aLambdaS12S3200000_11, Object obj, Object obj2) {
        String str;
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        MiniAppFileDao miniAppFileDao = (MiniAppFileDao) aLambdaS12S3200000_11.l3;
        if (aLambdaS12S3200000_11.s1 != null) {
            str = "";
        } else {
            str = aLambdaS12S3200000_11.s2;
        }
        return miniAppFileDao.loadAppConfig(str).join(new ALambdaS51S2200000_11((MiniAppFileDao) aLambdaS12S3200000_11.l3, aLambdaS12S3200000_11.s2, aLambdaS12S3200000_11.s0, (MiniAppPkgSourcesImpl) aLambdaS12S3200000_11.l4, 5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S3200000_11 aLambdaS12S3200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return ((FavoriteGuideWidgetService) ((FavoriteServiceImpl) aLambdaS12S3200000_11.l4).getAppContext().getService(FavoriteGuideWidgetService.class)).show((Activity) aLambdaS12S3200000_11.l3, new FavoriteGuideModel(aLambdaS12S3200000_11.s2, aLambdaS12S3200000_11.s0, aLambdaS12S3200000_11.s1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS12S3200000_11 aLambdaS12S3200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        final Activity activity = (Activity) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (activity != null) {
            C491900JAr c491900JAr = new C491900JAr(aLambdaS12S3200000_11.s2, aLambdaS12S3200000_11.s0, aLambdaS12S3200000_11.s1);
            FavoriteGuideWidget favoriteGuideWidget = (FavoriteGuideWidget) ((com.minigame.merge.miniapp.business.favorite.FavoriteServiceImpl) aLambdaS12S3200000_11.l4).getAppContext().getService(FavoriteGuideWidget.class);
            final com.minigame.merge.miniapp.business.favorite.FavoriteServiceImpl favoriteServiceImpl = (com.minigame.merge.miniapp.business.favorite.FavoriteServiceImpl) aLambdaS12S3200000_11.l4;
            favoriteGuideWidget.registerCallback(new FavoriteGuideWidget.Callback() { // from class: X.0JAp
                @Override // com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget.Callback
                public final Activity getActivity() {
                    return activity;
                }

                @Override // com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget.Callback
                public final boolean isGame() {
                    return favoriteServiceImpl.getAppContext().getAppInfo().isGame();
                }
            });
            final FavoriteService.ShowFavoriteGuideCallback showFavoriteGuideCallback = (FavoriteService.ShowFavoriteGuideCallback) aLambdaS12S3200000_11.l3;
            return favoriteGuideWidget.show(c491900JAr, new ServiceCallback() { // from class: X.0JB3
                @Override // com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.ServiceCallback
                public final void callBack(SandboxJsonObject sandboxJsonObject) {
                    FavoriteService.ShowFavoriteGuideCallback showFavoriteGuideCallback2 = showFavoriteGuideCallback;
                    if (showFavoriteGuideCallback2 != null) {
                        showFavoriteGuideCallback2.callBack(sandboxJsonObject);
                    }
                }
            });
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0208  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS12S3200000_11 r26, java.lang.Object r27, java.lang.Object r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS12S3200000_11.invoke$2(kotlin.jvm.internal.ALambdaS12S3200000_11, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS12S3200000_11(ArrayList arrayList, ArrayList<String> arrayList2, String str, String str2, String str3, UnityGameWebGLPrePackageLoadLauncher unityGameWebGLPrePackageLoadLauncher) {
        super(2);
        this.$t = unityGameWebGLPrePackageLoadLauncher;
        this.l3 = arrayList;
        this.s0 = arrayList2;
        this.s2 = str;
        this.s1 = str2;
        this.l4 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S3200000_11(MiniAppFileDao miniAppFileDao, String str, String str2, String str3, MiniAppPkgSourcesImpl miniAppPkgSourcesImpl, int i) {
        super(2);
        this.$t = i;
        this.l3 = miniAppFileDao;
        this.s1 = str;
        this.s2 = str2;
        this.s0 = str3;
        this.l4 = miniAppPkgSourcesImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S3200000_11(String str, String str2, String str3, FavoriteServiceImpl favoriteServiceImpl, Activity activity, int i) {
        super(2);
        this.$t = i;
        this.s2 = str;
        this.s0 = str2;
        this.s1 = str3;
        this.l4 = favoriteServiceImpl;
        this.l3 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S3200000_11(String str, String str2, String str3, com.minigame.merge.miniapp.business.favorite.FavoriteServiceImpl favoriteServiceImpl, FavoriteService.ShowFavoriteGuideCallback showFavoriteGuideCallback, int i) {
        super(2);
        this.$t = i;
        this.s2 = str;
        this.s0 = str2;
        this.s1 = str3;
        this.l4 = favoriteServiceImpl;
        this.l3 = showFavoriteGuideCallback;
    }
}
