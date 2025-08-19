package com.ss.android.ugc.aweme.backflow;

import X.C0XNL;
import X.C1027220cjF;
import X.C1350530l8i;
import X.C19888112ku;
import X.C562210Lua;
import X.C817760Vvn;
import X.InterfaceC20666515nA;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.backflow.views.ReportTextView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.deeplink.DeepLinkEnv$FromScene;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.command.SchemaDetail;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ProfilePageDialog extends AppCompatDialog implements View.OnClickListener {
    public final Activity activity;
    public TextView authorTV;
    public ImageView closeIV;
    public View.OnClickListener closeListener;
    public final String command;
    public TextView openBtn;
    public ReportTextView reportTextView;
    public final Schema schema;
    public SharerView sharerView;
    public final String tag;
    public final String type;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_backflow_ProfilePageDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public final void mobEnterPersonalDetail() {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "scan");
        eventMapBuilder.appendParam("enter_method", "scan_token");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.backflow.ProfilePageDialog", "com.ss.android.ugc.aweme.backflow.ProfilePageDialog", "mobEnterPersonalDetail", "()V", "0");
    }

    private final void initView() {
        String nickName;
        this.authorTV = (TextView) findViewById(R.id.a_i_res_0x7f0a0cca);
        this.sharerView = (SharerView) findViewById(R.id.x7a);
        this.openBtn = (TextView) findViewById(R.id.sj3);
        this.closeIV = (ImageView) findViewById(R.id.cjk);
        this.reportTextView = (ReportTextView) findViewById(R.id.v3a);
        SharerView sharerView = this.sharerView;
        if (sharerView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(sharerView, this);
        }
        TextView textView = this.openBtn;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        }
        ImageView imageView = this.closeIV;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
        }
        TextView textView2 = this.authorTV;
        if (textView2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('@');
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f118194);
            Intrinsics.checkNotNull(strLJFF);
            Object[] objArr = new Object[1];
            SchemaDetail schemeDetail = this.schema.getSchemeDetail();
            if (schemeDetail != null) {
                nickName = schemeDetail.getNickName();
            } else {
                nickName = null;
            }
            objArr[0] = nickName;
            String str = String.format(strLJFF, Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
            textView2.setText(StringBuilderCache.release(sb));
        }
        SharerView sharerView2 = this.sharerView;
        if (sharerView2 != null) {
            sharerView2.LIZ(this.schema, false);
        }
        ReportTextView reportTextView = this.reportTextView;
        if (reportTextView != null) {
            reportTextView.LJJ(this, this.type, this.tag, this.command, this.schema, null);
        }
    }

    public final void open() {
        C1027220cjF.LIZIZ().getShareService().LJII(this.schema, this.type, this.command, null, "");
        ShareDependService shareDependServiceLJJLIIIJ = ShareDependServiceImpl.LJJLIIIJ();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Intent intentLJIL = shareDependServiceLJJLIIIJ.LJIL(context);
        intentLJIL.putExtra("from_token", this.type);
        intentLJIL.putExtra("token_request_id", this.schema.getRid());
        C562210Lua.LIZ(this.schema);
        InterfaceC20666515nA shareService = C1027220cjF.LIZIZ().getShareService();
        String schema = this.schema.getSchema();
        if (schema == null) {
            schema = "";
        }
        intentLJIL.setData(Uri.parse(shareService.LJIILIIL(this.schema, schema, this.type, this.command)));
        String queryParameter = Uri.parse(this.command).getQueryParameter("life_share_ext");
        if (queryParameter != null) {
            C19888112ku c19888112ku = new C19888112ku(this.schema.getSchema());
            c19888112ku.LIZ("life_share_ext", queryParameter);
            intentLJIL.setData(Uri.parse(c19888112ku.LIZIZ()));
        }
        DeepLinkServiceImpl.LIZ().deeplink(this.activity, intentLJIL, DeepLinkEnv$FromScene.SHARE);
    }

    public final void setOnCloseListener(View.OnClickListener closeListener) {
        Intrinsics.checkNotNullParameter(closeListener, "closeListener");
        this.closeListener = closeListener;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d3341);
        initView();
    }

    public void com_ss_android_ugc_aweme_backflow_ProfilePageDialog__onClick$___twin___(View view) {
        Integer numValueOf;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.x7a) {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "//user/profile");
                smartRouteBuildRoute.withParam("enter_from", "token_find");
                smartRouteBuildRoute.withParam("uid", this.schema.getShareUserId());
                smartRouteBuildRoute.withParam("sec_user_id", this.schema.getSecUid());
                smartRouteBuildRoute.open();
                C1350530l8i.LIZIZ("go", this.schema, this.tag, this.type, null, "open");
                return;
            }
            if (numValueOf.intValue() == R.id.sj3) {
                mobEnterPersonalDetail();
                open();
                dismiss();
                C1350530l8i.LIZIZ("go", this.schema, this.tag, this.type, null, "open");
                return;
            }
            if (numValueOf.intValue() != R.id.cjk) {
                return;
            }
            View.OnClickListener onClickListener = this.closeListener;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            dismiss();
            C1350530l8i.LIZIZ("cross", this.schema, this.tag, this.type, null, "close");
        }
    }

    public static void com_ss_android_ugc_aweme_backflow_ProfilePageDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ProfilePageDialog profilePageDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_backflow_ProfilePageDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(profilePageDialog, view);
        } else {
            OperateMonitor.onClick(view, profilePageDialog.getClass().getName());
            com_ss_android_ugc_aweme_backflow_ProfilePageDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(profilePageDialog, view);
        }
    }

    public static void com_ss_android_ugc_aweme_backflow_ProfilePageDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ProfilePageDialog profilePageDialog, View view) {
        String simpleName;
        profilePageDialog.com_ss_android_ugc_aweme_backflow_ProfilePageDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(profilePageDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.ProfilePageDialog", "com_ss_android_ugc_aweme_backflow_ProfilePageDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfilePageDialog(Activity activity, Schema schema, String type, String tag, String command) {
        super(activity, R.style.__res_0x7f120946);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(command, "command");
        this.activity = activity;
        this.schema = schema;
        this.type = type;
        this.tag = tag;
        this.command = command;
    }
}
