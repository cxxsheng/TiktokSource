package com.ss.android.ugc.gamora.editor.sticker.lyric;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C0GA2;
import X.C0GR3;
import X.C0GU1;
import X.C0R66;
import X.C0SKB;
import X.C1773990w9i;
import X.C696830REw;
import X.C706770RhA;
import X.C738310Sqw;
import X.C739940StZ;
import X.C740020Sth;
import X.InterfaceC1372180lhd;
import X.InterfaceC680210QfQ;
import X.InterfaceC696820REv;
import X.InterfaceC740980SvF;
import X.InterfaceC741490Sw4;
import Y.AConsumerS104S0100000_17;
import Y.AObjectS149S0100000_9;
import Y.AObjectS155S0100000_17;
import Y.AUListenerS201S0100000_16;
import Y.AUListenerS202S0100000_17;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.view.ColorSelectLayout;
import com.ss.android.ugc.aweme.effect.EffectModel;
import com.ss.android.ugc.aweme.ktv.KtvRecordParam;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.tools.ktv.edit.sticker.KtvEffectExtra;
import com.ss.android.ugc.aweme.transition.DefaultViewTransition;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.lyric.EditLyricStickerViewModel;
import com.ss.android.ugc.gamora.editor.sticker.lyric.LyricEffectViewModel;
import com.ss.android.ugc.gamora.editor.sticker.lyric.LyricView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.view.style.StyleRecyclerView;
import com.ss.ugc.aweme.social.SocialData;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS27S0010000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public class LyricView extends Scene implements View.OnClickListener, InterfaceC680210QfQ {
    public C738310Sqw A;
    public int B;
    public final C740020Sth C;
    public final ObjectContainer a;
    public final Function0<EditLyricStickerViewModel> b;
    public ValueAnimator c;
    public ValueAnimator d;
    public ValueAnimator e;
    public boolean f;
    public boolean g;
    public AppCompatActivity h;
    public final Lazy i;
    public FrameLayout j;
    public View k;
    public LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f13861m;
    public ImageView n;
    public ImageView o;
    public FrameLayout p;
    public ColorSelectLayout q;
    public View r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public DefaultViewTransition f13862t;
    public InterfaceC696820REv u;
    public float v;
    public float w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    public ObjectContainer getDiContainer() {
        return this.a;
    }

    public final IEditDataDelegate LLJJIJIL() {
        return (IEditDataDelegate) this.z.getValue();
    }

    public final C739940StZ LLJJJ() {
        return (C739940StZ) this.x.getValue();
    }

    public final Effect FI0() {
        LyricEffectViewModel lyricEffectViewModel = LLJJJ().l;
        if (lyricEffectViewModel != null && lyricEffectViewModel.h.size() > 0) {
            return lyricEffectViewModel.h.get(0);
        }
        return null;
    }

    public final void hide() {
        if (this.s) {
            return;
        }
        EditLyricStickerViewModel editLyricStickerViewModelInvoke = this.b.invoke();
        editLyricStickerViewModelInvoke.getClass();
        editLyricStickerViewModelInvoke.setState(new ALambdaS27S0010000_17(false, 23));
        DefaultViewTransition defaultViewTransition = this.f13862t;
        if (defaultViewTransition != null) {
            defaultViewTransition.endTransition(new C696830REw());
        }
        ((InterfaceC740980SvF) this.i.getValue()).LJJIJIIJIL(this.C);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void show() {
        int i;
        boolean z;
        String title;
        String author;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int iIntValue;
        if (this.s) {
            return;
        }
        FrameLayout frameLayout = this.j;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            AppCompatActivity appCompatActivity = this.h;
            Interpolator interpolator = null;
            boolean z2 = false;
            if (appCompatActivity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                appCompatActivity = null;
            }
            if (this.k == null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(appCompatActivity), R.layout.__res_0x7f0d02fa, frameLayout, false);
                this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                    final EditLyricStickerScene editLyricStickerScene = (EditLyricStickerScene) this;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0Stg
                        @Override // X.AbstractViewOnClickListenerC693200R0x
                        public final void LIZ(View view) {
                            editLyricStickerScene.hide();
                        }
                    });
                }
                View view = this.k;
                if (view != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.line);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View view2 = this.k;
                Intrinsics.checkNotNull(view2);
                this.l = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.qbf);
                View view3 = this.k;
                Intrinsics.checkNotNull(view3);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.qbl);
                this.f13861m = textView;
                if (textView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
                }
                TextView textView2 = this.f13861m;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                View view4 = this.k;
                Intrinsics.checkNotNull(view4);
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.mr0);
                this.n = imageView;
                if (imageView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
                }
                ImageView imageView2 = this.n;
                if (imageView2 != null) {
                    final EditLyricStickerScene editLyricStickerScene2 = (EditLyricStickerScene) this;
                    TimonTransmit.android_view_View_post(imageView2, new Runnable() { // from class: X.0Std
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            float x;
                            LyricView lyricView = editLyricStickerScene2;
                            ImageView imageView3 = lyricView.n;
                            if (imageView3 != null) {
                                x = imageView3.getX();
                            } else {
                                x = 0.0f;
                            }
                            lyricView.v = x;
                        }
                    });
                }
                View view5 = this.k;
                Intrinsics.checkNotNull(view5);
                ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.mug);
                this.o = imageView3;
                if (imageView3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, this);
                }
                ImageView imageView4 = this.o;
                if (imageView4 != null) {
                    final EditLyricStickerScene editLyricStickerScene3 = (EditLyricStickerScene) this;
                    TimonTransmit.android_view_View_post(imageView4, new Runnable() { // from class: X.0Ste
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            float x;
                            LyricView lyricView = editLyricStickerScene3;
                            ImageView imageView5 = lyricView.o;
                            if (imageView5 != null) {
                                x = imageView5.getX();
                            } else {
                                x = 0.0f;
                            }
                            lyricView.w = x;
                        }
                    });
                }
                View view6 = this.k;
                Intrinsics.checkNotNull(view6);
                this.p = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.qbi);
                final C739940StZ c739940StZLLJJJ = LLJJJ();
                AppCompatActivity activity = this.h;
                if (activity == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                    activity = null;
                }
                FrameLayout frameLayout2 = this.p;
                c739940StZLLJJJ.getClass();
                Intrinsics.checkNotNullParameter(activity, "activity");
                c739940StZLLJJJ.e = activity;
                c739940StZLLJJJ.n = C0R66.LJFF(c739940StZLLJJJ.c, activity, true);
                AppCompatActivity appCompatActivity2 = c739940StZLLJJJ.e;
                if (appCompatActivity2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                    appCompatActivity2 = null;
                }
                LifecycleOwner lifecycleOwner = c739940StZLLJJJ.n;
                if (lifecycleOwner == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
                    lifecycleOwner = null;
                }
                c739940StZLLJJJ.l = LyricEffectViewModel.Companion.LIZ(appCompatActivity2, lifecycleOwner, c739940StZLLJJJ.c);
                if (c739940StZLLJJJ.d == null) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), R.layout.__res_0x7f0d02fb, frameLayout2, true);
                    c739940StZLLJJJ.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.qbh);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                    StyleRecyclerView styleRecyclerView = (StyleRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    c739940StZLLJJJ.f = styleRecyclerView;
                    if (styleRecyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLyricEffectRecyclerView");
                        styleRecyclerView = null;
                    }
                    AppCompatActivity appCompatActivity3 = c739940StZLLJJJ.e;
                    if (appCompatActivity3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        appCompatActivity3 = null;
                    }
                    styleRecyclerView.setLayoutManager(new LinearLayoutManager(appCompatActivity3, 0, false));
                    StyleRecyclerView styleRecyclerView2 = c739940StZLLJJJ.f;
                    if (styleRecyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLyricEffectRecyclerView");
                        styleRecyclerView2 = null;
                    }
                    LyricEffectViewModel lyricEffectViewModel = c739940StZLLJJJ.l;
                    if (lyricEffectViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lyricViewModel");
                        lyricEffectViewModel = null;
                    }
                    c739940StZLLJJJ.g = new LyricEffectItemAdapter(styleRecyclerView2, lyricEffectViewModel.bl1(), c739940StZLLJJJ.a);
                    StyleRecyclerView styleRecyclerView3 = c739940StZLLJJJ.f;
                    if (styleRecyclerView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLyricEffectRecyclerView");
                        styleRecyclerView3 = null;
                    }
                    styleRecyclerView3.setAdapter(c739940StZLLJJJ.g);
                    LyricEffectItemAdapter lyricEffectItemAdapter = c739940StZLLJJJ.g;
                    Intrinsics.checkNotNull(lyricEffectItemAdapter);
                    lyricEffectItemAdapter.LLLLL(c739940StZLLJJJ.k);
                    LyricEffectItemAdapter lyricEffectItemAdapter2 = c739940StZLLJJJ.g;
                    Intrinsics.checkNotNull(lyricEffectItemAdapter2);
                    lyricEffectItemAdapter2.LLLLLIL(c739940StZLLJJJ.f2252m);
                    LyricEffectItemAdapter lyricEffectItemAdapter3 = c739940StZLLJJJ.g;
                    Intrinsics.checkNotNull(lyricEffectItemAdapter3);
                    InterfaceC741490Sw4 interfaceC741490Sw4 = new InterfaceC741490Sw4() { // from class: X.0StY
                        @Override // X.InterfaceC741490Sw4
                        public final void LIZ(EffectModel model, final int i2, Function0 onFinish) {
                            Intrinsics.checkNotNullParameter(model, "model");
                            Intrinsics.checkNotNullParameter(onFinish, "onFinish");
                            C739940StZ c739940StZ = c739940StZLLJJJ;
                            final LyricEffectViewModel lyricEffectViewModel2 = null;
                            if (c739940StZ.a) {
                                Disposable disposable = c739940StZ.j;
                                if (disposable != null) {
                                    disposable.dispose();
                                }
                                C739940StZ c739940StZ2 = c739940StZLLJJJ;
                                LyricEffectViewModel lyricEffectViewModel3 = c739940StZ2.l;
                                if (lyricEffectViewModel3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("lyricViewModel");
                                } else {
                                    lyricEffectViewModel2 = lyricEffectViewModel3;
                                }
                                lyricEffectViewModel2.getClass();
                                Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0StU
                                    @Override // io.reactivex.ObservableOnSubscribe
                                    public final void subscribe(final ObservableEmitter<C738370Sr2> emitter) {
                                        int i3;
                                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                                        if (i2 < lyricEffectViewModel2.h.size() && (i3 = i2) >= 0) {
                                            Effect effect = lyricEffectViewModel2.h.get(i3);
                                            C0GDR effectPlatform = lyricEffectViewModel2.bl1().getEffectPlatform();
                                            if (effectPlatform != null) {
                                                final LyricEffectViewModel lyricEffectViewModel4 = lyricEffectViewModel2;
                                                if (effectPlatform.LJIJI(effect)) {
                                                    KtvEffectExtra ktvEffectExtra = (KtvEffectExtra) GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), effect.getExtra(), KtvEffectExtra.class);
                                                    lyricEffectViewModel4.Yk1(effect, ktvEffectExtra.getFontId(), ktvEffectExtra.getTitleId(), emitter);
                                                    return;
                                                } else {
                                                    effectPlatform.fetchEffect(effect, new IFetchEffectListener() { // from class: X.0StT
                                                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                                                        public final void onStart(Effect effect2) {
                                                        }

                                                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                                        public final void onSuccess(Effect effect2) {
                                                            Effect effect3 = effect2;
                                                            if (effect3 != null) {
                                                                LyricEffectViewModel lyricEffectViewModel5 = lyricEffectViewModel4;
                                                                ObservableEmitter<C738370Sr2> observableEmitter = emitter;
                                                                KtvEffectExtra ktvEffectExtra2 = (KtvEffectExtra) GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), effect3.getExtra(), KtvEffectExtra.class);
                                                                String fontId = ktvEffectExtra2.getFontId();
                                                                String titleId = ktvEffectExtra2.getTitleId();
                                                                Intrinsics.checkNotNull(observableEmitter);
                                                                lyricEffectViewModel5.Yk1(effect3, fontId, titleId, observableEmitter);
                                                                return;
                                                            }
                                                            emitter.tryOnError(new IllegalStateException("Download Ktv Lyric Effect Failed."));
                                                        }

                                                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                                                        public final void onFail(Effect effect2, ExceptionResult e) {
                                                            Intrinsics.checkNotNullParameter(e, "e");
                                                            emitter.tryOnError(new IllegalStateException("Download Ktv Lyric Effect Failed."));
                                                        }
                                                    });
                                                    return;
                                                }
                                            }
                                            emitter.tryOnError(new IllegalStateException("Download Ktv Lyric Effect Failed."));
                                            return;
                                        }
                                        emitter.tryOnError(new IllegalStateException("position not correct"));
                                    }
                                });
                                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                                c739940StZ2.j = observableCreate.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS104S0100000_17(new ALambdaS490S0200000_17(onFinish, (Function0<Unit>) c739940StZLLJJJ, (C739940StZ) 422), 30), new AConsumerS104S0100000_17(new ALambdaS888S0100000_4(onFinish, (Function0<Unit>) 798), 30));
                                return;
                            }
                            LyricEffectViewModel lyricEffectViewModel4 = c739940StZ.l;
                            if (lyricEffectViewModel4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("lyricViewModel");
                                lyricEffectViewModel4 = null;
                            }
                            if (i2 < lyricEffectViewModel4.h.size() && i2 >= 0) {
                                Effect effect = lyricEffectViewModel4.h.get(i2);
                                Effect effectCl1 = lyricEffectViewModel4.cl1(effect);
                                C0GDR effectPlatform = lyricEffectViewModel4.bl1().getEffectPlatform();
                                if (effectPlatform != null) {
                                    if (!effectPlatform.LJIJI(effect)) {
                                        lyricEffectViewModel4.bl1().LJ(effect);
                                        return;
                                    } else if (!effectPlatform.LJIJI(effectCl1)) {
                                        lyricEffectViewModel4.bl1().LJ(effectCl1);
                                        return;
                                    }
                                }
                                LyricEffectViewModel lyricEffectViewModel5 = c739940StZLLJJJ.l;
                                if (lyricEffectViewModel5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("lyricViewModel");
                                    lyricEffectViewModel5 = null;
                                }
                                if (i2 >= 0) {
                                    lyricEffectViewModel5.h.size();
                                }
                                Effect effect2 = lyricEffectViewModel5.h.get(i2);
                                LyricEffectViewModel lyricEffectViewModel6 = c739940StZLLJJJ.l;
                                if (lyricEffectViewModel6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("lyricViewModel");
                                    lyricEffectViewModel6 = null;
                                }
                                Effect effectCl12 = lyricEffectViewModel6.cl1(effect2);
                                EditLyricStickerViewModel editLyricStickerViewModelInvoke = c739940StZLLJJJ.b.invoke();
                                C738370Sr2 c738370Sr2 = new C738370Sr2(effect2, effectCl12, null);
                                editLyricStickerViewModelInvoke.getClass();
                                editLyricStickerViewModelInvoke.setState(new ALambdaS901S0100000_17(c738370Sr2, 850));
                            }
                        }
                    };
                    lyricEffectItemAdapter3.getClass();
                    lyricEffectItemAdapter3.f = interfaceC741490Sw4;
                    View view7 = c739940StZLLJJJ.d;
                    Intrinsics.checkNotNull(view7);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.l7m);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                    DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                    c739940StZLLJJJ.h = dmtStatusView;
                    if (dmtStatusView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
                        dmtStatusView = null;
                    }
                    AppCompatActivity appCompatActivity4 = c739940StZLLJJJ.e;
                    if (appCompatActivity4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        appCompatActivity4 = null;
                    }
                    DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(appCompatActivity4);
                    builderCreateDefaultBuilder.setColorMode(1);
                    dmtStatusView.setBuilder(builderCreateDefaultBuilder);
                    LyricEffectViewModel lyricEffectViewModel2 = c739940StZLLJJJ.l;
                    if (lyricEffectViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lyricViewModel");
                        lyricEffectViewModel2 = null;
                    }
                    MutableLiveData<LiveDataWrapper<List<Effect>>> mutableLiveData = lyricEffectViewModel2.b;
                    LifecycleOwner lifecycleOwner2 = c739940StZLLJJJ.n;
                    if (lifecycleOwner2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
                        lifecycleOwner2 = null;
                    }
                    mutableLiveData.observe(lifecycleOwner2, new AObjectS155S0100000_17(c739940StZLLJJJ, 124));
                    LyricEffectViewModel lyricEffectViewModel3 = c739940StZLLJJJ.l;
                    if (lyricEffectViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lyricViewModel");
                        lyricEffectViewModel3 = null;
                    }
                    MutableLiveData<LiveDataWrapper<List<Effect>>> mutableLiveData2 = lyricEffectViewModel3.c;
                    LifecycleOwner lifecycleOwner3 = c739940StZLLJJJ.n;
                    if (lifecycleOwner3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
                        lifecycleOwner3 = null;
                    }
                    mutableLiveData2.observe(lifecycleOwner3, new AObjectS149S0100000_9(c739940StZLLJJJ, 35));
                    LyricEffectViewModel lyricEffectViewModel4 = c739940StZLLJJJ.l;
                    if (lyricEffectViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lyricViewModel");
                        lyricEffectViewModel4 = null;
                    }
                    lyricEffectViewModel4.bl1().LIZJ(c739940StZLLJJJ);
                }
                View view8 = this.k;
                Intrinsics.checkNotNull(view8);
                ColorSelectLayout colorSelectLayout = (ColorSelectLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.d7__res_0x7f0a1f80);
                this.q = colorSelectLayout;
                if (colorSelectLayout != null) {
                    final EditLyricStickerScene editLyricStickerScene4 = (EditLyricStickerScene) this;
                    colorSelectLayout.setColorChangeListener(new InterfaceC1372180lhd() { // from class: X.0Sqv
                        @Override // X.InterfaceC1372180lhd
                        public final void LIZ(int i2) {
                            EditLyricStickerViewModel editLyricStickerViewModelInvoke = editLyricStickerScene4.b.invoke();
                            Integer numValueOf = Integer.valueOf(i2);
                            editLyricStickerViewModelInvoke.getClass();
                            editLyricStickerViewModelInvoke.setState(new ALambdaS901S0100000_17(numValueOf, 849));
                        }
                    });
                }
                if (!LLJJIJIL().LJLLILLLL().LJIJJ()) {
                    Integer num = this.b.invoke().b;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    ColorSelectLayout colorSelectLayout2 = this.q;
                    if (colorSelectLayout2 != null) {
                        colorSelectLayout2.setDefault(iIntValue);
                    }
                }
                this.B = 1;
                View view9 = this.k;
                Intrinsics.checkNotNull(view9);
                LinearLayout linearLayout = this.l;
                Intrinsics.checkNotNull(linearLayout);
                long j = 0;
                z = 0;
                DefaultViewTransition defaultViewTransition = new DefaultViewTransition((ViewGroup) frameLayout, view9, (View) linearLayout, j, j, interpolator, true, (Pair) (z2 ? 1 : 0), 376);
                this.f13862t = defaultViewTransition;
                Intrinsics.checkNotNull(defaultViewTransition);
                final EditLyricStickerScene editLyricStickerScene5 = (EditLyricStickerScene) this;
                defaultViewTransition.LJIIIZ = new C0SKB() { // from class: X.0Sta
                    @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                    public final void LIZ() {
                        InterfaceC696820REv interfaceC696820REv = editLyricStickerScene5.u;
                        if (interfaceC696820REv != null) {
                            interfaceC696820REv.LIZ();
                        }
                        editLyricStickerScene5.s = false;
                    }

                    @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                    public final void LIZIZ() {
                        LyricView lyricView = editLyricStickerScene5;
                        lyricView.s = true;
                        InterfaceC696820REv interfaceC696820REv = lyricView.u;
                        if (interfaceC696820REv != null) {
                            interfaceC696820REv.LIZIZ();
                        }
                    }

                    @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                    public final void onShowEnd() {
                        InterfaceC696820REv interfaceC696820REv = editLyricStickerScene5.u;
                        if (interfaceC696820REv != null) {
                            interfaceC696820REv.onShowEnd();
                        }
                        editLyricStickerScene5.s = false;
                    }

                    @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                    public final void LIZJ() {
                        LyricView lyricView = editLyricStickerScene5;
                        lyricView.s = true;
                        InterfaceC696820REv interfaceC696820REv = lyricView.u;
                        if (interfaceC696820REv != null) {
                            interfaceC696820REv.LIZJ();
                        }
                        Disposable disposable = editLyricStickerScene5.LLJJJ().j;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                    }

                    @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                    public final void LIZLLL(float f, int i2, int i3) {
                        InterfaceC696820REv interfaceC696820REv = editLyricStickerScene5.u;
                        if (interfaceC696820REv != null) {
                            interfaceC696820REv.LIZLLL(f, i2, i3);
                        }
                    }

                    @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                    public final void LJ(float f, int i2, int i3) {
                        InterfaceC696820REv interfaceC696820REv = editLyricStickerScene5.u;
                        if (interfaceC696820REv != null) {
                            interfaceC696820REv.LJ(f, i2, i3);
                        }
                    }
                };
            } else {
                z = 0;
            }
            if (LLJJIJIL().LJLLILLLL().LJIJJ()) {
                ImageView imageView5 = this.o;
                if (imageView5 != null) {
                    imageView5.setVisibility(8);
                }
            } else {
                ImageView imageView6 = this.o;
                if (imageView6 != null) {
                    imageView6.setAlpha(1.0f);
                }
            }
            AVMusic curMusic = ((IEditPageEventsDelegate) this.y.getValue()).LIZJ().getCurMusic();
            if (curMusic != null) {
                if (this.B == 0) {
                    TextView textView3 = this.f13861m;
                    if (textView3 != null) {
                        textView3.setVisibility(8);
                    }
                } else {
                    TextView textView4 = this.f13861m;
                    if (textView4 != null) {
                        textView4.setVisibility(z ? 1 : 0);
                    }
                }
                TextView textView5 = this.f13861m;
                if (textView5 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(curMusic.musicName);
                    sb.append(" - ");
                    sb.append(curMusic.authorName);
                    textView5.setText(StringBuilderCache.release(sb));
                }
                SocialData socialData = LLJJIJIL().getShortVideoContext().getSocialData();
                if (socialData != null && socialData.getExtraSocialExpressType() == 5) {
                    TextView textView6 = this.f13861m;
                    if (textView6 != null) {
                        textView6.setEnabled(z);
                    }
                    TextView textView7 = this.f13861m;
                    if (textView7 != null) {
                        textView7.setAlpha(0.5f);
                    }
                }
            }
            if (LLJJIJIL().LJLLILLLL().LJIJJ()) {
                TextView textView8 = this.f13861m;
                if (textView8 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    KtvRecordParam ktvRecordParamLJI = LLJJIJIL().LJLLLL().LJI();
                    if (ktvRecordParamLJI != null) {
                        title = ktvRecordParamLJI.getTitle();
                    } else {
                        title = null;
                    }
                    sb2.append(title);
                    sb2.append(" - ");
                    KtvRecordParam ktvRecordParamLJI2 = LLJJIJIL().LJLLLL().LJI();
                    if (ktvRecordParamLJI2 != null) {
                        author = ktvRecordParamLJI2.getAuthor();
                    } else {
                        author = null;
                    }
                    sb2.append(author);
                    textView8.setText(StringBuilderCache.release(sb2));
                }
                TextView textView9 = this.f13861m;
                if (textView9 != null) {
                    textView9.setVisibility(z ? 1 : 0);
                }
            }
            C739940StZ c739940StZLLJJJ2 = LLJJJ();
            c739940StZLLJJJ2.LIZIZ(true);
            if (c739940StZLLJJJ2.l == null) {
                AppCompatActivity appCompatActivity5 = c739940StZLLJJJ2.e;
                if (appCompatActivity5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                    appCompatActivity5 = null;
                }
                LifecycleOwner lifecycleOwner4 = c739940StZLLJJJ2.n;
                if (lifecycleOwner4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
                    lifecycleOwner4 = null;
                }
                c739940StZLLJJJ2.l = LyricEffectViewModel.Companion.LIZ(appCompatActivity5, lifecycleOwner4, c739940StZLLJJJ2.c);
            }
            if (c739940StZLLJJJ2.a) {
                LyricEffectViewModel lyricEffectViewModel5 = c739940StZLLJJJ2.l;
                if (lyricEffectViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lyricViewModel");
                    lyricEffectViewModel5 = null;
                }
                LyricRepository lyricRepositoryDl1 = lyricEffectViewModel5.dl1();
                ALambdaS893S0100000_9 aLambdaS893S0100000_9 = new ALambdaS893S0100000_9(lyricEffectViewModel5, 1056);
                ALambdaS893S0100000_9 aLambdaS893S0100000_92 = new ALambdaS893S0100000_9(lyricEffectViewModel5, 1059);
                lyricRepositoryDl1.getClass();
                ((C0GU1) lyricRepositoryDl1.LIZIZ.getValue()).LJJLIIIJ("lyrics", new C0GA2(aLambdaS893S0100000_9, new ALambdaS893S0100000_9((Function1) aLambdaS893S0100000_92, 1071)));
            } else {
                LyricEffectViewModel lyricEffectViewModel6 = c739940StZLLJJJ2.l;
                if (lyricEffectViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lyricViewModel");
                    lyricEffectViewModel6 = null;
                }
                LyricRepository lyricRepositoryDl12 = lyricEffectViewModel6.dl1();
                ALambdaS893S0100000_9 aLambdaS893S0100000_93 = new ALambdaS893S0100000_9(lyricEffectViewModel6, 1060);
                ALambdaS893S0100000_9 aLambdaS893S0100000_94 = new ALambdaS893S0100000_9(lyricEffectViewModel6, 1063);
                lyricRepositoryDl12.getClass();
                ((C0GU1) lyricRepositoryDl12.LIZIZ.getValue()).LJJLIIIJ("lyricstyle", new C0GA2(aLambdaS893S0100000_93, new ALambdaS893S0100000_9((Function1) aLambdaS893S0100000_94, 1073)));
                LyricRepository lyricRepositoryDl13 = lyricEffectViewModel6.dl1();
                ALambdaS893S0100000_9 aLambdaS893S0100000_95 = new ALambdaS893S0100000_9(lyricEffectViewModel6, 1064);
                ALambdaS893S0100000_9 aLambdaS893S0100000_96 = new ALambdaS893S0100000_9(lyricEffectViewModel6, 1067);
                lyricRepositoryDl13.getClass();
                ((C0GU1) lyricRepositoryDl13.LIZIZ.getValue()).LJJLIIIJ("lyricstylefont", new C0GA2(aLambdaS893S0100000_95, new ALambdaS893S0100000_9((Function1) aLambdaS893S0100000_96, 1072)));
            }
            View view10 = this.k;
            if (view10 != null) {
                view10.setVisibility(4);
            }
            DefaultViewTransition defaultViewTransition2 = this.f13862t;
            if (defaultViewTransition2 != null) {
                final EditLyricStickerScene editLyricStickerScene6 = (EditLyricStickerScene) this;
                defaultViewTransition2.startTransition(new C696830REw() { // from class: X.0Stf
                    @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
                    public final void LIZIZ() {
                        View view11 = editLyricStickerScene6.k;
                        if (view11 != null) {
                            view11.setVisibility(0);
                        }
                    }
                });
            }
            ((InterfaceC740980SvF) this.i.getValue()).LJJLIL(this.C);
            EditLyricStickerViewModel editLyricStickerViewModelInvoke = this.b.invoke();
            editLyricStickerViewModelInvoke.getClass();
            editLyricStickerViewModelInvoke.setState(new ALambdaS27S0010000_17(true, 23));
            i = z;
        } else {
            i = 0;
        }
        TextView textView10 = this.f13861m;
        Intrinsics.checkNotNull(textView10);
        textView10.setVisibility(i);
        if (LLJJIJIL().LJLLILLLL().LJIJJ()) {
            ImageView imageView7 = this.o;
            if (imageView7 != null) {
                imageView7.setVisibility(8);
            }
        } else {
            ImageView imageView8 = this.o;
            if (imageView8 != null) {
                imageView8.setVisibility(i);
            }
            ImageView imageView9 = this.o;
            if (imageView9 != null) {
                imageView9.requestLayout();
            }
        }
        ImageView imageView10 = this.n;
        if (imageView10 != null) {
            imageView10.setX(this.v);
        }
        ImageView imageView11 = this.n;
        if (imageView11 != null) {
            imageView11.requestLayout();
        }
        ColorSelectLayout colorSelectLayout3 = this.q;
        Intrinsics.checkNotNull(colorSelectLayout3);
        Object parent = colorSelectLayout3.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).getLayoutParams().width = i;
        ColorSelectLayout colorSelectLayout4 = this.q;
        Intrinsics.checkNotNull(colorSelectLayout4);
        Object parent2 = colorSelectLayout4.getParent();
        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
        ((View) parent2).getParent().requestLayout();
        this.B = 1;
        View view11 = this.r;
        if (view11 != null) {
            view11.setVisibility(4);
        }
    }

    public static final IEditPageEventsDelegate LLJJIJIIJIL(LyricView lyricView) {
        return (IEditPageEventsDelegate) lyricView.y.getValue();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer numValueOf;
        int i;
        int iDip2Px;
        ValueAnimator valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2;
        ViewEventTracker.onViewClick(view);
        AppCompatActivity appCompatActivity = null;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.mug) {
                this.f = true;
                hide();
                EditLyricStickerViewModel editLyricStickerViewModelInvoke = this.b.invoke();
                editLyricStickerViewModelInvoke.getClass();
                editLyricStickerViewModelInvoke.setState(AFLambdaS373S0000000_17.get$arr$(295));
                return;
            }
            if (numValueOf.intValue() == R.id.mr0) {
                if (this.B != 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                this.B = i ^ 1;
                ColorSelectLayout colorSelectLayout = this.q;
                Intrinsics.checkNotNull(colorSelectLayout);
                Object parent = colorSelectLayout.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                ViewGroup.LayoutParams layoutParams = ((View) parent).getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                int i2 = ((ViewGroup.MarginLayoutParams) layoutParams).width;
                if (this.B == 0) {
                    AppCompatActivity appCompatActivity2 = this.h;
                    if (appCompatActivity2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        appCompatActivity2 = null;
                    }
                    int iLJIIIZ = C706770RhA.LJIIIZ(appCompatActivity2);
                    AppCompatActivity appCompatActivity3 = this.h;
                    if (appCompatActivity3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                    } else {
                        appCompatActivity = appCompatActivity3;
                    }
                    iDip2Px = iLJIIIZ - ((int) UIUtils.dip2Px(appCompatActivity, 64.0f));
                } else {
                    iDip2Px = 0;
                }
                if (LLJJIJIL().LJLLILLLL().LJIJJ()) {
                    float f = this.v;
                    valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f);
                } else if (this.B == 0) {
                    valueAnimatorOfFloat = ValueAnimator.ofFloat(this.v, this.w);
                } else {
                    valueAnimatorOfFloat = ValueAnimator.ofFloat(this.w, this.v);
                }
                this.e = valueAnimatorOfFloat;
                if (this.B == 0) {
                    valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                } else {
                    valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                }
                this.c = valueAnimatorOfFloat2;
                C1773990w9i c1773990w9i = new C1773990w9i(0);
                ValueAnimator duration = ValueAnimator.ofInt(i2, iDip2Px).setDuration(250L);
                this.d = duration;
                if (duration != null) {
                    TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.0Stb
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            LyricView lyricView = this.a;
                            if (lyricView.B == 0) {
                                View view2 = lyricView.r;
                                if (view2 != null) {
                                    view2.setVisibility(0);
                                    return;
                                }
                                return;
                            }
                            View view3 = lyricView.r;
                            if (view3 == null) {
                                return;
                            }
                            view3.setVisibility(4);
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            LyricView lyricView = this.a;
                            if (lyricView.B == 0) {
                                TextView textView = lyricView.f13861m;
                                Intrinsics.checkNotNull(textView);
                                textView.setVisibility(8);
                                LinearLayout linearLayout = this.a.l;
                                Intrinsics.checkNotNull(linearLayout);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.line).setVisibility(0);
                                return;
                            }
                            TextView textView2 = lyricView.f13861m;
                            Intrinsics.checkNotNull(textView2);
                            textView2.setVisibility(0);
                            LinearLayout linearLayout2 = this.a.l;
                            Intrinsics.checkNotNull(linearLayout2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.line).setVisibility(4);
                        }
                    });
                }
                ValueAnimator valueAnimator = this.d;
                if (valueAnimator != null) {
                    valueAnimator.setInterpolator(c1773990w9i);
                }
                ValueAnimator valueAnimator2 = this.d;
                if (valueAnimator2 != null) {
                    valueAnimator2.addUpdateListener(new AUListenerS201S0100000_16(this, 21));
                }
                ValueAnimator valueAnimator3 = this.d;
                if (valueAnimator3 != null) {
                    valueAnimator3.start();
                }
                ValueAnimator valueAnimator4 = this.e;
                if (valueAnimator4 != null) {
                    valueAnimator4.setInterpolator(c1773990w9i);
                }
                ValueAnimator valueAnimator5 = this.e;
                if (valueAnimator5 != null) {
                    valueAnimator5.setDuration(250L);
                }
                ValueAnimator valueAnimator6 = this.e;
                if (valueAnimator6 != null) {
                    valueAnimator6.addUpdateListener(new AUListenerS202S0100000_17(this, 15));
                }
                ValueAnimator valueAnimator7 = this.e;
                if (valueAnimator7 != null) {
                    valueAnimator7.start();
                }
                ValueAnimator valueAnimator8 = this.c;
                if (valueAnimator8 != null) {
                    valueAnimator8.setInterpolator(c1773990w9i);
                }
                ValueAnimator valueAnimator9 = this.c;
                if (valueAnimator9 != null) {
                    valueAnimator9.setDuration(250L);
                }
                ValueAnimator valueAnimator10 = this.c;
                if (valueAnimator10 != null) {
                    valueAnimator10.addUpdateListener(new AUListenerS201S0100000_16(this, 22));
                }
                ValueAnimator valueAnimator11 = this.c;
                if (valueAnimator11 != null) {
                    TimonTransmit.android_animation_Animator_addListener(valueAnimator11, new Animator.AnimatorListener() { // from class: X.0Stc
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            if (this.a.LLJJIJIL().LJLLILLLL().LJIJJ()) {
                                ImageView imageView = this.a.o;
                                if (imageView != null) {
                                    imageView.setVisibility(8);
                                    return;
                                }
                                return;
                            }
                            LyricView lyricView = this.a;
                            if (lyricView.B == 0) {
                                ImageView imageView2 = lyricView.o;
                                if (imageView2 != null) {
                                    imageView2.setVisibility(4);
                                    return;
                                }
                                return;
                            }
                            ImageView imageView3 = lyricView.o;
                            if (imageView3 == null) {
                                return;
                            }
                            imageView3.setVisibility(0);
                        }
                    });
                }
                ValueAnimator valueAnimator12 = this.c;
                if (valueAnimator12 == null) {
                    return;
                }
                valueAnimator12.start();
                return;
            }
            if (numValueOf.intValue() != R.id.qbl || LLJJIJIL().LJLLILLLL().LJIJJ()) {
                return;
            }
            this.g = true;
            hide();
            EditLyricStickerViewModel editLyricStickerViewModelInvoke2 = this.b.invoke();
            C738310Sqw c738310Sqw = this.A;
            editLyricStickerViewModelInvoke2.getClass();
            editLyricStickerViewModelInvoke2.setState(new ALambdaS901S0100000_17(c738310Sqw, 853));
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0Sth] */
    public LyricView(ObjectContainer diContainer, Function0<EditLyricStickerViewModel> lyricStickerViewModel) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lyricStickerViewModel, "lyricStickerViewModel");
        this.a = diContainer;
        this.b = lyricStickerViewModel;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1024));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1023));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1022));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1021));
        this.C = new C0GR3() { // from class: X.0Sth
            @Override // X.C0GR3
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i == 4) {
                    this.a.hide();
                    return true;
                }
                return false;
            }
        };
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        this.h = (AppCompatActivity) activity;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2dc6, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.j = frameLayout;
        Intrinsics.checkNotNull(frameLayout);
        return frameLayout;
    }
}
