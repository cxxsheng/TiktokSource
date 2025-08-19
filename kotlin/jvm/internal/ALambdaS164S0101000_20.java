package kotlin.jvm.internal;

import X.C1BQX;
import X.C857410XdY;
import X.C858730Xfg;
import X.InterfaceC833600WgF;
import android.app.Activity;
import android.app.Dialog;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.dialog.PrivacyPolicyDialogNew;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.manager.PrivacyDialogManager;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.hubble.api.service.IHubbleSidebarService;
import com.ss.android.ugc.aweme.publish.PublishProgressModule;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes14.dex */
public class ALambdaS164S0101000_20 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS164S0101000_20 aLambdaS164S0101000_20) {
        Activity mContext;
        Iterator<Map.Entry<InterfaceC833600WgF, String>> it = PrivacyDialogManager.LIZJ.entrySet().iterator();
        while (it.hasNext()) {
            InterfaceC833600WgF key = it.next().getKey();
            PrivacyPolicyDialogNew privacyPolicyDialogNew = (PrivacyPolicyDialogNew) ((Dialog) aLambdaS164S0101000_20.l0);
            if (privacyPolicyDialogNew != null) {
                mContext = privacyPolicyDialogNew.getMContext();
            } else {
                mContext = null;
            }
            key.LJIIIZ(mContext, aLambdaS164S0101000_20.i1);
        }
        ALog.i("PrivacyDialogNewManager", "doConfirm");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS164S0101000_20 aLambdaS164S0101000_20) {
        String strValueOf;
        Pair[] pairArr = new Pair[2];
        if (Intrinsics.areEqual("看更多相关推荐", ((C857410XdY) aLambdaS164S0101000_20.l0).d.get(aLambdaS164S0101000_20.i1).LIZ)) {
            strValueOf = "0";
        } else {
            strValueOf = String.valueOf(aLambdaS164S0101000_20.i1 + 1);
        }
        pairArr[0] = TuplesKt.to("pause_content_num", strValueOf);
        String str = ((C857410XdY) aLambdaS164S0101000_20.l0).d.get(aLambdaS164S0101000_20.i1).LIZIZ;
        if (str == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("pause_content", str);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS164S0101000_20 aLambdaS164S0101000_20) {
        float f;
        IHubbleSidebarService.LIZ.getClass();
        int iLIZIZ = IHubbleSidebarService.Companion.LIZ().LIZIZ();
        int i = aLambdaS164S0101000_20.i1;
        if (i > 0) {
            f = iLIZIZ / (i * 1.0f);
        } else {
            f = 0.8f;
        }
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomePageUIFrameServiceImpl, screenWidthDp = ");
        sb.append(aLambdaS164S0101000_20.i1);
        sb.append(", pageWidthDp = ");
        sb.append(HomeSideBarServiceProxy.INSTANCE.pageWidth());
        c1bqx.LIZLLL("PageWidth", StringBuilderCache.release(sb));
        ((C858730Xfg) aLambdaS164S0101000_20.l0).LIZIZ(IHubbleSidebarService.Companion.LIZ().LIZ(), IHubbleSidebarService.Companion.LIZ().LJFF(), 0, f, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS164S0101000_20 aLambdaS164S0101000_20) {
        TextView textView = ((PublishProgressModule) aLambdaS164S0101000_20.l0).d;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvProgress");
            textView = null;
        }
        textView.setText(UGFileUtilsKt.getContext().getString(R.string.__res_0x7f111bce, Integer.valueOf(aLambdaS164S0101000_20.i1)));
        ProgressBar progressBar = ((PublishProgressModule) aLambdaS164S0101000_20.l0).c;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressbar");
            progressBar = null;
        }
        progressBar.setProgress(aLambdaS164S0101000_20.i1);
        if (aLambdaS164S0101000_20.i1 == 100) {
            PublishProgressModule publishProgressModule = (PublishProgressModule) aLambdaS164S0101000_20.l0;
            TextView textView2 = publishProgressModule.d;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvProgress");
                textView2 = null;
            }
            textView2.setVisibility(8);
            ProgressBar progressBar2 = publishProgressModule.c;
            if (progressBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressbar");
                progressBar2 = null;
            }
            progressBar2.setVisibility(8);
            ImageView imageView2 = publishProgressModule.e;
            if (imageView2 != null) {
                imageView = imageView2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("ivSetting");
            }
            imageView.setVisibility(8);
            PublishProgressModule publishProgressModule2 = (PublishProgressModule) aLambdaS164S0101000_20.l0;
            publishProgressModule2.getClass();
            MapModeKtxKt.runOnUiThread(publishProgressModule2, 0L, new ALambdaS164S0101000_20(publishProgressModule2, 0, 3));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S0101000_20(PublishProgressModule publishProgressModule, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = publishProgressModule;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S0101000_20(C857410XdY c857410XdY, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = c857410XdY;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S0101000_20(Dialog dialog, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = dialog;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S0101000_20(int i, C858730Xfg c858730Xfg, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = c858730Xfg;
    }
}
