package com.ss.android.ugc.aweme.tools.infini.cover.text;

import X.C08QO;
import X.C0U68;
import X.C1365670lX8;
import X.C1371030lfm;
import X.C1371050lfo;
import X.C1373670lk2;
import X.C1410405Xf;
import X.C1CUO;
import X.C693630R2o;
import X.C744450T2a;
import X.C770910U5u;
import X.InterfaceC1229990i0I;
import X.InterfaceC1324004zz;
import X.InterfaceC1371310lgE;
import X.InterfaceC1372180lhd;
import X.InterfaceC1410305Xe;
import X.InterfaceC950603gr;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean;
import com.ss.android.ugc.aweme.editSticker.text.view.ColorSelectLayout;
import com.ss.android.ugc.aweme.editSticker.text.view.TextFontDrawableConfig;
import com.ss.android.ugc.aweme.editSticker.text.view.TextFontTypeLayoutConfig;
import com.ss.android.ugc.aweme.editSticker.text.view.TextSelectFontStyleGridLayout;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextInputView;
import com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextRootScene;
import com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextTemplateAdapter;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS63S0301000_17;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes24.dex */
public final class CoverTextRootScene extends UIScene<C1371030lfm, C770910U5u> {
    public View a;
    public TextView b;
    public TextView c;
    public CoverTextInputDialog d;
    public View e;
    public ViewPager f;
    public RecyclerView g;
    public DuxTabLayout h;
    public DuxTabLayout.Tab i;
    public DuxTabLayout.Tab j;
    public DuxTabLayout.Tab k;
    public DuxTabLayout.Tab l;

    /* renamed from: m, reason: collision with root package name */
    public CoverTextInputView f13259m;
    public ImageView n;
    public TextView o;
    public TextView p;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13260t;
    public boolean u;
    public boolean v;
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 896));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 494));
    public final MutableLiveData<Integer> s = new MutableLiveData<>(-1);
    public final Map<Integer, InterfaceC950603gr> w = new HashMap();
    public final C0U68 x = new ViewTreeObserver.OnDrawListener() { // from class: X.0U68
        @Override // android.view.ViewTreeObserver.OnDrawListener
        public final void onDraw() {
            CoverTextRootScene coverTextRootScene = this.a;
            if (!coverTextRootScene.f13260t) {
                coverTextRootScene.f13260t = true;
                coverTextRootScene.getUiActions().LIZ.invoke();
            }
        }
    };
    public final C1371050lfo y = new InputFilter() { // from class: X.0lfo
        public long a;

        /* JADX WARN: Removed duplicated region for block: B:11:0x0041  */
        @Override // android.text.InputFilter
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.CharSequence filter(java.lang.CharSequence r11, int r12, int r13, android.text.Spanned r14, int r15, int r16) {
            /*
                r10 = this;
                java.lang.String r0 = "source"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextRootScene r0 = r10.b
                com.bytedance.als.ui.state.StateContainer r0 = r0.getUiStates()
                java.lang.Object r0 = r0.getState()
                X.0lfm r0 = (X.C1371030lfm) r0
                java.util.List<com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean> r1 = r0.LIZ
                r3 = 1
                if (r1 == 0) goto L41
                java.util.ArrayList r2 = new java.util.ArrayList
                r0 = 10
                int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
                r2.<init>(r0)
                java.util.Iterator r1 = r1.iterator()
            L25:
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L39
                java.lang.Object r0 = r1.next()
                com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean r0 = (com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean) r0
                java.lang.String r0 = r0.getContent()
                r2.add(r0)
                goto L25
            L39:
                boolean r0 = kotlin.collections.CollectionsKt.contains(r2, r11)
                if (r0 != r3) goto L41
                r0 = 1
                goto L42
            L41:
                r0 = 0
            L42:
                r9 = 0
                if (r0 == 0) goto L46
                return r9
            L46:
                com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextRootScene r0 = r10.b
                boolean r0 = r0.u
                if (r0 == 0) goto L4d
                return r9
            L4d:
                if (r14 == 0) goto L9f
                int r3 = r14.length()
            L53:
                long r7 = java.lang.System.currentTimeMillis()
                long r0 = r10.a
                r5 = 0
                int r4 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
                r2 = 20
                if (r4 == 0) goto L72
                long r7 = r7 - r0
                r4 = 2000(0x7d0, double:9.88E-321)
                int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
                if (r0 >= 0) goto L72
            L68:
                int r16 = r16 - r15
                int r3 = r3 - r16
                int r2 = r2 - r3
                java.lang.String r1 = ""
                if (r2 > 0) goto La1
                return r1
            L72:
                if (r13 <= 0) goto L68
                if (r3 >= r2) goto L78
                if (r13 < r2) goto L68
            L78:
                long r0 = java.lang.System.currentTimeMillis()
                r10.a = r0
                com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextRootScene r0 = r10.b
                android.content.Context r4 = r0.getSceneContext()
                com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextRootScene r0 = r10.b
                android.content.Context r1 = r0.getSceneContext()
                if (r1 == 0) goto L9d
                r0 = 2131827768(0x7f111c38, float:1.9288458E38)
                java.lang.String r0 = r1.getString(r0)
            L93:
                X.0QkT r0 = com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZJ(r4, r0)
                if (r0 == 0) goto L68
                r0.show()
                goto L68
            L9d:
                r0 = r9
                goto L93
            L9f:
                r3 = 0
                goto L53
            La1:
                int r13 = r13 - r12
                if (r2 >= r13) goto Lbb
                int r2 = r2 + r12
                int r0 = r2 + (-1)
                char r0 = r11.charAt(r0)
                boolean r0 = java.lang.Character.isHighSurrogate(r0)
                if (r0 == 0) goto Lb6
                int r2 = r2 + (-1)
                if (r2 != r12) goto Lb6
                return r1
            Lb6:
                java.lang.CharSequence r9 = r11.subSequence(r12, r2)
                return r9
            Lbb:
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1371050lfo.filter(java.lang.CharSequence, int, int, android.text.Spanned, int, int):java.lang.CharSequence");
        }
    };

    public final void LLJJIJIL() {
        CoverTextInputDialog coverTextInputDialog;
        CoverTextInputDialog coverTextInputDialog2 = this.d;
        if (coverTextInputDialog2 != null && coverTextInputDialog2.isShowing() && (coverTextInputDialog = this.d) != null) {
            coverTextInputDialog.dismiss();
        }
        CoverTextInputView coverTextInputView = this.f13259m;
        if (coverTextInputView != null) {
            coverTextInputView.clearFocus();
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        ViewTreeObserver viewTreeObserver;
        super.onDestroyView();
        ViewPager viewPager = this.f;
        if (viewPager != null && (viewTreeObserver = viewPager.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(viewTreeObserver, this.x);
        }
    }

    public final void showDialog() {
        CoverTextInputDialog coverTextInputDialog = this.d;
        if (coverTextInputDialog != null && coverTextInputDialog.isShowing()) {
            return;
        }
        CoverTextInputDialog coverTextInputDialog2 = this.d;
        if (coverTextInputDialog2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(coverTextInputDialog2);
        }
        CoverTextInputView coverTextInputView = this.f13259m;
        if (coverTextInputView != null) {
            coverTextInputView.requestFocus();
        }
        C1365670lX8.LIZJ(getSceneContext(), this.f13259m);
    }

    public final void LLJJJIL(boolean z) {
        CoverTextInputDialog coverTextInputDialog;
        View contentView;
        if (z) {
            CoverTextInputDialog coverTextInputDialog2 = this.d;
            if (coverTextInputDialog2 != null && coverTextInputDialog2.isShowing() && (coverTextInputDialog = this.d) != null && (contentView = coverTextInputDialog.getContentView()) != null) {
                contentView.setVisibility(0);
                return;
            }
            return;
        }
        LLJJIJIL();
    }

    public final String LLJJIJIIJIL(String str) {
        Resources resources;
        Context sceneContext = getSceneContext();
        if (sceneContext != null && (resources = sceneContext.getResources()) != null) {
            return resources.getString(R.string.__res_0x7f1126e3, str, "20");
        }
        return null;
    }

    public final void LLJJL(Boolean bool) {
        CoverTextInputDialog coverTextInputDialog;
        View contentView;
        CoverTextInputView coverTextInputView = this.f13259m;
        if (coverTextInputView != null) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                showDialog();
                CoverTextInputDialog coverTextInputDialog2 = this.d;
                if (coverTextInputDialog2 != null && coverTextInputDialog2.isShowing() && (coverTextInputDialog = this.d) != null && (contentView = coverTextInputDialog.getContentView()) != null) {
                    contentView.setVisibility(0);
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(bool, Boolean.FALSE)) {
                return;
            }
            LLJJIJIL();
            KeyboardUtils.dismissKeyboard(coverTextInputView);
        }
    }

    public final String LLJJJ(String inputString) {
        float fMeasureText;
        int iIntValue;
        TextPaint paint;
        TextPaint paint2;
        Intrinsics.checkNotNullParameter(inputString, "inputString");
        int iIntValue2 = 0;
        if (inputString.length() == 0) {
            return inputString;
        }
        String str = (String) CollectionsKt___CollectionsKt.last(StringsKt__StringsKt.split$default((CharSequence) inputString, new String[]{"\n"}, false, 0, 6, (Object) null));
        TextView textView = this.p;
        if (textView != null && (paint2 = textView.getPaint()) != null) {
            fMeasureText = paint2.measureText(str);
        } else {
            fMeasureText = 0.0f;
        }
        if (fMeasureText <= ((Number) this.r.getValue()).floatValue() || str.length() == 0) {
            return inputString;
        }
        TextView textView2 = this.p;
        Integer numValueOf = null;
        if (textView2 != null && (paint = textView2.getPaint()) != null) {
            numValueOf = Integer.valueOf(paint.breakText(inputString, true, ((Number) this.r.getValue()).floatValue(), null));
        }
        StringBuilder sb = StringBuilderCache.get();
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 0;
        }
        String strSubstring = inputString.substring(0, iIntValue);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        sb.append('\n');
        if (numValueOf != null) {
            iIntValue2 = numValueOf.intValue();
        }
        String strSubstring2 = inputString.substring(iIntValue2);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        sb.append(strSubstring2);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0U65] */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.0U66] */
    /* JADX WARN: Type inference failed for: r7v3, types: [X.05Xl] */
    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        final TextStickerEditText.FillMode fillModePeekContent;
        final Integer numPeekContent;
        final Integer numPeekContent2;
        RecyclerView recyclerView;
        boolean z;
        List list;
        List<String> arrayList;
        Resources resources;
        String[] stringArray;
        CoverTextInputView coverTextInputView;
        ImageView imageView;
        TextView textView;
        String string;
        Editable text;
        String string2;
        Editable text2;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Map<Integer, InterfaceC950603gr> map = this.w;
        final ALambdaS860S0100000_29 aLambdaS860S0100000_29 = new ALambdaS860S0100000_29(this, 894);
        final MutableLiveData<Integer> selectPosition = this.s;
        final ?? r3 = new C08QO() { // from class: X.0U65
            @Override // X.C08QO
            public final void LIZ(int i, Effect item) {
                Intrinsics.checkNotNullParameter(item, "item");
                Integer value = this.LIZ.s.getValue();
                if (value != null && value.intValue() == i) {
                    this.LIZ.s.postValue(-1);
                } else {
                    this.LIZ.s.postValue(Integer.valueOf(i));
                }
                this.LIZ.getUiActions().LIZLLL.invoke(item);
                NoteMobUtils.LJIJI(this.LIZ.getUiActions().LJI.invoke().booleanValue(), this.LIZ.getUiActions().LJIIIZ.invoke(), this.LIZ.getUiActions().LJIIIIZZ.invoke(), this.LIZ.getUiActions().LJIIJJI);
            }
        };
        final ALambdaS849S0100000_18 aLambdaS849S0100000_18 = new ALambdaS849S0100000_18(this, 495);
        Intrinsics.checkNotNullParameter(selectPosition, "selectPosition");
        ((HashMap) map).put(0, new InterfaceC950603gr() { // from class: X.0UB3
            @Override // X.InterfaceC950603gr
            public final View createView(Context context) throws Throwable {
                Intrinsics.checkNotNullParameter(context, "context");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0ab9, null, false);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0eg_res_0x7f0aac18);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTag("textTemplateLoading");
                DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0ef_res_0x7f0aac17);
                DmtStatusView.Builder builder = new DmtStatusView.Builder(context);
                builder.useDefaultLoadingView();
                dmtStatusView.setBuilder(builder);
                dmtStatusView.showLoading();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fda);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setTag("textTemplateErrorView");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fdc), new ACListenerS40S0100000_2(aLambdaS849S0100000_18, 4250));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fdb);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                RecyclerView recyclerView2 = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                recyclerView2.setLayoutManager(new GridLayoutManager(context, 4, 1, false));
                recyclerView2.addItemDecoration(new C772230UAw(4));
                CoverTextTemplateAdapter coverTextTemplateAdapter = new CoverTextTemplateAdapter(selectPosition, r3);
                List<Effect> listInvoke = aLambdaS860S0100000_29.invoke();
                if (listInvoke != null && (!listInvoke.isEmpty())) {
                    coverTextTemplateAdapter.LLLLIL(listInvoke, false);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                }
                recyclerView2.setAdapter(coverTextTemplateAdapter);
                recyclerView2.setTag("textTemplate");
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        });
        Map<Integer, InterfaceC950603gr> map2 = this.w;
        C693630R2o<TextStickerEditText.FillMode> c693630R2o = getUiStates().getState().LJFF;
        if (c693630R2o != null) {
            fillModePeekContent = c693630R2o.peekContent();
        } else {
            fillModePeekContent = null;
        }
        C693630R2o<Integer> c693630R2o2 = getUiStates().getState().LJI;
        if (c693630R2o2 != null) {
            numPeekContent = c693630R2o2.peekContent();
        } else {
            numPeekContent = null;
        }
        C693630R2o<Integer> c693630R2o3 = getUiStates().getState().LJII;
        if (c693630R2o3 != null) {
            numPeekContent2 = c693630R2o3.peekContent();
        } else {
            numPeekContent2 = null;
        }
        final Drawable drawable = (Drawable) this.q.getValue();
        final ALambdaS955S0100000_18 aLambdaS955S0100000_18 = new ALambdaS955S0100000_18(this, 29);
        final ALambdaS955S0100000_18 aLambdaS955S0100000_182 = new ALambdaS955S0100000_18(this, 30);
        final ALambdaS902S0100000_18 aLambdaS902S0100000_18 = new ALambdaS902S0100000_18(this, 542);
        ((HashMap) map2).put(1, new InterfaceC950603gr() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTitleViewCreator$getTextStyleView$1
            @Override // X.InterfaceC950603gr
            public final View createView(Context context) throws Throwable {
                Intrinsics.checkNotNullParameter(context, "context");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0ab8, null, false);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xz2);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                linearLayout.setTag("tag_text_model_view");
                Drawable drawable2 = drawable;
                Function2<Integer, TextStickerEditText.FillMode, Unit> function2 = aLambdaS955S0100000_18;
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    C1373670lk2.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, i), 300, new ALambdaS63S0301000_17(i, (int) linearLayout, (LinearLayout) drawable2, (Drawable) function2, (Function2<? super Integer, ? super TextStickerEditText.FillMode, Unit>) 4));
                }
                TextStickerEditText.FillMode fillMode = fillModePeekContent;
                if (fillMode != null) {
                    C744450T2a.LIZIZ(fillMode, linearLayout, drawable);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ajn);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                LinearLayout linearLayout2 = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                linearLayout2.setTag("tag_text_align_view");
                Drawable drawable3 = drawable;
                Function2<Integer, Integer, Unit> function22 = aLambdaS955S0100000_182;
                int childCount2 = linearLayout2.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    C1373670lk2.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout2, i2), 300, new ALambdaS63S0301000_17(i2, (int) linearLayout2, (LinearLayout) drawable3, (Drawable) function22, (Function2<? super Integer, ? super TextStickerEditText.FillMode, Unit>) 5));
                }
                Integer num = numPeekContent;
                if (num != null) {
                    C744450T2a.LIZ(num.intValue(), linearLayout2, drawable);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.d7__res_0x7f0a1f80);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                ColorSelectLayout colorSelectLayout = (ColorSelectLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                colorSelectLayout.setTag("tag_text_color_view");
                final Function1<Integer, Unit> function1 = aLambdaS902S0100000_18;
                colorSelectLayout.setColorChangeListener(new InterfaceC1372180lhd() { // from class: X.0QbM
                    @Override // X.InterfaceC1372180lhd
                    public final void LIZ(int i3) {
                        function1.invoke(Integer.valueOf(i3));
                    }
                });
                Integer num2 = numPeekContent2;
                if (num2 != null) {
                    colorSelectLayout.setSelectColorView(num2.intValue());
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        });
        Map<Integer, InterfaceC950603gr> map3 = this.w;
        final ?? r32 = new InterfaceC1371310lgE() { // from class: X.0U66
            @Override // X.InterfaceC1371310lgE
            public final void LIZ(C1371380lgL c1371380lgL) {
                C0T36.LJIIIIZZ().LJIJ(6, c1371380lgL.LJ);
                CoverTextRootScene coverTextRootScene = this.LIZ;
                Intrinsics.checkNotNull(c1371380lgL);
                coverTextRootScene.getUiActions().LIZJ.invoke(null, null, null, c1371380lgL.LJ);
                boolean zBooleanValue = coverTextRootScene.getUiActions().LJI.invoke().booleanValue();
                String strInvoke = coverTextRootScene.getUiActions().LJIIIZ.invoke();
                String strInvoke2 = coverTextRootScene.getUiActions().LJIIIIZZ.invoke();
                String fontName = c1371380lgL.LIZ;
                Intrinsics.checkNotNullExpressionValue(fontName, "fontName");
                NoteMobUtils.LJJJ(zBooleanValue, strInvoke, strInvoke2, fontName, coverTextRootScene.getUiActions().LJIIJJI);
            }
        };
        ((HashMap) map3).put(2, new InterfaceC950603gr() { // from class: X.0T2b
            @Override // X.InterfaceC950603gr
            public final View createView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0624e9);
                TextFontTypeLayoutConfig textFontTypeLayoutConfig = new TextFontTypeLayoutConfig(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), new TextFontDrawableConfig(-1, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), iRoundToInt, -1), new TextFontDrawableConfig(0, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, 0, iRoundToInt, -1), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                TextSelectFontStyleGridLayout textSelectFontStyleGridLayout = new TextSelectFontStyleGridLayout(context, null, 6, 2);
                textSelectFontStyleGridLayout.setFontUIConfig(textFontTypeLayoutConfig);
                textSelectFontStyleGridLayout.LIZJ(C0T36.LJIIIIZZ().LJI());
                textSelectFontStyleGridLayout.setTag("tag_font_view");
                textSelectFontStyleGridLayout.setClickFontStyleListener(r32);
                return textSelectFontStyleGridLayout;
            }
        });
        Map<Integer, InterfaceC950603gr> map4 = this.w;
        final ALambdaS860S0100000_29 aLambdaS860S0100000_292 = new ALambdaS860S0100000_29(this, 895);
        final ?? r7 = new InterfaceC1410305Xe() { // from class: X.05Xl
            @Override // X.InterfaceC1410305Xe
            public final void LJIILL(int i, String text3) {
                Intrinsics.checkNotNullParameter(text3, "text");
                CoverTextInputView coverTextInputView2 = this.LIZ.f13259m;
                if (coverTextInputView2 != null) {
                    coverTextInputView2.setText(text3);
                }
                this.LIZ.getUiActions().LJFF.invoke(Integer.valueOf(i), text3);
            }
        };
        final AFLambdaS327S0000000_29 retryFunc = AFLambdaS327S0000000_29.get$arr$(643);
        Intrinsics.checkNotNullParameter(retryFunc, "retryFunc");
        ((HashMap) map4).put(3, new InterfaceC950603gr() { // from class: X.05Xd
            @Override // X.InterfaceC950603gr
            public final View createView(Context context) throws Throwable {
                Intrinsics.checkNotNullParameter(context, "context");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0ab1, null, false);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vm1);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTag("recommendTitleLoading");
                DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z_u_res_0x7f0aab33);
                DmtStatusView.Builder builder = new DmtStatusView.Builder(context);
                builder.useDefaultLoadingView();
                dmtStatusView.setBuilder(builder);
                dmtStatusView.showLoading();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fcw);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setTag("recommendErrorView");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fcx), new ACListenerS40S0100000_2(retryFunc, 4249));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fcy);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                RecyclerView recyclerView2 = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                recyclerView2.setLayoutManager(new GridLayoutManager(context, 2, 1, false));
                recyclerView2.addItemDecoration(new C772230UAw(2));
                C1410405Xf c1410405Xf = new C1410405Xf(r7, 1);
                List<RecCoverTitleBean> listInvoke = aLambdaS860S0100000_292.invoke();
                if (listInvoke != null && (!listInvoke.isEmpty())) {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listInvoke, 10));
                    Iterator<T> it = listInvoke.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((RecCoverTitleBean) it.next()).getContent());
                    }
                    c1410405Xf.LLLLIL(arrayList2, false);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                }
                recyclerView2.setAdapter(c1410405Xf);
                recyclerView2.setTag("recommendTitle");
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        });
        this.a = findViewById(R.id.fdh);
        ViewPager viewPager = (ViewPager) findViewById(R.id.fdd);
        this.f = viewPager;
        if (viewPager != null) {
            final Map<Integer, InterfaceC950603gr> map5 = this.w;
            viewPager.setAdapter(new PagerAdapter(map5) { // from class: X.03gq
                public final Map<Integer, InterfaceC950603gr> a;
                public final HashMap<Integer, View> b;

                @Override // androidx.viewpager.widget.PagerAdapter
                public final boolean isViewFromObject(View view2, Object object) {
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(object, "object");
                    return view2 == object;
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final int getCount() {
                    return this.a.size();
                }

                {
                    Intrinsics.checkNotNullParameter(map5, "viewsCreator");
                    this.a = map5;
                    this.b = new HashMap<>();
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final Object instantiateItem(ViewGroup container, int i) {
                    ViewParent parent;
                    ViewGroup viewGroup;
                    Intrinsics.checkNotNullParameter(container, "container");
                    View viewCreateView = null;
                    if (this.b.get(Integer.valueOf(i)) != null) {
                        viewCreateView = this.b.get(Integer.valueOf(i));
                    } else {
                        InterfaceC950603gr interfaceC950603gr = this.a.get(Integer.valueOf(i));
                        if (interfaceC950603gr != null) {
                            Context context = container.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            viewCreateView = interfaceC950603gr.createView(context);
                        }
                        Integer numValueOf = Integer.valueOf(i);
                        HashMap<Integer, View> map6 = this.b;
                        Intrinsics.checkNotNull(viewCreateView);
                        map6.put(numValueOf, viewCreateView);
                    }
                    if (viewCreateView != null && (parent = viewCreateView.getParent()) != null && (parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCreateView);
                    }
                    container.addView(viewCreateView);
                    Intrinsics.checkNotNull(viewCreateView);
                    return viewCreateView;
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final void destroyItem(ViewGroup container, int i, Object object) {
                    Intrinsics.checkNotNullParameter(container, "container");
                    Intrinsics.checkNotNullParameter(object, "object");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) object);
                }
            });
        }
        ViewPager viewPager2 = this.f;
        if (viewPager2 != null) {
            viewPager2.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0lfj
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    CoverTextTemplateAdapter coverTextTemplateAdapter;
                    RecyclerView recyclerView2;
                    C1371290lgC c1371290lgC;
                    C1371290lgC c1371290lgC2;
                    C1410405Xf c1410405Xf;
                    RecyclerView recyclerView3;
                    CoverTextRootScene coverTextRootScene = this.a;
                    DuxTabLayout duxTabLayout = coverTextRootScene.h;
                    if (duxTabLayout != null) {
                        DuxTabLayout.Tab tabLJIIJ = duxTabLayout.LJIIJ(i);
                        if (!Intrinsics.areEqual(coverTextRootScene.l, tabLJIIJ) && tabLJIIJ != null) {
                            tabLJIIJ.LIZ();
                        }
                    }
                    CoverTextRootScene coverTextRootScene2 = this.a;
                    coverTextRootScene2.getClass();
                    RecyclerView.Adapter adapter = null;
                    if (i != 0) {
                        if (i != 2) {
                            if (i == 3) {
                                ViewPager viewPager3 = coverTextRootScene2.f;
                                if (viewPager3 != null && (recyclerView3 = (RecyclerView) viewPager3.findViewWithTag("recommendTitle")) != null) {
                                    adapter = recyclerView3.getAdapter();
                                }
                                if ((adapter instanceof C1410405Xf) && (c1410405Xf = (C1410405Xf) adapter) != null && c1410405Xf.d) {
                                    c1410405Xf.d = false;
                                    c1410405Xf.notifyDataSetChanged();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (C0T36.LJIIIIZZ().LJIIL(6)) {
                            ViewPager viewPager4 = coverTextRootScene2.f;
                            if (viewPager4 == null || (c1371290lgC2 = (C1371290lgC) viewPager4.findViewWithTag("tag_font_view")) == null) {
                                return;
                            }
                            c1371290lgC2.LJ();
                            return;
                        }
                        if (!coverTextRootScene2.v) {
                            return;
                        }
                        coverTextRootScene2.v = false;
                        ViewPager viewPager5 = coverTextRootScene2.f;
                        if (viewPager5 == null || (c1371290lgC = (C1371290lgC) viewPager5.findViewWithTag("tag_font_view")) == null) {
                            return;
                        }
                        c1371290lgC.LJFF();
                        return;
                    }
                    ViewPager viewPager6 = coverTextRootScene2.f;
                    if (viewPager6 != null && (recyclerView2 = (RecyclerView) viewPager6.findViewWithTag("textTemplate")) != null) {
                        adapter = recyclerView2.getAdapter();
                    }
                    if (!(adapter instanceof CoverTextTemplateAdapter) || (coverTextTemplateAdapter = (CoverTextTemplateAdapter) adapter) == null || !coverTextTemplateAdapter.d) {
                        return;
                    }
                    coverTextTemplateAdapter.d = false;
                    coverTextTemplateAdapter.notifyDataSetChanged();
                }
            });
        }
        this.e = LayoutInflater.from(getView().getContext()).inflate(R.layout.__res_0x7f0d1d2c, (ViewGroup) null);
        ViewPager viewPager3 = this.f;
        if (viewPager3 != null && (viewTreeObserver = viewPager3.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewTreeObserver, this.x);
        }
        View view2 = this.e;
        if (view2 != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0pz_res_0x7f0aade7);
        } else {
            recyclerView = null;
        }
        this.g = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getSceneContext(), 0, false));
        }
        RecyclerView recyclerView2 = this.g;
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05V7
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view3, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view3, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (parent.getChildAdapterPosition(view3) != 0) {
                        outRect.left = 8;
                    }
                    outRect.right = 8;
                }
            });
        }
        C1410405Xf c1410405Xf = new C1410405Xf(new InterfaceC1410305Xe() { // from class: X.05Xk
            @Override // X.InterfaceC1410305Xe
            public final void LJIILL(int i, String text3) {
                Intrinsics.checkNotNullParameter(text3, "text");
                CoverTextInputView coverTextInputView2 = this.LIZ.f13259m;
                if (coverTextInputView2 != null) {
                    coverTextInputView2.setText(text3);
                }
            }
        }, 2);
        if (getUiStates().getState().LIZ != null && (!r0.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            List<RecCoverTitleBean> list2 = getUiStates().getState().LIZ;
            Intrinsics.checkNotNull(list2);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(((RecCoverTitleBean) it.next()).getContent());
            }
            c1410405Xf.LLLLIL(arrayList2, false);
        } else {
            c1410405Xf.e = true;
            Context sceneContext = getSceneContext();
            if (sceneContext != null && (resources = sceneContext.getResources()) != null && (stringArray = resources.getStringArray(R.array.__res_0x7f030015)) != null) {
                list = ArraysKt___ArraysKt.toList(stringArray);
            } else {
                list = null;
            }
            Collections.shuffle(list);
            if (list == null || (arrayList = list.subList(0, 10)) == null) {
                arrayList = new ArrayList<>();
            }
            c1410405Xf.LLLLIL(arrayList, false);
        }
        RecyclerView recyclerView3 = this.g;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(c1410405Xf);
        }
        View view3 = this.e;
        if (view3 != null) {
            coverTextInputView = (CoverTextInputView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.fdg);
        } else {
            coverTextInputView = null;
        }
        this.f13259m = coverTextInputView;
        View view4 = this.e;
        if (view4 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.fdj);
        } else {
            imageView = null;
        }
        this.n = imageView;
        View view5 = this.e;
        if (view5 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.fdi);
        } else {
            textView = null;
        }
        this.o = textView;
        if (textView != null) {
            CoverTextInputView coverTextInputView2 = this.f13259m;
            if (coverTextInputView2 != null && (text2 = coverTextInputView2.getText()) != null) {
                string2 = Integer.valueOf(text2.length()).toString();
            } else {
                string2 = null;
            }
            textView.setText(LLJJIJIIJIL(string2));
        }
        CoverTextInputView coverTextInputView3 = this.f13259m;
        if (coverTextInputView3 != null) {
            coverTextInputView3.addTextChangedListener(new TextWatcher() { // from class: X.0lfl
                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    String string3;
                    String string4;
                    CharSequence hint;
                    CoverTextInputView coverTextInputView4;
                    int paddingStart;
                    int paddingRight;
                    float fMeasureText;
                    float fMeasureText2;
                    TextPaint paint;
                    TextPaint paint2;
                    int selectionStart;
                    CoverTextRootScene coverTextRootScene = this.a;
                    Integer numValueOf = null;
                    if (charSequence != null) {
                        string3 = Integer.valueOf(charSequence.length()).toString();
                    } else {
                        string3 = null;
                    }
                    String strLLJJIJIIJIL = coverTextRootScene.LLJJIJIIJIL(string3);
                    TextView textView2 = this.a.o;
                    if (textView2 != null) {
                        textView2.setText(strLLJJIJIIJIL);
                    }
                    TextView textView3 = this.a.c;
                    if (textView3 != null) {
                        textView3.setText(strLLJJIJIIJIL);
                    }
                    if (charSequence != null && charSequence.length() > 0) {
                        Intrinsics.checkNotNull(charSequence);
                        string4 = charSequence.toString();
                    } else {
                        CoverTextInputView coverTextInputView5 = this.a.f13259m;
                        if (coverTextInputView5 == null || (hint = coverTextInputView5.getHint()) == null || (string4 = hint.toString()) == null) {
                            string4 = "";
                        }
                    }
                    CoverTextRootScene coverTextRootScene2 = this.a;
                    if (!coverTextRootScene2.u) {
                        if (charSequence != null && charSequence.length() > 0) {
                            Function4<String, String, Integer, Integer, Unit> function4 = this.a.getUiActions().LIZIZ;
                            String strLLJJJ = this.a.LLJJJ(string4);
                            CoverTextRootScene coverTextRootScene3 = this.a;
                            CoverTextInputView coverTextInputView6 = coverTextRootScene3.f13259m;
                            if (coverTextInputView6 != null) {
                                selectionStart = coverTextInputView6.getSelectionStart();
                            } else {
                                selectionStart = 0;
                            }
                            coverTextRootScene3.getClass();
                            int i4 = i3 - i2;
                            if (i4 >= 0) {
                                selectionStart -= i3;
                            }
                            Integer numValueOf2 = Integer.valueOf(selectionStart);
                            this.a.getClass();
                            function4.invoke(string4, strLLJJJ, numValueOf2, Integer.valueOf(i4));
                        } else {
                            this.a.getUiActions().LIZIZ.invoke(string4, this.a.LLJJJ(string4), null, null);
                        }
                    } else {
                        coverTextRootScene2.getUiActions().LJIIJ.invoke(string4);
                    }
                    CoverTextRootScene coverTextRootScene4 = this.a;
                    CoverTextInputView coverTextInputView7 = coverTextRootScene4.f13259m;
                    if (coverTextInputView7 != null && Integer.valueOf(coverTextInputView7.getWidth()) != null && ((coverTextInputView4 = coverTextRootScene4.f13259m) == null || coverTextInputView4.getWidth() != 0)) {
                        CoverTextInputView coverTextInputView8 = coverTextRootScene4.f13259m;
                        if (coverTextInputView8 != null) {
                            numValueOf = Integer.valueOf(coverTextInputView8.getWidth());
                        }
                        Intrinsics.checkNotNull(numValueOf);
                        int iIntValue = numValueOf.intValue();
                        CoverTextInputView coverTextInputView9 = coverTextRootScene4.f13259m;
                        if (coverTextInputView9 != null) {
                            paddingStart = coverTextInputView9.getPaddingStart();
                        } else {
                            paddingStart = 0;
                        }
                        int i5 = iIntValue - paddingStart;
                        CoverTextInputView coverTextInputView10 = coverTextRootScene4.f13259m;
                        if (coverTextInputView10 != null) {
                            paddingRight = coverTextInputView10.getPaddingRight();
                        } else {
                            paddingRight = 0;
                        }
                        int i6 = i5 - paddingRight;
                        TextView textView4 = coverTextRootScene4.p;
                        float f = 15.0f;
                        if (textView4 != null) {
                            textView4.setTextSize(1, 15.0f);
                        }
                        TextView textView5 = coverTextRootScene4.p;
                        if (textView5 != null && (paint2 = textView5.getPaint()) != null) {
                            fMeasureText = paint2.measureText(string4);
                        } else {
                            fMeasureText = 0.0f;
                        }
                        float f2 = i6;
                        if (fMeasureText <= f2) {
                            TextView textView6 = coverTextRootScene4.b;
                            if (textView6 != null) {
                                textView6.setTextSize(1, 15.0f);
                            }
                            CoverTextInputView coverTextInputView11 = coverTextRootScene4.f13259m;
                            if (coverTextInputView11 != null) {
                                coverTextInputView11.setTextSize(1, 15.0f);
                            }
                        } else {
                            while (true) {
                                TextView textView7 = coverTextRootScene4.p;
                                if (textView7 != null && (paint = textView7.getPaint()) != null) {
                                    fMeasureText2 = paint.measureText(string4);
                                } else {
                                    fMeasureText2 = 0.0f;
                                }
                                if (fMeasureText2 <= f2) {
                                    break;
                                }
                                f -= 1.0f;
                                TextView textView8 = coverTextRootScene4.p;
                                if (textView8 != null) {
                                    textView8.setTextSize(1, f);
                                }
                            }
                            TextView textView9 = coverTextRootScene4.b;
                            if (textView9 != null) {
                                textView9.setTextSize(1, f);
                            }
                            CoverTextInputView coverTextInputView12 = coverTextRootScene4.f13259m;
                            if (coverTextInputView12 != null) {
                                coverTextInputView12.setTextSize(1, f);
                            }
                        }
                        TextView textView10 = coverTextRootScene4.p;
                        if (textView10 != null) {
                            textView10.setTextSize(1, 18.0f);
                        }
                    }
                    TextView textView11 = this.a.b;
                    if (textView11 != null) {
                        textView11.setText(string4);
                    }
                    if (charSequence != null && charSequence.length() == 0) {
                        CoverTextInputView coverTextInputView13 = this.a.f13259m;
                        if (coverTextInputView13 != null) {
                            int currentHintTextColor = coverTextInputView13.getCurrentHintTextColor();
                            TextView textView12 = this.a.b;
                            if (textView12 != null) {
                                textView12.setTextColor(currentHintTextColor);
                            }
                        }
                    } else {
                        CoverTextInputView coverTextInputView14 = this.a.f13259m;
                        if (coverTextInputView14 != null) {
                            int currentTextColor = coverTextInputView14.getCurrentTextColor();
                            TextView textView13 = this.a.b;
                            if (textView13 != null) {
                                textView13.setTextColor(currentTextColor);
                            }
                        }
                    }
                    this.a.u = false;
                }
            });
        }
        CoverTextInputView coverTextInputView4 = this.f13259m;
        if (coverTextInputView4 != null) {
            coverTextInputView4.setFilters(new C1371050lfo[]{this.y});
        }
        if (getSceneContext() != null && this.e != null) {
            Context sceneContext2 = getSceneContext();
            Intrinsics.checkNotNull(sceneContext2);
            View view6 = this.e;
            Intrinsics.checkNotNull(view6);
            this.d = new CoverTextInputDialog(sceneContext2, view6, new ALambdaS833S0100000_2(this, 433));
        }
        CoverTextInputView coverTextInputView5 = this.f13259m;
        if (coverTextInputView5 != null) {
            coverTextInputView5.setListener(new InterfaceC1324004zz() { // from class: X.0500
                @Override // X.InterfaceC1324004zz
                public void onEvent() {
                    this.LIZ.LLJJIJIL();
                }
            });
        }
        this.b = (TextView) findViewById(R.id.h6q);
        TextView textView2 = (TextView) findViewById(R.id.h6r);
        this.c = textView2;
        if (textView2 != null) {
            CoverTextInputView coverTextInputView6 = this.f13259m;
            if (coverTextInputView6 != null && (text = coverTextInputView6.getText()) != null) {
                string = Integer.valueOf(text.length()).toString();
            } else {
                string = null;
            }
            textView2.setText(LLJJIJIIJIL(string));
        }
        TextView textView3 = this.b;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(this, 4247));
        }
        ImageView imageView2 = this.n;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(this, 4248));
        }
        TextView textView4 = new TextView(getActivity());
        this.p = textView4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView4, new ViewGroup.LayoutParams((int) ((Number) this.r.getValue()).floatValue(), -2));
        TextView textView5 = this.p;
        if (textView5 != null) {
            textView5.setTextSize(1, 18.0f);
        }
        TextView textView6 = this.p;
        if (textView6 != null) {
            textView6.setSingleLine(false);
        }
        TextView textView7 = this.p;
        if (textView7 != null) {
            textView7.setEllipsize(null);
        }
        DuxTabLayout duxTabLayout = (DuxTabLayout) findViewById(R.id.icf);
        this.h = duxTabLayout;
        if (duxTabLayout != null) {
            duxTabLayout.setTabTextSize(UIUtils.dip2Px(getView().getContext(), 14.0f));
            DuxTabLayout.Tab tabLJIIJJI = duxTabLayout.LJIIJJI(-1);
            tabLJIIJJI.LIZIZ(R.string.__res_0x7f118afb);
            duxTabLayout.LIZJ(tabLJIIJJI, 0, true);
            this.i = tabLJIIJJI;
            DuxTabLayout.Tab tabLJIIJJI2 = duxTabLayout.LJIIJJI(-1);
            tabLJIIJJI2.LIZIZ(R.string.__res_0x7f118afa);
            duxTabLayout.LIZJ(tabLJIIJJI2, 1, false);
            this.j = tabLJIIJJI2;
            DuxTabLayout.Tab tabLJIIJJI3 = duxTabLayout.LJIIJJI(-1);
            tabLJIIJJI3.LIZIZ(R.string.__res_0x7f118aeb);
            duxTabLayout.LIZJ(tabLJIIJJI3, 2, false);
            this.k = tabLJIIJJI3;
            duxTabLayout.setOnTabClickListener(new InterfaceC1229990i0I() { // from class: X.0lfk
                @Override // X.InterfaceC1229990i0I
                public final void LIZ(DuxTabLayout.Tab tab) {
                    if (!Intrinsics.areEqual(this.LIZ.l, tab) && tab != null) {
                        tab.LIZ();
                    }
                }
            });
            duxTabLayout.LIZIZ(new C1CUO() { // from class: X.0U67
                @Override // X.C1CUO
                public final void LIZ(DuxTabLayout.Tab tab) {
                    Intrinsics.checkNotNullParameter(tab, "tab");
                }

                @Override // X.C1CUO
                public final void LIZIZ(DuxTabLayout.Tab tab) {
                    Intrinsics.checkNotNullParameter(tab, "tab");
                }

                @Override // X.C1CUO
                public final void LIZJ(DuxTabLayout.Tab tab) throws Resources.NotFoundException {
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    CoverTextRootScene coverTextRootScene = this.LIZ;
                    coverTextRootScene.l = tab;
                    ViewPager viewPager4 = coverTextRootScene.f;
                    boolean z2 = false;
                    if (viewPager4 != null) {
                        viewPager4.setCurrentItem(tab.getPosition());
                    }
                    Function1<Boolean, Unit> function1 = coverTextRootScene.getUiActions().LJ;
                    ViewPager viewPager5 = coverTextRootScene.f;
                    if (viewPager5 != null && viewPager5.getCurrentItem() == 1) {
                        z2 = true;
                    }
                    function1.invoke(Boolean.valueOf(!z2));
                    DuxTabLayout.Tab tab2 = coverTextRootScene.l;
                    if (Intrinsics.areEqual(tab2, coverTextRootScene.i)) {
                        NoteMobUtils.LJIJJ(coverTextRootScene.getUiActions().LJI.invoke().booleanValue(), coverTextRootScene.getUiActions().LJIIIZ.invoke(), coverTextRootScene.getUiActions().LJIIIIZZ.invoke(), coverTextRootScene.getUiActions().LJIIJJI);
                    } else if (Intrinsics.areEqual(tab2, coverTextRootScene.j)) {
                        NoteMobUtils.LJIJ(coverTextRootScene.getUiActions().LJI.invoke().booleanValue(), coverTextRootScene.getUiActions().LJIIIZ.invoke(), coverTextRootScene.getUiActions().LJIIIIZZ.invoke(), coverTextRootScene.getUiActions().LJIIJJI);
                    } else {
                        if (!Intrinsics.areEqual(tab2, coverTextRootScene.k)) {
                            return;
                        }
                        NoteMobUtils.LJIIZILJ(coverTextRootScene.getUiActions().LJI.invoke().booleanValue(), coverTextRootScene.getUiActions().LJIIIZ.invoke(), coverTextRootScene.getUiActions().LJIIIIZZ.invoke(), coverTextRootScene.getUiActions().LJIIJJI);
                    }
                }
            });
            this.l = this.i;
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextRootScene$initEvent$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1371030lfm) obj).LIZ;
            }
        }, null, new ALambdaS886S0100000_2(this, 401), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextRootScene$initEvent$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1371030lfm) obj).LIZIZ;
            }
        }, null, new ALambdaS902S0100000_18(this, 540), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextRootScene$initEvent$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1371030lfm) obj).LIZJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 742), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextRootScene$initEvent$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1371030lfm) obj).LJ;
            }
        }, null, new ALambdaS902S0100000_18(this, 541), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextRootScene$initEvent$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1371030lfm) obj).LJFF;
            }
        }, null, new ALambdaS913S0100000_29(this, 738), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextRootScene$initEvent$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1371030lfm) obj).LJI;
            }
        }, null, new ALambdaS913S0100000_29(this, 739), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextRootScene$initEvent$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1371030lfm) obj).LJII;
            }
        }, null, new ALambdaS913S0100000_29(this, 740), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextRootScene$initEvent$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1371030lfm) obj).LJIIIIZZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 741), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2d97, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
