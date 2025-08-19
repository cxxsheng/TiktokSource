package com.ss.android.ugc.aweme.profile.cardentry;

import X.C2227308hI;
import X.C415210G9s;
import android.graphics.drawable.ColorDrawable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.profile.model.CardEntryControlsTipsInfo;
import com.ss.android.ugc.aweme.profile.model.ToolBarStyle;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class CardEntryControlTipHelper {
    public final CardEntryControlTip LIZ;
    public final User LIZIZ;

    public final void LIZIZ() {
        ToolBarStyle lightStyle;
        CardEntryControlsTipsInfo cardEntryControlsTipsInfo = this.LIZIZ.getCardEntryControlsTipsInfo();
        if (cardEntryControlsTipsInfo == null) {
            ViewExtensionsKt.makeGone(this.LIZ);
            return;
        }
        ViewExtensionsKt.LJIIIIZZ(this.LIZ);
        this.LIZ.getTipText().setText(cardEntryControlsTipsInfo.getText());
        ViewExtensionFunctionsKt.onDebounceClick(500L, this.LIZ, new ALambdaS481S0200000_8(this, cardEntryControlsTipsInfo, 96));
        if (TiktokSkinHelper.isNightMode()) {
            lightStyle = cardEntryControlsTipsInfo.getDarkStyle();
        } else {
            lightStyle = cardEntryControlsTipsInfo.getLightStyle();
        }
        if (lightStyle == null) {
            return;
        }
        try {
            this.LIZ.getTipText().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(lightStyle.getTextColor()));
            this.LIZ.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(lightStyle.getBackgroundColor())));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.car1.car28", "ud", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(lightStyle.getNoticeIconUrlModel()));
        lightenImageRequestBuilderLoad.callerId("card_entry_control_left_icon");
        lightenImageRequestBuilderLoad.with(this.LIZ.getContext());
        lightenImageRequestBuilderLoad.into(this.LIZ.getLeftIcon());
        lightenImageRequestBuilderLoad.display();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(lightStyle.getClickIconUrlModel()));
        lightenImageRequestBuilderLoad2.callerId("card_entry_control_right_icon");
        lightenImageRequestBuilderLoad2.with(this.LIZ.getContext());
        lightenImageRequestBuilderLoad2.into(this.LIZ.getRightIcon());
        lightenImageRequestBuilderLoad2.display();
    }

    public CardEntryControlTipHelper(CardEntryControlTip tips, User user) {
        Intrinsics.checkNotNullParameter(tips, "tips");
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ = tips;
        this.LIZIZ = user;
    }

    public static void LIZ(CardEntryControlsTipsInfo cardEntryControlsTipsInfo, String str, String str2) {
        C415210G9s c415210G9s = new C415210G9s("profile_card_entry_control_bar");
        c415210G9s.LIZJ.put("service_component_toolbar", FormatExtensionKtKt.toJSONString(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("report_type", str2), TuplesKt.to("user_id", str), TuplesKt.to("tool_bar_id", cardEntryControlsTipsInfo.getId()), TuplesKt.to("type", Integer.valueOf(cardEntryControlsTipsInfo.getType())))));
        PandaNetworkKt.LIZ(c415210G9s, PandaNetApi.RecordEnterProfile, AFLambdaS362S0000000_9.get$arr$(BuildConfig.VERSION_CODE));
    }
}
