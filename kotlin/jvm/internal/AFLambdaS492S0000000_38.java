package kotlin.jvm.internal;

import X.C10GD;
import X.C10GE;
import X.C10H8;
import X.C19252910Ds;
import X.C19253310Dw;
import X.C19270310Kk;
import Y.AConsumerS125S0100000_38;
import android.app.Dialog;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.favorites.folder.FavoritesExternalKt;
import com.ss.android.ugc.aweme.favorites.folder.misc.FavoritesApiWrapper;
import com.ss.android.ugc.aweme.favorites.folder.step.StepAfterAddVideoToFolder;
import com.ss.android.ugc.aweme.favorites.folder.step.StepChooseFavorites;
import com.ss.android.ugc.aweme.favorites.folder.step.StepChooseVideos2Favorites;
import com.ss.android.ugc.aweme.favorites.folder.step.StepQuickChooseCollectByLongPress;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* loaded from: classes33.dex */
public class AFLambdaS492S0000000_38 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(4);
    public final int $t;

    public static AFLambdaS492S0000000_38 get$arr$(int i) {
        AFLambdaS492S0000000_38 aFLambdaS492S0000000_38 = (AFLambdaS492S0000000_38) arr$.get(i);
        if (aFLambdaS492S0000000_38 != null) {
            return aFLambdaS492S0000000_38;
        }
        arr$.compareAndSet(i, null, new AFLambdaS492S0000000_38(i));
        return (AFLambdaS492S0000000_38) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS492S0000000_38(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS492S0000000_38 aFLambdaS492S0000000_38, Object obj, Object obj2, Object obj3) {
        Dialog dialog = (Dialog) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (dialog != null) {
            dialog.dismiss();
        }
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue == 2) {
                    StepChooseVideos2Favorites.LJFF.LIZLLL.LJ();
                }
            } else {
                StepChooseVideos2Favorites.LJFF.LIZIZ.LJ();
            }
        } else {
            StepChooseVideos2Favorites.LJFF.LIZ.LJ();
            FavoritesExternalKt.LIZ(StepAfterAddVideoToFolder.LJFF, AFLambdaS323S0000000_25.get$arr$(252), null, null, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS492S0000000_38 aFLambdaS492S0000000_38, Object obj, Object obj2, Object obj3) {
        Dialog dialog = (Dialog) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (dialog != null) {
            try {
                dialog.dismiss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.fol29.ste.StepChooseFavorites$createDialog$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logExcludePoorDevice("FStepChooseFavorites", "createDialog dismiss failure: " + e);
            }
        }
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue != 3) {
                    if (iIntValue != 4) {
                        if (iIntValue == 5) {
                            Function0<Unit> function0 = StepChooseFavorites.LJIIIZ;
                            if (function0 != null) {
                                function0.invoke();
                            }
                            StepChooseFavorites.LJIIIZ = null;
                        }
                    } else {
                        StepChooseFavorites.LJFF.LIZIZ.LJ();
                    }
                } else {
                    StepChooseFavorites.LJFF.getClass();
                    StepChooseFavorites.LJII.LJ();
                }
            } else {
                StepChooseFavorites.LJFF.getClass();
                StepChooseFavorites.LJI.LJ();
            }
        } else {
            StepChooseFavorites.LJFF.getClass();
            StepChooseFavorites.LJIIIIZZ.LJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS492S0000000_38 aFLambdaS492S0000000_38, Object obj, Object obj2, Object obj3) {
        Dialog dialog = (Dialog) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (dialog != null) {
            try {
                dialog.dismiss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.fol29.ste.StepChooseFavorites$createDialogV2$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logExcludePoorDevice("FStepChooseFavorites", "createDialogV2 dismiss failure: " + e);
            }
        }
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue != 3) {
                    if (iIntValue != 4) {
                        if (iIntValue == 5) {
                            Function0<Unit> function0 = StepChooseFavorites.LJIIIZ;
                            if (function0 != null) {
                                function0.invoke();
                            }
                            StepChooseFavorites.LJIIIZ = null;
                        }
                    } else {
                        StepChooseFavorites.LJFF.LIZIZ.LJ();
                    }
                } else {
                    StepChooseFavorites.LJFF.getClass();
                    StepChooseFavorites.LJII.LJ();
                }
            } else {
                StepChooseFavorites.LJFF.getClass();
                StepChooseFavorites.LJI.LJ();
            }
        } else {
            StepChooseFavorites.LJFF.getClass();
            StepChooseFavorites.LJIIIIZZ.LJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS492S0000000_38 aFLambdaS492S0000000_38, Object obj, Object obj2, Object obj3) {
        String str;
        PopupWindow popupWindow = (PopupWindow) obj;
        int iIntValue = ((Number) obj2).intValue();
        FavoritesFolderInfo favoritesFolderInfo = (FavoritesFolderInfo) obj3;
        int size = 0;
        if (popupWindow != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.fol29.ste.StepQuickChooseCollectByLongPress$callBack$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                C19270310Kk.LIZIZ.LJIIJ("QuickPopupWindow, #CallBackByDismiss, dismiss error");
            }
        }
        StepQuickChooseCollectByLongPress.LJFF.getClass();
        StepQuickChooseCollectByLongPress.LJIIIIZZ = false;
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                switch (iIntValue) {
                    case 10:
                        if (favoritesFolderInfo != null) {
                            StepQuickChooseCollectByLongPress.LJFF.getClass();
                            FavoritesApiWrapper.LJI(false, favoritesFolderInfo).subscribe(new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(177), 47), new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(178), 47));
                        }
                        String str2 = C19252910Ds.LIZ().LJIJI;
                        if (favoritesFolderInfo != null && favoritesFolderInfo.isFake()) {
                            str = "click_default_folder";
                        } else {
                            str = "click_folder";
                        }
                        C10H8.LJI(favoritesFolderInfo, 0, str2, str);
                        break;
                    case 11:
                        C10H8.LJI(null, null, C19252910Ds.LIZ().LJIJI, "click_more");
                        C10GE c10geLIZ = C19252910Ds.LIZ();
                        c10geLIZ.getClass();
                        c10geLIZ.LJIJI = "more_folder";
                        StepChooseFavorites stepChooseFavorites = StepChooseFavorites.LJFF;
                        FavoritesExternalKt.LIZ(stepChooseFavorites, null, null, AFLambdaS336S0000000_38.get$arr$(255), AFLambdaS336S0000000_38.get$arr$(256));
                        stepChooseFavorites.LJ();
                        break;
                    case 12:
                        C10GD c10gd = C10GD.LJFF;
                        FavoritesExternalKt.LIZ(c10gd, AFLambdaS336S0000000_38.get$arr$(251), null, null, AFLambdaS336S0000000_38.get$arr$(252));
                        c10gd.LJ();
                        C10H8.LJI(null, null, C19252910Ds.LIZ().LJIJI, "click_new_folder");
                        C10H8.LIZIZ();
                        break;
                }
            } else {
                StepQuickChooseCollectByLongPress.LJFF.getClass();
                StepQuickChooseCollectByLongPress.LJIIIIZZ = true;
                C10GE c10ge = C19253310Dw.LIZ;
                List<FavoritesFolderInfo> list = C19253310Dw.LIZIZ;
                if (list != null) {
                    size = list.size();
                }
                C10H8.LJII(size, 1);
            }
        } else {
            C10H8.LJI(null, null, C19252910Ds.LIZ().LJIJI, "click_blank");
            StepQuickChooseCollectByLongPress.LJFF.LIZLLL.LJ();
        }
        return Unit.INSTANCE;
    }
}
