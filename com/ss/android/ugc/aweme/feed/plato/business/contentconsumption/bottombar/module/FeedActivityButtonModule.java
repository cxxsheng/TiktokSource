package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.module;

import X.C1067860dmn;
import X.C21643219gJ;
import X.C21643319gK;
import X.C784110Uic;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeActivity;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.experiment.UGActivityShowExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.presenter.FeedActivityButtonResourcePresenter;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.BottomActionViewPriority;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.ugc.aweme.large_font_mode_api.scale.ViewZoomApiKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes40.dex */
public final class FeedActivityButtonModule extends FeedBottomBaseModule {
    public static final Lazy<C21643219gJ> d = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(535));

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String groupId() {
        return "ENTRY_ACTION_BUTTON";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedActivityButtonModule";
    }

    public FeedActivityButtonModule() {
        super(-1);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedActivityButtonResourcePresenter();
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        int i = BottomActionViewPriority.LIZ;
        return 90000;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d07c1, viewGroup, false);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            ViewZoomApiKt.LIZ(Integer.valueOf(marginLayoutParams.rightMargin));
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        String activityTag;
        boolean z;
        C21643319gK curActivityButtonSettings;
        String activityType;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        AwemeActivity awemeActivity = aweme.getAwemeActivity();
        String str = "";
        if (awemeActivity == null || (activityTag = awemeActivity.getActivityTag()) == null) {
            activityTag = "";
        }
        AwemeActivity awemeActivity2 = aweme.getAwemeActivity();
        if (awemeActivity2 != null && (activityType = awemeActivity2.getActivityType()) != null) {
            str = activityType;
        }
        boolean z2 = false;
        if (activityTag.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z && str.length() != 0) {
            Lazy<C21643219gJ> lazy = d;
            C21643219gJ value = lazy.getValue();
            C1067860dmn shouldShowButtonData = null;
            if (value != null) {
                curActivityButtonSettings = value.getCurActivityButtonSettings(activityTag, str);
            } else {
                curActivityButtonSettings = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FeedActivityButtonModule-> visibility(): activityTag = ");
            sb.append(activityTag);
            sb.append(", activityType=");
            sb.append(str);
            sb.append(", activityButtonSettings = ");
            sb.append(curActivityButtonSettings);
            ALog.i("FeedActivityButton", StringBuilderCache.release(sb));
            C784110Uic c784110Uic = BottomActionReverseConfig.LIZ;
            boolean zLIZIZ = BottomActionReverseConfig.LIZIZ(aweme, 4, eventType, null);
            if (Intrinsics.areEqual(eventType, "homepage_hot") && !params.isBasicMode && ((Boolean) UGActivityShowExperiment.LIZ.getValue()).booleanValue() && curActivityButtonSettings != null && !StringsKt__StringsKt.isBlank(activityTag) && !StringsKt__StringsKt.isBlank(str) && !zLIZIZ) {
                String strLIZ = curActivityButtonSettings.LIZ();
                String strLIZIZ = curActivityButtonSettings.LIZIZ();
                C21643219gJ value2 = lazy.getValue();
                if (value2 != null) {
                    shouldShowButtonData = value2.getShouldShowButtonData(activityTag, str);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("FeedActivityButtonModule-> visibility(): aweme activityTag: ");
                sb2.append(activityTag);
                sb2.append(", aweme activityType: ");
                sb2.append(str);
                sb2.append(", settings activityTag: ");
                sb2.append(strLIZ);
                sb2.append(", settings activityType: ");
                sb2.append(strLIZIZ);
                sb2.append(" settingControl: true");
                ALog.d("FeedActivityButton", StringBuilderCache.release(sb2));
                if (shouldShowButtonData != null && Intrinsics.areEqual(strLIZIZ, str) && Intrinsics.areEqual(strLIZ, activityTag)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("FeedActivityButtonModule-> visibility(): 显示活动Button: activityTag = ");
                    sb3.append(activityTag);
                    sb3.append(", activityType=");
                    sb3.append(str);
                    ALog.d("FeedActivityButton", StringBuilderCache.release(sb3));
                    return 0;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("FeedActivityButtonModule-> visibility(): 不显示活动Button: 因为ActivityTag或ActivityTap不匹配 activityTag = ");
                sb4.append(activityTag);
                sb4.append(", activityType=");
                sb4.append(str);
                ALog.d("FeedActivityButton", StringBuilderCache.release(sb4));
                return 8;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("FeedActivityButtonModule-> visibility(): 不满足展示条件，隐藏Activity Button: eventType = ");
            sb5.append(eventType);
            sb5.append(", UGActivityShowExperiment.shouldShow() = ");
            if (((Boolean) UGActivityShowExperiment.LIZ.getValue()).booleanValue()) {
                z2 = true;
            }
            sb5.append(z2);
            sb5.append(", params.isBasicMode = ");
            sb5.append(params.isBasicMode);
            sb5.append(", activityButtonSettings = ");
            sb5.append(curActivityButtonSettings);
            sb5.append(", activityTag = ");
            sb5.append(activityTag);
            sb5.append(", activityType = ");
            sb5.append(str);
            sb5.append(", shouldReverse = ");
            sb5.append(zLIZIZ);
            ALog.i("FeedActivityButton", StringBuilderCache.release(sb5));
            return 8;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("FeedActivityButtonModule-> visibility(): activityTag.isNullOrEmpty() || activityType.isNullOrEmpty(): activityTag = ");
        sb6.append(activityTag);
        sb6.append(", activityType=");
        sb6.append(str);
        ALog.i("FeedActivityButton", StringBuilderCache.release(sb6));
        return 8;
    }
}
