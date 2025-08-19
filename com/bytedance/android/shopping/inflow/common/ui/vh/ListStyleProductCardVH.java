package com.bytedance.android.shopping.inflow.common.ui.vh;

import X.C03U0;
import X.C0BPH;
import X.C0DQ7;
import X.C0DQ8;
import X.C0DQ9;
import X.C0DQB;
import X.C0DQE;
import X.C2237208it;
import X.C2237308iu;
import X.C337620D5h;
import X.C347140DcT;
import X.C357840Dtj;
import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.inflow.cardui.productv2.live.ProductListCardLive;
import com.bytedance.android.shopping.inflow.cardui.productv2.price.ProductListCardPrice;
import com.bytedance.android.shopping.inflow.common.recycler.FeedCardProductGlobalRecycler;
import com.bytedance.android.shopping.inflow.common.viewmodel.InFeedListStyleCardViewModel;
import com.bytedance.android.shopping.widget.PriceView;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONException;

/* loaded from: classes53.dex */
public final class ListStyleProductCardVH extends JediSimpleViewHolder<C0DQ9> implements View.OnClickListener {
    public final C0DQ8 a;
    public final Lazy b;
    public C0DQ9 c;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.a.b.b;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            h2(this, view);
        } else {
            OperateMonitor.onClick(view, ListStyleProductCardVH.class.getName());
            h2(this, view);
        }
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(C0DQ9 c0dq9) {
        String strLIZ;
        C0DQ9 item = c0dq9;
        Intrinsics.checkNotNullParameter(item, "item");
        this.c = item;
        C0DQ7 c0dq7LIZIZ = item.LIZIZ();
        if (c0dq7LIZIZ != null) {
            ECFrescoHelper.bindImage(this.a.getProductHeadView(), c0dq7LIZIZ.LIZ());
            if (c0dq7LIZIZ.LJIIJJI() != null) {
                ArrayList arrayList = new ArrayList();
                List<C2237308iu> listLIZIZ = c0dq7LIZIZ.LIZIZ();
                if (listLIZIZ != null) {
                    Iterator<T> it = listLIZIZ.iterator();
                    while (it.hasNext()) {
                        ECUrlModel eCUrlModelLIZLLL = ((C2237308iu) it.next()).LIZLLL();
                        if (eCUrlModelLIZLLL != null) {
                            arrayList.add(eCUrlModelLIZLLL);
                        }
                    }
                }
                this.a.getProductTitleView().LIZ(new C03U0(arrayList, c0dq7LIZIZ.LJIIJJI()));
            }
            String str = "";
            if (c0dq7LIZIZ.LJI() != null) {
                String strLIZ2 = c0dq7LIZIZ.LJI().LIZ();
                if (strLIZ2 != null) {
                    this.a.getProductRecReasonView().LIZ(new C2237208it("", "", strLIZ2));
                }
            } else if (c0dq7LIZIZ.LJIIJ() != null) {
                ArrayList arrayList2 = new ArrayList();
                int i = 0;
                for (Object obj : c0dq7LIZIZ.LJIIJ()) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C2237308iu c2237308iu = (C2237308iu) obj;
                    Integer numLJ = c2237308iu.LJ();
                    if (numLJ != null && numLJ.intValue() == 12 && (strLIZ = c2237308iu.LIZ()) != null) {
                        arrayList2.add(strLIZ);
                    }
                    i = i2;
                }
                if (arrayList2.size() == 1) {
                    this.a.getProductRecReasonView().LIZ(new C2237208it((String) arrayList2.get(0), "", ""));
                }
                if (arrayList2.size() == 2) {
                    this.a.getProductRecReasonView().LIZ(new C2237208it((String) arrayList2.get(0), (String) arrayList2.get(1), ""));
                }
            }
            if (c0dq7LIZIZ.LIZLLL() != null && c0dq7LIZIZ.LJIIIIZZ() != null) {
                List<C2237308iu> listLJIIJ = c0dq7LIZIZ.LJIIJ();
                if (listLJIIJ != null) {
                    Iterator<T> it2 = listLJIIJ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        C2237308iu c2237308iu2 = (C2237308iu) it2.next();
                        Integer numLJ2 = c2237308iu2.LJ();
                        if (numLJ2 != null && numLJ2.intValue() == 10) {
                            String strLIZ3 = c2237308iu2.LIZ();
                            if (strLIZ3 != null) {
                                str = strLIZ3;
                            }
                        }
                    }
                }
                ProductListCardPrice productPriceView = this.a.getProductPriceView();
                C0DQB c0dqb = new C0DQB(c0dq7LIZIZ.LIZLLL(), str, c0dq7LIZIZ.LJIIIIZZ().longValue());
                productPriceView.getClass();
                ConstraintLayout constraintLayout = productPriceView.c;
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(0);
                }
                PriceView priceView = productPriceView.b;
                if (priceView != null) {
                    priceView.setVisibility(0);
                }
                TextView textView = productPriceView.e;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                Long lLIZLLL = c0dqb.LIZ.LIZLLL();
                if (lLIZLLL != null) {
                    long jLongValue = lLIZLLL.longValue();
                    PriceView priceView2 = productPriceView.a;
                    if (priceView2 != null) {
                        priceView2.setPriceText(C347140DcT.LJ(jLongValue));
                    }
                }
                if (C337620D5h.LIZJ(c0dqb.LIZIZ)) {
                    TextView textView2 = productPriceView.d;
                    if (textView2 != null) {
                        textView2.setText(c0dqb.LIZIZ);
                    }
                    PriceView priceView3 = productPriceView.b;
                    if (priceView3 != null) {
                        priceView3.setVisibility(8);
                    }
                } else {
                    ConstraintLayout constraintLayout2 = productPriceView.c;
                    if (constraintLayout2 != null) {
                        constraintLayout2.setVisibility(8);
                    }
                    Long lLIZJ = c0dqb.LIZ.LIZJ();
                    if (lLIZJ != null) {
                        long jLongValue2 = lLIZJ.longValue();
                        if (((int) jLongValue2) != 0) {
                            PriceView priceView4 = productPriceView.b;
                            if (priceView4 != null) {
                                priceView4.setPriceText(C347140DcT.LJ(jLongValue2));
                            }
                        } else {
                            PriceView priceView5 = productPriceView.b;
                            if (priceView5 != null) {
                                priceView5.setVisibility(8);
                            }
                        }
                    }
                }
                if (c0dqb.LIZJ > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("已售");
                    sb.append(c0dqb.LIZJ / 10000);
                    sb.append("万+");
                    productPriceView.f = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("已售");
                    sb2.append(c0dqb.LIZJ);
                    sb2.append((char) 20214);
                    productPriceView.f = StringBuilderCache.release(sb2);
                }
                TextView textView3 = productPriceView.e;
                if (textView3 != null) {
                    textView3.setText(productPriceView.f);
                }
                PriceView priceView6 = productPriceView.b;
                if (priceView6 != null && productPriceView.c != null) {
                    ViewGroup.LayoutParams layoutParams = null;
                    if (priceView6.getVisibility() == 0) {
                        TextView textView4 = productPriceView.e;
                        if (textView4 != null) {
                            Context context = productPriceView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            textView4.setPadding(DimensUtilKt.dp2Px(context, 9.0f), 0, 0, 0);
                        }
                        TextView textView5 = productPriceView.e;
                        if (textView5 != null) {
                            layoutParams = textView5.getLayoutParams();
                        }
                        productPriceView.setGravity(80);
                        productPriceView.setOrientation(0);
                        TextView textView6 = productPriceView.e;
                        if (textView6 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView6, layoutParams);
                        }
                    } else if (productPriceView.c.getVisibility() == 0) {
                        TextView textView7 = productPriceView.e;
                        if (textView7 != null) {
                            Context context2 = productPriceView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            int iDp2Px = DimensUtilKt.dp2Px(context2, 4.0f);
                            Context context3 = productPriceView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                            textView7.setPadding(iDp2Px, DimensUtilKt.dp2Px(context3, 2.0f), 0, 0);
                        }
                        TextView textView8 = productPriceView.e;
                        if (textView8 != null) {
                            layoutParams = textView8.getLayoutParams();
                        }
                        productPriceView.setGravity(16);
                        productPriceView.setOrientation(0);
                        TextView textView9 = productPriceView.e;
                        if (textView9 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView9, layoutParams);
                        }
                    } else {
                        TextView textView10 = productPriceView.e;
                        if (textView10 != null) {
                            Context context4 = productPriceView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                            textView10.setPadding(DimensUtilKt.dp2Px(context4, 9.0f), 0, 0, 0);
                        }
                        TextView textView11 = productPriceView.e;
                        if (textView11 != null) {
                            layoutParams = textView11.getLayoutParams();
                        }
                        productPriceView.setGravity(80);
                        productPriceView.setOrientation(0);
                        TextView textView12 = productPriceView.e;
                        if (textView12 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView12, layoutParams);
                        }
                    }
                }
            }
        }
        if (item.LIZLLL() != null && item.LIZLLL().isLive()) {
            if (item.LIZLLL().getAvatar() != null && item.LIZLLL().getName() != null) {
                this.a.getProductLiveView().setVisibility(0);
                ProductListCardLive productLiveView = this.a.getProductLiveView();
                C0DQE c0dqe = new C0DQE(item.LIZLLL().getAvatar(), item.LIZLLL().getName());
                productLiveView.getClass();
                ECFrescoHelper.bindImage(productLiveView.a, c0dqe.LIZ);
                productLiveView.b.setText(c0dqe.LIZIZ);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                SpannableString spannableString = new SpannableString("  |  直播中");
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE496A"));
                ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33FE496A"));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, 0, spannableString.length(), 33);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan2, 2, 3, 33);
                spannableStringBuilder.append((CharSequence) spannableString);
                productLiveView.c.setText(spannableStringBuilder);
            }
        } else {
            this.a.getProductLiveView().setVisibility(8);
        }
        C0DQ8 c0dq8 = this.a;
        if (c0dq8.e.getVisibility() == 8) {
            ViewGroup.LayoutParams layoutParams2 = c0dq8.d.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams.setMargins(0, 0, 0, C357840Dtj.LIZIZ(9));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0dq8.d, marginLayoutParams);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListStyleProductCardVH(C0DQ8 productCard, FeedCardProductGlobalRecycler productCardRecycler) {
        super(productCard);
        Intrinsics.checkNotNullParameter(productCard, "productCard");
        Intrinsics.checkNotNullParameter(productCardRecycler, "productCardRecycler");
        this.a = productCard;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(InFeedListStyleCardViewModel.class);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(this, orCreateKotlinClass, orCreateKotlinClass, 37));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productCard, this);
        productCard.getProductRecReasonView().setTextViewRecycler(productCardRecycler.LIZ());
        productCard.getProductRecReasonView().setServiceLabelRecycler((C0BPH) productCardRecycler.LJFF.getValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void h2(com.bytedance.android.shopping.inflow.common.ui.vh.ListStyleProductCardVH r68, android.view.View r69) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.inflow.common.ui.vh.ListStyleProductCardVH.h2(com.bytedance.android.shopping.inflow.common.ui.vh.ListStyleProductCardVH, android.view.View):void");
    }
}
