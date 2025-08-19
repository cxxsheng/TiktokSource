package com.ss.android.ugc.aweme.base.module.header.component.xigua;

import X.AbstractC870630Xys;
import X.C863000XmZ;
import X.C863060Xmf;
import X.C863150Xmo;
import X.C863950Xo6;
import X.C864500Xoz;
import X.InterfaceC864550Xp4;
import X.InterfaceC864560Xp5;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.discover.mixfeed.components.header.avatar.model.AvatarSize;
import com.ss.android.ugc.aweme.discover.mixfeed.components.header.header_group.HeaderGroupComponentModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class XiGuaHeaderModule extends HeaderGroupComponentModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "XiGuaHeaderModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.components.header.header_group.HeaderGroupComponentModule
    public final InterfaceC864560Xp5<SearchCardParams, C863150Xmo> LJJIIJ() {
        return new C863950Xo6() { // from class: X.0Xo7
            @Override // X.C863950Xo6
            public final C863970Xo8 LIZIZ(SearchCardParams sourceModel) {
                Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
                return new C863970Xo8(new C863980Xo9(null, true, Integer.valueOf(R.drawable.__res_0x7f08556b), 9), null, AvatarSize.SIZE_40, null, null, 54);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.components.header.header_group.HeaderGroupComponentModule
    public final List<QIPresenter> LJJIIJZLJL(final InterfaceC864550Xp4<SearchCardParams, C863060Xmf> modelProvider) {
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        return CollectionsKt__CollectionsJVMKt.listOf(new AbstractC870630Xys<SearchCardParams, C863000XmZ>(modelProvider) { // from class: X.0Xnw
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(modelProvider);
                Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC870630Xys
            public final void T(C863000XmZ c863000XmZ) {
                C863000XmZ moduleModel = c863000XmZ;
                Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
                String str = moduleModel.e;
                C863000XmZ c863000XmZ2 = (C863000XmZ) this.b;
                if (c863000XmZ2 != null && str != null) {
                    Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                    builderBuildUpon.appendQueryParameter(Scene.SCENE_SERVICE, MicroConstants.Scene.IXIGUA_FULL_SCREEN_PLAYER);
                    builderBuildUpon.appendQueryParameter("launch_from", "ixigua_full_screen_player");
                    builderBuildUpon.appendQueryParameter("location", "head");
                    if (!c863000XmZ2.f) {
                        final String string = builderBuildUpon.toString();
                        ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0XGw
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (!TextUtils.isEmpty(string)) {
                                    BdpApiUtils.isAppBrandSchema(string);
                                    MiniAppServiceProxy.inst().getService().preloadMiniApp(string);
                                }
                            }
                        });
                    }
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XiGuaHeaderModule(C864500Xoz bizProcessor, View view) {
        super(new C864500Xoz(bizProcessor, null), view);
        Intrinsics.checkNotNullParameter(bizProcessor, "bizProcessor");
    }
}
