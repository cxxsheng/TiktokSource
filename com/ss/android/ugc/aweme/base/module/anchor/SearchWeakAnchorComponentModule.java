package com.ss.android.ugc.aweme.base.module.anchor;

import X.C0Y1Z;
import X.C1219990hkA;
import X.C2227308hI;
import X.C861490Xk8;
import X.C865210Xq8;
import X.InterfaceC862490Xlk;
import X.InterfaceC865230XqA;
import Y.ACListenerS34S0200000_21;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.card.CardLifeCycle;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.module.anchor.SearchWeakAnchorComponentModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes15.dex */
public final class SearchWeakAnchorComponentModule extends QUIModule {
    public final ViewGroup a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchWeakAnchorComponentModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new SearchWeakAnchorComponentPresenter();
    }

    public SearchWeakAnchorComponentModule() {
        this(null);
    }

    public static final class SearchWeakAnchorComponentPresenter extends QPresenter {
        public C865210Xq8<?> a;
        public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 26));
        public final AObjectS159S0100000_21 c = new AObjectS159S0100000_21(this, 6);
        public final AObjectS159S0100000_21 d = new AObjectS159S0100000_21(this, 7);

        @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
        public final void onUnBind() {
            QLiveData<Unit> qLiveData;
            super.onUnBind();
            C861490Xk8 c861490Xk8 = (C861490Xk8) getQContext().vmOfManager(C861490Xk8.class);
            if (c861490Xk8 != null && (qLiveData = c861490Xk8.e) != null) {
                qLiveData.removeObserver(this.d);
            }
            this.a = null;
        }

        @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
        public final void onBind(QModel qModel) {
            C0Y1Z<?> c0y1zLIZ;
            C865210Xq8<?> c865210Xq8;
            boolean z;
            QArchLiveData<CardLifeCycle.CARD_LIFE_STATE> qArchLiveData;
            InterfaceC865230XqA<C0Y1Z<?>> interfaceC865230XqA;
            InterfaceC865230XqA<C0Y1Z<?>> interfaceC865230XqA2;
            QArchLiveData<CardLifeCycle.CARD_LIFE_STATE> qArchLiveData2;
            InterfaceC865230XqA<C0Y1Z<?>> interfaceC865230XqA3;
            C865210Xq8<?> c865210Xq82;
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            String str6;
            String str7;
            UrlModel urlModel;
            Integer num;
            UrlModel urlModel2;
            QLiveData<Unit> qLiveData;
            InterfaceC862490Xlk interfaceC862490Xlk;
            String str8 = null;
            if ((qModel instanceof InterfaceC862490Xlk) && (interfaceC862490Xlk = (InterfaceC862490Xlk) qModel) != null) {
                c0y1zLIZ = interfaceC862490Xlk.LIZ();
            } else {
                c0y1zLIZ = null;
            }
            if ((c0y1zLIZ instanceof C865210Xq8) && (c865210Xq8 = (C865210Xq8) c0y1zLIZ) != null) {
                this.a = c865210Xq8;
                C861490Xk8 c861490Xk8 = (C861490Xk8) getQContext().vmOfManager(C861490Xk8.class);
                if (c861490Xk8 != null && (qLiveData = c861490Xk8.e) != null) {
                    qLiveData.observe(getQContext().lifecycleOwner(), this.d);
                }
                SmartImageView smartImageView = (SmartImageView) getQuery().find(R.id.ame).viewNullable();
                if (smartImageView != null) {
                    C865210Xq8<?> c865210Xq83 = this.a;
                    if (c865210Xq83 != null) {
                        urlModel = c865210Xq83.LIZ;
                    } else {
                        urlModel = null;
                    }
                    if (urlModel != null) {
                        if (c865210Xq83 != null) {
                            urlModel2 = c865210Xq83.LIZ;
                        } else {
                            urlModel2 = null;
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel2));
                        lightenImageRequestBuilderLoad.callerId("WeakAnchorComponent");
                        lightenImageRequestBuilderLoad.into(smartImageView);
                        lightenImageRequestBuilderLoad.display();
                    } else if (c865210Xq83 != null && c865210Xq83.LIZIZ != null) {
                        if (c865210Xq83 != null) {
                            num = c865210Xq83.LIZIZ;
                        } else {
                            num = null;
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(num);
                        lightenImageRequestBuilderLoad2.callerId("WeakAnchorComponent");
                        lightenImageRequestBuilderLoad2.into(smartImageView);
                        lightenImageRequestBuilderLoad2.display();
                    }
                }
                TextView textView = (TextView) getQuery().find(R.id.ant).viewNullable();
                if (textView != null) {
                    C865210Xq8<?> c865210Xq84 = this.a;
                    if (c865210Xq84 != null && (str5 = c865210Xq84.LIZJ) != null && str5.length() != 0) {
                        C865210Xq8<?> c865210Xq85 = this.a;
                        if (c865210Xq85 != null) {
                            str6 = c865210Xq85.LIZJ;
                        } else {
                            str6 = null;
                        }
                        textView.setText(str6);
                        C865210Xq8<?> c865210Xq86 = this.a;
                        if (c865210Xq86 != null) {
                            str7 = c865210Xq86.LIZJ;
                        } else {
                            str7 = null;
                        }
                        textView.setContentDescription(str7);
                        textView.setVisibility(0);
                    } else {
                        textView.setVisibility(8);
                    }
                }
                TextView textView2 = (TextView) getQuery().find(R.id.ans).viewNullable();
                if (textView2 != null) {
                    C865210Xq8<?> c865210Xq87 = this.a;
                    if (c865210Xq87 != null && (str3 = c865210Xq87.LIZLLL) != null && str3.length() != 0) {
                        C865210Xq8<?> c865210Xq88 = this.a;
                        if (c865210Xq88 != null) {
                            str4 = c865210Xq88.LIZLLL;
                        } else {
                            str4 = null;
                        }
                        textView2.setText(str4);
                        C865210Xq8<?> c865210Xq89 = this.a;
                        if (c865210Xq89 != null) {
                            str8 = c865210Xq89.LIZLLL;
                        }
                        textView2.setContentDescription(str8);
                        textView2.setVisibility(0);
                    } else {
                        textView2.setVisibility(8);
                    }
                }
                C865210Xq8<?> c865210Xq810 = this.a;
                if (c865210Xq810 != null && (str2 = c865210Xq810.LIZJ) != null && !StringsKt__StringsKt.isBlank(str2)) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z && (c865210Xq82 = this.a) != null && (str = c865210Xq82.LIZLLL) != null && !StringsKt__StringsKt.isBlank(str)) {
                    getQuery().find(R.id.al9).visible();
                } else {
                    getQuery().find(R.id.al9).gone();
                }
                C865210Xq8<?> c865210Xq811 = this.a;
                if (c865210Xq811 != null && (interfaceC865230XqA3 = c865210Xq811.LJFF) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS34S0200000_21(interfaceC865230XqA3, this, 1));
                }
                if (C1219990hkA.LIZ) {
                    CardLifeCycle cardLifeCycle = (CardLifeCycle) this.b.getValue();
                    if (cardLifeCycle != null && (qArchLiveData2 = cardLifeCycle.a) != null) {
                        qArchLiveData2.observe(getQContext().lifecycleOwner(), this.c, true);
                    }
                } else {
                    CardLifeCycle cardLifeCycle2 = (CardLifeCycle) this.b.getValue();
                    if (cardLifeCycle2 != null && (qArchLiveData = cardLifeCycle2.a) != null) {
                        qArchLiveData.observe(getQContext().lifecycleOwner(), this.c);
                    }
                }
                final View view = getView();
                if (ViewCompat.isAttachedToWindow(view)) {
                    C865210Xq8<?> c865210Xq812 = this.a;
                    if (c865210Xq812 != null && (interfaceC865230XqA2 = c865210Xq812.LJFF) != null) {
                        interfaceC865230XqA2.LJFF(getView(), c865210Xq812);
                    }
                } else {
                    view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Xq6
                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewDetachedFromWindow(View view2) {
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewAttachedToWindow(View view2) {
                            InterfaceC865230XqA<C0Y1Z<?>> interfaceC865230XqA4;
                            view.removeOnAttachStateChangeListener(this);
                            SearchWeakAnchorComponentModule.SearchWeakAnchorComponentPresenter searchWeakAnchorComponentPresenter = this;
                            C865210Xq8<?> c865210Xq813 = searchWeakAnchorComponentPresenter.a;
                            if (c865210Xq813 != null && (interfaceC865230XqA4 = c865210Xq813.LJFF) != null) {
                                interfaceC865230XqA4.LJFF(searchWeakAnchorComponentPresenter.getView(), c865210Xq813);
                            }
                        }
                    });
                }
                final View view2 = getView();
                if (!ViewCompat.isAttachedToWindow(view2)) {
                    C865210Xq8<?> c865210Xq813 = this.a;
                    if (c865210Xq813 != null && (interfaceC865230XqA = c865210Xq813.LJFF) != null) {
                        interfaceC865230XqA.LIZJ(getView(), c865210Xq813);
                    }
                } else {
                    view2.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Xq7
                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewAttachedToWindow(View view3) {
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewDetachedFromWindow(View view3) {
                            InterfaceC865230XqA<C0Y1Z<?>> interfaceC865230XqA4;
                            view2.removeOnAttachStateChangeListener(this);
                            SearchWeakAnchorComponentModule.SearchWeakAnchorComponentPresenter searchWeakAnchorComponentPresenter = this;
                            C865210Xq8<?> c865210Xq814 = searchWeakAnchorComponentPresenter.a;
                            if (c865210Xq814 != null && (interfaceC865230XqA4 = c865210Xq814.LJFF) != null) {
                                interfaceC865230XqA4.LIZJ(searchWeakAnchorComponentPresenter.getView(), c865210Xq814);
                            }
                        }
                    });
                }
                View view3 = getView();
                Context context = getQContext().context();
                Intrinsics.checkNotNullParameter(view3, "view");
                Intrinsics.checkNotNullParameter(context, "context");
            }
        }
    }

    public SearchWeakAnchorComponentModule(ViewGroup viewGroup) {
        super(-1, null);
        this.a = viewGroup;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        InterfaceC862490Xlk interfaceC862490Xlk;
        C0Y1Z<?> c0y1zLIZ;
        if (qModel instanceof InterfaceC862490Xlk) {
            interfaceC862490Xlk = (InterfaceC862490Xlk) qModel;
        } else {
            interfaceC862490Xlk = null;
        }
        if (interfaceC862490Xlk == null || (c0y1zLIZ = interfaceC862490Xlk.LIZ()) == null || !(c0y1zLIZ instanceof C865210Xq8)) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        ViewGroup viewGroup2 = this.a;
        if (viewGroup2 == null) {
            z = false;
        } else {
            viewGroup = viewGroup2;
            z = true;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d2f79, viewGroup, z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
