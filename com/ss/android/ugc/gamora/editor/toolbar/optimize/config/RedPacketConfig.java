package com.ss.android.ugc.gamora.editor.toolbar.optimize.config;

import X.AbstractC2274651Dts;
import X.C0RDW;
import X.C0UCM;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.InterfaceC719620S4n;
import X.InterfaceC719990S5y;
import X.InterfaceC720000S5z;
import Y.AObjectS287S0100000_17;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class RedPacketConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] B;
    public final AObjectS287S0100000_17 A;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f13910m;
    public final AbstractC2274651Dts n;
    public final C680150QfK o;
    public final C680160QfL p;
    public final C680160QfL q;
    public final C680160QfL r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13911t;
    public boolean u;
    public final Lazy v;
    public final AObjectS287S0100000_17 w;
    public final AObjectS287S0100000_17 x;
    public final AObjectS287S0100000_17 y;
    public final AObjectS287S0100000_17 z;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJIILJJIL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final String LJJIJL() {
        return "lottie/red_packet_icon_lottie.json";
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.RED_PACKET;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f13910m;
    }

    public final VideoPublishEditModel LJJJJ() {
        return (VideoPublishEditModel) this.o.getValue(this, B[0]);
    }

    public final EditRedPacketApi LJJJJI() {
        return (EditRedPacketApi) this.p.getValue(this, B[1]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final Float LJJIIJZLJL() {
        float f;
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 1) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        return Float.valueOf(f);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZ() {
        if (this.u && this.q.getValue(this, B[2]) != null) {
            return R.color.TextReverse;
        }
        return R.color.white;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        if (LJJJJ().isSimpleRedPacketHasPaid()) {
            return R.string.__res_0x7f1174ef;
        }
        return R.string.__res_0x7f1174f3;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        if (LJJJJ().isSimpleRedPacketHasPaid()) {
            return R.drawable.__res_0x7f08329f;
        }
        return R.drawable.__res_0x7f08329e;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        if (LJJJJ().isSimpleRedPacketHasPaid()) {
            return R.string.__res_0x7f1174ef;
        }
        return R.string.__res_0x7f1174f3;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        if (((Boolean) this.v.getValue()).booleanValue() && this.f13911t) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RedPacketConfig.class, "model", "getModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RedPacketConfig.class, "redPacketApi", "getRedPacketApi()Lcom/ss/android/ugc/gamora/editor/redpacket/EditRedPacketApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RedPacketConfig.class, "keyboardToolbarApi", "getKeyboardToolbarApi()Lcom/ss/android/ugc/gamora/editor/text/toolbar/KeyBoardToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(RedPacketConfig.class, "contentApi", "getContentApi()Lcom/ss/android/ugc/gamora/editor/text/content/TextContentApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(RedPacketConfig.class, "textKeyBoardApi", "getTextKeyBoardApi()Lcom/ss/android/ugc/gamora/editor/text/keyboard/TextKeyBoardApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        B = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        MutableLiveData mutableLiveDataM8;
        C692300Qyv<Boolean> c692300QyvF2;
        C692300Qyv<Boolean> c692300QyvFN0;
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.RED_PACKET;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.x);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.y);
        }
        C680160QfL c680160QfL = this.q;
        KProperty<?>[] kPropertyArr = B;
        InterfaceC719620S4n interfaceC719620S4n = (InterfaceC719620S4n) c680160QfL.getValue(this, kPropertyArr[2]);
        if (interfaceC719620S4n != null && (c692300QyvFN0 = interfaceC719620S4n.FN0()) != null) {
            c692300QyvFN0.observe(this.n, this.z);
        }
        InterfaceC720000S5z interfaceC720000S5z = (InterfaceC720000S5z) this.r.getValue(this, kPropertyArr[3]);
        if (interfaceC720000S5z != null && (c692300QyvF2 = interfaceC720000S5z.F2()) != null) {
            c692300QyvF2.observe(this.n, this.A);
        }
        EditRedPacketApi editRedPacketApiLJJJJI = LJJJJI();
        if (editRedPacketApiLJJJJI != null && (mutableLiveDataM8 = editRedPacketApiLJJJJI.M8()) != null) {
            mutableLiveDataM8.observe(this.n, this.w);
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJJI(TextView textView) {
        if (textView != null) {
            textView.setVisibility(0);
            textView.setText(LJJJ());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(C2268221DjV.LIZIZ())) {
            CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ(), "网络异常，请稍后重试");
            return;
        }
        InterfaceC719990S5y interfaceC719990S5y = (InterfaceC719990S5y) this.s.getValue(this, B[4]);
        if (interfaceC719990S5y != null) {
            interfaceC719990S5y.hideKeyboard();
        }
        EditRedPacketApi editRedPacketApiLJJJJI = LJJJJI();
        if (editRedPacketApiLJJJJI != null) {
            editRedPacketApiLJJJJI.ua();
        }
        VideoEditPageMobHelper.LJJJJIZL(LJJJJ());
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIL(final LottieAnimationView lottieAnimationView, final SmartImageView smartImageView) {
        EditRedPacketApi editRedPacketApiLJJJJI;
        if (lottieAnimationView != null && !LJJJJ().isSimpleRedPacketHasPaid() && (editRedPacketApiLJJJJI = LJJJJI()) != null && editRedPacketApiLJJJJI.ba()) {
            lottieAnimationView.setImageAssetsFolder("lottie/red_packet");
            lottieAnimationView.setAnimation("lottie/red_packet_icon_lottie.json");
            lottieAnimationView.setVisibility(0);
            if (smartImageView != null) {
                smartImageView.setVisibility(8);
            }
            lottieAnimationView.playAnimation();
            lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.0SDu
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    EditRedPacketApi editRedPacketApiLJJJJI2 = this.a.LJJJJI();
                    if (editRedPacketApiLJJJJI2 != null) {
                        editRedPacketApiLJJJJI2.Rg();
                    }
                    lottieAnimationView.setVisibility(8);
                    View view = smartImageView;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    lottieAnimationView.removeAnimatorListener(this);
                }
            });
        }
    }

    public RedPacketConfig(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.f13910m = diContainer;
        this.n = parentScene;
        this.o = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.p = C680170QfM.LIZIZ(diContainer, EditRedPacketApi.class);
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC719620S4n.class);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC720000S5z.class);
        this.s = C680170QfM.LIZIZ(diContainer, InterfaceC719990S5y.class);
        this.f13911t = true;
        this.u = true;
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1057));
        this.w = new AObjectS287S0100000_17(this, 171);
        this.x = new AObjectS287S0100000_17(this, 168);
        this.y = new AObjectS287S0100000_17(this, 170);
        this.z = new AObjectS287S0100000_17(this, 167);
        this.A = new AObjectS287S0100000_17(this, 169);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJJJIL(SmartImageView smartImageView, View view, View view2, View view3) {
        TextView textView;
        TextView textView2;
        if (this.u && this.q.getValue(this, B[2]) != null) {
            if ((view instanceof TextView) && (textView2 = (TextView) view) != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.n.requireActivity(), R.color.TextReverse));
            }
        } else if ((view instanceof TextView) && (textView = (TextView) view) != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.n.requireActivity(), R.color.white));
        }
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 1) {
            if (smartImageView != null) {
                smartImageView.setAlpha(1.0f);
            }
            if (view != null) {
                view.setAlpha(1.0f);
                return;
            }
            return;
        }
        if (smartImageView != null) {
            smartImageView.setAlpha(0.3f);
        }
        if (view == null) {
            return;
        }
        view.setAlpha(0.3f);
    }
}
