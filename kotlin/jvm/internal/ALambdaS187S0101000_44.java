package kotlin.jvm.internal;

import X.C109X;
import X.C21561419Jp;
import X.C21561619Jr;
import X.InterfaceC21561519Jq;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.excitingvideo.video.VideoController;
import com.ss.android.excitingvideo.video.VideoStatusListener;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.pad_impl.fold.utils.FoldUtils;
import com.ss.android.ugc.aweme.pad_impl.mob.service.PadMobEvent;
import com.ss.android.ugc.aweme.pad_impl.utils.PadUiUtil;
import com.ss.android.ugc.aweme.wechattask.WeChatTaskPresenter;
import com.ss.android.ugc.incentive_social.socialgold.viewmodel.SocialGoldPresenter;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes40.dex */
public class ALambdaS187S0101000_44 extends Lambda implements Function0 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS187S0101000_44 aLambdaS187S0101000_44) {
        VideoStatusListener videoStatusListener = ((VideoController) aLambdaS187S0101000_44.l0).mVideoStatusListener;
        if (videoStatusListener != null) {
            videoStatusListener.onRenderFirstFrame(aLambdaS187S0101000_44.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS187S0101000_44 aLambdaS187S0101000_44) {
        View view = ((AsyncQuery) aLambdaS187S0101000_44.l0).LIZ;
        if (view != null) {
            view.setBackgroundColor(aLambdaS187S0101000_44.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS187S0101000_44 aLambdaS187S0101000_44) {
        UIUtils.setViewVisibility(((SocialGoldPresenter) aLambdaS187S0101000_44.l0).a, aLambdaS187S0101000_44.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS187S0101000_44 aLambdaS187S0101000_44) {
        UIUtils.setViewVisibility(((WeChatTaskPresenter) aLambdaS187S0101000_44.l0).a, aLambdaS187S0101000_44.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS187S0101000_44 aLambdaS187S0101000_44) {
        View view = ((AsyncQuery) aLambdaS187S0101000_44.l0).LIZ;
        if (view instanceof ImageView) {
            ((ImageView) view).setColorFilter(aLambdaS187S0101000_44.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS187S0101000_44 aLambdaS187S0101000_44) {
        AsyncQuery asyncQuery = (AsyncQuery) aLambdaS187S0101000_44.l0;
        int i = aLambdaS187S0101000_44.i1;
        View view = asyncQuery.LIZ;
        if (view instanceof ImageView) {
            if (i == 0) {
                ((ImageView) view).setImageBitmap(null);
            } else {
                ((ImageView) view).setImageResource(i);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS187S0101000_44 aLambdaS187S0101000_44) {
        View view = ((AsyncQuery) aLambdaS187S0101000_44.l0).LIZ;
        if (view instanceof TextView) {
            ((TextView) view).setText(aLambdaS187S0101000_44.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS187S0101000_44 aLambdaS187S0101000_44) {
        View view = ((AsyncQuery) aLambdaS187S0101000_44.l0).LIZ;
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(aLambdaS187S0101000_44.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS187S0101000_44 aLambdaS187S0101000_44) {
        View view = ((AsyncQuery) aLambdaS187S0101000_44.l0).LIZ;
        if (view != null) {
            int visibility = view.getVisibility();
            int i = aLambdaS187S0101000_44.i1;
            if (visibility != i) {
                ((AsyncQuery) aLambdaS187S0101000_44.l0).LIZ.setVisibility(i);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS187S0101000_44 aLambdaS187S0101000_44) {
        int iLIZJ;
        int i = aLambdaS187S0101000_44.i1;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return "";
                }
                return "floating";
            }
            return "split_screen";
        }
        if (FoldUtils.LJI() && (iLIZJ = FoldUtils.LIZJ((Context) aLambdaS187S0101000_44.l0)) != 3 && iLIZJ != 4) {
            return "fold_screen";
        }
        return "full_screen";
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS187S0101000_44 aLambdaS187S0101000_44) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConfigurationChanged：setOrientationForBehind Pad Mode currentOrientation = ");
        sb.append(aLambdaS187S0101000_44.i1);
        C109X.LIZ("PadCommonServiceImpl", StringBuilderCache.release(sb));
        Lazy lazy = PadUiUtil.LIZ;
        int[] iArrLIZ = PadUiUtil.LIZ((Activity) aLambdaS187S0101000_44.l0);
        Activity activity = (Activity) aLambdaS187S0101000_44.l0;
        int i = iArrLIZ[0];
        int i2 = iArrLIZ[1];
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (C21561419Jp.LIZ != i2) {
            C21561419Jp.LIZ = i2;
            Iterator<InterfaceC21561519Jq> it = C21561419Jp.LIZIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                InterfaceC21561519Jq next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                next.LIZ(activity, i, i2);
            }
        }
        int i3 = ((Activity) aLambdaS187S0101000_44.l0).getResources().getConfiguration().orientation;
        int i4 = C21561619Jr.LIZ;
        if (i4 == -1) {
            C21561619Jr.LIZ = i3;
        } else if (i4 != i3) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("pre_orientation", C21561619Jr.LIZ - 1);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_screen_orientation_change", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.mob.PadMobController", "com.ss.android.ugc.aweme.pad_impl.mob.PadMobController", "modDeviceOrientation", "(I)V", "0");
            C21561619Jr.LIZ = i3;
        }
        PadMobEvent padMobEvent = PadMobEvent.LIZ;
        Lazy lazy2 = PadUiUtil.LIZ;
        AppContextManager.INSTANCE.getApplicationContext();
        PadMobEvent.LIZIZ = PadUiUtil.LIZIZ() ? 1 : 0;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S0101000_44(SocialGoldPresenter socialGoldPresenter, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = socialGoldPresenter;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S0101000_44(WeChatTaskPresenter weChatTaskPresenter, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = weChatTaskPresenter;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S0101000_44(AsyncQuery asyncQuery, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = asyncQuery;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S0101000_44(VideoController videoController, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = videoController;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S0101000_44(int i, Activity activity, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S0101000_44(int i, Context context, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = context;
    }
}
