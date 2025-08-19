package com.ss.android.ugc.aweme.favorites.folder.step;

import X.C10GE;
import X.C10GH;
import X.C10GO;
import X.C19252910Ds;
import X.C19253310Dw;
import X.InterfaceC1381950lxO;
import Y.AConsumerS125S0100000_38;
import android.app.Activity;
import android.view.View;
import android.widget.PopupWindow;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.experiment.CollectLongPressExp;
import com.ss.android.ugc.aweme.favorites.folder.misc.FavoritesApiWrapper;
import com.ss.android.ugc.aweme.favorites.folder.step.StepQuickChooseCollectByLongPress;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.feed.utils.LongTouchListener;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.profile.model.PanelParam;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.AFLambdaS492S0000000_38;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes33.dex */
public final class StepQuickChooseCollectByLongPress extends C10GH {
    public static WeakReference<View> LJI;
    public static View.OnTouchListener LJII;
    public static boolean LJIIIIZZ;
    public static C10GO LJIIIZ;
    public static final StepQuickChooseCollectByLongPress LJFF = new StepQuickChooseCollectByLongPress();
    public static final Function3<PopupWindow, Integer, FavoritesFolderInfo, Unit> LJIIJ = AFLambdaS492S0000000_38.get$arr$(3);

    @Override // X.C10GH
    public final void LJ() {
        C10GE c10ge = C19253310Dw.LIZ;
        if (C19253310Dw.LIZJ == null) {
            CrashlyticsWrapper.log("QuickPopupWindow", "#invoke, folders is empty, request folders...");
            FavoritesApiWrapper.LIZIZ(0, 4).subscribe(new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(179), 47), new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(180), 47));
        } else {
            LJIIIIZZ();
        }
    }

    public static void LJIIIIZZ() {
        List<? extends Aweme> list;
        Lifecycle lifecycle;
        LongTouchListener longTouchListener;
        Activity activityLIZ = C10GH.LIZ();
        if (activityLIZ != null && !LJIIIIZZ && (list = C19252910Ds.LIZ().LJ) != null && !list.isEmpty()) {
            Aweme aweme = C19252910Ds.LIZ().LJ.get(0);
            WeakReference<View> weakReference = LJI;
            View view = null;
            if (weakReference != null) {
                view = weakReference.get();
            }
            PanelParam panelParam = new PanelParam(activityLIZ, aweme, view, LJIIJ);
            C10GE c10ge = C19253310Dw.LIZ;
            List<FavoritesFolderInfo> arrayList = C19253310Dw.LIZJ;
            if (!TypeIntrinsics.isMutableList(arrayList) || arrayList == null) {
                arrayList = new ArrayList<>();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#showPopupWindow, original folders size = ");
            sb.append(arrayList.size());
            CrashlyticsWrapper.log("QuickPopupWindow", StringBuilderCache.release(sb));
            if (CollectLongPressExp.LIZLLL) {
                C10GO quickCollectPopupWindowHorizontal = ProfileServiceImpl.LIZ().getQuickCollectPopupWindowHorizontal(panelParam);
                View.OnTouchListener onTouchListener = LJII;
                if ((onTouchListener instanceof LongTouchListener) && (quickCollectPopupWindowHorizontal instanceof InterfaceC1381950lxO) && (longTouchListener = (LongTouchListener) onTouchListener) != null) {
                    longTouchListener.n = (InterfaceC1381950lxO) quickCollectPopupWindowHorizontal;
                }
                LJIIIZ = quickCollectPopupWindowHorizontal;
                quickCollectPopupWindowHorizontal.LLJJJJ(arrayList);
            } else if (CollectLongPressExp.LIZJ) {
                C10GO quickCollectPopupWindowVertical = ProfileServiceImpl.LIZ().getQuickCollectPopupWindowVertical(panelParam);
                LJIIIZ = quickCollectPopupWindowVertical;
                quickCollectPopupWindowVertical.LLJJJJ(arrayList);
            }
            LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(activityLIZ);
            if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.10GN
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        StepQuickChooseCollectByLongPress stepQuickChooseCollectByLongPress = StepQuickChooseCollectByLongPress.LJFF;
                        stepQuickChooseCollectByLongPress.getClass();
                        C10GO c10go = StepQuickChooseCollectByLongPress.LJIIIZ;
                        if (c10go != null) {
                            c10go.dismiss();
                        }
                        stepQuickChooseCollectByLongPress.getClass();
                        StepQuickChooseCollectByLongPress.LJIIIZ = null;
                    }
                });
            }
        }
    }
}
