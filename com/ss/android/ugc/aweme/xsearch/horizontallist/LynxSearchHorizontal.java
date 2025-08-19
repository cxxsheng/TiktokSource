package com.ss.android.ugc.aweme.xsearch.horizontallist;

import X.C1220080hkJ;
import X.C1516500pSP;
import X.C617840O5b;
import X.C873970YAe;
import X.C874150YAw;
import X.C885090Yh6;
import X.C885470Yhi;
import Y.AActionS93S0101000_21;
import Y.AConsumerS108S0100000_21;
import Y.AFunctionS454S0100000_21;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.xsearch.abtest.HorizontalSyncBindDataAB;
import com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUIGroup;
import com.ss.android.ugc.aweme.xsearch.horizontallist.ILynxSearchHorizontal;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS197S1100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class LynxSearchHorizontal extends PreloadedLynxUIGroup<SearchHorizontalForLynx> implements ILynxSearchHorizontal {
    public static final C885470Yhi Companion = new Object() { // from class: X.0Yhi
    };
    public final List<Function0<Unit>> afterPropsUpdateRunables;
    public SearchHorizontalBounceView mLynxBounceView;

    @Override // X.InterfaceC1222520hoF
    public String searchTagName() {
        return "search-horizontal";
    }

    @Override // X.InterfaceC1222520hoF
    public void setupView(SearchHorizontalForLynx view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void layout() {
        super.layout();
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void measure() {
        super.measure();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public JSONObject getPlatformCustomInfo() {
        return ((SearchHorizontalForLynx) getView()).getCustomInfo();
    }

    @Override // com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUIGroup
    public void onInitialize() {
        super.onInitialize();
        ILynxSearchHorizontal.N1.getClass();
        setEventChangeListener(new C617840O5b(this, ILynxSearchHorizontal.Companion.LIZIZ.getValue()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxUIMethod
    public void resignactive() {
        SearchHorizontalForLynx searchHorizontalForLynx = (SearchHorizontalForLynx) getView();
        searchHorizontalForLynx.f.setActive(false);
        searchHorizontalForLynx.f.C2(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxUIMethod
    public void becomeactive() {
        SearchHorizontalForLynx searchHorizontalForLynx = (SearchHorizontalForLynx) getView();
        if (!searchHorizontalForLynx.f.getActive()) {
            searchHorizontalForLynx.f.setActive(true);
            C885090Yh6 c885090Yh6 = searchHorizontalForLynx.f;
            c885090Yh6.getClass();
            int i = C1220080hkJ.LIZ;
            View itemView = c885090Yh6.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            c885090Yh6.C2(C1220080hkJ.LIZ(itemView));
            a0 a0Var = searchHorizontalForLynx.f.i;
            if (a0Var != null) {
                a0Var.LJIILL();
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void measureChildren() {
        super.measureChildren();
        SearchHorizontalBounceView searchHorizontalBounceView = this.mLynxBounceView;
        if (searchHorizontalBounceView != null) {
            int width = searchHorizontalBounceView.getWidth();
            int height = searchHorizontalBounceView.getHeight();
            SearchHorizontalBounceView searchHorizontalBounceView2 = this.mLynxBounceView;
            if (searchHorizontalBounceView2 != null) {
                searchHorizontalBounceView2.measure();
            }
            ((SearchHorizontalForLynx) this.mView).LJIIL(width, height);
            SearchHorizontalBounceView searchHorizontalBounceView3 = this.mLynxBounceView;
            if (searchHorizontalBounceView3 != null) {
                searchHorizontalBounceView3.layout();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        SearchHorizontalForLynx searchHorizontalForLynx = (SearchHorizontalForLynx) getView();
        for (Disposable disposable : searchHorizontalForLynx.getDisposableList()) {
            if (!disposable.isDisposed()) {
                disposable.dispose();
            }
        }
        searchHorizontalForLynx.getDisposableList().clear();
        searchHorizontalForLynx.c = false;
        searchHorizontalForLynx.b = false;
        searchHorizontalForLynx.d = false;
        C874150YAw.LIZ.remove(Integer.valueOf(hashCode()));
    }

    private final void afterPropsUpdate(Function0<Unit> function0) {
        this.afterPropsUpdateRunables.add(function0);
    }

    public LynxSearchHorizontal(LynxContext lynxContext) {
        super(lynxContext);
        this.afterPropsUpdateRunables = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "activearea")
    public void activeAreaFromLynx(ReadableMap readableMap) {
        ((SearchHorizontalForLynx) getView()).LIZ(readableMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "anchormargin")
    public void anchorMarginFromLynx(String str) throws NumberFormatException {
        ((SearchHorizontalForLynx) getView()).LIZIZ(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "anchortype")
    public void anchorTypeFromLynx(String str) {
        ((SearchHorizontalForLynx) getView()).LIZJ(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "bounce")
    public void bounceFromLynx(boolean z) {
        ((SearchHorizontalForLynx) getView()).LIZLLL(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "horizontalstyle")
    public void horizontalStyleFromLynx(ReadableMap readableMap) {
        ((SearchHorizontalForLynx) getView()).LJI(readableMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxUIMethod
    public void scrolltoindex(ReadableMap readableMap) {
        ((SearchHorizontalForLynx) getView()).LJIIIIZZ(readableMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setEventChangeListener(C617840O5b c617840O5b) {
        ((SearchHorizontalForLynx) getView()).setEventChangeListener(c617840O5b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "initial-scroll-index")
    public void setInitialScrollIndex(Integer num) {
        ((SearchHorizontalForLynx) getView()).setInitialScrollIndex(num);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "not-scroll-to-initial-after-attach")
    public void setNotScrollToInitialAfterAttach(Boolean bool) {
        ((SearchHorizontalForLynx) getView()).setNotScrollToInitialAfterAttach(bool);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    @LynxProp(name = "scroll-monitor-tag")
    public void setScrollMonitorTag(String str) {
        afterPropsUpdate(new ALambdaS197S1100000_21(str, this, 24));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSessionIdFromLynx(int i) {
        ((SearchHorizontalForLynx) getView()).setSessionIdFromLynx(i);
    }

    @Override // com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void afterPropsUpdated(StylesDiffMap stylesDiffMap) {
        Iterator<T> it = this.afterPropsUpdateRunables.iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        this.afterPropsUpdateRunables.clear();
        super.afterPropsUpdated(stylesDiffMap);
    }

    @Override // X.InterfaceC1222520hoF
    public SearchHorizontalForLynx onCreateView(Context context) {
        C873970YAe c873970YAeLIZJ = C874150YAw.LIZJ(hashCode());
        if (c873970YAeLIZJ != null) {
            ((LinkedHashMap) c873970YAeLIZJ.LIZ).clear();
        }
        Intrinsics.checkNotNull(context);
        return new SearchHorizontalForLynx(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "logextra")
    public void logExtraFromLynx(ReadableMap readableMap) {
        SearchHorizontalForLynx searchHorizontalForLynx = (SearchHorizontalForLynx) getView();
        if (readableMap == null) {
            searchHorizontalForLynx.getClass();
            return;
        }
        C885090Yh6 c885090Yh6 = searchHorizontalForLynx.f;
        c885090Yh6.n = readableMap;
        c885090Yh6.u2();
        if (readableMap instanceof JavaOnlyMap) {
            searchHorizontalForLynx.f.z2(C1516500pSP.LIZIZ((JavaOnlyMap) readableMap, "data_list", "type"));
        }
        searchHorizontalForLynx.b = true;
        if (!HorizontalSyncBindDataAB.LIZ()) {
            return;
        }
        searchHorizontalForLynx.LJIIJJI();
    }

    @LynxProp(name = "sessionid")
    public final void setSessionIdStringFromLynx(String str) {
        if (str != null && str.length() != 0) {
            setSessionIdFromLynx(Integer.parseInt(str));
            C873970YAe c873970YAeLIZJ = C874150YAw.LIZJ(hashCode());
            if (c873970YAeLIZJ != null) {
                c873970YAeLIZJ.LIZIZ = "search-horizontal";
            }
            C873970YAe c873970YAeLIZJ2 = C874150YAw.LIZJ(hashCode());
            if (c873970YAeLIZJ2 != null) {
                int intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
                if (intOrNull == null) {
                    intOrNull = -1;
                }
                c873970YAeLIZJ2.LIZJ = intOrNull;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "datalist")
    public void bind(ReadableMap readableMap) {
        SearchHorizontalForLynx searchHorizontalForLynx = (SearchHorizontalForLynx) getView();
        if (readableMap == null) {
            searchHorizontalForLynx.getClass();
            return;
        }
        searchHorizontalForLynx.g = readableMap;
        if (HorizontalSyncBindDataAB.LIZ()) {
            searchHorizontalForLynx.LJFF(readableMap);
            searchHorizontalForLynx.LJIIJJI();
            return;
        }
        Disposable disposableLJJIJIIJI = Flowable.LJIL(readableMap).map(new AFunctionS454S0100000_21(new ALambdaS905S0100000_21(searchHorizontalForLynx, 236), 6)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).LJJIJIIJI(new AConsumerS108S0100000_21(new ALambdaS905S0100000_21(searchHorizontalForLynx, 237), 18), new AConsumerS108S0100000_21(AFLambdaS356S0000000_4.get$arr$(624), 18), new AActionS93S0101000_21(searchHorizontalForLynx.getDisposableList().size(), searchHorizontalForLynx, 3));
        List<Disposable> disposableList = searchHorizontalForLynx.getDisposableList();
        Intrinsics.checkNotNull(disposableLJJIJIIJI);
        disposableList.add(disposableLJJIJIIJI);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, java.lang.Object] */
    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI lynxBaseUI, int i) {
        if (lynxBaseUI instanceof SearchHorizontalBounceView) {
            SearchHorizontalBounceView searchHorizontalBounceView = (SearchHorizontalBounceView) lynxBaseUI;
            this.mLynxBounceView = searchHorizontalBounceView;
            SearchHorizontalForLynx searchHorizontalForLynx = (SearchHorizontalForLynx) getView();
            ?? view = searchHorizontalBounceView.getView();
            Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
            searchHorizontalForLynx.setBounceView(view);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateLayout(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        super.updateLayout(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateLayoutInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        super.updateLayoutInfo(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
    }
}
