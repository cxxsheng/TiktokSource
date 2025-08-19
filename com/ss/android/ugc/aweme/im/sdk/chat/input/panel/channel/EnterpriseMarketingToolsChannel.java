package com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel;

import X.AbstractC1718440ui7;
import X.C01Z8;
import X.C1831510xeU;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.EnterpriseMarketingToolsAuthorityApi;
import com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.EnterpriseMarketingToolsAuthorityResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.EnterpriseMarketingToolsAuthorityResponseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.EnterpriseMarketingToolsChannel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class EnterpriseMarketingToolsChannel extends AbstractC1718440ui7 {
    public static final /* synthetic */ int LJIIL = 0;
    public DmtLoadingDialog LJIIJ;
    public Integer LJIIJJI;

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return 14;
    }

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final int LJ() {
        return R.drawable.im_ic_enterprise_marketing_tools;
    }

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final int LJFF() {
        return R.string.__res_0x7f114427;
    }

    @Override // X.AbstractC1718440ui7
    public final int LJIIJ() {
        return R.drawable.im_ic_enterprise_marketing_tools;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterpriseMarketingToolsChannel(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.AbstractC1722200uoB
    public final boolean LJII(Context context, Fragment fragment) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        DmtLoadingDialog dmtLoadingDialog = new DmtLoadingDialog(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dmtLoadingDialog);
        this.LJIIJ = dmtLoadingDialog;
        final ALambdaS926S0100000_42 aLambdaS926S0100000_42 = new ALambdaS926S0100000_42(this, 263);
        EnterpriseMarketingToolsAuthorityApi.LIZ.getClass();
        EnterpriseMarketingToolsAuthorityApi value = EnterpriseMarketingToolsAuthorityApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        EnterpriseMarketingToolsAuthorityApi enterpriseMarketingToolsAuthorityApi = value;
        if (this.LIZ.LIZ.isGroupChat()) {
            str = "im_group_biztool";
        } else {
            str = "im_biztool";
        }
        C1831510xeU.LIZJ(enterpriseMarketingToolsAuthorityApi.getEnterpriseMarketingToolsUrl(1128L, "BizTool", str), new ApiObserver<EnterpriseMarketingToolsAuthorityResponse>() { // from class: X.16ZM
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onError:");
                sb.append(e.getMessage());
                IMLog.e("EnterpriseMarketingToolsChannel", StringBuilderCache.release(sb));
                this.d.LJIIJJI = -1;
                this.d.getClass();
                EnterpriseMarketingToolsChannel.LJIILL("", "", false, false);
                aLambdaS926S0100000_42.invoke(null);
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(EnterpriseMarketingToolsAuthorityResponse enterpriseMarketingToolsAuthorityResponse) {
                Integer status;
                String strLJJLIIIJLJLI;
                EnterpriseMarketingToolsAuthorityResponseContent enterpriseMarketingToolsAuthorityResponseContentLJJLIIIJLJLI;
                EnterpriseMarketingToolsAuthorityResponseContent enterpriseMarketingToolsAuthorityResponseContentLJJLIIIJLJLI2;
                EnterpriseMarketingToolsAuthorityResponse enterpriseMarketingToolsAuthorityResponse2 = enterpriseMarketingToolsAuthorityResponse;
                this.d.LJIIJJI = 0;
                if (enterpriseMarketingToolsAuthorityResponse2 != null && (enterpriseMarketingToolsAuthorityResponseContentLJJLIIIJLJLI2 = enterpriseMarketingToolsAuthorityResponse2.LJJLIIIJLJLI()) != null) {
                    status = enterpriseMarketingToolsAuthorityResponseContentLJJLIIIJLJLI2.getStatus();
                } else {
                    status = null;
                }
                if (status != null && status.intValue() == 2) {
                    EnterpriseMarketingToolsChannel enterpriseMarketingToolsChannel = this.d;
                    String strLJJLIIIJLJLI2 = enterpriseMarketingToolsAuthorityResponse2.LJJLIIIJLJLI().LJJLIIIJLJLI();
                    String strLJJLIIIJLJLI3 = enterpriseMarketingToolsAuthorityResponse2.LJJLIIIJLJLI().LJJLIIIJLJLI();
                    enterpriseMarketingToolsChannel.getClass();
                    EnterpriseMarketingToolsChannel.LJIILL(strLJJLIIIJLJLI2, strLJJLIIIJLJLI3, true, false);
                    aLambdaS926S0100000_42.invoke(enterpriseMarketingToolsAuthorityResponse2.LJJLIIIJLJLI().LJJLIIIJLJLI());
                    return;
                }
                EnterpriseMarketingToolsChannel enterpriseMarketingToolsChannel2 = this.d;
                if (enterpriseMarketingToolsAuthorityResponse2 != null && (enterpriseMarketingToolsAuthorityResponseContentLJJLIIIJLJLI = enterpriseMarketingToolsAuthorityResponse2.LJJLIIIJLJLI()) != null) {
                    strLJJLIIIJLJLI = enterpriseMarketingToolsAuthorityResponseContentLJJLIIIJLJLI.LJJLIIIJLJLI();
                } else {
                    strLJJLIIIJLJLI = null;
                }
                enterpriseMarketingToolsChannel2.getClass();
                EnterpriseMarketingToolsChannel.LJIILL(strLJJLIIIJLJLI, "", true, true);
                aLambdaS926S0100000_42.invoke(null);
            }
        }, null);
        return true;
    }

    public static void LJIILL(String str, String str2, boolean z, boolean z2) {
        String marketingPage;
        try {
            marketingPage = C01Z8.LIZIZ.LIZ.getAwemeFeElite().getMarketingPage();
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.inp.pa.cha1.ent79", "gsetur", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            marketingPage = null;
        }
        if (marketingPage == null || marketingPage.length() == 0) {
            marketingPage = "aweme://lynxview/?hide_nav_bar=1&channel=mp_lynx_im_marketing_tool&bundle=homeList.js";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_enterprise", Boolean.TRUE);
        eventMapBuilderNewBuilder.appendParam("request_success", Boolean.valueOf(z));
        eventMapBuilderNewBuilder.appendParam("has_permission", Boolean.valueOf(z2));
        eventMapBuilderNewBuilder.appendParam("schema_no_permission", str);
        eventMapBuilderNewBuilder.appendParam("schema_has_permission", marketingPage);
        if (str2 == null || str2.length() == 0) {
            str2 = marketingPage;
        }
        eventMapBuilderNewBuilder.appendParam("real_transfer_schema", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enterprise_im_marketing_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.EnterpriseMarketingToolsChannel", "com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.EnterpriseMarketingToolsChannel", "mobRequestMenu", "(ZZLjava/lang/String;Ljava/lang/String;)V", "0");
    }
}
