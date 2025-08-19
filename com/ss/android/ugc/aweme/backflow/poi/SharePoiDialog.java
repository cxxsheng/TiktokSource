package com.ss.android.ugc.aweme.backflow.poi;

import X.C085A;
import X.C1027220cjF;
import X.C2187108ao;
import X.C562180LuX;
import X.InterfaceC20666515nA;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.share.command.CommandPoi;
import com.ss.android.ugc.aweme.share.command.PoiTrackerParams;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.command.SchemaDetail;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SharePoiDialog extends AppCompatDialog {
    public static final C562180LuX Companion = new Object() { // from class: X.0LuX
    };
    public View.OnClickListener closeListener;
    public final String command;
    public final Schema schema;
    public final String tag;
    public final String type;

    public final View.OnClickListener getCloseListener() {
        return this.closeListener;
    }

    private final void initData() {
        SchemaDetail schemeDetail;
        CommandPoi poiShareInfo;
        Schema schema = this.schema;
        if (schema != null && (schemeDetail = schema.getSchemeDetail()) != null && (poiShareInfo = schemeDetail.getPoiShareInfo()) != null) {
            FrescoHelper.LJIIJJI(poiShareInfo.getPoiCover(), (RemoteImageView) findViewById(R.id.txl));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.txl), new ACListenerS50S0100000_13(this, 30));
            String poiName = poiShareInfo.getPoiName();
            if (poiName != null) {
                initPoiName(poiName);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.t16), new ACListenerS50S0100000_13(this, 31));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.tty), new ACListenerS50S0100000_13(this, 32));
    }

    public final void goToAnchorV3() {
        String rid;
        try {
            logPoiDialogClick();
            Schema schema = this.schema;
            if (schema != null) {
                C1027220cjF.LIZIZ().getShareService().LJII(schema, this.type, this.command, null, "");
            }
            Intent intent = new Intent(getContext(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
            intent.putExtra("from_token", this.type);
            Schema schema2 = this.schema;
            String strLJIILIIL = null;
            if (schema2 != null) {
                rid = schema2.getRid();
            } else {
                rid = null;
            }
            intent.putExtra("token_request_id", rid);
            intent.putExtra("enter_from", "token");
            Schema schema3 = this.schema;
            if (schema3 != null) {
                InterfaceC20666515nA shareService = C1027220cjF.LIZIZ().getShareService();
                String schema4 = schema3.getSchema();
                if (schema4 == null) {
                    schema4 = "";
                }
                strLJIILIIL = shareService.LJIILIIL(schema3, schema4, this.type, this.command);
            }
            Uri.Builder builderBuildUpon = Uri.parse(strLJIILIIL).buildUpon();
            builderBuildUpon.appendQueryParameter("life_service_refer", "life_service_token");
            intent.setData(builderBuildUpon.build());
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(getContext(), intent);
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.p.sha175", "gotancv3", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
        }
    }

    public final void logPoiDialogClick() {
        SchemaDetail schemeDetail;
        CommandPoi poiShareInfo;
        String poiBackendType;
        String poiId;
        SchemaDetail schemeDetail2;
        CommandPoi poiShareInfo2;
        PoiTrackerParams trackerParams;
        String cityCode;
        String str = "";
        if (SimpleLocationHelper.Companion.isLocationPermissionsGranted()) {
            Schema schema = this.schema;
            if (schema != null && (schemeDetail2 = schema.getSchemeDetail()) != null && (poiShareInfo2 = schemeDetail2.getPoiShareInfo()) != null && (trackerParams = poiShareInfo2.getTrackerParams()) != null && (cityCode = trackerParams.getCityCode()) != null) {
                str = cityCode;
            }
            if (PoiServiceImpl.LLJJJJLIIL().LIZ(str)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
        }
        Schema schema2 = this.schema;
        if (schema2 != null && (schemeDetail = schema2.getSchemeDetail()) != null && (poiShareInfo = schemeDetail.getPoiShareInfo()) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            PoiTrackerParams trackerParams2 = poiShareInfo.getTrackerParams();
            String cityCode2 = null;
            if (trackerParams2 != null) {
                poiBackendType = trackerParams2.getPoiBackendType();
            } else {
                poiBackendType = null;
            }
            eventMapBuilderNewBuilder.appendParam("poi_backend_type", poiBackendType);
            PoiTrackerParams trackerParams3 = poiShareInfo.getTrackerParams();
            if (trackerParams3 != null) {
                poiId = trackerParams3.getPoiId();
            } else {
                poiId = null;
            }
            eventMapBuilderNewBuilder.appendParam("poi_id", poiId);
            PoiTrackerParams trackerParams4 = poiShareInfo.getTrackerParams();
            if (trackerParams4 != null) {
                cityCode2 = trackerParams4.getCityCode();
            }
            eventMapBuilderNewBuilder.appendParam("poi_city", cityCode2);
            eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str);
            eventMapBuilderNewBuilder.appendParam("token_type", "poi");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("life_token_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.backflow.poi.SharePoiDialog", "com.ss.android.ugc.aweme.backflow.poi.SharePoiDialog", "logPoiDialogClick", "()V", "0");
        }
    }

    public final void setCloseListener(View.OnClickListener onClickListener) {
        this.closeListener = onClickListener;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d33c0);
        initData();
    }

    public final void initPoiName(String str) {
        C2187108ao c2187108ao;
        Intrinsics.checkNotNullParameter(str, "str");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\t\t");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f085a0e);
        if (drawable != null) {
            drawable.setBounds(0, 0, (int) C085A.LIZIZ(22), (int) C085A.LIZIZ(22));
            c2187108ao = new C2187108ao(drawable);
        } else {
            c2187108ao = null;
        }
        SpannableString spannableString = new SpannableString(strRelease);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c2187108ao, 0, 1, 33);
        TextView textView = (TextView) findViewById(R.id.t_s);
        if (textView != null) {
            textView.setText(spannableString);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharePoiDialog(Context context, Schema schema, String type, String tag, String command) {
        super(context, R.style.__res_0x7f120946);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(command, "command");
        this.schema = schema;
        this.type = type;
        this.tag = tag;
        this.command = command;
    }
}
