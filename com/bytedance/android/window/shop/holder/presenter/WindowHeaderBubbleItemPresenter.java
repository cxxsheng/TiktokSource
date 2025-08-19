package com.bytedance.android.window.shop.holder.presenter;

import X.C0DU9;
import X.C357840Dtj;
import X.C610080Npb;
import X.C612510NtW;
import X.C615860Nyv;
import X.C615880Nyx;
import X.C617270O2w;
import X.InterfaceC615970Nz6;
import Y.ACListenerS5S0300000_3;
import Y.AObjectS152S0100000_14;
import android.animation.AnimatorSet;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.utils.UrlBuilderV2;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.android.window.shop.holder.presenter.WindowHeaderBubbleItemPresenter;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.repository.dto.BubbleTypes;
import com.bytedance.android.window.shop.widget.WindowHeadBubbleBaseCard;
import com.bytedance.android.window.shop.widget.WindowHeadBubbleDoubleCard;
import com.bytedance.android.window.shop.widget.WindowHeadBubbleSingleCard;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class WindowHeaderBubbleItemPresenter extends ECWindowHolderBaseFragmentPresenter {
    public final AObjectS152S0100000_14 d;
    public final Lazy e;
    public LinearLayout f;
    public C617270O2w g;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        LLJJL().y.removeObserver(this.d);
        C617270O2w c617270O2w = this.g;
        if (c617270O2w != null && !c617270O2w.LJIIJ) {
            c617270O2w.getContentView().setVisibility(8);
            InterfaceC615970Nz6 interfaceC615970Nz6 = c617270O2w.LJI;
            if (interfaceC615970Nz6 != null) {
                interfaceC615970Nz6.onDismiss();
            }
            AnimatorSet animatorSet = c617270O2w.LJIIIZ;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
            }
            AnimatorSet animatorSet2 = c617270O2w.LJIIIZ;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            c617270O2w.LJIIIZ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c617270O2w);
            TimonTransmit.android_view_View_removeCallbacks(c617270O2w.getContentView(), c617270O2w.LJIIJJI);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowHeaderBubbleItemPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.d = new AObjectS152S0100000_14(this, 283);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 603));
    }

    public final void LLJZ(String str) {
        if (str == null) {
            return;
        }
        UrlBuilderV2 urlBuilderV2 = new UrlBuilderV2(str);
        urlBuilderV2.addOrReplaceParam("meta_info", BtmExtKt.toJSONObject(LLJJL().dl1()));
        urlBuilderV2.addOrReplaceParam("shop_source_data", ECHybridGsonUtilKt.toJSONString(LLJJL().cl1()));
        ECRouterService.INSTANCE.openSchema(getQContext().context(), urlBuilderV2.build());
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) throws Throwable {
        C610080Npb c610080Npb;
        ECUrlModel eCUrlModel;
        ECUrlModel eCUrlModel2;
        ECUrlModel eCUrlModel3;
        ECUrlModel eCUrlModel4;
        String string;
        C615880Nyx c615880Nyx;
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) view;
        this.f = linearLayout;
        LinearLayout linearLayout2 = null;
        String string2 = null;
        LinearLayout linearLayout3 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayout");
            linearLayout = null;
        }
        linearLayout.setOrientation(0);
        if ((qModel instanceof C610080Npb) && (c610080Npb = (C610080Npb) qModel) != null) {
            LinearLayout linearLayout4 = this.f;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearLayout");
                linearLayout4 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout4);
            List<C615860Nyv> list = c610080Npb.j;
            if (list != null && !list.isEmpty() && !LLJJL().i.isCroppedStyle()) {
                int size = list.size();
                if (size != 1) {
                    if (size != 2) {
                        if (size != 3) {
                            RecyclerView recyclerView = new RecyclerView(getQContext().context());
                            recyclerView.setAdapter(new C615880Nyx());
                            recyclerView.setLayoutManager(new LinearLayoutManager(getQContext().context(), 0, false));
                            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Sh
                                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                                    Intrinsics.checkNotNullParameter(view2, "view");
                                    Intrinsics.checkNotNullParameter(parent, "parent");
                                    Intrinsics.checkNotNullParameter(state, "state");
                                    super.getItemOffsets(outRect, view2, parent, state);
                                    outRect.right = C357840Dtj.LIZIZ(8);
                                }
                            });
                            RecyclerView.Adapter adapter = recyclerView.getAdapter();
                            if ((adapter instanceof C615880Nyx) && (c615880Nyx = (C615880Nyx) adapter) != null) {
                                ALambdaS898S0100000_14 aLambdaS898S0100000_14 = new ALambdaS898S0100000_14(this, 416);
                                ALambdaS951S0100000_14 aLambdaS951S0100000_14 = new ALambdaS951S0100000_14(this, 45);
                                WindowHeaderBubbleItemPresenter$addMoreThanThreeBubble$4 windowHeaderBubbleItemPresenter$addMoreThanThreeBubble$4 = new WindowHeaderBubbleItemPresenter$addMoreThanThreeBubble$4(this);
                                ((ArrayList) c615880Nyx.a).clear();
                                c615880Nyx.b = aLambdaS898S0100000_14;
                                c615880Nyx.c = aLambdaS951S0100000_14;
                                c615880Nyx.d = windowHeaderBubbleItemPresenter$addMoreThanThreeBubble$4;
                                c615880Nyx.notifyDataSetChanged();
                                ((ArrayList) c615880Nyx.a).addAll(list);
                                c615880Nyx.notifyItemRangeInserted(0, list.size());
                            }
                            LinearLayout linearLayout5 = this.f;
                            if (linearLayout5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("linearLayout");
                                linearLayout5 = null;
                            }
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                            layoutParams.setMargins(C357840Dtj.LIZIZ(12), 0, 0, 0);
                            linearLayout5.addView(recyclerView, layoutParams);
                        } else {
                            ConstraintLayout constraintLayout = new ConstraintLayout(getQContext().context());
                            constraintLayout.setId(R.id.ha_);
                            SceneContextHookUtil.setViewInvokePoint(constraintLayout, "com.bytedance.android.window.shop.holder.presenter.WindowHeaderBubbleItemPresenter.addTripleBubble()");
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getQContext().context()), R.layout.__res_0x7f0d0ef6, null, false);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.android.window.shop.widget.WindowHeadBubbleBaseCard");
                            WindowHeadBubbleBaseCard windowHeadBubbleBaseCard = (WindowHeadBubbleBaseCard) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                            windowHeadBubbleBaseCard.setId(R.id.hbd);
                            SceneContextHookUtil.setViewInvokePoint(windowHeadBubbleBaseCard, "com.bytedance.android.window.shop.holder.presenter.WindowHeaderBubbleItemPresenter.addTripleBubble()");
                            C615860Nyv c615860Nyv = (C615860Nyv) CollectionsKt___CollectionsKt.getOrNull(list, 0);
                            if (c615860Nyv != null) {
                                windowHeadBubbleBaseCard.D1(c615860Nyv, new ALambdaS898S0100000_14(this, 418), new ALambdaS951S0100000_14(this, 47), new WindowHeaderBubbleItemPresenter$addTripleBubble$1$3(this), 1);
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getQContext().context()), R.layout.__res_0x7f0d0ef6, null, false);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "null cannot be cast to non-null type com.bytedance.android.window.shop.widget.WindowHeadBubbleBaseCard");
                            WindowHeadBubbleBaseCard windowHeadBubbleBaseCard2 = (WindowHeadBubbleBaseCard) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
                            windowHeadBubbleBaseCard2.setId(R.id.hbl);
                            SceneContextHookUtil.setViewInvokePoint(windowHeadBubbleBaseCard2, "com.bytedance.android.window.shop.holder.presenter.WindowHeaderBubbleItemPresenter.addTripleBubble()");
                            C615860Nyv c615860Nyv2 = (C615860Nyv) CollectionsKt___CollectionsKt.getOrNull(list, 1);
                            if (c615860Nyv2 != null) {
                                windowHeadBubbleBaseCard2.D1(c615860Nyv2, new ALambdaS898S0100000_14(this, 419), new ALambdaS951S0100000_14(this, 48), new WindowHeaderBubbleItemPresenter$addTripleBubble$2$3(this), 2);
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getQContext().context()), R.layout.__res_0x7f0d0ef6, null, false);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "null cannot be cast to non-null type com.bytedance.android.window.shop.widget.WindowHeadBubbleBaseCard");
                            WindowHeadBubbleBaseCard windowHeadBubbleBaseCard3 = (WindowHeadBubbleBaseCard) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3;
                            windowHeadBubbleBaseCard3.setId(R.id.hbj);
                            SceneContextHookUtil.setViewInvokePoint(windowHeadBubbleBaseCard3, "com.bytedance.android.window.shop.holder.presenter.WindowHeaderBubbleItemPresenter.addTripleBubble()");
                            C615860Nyv c615860Nyv3 = (C615860Nyv) CollectionsKt___CollectionsKt.getOrNull(list, 2);
                            if (c615860Nyv3 != null) {
                                windowHeadBubbleBaseCard3.D1(c615860Nyv3, new ALambdaS898S0100000_14(this, 420), new ALambdaS951S0100000_14(this, 49), new WindowHeaderBubbleItemPresenter$addTripleBubble$3$3(this), 3);
                            }
                            int iLIZIZ = (C612510NtW.LIZ - C357840Dtj.LIZIZ(56)) / 3;
                            ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(iLIZIZ, -2);
                            layoutParams2.leftToLeft = R.id.ha_;
                            constraintLayout.addView(windowHeadBubbleBaseCard, layoutParams2);
                            ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(iLIZIZ, -2);
                            layoutParams3.rightToRight = R.id.ha_;
                            constraintLayout.addView(windowHeadBubbleBaseCard3, layoutParams3);
                            ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(iLIZIZ, -2);
                            layoutParams4.rightToLeft = R.id.hbj;
                            layoutParams4.leftToRight = R.id.hbd;
                            constraintLayout.addView(windowHeadBubbleBaseCard2, layoutParams4);
                            LinearLayout linearLayout6 = this.f;
                            ViewGroup viewGroup = linearLayout6;
                            if (linearLayout6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("linearLayout");
                                viewGroup = null;
                            }
                            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
                            layoutParams5.setMargins(C357840Dtj.LIZIZ(14), 0, C357840Dtj.LIZIZ(14), 0);
                            viewGroup.addView(constraintLayout, layoutParams5);
                        }
                    } else {
                        LinearLayout linearLayout7 = new LinearLayout(getQContext().context());
                        linearLayout7.setId(R.id.ha_);
                        SceneContextHookUtil.setViewInvokePoint(linearLayout7, "com.bytedance.android.window.shop.holder.presenter.WindowHeaderBubbleItemPresenter.addDoubleBubble()");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getQContext().context()), R.layout.__res_0x7f0d0ef7, null, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "null cannot be cast to non-null type com.bytedance.android.window.shop.widget.WindowHeadBubbleDoubleCard");
                        WindowHeadBubbleDoubleCard windowHeadBubbleDoubleCard = (WindowHeadBubbleDoubleCard) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4;
                        windowHeadBubbleDoubleCard.setId(R.id.hbd);
                        SceneContextHookUtil.setViewInvokePoint(windowHeadBubbleDoubleCard, "com.bytedance.android.window.shop.holder.presenter.WindowHeaderBubbleItemPresenter.addDoubleBubble()");
                        C615860Nyv c615860Nyv4 = (C615860Nyv) CollectionsKt___CollectionsKt.getOrNull(list, 0);
                        if (c615860Nyv4 != null) {
                            windowHeadBubbleDoubleCard.D1(c615860Nyv4, new ALambdaS898S0100000_14(this, 414), new ALambdaS951S0100000_14(this, 43), new WindowHeaderBubbleItemPresenter$addDoubleBubble$1$3(this), 1);
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getQContext().context()), R.layout.__res_0x7f0d0ef7, null, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, "null cannot be cast to non-null type com.bytedance.android.window.shop.widget.WindowHeadBubbleDoubleCard");
                        WindowHeadBubbleDoubleCard windowHeadBubbleDoubleCard2 = (WindowHeadBubbleDoubleCard) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5;
                        windowHeadBubbleDoubleCard2.setId(R.id.hbl);
                        SceneContextHookUtil.setViewInvokePoint(windowHeadBubbleDoubleCard2, "com.bytedance.android.window.shop.holder.presenter.WindowHeaderBubbleItemPresenter.addDoubleBubble()");
                        C615860Nyv c615860Nyv5 = (C615860Nyv) CollectionsKt___CollectionsKt.getOrNull(list, 1);
                        if (c615860Nyv5 != null) {
                            windowHeadBubbleDoubleCard2.D1(c615860Nyv5, new ALambdaS898S0100000_14(this, 415), new ALambdaS951S0100000_14(this, 44), new WindowHeaderBubbleItemPresenter$addDoubleBubble$2$3(this), 3);
                        }
                        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, -2);
                        layoutParams6.weight = 1.0f;
                        layoutParams6.setMargins(0, 0, C357840Dtj.LIZIZ(9), 0);
                        linearLayout7.addView(windowHeadBubbleDoubleCard, layoutParams6);
                        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(0, -2);
                        layoutParams7.weight = 1.0f;
                        linearLayout7.addView(windowHeadBubbleDoubleCard2, layoutParams7);
                        LinearLayout linearLayout8 = this.f;
                        ViewGroup viewGroup2 = linearLayout8;
                        if (linearLayout8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("linearLayout");
                            viewGroup2 = null;
                        }
                        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -2);
                        layoutParams8.setMargins(C357840Dtj.LIZIZ(12), 0, C357840Dtj.LIZIZ(12), 0);
                        viewGroup2.addView(linearLayout7, layoutParams8);
                    }
                } else {
                    C615860Nyv bubbleVO = list.get(0);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getQContext().context()), R.layout.__res_0x7f0d0ef8, null, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, "null cannot be cast to non-null type com.bytedance.android.window.shop.widget.WindowHeadBubbleSingleCard");
                    WindowHeadBubbleSingleCard windowHeadBubbleSingleCard = (WindowHeadBubbleSingleCard) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6;
                    ALambdaS898S0100000_14 aLambdaS898S0100000_142 = new ALambdaS898S0100000_14(this, 417);
                    ALambdaS951S0100000_14 aLambdaS951S0100000_142 = new ALambdaS951S0100000_14(this, 46);
                    WindowHeaderBubbleItemPresenter$addSingleBubble$3 windowHeaderBubbleItemPresenter$addSingleBubble$3 = new WindowHeaderBubbleItemPresenter$addSingleBubble$3(this);
                    windowHeadBubbleSingleCard.getClass();
                    Intrinsics.checkNotNullParameter(bubbleVO, "bubbleVO");
                    TextView textView = windowHeadBubbleSingleCard.a;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_TITLE);
                        textView = null;
                    }
                    textView.setText(bubbleVO.LIZ);
                    TextView textView2 = windowHeadBubbleSingleCard.b;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("subTitle");
                        textView2 = null;
                    }
                    textView2.setText(bubbleVO.LIZLLL);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(windowHeadBubbleSingleCard, new ACListenerS5S0300000_3(aLambdaS898S0100000_142, bubbleVO, aLambdaS951S0100000_142, 15));
                    int iLIZIZ2 = (C612510NtW.LIZ - C357840Dtj.LIZIZ(72)) / 4;
                    SimpleDraweeView simpleDraweeView = windowHeadBubbleSingleCard.c;
                    if (simpleDraweeView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("productOne");
                        simpleDraweeView = null;
                    }
                    C0DU9.LJIIIIZZ(simpleDraweeView, iLIZIZ2);
                    SimpleDraweeView simpleDraweeView2 = windowHeadBubbleSingleCard.d;
                    if (simpleDraweeView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("productTwo");
                        simpleDraweeView2 = null;
                    }
                    C0DU9.LJIIIIZZ(simpleDraweeView2, iLIZIZ2);
                    SimpleDraweeView simpleDraweeView3 = windowHeadBubbleSingleCard.e;
                    if (simpleDraweeView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("productThree");
                        simpleDraweeView3 = null;
                    }
                    C0DU9.LJIIIIZZ(simpleDraweeView3, iLIZIZ2);
                    SimpleDraweeView simpleDraweeView4 = windowHeadBubbleSingleCard.f;
                    if (simpleDraweeView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("productFour");
                        simpleDraweeView4 = null;
                    }
                    C0DU9.LJIIIIZZ(simpleDraweeView4, iLIZIZ2);
                    SimpleDraweeView simpleDraweeView5 = windowHeadBubbleSingleCard.c;
                    if (simpleDraweeView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("productOne");
                        simpleDraweeView5 = null;
                    }
                    List<? extends ECUrlModel> list2 = bubbleVO.LIZJ;
                    if (list2 != null) {
                        eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.getOrNull(list2, 0);
                    } else {
                        eCUrlModel = null;
                    }
                    ImageHelper.LIZIZ(simpleDraweeView5, eCUrlModel, null, null, null, null, null);
                    SimpleDraweeView simpleDraweeView6 = windowHeadBubbleSingleCard.d;
                    if (simpleDraweeView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("productTwo");
                        simpleDraweeView6 = null;
                    }
                    List<? extends ECUrlModel> list3 = bubbleVO.LIZJ;
                    if (list3 != null) {
                        eCUrlModel2 = (ECUrlModel) CollectionsKt___CollectionsKt.getOrNull(list3, 1);
                    } else {
                        eCUrlModel2 = null;
                    }
                    ImageHelper.LIZIZ(simpleDraweeView6, eCUrlModel2, null, null, null, null, null);
                    SimpleDraweeView simpleDraweeView7 = windowHeadBubbleSingleCard.e;
                    if (simpleDraweeView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("productThree");
                        simpleDraweeView7 = null;
                    }
                    List<? extends ECUrlModel> list4 = bubbleVO.LIZJ;
                    if (list4 != null) {
                        eCUrlModel3 = (ECUrlModel) CollectionsKt___CollectionsKt.getOrNull(list4, 2);
                    } else {
                        eCUrlModel3 = null;
                    }
                    ImageHelper.LIZIZ(simpleDraweeView7, eCUrlModel3, null, null, null, null, null);
                    SimpleDraweeView simpleDraweeView8 = windowHeadBubbleSingleCard.f;
                    if (simpleDraweeView8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("productFour");
                        simpleDraweeView8 = null;
                    }
                    List<? extends ECUrlModel> list5 = bubbleVO.LIZJ;
                    if (list5 != null) {
                        eCUrlModel4 = (ECUrlModel) CollectionsKt___CollectionsKt.getOrNull(list5, 3);
                    } else {
                        eCUrlModel4 = null;
                    }
                    ImageHelper.LIZIZ(simpleDraweeView8, eCUrlModel4, null, null, null, null, null);
                    Integer num = bubbleVO.LJFF;
                    if (num != null) {
                        string = num.toString();
                    } else {
                        string = null;
                    }
                    aLambdaS951S0100000_142.invoke("bubble_show", string);
                    windowHeaderBubbleItemPresenter$addSingleBubble$3.invoke((View) windowHeadBubbleSingleCard, bubbleVO, (Integer) 2, (Function0<? extends Unit>) null);
                    LinearLayout linearLayout9 = this.f;
                    if (linearLayout9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("linearLayout");
                        linearLayout9 = null;
                    }
                    LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams9.setMargins(C357840Dtj.LIZIZ(12), 0, C357840Dtj.LIZIZ(12), 0);
                    linearLayout9.addView(windowHeadBubbleSingleCard, layoutParams9);
                }
                ECWindowViewModel eCWindowViewModelLLJJL = LLJJL();
                Pair<String, String>[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("bubble_cnt", String.valueOf(list.size()));
                Integer followStatus = LLJJL().i.getFollowStatus();
                if (followStatus != null) {
                    string2 = followStatus.toString();
                }
                if (string2 == null) {
                    string2 = "0";
                }
                pairArr[1] = TuplesKt.to("follow_status", string2);
                eCWindowViewModelLLJJL.doEventAction("bubble_area_show", pairArr);
            } else {
                LinearLayout linearLayout10 = this.f;
                if (linearLayout10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("linearLayout");
                } else {
                    linearLayout3 = linearLayout10;
                }
                ExtensionsKt.gone(linearLayout3);
            }
            LLJJL().y.observe(LLJL(), this.d);
            return;
        }
        LinearLayout linearLayout11 = this.f;
        if (linearLayout11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayout");
        } else {
            linearLayout2 = linearLayout11;
        }
        ExtensionsKt.gone(linearLayout2);
    }

    public final void LLJLLL(String str, String str2) {
        String string;
        ECWindowViewModel eCWindowViewModelLLJJL = LLJJL();
        Pair<String, String>[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("bubble_type", str2);
        Integer followStatus = LLJJL().i.getFollowStatus();
        if (followStatus != null) {
            string = followStatus.toString();
        } else {
            string = null;
        }
        pairArr[1] = TuplesKt.to("follow_status", string);
        eCWindowViewModelLLJJL.doEventAction(str, pairArr);
    }

    public final void LLJLILLLLZIIL(final View view, final C615860Nyv c615860Nyv, final int i, final Function0<Unit> function0) {
        Integer num = c615860Nyv.LJFF;
        int type = BubbleTypes.BOOK_LIST_BUBBLE.getType();
        if (num == null || num.intValue() != type) {
            Integer num2 = c615860Nyv.LJFF;
            int type2 = BubbleTypes.INVENTORY_LIST_BUBBLE.getType();
            if (num2 == null || num2.intValue() != type2) {
                return;
            }
        }
        if (((SharedPrefHelper) this.e.getValue()).LJ("sp_key_guide_bubble_show", false)) {
            return;
        }
        LLJJL().C.LIZIZ(LLJL(), new Observer() { // from class: X.0Nyz
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                String str;
                List listListOf;
                WindowHeaderBubbleItemPresenter windowHeaderBubbleItemPresenter = this.a;
                if (windowHeaderBubbleItemPresenter.g == null && (str = c615860Nyv.LJI) != null) {
                    View view2 = view;
                    int i2 = i;
                    if (i2 != 1) {
                        if (i2 == 2 || i2 != 3) {
                            listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C615910Nz0());
                        } else {
                            listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C615930Nz2());
                        }
                    } else {
                        listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C615920Nz1());
                    }
                    final Function0<Unit> function02 = function0;
                    windowHeaderBubbleItemPresenter.g = new C617270O2w(view2, str, null, listListOf, new InterfaceC615970Nz6() { // from class: X.0Nz4
                        @Override // X.InterfaceC615970Nz6
                        public final void onShow() {
                        }

                        @Override // X.InterfaceC615970Nz6
                        public final void onDismiss() {
                            Function0<Unit> function03 = function02;
                            if (function03 != null) {
                                function03.invoke();
                            }
                        }
                    }, 316);
                    C617270O2w c617270O2w = this.a.g;
                    if (c617270O2w != null) {
                        c617270O2w.LIZJ();
                    }
                    SharedPrefHelper sharedPrefHelper = (SharedPrefHelper) this.a.e.getValue();
                    sharedPrefHelper.LJIIIZ(Boolean.TRUE, "sp_key_guide_bubble_show");
                    sharedPrefHelper.LIZ();
                }
            }
        }, false);
    }
}
