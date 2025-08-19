package com.ss.android.ugc.aweme.tools.beauty.impl.view;

import X.C0MDR;
import X.C1366610lYe;
import X.C1369810ldo;
import X.C1393100mFN;
import X.C1393120mFP;
import X.C1393170mFU;
import X.C1393630mGE;
import X.C1394050mGu;
import X.InterfaceC1393130mFQ;
import X.InterfaceC1393150mFS;
import X.InterfaceC1393460mFx;
import X.InterfaceC1393520mG3;
import X.InterfaceC1394040mGt;
import Y.ACListenerS66S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyExtraBeautify;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import com.ss.android.ugc.aweme.tools.beauty.manager.BeautyExclusiveFlag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.view.style.StyleRecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS640S0200000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.ALambdaS98S0110000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public class InternalBeautyListView implements InterfaceC1393460mFx {
    public final Context LIZ;
    public final View LIZIZ;
    public final C1393100mFN LIZJ;
    public final C1393120mFP LIZLLL;
    public final CoroutineScope LJ;
    public final RelativeLayout LJFF;
    public final StyleRecyclerView LJI;
    public final RelativeLayout LJII;
    public final FrameLayout LJIIIIZZ;
    public final TextView LJIIIZ;
    public final StyleRecyclerView LJIIJ;
    public ComposerBeauty LJIIJJI;
    public ComposerBeauty LJIIL;
    public ComposerBeauty LJIILIIL;
    public boolean LJIILJJIL;
    public final Map<BeautyCategory, List<ComposerBeauty>> LJIILL;
    public final C1369810ldo LJIILLIIL;
    public final C1369810ldo LJIIZILJ;

    @Override // X.InterfaceC1393460mFx
    public boolean LIZ() {
        return false;
    }

    @Override // X.InterfaceC1393460mFx
    public final ComposerBeauty LJ() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC1393460mFx
    public final C1369810ldo LJI() {
        return this.LJIIZILJ;
    }

    @Override // X.InterfaceC1393460mFx
    public C1369810ldo LJIIJ() {
        return this.LJIILLIIL;
    }

    @Override // X.InterfaceC1393460mFx
    public final ComposerBeauty LJIILJJIL() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC1393460mFx
    public final boolean isShowAlbum() {
        return this.LJIILJJIL;
    }

    public void LJIJJLI() {
        this.LIZLLL.LIZLLL(true);
    }

    @Override // X.InterfaceC1393460mFx
    public void LIZIZ() {
        BuildersKt__Builders_commonKt.launch$default(this.LJ, C0MDR.LIZ, null, new InternalBeautyListView$updateExclusiveData$1(this, null), 2, null);
    }

    @Override // X.InterfaceC1393460mFx
    public C1369810ldo LJIILL() {
        C1393100mFN c1393100mFN = this.LIZJ;
        StyleRecyclerView rvCategoryContent = this.LJI;
        Intrinsics.checkNotNullExpressionValue(rvCategoryContent, "rvCategoryContent");
        return new C1369810ldo(c1393100mFN, rvCategoryContent);
    }

    public void LJJI() {
        this.LJFF.setVisibility(0);
        LJIIJ().notifyDataSetChanged();
        LJIIZILJ(true);
        this.LJIILJJIL = false;
        LJIJJ(this, this.LJIIJJI, false, false, 22);
        C1394050mGu c1394050mGu = this.LIZLLL.LIZLLL;
        if (c1394050mGu != null) {
            InterfaceC1393130mFQ interfaceC1393130mFQ = c1394050mGu.LIZ;
            if (interfaceC1393130mFQ != null) {
                interfaceC1393130mFQ.LJIIIZ(c1394050mGu.LIZIZ);
            }
            c1394050mGu.LIZIZ = null;
        }
    }

    @Override // X.InterfaceC1393460mFx
    public final boolean LJIIL() {
        if (!this.LIZJ.LJ.LJIILLIIL) {
            return true;
        }
        Set<BeautyCategory> setKeySet = ((LinkedHashMap) this.LJIILL).keySet();
        if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
            for (BeautyCategory beautyCategory : setKeySet) {
                C1393120mFP c1393120mFP = this.LIZLLL;
                String categoryId = beautyCategory.getCategoryResponse().getId();
                boolean z = this.LIZJ.LJIIIZ;
                c1393120mFP.getClass();
                Intrinsics.checkNotNullParameter(categoryId, "categoryId");
                if (!c1393120mFP.LIZ.LJ(categoryId, z)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // X.InterfaceC1393460mFx
    public final void LJIILIIL() {
        InterfaceC1393130mFQ interfaceC1393130mFQ;
        if (!this.LIZJ.LJ.LJIILLIIL) {
            return;
        }
        LJIIJ().LLLLLIL(true);
        LJIIJ().notifyDataSetChanged();
        for (BeautyCategory beautyCategory : ((LinkedHashMap) this.LJIILL).keySet()) {
            C1393120mFP c1393120mFP = this.LIZLLL;
            String categoryId = beautyCategory.getCategoryResponse().getId();
            c1393120mFP.getClass();
            Intrinsics.checkNotNullParameter(categoryId, "categoryId");
            c1393120mFP.LIZ.LIZJ(categoryId, true);
        }
        C1393120mFP c1393120mFP2 = this.LIZLLL;
        c1393120mFP2.getClass();
        C1394050mGu c1394050mGu = c1393120mFP2.LIZLLL;
        if (c1394050mGu != null && (interfaceC1393130mFQ = c1394050mGu.LIZ) != null) {
            interfaceC1393130mFQ.LJII("auto", true);
        }
    }

    @Override // X.InterfaceC1393460mFx
    public final void LJFF(ComposerBeauty composerBeauty) {
        this.LJIILIIL = composerBeauty;
    }

    @Override // X.InterfaceC1393460mFx
    public final void LJII(ComposerBeauty composerBeauty) {
        this.LJIIL = composerBeauty;
    }

    @Override // X.InterfaceC1393460mFx
    public final void LJIIJJI(ComposerBeauty composerBeauty) {
        this.LJIIJJI = composerBeauty;
    }

    @Override // X.InterfaceC1393460mFx
    public final void LIZJ(ComposerBeauty composerBeauty) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        C1393170mFU.LIZ(composerBeauty, new InternalBeautyListView$updateExclusiveData$2(this.LIZLLL.LIZ.LJJII()), new InternalBeautyListView$updateExclusiveData$3(this.LIZLLL));
        if (this.LJIILJJIL) {
            this.LJIIZILJ.notifyDataSetChanged();
        } else {
            LJIIJ().notifyDataSetChanged();
        }
    }

    @Override // X.InterfaceC1393460mFx
    public void LIZLLL(BeautyCategory beautyCategory) {
        ComposerBeauty next;
        Intrinsics.checkNotNullParameter(beautyCategory, "beautyCategory");
        C1369810ldo.LLLLJI(LJIIJ(), beautyCategory.getBeautyList(), false, false, false, 14);
        Iterator<ComposerBeauty> it = LJIIJ().d.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.getSelected()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        LJIJJ(this, next, false, false, 30);
    }

    public void LJIJI(ComposerBeauty beautyBean) {
        Intrinsics.checkNotNullParameter(beautyBean, "beautyBean");
        C1393120mFP c1393120mFP = this.LIZLLL;
        c1393120mFP.getClass();
        c1393120mFP.LIZ.LJJIIZI(beautyBean);
        C1393120mFP c1393120mFP2 = this.LIZLLL;
        c1393120mFP2.getClass();
        InterfaceC1393520mG3 interfaceC1393520mG3 = c1393120mFP2.LIZIZ;
        if (interfaceC1393520mG3 != null) {
            interfaceC1393520mG3.LJIILIIL(beautyBean);
        }
        LJIJJ(this, beautyBean, true, true, 24);
        C1393120mFP c1393120mFP3 = this.LIZLLL;
        c1393120mFP3.getClass();
        c1393120mFP3.LIZ.LJJIJIL(beautyBean);
        LJJ(beautyBean);
    }

    public final void LJJ(ComposerBeauty composerBeauty) {
        InterfaceC1394040mGt interfaceC1394040mGt;
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        if (this.LIZJ.LIZIZ && (interfaceC1394040mGt = (InterfaceC1394040mGt) this.LIZLLL.LJ.LIZ(InterfaceC1394040mGt.class)) != null && !interfaceC1394040mGt.LJ()) {
            return;
        }
        C1393120mFP c1393120mFP = this.LIZLLL;
        c1393120mFP.getClass();
        c1393120mFP.LIZ.LJJJJL(composerBeauty);
    }

    public List<ComposerBeauty> LJIJ(String categoryId) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Map<BeautyCategory, List<ComposerBeauty>> map = this.LJIILL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (Intrinsics.areEqual(((BeautyCategory) entry.getKey()).getCategoryResponse().getId(), categoryId)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        List list = (List) CollectionsKt___CollectionsKt.firstOrNull(linkedHashMap.values());
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!((ComposerBeauty) obj).getExtra().isNone()) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // X.InterfaceC1393460mFx
    public void LJIIIIZZ(List<BeautyCategory> categories) {
        Intrinsics.checkNotNullParameter(categories, "categories");
        for (BeautyCategory beautyCategory : categories) {
            this.LJIILL.put(beautyCategory, beautyCategory.getBeautyList());
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.LIZ);
        linearLayoutManager.setOrientation(0);
        this.LJI.setLayoutManager(linearLayoutManager);
        this.LJI.setAdapter(LJIIJ());
        RecyclerView.ItemAnimator itemAnimator = this.LJI.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.setChangeDuration(0L);
        }
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(this.LIZ);
        linearLayoutManager2.setOrientation(0);
        this.LJIIJ.setLayoutManager(linearLayoutManager2);
        this.LJIIJ.setAdapter(this.LJIIZILJ);
        RecyclerView.ItemAnimator itemAnimator2 = this.LJI.getItemAnimator();
        if (itemAnimator2 != null) {
            itemAnimator2.setChangeDuration(0L);
        }
        if (this.LJIILJJIL) {
            LJIJJ(this, this.LJIIL, true, false, 20);
        } else {
            LJIJJ(this, this.LJIIJJI, false, false, 22);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIIIIZZ, new ACListenerS66S0100000_29(this, 52));
    }

    @Override // X.InterfaceC1393460mFx
    public final void LJIIIZ(Map<String, Integer> map) {
        ComposerBeauty composerBeauty;
        ComposerBeauty next;
        if (map != null) {
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                Iterator<ComposerBeauty> it = LJIIJ().d.iterator();
                while (true) {
                    composerBeauty = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(entry.getKey(), next.getEffect().getEffectId())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ComposerBeauty composerBeauty2 = next;
                if (composerBeauty2 != null) {
                    composerBeauty2.setDownloadState(entry.getValue().intValue());
                }
                Iterator<ComposerBeauty> it2 = this.LJIIZILJ.d.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    ComposerBeauty next2 = it2.next();
                    if (Intrinsics.areEqual(entry.getKey(), next2.getEffect().getEffectId())) {
                        composerBeauty = next2;
                        break;
                    }
                }
                ComposerBeauty composerBeauty3 = composerBeauty;
                if (composerBeauty3 != null) {
                    composerBeauty3.setDownloadState(entry.getValue().intValue());
                }
            }
        }
        LJIIJ().notifyDataSetChanged();
        this.LJIIZILJ.notifyDataSetChanged();
    }

    public final void LJIILLIIL(ComposerBeauty composerBeauty) {
        Intrinsics.checkNotNullParameter(composerBeauty, "<this>");
        if (this.LIZLLL.LIZ.LJJII().LJ(composerBeauty, false) && C1393170mFU.LJI(composerBeauty)) {
            if (composerBeauty.getExtra().isNone()) {
                int[] iArrLIZIZ = this.LIZLLL.LIZIZ(composerBeauty.getEffect().getUnzipPath(), "");
                if (iArrLIZIZ != null && iArrLIZIZ.length == 2 && iArrLIZIZ[0] == 0 && iArrLIZIZ[1] == BeautyExclusiveFlag.EXCLUDE.getFlag()) {
                    composerBeauty.setEnable(false);
                    return;
                }
                return;
            }
            List<ComposerBeautyExtraBeautify.ItemsBean> items = composerBeauty.getBeautifyExtra().getItems();
            if (items == null) {
                return;
            }
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                int[] iArrLIZIZ2 = this.LIZLLL.LIZIZ(composerBeauty.getEffect().getUnzipPath(), ((ComposerBeautyExtraBeautify.ItemsBean) it.next()).getTag());
                if (iArrLIZIZ2 != null && iArrLIZIZ2.length == 2 && iArrLIZIZ2[0] == 0 && iArrLIZIZ2[1] == BeautyExclusiveFlag.EXCLUDE.getFlag()) {
                    composerBeauty.setEnable(false);
                }
            }
        }
    }

    public final void LJIIZILJ(final boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float fLIZ;
        float fLIZ2;
        float f5;
        RelativeLayout relativeLayout = this.LJFF;
        float[] fArr = new float[2];
        float f6 = 0.0f;
        if (z) {
            f = -C1366610lYe.LIZ(this.LIZ);
        } else {
            f = 0.0f;
        }
        fArr[0] = f;
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = -C1366610lYe.LIZ(this.LIZ);
        }
        fArr[1] = f2;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(relativeLayout, "translationX", fArr);
        RelativeLayout relativeLayout2 = this.LJFF;
        float[] fArr2 = new float[2];
        if (z) {
            f3 = 0.0f;
        } else {
            f3 = 1.0f;
        }
        fArr2[0] = f3;
        if (z) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        fArr2[1] = f4;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(relativeLayout2, "alpha", fArr2);
        RelativeLayout relativeLayout3 = this.LJII;
        float[] fArr3 = new float[2];
        if (z) {
            fLIZ = 0.0f;
        } else {
            fLIZ = C1366610lYe.LIZ(this.LIZ);
        }
        fArr3[0] = fLIZ;
        if (z) {
            fLIZ2 = C1366610lYe.LIZ(this.LIZ);
        } else {
            fLIZ2 = 0.0f;
        }
        fArr3[1] = fLIZ2;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(relativeLayout3, "translationX", fArr3);
        RelativeLayout relativeLayout4 = this.LJII;
        float[] fArr4 = new float[2];
        if (z) {
            f5 = 1.0f;
        } else {
            f5 = 0.0f;
        }
        fArr4[0] = f5;
        if (!z) {
            f6 = 1.0f;
        }
        fArr4[1] = f6;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(relativeLayout4, "alpha", fArr4);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0mFR
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                if (z) {
                    this.LJII.setVisibility(8);
                } else {
                    this.LJFF.setVisibility(8);
                }
            }
        });
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.setDuration(300L);
        animatorSet.start();
    }

    public final void LJJIFFI(String categoryId, boolean z) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        List<ComposerBeauty> listLJIJ = LJIJ(categoryId);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ALambdaS98S0110000_29 aLambdaS98S0110000_29 = new ALambdaS98S0110000_29((Map) linkedHashMap, (Map<ComposerBeauty, Float>) z, true);
        if (listLJIJ != null) {
            for (ComposerBeauty composerBeauty : listLJIJ) {
                if (composerBeauty.isCollectionType()) {
                    List<ComposerBeauty> childList = composerBeauty.getChildList();
                    if (childList != null) {
                        Iterator<T> it = childList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object next = it.next();
                                ComposerBeauty composerBeauty2 = (ComposerBeauty) next;
                                if (composerBeauty2.getSelected() && !composerBeauty2.getExtra().isNone()) {
                                    if (next != null) {
                                        aLambdaS98S0110000_29.invoke(next);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    aLambdaS98S0110000_29.invoke(composerBeauty);
                }
            }
        }
        C1393120mFP c1393120mFP = this.LIZLLL;
        c1393120mFP.getClass();
        InterfaceC1393150mFS interfaceC1393150mFS = (InterfaceC1393150mFS) c1393120mFP.LJ.LIZ(InterfaceC1393150mFS.class);
        if (interfaceC1393150mFS != null) {
            interfaceC1393150mFS.LJ(linkedHashMap);
        }
    }

    public void LJIL(ComposerBeauty composerBeauty, String str) {
        ComposerBeauty composerBeauty2;
        ComposerBeauty next;
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        C1393120mFP c1393120mFP = this.LIZLLL;
        c1393120mFP.getClass();
        c1393120mFP.LIZ.LJJIIZI(composerBeauty);
        C1393120mFP c1393120mFP2 = this.LIZLLL;
        c1393120mFP2.getClass();
        InterfaceC1393520mG3 interfaceC1393520mG3 = c1393120mFP2.LIZIZ;
        if (interfaceC1393520mG3 != null) {
            interfaceC1393520mG3.LJIILIIL(composerBeauty);
        }
        Object obj = null;
        if (composerBeauty.isCollectionType()) {
            composerBeauty2 = composerBeauty;
        } else {
            composerBeauty2 = null;
        }
        if (composerBeauty2 != null) {
            this.LJIIJJI = composerBeauty2;
            this.LIZLLL.LIZ(composerBeauty2);
            this.LJIIIZ.setText(composerBeauty2.getEffect().getName());
            this.LJII.setVisibility(0);
            LJIIZILJ(false);
            this.LJIILJJIL = true;
            C1394050mGu c1394050mGu = this.LIZLLL.LIZLLL;
            if (c1394050mGu != null) {
                InterfaceC1393130mFQ interfaceC1393130mFQ = c1394050mGu.LIZ;
                if (interfaceC1393130mFQ != null) {
                    interfaceC1393130mFQ.LJIIIZ(c1394050mGu.LIZIZ);
                }
                c1394050mGu.LIZIZ = null;
            }
            C1393120mFP c1393120mFP3 = this.LIZLLL;
            c1393120mFP3.getClass();
            InterfaceC1393520mG3 interfaceC1393520mG32 = c1393120mFP3.LIZIZ;
            if (interfaceC1393520mG32 != null) {
                interfaceC1393520mG32.LJ(composerBeauty2);
            }
            List<ComposerBeauty> childList = composerBeauty2.getChildList();
            if (childList != null) {
                C1369810ldo.LLLLJI(this.LJIIZILJ, childList, false, false, false, 14);
                Map<String, Integer> value = this.LIZLLL.LIZ.LJIJI().getValue();
                if (value != null) {
                    for (Map.Entry<String, Integer> entry : value.entrySet()) {
                        Iterator<ComposerBeauty> it = this.LJIIZILJ.d.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(next.getEffect().getEffectId(), entry.getKey())) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        ComposerBeauty composerBeauty3 = next;
                        if (composerBeauty3 != null) {
                            composerBeauty3.getDownloadState();
                            entry.getValue().intValue();
                        }
                    }
                }
                this.LJIIZILJ.notifyDataSetChanged();
                Iterator<T> it2 = childList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (Intrinsics.areEqual(((ComposerBeauty) next2).getEffect().getResourceId(), str)) {
                        obj = next2;
                        break;
                    }
                }
                LJIJJ(this, (ComposerBeauty) obj, true, false, 28);
                return;
            }
            return;
        }
        this.LIZLLL.LIZ(composerBeauty);
        LJIJJ(this, composerBeauty, false, true, 26);
        C1393120mFP c1393120mFP4 = this.LIZLLL;
        c1393120mFP4.getClass();
        c1393120mFP4.LIZ.LJJIJ(composerBeauty);
        LJJ(composerBeauty);
    }

    public InternalBeautyListView(Context context, View parent, C1393100mFN viewConfig, C1393120mFP beautyListBusiness) {
        ALambdaS640S0200000_29 aLambdaS640S0200000_29;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
        Intrinsics.checkNotNullParameter(beautyListBusiness, "beautyListBusiness");
        this.LIZ = context;
        this.LIZIZ = parent;
        this.LIZJ = viewConfig;
        this.LIZLLL = beautyListBusiness;
        this.LJ = C1393630mGE.LIZ();
        this.LJFF = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.wa__res_0x7f0a924f);
        StyleRecyclerView rvCategoryContent = (StyleRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.wmr);
        this.LJI = rvCategoryContent;
        this.LJII = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.wa8);
        this.LJIIIIZZ = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.ixa);
        this.LJIIIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._1yx_res_0x7f0ab5ac);
        StyleRecyclerView rvAlbumContent = (StyleRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.wmq);
        this.LJIIJ = rvAlbumContent;
        this.LJIILL = new LinkedHashMap();
        Intrinsics.checkNotNullExpressionValue(rvCategoryContent, "rvCategoryContent");
        C1369810ldo c1369810ldo = new C1369810ldo(viewConfig, rvCategoryContent);
        c1369810ldo.e = new ALambdaS966S0100000_29(this, 38);
        if (viewConfig.LJ.LJIILLIIL) {
            aLambdaS640S0200000_29 = new ALambdaS640S0200000_29(this, c1369810ldo, 1);
        } else {
            aLambdaS640S0200000_29 = null;
        }
        c1369810ldo.f = aLambdaS640S0200000_29;
        c1369810ldo.g = viewConfig.LJ.LJIILLIIL ? new ALambdaS913S0100000_29(this, 583) : null;
        this.LJIILLIIL = c1369810ldo;
        Intrinsics.checkNotNullExpressionValue(rvAlbumContent, "rvAlbumContent");
        C1369810ldo c1369810ldo2 = new C1369810ldo(viewConfig, rvAlbumContent);
        c1369810ldo2.e = new ALambdaS966S0100000_29(this, 37);
        this.LJIIZILJ = c1369810ldo2;
    }

    public static void LJIJJ(InternalBeautyListView internalBeautyListView, ComposerBeauty composerBeauty, boolean z, boolean z2, int i) {
        boolean z3;
        boolean z4;
        boolean z5;
        C1394050mGu c1394050mGu;
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        ComposerBeauty composerBeauty2 = null;
        if ((i & 16) != 0) {
            composerBeauty2 = composerBeauty;
        }
        if (z3 && (c1394050mGu = internalBeautyListView.LIZLLL.LIZLLL) != null) {
            InterfaceC1393130mFQ interfaceC1393130mFQ = c1394050mGu.LIZ;
            if (interfaceC1393130mFQ != null) {
                interfaceC1393130mFQ.LJIIIZ(c1394050mGu.LIZIZ);
            }
            c1394050mGu.LIZIZ = composerBeauty2;
        }
        if (composerBeauty == null) {
            internalBeautyListView.LIZLLL.LIZLLL(false);
            return;
        }
        if (z) {
            Iterator<ComposerBeauty> it = internalBeautyListView.LJIIZILJ.d.iterator();
            while (it.hasNext()) {
                ComposerBeauty next = it.next();
                if (Intrinsics.areEqual(next, composerBeauty) && next.getEnable()) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                next.setSelected(z5);
            }
        } else {
            Iterator<ComposerBeauty> it2 = internalBeautyListView.LJIIJ().d.iterator();
            while (it2.hasNext()) {
                ComposerBeauty next2 = it2.next();
                if (Intrinsics.areEqual(next2, composerBeauty) && next2.getEnable()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                next2.setSelected(z4);
            }
        }
        if (composerBeauty.isCollectionType()) {
            internalBeautyListView.LIZLLL.LIZLLL(false);
            return;
        }
        if (!composerBeauty.getExtra().isNone() && composerBeauty.getEnable()) {
            internalBeautyListView.LJIJJLI();
        } else {
            internalBeautyListView.LIZLLL.LIZLLL(false);
        }
        if (C1393170mFU.LJFF(composerBeauty)) {
            internalBeautyListView.LJIIL = composerBeauty;
        } else {
            internalBeautyListView.LJIIJJI = composerBeauty;
        }
        if (C1393170mFU.LJIIJ(composerBeauty)) {
            Map<BeautyCategory, List<ComposerBeauty>> map = internalBeautyListView.LJIILL;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                if (Intrinsics.areEqual(((BeautyCategory) entry.getKey()).getCategoryResponse().getId(), composerBeauty.getCategoryId())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            List list = (List) CollectionsKt___CollectionsKt.firstOrNull(linkedHashMap.values());
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!((ComposerBeauty) obj).getExtra().isNone()) {
                        arrayList.add(obj);
                    }
                }
                C1393120mFP c1393120mFP = internalBeautyListView.LIZLLL;
                c1393120mFP.getClass();
                InterfaceC1393150mFS interfaceC1393150mFS = (InterfaceC1393150mFS) c1393120mFP.LJ.LIZ(InterfaceC1393150mFS.class);
                if (interfaceC1393150mFS != null) {
                    interfaceC1393150mFS.LJI(arrayList);
                }
            }
        } else {
            internalBeautyListView.LIZLLL.LJ(composerBeauty, z2);
        }
        internalBeautyListView.LIZLLL.LIZJ();
    }
}
