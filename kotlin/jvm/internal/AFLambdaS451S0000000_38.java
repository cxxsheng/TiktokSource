package kotlin.jvm.internal;

import X.C10F9;
import X.C10GD;
import X.C10KC;
import X.C192418109l;
import X.C19269610Kd;
import X.C19358110hc;
import X.C415500GAv;
import X.InterfaceC192417109k;
import android.app.Dialog;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.favorites.event.FavoriteFolderRefreshEvent;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.storage.entity.LocalBasicUser;
import com.ss.android.ugc.aweme.friends.viewmodel.Tuple6;
import com.ss.android.ugc.aweme.profile.subtab.SubTabItemDataWrapper;
import com.ss.android.ugc.aweme.profile.videocover.RecommendItemList;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public class AFLambdaS451S0000000_38 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(14);
    public final int $t;

    public static AFLambdaS451S0000000_38 get$arr$(int i) {
        AFLambdaS451S0000000_38 aFLambdaS451S0000000_38 = (AFLambdaS451S0000000_38) arr$.get(i);
        if (aFLambdaS451S0000000_38 != null) {
            return aFLambdaS451S0000000_38;
        }
        arr$.compareAndSet(i, null, new AFLambdaS451S0000000_38(i));
        return (AFLambdaS451S0000000_38) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS451S0000000_38(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS451S0000000_38 aFLambdaS451S0000000_38, Object obj, Object obj2) {
        return Boolean.valueOf(Intrinsics.areEqual(obj, obj2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS451S0000000_38 aFLambdaS451S0000000_38, Object obj, Object obj2) {
        return Boolean.valueOf(Intrinsics.areEqual(obj, obj2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS451S0000000_38 aFLambdaS451S0000000_38, Object obj, Object obj2) {
        return Boolean.valueOf(Intrinsics.areEqual(obj, obj2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS451S0000000_38 aFLambdaS451S0000000_38, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((TabLayout.Tab) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((SubTabItemDataWrapper) obj2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS451S0000000_38 aFLambdaS451S0000000_38, Object obj, Object obj2) {
        boolean z;
        FeedItemList res = (FeedItemList) obj2;
        Intrinsics.checkNotNullParameter((C415500GAv) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.getStatusCode() == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS451S0000000_38 aFLambdaS451S0000000_38, Object obj, Object obj2) {
        RecommendItemList t1 = (RecommendItemList) obj;
        FeedItemList t2 = (FeedItemList) obj2;
        Intrinsics.checkNotNullParameter(t1, "t1");
        Intrinsics.checkNotNullParameter(t2, "t2");
        return new C10KC(t1, t2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS451S0000000_38 aFLambdaS451S0000000_38, Object obj, Object obj2) {
        C19358110hc data = (C19358110hc) obj;
        Function1 processor = (Function1) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(processor, "processor");
        processor.invoke(data);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS451S0000000_38 aFLambdaS451S0000000_38, Object obj, Object obj2) {
        View loading = (View) obj;
        C10F9 it = (C10F9) obj2;
        Intrinsics.checkNotNullParameter(loading, "$this$loading");
        Intrinsics.checkNotNullParameter(it, "it");
        ((DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(loading, R.id.b2__res_0x7f0a1186)).startAnimate();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS451S0000000_38 aFLambdaS451S0000000_38, Object obj, Object obj2) {
        Tuple6 o1 = (Tuple6) obj;
        Tuple6 o2 = (Tuple6) obj2;
        Intrinsics.checkNotNullParameter(o1, "o1");
        Intrinsics.checkNotNullParameter(o2, "o2");
        return Boolean.valueOf(Intrinsics.areEqual(o1, o2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS451S0000000_38 aFLambdaS451S0000000_38, Object obj, Object obj2) {
        int iCompare;
        LocalBasicUser localBasicUser = (LocalBasicUser) obj;
        LocalBasicUser localBasicUser2 = (LocalBasicUser) obj2;
        if (localBasicUser == null) {
            if (localBasicUser2 == null) {
                iCompare = 0;
            } else {
                iCompare = -1;
            }
        } else if (localBasicUser2 == null) {
            iCompare = 1;
        } else {
            iCompare = Integer.compare(localBasicUser2.getSearchType(), localBasicUser.getSearchType());
        }
        return Integer.valueOf(iCompare);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS451S0000000_38 aFLambdaS451S0000000_38, Object obj, Object obj2) {
        View view = (View) obj;
        SubTabItemDataWrapper subTabItemDataWrapper = (SubTabItemDataWrapper) obj2;
        if (view != null && subTabItemDataWrapper != null) {
            if (C19269610Kd.LIZIZ(subTabItemDataWrapper.LIZ().LIZ)) {
                view.setVisibility(0);
            } else {
                view.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS451S0000000_38 aFLambdaS451S0000000_38, Object obj, Object obj2) {
        Dialog dialog = (Dialog) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (dialog != null) {
            try {
                dialog.dismiss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.fol29.ste.StepMaintainFavorites$createDialog$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logExcludePoorDevice("FStepMaintainF", "dismiss failure: " + e);
            }
        }
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    if (iIntValue != 3) {
                        if (iIntValue == 4) {
                            Function0<Unit> function0 = C10GD.LJII;
                            if (function0 != null) {
                                function0.invoke();
                            }
                            C10GD.LJII = null;
                        }
                    } else {
                        C10GD.LJFF.LIZIZ.LJ();
                    }
                } else {
                    EventBusWrapper.post(new FavoriteFolderRefreshEvent());
                    C10GD.LJFF.getClass();
                    C10GD.LJI.LJ();
                }
            } else {
                C10GD.LJFF.LIZJ.LJ();
            }
        } else {
            C10GD.LJFF.LIZLLL.LJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS451S0000000_38 aFLambdaS451S0000000_38, Object obj, Object obj2) {
        int iRoundToInt;
        Context context = (Context) obj;
        BreakPointUpdate breakPointUpdate = (BreakPointUpdate) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
        BreakPointClass horizontalBreakPoint = breakPointUpdate.getHorizontalBreakPoint();
        InterfaceC192417109k.LIZ.getClass();
        if (!Intrinsics.areEqual(horizontalBreakPoint, C192418109l.LIZIZ) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LIZJ) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LJ)) {
            if (!Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LJFF) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LJI)) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 556, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 460, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, breakPointUpdate.getPageSize().getWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return Integer.valueOf(iRoundToInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS451S0000000_38 aFLambdaS451S0000000_38, Object obj, Object obj2) {
        int iRoundToInt;
        Context context = (Context) obj;
        BreakPointUpdate breakPointUpdate = (BreakPointUpdate) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
        BreakPointClass horizontalBreakPoint = breakPointUpdate.getHorizontalBreakPoint();
        InterfaceC192417109k.LIZ.getClass();
        if (!Intrinsics.areEqual(horizontalBreakPoint, C192418109l.LIZIZ) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LIZJ) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LJ)) {
            if (!Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LJFF) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LJI)) {
                if (!Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LJII) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LJIIIIZZ)) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 662, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 556, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 460, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, breakPointUpdate.getPageSize().getWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return Integer.valueOf(iRoundToInt);
    }
}
