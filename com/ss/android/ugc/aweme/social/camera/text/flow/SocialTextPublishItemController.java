package com.ss.android.ugc.aweme.social.camera.text.flow;

import X.C0R66;
import X.C1373670lk2;
import X.C512340JwL;
import X.C680160QfL;
import X.C680170QfM;
import X.C705340Rer;
import X.C748690TIi;
import X.InterfaceC680210QfQ;
import X.InterfaceC683910QlO;
import X.InterfaceC730710Seg;
import X.InterfaceC732660Shp;
import X.InterfaceC733950Sju;
import X.InterfaceC737140Sp3;
import Y.AObjectS288S0100000_18;
import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class SocialTextPublishItemController implements InterfaceC683910QlO, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer a;
    public final ViewGroup b;
    public final Function0<C705340Rer<C748690TIi>> c;
    public final Lazy d;
    public final Lazy e;
    public final C680160QfL f;
    public Function0<? extends Object> g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final Lazy j;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final CreationData LIZJ() {
        return (CreationData) this.i.getValue(this, k[2]);
    }

    public final InterfaceC730710Seg LJFF() {
        return (InterfaceC730710Seg) this.f.getValue(this, k[0]);
    }

    public final List<String> LIZLLL() {
        List<String> list;
        C748690TIi c748690TIiLIZLLL = this.c.invoke().LIZLLL();
        if (c748690TIiLIZLLL == null || (list = c748690TIiLIZLLL.LIZIZ) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    public final int LJ() {
        C748690TIi c748690TIiLIZLLL = this.c.invoke().LIZLLL();
        if (c748690TIiLIZLLL != null) {
            return c748690TIiLIZLLL.LIZ;
        }
        SocialTextPermissionController.j.getClass();
        return SocialTextPermissionController.l;
    }

    public final LifecycleOwner LJII() {
        ComponentActivity componentActivity = (ComponentActivity) this.h.getValue(this, k[1]);
        if (componentActivity != null) {
            return C0R66.LJIIIIZZ(this.a, componentActivity);
        }
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SocialTextPublishItemController.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SocialTextPublishItemController.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SocialTextPublishItemController.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final boolean LJI() {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC732660Shp editStickerServiceApi;
        InterfaceC733950Sju interfaceC733950SjuXw0;
        List<BaseSticker> listLJLLI;
        InterfaceC730710Seg interfaceC730710SegLJFF = LJFF();
        if (interfaceC730710SegLJFF == null || (interfaceC737140Sp3Hf0 = interfaceC730710SegLJFF.hf0()) == null || (editStickerServiceApi = interfaceC737140Sp3Hf0.getEditStickerServiceApi()) == null || (interfaceC733950SjuXw0 = editStickerServiceApi.Xw0()) == null || (listLJLLI = interfaceC733950SjuXw0.LJLLI()) == null || !(!listLJLLI.isEmpty())) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC683910QlO
    public final void LIZ() {
        InterfaceC730710Seg interfaceC730710SegLJFF;
        MutableLiveData<Boolean> mutableLiveDataN51;
        LifecycleOwner lifecycleOwnerLJII = LJII();
        if (lifecycleOwnerLJII != null && (interfaceC730710SegLJFF = LJFF()) != null && (mutableLiveDataN51 = interfaceC730710SegLJFF.n51()) != null) {
            mutableLiveDataN51.observe(lifecycleOwnerLJII, new C512340JwL(new ALambdaS901S0100000_17(this, 221)));
        }
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            C1373670lk2.LIZLLL(viewGroup, new ALambdaS849S0100000_18(this, 323));
        }
        this.c.invoke().observe(LJII(), new AObjectS288S0100000_18(this, 27));
    }

    public final void LJIIIIZZ() {
        Context context;
        int i;
        Context context2;
        ImageView imageView;
        Drawable drawable;
        Context context3;
        int i2;
        int i3;
        ViewGroup viewGroup = this.b;
        int i4 = R.color.ConstTextInverse;
        if (viewGroup != null && (context3 = viewGroup.getContext()) != null) {
            if (PrivacyPermissionService.LIZIZ.LJIIZILJ(Integer.valueOf(LJ()))) {
                i2 = R.string.__res_0x7f1184a7;
            } else {
                i2 = R.string.__res_0x7f1184a8;
            }
            TextView textView = (TextView) this.d.getValue();
            if (textView != null) {
                textView.setText(BrandService.INSTANCE.getString(i2));
            }
            if (LJI()) {
                i3 = R.color.ConstTextInverse;
            } else {
                i3 = R.color.__res_0x7f061a82;
            }
            TextView textView2 = (TextView) this.d.getValue();
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, i3));
            }
        }
        View view = (View) this.e.getValue();
        if (view != null && (context2 = view.getContext()) != null && (imageView = (ImageView) this.e.getValue()) != null && (drawable = imageView.getDrawable()) != null) {
            if (!LJI()) {
                i4 = R.color.__res_0x7f061a82;
            }
            DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, i4));
        }
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null && (context = viewGroup2.getContext()) != null) {
            int iLJ = LJ();
            if (LJI()) {
                if (PrivacyPermissionService.LIZIZ.LJIIZILJ(Integer.valueOf(iLJ))) {
                    i = R.color.__res_0x7f061a83;
                } else {
                    i = R.color.__res_0x7f061a85;
                }
            } else if (PrivacyPermissionService.LIZIZ.LJIIZILJ(Integer.valueOf(iLJ))) {
                i = R.color.__res_0x7f061a84;
            } else {
                i = R.color.__res_0x7f061a86;
            }
            ViewGroup viewGroup3 = this.b;
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
            ShapeDrawable shapeDrawable = new ShapeDrawable();
            shapeDrawable.setIntrinsicHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            shapeDrawable.setIntrinsicWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 120, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            float fApplyDimension = TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            shapeDrawable.setShape(new RoundRectShape(new float[]{fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension}, new RectF(), new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f}));
            shapeDrawable.getPaint().setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            viewGroup3.setBackground(shapeDrawable);
        }
    }

    @Override // X.InterfaceC683910QlO
    public final void LIZIZ(Function0<? extends Object> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g = listener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SocialTextPublishItemController(ObjectContainer diContainer, ViewGroup viewGroup, Function0<? extends C705340Rer<C748690TIi>> permissionLiveEventGetter) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(permissionLiveEventGetter, "permissionLiveEventGetter");
        this.a = diContainer;
        this.b = viewGroup;
        this.c = permissionLiveEventGetter;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 324));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 322));
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.h = C680170QfM.LIZIZ(diContainer, FragmentActivity.class);
        this.i = C680170QfM.LIZIZ(diContainer, CreationData.class);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 247));
    }
}
