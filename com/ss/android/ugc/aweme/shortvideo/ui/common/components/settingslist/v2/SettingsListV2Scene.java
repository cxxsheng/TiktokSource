package com.ss.android.ugc.aweme.shortvideo.ui.common.components.settingslist.v2;

import X.C042B;
import X.C0TED;
import X.C0TEE;
import X.C1386500m4j;
import Y.AComparatorS71S0000000_18;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.publish.settingsmanager.BaseSettingsManager;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.display.PublishPageSettingsContainer;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishLayoutViewIds;
import com.ss.android.ugc.aweme.shortvideo.view.TouchWatcherLinearLayout;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS97S0201000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SettingsListV2Scene extends UIScene<C0TED, C0TEE> {
    public static final /* synthetic */ int a = 0;

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        TouchWatcherLinearLayout touchWatcherLinearLayout = (TouchWatcherLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pug);
        C042B c042b = new C042B() { // from class: X.0TEf
            @Override // X.C042B
            public final boolean LIZ() {
                return this.LIZ.getUiActions().LIZ.invoke().booleanValue();
            }
        };
        touchWatcherLinearLayout.getClass();
        touchWatcherLinearLayout.a.add(c042b);
        PublishPageSettingsContainer publishPageSettingsContainer = (PublishPageSettingsContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xzq);
        BaseSettingsManager settingsManager = getUiStates().getState().LIZ;
        publishPageSettingsContainer.getClass();
        Intrinsics.checkNotNullParameter(settingsManager, "settingsManager");
        int i = 0;
        for (Object obj : CollectionsKt___CollectionsKt.sortedWith(settingsManager.LIZLLL(DisplayPosition.PUBLISH_EXTEND_AREA), new AComparatorS71S0000000_18(2))) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ((BasePublishSettingItem) obj).LJIILL(publishPageSettingsContainer.a, this, publishPageSettingsContainer, DisplayPosition.PUBLISH_EXTEND_AREA, i);
            i = i2;
        }
        if (getUiStates().getState().LIZIZ) {
            ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fsc)).inflate();
        }
        if (getUiStates().getState().LIZJ && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.odo)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(UGFileUtilsKt.getContext().getResources(), R.color.__res_0x7f0600fc));
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        int iLIZ = PublishLayoutViewIds.LIZ("scene_publish_settings_list_v2");
        if (C1386500m4j.LIZ(iLIZ, "SettingsListV2Scene")) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            View viewLIZIZ = C1386500m4j.LIZIZ(iLIZ, activityRequireActivity, "SettingsListV2Scene", new ALambdaS97S0201000_1(iLIZ, inflater, container, 5));
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewLIZIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, iLIZ, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
