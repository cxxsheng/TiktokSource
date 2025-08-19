package kotlin.jvm.internal;

import X.C1313660kBF;
import X.InterfaceC1313670kBG;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdk.utils.ErrorUtilsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.compliance.protection.parentalplatform.entity.BindFromChildResponse;
import com.ss.android.ugc.aweme.shortvideo.edit.changebanmusic.ChangeBanMusicPublishHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes22.dex */
public class ALambdaS43S2100000_28 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS43S2100000_28 aLambdaS43S2100000_28, Object obj) {
        FragmentActivity fragmentActivity;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ChangeBanMusicPublishHelper changeBanMusicPublishHelper = (ChangeBanMusicPublishHelper) aLambdaS43S2100000_28.l2;
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) validTopActivity;
        } else {
            fragmentActivity = null;
        }
        changeBanMusicPublishHelper.LIZIZ(fragmentActivity);
        ChangeBanMusicPublishHelper changeBanMusicPublishHelper2 = (ChangeBanMusicPublishHelper) aLambdaS43S2100000_28.l2;
        int statusCode = ObjectExtKt.getStatusCode(-1, it);
        String strValueOf = String.valueOf(ErrorUtilsKt.errorMsg(it));
        int i = ((ChangeBanMusicPublishHelper) aLambdaS43S2100000_28.l2).LJI;
        String str = aLambdaS43S2100000_28.s1;
        String str2 = aLambdaS43S2100000_28.s0;
        changeBanMusicPublishHelper2.getClass();
        ChangeBanMusicPublishHelper.LIZJ(statusCode, i, strValueOf, str, str2, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS43S2100000_28 aLambdaS43S2100000_28, Object obj) {
        BindFromChildResponse bindFromChildResponse = (BindFromChildResponse) obj;
        if (bindFromChildResponse.status_code == 0 && bindFromChildResponse.getQr_status() == 1) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), aLambdaS43S2100000_28.s1).show();
            InterfaceC1313670kBG interfaceC1313670kBG = ((C1313660kBF) aLambdaS43S2100000_28.l2).LIZIZ;
            if (interfaceC1313670kBG != null) {
                interfaceC1313670kBG.onSuccess();
            }
        } else {
            InterfaceC1313670kBG interfaceC1313670kBG2 = ((C1313660kBF) aLambdaS43S2100000_28.l2).LIZIZ;
            if (interfaceC1313670kBG2 != null) {
                interfaceC1313670kBG2.onFailed();
            }
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), aLambdaS43S2100000_28.s0).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S2100000_28(String str, C1313660kBF c1313660kBF, String str2, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.l2 = c1313660kBF;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S2100000_28(ChangeBanMusicPublishHelper changeBanMusicPublishHelper, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = changeBanMusicPublishHelper;
        this.s1 = str;
        this.s0 = str2;
    }
}
