package com.bytedance.android.shopping.feed.model.feedbackboard;

import X.C0DDY;
import X.C0DDZ;
import X.C0DUJ;
import X.C339690DDg;
import X.C339700DDh;
import X.C339710DDi;
import Y.AConsumerS95S0100000_7;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.feed.repository.api.FeedbackPanelApi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public final class FeedbackBoardDataUtils {
    public static C0DDY LIZ;
    public static boolean LIZIZ;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(383));

    /* JADX WARN: Multi-variable type inference failed */
    public static C0DDY LIZ() {
        Object obj;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (LIZ != null) {
            try {
                C0DDY c0ddy = (C0DDY) GsonUtil.fromJson(GsonUtil.toJson(LIZ), C0DDY.class);
                Result.m1866constructorimpl(c0ddy);
                obj = c0ddy;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.f.mo.fee223.fee224", "gfeeboares11", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
            T t2 = obj;
            if (zM1872isFailureimpl) {
                t2 = 0;
            }
            objectRef.element = t2;
        }
        return (C0DDY) objectRef.element;
    }

    public static List LIZIZ(C0DDY panelData) {
        List<C339700DDh> listLIZIZ;
        Intrinsics.checkNotNullParameter(panelData, "panelData");
        ArrayList arrayList = new ArrayList();
        C0DDZ c0ddzLIZ = panelData.LIZ();
        if (c0ddzLIZ != null && (listLIZIZ = c0ddzLIZ.LIZIZ()) != null) {
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                List<C339690DDg> listLIZIZ2 = ((C339700DDh) it.next()).LIZIZ();
                ArrayList arrayList2 = new ArrayList();
                if (listLIZIZ2 != null) {
                    for (C339690DDg c339690DDg : listLIZIZ2) {
                        String strLIZ = c339690DDg.LIZ();
                        String str = "";
                        if (strLIZ == null) {
                            strLIZ = "";
                        }
                        ECUrlModel eCUrlModelLIZJ = c339690DDg.LIZJ();
                        String strLIZIZ = c339690DDg.LIZIZ();
                        if (strLIZIZ != null) {
                            str = strLIZIZ;
                        }
                        arrayList2.add(new C0DUJ(strLIZ, eCUrlModelLIZJ, str));
                    }
                }
                arrayList.add(new C339710DDi(arrayList2));
            }
        }
        return arrayList;
    }

    public static void LJFF(String viewChineseName) {
        Observable<C0DDY> feedbackBoard;
        Observable<C0DDY> observableSubscribeOn;
        Observable<C0DDY> observableObserveOn;
        Intrinsics.checkNotNullParameter(viewChineseName, "viewChineseName");
        if (LIZIZ) {
            return;
        }
        LIZIZ = true;
        FeedbackPanelApi feedbackPanelApi = (FeedbackPanelApi) LIZJ.getValue();
        if (feedbackPanelApi != null && (feedbackBoard = feedbackPanelApi.getFeedbackBoard(viewChineseName)) != null && (observableSubscribeOn = feedbackBoard.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(194), 64), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(195), 64));
        }
    }

    public static C339690DDg LIZJ(String uniqueKey, C0DDY panelData) {
        List<C339700DDh> listLIZIZ;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(panelData, "panelData");
        C0DDZ c0ddzLIZ = panelData.LIZ();
        if (c0ddzLIZ != null && (listLIZIZ = c0ddzLIZ.LIZIZ()) != null) {
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                List<C339690DDg> listLIZIZ2 = ((C339700DDh) it.next()).LIZIZ();
                if (listLIZIZ2 != null) {
                    for (C339690DDg c339690DDg : listLIZIZ2) {
                        if (Intrinsics.areEqual(c339690DDg.LIZ(), uniqueKey)) {
                            return c339690DDg;
                        }
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static String LIZLLL(String uniqueKey, C0DDY panelData) {
        List<C339700DDh> listLIZIZ;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(panelData, "panelData");
        C0DDZ c0ddzLIZ = panelData.LIZ();
        if (c0ddzLIZ != null && (listLIZIZ = c0ddzLIZ.LIZIZ()) != null) {
            for (C339700DDh c339700DDh : listLIZIZ) {
                List<C339690DDg> listLIZIZ2 = c339700DDh.LIZIZ();
                if (listLIZIZ2 != null) {
                    Iterator<T> it = listLIZIZ2.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((C339690DDg) it.next()).LIZ(), uniqueKey)) {
                            return c339700DDh.LIZ();
                        }
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static void LJ(C339690DDg c339690DDg, String pid) {
        FeedbackPanelApi feedbackPanelApi;
        Observable<Unit> observableSubscribeOn;
        Observable<Unit> observableObserveOn;
        Intrinsics.checkNotNullParameter(pid, "pid");
        if (c339690DDg != null && (feedbackPanelApi = (FeedbackPanelApi) LIZJ.getValue()) != null) {
            String strLJFF = c339690DDg.LJFF();
            String str = "";
            if (strLJFF == null) {
                strLJFF = "";
            }
            String strLJ = c339690DDg.LJ();
            if (strLJ != null) {
                str = strLJ;
            }
            Observable<Unit> observablePostGovernanceFeedback = feedbackPanelApi.postGovernanceFeedback(strLJFF, str, pid, "短视频商品内流");
            if (observablePostGovernanceFeedback != null && (observableSubscribeOn = observablePostGovernanceFeedback.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                observableObserveOn.subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(192), 64), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(193), 64));
            }
        }
    }
}
