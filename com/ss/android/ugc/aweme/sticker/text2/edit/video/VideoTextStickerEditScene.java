package com.ss.android.ugc.aweme.sticker.text2.edit.video;

import X.AbstractC2274651Dts;
import X.AbstractC737950SqM;
import X.C0R1K;
import X.C0S9R;
import X.C0T36;
import X.C0X72;
import X.C1636250sZY;
import X.C1FGX;
import X.C1G59;
import X.C418520GMl;
import X.C680150QfK;
import X.C680170QfM;
import X.C693630R2o;
import X.C732860Si9;
import X.C733560SjH;
import X.C733600SjL;
import X.C734130SkC;
import X.C736350Snm;
import X.C737340SpN;
import X.C737930SqK;
import X.C737990SqQ;
import X.C738010SqS;
import X.C738040SqV;
import X.C744300T1l;
import X.InterfaceC2179151AAc;
import X.InterfaceC677890Qbg;
import X.InterfaceC709600Rlj;
import X.InterfaceC730710Seg;
import X.InterfaceC732660Shp;
import X.InterfaceC733950Sju;
import X.InterfaceC734140SkD;
import X.InterfaceC734300SkT;
import X.InterfaceC734580Skv;
import X.InterfaceC737250SpE;
import X.InterfaceC737610Spo;
import X.InterfaceC737880SqF;
import X.InterfaceC738050SqW;
import android.animation.ObjectAnimator;
import android.graphics.Point;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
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
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.model.ShortVideoCommonParams;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.sticker.text.VideoTextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.sticker.text2.edit.DTextStickerEditStateV2;
import com.ss.android.ugc.aweme.sticker.text2.edit.DTextStickerEditViewModelV2;
import com.ss.android.ugc.aweme.sticker.text2.edit.ui.VideoTextStickerInputLayoutHelper;
import com.ss.android.ugc.aweme.sticker.text2.edit.video.VideoTextStickerEditScene;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.gamora.editor.sticker.read.ReadTextMobHelper;
import com.ss.android.ugc.gamora.editor.sticker.texttemplate.ITextTemplateStickerController$initLayout$1;
import com.ss.android.ugc.gamora.editor.sticker.texttemplate.TextTemplateEffectHelper;
import com.ss.android.ugc.gamora.editor.v2.sticker.commerce.EditPageCommerceHelperKt;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.scene.KeyEventScene;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS290S0300000_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class VideoTextStickerEditScene extends KeyEventScene implements BaseJediView {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f12835t;
    public final ObjectContainer c;
    public final Lazy d;
    public final Lazy e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12836m;
    public final C680150QfK n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public String s;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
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

    public final EditStickerAdaptApi LLJJJ() {
        return (EditStickerAdaptApi) this.f.getValue(this, f12835t[0]);
    }

    public final EditStickerAdaptApi LLJJJIL() {
        return (EditStickerAdaptApi) this.l.getValue(this, f12835t[3]);
    }

    public final VideoTextStickerInputLayoutV3 LLJJL() {
        return (VideoTextStickerInputLayoutV3) this.d.getValue();
    }

    public final InterfaceC737250SpE LLJLIL() {
        return (InterfaceC737250SpE) this.j.getValue();
    }

    public final AbstractC737950SqM LLJLLL() {
        return (AbstractC737950SqM) this.o.getValue();
    }

    public final DTextStickerEditViewModelV2 LLJZIJLIL() {
        return (DTextStickerEditViewModelV2) this.e.getValue();
    }

    public final InterfaceC734140SkD LLL() {
        return (InterfaceC734140SkD) this.i.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final IEditPageEventsDelegate jy() {
        return (IEditPageEventsDelegate) this.h.getValue(this, f12835t[2]);
    }

    public final InterfaceC733950Sju LLJLLIL() {
        return ((InterfaceC732660Shp) this.n.getValue(this, f12835t[4])).M6(this.s);
    }

    @Override // com.ss.android.ugc.gamora.scene.KeyEventScene
    public final boolean onBackPressed() {
        AbstractC2274651Dts abstractC2274651Dts;
        Scene parentScene = getParentScene();
        if ((parentScene instanceof AbstractC2274651Dts) && (abstractC2274651Dts = (AbstractC2274651Dts) parentScene) != null && abstractC2274651Dts.isShowing(this)) {
            LLJJL().LJJIIJ();
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(VideoTextStickerEditScene.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(VideoTextStickerEditScene.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(VideoTextStickerEditScene.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(VideoTextStickerEditScene.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(VideoTextStickerEditScene.class, "editStickerServiceApi", "getEditStickerServiceApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/service/EditStickerServiceApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        f12835t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public final void LLLIIL(InterfaceC738050SqW interfaceC738050SqW) {
        LLLIILIL(this, interfaceC738050SqW);
        LLJLLL().LIZJ();
    }

    public final void LLLFF(final InterfaceC734580Skv interfaceC734580Skv) {
        boolean hasReadTextAudio;
        C1FGX c1fgxLIZJ;
        C738010SqS mReadText = LLJJL().getMReadText();
        if (interfaceC734580Skv != null && (c1fgxLIZJ = interfaceC734580Skv.LIZJ()) != null) {
            hasReadTextAudio = c1fgxLIZJ.getHasReadTextAudio();
        } else {
            hasReadTextAudio = false;
        }
        mReadText.LIZIZ(hasReadTextAudio);
        ImageView imageView = LLJJL().getMReadText().LIZ;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        LLJJL().getMReadText().LIZJ = new InterfaceC677890Qbg() { // from class: X.0SqN
            @Override // X.InterfaceC677890Qbg
            public final void LIZ(String s) {
                boolean zIsLogin;
                String str;
                InterfaceC497690JWy accountService;
                Intrinsics.checkNotNullParameter(s, "s");
                VideoTextStickerEditScene videoTextStickerEditScene = this.LIZ;
                InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
                if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                    zIsLogin = accountService.isLogin();
                } else {
                    zIsLogin = false;
                }
                C420420GTt c420420GTt = new C420420GTt(zIsLogin);
                if (!zIsLogin) {
                    CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(videoTextStickerEditScene.getActivity(), "video_edit_page", (String) null, 12));
                    return;
                }
                if (!C1894240zHf.LIZIZ(s)) {
                    CreativeStyleToastFactory.LIZJ(this.LIZ.getActivity(), this.LIZ.getString(R.string.__res_0x7f1120fa));
                    return;
                }
                this.LIZ.getClass();
                InterfaceC737250SpE interfaceC737250SpELLJLIL = this.LIZ.LLJLIL();
                if (interfaceC737250SpELLJLIL == null) {
                    return;
                }
                interfaceC737250SpELLJLIL.u8(((C737340SpN) this.LIZ.r.getValue()).LIZ);
                if (interfaceC737250SpELLJLIL.aa()) {
                    if (interfaceC734580Skv instanceof C733600SjL) {
                        VideoTextStickerInputLayoutV3 videoTextStickerInputLayoutV3LLJJL = this.LIZ.LLJJL();
                        videoTextStickerInputLayoutV3LLJJL.getClass();
                        videoTextStickerInputLayoutV3LLJJL.LJJIZ(BaseTextStickerInputLayoutV3.TabState.TEMPLATE, false, false);
                        ObjectAnimator openAnimator = videoTextStickerInputLayoutV3LLJJL.getOpenAnimator();
                        if (openAnimator != null) {
                            openAnimator.cancel();
                        }
                        videoTextStickerInputLayoutV3LLJJL.setOpenAnimator(null);
                        videoTextStickerInputLayoutV3LLJJL.f = C0SZM.LIZ(new C744620T2r(videoTextStickerInputLayoutV3LLJJL), videoTextStickerInputLayoutV3LLJJL);
                    } else {
                        this.LIZ.LLJJL().LIZJ();
                    }
                    InterfaceC734580Skv interfaceC734580Skv2 = interfaceC734580Skv;
                    if (interfaceC734580Skv2 == null) {
                        interfaceC737250SpELLJLIL.ZB0(true);
                    } else {
                        interfaceC737250SpELLJLIL.Rf(true, interfaceC734580Skv2, s);
                    }
                }
                if (this.LIZ.jy().LIZLLL().LJLLILLLL().LJJI()) {
                    str = "text_mode";
                } else {
                    str = "general_mode";
                }
                Pair<Integer, Integer> pairLIZJ = this.LIZ.jy().LIZLLL().getMobData().LIZJ();
                if (pairLIZJ == null) {
                    pairLIZJ = new Pair<>(0, 0);
                }
                ReadTextMobHelper.LIZ(new ShortVideoCommonParams(this.LIZ.jy().LIZLLL().getShortVideoContext().getEditReportModel().getShootWay(), this.LIZ.jy().LIZLLL().getMobData().getContentSource(), this.LIZ.jy().LIZLLL().getMobData().getContentType(), this.LIZ.jy().LIZLLL().getShortVideoContext().getEditContextModel().getCreationId(), this.LIZ.jy().LIZLLL().getShortVideoContext().getEditReportModel().getEnterFrom(), "text_edit_icon", str, null, null, Integer.valueOf(this.LIZ.jy().LIZLLL().getMobData().LIZ()), C677710QbO.LIZ(pairLIZJ.getFirst().intValue(), pairLIZJ.getSecond().intValue(), 0), Integer.valueOf(this.LIZ.jy().LIZLLL().getShortVideoContext().getEditReportModel().getRealFromDraft() ? 1 : 0), Integer.valueOf(AdvancedEditMobHelperKt.LIZ), Boolean.valueOf(C0T61.LJ(this.LIZ.jy().LIZLLL()).isSocialCamera()), 384));
            }
        };
    }

    public final void LLLII(InterfaceC738050SqW interfaceC738050SqW) {
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ReadText] EditStickerScene.onAddTextSticker: ");
        sb.append(interfaceC738050SqW);
        C1G59.LJIILIIL(c418520GMl, StringBuilderCache.release(sb));
        InterfaceC737250SpE interfaceC737250SpELLJLIL = LLJLIL();
        if (interfaceC737250SpELLJLIL != null && Intrinsics.areEqual(interfaceC737250SpELLJLIL.aG0(), Boolean.TRUE)) {
            InterfaceC737250SpE interfaceC737250SpELLJLIL2 = LLJLIL();
            Intrinsics.checkNotNull(interfaceC737250SpELLJLIL2);
            if (interfaceC737250SpELLJLIL2.aa()) {
                InterfaceC737250SpE interfaceC737250SpELLJLIL3 = LLJLIL();
                Intrinsics.checkNotNull(interfaceC737250SpELLJLIL3);
                interfaceC737250SpELLJLIL3.ZB0(false);
                InterfaceC737250SpE interfaceC737250SpELLJLIL4 = LLJLIL();
                Intrinsics.checkNotNull(interfaceC737250SpELLJLIL4);
                interfaceC737250SpELLJLIL4.Rf(true, interfaceC738050SqW, C744300T1l.LJIIZILJ(interfaceC738050SqW.LIZJ().getReadTextList()));
                return;
            }
            return;
        }
        InterfaceC737250SpE interfaceC737250SpELLJLIL5 = LLJLIL();
        if (interfaceC737250SpELLJLIL5 != null) {
            interfaceC737250SpELLJLIL5.LO(interfaceC738050SqW);
        }
        InterfaceC737250SpE interfaceC737250SpELLJLIL6 = LLJLIL();
        if (interfaceC737250SpELLJLIL6 != null) {
            interfaceC737250SpELLJLIL6.u8(((C737340SpN) this.r.getValue()).LIZ);
        }
    }

    public final void LLLIIIIL(InterfaceC738050SqW interfaceC738050SqW) {
        List<String> readTextList;
        C1FGX c1fgxLIZJ;
        InterfaceC737610Spo interfaceC737610SpoLJII;
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ReadText] EditStickerScene.onPanelShown: ");
        sb.append(interfaceC738050SqW);
        C1G59.LJIILIIL(c418520GMl, StringBuilderCache.release(sb));
        jy().LJIIJJI().tc(false, false, false);
        if (((C732860Si9) this.f12836m.getValue()).LJIL && (interfaceC737610SpoLJII = jy().LJII()) != null && !interfaceC737610SpoLJII.LIZ()) {
            LLLFF(interfaceC738050SqW);
        }
        FragmentActivity fragmentActivityLJ = SceneExtensionsKt.LJ(this);
        if (interfaceC738050SqW != null && (c1fgxLIZJ = interfaceC738050SqW.LIZJ()) != null) {
            readTextList = c1fgxLIZJ.getReadTextList();
        } else {
            readTextList = null;
        }
        EditPageCommerceHelperKt.LIZIZ(fragmentActivityLJ, C733560SjH.LIZ(readTextList));
        C0S9R c0s9rLJ = jy().LJ();
        if (c0s9rLJ != null) {
            c0s9rLJ.le();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoTextStickerEditScene(ObjectContainer diContainer) {
        super(diContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.c = diContainer;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 286));
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(DTextStickerEditViewModelV2.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS290S0300000_16(this, orCreateKotlinClass, orCreateKotlinClass, 31));
        this.f = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC730710Seg.class);
        this.h = C680170QfM.LIZ(diContainer, IEditPageEventsDelegate.class);
        this.i = GamoraAlsExtKt.LIZ(this, InterfaceC734140SkD.class);
        this.j = GamoraAlsExtKt.LIZIZ(this, InterfaceC737250SpE.class);
        this.k = GamoraAlsExtKt.LIZIZ(this, InterfaceC734300SkT.class);
        this.l = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.f12836m = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 285));
        this.n = C680170QfM.LIZ(diContainer, InterfaceC732660Shp.class);
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 297));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 287));
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(175));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 288));
        this.s = "";
    }

    @Override // com.ss.android.ugc.gamora.scene.KeyEventScene, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) throws JSONException {
        String creationId;
        InterfaceC737880SqF interfaceC737880SqFLJIIL;
        TextStickerInputLayoutV3.MentionHash mentionHash;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ImageView imageView;
        TextStickerInputLayoutV3.MentionHash mentionHash2;
        C1636250sZY c1636250sZY;
        super.onActivityCreated(bundle);
        VideoTextStickerInputLayoutHelper videoTextStickerInputLayoutHelper = (VideoTextStickerInputLayoutHelper) this.p.getValue();
        VideoTextStickerInputLayoutV3 layout = LLJJL();
        videoTextStickerInputLayoutHelper.getClass();
        Intrinsics.checkNotNullParameter(layout, "layout");
        AbstractC737950SqM abstractC737950SqM = videoTextStickerInputLayoutHelper.LIZIZ;
        if (abstractC737950SqM != null) {
            TextStickerInputLayoutV3.Template template = layout.getTemplate();
            if (template != null) {
                template.LIZ = abstractC737950SqM;
            }
            TextStickerInputLayoutV3.Template template2 = layout.getTemplate();
            if (template2 != null) {
                template2.LIZIZ = (TextTemplateEffectHelper) abstractC737950SqM.LJ.getValue();
            }
            TextStickerInputLayoutV3.Template template3 = layout.getTemplate();
            if (template3 != null) {
                template3.LIZJ = new ITextTemplateStickerController$initLayout$1(abstractC737950SqM, layout);
            }
        }
        if (videoTextStickerInputLayoutHelper.LIZ.LJLLILLLL().LJIL() && (mentionHash2 = layout.T1) != null && (c1636250sZY = mentionHash2.LIZJ) != null) {
            c1636250sZY.LJII = false;
        }
        layout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"));
        layout.setNewIcon(true);
        EditContextModel editContextModel = videoTextStickerInputLayoutHelper.LIZ.getShortVideoContext().getEditContextModel();
        if (editContextModel != null) {
            creationId = editContextModel.getCreationId();
        } else {
            creationId = null;
        }
        layout.setMCreationId(creationId);
        layout.setTextStickerInputMobListener((InterfaceC709600Rlj) videoTextStickerInputLayoutHelper.LIZLLL.getValue());
        layout.setEditData(videoTextStickerInputLayoutHelper.LIZ);
        if (!((C732860Si9) this.f12836m.getValue()).LJIL && (imageView = LLJJL().getMReadText().LIZ) != null) {
            imageView.setVisibility(8);
        }
        InterfaceC737880SqF interfaceC737880SqFLJIIL2 = jy().LJIIL();
        if (interfaceC737880SqFLJIIL2 != null && !interfaceC737880SqFLJIIL2.LIZIZ() && (interfaceC737880SqFLJIIL = jy().LJIIL()) != null && !interfaceC737880SqFLJIIL.LJ() && (mentionHash = LLJJL().T1) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(TextStickerInputLayoutV3.this.getRootView(), R.id.a54)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        LLJJL().setStickerCountCallback(new InterfaceC2179151AAc() { // from class: X.0SqO
            @Override // X.InterfaceC2179151AAc
            public final int LIZ() {
                int i;
                List<TextStickerV2> listBu0 = this.LIZ.LLL().Bu0(null);
                VideoTextStickerEditScene videoTextStickerEditScene = this.LIZ;
                int i2 = 0;
                for (TextStickerV2 textStickerV2 : listBu0) {
                    if (!Intrinsics.areEqual(textStickerV2, videoTextStickerEditScene.LLJJL().getEditTextSticker())) {
                        List<TextExtraStruct> textExtraList = textStickerV2.LLIILII().LIZIZ.getTextExtraList();
                        if (textExtraList == null || ((textExtraList instanceof Collection) && textExtraList.isEmpty())) {
                            i = 0;
                        } else {
                            Iterator<T> it = textExtraList.iterator();
                            i = 0;
                            while (it.hasNext()) {
                                if (((TextExtraStruct) it.next()).getType() == 1 && (i = i + 1) < 0) {
                                    CollectionsKt__CollectionsKt.throwCountOverflow();
                                }
                            }
                        }
                        i2 += i;
                    }
                }
                Object objLJII = this.LIZ.c.LJII(null, InterfaceC738150Sqg.class);
                Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
                return i2 + ((InterfaceC738150Sqg) objLJII).LJLLI().size();
            }

            @Override // X.InterfaceC2179151AAc
            public final int LIZIZ() {
                int i;
                List<TextStickerV2> listBu0 = this.LIZ.LLL().Bu0(null);
                VideoTextStickerEditScene videoTextStickerEditScene = this.LIZ;
                int i2 = 0;
                for (TextStickerV2 textStickerV2 : listBu0) {
                    if (!Intrinsics.areEqual(textStickerV2, videoTextStickerEditScene.LLJJL().getEditTextSticker())) {
                        List<TextExtraStruct> textExtraList = textStickerV2.LLIILII().LIZIZ.getTextExtraList();
                        if (textExtraList == null || ((textExtraList instanceof Collection) && textExtraList.isEmpty())) {
                            i = 0;
                        } else {
                            Iterator<T> it = textExtraList.iterator();
                            i = 0;
                            while (it.hasNext()) {
                                if (((TextExtraStruct) it.next()).getType() == 0 && (i = i + 1) < 0) {
                                    CollectionsKt__CollectionsKt.throwCountOverflow();
                                }
                            }
                        }
                        i2 += i;
                    }
                }
                Object objLJII = this.LIZ.c.LJII(null, InterfaceC738680SrX.class);
                Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
                return ((InterfaceC738680SrX) objLJII).LJLLI().size() + i2;
            }
        });
        LLJJL().setMShowV2Listener(new C0X72() { // from class: X.0SqP
            @Override // X.C0X72
            public final void onShow() {
                AbstractC737950SqM abstractC737950SqMLLJLLL = this.LIZ.LLJLLL();
                Point point = this.LIZ.LLJJL().getEditInputScreenCenterPoint();
                abstractC737950SqMLLJLLL.getClass();
                Intrinsics.checkNotNullParameter(point, "point");
                abstractC737950SqMLLJLLL.LJIIIIZZ();
                abstractC737950SqMLLJLLL.LJIIIZ();
            }

            @Override // X.C0X72
            public final void onDismiss() {
                C1G59.LJIILIIL(C418520GMl.LIZIZ, "[ReadText] EditStickerScene.onPanelHide!");
                InterfaceC737250SpE interfaceC737250SpELLJLIL = this.LIZ.LLJLIL();
                if (interfaceC737250SpELLJLIL == null || !Intrinsics.areEqual(interfaceC737250SpELLJLIL.Nj1(), Boolean.TRUE)) {
                    InterfaceC737250SpE interfaceC737250SpELLJLIL2 = this.LIZ.LLJLIL();
                    if (interfaceC737250SpELLJLIL2 != null && Intrinsics.areEqual(interfaceC737250SpELLJLIL2.aG0(), Boolean.TRUE)) {
                        return;
                    }
                    this.LIZ.jy().LJIIJJI().tc(true, false, true);
                }
            }
        });
        selectNonNullSubscribe(LLJZIJLIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.sticker.text2.edit.video.VideoTextStickerEditScene$initObservers$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DTextStickerEditStateV2) obj).getHasReadTextAudio();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 57));
        selectNonNullSubscribe(LLJZIJLIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.sticker.text2.edit.video.VideoTextStickerEditScene$initObservers$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DTextStickerEditStateV2) obj).getEnterEditPanel();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 58));
        selectNonNullSubscribe(LLJZIJLIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.sticker.text2.edit.video.VideoTextStickerEditScene$initObservers$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DTextStickerEditStateV2) obj).getExitEditPanel();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 59));
        selectNonNullSubscribe(LLJZIJLIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.sticker.text2.edit.video.VideoTextStickerEditScene$initObservers$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DTextStickerEditStateV2) obj).getUpdateSticker();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 60));
        selectNonNullSubscribe(LLJZIJLIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.sticker.text2.edit.video.VideoTextStickerEditScene$initObservers$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DTextStickerEditStateV2) obj).getEnterTextMentionEditPanel();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 56));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    public final void LLLILZJ(C737990SqQ c737990SqQ, C737930SqK c737930SqK) {
        C733600SjL c733600SjL = LLJLLL().LIZLLL;
        if (c733600SjL != null) {
            TextTemplateStickerModel textTemplateStickerModel = c733600SjL.L.LIZIZ;
            textTemplateStickerModel.setAlignMode(c737990SqQ.LIZJ);
            textTemplateStickerModel.setTextColor(c737990SqQ.LIZIZ);
            textTemplateStickerModel.setFontType(c737990SqQ.LIZLLL);
            textTemplateStickerModel.setTextMode(c737990SqQ.LIZ);
            if (c737930SqK != null) {
                textTemplateStickerModel.setRotation(c737930SqK.LJI);
            }
            textTemplateStickerModel.setTextExtraList(LLJJL().getTextExtraList());
            LLL().Wi1(c733600SjL);
        }
    }

    public static void LLLIILIL(VideoTextStickerEditScene videoTextStickerEditScene, InterfaceC738050SqW interfaceC738050SqW) {
        C1FGX c1fgxLIZJ;
        List<String> readTextList = null;
        VideoEditPageMobHelper.LLFFF(videoTextStickerEditScene.jy().LIZLLL(), "", null, 12);
        FragmentActivity fragmentActivityLJ = SceneExtensionsKt.LJ(videoTextStickerEditScene);
        if (interfaceC738050SqW != null && (c1fgxLIZJ = interfaceC738050SqW.LIZJ()) != null) {
            readTextList = c1fgxLIZJ.getReadTextList();
        }
        EditPageCommerceHelperKt.LIZIZ(fragmentActivityLJ, C733560SjH.LIZ(readTextList));
        if (interfaceC738050SqW instanceof TextStickerV2) {
            videoTextStickerEditScene.LLL().d8((TextStickerV2) interfaceC738050SqW);
        } else {
            if (!(interfaceC738050SqW instanceof C733600SjL)) {
                return;
            }
            videoTextStickerEditScene.LLL().o71((C733600SjL) interfaceC738050SqW, 0);
        }
    }

    public final TextStickerModel LLJJIJIL(List list, C737990SqQ c737990SqQ) {
        int flag;
        int fontSize;
        int iIntValue;
        int iIntValue2;
        Integer num = c737990SqQ.LIZ;
        if (num != null) {
            flag = num.intValue();
        } else {
            flag = LLJJL().getMShade().LIZ.getFlag();
        }
        String str = c737990SqQ.LIZLLL;
        if (str == null) {
            str = C0T36.LJIIIIZZ().LIZIZ;
        }
        Integer num2 = c737990SqQ.LJ;
        if (num2 != null) {
            fontSize = num2.intValue();
        } else {
            fontSize = LLJJL().getFontSize();
        }
        float f = fontSize;
        Integer num3 = c737990SqQ.LIZIZ;
        if (num3 != null) {
            iIntValue = num3.intValue();
        } else {
            iIntValue = LLJJL().getMColor().LIZ;
        }
        Integer num4 = c737990SqQ.LIZJ;
        if (num4 != null) {
            iIntValue2 = num4.intValue();
        } else {
            iIntValue2 = LLJJL().getMAlign().LIZIZ;
        }
        TextStickerModel textStickerModel = new TextStickerModel(null, 0.0f, 0.0f, false, -1.0f, true, 0.0f, 1.0f, 0, 0, 0, 0, flag, iIntValue, false, iIntValue2, C744300T1l.LJIILLIIL(list), f, str, 4.0f, false, -1, "", 0, null, null, null, null, new ArrayList(), null, false, -1, false, true, false, 1.0f, null, 0, 0, true, true, true, null, "", 0L, 0, false, 0.5f, 0.5f, null, false, -1);
        textStickerModel.setTextExtraList(LLJJL().getTextExtraList());
        C734130SkC.LIZIZ(textStickerModel);
        textStickerModel.setEndTime(-2);
        textStickerModel.setNeedBoarderLine(jy().LIZLLL().LJLLILLLL().LJIIIZ());
        return textStickerModel;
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

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0326, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LLJJIJIIJIL(List<TextStickerTextWrap> list, C737990SqQ c737990SqQ, Boolean bool) {
        InterfaceC733950Sju interfaceC733950SjuXw0;
        if (getSceneContext() == null) {
            C1G59.LJIIIIZZ(C418520GMl.LIZIZ, "text template context null", new Throwable());
            return;
        }
        C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
        String str = c737990SqQ.LIZLLL;
        if (str == null) {
            str = C0T36.LJIIIIZZ().LIZIZ;
        }
        c0t36LJIIIIZZ.LJIILL(str);
        StickerContainer container = null;
        if (C744300T1l.LJIILJJIL(list)) {
            if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                TextStickerV2 textStickerV2LG = LLL().lG(LLJJIJIL(list, c737990SqQ), this.s, AFLambdaS373S0000000_17.get$arr$(70));
                LLL().yI0(textStickerV2LG);
                LLLII(textStickerV2LG);
            } else {
                LLLILZJ(c737990SqQ, null);
                InterfaceC732660Shp editStickerServiceApi = LLJJJIL().hf0().getEditStickerServiceApi();
                if (editStickerServiceApi != null && (interfaceC733950SjuXw0 = editStickerServiceApi.Xw0()) != null) {
                    container = interfaceC733950SjuXw0.getContainer();
                }
                C736350Snm.LIZ.getClass();
                C737930SqK c737930SqK = new C737930SqK(C736350Snm.LJ(container) / 2.0f, C736350Snm.LIZJ(container) / 2.0f, null, false, 28);
                AbstractC737950SqM abstractC737950SqMLLJLLL = LLJLLL();
                C733600SjL c733600SjL = abstractC737950SqMLLJLLL.LIZLLL;
                if (c733600SjL != null) {
                    LLLII(c733600SjL);
                }
                abstractC737950SqMLLJLLL.LJI(c737930SqK, true);
            }
        } else {
            LLLIIL(null);
        }
        this.s = "";
        LLJZIJLIL().Vz0(C738040SqV.LIZIZ);
    }

    public final void LLLILZ(C737990SqQ c737990SqQ, TextStickerV2 textStickerV2, List list) {
        int flag;
        int iIntValue;
        int iIntValue2;
        int fontSize;
        TextStickerModel textStickerModel = textStickerV2.LLIILII().LIZIZ;
        Integer num = c737990SqQ.LIZ;
        if (num != null) {
            flag = num.intValue();
        } else {
            flag = LLJJL().getMShade().LIZ.getFlag();
        }
        textStickerModel.setTextMode(flag);
        Integer num2 = c737990SqQ.LIZIZ;
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = LLJJL().getMColor().LIZ;
        }
        textStickerModel.setTextColor(iIntValue);
        String str = c737990SqQ.LIZLLL;
        if (str == null) {
            str = C0T36.LJIIIIZZ().LIZIZ;
        }
        textStickerModel.setFontType(str);
        Integer num3 = c737990SqQ.LIZJ;
        if (num3 != null) {
            iIntValue2 = num3.intValue();
        } else {
            iIntValue2 = LLJJL().getMAlign().LIZIZ;
        }
        textStickerModel.setAlignMode(iIntValue2);
        textStickerModel.setTextList(C744300T1l.LJIILLIIL(list));
        textStickerModel.setTextExtraList(LLJJL().getTextExtraList());
        Integer num4 = c737990SqQ.LJ;
        if (num4 != null) {
            fontSize = num4.intValue();
        } else {
            fontSize = LLJJL().getFontSize();
        }
        textStickerModel.setFontSize(fontSize);
        C734130SkC.LIZIZ(textStickerModel);
        LLL().Bg(textStickerV2);
        if (textStickerV2.F) {
            LLL().yI0(textStickerV2);
        }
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
