package com.ss.android.ugc.aweme.tools.beauty.manager;

import O.O;
import X.C0GDR;
import X.C0LYB;
import X.C0MDR;
import X.C0TM5;
import X.C0TM6;
import X.C1392130mDo;
import X.C1392610mEa;
import X.C1392920mF5;
import X.C1393000mFD;
import X.C1393010mFE;
import X.C1393170mFU;
import X.C1393270mFe;
import X.C1393290mFg;
import X.C1393510mG2;
import X.C1393560mG7;
import X.C1393630mGE;
import X.C1393690mGK;
import X.C1393710mGM;
import X.C1393780mGT;
import X.C1393790mGU;
import X.C1393820mGX;
import X.C1393880mGd;
import X.C1393890mGe;
import X.C1394050mGu;
import X.C1FSY;
import X.C413780G4f;
import X.C690830QwY;
import X.C694510R5y;
import X.C705770RfY;
import X.InterfaceC1392940mF7;
import X.InterfaceC1392960mF9;
import X.InterfaceC1393240mFb;
import X.InterfaceC1393400mFr;
import X.InterfaceC1394070mGw;
import X.InterfaceC1394270mHG;
import android.util.Log;
import androidx.collection.RenamedArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.base.Stopwatch;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyExtra;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyExtraBeautify;
import com.ss.android.ugc.aweme.dependence.beauty.BeautyLog;
import com.ss.android.ugc.aweme.dependence.beauty.data.BeautifyInfo;
import com.ss.android.ugc.aweme.dependence.beauty.data.BeautyComposerInfo;
import com.ss.android.ugc.aweme.dependence.beauty.data.ComposerBeautyBuriedInfoCopy;
import com.ss.android.ugc.aweme.dependence.beauty.utils.SafeMutableLiveData;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautyMetadata;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryExtra;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryGender;
import com.ss.android.ugc.aweme.tools.beauty.data.NoneComposer;
import com.ss.android.ugc.aweme.tools.beauty.env.BeautyContext;
import com.ss.android.ugc.aweme.tools.beauty.manager.PrimaryPanelBeautySource;
import com.ss.android.ugc.aweme.tools.beauty.manager.PrimaryPanelBeautySource$sendRequest$1$onSuccess$1;
import com.ss.android.ugc.aweme.tools.beauty.service.BeautyFilterConfig;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS107S0400000_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes24.dex */
public final class PrimaryPanelBeautySource implements InterfaceC1393240mFb {
    public final InterfaceC1393400mFr LIZ;
    public final BeautyFilterConfig LIZIZ;
    public final Gson LIZJ;
    public final BeautySourceHelper LIZLLL;
    public volatile List<BeautyCategory> LJ;
    public final SafeMutableLiveData<Boolean> LJFF;
    public final SafeMutableLiveData<Boolean> LJI;
    public final SafeMutableLiveData<List<BeautyComposerInfo>> LJII;
    public final LikeSetArrayList<BeautyComposerInfo> LJIIIIZZ;
    public final C694510R5y<ArrayList<BeautyComposerInfo>> LJIIIZ;
    public final Map<String, LikeSetArrayList<BeautyComposerInfo>> LJIIJ;
    public final Lazy LJIIJJI;
    public final SafeMutableLiveData<ComposerBeauty> LJIIL;
    public final BeautyDownloadManager LJIILIIL;
    public final SafeMutableLiveData<Map<String, Integer>> LJIILJJIL;
    public final SafeMutableLiveData<LikeSetConcurrentArrayList<ComposerBeauty>> LJIILL;
    public InterfaceC1392960mF9 LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final C1393560mG7 LJIJ;
    public final C1393290mFg LJIJI;
    public boolean LJIJJ;
    public final CoroutineScope LJIJJLI;
    public String LJIL;
    public final LikeSetArrayList<BeautyComposerInfo> LJJ;
    public final Lazy LJJI;
    public final List<C0TM5> LJJIFFI;
    public final Lazy LJJII;
    public final RenamedArrayMap<BeautyCategory, List<ComposerBeauty>> LJJIII;
    public BeautyCategoryGender LJJIIJ;
    public C1394050mGu LJJIIJZLJL;
    public List<BeautyCategory> LJJIIZ;
    public boolean LJJIIZI;
    public final SafeMutableLiveData<List<BeautyComposerInfo>> LJJIJ;
    public final C1393000mFD LJJIJIIJI;

    @Override // X.InterfaceC1393240mFb
    public final LikeSetArrayList<BeautyComposerInfo> LJIIIZ() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC1393240mFb
    public final SafeMutableLiveData<Boolean> LJIIJ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1393240mFb
    public final SafeMutableLiveData<ComposerBeauty> LJIIZILJ() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC1393240mFb
    public final SafeMutableLiveData<Map<String, Integer>> LJIJI() {
        return this.LJIILJJIL;
    }

    @Override // X.InterfaceC1393240mFb
    public final Map<String, LikeSetArrayList<BeautyComposerInfo>> LJIL() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC1393240mFb
    public final SafeMutableLiveData<LikeSetConcurrentArrayList<ComposerBeauty>> LJJI() {
        return this.LJIILL;
    }

    @Override // X.InterfaceC1393240mFb
    public final C694510R5y<ArrayList<BeautyComposerInfo>> LJJIFFI() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC1393240mFb
    public final BeautyDownloadManager LJJII() {
        return this.LJIILIIL;
    }

    @Override // X.InterfaceC1393240mFb
    public final List<BeautyCategory> LJJIIJZLJL() {
        return this.LJ;
    }

    @Override // X.InterfaceC1393240mFb
    public final List<BeautyCategory> LJJIIZ() {
        return this.LJJIIZ;
    }

    @Override // X.InterfaceC1393240mFb
    public final BeautyFilterConfig LJJJJIZL() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1393240mFb
    public final SafeMutableLiveData<List<BeautyComposerInfo>> LJJJJJL() {
        return this.LJJIJ;
    }

    @Override // X.InterfaceC1393240mFb
    public final BeautyCategoryGender getCurGender() {
        return this.LJJIIJ;
    }

    @Override // X.InterfaceC1393240mFb
    public final SafeMutableLiveData<List<BeautyComposerInfo>> getInitComposerNodes() {
        return this.LJII;
    }

    @Override // X.InterfaceC1393240mFb
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // X.InterfaceC1393240mFb
    public final String LJJIJL() {
        String str = this.LJIL;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1393240mFb
    public final boolean LJJIL() {
        return this.LIZ.LIZLLL();
    }

    @Override // X.InterfaceC1393240mFb
    public final synchronized void LJIILJJIL() {
        LJLIL(false);
    }

    @Override // X.InterfaceC1393240mFb
    public final boolean LJJIJIIJIL() {
        C690830QwY.LIZ.getClass();
        return C690830QwY.LIZ();
    }

    @Override // X.InterfaceC1393240mFb
    public final List<ComposerBeauty> LJJJ() {
        return C1393170mFU.LIZLLL(this.LJ, new ALambdaS913S0100000_29(this, 595));
    }

    public final C0TM6 LJJLIIIJJIZ() {
        return (C0TM6) this.LJJI.getValue();
    }

    public final C1393270mFe LJJLIIIJL() {
        return (C1393270mFe) this.LJIIZILJ.getValue();
    }

    @Override // X.InterfaceC1393240mFb
    public final void r6() {
        C1393510mG2.LIZ(this, new C1393880mGd(this.LJJ));
        LJLIL(true);
    }

    @Override // X.InterfaceC1393240mFb
    public final void release() {
        this.LJIILIIL.LIZLLL().LJ().clear();
    }

    @Override // X.InterfaceC1393240mFb
    public final C705770RfY LJIJJLI() {
        BeautyContext beautyContext = BeautyContext.INSTANCE;
        int i = 0;
        if (!beautyContext.useMInstantBeauty()) {
            return new C705770RfY(0, 0);
        }
        if (beautyContext.getBeautificationMode() == 2) {
            i = 1;
        }
        return new C705770RfY(i ^ 1, 1);
    }

    public final boolean LJJJLIIL() {
        if (this.LIZIZ.getBeautyOptimizeEffectChange() == 1 || this.LIZIZ.getBeautyOptimizeEffectChange() == 2) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJI() {
        if (!this.LJIIIIZZ.isEmpty()) {
            this.LJJ.clear();
            this.LJJ.addAll(this.LJIIIIZZ);
        }
        C1393510mG2.LIZ(this, new C1393880mGd(new ArrayList()));
        LJLIL(true);
    }

    @Override // X.InterfaceC1393240mFb
    public final BeautyMetadata Sd() {
        BeautyMetadata beautyMetadata = new BeautyMetadata();
        List<ComposerBeauty> listLIZLLL = C1393170mFU.LIZLLL(this.LJ, new ALambdaS913S0100000_29(this, 597));
        beautyMetadata.setBeautyName(CollectionsKt___CollectionsKt.joinToString$default(listLIZLLL, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS387S0000000_29.get$arr$(213), 30, null));
        beautyMetadata.setBeautyStrength(CollectionsKt___CollectionsKt.joinToString$default(listLIZLLL, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, new ALambdaS913S0100000_29(this, 596), 30, null));
        beautyMetadata.setBeautyId(CollectionsKt___CollectionsKt.joinToString$default(listLIZLLL, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS387S0000000_29.get$arr$(214), 30, null));
        beautyMetadata.setBeautyRes(CollectionsKt___CollectionsKt.joinToString$default(listLIZLLL, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS387S0000000_29.get$arr$(215), 30, null));
        return beautyMetadata;
    }

    @Override // X.InterfaceC1393240mFb
    public final ComposerBeautyBuriedInfoCopy LJJ() {
        if (this.LJIJJ) {
            return new ComposerBeautyBuriedInfoCopy(0, 0, 0, new ArrayList());
        }
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        ArrayList arrayList = new ArrayList();
        ALambdaS107S0400000_29 aLambdaS107S0400000_29 = new ALambdaS107S0400000_29(arrayList, (ArrayList<BeautifyInfo>) this, (PrimaryPanelBeautySource) intRef2, intRef, (Ref.IntRef) 10);
        for (BeautyCategory beautyCategory : this.LJ) {
            if (beautyCategory.getBeautyCategoryExtra().getExclusive()) {
                Iterator<T> it = beautyCategory.getBeautyList().iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (((ComposerBeauty) next).getSelected()) {
                            if (next != null) {
                                aLambdaS107S0400000_29.invoke(next);
                            }
                        }
                    }
                }
            } else {
                for (ComposerBeauty composerBeauty : beautyCategory.getBeautyList()) {
                    if (composerBeauty.isCollectionType()) {
                        List<ComposerBeauty> childList = composerBeauty.getChildList();
                        if (childList != null) {
                            Iterator<T> it2 = childList.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    Object next2 = it2.next();
                                    if (((ComposerBeauty) next2).getSelected()) {
                                        if (next2 != null) {
                                            aLambdaS107S0400000_29.invoke(next2);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        aLambdaS107S0400000_29.invoke(composerBeauty);
                    }
                }
            }
        }
        int i = intRef.element;
        InterfaceC1394270mHG interfaceC1394270mHGUseComposer = BeautyContext.INSTANCE.useComposer();
        int i2 = 0;
        if (interfaceC1394270mHGUseComposer != null && interfaceC1394270mHGUseComposer.LIZ()) {
            i2 = 1;
        }
        return new ComposerBeautyBuriedInfoCopy(i, i2, intRef2.element, arrayList);
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJJIJLIJ(C1394050mGu c1394050mGu) {
        this.LJJIIJZLJL = c1394050mGu;
    }

    @Override // X.InterfaceC1393240mFb
    public final void LIZIZ(boolean z) {
        this.LIZ.LIZIZ(z);
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJJIZ(InterfaceC1392960mF9 filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.LJIILLIIL = filter;
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJJJIL(boolean z) {
        this.LIZ.LJFF(z);
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJIIJJI(ComposerBeauty composerBeauty) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        this.LIZ.LJIJI(composerBeauty, this.LJJIIJ);
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJIIL(ComposerBeauty composerBeauty) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        this.LIZ.LJIJJ(composerBeauty, this.LJJIIJ);
    }

    @Override // X.InterfaceC1393240mFb
    public final String LJIILIIL(String str) {
        return this.LIZ.LJIIJ(this.LJJIIJ, str);
    }

    @Override // X.InterfaceC1393240mFb
    public final String LJJIIJ(ComposerBeauty parentBeauty) {
        Intrinsics.checkNotNullParameter(parentBeauty, "parentBeauty");
        return this.LIZ.LJIJ(parentBeauty, this.LJJIIJ);
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJJIJ(ComposerBeauty composerBeauty) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        this.LIZ.LJI(composerBeauty, this.LJJIIJ);
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJJIJIL(ComposerBeauty composerBeauty) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        this.LIZ.LJIIIIZZ(composerBeauty, this.LJJIIJ);
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJJJJI(ComposerBeauty composerBeauty) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        this.LIZ.LJIILJJIL(composerBeauty, this.LJJIIJ);
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJJJJL(ComposerBeauty composerBeauty) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        LJJJJLI(composerBeauty, false);
    }

    @Override // X.InterfaceC1393240mFb
    public final String LJJJJLL(ComposerBeauty parentBeauty) {
        Intrinsics.checkNotNullParameter(parentBeauty, "parentBeauty");
        return this.LIZ.LJIIL(parentBeauty, this.LJJIIJ);
    }

    @Override // X.InterfaceC1393240mFb
    public final boolean LJJJJZ(BeautyCategory category) {
        Intrinsics.checkNotNullParameter(category, "category");
        return C0LYB.LIZ(category);
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJJJJZI(Function2<? super String, ? super String, int[]> composerNodeExclusionChecker) {
        Intrinsics.checkNotNullParameter(composerNodeExclusionChecker, "composerNodeExclusionChecker");
        this.LIZLLL.LIZ(this, this.LJIJJLI, composerNodeExclusionChecker);
    }

    public static final void LJJJLL(ComposerBeauty composerBeauty) {
        composerBeauty.setSelected(false);
        composerBeauty.setShowDot(false);
        composerBeauty.setAdd2Nodes(false);
        composerBeauty.setProgressValue(0);
        composerBeauty.setEnable(true);
    }

    public final boolean LIZLLL(ComposerBeauty composerBeauty) {
        if (composerBeauty.getExtra().getDisableCache() && !this.LIZIZ.getAutoApplyBeauty()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJFF(C1393710mGM beautySequence) {
        Intrinsics.checkNotNullParameter(beautySequence, "beautySequence");
        C1393270mFe c1393270mFeLJJLIIIJL = LJJLIIIJL();
        c1393270mFeLJJLIIIJL.getClass();
        synchronized (c1393270mFeLJJLIIIJL) {
            c1393270mFeLJJLIIIJL.LIZJ.add(beautySequence);
        }
        c1393270mFeLJJLIIIJL.LIZLLL();
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJIJ(BeautyCategory beautyCategory) {
        Intrinsics.checkNotNullParameter(beautyCategory, "beautyCategory");
        this.LIZ.LJIIZILJ(this.LJJIIJ, beautyCategory.getCategoryResponse().getId());
        this.LJIL = beautyCategory.getCategoryResponse().getName();
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJJJI(BeautyCategoryGender value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJJIIJ = value;
        C1393270mFe c1393270mFeLJJLIIIJL = LJJLIIIJL();
        c1393270mFeLJJLIIIJL.getClass();
        c1393270mFeLJJLIIIJL.LIZLLL = value;
        LJJLIIIJL().LIZJ();
    }

    public final void LJLIIL(ComposerBeauty composerBeauty) {
        LikeSetConcurrentArrayList<ComposerBeauty> value = this.LJIILL.getValue();
        if (value != null) {
            value.add(composerBeauty);
        }
        SafeMutableLiveData<LikeSetConcurrentArrayList<ComposerBeauty>> safeMutableLiveData = this.LJIILL;
        C1393010mFE.LIZ(safeMutableLiveData, safeMutableLiveData.getValue());
    }

    public static final void LJJJLZIJ(ComposerBeauty composerBeauty) {
        if (composerBeauty.isCollectionType()) {
            List<ComposerBeauty> childList = composerBeauty.getChildList();
            if (childList != null) {
                Iterator<T> it = childList.iterator();
                while (it.hasNext()) {
                    LJJJLL((ComposerBeauty) it.next());
                }
            }
            LJJJLL(composerBeauty);
            return;
        }
        LJJJLL(composerBeauty);
    }

    public static final void LJJZZIII(List<ComposerBeauty> list) {
        Object next;
        Iterator<T> it = list.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!((ComposerBeauty) next).getExtra().getDefault());
        ComposerBeauty composerBeauty = (ComposerBeauty) next;
        if (composerBeauty != null) {
            composerBeauty.setSelected(true);
        } else {
            if (!(!list.isEmpty())) {
                return;
            }
            list.get(0).setSelected(true);
        }
    }

    public static final void LJL(List<ComposerBeauty> list) {
        Object next;
        Iterator<T> it = list.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!((ComposerBeauty) next).getCategoryExtra().getBeautyModeDefault());
        ComposerBeauty composerBeauty = (ComposerBeauty) next;
        if (composerBeauty != null) {
            composerBeauty.setSelected(true);
        } else {
            if (!(!list.isEmpty())) {
                return;
            }
            list.get(0).setSelected(true);
        }
    }

    public static final void LJLI(List<BeautyCategory> list) {
        BeautyCategory next;
        Iterator<BeautyCategory> it = list.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!next.getBeautyCategoryExtra().getDefault());
        BeautyCategory beautyCategory = next;
        if (beautyCategory != null) {
            beautyCategory.setSelected(true);
        } else {
            if (!(!list.isEmpty())) {
                return;
            }
            list.get(0).setSelected(true);
        }
    }

    @Override // X.InterfaceC1393240mFb
    public final boolean LJIJJ(ComposerBeauty composerBeauty) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        if (!composerBeauty.getExtra().isNone() && !LJJLIIIJLJLI(composerBeauty).LIZJ.booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJJIIZI(ComposerBeauty composerBeauty) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        if (!this.LJIILIIL.LJ(composerBeauty, false)) {
            this.LJIILIIL.LJII(new C1392130mDo(composerBeauty), this.LJJIJIIJI);
            BeautyDownloadManager.LIZIZ(this.LJIILIIL, new C1392130mDo(composerBeauty));
        }
    }

    public final boolean LJJLIIJ(ComposerBeauty composerBeauty) {
        boolean zLJFF = this.LJIILIIL.LJFF(composerBeauty);
        if (!zLJFF) {
            BeautyLog beautyLog = BeautyLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isDownloaded: ");
            sb.append(zLJFF);
            sb.append(",effect= ");
            sb.append(composerBeauty.getEffect());
            beautyLog.e(StringBuilderCache.release(sb));
        }
        return zLJFF;
    }

    public final void LJJLL(List<BeautyCategory> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJJIIZ = value;
        Keva keva = C1392610mEa.LIZ;
        String strLIZIZ = C1392610mEa.LIZIZ(this.LIZIZ.getDefaultGender().getFlag());
        BeautyCategoryGender defaultGender = BeautyCategoryGender.FEMALE;
        if (!Intrinsics.areEqual(strLIZIZ, defaultGender.getFlag())) {
            defaultGender = BeautyCategoryGender.MALE;
            if (!Intrinsics.areEqual(strLIZIZ, defaultGender.getFlag())) {
                defaultGender = this.LIZIZ.getDefaultGender();
            }
        }
        LJJJJ(false, defaultGender);
    }

    @Override // X.InterfaceC1393240mFb
    public final int LJJIII(String categoryName) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Iterator<BeautyCategory> it = this.LJ.iterator();
        while (true) {
            if (it.hasNext()) {
                BeautyCategory next = it.next();
                if (Intrinsics.areEqual(categoryName, next.getCategoryResponse().getName())) {
                    boolValueOf = Boolean.valueOf(LJ(next.getCategoryResponse().getId(), this.LIZIZ.getBeautySwitchStatus()));
                    break;
                }
            } else {
                boolValueOf = null;
                break;
            }
        }
        return Intrinsics.areEqual(boolValueOf, Boolean.TRUE) ? 1 : 0;
    }

    public final Tuple3<Integer, Integer, Boolean> LJJLIIIJLJLI(ComposerBeauty composerBeauty) {
        int i;
        boolean z;
        List<ComposerBeautyExtraBeautify.ItemsBean> items = composerBeauty.getBeautifyExtra().getItems();
        int i2 = 0;
        if (items != null && !items.isEmpty()) {
            C1393790mGU c1393790mGULIZIZ = C1393780mGT.LIZIZ(new C1393790mGU(items.get(0).getDoubleDirection(), items.get(0).getMax(), items.get(0).getMin(), LJJJJJ(composerBeauty, items.get(0).getTag(), items.get(0).getValue()), 0, items.get(0).getValue(), 1676));
            composerBeauty.setDefaultProgress(c1393790mGULIZIZ.LJII);
            i2 = c1393790mGULIZIZ.LJFF;
            i = c1393790mGULIZIZ.LIZIZ;
            z = c1393790mGULIZIZ.LJIIIIZZ;
        } else {
            i = 0;
            z = false;
        }
        return new Tuple3<>(Integer.valueOf(i2), Integer.valueOf(i), Boolean.valueOf(z));
    }

    public final synchronized void LJJLIIIJLLLLLLLZ(BeautyCategoryGender beautyCategoryGender) {
        ArrayList arrayList = new ArrayList();
        for (BeautyCategory beautyCategory : this.LJJIIZ) {
            if (Intrinsics.areEqual(beautyCategory.getBeautyCategoryExtra().getPanelType(), beautyCategoryGender.getFlag()) || Intrinsics.areEqual(beautyCategory.getBeautyCategoryExtra().getPanelType(), BeautyCategoryGender.ALL.getFlag())) {
                arrayList.add(beautyCategory);
            }
        }
        this.LJ = arrayList;
        C1393010mFE.LIZ(this.LJI, Boolean.TRUE);
        BuildersKt__Builders_commonKt.launch$default(this.LJIJJLI, null, null, new PrimaryPanelBeautySource$initComposerNodes$2(this, arrayList, null), 3, null);
        if (!this.LIZIZ.getBeautyEffectOptimize()) {
            LJJLIL(arrayList);
        }
    }

    public final BeautyCategoryExtra LJJLJLI(EffectCategoryResponse effectCategoryResponse) {
        boolean z;
        String extra = effectCategoryResponse.getExtra();
        if (extra != null && extra.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            BeautyCategoryExtra beautyCategoryExtra = (BeautyCategoryExtra) this.LIZJ.fromJson(effectCategoryResponse.getExtra(), BeautyCategoryExtra.class);
            if (beautyCategoryExtra.getPrimaryPanelName().length() > 0 && effectCategoryResponse.isDefault()) {
                beautyCategoryExtra.setBeautyModeDefault(effectCategoryResponse.isDefault());
            }
            InterfaceC1392960mF9 interfaceC1392960mF9 = this.LJIILLIIL;
            BeautyFilterConfig beautyFilterConfig = this.LIZIZ;
            Intrinsics.checkNotNull(beautyCategoryExtra);
            if (interfaceC1392960mF9.LIZ(beautyFilterConfig, beautyCategoryExtra)) {
                InterfaceC1392960mF9 interfaceC1392960mF92 = this.LJIILLIIL;
                BeautyFilterConfig beautyFilterConfig2 = this.LIZIZ;
                Intrinsics.checkNotNull(beautyCategoryExtra);
                if (interfaceC1392960mF92.LIZIZ(beautyFilterConfig2, beautyCategoryExtra)) {
                    return beautyCategoryExtra;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.bea.man.pri8", "pabeacatex", "java/lang/Exception", ProfileManager.VERSION);
            BeautyLog.LIZ.e(O.C("parseBeautyCategoryExtra , ", Log.getStackTraceString(e)));
        }
        return null;
    }

    public final void LJJLIL(List<BeautyCategory> list) {
        Object next;
        for (BeautyCategory beautyCategory : list) {
            if (C0LYB.LIZ(beautyCategory)) {
                for (ComposerBeauty composerBeauty : beautyCategory.getBeautyList()) {
                    ArrayList arrayList = new ArrayList();
                    List<ComposerBeauty> childList = composerBeauty.getChildList();
                    if (childList != null) {
                        for (ComposerBeauty composerBeauty2 : childList) {
                            if (!C1393170mFU.LJIIIIZZ(composerBeauty2)) {
                                if (LIZLLL(composerBeauty2)) {
                                    LJJLJ(composerBeauty2, this, arrayList);
                                }
                            } else {
                                List<ComposerBeauty> childList2 = composerBeauty2.getChildList();
                                if (childList2 != null) {
                                    Iterator<T> it = childList2.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            next = it.next();
                                            if (((ComposerBeauty) next).getSelected()) {
                                                break;
                                            }
                                        } else {
                                            next = null;
                                            break;
                                        }
                                    }
                                    ComposerBeauty composerBeauty3 = (ComposerBeauty) next;
                                    if (composerBeauty3 != null) {
                                        LJJLJ(composerBeauty3, this, arrayList);
                                    }
                                }
                            }
                        }
                    }
                    LikeSetArrayList<BeautyComposerInfo> likeSetArrayList = new LikeSetArrayList<>();
                    LJLIIIL(arrayList, likeSetArrayList);
                    if (((LinkedHashMap) this.LJIIJ).get(composerBeauty.getCategoryExtra().getCategoryId()) == null) {
                        this.LJIIJ.put(composerBeauty.getCategoryExtra().getCategoryId(), new LikeSetArrayList<>());
                    }
                    LikeSetArrayList likeSetArrayList2 = (LikeSetArrayList) ((LinkedHashMap) this.LJIIJ).get(composerBeauty.getCategoryExtra().getCategoryId());
                    if (likeSetArrayList2 != null) {
                        likeSetArrayList2.addAll(likeSetArrayList);
                    }
                }
            }
        }
    }

    public final void LJLIL(boolean z) {
        Function1<Function0<Unit>, Boolean> updateComposerNodesInterceptor;
        if (!z && (updateComposerNodesInterceptor = this.LIZIZ.getUpdateComposerNodesInterceptor()) != null && updateComposerNodesInterceptor.invoke(new ALambdaS860S0100000_29(this, 775)).booleanValue()) {
            return;
        }
        SafeMutableLiveData<List<BeautyComposerInfo>> safeMutableLiveData = this.LJII;
        List<BeautyCategory> list = this.LJ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            BeautyCategory beautyCategory = (BeautyCategory) obj;
            if (LJ(beautyCategory.getCategoryResponse().getId(), this.LIZIZ.getBeautySwitchStatus()) && (!C0LYB.LIZ(beautyCategory) || !this.LIZ.LIZ())) {
                arrayList.add(obj);
            }
        }
        LikeSetArrayList likeSetArrayList = new LikeSetArrayList();
        Iterator<BeautyComposerInfo> it = this.LJIIIIZZ.iterator();
        while (it.hasNext()) {
            BeautyComposerInfo next = it.next();
            String str = next.c;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                for (ComposerBeauty composerBeauty : ((BeautyCategory) it2.next()).getBeautyList()) {
                    if (composerBeauty.isBeautyMode()) {
                        List<ComposerBeauty> childList = composerBeauty.getChildList();
                        if (childList != null) {
                            Iterator<T> it3 = childList.iterator();
                            while (it3.hasNext()) {
                                if (LJJJZ(this, str, (ComposerBeauty) it3.next())) {
                                    likeSetArrayList.add(next);
                                    break;
                                }
                            }
                        } else {
                            continue;
                        }
                    } else if (LJJJZ(this, str, composerBeauty)) {
                        likeSetArrayList.add(next);
                        break;
                        break;
                    }
                }
            }
        }
        C1393010mFE.LIZ(safeMutableLiveData, likeSetArrayList);
    }

    @Override // X.InterfaceC1393240mFb
    public final void LIZJ(String categoryId, boolean z) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        this.LIZ.LIZJ(categoryId, z);
    }

    @Override // X.InterfaceC1393240mFb
    public final boolean LJ(String categoryId, boolean z) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        return this.LIZ.LJ(categoryId, z);
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJJIJIIJI(final String panel, final InterfaceC1392940mF7 interfaceC1392940mF7) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        final Stopwatch stopwatchCreateStarted = Stopwatch.createStarted();
        C413780G4f.LJ(new IFetchEffectChannelListener() { // from class: X.0mF8
            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
                C1394050mGu c1394050mGu = this.LIZ.LJJIIJZLJL;
                if (c1394050mGu != null) {
                    long jElapsed = stopwatchCreateStarted.elapsed(TimeUnit.MILLISECONDS);
                    InterfaceC1393130mFQ interfaceC1393130mFQ = c1394050mGu.LIZ;
                    if (interfaceC1393130mFQ != null) {
                        interfaceC1393130mFQ.LJIILJJIL(0, jElapsed);
                    }
                }
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new PrimaryPanelBeautySource$sendRequest$1$onSuccess$1(effectChannelResponse2, panel, interfaceC1392940mF7, this.LIZ, null), 3, null);
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
            public final void onFail(ExceptionResult exceptionResult) {
                String msg;
                Exception exception;
                C1394050mGu c1394050mGu = this.LIZ.LJJIIJZLJL;
                if (c1394050mGu != null) {
                    long jElapsed = stopwatchCreateStarted.elapsed(TimeUnit.MILLISECONDS);
                    InterfaceC1393130mFQ interfaceC1393130mFQ = c1394050mGu.LIZ;
                    if (interfaceC1393130mFQ != null) {
                        interfaceC1393130mFQ.LJIILJJIL(1, jElapsed);
                    }
                }
                String str = panel;
                if (exceptionResult == null || (msg = exceptionResult.getMsg()) == null) {
                    msg = "request fail";
                }
                C1389700m9t.LIZIZ(1, str, msg);
                InterfaceC1392940mF7 interfaceC1392940mF72 = interfaceC1392940mF7;
                if (interfaceC1392940mF72 != null) {
                    if (exceptionResult != null) {
                        exception = exceptionResult.getException();
                    } else {
                        exception = null;
                    }
                    interfaceC1392940mF72.onFail(new Exception(exception));
                }
                if (exceptionResult != null) {
                    BeautyLog beautyLog = BeautyLog.LIZ;
                    Exception exception2 = exceptionResult.getException();
                    beautyLog.getClass();
                    BeautyLog.LIZ(exception2);
                }
            }
        }, (C0GDR) this.LJIIJJI.getValue(), panel);
    }

    public static final void LJJL(ArrayList arrayList, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ComposerBeauty composerBeauty = (ComposerBeauty) it.next();
            if (composerBeauty.isCollectionType()) {
                List<ComposerBeauty> childList = composerBeauty.getChildList();
                if (childList != null && !childList.isEmpty()) {
                    arrayList.addAll(childList);
                }
            } else {
                arrayList.add(composerBeauty);
            }
        }
    }

    public static final void LJLILLLLZI(ComposerBeauty composerBeauty, PrimaryPanelBeautySource primaryPanelBeautySource) {
        if (composerBeauty.isCollectionType()) {
            List<ComposerBeauty> childList = composerBeauty.getChildList();
            if (childList != null && !childList.isEmpty()) {
                for (ComposerBeauty composerBeauty2 : childList) {
                    composerBeauty2.setDownloadState(primaryPanelBeautySource.LJIILIIL.LIZJ(composerBeauty2, false));
                }
                return;
            }
            return;
        }
        composerBeauty.setDownloadState(primaryPanelBeautySource.LJIILIIL.LIZJ(composerBeauty, false));
    }

    public static final void LJJZ(PrimaryPanelBeautySource primaryPanelBeautySource, List<ComposerBeauty> list) {
        Object next;
        Iterator<T> it = list.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!((ComposerBeauty) next).getExtra().getDefault());
        ComposerBeauty composerBeauty = (ComposerBeauty) next;
        if (composerBeauty != null) {
            composerBeauty.setSelected(true);
            primaryPanelBeautySource.LJJJJL(composerBeauty);
            primaryPanelBeautySource.LJJIJIL(composerBeauty);
            primaryPanelBeautySource.LJJJJI(composerBeauty);
            return;
        }
        if (!(!list.isEmpty())) {
            return;
        }
        list.get(0).setSelected(true);
        primaryPanelBeautySource.LJJJJL(list.get(0));
        primaryPanelBeautySource.LJJIJIL(list.get(0));
        primaryPanelBeautySource.LJJJJI(list.get(0));
    }

    public static final void LJJZZI(PrimaryPanelBeautySource primaryPanelBeautySource, List<ComposerBeauty> list) {
        Object next;
        Iterator<T> it = list.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!((ComposerBeauty) next).getExtra().getDefault());
        ComposerBeauty composerBeauty = (ComposerBeauty) next;
        if (composerBeauty != null) {
            composerBeauty.setSelected(true);
            primaryPanelBeautySource.LJJJJL(composerBeauty);
            primaryPanelBeautySource.LIZ.LJIILJJIL(composerBeauty, primaryPanelBeautySource.LJJIIJ);
        } else {
            if (!(!list.isEmpty())) {
                return;
            }
            list.get(0).setSelected(true);
            primaryPanelBeautySource.LJJJJL(list.get(0));
            primaryPanelBeautySource.LIZ.LJIILJJIL(list.get(0), primaryPanelBeautySource.LJJIIJ);
        }
    }

    @Override // X.InterfaceC1393240mFb
    public final synchronized void LJJJJ(boolean z, BeautyCategoryGender gender) {
        int detectFemaleCount;
        Intrinsics.checkNotNullParameter(gender, "gender");
        if (this.LIZIZ.isConvertKey()) {
            Keva keva = C1392610mEa.LIZ;
            C1392610mEa.LIZ(this.LJJIIZ);
        }
        if (!this.LJIILLIIL.LIZJ(this.LIZIZ, this.LJJIIZ)) {
            return;
        }
        if (z && gender == BeautyCategoryGender.FEMALE && (detectFemaleCount = this.LIZ.getDetectFemaleCount()) < 3) {
            this.LIZ.saveDetectFemaleCount(detectFemaleCount + 1);
        }
        if (!this.LJJIIZI && this.LJJIIJ == gender && this.LJIJJ) {
            return;
        }
        this.LJJIIZI = false;
        LJJJI(gender);
        Keva keva2 = C1392610mEa.LIZ;
        C1392610mEa.LJ(this.LJJIIJ.getFlag());
        BeautyLog beautyLog = BeautyLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("curGender:");
        sb.append(this.LJJIIJ.getFlag());
        String strRelease = StringBuilderCache.release(sb);
        beautyLog.getClass();
        BeautyLog.LIZIZ(strRelease);
        LJJLIIIJLLLLLLLZ(gender);
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJJJJLI(ComposerBeauty composerBeauty, boolean z) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        if (composerBeauty.isBeautyMode()) {
            composerBeauty.setShowDot(false);
            return;
        }
        if (C1393170mFU.LJFF(composerBeauty) && !LJIJJ(composerBeauty) && composerBeauty.getEnable()) {
            ComposerBeauty composerBeautyLIZIZ = C1393170mFU.LIZIZ(composerBeauty, this.LJ);
            if (composerBeautyLIZIZ != null) {
                composerBeautyLIZIZ.setShowDot(!z);
            }
            composerBeauty.setShowDot(false);
            return;
        }
        if (!C1393170mFU.LJII(composerBeauty) && !LJIJJ(composerBeauty) && composerBeauty.getEnable()) {
            ComposerBeauty composerBeautyLIZIZ2 = C1393170mFU.LIZIZ(composerBeauty, this.LJ);
            if (composerBeautyLIZIZ2 != null) {
                composerBeautyLIZIZ2.setShowDot(false);
            }
            composerBeauty.setShowDot(!z);
            return;
        }
        ComposerBeauty composerBeautyLIZIZ3 = C1393170mFU.LIZIZ(composerBeauty, this.LJ);
        if (composerBeautyLIZIZ3 != null) {
            composerBeautyLIZIZ3.setShowDot(false);
        }
        composerBeauty.setShowDot(false);
    }

    public final List<BeautyComposerInfo> LJLJI(ComposerBeauty composerBeauty, C1392130mDo c1392130mDo) {
        boolean zLIZLLL;
        ArrayList arrayList = new ArrayList();
        if (Intrinsics.areEqual(c1392130mDo.LIZIZ, composerBeauty.getEffect().getUnzipPath()) && !LJIJJ(composerBeauty) && this.LJIILIIL.LJ(composerBeauty, false) && C1393170mFU.LJI(composerBeauty)) {
            if (C1393170mFU.LJIIIZ(composerBeauty)) {
                zLIZLLL = composerBeauty.getSelected();
            } else {
                zLIZLLL = LIZLLL(composerBeauty);
            }
            if (zLIZLLL) {
                List<BeautyComposerInfo> listLJJLIIIJJI = LJJLIIIJJI(composerBeauty, false, false);
                if (!listLJJLIIIJJI.isEmpty()) {
                    composerBeauty.setAdd2Nodes(true);
                    C1393510mG2.LIZ(this, new C1393890mGe(listLJJLIIIJJI));
                    arrayList.addAll(listLJJLIIIJJI);
                    LJLIIL(composerBeauty);
                    this.LIZ.LJIIJJI(composerBeauty.needFaceDetect());
                }
            }
        }
        return arrayList;
    }

    public final void LJLIIIL(List<ComposerBeauty> list, LikeSetArrayList<BeautyComposerInfo> likeSetArrayList) {
        LJJLIIIJL().LJ(list, new ALambdaS913S0100000_29(this, 598));
        boolean z = false;
        for (ComposerBeauty composerBeauty : list) {
            if (Intrinsics.areEqual(composerBeauty.getEffect().getEffectId(), "EFFECT_ID_TYPE_FILTER")) {
                likeSetArrayList.add(new BeautyComposerInfo("EFFECT_ID_TYPE_FILTER", "", "", ""));
                if (composerBeauty.needFaceDetect()) {
                    z = true;
                }
            } else {
                List<BeautyComposerInfo> listLJJLIIIJJI = LJJLIIIJJI(composerBeauty, false, false);
                if (!listLJJLIIIJJI.isEmpty()) {
                    composerBeauty.setAdd2Nodes(true);
                    likeSetArrayList.addAll(listLJJLIIIJJI);
                    if (composerBeauty.needFaceDetect()) {
                        z = true;
                    }
                }
            }
        }
        SafeMutableLiveData<LikeSetConcurrentArrayList<ComposerBeauty>> safeMutableLiveData = this.LJIILL;
        LikeSetConcurrentArrayList likeSetConcurrentArrayList = new LikeSetConcurrentArrayList();
        if (!list.isEmpty()) {
            for (ComposerBeauty composerBeauty2 : list) {
                if (composerBeauty2 != null) {
                    likeSetConcurrentArrayList.add(composerBeauty2);
                }
            }
        }
        C1393010mFE.LIZ(safeMutableLiveData, likeSetConcurrentArrayList);
        this.LIZ.LJIIJJI(z);
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJIIIIZZ(ComposerBeauty composerBeauty, InterfaceC1394070mGw interfaceC1394070mGw) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        if (this.LJIILIIL.LJ(composerBeauty, false) && C1393170mFU.LJI(composerBeauty)) {
            if (!C1393170mFU.LJIIIZ(composerBeauty) || composerBeauty.getSelected()) {
                List listLJJLIIIJJI = LJJLIIIJJI(composerBeauty, false, false);
                if (C1393170mFU.LJIIIZ(composerBeauty)) {
                    List<ComposerBeauty> listLJ = C1393170mFU.LJ(composerBeauty, this.LJ);
                    ComposerBeauty composerBeauty2 = null;
                    if ((!((ArrayList) listLJ).isEmpty()) && listLJ != null) {
                        ArrayList arrayList = new ArrayList();
                        Iterator<ComposerBeauty> it = listLJ.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            ComposerBeauty next = it.next();
                            ComposerBeauty composerBeauty3 = next;
                            if (composerBeauty3.getAdd2Nodes() && !Intrinsics.areEqual(composerBeauty3, composerBeauty)) {
                                composerBeauty2 = next;
                                break;
                            }
                        }
                        ComposerBeauty composerBeauty4 = composerBeauty2;
                        if (composerBeauty4 != null) {
                            composerBeauty4.setAdd2Nodes(false);
                            C1393710mGM c1393710mGM = new C1393710mGM(composerBeauty.getEffect().getEffectId(), 1);
                            C1393270mFe c1393270mFeLJJLIIIJL = LJJLIIIJL();
                            c1393270mFeLJJLIIIJL.getClass();
                            synchronized (c1393270mFeLJJLIIIJL) {
                                c1393270mFeLJJLIIIJL.LIZJ.remove(c1393710mGM);
                            }
                            c1393270mFeLJJLIIIJL.LIZLLL();
                            arrayList.addAll(LJJLIIIJJI(composerBeauty4, false, false));
                            LikeSetConcurrentArrayList<ComposerBeauty> value = this.LJIILL.getValue();
                            if (value != null) {
                                value.remove(composerBeauty4);
                            }
                        }
                        composerBeauty.setAdd2Nodes(true);
                        LJFF(new C1393710mGM(composerBeauty.getEffect().getEffectId(), 1));
                        interfaceC1394070mGw.LJ(arrayList, listLJJLIIIJJI);
                        C1393510mG2.LIZ(this, new C1393820mGX(arrayList, listLJJLIIIJJI));
                        LJLIIL(composerBeauty);
                        this.LIZ.LJIIJJI(composerBeauty.needFaceDetect());
                        if (!Intrinsics.areEqual(composerBeauty.getCategoryExtra().getParentId(), "null")) {
                            ArrayList arrayList2 = (ArrayList) ((LinkedHashMap) this.LJIIJ).get(composerBeauty.getCategoryExtra().getCategoryId());
                            if (arrayList2 != null) {
                                arrayList2.removeAll(arrayList);
                            }
                            LikeSetArrayList likeSetArrayList = (LikeSetArrayList) ((LinkedHashMap) this.LJIIJ).get(composerBeauty.getCategoryExtra().getCategoryId());
                            if (likeSetArrayList != null) {
                                likeSetArrayList.addAll(listLJJLIIIJJI);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                composerBeauty.setAdd2Nodes(true);
                LJFF(new C1393710mGM(composerBeauty.getEffect().getEffectId(), 1));
                interfaceC1394070mGw.LJFF(listLJJLIIIJJI);
                C1393510mG2.LIZ(this, new C1393890mGe(listLJJLIIIJJI));
                LJLIIL(composerBeauty);
                this.LIZ.LJIIJJI(composerBeauty.needFaceDetect());
                if (!Intrinsics.areEqual(composerBeauty.getCategoryExtra().getParentId(), "null")) {
                    LikeSetArrayList likeSetArrayList2 = (LikeSetArrayList) ((LinkedHashMap) this.LJIIJ).get(composerBeauty.getCategoryExtra().getCategoryId());
                    if (likeSetArrayList2 != null) {
                        likeSetArrayList2.addAll(listLJJLIIIJJI);
                    }
                }
            }
        }
    }

    public final List<ComposerBeauty> LJJLIIIIJ(EffectCategoryResponse effectCategoryResponse, BeautyCategoryExtra beautyCategoryExtra) {
        ArrayList arrayList = new ArrayList();
        Iterator<Effect> it = effectCategoryResponse.getTotalEffects().iterator();
        while (it.hasNext()) {
            ComposerBeauty composerBeautyLJJLI = LJJLI(it.next(), effectCategoryResponse.getId(), beautyCategoryExtra.getExclusive(), null, null, null, beautyCategoryExtra);
            if (composerBeautyLJJLI != null) {
                arrayList.add(composerBeautyLJJLI);
            }
        }
        NoneComposer noneItem = this.LIZIZ.getNoneItem();
        if (noneItem != null) {
            ComposerBeautyExtra composerBeautyExtra = new ComposerBeautyExtra("0", "0", null, null, null, null, null, null, null, null, null, null, null, null, 0, false, null, null, false, false, 0, null, null, null);
            composerBeautyExtra.setNone(true);
            Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
            effect.setEffectId(noneItem.getEffectId());
            effect.setResourceId(noneItem.getResourceId());
            effect.setName(noneItem.getItemName());
            effect.setUnzipPath("");
            arrayList.add(0, new ComposerBeauty(effect, composerBeautyExtra, new ComposerBeautyExtraBeautify(null, null), "", false, false, null, null, null, null, false, false, false, 0, 0, true, false, true, noneItem.getIconResId(), 0, 1, new BeautyCategoryExtra(ProfileManager.VERSION, false, false, BeautyCategoryGender.MALE.getFlag(), false, false, false, "", "", "", new ArrayList(), "", false), false));
        }
        return arrayList;
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJII(ComposerBeauty composerBeauty, String str, float f) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        this.LIZ.LJIILLIIL(composerBeauty, this.LJJIIJ, str, f);
    }

    @Override // X.InterfaceC1393240mFb
    public final float LJJJJJ(ComposerBeauty composerBeauty, String str, float f) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        return this.LIZ.LJIILL(composerBeauty, this.LJJIIJ, str, f);
    }

    public static final void LJJLIIIJ(ComposerBeauty composerBeauty, PrimaryPanelBeautySource primaryPanelBeautySource, List<ComposerBeauty> list) {
        if (!primaryPanelBeautySource.LJJLIIIJJI(composerBeauty, false, false).isEmpty()) {
            ((ArrayList) list).add(composerBeauty);
        }
    }

    public static final void LJJLJ(ComposerBeauty composerBeauty, PrimaryPanelBeautySource primaryPanelBeautySource, List<ComposerBeauty> list) {
        if (!primaryPanelBeautySource.LJJLIIIJJI(composerBeauty, false, false).isEmpty()) {
            ((ArrayList) list).add(composerBeauty);
        }
    }

    public static final void LJJLIIIJILLIZJL(ComposerBeauty composerBeauty, PrimaryPanelBeautySource primaryPanelBeautySource, List<ComposerBeauty> list) {
        Object next;
        if (!C1393170mFU.LJIIIIZZ(composerBeauty)) {
            if (primaryPanelBeautySource.LIZLLL(composerBeauty)) {
                LJJLIIIJ(composerBeauty, primaryPanelBeautySource, list);
                return;
            }
            return;
        }
        List<ComposerBeauty> childList = composerBeauty.getChildList();
        if (childList == null) {
            return;
        }
        Iterator<T> it = childList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((ComposerBeauty) next).getSelected()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ComposerBeauty composerBeauty2 = (ComposerBeauty) next;
        if (composerBeauty2 == null) {
            return;
        }
        LJJLIIIJ(composerBeauty2, primaryPanelBeautySource, list);
    }

    public static final boolean LJJJZ(PrimaryPanelBeautySource primaryPanelBeautySource, String str, ComposerBeauty composerBeauty) {
        Object next;
        if (composerBeauty.isCollectionType()) {
            List<ComposerBeauty> childList = composerBeauty.getChildList();
            if (childList != null) {
                Iterator<T> it = childList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((ComposerBeauty) next).getEffect().getEffectId(), str)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ComposerBeauty composerBeauty2 = (ComposerBeauty) next;
                if (composerBeauty2 != null) {
                    return primaryPanelBeautySource.LJJLIIJ(composerBeauty2);
                }
                return false;
            }
            return false;
        }
        if (Intrinsics.areEqual(composerBeauty.getEffect().getEffectId(), str)) {
            return primaryPanelBeautySource.LJJLIIJ(composerBeauty);
        }
        return false;
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJIILL(ComposerBeauty beautyMode, C1393690mGK c1393690mGK, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(beautyMode, "beautyMode");
        ArrayList arrayList = new ArrayList();
        if (!beautyMode.isLocalItem() && !beautyMode.isBeautyMode()) {
            z2 = false;
        } else {
            z2 = true;
        }
        ComposerBeauty composerBeauty = null;
        if (z2) {
            LikeSetArrayList likeSetArrayList = (LikeSetArrayList) ((LinkedHashMap) this.LJIIJ).get(beautyMode.getCategoryExtra().getCategoryId());
            if (likeSetArrayList != null) {
                arrayList.addAll(likeSetArrayList);
            }
        }
        List<ComposerBeauty> listLJ = C1393170mFU.LJ(beautyMode, this.LJ);
        if ((!((ArrayList) listLJ).isEmpty()) && listLJ != null) {
            ArrayList arrayList2 = new ArrayList();
            if (z) {
                ArrayList arrayList3 = new ArrayList();
                for (ComposerBeauty composerBeauty2 : listLJ) {
                    if (!Intrinsics.areEqual(composerBeauty2, beautyMode)) {
                        arrayList3.add(composerBeauty2);
                    }
                }
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    ComposerBeauty composerBeauty3 = (ComposerBeauty) it.next();
                    composerBeauty3.setAdd2Nodes(false);
                    LikeSetArrayList likeSetArrayList2 = (LikeSetArrayList) ((LinkedHashMap) this.LJIIJ).get(composerBeauty3.getCategoryExtra().getCategoryId());
                    if (likeSetArrayList2 != null) {
                        arrayList2.addAll(likeSetArrayList2);
                    }
                }
            } else {
                Iterator<ComposerBeauty> it2 = listLJ.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    ComposerBeauty next = it2.next();
                    ComposerBeauty composerBeauty4 = next;
                    if (composerBeauty4.getAdd2Nodes() && !Intrinsics.areEqual(composerBeauty4, beautyMode)) {
                        composerBeauty = next;
                        break;
                    }
                }
                ComposerBeauty composerBeauty5 = composerBeauty;
                if (composerBeauty5 != null) {
                    composerBeauty5.setAdd2Nodes(false);
                    LikeSetArrayList likeSetArrayList3 = (LikeSetArrayList) ((LinkedHashMap) this.LJIIJ).get(composerBeauty5.getCategoryExtra().getCategoryId());
                    if (likeSetArrayList3 != null) {
                        arrayList2.addAll(likeSetArrayList3);
                    }
                }
            }
            beautyMode.setAdd2Nodes(true);
            c1393690mGK.LJ(arrayList2, arrayList);
            C1393510mG2.LIZ(this, new C1393820mGX(arrayList2, arrayList));
            LJLIIL(beautyMode);
            this.LIZ.LJIIJJI(beautyMode.needFaceDetect());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.dependence.beauty.data.BeautyComposerInfo> LJJLIIIJJI(com.ss.android.ugc.aweme.beauty.ComposerBeauty r11, boolean r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.beauty.manager.PrimaryPanelBeautySource.LJJLIIIJJI(com.ss.android.ugc.aweme.beauty.ComposerBeauty, boolean, boolean):java.util.List");
    }

    @Override // X.InterfaceC1393240mFb
    public final C0TM6 LJIILLIIL(boolean z, boolean z2, boolean z3, Function1<? super C0TM6, Unit> function1) {
        if (z3) {
            ((ArrayList) this.LJJIFFI).clear();
        }
        if (z && this.LIZIZ.getBeautyMobAddConfig()) {
            if (z2 && (!((ArrayList) this.LJJIFFI).isEmpty())) {
                LJJLIIIJJIZ().LIZIZ().clear();
                LJJLIIIJJIZ().LIZIZ().addAll(this.LJJIFFI);
                if (function1 != null) {
                    function1.invoke(LJJLIIIJJIZ());
                }
            } else {
                BuildersKt__Builders_commonKt.launch$default(this.LJIJJLI, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PrimaryPanelBeautySource$getUsedBeautyInfo$1(this, function1, null), 2, null);
            }
        }
        return LJJLIIIJJIZ().LIZ();
    }

    /* JADX WARN: Type inference failed for: r0v40, types: [X.0mFD] */
    public PrimaryPanelBeautySource(InterfaceC1393400mFr beautyStatusManager, BeautyFilterConfig beautyFilterConfig, Gson gson, Function0<? extends C0GDR> effectPlatformProvider) {
        Intrinsics.checkNotNullParameter(beautyStatusManager, "beautyStatusManager");
        Intrinsics.checkNotNullParameter(beautyFilterConfig, "beautyFilterConfig");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(effectPlatformProvider, "effectPlatformProvider");
        this.LIZ = beautyStatusManager;
        this.LIZIZ = beautyFilterConfig;
        this.LIZJ = gson;
        this.LIZLLL = new BeautySourceHelper();
        this.LJ = new ArrayList();
        this.LJFF = new SafeMutableLiveData<>();
        this.LJI = new SafeMutableLiveData<>();
        this.LJII = new SafeMutableLiveData<>();
        this.LJIIIIZZ = new LikeSetArrayList<>();
        this.LJIIIZ = new C694510R5y<>();
        this.LJIIJ = new LinkedHashMap();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS860S0100000_29(effectPlatformProvider, (Function0<Unit>) 774));
        this.LJIIJJI = lazy;
        this.LJIIL = new SafeMutableLiveData<>();
        this.LJIILIIL = new BeautyDownloadManager((C0GDR) lazy.getValue());
        SafeMutableLiveData<Map<String, Integer>> safeMutableLiveData = new SafeMutableLiveData<>();
        safeMutableLiveData.setValue(new RenamedArrayMap());
        this.LJIILJJIL = safeMutableLiveData;
        this.LJIILL = new SafeMutableLiveData<>();
        this.LJIILLIIL = new C1392920mF5();
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 773));
        this.LJIJ = new C1393560mG7();
        this.LJIJI = new C1393290mFg();
        this.LJIJJ = true;
        this.LJIJJLI = C1393630mGE.LIZ();
        this.LJJ = new LikeSetArrayList<>();
        this.LJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(601));
        this.LJJIFFI = new ArrayList();
        this.LJJII = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(602));
        this.LJJIII = new RenamedArrayMap<>();
        this.LJJIIJ = BeautyCategoryGender.FEMALE;
        this.LJJIIZ = new ArrayList();
        C1393270mFe c1393270mFeLJJLIIIJL = LJJLIIIJL();
        BeautyCategoryGender beautyCategoryGender = this.LJJIIJ;
        c1393270mFeLJJLIIIJL.getClass();
        Intrinsics.checkNotNullParameter(beautyCategoryGender, "<set-?>");
        c1393270mFeLJJLIIIJL.LIZLLL = beautyCategoryGender;
        if (!LJJJLIIL()) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C0MDR.LIZ, null, new PrimaryPanelBeautySource$loadPanelDataFromLocal$1(this, null), 2, null);
        }
        this.LJJIIZI = true;
        this.LJJIJ = new SafeMutableLiveData<>();
        this.LJJIJIIJI = new C1FSY<C1392130mDo, Void>() { // from class: X.0mFD
            @Override // X.C1FSY
            public final void LIZ(Object obj) {
                C1392130mDo param = (C1392130mDo) obj;
                Intrinsics.checkNotNullParameter(param, "param");
                PrimaryPanelBeautySource primaryPanelBeautySource = this.LIZ;
                ComposerBeauty composerBeauty = param.LIZ;
                primaryPanelBeautySource.getClass();
                ThreadExtensionKt.LIZIZ(new ALambdaS554S0200000_29(composerBeauty, primaryPanelBeautySource, 80));
            }

            @Override // X.C1FSY
            public final void LIZIZ(C1392130mDo c1392130mDo) {
                C1392130mDo param = c1392130mDo;
                Intrinsics.checkNotNullParameter(param, "param");
                PrimaryPanelBeautySource primaryPanelBeautySource = this.LIZ;
                ComposerBeauty composerBeauty = param.LIZ;
                primaryPanelBeautySource.getClass();
                ThreadExtensionKt.LIZIZ(new ALambdaS554S0200000_29(composerBeauty, primaryPanelBeautySource, 80));
            }

            @Override // X.C1FSY
            public final void onSuccess(Object obj) {
                C1392130mDo beautyDownload = (C1392130mDo) obj;
                Intrinsics.checkNotNullParameter(beautyDownload, "beautyDownload");
                PrimaryPanelBeautySource primaryPanelBeautySource = this.LIZ;
                ComposerBeauty composerBeauty = beautyDownload.LIZ;
                primaryPanelBeautySource.getClass();
                ThreadExtensionKt.LIZIZ(new ALambdaS554S0200000_29(composerBeauty, primaryPanelBeautySource, 80));
                PrimaryPanelBeautySource primaryPanelBeautySource2 = this.LIZ;
                primaryPanelBeautySource2.LJJLIL(primaryPanelBeautySource2.LJ);
                ArrayList arrayList = new ArrayList();
                List<BeautyCategory> list = this.LIZ.LJ;
                PrimaryPanelBeautySource primaryPanelBeautySource3 = this.LIZ;
                for (BeautyCategory beautyCategory : list) {
                    if (C0LYB.LIZ(beautyCategory)) {
                        for (ComposerBeauty composerBeauty2 : beautyCategory.getBeautyList()) {
                            if (!primaryPanelBeautySource3.LIZ.LIZ() && (Intrinsics.areEqual(primaryPanelBeautySource3.LIZ.LJIIJ(primaryPanelBeautySource3.LJJIIJ, beautyCategory.getCategoryResponse().getId()), composerBeauty2.getCategoryExtra().getCategoryId()) || composerBeauty2.getSelected())) {
                                LIZJ(composerBeauty2.getChildList(), arrayList, primaryPanelBeautySource3, beautyDownload);
                            }
                        }
                    } else {
                        LIZJ(beautyCategory.getBeautyList(), arrayList, primaryPanelBeautySource3, beautyDownload);
                    }
                }
                C1393010mFE.LIZ(this.LIZ.LJJIJ, arrayList);
            }

            public static final void LIZJ(List<ComposerBeauty> list, ArrayList<BeautyComposerInfo> arrayList, PrimaryPanelBeautySource primaryPanelBeautySource, C1392130mDo c1392130mDo) {
                if (list != null) {
                    for (ComposerBeauty composerBeauty : list) {
                        if (composerBeauty.isCollectionType()) {
                            List<ComposerBeauty> childList = composerBeauty.getChildList();
                            if (childList != null) {
                                for (ComposerBeauty composerBeauty2 : childList) {
                                    arrayList.addAll(primaryPanelBeautySource.LJLJI(composerBeauty2, c1392130mDo));
                                    if (Intrinsics.areEqual(composerBeauty2.getEffect().getUnzipPath(), c1392130mDo.LIZ.getEffect().getUnzipPath())) {
                                        C1393010mFE.LIZ(primaryPanelBeautySource.LJIIL, composerBeauty2);
                                    }
                                }
                            }
                        } else {
                            arrayList.addAll(primaryPanelBeautySource.LJLJI(composerBeauty, c1392130mDo));
                            if (Intrinsics.areEqual(composerBeauty.getEffect().getUnzipPath(), c1392130mDo.LIZ.getEffect().getUnzipPath())) {
                                C1393010mFE.LIZ(primaryPanelBeautySource.LJIIL, composerBeauty);
                            }
                        }
                    }
                }
            }
        };
    }

    public final ComposerBeauty LJJLI(Effect effect, String str, boolean z, String str2, String str3, String str4, BeautyCategoryExtra beautyCategoryExtra) {
        boolean z2;
        String beautify;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        boolean z3 = false;
        if (1 == effect.getEffectType()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            ArrayList arrayList = new ArrayList();
            List<Effect> childEffects = effect.getChildEffects();
            if (childEffects != null) {
                Iterator<T> it = childEffects.iterator();
                while (it.hasNext()) {
                    ComposerBeauty composerBeautyLJJLI = LJJLI((Effect) it.next(), str, z, effect.getEffectId(), effect.getName(), effect.getResourceId(), beautyCategoryExtra);
                    if (composerBeautyLJJLI != null) {
                        arrayList.add(composerBeautyLJJLI);
                    }
                }
            }
            ComposerBeauty composerBeauty = new ComposerBeauty(effect, new ComposerBeautyExtra("0", "0", null, null, null, null, null, null, null, null, null, null, null, null, 0, false, null, null, false, false, 0, null, null, null), new ComposerBeautyExtraBeautify(null, null), str, z, true, null, null, null, arrayList, false, false, false, 0, 0, true, false, false, -1, 0, 1, beautyCategoryExtra, false);
            composerBeauty.setDownloadState(this.LJIILIIL.LIZJ(composerBeauty, false));
            return composerBeauty;
        }
        String extra = effect.getExtra();
        if (extra == null || extra.length() == 0) {
            z3 = true;
        }
        if (!z3) {
            try {
                ComposerBeautyExtra composerBeautyExtra = (ComposerBeautyExtra) this.LIZJ.fromJson(effect.getExtra(), ComposerBeautyExtra.class);
                if (composerBeautyExtra != null) {
                    String extraJson = this.LIZIZ.getExtraJson();
                    if (!Intrinsics.areEqual(extraJson, "beautify") && Intrinsics.areEqual(extraJson, "beautyConfig")) {
                        beautify = composerBeautyExtra.getBeautyConfig();
                    } else {
                        beautify = composerBeautyExtra.getBeautify();
                    }
                    if (beautify != null && beautify.length() != 0) {
                        try {
                            ComposerBeautyExtraBeautify composerBeautyExtraBeautify = (ComposerBeautyExtraBeautify) this.LIZJ.fromJson(beautify, ComposerBeautyExtraBeautify.class);
                            if (composerBeautyExtraBeautify != null) {
                                ComposerBeauty composerBeauty2 = new ComposerBeauty(effect, composerBeautyExtra, composerBeautyExtraBeautify, str, z, false, str2, str3, str4, null, false, false, false, 0, 0, true, false, false, -1, 0, 1, beautyCategoryExtra, false);
                                composerBeauty2.setDownloadState(this.LJIILIIL.LIZJ(composerBeauty2, false));
                                return composerBeauty2;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.bea.man.pri8", "pacom6beaexbea2", "java/lang/Exception", ProfileManager.VERSION);
                            BeautyLog.LIZ.e(O.C("parseComposerBeautyExtraBeautify , ", Log.getStackTraceString(e)));
                        }
                    }
                    return null;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.bea.man.pri8", "pacom6beaex", "java/lang/Exception", ProfileManager.VERSION);
                BeautyLog.LIZ.e(O.C("parseComposerBeautyExtra ,", Log.getStackTraceString(e2)));
            }
        }
        return null;
    }
}
