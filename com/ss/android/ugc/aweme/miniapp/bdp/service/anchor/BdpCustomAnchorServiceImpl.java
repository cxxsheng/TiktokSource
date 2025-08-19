package com.ss.android.ugc.aweme.miniapp.bdp.service.anchor;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.bdp.app.miniapp.bdpservice.anchor.BdpAnchorService;
import com.bytedance.bdp.app.miniapp.bdpservice.anchor.IBdpAnchorView;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpCustomAnchorServiceImpl implements BdpAnchorService {
    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.anchor.BdpAnchorService
    public final boolean isSupportVideoAnchorMount(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (!LIZIZ(appContext) && !LIZ(appContext)) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(BdpAppContext bdpAppContext) {
        String customField;
        SchemaInfo schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        if (schemeInfo == null || (customField = schemeInfo.getCustomField("mission_anchor")) == null) {
            customField = "0";
        }
        if (!Intrinsics.areEqual(customField, ProfileManager.VERSION) && !Intrinsics.areEqual(customField, "2")) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(BdpAppContext bdpAppContext) {
        String scene;
        SchemaInfo schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        if (schemeInfo != null && (scene = schemeInfo.getScene()) != null) {
            if (Intrinsics.areEqual(scene, MicroConstants.Scene.PUBLISH_ANCHOR_POINT) || Intrinsics.areEqual(scene, MicroConstants.Scene.PUBLISH_PAGE)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.anchor.BdpAnchorService
    public final IBdpAnchorView getBdpAnchorView(ConstraintLayout container, BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        SchemaInfo schemeInfo = appContext.getAppInfo().getSchemeInfo();
        if (schemeInfo == null) {
            return null;
        }
        String scene = schemeInfo.getScene();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start create anchor view, scene: ");
        sb.append(scene);
        BdpLogger.i("BdpCustomAnchorServiceImpl", StringBuilderCache.release(sb));
        if (LIZIZ(appContext)) {
            return new VideoAnchorView(container, appContext);
        }
        if (Intrinsics.areEqual(scene, MicroConstants.Scene.LIVE_ANCHOR_POINT)) {
            String customField = schemeInfo.getCustomField("shelf_ability");
            String str = "0";
            if (customField == null) {
                customField = "0";
            }
            boolean zAreEqual = Intrinsics.areEqual(customField, ProfileManager.VERSION);
            String customField2 = schemeInfo.getCustomField("live_share");
            if (customField2 != null) {
                str = customField2;
            }
            boolean zAreEqual2 = Intrinsics.areEqual(str, ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("create live anchor view, shelf enabled: ");
            sb2.append(zAreEqual);
            sb2.append(",, share enabled: ");
            sb2.append(zAreEqual2);
            BdpLogger.i("BdpCustomAnchorServiceImpl", StringBuilderCache.release(sb2));
            if (zAreEqual) {
                return new LiveShelfAnchorView(container, appContext);
            }
            if (!zAreEqual2) {
                return null;
            }
            return new LiveShareAnchorView(container, appContext);
        }
        if (!LIZ(appContext)) {
            return null;
        }
        return new MissionAnchorView(container, appContext);
    }
}
