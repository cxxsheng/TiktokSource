package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils;

import X.C1230870i1i;
import X.C1230970i1s;
import X.C959310axi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.PaintDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.layer.LayerMaskService;
import com.ss.android.ugc.aweme.detail.layermask.ILayerMaskService;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment.ClickDescLayerMaskRelatedCommendExp;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.floatview.FloatViewLayout;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class UtilsKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(343));

    public static final float LIZ(float f) {
        return UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), f);
    }

    public static final C959310axi LIZJ(FloatViewLayout view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int i = view.getLayoutParams().width;
        int i2 = view.getLayoutParams().height;
        if (i > i2) {
            return new C959310axi(i, i2);
        }
        return new C959310axi(i2, i);
    }

    public static final void LJFF(FloatViewLayout floatWindow) {
        Intrinsics.checkNotNullParameter(floatWindow, "floatWindow");
        ViewGroup.LayoutParams layoutParams = floatWindow.getLayoutParams();
        int i = layoutParams.width;
        int i2 = layoutParams.height;
        floatWindow.getLayoutParams().height = Math.min(i, i2);
        floatWindow.getLayoutParams().width = Math.max(i, i2);
    }

    public static final void LJI(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        LJII(-1, i, view);
    }

    public static final void LJIIIIZZ(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        LJII(i, -1, view);
    }

    public static final void LIZLLL(final View view, final Function1<? super View, Unit> block) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.01cz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                block.invoke(view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, float[]] */
    /* JADX WARN: Type inference failed for: r0v23, types: [T, float[]] */
    public static final void LJ(Window window, View view) {
        float fFloatValue;
        float fFloatValue2;
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(view, "view");
        int measuredHeight = view.getMeasuredHeight();
        C1230870i1i c1230870i1iLIZJ = ClickDescLayerMaskRelatedCommendExp.LIZJ();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        float[] fArrLJFF = c1230870i1iLIZJ.LJFF();
        T t2 = fArrLJFF;
        if (fArrLJFF == null) {
            t2 = new float[]{0.0f, 0.0f, 0.74f, 1.0f, 1.0f};
        }
        objectRef.element = t2;
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        float[] fArrLJII = c1230870i1iLIZJ.LJII();
        T t3 = fArrLJII;
        if (fArrLJII == null) {
            t3 = new float[]{0.0f, 0.2f, 0.8f, 0.9f, 1.0f};
        }
        objectRef2.element = t3;
        Float fLJIIJ = c1230870i1iLIZJ.LJIIJ();
        if (fLJIIJ != null) {
            fFloatValue = fLJIIJ.floatValue();
        } else {
            fFloatValue = 0.36f;
        }
        float screenHeight = measuredHeight / ScreenUtil.INSTANCE.getScreenHeight();
        Float fLJJII = c1230870i1iLIZJ.LJJII();
        if (fLJJII != null) {
            fFloatValue2 = fLJJII.floatValue();
        } else {
            fFloatValue2 = 0.3f;
        }
        if (screenHeight > fFloatValue2) {
            float[] fArrLJ = c1230870i1iLIZJ.LJ();
            T t4 = fArrLJ;
            if (fArrLJ == null) {
                t4 = new float[]{0.0f, 0.0f, 0.64f, 0.95f, 1.0f};
            }
            objectRef.element = t4;
            float[] fArrLJI = c1230870i1iLIZJ.LJI();
            T t5 = fArrLJI;
            if (fArrLJI == null) {
                t5 = new float[]{0.0f, 0.2f, 0.7f, 0.9f, 1.0f};
            }
            objectRef2.element = t5;
            Float fLJIIIZ = c1230870i1iLIZJ.LJIIIZ();
            if (fLJIIIZ != null) {
                fFloatValue = fLJIIIZ.floatValue();
            } else {
                fFloatValue = 0.3f;
            }
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._32s_res_0x7f0ac2e5);
        if (textView != null) {
            textView.setShadowLayer(1.0f, 0.0f, 1.0f, Color.argb((int) (255 * fFloatValue), 0, 0, 0));
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content);
        if (textView2 != null) {
            textView2.setShadowLayer(1.0f, 0.0f, 1.0f, Color.argb((int) (fFloatValue * 255), 0, 0, 0));
        }
        if (((float[]) objectRef.element).length != ((float[]) objectRef2.element).length) {
            objectRef.element = new float[]{0.0f, 0.0f, 0.74f, 1.0f, 1.0f};
            objectRef2.element = new float[]{0.0f, 0.2f, 0.8f, 0.9f, 1.0f};
            Ensure.ensureNotReachHere("layerMask:gradientAlpha.size != gradientPosition.size");
        }
        PaintDrawable paintDrawable = new PaintDrawable();
        paintDrawable.setShape(new RectShape());
        paintDrawable.setShaderFactory(new ShapeDrawable.ShaderFactory() { // from class: X.0WnJ
            @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
            public final Shader resize(int i, int i2) {
                float f = i2;
                float[] fArr = objectRef.element;
                ArrayList arrayList = new ArrayList(fArr.length);
                for (float f2 : fArr) {
                    arrayList.add(Integer.valueOf(Color.argb((int) (f2 * 255), 0, 0, 0)));
                }
                return new LinearGradient(0.0f, 0.0f, 0.0f, f, CollectionsKt___CollectionsKt.toIntArray(arrayList), objectRef2.element, Shader.TileMode.CLAMP);
            }
        });
        window.setBackgroundDrawable(paintDrawable);
    }

    public static final void LJII(int i, int i2, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (i < 0 && i2 < 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        if (i >= 0) {
            layoutParams.width = i;
        }
        if (i2 >= 0) {
            layoutParams.height = i2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public static void LIZIZ(Fragment fragment, Aweme aweme, String eventType, String fromGroupId) {
        ILayerMaskService layerMaskService;
        String aid;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(fromGroupId, "fromGroupId");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILayerMaskService.class, false);
        if (serviceFromMap != null) {
            layerMaskService = (ILayerMaskService) serviceFromMap;
        } else {
            layerMaskService = new LayerMaskService();
        }
        Class<? extends FragmentActivity> layerMaskDetailActivity = layerMaskService.getLayerMaskDetailActivity();
        Context context = fragment.getContext();
        if (layerMaskDetailActivity != null && context != null) {
            C1230970i1s.LIZIZ(layerMaskDetailActivity, fragment);
            Intent intent = new Intent(context, layerMaskDetailActivity);
            Activity activity = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (aid == null) {
                aid = "";
            }
            intent.putExtra("id", aid);
            intent.putExtra("previous_page", "");
            String str = "recommend_page";
            if (!StringUtilsKt.isNonNullOrEmpty(eventType)) {
                eventType = "recommend_page";
            }
            if (context instanceof FragmentActivity) {
                activity = (Activity) context;
            }
            if (DetailPagePanelProxy.LJ(activity)) {
                intent.putExtra("extra_disable_vertical_view_pager_scroll", true);
            } else {
                str = eventType;
            }
            intent.putExtra("refer", str);
            intent.putExtra("enter_from", str);
            intent.putExtra("enable_slides_related", false);
            intent.putExtra("from_group_id", fromGroupId);
            intent.putExtra("video_current_position", 0L);
            intent.putExtra("photos_position", 0);
            intent.putExtra("recommend_rank", -1);
            fragment.startActivity(intent);
        }
    }
}
