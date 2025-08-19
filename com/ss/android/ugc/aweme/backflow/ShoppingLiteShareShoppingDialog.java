package com.ss.android.ugc.aweme.backflow;

import X.C1027220cjF;
import X.C1HGI;
import X.C562150LuU;
import X.InterfaceC20666515nA;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.backflow.views.ReportTextView;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.share.command.CommandGood;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.command.SchemaDetail;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Arrays;
import java.util.Locale;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShoppingLiteShareShoppingDialog extends IShareShoppingDialog {
    public static final C562150LuU Companion = new Object() { // from class: X.0LuU
    };
    public final String command;
    public RemoteImageView ecAvatar;
    public DmtTextView ecButton;
    public View ecClose;
    public View ecLineBar;
    public DmtTextView ecNewerPrice;
    public DmtTextView ecPrice;
    public ReportTextView ecReportTextView;
    public DmtTextView ecSales;
    public DmtTextView ecTitle;
    public final String newerPrice;
    public final Schema schema;
    public final String tag;
    public TextView textView;
    public final String type;

    @Override // com.ss.android.ugc.aweme.backflow.IShareShoppingDialog
    public void gotoNextPage() {
        goToAnchorV3();
    }

    public void initViews() {
        this.ecAvatar = (RemoteImageView) findViewById(R.id.grc);
        this.ecTitle = (DmtTextView) findViewById(R.id.e0z);
        this.ecPrice = (DmtTextView) findViewById(R.id.g10);
        this.ecClose = findViewById(R.id.gse);
        this.ecSales = (DmtTextView) findViewById(R.id.g2k);
        this.ecButton = (DmtTextView) findViewById(R.id.gzs);
        this.ecReportTextView = (ReportTextView) findViewById(R.id.g2c);
        this.ecLineBar = findViewById(R.id.os__res_0x7f0a62cc);
        this.ecNewerPrice = (DmtTextView) findViewById(R.id.g1w);
    }

    @Override // com.ss.android.ugc.aweme.backflow.IShareShoppingDialog
    public void goToAnchorV3() {
        String rid;
        try {
            Schema schema = this.schema;
            if (schema != null) {
                schema.toString();
            }
            Schema schema2 = this.schema;
            if (schema2 != null) {
                C1027220cjF.LIZIZ().getShareService().LJII(schema2, this.type, this.command, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("share_back_page", "product_detail_fullscreen")), "");
            }
            Intent intent = new Intent(getContext(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
            intent.putExtra("from_token", this.type);
            Schema schema3 = this.schema;
            String strLJIILIIL = null;
            if (schema3 != null) {
                rid = schema3.getRid();
            } else {
                rid = null;
            }
            intent.putExtra("token_request_id", rid);
            Schema schema4 = this.schema;
            if (schema4 != null) {
                InterfaceC20666515nA shareService = C1027220cjF.LIZIZ().getShareService();
                String schema5 = schema4.getSchema();
                if (schema5 == null) {
                    schema5 = "";
                }
                strLJIILIIL = shareService.LJIILIIL(schema4, schema5, this.type, this.command);
            }
            intent.setData(Uri.parse(strLJIILIIL));
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(getContext(), intent);
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.sho91", "gotancv3", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void initData() {
        SchemaDetail schemeDetail;
        CommandGood goods;
        int i;
        Schema schema = this.schema;
        if (schema != null && (schemeDetail = schema.getSchemeDetail()) != null && (goods = schemeDetail.getGoods()) != null) {
            FrescoHelper.LJIIJJI(goods.getImg(), this.ecAvatar);
            RemoteImageView remoteImageView = this.ecAvatar;
            if (remoteImageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new ACListenerS50S0100000_13(this, 14));
            }
            DmtTextView dmtTextView = this.ecTitle;
            if (dmtTextView != null) {
                dmtTextView.setText(goods.getTitle());
            }
            DmtTextView dmtTextView2 = this.ecSales;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(getContext().getString(R.string.__res_0x7f11816a, C1HGI.LIZIZ(goods.getSales())));
            }
            DmtTextView dmtTextView3 = this.ecPrice;
            if (dmtTextView3 != null) {
                Context context = getContext();
                if (goods.getMinPrice() == goods.getMaxPrice()) {
                    i = R.string.__res_0x7f118146;
                } else {
                    i = R.string.__res_0x7f118147;
                }
                SpannableString spannableString = new SpannableString(context.getString(i, getPrice(goods.getMinPrice())));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) UIUtils.dip2Px(getContext(), 12.0f)), 0, 1, 17);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) UIUtils.dip2Px(getContext(), 14.0f)), 1, spannableString.length(), 17);
                dmtTextView3.setText(spannableString);
            }
        }
        DmtTextView dmtTextView4 = this.ecButton;
        if (dmtTextView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView4, new ACListenerS50S0100000_13(this, 15));
        }
        View view = this.ecClose;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS50S0100000_13(this, 16));
        }
        ReportTextView reportTextView = this.ecReportTextView;
        if (reportTextView != null) {
            reportTextView.LJJ(this, this.type, this.tag, this.command, null, null);
        }
        if (StringUtilsKt.isNonNullOrEmpty(this.newerPrice)) {
            View view2 = this.ecLineBar;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            DmtTextView dmtTextView5 = this.ecNewerPrice;
            if (dmtTextView5 != null) {
                dmtTextView5.setVisibility(0);
            }
            DmtTextView dmtTextView6 = this.ecNewerPrice;
            if (dmtTextView6 != null) {
                dmtTextView6.setText(this.newerPrice);
                return;
            }
            return;
        }
        View view3 = this.ecLineBar;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        DmtTextView dmtTextView7 = this.ecNewerPrice;
        if (dmtTextView7 == null) {
            return;
        }
        dmtTextView7.setVisibility(8);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d33d3);
        initViews();
        initData();
    }

    private final String getPrice(long j) {
        long j2 = 100;
        if (j % j2 == 0) {
            return String.valueOf(j / j2);
        }
        if (j % 10 == 0) {
            String str = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(j / 100.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        String str2 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(j / 100.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingLiteShareShoppingDialog(Context context, Schema schema, String type, String tag, String command, String str) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(command, "command");
        this.schema = schema;
        this.type = type;
        this.tag = tag;
        this.command = command;
        this.newerPrice = str;
    }
}
