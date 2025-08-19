package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter;

import X.AbstractC1023460cdB;
import X.C862600Xlv;
import X.C867760XuF;
import X.C869690XxM;
import X.InterfaceC1312030k8c;
import X.InterfaceC867780XuH;
import X.InterfaceC868510XvS;
import Y.ACListenerS41S0100000_3;
import Y.AObjectS159S0100000_21;
import Y.ATListenerS627S0100000_21;
import android.os.Bundle;
import android.os.Message;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.utils.SearchCardPressActionHelper;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class SearchCardPressPresenter extends SearchCardBasePresenter implements WeakHandler.IHandler {
    public final WeakHandler l;

    /* renamed from: m, reason: collision with root package name */
    public MotionEvent f9462m;
    public MotionEvent n;
    public final Lazy o;
    public SearchCardPressActionHelper p;
    public final ATListenerS627S0100000_21 q;
    public final C869690XxM r;
    public final C867760XuF s;

    public String e0() {
        return "from_search_mix";
    }

    public String getEnterFrom() {
        return "general_search";
    }

    public boolean i0() {
        return false;
    }

    public void k0(AbstractC1023460cdB<?, ?> abstractC1023460cdB, Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    public AbstractC1023460cdB<?, ?> c0() {
        InterfaceC868510XvS interfaceC868510XvS;
        SearchCardStaggerModel searchCardStaggerModel = this.i;
        if (searchCardStaggerModel != null && (interfaceC868510XvS = searchCardStaggerModel.C1) != null) {
            return interfaceC868510XvS.LJJIJIIJIL();
        }
        return null;
    }

    public final LongPressLayout d0() {
        Object value = this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LongPressLayout) value;
    }

    public void f0() {
        QLiveData<Boolean> qLiveData;
        C862600Xlv c862600XlvT = T();
        if (c862600XlvT != null && (qLiveData = c862600XlvT.a) != null) {
            qLiveData.postValue(Boolean.TRUE);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0XxM] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0XuF] */
    public SearchCardPressPresenter() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "SearchCardPressPresenter_<init>_mHandler");
        this.l = weakHandler;
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 473));
        this.q = new ATListenerS627S0100000_21(this, 3);
        this.r = new InterfaceC1312030k8c() { // from class: X.0XxM
            /* JADX WARN: Code restructure failed: missing block: B:30:0x006d, code lost:
            
                if (com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r1) != false) goto L31;
             */
            /* JADX WARN: Removed duplicated region for block: B:65:0x0126  */
            @Override // X.InterfaceC1312030k8c
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(float r20, float r21) {
                /*
                    Method dump skipped, instructions count: 634
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C869690XxM.LIZ(float, float):void");
            }
        };
        this.s = new InterfaceC867780XuH() { // from class: X.0XuF
            @Override // X.InterfaceC867780XuH
            public final boolean LIZIZ() {
                return this.LIZ.i0();
            }

            @Override // X.InterfaceC867780XuH
            public final String LIZLLL() {
                return this.LIZ.e0();
            }

            @Override // X.InterfaceC867780XuH
            public final AbstractC1023460cdB<?, ?> LJIIZILJ() {
                return this.LIZ.c0();
            }

            @Override // X.InterfaceC867780XuH
            public final String getEnterFrom() {
                return this.LIZ.getEnterFrom();
            }

            @Override // X.InterfaceC867780XuH
            public final void LIZ() {
                QLiveData<Boolean> qLiveData;
                C862600Xlv c862600XlvT = this.LIZ.T();
                if (c862600XlvT != null && (qLiveData = c862600XlvT.c) != null) {
                    qLiveData.postValue(Boolean.TRUE);
                }
            }

            @Override // X.InterfaceC867780XuH
            public final void LIZJ(AbstractC1023460cdB<?, ?> abstractC1023460cdB, Bundle bundle) {
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                this.LIZ.k0(abstractC1023460cdB, bundle);
            }
        };
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null && message.what == 0) {
            f0();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter
    public void Y(SearchCardStaggerModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        LongPressLayout longPressLayoutD0 = d0();
        if (longPressLayoutD0 != null) {
            longPressLayoutD0.setListener(this.r);
        }
        LongPressLayout longPressLayoutD02 = d0();
        if (longPressLayoutD02 != null) {
            longPressLayoutD02.setTapListener(this.q);
        }
        LongPressLayout longPressLayoutD03 = d0();
        if (longPressLayoutD03 != null) {
            longPressLayoutD03.setDisabilityOnClickListener(new ACListenerS41S0100000_3(this, 310));
        }
        SearchCardPressActionHelper searchCardPressActionHelper = new SearchCardPressActionHelper(model, getQContext());
        searchCardPressActionHelper.h = this.s;
        searchCardPressActionHelper.i = getView();
        this.p = searchCardPressActionHelper;
        C862600Xlv c862600XlvT = T();
        if (c862600XlvT != null) {
            c862600XlvT.b.observe(getQContext().lifecycleOwner(), new AObjectS159S0100000_21(this, 204));
            c862600XlvT.a.observe(getQContext().lifecycleOwner(), new AObjectS159S0100000_21(this, 205));
            c862600XlvT.d.observe(getQContext().lifecycleOwner(), new AObjectS159S0100000_21(this, 206));
        }
    }
}
