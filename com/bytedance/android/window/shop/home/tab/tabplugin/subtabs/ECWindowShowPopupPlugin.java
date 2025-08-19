package com.bytedance.android.window.shop.home.tab.tabplugin.subtabs;

import X.AbstractC615220Nxt;
import X.AbstractC615260Nxx;
import X.AbstractC615340Ny5;
import X.C0A9D;
import X.C612140Nsv;
import X.C612280Nt9;
import X.C612290NtA;
import X.C612340NtF;
import X.C615120Nxj;
import X.C615130Nxk;
import X.C615190Nxq;
import X.C615210Nxs;
import X.C615230Nxu;
import X.C615240Nxv;
import X.C615250Nxw;
import X.C615350Ny6;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin;
import com.bytedance.android.window.shop.widget.popup.WindowPopupContentGroup;
import com.bytedance.android.window.shop.widget.popup.WindowPopupWindowManager;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECWindowShowPopupPlugin extends ECWindowJsbPlugin {
    public final String b;
    public final ViewGroup c;
    public final LifecycleOwner d;
    public final ViewGroup e;

    @Override // com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin
    public final List<C612140Nsv> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new C612140Nsv("ecom.window.popup", new ECWindowShowPopupPlugin$createJsbActions$1(this)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.ArrayList] */
    public final void onReceivePopupEvent(JSONObject jSONObject) {
        C612280Nt9 c612280Nt9;
        C615250Nxw c615250Nxw;
        List<C615130Nxk> listLIZ;
        ?? EmptyList;
        final ?? actions;
        Disposable c612340NtF;
        if (!ECWindowJsbPlugin.LJI(this.b, jSONObject)) {
            return;
        }
        View viewFindViewWithTag = this.e.findViewWithTag(jSONObject.optString("target"));
        if (viewFindViewWithTag == null) {
            viewFindViewWithTag = this.c;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("popup");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        C612290NtA c612290NtA = WindowPopupWindowManager.PopupPosition.Companion;
        String strOptString = jSONObject.optString("position");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        c612290NtA.getClass();
        WindowPopupWindowManager.PopupPosition popupPosition = WindowPopupWindowManager.PopupPosition.map.get(strOptString);
        if (popupPosition == null || (c612280Nt9 = (C612280Nt9) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject), C612280Nt9.class)) == null) {
            return;
        }
        C615130Nxk c615130NxkLIZIZ = c612280Nt9.LIZIZ();
        AbstractC615220Nxt<?> abstractC615220NxtLIZIZ = null;
        if (c615130NxkLIZIZ != null) {
            abstractC615220NxtLIZIZ = c615130NxkLIZIZ.LIZIZ();
        }
        if ((abstractC615220NxtLIZIZ instanceof C615250Nxw) && (c615250Nxw = (C615250Nxw) abstractC615220NxtLIZIZ) != null && (listLIZ = c612280Nt9.LIZ()) != null) {
            ArrayList arrayList = new ArrayList();
            for (C615130Nxk c615130Nxk : listLIZ) {
                List<C0A9D> listLIZ2 = c615130Nxk.LIZ();
                if (listLIZ2 != null) {
                    actions = new ArrayList();
                    Iterator it = listLIZ2.iterator();
                    while (it.hasNext()) {
                        AbstractC615340Ny5 abstractC615340Ny5LIZ = C615350Ny6.LIZ((C0A9D) it.next());
                        if (abstractC615340Ny5LIZ != null) {
                            actions.add(abstractC615340Ny5LIZ);
                        }
                    }
                } else {
                    actions = CollectionsKt__CollectionsKt.emptyList();
                }
                AbstractC615220Nxt<?> abstractC615220NxtLIZIZ2 = c615130Nxk.LIZIZ();
                Intrinsics.checkNotNullParameter(actions, "actions");
                if (abstractC615220NxtLIZIZ2 != null) {
                    if (abstractC615220NxtLIZIZ2 instanceof C615120Nxj) {
                        c612340NtF = new C612340NtF((C615120Nxj) abstractC615220NxtLIZIZ2);
                    } else if (abstractC615220NxtLIZIZ2 instanceof C615240Nxv) {
                        c612340NtF = new C615190Nxq(actions, (C615240Nxv) abstractC615220NxtLIZIZ2);
                    } else if (abstractC615220NxtLIZIZ2 instanceof C615230Nxu) {
                        final C615230Nxu c615230Nxu = (C615230Nxu) abstractC615220NxtLIZIZ2;
                        c612340NtF = new AbstractC615260Nxx<C615210Nxs, C615230Nxu, GenericDraweeView>(actions, c615230Nxu) { // from class: X.0Nxp
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.AbstractC615260Nxx
                            public final View LIZ(Context context) {
                                Intrinsics.checkNotNullParameter(context, "context");
                                SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
                                GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
                                float[] fArrLIZIZ = this.b.LIZLLL.LIZIZ();
                                ArrayList arrayList2 = new ArrayList(8);
                                int i = 0;
                                do {
                                    arrayList2.add(Float.valueOf(DimensUtilKt.getDpFloat(Float.valueOf(fArrLIZIZ[i]))));
                                    i++;
                                } while (i < 8);
                                hierarchy.setRoundingParams(RoundingParams.fromCornersRadii(CollectionsKt___CollectionsKt.toFloatArray(arrayList2)));
                                simpleDraweeView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
                                ECFrescoHelper.bindImage(simpleDraweeView, ((C615210Nxs) this.b.LJ).LIZ);
                                return simpleDraweeView;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(actions, c615230Nxu);
                                Intrinsics.checkNotNullParameter(actions, "action");
                                Intrinsics.checkNotNullParameter(c615230Nxu, "imageConfig");
                            }
                        };
                    } else if (!(abstractC615220NxtLIZIZ2 instanceof C615250Nxw)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    arrayList.add(c612340NtF);
                }
            }
            List<C0A9D> listLIZ3 = c612280Nt9.LIZIZ().LIZ();
            if (listLIZ3 != null) {
                EmptyList = new ArrayList();
                Iterator it2 = listLIZ3.iterator();
                while (it2.hasNext()) {
                    AbstractC615340Ny5 abstractC615340Ny5LIZ2 = C615350Ny6.LIZ((C0A9D) it2.next());
                    if (abstractC615340Ny5LIZ2 != null) {
                        EmptyList.add(abstractC615340Ny5LIZ2);
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            WindowPopupWindowManager.LIZ(viewFindViewWithTag, new WindowPopupContentGroup(EmptyList, c615250Nxw, arrayList), this.d, popupPosition);
        }
    }

    public ECWindowShowPopupPlugin(ViewGroup rootView, LifecycleOwner lifecycleOwner, String secAuthorId) {
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.b = secAuthorId;
        this.c = rootView;
        this.d = lifecycleOwner;
        ViewParent parent = rootView.getParent();
        while (parent instanceof ViewGroup) {
            rootView = (ViewGroup) parent;
            ViewParent parent2 = rootView.getParent();
            if (!(parent2 instanceof ViewGroup) || (parent = (ViewGroup) parent2) == null || Intrinsics.areEqual(parent, rootView)) {
                break;
            }
        }
        this.e = rootView;
    }
}
