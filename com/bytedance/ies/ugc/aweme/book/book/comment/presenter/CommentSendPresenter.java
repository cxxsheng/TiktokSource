package com.bytedance.ies.ugc.aweme.book.book.comment.presenter;

import X.C098S;
import X.C10E0;
import X.C10E9;
import X.C10EA;
import X.C10EF;
import X.C10EI;
import X.C1305504x0;
import X.C19253710Ea;
import X.C19254110Ee;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS42S0100000_4;
import Y.AConsumerS125S0100000_38;
import Y.AFunctionS470S0100000_38;
import Y.AUListenerS192S0100000_4;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.Animation;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.ugc.aweme.book.book.model.BookUserCommentStruct;
import com.bytedance.ies.ugc.aweme.book.book.view.LearningBookRatingBar;
import com.bytedance.ies.ugc.aweme.book.book.vm.LearningBookDetailViewModel;
import com.bytedance.ies.ugc.aweme.book.model.BookCommentResp;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class CommentSendPresenter extends BaseCommentPresenter {
    public DmtEditText e;
    public TextView f;
    public final BehaviorSubject<CharSequence> g;
    public int h;
    public int i;
    public String j;
    public ValueAnimator k;
    public LearningBookRatingBar l;

    /* renamed from: m, reason: collision with root package name */
    public final TransmitHandler f7599m;
    public final Lazy n;
    public Disposable o;
    public Disposable p;

    @Override // X.C10FX, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.d = null;
    }

    public CommentSendPresenter() {
        BehaviorSubject<CharSequence> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.g = behaviorSubjectCreate;
        this.j = "";
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CommentSendPresenter_<init>_mainHandler");
        this.f7599m = transmitHandler;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 13));
    }

    @Override // X.C10FX
    public final void X() {
        Disposable disposableSubscribe = this.g.map(new AFunctionS470S0100000_38(new ALambdaS888S0100000_4(this, 90), 2)).debounce(50L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 20), 9), new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(21), 9));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        T(disposableSubscribe);
        DmtEditText dmtEditText = this.e;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editView");
            dmtEditText = null;
        }
        dmtEditText.setImeOptions(268435460);
        dmtEditText.addTextChangedListener((C19253710Ea) this.n.getValue());
        dmtEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.05b1
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i != 2 && i != 4 && i != 6) {
                    return false;
                }
                return this.a.d0();
            }
        });
        a0().f.observe(getFragment(), new C1305504x0(new ALambdaS922S0100000_38(this, 21)));
        a0().h.observe(getFragment(), new C1305504x0(new ALambdaS922S0100000_38(this, 22)));
    }

    @Override // X.C10FX
    public final void W() {
        C10EA c10ea;
        BookUserCommentStruct value;
        BookUserCommentStruct value2;
        String text;
        MutableLiveData<BookUserCommentStruct> mutableLiveData;
        BookUserCommentStruct value3;
        Float rating;
        MutableLiveData<BookUserCommentStruct> mutableLiveData2;
        MutableLiveData<BookUserCommentStruct> mutableLiveData3;
        this.e = (DmtEditText) U(R.id.b2v);
        this.f = (TextView) U(R.id.b2y);
        this.l = (LearningBookRatingBar) U(R.id.b20);
        this.i = (int) UIUtils.dip2Px(getQContext().context(), 12.0f);
        this.h = (int) UIUtils.dip2Px(getQContext().context(), 76.0f);
        TextView textView = this.f;
        Integer numValueOf = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendButton");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(textView, this, 208));
        LearningBookRatingBar learningBookRatingBar = this.l;
        if (learningBookRatingBar != null) {
            learningBookRatingBar.setClickListener(new ACListenerS42S0100000_4(this, 69));
        }
        C19254110Ee c19254110Ee = this.d;
        if (c19254110Ee != null && (c10ea = c19254110Ee.b) != null) {
            LearningBookDetailViewModel learningBookDetailViewModelZ = Z();
            if (learningBookDetailViewModelZ != null && (mutableLiveData3 = learningBookDetailViewModelZ.A) != null) {
                value = mutableLiveData3.getValue();
            } else {
                value = null;
            }
            if (C10E0.LIZ(value) && (c10ea.LIZLLL instanceof C10E9)) {
                LearningBookDetailViewModel learningBookDetailViewModelZ2 = Z();
                if (learningBookDetailViewModelZ2 != null && (mutableLiveData2 = learningBookDetailViewModelZ2.A) != null) {
                    value2 = mutableLiveData2.getValue();
                } else {
                    value2 = null;
                }
                DmtEditText dmtEditText = this.e;
                if (dmtEditText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editView");
                    dmtEditText = null;
                }
                if (value2 == null || (text = value2.getText()) == null) {
                    text = "";
                }
                dmtEditText.setText(text);
                DmtEditText dmtEditText2 = this.e;
                if (dmtEditText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editView");
                    dmtEditText2 = null;
                }
                EmojiViewHelper.LJ(dmtEditText2, null, 0);
                e0(true);
                LearningBookDetailViewModel learningBookDetailViewModelZ3 = Z();
                if (learningBookDetailViewModelZ3 != null && (mutableLiveData = learningBookDetailViewModelZ3.A) != null && (value3 = mutableLiveData.getValue()) != null && (rating = value3.getRating()) != null && (numValueOf = Integer.valueOf((int) rating.floatValue())) != null && numValueOf.intValue() > 0) {
                    a0().h.postValue(Boolean.TRUE);
                }
                LearningBookRatingBar learningBookRatingBar2 = this.l;
                if (learningBookRatingBar2 != null) {
                    learningBookRatingBar2.setDefaultRate(numValueOf);
                }
            }
        }
    }

    public final boolean d0() {
        Boolean boolValueOf;
        String text;
        Integer numValueOf;
        Integer numValueOf2;
        MutableLiveData<BookUserCommentStruct> mutableLiveData;
        BookUserCommentStruct value;
        Float rating;
        MutableLiveData<BookUserCommentStruct> mutableLiveData2;
        BookUserCommentStruct value2;
        CharSequence charSequenceTrim;
        boolean z;
        DmtEditText dmtEditText = this.e;
        TextView textView = null;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editView");
            dmtEditText = null;
        }
        Editable text2 = dmtEditText.getText();
        if (text2 != null && (charSequenceTrim = StringsKt__StringsKt.trim(text2)) != null) {
            if (charSequenceTrim.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf) && CommonUtilsKt.LJIILJJIL(a0().h.getValue())) {
            DmtToast.makeNeutralToast(getQContext().context(), R.string.__res_0x7f115049, 1).show();
            return false;
        }
        C19254110Ee c19254110Ee = this.d;
        if (c19254110Ee == null || c19254110Ee.b == null) {
            return false;
        }
        DmtEditText dmtEditText2 = this.e;
        if (dmtEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editView");
            dmtEditText2 = null;
        }
        String strValueOf = String.valueOf(dmtEditText2.getText());
        LearningBookDetailViewModel learningBookDetailViewModelZ = Z();
        if (learningBookDetailViewModelZ != null && (mutableLiveData2 = learningBookDetailViewModelZ.A) != null && (value2 = mutableLiveData2.getValue()) != null) {
            text = value2.getText();
        } else {
            text = null;
        }
        if (Intrinsics.areEqual(strValueOf, text)) {
            LearningBookRatingBar learningBookRatingBar = this.l;
            if (learningBookRatingBar != null) {
                numValueOf = Integer.valueOf(learningBookRatingBar.getRating());
            } else {
                numValueOf = null;
            }
            LearningBookDetailViewModel learningBookDetailViewModelZ2 = Z();
            if (learningBookDetailViewModelZ2 != null && (mutableLiveData = learningBookDetailViewModelZ2.A) != null && (value = mutableLiveData.getValue()) != null && (rating = value.getRating()) != null) {
                numValueOf2 = Integer.valueOf((int) rating.floatValue());
            } else {
                numValueOf2 = null;
            }
            if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                a0().b.postValue(new Pair<>(Boolean.TRUE, Boolean.FALSE));
                return true;
            }
        }
        DmtEditText dmtEditText3 = this.e;
        if (dmtEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editView");
            dmtEditText3 = null;
        }
        if (String.valueOf(dmtEditText3.getText()).length() > 500) {
            DmtToast.makeNeutralToast(getQContext().context(), R.string.__res_0x7f11504a, 1).show();
            return false;
        }
        if (!NetworkUtils.isNetworkAvailable(getQContext().context())) {
            DmtToast.makeNeutralToast(getQContext().context(), R.string.__res_0x7f115047).show();
            TextView textView2 = this.f;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sendButton");
            } else {
                textView = textView2;
            }
            textView.setEnabled(true);
            return false;
        }
        TextView textView3 = this.f;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendButton");
            textView3 = null;
        }
        textView3.setEnabled(false);
        MutableLiveData<CharSequence> mutableLiveData3 = a0().f;
        DmtEditText dmtEditText4 = this.e;
        if (dmtEditText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editView");
        } else {
            textView = dmtEditText4;
        }
        mutableLiveData3.setValue(textView.getText());
        return true;
    }

    public final void b0(C10EA c10ea) {
        C10EI c10ei;
        C10EF c10ef;
        MutableLiveData<BookUserCommentStruct> mutableLiveData;
        BookUserCommentStruct value;
        C10EA c10ea2;
        Integer numValueOf;
        if (c10ea.LIZJ == null) {
            c10ea.LIZJ = new C10EF((String) null, (String) null, 0L, (String) null, (String) null, (String) null, (Integer) null, 255);
        }
        C10EF c10ef2 = c10ea.LIZJ;
        String cid = null;
        if (c10ef2 != null) {
            DmtEditText dmtEditText = this.e;
            if (dmtEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editView");
                dmtEditText = null;
            }
            c10ef2.LJ = String.valueOf(dmtEditText.getText());
        }
        C10EF c10ef3 = c10ea.LIZJ;
        if (c10ef3 != null) {
            c10ef3.LJFF = a0().g;
        }
        C10EF c10ef4 = c10ea.LIZJ;
        if (c10ef4 != null) {
            LearningBookRatingBar learningBookRatingBar = this.l;
            if (learningBookRatingBar != null) {
                numValueOf = Integer.valueOf(learningBookRatingBar.getRating());
            } else {
                numValueOf = null;
            }
            c10ef4.LJI = numValueOf;
        }
        C19254110Ee c19254110Ee = this.d;
        if (c19254110Ee != null && (c10ea2 = c19254110Ee.b) != null) {
            c10ei = c10ea2.LIZLLL;
        } else {
            c10ei = null;
        }
        if ((c10ei instanceof C10E9) && (c10ef = c10ea.LIZJ) != null) {
            LearningBookDetailViewModel learningBookDetailViewModelZ = Z();
            if (learningBookDetailViewModelZ != null && (mutableLiveData = learningBookDetailViewModelZ.A) != null && (value = mutableLiveData.getValue()) != null) {
                cid = value.getCid();
            }
            c10ef.LJII = cid;
        }
    }

    public final void e0(boolean z) {
        int i;
        int i2;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        TextView textView = this.f;
        DmtEditText dmtEditText = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendButton");
            textView = null;
        }
        if (textView.getVisibility() == i) {
            return;
        }
        TextView textView2 = this.f;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendButton");
            textView2 = null;
        }
        Animation animation = textView2.getAnimation();
        if (animation != null) {
            animation.cancel();
        }
        if (z) {
            TextView textView3 = this.f;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sendButton");
                textView3 = null;
            }
            ViewExtensionsKt.LJIIIIZZ(textView3);
            TextView textView4 = this.f;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sendButton");
                textView4 = null;
            }
            textView4.setEnabled(true);
            TextView textView5 = this.f;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sendButton");
                textView5 = null;
            }
            textView5.setAlpha(0.0f);
            TextView textView6 = this.f;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sendButton");
                textView6 = null;
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate = textView6.animate();
            if (viewPropertyAnimatorAnimate != null) {
                viewPropertyAnimatorAnimate.setStartDelay(0L);
                viewPropertyAnimatorAnimate.setDuration(200L);
                viewPropertyAnimatorAnimate.alpha(1.0f);
                viewPropertyAnimatorAnimate.start();
            }
        } else {
            TextView textView7 = this.f;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sendButton");
                textView7 = null;
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = textView7.animate();
            if (viewPropertyAnimatorAnimate2 != null) {
                viewPropertyAnimatorAnimate2.setStartDelay(0L);
                viewPropertyAnimatorAnimate2.setDuration(200L);
                viewPropertyAnimatorAnimate2.alpha(0.0f);
                viewPropertyAnimatorAnimate2.withEndAction(new Runnable() { // from class: X.10EX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TextView textView8 = this.a.f;
                        TextView textView9 = null;
                        if (textView8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("sendButton");
                            textView8 = null;
                        }
                        textView8.setVisibility(8);
                        TextView textView10 = this.a.f;
                        if (textView10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("sendButton");
                        } else {
                            textView9 = textView10;
                        }
                        textView9.setEnabled(false);
                    }
                });
                viewPropertyAnimatorAnimate2.start();
            }
        }
        DmtEditText dmtEditText2 = this.e;
        if (dmtEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editView");
        } else {
            dmtEditText = dmtEditText2;
        }
        ViewGroup.LayoutParams layoutParams = dmtEditText.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        int i3 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        if (z) {
            i2 = this.h;
        } else {
            i2 = this.i;
        }
        ValueAnimator valueAnimator = this.k;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i3, i2);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 19));
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.start();
        this.k = valueAnimatorOfInt;
    }

    public final void c0(C10EA c10ea, BookCommentResp bookCommentResp) {
        MutableLiveData<C10EA> mutableLiveData;
        if (bookCommentResp == null) {
            return;
        }
        C10EI c10ei = c10ea.LIZLLL;
        if (c10ei != null) {
            BookCommentResp bookCommentResp2 = new BookCommentResp(null, "", "");
            bookCommentResp2.status_code = bookCommentResp.status_code;
            bookCommentResp2.status_msg = bookCommentResp.status_msg;
            bookCommentResp2.setClickUidForFe(this.j);
            c10ei.LIZ = bookCommentResp2;
        }
        LearningBookDetailViewModel learningBookDetailViewModelZ = Z();
        if (learningBookDetailViewModelZ != null && (mutableLiveData = learningBookDetailViewModelZ.w) != null) {
            mutableLiveData.postValue(c10ea);
        }
    }
}
