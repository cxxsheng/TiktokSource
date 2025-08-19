package com.ss.android.ugc.aweme.refactor.douyin.share.improve;

import X.C1065070diI;
import X.C1069070dok;
import X.C1088970eKq;
import X.C1093950eSs;
import X.C1094010eSy;
import X.C782320Ufj;
import X.InterfaceC1084240eDD;
import X.InterfaceC1087550eIY;
import X.InterfaceC1093650eSO;
import X.InterfaceC1093990eSw;
import Y.ACListenerS40S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.debugtools.DebugToastUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.share.callback.IImSharePanelCallback;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.ImSharePanelController;
import com.ss.android.ugc.aweme.refactor.main.share.improve.DynamicShareDialog;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class ImSharePanelController implements IImSharePanelCallback {
    public static final C1094010eSy Companion = new Object() { // from class: X.0eSy
    };
    public int fullHeightEditLayout;
    public int minHeightOfEditLayout;
    public final C1069070dok model;
    public int originChannelBottomMargin;
    public int originChannelHeight;
    public int originChannelTopMargin;
    public int originShareActionTopDividerVisibility;
    public int originShareActionVisibility;
    public int originShareChannelVisibility;
    public final C1093950eSs provider;
    public InterfaceC1093990eSw realImChannel;

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImSharePanelCallback
    public void resetSharePanel() {
        LIZ(true);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImSharePanelCallback
    public InterfaceC1087550eIY getIMHooker() {
        if (this.provider.LJFF.getExtras().getBoolean("key_share_im_relation_select_activity_need_callback", false)) {
            return this.provider.LJI;
        }
        return null;
    }

    public final void dismissKeyBoard() {
        InterfaceC1093990eSw interfaceC1093990eSw = this.realImChannel;
        InterfaceC1093990eSw interfaceC1093990eSw2 = null;
        if (interfaceC1093990eSw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
            interfaceC1093990eSw = null;
        }
        View viewLJIIIIZZ = interfaceC1093990eSw.LJIIIIZZ();
        if (viewLJIIIIZZ != null && viewLJIIIIZZ.getVisibility() == 0) {
            InterfaceC1093990eSw interfaceC1093990eSw3 = this.realImChannel;
            if (interfaceC1093990eSw3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
                interfaceC1093990eSw3 = null;
            }
            if (interfaceC1093990eSw3.LJI()) {
                InterfaceC1093990eSw interfaceC1093990eSw4 = this.realImChannel;
                if (interfaceC1093990eSw4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
                } else {
                    interfaceC1093990eSw2 = interfaceC1093990eSw4;
                }
                KeyboardUtils.dismissKeyboard(interfaceC1093990eSw2.LJIIIIZZ());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImSharePanelCallback
    public boolean onBackPressed() {
        InterfaceC1093990eSw interfaceC1093990eSw = this.realImChannel;
        InterfaceC1093990eSw interfaceC1093990eSw2 = null;
        if (interfaceC1093990eSw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
            interfaceC1093990eSw = null;
        }
        View viewLJIIIIZZ = interfaceC1093990eSw.LJIIIIZZ();
        if (viewLJIIIIZZ == null || viewLJIIIIZZ.getVisibility() != 0) {
            return false;
        }
        InterfaceC1093990eSw interfaceC1093990eSw3 = this.realImChannel;
        if (interfaceC1093990eSw3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
        } else {
            interfaceC1093990eSw2 = interfaceC1093990eSw3;
        }
        if (interfaceC1093990eSw2.LIZ()) {
            return true;
        }
        LIZ(true);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImSharePanelCallback
    public void onDismiss() {
        C1093950eSs c1093950eSs = this.provider;
        InterfaceC1093650eSO interfaceC1093650eSO = c1093950eSs.LJII;
        if (interfaceC1093650eSO == null) {
            InterfaceC1084240eDD interfaceC1084240eDD = c1093950eSs.LJIIIIZZ;
            if (interfaceC1084240eDD != null) {
                interfaceC1084240eDD.LIZ(c1093950eSs.LIZ, c1093950eSs.LJFF);
            }
        } else {
            interfaceC1093650eSO.LIZ(c1093950eSs.LIZ, c1093950eSs.LJFF);
        }
        this.provider.LIZIZ.dismiss();
    }

    public final void setOutSideListener() {
        InterfaceC1093990eSw interfaceC1093990eSw = this.realImChannel;
        InterfaceC1093990eSw interfaceC1093990eSw2 = null;
        if (interfaceC1093990eSw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
            interfaceC1093990eSw = null;
        }
        View viewLJIIIIZZ = interfaceC1093990eSw.LJIIIIZZ();
        if (viewLJIIIIZZ != null && viewLJIIIIZZ.getVisibility() == 0) {
            InterfaceC1093990eSw interfaceC1093990eSw3 = this.realImChannel;
            if (interfaceC1093990eSw3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
                interfaceC1093990eSw3 = null;
            }
            if (interfaceC1093990eSw3.LJI()) {
                InterfaceC1093990eSw interfaceC1093990eSw4 = this.realImChannel;
                if (interfaceC1093990eSw4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
                    interfaceC1093990eSw4 = null;
                }
                interfaceC1093990eSw4.dismissKeyBoard();
                InterfaceC1093990eSw interfaceC1093990eSw5 = this.realImChannel;
                if (interfaceC1093990eSw5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
                } else {
                    interfaceC1093990eSw2 = interfaceC1093990eSw5;
                }
                KeyboardUtils.dismissKeyboard(interfaceC1093990eSw2.LJIIIIZZ());
                return;
            }
            InterfaceC1093990eSw interfaceC1093990eSw6 = this.realImChannel;
            if (interfaceC1093990eSw6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
            } else {
                interfaceC1093990eSw2 = interfaceC1093990eSw6;
            }
            interfaceC1093990eSw2.LIZIZ();
            LIZ(true);
            return;
        }
        this.provider.LIZIZ.cancel();
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareResult(boolean z) {
        IImShareCallback.DefaultImpls.onShareResult(this, z);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImSharePanelCallback
    public void bindShareChannel(InterfaceC1093990eSw channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.realImChannel = channel;
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareFailed(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onContactSelect(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        IImShareCallback.DefaultImpls.onContactSelect(this, contact);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareCancel(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        InterfaceC1087550eIY interfaceC1087550eIY = this.provider.LJI;
        if (interfaceC1087550eIY != null) {
            interfaceC1087550eIY.onShareCancel(sharePackage);
        }
    }

    public final void handleAnimStart(boolean z) {
        if (z) {
            this.provider.LIZLLL.setVisibility(0);
            return;
        }
        InterfaceC1093990eSw interfaceC1093990eSw = this.realImChannel;
        if (interfaceC1093990eSw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
            interfaceC1093990eSw = null;
        }
        View viewLJIIIIZZ = interfaceC1093990eSw.LJIIIIZZ();
        Intrinsics.checkNotNull(viewLJIIIIZZ);
        viewLJIIIIZZ.setVisibility(0);
    }

    public final void setHeight(int i) {
        InterfaceC1093990eSw interfaceC1093990eSw = this.realImChannel;
        if (interfaceC1093990eSw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
            interfaceC1093990eSw = null;
        }
        View viewLJIIIIZZ = interfaceC1093990eSw.LJIIIIZZ();
        if (viewLJIIIIZZ != null) {
            viewLJIIIIZZ.getLayoutParams().height = i;
            viewLJIIIIZZ.setVisibility(0);
            viewLJIIIIZZ.requestLayout();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImSharePanelCallback
    public void updateShareConfig(SharePanelConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C1093950eSs c1093950eSs = this.provider;
        SharePackage sharePackage = config.getSharePackage();
        c1093950eSs.getClass();
        Intrinsics.checkNotNullParameter(sharePackage, "<set-?>");
        c1093950eSs.LJFF = sharePackage;
        this.provider.LJI = config.getImHooker();
    }

    public final void handleAnimEnd(boolean z) {
        InterfaceC1093990eSw interfaceC1093990eSw = null;
        if (z) {
            InterfaceC1093990eSw interfaceC1093990eSw2 = this.realImChannel;
            if (interfaceC1093990eSw2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
                interfaceC1093990eSw2 = null;
            }
            View viewLJIIIIZZ = interfaceC1093990eSw2.LJIIIIZZ();
            Intrinsics.checkNotNull(viewLJIIIIZZ);
            viewLJIIIIZZ.setVisibility(8);
            View viewFindViewById = this.provider.LIZIZ.findViewById(R.id.x1a);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(this.originShareActionTopDividerVisibility);
            }
        } else {
            this.provider.LIZLLL.setVisibility(8);
            View viewFindViewById2 = this.provider.LIZIZ.findViewById(R.id.x1a);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(8);
            }
        }
        InterfaceC1093990eSw interfaceC1093990eSw3 = this.realImChannel;
        if (interfaceC1093990eSw3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
        } else {
            interfaceC1093990eSw = interfaceC1093990eSw3;
        }
        interfaceC1093990eSw.LIZJ(z);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public boolean onPreShare(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String str = "";
        String string = sharePackage.getExtras().getString("aid", "");
        if (string != null) {
            str = string;
        }
        if (ShareDependServiceImpl.LJJLIIIJ().LIZLLL(AwemeService.LJIJI().LJI(str))) {
            DmtToast.makeNegativeToast(this.provider.LIZ, R.string.__res_0x7f110288).show();
            return false;
        }
        InterfaceC1087550eIY interfaceC1087550eIY = this.provider.LJI;
        if (interfaceC1087550eIY != null) {
            return interfaceC1087550eIY.onPreShare(sharePackage);
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImSharePanelCallback
    public void onUpdateContact(List<IMContact> list) {
        int i = 0;
        if (list == null || list.isEmpty()) {
            View viewFindViewById = this.provider.LIZIZ.findViewById(R.id.x1a);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            View viewFindViewById2 = this.provider.LIZIZ.findViewById(R.id.x0__res_0x7f0a9cc5);
            View viewFindViewById3 = this.provider.LIZIZ.findViewById(R.id.x47);
            ImageView imageView = (ImageView) this.provider.LIZIZ.findViewById(R.id.c19);
            if (viewFindViewById2 != null) {
                if (viewFindViewById3 == null || viewFindViewById3.getVisibility() != 8) {
                    i = 8;
                }
                viewFindViewById2.setVisibility(i);
            }
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f0826ad);
            }
        }
    }

    public final void changeLayoutVisibility(boolean z) {
        InterfaceC1093990eSw interfaceC1093990eSw = null;
        if (z) {
            InterfaceC1093990eSw interfaceC1093990eSw2 = this.realImChannel;
            if (interfaceC1093990eSw2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
                interfaceC1093990eSw2 = null;
            }
            interfaceC1093990eSw2.LJ();
            this.provider.LIZJ.setVisibility(this.originShareChannelVisibility);
            this.provider.LIZLLL.setVisibility(this.originShareActionVisibility);
            InterfaceC1093990eSw interfaceC1093990eSw3 = this.realImChannel;
            if (interfaceC1093990eSw3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
                interfaceC1093990eSw3 = null;
            }
            View viewLJIIIIZZ = interfaceC1093990eSw3.LJIIIIZZ();
            Intrinsics.checkNotNull(viewLJIIIIZZ);
            viewLJIIIIZZ.setVisibility(8);
            InterfaceC1093990eSw interfaceC1093990eSw4 = this.realImChannel;
            if (interfaceC1093990eSw4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
            } else {
                interfaceC1093990eSw = interfaceC1093990eSw4;
            }
            View viewLIZLLL = interfaceC1093990eSw.LIZLLL();
            Intrinsics.checkNotNull(viewLIZLLL);
            viewLIZLLL.setVisibility(8);
            View viewFindViewById = this.provider.LIZIZ.findViewById(R.id.x1a);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(this.originShareActionTopDividerVisibility);
                return;
            }
            return;
        }
        this.provider.LIZJ.setVisibility(8);
        this.provider.LIZLLL.setVisibility(8);
        InterfaceC1093990eSw interfaceC1093990eSw5 = this.realImChannel;
        if (interfaceC1093990eSw5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
            interfaceC1093990eSw5 = null;
        }
        View viewLJIIIIZZ2 = interfaceC1093990eSw5.LJIIIIZZ();
        Intrinsics.checkNotNull(viewLJIIIIZZ2);
        viewLJIIIIZZ2.setVisibility(0);
        InterfaceC1093990eSw interfaceC1093990eSw6 = this.realImChannel;
        if (interfaceC1093990eSw6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
        } else {
            interfaceC1093990eSw = interfaceC1093990eSw6;
        }
        View viewLIZLLL2 = interfaceC1093990eSw.LIZLLL();
        Intrinsics.checkNotNull(viewLIZLLL2);
        viewLIZLLL2.setVisibility(0);
        View viewFindViewById2 = this.provider.LIZIZ.findViewById(R.id.x1a);
        if (viewFindViewById2 == null) {
            return;
        }
        viewFindViewById2.setVisibility(8);
    }

    public final void LIZ(final boolean z) {
        final int i;
        int i2;
        C782320Ufj c782320Ufj;
        MutableLiveData<Boolean> mutableLiveData;
        InterfaceC1093990eSw interfaceC1093990eSw = this.realImChannel;
        InterfaceC1093990eSw interfaceC1093990eSw2 = null;
        if (interfaceC1093990eSw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
            interfaceC1093990eSw = null;
        }
        View viewLJIIIIZZ = interfaceC1093990eSw.LJIIIIZZ();
        Intrinsics.checkNotNull(viewLJIIIIZZ);
        if (z) {
            if (viewLJIIIIZZ.getVisibility() != 0) {
                return;
            }
        } else if (viewLJIIIIZZ.getVisibility() == 0) {
            return;
        }
        C1093950eSs c1093950eSs = this.provider;
        if (c1093950eSs.LIZIZ instanceof DynamicShareDialog) {
            c1093950eSs.LIZLLL.setVisibility(8);
            if (z) {
                InterfaceC1093990eSw interfaceC1093990eSw3 = this.realImChannel;
                if (interfaceC1093990eSw3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
                    interfaceC1093990eSw3 = null;
                }
                interfaceC1093990eSw3.LJ();
                c1093950eSs.LIZJ.setVisibility(0);
                c1093950eSs.LJ.setVisibility(0);
            } else {
                c1093950eSs.LIZJ.setVisibility(8);
                c1093950eSs.LJ.setVisibility(8);
            }
            InterfaceC1093990eSw interfaceC1093990eSw4 = this.realImChannel;
            if (interfaceC1093990eSw4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
            } else {
                interfaceC1093990eSw2 = interfaceC1093990eSw4;
            }
            interfaceC1093990eSw2.LIZJ(z);
            return;
        }
        C1069070dok c1069070dok = this.model;
        if (c1069070dok != null && (c782320Ufj = (C782320Ufj) C1065070diI.LIZ(c1069070dok, C782320Ufj.class, null)) != null && (mutableLiveData = c782320Ufj.b) != null) {
            mutableLiveData.setValue(Boolean.valueOf(!z));
        }
        if (this.provider.LJFF.isFeedLiveShare()) {
            if (this.provider.LJFF.isFeedLiveShare() && this.fullHeightEditLayout <= 0) {
                this.fullHeightEditLayout = 0;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(UIUtils.getScreenWidth(this.provider.LIZ), Integer.MIN_VALUE);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(UIUtils.getScreenHeight(this.provider.LIZ), Integer.MIN_VALUE);
                InterfaceC1093990eSw interfaceC1093990eSw5 = this.realImChannel;
                if (interfaceC1093990eSw5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
                    interfaceC1093990eSw5 = null;
                }
                View viewLJIIIIZZ2 = interfaceC1093990eSw5.LJIIIIZZ();
                if (viewLJIIIIZZ2 != null) {
                    viewLJIIIIZZ2.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    this.fullHeightEditLayout = viewLJIIIIZZ2.getMeasuredHeight();
                }
            }
            this.minHeightOfEditLayout = (this.provider.LIZJ.getHeight() + this.provider.LIZLLL.getHeight()) - UnitUtils.dp2px(52.0d);
            if (this.provider.LJFF.isFeedLiveShare() && this.fullHeightEditLayout > 0 && this.minHeightOfEditLayout > 0) {
                if (!this.provider.LJFF.isFeedLiveShare() || this.fullHeightEditLayout <= 0 || this.minHeightOfEditLayout <= 0) {
                    return;
                }
                if (z) {
                    i = this.fullHeightEditLayout;
                    i2 = this.minHeightOfEditLayout;
                } else {
                    i = this.minHeightOfEditLayout;
                    i2 = this.fullHeightEditLayout;
                }
                final float fAbs = Math.abs(i - i2);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(i, i2);
                Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0eSx
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        boolean z2 = z;
                        if (z2) {
                            this.changeLayoutVisibility(z2);
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        boolean z2 = z;
                        if (!z2) {
                            this.changeLayoutVisibility(z2);
                        }
                    }
                });
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0eSv
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue = ((Float) animatedValue).floatValue();
                        float fAbs2 = Math.abs(fFloatValue - i);
                        this.setHeight((int) fFloatValue);
                        this.setAlpha(z, fAbs2, fAbs);
                    }
                });
                valueAnimatorOfFloat.setDuration(150L);
                valueAnimatorOfFloat.start();
                return;
            }
        }
        changeLayoutVisibility(z);
        InterfaceC1093990eSw interfaceC1093990eSw6 = this.realImChannel;
        if (interfaceC1093990eSw6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
            interfaceC1093990eSw6 = null;
        }
        interfaceC1093990eSw6.LIZJ(z);
        InterfaceC1093990eSw interfaceC1093990eSw7 = this.realImChannel;
        if (interfaceC1093990eSw7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
            interfaceC1093990eSw7 = null;
        }
        View viewLJIIIIZZ3 = interfaceC1093990eSw7.LJIIIIZZ();
        Intrinsics.checkNotNull(viewLJIIIIZZ3);
        ViewGroup.LayoutParams layoutParams = viewLJIIIIZZ3.getLayoutParams();
        if (this.originShareChannelVisibility == 0 && this.originShareActionVisibility == 0) {
            layoutParams.height = (this.provider.LIZJ.getHeight() + this.provider.LIZLLL.getHeight()) - UnitUtils.dp2px(52.0d);
        } else {
            layoutParams.height = UnitUtils.dp2px(140.0d);
        }
        InterfaceC1093990eSw interfaceC1093990eSw8 = this.realImChannel;
        if (interfaceC1093990eSw8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
        } else {
            interfaceC1093990eSw2 = interfaceC1093990eSw8;
        }
        View viewLJIIIIZZ4 = interfaceC1093990eSw2.LJIIIIZZ();
        Intrinsics.checkNotNull(viewLJIIIIZZ4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIIIZZ4, layoutParams);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onDataNotReady(SharePackage unreadySharePackage, Function1<? super SharePackage, Unit> onDataReady) {
        Intrinsics.checkNotNullParameter(unreadySharePackage, "unreadySharePackage");
        Intrinsics.checkNotNullParameter(onDataReady, "onDataReady");
        IImShareCallback.DefaultImpls.onDataNotReady(this, unreadySharePackage, onDataReady);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareComplete(SharePackage sharePackage, List<? extends IMContact> contractList) {
        Intrinsics.checkNotNullParameter(contractList, "contractList");
        IImShareCallback.DefaultImpls.onShareComplete(this, sharePackage, contractList);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareStart(SharePackage sharePackage, List<? extends IMContact> contractList) {
        Intrinsics.checkNotNullParameter(contractList, "contractList");
        IImShareCallback.DefaultImpls.onShareStart(this, sharePackage, contractList);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareSuccessWithSingleUser(SharePackage sharePackage, IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        IImShareCallback.DefaultImpls.onShareSuccessWithSingleUser(this, sharePackage, contact);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareSuccessWithUser(SharePackage sharePackage, List<? extends IMContact> contractList) {
        Intrinsics.checkNotNullParameter(contractList, "contractList");
        IImShareCallback.DefaultImpls.onShareSuccessWithUser(this, sharePackage, contractList);
        InterfaceC1087550eIY interfaceC1087550eIY = this.provider.LJI;
        if (interfaceC1087550eIY != null) {
            interfaceC1087550eIY.onShareSuccessWithUser(sharePackage, contractList);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImSharePanelCallback
    public void onContactSelect(IMContact contact, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(contact, "contact");
        InterfaceC1093990eSw interfaceC1093990eSw = this.realImChannel;
        if (interfaceC1093990eSw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
            interfaceC1093990eSw = null;
        }
        List<IMContact> listLJFF = interfaceC1093990eSw.LJFF();
        if (listLJFF != null && !listLJFF.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        LIZ(z2);
        InterfaceC1087550eIY interfaceC1087550eIY = this.provider.LJI;
        if (interfaceC1087550eIY != null) {
            interfaceC1087550eIY.LIZJ(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onChannelShare(String channel, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String str = "";
        String string = sharePackage.getExtras().getString("aid", "");
        if (string != null) {
            str = string;
        }
        ShareDependServiceImpl.LJJLIIIJ().LJIJ(this.provider.LIZ, AwemeService.LJIJI().LJI(str));
        InterfaceC1087550eIY interfaceC1087550eIY = this.provider.LJI;
        if (interfaceC1087550eIY != null) {
            interfaceC1087550eIY.onChannelShare(channel, sharePackage);
        }
        if (Intrinsics.areEqual(channel, "chat_merge") || Intrinsics.areEqual(channel, "create_group_share")) {
            this.provider.LIZIZ.dismiss();
        }
    }

    public ImSharePanelController(C1093950eSs provider, C1069070dok c1069070dok) {
        int visibility;
        View viewFindViewById;
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.provider = provider;
        this.model = c1069070dok;
        View viewFindViewById2 = provider.LIZIZ.findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 3629));
        }
        View viewFindViewById3 = provider.LIZIZ.findViewById(R.id.x5g);
        if (viewFindViewById3 != null) {
            C1088970eKq c1088970eKq = C1088970eKq.LIZ;
            String name = Button.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            C1088970eKq.LIZ(c1088970eKq, viewFindViewById3, "关闭", name, null, 4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS40S0100000_2(this, 3630));
        }
        TimonTransmit.android_view_View_post(provider.LIZJ, new Runnable() { // from class: X.0eSt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewGroup.LayoutParams layoutParams = this.a.provider.LIZJ.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                ImSharePanelController imSharePanelController = this.a;
                imSharePanelController.originChannelHeight = imSharePanelController.provider.LIZJ.getHeight();
                ImSharePanelController imSharePanelController2 = this.a;
                imSharePanelController2.originChannelTopMargin = marginLayoutParams.topMargin;
                imSharePanelController2.originChannelBottomMargin = marginLayoutParams.bottomMargin;
            }
        });
        final Dialog dialog = provider.LIZIZ;
        if (dialog != null && (dialog instanceof BottomSheetDialog) && (viewFindViewById = ((AppCompatDialog) dialog).findViewById(R.id.ehu)) != null) {
            final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            if (bottomSheetBehaviorFrom != null) {
                bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0eSu
                    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                    public final void onSlide(View bottomSheet, float f) {
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    }

                    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                    public final void onStateChanged(View bottomSheet, int i) {
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        Lazy lazy = DebugToastUtils.LIZ;
                        DebugToastUtils.LIZJ(String.valueOf(i));
                        if (i == 5) {
                            this.LIZ.dismissKeyBoard();
                            dialog.cancel();
                            bottomSheetBehaviorFrom.setState(4);
                        }
                    }
                });
            }
            bottomSheetBehaviorFrom.setPeekHeight(viewFindViewById.getHeight());
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
        }
        this.originShareChannelVisibility = provider.LIZJ.getVisibility();
        this.originShareActionVisibility = provider.LIZLLL.getVisibility();
        View viewFindViewById4 = provider.LIZIZ.findViewById(R.id.x1a);
        if (viewFindViewById4 != null) {
            visibility = viewFindViewById4.getVisibility();
        } else {
            visibility = 8;
        }
        this.originShareActionTopDividerVisibility = visibility;
        this.fullHeightEditLayout = -1;
        this.minHeightOfEditLayout = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0046  */
    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onShareSuccess(com.ss.android.ugc.aweme.sharer.ui.SharePackage r7, boolean r8) {
        /*
            r6 = this;
            java.lang.String r0 = "sharePackage"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0eSs r0 = r6.provider
            android.app.Dialog r0 = r0.LIZIZ
            r0.dismiss()
            android.os.Bundle r1 = r7.getExtras()
            java.lang.String r0 = "is_with_create_group"
            java.lang.String r0 = r1.getString(r0)
            java.lang.String r2 = "1"
            boolean r0 = android.text.TextUtils.equals(r0, r2)
            r5 = 0
            if (r0 != 0) goto L5c
            java.lang.String r1 = r7.getItemType()
            java.lang.String r0 = "live"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L46
            android.os.Bundle r1 = r7.getExtras()
            java.lang.String r0 = "episode_stage"
            java.lang.Object r0 = r1.get(r0)
            if (r0 == 0) goto Lad
            java.lang.String r1 = r0.toString()
        L3b:
            r0 = 4
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L5c
        L46:
            boolean r0 = r7.isFeedLiveShare()
            if (r0 == 0) goto La9
            r1 = 2131839333(0x7f114965, float:1.9311915E38)
        L4f:
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makePositiveToast(r0, r1)
            r0.show()
        L5c:
            android.os.Bundle r1 = r7.getExtras()
            java.lang.String r0 = "is_star"
            java.lang.String r0 = r1.getString(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L6d
            r1 = r5
        L6d:
            java.lang.String r4 = ""
            if (r1 == 0) goto L8b
            X.115r r0 = com.ss.android.ugc.aweme.discover.hitrank.IHitRankService.LIZ
            r0.getClass()
            X.C194868115r.LIZ()
            X.0GZs r3 = X.C421970GZs.LIZ
            java.lang.String r0 = "author_id"
            java.lang.String r2 = r1.getString(r0, r4)
            java.lang.String r0 = "sec_author_id"
            java.lang.String r1 = r1.getString(r0, r4)
            r0 = 3
            r3.LIZJ(r0, r2, r1, r5)
        L8b:
            X.0LND r3 = new X.0LND
            com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r2 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
            android.os.Bundle r1 = r7.getExtras()
            java.lang.String r0 = "aid"
            java.lang.String r0 = r1.getString(r0, r4)
            if (r0 == 0) goto L9e
            r4 = r0
        L9e:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.getAwemeById(r4)
            r3.<init>(r0)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r3)
            return
        La9:
            r1 = 2131839332(0x7f114964, float:1.9311913E38)
            goto L4f
        Lad:
            r1 = r5
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.refactor.douyin.share.improve.ImSharePanelController.onShareSuccess(com.ss.android.ugc.aweme.sharer.ui.SharePackage, boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onDismiss(Long l, SharePackage sharePackage, Context context) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(context, "context");
        IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onPanelHeadClick(boolean z, IMContact iMContact, String itemType) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        IImShareCallback.DefaultImpls.onPanelHeadClick(this, z, iMContact, itemType);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onSendMessageSuccess(Conversation conversation, Message message, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        IImShareCallback.DefaultImpls.onSendMessageSuccess(this, conversation, message, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareFailedWithUser(SharePackage sharePackage, List<? extends IMContact> contractList, IMError iMError) {
        Intrinsics.checkNotNullParameter(contractList, "contractList");
        InterfaceC1087550eIY interfaceC1087550eIY = this.provider.LJI;
        if (interfaceC1087550eIY != null) {
            interfaceC1087550eIY.LIZIZ(sharePackage, contractList);
        }
    }

    public final void setAlpha(boolean z, float f, float f2) {
        float f3;
        float f4 = f / f2;
        InterfaceC1093990eSw interfaceC1093990eSw = this.realImChannel;
        InterfaceC1093990eSw interfaceC1093990eSw2 = null;
        if (interfaceC1093990eSw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
            interfaceC1093990eSw = null;
        }
        View viewLJIIIIZZ = interfaceC1093990eSw.LJIIIIZZ();
        if (viewLJIIIIZZ != null) {
            if (z) {
                f3 = 1.0f - f4;
            } else {
                f3 = f4;
            }
            viewLJIIIIZZ.setAlpha(f3);
        }
        InterfaceC1093990eSw interfaceC1093990eSw3 = this.realImChannel;
        if (interfaceC1093990eSw3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realImChannel");
        } else {
            interfaceC1093990eSw2 = interfaceC1093990eSw3;
        }
        View viewLIZLLL = interfaceC1093990eSw2.LIZLLL();
        if (viewLIZLLL != null) {
            if (z) {
                f4 = 1.0f - f4;
            }
            viewLIZLLL.setAlpha(f4);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onSendMessageFailed(Conversation conversation, Message message, IMError iMError, SharePackage sharePackage) {
        IImShareCallback.DefaultImpls.onSendMessageFailed(this, conversation, message, iMError, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onChannelShare(String channelKey, boolean z, SharePackage sharePackage, Context context) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(context, "context");
        IImShareCallback.DefaultImpls.onChannelShare(this, channelKey, z, sharePackage, context);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onDismiss(Long l, SharePackage sharePackage, Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(context, "context");
        IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context, bundle);
    }
}
