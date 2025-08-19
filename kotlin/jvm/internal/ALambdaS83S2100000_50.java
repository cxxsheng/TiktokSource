package kotlin.jvm.internal;

import X.C09HY;
import X.C1522770pcW;
import X.C1FDX;
import X.C1FDZ;
import X.C1FE2;
import X.C1FR7;
import X.C2303321Ez1;
import X.C2307341FDd;
import X.C2307561FDz;
import X.C699690RPw;
import Y.ARunnableS43S0400000_50;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.android.btm.api.model.EventModelV3;
import com.bytedance.android.ug.legacy.bargain.BargainCountdownTaskManager;
import com.bytedance.android.ug.legacy.bargain.BargainNetworkHelper;
import com.bytedance.ies.effecteditor.swig.UIAnnotationErrorCode;
import com.bytedance.ies.effecteditor.swig.UIAnnotationUIType;
import com.bytedance.ies.effecteditor.swig.UIAnnotationUpdateType;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.PageState;
import com.ss.android.ugc.aweme.lvideo.theater.homepage.LVTheaterEntranceFragment;
import com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils;
import com.ss.android.ugc.aweme.sticker.types.DiyPropParser;
import com.ss.android.ugc.aweme.sticker.types.DiyPropUploadVideoHandler;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class ALambdaS83S2100000_50 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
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
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS83S2100000_50 aLambdaS83S2100000_50) {
        BargainCountdownTaskManager bargainCountdownTaskManager = BargainCountdownTaskManager.LIZ;
        BargainCountdownTaskManager.LJI();
        String str = BargainNetworkHelper.LIZ;
        String str2 = aLambdaS83S2100000_50.s1;
        final C1522770pcW c1522770pcW = (C1522770pcW) aLambdaS83S2100000_50.l2;
        final String str3 = aLambdaS83S2100000_50.s0;
        BargainNetworkHelper.LIZLLL(c1522770pcW, str2, new Function2<Boolean, String, Unit>() { // from class: com.bytedance.android.ug.legacy.bargain.BargainCountdownTaskManager$countDown$1$onFinish$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str4) {
                if (!bool.booleanValue()) {
                    ALog.e("bargain_count_down", "onFinish: upload network error.");
                } else {
                    BargainCountdownTaskManager bargainCountdownTaskManager2 = BargainCountdownTaskManager.LIZ;
                    BargainCountdownTaskManager.LJII(str3);
                    BargainCountdownTaskManager.LJFF(c1522770pcW);
                    Iterator<C1FR7> it = BargainCountdownTaskManager.LIZIZ.iterator();
                    while (it.hasNext()) {
                        it.next().LIZIZ(AFLambdaS348S0000000_50.get$arr$(245));
                    }
                }
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS83S2100000_50 aLambdaS83S2100000_50) {
        EventModelV3 eventModelV3 = new EventModelV3(aLambdaS83S2100000_50.s1, (JSONObject) aLambdaS83S2100000_50.l2);
        ExtKt.LIZJ("AlogEmitter", new ALambdaS881S0100000_50(aLambdaS83S2100000_50, 16));
        C2303321Ez1.LJFF.LIZ().onEventV3(eventModelV3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS83S2100000_50 aLambdaS83S2100000_50) {
        PageState value;
        String str = aLambdaS83S2100000_50.s0;
        if (str != null && (value = ((C09HY) ((LVTheaterEntranceFragment) aLambdaS83S2100000_50.l2).o.getValue()).h.getValue()) != null) {
            TrackUtils.LJII(str, value);
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            bottomTabAbility.p40(aLambdaS83S2100000_50.s1, false);
        }
        ((LVTheaterEntranceFragment) aLambdaS83S2100000_50.l2).r.LIZ(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS83S2100000_50 aLambdaS83S2100000_50) {
        PageState value;
        String str = aLambdaS83S2100000_50.s0;
        if (str != null && (value = ((C09HY) ((LVTheaterEntranceFragment) aLambdaS83S2100000_50.l2).n.getValue()).h.getValue()) != null) {
            TrackUtils.LJII(str, value);
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            bottomTabAbility.p40(aLambdaS83S2100000_50.s1, false);
        }
        ((LVTheaterEntranceFragment) aLambdaS83S2100000_50.l2).r.LIZ(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS83S2100000_50 aLambdaS83S2100000_50) {
        String unzipPath;
        C1FDX c1fdx;
        C1FDZ<?, ?>[] c1fdzArrLIZJ;
        Effect effect = ((DiyPropUploadVideoHandler) aLambdaS83S2100000_50.l2).w;
        C1FDZ c1fdz = null;
        if (effect != null) {
            unzipPath = effect.getUnzipPath();
        } else {
            unzipPath = null;
        }
        Object array = ArraysKt___ArraysKt.filterNotNull(new String[]{aLambdaS83S2100000_50.s1, aLambdaS83S2100000_50.s0}).toArray(new String[0]);
        final ALambdaS881S0100000_50 aLambdaS881S0100000_50 = new ALambdaS881S0100000_50((DiyPropUploadVideoHandler) aLambdaS83S2100000_50.l2, 306);
        C699690RPw updateType = C699690RPw.LIZIZ;
        Intrinsics.checkNotNullParameter(updateType, "updateType");
        C2307341FDd c2307341FDdLJIIIZ = DiyPropParser.LJIIIZ(unzipPath);
        if (c2307341FDdLJIIIZ != null && (c1fdzArrLIZJ = c2307341FDdLJIIIZ.LIZJ(UIAnnotationUIType.UIAnnotationUIType_Asset)) != null) {
            c1fdz = (C1FDZ) ArraysKt___ArraysKt.firstOrNull(c1fdzArrLIZJ);
        }
        if ((c1fdz instanceof C1FDX) && (c1fdx = (C1FDX) c1fdz) != null && c1fdx.LIZ != 0) {
            if (array == null) {
                array = new String[0];
            }
            UIAnnotationUpdateType uIAnnotationUpdateType = updateType.LIZ;
            C1FE2 c1fe2 = new C1FE2() { // from class: X.1FDC
                @Override // X.C1FE7
                public final void onSuccess() {
                    Function0<Unit> function0 = aLambdaS881S0100000_50;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }

                @Override // X.C1FE1
                public final void LIZ(UIAnnotationErrorCode uIAnnotationErrorCode) {
                    Function0<Unit> function0 = aLambdaS881S0100000_50;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            };
            C2307561FDz.LIZ();
            ThreadPoolHelper.getDefaultExecutor().execute(new ARunnableS43S0400000_50(c1fdx, array, uIAnnotationUpdateType, c1fe2, 0));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS83S2100000_50(String str, JSONObject jSONObject, String str2, int i) {
        super(0);
        this.$t = i;
        this.s1 = str;
        this.l2 = jSONObject;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS83S2100000_50(DiyPropUploadVideoHandler diyPropUploadVideoHandler, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = diyPropUploadVideoHandler;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS83S2100000_50(String str, C1522770pcW c1522770pcW, String str2, int i) {
        super(0);
        this.$t = i;
        this.s1 = str;
        this.l2 = c1522770pcW;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS83S2100000_50(String str, String str2, LVTheaterEntranceFragment lVTheaterEntranceFragment, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = lVTheaterEntranceFragment;
    }
}
