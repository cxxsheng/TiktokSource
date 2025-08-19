package com.ss.android.ugc.gamora.editor.image;

import X.AbstractC2201941Azt;
import X.C019R;
import X.C0R1K;
import X.C0S6L;
import X.C0SCU;
import X.C0SCZ;
import X.C0SD1;
import X.C0SD9;
import X.C0SDR;
import X.C0SFO;
import X.C0SXE;
import X.C0SZ4;
import X.C0SZF;
import X.C1379300lt7;
import X.C1AR2;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2312821FYf;
import X.C23659098s;
import X.C620802Nn;
import X.C693630R2o;
import X.C721660SCj;
import X.C721670SCk;
import X.C721710SCo;
import X.C721750SCs;
import X.C726830SWg;
import X.C728300San;
import X.C728310Sao;
import X.C728340Sar;
import X.C728730SbU;
import X.C733290Siq;
import X.C733480Sj9;
import X.C734120SkB;
import X.C734560Skt;
import X.C736370Sno;
import X.C737920SqJ;
import X.C739490Ssq;
import X.C739500Ssr;
import X.C742760Sy7;
import X.C742870SyI;
import X.C743890Szw;
import X.InterfaceC1777640wFb;
import X.InterfaceC1777650wFc;
import X.InterfaceC1777660wFd;
import X.InterfaceC1777670wFe;
import X.InterfaceC680210QfQ;
import X.InterfaceC713140RrR;
import X.InterfaceC716300RwX;
import X.InterfaceC718980S2b;
import X.InterfaceC719780S5d;
import X.InterfaceC719890S5o;
import X.InterfaceC720500S7x;
import X.InterfaceC726790SWc;
import X.InterfaceC727360SYh;
import X.InterfaceC728350Sas;
import X.InterfaceC733950Sju;
import X.InterfaceC734140SkD;
import X.InterfaceC734820SlJ;
import X.InterfaceC737380SpR;
import X.InterfaceC742730Sy4;
import Y.AComparatorS70S0000000_17;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adjust.ImageAdjustState;
import com.ss.android.ugc.aweme.adjust.ImageAdjustViewModel;
import com.ss.android.ugc.aweme.editSticker.interceptor.AdsorptionInterceptor;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.graphics.ScaleRectF;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageStickerItemModel;
import com.ss.android.ugc.aweme.images.performance.ImagesProcessMonitor;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.image.ImageEditItemScene;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import com.ss.android.vesdk.bean.VEInfoStickerParams;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;

/* loaded from: classes10.dex */
public class ImageEditItemScene extends AbstractC2201941Azt implements InterfaceC742730Sy4, InterfaceC1777640wFb, InterfaceC1777660wFd, InterfaceC1777670wFe, InterfaceC680210QfQ, BaseJediView {
    public static final /* synthetic */ int W = 0;
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public StickerContainer F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f13830J;
    public final Lazy K;
    public final Lazy L;
    public final Lazy M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f13831O;
    public final Lazy P;
    public final Lazy Q;
    public C0SD9 R;
    public long S;
    public int T;
    public float U;
    public float V;
    public final VideoPublishEditModel a;
    public final InterfaceC720500S7x b;
    public final InterfaceC726790SWc c;
    public final C0SCU d;
    public SurfaceView e;
    public View f;
    public View g;
    public ViewGroup h;
    public ImageEditBean i;
    public boolean j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f13832m;
    public int n;
    public boolean o;
    public boolean p;
    public int q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public RectF f13833t;
    public FilterBean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    @Override // X.InterfaceC1777640wFb
    public void LLIIIL() {
    }

    @Override // X.InterfaceC1777640wFb
    public void onSurfaceCreated(SurfaceHolder surfaceHolder) {
    }

    @Override // X.InterfaceC742730Sy4
    public final int LJJJJLI() {
        return this.n;
    }

    @Override // X.InterfaceC1777660wFd
    public void LJFF() {
        LLLJL(true);
    }

    @Override // X.InterfaceC1777670wFe
    public final void LJLJLLL() {
        LLLJL(true);
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        ObjectContainer objectContainerLJIIIIZZ = AlsDSLKt.LJIIIIZZ(this);
        Intrinsics.checkNotNull(objectContainerLJIIIIZZ);
        return objectContainerLJIIIIZZ;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    @Override // X.InterfaceC742730Sy4
    public final View pf() {
        return getView();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ScaleType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ScaleType[] $VALUES;
        public static final ScaleType CENTER_CROP;
        public static final ScaleType FIT_CENTER;
        public static final ScaleType FIT_WIDTH;
        public static final ScaleType PHOTO_TEXT;

        public static EnumEntries<ScaleType> getEntries() {
            return $ENTRIES;
        }

        public static ScaleType[] values() {
            return (ScaleType[]) $VALUES.clone();
        }

        static {
            ScaleType scaleType = new ScaleType("FIT_CENTER", 0);
            FIT_CENTER = scaleType;
            ScaleType scaleType2 = new ScaleType("CENTER_CROP", 1);
            CENTER_CROP = scaleType2;
            ScaleType scaleType3 = new ScaleType("PHOTO_TEXT", 2);
            PHOTO_TEXT = scaleType3;
            ScaleType scaleType4 = new ScaleType("FIT_WIDTH", 3);
            FIT_WIDTH = scaleType4;
            ScaleType[] scaleTypeArr = {scaleType, scaleType2, scaleType3, scaleType4};
            $VALUES = scaleTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(scaleTypeArr);
        }

        public static ScaleType valueOf(String str) {
            return (ScaleType) Enum.valueOf(ScaleType.class, str);
        }

        public ScaleType(String str, int i) {
        }
    }

    @Override // X.InterfaceC742730Sy4
    public final boolean LJJJJLL() {
        return LLLFF().LJII();
    }

    public final View LLJLLL() {
        View view = this.g;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bottomHiddenView");
        return null;
    }

    public final ImageAdjustViewModel LLJZIJLIL() {
        return (ImageAdjustViewModel) this.Q.getValue();
    }

    public final C0SZ4 LLL() {
        return (C0SZ4) this.H.getValue();
    }

    public final InterfaceC733950Sju LLLFF() {
        return (InterfaceC733950Sju) this.G.getValue();
    }

    public final StickerContainer LLLII() {
        StickerContainer stickerContainer = this.F;
        if (stickerContainer != null) {
            return stickerContainer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("newStickerContainer");
        return null;
    }

    public final ViewGroup LLLIIIIL() {
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }

    public final InterfaceC719780S5d LLLIIL() {
        return (InterfaceC719780S5d) this.L.getValue();
    }

    public final View LLLIILIL() {
        View view = this.f;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("topHiddenView");
        return null;
    }

    public C0SD9 LLLLIILL() {
        return C0SD1.LIZJ((String) this.f13831O.getValue());
    }

    public C721660SCj LLLLIILLL() {
        C0SD9 c0sd9 = this.R;
        if (c0sd9 != null) {
            return c0sd9.LJJJJJL(false, false);
        }
        return null;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public List<InterfaceC734820SlJ> LLJJJ() {
        final Context contextRequireSceneContext = requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
        final ImageEditItemScene$addOtherStickerInterceptors$1 imageEditItemScene$addOtherStickerInterceptors$1 = new ImageEditItemScene$addOtherStickerInterceptors$1(this);
        final ImageEditItemScene$addOtherStickerInterceptors$2 imageEditItemScene$addOtherStickerInterceptors$2 = new ImageEditItemScene$addOtherStickerInterceptors$2(this);
        return CollectionsKt__CollectionsJVMKt.listOf(new AdsorptionInterceptor(contextRequireSceneContext, imageEditItemScene$addOtherStickerInterceptors$1, imageEditItemScene$addOtherStickerInterceptors$2) { // from class: X.0SZ9
            public final Function0<ScaleRectF> u;
            public final Function0<C721670SCk> v;

            @Override // com.ss.android.ugc.aweme.editSticker.interceptor.AdsorptionInterceptor, X.InterfaceC734820SlJ
            public final void LJIIIIZZ(BaseSticker item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // com.ss.android.ugc.aweme.editSticker.interceptor.AdsorptionInterceptor, X.InterfaceC734820SlJ
            public final void LJIIZILJ(BaseSticker item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextRequireSceneContext, null, imageEditItemScene$addOtherStickerInterceptors$1);
                Intrinsics.checkNotNullParameter(contextRequireSceneContext, "context");
                Intrinsics.checkNotNullParameter(imageEditItemScene$addOtherStickerInterceptors$1, "imageRectFGetter");
                Intrinsics.checkNotNullParameter(imageEditItemScene$addOtherStickerInterceptors$2, "surfaceSizeGetter");
                this.u = imageEditItemScene$addOtherStickerInterceptors$1;
                this.v = imageEditItemScene$addOtherStickerInterceptors$2;
            }

            @Override // com.ss.android.ugc.aweme.editSticker.interceptor.AdsorptionInterceptor, X.InterfaceC734820SlJ
            public final boolean LIZJ(BaseSticker item, float f, float f2, float f3, float f4) {
                Intrinsics.checkNotNullParameter(item, "item");
                ScaleRectF scaleRectFInvoke = this.u.invoke();
                C721670SCk c721670SCkInvoke = this.v.invoke();
                float fWidth = scaleRectFInvoke.width();
                float f5 = c721670SCkInvoke.LIZ;
                if (fWidth > f5) {
                    if (((RectF) scaleRectFInvoke).left < 0.0f) {
                        ((RectF) scaleRectFInvoke).left = 0.0f;
                    }
                    if (((RectF) scaleRectFInvoke).right > f5) {
                        ((RectF) scaleRectFInvoke).right = f5 + 0.0f;
                    }
                }
                float fHeight = scaleRectFInvoke.height();
                float f6 = c721670SCkInvoke.LIZIZ;
                if (fHeight > f6) {
                    if (((RectF) scaleRectFInvoke).top < 0.0f) {
                        ((RectF) scaleRectFInvoke).top = 0.0f;
                    }
                    if (((RectF) scaleRectFInvoke).bottom > f6) {
                        ((RectF) scaleRectFInvoke).bottom = f6 + 0.0f;
                    }
                }
                RectF rectFLJJJJIZL = item.LJJJJIZL();
                if (!scaleRectFInvoke.contains(rectFLJJJJIZL.centerX(), rectFLJJJJIZL.centerY())) {
                    C1370670lfC tag = C1370670lfC.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[StickerMoveInterceptor:isOutSafeArea] contains: ");
                    sb.append(scaleRectFInvoke.contains(rectFLJJJJIZL.centerX(), rectFLJJJJIZL.centerY()));
                    sb.append(", centerX: ");
                    sb.append(rectFLJJJJIZL.centerX());
                    sb.append(", centerY: ");
                    sb.append(rectFLJJJJIZL.centerY());
                    sb.append(", minRect: ");
                    sb.append(rectFLJJJJIZL);
                    sb.append(", safeAreaRect: ");
                    sb.append(scaleRectFInvoke);
                    sb.append(", srcScale: ");
                    sb.append(item.LJJJJZI());
                    sb.append(", srcRotation: ");
                    sb.append(item.LJJJJLI());
                    StringBuilderCache.release(sb);
                    int i = C1G59.LIZ;
                    Intrinsics.checkNotNullParameter(tag, "tag");
                } else {
                    scaleRectFInvoke.inset(C901003Xh.LIZ(5.0f), C901003Xh.LIZ(5.0f));
                    RectF rectF = new RectF(item.LJJJJIZL());
                    rectF.offset(f, f2);
                    RectF rectFLJJJJIZL2 = item.LJJJJIZL();
                    boolean zContains = scaleRectFInvoke.contains(rectF.centerX(), rectF.centerY());
                    C1370670lfC tag2 = C1370670lfC.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[StickerMoveInterceptor:isMoveInSafeArea] result: ");
                    sb2.append(zContains);
                    sb2.append(", deltaX: ");
                    sb2.append(f);
                    sb2.append(", deltaY: ");
                    sb2.append(f2);
                    sb2.append(", destRect: ");
                    sb2.append(rectF);
                    sb2.append(", safeAreaRect: ");
                    sb2.append(scaleRectFInvoke);
                    sb2.append(", srcScale: ");
                    sb2.append(item.LJJJJZI());
                    sb2.append(", srcRotation: ");
                    sb2.append(item.LJJJJLI());
                    sb2.append(", srcRect: ");
                    sb2.append(rectFLJJJJIZL2);
                    sb2.append(", ");
                    StringBuilderCache.release(sb2);
                    int i2 = C1G59.LIZ;
                    Intrinsics.checkNotNullParameter(tag2, "tag");
                    if (!zContains) {
                        return true;
                    }
                }
                super.LIZJ(item, f, f2, f3, f4);
                return true;
            }
        });
    }

    public final void LLJLLIL() {
        ((InterfaceC727360SYh) this.I.getValue()).cw0(null, new C737920SqJ(SystemClock.elapsedRealtime(), C734560Skt.LIZIZ), null);
    }

    public final boolean LLLILZ() {
        return !((ArrayList) C734120SkB.LIZIZ(LLLFF().LJLLI())).isEmpty();
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        C0SD9 c0sd9;
        super.onResume();
        if (this.y && (c0sd9 = this.R) != null) {
            c0sd9.LJJIJIIJI(null, false);
        }
        this.y = true;
    }

    @Override // X.InterfaceC742730Sy4
    public final ScaleRectF B6() {
        C721660SCj c721660SCjLLLLIL = LLLLIL();
        if (c721660SCjLLLLIL != null) {
            C721750SCs c721750SCs = c721660SCjLLLLIL.LIZ;
            float f = c721750SCs.LIZ;
            float f2 = c721750SCs.LIZIZ;
            C721750SCs c721750SCs2 = c721660SCjLLLLIL.LIZJ;
            return new ScaleRectF(f, f2, c721750SCs2.LIZ, c721750SCs2.LIZIZ, c721660SCjLLLLIL.LJIIIIZZ);
        }
        return new ScaleRectF(0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
    }

    public final void LLJJL() {
        LLL().LJJJJZ();
        ((InterfaceC734140SkD) this.K.getValue()).LJJJJZ();
        InterfaceC719780S5d interfaceC719780S5dLLLIIL = LLLIIL();
        if (interfaceC719780S5dLLLIIL != null) {
            interfaceC719780S5dLLLIIL.ZE0(this.n);
        }
        this.a.getImageAlbumData().getImageAlbumItems().get(this.n).getStickerInfo().getStickers().clear();
    }

    public void LLLILZLLLI() {
        ((View) this.A.getValue()).setVisibility(8);
        ((View) this.B.getValue()).setVisibility(8);
        LJJJJLL();
        this.c.LIZ((C2312821FYf) this.N.getValue());
        this.x = false;
        LLLLLLLLLL();
    }

    public void LLLIZZ() {
        ((View) this.A.getValue()).setVisibility(0);
        if (!this.x) {
            this.x = true;
            this.c.LJ((C2312821FYf) this.N.getValue());
        }
    }

    public final void LLLLLLZ() {
        float f = (this.f13832m - this.k) * 0.5f;
        if (f < 0.0f) {
            f = 0.0f;
        }
        ViewGroup.LayoutParams layoutParams = LLLIILIL().getLayoutParams();
        int i = (int) f;
        layoutParams.height = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LLLIILIL(), layoutParams);
        ViewGroup.LayoutParams layoutParams2 = LLJLLL().getLayoutParams();
        layoutParams2.height = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LLJLLL(), layoutParams2);
    }

    public final C721670SCk mv0() {
        C721670SCk c721670SCk = new C721670SCk(this.l, this.f13832m, LLLIILIL().getHeight(), LLJLLL().getHeight(), 12);
        C721660SCj c721660SCjLLLLIL = LLLLIL();
        if (c721660SCjLLLLIL != null) {
            c721670SCk.LIZLLL = (int) c721660SCjLLLLIL.LJII;
            c721670SCk.LIZJ = (int) c721660SCjLLLLIL.LJI;
        }
        return c721670SCk;
    }

    public final boolean oa1() {
        List<TextStickerV2> listBu0 = ((InterfaceC734140SkD) this.K.getValue()).Bu0(null);
        if (!(listBu0 instanceof Collection) || !listBu0.isEmpty()) {
            Iterator<T> it = listBu0.iterator();
            while (it.hasNext()) {
                if (((BaseSticker) it.next()).F) {
                    return true;
                }
            }
        }
        if (LLLFF().Qe()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public void onDestroyView() {
        super.onDestroyView();
        LLLJIL(this.R);
        this.c.LIZ((C2312821FYf) this.N.getValue());
        SurfaceView surfaceView = this.e;
        SurfaceView surfaceView2 = null;
        if (surfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
            surfaceView = null;
        }
        ViewParent parent = surfaceView.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) parent;
        SurfaceView surfaceView3 = this.e;
        if (surfaceView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
        } else {
            surfaceView2 = surfaceView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, surfaceView2);
        LLLFF().destroy();
    }

    public void LLLL() {
        LLLLLLZ();
        if (this.F != null) {
            C620802Nn.LIZ(new ALambdaS848S0100000_17(this, 917));
        }
        if (this.p) {
            LLJZIJLIL().hide();
            LLLFF().LJJIJ(new ALambdaS848S0100000_17(this, 912));
            InterfaceC719780S5d interfaceC719780S5dLLLIIL = LLLIIL();
            if (interfaceC719780S5dLLLIIL != null) {
                interfaceC719780S5dLLLIIL.bV(this);
            }
            InterfaceC719780S5d interfaceC719780S5dLLLIIL2 = LLLIIL();
            if (interfaceC719780S5dLLLIIL2 != null) {
                interfaceC719780S5dLLLIIL2.I90(B6(), true);
            }
            InterfaceC719780S5d interfaceC719780S5dLLLIIL3 = LLLIIL();
            if (interfaceC719780S5dLLLIIL3 != null) {
                interfaceC719780S5dLLLIIL3.LJJIJLIJ();
            }
        }
        this.p = false;
    }

    public final void LLLLLLLLL() {
        List<View> listXs;
        C742870SyI c742870SyI;
        InteractStickerStruct interactStickerStruct;
        InterfaceC719780S5d interfaceC719780S5dLLLIIL = LLLIIL();
        if (interfaceC719780S5dLLLIIL != null && (listXs = interfaceC719780S5dLLLIIL.Xs()) != null) {
            for (View view : listXs) {
                if ((view instanceof C742760Sy7) && (c742870SyI = (C742870SyI) view) != null && (interactStickerStruct = c742870SyI.getInteractStickerStruct()) != null) {
                    Integer num = interactStickerStruct.imageIndex;
                    int i = this.n;
                    if (num != null && num.intValue() == i) {
                        C620802Nn.LIZ(new ALambdaS542S0200000_17(this, view, 108));
                    }
                }
            }
        }
    }

    public void LLLLLLLLLL() {
        if (this.s && this.n < this.a.getImageAlbumData().getImageAlbumItems().size()) {
            ArrayList<ImageStickerItemModel> stickers = this.a.getImageAlbumData().getImageAlbumItems().get(this.n).getStickerInfo().getStickers();
            stickers.clear();
            stickers.addAll(C734120SkB.LIZIZ(LLLFF().LJLLI()));
        }
    }

    private final C721660SCj LLLLIL() {
        C721660SCj c721660SCjLLLLIILLL = LLLLIILLL();
        if (c721660SCjLLLLIILLL != null) {
            float f = c721660SCjLLLLIILLL.LJIIIIZZ;
            int i = (int) ((f / 90) % 4);
            if (i < 0) {
                i += 4;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        C721750SCs c721750SCs = c721660SCjLLLLIILLL.LIZ;
                        float f2 = c721660SCjLLLLIILLL.LJII;
                        C721750SCs c721750SCs2 = c721660SCjLLLLIILLL.LJFF;
                        float f3 = c721750SCs2.LIZ;
                        c721660SCjLLLLIILLL.LIZ = c721660SCjLLLLIILLL.LIZIZ;
                        c721660SCjLLLLIILLL.LIZIZ = c721660SCjLLLLIILLL.LIZJ;
                        c721660SCjLLLLIILLL.LIZJ = c721660SCjLLLLIILLL.LIZLLL;
                        c721660SCjLLLLIILLL.LIZLLL = c721750SCs;
                        c721660SCjLLLLIILLL.LJII = c721660SCjLLLLIILLL.LJI;
                        c721660SCjLLLLIILLL.LJI = f2;
                        c721750SCs2.LIZ = c721750SCs2.LIZIZ;
                        c721750SCs2.LIZIZ = f3;
                    }
                } else {
                    C721750SCs c721750SCs3 = c721660SCjLLLLIILLL.LIZ;
                    C721750SCs c721750SCs4 = c721660SCjLLLLIILLL.LIZIZ;
                    c721660SCjLLLLIILLL.LIZ = c721660SCjLLLLIILLL.LIZJ;
                    c721660SCjLLLLIILLL.LIZJ = c721750SCs3;
                    c721660SCjLLLLIILLL.LIZIZ = c721660SCjLLLLIILLL.LIZLLL;
                    c721660SCjLLLLIILLL.LIZLLL = c721750SCs4;
                }
            } else {
                C721750SCs c721750SCs5 = c721660SCjLLLLIILLL.LIZ;
                float f4 = c721660SCjLLLLIILLL.LJII;
                C721750SCs c721750SCs6 = c721660SCjLLLLIILLL.LJFF;
                float f5 = c721750SCs6.LIZ;
                c721660SCjLLLLIILLL.LIZ = c721660SCjLLLLIILLL.LIZLLL;
                c721660SCjLLLLIILLL.LIZLLL = c721660SCjLLLLIILLL.LIZJ;
                c721660SCjLLLLIILLL.LIZJ = c721660SCjLLLLIILLL.LIZIZ;
                c721660SCjLLLLIILLL.LIZIZ = c721750SCs5;
                c721660SCjLLLLIILLL.LJII = c721660SCjLLLLIILLL.LJI;
                c721660SCjLLLLIILLL.LJI = f4;
                c721750SCs6.LIZ = c721750SCs6.LIZIZ;
                c721750SCs6.LIZIZ = f5;
            }
            C721750SCs c721750SCs7 = c721660SCjLLLLIILLL.LIZ;
            int i2 = this.f13832m;
            c721750SCs7.LIZIZ = i2 - c721750SCs7.LIZIZ;
            C721750SCs c721750SCs8 = c721660SCjLLLLIILLL.LIZIZ;
            c721750SCs8.LIZIZ = i2 - c721750SCs8.LIZIZ;
            C721750SCs c721750SCs9 = c721660SCjLLLLIILLL.LIZLLL;
            c721750SCs9.LIZIZ = i2 - c721750SCs9.LIZIZ;
            C721750SCs c721750SCs10 = c721660SCjLLLLIILLL.LIZJ;
            c721750SCs10.LIZIZ = i2 - c721750SCs10.LIZIZ;
            C721750SCs c721750SCs11 = c721660SCjLLLLIILLL.LJ;
            c721750SCs11.LIZIZ = i2 - c721750SCs11.LIZIZ;
            c721660SCjLLLLIILLL.LJIIIIZZ = -f;
            return c721660SCjLLLLIILLL;
        }
        return null;
    }

    public final void LLJLIL(boolean z) {
        C0SD9 c0sd9;
        if (this.j) {
            C0SD9 c0sd92 = this.R;
            if (c0sd92 != null) {
                c0sd92.LJJL(false);
            }
            if (z && (c0sd9 = this.R) != null) {
                c0sd9.LJJJI(null, false);
            }
        }
    }

    public void LLLJIL(C0SD9 c0sd9) {
        if (c0sd9 != null) {
            c0sd9.releaseSurface();
            if (!this.r) {
                c0sd9.LJJJJL();
            }
            C0SD1.LIZIZ(c0sd9, (String) this.f13831O.getValue());
        }
    }

    public final void LLLLLILLIL(C0SFO infoStickerModel) {
        Intrinsics.checkNotNullParameter(infoStickerModel, "infoStickerModel");
        C0SD9 c0sd9 = this.R;
        if (c0sd9 != null) {
            LLLLLJLJLL(infoStickerModel, c0sd9.LJJIII(infoStickerModel.LIZIZ.getPath(), infoStickerModel.LIZIZ.getExtras(), null), true);
        }
    }

    public final void e9(boolean z) {
        C0SD9 c0sd9;
        String filterFolder;
        C0SD9 c0sd92;
        FilterBean filterBean = this.u;
        if (filterBean != null && (filterFolder = filterBean.getFilterFolder()) != null && (c0sd92 = this.R) != null) {
            c0sd92.LJJIJIL(filterFolder);
        }
        this.u = null;
        if (z && (c0sd9 = this.R) != null) {
            c0sd9.LJJIJIIJI(null, false);
        }
    }

    public void LLLILZJ(SurfaceView surfaceView) {
        boolean zLJJJJI;
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        C0SD9 c0sd9LLLLIILL = LLLLIILL();
        this.R = c0sd9LLLLIILL;
        if (c0sd9LLLLIILL != null) {
            zLJJJJI = c0sd9LLLLIILL.LJJJJI();
        } else {
            zLJJJJI = false;
        }
        this.z = zLJJJJI;
        C0SD9 c0sd9 = this.R;
        if (c0sd9 != null) {
            c0sd9.LJI(surfaceView, this, 0, 0, null);
            this.r = c0sd9.LJJJJZI();
        }
    }

    public final void LLLLLIL(boolean z) {
        FilterBean filterBeanLJIILIIL = VideoPublishEditModelExtKt.LJIILIIL(this.a, C2268221DjV.LIZ().LJJZZI().LJI(), this.n);
        if (filterBeanLJIILIIL != null) {
            Cu0(filterBeanLJIILIIL, z, C0S6L.LIZLLL(filterBeanLJIILIIL, (InterfaceC718980S2b) this.D.getValue(), (InterfaceC713140RrR) this.E.getValue()));
            this.b.IJ0(filterBeanLJIILIIL, true, false, true);
        }
    }

    public final void g8(boolean z) {
        C0SD9 c0sd9;
        if (this.j) {
            ImageEditBean imageEditBean = this.i;
            if (imageEditBean == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bean");
                imageEditBean = null;
            }
            boolean enableHDRNet = imageEditBean.getHdrInfo().getEnableHDRNet();
            C0SD9 c0sd92 = this.R;
            if (c0sd92 != null) {
                c0sd92.LJJL(enableHDRNet);
            }
            if (z && (c0sd9 = this.R) != null) {
                c0sd9.LJJJI(null, false);
            }
        }
    }

    @Override // X.AbstractC2201941Azt
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (this.v && z) {
            LLLIZZ();
            InterfaceC719780S5d interfaceC719780S5dLLLIIL = LLLIIL();
            if (interfaceC719780S5dLLLIIL != null) {
                interfaceC719780S5dLLLIIL.bV(this);
            }
            ScaleRectF scaleRectFB6 = B6();
            if (scaleRectFB6.width() > 0.0f) {
                InterfaceC719780S5d interfaceC719780S5dLLLIIL2 = LLLIIL();
                if (interfaceC719780S5dLLLIIL2 != null) {
                    interfaceC719780S5dLLLIIL2.I90(scaleRectFB6, false);
                }
                InterfaceC719780S5d interfaceC719780S5dLLLIIL3 = LLLIIL();
                if (interfaceC719780S5dLLLIIL3 != null) {
                    interfaceC719780S5dLLLIIL3.LJJIJLIJ();
                }
            }
        }
    }

    public final void LLJJIJIIJIL(ImageEditBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        int i = C721710SCo.LIZJ;
        this.i = bean;
        this.S = System.currentTimeMillis();
        ImageEditBean imageEditBean = this.i;
        ImageEditBean imageEditBean2 = null;
        if (imageEditBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bean");
            imageEditBean = null;
        }
        String editPath = imageEditBean.getEditPath();
        int iLJ = FileMetaInfoQueryManager.LJ(10, editPath);
        this.q = iLJ;
        if (this.r) {
            this.r = false;
            this.T = 0;
            C0SD9 c0sd9 = this.R;
            if (c0sd9 != null) {
                c0sd9.LJIIIZ(editPath, iLJ, this);
                return;
            }
            return;
        }
        this.T = 2;
        C0SD9 c0sd92 = this.R;
        if (c0sd92 == null) {
            return;
        }
        ImageEditBean imageEditBean3 = this.i;
        if (imageEditBean3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bean");
        } else {
            imageEditBean2 = imageEditBean3;
        }
        c0sd92.LJJJLL(imageEditBean2.getEditPath(), this.q, this);
    }

    public void LLLJL(boolean z) {
        boolean z2;
        int i = C721710SCo.LIZJ;
        if (getActivity() != null && this.R != null) {
            if (this.o && !this.p) {
                return;
            }
            this.o = true;
            C0SCU c0scu = this.d;
            ImageEditBean imageEditBean = this.i;
            RectF rectF = null;
            if (imageEditBean == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bean");
                imageEditBean = null;
            }
            c0scu.LIZLLL(imageEditBean);
            if (getSceneContext() != null) {
                if (z) {
                    LLLLLIL(false);
                    C0SDR c0sdr = C0SDR.LIZ;
                    String[] strArrLIZIZ = C0SDR.LIZIZ();
                    if (strArrLIZIZ.length == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z3 = true ^ z2;
                    this.j = z3;
                    if (z3) {
                        C0SD9 c0sd9 = this.R;
                        if (c0sd9 != null) {
                            c0sd9.LJJJJ(strArrLIZIZ, new int[0]);
                        }
                        ImageEditBean imageEditBean2 = this.i;
                        if (imageEditBean2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bean");
                            imageEditBean2 = null;
                        }
                        if (imageEditBean2.getHdrInfo().getEnableHDRNet()) {
                            g8(false);
                        }
                    }
                }
                if (this.l != 0 && this.f13832m != 0) {
                    float f = 0;
                    this.f13833t = new RectF(f, f, this.l, this.f13832m);
                }
                ScaleType scaleType = ScaleType.FIT_WIDTH;
                RectF rectF2 = this.f13833t;
                if (rectF2 != null) {
                    rectF = rectF2;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("surfaceVisibleRect");
                }
                LLLLLLZZ(scaleType, rectF);
                C0SD9 c0sd92 = this.R;
                if (c0sd92 != null) {
                    c0sd92.LJJIZ();
                }
                C620802Nn.LIZ(new ImageEditItemScene$onLayerReady$2$1(this));
                long jCurrentTimeMillis = System.currentTimeMillis() - this.S;
                int i2 = this.T;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.U);
                sb.append('*');
                sb.append(this.V);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.l);
                sb2.append(" * ");
                sb2.append(this.k);
                ImagesProcessMonitor.LIZJ("images_edit_process_ve_rendering", jCurrentTimeMillis, i2, strRelease, StringBuilderCache.release(sb2), 8);
                this.T = -1;
            }
        }
    }

    public final boolean LLLLJ(C0SFO infoStickerModel) throws NumberFormatException {
        float f;
        float f2;
        Pair pair;
        String str;
        String str2;
        int iIntValue;
        Intrinsics.checkNotNullParameter(infoStickerModel, "infoStickerModel");
        String[] extras = infoStickerModel.LIZIZ.getExtras();
        if (extras != null && extras.length == 0) {
            infoStickerModel.LIZIZ.setExtras(new String[]{String.valueOf(infoStickerModel.LIZ.LJ), String.valueOf(infoStickerModel.LIZ.LJFF)});
            pair = TuplesKt.to(Float.valueOf(infoStickerModel.LIZ.LJ), Float.valueOf(infoStickerModel.LIZ.LJFF));
        } else {
            String[] extras2 = infoStickerModel.LIZIZ.getExtras();
            if (extras2 != null && (str2 = (String) ArraysKt___ArraysKt.getOrNull(extras2, 0)) != null) {
                f = Float.parseFloat(str2);
            } else {
                f = infoStickerModel.LIZ.LJ;
            }
            Float fValueOf = Float.valueOf(f);
            String[] extras3 = infoStickerModel.LIZIZ.getExtras();
            if (extras3 != null && (str = (String) ArraysKt___ArraysKt.getOrNull(extras3, 1)) != null) {
                f2 = Float.parseFloat(str);
            } else {
                f2 = infoStickerModel.LIZ.LJFF;
            }
            pair = TuplesKt.to(fValueOf, Float.valueOf(f2));
        }
        float fFloatValue = ((Number) pair.getFirst()).floatValue();
        float fFloatValue2 = ((Number) pair.getSecond()).floatValue();
        C0SD9 c0sd9 = this.R;
        if (c0sd9 == null) {
            return false;
        }
        String path = infoStickerModel.LIZIZ.getPath();
        C733290Siq c733290Siq = infoStickerModel.LIZ;
        Integer numAddImageSticker = c0sd9.addImageSticker(path, c733290Siq.LIZ, c733290Siq.LIZIZ, fFloatValue, fFloatValue2);
        if (numAddImageSticker == null || (iIntValue = numAddImageSticker.intValue()) < 0) {
            return false;
        }
        LLLLLJLJLL(infoStickerModel, iIntValue, true);
        return true;
    }

    public void LLLLLL(boolean z) {
        C0SD9 c0sd9;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (getActivity() != null) {
            LLLLLLLLL();
        }
        if (this.n < this.a.getImageAlbumData().getImageAlbumItems().size()) {
            for (ImageStickerItemModel imageStickerItemModel : CollectionsKt___CollectionsKt.sortedWith(this.a.getImageAlbumData().getImageAlbumItems().get(this.n).getStickerInfo().getStickers(), new AComparatorS70S0000000_17(29))) {
                if (imageStickerItemModel.getType() == 2) {
                    arrayList.add(C734120SkB.LJI(imageStickerItemModel));
                } else if (imageStickerItemModel.getType() == 0) {
                    C0SFO c0sfoLIZLLL = C734120SkB.LIZLLL(LLLLLZ(imageStickerItemModel), new C0SCZ());
                    LLLLLILLIL(c0sfoLIZLLL);
                    arrayList2.add(c0sfoLIZLLL);
                } else if (imageStickerItemModel.getType() == 11) {
                    C0SFO c0sfoLIZLLL2 = C734120SkB.LIZLLL(LLLLLZ(imageStickerItemModel), new C0SCZ());
                    if (LLLLJ(c0sfoLIZLLL2)) {
                        arrayList2.add(c0sfoLIZLLL2);
                    }
                }
            }
        }
        if (z && (c0sd9 = this.R) != null) {
            c0sd9.LJJJI(new InterfaceC1777650wFc() { // from class: X.0SCu
                @Override // X.InterfaceC1777650wFc
                public final void LIZ() {
                }
            }, false);
        }
        C620802Nn.LIZ(new ALambdaS291S0300000_17(this, (ImageEditItemScene) arrayList, (ArrayList<TextStickerModel>) arrayList2, (ArrayList<C0SFO>) 24));
    }

    public final ImageStickerItemModel LLLLLZ(ImageStickerItemModel oldModel) {
        Intrinsics.checkNotNullParameter(oldModel, "oldModel");
        if (Math.abs(oldModel.getOffsetX()) >= 1.0f && Math.abs(oldModel.getOffsetY()) >= 1.0f) {
            float f = 2;
            Pair[] pairArr = {new Pair(Float.valueOf(oldModel.getOffsetX() - (oldModel.getWidth() / f)), Float.valueOf(oldModel.getOffsetY() - (oldModel.getHeight() / f))), new Pair(Float.valueOf(oldModel.getOffsetX() + (oldModel.getWidth() / f)), Float.valueOf(oldModel.getOffsetY() - (oldModel.getHeight() / f))), new Pair(Float.valueOf(oldModel.getOffsetX() - (oldModel.getWidth() / f)), Float.valueOf(oldModel.getOffsetY() + (oldModel.getHeight() / f))), new Pair(Float.valueOf(oldModel.getOffsetX() + (oldModel.getWidth() / f)), Float.valueOf(oldModel.getOffsetY() + (oldModel.getHeight() / f)))};
            int i = 0;
            do {
                Pair pair = pairArr[i];
                double dFloatValue = ((Number) pair.getFirst()).floatValue();
                if (0.0d <= dFloatValue && dFloatValue <= 1.0d) {
                    double dFloatValue2 = ((Number) pair.getSecond()).floatValue();
                    if (0.0d <= dFloatValue2 && dFloatValue2 <= 1.0d) {
                    }
                }
                i++;
            } while (i < 4);
            return C734120SkB.LJ(oldModel, (oldModel.getWidth() * 1.0f) / B6().width(), (oldModel.getHeight() * 1.0f) / B6().height(), ((oldModel.getOffsetX() - ((this.l - B6().width()) * 0.5f)) * 1.0f) / B6().width(), ((oldModel.getOffsetY() - ((this.f13832m - B6().height()) * 0.5f)) * 1.0f) / B6().height());
        }
        return oldModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (!this.v) {
            this.v = true;
            C2274291DtI.LIZIZ(this, false, new ALambdaS901S0100000_17(this, 800), 3);
            AlsDSLKt.LIZIZ(this, new ALambdaS900S0100000_16(this, 1191));
            Context contextRequireSceneContext = requireSceneContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
            C728340Sar c728340SarLIZ = C726830SWg.LIZ(contextRequireSceneContext);
            c728340SarLIZ.h = LLLFF();
            c728340SarLIZ.k = new InterfaceC728350Sas() { // from class: X.0SCl
                @Override // X.InterfaceC728350Sas
                public final void LIZIZ(BaseSticker sticker) {
                    Intrinsics.checkNotNullParameter(sticker, "sticker");
                }

                @Override // X.InterfaceC728350Sas
                public final void LIZJ(BaseSticker sticker) {
                    Intrinsics.checkNotNullParameter(sticker, "sticker");
                }

                @Override // X.InterfaceC728350Sas
                public final void LIZ(BaseSticker sticker) {
                    Intrinsics.checkNotNullParameter(sticker, "sticker");
                    if (sticker instanceof C733480Sj9) {
                        this.LIZ.LLL().Ly((C733480Sj9) sticker);
                    }
                    if (sticker instanceof TextStickerV2) {
                        VideoEditPageMobHelper.LLFF(this.LIZ.a);
                    }
                }
            };
            LLLIIIIL().addView((View) this.A.getValue());
            LLLII().addView((View) this.B.getValue());
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(c728340SarLIZ, new C743890Szw((C728730SbU) this.A.getValue(), null, null, null, 58), this.B.getValue(), new C728300San(LLLFF()), new C728310Sao(new ALambdaS848S0100000_17(this, 915), new ALambdaS848S0100000_17(this, 916)));
            arrayListArrayListOf.addAll(LLJJJ());
            LLLFF().LJJIJIIJIL(new C736370Sno(arrayListArrayListOf, new ALambdaS901S0100000_17(this, 801), new ALambdaS901S0100000_17(this, 802), LLLII(), C019R.LIZ(), null, 0 == true ? 1 : 0, new ALambdaS848S0100000_17(this, 914), 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, false, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 523744), null);
            if (this.F != null) {
                C620802Nn.LIZ(new ALambdaS848S0100000_17(this, 917));
            }
            if (this.z) {
                LLLIZZ();
            }
        }
        ISubscriber.DefaultImpls.selectSubscribe$default(this, LLJZIJLIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.image.ImageEditItemScene$registerObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ImageAdjustState) obj).getExportParams();
            }
        }, null, new ALambdaS954S0100000_17(this, 103), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, LLJZIJLIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.image.ImageEditItemScene$registerObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ImageAdjustState) obj).getClearAllStickersEvent();
            }
        }, null, new ALambdaS954S0100000_17(this, 104), 2, null);
        selectNonNullSubscribe(LLJZIJLIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.image.ImageEditItemScene$registerObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ImageAdjustState) obj).getDispatchContainerLayoutParamsEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 105));
    }

    @Override // com.bytedance.scene.Scene
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id.r4h);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        StickerContainer stickerContainer = (StickerContainer) viewRequireViewById;
        Intrinsics.checkNotNullParameter(stickerContainer, "<set-?>");
        this.F = stickerContainer;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // X.InterfaceC1777640wFb
    public void onSurfaceChanged(int i, int i2) {
        this.l = i;
        this.f13832m = i2;
        VideoPublishEditModel videoPublishEditModel = this.a;
        videoPublishEditModel.mVideoCanvasWidth = i;
        videoPublishEditModel.mVideoCanvasHeight = i2;
        if (!this.w) {
            if (this.z) {
                this.w = true;
                ImageEditBean imageEditBean = this.i;
                if (imageEditBean == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bean");
                    imageEditBean = null;
                }
                LLJJIJIIJIL(imageEditBean);
                LLLLLL(true);
                return;
            }
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0SCm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ImageEditItemScene imageEditItemScene = this.a;
                    imageEditItemScene.w = true;
                    ImageEditBean imageEditBean2 = imageEditItemScene.i;
                    if (imageEditBean2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bean");
                        imageEditBean2 = null;
                    }
                    imageEditItemScene.LLJJIJIIJIL(imageEditBean2);
                    this.a.LLLLLL(true);
                }
            });
        }
    }

    public final void LLLLLLZZ(ScaleType targetScaleType, RectF targetContainerRect) {
        float f;
        boolean z;
        float fWidth;
        float fWidth2;
        Intrinsics.checkNotNullParameter(targetScaleType, "targetScaleType");
        Intrinsics.checkNotNullParameter(targetContainerRect, "targetContainerRect");
        if (this.l != 0 && this.f13832m != 0) {
            ScaleRectF scaleRectFB6 = B6();
            this.U = scaleRectFB6.width();
            this.V = scaleRectFB6.height();
            boolean z2 = true;
            if (Math.abs(0.0f) == 90.0f) {
                Matrix matrix = new Matrix();
                matrix.setRotate(0.0f, scaleRectFB6.centerX(), scaleRectFB6.centerY());
                matrix.mapRect(scaleRectFB6);
            }
            float fWidth3 = scaleRectFB6.width() / scaleRectFB6.height();
            float fWidth4 = targetContainerRect.width() / targetContainerRect.height();
            if (targetScaleType != ScaleType.PHOTO_TEXT && targetScaleType != ScaleType.FIT_WIDTH) {
                if (targetScaleType == ScaleType.FIT_CENTER) {
                    z = true;
                } else {
                    z = false;
                }
                if (fWidth4 <= fWidth3) {
                    z2 = false;
                }
                if (z2 == z) {
                    fWidth = targetContainerRect.height();
                    fWidth2 = scaleRectFB6.height();
                } else {
                    fWidth = targetContainerRect.width();
                    fWidth2 = scaleRectFB6.width();
                }
                f = fWidth / fWidth2;
            } else {
                float fWidth5 = scaleRectFB6.width();
                float fHeight = scaleRectFB6.height();
                float fWidth6 = targetContainerRect.width();
                float fHeight2 = targetContainerRect.height();
                float f2 = fWidth5 / fHeight;
                float f3 = fWidth6 / fWidth5;
                if (fHeight2 > f3 * fHeight && f2 <= 0.5635f) {
                    f = fHeight2 / fHeight;
                } else {
                    f = f3;
                }
            }
            float fCenterX = scaleRectFB6.centerX();
            float fCenterY = scaleRectFB6.centerY();
            float fCenterX2 = targetContainerRect.centerX() - scaleRectFB6.centerX();
            float fCenterY2 = targetContainerRect.centerY() - scaleRectFB6.centerY();
            C0SD9 c0sd9 = this.R;
            if (c0sd9 != null) {
                c0sd9.LJII(fCenterX2, -fCenterY2);
            }
            float f4 = fCenterX2 + fCenterX;
            float f5 = fCenterY2 + fCenterY;
            C0SD9 c0sd92 = this.R;
            if (c0sd92 != null) {
                c0sd92.LJFF(-0.0f, f4, this.f13832m - f5);
            }
            C0SD9 c0sd93 = this.R;
            if (c0sd93 != null) {
                c0sd93.LJIJJLI(f, f, f4, this.f13832m - f5);
            }
            ImageEditBean imageEditBean = this.i;
            ImageEditBean imageEditBean2 = null;
            if (imageEditBean == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bean");
                imageEditBean = null;
            }
            imageEditBean.setWidth((int) B6().width());
            ImageEditBean imageEditBean3 = this.i;
            if (imageEditBean3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bean");
            } else {
                imageEditBean2 = imageEditBean3;
            }
            imageEditBean2.setHeight((int) B6().height());
            this.k = (int) (scaleRectFB6.height() * f);
            return;
        }
        throw new RuntimeException("surface's width/height can not be 0");
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    public final void LLLLLJLJLL(C0SFO c0sfo, int i, boolean z) {
        c0sfo.LIZIZ.setIndex(i);
        C0SD9 c0sd9 = this.R;
        if (c0sd9 != null) {
            C733290Siq c733290Siq = c0sfo.LIZ;
            c0sd9.LJIL(i, c733290Siq.LIZ, c733290Siq.LIZIZ);
            if (z) {
                c0sd9.LJJIIJ(i, c0sfo.LIZ.LJIIIIZZ);
            }
            c0sd9.LJ(i, -c0sfo.LIZ.LJII);
            c0sd9.LIZIZ(i, c0sfo.LIZIZ.getSubLayer());
        }
    }

    public final void Cu0(FilterBean filter, boolean z, float f) {
        boolean z2;
        FilterBean filterBean;
        C0SD9 c0sd9;
        Intrinsics.checkNotNullParameter(filter, "filter");
        FilterBean filterBean2 = this.u;
        if (filterBean2 != null && filterBean2.getId() == filter.getId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && (filterBean = this.u) != null && (c0sd9 = this.R) != null) {
            String filterFolder = filterBean.getFilterFolder();
            Intrinsics.checkNotNullExpressionValue(filterFolder, "getFilterFolder(...)");
            c0sd9.LJJIJIL(filterFolder);
        }
        this.u = filter;
        C0SD9 c0sd92 = this.R;
        if (c0sd92 != null) {
            String filterFolder2 = filter.getFilterFolder();
            Intrinsics.checkNotNullExpressionValue(filterFolder2, "getFilterFolder(...)");
            c0sd92.LJIJI(filterFolder2, f);
            if (z) {
                c0sd92.LJJJI(null, false);
            } else {
                c0sd92.LJJIZ();
            }
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1e67, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.h = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLLIIIIL(), R.id.lfk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (SurfaceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLLIIIIL(), R.id._0yk_res_0x7f0aaf56);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLLIIIIL(), R.id.b8n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        SurfaceView surfaceView = this.e;
        if (surfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
            surfaceView = null;
        }
        LLLILZJ(surfaceView);
        return LLLIIIIL();
    }

    public final void LLJJJIL(Effect sticker, String str, StickerMobParams stickerMobParams) {
        String[] strArr;
        int iLJJIII;
        C0SD9 c0sd9;
        float[] fArrLJIJJ;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (!LLLFF().LJIILL()) {
            C0SXE.LIZ(null, "addStickerImpl");
            return;
        }
        if (str != null) {
            strArr = new String[]{str};
        } else {
            strArr = null;
        }
        Boolean boolValueOf = Boolean.valueOf(!C739490Ssq.LIZIZ(sticker));
        final ImageEditItemScene$addStickerImpl$op$1 imageEditItemScene$addStickerImpl$op$1 = new ImageEditItemScene$addStickerImpl$op$1(this);
        C23659098s.LIZ(boolValueOf, new C0SZF<VEInfoStickerParams, C733480Sj9>(imageEditItemScene$addStickerImpl$op$1) { // from class: X.0SZC
            public final Function0<RectF> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(imageEditItemScene$addStickerImpl$op$1, "imageRectFGetter");
                this.LIZ = imageEditItemScene$addStickerImpl$op$1;
            }

            @Override // X.C0SZF
            public final void LIZ(C733480Sj9 sticker2) {
                Intrinsics.checkNotNullParameter(sticker2, "sticker");
                C732780Si1.LIZ(sticker2, this.LIZ.invoke());
            }
        });
        C0SD9 c0sd92 = this.R;
        if (c0sd92 != null && (iLJJIII = c0sd92.LJJIII(sticker.getUnzipPath(), strArr, null)) >= 0 && (c0sd9 = this.R) != null && (fArrLJIJJ = c0sd9.LJIJJ(iLJJIII, true)) != null) {
            float f = (fArrLJIJJ[2] + fArrLJIJJ[0]) * 0.5f;
            float f2 = (fArrLJIJJ[1] + fArrLJIJJ[3]) * 0.5f;
            C0SZ4 c0sz4LLL = LLL();
            FragmentActivity fragmentActivityLJ = SceneExtensionsKt.LJ(this);
            C733290Siq c733290Siq = new C733290Siq(f, f2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, false, false, false, false, false, false, false, false, C739500Ssr.LIZ(str, null), null, false, 0L, false, false, false, false, 0, 2147483644, 2047);
            InfoStickerBizModel infoStickerBizModel = new InfoStickerBizModel();
            infoStickerBizModel.setIndex(iLJJIII);
            infoStickerBizModel.setPath(sticker.getUnzipPath());
            infoStickerBizModel.setStickerId(sticker.getEffectId());
            infoStickerBizModel.setInfoStickerType(0);
            infoStickerBizModel.setExtras(strArr);
            C733480Sj9 c733480Sj9AV = c0sz4LLL.AV(0, fragmentActivityLJ, c733290Siq, infoStickerBizModel, "", CollectionsKt__CollectionsJVMKt.listOf(BubbleItemType.DELETE));
            c733480Sj9AV.i = stickerMobParams;
            c733480Sj9AV.L.LIZIZ.setMobParams(stickerMobParams);
        }
        C0SD9 c0sd93 = this.R;
        if (c0sd93 != null) {
            c0sd93.LJJJI(null, false);
        }
        C1379300lt7.LIZIZ(sticker.getEffectId());
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    public ImageEditItemScene(VideoPublishEditModel model, InterfaceC720500S7x editFilterIndicatorApi, InterfaceC726790SWc gestureService, C0SCU callback) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(editFilterIndicatorApi, "editFilterIndicatorApi");
        Intrinsics.checkNotNullParameter(gestureService, "gestureService");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = model;
        this.b = editFilterIndicatorApi;
        this.c = gestureService;
        this.d = callback;
        this.n = -1;
        this.r = true;
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 906));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 905));
        this.C = GamoraAlsExtKt.LIZ(this, InterfaceC716300RwX.class);
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 907));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 908));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 911));
        this.H = GamoraAlsExtKt.LIZ(this, C0SZ4.class);
        this.I = GamoraAlsExtKt.LIZ(this, InterfaceC727360SYh.class);
        this.f13830J = GamoraAlsExtKt.LIZ(this, InterfaceC737380SpR.class);
        this.K = GamoraAlsExtKt.LIZ(this, InterfaceC734140SkD.class);
        this.L = GamoraAlsExtKt.LIZIZ(this, InterfaceC719780S5d.class);
        this.M = GamoraAlsExtKt.LIZIZ(this, InterfaceC719890S5o.class);
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 909));
        this.f13831O = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 919));
        this.P = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 910));
        this.Q = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS848S0100000_17(this, 918));
        this.S = System.currentTimeMillis();
        this.T = -1;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    public final void LLJJIJIL(String effectId, String path, int i, int i2, StickerMobParams stickerMobParams) {
        Integer numAddImageSticker;
        C0SD9 c0sd9;
        float[] fArrLJIJJ;
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(path, "path");
        if (!LLLFF().LJIILL()) {
            C0SXE.LIZ(null, "addImageSticker");
            return;
        }
        float[] fArrLIZ = C1AR2.LIZ(i, i2);
        float f = fArrLIZ[0];
        float f2 = fArrLIZ[1];
        ScaleRectF scaleRectFB6 = B6();
        float f3 = scaleRectFB6.a % 360.0f;
        if (f3 < 0.0f) {
            f3 += 360.0f;
        }
        Matrix matrix = new Matrix();
        matrix.setRotate(-f3, scaleRectFB6.centerX(), scaleRectFB6.centerY());
        matrix.mapRect(scaleRectFB6);
        float fWidth = f / scaleRectFB6.width();
        float fHeight = f2 / scaleRectFB6.height();
        float f4 = 2;
        float fWidth2 = (scaleRectFB6.width() - f) / f4;
        float fHeight2 = (scaleRectFB6.height() - f2) / f4;
        float fWidth3 = fWidth2 / scaleRectFB6.width();
        float fHeight3 = fHeight2 / scaleRectFB6.height();
        C0SD9 c0sd92 = this.R;
        if (c0sd92 != null) {
            numAddImageSticker = c0sd92.addImageSticker(path, fWidth3, fHeight3, fWidth, fHeight);
        } else {
            numAddImageSticker = null;
        }
        Intrinsics.checkNotNull(numAddImageSticker);
        int iIntValue = numAddImageSticker.intValue();
        if (iIntValue >= 0 && (c0sd9 = this.R) != null && (fArrLJIJJ = c0sd9.LJIJJ(iIntValue, true)) != null) {
            float f5 = (fArrLJIJJ[2] + fArrLJIJJ[0]) * 0.5f;
            float f6 = (fArrLJIJJ[1] + fArrLJIJJ[3]) * 0.5f;
            C0SZ4 c0sz4LLL = LLL();
            FragmentActivity fragmentActivityLJ = SceneExtensionsKt.LJ(this);
            C733290Siq c733290Siq = new C733290Siq(f5, f6, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, false, false, false, false, false, false, false, false, null, null, false, 0L, false, false, false, false, 0, -4, 2047);
            InfoStickerBizModel infoStickerBizModel = new InfoStickerBizModel();
            infoStickerBizModel.setIndex(iIntValue);
            infoStickerBizModel.setPath(path);
            infoStickerBizModel.setStickerId(effectId);
            infoStickerBizModel.setInfoStickerType(11);
            infoStickerBizModel.setExtras(new String[]{String.valueOf(fWidth), String.valueOf(fHeight)});
            C733480Sj9 c733480Sj9AV = c0sz4LLL.AV(0, fragmentActivityLJ, c733290Siq, infoStickerBizModel, "", CollectionsKt__CollectionsJVMKt.listOf(BubbleItemType.DELETE));
            c733480Sj9AV.i = stickerMobParams;
            c733480Sj9AV.L.LIZIZ.setMobParams(stickerMobParams);
        }
        C0SD9 c0sd93 = this.R;
        if (c0sd93 != null) {
            c0sd93.LJJJI(null, false);
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
