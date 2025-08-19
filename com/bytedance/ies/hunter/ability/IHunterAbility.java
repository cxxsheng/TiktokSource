package com.bytedance.ies.hunter.ability;

import android.view.View;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public interface IHunterAbility extends IHunterLifecycle {
    String getAbilityId();

    List<View> getChildViews();

    boolean matchRules(HunterContext hunterContext);

    void processRawSchema(IHunterUri iHunterUri);

    public static final class DefaultImpls {
        public static IBulletLifeCycle getBulletLifecycle(IHunterAbility iHunterAbility) {
            return null;
        }

        public static IBulletPerfClient getBulletPerfClient(IHunterAbility iHunterAbility) {
            return null;
        }

        public static boolean matchRules(IHunterAbility iHunterAbility, HunterContext hunterContext) {
            return true;
        }

        public static void onDestroy(IHunterAbility iHunterAbility) {
        }

        public static void onHunterBind(IHunterAbility iHunterAbility, HunterContext hunterContext) {
        }

        @Deprecated(message = "废弃，不建议使用")
        public static void onHunterProcessContextProviderFactory(IHunterAbility iHunterAbility, ContextProviderFactory contextProviderFactory) {
        }

        public static void onHunterProcessTemplateData(IHunterAbility iHunterAbility, LynxInitDataWrapper lynxInitDataWrapper) {
        }

        public static void onHunterProcessUri(IHunterAbility iHunterAbility, IHunterUri iHunterUri) {
        }

        public static void onJSRuntimeReady(IHunterAbility iHunterAbility) {
        }

        public static void onLoadSuccess(IHunterAbility iHunterAbility, String str) {
        }

        public static void processRawSchema(IHunterAbility iHunterAbility, IHunterUri rawUri) {
            Intrinsics.checkNotNullParameter(rawUri, "rawUri");
        }

        public static List<View> getChildViews(IHunterAbility iHunterAbility) {
            return CollectionsKt__CollectionsKt.emptyList();
        }

        public static String getAbilityId(IHunterAbility iHunterAbility) {
            String simpleName = iHunterAbility.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "this.javaClass.simpleName");
            return simpleName;
        }

        public static void onHunterBindEnd(IHunterAbility iHunterAbility, HunterBindParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
        }

        public static void onHunterBindStart(IHunterAbility iHunterAbility, HunterBindParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
        }

        public static void onHunterCreateViewEnd(IHunterAbility iHunterAbility, HunterCreateViewParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
        }

        public static void onHunterCreateViewStart(IHunterAbility iHunterAbility, HunterCreateViewParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
        }

        public static void onHunterLoadEnd(IHunterAbility iHunterAbility, HunterLoadParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
        }

        public static void onHunterLoadStart(IHunterAbility iHunterAbility, HunterLoadParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
        }

        public static void onHunterProcessEnd(IHunterAbility iHunterAbility, HunterProcessParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
        }

        public static void onHunterProcessStart(IHunterAbility iHunterAbility, HunterProcessParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
        }
    }
}
