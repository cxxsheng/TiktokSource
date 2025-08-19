package com.ss.android.ugc.aweme.xsearch.horizontal;

import X.C0Y8E;
import X.C1220080hkJ;
import X.C1516500pSP;
import Y.AConsumerS108S0100000_21;
import Y.AFunctionS454S0100000_21;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class XSearchVideoHorizontalList extends LynxUI<C0Y8E> {
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final JSONObject getPlatformCustomInfo() {
        return getView().getCustomInfo();
    }

    @LynxUIMethod
    public final void resignactive() {
        C0Y8E c0y8e = (C0Y8E) this.mView;
        c0y8e.a.setActive(false);
        c0y8e.a.v2(null);
    }

    @LynxUIMethod
    public final void becomeactive() {
        C0Y8E c0y8e = (C0Y8E) this.mView;
        c0y8e.a.setActive(true);
        SearchVideoHorizontalViewHolder searchVideoHorizontalViewHolder = c0y8e.a;
        searchVideoHorizontalViewHolder.getClass();
        int i = C1220080hkJ.LIZ;
        View itemView = searchVideoHorizontalViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        searchVideoHorizontalViewHolder.v2(C1220080hkJ.LIZ(itemView));
        a0 a0Var = c0y8e.a.i;
        if (a0Var != null) {
            a0Var.LJIILL();
        }
    }

    public XSearchVideoHorizontalList(LynxContext lynxContext) {
        super(lynxContext);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        Intrinsics.checkNotNull(context);
        return new C0Y8E(context);
    }

    @LynxProp(name = "rank")
    public final void rank(Integer num) {
        Object obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XSearchVideoHorizontalList- rank -> ");
        if (num == null) {
            obj = "null";
        } else {
            obj = num;
        }
        sb.append(obj);
        System.out.println((Object) StringBuilderCache.release(sb));
        if (num != null) {
            ((C0Y8E) this.mView).LIZ(num.intValue());
        } else {
            ((C0Y8E) this.mView).LIZ(-1);
        }
    }

    @LynxProp(name = "sessionid")
    public final void setSessionIdFromLynx(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XSearchVideoHorizontalList- sessionid: ");
        sb.append(sessionId);
        System.out.println((Object) StringBuilderCache.release(sb));
        getView().setSessionIdFromLynx(Integer.parseInt(sessionId));
    }

    @LynxProp(name = "videolist")
    public final void setSrc(ReadableArray readableArray) {
        Object obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XSearchVideoHorizontalList- videolist -> ");
        if (readableArray == null) {
            obj = "null";
        } else {
            obj = readableArray;
        }
        sb.append(obj);
        System.out.println((Object) StringBuilderCache.release(sb));
        if (readableArray != null) {
            C0Y8E c0y8e = (C0Y8E) this.mView;
            c0y8e.getClass();
            c0y8e.b = Flowable.LJIL(readableArray).map(new AFunctionS454S0100000_21(new ALambdaS905S0100000_21(c0y8e, 233), 5)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS108S0100000_21(new ALambdaS905S0100000_21(c0y8e, 234), 17), new AConsumerS108S0100000_21(AFLambdaS356S0000000_4.get$arr$(623), 17));
        }
    }

    @LynxProp(name = "log-extra")
    public final void logExtra(ReadableMap readableMap) {
        String strValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XSearchVideoHorizontalList- log-extra -> ");
        sb.append(readableMap);
        System.out.println((Object) StringBuilderCache.release(sb));
        if (readableMap == null) {
            return;
        }
        C0Y8E c0y8e = (C0Y8E) this.mView;
        c0y8e.getClass();
        if (readableMap instanceof JavaOnlyMap) {
            SearchVideoHorizontalViewHolder searchVideoHorizontalViewHolder = c0y8e.a;
            Map<String, Object> logMap = C1516500pSP.LIZIZ((JavaOnlyMap) readableMap, "data_list", "type");
            searchVideoHorizontalViewHolder.getClass();
            Intrinsics.checkNotNullParameter(logMap, "logMap");
            HashMap map = new HashMap();
            for (Map.Entry entry : ((LinkedHashMap) logMap).entrySet()) {
                Object key = entry.getKey();
                if (entry.getValue() instanceof Map) {
                    strValueOf = GsonProtectorUtils.toJson(GsonHolder.LIZIZ().getGson(), entry.getValue());
                } else {
                    strValueOf = String.valueOf(entry.getValue());
                }
                map.put(key, strValueOf);
            }
            searchVideoHorizontalViewHolder.LJJJIL().LJJIIJZLJL = map;
        }
        c0y8e.c = true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void updateLayout(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        if (i3 > 0 && i4 > 0) {
            super.updateLayout(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XSearchVideoHorizontalList- width=");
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
        sb.append("XSearchVideoHorizontalList- width=");
        sb.append(i3);
        sb.append("; height=");
        sb.append(i4);
        System.out.println((Object) StringBuilderCache.release(sb));
    }
}
