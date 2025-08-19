package kotlin.jvm.internal;

import X.C0VHK;
import X.C1EHZ;
import X.C2240301CfZ;
import X.C793650Uy0;
import X.C797620VAn;
import X.C798140VCn;
import X.C804740Van;
import X.C818850VxY;
import Y.ACListenerS32S0200000_19;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog;
import com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyLogicFragment;
import com.ss.android.ugc.aweme.account.business.onekey.dialog.OneKeyLoginPadDialog;
import com.ss.android.ugc.aweme.account.business.qrsms.newqrsms.AccountQrSmsLoginContainerFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyProtocolComponent;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.cache.LiveCacheManager;
import com.ss.android.ugc.pendant_base.new_user.NewUserBlock;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes13.dex */
public class ALambdaS195S1100000_19 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS195S1100000_19(String str, Throwable th, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS195S1100000_19(String str, String str2, Function2<? super Aweme, ? super Integer, Unit> function2) {
        super(0);
        this.$t = function2;
        this.s0 = str;
        this.l1 = str2;
    }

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
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS195S1100000_19 aLambdaS195S1100000_19) {
        DuxToast.showText((Activity) aLambdaS195S1100000_19.l1, aLambdaS195S1100000_19.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS195S1100000_19 aLambdaS195S1100000_19) {
        AccountMobHelper.LJIILL((BaseAccountFlowFragment) aLambdaS195S1100000_19.l1, new C798140VCn("window", "submit", aLambdaS195S1100000_19.s0), false, "cancel", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS195S1100000_19 aLambdaS195S1100000_19) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS195S1100000_19.s0, (Function0) aLambdaS195S1100000_19.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS195S1100000_19 aLambdaS195S1100000_19) {
        C1EHZ<C797620VAn> uiStateDiffer;
        AccountPrivacyProtocolComponent accountPrivacyProtocolComponentJW = ((AccountQrSmsLoginContainerFragment) aLambdaS195S1100000_19.l1).JW();
        if (accountPrivacyProtocolComponentJW != null && (uiStateDiffer = accountPrivacyProtocolComponentJW.getUiStateDiffer()) != null) {
            uiStateDiffer.LIZLLL(new ALambdaS70S1000000_19(aLambdaS195S1100000_19.s0, 36));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS195S1100000_19 aLambdaS195S1100000_19) {
        C1EHZ<C797620VAn> uiStateDiffer;
        AccountPrivacyProtocolComponent accountPrivacyProtocolComponentIW = ((AccountQrSmsLoginContainerFragment) aLambdaS195S1100000_19.l1).IW();
        if (accountPrivacyProtocolComponentIW != null && (uiStateDiffer = accountPrivacyProtocolComponentIW.getUiStateDiffer()) != null) {
            uiStateDiffer.LIZLLL(new ALambdaS70S1000000_19(aLambdaS195S1100000_19.s0, 37));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS195S1100000_19 aLambdaS195S1100000_19) {
        AccountMobHelper.LJIILL((BaseAccountFlowFragment) aLambdaS195S1100000_19.l1, new C798140VCn("window", "submit", aLambdaS195S1100000_19.s0), false, "exit", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS195S1100000_19 aLambdaS195S1100000_19) {
        AccountMobHelper.LJIILL((BaseAccountFlowFragment) aLambdaS195S1100000_19.l1, new C798140VCn("window", "submit", aLambdaS195S1100000_19.s0), false, "cancel", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS195S1100000_19 aLambdaS195S1100000_19) {
        AccountMobHelper.LJIILL((BaseAccountFlowFragment) aLambdaS195S1100000_19.l1, new C798140VCn("window", "submit", aLambdaS195S1100000_19.s0), false, "exit", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS195S1100000_19 aLambdaS195S1100000_19) {
        AccountMobHelper.LJIILL((BaseAccountFlowFragment) aLambdaS195S1100000_19.l1, new C798140VCn("window", "submit", aLambdaS195S1100000_19.s0), false, "exit", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS195S1100000_19 aLambdaS195S1100000_19) {
        return C804740Van.LIZ(TuplesKt.to("instance_name", aLambdaS195S1100000_19.s0), TuplesKt.to("error_desc", Log.getStackTraceString((Throwable) aLambdaS195S1100000_19.l1)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS195S1100000_19 aLambdaS195S1100000_19) {
        return C804740Van.LIZ(TuplesKt.to("instance_name", aLambdaS195S1100000_19.s0), TuplesKt.to("error_desc", Log.getStackTraceString((Throwable) aLambdaS195S1100000_19.l1)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS195S1100000_19 aLambdaS195S1100000_19) {
        DuxTextView duxTextView = ((C2240301CfZ) aLambdaS195S1100000_19.l1).z;
        if (duxTextView != null) {
            duxTextView.setText(aLambdaS195S1100000_19.s0);
        }
        C2240301CfZ c2240301CfZ = (C2240301CfZ) aLambdaS195S1100000_19.l1;
        DuxTextView duxTextView2 = c2240301CfZ.z;
        if (duxTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS32S0200000_19(duxTextView2, c2240301CfZ, 26));
        }
        C2240301CfZ c2240301CfZ2 = (C2240301CfZ) aLambdaS195S1100000_19.l1;
        c2240301CfZ2.LJJZZIII(c2240301CfZ2.LJJLIIIJLLLLLLLZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS195S1100000_19 aLambdaS195S1100000_19) {
        Object key;
        int i;
        int i2;
        ConcurrentHashMap<String, Aweme> concurrentHashMap = LiveCacheManager.pool;
        Map.Entry entryLIZJ = IMExtKt.LIZJ(concurrentHashMap);
        Object value = null;
        if (entryLIZJ != null) {
            key = entryLIZJ.getKey();
        } else {
            key = null;
        }
        TypeIntrinsics.asMutableMap(concurrentHashMap).remove(key);
        LiveCacheManager liveCacheManager = LiveCacheManager.INSTANCE;
        if (aLambdaS195S1100000_19.s0 != null) {
            i = 1;
        } else {
            i = 0;
        }
        if (entryLIZJ != null && entryLIZJ.getValue() != null) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        liveCacheManager.sendObtainEventLog(i, i2, "one_async", "one_async", 0);
        Function2 function2 = (Function2) aLambdaS195S1100000_19.l1;
        if (entryLIZJ != null) {
            value = entryLIZJ.getValue();
        }
        function2.invoke(value, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS195S1100000_19 aLambdaS195S1100000_19) {
        Bundle arguments = ((BaseOneKeyLogicFragment) aLambdaS195S1100000_19.l1).getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        String str = aLambdaS195S1100000_19.s0;
        BaseOneKeyLogicFragment baseOneKeyLogicFragment = (BaseOneKeyLogicFragment) aLambdaS195S1100000_19.l1;
        String strLIZJ = C0VHK.LIZJ(str);
        baseOneKeyLogicFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", strLIZJ), TuplesKt.to("platform", strLIZJ), TuplesKt.to("is_intermediate_process", "0")));
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        AccountMobHelper.LJIILIIL(map);
        BaseOneKeyLogicFragment baseOneKeyLogicFragment2 = (BaseOneKeyLogicFragment) aLambdaS195S1100000_19.l1;
        arguments.putString("platform", aLambdaS195S1100000_19.s0);
        arguments.putBoolean("open_page_without_animation", false);
        arguments.putInt("next_page_need_to_jump", Step.THIRD_PARTY_LOGIN.getValue());
        baseOneKeyLogicFragment2.notifyResult(arguments, 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS195S1100000_19 aLambdaS195S1100000_19) {
        Bundle arguments = ((OneKeyLoginPadDialog) aLambdaS195S1100000_19.l1).getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        String str = aLambdaS195S1100000_19.s0;
        OneKeyLoginPadDialog oneKeyLoginPadDialog = (OneKeyLoginPadDialog) aLambdaS195S1100000_19.l1;
        String strLIZJ = C0VHK.LIZJ(str);
        oneKeyLoginPadDialog.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", strLIZJ), TuplesKt.to("platform", strLIZJ), TuplesKt.to("is_intermediate_process", "0")));
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        AccountMobHelper.LJIILIIL(map);
        OneKeyLoginPadDialog oneKeyLoginPadDialog2 = (OneKeyLoginPadDialog) aLambdaS195S1100000_19.l1;
        arguments.putString("platform", aLambdaS195S1100000_19.s0);
        arguments.putBoolean("open_page_without_animation", false);
        arguments.putInt("next_page_need_to_jump", Step.THIRD_PARTY_LOGIN.getValue());
        BaseAccountFlowDialog.notifyResult$default(oneKeyLoginPadDialog2, arguments, 0, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS195S1100000_19 aLambdaS195S1100000_19) {
        boolean z;
        Drawable drawable;
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((NewUserBlock) aLambdaS195S1100000_19.l1).a, R.id.k2z)).setVisibility(8);
        String str = aLambdaS195S1100000_19.s0;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((NewUserBlock) aLambdaS195S1100000_19.l1).a, R.id.k2y)).setVisibility(8);
        } else {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((NewUserBlock) aLambdaS195S1100000_19.l1).a, R.id.k2y)).setVisibility(0);
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((NewUserBlock) aLambdaS195S1100000_19.l1).a, R.id.k2y);
        Context context = ((NewUserBlock) aLambdaS195S1100000_19.l1).a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String str2 = aLambdaS195S1100000_19.s0;
        if (Intrinsics.areEqual(str2, "alipay")) {
            drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f080c9b);
        } else if (Intrinsics.areEqual(str2, "deposit")) {
            drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f080c9c);
        } else {
            drawable = null;
        }
        appCompatImageView.setImageDrawable(drawable);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS195S1100000_19(BaseOneKeyLogicFragment baseOneKeyLogicFragment, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseOneKeyLogicFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS195S1100000_19(NewUserBlock newUserBlock, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = newUserBlock;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS195S1100000_19(BaseAccountFlowFragment baseAccountFlowFragment, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseAccountFlowFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS195S1100000_19(C2240301CfZ c2240301CfZ, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c2240301CfZ;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS195S1100000_19(OneKeyLoginPadDialog oneKeyLoginPadDialog, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = oneKeyLoginPadDialog;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS195S1100000_19(Activity activity, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = activity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS195S1100000_19(AccountQrSmsLoginContainerFragment accountQrSmsLoginContainerFragment, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = accountQrSmsLoginContainerFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS195S1100000_19(String str, Function0 function0, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = function0;
    }
}
