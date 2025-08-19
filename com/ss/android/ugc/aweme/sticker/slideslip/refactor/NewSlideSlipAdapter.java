package com.ss.android.ugc.aweme.sticker.slideslip.refactor;

import X.AbstractC1390720mBX;
import X.AnonymousClass0541;
import X.AnonymousClass1012;
import X.C0QNC;
import X.C0UAZ;
import X.C1395470mJC;
import X.C1395520mJH;
import X.C1776660wE1;
import X.C1776670wE2;
import X.C2301031EvK;
import X.C2301161EvX;
import X.C2301191Eva;
import X.C2301241Evf;
import X.C2301291Evk;
import X.C2306291F9c;
import X.C2306351F9i;
import X.C707340Ri5;
import X.C761310Tmw;
import X.C771660U8r;
import X.C772010UAa;
import X.C772600UCh;
import X.InterfaceC2301261Evh;
import X.InterfaceC707370Ri8;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS1S0301000_2;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.image.ImageEffect;
import com.ss.android.ugc.aweme.sticker.image.TemplateItem;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.NewSlideSlipAdapter;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes47.dex */
public final class NewSlideSlipAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final /* synthetic */ int f = 0;
    public final C2301191Eva a;
    public final Function2<Integer, SlipEffect, Unit> b;
    public final Function0<AbstractC1390720mBX> c;
    public final List<SlipEffect> d;
    public final Lazy e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.d).size();
    }

    public final int LLLLIL() {
        int i = 0;
        for (SlipEffect slipEffect : this.d) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (slipEffect instanceof C0UAZ) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    public final SlipEffect LLLLJI(int i) {
        if (i < ((ArrayList) this.d).size() && i >= 0) {
            return (SlipEffect) ((ArrayList) this.d).get(i);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i < 0 || i >= getItemCount()) {
            return 1;
        }
        if (((ArrayList) this.d).get(i) instanceof C772010UAa) {
            return 3;
        }
        if (!(((ArrayList) this.d).get(i) instanceof C2301291Evk)) {
            return 1;
        }
        return 2;
    }

    public final int LLLLL(SlipEffect slideEffect, boolean z) {
        Intrinsics.checkNotNullParameter(slideEffect, "slideEffect");
        if ((slideEffect instanceof SlipEffect.SlipHotEffect) && z) {
            List<SlipEffect> list = this.d;
            ArrayList arrayList = new ArrayList();
            for (SlipEffect slipEffect : list) {
                if (slipEffect instanceof SlipEffect.SlipHotEffect) {
                    arrayList.add(slipEffect);
                }
            }
            return arrayList.indexOf(slideEffect);
        }
        if ((slideEffect instanceof C2301241Evf) && z) {
            List<SlipEffect> list2 = this.d;
            ArrayList arrayList2 = new ArrayList();
            for (SlipEffect slipEffect2 : list2) {
                if (slipEffect2 instanceof C2301241Evf) {
                    arrayList2.add(slipEffect2);
                }
            }
            return CollectionsKt__ReversedViewsKt.asReversed(arrayList2).indexOf(slideEffect);
        }
        if ((slideEffect instanceof InterfaceC2301261Evh) && z) {
            List<SlipEffect> list3 = this.d;
            ArrayList arrayList3 = new ArrayList();
            for (SlipEffect slipEffect3 : list3) {
                if (slipEffect3 instanceof InterfaceC2301261Evh) {
                    arrayList3.add(slipEffect3);
                }
            }
            return CollectionsKt__ReversedViewsKt.asReversed(arrayList3).indexOf(slideEffect);
        }
        return ((ArrayList) this.d).indexOf(slideEffect);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        C2301161EvX c2301161EvX;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        AnonymousClass1012 anonymousClass1012;
        C2301031EvK c2301031EvK;
        Function0<Boolean> function0;
        int i2;
        Function0<Integer> function02;
        C2301031EvK c2301031EvK2;
        Function0<Boolean> function03;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 3) {
            C2301161EvX c2301161EvX2 = this.a.LIZLLL;
            if (c2301161EvX2 != null && (function02 = c2301161EvX2.LIZLLL) != null && function02.invoke().intValue() > 0) {
                C2301161EvX c2301161EvX3 = this.a.LIZLLL;
                if (c2301161EvX3 != null && (c2301031EvK2 = c2301161EvX3.LJIILIIL) != null && (function03 = c2301031EvK2.LIZJ) != null && function03.invoke().booleanValue()) {
                    i2 = R.layout.__res_0x7f0d0331;
                } else {
                    i2 = R.layout.__res_0x7f0d0295;
                }
            } else {
                i2 = R.layout.__res_0x7f0d02b4;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i2, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new AnonymousClass0541(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        }
        if (i == 2) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d02b3, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
            return new C2306351F9i(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        }
        C2301161EvX c2301161EvX4 = this.a.LIZLLL;
        if ((c2301161EvX4 != null && (c2301031EvK = c2301161EvX4.LJIILIIL) != null && (function0 = c2301031EvK.LIZ) != null && function0.invoke().booleanValue()) || ((c2301161EvX = this.a.LIZLLL) != null && (anonymousClass1012 = c2301161EvX.LJIILL) != null && anonymousClass1012.LIZ)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d02b5, parent, false);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d02b6, parent, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new SlideSlipViewHolderV2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a, (InterfaceC707370Ri8) this.e.getValue(), this.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(final RecyclerView.ViewHolder holder, int i) throws Resources.NotFoundException {
        C2301161EvX c2301161EvX;
        AnonymousClass1012 anonymousClass1012;
        C2301031EvK c2301031EvK;
        Function0<Boolean> function0;
        C2301031EvK c2301031EvK2;
        Function0<Boolean> function02;
        TemplateItem templateItem;
        TemplateItem templateItem2;
        Postprocessor c1776660wE1;
        AbstractC1390720mBX abstractC1390720mBXInvoke;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i >= 0 && i < getItemCount()) {
            final SlipEffect data = (SlipEffect) ((ArrayList) this.d).get(i);
            CharSequence name = null;
            if (holder instanceof SlideSlipViewHolderV2) {
                SlideSlipViewHolderV2 slideSlipViewHolderV2 = (SlideSlipViewHolderV2) holder;
                slideSlipViewHolderV2.getClass();
                Intrinsics.checkNotNullParameter(data, "data");
                SimpleDraweeView simpleDraweeViewH2 = slideSlipViewHolderV2.h2();
                ViewGroup.LayoutParams layoutParams = slideSlipViewHolderV2.h2().getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeViewH2, layoutParams);
                if (data instanceof SlipEffect.SlipUnusableEffect) {
                    ((View) slideSlipViewHolderV2.e.getValue()).setVisibility(0);
                } else {
                    ((View) slideSlipViewHolderV2.e.getValue()).setVisibility(8);
                }
                slideSlipViewHolderV2.h2().setImageResource(0);
                if (data instanceof SlipEffect.SlipAIResult) {
                    SlipEffect.SlipAIResult slipAIResult = (SlipEffect.SlipAIResult) data;
                    int i2 = C761310Tmw.LIZ[slipAIResult.getType().ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (slipAIResult.getImgPath() != null) {
                                String imgPath = slipAIResult.getImgPath();
                                Intrinsics.checkNotNull(imgPath);
                                if (StringsKt__StringsJVMKt.startsWith$default(imgPath, "/", false, 2, null)) {
                                    SimpleDraweeView simpleDraweeViewH22 = slideSlipViewHolderV2.h2();
                                    Uri uriFromFile = Uri.fromFile(new File(slipAIResult.getImgPath()));
                                    if (slipAIResult.LJFF) {
                                        c1776660wE1 = new C1776670wE2();
                                    } else {
                                        c1776660wE1 = new C1776660wE1();
                                    }
                                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                                    Function0<AbstractC1390720mBX> function03 = slideSlipViewHolderV2.c;
                                    if (function03 != null && (abstractC1390720mBXInvoke = function03.invoke()) != null) {
                                        abstractC1390720mBXInvoke.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "img_path"));
                                    } else {
                                        abstractC1390720mBXInvoke = null;
                                    }
                                    AVFrescoHelper.bindImage(simpleDraweeViewH22, uriFromFile, -1, -1, false, c1776660wE1, config, abstractC1390720mBXInvoke);
                                } else {
                                    slideSlipViewHolderV2.k2(slipAIResult.getEffect(), true);
                                }
                            }
                        } else {
                            slideSlipViewHolderV2.k2(slipAIResult.getEffect(), false);
                        }
                    } else {
                        slideSlipViewHolderV2.h2().setActualImageResource(R.drawable.__res_0x7f0831c1);
                    }
                } else if (data instanceof C2301241Evf) {
                    C2301241Evf c2301241Evf = (C2301241Evf) data;
                    if (GenericTemplateExtKt.isGenericTemplate(c2301241Evf.LIZ)) {
                        slideSlipViewHolderV2.j2(GenericTemplateExtKt.toGenericTemplate(c2301241Evf.LIZ));
                    } else {
                        Effect effect = c2301241Evf.LIZ;
                        if (effect instanceof ImageEffect) {
                            ImageEffect imageEffectLIZ = C771660U8r.LIZ(effect);
                            if (imageEffectLIZ != null) {
                                templateItem2 = imageEffectLIZ.getTemplateItem();
                            } else {
                                templateItem2 = null;
                            }
                            slideSlipViewHolderV2.i2(templateItem2);
                        } else {
                            slideSlipViewHolderV2.k2(effect, true);
                        }
                    }
                } else if (data instanceof SlipEffect.SlipHotEffect) {
                    SlipEffect.SlipHotEffect slipHotEffect = (SlipEffect.SlipHotEffect) data;
                    if (GenericTemplateExtKt.isGenericTemplate(slipHotEffect.LIZ)) {
                        slideSlipViewHolderV2.j2(GenericTemplateExtKt.toGenericTemplate(slipHotEffect.LIZ));
                    } else {
                        Effect effect2 = slipHotEffect.LIZ;
                        if (effect2 instanceof ImageEffect) {
                            ImageEffect imageEffectLIZ2 = C771660U8r.LIZ(effect2);
                            if (imageEffectLIZ2 != null) {
                                templateItem = imageEffectLIZ2.getTemplateItem();
                            } else {
                                templateItem = null;
                            }
                            slideSlipViewHolderV2.i2(templateItem);
                        } else {
                            slideSlipViewHolderV2.k2(effect2, true);
                        }
                    }
                } else if (data instanceof C0QNC) {
                    slideSlipViewHolderV2.k2(((C0QNC) data).getEffect(), true);
                } else if (data instanceof C1395520mJH) {
                    slideSlipViewHolderV2.h2().setBackgroundResource(((C1395520mJH) data).LIZ);
                } else if (data instanceof C1395470mJC) {
                    C1395470mJC c1395470mJC = (C1395470mJC) data;
                    if (GenericTemplateExtKt.isGenericTemplate(c1395470mJC.LIZ)) {
                        slideSlipViewHolderV2.j2(GenericTemplateExtKt.toGenericTemplate(c1395470mJC.LIZ));
                    }
                } else if (data instanceof C0UAZ) {
                    int i3 = C707340Ri5.LIZIZ;
                    if (i3 > 0) {
                        C707340Ri5.LIZIZ = i3 - 1;
                    }
                    C2301161EvX c2301161EvX2 = slideSlipViewHolderV2.a.LIZLLL;
                    if (c2301161EvX2 != null && (c2301031EvK2 = c2301161EvX2.LJIILIIL) != null && (function02 = c2301031EvK2.LIZ) != null && function02.invoke().booleanValue()) {
                        SimpleDraweeView simpleDraweeViewH23 = slideSlipViewHolderV2.h2();
                        ViewGroup.LayoutParams layoutParams2 = slideSlipViewHolderV2.h2().getLayoutParams();
                        layoutParams2.width = (int) UIUtils.dip2Px(28.0f);
                        layoutParams2.height = (int) UIUtils.dip2Px(28.0f);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeViewH23, layoutParams2);
                        slideSlipViewHolderV2.h2().setActualImageResource(R.drawable.__res_0x7f08071a);
                    } else {
                        SimpleDraweeView simpleDraweeViewH24 = slideSlipViewHolderV2.h2();
                        ViewGroup.LayoutParams layoutParams3 = slideSlipViewHolderV2.h2().getLayoutParams();
                        layoutParams3.width = (int) UIUtils.dip2Px(32.0f);
                        layoutParams3.height = (int) UIUtils.dip2Px(32.0f);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeViewH24, layoutParams3);
                        slideSlipViewHolderV2.h2().setActualImageResource(R.drawable.__res_0x7f08071f);
                    }
                } else if (data instanceof C772600UCh) {
                    slideSlipViewHolderV2.h2().setActualImageResource(R.drawable.__res_0x7f08071e);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS16S0200000_2(holder, this, 1099));
            } else if (holder instanceof C2306351F9i) {
                ((C2306351F9i) holder).h2(data);
            } else if (holder instanceof AnonymousClass0541) {
                AnonymousClass0541 anonymousClass0541 = (AnonymousClass0541) holder;
                int itemCount = getItemCount();
                Function2<Integer, SlipEffect, Unit> onItemClickListener = this.b;
                anonymousClass0541.getClass();
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
                if (data instanceof C772010UAa) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(anonymousClass0541.itemView, new ACListenerS1S0301000_2(itemCount, onItemClickListener, anonymousClass0541, data, 15));
                }
            }
            View view = holder.itemView;
            view.setTag(data);
            CukaieManifest.LIZJ();
            ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: X.1Efx
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    String strInvoke;
                    Function0<String> function04;
                    boolean zAreEqual;
                    Function0<String> function05;
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    NewSlideSlipAdapter newSlideSlipAdapter = this.a;
                    SlipEffect slipEffect = data;
                    C2301181EvZ c2301181EvZ = newSlideSlipAdapter.a.LIZJ;
                    String template_id = null;
                    if (c2301181EvZ == null || (function05 = c2301181EvZ.LJI) == null || (strInvoke = function05.invoke()) == null) {
                        C2301161EvX c2301161EvX3 = newSlideSlipAdapter.a.LIZLLL;
                        if (c2301161EvX3 != null && (function04 = c2301161EvX3.LJIIL) != null) {
                            strInvoke = function04.invoke();
                        } else {
                            strInvoke = null;
                        }
                    }
                    if (slipEffect instanceof C0UAZ) {
                        if (strInvoke == null) {
                            zAreEqual = true;
                        } else {
                            zAreEqual = false;
                        }
                    } else {
                        Effect effectLIZ = C2306291F9c.LIZ(slipEffect);
                        if (effectLIZ instanceof GenericTemplate) {
                            CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) effectLIZ).getGenericTemplateModel();
                            if (genericTemplateModel != null) {
                                template_id = genericTemplateModel.getTemplate_id();
                            }
                            zAreEqual = Intrinsics.areEqual(template_id, strInvoke);
                        } else {
                            zAreEqual = Intrinsics.areEqual(effectLIZ.getEffectId(), strInvoke);
                        }
                    }
                    info.setSelected(zAreEqual);
                    info.setClassName(Button.class.getName());
                }

                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final boolean performAccessibilityAction(View host, int i4, Bundle bundle) throws Resources.NotFoundException {
                    String strInvoke;
                    String string;
                    C2301171EvY c2301171EvY;
                    Function2<Integer, SlipEffect, String> function2;
                    Intrinsics.checkNotNullParameter(host, "host");
                    C2301161EvX c2301161EvX3 = this.a.a.LIZLLL;
                    if (c2301161EvX3 == null || (c2301171EvY = c2301161EvX3.LJIIIZ) == null || (function2 = c2301171EvY.LJ) == null || (strInvoke = function2.invoke(Integer.valueOf(holder.getAdapterPosition() + 1), data)) == null) {
                        strInvoke = "";
                    }
                    InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SlideSlipAdapter performAccessibilityAction: action = ");
                    sb.append(i4);
                    sb.append(", position = ");
                    sb.append(holder.getAdapterPosition());
                    sb.append(", maskAccessibilityDesc = ");
                    sb.append(strInvoke);
                    interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
                    if (i4 == 16) {
                        C1473905j4.LIZ(host, host.getContentDescription());
                    } else if (i4 == 64 && strInvoke.length() > 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        Resources resources = host.getResources();
                        if (resources != null) {
                            string = resources.getString(R.string.__res_0x7f118455, host.getContentDescription());
                        } else {
                            string = null;
                        }
                        sb2.append(string);
                        sb2.append(strInvoke);
                        C1473905j4.LIZ(host, StringBuilderCache.release(sb2));
                        return true;
                    }
                    return super.performAccessibilityAction(host, i4, bundle);
                }
            });
            if (data instanceof C0UAZ) {
                C2301161EvX c2301161EvX3 = this.a.LIZLLL;
                if ((c2301161EvX3 != null && (c2301031EvK = c2301161EvX3.LJIILIIL) != null && (function0 = c2301031EvK.LIZ) != null && function0.invoke().booleanValue()) || ((c2301161EvX = this.a.LIZLLL) != null && (anonymousClass1012 = c2301161EvX.LJIILL) != null && anonymousClass1012.LIZ)) {
                    Resources resources = view.getResources();
                    if (resources != null) {
                        name = resources.getString(R.string.__res_0x7f118454);
                    }
                } else {
                    Resources resources2 = view.getResources();
                    if (resources2 != null) {
                        name = resources2.getString(R.string.__res_0x7f118453);
                    }
                }
            } else {
                Effect effectLIZ = C2306291F9c.LIZ(data);
                if (effectLIZ instanceof GenericTemplate) {
                    CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) effectLIZ).getGenericTemplateModel();
                    if (genericTemplateModel == null || (name = genericTemplateModel.getTitle()) == null) {
                        name = "";
                    }
                } else {
                    name = effectLIZ.getName();
                }
            }
            view.setContentDescription(name);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NewSlideSlipAdapter(C2301191Eva slideConfig, Function2<? super Integer, ? super SlipEffect, Unit> onItemClickListener, Function1<? super Map<String, String>, Unit> mobSlideFirstScreenIconLoadSuccess, Function0<? extends AbstractC1390720mBX> function0) {
        Intrinsics.checkNotNullParameter(slideConfig, "slideConfig");
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        Intrinsics.checkNotNullParameter(mobSlideFirstScreenIconLoadSuccess, "mobSlideFirstScreenIconLoadSuccess");
        this.a = slideConfig;
        this.b = onItemClickListener;
        this.c = function0;
        this.d = new ArrayList();
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(mobSlideFirstScreenIconLoadSuccess, (Function1<? super Map<String, String>, Unit>) 413));
    }
}
