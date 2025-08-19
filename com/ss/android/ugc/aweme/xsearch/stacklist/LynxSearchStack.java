package com.ss.android.ugc.aweme.xsearch.stacklist;

import X.C0YAO;
import X.C1516500pSP;
import X.C617840O5b;
import X.C885140YhB;
import X.C885530Yho;
import X.InterfaceC873960YAd;
import android.content.Context;
import android.graphics.Rect;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalBounceView;
import com.ss.android.ugc.aweme.xsearch.stacklist.ILynxSearchStack;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class LynxSearchStack extends UISimpleView<SearchStackForLynx> implements ILynxSearchStack, InterfaceC873960YAd {
    public static final C885530Yho Companion = new Object() { // from class: X.0Yho
    };
    public SearchHorizontalBounceView mLynxBounceView;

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
        return ((SearchStackForLynx) getView()).getCustomInfo();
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
        SearchStackForLynx searchStackForLynx = (SearchStackForLynx) getView();
        for (Disposable disposable : searchStackForLynx.getDisposableList()) {
            if (!disposable.isDisposed()) {
                disposable.dispose();
            }
        }
        searchStackForLynx.getDisposableList().clear();
        searchStackForLynx.c = false;
        searchStackForLynx.b = false;
        searchStackForLynx.d = false;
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
            ((SearchStackForLynx) this.mView).LJII(width, height);
            SearchHorizontalBounceView searchHorizontalBounceView3 = this.mLynxBounceView;
            if (searchHorizontalBounceView3 != null) {
                searchHorizontalBounceView3.layout();
            }
        }
    }

    public LynxSearchStack(LynxContext lynxContext) {
        super(lynxContext);
    }

    @Override // X.InterfaceC873960YAd
    public void tryBindSessionIdFromParent(LynxContext lynxContext) {
        C0YAO.LIZ(this, lynxContext);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "datalist")
    public void bind(ReadableMap readableMap) {
        ((SearchStackForLynx) getView()).LIZ(readableMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "bounce")
    public void bounceFromLynx(boolean z) {
        ((SearchStackForLynx) getView()).LIZIZ(z);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public SearchStackForLynx createView(Context context) {
        Intrinsics.checkNotNull(context);
        return new SearchStackForLynx(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "horizontalstyle")
    public void horizontalStyleFromLynx(ReadableMap readableMap) {
        ((SearchStackForLynx) getView()).LIZJ(readableMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "noviceguidance")
    public void noviceGuidanceFromLynx(boolean z) {
        ((SearchStackForLynx) getView()).LIZLLL(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxUIMethod
    public void scrolltoindex(ReadableMap readableMap) {
        ((SearchStackForLynx) getView()).LJFF(readableMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setEventChangeListener(C617840O5b c617840O5b) {
        ((SearchStackForLynx) getView()).setEventChangeListener(c617840O5b);
    }

    @Override // X.InterfaceC873960YAd
    @LynxProp(name = "sessionid")
    public void setSessionId(String str) {
        if (str != null && str.length() != 0) {
            setSessionIdFromLynx(Integer.parseInt(str));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSessionIdFromLynx(int i) {
        ((SearchStackForLynx) getView()).setSessionIdFromLynx(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "logextra")
    public void logExtraFromLynx(ReadableMap readableMap) {
        SearchStackForLynx searchStackForLynx = (SearchStackForLynx) getView();
        if (readableMap == null) {
            searchStackForLynx.getClass();
            return;
        }
        C885140YhB c885140YhB = searchStackForLynx.e;
        c885140YhB.n = readableMap;
        c885140YhB.u2();
        if (readableMap instanceof JavaOnlyMap) {
            searchStackForLynx.e.z2(C1516500pSP.LIZIZ((JavaOnlyMap) readableMap, "data_list", "type"));
        }
        searchStackForLynx.b = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, java.lang.Object] */
    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI lynxBaseUI, int i) {
        if (lynxBaseUI instanceof SearchHorizontalBounceView) {
            SearchHorizontalBounceView searchHorizontalBounceView = (SearchHorizontalBounceView) lynxBaseUI;
            this.mLynxBounceView = searchHorizontalBounceView;
            SearchStackForLynx searchStackForLynx = (SearchStackForLynx) getView();
            ?? view = searchHorizontalBounceView.getView();
            Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
            searchStackForLynx.setBounceView(view);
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
