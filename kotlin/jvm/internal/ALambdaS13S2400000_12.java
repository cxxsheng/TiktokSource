package kotlin.jvm.internal;

import X.C0LGG;
import X.C0LHO;
import X.C0LI7;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.openplatform.share.ShareCallbackMob;
import com.ss.android.ugc.aweme.openplatform.share.share.OpenShareResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes5.dex */
public class ALambdaS13S2400000_12 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS13S2400000_12 aLambdaS13S2400000_12) throws JSONException {
        String str;
        String str2;
        ShareContext shareContext = (ShareContext) aLambdaS13S2400000_12.l4;
        String str3 = shareContext.mClientKey;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        if (shareContext.getEnterIntoType() == BaseShareContext.EnterIntoType.ENTER_INTO_RECORD) {
            str = "open_record";
        } else {
            str = "share_to_tools";
        }
        String str5 = aLambdaS13S2400000_12.s0;
        ShareContext shareContext2 = (ShareContext) aLambdaS13S2400000_12.l4;
        String str6 = shareContext2.mCallerSDKVersion;
        if (str6 != null) {
            str4 = str6;
        }
        if (shareContext2.coldBoot) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        C0LHO.LJ(str3, str, str5, str4, str2, null, "stay", String.valueOf(ShareCallbackMob.TerminalPage.VIDEO_EDIT.ordinal()), "local_item", null);
        C0LHO.LJIIIZ(((ShareContext) aLambdaS13S2400000_12.l4).mClientKey, aLambdaS13S2400000_12.s1);
        Intent intent = new Intent();
        intent.setAction("com.aweme.opensdk.action.stay.in.dy");
        intent.setPackage(((ShareContext) aLambdaS13S2400000_12.l4).mCallerPackage);
        ((Activity) aLambdaS13S2400000_12.l2).sendBroadcast(intent);
        C0LI7 c0li7LJ = ((OpenShareResult) aLambdaS13S2400000_12.l5).LJ.LJ();
        if (c0li7LJ != null) {
            c0li7LJ.LIZ("draft_dialog_stay_app");
        }
        ((Function0) aLambdaS13S2400000_12.l3).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS13S2400000_12 aLambdaS13S2400000_12) throws JSONException {
        String string;
        String str;
        String str2;
        Bundle bundle;
        ShareContext shareContext = (ShareContext) aLambdaS13S2400000_12.l4;
        String str3 = shareContext.mClientKey;
        Bundle shareRequestBundle = shareContext.getShareRequestBundle();
        String str4 = "";
        if (shareRequestBundle == null || (bundle = shareRequestBundle.getBundle("_bytedance_params_extra")) == null || (string = bundle.getString("style_id")) == null) {
            string = "";
        }
        C0LHO.LJIIIZ(str3, string);
        ShareContext shareContext2 = (ShareContext) aLambdaS13S2400000_12.l4;
        String str5 = shareContext2.mClientKey;
        if (str5 == null) {
            str5 = "";
        }
        if (shareContext2.getEnterIntoType() == BaseShareContext.EnterIntoType.ENTER_INTO_RECORD) {
            str = "open_record";
        } else {
            str = "share_to_tools";
        }
        String str6 = aLambdaS13S2400000_12.s0;
        ShareContext shareContext3 = (ShareContext) aLambdaS13S2400000_12.l4;
        String str7 = shareContext3.mCallerSDKVersion;
        if (str7 != null) {
            str4 = str7;
        }
        if (shareContext3.coldBoot) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        C0LHO.LJ(str5, str, str6, str4, str2, null, "stay", String.valueOf(((ShareCallbackMob.TerminalPage) aLambdaS13S2400000_12.l5).ordinal()), aLambdaS13S2400000_12.s1, ((C0LGG) aLambdaS13S2400000_12.l3).LJIIIIZZ());
        C0LI7 c0li7LJ = ((C0LGG) aLambdaS13S2400000_12.l3).LJ();
        if (c0li7LJ != null) {
            c0li7LJ.LIZ("publish_dialog_stay_app");
        }
        ((Function0) aLambdaS13S2400000_12.l2).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS13S2400000_12 aLambdaS13S2400000_12) throws JSONException {
        String string;
        String str;
        String str2;
        Bundle bundle;
        ShareContext shareContext = (ShareContext) aLambdaS13S2400000_12.l4;
        String str3 = shareContext.mClientKey;
        Bundle shareRequestBundle = shareContext.getShareRequestBundle();
        String str4 = "";
        if (shareRequestBundle == null || (bundle = shareRequestBundle.getBundle("_bytedance_params_extra")) == null || (string = bundle.getString("style_id")) == null) {
            string = "";
        }
        C0LHO.LJIIIZ(str3, string);
        ShareContext shareContext2 = (ShareContext) aLambdaS13S2400000_12.l4;
        String str5 = shareContext2.mClientKey;
        if (str5 == null) {
            str5 = "";
        }
        if (shareContext2.getEnterIntoType() == BaseShareContext.EnterIntoType.ENTER_INTO_RECORD) {
            str = "open_record";
        } else {
            str = "share_to_tools";
        }
        String str6 = aLambdaS13S2400000_12.s0;
        ShareContext shareContext3 = (ShareContext) aLambdaS13S2400000_12.l4;
        String str7 = shareContext3.mCallerSDKVersion;
        if (str7 != null) {
            str4 = str7;
        }
        if (shareContext3.coldBoot) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        C0LHO.LJ(str5, str, str6, str4, str2, null, "stay", String.valueOf(((ShareCallbackMob.TerminalPage) aLambdaS13S2400000_12.l5).ordinal()), aLambdaS13S2400000_12.s1, ((C0LGG) aLambdaS13S2400000_12.l3).LJIIIIZZ());
        C0LI7 c0li7LJ = ((C0LGG) aLambdaS13S2400000_12.l3).LJ();
        if (c0li7LJ != null) {
            c0li7LJ.LIZ("publish_dialog_stay_app");
        }
        ((Function0) aLambdaS13S2400000_12.l2).invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS13S2400000_12(ShareContext shareContext, ShareContext shareContext2, String str, String str2, Activity activity, OpenShareResult openShareResult, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l4 = shareContext;
        this.s0 = shareContext2;
        this.s1 = str;
        this.l2 = str2;
        this.l5 = activity;
        this.l3 = openShareResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS13S2400000_12(ShareContext shareContext, ShareContext shareContext2, String str, ShareCallbackMob.TerminalPage terminalPage, String str2, C0LGG c0lgg, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l4 = shareContext;
        this.s0 = shareContext2;
        this.l5 = str;
        this.s1 = terminalPage;
        this.l3 = str2;
        this.l2 = c0lgg;
    }
}
