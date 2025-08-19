package kotlin.jvm.internal;

import X.C0WWW;
import X.C1160410gC4;
import X.C2251331CxM;
import X.C845040Wyh;
import android.app.Activity;
import android.widget.RelativeLayout;
import androidx.core.widget.NestedScrollView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonListSourceType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.impl.lynx.CloseType;
import com.bytedance.ug.sdk.luckycat.impl.route.LynxPageLaunchModeInterceptor;
import com.ss.android.ugc.aweme.setting.search.SettingSearchManager;
import com.ss.android.ugc.aweme.setting.search.data.SettingSearchViewModel;
import java.util.Collection;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes14.dex */
public class ALambdaS54S0500000_20 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS54S0500000_20 aLambdaS54S0500000_20) {
        return C845040Wyh.LIZ((LessonListSourceType) aLambdaS54S0500000_20.l4, (Long) aLambdaS54S0500000_20.l0, (Long) aLambdaS54S0500000_20.l3) + '_' + ((String) ((Function0) aLambdaS54S0500000_20.l1).invoke()) + '_' + ((Class) aLambdaS54S0500000_20.l2).getCanonicalName();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS54S0500000_20 aLambdaS54S0500000_20) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("do real close ");
        sb.append((Activity) aLambdaS54S0500000_20.l2);
        C1160410gC4.LIZJ("LynxPageLaunchMode", StringBuilderCache.release(sb));
        ((C0WWW) aLambdaS54S0500000_20.l0).LIZIZ.close(CloseType.CLOSE_BY_NEW_PAGE_LAUNCH_MODE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS54S0500000_20 aLambdaS54S0500000_20) {
        Collection collection;
        C2251331CxM.LIZIZ("点击 rv 空白区域");
        if (((SettingSearchManager) aLambdaS54S0500000_20.l4).LIZJ.length() == 0 && ((collection = ((SettingSearchManager) aLambdaS54S0500000_20.l4).LIZLLL.mItems) == null || collection.isEmpty())) {
            SettingSearchManager settingSearchManager = (SettingSearchManager) aLambdaS54S0500000_20.l4;
            DmtStatusView dmtStatusView = (DmtStatusView) aLambdaS54S0500000_20.l2;
            RelativeLayout relativeLayout = (RelativeLayout) aLambdaS54S0500000_20.l1;
            NestedScrollView nestedScrollView = (NestedScrollView) aLambdaS54S0500000_20.l0;
            settingSearchManager.LJ(0, dmtStatusView, (SettingSearchViewModel) aLambdaS54S0500000_20.l3);
            if (nestedScrollView != null) {
                nestedScrollView.setVisibility(0);
            }
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S0500000_20(C0WWW c0www, C0WWW c0www2, Activity activity, LynxPageLaunchModeInterceptor lynxPageLaunchModeInterceptor, LinkedList linkedList, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0www;
        this.l3 = c0www2;
        this.l2 = activity;
        this.l4 = lynxPageLaunchModeInterceptor;
        this.l1 = linkedList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S0500000_20(Function0 function0, Class cls, LessonListSourceType lessonListSourceType, Long l, Long l2, int i) {
        super(0);
        this.$t = i;
        this.l1 = function0;
        this.l2 = cls;
        this.l4 = lessonListSourceType;
        this.l0 = l;
        this.l3 = l2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S0500000_20(SettingSearchManager settingSearchManager, DmtStatusView dmtStatusView, RelativeLayout relativeLayout, NestedScrollView nestedScrollView, SettingSearchViewModel settingSearchViewModel, int i) {
        super(0);
        this.$t = i;
        this.l4 = settingSearchManager;
        this.l2 = dmtStatusView;
        this.l1 = relativeLayout;
        this.l0 = nestedScrollView;
        this.l3 = settingSearchViewModel;
    }
}
