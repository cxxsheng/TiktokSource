package com.ss.android.ugc.aweme.lvideo.filter;

import X.C09KP;
import X.C09LK;
import X.C10K4;
import X.C2227308hI;
import androidx.recyclerview.widget.ListAdapter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.ugc.aweme.LVideoCoverStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public /* synthetic */ class TheaterFilterFragment$listAdapter$2$2 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public TheaterFilterFragment$listAdapter$2$2(Object obj) {
        super(1, obj, TheaterFilterFragment.class, "preload", "preload(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str) {
        Object next;
        UrlModel urlModel;
        TheaterFilterFragment theaterFilterFragment = (TheaterFilterFragment) this.receiver;
        TheaterFilterViewModel theaterFilterViewModelXV = theaterFilterFragment.xV();
        List currentList = ((ListAdapter) theaterFilterFragment.p.getValue()).getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        theaterFilterViewModelXV.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : currentList) {
            if (obj instanceof C09LK) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(((C09LK) it.next()).LIZ.albumId, str)) {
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
            Integer filterPreloadCount = C09KP.LIZ().getFilterPreloadCount();
            if (filterPreloadCount == null || filterPreloadCount.intValue() != 0) {
                Integer filterPreloadCount2 = C09KP.LIZ().getFilterPreloadCount();
                Intrinsics.checkNotNull(filterPreloadCount2);
                int iIntValue = filterPreloadCount2.intValue() + i2;
                if (iIntValue > arrayList.size()) {
                    iIntValue = arrayList.size();
                }
                Iterator it2 = arrayList.subList(i2, iIntValue).iterator();
                while (it2.hasNext()) {
                    List<LVideoCoverStruct> list = ((C09LK) it2.next()).LIZ.coverList;
                    if (list != null) {
                        Iterator<T> it3 = list.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                next = it3.next();
                                if (((LVideoCoverStruct) next).style == 2) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        LVideoCoverStruct lVideoCoverStruct = (LVideoCoverStruct) next;
                        if (lVideoCoverStruct != null && (urlModel = lVideoCoverStruct.cover) != null) {
                            String uri = urlModel.getUri();
                            if (uri == null) {
                                uri = "";
                            }
                            if (!theaterFilterViewModelXV.g.contains(uri)) {
                                theaterFilterViewModelXV.g.add(uri);
                                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                                lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(LivePhotoEditExperiments.DEFAULT));
                                lightenImageRequestBuilderLoad.loadBitmap();
                            }
                        }
                    }
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lv.fi.the9", "rea1pre", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
