package kotlin.jvm.internal;

import X.C2397761Imx;
import X.C407650Frs;
import X.C411420Fxx;
import X.C411480Fy3;
import X.C415090G9g;
import X.InterfaceC411460Fy1;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.event.WeakPostRefreshType;
import com.ss.android.ugc.aweme.profile.interfaces.WeakItemDataType;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetWithReqParam;
import com.ss.android.ugc.aweme.profile.tab.api.data.WeakPostAwemeList;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ALambdaS11S1001000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS11S1001000_9 aLambdaS11S1001000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("pic_position", aLambdaS11S1001000_9.i1);
        creativeMobEvent.appendParam("icon_type", aLambdaS11S1001000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S1001000_9 aLambdaS11S1001000_9, Object obj) {
        String str;
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null && baseResponse.status_code == 0) {
            InterfaceC411460Fy1 settingChecker = C2397761Imx.LIZIZ.setSettingChecker();
            String str2 = aLambdaS11S1001000_9.s0;
            String strValueOf = String.valueOf(aLambdaS11S1001000_9.i1);
            BaseResponse.ServerTimeExtra serverTimeExtra = baseResponse.extra;
            if (serverTimeExtra != null) {
                str = serverTimeExtra.logid;
            } else {
                str = null;
            }
            settingChecker.LIZ(new C411480Fy3(str2, strValueOf, str));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S1001000_9 aLambdaS11S1001000_9, Object obj) {
        PandaNetWithReqParam weakPost = (PandaNetWithReqParam) obj;
        Intrinsics.checkNotNullParameter(weakPost, "$this$weakPost");
        final String str = aLambdaS11S1001000_9.s0;
        final int i = aLambdaS11S1001000_9.i1;
        weakPost.LIZJ = new Function2<C411420Fxx, WeakPostAwemeList, Unit>() { // from class: com.ss.android.ugc.aweme.profile.tab.util.ProfileWeakPostManager$weakPost$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(C411420Fxx c411420Fxx, WeakPostAwemeList weakPostAwemeList) {
                List<Aweme> awemeList;
                Object next;
                WeakPostAwemeList weakPostAwemeList2 = weakPostAwemeList;
                Intrinsics.checkNotNullParameter(c411420Fxx, "<unused var>");
                if (weakPostAwemeList2 != null && (awemeList = weakPostAwemeList2.getAwemeList()) != null) {
                    String str2 = str;
                    Iterator<T> it = awemeList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((Aweme) next).getAid(), str2)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    Aweme aweme = (Aweme) next;
                    if (aweme != null) {
                        int i2 = i;
                        if (ProfileWeakPostManager.LIZ.LIZ(i2, WeakItemDataType.ALL)) {
                            String aid = aweme.getAid();
                            if (!aweme.isSelfSee() && !aweme.isProhibited()) {
                                AwemeService.LJIJI().LJIILJJIL(aweme, aid);
                            } else {
                                AwemeService.LJIJI().LJFF(aid, aweme);
                            }
                        }
                        EventBusWrapper.post(new C415090G9g(CollectionsKt__CollectionsJVMKt.listOf(new C407650Frs(aweme, i2)), WeakPostRefreshType.JSB_REFRESH));
                    }
                }
                return Unit.INSTANCE;
            }
        };
        weakPost.LJ = AFLambdaS422S0000000_9.get$arr$(37);
        weakPost.LIZ(AFLambdaS422S0000000_9.get$arr$(38));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS11S1001000_9 aLambdaS11S1001000_9, Object obj) {
        String str;
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null && baseResponse.status_code == 0) {
            InterfaceC411460Fy1 settingChecker = C2397761Imx.LIZIZ.setSettingChecker();
            String str2 = aLambdaS11S1001000_9.s0;
            String strValueOf = String.valueOf(aLambdaS11S1001000_9.i1);
            BaseResponse.ServerTimeExtra serverTimeExtra = baseResponse.extra;
            if (serverTimeExtra != null) {
                str = serverTimeExtra.logid;
            } else {
                str = null;
            }
            settingChecker.LIZ(new C411480Fy3(str2, strValueOf, str));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS11S1001000_9 aLambdaS11S1001000_9, Object obj) {
        String str;
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null && baseResponse.status_code == 0) {
            InterfaceC411460Fy1 settingChecker = C2397761Imx.LIZIZ.setSettingChecker();
            String str2 = aLambdaS11S1001000_9.s0;
            String strValueOf = String.valueOf(aLambdaS11S1001000_9.i1);
            BaseResponse.ServerTimeExtra serverTimeExtra = baseResponse.extra;
            if (serverTimeExtra != null) {
                str = serverTimeExtra.logid;
            } else {
                str = null;
            }
            settingChecker.LIZ(new C411480Fy3(str2, strValueOf, str));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS11S1001000_9 aLambdaS11S1001000_9, Object obj) {
        String str;
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null && baseResponse.status_code == 0) {
            InterfaceC411460Fy1 settingChecker = C2397761Imx.LIZIZ.setSettingChecker();
            String str2 = aLambdaS11S1001000_9.s0;
            String strValueOf = String.valueOf(aLambdaS11S1001000_9.i1);
            BaseResponse.ServerTimeExtra serverTimeExtra = baseResponse.extra;
            if (serverTimeExtra != null) {
                str = serverTimeExtra.logid;
            } else {
                str = null;
            }
            settingChecker.LIZ(new C411480Fy3(str2, strValueOf, str));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS11S1001000_9 aLambdaS11S1001000_9, Object obj) {
        String str;
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null && baseResponse.status_code == 0) {
            InterfaceC411460Fy1 settingChecker = C2397761Imx.LIZIZ.setSettingChecker();
            String str2 = aLambdaS11S1001000_9.s0;
            String strValueOf = String.valueOf(aLambdaS11S1001000_9.i1);
            BaseResponse.ServerTimeExtra serverTimeExtra = baseResponse.extra;
            if (serverTimeExtra != null) {
                str = serverTimeExtra.logid;
            } else {
                str = null;
            }
            settingChecker.LIZ(new C411480Fy3(str2, strValueOf, str));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S1001000_9(int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S1001000_9(String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.i1 = i;
    }
}
