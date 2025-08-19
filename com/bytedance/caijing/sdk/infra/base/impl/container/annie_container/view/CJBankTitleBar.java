package com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.view;

import X.C0XNL;
import X.C1511970pL6;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayBasicExtensionKt;
import com.android.ttcjpaysdk.base.ktextension.CJPayViewExtensionsKt;
import com.android.ttcjpaysdk.base.ktextension.ICJTag;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.caijing.sdk.infra.base.api.container.event.CJJs2NativeEvent;
import com.bytedance.caijing.sdk.infra.base.api.plugin.PluginService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.util.TimeoutManager;
import com.bytedance.caijing.sdk.infra.base.impl.container.event.CJContainerEventCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CJBankTitleBar extends FrameLayout implements ICJTag {
    public RelativeLayout a;
    public ImageView b;
    public ImageView c;
    public TextView d;
    public TextView e;
    public LinearLayout f;
    public RelativeLayout g;
    public Uri h;
    public IContainer i;
    public ContextProviderFactory j;
    public String k;
    public Function0<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final Function1<CJJs2NativeEvent, Unit> f7459m;

    static {
        new Companion(0);
    }

    private final int getLayoutId() {
        return R.layout.__res_0x7f0d0677;
    }

    @Override // com.android.ttcjpaysdk.base.ktextension.ICJTag
    public final String CJTag() {
        return "CJBankTitleBar";
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public final Uri getSchema() {
        C1511970pL6 c1511970pL6;
        BulletContext bulletContext;
        ISchemaData schemaData;
        Uri originUrl;
        Uri uri = this.h;
        if (uri == null) {
            ContextProviderFactory contextProviderFactory = this.j;
            if (contextProviderFactory == null || (bulletContext = (BulletContext) contextProviderFactory.provideInstance(BulletContext.class)) == null || (schemaData = bulletContext.getSchemaData()) == null || (originUrl = schemaData.getOriginUrl()) == null) {
                ContextProviderFactory contextProviderFactory2 = this.j;
                if (contextProviderFactory2 == null || (c1511970pL6 = (C1511970pL6) contextProviderFactory2.provideInstance(C1511970pL6.class)) == null) {
                    return null;
                }
                return c1511970pL6.LIZ;
            }
            return originUrl;
        }
        return uri;
    }

    public final void LIZ() {
        String queryParameter;
        IBulletContainer iBulletContainer;
        IBulletActivityWrapper activityWrapper;
        TimeoutManager timeoutManager;
        TimeoutManager timeoutManager2;
        Uri schema = getSchema();
        if (schema != null) {
            queryParameter = schema.getQueryParameter("cj_session_id");
        } else {
            queryParameter = null;
        }
        if (queryParameter == null) {
            queryParameter = "";
        }
        CJContainerEventCenter.LIZ.unregisterEventSubscriber("cjpay_event_fe2native", this.f7459m);
        TimeoutManager.l.getClass();
        Map map = (Map) TimeoutManager.Companion.LIZ().get(0);
        if (map != null && (timeoutManager2 = (TimeoutManager) map.get(queryParameter)) != null) {
            TimeoutManager.TimeoutCountDownTimer timeoutCountDownTimer = timeoutManager2.b;
            if (timeoutCountDownTimer != null) {
                timeoutCountDownTimer.cancel();
            }
            timeoutManager2.b = null;
            timeoutManager2.c = false;
            timeoutManager2.d = 0;
            timeoutManager2.j = false;
            timeoutManager2.h = null;
            timeoutManager2.g = "";
        }
        Map map2 = (Map) TimeoutManager.Companion.LIZ().get(0);
        if (map2 != null) {
            map2.remove(queryParameter);
        }
        Map map3 = (Map) TimeoutManager.Companion.LIZ().get(1);
        if (map3 != null && (timeoutManager = (TimeoutManager) map3.get(queryParameter)) != null) {
            TimeoutManager.TimeoutCountDownTimer timeoutCountDownTimer2 = timeoutManager.b;
            if (timeoutCountDownTimer2 != null) {
                timeoutCountDownTimer2.cancel();
            }
            timeoutManager.b = null;
            timeoutManager.c = false;
            timeoutManager.d = 0;
            timeoutManager.j = false;
            timeoutManager.h = null;
            timeoutManager.g = "";
        }
        Map map4 = (Map) TimeoutManager.Companion.LIZ().get(1);
        if (map4 != null) {
            map4.remove(queryParameter);
        }
        ContextProviderFactory contextProviderFactory = this.j;
        if (contextProviderFactory != null && (iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class)) != null && (activityWrapper = iBulletContainer.getActivityWrapper()) != null) {
            activityWrapper.finish();
            return;
        }
        IContainer iContainer = this.i;
        if (iContainer != null) {
            iContainer.close();
        } else {
            this.l.invoke();
        }
    }

    public final void setCloseAction(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.l = action;
    }

    public static boolean LIZJ(Uri uri) {
        String queryParameter;
        if (uri != null) {
            queryParameter = uri.getQueryParameter("bank_title_style");
        } else {
            queryParameter = null;
        }
        return Intrinsics.areEqual(queryParameter, ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.con.ann10.v.CJBankTitleBar", "com_bytedance_caijing_sdk_infra_base_impl_container_annie_container_view_CJBankTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setPopUpStyle(Uri uri) {
        ViewGroup.LayoutParams layoutParams;
        int i;
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setImageDrawable(getContext().getDrawable(R.drawable.__res_0x7f080fd1));
        }
        if (LIZJ(uri)) {
            RelativeLayout relativeLayout = this.a;
            if (relativeLayout != null) {
                relativeLayout.setBackground(getContext().getDrawable(R.drawable.__res_0x7f080fcd));
            }
        } else {
            RelativeLayout relativeLayout2 = this.a;
            if (relativeLayout2 != null) {
                relativeLayout2.setBackground(getContext().getDrawable(R.drawable.__res_0x7f080fd0));
            }
        }
        RelativeLayout relativeLayout3 = this.a;
        if (relativeLayout3 != null) {
            layoutParams = relativeLayout3.getLayoutParams();
            if (layoutParams != null) {
                if (LIZJ(uri)) {
                    i = 44;
                } else {
                    i = 80;
                }
                layoutParams.height = CJPayBasicExtensionKt.dp(i);
            }
        } else {
            layoutParams = null;
        }
        RelativeLayout relativeLayout4 = this.a;
        if (relativeLayout4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout4, layoutParams);
        }
        RelativeLayout relativeLayout5 = this.a;
        if (relativeLayout5 != null) {
            relativeLayout5.setPadding(0, 0, 0, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJBankTitleBar(Context context) throws Throwable {
        RelativeLayout relativeLayout;
        ImageView imageView;
        ImageView imageView2;
        TextView textView;
        TextView textView2;
        LinearLayout linearLayout;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = "";
        this.l = new ALambdaS862S0100000_31(this, 82);
        this.f7459m = new ALambdaS915S0100000_31(this, 54);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), getLayoutId(), this, true);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cjg);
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
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.chu);
        } else {
            imageView2 = null;
        }
        this.c = imageView2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cjf);
        } else {
            textView = null;
        }
        this.d = textView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cie);
        } else {
            textView2 = null;
        }
        this.e = textView2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ci7);
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.din);
        } else {
            linearLayout = null;
        }
        this.f = linearLayout;
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null ? (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dim) : null;
    }

    public final void setFullPageStyle(Uri uri) {
        String queryParameter;
        int statusBarHeight;
        int i;
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setImageDrawable(getContext().getDrawable(R.drawable.__res_0x7f080c22));
        }
        if (LIZJ(uri)) {
            ImageView imageView2 = this.b;
            if (imageView2 != null) {
                imageView2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
            }
            RelativeLayout relativeLayout = this.a;
            if (relativeLayout != null) {
                relativeLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
            }
        } else {
            RelativeLayout relativeLayout2 = this.a;
            if (relativeLayout2 != null) {
                relativeLayout2.setBackground(getContext().getDrawable(R.drawable.__res_0x7f080d80));
            }
        }
        if (uri != null && (queryParameter = uri.getQueryParameter("trans_status_bar")) != null) {
            ViewGroup.LayoutParams layoutParams = null;
            if (Intrinsics.areEqual(ProfileManager.VERSION, queryParameter)) {
                PluginService pluginService = (PluginService) CJServiceManager.INSTANCE.getService(PluginService.class);
                if (pluginService != null) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    statusBarHeight = pluginService.getStatusBarHeight(context);
                } else {
                    statusBarHeight = 0;
                }
                RelativeLayout relativeLayout3 = this.a;
                if (relativeLayout3 != null && (layoutParams = relativeLayout3.getLayoutParams()) != null) {
                    if (LIZJ(uri)) {
                        i = 44;
                    } else {
                        i = 80;
                    }
                    layoutParams.height = CJPayBasicExtensionKt.dp(i) + statusBarHeight;
                }
                RelativeLayout relativeLayout4 = this.a;
                if (relativeLayout4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout4, layoutParams);
                }
                RelativeLayout relativeLayout5 = this.g;
                if (relativeLayout5 != null) {
                    CJPayViewExtensionsKt.setTopMargin(relativeLayout5, statusBarHeight);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0242  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.net.Uri r13, com.bytedance.android.anniex.base.container.IContainer r14, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r15) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 713
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.view.CJBankTitleBar.LIZIZ(android.net.Uri, com.bytedance.android.anniex.base.container.IContainer, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory):void");
    }
}
