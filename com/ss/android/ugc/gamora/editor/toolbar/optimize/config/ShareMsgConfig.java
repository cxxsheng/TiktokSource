package com.ss.android.ugc.gamora.editor.toolbar.optimize.config;

import X.AbstractC2274651Dts;
import X.C0RDW;
import X.C0UCM;
import X.C2268221DjV;
import X.C420420GTt;
import X.C430240GnD;
import X.C430840GoB;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.InterfaceC497690JWy;
import X.InterfaceC716300RwX;
import X.InterfaceC716500Rwr;
import X.InterfaceC719620S4n;
import X.InterfaceC720000S5z;
import X.InterfaceC765020Tsv;
import Y.AObjectS155S0100000_17;
import Y.AObjectS287S0100000_17;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.EditToolbarSupportShareMsg;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class ShareMsgConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] A;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f13912m;
    public final AbstractC2274651Dts n;
    public final C680150QfK o;
    public final C680160QfL p;
    public final C680160QfL q;
    public final C680160QfL r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS155S0100000_17 f13913t;
    public boolean u;
    public final AObjectS155S0100000_17 v;
    public boolean w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f110e47;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.SHARE_MSG;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f13912m;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIII() {
        return !LJJJJ().isOriginTextMode() ? 1 : 0;
    }

    public final VideoPublishEditModel LJJJJ() {
        return (VideoPublishEditModel) this.o.getValue(this, A[0]);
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return R.string.__res_0x7f110e48;
        }
        return R.string.__res_0x7f110e47;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZ() {
        if (LJJJJ().isOriginTextMode() && this.w && this.q.getValue(this, A[2]) != null) {
            return R.color.TextReverse;
        }
        return R.color.white;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final Drawable LJJIJ() {
        if (LJJJJ().isOriginTextMode()) {
            if (this.w) {
                return (Drawable) this.z.getValue();
            }
            Object value = this.y.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Drawable) value;
        }
        Object value2 = this.x.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        return (Drawable) value2;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        InterfaceC716500Rwr interfaceC716500Rwr;
        if (!EditToolbarSupportShareMsg.LIZ() || (interfaceC716500Rwr = (InterfaceC716500Rwr) this.p.getValue(this, A[1])) == null || interfaceC716500Rwr.eK0() || !this.u) {
            return false;
        }
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ShareMsgConfig.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ShareMsgConfig.class, "editShareApi", "getEditShareApi()Lcom/ss/android/ugc/gamora/editor/share/EditShareApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ShareMsgConfig.class, "keyboardToolbarApi", "getKeyboardToolbarApi()Lcom/ss/android/ugc/gamora/editor/text/toolbar/KeyBoardToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ShareMsgConfig.class, "contentApi", "getContentApi()Lcom/ss/android/ugc/gamora/editor/text/content/TextContentApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ShareMsgConfig.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/gamora/editor/preview/AwemeEditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        A = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C692300Qyv<Boolean> c692300QyvF2;
        C692300Qyv<Boolean> c692300QyvFN0;
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.SHARE_MSG;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.f13913t);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.v);
        }
        C680160QfL c680160QfL = this.q;
        KProperty<?>[] kPropertyArr = A;
        InterfaceC719620S4n interfaceC719620S4n = (InterfaceC719620S4n) c680160QfL.getValue(this, kPropertyArr[2]);
        if (interfaceC719620S4n != null && (c692300QyvFN0 = interfaceC719620S4n.FN0()) != null) {
            c692300QyvFN0.observe(this.n, new AObjectS287S0100000_17(this, 172));
        }
        InterfaceC720000S5z interfaceC720000S5z = (InterfaceC720000S5z) this.r.getValue(this, kPropertyArr[3]);
        if (interfaceC720000S5z != null && (c692300QyvF2 = interfaceC720000S5z.F2()) != null) {
            c692300QyvF2.observe(this.n, new AObjectS287S0100000_17(this, 173));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        boolean zIsLogin;
        T t2;
        InterfaceC497690JWy accountService;
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        T t3 = 0;
        if (!zIsLogin) {
            C430840GoB c430840GoB = new C430840GoB();
            c430840GoB.LIZ.putString("shoot_way", LJJJJ().getEditReportModel().getShootWay());
            c430840GoB.LIZ.putString("content_source", VideoEditPageMobHelper.LJII(LJJJJ()));
            c430840GoB.LIZ.putString("content_type", VideoEditPageMobHelper.LJIIIIZZ(LJJJJ()));
            CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(LJI(), "video_edit_page", "share_btn", c430840GoB.LIZ)), new ALambdaS848S0100000_17(this, 1059));
            t2 = Unit.INSTANCE;
        } else {
            t2 = 0;
        }
        c420420GTt.LIZJ = t2;
        if (zIsLogin) {
            InterfaceC716500Rwr interfaceC716500Rwr = (InterfaceC716500Rwr) this.p.getValue(this, A[1]);
            if (interfaceC716500Rwr != null) {
                interfaceC716500Rwr.LLIILII(false);
            }
            t3 = Unit.INSTANCE;
        }
        c420420GTt.LIZIZ = t3;
    }

    public ShareMsgConfig(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.f13912m = diContainer;
        this.n = parentScene;
        this.o = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC716500Rwr.class);
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC719620S4n.class);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC720000S5z.class);
        this.s = C680170QfM.LIZIZ(diContainer, InterfaceC716300RwX.class);
        this.f13913t = new AObjectS155S0100000_17(this, 128);
        this.u = true;
        this.v = new AObjectS155S0100000_17(this, 129);
        this.w = true;
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(291));
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(290));
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(416));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJJJIL(SmartImageView smartImageView, View view, View view2, View view3) {
        if (LJJJJ().isOriginTextMode()) {
            Integer num = (Integer) this.b.getValue();
            if (num != null && num.intValue() == 0) {
                if (smartImageView != null) {
                    smartImageView.setAlpha(0.3f);
                }
            } else {
                if (smartImageView == null) {
                    return;
                }
                smartImageView.setAlpha(1.0f);
            }
        }
    }
}
