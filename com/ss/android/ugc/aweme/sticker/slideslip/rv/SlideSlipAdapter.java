package com.ss.android.ugc.aweme.sticker.slideslip.rv;

import X.AbstractC1390720mBX;
import X.AnonymousClass0541;
import X.C0QNC;
import X.C0UAZ;
import X.C1776660wE1;
import X.C1776670wE2;
import X.C2301241Evf;
import X.C2301291Evk;
import X.C2306291F9c;
import X.C2306341F9h;
import X.C2306351F9i;
import X.C707340Ri5;
import X.C761320Tmx;
import X.C772010UAa;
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
import com.ss.android.ugc.aweme.sticker.panel.StickerIconOptiConfig;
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
import kotlin.jvm.internal.ALambdaS277S0300000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes47.dex */
public final class SlideSlipAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final /* synthetic */ int n = 0;
    public final Function2<Integer, SlipEffect, Unit> a;
    public final Function0<Boolean> b;
    public final Function0<Boolean> c;
    public final StickerIconOptiConfig d;
    public final Function0<Boolean> e;
    public final Function0<Integer> f;
    public final Function2<Integer, SlipEffect, String> g;
    public final boolean h;
    public final boolean i;
    public final Function0<AbstractC1390720mBX> j;
    public final Function0<Integer> k;
    public final List<SlipEffect> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12830m;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.l).size();
    }

    public final int LLLLIL() {
        int i = 0;
        for (SlipEffect slipEffect : this.l) {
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
        if (i < ((ArrayList) this.l).size() && i >= 0) {
            return (SlipEffect) ((ArrayList) this.l).get(i);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i < 0 || i >= getItemCount()) {
            return 1;
        }
        if (((ArrayList) this.l).get(i) instanceof C772010UAa) {
            return 3;
        }
        if (!(((ArrayList) this.l).get(i) instanceof C2301291Evk)) {
            return 1;
        }
        return 2;
    }

    public final int LLLLL(SlipEffect slideEffect, boolean z) {
        Intrinsics.checkNotNullParameter(slideEffect, "slideEffect");
        if ((slideEffect instanceof SlipEffect.SlipHotEffect) && z) {
            List<SlipEffect> list = this.l;
            ArrayList arrayList = new ArrayList();
            for (SlipEffect slipEffect : list) {
                if (slipEffect instanceof SlipEffect.SlipHotEffect) {
                    arrayList.add(slipEffect);
                }
            }
            return arrayList.indexOf(slideEffect);
        }
        if ((slideEffect instanceof C2301241Evf) && z) {
            List<SlipEffect> list2 = this.l;
            ArrayList arrayList2 = new ArrayList();
            for (SlipEffect slipEffect2 : list2) {
                if (slipEffect2 instanceof C2301241Evf) {
                    arrayList2.add(slipEffect2);
                }
            }
            return CollectionsKt__ReversedViewsKt.asReversed(arrayList2).indexOf(slideEffect);
        }
        if ((slideEffect instanceof InterfaceC2301261Evh) && z) {
            List<SlipEffect> list3 = this.l;
            ArrayList arrayList3 = new ArrayList();
            for (SlipEffect slipEffect3 : list3) {
                if (slipEffect3 instanceof InterfaceC2301261Evh) {
                    arrayList3.add(slipEffect3);
                }
            }
            return CollectionsKt__ReversedViewsKt.asReversed(arrayList3).indexOf(slideEffect);
        }
        return ((ArrayList) this.l).indexOf(slideEffect);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 3) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
            if (this.f.invoke().intValue() > 0) {
                i2 = R.layout.__res_0x7f0d0295;
            } else {
                i2 = R.layout.__res_0x7f0d02b4;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i2, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new AnonymousClass0541(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        }
        if (i == 2) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d02b3, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
            return new C2306351F9i(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        }
        if (this.e.invoke().booleanValue()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d02b5, parent, false);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d02b6, parent, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C2306341F9h(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b, this.c, this.e.invoke().booleanValue(), (InterfaceC707370Ri8) this.f12830m.getValue(), this.d, this.h, this.i, this.j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(final RecyclerView.ViewHolder holder, int i) throws Resources.NotFoundException {
        Postprocessor c1776660wE1;
        AbstractC1390720mBX abstractC1390720mBXInvoke;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i >= 0 && i < getItemCount()) {
            final SlipEffect data = (SlipEffect) ((ArrayList) this.l).get(i);
            CharSequence name = null;
            if (holder instanceof C2306341F9h) {
                C2306341F9h c2306341F9h = (C2306341F9h) holder;
                c2306341F9h.getClass();
                Intrinsics.checkNotNullParameter(data, "data");
                SimpleDraweeView simpleDraweeViewH2 = c2306341F9h.h2();
                ViewGroup.LayoutParams layoutParams = c2306341F9h.h2().getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeViewH2, layoutParams);
                if (data instanceof SlipEffect.SlipUnusableEffect) {
                    ((View) c2306341F9h.j.getValue()).setVisibility(0);
                } else {
                    ((View) c2306341F9h.j.getValue()).setVisibility(8);
                }
                if (data instanceof SlipEffect.SlipAIResult) {
                    SlipEffect.SlipAIResult slipAIResult = (SlipEffect.SlipAIResult) data;
                    int i2 = C761320Tmx.LIZ[slipAIResult.getType().ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (slipAIResult.getImgPath() != null) {
                                String imgPath = slipAIResult.getImgPath();
                                Intrinsics.checkNotNull(imgPath);
                                if (StringsKt__StringsJVMKt.startsWith$default(imgPath, "/", false, 2, null)) {
                                    SimpleDraweeView simpleDraweeViewH22 = c2306341F9h.h2();
                                    Uri uriFromFile = Uri.fromFile(new File(slipAIResult.getImgPath()));
                                    if (slipAIResult.LJFF) {
                                        c1776660wE1 = new C1776670wE2();
                                    } else {
                                        c1776660wE1 = new C1776660wE1();
                                    }
                                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                                    Function0<AbstractC1390720mBX> function0 = c2306341F9h.h;
                                    if (function0 != null && (abstractC1390720mBXInvoke = function0.invoke()) != null) {
                                        abstractC1390720mBXInvoke.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "img_path"));
                                    } else {
                                        abstractC1390720mBXInvoke = null;
                                    }
                                    AVFrescoHelper.bindImage(simpleDraweeViewH22, uriFromFile, -1, -1, false, c1776660wE1, config, abstractC1390720mBXInvoke);
                                } else {
                                    c2306341F9h.j2(slipAIResult.getEffect(), true);
                                }
                            }
                        } else {
                            c2306341F9h.j2(slipAIResult.getEffect(), false);
                        }
                    } else {
                        c2306341F9h.h2().setActualImageResource(R.drawable.__res_0x7f0831c1);
                    }
                } else if (data instanceof C2301241Evf) {
                    C2301241Evf c2301241Evf = (C2301241Evf) data;
                    if (GenericTemplateExtKt.isGenericTemplate(c2301241Evf.LIZ)) {
                        c2306341F9h.i2(GenericTemplateExtKt.toGenericTemplate(c2301241Evf.LIZ));
                    } else {
                        c2306341F9h.j2(c2301241Evf.LIZ, true);
                    }
                } else if (data instanceof SlipEffect.SlipHotEffect) {
                    SlipEffect.SlipHotEffect slipHotEffect = (SlipEffect.SlipHotEffect) data;
                    if (GenericTemplateExtKt.isGenericTemplate(slipHotEffect.LIZ)) {
                        c2306341F9h.i2(GenericTemplateExtKt.toGenericTemplate(slipHotEffect.LIZ));
                    } else {
                        c2306341F9h.j2(slipHotEffect.LIZ, true);
                    }
                } else if (data instanceof C0QNC) {
                    c2306341F9h.j2(((C0QNC) data).getEffect(), true);
                } else if (data instanceof C0UAZ) {
                    int i3 = C707340Ri5.LIZIZ;
                    if (i3 > 0) {
                        C707340Ri5.LIZIZ = i3 - 1;
                    }
                    if (c2306341F9h.b.invoke().booleanValue()) {
                        c2306341F9h.h2().setActualImageResource(android.R.color.transparent);
                    } else if (c2306341F9h.c) {
                        SimpleDraweeView simpleDraweeViewH23 = c2306341F9h.h2();
                        ViewGroup.LayoutParams layoutParams2 = c2306341F9h.h2().getLayoutParams();
                        layoutParams2.width = (int) UIUtils.dip2Px(28.0f);
                        layoutParams2.height = (int) UIUtils.dip2Px(28.0f);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeViewH23, layoutParams2);
                        c2306341F9h.h2().setActualImageResource(R.drawable.__res_0x7f08071a);
                    } else {
                        SimpleDraweeView simpleDraweeViewH24 = c2306341F9h.h2();
                        ViewGroup.LayoutParams layoutParams3 = c2306341F9h.h2().getLayoutParams();
                        layoutParams3.width = (int) UIUtils.dip2Px(32.0f);
                        layoutParams3.height = (int) UIUtils.dip2Px(32.0f);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeViewH24, layoutParams3);
                        c2306341F9h.h2().setActualImageResource(R.drawable.__res_0x7f08071f);
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS16S0200000_2(holder, this, 1100));
            } else if (holder instanceof C2306351F9i) {
                ((C2306351F9i) holder).h2(data);
            } else if (holder instanceof AnonymousClass0541) {
                AnonymousClass0541 anonymousClass0541 = (AnonymousClass0541) holder;
                int itemCount = getItemCount();
                Function2<Integer, SlipEffect, Unit> onItemClickListener = this.a;
                anonymousClass0541.getClass();
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
                if (data instanceof C772010UAa) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(anonymousClass0541.itemView, new ACListenerS1S0301000_2(itemCount, onItemClickListener, anonymousClass0541, data, 15));
                }
            }
            View view = holder.itemView;
            view.setTag(data);
            if (CukaieManifest.LIZJ() && this.e.invoke().booleanValue()) {
                if (GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(C2306291F9c.LIZ(data))) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.z_n_res_0x7f0aab2c);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    }
                } else {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.z_n_res_0x7f0aab2c);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                    }
                }
            }
            ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: X.1ESR
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    if (this.a.k.invoke().intValue() == holder.getAdapterPosition()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    info.setSelected(z);
                    info.setClassName(Button.class.getName());
                }

                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final boolean performAccessibilityAction(View host, int i4, Bundle bundle) throws Resources.NotFoundException {
                    String string;
                    Intrinsics.checkNotNullParameter(host, "host");
                    String strInvoke = this.a.g.invoke(Integer.valueOf(holder.getAdapterPosition() + 1), data);
                    if (strInvoke == null) {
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
                if (this.e.invoke().booleanValue()) {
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
    public SlideSlipAdapter(Function2<? super Integer, ? super SlipEffect, Unit> onItemClickListener, Function0<Boolean> onStickerViewShow, Function0<Boolean> optimizeForbidIcon, boolean z, boolean z2, StickerIconOptiConfig iconConfig, Function0<Boolean> isNoteMode, Function0<Integer> expandMoreIndex, Function2<? super Integer, ? super SlipEffect, String> getMaskAccessibilityDesc, boolean z3, boolean z4, Function1<? super Map<String, String>, Unit> mobSlideFirstScreenIconLoadSuccess, Function2<? super String, ? super Boolean, Unit> mobSlideNoteTemplateIconLoadStart, Function2<? super String, ? super Boolean, Unit> mobSlideNoteTemplateIconLoadFinish, Function0<? extends AbstractC1390720mBX> function0, Function0<Integer> getCurrentSelectedIndex) {
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        Intrinsics.checkNotNullParameter(onStickerViewShow, "onStickerViewShow");
        Intrinsics.checkNotNullParameter(optimizeForbidIcon, "optimizeForbidIcon");
        Intrinsics.checkNotNullParameter(iconConfig, "iconConfig");
        Intrinsics.checkNotNullParameter(isNoteMode, "isNoteMode");
        Intrinsics.checkNotNullParameter(expandMoreIndex, "expandMoreIndex");
        Intrinsics.checkNotNullParameter(getMaskAccessibilityDesc, "getMaskAccessibilityDesc");
        Intrinsics.checkNotNullParameter(mobSlideFirstScreenIconLoadSuccess, "mobSlideFirstScreenIconLoadSuccess");
        Intrinsics.checkNotNullParameter(mobSlideNoteTemplateIconLoadStart, "mobSlideNoteTemplateIconLoadStart");
        Intrinsics.checkNotNullParameter(mobSlideNoteTemplateIconLoadFinish, "mobSlideNoteTemplateIconLoadFinish");
        Intrinsics.checkNotNullParameter(getCurrentSelectedIndex, "getCurrentSelectedIndex");
        this.a = onItemClickListener;
        this.b = onStickerViewShow;
        this.c = optimizeForbidIcon;
        this.d = iconConfig;
        this.e = isNoteMode;
        this.f = expandMoreIndex;
        this.g = getMaskAccessibilityDesc;
        this.h = z3;
        this.i = z4;
        this.j = function0;
        this.k = getCurrentSelectedIndex;
        this.l = new ArrayList();
        this.f12830m = LazyKt__LazyJVMKt.lazy(new ALambdaS277S0300000_2((Function1) mobSlideFirstScreenIconLoadSuccess, (Function1<? super Map<String, String>, Unit>) mobSlideNoteTemplateIconLoadStart, mobSlideNoteTemplateIconLoadFinish, (Function2<? super String, ? super Boolean, Unit>) 6));
    }
}
