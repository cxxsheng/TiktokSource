package kotlin.jvm.internal;

import X.C19861412gb;
import X.C19861512gc;
import X.C19862012gh;
import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.GradientDrawable;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.bullet.bridge.douplus.DouplusShowResultMethod;
import com.ss.android.ugc.aweme.live.model.DouPlusOrderStatusResponse;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS0S3200100_39 extends Lambda implements Function1 {
    public final int $t;
    public long j5;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S3200100_39 aLambdaS0S3200100_39, Object obj) {
        C19861512gc c19861512gc;
        C19861412gb c19861412gb;
        DouPlusOrderStatusResponse douPlusOrderStatusResponse = (DouPlusOrderStatusResponse) obj;
        ((DouplusShowResultMethod) aLambdaS0S3200100_39.l4).LIZIZ();
        if (douPlusOrderStatusResponse != null && (c19861512gc = douPlusOrderStatusResponse.a) != null && (c19861412gb = c19861512gc.LIZ) != null && c19861412gb.LIZ != 6) {
            ((DouplusShowResultMethod) aLambdaS0S3200100_39.l4).LIZLLL(true, aLambdaS0S3200100_39.j5, aLambdaS0S3200100_39.s2, aLambdaS0S3200100_39.s0, aLambdaS0S3200100_39.s1, (JSONObject) aLambdaS0S3200100_39.l3);
            Context context = ((DouplusShowResultMethod) aLambdaS0S3200100_39.l4).getContext();
            if (context != null) {
                Activity activity = ViewUtils.getActivity(context);
                if (activity != null) {
                    context = activity;
                }
                DmtDialog.Builder builder = new DmtDialog.Builder(context);
                builder.setTitle(R.string.__res_0x7f1125b4);
                builder.setMessage(R.string.__res_0x7f1125b3);
                builder.setPositiveButton(R.string.__res_0x7f1125b2, (DialogInterface.OnClickListener) null);
                builder.create().showDmtDialog();
            }
        } else {
            ((DouplusShowResultMethod) aLambdaS0S3200100_39.l4).LIZLLL(false, aLambdaS0S3200100_39.j5, aLambdaS0S3200100_39.s2, aLambdaS0S3200100_39.s0, aLambdaS0S3200100_39.s1, (JSONObject) aLambdaS0S3200100_39.l3);
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1125b0).show();
        }
        EventBusWrapper.post(new C19862012gh("order_check"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S3200100_39 aLambdaS0S3200100_39, Object obj) throws JSONException {
        boolean z;
        C19861512gc c19861512gc;
        C19861412gb c19861412gb;
        DouPlusOrderStatusResponse douPlusOrderStatusResponse = (DouPlusOrderStatusResponse) obj;
        ((com.ss.android.ugc.aweme.fe.method.douplus.DouplusShowResultMethod) aLambdaS0S3200100_39.l4).LJIIIIZZ();
        if (douPlusOrderStatusResponse != null && (c19861512gc = douPlusOrderStatusResponse.a) != null && (c19861412gb = c19861512gc.LIZ) != null && c19861412gb.LIZ != 6) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ((JSONObject) aLambdaS0S3200100_39.l3).put("task_id", aLambdaS0S3200100_39.s2);
            ((JSONObject) aLambdaS0S3200100_39.l3).put("order_id", aLambdaS0S3200100_39.s0);
            ((JSONObject) aLambdaS0S3200100_39.l3).put("seq_id", aLambdaS0S3200100_39.s1);
            ((com.ss.android.ugc.aweme.fe.method.douplus.DouplusShowResultMethod) aLambdaS0S3200100_39.l4).LJIIJJI((JSONObject) aLambdaS0S3200100_39.l3, aLambdaS0S3200100_39.j5, true);
            com.ss.android.ugc.aweme.fe.method.douplus.DouplusShowResultMethod douplusShowResultMethod = (com.ss.android.ugc.aweme.fe.method.douplus.DouplusShowResultMethod) aLambdaS0S3200100_39.l4;
            if (douplusShowResultMethod.g && douplusShowResultMethod.h.length() != 0) {
                Context context = douplusShowResultMethod.mContextRef.get();
                if (context != null) {
                    Context activity = ViewUtils.getActivity(context);
                    if (activity == null) {
                        activity = context;
                    }
                    DmtDialog.Builder builder = new DmtDialog.Builder(activity);
                    builder.setTitle(R.string.__res_0x7f1125b4);
                    builder.setMessage("已成功购买DOU+上热门服务并开启自动托管，你可以在右上角DOU+指示器查看加热效果和引入的观众");
                    builder.setPositiveButton("我知道了", (DialogInterface.OnClickListener) null);
                    builder.setSecondMessage("去托管中心管理规则>");
                    Dialog dialogShowDmtDialog = builder.create().showDmtDialog();
                    Window window = dialogShowDmtDialog.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060005));
                        gradientDrawable.setCornerRadius(UIUtils.dip2Px(context, 12.0f));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    TextView textView = (TextView) dialogShowDmtDialog.findViewById(R.id.x_n_res_0x7f0a9e3f);
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#fe2c55"));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(douplusShowResultMethod, context, 486));
                }
            } else {
                Context context2 = douplusShowResultMethod.mContextRef.get();
                if (context2 != null) {
                    Context activity2 = ViewUtils.getActivity(context2);
                    if (activity2 == null) {
                        activity2 = context2;
                    }
                    DmtDialog.Builder builder2 = new DmtDialog.Builder(activity2);
                    builder2.setTitle(R.string.__res_0x7f1125b4);
                    builder2.setMessage(R.string.__res_0x7f1125b3);
                    builder2.setPositiveButton(R.string.__res_0x7f1125b2, (DialogInterface.OnClickListener) null);
                    Window window2 = builder2.create().showDmtDialog().getWindow();
                    if (window2 != null) {
                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                        gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context2.getResources(), R.color.__res_0x7f060005));
                        gradientDrawable2.setCornerRadius(UIUtils.dip2Px(context2, 12.0f));
                        window2.setBackgroundDrawable(gradientDrawable2);
                    }
                }
            }
        } else {
            ((JSONObject) aLambdaS0S3200100_39.l3).put("task_id", aLambdaS0S3200100_39.s2);
            ((JSONObject) aLambdaS0S3200100_39.l3).put("order_id", aLambdaS0S3200100_39.s0);
            ((JSONObject) aLambdaS0S3200100_39.l3).put("seq_id", aLambdaS0S3200100_39.s0);
            ((com.ss.android.ugc.aweme.fe.method.douplus.DouplusShowResultMethod) aLambdaS0S3200100_39.l4).LJIIJJI((JSONObject) aLambdaS0S3200100_39.l3, aLambdaS0S3200100_39.j5, false);
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1125b0).show();
        }
        EventBusWrapper.post(new C19862012gh("order_check"));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3200100_39(DouplusShowResultMethod douplusShowResultMethod, long j, String str, String str2, String str3, JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.l4 = douplusShowResultMethod;
        this.j5 = j;
        this.s2 = str;
        this.s0 = str2;
        this.s1 = str3;
        this.l3 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3200100_39(com.ss.android.ugc.aweme.fe.method.douplus.DouplusShowResultMethod douplusShowResultMethod, JSONObject jSONObject, String str, String str2, String str3, long j, int i) {
        super(1);
        this.$t = i;
        this.l4 = douplusShowResultMethod;
        this.l3 = jSONObject;
        this.s2 = str;
        this.s0 = str2;
        this.s1 = str3;
        this.j5 = j;
    }
}
