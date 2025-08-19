package kotlin.jvm.internal;

import X.C397870Fc6;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV5;
import com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV6;
import com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.ICPRegistrationDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes23.dex */
public class ALambdaS62S2100000_2 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS62S2100000_2 aLambdaS62S2100000_2) {
        Context context = ((AudienceGameDetailInfoWidgetV5) aLambdaS62S2100000_2.l2).context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        ICPRegistrationDialog iCPRegistrationDialog = new ICPRegistrationDialog(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS62S2100000_2.s1);
        sb.append((char) 65307);
        sb.append(aLambdaS62S2100000_2.s0);
        iCPRegistrationDialog.bindData(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(iCPRegistrationDialog.getConfirmText(), new ACListenerS40S0100000_2(iCPRegistrationDialog, 90));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(iCPRegistrationDialog);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS62S2100000_2 aLambdaS62S2100000_2) {
        Context context = ((AudienceGameDetailInfoWidgetV6) aLambdaS62S2100000_2.l2).context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        ICPRegistrationDialog iCPRegistrationDialog = new ICPRegistrationDialog(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS62S2100000_2.s1);
        sb.append((char) 65307);
        sb.append(aLambdaS62S2100000_2.s0);
        iCPRegistrationDialog.bindData(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(iCPRegistrationDialog.getConfirmText(), new ACListenerS40S0100000_2(iCPRegistrationDialog, 91));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(iCPRegistrationDialog);
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(ALambdaS62S2100000_2 aLambdaS62S2100000_2) {
        long jLongValue;
        Bundle bundle = new Bundle();
        String str = aLambdaS62S2100000_2.s0;
        String str2 = aLambdaS62S2100000_2.s1;
        Long l = (Long) aLambdaS62S2100000_2.l2;
        bundle.putString("aid", str);
        bundle.putString("text", str2);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 2500;
        }
        bundle.putLong("duration", jLongValue);
        return bundle;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS62S2100000_2 aLambdaS62S2100000_2) {
        String str = aLambdaS62S2100000_2.s0;
        if (str != null && str.length() != 0) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(aLambdaS62S2100000_2.s0));
            gradientDrawable.setCornerRadius(UnitUtils.dp2px(4.0d));
            ((C397870Fc6) aLambdaS62S2100000_2.l2).w.setBackgroundDrawable(gradientDrawable);
        }
        String str2 = aLambdaS62S2100000_2.s1;
        if (str2 != null && str2.length() != 0) {
            ((C397870Fc6) aLambdaS62S2100000_2.l2).w.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(aLambdaS62S2100000_2.s1));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS62S2100000_2(AudienceGameDetailInfoWidgetV6 audienceGameDetailInfoWidgetV6, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = audienceGameDetailInfoWidgetV6;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS62S2100000_2(String str, C397870Fc6 c397870Fc6, String str2, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = c397870Fc6;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS62S2100000_2(String str, String str2, Long l, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS62S2100000_2(AudienceGameDetailInfoWidgetV5 audienceGameDetailInfoWidgetV5, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = audienceGameDetailInfoWidgetV5;
        this.s1 = str;
        this.s0 = str2;
    }
}
