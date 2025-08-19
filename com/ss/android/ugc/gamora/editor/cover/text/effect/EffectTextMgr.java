package com.ss.android.ugc.gamora.editor.cover.text.effect;

import X.C02D4;
import X.C0T0S;
import X.C0T11;
import X.C0T1Q;
import X.C0T1W;
import X.C0T36;
import X.C1761060vor;
import X.C711560Rot;
import X.C728610SbI;
import X.C744000T0h;
import X.C744010T0i;
import X.C744020T0j;
import X.C744140T0v;
import X.C744150T0w;
import X.C744200T1b;
import X.InterfaceC743950T0c;
import Y.AContinuationS184S0300000_17;
import Y.AContinuationS303S0200000_17;
import Y.AContinuationS666S0100000_17;
import Y.AContinuationS92S1100000_17;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.CreateAwemeCoverInfo;
import com.ss.android.ugc.aweme.editSticker.model.CreateAwemeCoverTextAttr;
import com.ss.android.ugc.aweme.editSticker.model.EffectTextModel;
import com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean;
import com.ss.android.ugc.aweme.editSticker.text.EditTextStickerViewModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextBean;
import com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextFontBean;
import com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextLayoutConfig;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.editSticker.text.effect.EffectDownloadMgr;
import com.ss.android.ugc.aweme.editSticker.text.effect.EffectTextStickerInputLayout;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes10.dex */
public class EffectTextMgr {
    public final FragmentActivity LIZ;
    public final List<EffectTextBean> LIZIZ;
    public final List<EffectTextFontBean> LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Function2<EffectTextBean, EffectTextBean, Unit> LJFF;
    public final C744150T0w LJI;
    public final EffectTextStickerInputLayout LJII;
    public final String LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final C0T0S LJIIJ;
    public InterfaceC743950T0c LJIIJJI;
    public Function1<? super Function1<? super Boolean, Unit>, Unit> LJIIL;
    public Function1<? super Boolean, Unit> LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final C0T1Q LJIIZILJ;
    public final C744000T0h LJIJ;

    public void LJIIIIZZ(boolean z) {
    }

    public final EffectDownloadMgr<EffectTextBean> LJI() {
        return (EffectDownloadMgr) this.LIZLLL.getValue();
    }

    public final EffectDownloadMgr<EffectTextFontBean> LJII() {
        return (EffectDownloadMgr) this.LJ.getValue();
    }

    public final void LIZJ(EffectTextBean effectTextBean) {
        if (Intrinsics.areEqual(this.LJIIJ.H, effectTextBean.LIZ.getEffectId())) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(LJI().LIZ(effectTextBean)));
            Iterator<T> it = effectTextBean.LIZLLL.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(LJII().LIZ((C744200T1b) it.next())));
            }
            int iLIZ = C02D4.LIZ(arrayList);
            if (iLIZ == 4 || iLIZ == 16) {
                C0T0S c0t0s = this.LJIIJ;
                c0t0s.getClass();
                if (Intrinsics.areEqual(c0t0s.H, effectTextBean.LIZ.getEffectId())) {
                    c0t0s.LJIILL(effectTextBean, null);
                }
            }
        }
    }

    public void LIZ(List<EffectTextBean> beans) {
        Object next;
        Intrinsics.checkNotNullParameter(beans, "beans");
        Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        String string = this.LIZ.getString(R.string.__res_0x7f116b80);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        effect.setName(string);
        ArrayList arrayList = (ArrayList) beans;
        arrayList.add(0, new EffectTextBean(effect, new C0T11(false, true)));
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((EffectTextBean) next).LJ.LIZ()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C744200T1b c744200T1b = (C744200T1b) next;
        if (c744200T1b != null) {
            Effect effect2 = c744200T1b.LIZ;
            String string2 = this.LIZ.getString(R.string.__res_0x7f116b84);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            effect2.setName(string2);
            return;
        }
        Effect effect3 = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        effect3.setEffectId("standard");
        String string3 = this.LIZ.getString(R.string.__res_0x7f116b84);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        effect3.setName(string3);
        arrayList.add(1, new EffectTextBean(effect3, new C0T11(true, false)));
    }

    public void LJIIIZ(EffectTextBean bean, String str) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        if (bean.LJ.LIZIZ) {
            this.LJIIJ.LJIIIIZZ();
        } else {
            this.LJIIJ.LJIILL(bean, str);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0021, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r4.K, new X.C2070407x5(r4.d.getTextWrapList(), r4.H))) != false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(kotlin.jvm.functions.Function1 r6, boolean r7) {
        /*
            r5 = this;
            if (r7 != 0) goto L23
            X.0T0S r0 = r5.LJIIJ
            boolean r0 = r0.LJI()
            if (r0 == 0) goto L32
            X.0T0S r4 = r5.LJIIJ
            X.07x5 r3 = r4.K
            X.07x5 r2 = new X.07x5
            com.ss.android.ugc.aweme.editSticker.text.effect.EffectTextStickerInputLayout r0 = r4.d
            java.util.List r1 = r0.getTextWrapList()
            java.lang.String r0 = r4.H
            r2.<init>(r1, r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)
            r0 = r0 ^ 1
            if (r0 == 0) goto L32
        L23:
            kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit>, kotlin.Unit> r2 = r5.LJIIL
            if (r2 == 0) goto L31
            kotlin.jvm.internal.ALambdaS490S0200000_17 r1 = new kotlin.jvm.internal.ALambdaS490S0200000_17
            r0 = 400(0x190, float:5.6E-43)
            r1.<init>(r5, r6, r0)
            r2.invoke(r1)
        L31:
            return
        L32:
            X.0T0S r1 = r5.LJIIJ
            r0 = 0
            r1.LJ(r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r6.invoke(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.cover.text.effect.EffectTextMgr.LIZLLL(kotlin.jvm.functions.Function1, boolean):void");
    }

    public final void LIZIZ(ViewGroup panelContainer, boolean z) {
        Intrinsics.checkNotNullParameter(panelContainer, "panelContainer");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJI, new ViewGroup.LayoutParams(-1, -2));
        ViewParent parent = this.LJI.getParent();
        if (parent != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.LJI);
        }
        panelContainer.addView(this.LJI);
        if (z) {
            C744150T0w c744150T0w = this.LJI;
            c744150T0w.LJ(R.id._199_res_0x7f0ab770).setVisibility(8);
            ViewGroup.LayoutParams layoutParams = c744150T0w.LJ(R.id.wnd).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            View viewLJ = c744150T0w.LJ(R.id.wnd);
            Context context = c744150T0w.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            marginLayoutParams.topMargin = (int) UIUtils.dip2Px(context, 24.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJ, marginLayoutParams);
        }
    }

    public final void LJFF(String stylePanel, String fontPanel, boolean z) {
        Intrinsics.checkNotNullParameter(stylePanel, "stylePanel");
        Intrinsics.checkNotNullParameter(fontPanel, "fontPanel");
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.LJIILJJIL.getValue(), null, null, new EffectTextMgr$getEffectTextDataFromNet$1(this, fontPanel, z, stylePanel, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public EffectTextMgr(androidx.fragment.app.FragmentActivity r16, android.view.ViewGroup r17, android.view.ViewGroup r18, com.ss.android.ugc.aweme.editSticker.model.EffectTextModel r19, X.C744170T0y r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.cover.text.effect.EffectTextMgr.<init>(androidx.fragment.app.FragmentActivity, android.view.ViewGroup, android.view.ViewGroup, com.ss.android.ugc.aweme.editSticker.model.EffectTextModel, X.0T0y):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(EffectTextModel effectTextModel, String draftDir, int i, int i2, boolean z, String coverSelectedFrom, int i3, Function1<? super String, Unit> function1) {
        String strValueOf;
        InnerEffectTextLayoutConfig effectTextLayoutConfig;
        char c;
        String str;
        String str2;
        String str3;
        int i4;
        int i5;
        Task taskForError;
        TextStickerData data;
        RecCoverTitleBean recCoverTitleBeanInvoke;
        Intrinsics.checkNotNullParameter(effectTextModel, "effectTextModel");
        Intrinsics.checkNotNullParameter(draftDir, "draftDir");
        Intrinsics.checkNotNullParameter(coverSelectedFrom, "coverSelectedFrom");
        C744140T0v c744140T0v = new C744140T0v(draftDir, i, i2, 0, 0);
        Integer numValueOf = Integer.valueOf(i3);
        effectTextModel.reset();
        effectTextModel.setCoverSelectedFrom(coverSelectedFrom);
        effectTextModel.setCoverFrameIndex(numValueOf);
        C0T0S c0t0s = this.LJIIJ;
        c0t0s.getClass();
        Function0<RecCoverTitleBean> function0 = c0t0s.M;
        if (function0 == null || (recCoverTitleBeanInvoke = function0.invoke()) == null || (strValueOf = String.valueOf(recCoverTitleBeanInvoke.getId())) == null) {
            strValueOf = "default";
        }
        C744010T0i c744010T0i = c0t0s.f2272m;
        if (c744010T0i != null && (data = c744010T0i.getData()) != null) {
            effectTextLayoutConfig = data.getEffectTextLayoutConfig();
        } else {
            effectTextLayoutConfig = null;
        }
        String str4 = "";
        if (effectTextLayoutConfig == null) {
            C0T36.LJIIIIZZ().LJIILL(C0T36.LJIIIIZZ().LIZLLL(2));
            boolean zLJI = c0t0s.LJI();
            str = c0t0s.H;
            if (str == null) {
                str = "";
            }
            str2 = c0t0s.F;
            str3 = c0t0s.D;
            InterfaceC743950T0c interfaceC743950T0c = c0t0s.B;
            i5 = zLJI;
            if (interfaceC743950T0c != null) {
                String str5 = c0t0s.H;
                if (str5 != null) {
                    str4 = str5;
                }
                String str6 = c0t0s.F;
                String str7 = c0t0s.G;
                String str8 = c0t0s.D;
                String str9 = c0t0s.C;
                boolean zLJI2 = c0t0s.LJI();
                interfaceC743950T0c.LJ(new C711560Rot(str4, str6, str7, str8, str9, zLJI2 ? 1 : 0, z ? 1 : 0, 0, effectTextModel.getCoverSelectedFrom(), effectTextModel.getCoverFrameIndex(), null, strValueOf, false, null, null, null, 62592));
                i5 = zLJI;
            }
        } else {
            if (c0t0s.LJI()) {
                c = 1;
            } else {
                c = 2;
            }
            str = c0t0s.H;
            if (str == null) {
                str = "";
            }
            InterfaceC743950T0c interfaceC743950T0c2 = c0t0s.B;
            if (interfaceC743950T0c2 != null) {
                if (c0t0s.LJI()) {
                    i4 = 1;
                } else {
                    i4 = 2;
                }
                interfaceC743950T0c2.LJ(new C711560Rot(str, null, null, null, null, i4, z ? 1 : 0, 0, effectTextModel.getCoverSelectedFrom(), effectTextModel.getCoverFrameIndex(), null, strValueOf, false, null, null, null, 62622));
            }
            str2 = "";
            str3 = "";
            i5 = c;
        }
        effectTextModel.setCreateAwemeCoverInfo(new CreateAwemeCoverInfo(i5, z ? 1 : 0, new CreateAwemeCoverTextAttr(str, str2, str3)));
        C744020T0j c744020T0j = (C744020T0j) c0t0s.f2272m;
        if (c744020T0j != null) {
            if (c744020T0j.f == null) {
                c744020T0j.f = new ArrayList();
            }
            Iterator<T> it = c744020T0j.E.a.iterator();
            while (it.hasNext()) {
                C1761060vor c1761060vor = ((C0T1W) it.next()).LIZ;
                c1761060vor.setMinWidth(c1761060vor.getWidth());
            }
            List<TextStickerTextWrap> mTextWrapList = c744020T0j.f;
            Intrinsics.checkNotNullExpressionValue(mTextWrapList, "mTextWrapList");
            c744020T0j.LJJIJL(c744020T0j.f2276J, mTextWrapList);
            TextStickerData data2 = c744020T0j.getData();
            if (data2 != null) {
                data2.setEffectTextLayoutConfig(c0t0s.I);
            }
        }
        C0T0S c0t0s2 = this.LJIIJ;
        c0t0s2.getClass();
        EditTextStickerViewModel editTextStickerViewModelLJFF = c0t0s2.LJFF();
        final FrameLayout container = c0t0s2.c;
        editTextStickerViewModelLJFF.getClass();
        Intrinsics.checkNotNullParameter(container, "container");
        editTextStickerViewModelLJFF.LJJIJLIJ();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = ((ArrayList) editTextStickerViewModelLJFF.c).iterator();
        while (it2.hasNext()) {
            final C744010T0i c744010T0i2 = (C744010T0i) it2.next();
            final C728610SbI c728610SbI = (C728610SbI) editTextStickerViewModelLJFF.e.getValue();
            String str10 = c744140T0v.LIZ;
            final int i6 = c744140T0v.LIZIZ;
            final int i7 = c744140T0v.LIZJ;
            final int i8 = c744140T0v.LIZLLL;
            final int i9 = c744140T0v.LJ;
            c728610SbI.getClass();
            if (c744010T0i2 != null && !TextUtils.isEmpty(str10)) {
                String strLIZ = c728610SbI.LIZ(container.indexOfChild(c744010T0i2), str10);
                File file = new File(strLIZ);
                try {
                    if (file.exists()) {
                        if (file.isDirectory()) {
                            FilesKt__UtilsKt.deleteRecursively(file);
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.com27.sti40", "sastibit", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                FileUtils.LJII(strLIZ, true);
                c744010T0i2 = c744010T0i2;
                taskForError = Task.call(new Callable() { // from class: X.0SbL
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        AbstractC728630SbK abstractC728630SbK = c728610SbI;
                        int i10 = i6;
                        int i11 = i7;
                        View view = container;
                        View view2 = c744010T0i2;
                        int i12 = i8;
                        int i13 = i9;
                        if (i10 == 0) {
                            i10 = abstractC728630SbK.LIZ;
                        }
                        if (i11 == 0) {
                            i11 = abstractC728630SbK.LIZ;
                        } else {
                            abstractC728630SbK.getClass();
                        }
                        ViewGroup viewGroup = (ViewGroup) view;
                        Function1 function12 = new Function1(i10, i11, i12, i13) { // from class: X.0SZf
                            public final /* synthetic */ int a;
                            public final /* synthetic */ int b;

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                int i14 = this.a;
                                int i15 = this.b;
                                View view3 = (View) obj;
                                try {
                                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view3.getMeasuredWidth(), view3.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.setDensity(CukaieManifest.LIZ().getResources().getDisplayMetrics().densityDpi);
                                    if (view3.getDrawingCacheBackgroundColor() != 0) {
                                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.eraseColor(view3.getDrawingCacheBackgroundColor());
                                    }
                                    Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                    canvas.translate(-view3.getScrollX(), -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view3));
                                    view3.draw(canvas);
                                    Bitmap bitmapLIZ = C527200KfD.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, i14, i15);
                                    if (bitmapLIZ != bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap) {
                                        C540660L2f.LJI(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                        return bitmapLIZ;
                                    }
                                    return bitmapLIZ;
                                } catch (OutOfMemoryError e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.edi1.uti.sti3", "gtebit3", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                                    CukaieManifest.LJFF().LIZ(e2);
                                    return null;
                                }
                            }
                        };
                        int childCount = viewGroup.getChildCount();
                        View[] viewArr = new View[childCount];
                        int childCount2 = viewGroup.getChildCount();
                        while (true) {
                            childCount2--;
                            if (childCount2 < 0) {
                                break;
                            }
                            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount2) != view2) {
                                viewArr[childCount2] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount2);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(viewGroup, childCount2);
                            }
                        }
                        int visibility = view2.getVisibility();
                        if (visibility != 0) {
                            view2.setVisibility(0);
                        }
                        view2.invalidate();
                        viewGroup.invalidate();
                        Object objInvoke = function12.invoke(viewGroup);
                        if (visibility != 0) {
                            view2.setVisibility(visibility);
                        }
                        for (int i14 = 0; i14 < childCount; i14++) {
                            View view3 = viewArr[i14];
                            if (view3 != null) {
                                viewGroup.addView(view3, i14);
                            }
                        }
                        return new C728650SbM((Bitmap) objInvoke, Integer.valueOf(viewGroup.indexOfChild(view2)));
                    }
                }, Task.UI_THREAD_EXECUTOR).onSuccess(new AContinuationS92S1100000_17(c744010T0i2, strLIZ, 4), Task.BACKGROUND_EXECUTOR);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stickerView = ");
                sb.append(c744010T0i2);
                sb.append(", stickerLayout = ");
                sb.append(container);
                sb.append("draftDir = ");
                sb.append(str10);
                taskForError = Task.forError(new NullPointerException(StringBuilderCache.release(sb)));
            }
            Task taskOnSuccess = taskForError.onSuccess(new AContinuationS666S0100000_17(c744010T0i2, 0));
            Intrinsics.checkNotNullExpressionValue(taskOnSuccess, "onSuccess(...)");
            arrayList.add(taskOnSuccess);
        }
        Task taskWhenAllResult = Task.whenAllResult(arrayList);
        Intrinsics.checkNotNullExpressionValue(taskWhenAllResult, "whenAllResult(...)");
        taskWhenAllResult.onSuccess(new AContinuationS184S0300000_17(c744140T0v, this, effectTextModel, 2), Task.UI_THREAD_EXECUTOR).continueWith(new AContinuationS303S0200000_17(function1, this, 2));
    }
}
