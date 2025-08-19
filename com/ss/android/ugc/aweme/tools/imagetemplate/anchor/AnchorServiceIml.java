package com.ss.android.ugc.aweme.tools.imagetemplate.anchor;

import X.C0RF0;
import X.C1G59;
import X.C20845416av;
import X.C2317371Fga;
import X.C544310LGg;
import X.C681840Qi3;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.image.ImageTemplateService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.tools_detail.ToolsDetailRouteServiceImpl;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS0S4100000_9;
import kotlin.jvm.internal.ALambdaS0S5300000_48;
import kotlin.jvm.internal.ALambdaS1S4000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class AnchorServiceIml implements ImageTemplateService {
    public static volatile AnchorServiceIml LIZ;

    public static AnchorServiceIml LIZLLL() {
        if (LIZ == null) {
            synchronized (AnchorServiceIml.class) {
                if (LIZ == null) {
                    LIZ = new AnchorServiceIml();
                }
            }
        }
        return LIZ;
    }

    static {
        Application application = C2317371Fga.LIZ;
        C2317371Fga.LJIIL.getClass();
        C0RF0.LIZ(application, "guide");
    }

    @Override // com.ss.android.ugc.aweme.image.ImageTemplateService
    public final void LIZ(Activity activity, Aweme aweme, String str, String str2, String str3, String str4) {
        if (activity == null || str == null) {
            return;
        }
        C1G59.LJIILIIL(C20845416av.LIZIZ, "anchorClick AB to Detail");
        if (aweme != null) {
            ToolsDetailRouteServiceImpl.LJI().LIZ(activity, aweme, str, str2, str3, str4);
        }
    }

    @Override // com.ss.android.ugc.aweme.image.ImageTemplateService
    public final void LIZIZ(final FragmentActivity fragmentActivity, final String str, final String str2, final String str3, final String str4, final String str5) {
        final Aweme aweme = null;
        if (fragmentActivity == null || str == null || str2 == null) {
            return;
        }
        CreativePermissionManager.LIZIZ(fragmentActivity, 2, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.imagetemplate.anchor.AnchorServiceIml$jumpToAlbum$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                AnchorServiceIml anchorServiceIml = this.this$0;
                Activity activity = fragmentActivity;
                String str6 = str;
                String str7 = str2;
                Aweme aweme2 = aweme;
                String str8 = str3;
                String str9 = str4;
                anchorServiceIml.getClass();
                AnchorServiceIml.LIZJ(activity, str6, str7, aweme2, str8, str9);
                return Unit.INSTANCE;
            }
        }, new ALambdaS0S5300000_48(fragmentActivity, this, str, str2, (Aweme) null, str3, str4, str5, 1));
    }

    public static void LIZJ(Activity activity, String str, String str2, Aweme aweme, String str3, String str4) {
        C544310LGg.LIZJ.LJIIJ("anchorClick AB to album");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
            Creation creation = CreationDslKt.creation(new ALambdaS1S4000000_9(string, str3, str, str2, 3));
            IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
            AlbumComposer album = creation.getAlbum();
            Intrinsics.checkNotNull(album);
            iComposerServiceComposerService.startAlbum(activity, album, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
        } else {
            C681840Qi3 c681840Qi3 = new C681840Qi3(24);
            c681840Qi3.LIZJ = "xingtu_anchor";
            c681840Qi3.LJJIIJ(AlbumSelectState.ONLY_MULTI_PHOTO);
            c681840Qi3.LJFF(1, 1);
            c681840Qi3.LJIIL("该模版仅支持单张图片");
            c681840Qi3.LJIIIZ(true);
            c681840Qi3.LIZIZ = string;
            c681840Qi3.LIZLLL = str3;
            Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
            bundleLIZLLL.putString("image_template_id", str);
            bundleLIZLLL.putString("image_template_model", str2);
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService().startChooseMediaActivity(activity, bundleLIZLLL);
        }
        CreativeMonitorExperiment.LJII("shoot", new ALambdaS0S4100000_9(str, aweme, str3, str4, string, 4));
    }
}
