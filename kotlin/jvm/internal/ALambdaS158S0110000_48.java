package kotlin.jvm.internal;

import X.C1707880uR5;
import X.C1DRQ;
import X.C1DRR;
import X.C1DRS;
import X.InterfaceC2259521DPf;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.searchemoji.ImNestedCoordinatorLayout;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectGameDialogFragment;
import com.ss.android.ugc.aweme.setting.ui.SettingChatProtocolActivity;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes44.dex */
public class ALambdaS158S0110000_48 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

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
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS158S0110000_48 aLambdaS158S0110000_48) {
        int i;
        Resources resources = ((Context) aLambdaS158S0110000_48.l0).getResources();
        if (aLambdaS158S0110000_48.z1) {
            i = R.string.__res_0x7f111588;
        } else {
            i = R.string.__res_0x7f110fa1;
        }
        return resources.getString(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS158S0110000_48 aLambdaS158S0110000_48) {
        ((CommonItemView) ((SettingChatProtocolActivity) aLambdaS158S0110000_48.l0)._$_findCachedViewById(R.id.dxx)).setChecked(aLambdaS158S0110000_48.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS158S0110000_48 aLambdaS158S0110000_48) {
        if (aLambdaS158S0110000_48.z1) {
            ImNestedCoordinatorLayout imNestedCoordinatorLayout = ((EffectGameDialogFragment) aLambdaS158S0110000_48.l0).imNestedCoordinatorLayout;
            if (imNestedCoordinatorLayout != null) {
                C1707880uR5.LIZLLL(imNestedCoordinatorLayout);
            }
            View view = ((EffectGameDialogFragment) aLambdaS158S0110000_48.l0).errorRootView;
            if (view != null) {
                C1707880uR5.LJFF(view);
            }
            EffectGameDialogFragment effectGameDialogFragment = (EffectGameDialogFragment) aLambdaS158S0110000_48.l0;
            View view2 = effectGameDialogFragment.errorRetry;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS18S0200000_4(view2, effectGameDialogFragment, 197));
            }
        } else {
            ImNestedCoordinatorLayout imNestedCoordinatorLayout2 = ((EffectGameDialogFragment) aLambdaS158S0110000_48.l0).imNestedCoordinatorLayout;
            if (imNestedCoordinatorLayout2 != null) {
                C1707880uR5.LJFF(imNestedCoordinatorLayout2);
            }
            View view3 = ((EffectGameDialogFragment) aLambdaS158S0110000_48.l0).errorRootView;
            if (view3 != null) {
                C1707880uR5.LIZLLL(view3);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS158S0110000_48 aLambdaS158S0110000_48) {
        int i;
        C1DRQ c1drq = (C1DRQ) aLambdaS158S0110000_48.l0;
        if (c1drq.LIZJ) {
            if (aLambdaS158S0110000_48.z1) {
                i = R.string.__res_0x7f11253f;
            } else {
                i = R.string.__res_0x7f116018;
            }
            Context context = c1drq.LIZLLL;
            Intrinsics.checkNotNullExpressionValue(context, "access$getAppContext$p(...)");
            if (!NetworkUtils.isNetworkAvailable(context)) {
                i = R.string.__res_0x7f116038;
            }
            InterfaceC2259521DPf interfaceC2259521DPfLIZJ = IMusicExternalServiceKt.LIZ().LIZJ();
            Context context2 = ((C1DRQ) aLambdaS158S0110000_48.l0).LIZLLL;
            Intrinsics.checkNotNullExpressionValue(context2, "access$getAppContext$p(...)");
            String string = ((C1DRQ) aLambdaS158S0110000_48.l0).LIZLLL.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            interfaceC2259521DPfLIZJ.LIZ(context2, string);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS158S0110000_48 aLambdaS158S0110000_48) {
        int i;
        C1DRR c1drr = (C1DRR) aLambdaS158S0110000_48.l0;
        if (c1drr.LIZLLL) {
            if (aLambdaS158S0110000_48.z1) {
                i = R.string.__res_0x7f11253f;
            } else {
                i = R.string.__res_0x7f116018;
            }
            Context context = c1drr.LJFF;
            Intrinsics.checkNotNullExpressionValue(context, "access$getAppContext$p(...)");
            if (!NetworkUtils.isNetworkAvailable(context)) {
                i = R.string.__res_0x7f116038;
            }
            InterfaceC2259521DPf interfaceC2259521DPfLIZJ = IMusicExternalServiceKt.LIZ().LIZJ();
            Context context2 = ((C1DRR) aLambdaS158S0110000_48.l0).LJFF;
            Intrinsics.checkNotNullExpressionValue(context2, "access$getAppContext$p(...)");
            String string = ((C1DRR) aLambdaS158S0110000_48.l0).LJFF.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            interfaceC2259521DPfLIZJ.LIZ(context2, string);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS158S0110000_48 aLambdaS158S0110000_48) {
        int i;
        C1DRS c1drs = (C1DRS) aLambdaS158S0110000_48.l0;
        if (c1drs.LIZLLL) {
            if (aLambdaS158S0110000_48.z1) {
                i = R.string.__res_0x7f11253f;
            } else {
                i = R.string.__res_0x7f116018;
            }
            Context context = c1drs.LJFF;
            Intrinsics.checkNotNullExpressionValue(context, "access$getAppContext$p(...)");
            if (!NetworkUtils.isNetworkAvailable(context)) {
                i = R.string.__res_0x7f116038;
            }
            InterfaceC2259521DPf interfaceC2259521DPfLIZJ = IMusicExternalServiceKt.LIZ().LIZJ();
            Context context2 = ((C1DRS) aLambdaS158S0110000_48.l0).LJFF;
            Intrinsics.checkNotNullExpressionValue(context2, "access$getAppContext$p(...)");
            String string = ((C1DRS) aLambdaS158S0110000_48.l0).LJFF.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            interfaceC2259521DPfLIZJ.LIZ(context2, string);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S0110000_48(C1DRQ c1drq, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1drq;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S0110000_48(SettingChatProtocolActivity settingChatProtocolActivity, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = settingChatProtocolActivity;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S0110000_48(C1DRR c1drr, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1drr;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S0110000_48(C1DRS c1drs, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1drs;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S0110000_48(Context context, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S0110000_48(boolean z, EffectGameDialogFragment effectGameDialogFragment, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = effectGameDialogFragment;
    }
}
