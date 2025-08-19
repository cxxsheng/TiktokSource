package com.ss.android.ugc.aweme.collection.collectfolder.ui;

import X.C10GO;
import X.C1396690mLA;
import X.C19308710Ze;
import X.C2261691DXo;
import X.C2265751DfW;
import X.InterfaceC1396700mLB;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.profile.model.PanelParam;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class BaseQuickCollectPopupWindow implements C10GO {
    public static final /* synthetic */ int i = 0;
    public final PanelParam a;
    public int b;
    public PopupWindow c;
    public boolean d;
    public ImageView e;
    public Rect f;
    public boolean g;
    public final Function0<Unit> h;

    public abstract void LIZIZ(FrameLayout.LayoutParams layoutParams);

    public abstract void LIZJ(InterfaceC1396700mLB interfaceC1396700mLB);

    public abstract PopupWindow LIZLLL();

    public abstract InterfaceC1396700mLB LJ();

    public abstract Drawable LJII();

    public abstract void LJIIIIZZ();

    public abstract boolean LJIIJ();

    public abstract void LJIIJJI();

    public BaseQuickCollectPopupWindow(PanelParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = param;
        new ArrayList();
        this.h = new ALambdaS860S0100000_29(this, 212);
    }

    @Override // X.C10GO
    public final void LLJJJJ(List<FavoritesFolderInfo> list) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Rect rect;
        LottieAnimationView lottieAnimationView;
        Intrinsics.checkNotNullParameter(list, "list");
        this.c = LIZLLL();
        LJIIIIZZ();
        this.b = list.size();
        ArrayList arrayList = new ArrayList();
        Iterator it = CollectionsKt___CollectionsKt.take(list, 3).iterator();
        while (it.hasNext()) {
            arrayList.add(new C1396690mLA((FavoritesFolderInfo) it.next(), 10));
        }
        if (list.size() >= 4) {
            FavoritesFolderInfo favoritesFolderInfo = new FavoritesFolderInfo();
            favoritesFolderInfo.setName("更多收藏夹");
            arrayList.add(new C1396690mLA(favoritesFolderInfo, 11));
        } else {
            FavoritesFolderInfo favoritesFolderInfo2 = new FavoritesFolderInfo();
            favoritesFolderInfo2.setName("新建收藏夹");
            arrayList.add(new C1396690mLA(favoritesFolderInfo2, 12));
        }
        if (LJIIJ()) {
            CollectionsKt___CollectionsJvmKt.reverse(arrayList);
        }
        Iterator it2 = arrayList.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InterfaceC1396700mLB interfaceC1396700mLBLJ = LJ();
            LIZJ(interfaceC1396700mLBLJ);
            interfaceC1396700mLBLJ.LIZJ((C1396690mLA) next, i2);
            i2 = i3;
        }
        View viewLIZIZ = this.a.LIZIZ();
        if (viewLIZIZ != null) {
            C2261691DXo.LIZ.getClass();
            if (C2261691DXo.LJI(viewLIZIZ)) {
                View viewLIZIZ2 = this.a.LIZIZ();
                if (viewLIZIZ2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ2, R.id.d5n);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                    rect = null;
                } else {
                    float fLJ = C2265751DfW.LIZIZ.LJ();
                    View viewLIZIZ3 = this.a.LIZIZ();
                    Intrinsics.checkNotNull(viewLIZIZ3);
                    float scaleX = viewLIZIZ3.getScaleX() * fLJ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new int[2]);
                    float f = 1;
                    float f2 = 2;
                    int height = ((int) (r0[1] - (((f - scaleX) * viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight()) / f2))) - IPadCommonServiceDelegate.INSTANCE.LJIJI(this.a.LIZ());
                    View viewLIZIZ4 = this.a.LIZIZ();
                    Intrinsics.checkNotNull(viewLIZIZ4);
                    float scaleX2 = viewLIZIZ4.getScaleX() * fLJ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new int[2]);
                    rect = new Rect((int) (r0[0] - (((f - scaleX2) * viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth()) / f2)), height, 0, 0);
                }
                this.f = rect;
                LJIIJJI();
                View viewLIZIZ5 = this.a.LIZIZ();
                if (viewLIZIZ5 != null && (lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ5, R.id.d5n)) != null) {
                    lottieAnimationView.setProgress(1.0f);
                    lottieAnimationView.setDrawingCacheEnabled(true);
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(lottieAnimationView.getDrawingCache());
                    lottieAnimationView.setDrawingCacheEnabled(false);
                    ImageView imageView = new ImageView(this.a.LIZ());
                    lottieAnimationView.setScaleX(0.95f);
                    lottieAnimationView.setScaleY(0.95f);
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    Context context = C19308710Ze.LIZ;
                    DrawableCompat.wrap(bitmapDrawable);
                    Drawable drawableMutate = bitmapDrawable.mutate();
                    DrawableCompat.setTint(drawableMutate, -215548);
                    imageView.setImageDrawable(drawableMutate);
                    float fLJ2 = C2265751DfW.LIZIZ.LJ();
                    imageView.setScaleX(lottieAnimationView.getScaleX() * fLJ2);
                    imageView.setScaleY(lottieAnimationView.getScaleY() * fLJ2);
                    this.e = imageView;
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(lottieAnimationView.getWidth(), lottieAnimationView.getHeight());
                    Rect rect2 = this.f;
                    if (rect2 != null) {
                        layoutParams.setMarginStart(rect2.left);
                        layoutParams.topMargin = rect2.top;
                        LIZIZ(layoutParams);
                    }
                }
                this.a.LIZLLL().invoke(null, 4, null);
            }
        }
    }

    public final void LJIIIZ(C1396690mLA folderInfoWrapper, Context context, SmartImageView smartImageView, float f) {
        List<String> urlList;
        FavoritesFolderInfo.UrlStruct coverStruct;
        Intrinsics.checkNotNullParameter(folderInfoWrapper, "folderInfoWrapper");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(smartImageView, "smartImageView");
        FavoritesFolderInfo favoritesFolderInfo = folderInfoWrapper.LIZ;
        if (favoritesFolderInfo != null && (coverStruct = favoritesFolderInfo.getCoverStruct()) != null) {
            urlList = coverStruct.getUrlList();
        } else {
            urlList = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urlList));
        lightenImageRequestBuilderLoad.callerId("QuickPopupWindow");
        lightenImageRequestBuilderLoad.with(context);
        lightenImageRequestBuilderLoad.into(smartImageView);
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.cornersRadius(PandaViewUtils.LJIIL(f));
        float fLJIIL = PandaViewUtils.LJIIL(0.5f);
        builder.LIZJ = 352321535;
        builder.LIZIZ = fLJIIL;
        lightenImageRequestBuilderLoad.circle(builder.build());
        Drawable drawableLJII = LJII();
        if (drawableLJII != null) {
            lightenImageRequestBuilderLoad.LJIIZILJ = drawableLJII;
        }
        lightenImageRequestBuilderLoad.display();
    }

    public static Drawable LJFF(float f, float f2, int i2, int i3, Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        Context context = C19308710Ze.LIZ;
        DrawableCompat.wrap(drawable);
        Drawable drawableMutate = drawable.mutate();
        DrawableCompat.setTint(drawableMutate, i3);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{PandaViewUtils.LJIIJJI(f2, i2), drawableMutate});
        int iLJIIL = PandaViewUtils.LJIIL(f);
        layerDrawable.setLayerInset(1, iLJIIL, iLJIIL, iLJIIL, iLJIIL);
        return layerDrawable;
    }
}
