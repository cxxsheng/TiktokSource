package com.ss.android.ugc.aweme.backflow.searchai;

import X.C1440650nU4;
import X.C562200LuZ;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.backflow.views.ReportTextView;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.share.command.CommandAiSearchInfo;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.command.SchemaDetail;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareSearchAiDialog extends AppCompatDialog {
    public static final C562200LuZ Companion = new Object() { // from class: X.0LuZ
    };
    public ImageView close;
    public View.OnClickListener closeListener;
    public RemoteImageView cover;
    public DuxTextView desc;
    public final String mCommand;
    public final Schema mSchema;
    public final String mTag;
    public final String mType;
    public DuxTextView openBtn;
    public ReportTextView report;
    public DuxTextView title;

    public final View.OnClickListener getCloseListener() {
        return this.closeListener;
    }

    private final void bindData() {
        DuxTextView duxTextView;
        String title;
        CommandAiSearchInfo aiSearchInfo;
        CommandAiSearchInfo aiSearchInfo2;
        UrlModel cover;
        RemoteImageView remoteImageView;
        SchemaDetail schemeDetail = this.mSchema.getSchemeDetail();
        if (schemeDetail != null && (aiSearchInfo2 = schemeDetail.getAiSearchInfo()) != null && (cover = aiSearchInfo2.getCover()) != null && (remoteImageView = this.cover) != null) {
            FrescoHelper.LJIIJJI(cover, remoteImageView);
        }
        ImageView imageView = this.close;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS50S0100000_13(this, 36));
        }
        DuxTextView duxTextView2 = this.title;
        if (duxTextView2 != null) {
            SchemaDetail schemeDetail2 = this.mSchema.getSchemeDetail();
            if (schemeDetail2 == null || (aiSearchInfo = schemeDetail2.getAiSearchInfo()) == null || (title = aiSearchInfo.getTitle()) == null) {
                title = "";
            }
            duxTextView2.setText(title);
        }
        String str = (String) AiShareReflowDialogDesc.LIZ.getValue();
        if (str != null && LoaderUtil.INSTANCE.isNotNullOrEmpty(str) && (duxTextView = this.desc) != null) {
            duxTextView.setText(str);
        }
        DuxTextView duxTextView3 = this.openBtn;
        if (duxTextView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView3, new ACListenerS50S0100000_13(this, 37));
        }
        ReportTextView reportTextView = this.report;
        if (reportTextView != null) {
            reportTextView.LJJ(this, this.mType, this.mTag, this.mCommand, null, null);
        }
    }

    private final void initUI() {
        this.cover = (RemoteImageView) findViewById(R.id.fca);
        this.close = (ImageView) findViewById(R.id.cjk);
        this.title = (DuxTextView) findViewById(R.id._28p_res_0x7f0abd85);
        this.desc = (DuxTextView) findViewById(R.id._28m_res_0x7f0abd82);
        this.openBtn = (DuxTextView) findViewById(R.id.sj3);
        this.report = (ReportTextView) findViewById(R.id.v3a);
    }

    public final void goToSchema() {
        try {
            Intent intent = new Intent(getContext(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
            String schema = this.mSchema.getSchema();
            if (schema == null) {
                return;
            }
            C1440650nU4 c1440650nU4 = new C1440650nU4(schema);
            String shareUserId = this.mSchema.getShareUserId();
            String str = "";
            if (shareUserId == null) {
                shareUserId = "";
            }
            c1440650nU4.LIZLLL("from_uid", shareUserId);
            c1440650nU4.LIZIZ("hide_more", 0);
            c1440650nU4.LIZLLL("previous_page", "token");
            intent.setData(Uri.parse(c1440650nU4.LJ()));
            intent.putExtra("from_token", this.mType);
            String rid = this.mSchema.getRid();
            if (rid != null) {
                str = rid;
            }
            intent.putExtra("token_request_id", str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(getContext(), intent);
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.sea385.sha151", "gotsc", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
        }
    }

    public final void setCloseListener(View.OnClickListener onClickListener) {
        this.closeListener = onClickListener;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d337c);
        initUI();
        bindData();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareSearchAiDialog(Context context, Schema mSchema, String mType, String mTag, String mCommand) {
        super(context, R.style.__res_0x7f120946);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mSchema, "mSchema");
        Intrinsics.checkNotNullParameter(mType, "mType");
        Intrinsics.checkNotNullParameter(mTag, "mTag");
        Intrinsics.checkNotNullParameter(mCommand, "mCommand");
        this.mSchema = mSchema;
        this.mType = mType;
        this.mTag = mTag;
        this.mCommand = mCommand;
    }
}
