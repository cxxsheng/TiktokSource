package com.ss.android.ugc.aweme.backflow.command;

import X.C1027220cjF;
import X.InterfaceC20666515nA;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.backflow.command.ShareShopWindowDialog;
import com.ss.android.ugc.aweme.backflow.views.ReportTextView;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.command.SchemaDetail;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class ShareShopWindowDialog extends AppCompatDialog {
    public View.OnClickListener closeListener;
    public final String command;
    public final Schema schema;
    public final int shopWindowType;
    public final String tag;
    public final String type;

    public final View.OnClickListener getCloseListener() {
        return this.closeListener;
    }

    private final void initData() {
        TimonTransmit.android_view_View_post(findViewById(R.id.l_4_res_0x7f0a5307), new Runnable() { // from class: X.0LuT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                String kolWindowName;
                SchemaDetail schemeDetail;
                View viewFindViewById = this.a.findViewById(R.id._2_r_res_0x7f0abdff);
                if (this.a.shopWindowType == 38) {
                    i = 8;
                } else {
                    i = 0;
                }
                viewFindViewById.setVisibility(i);
                ShareShopWindowDialog shareShopWindowDialog = this.a;
                TextView textView = (TextView) shareShopWindowDialog.findViewById(R.id.x_u_res_0x7f0a9e96);
                Context context = this.a.getContext();
                Object[] objArr = new Object[1];
                Schema schema = this.a.schema;
                if (schema == null || (schemeDetail = schema.getSchemeDetail()) == null || (kolWindowName = schemeDetail.getKolWindowName()) == null) {
                    kolWindowName = "";
                }
                objArr[0] = kolWindowName;
                shareShopWindowDialog.reLayoutText(textView, context.getString(R.string.__res_0x7f11819e, objArr), this.a.findViewById(R.id.l_4_res_0x7f0a5307).getWidth() - this.a.findViewById(R.id._2_r_res_0x7f0abdff).getWidth());
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._2cm_res_0x7f0ab873), new ACListenerS50S0100000_13(this, 28));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._4m4_res_0x7f0ac6b7), new ACListenerS50S0100000_13(this, 29));
        ((ReportTextView) findViewById(R.id._259_res_0x7f0abd1e)).LJJ(this, this.type, this.tag, this.command, null, null);
    }

    public final void goToShopWindow() {
        String rid;
        try {
            Schema schema = this.schema;
            if (schema != null) {
                schema.toString();
            }
            Schema schema2 = this.schema;
            if (schema2 != null) {
                C1027220cjF.LIZIZ().getShareService().LJII(schema2, this.type, this.command, null, "");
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.sha185", "gotsho1wi", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void setCloseListener(View.OnClickListener onClickListener) {
        this.closeListener = onClickListener;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d33d0);
        initData();
    }

    public final void reLayoutText(TextView textView, String str, float f) {
        if (str == null) {
            return;
        }
        float fMeasureText = f - textView.getPaint().measureText(getContext().getString(R.string.__res_0x7f11819d, ""));
        if (textView.getPaint().measureText(str) <= fMeasureText) {
            textView.setText(str);
            return;
        }
        while (textView.getPaint().measureText(str) > fMeasureText && str.length() != 0) {
            str = str.substring(0, str.length() - 1);
            Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
        }
        textView.setText(getContext().getString(R.string.__res_0x7f11819d, str));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareShopWindowDialog(Context context, int i, Schema schema, String type, String tag, String command) {
        super(context, R.style.__res_0x7f120946);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(command, "command");
        this.shopWindowType = i;
        this.schema = schema;
        this.type = type;
        this.tag = tag;
        this.command = command;
    }
}
