package com.ss.android.ugc.aweme.backflow.poi;

import X.C028L;
import X.C085A;
import X.C1027220cjF;
import X.C2187108ao;
import X.C562170LuW;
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
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.poi.PoiABTestServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.share.command.CommandPoiGoods;
import com.ss.android.ugc.aweme.share.command.PoiTrackerParams;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.command.SchemaDetail;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SharePoiGoodsDialog extends AppCompatDialog {
    public View.OnClickListener closeListener;
    public final String command;
    public final Schema schema;
    public final String tag;
    public final String type;
    public static final C562170LuW Companion = new Object() { // from class: X.0LuW
    };
    public static final String TAG = "SharePoiGoodsDialog";
    public static final String PRODUCT_ID = "product_id";

    public final View.OnClickListener getCloseListener() {
        return this.closeListener;
    }

    private final void initData() {
        SchemaDetail schemeDetail;
        CommandPoiGoods poiGoodsShareInfo;
        Schema schema = this.schema;
        if (schema != null && (schemeDetail = schema.getSchemeDetail()) != null && (poiGoodsShareInfo = schemeDetail.getPoiGoodsShareInfo()) != null) {
            FrescoHelper.LJIIJJI(poiGoodsShareInfo.getGoodsCover(), (RemoteImageView) findViewById(R.id.t1_));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.t1_), new ACListenerS50S0100000_13(this, 33));
            String goodsName = poiGoodsShareInfo.getGoodsName();
            if (goodsName != null) {
                initPoiGoodsName(goodsName);
            }
        }
        View viewFindViewById = findViewById(R.id.t2g);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS50S0100000_13(this, 34));
        }
        View viewFindViewById2 = findViewById(R.id.t1__res_0x7f0a8385);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS50S0100000_13(this, 35));
        }
    }

    public final void goToGoodsDetail() {
        String schema;
        Schema schema2 = this.schema;
        if (schema2 != null && (schema = schema2.getSchema()) != null) {
            String queryParameter = Uri.parse(schema).getQueryParameter("url");
            if (PoiABTestServiceImpl.LJ().LIZ(queryParameter)) {
                Context context = getContext();
                List<String> list = C028L.LIZ;
                SmartRouter.buildRoute(context, C028L.LIZ(PoiServiceImpl.LLJJJJLIIL().LJIIIZ(queryParameter), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("detail_enter_method", "wechat_token")), null, 12)).open();
                return;
            }
            goToAnchorV3();
        }
    }

    public final void logPoiGoodsDialogClick() {
        SchemaDetail schemeDetail;
        CommandPoiGoods poiGoodsShareInfo;
        String schema;
        String str = "";
        String productId = null;
        try {
            Schema schema2 = this.schema;
            if (schema2 != null) {
                schema = schema2.getSchema();
            } else {
                schema = null;
            }
            String queryParameter = Uri.parse(schema).getQueryParameter("common_extra");
            if (queryParameter != null) {
                str = queryParameter;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.p.sha67", "lpoigoodicl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        Schema schema3 = this.schema;
        if (schema3 != null && (schemeDetail = schema3.getSchemeDetail()) != null && (poiGoodsShareInfo = schemeDetail.getPoiGoodsShareInfo()) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String str2 = PRODUCT_ID;
            PoiTrackerParams trackerParams = poiGoodsShareInfo.getTrackerParams();
            if (trackerParams != null) {
                productId = trackerParams.getProductId();
            }
            eventMapBuilderNewBuilder.appendParam(str2, productId);
            eventMapBuilderNewBuilder.appendParam("token_type", "poi_goods");
            eventMapBuilderNewBuilder.appendParam("common_extra", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("life_token_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.backflow.poi.SharePoiGoodsDialog", "com.ss.android.ugc.aweme.backflow.poi.SharePoiGoodsDialog", "logPoiGoodsDialogClick", "()V", "0");
        }
    }

    public final void goToAnchorV3() {
        String rid;
        try {
            logPoiGoodsDialogClick();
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
            Schema schema3 = this.schema;
            if (schema3 != null) {
                List<String> list = C028L.LIZ;
                schema3.setSchema(C028L.LIZ(schema3.getSchema(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_service_refer", "life_service_token")), null, 12));
            }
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.p.sha67", "gotancv3", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
        }
    }

    public final void setCloseListener(View.OnClickListener onClickListener) {
        this.closeListener = onClickListener;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d33c1);
        initData();
    }

    public final void initPoiGoodsName(String str) {
        C2187108ao c2187108ao;
        Intrinsics.checkNotNullParameter(str, "str");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\t\t");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f085a0d);
        if (drawable != null) {
            drawable.setBounds(0, 0, (int) C085A.LIZIZ(22), (int) C085A.LIZIZ(22));
            c2187108ao = new C2187108ao(drawable);
        } else {
            c2187108ao = null;
        }
        SpannableString spannableString = new SpannableString(strRelease);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c2187108ao, 0, 1, 17);
        TextView textView = (TextView) findViewById(R.id.t2j);
        if (textView != null) {
            textView.setText(spannableString);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharePoiGoodsDialog(Context context, Schema schema, String type, String tag, String command) {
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
