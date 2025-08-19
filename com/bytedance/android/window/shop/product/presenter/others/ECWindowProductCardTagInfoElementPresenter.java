package com.bytedance.android.window.shop.product.presenter.others;

import X.AbstractC609120No3;
import X.C357840Dtj;
import X.C596250NKa;
import X.C596390NKo;
import X.C611590Ns2;
import X.C612600Ntf;
import X.C613840Nvf;
import X.C613850Nvg;
import X.C613860Nvh;
import X.C613870Nvi;
import X.C613880Nvj;
import Y.ACListenerS27S0200000_14;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.window.base.repository.dto.WindowV2ProductItemDTO;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class ECWindowProductCardTagInfoElementPresenter extends AbstractC609120No3<WindowV2ProductItemVO> implements View.OnClickListener {
    public final List<C613840Nvf<? extends View>> g;
    public final Lazy h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowProductCardTagInfoElementPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.g = CollectionsKt__CollectionsKt.listOf((Object[]) new C613840Nvf[]{new C613840Nvf(ECDraweeView.class, R.id.hcg, R.layout.__res_0x7f0d0f28, 4, (C612600Ntf) C596390NKo.LIZ(C613860Nvh.class, getFragment(), AFLambdaS368S0000000_14.get$arr$(231)).LIZ(AFLambdaS311S0000000_14.get$arr$(491)), 0, 0, -2), new C613840Nvf(TextView.class, R.id.g6__res_0x7f0a3235, R.layout.__res_0x7f0d0f23, 1, (C612600Ntf) C596390NKo.LIZ(C613870Nvi.class, getFragment(), AFLambdaS368S0000000_14.get$arr$(232)).LIZ(AFLambdaS311S0000000_14.get$arr$(492)), 0, 0, -2), new C613840Nvf(TextView.class, R.id.g6__res_0x7f0a3236, R.layout.__res_0x7f0d0f29, 2, (C612600Ntf) C596390NKo.LIZ(C613880Nvj.class, getFragment(), AFLambdaS368S0000000_14.get$arr$(233)).LIZ(AFLambdaS311S0000000_14.get$arr$(493)), C596250NKa.LIZ(10), C596250NKa.LIZ(10), C596250NKa.LIZ(18))});
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 817));
    }

    @Override // X.AbstractC609120No3
    public final void LLJJL(WindowV2ProductItemVO windowV2ProductItemVO) {
        ECUrlModel eCUrlModelLIZIZ;
        FrameLayout.LayoutParams layoutParams;
        int iLIZIZ;
        int iLIZIZ2;
        int iLIZIZ3;
        int iLIZIZ4;
        View childAt;
        Object next;
        C613840Nvf c613840Nvf;
        if (!(windowV2ProductItemVO instanceof C611590Ns2)) {
            return;
        }
        List<WindowV2ProductItemDTO.WindowCardHeaderLabelInfo> list = ((C611590Ns2) windowV2ProductItemVO).f1897O;
        ViewGroup viewGroup = (ViewGroup) this.h.getValue();
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                ViewGroup viewGroup2 = (ViewGroup) this.h.getValue();
                if (viewGroup2 != null && (childAt = viewGroup2.getChildAt(i)) != null) {
                    Iterator<T> it = this.g.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((C613840Nvf) next).LIZIZ == childAt.getId()) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if ((next instanceof C613840Nvf) && (c613840Nvf = (C613840Nvf) next) != null) {
                        c613840Nvf.LJ.LIZIZ(childAt);
                    }
                }
            }
            ViewGroup viewGroup3 = (ViewGroup) this.h.getValue();
            if (viewGroup3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup3);
            }
        }
        Iterator<T> it2 = this.g.iterator();
        while (it2.hasNext()) {
            C613840Nvf c613840Nvf2 = (C613840Nvf) it2.next();
            if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
                Iterator<T> it3 = list.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        Integer numLJ = ((WindowV2ProductItemDTO.WindowCardHeaderLabelInfo) it3.next()).LJ();
                        int i2 = c613840Nvf2.LIZLLL;
                        if (numLJ != null && numLJ.intValue() == i2) {
                            if (Intrinsics.areEqual(c613840Nvf2.LIZ, TextView.class) && list != null) {
                                ArrayList arrayList = new ArrayList();
                                for (Object obj : list) {
                                    Integer numLJ2 = ((WindowV2ProductItemDTO.WindowCardHeaderLabelInfo) obj).LJ();
                                    int i3 = c613840Nvf2.LIZLLL;
                                    if (numLJ2 != null && numLJ2.intValue() == i3) {
                                        arrayList.add(obj);
                                    }
                                }
                                Iterator it4 = arrayList.iterator();
                                while (it4.hasNext()) {
                                    WindowV2ProductItemDTO.WindowCardHeaderLabelInfo windowCardHeaderLabelInfo = (WindowV2ProductItemDTO.WindowCardHeaderLabelInfo) it4.next();
                                    Intrinsics.checkNotNull(c613840Nvf2, "null cannot be cast to non-null type com.bytedance.android.window.shop.product.presenter.others.ECWindowProductCardTagInfoElementPresenter.TagParam<android.widget.TextView>");
                                    TextView textView = (TextView) c613840Nvf2.LJ.LIZ(new ALambdaS539S0200000_14(this, (ECWindowProductCardTagInfoElementPresenter) c613840Nvf2, (C613840Nvf<ECDraweeView>) 143));
                                    ViewGroup viewGroup4 = (ViewGroup) this.h.getValue();
                                    if (viewGroup4 != null) {
                                        viewGroup4.addView(textView);
                                    }
                                    ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                                    FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
                                    layoutParams3.width = -2;
                                    layoutParams3.height = c613840Nvf2.LJII;
                                    layoutParams3.leftMargin = c613840Nvf2.LJFF;
                                    layoutParams3.topMargin = c613840Nvf2.LJI;
                                    if (windowCardHeaderLabelInfo.LIZJ() == null) {
                                        textView.setVisibility(8);
                                    } else {
                                        textView.setText(windowCardHeaderLabelInfo.LIZJ());
                                        textView.setVisibility(0);
                                    }
                                }
                            }
                            if (Intrinsics.areEqual(c613840Nvf2.LIZ, ECDraweeView.class) && list != null) {
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj2 : list) {
                                    Integer numLJ3 = ((WindowV2ProductItemDTO.WindowCardHeaderLabelInfo) obj2).LJ();
                                    int i4 = c613840Nvf2.LIZLLL;
                                    if (numLJ3 != null && numLJ3.intValue() == i4) {
                                        arrayList2.add(obj2);
                                    }
                                }
                                Iterator it5 = arrayList2.iterator();
                                while (it5.hasNext()) {
                                    WindowV2ProductItemDTO.WindowCardHeaderLabelInfo windowCardHeaderLabelInfo2 = (WindowV2ProductItemDTO.WindowCardHeaderLabelInfo) it5.next();
                                    Intrinsics.checkNotNull(c613840Nvf2, "null cannot be cast to non-null type com.bytedance.android.window.shop.product.presenter.others.ECWindowProductCardTagInfoElementPresenter.TagParam<com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView>");
                                    GenericDraweeView genericDraweeView = (GenericDraweeView) c613840Nvf2.LJ.LIZ(new ALambdaS539S0200000_14(this, (ECWindowProductCardTagInfoElementPresenter) c613840Nvf2, (C613840Nvf<ECDraweeView>) 142));
                                    ViewGroup viewGroup5 = (ViewGroup) this.h.getValue();
                                    if (viewGroup5 != null) {
                                        viewGroup5.addView(genericDraweeView);
                                    }
                                    WindowV2ProductItemDTO.WindowCardHeaderLabelInfo.ImageLabel imageLabelLIZIZ = windowCardHeaderLabelInfo2.LIZIZ();
                                    if (imageLabelLIZIZ != null && (eCUrlModelLIZIZ = imageLabelLIZIZ.LIZIZ()) != null) {
                                        ViewGroup.LayoutParams layoutParams4 = genericDraweeView.getLayoutParams();
                                        if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams4) != null) {
                                            layoutParams.width = C357840Dtj.LIZIZ(Integer.valueOf(eCUrlModelLIZIZ.getWidth()));
                                            layoutParams.height = C357840Dtj.LIZIZ(Integer.valueOf(eCUrlModelLIZIZ.getHeight()));
                                            layoutParams.gravity = windowCardHeaderLabelInfo2.LIZIZ().LIZ();
                                            C613850Nvg c613850NvgLIZJ = imageLabelLIZIZ.LIZJ();
                                            if (c613850NvgLIZJ != null) {
                                                iLIZIZ = C357840Dtj.LIZIZ(Integer.valueOf(c613850NvgLIZJ.LIZIZ()));
                                            } else {
                                                iLIZIZ = 0;
                                            }
                                            layoutParams.leftMargin = iLIZIZ;
                                            C613850Nvg c613850NvgLIZJ2 = imageLabelLIZIZ.LIZJ();
                                            if (c613850NvgLIZJ2 != null) {
                                                iLIZIZ2 = C357840Dtj.LIZIZ(Integer.valueOf(c613850NvgLIZJ2.LIZLLL()));
                                            } else {
                                                iLIZIZ2 = 0;
                                            }
                                            layoutParams.topMargin = iLIZIZ2;
                                            C613850Nvg c613850NvgLIZJ3 = imageLabelLIZIZ.LIZJ();
                                            if (c613850NvgLIZJ3 != null) {
                                                iLIZIZ3 = C357840Dtj.LIZIZ(Integer.valueOf(c613850NvgLIZJ3.LIZJ()));
                                            } else {
                                                iLIZIZ3 = 0;
                                            }
                                            layoutParams.rightMargin = iLIZIZ3;
                                            C613850Nvg c613850NvgLIZJ4 = imageLabelLIZIZ.LIZJ();
                                            if (c613850NvgLIZJ4 != null) {
                                                iLIZIZ4 = C357840Dtj.LIZIZ(Integer.valueOf(c613850NvgLIZJ4.LIZ()));
                                            } else {
                                                iLIZIZ4 = 0;
                                            }
                                            layoutParams.bottomMargin = iLIZIZ4;
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(genericDraweeView, layoutParams);
                                        }
                                        ECFrescoHelper.bindImage(genericDraweeView, eCUrlModelLIZIZ);
                                        genericDraweeView.setVisibility(0);
                                        String strLIZLLL = windowCardHeaderLabelInfo2.LIZLLL();
                                        if (strLIZLLL != null && !StringsKt__StringsKt.isBlank(strLIZLLL)) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(genericDraweeView, new ACListenerS27S0200000_14(this, windowCardHeaderLabelInfo2, 15));
                                        } else {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(genericDraweeView, null);
                                            genericDraweeView.setClickable(false);
                                        }
                                    } else {
                                        genericDraweeView.setVisibility(8);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
