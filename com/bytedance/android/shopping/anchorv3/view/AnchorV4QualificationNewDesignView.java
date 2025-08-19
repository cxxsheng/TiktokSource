package com.bytedance.android.shopping.anchorv3.view;

import X.C0DU9;
import X.C0XNL;
import X.InterfaceC322930CeW;
import X.InterfaceC323020Cef;
import Y.ACListenerS4S1200000_7;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.detail.utils.Device;
import com.bytedance.android.shopping.anchorv3.repository.dto.ProductFormat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4QualificationNewDesignView extends LinearLayout implements InterfaceC322930CeW {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f7034m = 0;
    public final TextView a;
    public final TextView b;
    public final SimpleDraweeView c;
    public final SimpleDraweeView d;
    public final LinearLayout e;
    public final TextView f;
    public String g;
    public String h;
    public InterfaceC323020Cef i;
    public String j;
    public boolean k;
    public boolean l;

    @Override // X.InterfaceC322930CeW
    public final String LIZ() {
        return this.h;
    }

    public final String getCurrentContentDescription() {
        return this.j;
    }

    @Override // X.InterfaceC322930CeW
    public final View LIZIZ() {
        SimpleDraweeView simpleDraweeView = this.c;
        if (simpleDraweeView != null && this.k) {
            return simpleDraweeView;
        }
        return null;
    }

    @Override // X.InterfaceC322930CeW
    public final TextView LIZJ() {
        TextView textView = this.f;
        if (textView == null || !this.l) {
            return null;
        }
        return textView;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.v.AnchorV4QualificationNewDesignView", "com_bytedance_android_shopping_anchorv3_view_AnchorV4QualificationNewDesignView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorV4QualificationNewDesignView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = "";
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0c59, this, true);
        this.e = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.aow);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.aq3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.c = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.an0);
        this.d = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.anz);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.an2);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.aoa);
    }

    public final void LIZLLL(String desc, ProductFormat format, String str, InterfaceC323020Cef interfaceC323020Cef) {
        boolean z;
        boolean z2;
        CharSequence text;
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(format, "format");
        this.g = str;
        this.i = interfaceC323020Cef;
        this.h = format.getType();
        if (format.getCertificationIcon() != null) {
            z = true;
        } else {
            z = false;
        }
        this.l = z;
        LinearLayout linearLayout = this.e;
        if (linearLayout != null) {
            C0DU9.LJII(linearLayout, z);
        }
        String context = format.getContext();
        String uri = null;
        if (this.l) {
            format.getType();
            InterfaceC323020Cef interfaceC323020Cef2 = this.i;
            if (interfaceC323020Cef2 != null) {
                interfaceC323020Cef2.LIZ();
            }
            SimpleDraweeView simpleDraweeView = this.d;
            if (simpleDraweeView != null) {
                ECFrescoHelper.bindImage(simpleDraweeView, format.getCertificationIcon());
            }
            TextView textView = this.f;
            if (textView != null) {
                textView.setText(format.getContext());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.j);
            sb.append(this.f);
            this.j = StringBuilderCache.release(sb);
            List<ECUrlModel> picUrls = format.getPicUrls();
            if (picUrls != null && !picUrls.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            boolean z3 = !z2;
            TextView textView2 = this.b;
            if (textView2 != null) {
                C0DU9.LJII(textView2, z3);
            }
            Device.LIZ.getClass();
            if (!Device.LIZ() && !ECAppInfoService.INSTANCE.fontLargeScale()) {
                TextView textView3 = this.b;
                if (textView3 != null) {
                    textView3.setText(getContext().getString(R.string.__res_0x7f11171d));
                }
            } else {
                TextView textView4 = this.b;
                if (textView4 != null) {
                    textView4.setText(getContext().getString(R.string.__res_0x7f11172a));
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.j);
            TextView textView5 = this.b;
            if (textView5 != null) {
                text = textView5.getText();
            } else {
                text = null;
            }
            sb2.append((Object) text);
            this.j = StringBuilderCache.release(sb2);
        }
        ECUrlModel logo = format.getLogo();
        if (logo != null) {
            uri = logo.getUri();
        }
        boolean zIsNonNullOrEmpty = StringUtilsKt.isNonNullOrEmpty(uri);
        this.k = zIsNonNullOrEmpty;
        SimpleDraweeView simpleDraweeView2 = this.c;
        if (simpleDraweeView2 != null) {
            C0DU9.LJII(simpleDraweeView2, zIsNonNullOrEmpty);
        }
        Integer maxLines = format.getMaxLines();
        if (maxLines != null && maxLines.intValue() > 0) {
            this.a.setMaxLines(maxLines.intValue());
        }
        this.a.setText(desc);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.j);
        sb3.append(desc);
        this.j = StringBuilderCache.release(sb3);
        if (this.k) {
            InterfaceC323020Cef interfaceC323020Cef3 = this.i;
            if (interfaceC323020Cef3 != null) {
                interfaceC323020Cef3.LIZJ();
            }
            SimpleDraweeView simpleDraweeView3 = this.c;
            if (simpleDraweeView3 != null) {
                ECFrescoHelper.bindImage(simpleDraweeView3, format.getLogo());
            }
        }
        LinearLayout linearLayout2 = this.e;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new ACListenerS4S1200000_7(this, format, context, 3));
        }
    }
}
