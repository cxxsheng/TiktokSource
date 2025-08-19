package com.bytedance.android.shopping.commentv3.view;

import X.C048J;
import X.C20562215Rh;
import X.C20562315Ri;
import X.C791680Uup;
import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CommonAlertDialog extends AppCompatDialog {
    public final C20562315Ri actionContext;
    public View bottomContainer;
    public View bottomDivider;
    public TextView cancelTv;
    public TextView confirmTv;
    public View divider;
    public final Map<?, ?> fields;
    public final Map<String, SlcCommonAction> nextActions;
    public View rootContainer;
    public final Function1<Number, Integer> slcDp;
    public final Function1<Number, Float> slcSp;
    public TextView subTitleTv;
    public TextView titleTv;

    private final void initListener() {
        TextView textView = this.cancelTv;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS57S0100000_20(this, 34));
        }
        TextView textView2 = this.confirmTv;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS57S0100000_20(this, 35));
        }
    }

    private final void bindData() {
        C20562315Ri c20562315Ri;
        String str;
        String str2;
        TextView textView;
        String str3;
        TextView textView2;
        String str4;
        TextView textView3;
        Object obj = this.fields.get(MiPushMessage.KEY_TITLE);
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        if ((obj instanceof String) && (str4 = (String) obj) != null && (textView3 = this.titleTv) != null) {
            textView3.setText(str4);
        }
        Object obj2 = this.fields.get("cancel_text");
        if ((obj2 instanceof String) && (str3 = (String) obj2) != null && (textView2 = this.cancelTv) != null) {
            textView2.setText(str3);
        }
        Object obj3 = this.fields.get("confirm_text");
        if ((obj3 instanceof String) && (str2 = (String) obj3) != null && (textView = this.confirmTv) != null) {
            textView.setText(str2);
        }
        Object obj4 = this.fields.get("sub_title");
        if ((obj4 instanceof String) && (str = (String) obj4) != null) {
            TextView textView4 = this.subTitleTv;
            if (textView4 != null) {
                textView4.setText(str);
            }
        } else {
            TextView textView5 = this.subTitleTv;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
        }
        SlcCommonAction slcCommonAction = this.nextActions.get("show_action");
        if (slcCommonAction != null && (c20562315Ri = this.actionContext) != null) {
            Window window = getWindow();
            if (window != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            }
            c20562315Ri.LIZ(new C20562215Rh(slcCommonAction, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 12));
        }
    }

    private final void initView() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        setContentView(R.layout.__res_0x7f0d0c79);
        this.rootContainer = findViewById(R.id.rmz);
        this.titleTv = (TextView) findViewById(R.id.vz6);
        this.subTitleTv = (TextView) findViewById(R.id.uqu);
        this.divider = findViewById(R.id.divider);
        this.bottomContainer = findViewById(R.id.a_x_res_0x7f0a0c61);
        this.cancelTv = (TextView) findViewById(R.id.bz6);
        this.bottomDivider = findViewById(R.id.a7l);
        this.confirmTv = (TextView) findViewById(R.id.edp);
        View view = this.rootContainer;
        if (view != null && (layoutParams4 = view.getLayoutParams()) != null) {
            layoutParams4.width = this.slcDp.invoke(294).intValue();
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.slcDp.invoke(16).intValue());
        ResourceHelper.Companion companion = ResourceHelper.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        gradientDrawable.setColor(companion.getColor(context, R.color.white));
        View view2 = this.rootContainer;
        if (view2 != null) {
            view2.setBackground(gradientDrawable);
        }
        TextView textView = this.titleTv;
        if (textView != null) {
            textView.setTextSize(this.slcSp.invoke(17).floatValue());
        }
        TextView textView2 = this.titleTv;
        if (textView2 != null) {
            C791680Uup.LIZIZ(textView2, CollectionsKt__CollectionsKt.arrayListOf(24, 0, 0, 0), this.slcDp);
        }
        TextView textView3 = this.subTitleTv;
        if (textView3 != null) {
            textView3.setTextSize(this.slcSp.invoke(14).floatValue());
        }
        TextView textView4 = this.subTitleTv;
        if (textView4 != null) {
            C791680Uup.LIZIZ(textView4, CollectionsKt__CollectionsKt.arrayListOf(8, 20, 0, 20), this.slcDp);
        }
        View view3 = this.divider;
        if (view3 != null && (layoutParams3 = view3.getLayoutParams()) != null) {
            layoutParams3.height = this.slcDp.invoke(Double.valueOf(0.5d)).intValue();
        }
        View view4 = this.divider;
        if (view4 != null) {
            C791680Uup.LIZIZ(view4, CollectionsKt__CollectionsKt.arrayListOf(24, 0, 0, 0), this.slcDp);
        }
        View view5 = this.bottomContainer;
        if (view5 != null && (layoutParams2 = view5.getLayoutParams()) != null) {
            layoutParams2.height = this.slcDp.invoke(48).intValue();
        }
        TextView textView5 = this.cancelTv;
        if (textView5 != null) {
            textView5.setTextSize(this.slcSp.invoke(15).floatValue());
        }
        TextView textView6 = this.confirmTv;
        if (textView6 != null) {
            textView6.setTextSize(this.slcSp.invoke(15).floatValue());
        }
        View view6 = this.bottomDivider;
        if (view6 != null && (layoutParams = view6.getLayoutParams()) != null) {
            layoutParams.width = this.slcDp.invoke(Double.valueOf(0.5d)).intValue();
        }
        TextView textView7 = this.titleTv;
        if (textView7 != null) {
            C048J.LIZJ(textView7, Integer.valueOf(LivePhotoEditExperiments.DEFAULT));
        }
        TextView textView8 = this.confirmTv;
        if (textView8 != null) {
            C048J.LIZJ(textView8, Integer.valueOf(LivePhotoEditExperiments.DEFAULT));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CommonAlertDialog(Context context, C20562315Ri c20562315Ri, Map<?, ?> fields, Map<String, SlcCommonAction> nextActions, Function1<? super Number, Integer> slcDp, Function1<? super Number, Float> slcSp) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(nextActions, "nextActions");
        Intrinsics.checkNotNullParameter(slcDp, "slcDp");
        Intrinsics.checkNotNullParameter(slcSp, "slcSp");
        this.actionContext = c20562315Ri;
        this.fields = fields;
        this.nextActions = nextActions;
        this.slcDp = slcDp;
        this.slcSp = slcSp;
        initView();
        bindData();
        initListener();
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
        }
    }
}
