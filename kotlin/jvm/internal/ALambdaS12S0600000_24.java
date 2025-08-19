package kotlin.jvm.internal;

import X.C1032180crF;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.ss.android.ugc.aweme.feed.bottombar.novel.DuxInfoPanelDoubleBtnWithCheckBoxActionView;
import com.ss.android.ugc.aweme.feed.bottombar.novel.FQNovelBottomBarHelper;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.novel.DirectlyDiversionInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public class ALambdaS12S0600000_24 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S0600000_24 aLambdaS12S0600000_24) {
        FQNovelBottomBarHelper.LJIIIIZZ((VideoItemParams) aLambdaS12S0600000_24.l5, (BottomBarInfo) aLambdaS12S0600000_24.l1, (DirectlyDiversionInfo) aLambdaS12S0600000_24.l4, (AppCompatActivity) aLambdaS12S0600000_24.l0, (Ref.ObjectRef) aLambdaS12S0600000_24.l3, (Ref.ObjectRef) aLambdaS12S0600000_24.l2, C1032180crF.LIZ);
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S0600000_24 aLambdaS12S0600000_24) {
        FQNovelBottomBarHelper.LJIIIIZZ((VideoItemParams) aLambdaS12S0600000_24.l5, (BottomBarInfo) aLambdaS12S0600000_24.l1, (DirectlyDiversionInfo) aLambdaS12S0600000_24.l4, (AppCompatActivity) aLambdaS12S0600000_24.l0, (Ref.ObjectRef) aLambdaS12S0600000_24.l3, (Ref.ObjectRef) aLambdaS12S0600000_24.l2, C1032180crF.LIZ);
        return Boolean.FALSE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS12S0600000_24(VideoItemParams videoItemParams, VideoItemParams videoItemParams2, BottomBarInfo bottomBarInfo, DirectlyDiversionInfo directlyDiversionInfo, AppCompatActivity appCompatActivity, Ref.ObjectRef<DuxBasicPanel> objectRef, Ref.ObjectRef<DuxInfoPanelDoubleBtnWithCheckBoxActionView> objectRef2) {
        super(0);
        this.$t = objectRef2;
        this.l5 = videoItemParams;
        this.l1 = videoItemParams2;
        this.l4 = bottomBarInfo;
        this.l0 = directlyDiversionInfo;
        this.l3 = appCompatActivity;
        this.l2 = objectRef;
    }
}
