package com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Paint;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayViewExtensionsKt;
import com.android.ttcjpaysdk.base.ktextension.ICJTag;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.caijing.sdk.infra.base.api.plugin.PluginService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class TTPayTitleBar extends FrameLayout implements ICJTag, ITTPayAnnieService {
    public RelativeLayout a;
    public ImageView b;
    public TextView c;
    public InitModel d;

    private final int getLayoutId() {
        return R.layout.__res_0x7f0d0676;
    }

    @Override // com.android.ttcjpaysdk.base.ktextension.ICJTag
    public final String CJTag() {
        return "TTPayTitleBar";
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.con.ttpay_container.com.v.TTPayTitleBar", "com_bytedance_caijing_sdk_infra_base_impl_container_ttpay_container_common_view_TTPayTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TTPayTitleBar(Context context) throws Throwable {
        RelativeLayout relativeLayout;
        ImageView imageView;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), getLayoutId(), this, true);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dmo);
        } else {
            relativeLayout = null;
        }
        this.a = relativeLayout;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cho);
        } else {
            imageView = null;
        }
        this.b = imageView;
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null ? (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cjf) : null;
    }

    private final void setFullPageStyle(Uri uri) {
        String queryParameter;
        int statusBarHeight;
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setImageDrawable(getContext().getDrawable(R.drawable.__res_0x7f080c22));
        }
        if (uri != null && (queryParameter = uri.getQueryParameter("trans_status_bar")) != null && Intrinsics.areEqual(ProfileManager.VERSION, queryParameter)) {
            PluginService pluginService = (PluginService) CJServiceManager.INSTANCE.getService(PluginService.class);
            if (pluginService != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                statusBarHeight = pluginService.getStatusBarHeight(context);
            } else {
                statusBarHeight = 0;
            }
            RelativeLayout relativeLayout = this.a;
            if (relativeLayout != null) {
                CJPayViewExtensionsKt.setTopMargin(relativeLayout, statusBarHeight);
            }
        }
    }

    public final void LIZ(InitModel initModel) {
        ContextProviderFactory contextProviderFactory;
        String strLJ;
        TextView textView;
        Intrinsics.checkNotNullParameter(initModel, "initModel");
        this.d = initModel;
        if (initModel.LIZ) {
            ImageView imageView = this.b;
            if (imageView != null) {
                imageView.setImageDrawable(getContext().getDrawable(R.drawable.__res_0x7f080fd1));
            }
        } else {
            setFullPageStyle(initModel.LIZIZ);
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
            textView2.getPaint().setStrokeWidth(0.5f);
        }
        InitModel initModel2 = this.d;
        if (initModel2 != null) {
            contextProviderFactory = initModel2.LIZJ;
        } else {
            contextProviderFactory = null;
        }
        ISchemaData iSchemaDataLJII = ITTPayAnnieService.DefaultImpls.LJII(contextProviderFactory, null);
        if (iSchemaDataLJII != null && (((strLJ = ITTPayAnnieService.DefaultImpls.LJ(iSchemaDataLJII, MiPushMessage.KEY_TITLE)) != null || (strLJ = ITTPayAnnieService.DefaultImpls.LIZLLL(iSchemaDataLJII, MiPushMessage.KEY_TITLE)) != null) && strLJ.length() > 0 && (textView = this.c) != null)) {
            textView.setText(strLJ);
        }
        ImageView imageView2 = this.b;
        if (imageView2 != null) {
            CJPayViewExtensionsKt.setDebouncingOnClickListener(imageView2, new ALambdaS915S0100000_31(this, 57));
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService
    public final String getFromCJQuery(ISchemaData iSchemaData, String str) {
        return ITTPayAnnieService.DefaultImpls.LIZLLL(iSchemaData, "cj_biz");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService
    public final ISchemaData getSchemaData(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return ITTPayAnnieService.DefaultImpls.LJII(contextProviderFactory, iContainer);
    }

    public static final class InitModel {
        public final boolean LIZ;
        public final Uri LIZIZ;
        public final ContextProviderFactory LIZJ;

        public InitModel(boolean z, Uri uri, ContextProviderFactory contextProviderFactory) {
            this.LIZ = z;
            this.LIZIZ = uri;
            this.LIZJ = contextProviderFactory;
        }
    }
}
