package com.ss.android.ugc.aweme.xsearch.commoditylist;

import X.C1516500pSP;
import X.C617840O5b;
import X.C885100Yh7;
import X.C885440Yhf;
import android.content.Context;
import android.graphics.Rect;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.ss.android.ugc.aweme.xsearch.stacklist.ILynxSearchStack;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class LynxSearchCommodityList extends UISimpleView<SearchCommodityListForLynx> {
    public static final C885440Yhf Companion = new Object() { // from class: X.0Yhf
    };

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI lynxBaseUI, int i) {
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void layout() {
        super.layout();
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void measure() {
        super.measure();
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void measureChildren() {
        super.measureChildren();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public JSONObject getPlatformCustomInfo() {
        return ((SearchCommodityListForLynx) getView()).getCustomInfo();
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void initialize() {
        super.initialize();
        ILynxSearchStack.R1.getClass();
        setEventChangeListener(new C617840O5b(this, ILynxSearchStack.Companion.LIZIZ.getValue()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        SearchCommodityListForLynx searchCommodityListForLynx = (SearchCommodityListForLynx) getView();
        for (Disposable disposable : searchCommodityListForLynx.getDisposableList()) {
            if (!disposable.isDisposed()) {
                disposable.dispose();
            }
        }
        searchCommodityListForLynx.getDisposableList().clear();
        searchCommodityListForLynx.c = false;
        searchCommodityListForLynx.b = false;
        searchCommodityListForLynx.d = false;
    }

    public LynxSearchCommodityList(LynxContext lynxContext) {
        super(lynxContext);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "datalist")
    public void bind(ReadableMap readableMap) {
        ((SearchCommodityListForLynx) getView()).LIZ(readableMap);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public SearchCommodityListForLynx createView(Context context) {
        Intrinsics.checkNotNull(context);
        return new SearchCommodityListForLynx(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "horizontalstyle")
    public void horizontalStyleFromLynx(ReadableMap readableMap) {
        ((SearchCommodityListForLynx) getView()).LIZJ(readableMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxUIMethod
    public void scrolltoindex(ReadableMap readableMap) {
        ((SearchCommodityListForLynx) getView()).LJ(readableMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setEventChangeListener(C617840O5b c617840O5b) {
        ((SearchCommodityListForLynx) getView()).setEventChangeListener(c617840O5b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSessionIdFromLynx(int i) {
        ((SearchCommodityListForLynx) getView()).setSessionIdFromLynx(i);
    }

    @LynxProp(name = "sessionid")
    public final void setSessionIdStringFromLynx(String str) {
        if (str != null && str.length() != 0) {
            setSessionIdFromLynx(Integer.parseInt(str));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "logextra")
    public void logExtraFromLynx(ReadableMap readableMap) {
        SearchCommodityListForLynx searchCommodityListForLynx = (SearchCommodityListForLynx) getView();
        if (readableMap == null) {
            searchCommodityListForLynx.getClass();
            return;
        }
        C885100Yh7 c885100Yh7 = searchCommodityListForLynx.e;
        c885100Yh7.n = readableMap;
        c885100Yh7.u2();
        if (readableMap instanceof JavaOnlyMap) {
            searchCommodityListForLynx.e.z2(C1516500pSP.LIZIZ((JavaOnlyMap) readableMap, "data_list", "type"));
        }
        searchCommodityListForLynx.b = true;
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
