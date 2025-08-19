package com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache;

import X.AbstractC988070bi6;
import X.AbstractC991550bni;
import X.AbstractC992160boh;
import X.C986290bfE;
import X.InterfaceC986800bg3;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class UtilsKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(96));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(93));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(94));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(95));

    public static final Field LIZJ() {
        return (Field) LIZ.getValue();
    }

    public static final List<RecyclerView.ViewHolder> LIZ(RecyclerView.Recycler recycler) {
        Object objCreateFailure;
        Object obj;
        Object obj2 = null;
        if (recycler == null) {
            return null;
        }
        try {
            Field field = (Field) LIZIZ.getValue();
            if (field != null) {
                obj = field.get(recycler);
            } else {
                obj = null;
            }
            if (obj instanceof List) {
                objCreateFailure = (List) obj;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.op.ca.UtilsKt", "getCacheViews", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj2 = objCreateFailure;
        }
        return (List) obj2;
    }

    public static final RecyclerView.Recycler LIZIZ(RecyclerView recyclerView) {
        Object objCreateFailure;
        Object obj;
        Object obj2 = null;
        if (recyclerView == null) {
            return null;
        }
        try {
            Field field = (Field) LIZLLL.getValue();
            if (field != null) {
                obj = field.get(recyclerView);
            } else {
                obj = null;
            }
            if (obj instanceof RecyclerView.Recycler) {
                objCreateFailure = (RecyclerView.Recycler) obj;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.op.ca.UtilsKt", "getRecycler", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj2 = objCreateFailure;
        }
        return (RecyclerView.Recycler) obj2;
    }

    public static final int[] LIZLLL(RecyclerView recyclerView) {
        int iFindLastVisibleItemPosition;
        int iFindLastVisibleItemPosition2;
        LinearLayoutManager linearLayoutManager;
        LinearLayoutManager linearLayoutManager2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int[] iArrFindFirstVisibleItemPositions = staggeredGridLayoutManager.findFirstVisibleItemPositions(null);
            Intrinsics.checkNotNullExpressionValue(iArrFindFirstVisibleItemPositions, "findFirstVisibleItemPositions(...)");
            Integer numMinOrNull = ArraysKt___ArraysKt.minOrNull(iArrFindFirstVisibleItemPositions);
            if (numMinOrNull != null) {
                iFindLastVisibleItemPosition = numMinOrNull.intValue();
            } else {
                iFindLastVisibleItemPosition = 0;
            }
            int[] iArrFindLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions(null);
            Intrinsics.checkNotNullExpressionValue(iArrFindLastVisibleItemPositions, "findLastVisibleItemPositions(...)");
            Integer numMaxOrNull = ArraysKt___ArraysKt.maxOrNull(iArrFindLastVisibleItemPositions);
            if (numMaxOrNull != null) {
                iFindLastVisibleItemPosition2 = numMaxOrNull.intValue();
            } else {
                iFindLastVisibleItemPosition2 = 0;
            }
        } else if (layoutManager instanceof GridLayoutManager) {
            LinearLayoutManager linearLayoutManager3 = (LinearLayoutManager) layoutManager;
            iFindLastVisibleItemPosition = linearLayoutManager3.findFirstVisibleItemPosition();
            iFindLastVisibleItemPosition2 = linearLayoutManager3.findLastVisibleItemPosition();
        } else {
            boolean z = layoutManager instanceof LinearLayoutManager;
            if (z && (linearLayoutManager2 = (LinearLayoutManager) layoutManager) != null) {
                iFindLastVisibleItemPosition = linearLayoutManager2.findLastVisibleItemPosition();
            } else {
                iFindLastVisibleItemPosition = 0;
            }
            if (z && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                iFindLastVisibleItemPosition2 = linearLayoutManager.findLastVisibleItemPosition();
            } else {
                iFindLastVisibleItemPosition2 = 0;
            }
        }
        return new int[]{iFindLastVisibleItemPosition, iFindLastVisibleItemPosition2};
    }

    public static final C986290bfE LJI(String schema, Map channelBundleCacheMap, boolean z) {
        Intrinsics.checkNotNullParameter(channelBundleCacheMap, "channelBundleCacheMap");
        Intrinsics.checkNotNullParameter(schema, "schema");
        LinkedHashMap linkedHashMap = (LinkedHashMap) channelBundleCacheMap;
        C986290bfE c986290bfE = (C986290bfE) linkedHashMap.get(schema);
        if (c986290bfE != null) {
            return c986290bfE;
        }
        if (z) {
            try {
                Uri uri = Uri.parse(schema);
                String queryParameter = uri.getQueryParameter("channel");
                String queryParameter2 = uri.getQueryParameter("bundle");
                if (queryParameter != null && queryParameter.length() != 0 && queryParameter2 != null && queryParameter2.length() != 0) {
                    C986290bfE c986290bfE2 = new C986290bfE(queryParameter, queryParameter2);
                    linkedHashMap.put(schema, c986290bfE2);
                    return c986290bfE2;
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.op.ca.UtilsKt", "pacha2bun", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return null;
            }
        }
        return null;
    }

    public static final int LJ(AbstractC991550bni viewHolder, RecyclerView recyclerView, RecyclerView.Recycler recycler, int i) {
        Object objCreateFailure;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (!(viewHolder.itemView.getLayoutParams() instanceof RecyclerView.LayoutParams)) {
            return -8;
        }
        if (LIZJ() != null && recycler != null && recyclerView.getLayoutManager() != null) {
            viewHolder.h = true;
            try {
                Field fieldLIZJ = LIZJ();
                if (fieldLIZJ != null) {
                    View view = viewHolder.itemView;
                    if (view != null) {
                        layoutParams = view.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    fieldLIZJ.set(layoutParams, viewHolder);
                }
                recycler.bindViewToPosition(viewHolder.itemView, i);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.op.ca.UtilsKt", "mockBindViewHolder", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1869exceptionOrNullimpl(objCreateFailure);
            viewHolder.h = false;
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null) {
                layoutManager.stopIgnoringView(viewHolder.itemView);
            }
        } else {
            if (LIZJ() == null) {
                return -9;
            }
            if (recycler == null) {
                return -10;
            }
            if (recyclerView.getLayoutManager() == null) {
                return -11;
            }
        }
        return 1;
    }

    public static final int LJFF(AbstractC988070bi6 viewHolder, RecyclerView recyclerView, RecyclerView.Recycler recycler, int i) {
        Object objCreateFailure;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (!(viewHolder.itemView.getLayoutParams() instanceof RecyclerView.LayoutParams)) {
            return -8;
        }
        if (LIZJ() != null && recycler != null && recyclerView.getLayoutManager() != null) {
            Iterator it = ((ArrayList) viewHolder.o.a).iterator();
            while (it.hasNext()) {
                InterfaceC986800bg3 interfaceC986800bg3 = (InterfaceC986800bg3) it.next();
                if (interfaceC986800bg3 instanceof AbstractC992160boh) {
                    ((AbstractC992160boh) interfaceC986800bg3).f2774m = true;
                }
            }
            try {
                Field fieldLIZJ = LIZJ();
                if (fieldLIZJ != null) {
                    View view = viewHolder.itemView;
                    if (view != null) {
                        layoutParams = view.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    fieldLIZJ.set(layoutParams, viewHolder);
                }
                recycler.bindViewToPosition(viewHolder.itemView, i);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.op.ca.UtilsKt", "mockBindViewHolder", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1869exceptionOrNullimpl(objCreateFailure);
            Iterator it2 = ((ArrayList) viewHolder.o.a).iterator();
            while (it2.hasNext()) {
                InterfaceC986800bg3 interfaceC986800bg32 = (InterfaceC986800bg3) it2.next();
                if (interfaceC986800bg32 instanceof AbstractC992160boh) {
                    ((AbstractC992160boh) interfaceC986800bg32).f2774m = false;
                }
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null) {
                layoutManager.stopIgnoringView(viewHolder.itemView);
            }
        } else {
            if (LIZJ() == null) {
                return -9;
            }
            if (recycler == null) {
                return -10;
            }
            if (recyclerView.getLayoutManager() == null) {
                return -11;
            }
        }
        return 1;
    }
}
