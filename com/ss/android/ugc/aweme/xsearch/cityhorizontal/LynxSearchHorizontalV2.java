package com.ss.android.ugc.aweme.xsearch.cityhorizontal;

import X.C0Y7Z;
import X.C0Y8L;
import X.C0Y8U;
import X.C1516500pSP;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoHolder;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class LynxSearchHorizontalV2 extends LynxUI<C0Y8L> {
    public static final /* synthetic */ int a = 0;

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final JSONObject getPlatformCustomInfo() {
        JSONObject customInfo;
        C0Y8L view = getView();
        if (view == null || (customInfo = view.getCustomInfo()) == null) {
            return new JSONObject();
        }
        return customInfo;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void destroy() {
        Disposable disposable;
        super.destroy();
        C0Y8L c0y8l = (C0Y8L) this.mView;
        if (c0y8l != null) {
            Disposable disposable2 = c0y8l.b;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = c0y8l.b) != null) {
                disposable.dispose();
            }
            c0y8l.c = null;
            c0y8l.d = null;
            c0y8l.f = false;
            c0y8l.h = false;
            c0y8l.g = false;
        }
    }

    public LynxSearchHorizontalV2(LynxContext lynxContext) {
        super(lynxContext);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        if (context != null) {
            C0Y8L c0y8l = new C0Y8L(context);
            c0y8l.setEventChangeListener(new ALambdaS951S0100000_14(this, 63));
            return c0y8l;
        }
        return null;
    }

    @LynxProp(name = "sessionid")
    public final void sessionId(String str) {
        C0Y8L c0y8l;
        if (str != null && str.length() != 0 && (c0y8l = (C0Y8L) this.mView) != null) {
            c0y8l.c = Integer.valueOf(Integer.parseInt(str));
            c0y8l.f = true;
            c0y8l.LIZIZ();
        }
    }

    @LynxProp(name = "data")
    public final void data(ReadableMap readableMap) {
        Object obj;
        C0Y8L c0y8l;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxSearchHorizontalV2- data -> ");
        if (readableMap == null) {
            obj = "null";
        } else {
            obj = readableMap;
        }
        sb.append(obj);
        StringBuilderCache.release(sb);
        if (readableMap != null && (c0y8l = (C0Y8L) this.mView) != null) {
            c0y8l.d = readableMap;
            c0y8l.g = true;
            c0y8l.LIZIZ();
        }
    }

    @LynxProp(name = "bounce")
    public final void hasBounce(Boolean bool) {
        if (bool == null) {
            C0Y8L c0y8l = (C0Y8L) this.mView;
            if (c0y8l != null) {
                ((C0Y7Z) c0y8l.a.f13720m.getValue()).LJIJJ(false);
                return;
            }
            return;
        }
        C0Y8L c0y8l2 = (C0Y8L) this.mView;
        if (c0y8l2 != null) {
            ((C0Y7Z) c0y8l2.a.f13720m.getValue()).LJIJJ(bool.booleanValue());
        }
    }

    @LynxProp(name = "logextra")
    public final void logExtra(ReadableMap readableMap) {
        C0Y8L c0y8l;
        if (readableMap != null && (c0y8l = (C0Y8L) this.mView) != null && (readableMap instanceof JavaOnlyMap)) {
            c0y8l.a.t2(C1516500pSP.LIZIZ((JavaOnlyMap) readableMap, "data_list", "type"));
        }
    }

    @LynxProp(name = "rank")
    public final void rank(Integer num) {
        Object obj;
        C0Y8L c0y8l;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxSearchHorizontalV2- rank -> ");
        if (num == null) {
            obj = "null";
        } else {
            obj = num;
        }
        sb.append(obj);
        StringBuilderCache.release(sb);
        if (num != null && num.intValue() > -1 && (c0y8l = (C0Y8L) this.mView) != null) {
            int iIntValue = num.intValue();
            SearchHorizontalViewV2 searchHorizontalViewV2 = c0y8l.a;
            ((C0Y7Z) searchHorizontalViewV2.f13720m.getValue()).f2534m = iIntValue;
            searchHorizontalViewV2.LJJJIL().LJIIZILJ = iIntValue;
            C0Y8U c0y8uS2 = searchHorizontalViewV2.s2();
            Intrinsics.checkNotNull(c0y8uS2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoHolder");
            ((SearchMultiVideoHolder) c0y8uS2).setRank(iIntValue);
            c0y8l.h = true;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void updateLayout(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        if (i3 > 0 && i4 > 0) {
            super.updateLayout(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxSearchHorizontalV2- width=");
        sb.append(i3);
        sb.append("; height=");
        sb.append(i4);
        System.out.println((Object) StringBuilderCache.release(sb));
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void updateLayoutInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        if (i3 > 0 && i4 > 0) {
            super.updateLayoutInfo(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxSearchHorizontalV2- width=");
        sb.append(i3);
        sb.append("; height=");
        sb.append(i4);
        System.out.println((Object) StringBuilderCache.release(sb));
    }
}
