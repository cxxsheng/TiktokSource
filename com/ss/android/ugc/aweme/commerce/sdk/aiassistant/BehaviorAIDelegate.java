package com.ss.android.ugc.aweme.commerce.sdk.aiassistant;

import X.C03DA;
import X.C0GAT;
import X.C0M61;
import X.C0QPN;
import X.C1788870wXi;
import X.C1FS0;
import X.C2294641El1;
import X.C2301671EwM;
import X.C2301781EwX;
import X.C2324031FrK;
import X.C2324231Fre;
import X.C2324421Frx;
import X.C2324551FsA;
import X.C2324571FsC;
import X.C2324731FsS;
import X.C2325021Fsv;
import X.C2325121Ft5;
import X.C2325131Ft6;
import X.C2325361FtT;
import X.C2325861FuH;
import X.C2325971FuS;
import X.C2326421FvB;
import X.C2326511FvK;
import X.InterfaceC1101290eei;
import X.InterfaceC2232408i7;
import X.InterfaceC2324441Frz;
import X.InterfaceC2324561FsB;
import X.InterfaceC2325171FtA;
import X.InterfaceC2325191FtC;
import X.InterfaceC2325201FtD;
import X.InterfaceC2325281FtL;
import X.InterfaceC2325711Fu2;
import X.InterfaceC2326161Ful;
import X.InterfaceC2326371Fv6;
import X.InterfaceC2326461FvF;
import X.InterfaceC674660QRp;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS73S0300000_50;
import Y.ASListenerS36S0100000_50;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.keva.Keva;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.delegate.FeedbackDelegate;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.delegate.JsEventSubscriberDelegate;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.delegate.MoreRecommendCardDelegate;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.delegate.SystemWaitDelegate;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.home.HomeController;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.history.HistoryMsgAIMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.history.SaveHistoryMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.DynamicStreamDataTask;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.NormalStartTask;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.ReStartInShortTimeTask;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EcomModuleClickEvent;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EcomModuleViewEvent;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.input.InputController;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.input.widget.SendImageView;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.input.widget.SugSuggestListView;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.keyboard.AdjustKeyboardHeightView;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.list.LLMRecyclerView;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.list.widget.ECSmartImageView;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render.TextRender;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS174S1100000_50;
import kotlin.jvm.internal.ALambdaS323S0300000_50;
import kotlin.jvm.internal.ALambdaS49S0310000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class BehaviorAIDelegate implements InterfaceC2326461FvF, InterfaceC2326371Fv6, InterfaceC2232408i7, InterfaceC674660QRp, InterfaceC2324561FsB {
    public final /* synthetic */ C2324731FsS LIZ;
    public final Context LIZIZ;
    public final Fragment LIZJ;
    public final EditText LIZLLL;
    public final View LJ;
    public final SendImageView LJFF;
    public final ECSmartImageView LJI;
    public final LLMRecyclerView LJII;
    public final AdjustKeyboardHeightView LJIIIIZZ;
    public final SugSuggestListView LJIIIZ;
    public final View LJIIJ;
    public final AppCompatImageView LJIIJJI;
    public final AppCompatImageView LJIIL;
    public final LinearLayout LJIILIIL;
    public final View LJIILJJIL;
    public final ViewGroup LJIILL;
    public final ShoppingGuideViewModel LJIILLIIL;
    public final SlcRenderContext LJIIZILJ;
    public final InterfaceC2325711Fu2 LJIJ;
    public final Keva LJIJI;
    public final C2326511FvK LJIJJ;
    public final int LJIJJLI;
    public final InterfaceC2326161Ful LJIL;
    public final C2325121Ft5 LJJ;
    public final InterfaceC2325191FtC LJJI;
    public final boolean LJJIFFI;
    public final boolean LJJII;
    public final ViewGroup LJJIII;
    public final Lazy LJJIIJ;
    public final C2326421FvB LJJIIJZLJL;
    public final Lazy LJJIIZ;
    public final TransmitHandler LJJIIZI;
    public final Lazy LJJIJ;
    public final Lazy LJJIJIIJI;
    public final Lazy LJJIJIIJIL;
    public final Lazy LJJIJIL;
    public final C2324231Fre LJJIJL;
    public final Lazy LJJIJLIJ;
    public final Lazy LJJIL;
    public final C2324571FsC LJJIZ;
    public final C2324551FsA LJJJ;
    public final MoreRecommendCardDelegate LJJJI;
    public final FeedbackDelegate LJJJIL;
    public final SystemWaitDelegate LJJJJ;
    public final C2325131Ft6 LJJJJI;
    public final JsEventSubscriberDelegate LJJJJIZL;
    public InterfaceC2325281FtL LJJJJJ;
    public boolean LJJJJJL;

    @Override // X.InterfaceC674660QRp
    public final void LJFF(ShoppingGuideViewModel shoppingGuideViewModel, View view, C2301671EwM data) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ.LJFF(shoppingGuideViewModel, view, data);
    }

    @Override // X.InterfaceC2326371Fv6
    public final void LIZJ() {
        LJIILJJIL(false);
    }

    public final HistoryMsgAIMiddleware LJI() {
        return (HistoryMsgAIMiddleware) this.LJJIJIIJI.getValue();
    }

    public final C2324421Frx LJII() {
        return (C2324421Frx) this.LJJIIZ.getValue();
    }

    public final InterfaceC2325171FtA LJIIIIZZ() {
        return (InterfaceC2325171FtA) this.LJJIJIIJIL.getValue();
    }

    public final void LJIIJ() {
        EventCenter.registerJsEventSubscriber("ecom_llm_shopping_guide_feedback_submit", this.LJJJJIZL);
        EventCenter.registerJsEventSubscriber("ecom_llm_shopping_guide_send_query", this.LJJJJIZL);
        EventCenter.registerJsEventSubscriber("ecom_llm_shopping_guide_send_event_unique", this.LJJJJIZL);
        EventCenter.registerJsEventSubscriber("ecom_llm_shopping_guide_clear_event_map", this.LJJJJIZL);
        EventCenter.registerJsEventSubscriber("ecom_llm_shopping_guide_update_card_data", this.LJJJJIZL);
        EventCenter.registerJsEventSubscriber("ecom_llm_shopping_guide_close_top_float_view", this.LJJJJIZL);
        EventCenter.registerJsEventSubscriber("ecom_llm_shopping_guide_add_cart_success", this.LJJJJIZL);
    }

    public final void LJIILL() {
        EventCenter.unregisterJsEventSubscriber("ecom_llm_shopping_guide_feedback_submit", this.LJJJJIZL);
        EventCenter.unregisterJsEventSubscriber("ecom_llm_shopping_guide_send_query", this.LJJJJIZL);
        EventCenter.unregisterJsEventSubscriber("ecom_llm_shopping_guide_send_event_unique", this.LJJJJIZL);
        EventCenter.unregisterJsEventSubscriber("ecom_llm_shopping_guide_clear_event_map", this.LJJJJIZL);
        EventCenter.unregisterJsEventSubscriber("ecom_llm_shopping_guide_update_card_data", this.LJJJJIZL);
        EventCenter.unregisterJsEventSubscriber("ecom_llm_shopping_guide_close_top_float_view", this.LJJJJIZL);
        EventCenter.unregisterJsEventSubscriber("ecom_llm_shopping_guide_add_cart_success", this.LJJJJIZL);
    }

    public final void LJIIJJI() {
        String strLIZLLL = C2325021Fsv.LIZLLL(this.LJIILLIIL);
        C2325971FuS.LJFF(strLIZLLL, "request_end");
        C2325971FuS.LJFF(strLIZLLL, "render_start");
        C2325971FuS.LJFF(strLIZLLL, "render_end");
        C2325971FuS.LJFF(strLIZLLL, "load_more_history_start");
        HistoryMsgAIMiddleware historyMsgAIMiddlewareLJI = LJI();
        ALambdaS174S1100000_50 aLambdaS174S1100000_50 = new ALambdaS174S1100000_50(strLIZLLL, this, 14);
        historyMsgAIMiddlewareLJI.getClass();
        Long l = historyMsgAIMiddlewareLJI.LJII;
        if (l == null) {
            aLambdaS174S1100000_50.invoke(CollectionsKt__CollectionsKt.emptyList());
        } else {
            Task.callInBackground(new ACallableS73S0300000_50(historyMsgAIMiddlewareLJI, l, aLambdaS174S1100000_50, 0), historyMsgAIMiddlewareLJI.LJIIL.LIZ());
        }
        Keva keva = this.LJIJI;
        Intrinsics.checkNotNullParameter(keva, "keva");
        keva.storeBoolean("commerce_key_agree_llm", true);
    }

    public final void LJIIL() {
        RecyclerView.Adapter adapter;
        C2294641El1 c2294641El1;
        LJIILL();
        C2324231Fre c2324231Fre = this.LJJIJL;
        Iterator<AnnieXLynxView> it = c2324231Fre.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
        c2324231Fre.LIZIZ.clear();
        LLMRecyclerView lLMRecyclerView = this.LJII;
        if (lLMRecyclerView != null) {
            adapter = lLMRecyclerView.getAdapter();
        } else {
            adapter = null;
        }
        if ((adapter instanceof C2294641El1) && (c2294641El1 = (C2294641El1) adapter) != null) {
            c2294641El1.a.clear();
            c2294641El1.b.clear();
        }
        LLMRecyclerView lLMRecyclerView2 = this.LJII;
        if (lLMRecyclerView2 != null) {
            lLMRecyclerView2.setAdapter(null);
        }
    }

    public final void LJIILIIL() {
        C0M61 c0m61;
        InputController inputController = (InputController) this.LJJIIJ.getValue();
        AdjustKeyboardHeightView adjustKeyboardHeightView = inputController.f;
        if (adjustKeyboardHeightView != null && (c0m61 = adjustKeyboardHeightView.a) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c0m61);
        }
        QmiHandler.removeCallbacksAndMessages2(inputController.l, null);
        HistoryMsgAIMiddleware historyMsgAIMiddlewareLJI = LJI();
        ((TextRender) historyMsgAIMiddlewareLJI.LJIIIIZZ.getValue()).LIZ();
        QmiHandler.removeCallbacksAndMessages2(historyMsgAIMiddlewareLJI.LJIIJ, null);
        historyMsgAIMiddlewareLJI.LJI.close();
        ((SaveHistoryMiddleware) historyMsgAIMiddlewareLJI.LJIILJJIL.getValue()).LIZJ.close();
        try {
            historyMsgAIMiddlewareLJI.LJIIL.cancel();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.aia.mid.hi.his6", "opagexi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LJIIIIZZ().LIZIZ();
        ((InterfaceC2325201FtD) this.LJJIJ.getValue()).onDestroy();
    }

    @Override // X.InterfaceC2326461FvF
    public final void LIZLLL(boolean z) {
        if (z) {
            LJII().LIZJ(1.0f, true);
        }
    }

    @Override // X.InterfaceC2324561FsB
    public final void LIZIZ(C2301781EwX data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Keva keva = this.LJIJI;
        Intrinsics.checkNotNullParameter(keva, "keva");
        C0GAT.LIZ = SystemClock.elapsedRealtime();
        keva.storeLong("commerce_key_send_time", C0GAT.LIZ);
        LJIIIIZZ().LIZJ(data, this.LJJ.LIZ());
        Keva keva2 = this.LJIJI;
        Intrinsics.checkNotNullParameter(keva2, "keva");
        keva2.storeBoolean("commerce_key_is_data_not_empty", true);
        LJIILJJIL(true);
    }

    @Override // X.InterfaceC2232408i7
    public final void LJ(C2325361FtT data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (LJIIIIZZ().LJ(data, this.LJJ.LIZ())) {
            EcomModuleClickEvent ecomModuleClickEvent = new EcomModuleClickEvent();
            ecomModuleClickEvent.LJI = "retry_send";
            ecomModuleClickEvent.LIZLLL = this.LJJ.LIZ();
            ecomModuleClickEvent.LIZJ(this.LJIILLIIL, null, null);
            LJIILJJIL(true);
        }
    }

    public final void LJIILJJIL(boolean z) {
        if (z == this.LJJJJJL) {
            return;
        }
        if (z) {
            ECSmartImageView eCSmartImageView = this.LJI;
            if (eCSmartImageView != null) {
                eCSmartImageView.setVisibility(0);
            }
            EcomModuleViewEvent ecomModuleViewEvent = new EcomModuleViewEvent();
            ecomModuleViewEvent.LJI = "pause_send";
            ecomModuleViewEvent.LIZLLL = this.LJJ.LIZ();
            ecomModuleViewEvent.LIZJ(this.LJIILLIIL, null, null);
        } else {
            ECSmartImageView eCSmartImageView2 = this.LJI;
            if (eCSmartImageView2 != null) {
                eCSmartImageView2.setVisibility(8);
            }
        }
        this.LJJJJJL = z;
    }

    @Override // X.InterfaceC2326461FvF
    public final boolean LIZ(final C2301781EwX data, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (LJIIIIZZ().isWorking()) {
            if (z) {
                LJIIIIZZ().pause(false);
                this.LJJIIZI.postDelayed(new Runnable() { // from class: X.1FtE
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZIZ(data);
                    }
                }, 500L);
                return true;
            }
            C2325861FuH.LIZJ(this.LJIILLIIL, this.LIZIZ, R.string.__res_0x7f111814, this.LJJ.LIZ());
            return false;
        }
        LIZIZ(data);
        return true;
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [T, X.1EwX] */
    public final void LJIIIZ(String str, String str2, String str3, boolean z, Function0<Unit> initCallback) throws JSONException {
        InterfaceC2325281FtL normalStartTask;
        Map<String, String> mapLIZIZ;
        JSONObject jSONObjectOrNull;
        Context context;
        Intrinsics.checkNotNullParameter(initCallback, "initCallback");
        if (C0GAT.LIZ(this.LJIJI)) {
            C2325121Ft5 c2325121Ft5 = this.LJJ;
            String str4 = (String) ((LinkedHashMap) C2325121Ft5.LIZLLL).get(c2325121Ft5.LIZ);
            if (str4 != null) {
                c2325121Ft5.LIZJ = str4;
            }
        }
        this.LJIILLIIL.el1(this.LIZIZ, this.LJJ.LIZ());
        C2324421Frx c2324421FrxLJII = LJII();
        ALambdaS934S0100000_50 aLambdaS934S0100000_50 = new ALambdaS934S0100000_50(this, 116);
        c2324421FrxLJII.getClass();
        aLambdaS934S0100000_50.invoke(c2324421FrxLJII.LJI);
        C2324421Frx c2324421FrxLJII2 = LJII();
        LLMRecyclerView lLMRecyclerView = c2324421FrxLJII2.LIZIZ;
        if (lLMRecyclerView != null && (context = lLMRecyclerView.getContext()) != null) {
            c2324421FrxLJII2.LJFF = new LinearLayoutManager(context, 1, false);
            C2294641El1 c2294641El1 = c2324421FrxLJII2.LJI;
            List<InterfaceC1101290eei> list = c2324421FrxLJII2.LJII;
            c2294641El1.getClass();
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            c2294641El1.a = list;
            lLMRecyclerView.setLayoutManager(c2324421FrxLJII2.LJFF);
            lLMRecyclerView.setAdapter(c2324421FrxLJII2.LJI);
            lLMRecyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.1Ekx
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    Object childViewHolder = parent.getChildViewHolder(view);
                    if (childViewHolder != null && (childViewHolder instanceof InterfaceC2294611Eky)) {
                        InterfaceC2294611Eky interfaceC2294611Eky = (InterfaceC2294611Eky) childViewHolder;
                        outRect.top = interfaceC2294611Eky.LJIIL();
                        outRect.bottom = interfaceC2294611Eky.LJJZ();
                    }
                }
            });
            lLMRecyclerView.setItemAnimator(new DefaultItemAnimator() { // from class: X.0xcd
                @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
                public final boolean animateRemove(RecyclerView.ViewHolder viewHolder) {
                    dispatchRemoveFinished(viewHolder);
                    return false;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
                public final boolean animateAdd(final RecyclerView.ViewHolder viewHolder) {
                    InterfaceC1830370xce interfaceC1830370xce;
                    int iLLZ;
                    if (viewHolder instanceof InterfaceC1830370xce) {
                        interfaceC1830370xce = (InterfaceC1830370xce) viewHolder;
                    } else {
                        interfaceC1830370xce = null;
                    }
                    if (interfaceC1830370xce != null) {
                        iLLZ = interfaceC1830370xce.LLZ();
                    } else {
                        iLLZ = 0;
                    }
                    if (iLLZ != 1) {
                        if (iLLZ != 2) {
                            if (viewHolder != 0) {
                                View view = viewHolder.itemView;
                                view.setPivotX(view.getWidth() / 2);
                                view.setPivotY(0.0f);
                                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                                objectAnimatorOfFloat.setDuration(300L);
                                AnimatorSet animatorSet = new AnimatorSet();
                                animatorSet.playTogether(objectAnimatorOfFloat);
                                animatorSet.start();
                                TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0xca
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        dispatchAddFinished(viewHolder);
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        dispatchAddFinished(viewHolder);
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        dispatchAddStarting(viewHolder);
                                    }
                                });
                            }
                        } else if (viewHolder != 0) {
                            View itemView = viewHolder.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                            itemView.setPivotX(itemView.getWidth());
                            itemView.setPivotY(0.0f);
                            itemView.setAlpha(0.0f);
                            Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.0f, 0.4f, 0.2f, 1.0f);
                            Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(itemView, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                            objectAnimatorOfFloat2.setDuration(300L).setInterpolator(interpolatorCreate);
                            Interpolator interpolatorCreate2 = PathInterpolatorCompat.create(0.0f, 0.0f, 0.4f, 1.0f);
                            Intrinsics.checkNotNullExpressionValue(interpolatorCreate2, "create(...)");
                            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(itemView, (Property<View, Float>) View.SCALE_X, 0.5f, 1.0f);
                            objectAnimatorOfFloat3.setDuration(300L).setInterpolator(interpolatorCreate2);
                            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(itemView, (Property<View, Float>) View.SCALE_Y, 0.5f, 1.0f);
                            objectAnimatorOfFloat4.setDuration(300L).setInterpolator(interpolatorCreate2);
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            animatorSet2.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
                            animatorSet2.setStartDelay(80L);
                            animatorSet2.start();
                            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0xcc
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    dispatchAddFinished(viewHolder);
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    dispatchAddFinished(viewHolder);
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    dispatchAddStarting(viewHolder);
                                }
                            });
                            return true;
                        }
                    } else if (viewHolder != 0) {
                        View itemView2 = viewHolder.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        itemView2.setPivotX(0.0f);
                        itemView2.setPivotY(0.0f);
                        itemView2.setAlpha(0.0f);
                        Interpolator interpolatorCreate3 = PathInterpolatorCompat.create(0.0f, 0.4f, 0.2f, 1.0f);
                        Intrinsics.checkNotNullExpressionValue(interpolatorCreate3, "create(...)");
                        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(itemView2, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                        objectAnimatorOfFloat5.setDuration(300L).setInterpolator(interpolatorCreate3);
                        Interpolator interpolatorCreate4 = PathInterpolatorCompat.create(0.0f, 0.0f, 0.4f, 1.0f);
                        Intrinsics.checkNotNullExpressionValue(interpolatorCreate4, "create(...)");
                        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(itemView2, (Property<View, Float>) View.SCALE_X, 0.5f, 1.0f);
                        objectAnimatorOfFloat6.setDuration(300L).setInterpolator(interpolatorCreate4);
                        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(itemView2, (Property<View, Float>) View.SCALE_Y, 0.5f, 1.0f);
                        objectAnimatorOfFloat7.setDuration(300L).setInterpolator(interpolatorCreate4);
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        animatorSet3.playTogether(objectAnimatorOfFloat5, objectAnimatorOfFloat6, objectAnimatorOfFloat7);
                        animatorSet3.setStartDelay(80L);
                        animatorSet3.start();
                        TimonTransmit.android_animation_Animator_addListener(animatorSet3, new Animator.AnimatorListener() { // from class: X.0xcb
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                dispatchAddFinished(viewHolder);
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                dispatchAddFinished(viewHolder);
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                dispatchAddStarting(viewHolder);
                            }
                        });
                        return true;
                    }
                    return true;
                }
            });
            lLMRecyclerView.addOnScrollListener(new ASListenerS36S0100000_50(c2324421FrxLJII2, 8));
            View view = c2324421FrxLJII2.LIZJ;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(lLMRecyclerView, 4623));
            }
        }
        LLMRecyclerView lLMRecyclerView2 = this.LJII;
        if (lLMRecyclerView2 != null) {
            ShoppingGuideViewModel shoppingGuideViewModel = this.LJIILLIIL;
            lLMRecyclerView2.addOnScrollListener(new ASListenerS36S0100000_50(new C1FS0(this.LIZIZ, shoppingGuideViewModel, MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", C2325021Fsv.LIZJ(shoppingGuideViewModel)), TuplesKt.to("previous_page", C2325021Fsv.LJFF(this.LJIILLIIL)), TuplesKt.to("enter_bot_method", C2325021Fsv.LIZIZ(this.LJIILLIIL)), TuplesKt.to("page_name", C2325021Fsv.LJ(this.LJIILLIIL)))), 0));
        }
        ((InputController) this.LJJIIJ.getValue()).LJ();
        Context context2 = this.LIZIZ;
        if (context2 != null) {
            AnnieX.INSTANCE.ensureLynxInitialized(context2);
        }
        ((HomeController) this.LJJIJIL.getValue()).LIZIZ();
        LJIIJ();
        Keva keva = this.LJIJI;
        Intrinsics.checkNotNullParameter(keva, "keva");
        boolean z2 = keva.getBoolean("commerce_key_is_data_not_empty", false);
        Keva keva2 = this.LJIJI;
        Intrinsics.checkNotNullParameter(keva2, "keva");
        boolean z3 = !keva2.getBoolean("commerce_key_agree_llm", false);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (str != null && str.length() != 0) {
            if (str3 != null && (jSONObjectOrNull = AnchorV3ParamKt.toJSONObjectOrNull(str3)) != null) {
                mapLIZIZ = C03DA.LIZIZ(jSONObjectOrNull);
            } else {
                mapLIZIZ = null;
            }
            objectRef.element = new C2301781EwX(null, str, "out_sug", str2, mapLIZIZ);
        }
        C2325971FuS.LJFF(C2325021Fsv.LIZLLL(this.LJIILLIIL), "request_start");
        if (this.LJJIFFI && !z) {
            normalStartTask = new DynamicStreamDataTask(this.LJJII, C2325021Fsv.LIZLLL(this.LJIILLIIL), C0GAT.LIZ(this.LJIJI), z2, LJI(), LJII(), LJIIIIZZ(), new ALambdaS323S0300000_50(this, (BehaviorAIDelegate) objectRef, (Ref.ObjectRef<C2301781EwX>) initCallback, (Function0<Unit>) 5));
        } else if ((!C0GAT.LIZ(this.LJIJI) || !z2) && !z) {
            normalStartTask = new NormalStartTask(z2, z3, LJI(), (InterfaceC2325201FtD) this.LJJIJ.getValue(), LJII(), new ALambdaS49S0310000_50(objectRef, this, z, initCallback, 1));
        } else {
            normalStartTask = new ReStartInShortTimeTask(LJI(), LJII(), new ALambdaS49S0310000_50(objectRef, this, z, initCallback, 0));
        }
        this.LJJJJJ = normalStartTask;
        normalStartTask.start(this.LJJ.LIZ());
    }

    /* JADX WARN: Type inference failed for: r1v13, types: [X.1FsC] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.1FvB] */
    public BehaviorAIDelegate(Context context, Fragment fragment, EditText editText, View view, SendImageView sendImageView, ECSmartImageView eCSmartImageView, LLMRecyclerView lLMRecyclerView, AdjustKeyboardHeightView adjustKeyboardHeightView, SugSuggestListView sugSuggestListView, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, LinearLayout linearLayout, AppCompatImageView appCompatImageView4, ViewGroup viewGroup, final ShoppingGuideViewModel viewModel, SlcRenderContext slcRenderContext, InterfaceC2325711Fu2 netApi, Keva keva, C2326511FvK snowFlake, int i, C1788870wXi dbFactory, final C2325121Ft5 sessionIdHolder, InterfaceC2325191FtC systemMsgMiddlewareFactory, boolean z, boolean z2, ViewGroup viewGroup2) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(netApi, "netApi");
        Intrinsics.checkNotNullParameter(keva, "keva");
        Intrinsics.checkNotNullParameter(snowFlake, "snowFlake");
        Intrinsics.checkNotNullParameter(dbFactory, "dbFactory");
        Intrinsics.checkNotNullParameter(sessionIdHolder, "sessionIdHolder");
        Intrinsics.checkNotNullParameter(systemMsgMiddlewareFactory, "systemMsgMiddlewareFactory");
        this.LIZ = new C2324731FsS();
        this.LIZIZ = context;
        this.LIZJ = fragment;
        this.LIZLLL = editText;
        this.LJ = view;
        this.LJFF = sendImageView;
        this.LJI = eCSmartImageView;
        this.LJII = lLMRecyclerView;
        this.LJIIIIZZ = adjustKeyboardHeightView;
        this.LJIIIZ = sugSuggestListView;
        this.LJIIJ = appCompatImageView;
        this.LJIIJJI = appCompatImageView2;
        this.LJIIL = appCompatImageView3;
        this.LJIILIIL = linearLayout;
        this.LJIILJJIL = appCompatImageView4;
        this.LJIILL = viewGroup;
        this.LJIILLIIL = viewModel;
        this.LJIIZILJ = slcRenderContext;
        this.LJIJ = netApi;
        this.LJIJI = keva;
        this.LJIJJ = snowFlake;
        this.LJIJJLI = i;
        this.LJIL = dbFactory;
        this.LJJ = sessionIdHolder;
        this.LJJI = systemMsgMiddlewareFactory;
        this.LJJIFFI = z;
        this.LJJII = z2;
        this.LJJIII = viewGroup2;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 155));
        this.LJJIIJ = lazy;
        this.LJJIIJZLJL = new InterfaceC2324441Frz((InputController) lazy.getValue()) { // from class: X.1FvB
            public final InputController LIZ;

            @Override // X.InterfaceC2324441Frz
            public final void LIZ() {
                InputController inputController = this.LIZ;
                if (inputController.f9051m) {
                    C1365800lXL.LIZ(C1065340dij.LIZIZ(inputController.c), inputController.c);
                }
            }

            {
                Intrinsics.checkNotNullParameter(inputController, "inputController");
                this.LIZ = inputController;
            }
        };
        this.LJJIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 157));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BehaviorAIDelegate_<init>_handler");
        this.LJJIIZI = transmitHandler;
        this.LJJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, BalanceExecutionNormalLow.ID));
        this.LJJIJIIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 152));
        this.LJJIJIIJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 158));
        this.LJJIJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 153));
        this.LJJIJL = new C2324231Fre(LJII());
        this.LJJIJLIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 159));
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 161));
        this.LJJIL = lazy2;
        final InterfaceC2325171FtA interfaceC2325171FtALJIIIIZZ = LJIIIIZZ();
        this.LJJIZ = new C0QPN(viewModel, interfaceC2325171FtALJIIIIZZ, sessionIdHolder, this) { // from class: X.1FsC
            public final ShoppingGuideViewModel LIZ;
            public final InterfaceC2325171FtA LIZIZ;
            public final C2325121Ft5 LIZJ;
            public final InterfaceC2324561FsB LIZLLL;

            @Override // X.C0QPN
            public final void LIZ(View view2, C1919580zwX sug, C2324591FsE data) {
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(sug, "sug");
                Intrinsics.checkNotNullParameter(data, "data");
                Context context2 = view2.getContext();
                if (this.LIZIZ.isWorking()) {
                    C2325861FuH.LIZJ(this.LIZ, context2, R.string.__res_0x7f111814, this.LIZJ.LIZ());
                    return;
                }
                this.LIZLLL.LIZIZ(new C2301781EwX(sug.LIZ, "hello_sug", sug.LIZIZ));
                EcomModuleClickEvent ecomModuleClickEvent = new EcomModuleClickEvent();
                ecomModuleClickEvent.LJ = data.LJIIIIZZ;
                ecomModuleClickEvent.LJII = sug.LIZIZ;
                ecomModuleClickEvent.LJIIIIZZ = sug.LIZ;
                ecomModuleClickEvent.LIZLLL = data.LJIIL;
                ecomModuleClickEvent.LIZJ(this.LIZ, null, null);
            }

            {
                Intrinsics.checkNotNullParameter(interfaceC2325171FtALJIIIIZZ, "messageMiddleware");
                Intrinsics.checkNotNullParameter(sessionIdHolder, "sessionIdHolder");
                Intrinsics.checkNotNullParameter(this, "systemUIHandler");
                this.LIZ = viewModel;
                this.LIZIZ = interfaceC2325171FtALJIIIIZZ;
                this.LIZJ = sessionIdHolder;
                this.LIZLLL = this;
            }
        };
        this.LJJJ = new C2324551FsA(viewModel, LJIIIIZZ(), LJII(), sessionIdHolder, this);
        this.LJJJI = new MoreRecommendCardDelegate(viewModel, LJII(), LJI());
        FeedbackDelegate feedbackDelegate = new FeedbackDelegate(viewModel, LJII(), LJI(), netApi, i);
        this.LJJJIL = feedbackDelegate;
        this.LJJJJ = new SystemWaitDelegate(fragment, viewModel);
        this.LJJJJI = new C2325131Ft6(fragment, viewModel, LJII());
        this.LJJJJIZL = new JsEventSubscriberDelegate(context, feedbackDelegate, viewModel, LJI(), LJII(), (C2324031FrK) lazy2.getValue());
    }
}
