package com.ss.android.ugc.aweme.commercialize.playfun;

import X.AnonymousClass1941;
import X.C146D;
import X.C1572550quo;
import X.C194A;
import X.C21401518iQ;
import X.C21415718ki;
import X.C215201193s;
import X.C2227308hI;
import X.C676860Qa1;
import X.C951690alQ;
import X.InterfaceC944310aZW;
import Y.AObjectS181S0100000_44;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.service.AdComponentMonitorLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemePlayFunModel;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdPlayFunComponent extends BaseAdFeedComponent {
    public FrameLayout A;
    public FrameLayout B;
    public AdPlayFunView C;
    public boolean D;
    public final AObjectS181S0100000_44 E;
    public final AObjectS181S0100000_44 F;
    public final AObjectS181S0100000_44 G;
    public final AObjectS181S0100000_44 H;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.AD_PLAY_FUN;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        super.LJJJJJL();
        AdPlayFunView adPlayFunView = this.C;
        if (adPlayFunView != null) {
            adPlayFunView.i = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        this.D = false;
        AdPlayFunView adPlayFunView = this.C;
        if (adPlayFunView != null) {
            adPlayFunView.i = false;
            adPlayFunView.getStateContext().LJII();
            SmartImageView smartImageView = adPlayFunView.b;
            if (smartImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eggImageView");
                smartImageView = null;
            }
            smartImageView.setImageDisplayListener(null);
            SmartImageView smartImageView2 = adPlayFunView.c;
            if (smartImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eggSecondImageView");
                smartImageView2 = null;
            }
            smartImageView2.setImageDisplayListener(null);
        }
        AdPlayFunView adPlayFunView2 = this.C;
        if (adPlayFunView2 != null) {
            adPlayFunView2.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        C1572550quo c1572550quo;
        C194A c194a;
        super.LJJJJL();
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null && (c194a = (C194A) viewModelProviderLIZ.get(C194A.class)) != null) {
                c194a.a.removeObserver(this.E);
                c194a.c.removeObserver(this.F);
                c194a.d.removeObserver(this.G);
            }
            ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ2 != null && (c1572550quo = (C1572550quo) viewModelProviderLIZ2.get(C1572550quo.class)) != null) {
                c1572550quo.a.removeObserver(this.H);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() throws Throwable {
        ViewParent parent;
        FrameLayout frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C1572550quo c1572550quo;
        C194A c194a;
        UrlModel imageInfo;
        AwemePlayFunModel playFunModel;
        int i;
        AwemeRawAd awemeRawAdLIZIZ;
        FragmentActivity activity;
        AwemeRawAd awemeRawAdLIZIZ2;
        FrameLayout frameLayout2;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemePlayFunModel playFunModel2;
        ViewGroup viewGroup;
        super.LJJIJLIJ();
        Aweme aweme = this.a.getAweme();
        View rootView = this.a.getRootView();
        boolean z = false;
        if (this.C == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a.getContext()), R.layout.__res_0x7f0d208c, null, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commercialize.playfun.AdPlayFunView");
            this.C = (AdPlayFunView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        AdPlayFunView adPlayFunView = this.C;
        if (adPlayFunView != null) {
            parent = adPlayFunView.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.C);
        }
        if (aweme != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (playFunModel2 = awemeRawAdLIZIZ3.getPlayFunModel()) != null && playFunModel2.getType() == 1) {
            z = true;
        }
        if (z) {
            if (this.B == null) {
                if (rootView != null) {
                    frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._1x_res_0x7f0a04b0);
                } else {
                    frameLayout2 = null;
                }
                this.B = frameLayout2;
            }
            FrameLayout frameLayout3 = this.B;
            if (frameLayout3 != null) {
                frameLayout3.addView(this.C, -1, -1);
            }
        } else {
            if (this.A == null) {
                if (rootView != null) {
                    frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._1w_res_0x7f0a04af);
                } else {
                    frameLayout = null;
                }
                this.A = frameLayout;
            }
            FrameLayout frameLayout4 = this.A;
            if (frameLayout4 != null) {
                frameLayout4.addView(this.C, -1, -1);
            }
        }
        if (rootView != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.bh4);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        AdPlayFunView adPlayFunView2 = this.C;
        if (adPlayFunView2 != null) {
            Intrinsics.checkNotNull(aweme);
            AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
            Intrinsics.checkNotNull(awemeRawAdLIZIZ4);
            AwemePlayFunModel playFunModel3 = awemeRawAdLIZIZ4.getPlayFunModel();
            if (playFunModel3 != null) {
                imageInfo = playFunModel3.getImageInfo();
            } else {
                imageInfo = null;
            }
            final Aweme aweme2 = this.a.getAweme();
            Fragment fragment = this.a.getFragment();
            if (fragment != null && (activity = fragment.getActivity()) != null && imageInfo != null) {
                if (aweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                    C21415718ki c21415718ki = new C21415718ki("playfun", "preload_start", -1);
                    c21415718ki.LIZLLL = aweme2.getAid();
                    c21415718ki.LJ = awemeRawAdLIZIZ2.getCreativeIdStr();
                    c21415718ki.LJFF = awemeRawAdLIZIZ2.getLogExtra();
                    AdComponentMonitorLogService.LJ().LIZIZ(c21415718ki);
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(imageInfo));
                lightenImageRequestBuilderLoad.LIZLLL = activity;
                lightenImageRequestBuilderLoad.LJJJJZI = true;
                lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.18kk
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        C21415818kj.LIZJ(aweme2, null, true);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                        String message;
                        Aweme aweme3 = aweme2;
                        if (th != null) {
                            message = th.getMessage();
                        } else {
                            message = null;
                        }
                        C21415818kj.LIZJ(aweme3, message, false);
                    }
                });
            }
            adPlayFunView2.j = aweme;
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                playFunModel = awemeRawAdLIZIZ.getPlayFunModel();
            } else {
                playFunModel = null;
            }
            adPlayFunView2.k = playFunModel;
            adPlayFunView2.getStateContext().LIZLLL = adPlayFunView2.k;
            View view = adPlayFunView2.e;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backgroundView");
                view = null;
            }
            if (adPlayFunView2.getStateContext().LJFF()) {
                i = R.color.__res_0x7f060181;
            } else {
                i = R.color.__res_0x7f060183;
            }
            view.setBackgroundResource(i);
            adPlayFunView2.setVisibility(8);
            adPlayFunView2.setIntroLl(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        Fragment fragment2 = this.a.getFragment();
        if (fragment2 != null) {
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment2, null, true);
            if (viewModelProviderLIZ != null && (c194a = (C194A) viewModelProviderLIZ.get(C194A.class)) != null) {
                c194a.a.observe(fragment2, this.E);
                c194a.c.observe(fragment2, this.F);
                c194a.d.observe(fragment2, this.G);
            }
            ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(fragment2, null, true);
            if (viewModelProviderLIZ2 != null && (c1572550quo = (C1572550quo) viewModelProviderLIZ2.get(C1572550quo.class)) != null) {
                c1572550quo.a.observe(fragment2, this.H);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJIZL(int i) {
        AdPlayFunView adPlayFunView = this.C;
        if (adPlayFunView != null) {
            adPlayFunView.getStateContext().LJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIL(C21401518iQ command) {
        float f;
        Intrinsics.checkNotNullParameter(command, "command");
        super.LJJIL(command);
        boolean z = command.LIZ;
        AdPlayFunView adPlayFunView = this.C;
        if (adPlayFunView != null) {
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            adPlayFunView.setAlpha(f);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJ(String str) {
        super.LJJJ(str);
        AdPlayFunView adPlayFunView = this.C;
        if (adPlayFunView != null) {
            C215201193s stateContext = adPlayFunView.getStateContext();
            AnonymousClass1941 anonymousClass1941 = stateContext.LJIJ.get(stateContext.LIZJ);
            if (anonymousClass1941 != null) {
                anonymousClass1941.LIZJ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJ(String str) {
        super.LJJJJJ(str);
        AdPlayFunView adPlayFunView = this.C;
        if (adPlayFunView != null) {
            C215201193s stateContext = adPlayFunView.getStateContext();
            AnonymousClass1941 anonymousClass1941 = stateContext.LJIJ.get(stateContext.LIZJ);
            if (anonymousClass1941 != null) {
                anonymousClass1941.LJ();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdPlayFunComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.E = new AObjectS181S0100000_44(this, 148);
        this.F = new AObjectS181S0100000_44(this, 146);
        this.G = new AObjectS181S0100000_44(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO);
        this.H = new AObjectS181S0100000_44(this, 145);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI(java.lang.String r11) {
        /*
            r10 = this;
            r3 = r11
            super.LJJJJI(r3)
            X.146D r0 = r10.a
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.getAweme()
            boolean r0 = r10.D
            if (r0 == 0) goto Lf
            return
        Lf:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r1)
            r2 = 0
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.feed.model.AwemePlayFunModel r0 = r0.getPlayFunModel()
            if (r0 == 0) goto L42
            float r1 = r0.getShowTime()
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 >= 0) goto L43
        L24:
            r0 = 1000(0x3e8, float:1.401E-42)
            float r0 = (float) r0
            float r2 = r2 * r0
            long r4 = (long) r2
            com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM r1 = r10.d
            if (r1 == 0) goto L41
            X.0Je7 r2 = new X.0Je7
            r6 = 0
            kotlin.jvm.internal.ALambdaS981S0100000_44 r7 = new kotlin.jvm.internal.ALambdaS981S0100000_44
            r0 = 28
            r7.<init>(r10, r0)
            r8 = 0
            r9 = 20
            r2.<init>(r3, r4, r6, r7, r8, r9)
            r0 = 1
            r1.Yk1(r2, r0)
        L41:
            return
        L42:
            r1 = 0
        L43:
            r2 = r1
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.playfun.AdPlayFunComponent.LJJJJI(java.lang.String):void");
    }

    public final void LJJLIIIJJIZ(int i) {
        String currentState;
        C215201193s stateContext;
        if (i == 0) {
            return;
        }
        AdPlayFunView adPlayFunView = this.C;
        if (adPlayFunView != null && (stateContext = adPlayFunView.getStateContext()) != null) {
            stateContext.LIZ.getStateContext().LJIIL = true;
            PointF pointFLIZIZ = stateContext.LIZIZ();
            if (pointFLIZIZ.y < stateContext.LIZJ(i).y) {
                AdPlayFunView adPlayFunView2 = stateContext.LIZ;
                adPlayFunView2.getStateContext().LJIILL = pointFLIZIZ;
                adPlayFunView2.getStateContext().LJIILIIL = true;
                return;
            }
        }
        AdPlayFunView adPlayFunView3 = this.C;
        if (adPlayFunView3 != null) {
            currentState = adPlayFunView3.getCurrentState();
        } else {
            currentState = null;
        }
        if (!Intrinsics.areEqual(currentState, "FinishState") && !Intrinsics.areEqual(currentState, "WidgetShowState")) {
            AdPlayFunView adPlayFunView4 = this.C;
            if (adPlayFunView4 != null) {
                adPlayFunView4.getStateContext().LJIILJJIL = i;
                adPlayFunView4.getStateContext().LJIILIIL = true;
                return;
            }
            return;
        }
        AdPlayFunView adPlayFunView5 = this.C;
        if (adPlayFunView5 == null) {
            return;
        }
        C215201193s stateContext2 = adPlayFunView5.getStateContext();
        PointF pointFLIZJ = stateContext2.LIZJ(i);
        float translationY = stateContext2.LJFF.getTranslationY();
        float f = pointFLIZJ.y;
        if (translationY == f) {
            return;
        }
        C676860Qa1.LIZ(f, stateContext2.LJFF).start();
    }
}
