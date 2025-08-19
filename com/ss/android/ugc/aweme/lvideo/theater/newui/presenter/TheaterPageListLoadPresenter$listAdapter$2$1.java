package com.ss.android.ugc.aweme.lvideo.theater.newui.presenter;

import X.C09KP;
import X.C13S7;
import X.C2227308hI;
import X.C2383509Fm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.ab.TheaterRecommendLayoutStyleExperiment;
import com.ss.android.ugc.aweme.lvideo.theater.TheaterPageVM;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public /* synthetic */ class TheaterPageListLoadPresenter$listAdapter$2$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public TheaterPageListLoadPresenter$listAdapter$2$1(Object obj) {
        super(1, obj, TheaterPageListLoadPresenter.class, "onCardFocused", "onCardFocused(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        long jLongValue;
        int iIntValue;
        UrlModel urlModelLIZ;
        String aid;
        Intrinsics.checkNotNullParameter(p0, "p0");
        TheaterPageListLoadPresenter theaterPageListLoadPresenter = (TheaterPageListLoadPresenter) this.receiver;
        TheaterPageVM theaterPageVM = (TheaterPageVM) theaterPageListLoadPresenter.e.getValue();
        Collection collection = theaterPageListLoadPresenter.LLJL().mItems;
        Intrinsics.checkNotNullExpressionValue(collection, "getData(...)");
        theaterPageVM.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (obj instanceof C2383509Fm) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        int iIntValue2 = 0;
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                Aweme aweme = ((C2383509Fm) it.next()).b;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid, p0)) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        int i2 = i + 1;
        try {
            Integer coverPreloadCount = C09KP.LIZ().getCoverPreloadCount();
            if (coverPreloadCount == null || coverPreloadCount.intValue() != 0) {
                Integer coverPreloadCount2 = C09KP.LIZ().getCoverPreloadCount();
                if (coverPreloadCount2 != null) {
                    iIntValue = coverPreloadCount2.intValue();
                } else {
                    iIntValue = 0;
                }
                int size = iIntValue + i2;
                if (size > arrayList.size()) {
                    size = arrayList.size();
                }
                for (C2383509Fm c2383509Fm : arrayList.subList(i2, size)) {
                    if (c2383509Fm.b != null) {
                        TheaterRecommendLayoutStyleExperiment.LIZ.getClass();
                        if (TheaterRecommendLayoutStyleExperiment.LIZIZ() && !TheaterRecommendLayoutStyleExperiment.LIZ().LIZLLL()) {
                            urlModelLIZ = c2383509Fm.LIZLLL();
                        } else {
                            urlModelLIZ = c2383509Fm.LIZ();
                        }
                        if (urlModelLIZ != null) {
                            String uri = urlModelLIZ.getUri();
                            if (uri == null) {
                                uri = "";
                            }
                            if (!theaterPageVM.h.contains(uri)) {
                                theaterPageVM.h.add(uri);
                                Lighten.load(C2227308hI.LIZ(urlModelLIZ)).loadBitmap();
                            }
                        }
                    }
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lv.th.the1", "prev3", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        try {
            Integer videoPreloadCount = C09KP.LIZ().getVideoPreloadCount();
            if (videoPreloadCount == null || videoPreloadCount.intValue() != 0) {
                Integer videoPreloadCount2 = C09KP.LIZ().getVideoPreloadCount();
                if (videoPreloadCount2 != null) {
                    iIntValue2 = videoPreloadCount2.intValue();
                }
                int size2 = iIntValue2 + i2;
                if (size2 > arrayList.size()) {
                    size2 = arrayList.size();
                }
                Iterator it2 = arrayList.subList(i2, size2).iterator();
                while (it2.hasNext()) {
                    Aweme aweme2 = ((C2383509Fm) it2.next()).b;
                    if (aweme2 != null) {
                        String aid2 = aweme2.getAid();
                        if (aid2 == null) {
                            aid2 = "";
                        }
                        if (!theaterPageVM.i.contains(aid2) && aweme2.isSeriesAweme()) {
                            theaterPageVM.i.add(aid2);
                            if (aweme2.isSeriesAweme()) {
                                Long videoPreloadSize = C09KP.LIZ().getVideoPreloadSize();
                                if (videoPreloadSize != null) {
                                    jLongValue = videoPreloadSize.longValue();
                                } else {
                                    jLongValue = 800;
                                }
                                C13S7.LJIIJ(jLongValue * 1024, aweme2);
                            }
                        }
                    }
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.lv.th.the1", "prev3", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
