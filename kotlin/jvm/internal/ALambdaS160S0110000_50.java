package kotlin.jvm.internal;

import X.C1FPK;
import X.C1FPS;
import X.C2303881Ezv;
import X.C2310571FPo;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.btm.impl.page.lifecycle.layer3.BtmPageLifecycleCallbackV2;
import com.bytedance.android.btm.impl.page.model.Flag;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.ui.AutoPlayLottieView;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting;
import com.ss.android.ugc.aweme.homepage.tab.ui.CustomRelativeLayout;
import com.ss.android.ugc.aweme.homepage.tab.ui.HomeTopTabItemViewDelegate;
import com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager;
import com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource.MultiResourcesSelector;
import com.ss.android.ugc.aweme.specact.pendant.view.PendantCanDrag;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes47.dex */
public class ALambdaS160S0110000_50 extends Lambda implements Function0 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS160S0110000_50 aLambdaS160S0110000_50) {
        Flag flag;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shouldPollBuffer=");
        sb.append(aLambdaS160S0110000_50.z1);
        sb.append(", pausedInfo.flag=");
        boolean z = BtmPageLifecycleCallbackV2.LIZ;
        C2303881Ezv c2303881Ezv = BtmPageLifecycleCallbackV2.LJII;
        if (c2303881Ezv != null) {
            flag = c2303881Ezv.LIZJ;
        } else {
            flag = null;
        }
        sb.append(flag);
        sb.append(", bufferBtm=");
        sb.append(((Ref.ObjectRef) aLambdaS160S0110000_50.l0).element);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS160S0110000_50 aLambdaS160S0110000_50) {
        ((HomeTopTabItemViewDelegate) aLambdaS160S0110000_50.l0).i.setVisibility(4);
        CustomRelativeLayout customRelativeLayout = ((HomeTopTabItemViewDelegate) aLambdaS160S0110000_50.l0).o;
        if (customRelativeLayout != null) {
            customRelativeLayout.setVisibility(8);
        }
        View view = ((HomeTopTabItemViewDelegate) aLambdaS160S0110000_50.l0).j;
        if (view != null) {
            view.setVisibility(0);
        }
        AutoPlayLottieView autoPlayLottieView = ((HomeTopTabItemViewDelegate) aLambdaS160S0110000_50.l0).k;
        if (autoPlayLottieView != null) {
            autoPlayLottieView.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS160S0110000_50 aLambdaS160S0110000_50) {
        C1FPK c1fpk;
        C1FPK c1fpk2;
        CampaignLogger.INSTANCE.d("newpendant", "tryReshowOrCollapseFissionFeedPendant");
        UniversalPendantManager universalPendantManager = (UniversalPendantManager) aLambdaS160S0110000_50.l0;
        C1FPK c1fpk3 = universalPendantManager.d;
        if (c1fpk3 != null && !c1fpk3.getClosed()) {
            universalPendantManager.LJJJJLI();
        }
        C1FPK c1fpk4 = ((UniversalPendantManager) aLambdaS160S0110000_50.l0).d;
        if (c1fpk4 != null && c1fpk4.getVisibility() == 0 && aLambdaS160S0110000_50.z1 && (c1fpk = ((UniversalPendantManager) aLambdaS160S0110000_50.l0).d) != null && !c1fpk.getCollapsed() && (c1fpk2 = ((UniversalPendantManager) aLambdaS160S0110000_50.l0).d) != null && !c1fpk2.getClosed()) {
            ((UniversalPendantManager) aLambdaS160S0110000_50.l0).f++;
        }
        UniversalPendantManager universalPendantManager2 = (UniversalPendantManager) aLambdaS160S0110000_50.l0;
        if (universalPendantManager2.f >= universalPendantManager2.g) {
            universalPendantManager2.f = 0;
            C1FPK c1fpk5 = universalPendantManager2.d;
            if (c1fpk5 != null) {
                if (c1fpk5.getAttachToEdgeLeft() || !PendantCanDrag.LIZLLL) {
                    c1fpk5.setCanDrag(false);
                    C1FPS c1fps = c1fpk5.s;
                    if (c1fps != null) {
                        c1fps.LIZLLL(true);
                    }
                }
                String str = C2310571FPo.LIZ;
                UniversalPendantManager universalPendantManager3 = (UniversalPendantManager) aLambdaS160S0110000_50.l0;
                UgAwemeActivitySetting ugAwemeActivitySetting = universalPendantManager3.c;
                FragmentActivity fragmentActivity = universalPendantManager3.a;
                String strLJJIJ = universalPendantManager3.LJJIJ();
                UniversalPendantManager universalPendantManager4 = (UniversalPendantManager) aLambdaS160S0110000_50.l0;
                C2310571FPo.LJII(ugAwemeActivitySetting, fragmentActivity, strLJJIJ, universalPendantManager4.b, universalPendantManager4.u, universalPendantManager4.d);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0093 A[Catch: all -> 0x0160, TryCatch #0 {all -> 0x0160, blocks: (B:4:0x001b, B:6:0x001f, B:8:0x0025, B:10:0x002b, B:12:0x002f, B:14:0x0038, B:15:0x0043, B:16:0x0047, B:18:0x004d, B:20:0x0059, B:22:0x0065, B:24:0x0071, B:26:0x007c, B:30:0x0085, B:32:0x0093, B:33:0x0097, B:35:0x00ce, B:36:0x00d2, B:38:0x00db, B:40:0x00e1, B:42:0x00e7, B:43:0x00eb, B:45:0x00f4, B:46:0x00f8, B:48:0x0101, B:49:0x0105, B:51:0x011f, B:53:0x0126, B:56:0x0138), top: B:68:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce A[Catch: all -> 0x0160, TryCatch #0 {all -> 0x0160, blocks: (B:4:0x001b, B:6:0x001f, B:8:0x0025, B:10:0x002b, B:12:0x002f, B:14:0x0038, B:15:0x0043, B:16:0x0047, B:18:0x004d, B:20:0x0059, B:22:0x0065, B:24:0x0071, B:26:0x007c, B:30:0x0085, B:32:0x0093, B:33:0x0097, B:35:0x00ce, B:36:0x00d2, B:38:0x00db, B:40:0x00e1, B:42:0x00e7, B:43:0x00eb, B:45:0x00f4, B:46:0x00f8, B:48:0x0101, B:49:0x0105, B:51:0x011f, B:53:0x0126, B:56:0x0138), top: B:68:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f4 A[Catch: all -> 0x0160, TryCatch #0 {all -> 0x0160, blocks: (B:4:0x001b, B:6:0x001f, B:8:0x0025, B:10:0x002b, B:12:0x002f, B:14:0x0038, B:15:0x0043, B:16:0x0047, B:18:0x004d, B:20:0x0059, B:22:0x0065, B:24:0x0071, B:26:0x007c, B:30:0x0085, B:32:0x0093, B:33:0x0097, B:35:0x00ce, B:36:0x00d2, B:38:0x00db, B:40:0x00e1, B:42:0x00e7, B:43:0x00eb, B:45:0x00f4, B:46:0x00f8, B:48:0x0101, B:49:0x0105, B:51:0x011f, B:53:0x0126, B:56:0x0138), top: B:68:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0101 A[Catch: all -> 0x0160, TryCatch #0 {all -> 0x0160, blocks: (B:4:0x001b, B:6:0x001f, B:8:0x0025, B:10:0x002b, B:12:0x002f, B:14:0x0038, B:15:0x0043, B:16:0x0047, B:18:0x004d, B:20:0x0059, B:22:0x0065, B:24:0x0071, B:26:0x007c, B:30:0x0085, B:32:0x0093, B:33:0x0097, B:35:0x00ce, B:36:0x00d2, B:38:0x00db, B:40:0x00e1, B:42:0x00e7, B:43:0x00eb, B:45:0x00f4, B:46:0x00f8, B:48:0x0101, B:49:0x0105, B:51:0x011f, B:53:0x0126, B:56:0x0138), top: B:68:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS160S0110000_50 r14) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS160S0110000_50.invoke$3(kotlin.jvm.internal.ALambdaS160S0110000_50):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS160S0110000_50(boolean z, Ref.ObjectRef objectRef, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS160S0110000_50(HomeTopTabItemViewDelegate homeTopTabItemViewDelegate, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = homeTopTabItemViewDelegate;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS160S0110000_50(UniversalPendantManager universalPendantManager, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = universalPendantManager;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS160S0110000_50(MultiResourcesSelector multiResourcesSelector, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = multiResourcesSelector;
        this.z1 = z;
    }
}
