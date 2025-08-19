package com.ss.android.ugc.aweme.feed.tag.template.element;

import X.C04B6;
import X.C0XNL;
import X.C1893700zGn;
import X.InterfaceC687070QqU;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.tag.template.constant.TemplateTagImagesStyleLayout;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.ugc.aweme.LabelImageInfo;
import com.ss.ugc.aweme.LabelMultiImagesInfo;
import com.ss.ugc.aweme.MultiImagesStyle;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS287S0300000_13;
import kotlin.jvm.internal.ALambdaS2S0103000_1;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.random.Random;

/* loaded from: classes32.dex */
public final class TemplateTagImages extends LinearLayout implements InterfaceC687070QqU {
    public C04B6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateTagImages(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC687070QqU
    public final void release(Object obj) {
        ThreadUtilsKt.runOnMainThread(new ALambdaS562S0200000_37(this, obj, 98));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.tag.tem.el.TemplateTagImages", "com_ss_android_ugc_aweme_feed_tag_template_element_TemplateTagImages_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(Object obj) {
        LabelMultiImagesInfo labelMultiImagesInfo;
        List<LabelImageInfo> list;
        List<String> urlList;
        String str;
        List<Integer> list2;
        Integer num;
        if ((obj instanceof LabelMultiImagesInfo) && (list = (labelMultiImagesInfo = (LabelMultiImagesInfo) obj).images) != null && !list.isEmpty()) {
            MultiImagesStyle multiImagesStyle = labelMultiImagesInfo.style;
            setOrientation(0);
            setGravity(16);
            if (multiImagesStyle != null && Integer.valueOf(multiImagesStyle.layout) != null && multiImagesStyle.layout != TemplateTagImagesStyleLayout.LAYOUT_STACK.getValue()) {
                int i = 0;
                for (Object obj2 : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C1893700zGn c1893700zGn = new C1893700zGn(context);
                    c1893700zGn.LJI(obj2);
                    if (i < list.size() - 1 && (list2 = multiImagesStyle.padding) != null && (num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                        if (getOrientation() == 0) {
                            c1893700zGn.setPadding(0, 0, num.intValue(), 0);
                        } else {
                            c1893700zGn.setPadding(0, 0, 0, num.intValue());
                        }
                    }
                    addView(c1893700zGn);
                    i = i2;
                }
                return;
            }
            ALambdaS2S0103000_1 aLambdaS2S0103000_1 = new ALambdaS2S0103000_1(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), this, 0);
            final ArrayList arrayList = new ArrayList();
            final ALambdaS287S0300000_13 aLambdaS287S0300000_13 = new ALambdaS287S0300000_13(new AtomicInteger(list.size()), (AtomicInteger) aLambdaS2S0103000_1, (Function1<? super List<Bitmap>, Unit>) arrayList, (ArrayList<Bitmap>) 8);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                UrlModel urlModel = ((LabelImageInfo) it.next()).image;
                if (urlModel != null && (urlList = urlModel.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.random(urlList, Random.Default)) != null && str.length() != 0) {
                    Lighten.load(str).loadBitmap(new DummyImageLoadListener() { // from class: X.08Z9
                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onFailed(Throwable th) {
                            aLambdaS287S0300000_13.invoke();
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCompleted(Bitmap bitmap) {
                            if (bitmap != null) {
                                arrayList.add(bitmap);
                            }
                            aLambdaS287S0300000_13.invoke();
                        }
                    });
                } else {
                    aLambdaS287S0300000_13.invoke();
                }
            }
        }
    }
}
