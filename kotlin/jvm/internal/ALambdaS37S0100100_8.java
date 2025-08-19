package kotlin.jvm.internal;

import X.C0F45;
import X.C0F47;
import X.C0F78;
import X.C0FCX;
import X.C1740710vI2;
import X.C371070EZy;
import X.C387380F0r;
import X.C394920FTr;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.animation.EnterExitState;
import androidx.compose.animation.EnterExitTransitionModifierNode;
import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimation;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupTransferOwnerFragment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteMobUtils;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteAwemeList;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes54.dex */
public class ALambdaS37S0100100_8 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    /* renamed from: invoke-Bjo55l4$1, reason: not valid java name */
    public final long m3132invokeBjo55l4$1(EnterExitState enterExitState) {
        EnterExitTransitionModifierNode enterExitTransitionModifierNode = (EnterExitTransitionModifierNode) this.l0;
        if (enterExitTransitionModifierNode.v == null) {
            return C387380F0r.LIZIZ;
        }
        enterExitTransitionModifierNode.LLFF();
        return C387380F0r.LIZIZ;
    }

    /* renamed from: invoke-Bjo55l4$2, reason: not valid java name */
    public final long m3133invokeBjo55l4$2(EnterExitState enterExitState) {
        EnterExitTransitionModifierNode enterExitTransitionModifierNode = (EnterExitTransitionModifierNode) this.l0;
        enterExitTransitionModifierNode.r.LIZ().getClass();
        long j = C387380F0r.LIZIZ;
        enterExitTransitionModifierNode.s.LIZ().getClass();
        int i = C0F78.LIZ[enterExitState.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return j;
    }

    /* renamed from: invoke-YEO4UFw$0, reason: not valid java name */
    public final long m3134invokeYEO4UFw$0(EnterExitState enterExitState) {
        EnterExitTransitionModifierNode enterExitTransitionModifierNode = (EnterExitTransitionModifierNode) this.l0;
        long j = this.j1;
        enterExitTransitionModifierNode.getClass();
        int i = C0F78.LIZ[enterExitState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    enterExitTransitionModifierNode.s.LIZ().getClass();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                enterExitTransitionModifierNode.r.LIZ().getClass();
                return j;
            }
        }
        return j;
    }

    public static /* synthetic */ Object invoke$1(ALambdaS37S0100100_8 aLambdaS37S0100100_8, Object obj) {
        return new C0F47(aLambdaS37S0100100_8.m3134invokeYEO4UFw$0((EnterExitState) obj));
    }

    public static /* synthetic */ Object invoke$2(ALambdaS37S0100100_8 aLambdaS37S0100100_8, Object obj) {
        return new C387380F0r(aLambdaS37S0100100_8.m3132invokeBjo55l4$1((EnterExitState) obj));
    }

    public static /* synthetic */ Object invoke$3(ALambdaS37S0100100_8 aLambdaS37S0100100_8, Object obj) {
        return new C387380F0r(aLambdaS37S0100100_8.m3133invokeBjo55l4$2((EnterExitState) obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS37S0100100_8 aLambdaS37S0100100_8, Object obj) {
        C0FCX c0fcx = (C0FCX) aLambdaS37S0100100_8.l0;
        long j = aLambdaS37S0100100_8.j1;
        ((C0F45) obj).getClass();
        C0F45.LJ(c0fcx, j, 0.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS37S0100100_8 aLambdaS37S0100100_8, Object obj) {
        LazyLayoutAnimation lazyLayoutAnimation = (LazyLayoutAnimation) aLambdaS37S0100100_8.l0;
        long j = ((C387380F0r) ((Animatable) obj).LIZLLL()).LIZ;
        long j2 = aLambdaS37S0100100_8.j1;
        lazyLayoutAnimation.LJ(C371070EZy.LIZ(((int) (j >> 32)) - ((int) (j2 >> 32)), C387380F0r.LIZJ(j) - C387380F0r.LIZJ(j2)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS37S0100100_8 aLambdaS37S0100100_8, Object obj) {
        boolean z;
        UserRequestParam it = (UserRequestParam) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Ref.LongRef longRef = (Ref.LongRef) aLambdaS37S0100100_8.l0;
        if (longRef.element == 0) {
            longRef.element = System.currentTimeMillis();
        }
        if (System.currentTimeMillis() - ((Ref.LongRef) aLambdaS37S0100100_8.l0).element > aLambdaS37S0100100_8.j1) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS37S0100100_8 aLambdaS37S0100100_8, Object obj) {
        RecentDeleteAwemeList recentDeleteAwemeList = (RecentDeleteAwemeList) obj;
        ((Function2) aLambdaS37S0100100_8.l0).invoke(recentDeleteAwemeList.getAwemeList(), Integer.valueOf(recentDeleteAwemeList.getTotalCount()));
        Lazy lazy = RecentDeleteMobUtils.LIZ;
        RecentDeleteMobUtils.LJI(1, aLambdaS37S0100100_8.j1, null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS37S0100100_8 aLambdaS37S0100100_8, Object obj) {
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, C1740710vI2.LIZJ(), C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11421d), null, null, 0, false, null, false, 252, null);
        ((GroupTransferOwnerFragment) aLambdaS37S0100100_8.l0).lW(String.valueOf(aLambdaS37S0100100_8.j1), true);
        EventBusWrapper.post(new C394920FTr());
        FragmentActivity activity = ((GroupTransferOwnerFragment) aLambdaS37S0100100_8.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS37S0100100_8 aLambdaS37S0100100_8, Object obj) throws Resources.NotFoundException {
        Object rawResponse;
        String str;
        String string;
        BaseResponse baseResponse;
        ApiServerException apiServerException;
        Throwable th = (Throwable) obj;
        if ((th instanceof ApiServerException) && (apiServerException = (ApiServerException) th) != null) {
            rawResponse = apiServerException.getRawResponse();
        } else {
            rawResponse = null;
        }
        if ((rawResponse instanceof BaseResponse) && (baseResponse = (BaseResponse) rawResponse) != null) {
            str = baseResponse.status_msg;
        } else {
            str = null;
        }
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        Context contextRequireContext = ((GroupTransferOwnerFragment) aLambdaS37S0100100_8.l0).requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (str == null) {
            string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11421a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            string = str;
        }
        DuxToastV2.makeShowSystemToast$default(duxToastV2, contextRequireContext, string, null, null, 0, false, null, false, 252, null);
        ((GroupTransferOwnerFragment) aLambdaS37S0100100_8.l0).lW(String.valueOf(aLambdaS37S0100100_8.j1), false);
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("transferGroupOwner fail: ");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S0100100_8(Ref.LongRef longRef, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = longRef;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S0100100_8(GroupTransferOwnerFragment groupTransferOwnerFragment, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = groupTransferOwnerFragment;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S0100100_8(EnterExitTransitionModifierNode enterExitTransitionModifierNode, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = enterExitTransitionModifierNode;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0000: IPUT (r6 I:int), (r2 I:kotlin.jvm.internal.ALambdaS37S0100100_8) (LINE:50659328) kotlin.jvm.internal.ALambdaS37S0100100_8.$t int, block:B:2:0x0000 */
    public ALambdaS37S0100100_8(Function2 function2, Function2<? super List<? extends Aweme>, ? super Integer, Unit> function22, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = function2;
        this.j1 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S0100100_8(C0FCX c0fcx, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0fcx;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S0100100_8(LazyLayoutAnimation lazyLayoutAnimation, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = lazyLayoutAnimation;
        this.j1 = j;
    }
}
