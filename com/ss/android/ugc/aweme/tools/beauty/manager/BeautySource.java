package com.ss.android.ugc.aweme.tools.beauty.manager;

import O.O;
import X.C0GDR;
import X.C0MDR;
import X.C0TM5;
import X.C0TM6;
import X.C1392130mDo;
import X.C1392610mEa;
import X.C1392920mF5;
import X.C1392990mFC;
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
import X.C1393890mGe;
import X.C1394050mGu;
import X.C1FSY;
import X.C2314321Fbf;
import X.C413780G4f;
import X.C694510R5y;
import X.C705770RfY;
import X.InterfaceC1392940mF7;
import X.InterfaceC1392960mF9;
import X.InterfaceC1393240mFb;
import X.InterfaceC1393400mFr;
import X.InterfaceC1393930mGi;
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
import com.ss.android.ugc.aweme.tools.beauty.env.BeautyContext;
import com.ss.android.ugc.aweme.tools.beauty.manager.BeautySource;
import com.ss.android.ugc.aweme.tools.beauty.manager.BeautySource$sendRequest$1$onSuccess$1;
import com.ss.android.ugc.aweme.tools.beauty.service.BeautyFilterConfig;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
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
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes24.dex */
public final class BeautySource implements InterfaceC1393240mFb {
    public final InterfaceC1393400mFr LIZ;
    public final BeautyFilterConfig LIZIZ;
    public final Gson LIZJ;
    public String LIZLLL;
    public final BeautySourceHelper LJ;
    public volatile List<BeautyCategory> LJFF;
    public final SafeMutableLiveData<Boolean> LJI;
    public final SafeMutableLiveData<Boolean> LJII;
    public final SafeMutableLiveData<List<BeautyComposerInfo>> LJIIIIZZ;
    public final LikeSetArrayList<BeautyComposerInfo> LJIIIZ;
    public final C694510R5y<ArrayList<BeautyComposerInfo>> LJIIJ;
    public final Map<String, LikeSetArrayList<BeautyComposerInfo>> LJIIJJI;
    public final Lazy LJIIL;
    public final SafeMutableLiveData<ComposerBeauty> LJIILIIL;
    public final BeautyDownloadManager LJIILJJIL;
    public C1394050mGu LJIILL;
    public final SafeMutableLiveData<Map<String, Integer>> LJIILLIIL;
    public final SafeMutableLiveData<LikeSetConcurrentArrayList<ComposerBeauty>> LJIIZILJ;
    public InterfaceC1392960mF9 LJIJ;
    public final List<C0TM5> LJIJI;
    public final Lazy LJIJJ;
    public final Lazy LJIJJLI;
    public final Lazy LJIL;
    public final C1393560mG7 LJJ;
    public final C1393290mFg LJJI;
    public boolean LJJIFFI;
    public final CoroutineScope LJJII;
    public BeautyCategoryGender LJJIII;
    public List<BeautyCategory> LJJIIJ;
    public boolean LJJIIJZLJL;
    public final SafeMutableLiveData<List<BeautyComposerInfo>> LJJIIZ;
    public final C1392990mFC LJJIIZI;

    @Override // X.InterfaceC1393240mFb
    public final boolean LIZ() {
        return false;
    }

    @Override // X.InterfaceC1393240mFb
    public final void LIZIZ(boolean z) {
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJIIJJI(ComposerBeauty composerBeauty) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJIIL(ComposerBeauty composerBeauty) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
    }

    @Override // X.InterfaceC1393240mFb
    public final String LJIILIIL(String str) {
        return null;
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJIILL(ComposerBeauty beautyMode, C1393690mGK c1393690mGK, boolean z) {
        Intrinsics.checkNotNullParameter(beautyMode, "beautyMode");
    }

    @Override // X.InterfaceC1393240mFb
    public final String LJJIIJ(ComposerBeauty parentBeauty) {
        Intrinsics.checkNotNullParameter(parentBeauty, "parentBeauty");
        return null;
    }

    @Override // X.InterfaceC1393240mFb
    public final boolean LJJIJIIJIL() {
        return true;
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJJJJI(ComposerBeauty composerBeauty) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
    }

    @Override // X.InterfaceC1393240mFb
    public final boolean LJJJJZ(BeautyCategory category) {
        Intrinsics.checkNotNullParameter(category, "category");
        return false;
    }

    @Override // X.InterfaceC1393240mFb
    public final LikeSetArrayList<BeautyComposerInfo> LJIIIZ() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC1393240mFb
    public final SafeMutableLiveData<Boolean> LJIIJ() {
        return this.LJI;
    }

    @Override // X.InterfaceC1393240mFb
    public final SafeMutableLiveData<ComposerBeauty> LJIIZILJ() {
        return this.LJIILIIL;
    }

    @Override // X.InterfaceC1393240mFb
    public final SafeMutableLiveData<Map<String, Integer>> LJIJI() {
        return this.LJIILLIIL;
    }

    @Override // X.InterfaceC1393240mFb
    public final Map<String, LikeSetArrayList<BeautyComposerInfo>> LJIL() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC1393240mFb
    public final SafeMutableLiveData<LikeSetConcurrentArrayList<ComposerBeauty>> LJJI() {
        return this.LJIIZILJ;
    }

    @Override // X.InterfaceC1393240mFb
    public final C694510R5y<ArrayList<BeautyComposerInfo>> LJJIFFI() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC1393240mFb
    public final BeautyDownloadManager LJJII() {
        return this.LJIILJJIL;
    }

    @Override // X.InterfaceC1393240mFb
    public final List<BeautyCategory> LJJIIJZLJL() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1393240mFb
    public final List<BeautyCategory> LJJIIZ() {
        return this.LJJIIJ;
    }

    @Override // X.InterfaceC1393240mFb
    public final BeautyFilterConfig LJJJJIZL() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1393240mFb
    public final SafeMutableLiveData<List<BeautyComposerInfo>> LJJJJJL() {
        return this.LJJIIZ;
    }

    @Override // X.InterfaceC1393240mFb
    public final BeautyCategoryGender getCurGender() {
        return this.LJJIII;
    }

    @Override // X.InterfaceC1393240mFb
    public final SafeMutableLiveData<List<BeautyComposerInfo>> getInitComposerNodes() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC1393240mFb
    public final String LJJIJL() {
        String str = this.LIZLLL;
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
    public final void r6() {
        LJJLIIJ(false);
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJI() {
        C1393010mFE.LIZ(this.LJIIIIZZ, new ArrayList());
    }

    @Override // X.InterfaceC1393240mFb
    public final synchronized void LJIILJJIL() {
        LJJLIIJ(false);
    }

    @Override // X.InterfaceC1393240mFb
    public final List<ComposerBeauty> LJJJ() {
        return C1393170mFU.LIZLLL(this.LJFF, new ALambdaS913S0100000_29(this, 589));
    }

    public final C0TM6 LJJL() {
        return (C0TM6) this.LJIJJ.getValue();
    }

    public final C1393270mFe LJJLI() {
        return (C1393270mFe) this.LJIL.getValue();
    }

    @Override // X.InterfaceC1393240mFb
    public final void release() {
        this.LJIILJJIL.LIZLLL().LJ().clear();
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

    @Override // X.InterfaceC1393240mFb
    public final ComposerBeautyBuriedInfoCopy LJJ() {
        if (this.LJJIFFI) {
            return new ComposerBeautyBuriedInfoCopy(0, 0, 0, new ArrayList());
        }
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        ArrayList arrayList = new ArrayList();
        ALambdaS107S0400000_29 aLambdaS107S0400000_29 = new ALambdaS107S0400000_29(arrayList, (ArrayList<BeautifyInfo>) this, (BeautySource) intRef2, intRef, (Ref.IntRef) 9);
        for (BeautyCategory beautyCategory : this.LJFF) {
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
    public final BeautyMetadata Sd() {
        Object next;
        ComposerBeautyExtra extra;
        BeautyMetadata beautyMetadata = new BeautyMetadata();
        ArrayList arrayList = new ArrayList();
        for (BeautyCategory beautyCategory : this.LJFF) {
            if (!beautyCategory.getBeautyList().isEmpty() && this.LIZ.LJ(beautyCategory.getCategoryResponse().getId(), this.LIZIZ.getBeautySwitchStatus())) {
                Object obj = null;
                if (beautyCategory.getBeautyCategoryExtra().getExclusive()) {
                    Iterator<T> it = beautyCategory.getBeautyList().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        next = it.next();
                        ComposerBeauty composerBeauty = (ComposerBeauty) next;
                        if (composerBeauty.getSelected() && composerBeauty.getEnable()) {
                            if (next == null) {
                                break;
                            }
                        }
                    }
                    Iterator<T> it2 = beautyCategory.getBeautyList().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (((ComposerBeauty) next).getExtra().isNone()) {
                                if (next != null) {
                                }
                            }
                        }
                    }
                    arrayList.add(next);
                } else {
                    Iterator<T> it3 = beautyCategory.getBeautyList().iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Object next2 = it3.next();
                        ComposerBeauty composerBeauty2 = (ComposerBeauty) next2;
                        if (composerBeauty2.getSelected() && composerBeauty2.getEnable()) {
                            obj = next2;
                            break;
                        }
                    }
                    ComposerBeauty composerBeauty3 = (ComposerBeauty) obj;
                    if (composerBeauty3 != null && (extra = composerBeauty3.getExtra()) != null && extra.isNone()) {
                        arrayList.add(composerBeauty3);
                    } else {
                        List<ComposerBeauty> beautyList = beautyCategory.getBeautyList();
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : beautyList) {
                            if (((ComposerBeauty) obj2).getEnable()) {
                                arrayList2.add(obj2);
                            }
                        }
                        Iterator it4 = arrayList2.iterator();
                        while (it4.hasNext()) {
                            ComposerBeauty composerBeauty4 = (ComposerBeauty) it4.next();
                            if (composerBeauty4.isCollectionType()) {
                                List<ComposerBeauty> childList = composerBeauty4.getChildList();
                                if (childList != null) {
                                    arrayList.addAll(childList);
                                }
                            } else {
                                arrayList.add(composerBeauty4);
                            }
                        }
                    }
                }
            }
        }
        beautyMetadata.setBeautyName(CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS387S0000000_29.get$arr$(210), 30, null));
        beautyMetadata.setBeautyStrength(CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, new ALambdaS913S0100000_29(this, 590), 30, null));
        beautyMetadata.setBeautyId(CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS387S0000000_29.get$arr$(211), 30, null));
        beautyMetadata.setBeautyRes(CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS387S0000000_29.get$arr$(212), 30, null));
        return beautyMetadata;
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJJIJLIJ(C1394050mGu c1394050mGu) {
        this.LJIILL = c1394050mGu;
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJJIZ(InterfaceC1392960mF9 filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.LJIJ = filter;
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJJJIL(boolean z) {
        this.LIZ.LJFF(z);
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJJIJ(ComposerBeauty composerBeauty) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        this.LIZ.LJI(composerBeauty, this.LJJIII);
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJJIJIL(ComposerBeauty composerBeauty) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        this.LIZ.LJIIIIZZ(composerBeauty, this.LJJIII);
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJJJJL(ComposerBeauty composerBeauty) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        LJJJJLI(composerBeauty, false);
    }

    @Override // X.InterfaceC1393240mFb
    public final String LJJJJLL(ComposerBeauty parentBeauty) {
        Intrinsics.checkNotNullParameter(parentBeauty, "parentBeauty");
        return this.LIZ.LJIIL(parentBeauty, this.LJJIII);
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJJJJZI(Function2<? super String, ? super String, int[]> composerNodeExclusionChecker) {
        Intrinsics.checkNotNullParameter(composerNodeExclusionChecker, "composerNodeExclusionChecker");
        this.LJ.LIZ(this, this.LJJII, composerNodeExclusionChecker);
    }

    public static final void LJJJLIIL(ComposerBeauty composerBeauty) {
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
        C1393270mFe c1393270mFeLJJLI = LJJLI();
        c1393270mFeLJJLI.getClass();
        synchronized (c1393270mFeLJJLI) {
            c1393270mFeLJJLI.LIZJ.add(beautySequence);
        }
        c1393270mFeLJJLI.LIZLLL();
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJIJ(BeautyCategory beautyCategory) {
        Intrinsics.checkNotNullParameter(beautyCategory, "beautyCategory");
        this.LIZ.LJIIZILJ(this.LJJIII, beautyCategory.getCategoryResponse().getId());
        this.LIZLLL = beautyCategory.getCategoryResponse().getName();
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJJJI(BeautyCategoryGender value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJJIII = value;
        C1393270mFe c1393270mFeLJJLI = LJJLI();
        c1393270mFeLJJLI.getClass();
        c1393270mFeLJJLI.LIZLLL = value;
        LJJLI().LIZJ();
    }

    public final void LJJLIIIJLLLLLLLZ(ComposerBeauty composerBeauty) {
        LikeSetConcurrentArrayList<ComposerBeauty> value = this.LJIIZILJ.getValue();
        if (value != null) {
            value.add(composerBeauty);
        }
        SafeMutableLiveData<LikeSetConcurrentArrayList<ComposerBeauty>> safeMutableLiveData = this.LJIIZILJ;
        C1393010mFE.LIZ(safeMutableLiveData, safeMutableLiveData.getValue());
    }

    public final void LJJLIL(ComposerBeauty composerBeauty) {
        if (this.LIZIZ.getBeautyDownloadToThread()) {
            ThreadExtensionKt.LIZIZ(new ALambdaS554S0200000_29(this, composerBeauty, 78));
        } else {
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS554S0200000_29(this, composerBeauty, 79));
        }
    }

    public static final void LJJLIIIJL(List<ComposerBeauty> list) {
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

    public static final void LJJLIIIJLJLI(List<BeautyCategory> list) {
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
        if (!composerBeauty.getExtra().isNone() && !LJJLIIIIJ(composerBeauty).LIZJ.booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJJIIZI(ComposerBeauty composerBeauty) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        if (!this.LJIILJJIL.LJ(composerBeauty, false)) {
            this.LJIILJJIL.LJII(new C1392130mDo(composerBeauty), this.LJJIIZI);
            BeautyDownloadManager.LIZIZ(this.LJIILJJIL, new C1392130mDo(composerBeauty));
        }
    }

    public final boolean LJJLIIIJILLIZJL(ComposerBeauty composerBeauty) {
        boolean zLJFF = this.LJIILJJIL.LJFF(composerBeauty);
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

    public final void LJJLIIIJJI(List<BeautyCategory> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJJIIJ = value;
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

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.beauty.manager.BeautySource$1", f = "BeautySource.kt", i = {}, l = {172}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.beauty.manager.BeautySource$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BeautySource.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new BeautySource$1$localData$1(BeautySource.this, null), 2, null);
                this.label = 1;
                obj = deferredAsync$default.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            List<BeautyCategory> list = (List) obj;
            if (list != null) {
                BeautySource beautySource = BeautySource.this;
                beautySource.LJJLIIIJJI(list);
                beautySource.LJJIFFI = false;
            } else {
                BeautySource beautySource2 = BeautySource.this;
                InterfaceC1393930mGi interfaceC1393930mGi = beautySource2.LIZIZ.getDataConfig().LIZ;
                if (interfaceC1393930mGi != null) {
                    C1393290mFg c1393290mFg = beautySource2.LJJI;
                    BeautyFilterConfig beautyFilterConfig = beautySource2.LIZIZ;
                    c1393290mFg.getClass();
                    beautySource2.LJJLIIIJJI(C1393290mFg.LIZ(interfaceC1393930mGi, beautyFilterConfig));
                    beautySource2.LJJIFFI = true;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // X.InterfaceC1393240mFb
    public final int LJJIII(String categoryName) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Iterator<BeautyCategory> it = this.LJFF.iterator();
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

    public final Tuple3<Integer, Integer, Boolean> LJJLIIIIJ(ComposerBeauty composerBeauty) {
        int i;
        boolean z;
        List<ComposerBeautyExtraBeautify.ItemsBean> items = composerBeauty.getBeautifyExtra().getItems();
        int i2 = 0;
        if (items != null && !items.isEmpty()) {
            C1393790mGU c1393790mGULIZIZ = C1393780mGT.LIZIZ(new C1393790mGU(items.get(0).getDoubleDirection(), items.get(0).getMax(), items.get(0).getMin(), LJJJJJ(composerBeauty, items.get(0).getTag(), items.get(0).getValue()), 0, items.get(0).getValue(), 1676));
            composerBeauty.setDefaultProgress(c1393790mGULIZIZ.LJFF);
            i2 = c1393790mGULIZIZ.LJFF;
            i = c1393790mGULIZIZ.LIZIZ;
            z = c1393790mGULIZIZ.LJIIIIZZ;
        } else {
            i = 0;
            z = false;
        }
        return new Tuple3<>(Integer.valueOf(i2), Integer.valueOf(i), Boolean.valueOf(z));
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x005d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIJ(boolean r14) {
        /*
            r13 = this;
            r3 = 0
            r4 = 1
            if (r14 != 0) goto L20
            com.ss.android.ugc.aweme.tools.beauty.service.BeautyFilterConfig r0 = r13.LIZIZ
            kotlin.jvm.functions.Function1 r2 = r0.getUpdateComposerNodesInterceptor()
            if (r2 == 0) goto L20
            kotlin.jvm.internal.ALambdaS860S0100000_29 r1 = new kotlin.jvm.internal.ALambdaS860S0100000_29
            r0 = 772(0x304, float:1.082E-42)
            r1.<init>(r13, r0)
            java.lang.Object r0 = r2.invoke(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r4) goto L20
            return
        L20:
            com.ss.android.ugc.aweme.dependence.beauty.utils.SafeMutableLiveData<java.util.List<com.ss.android.ugc.aweme.dependence.beauty.data.BeautyComposerInfo>> r6 = r13.LJIIIIZZ
            java.util.List<com.ss.android.ugc.aweme.tools.beauty.BeautyCategory> r0 = r13.LJFF
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r0.iterator()
        L2d:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L52
            java.lang.Object r2 = r4.next()
            r0 = r2
            com.ss.android.ugc.aweme.tools.beauty.BeautyCategory r0 = (com.ss.android.ugc.aweme.tools.beauty.BeautyCategory) r0
            com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse r0 = r0.getCategoryResponse()
            java.lang.String r1 = r0.getId()
            com.ss.android.ugc.aweme.tools.beauty.service.BeautyFilterConfig r0 = r13.LIZIZ
            boolean r0 = r0.getBeautySwitchStatus()
            boolean r0 = r13.LJ(r1, r0)
            if (r0 == 0) goto L2d
            r5.add(r2)
            goto L2d
        L52:
            com.ss.android.ugc.aweme.tools.beauty.manager.LikeSetArrayList r4 = new com.ss.android.ugc.aweme.tools.beauty.manager.LikeSetArrayList
            r4.<init>()
            com.ss.android.ugc.aweme.tools.beauty.manager.LikeSetArrayList<com.ss.android.ugc.aweme.dependence.beauty.data.BeautyComposerInfo> r0 = r13.LJIIIZ
            java.util.Iterator r12 = r0.iterator()
        L5d:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto Lea
            java.lang.Object r2 = r12.next()
            r7 = r2
            com.ss.android.ugc.aweme.dependence.beauty.data.BeautyComposerInfo r7 = (com.ss.android.ugc.aweme.dependence.beauty.data.BeautyComposerInfo) r7
            java.lang.String r1 = r7.a
            java.lang.String r0 = "EFFECT_ID_TYPE_FILTER"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Lcf
            java.util.Iterator r11 = r5.iterator()
        L78:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L5d
            java.lang.Object r0 = r11.next()
            com.ss.android.ugc.aweme.tools.beauty.BeautyCategory r0 = (com.ss.android.ugc.aweme.tools.beauty.BeautyCategory) r0
            java.util.List r0 = r0.getBeautyList()
            java.util.Iterator r10 = r0.iterator()
        L8c:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L78
            java.lang.Object r8 = r10.next()
            com.ss.android.ugc.aweme.beauty.ComposerBeauty r8 = (com.ss.android.ugc.aweme.beauty.ComposerBeauty) r8
            boolean r0 = r8.isCollectionType()
            if (r0 == 0) goto Ld5
            java.util.List r0 = r8.getChildList()
            if (r0 == 0) goto L8c
            java.util.Iterator r9 = r0.iterator()
        La8:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto Ld3
            java.lang.Object r8 = r9.next()
            r0 = r8
            com.ss.android.ugc.aweme.beauty.ComposerBeauty r0 = (com.ss.android.ugc.aweme.beauty.ComposerBeauty) r0
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
            java.lang.String r1 = r0.getEffectId()
            java.lang.String r0 = r7.c
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La8
        Lc5:
            com.ss.android.ugc.aweme.beauty.ComposerBeauty r8 = (com.ss.android.ugc.aweme.beauty.ComposerBeauty) r8
            if (r8 == 0) goto L8c
            boolean r0 = r13.LJJLIIIJILLIZJL(r8)
        Lcd:
            if (r0 == 0) goto L5d
        Lcf:
            r4.add(r2)
            goto L5d
        Ld3:
            r8 = 0
            goto Lc5
        Ld5:
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r8.getEffect()
            java.lang.String r1 = r0.getEffectId()
            java.lang.String r0 = r7.c
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L8c
            boolean r0 = r13.LJJLIIIJILLIZJL(r8)
            goto Lcd
        Lea:
            X.C1393010mFE.LIZ(r6, r4)
            r1 = 0
            r0 = 1
            r13.LJIILLIIL(r0, r3, r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.beauty.manager.BeautySource.LJJLIIJ(boolean):void");
    }

    public final void LJJLJ(ComposerBeauty composerBeauty) {
        String effectId = composerBeauty.getEffect().getEffectId();
        int iLIZJ = this.LJIILJJIL.LIZJ(composerBeauty, false);
        Map<String, Integer> value = this.LJIILLIIL.getValue();
        if (value != null) {
            value.put(effectId, Integer.valueOf(iLIZJ));
        }
        Iterator<T> it = this.LJFF.iterator();
        while (it.hasNext()) {
            for (ComposerBeauty composerBeauty2 : ((BeautyCategory) it.next()).getBeautyList()) {
                if (composerBeauty2.isCollectionType()) {
                    List<ComposerBeauty> childList = composerBeauty2.getChildList();
                    if (childList != null) {
                        for (ComposerBeauty composerBeauty3 : childList) {
                            int iLIZJ2 = this.LJIILJJIL.LIZJ(composerBeauty3, false);
                            if (composerBeauty3.getDownloadState() != iLIZJ2) {
                                composerBeauty3.setDownloadState(iLIZJ2);
                                if (value != null) {
                                    value.put(composerBeauty3.getEffect().getEffectId(), Integer.valueOf(iLIZJ2));
                                }
                            }
                        }
                    }
                } else {
                    int iLIZJ3 = this.LJIILJJIL.LIZJ(composerBeauty2, false);
                    if (composerBeauty2.getDownloadState() != iLIZJ3) {
                        composerBeauty2.setDownloadState(iLIZJ3);
                        if (value != null) {
                            value.put(composerBeauty2.getEffect().getEffectId(), Integer.valueOf(iLIZJ3));
                        }
                    }
                }
            }
        }
        if (value != null) {
            if (this.LIZIZ.getBeautyDownloadToThread()) {
                this.LJIILLIIL.postValue(value);
            } else {
                this.LJIILLIIL.setValue(value);
            }
        }
    }

    public final synchronized void LJJLIIIJ(BeautyCategoryGender beautyCategoryGender) {
        ArrayList arrayList = new ArrayList();
        BeautyLog.LIZ.getClass();
        BeautyLog.LIZIZ("LJT initComposerNodes: start");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LJT initComposerNodes: allData size is ");
        sb.append(this.LJJIIJ.size());
        BeautyLog.LIZIZ(StringBuilderCache.release(sb));
        for (BeautyCategory beautyCategory : this.LJJIIJ) {
            BeautyLog beautyLog = BeautyLog.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("LJT initComposerNodes: add ");
            sb2.append(beautyCategory.getCategoryResponse().getName());
            sb2.append(" to result");
            String strRelease = StringBuilderCache.release(sb2);
            beautyLog.getClass();
            BeautyLog.LIZIZ(strRelease);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("LJT initComposerNodes: panelType is ");
            sb3.append(beautyCategory.getBeautyCategoryExtra().getPanelType());
            sb3.append(", genderFlag is: ");
            sb3.append(beautyCategoryGender.getFlag());
            BeautyLog.LIZIZ(StringBuilderCache.release(sb3));
            if (Intrinsics.areEqual(beautyCategory.getBeautyCategoryExtra().getPanelType(), beautyCategoryGender.getFlag()) || Intrinsics.areEqual(beautyCategory.getBeautyCategoryExtra().getPanelType(), BeautyCategoryGender.ALL.getFlag())) {
                arrayList.add(beautyCategory);
            }
        }
        BeautyLog beautyLog2 = BeautyLog.LIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("LJT initComposerNodes: result size is ");
        sb4.append(arrayList.size());
        String strRelease2 = StringBuilderCache.release(sb4);
        beautyLog2.getClass();
        BeautyLog.LIZIZ(strRelease2);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("LJT initComposerNodes: allData size is ");
        sb5.append(this.LJJIIJ.size());
        BeautyLog.LIZIZ(StringBuilderCache.release(sb5));
        if (Intrinsics.areEqual(this.LJFF, arrayList)) {
            return;
        }
        this.LJFF = arrayList;
        BeautyLog.LIZIZ("LJT initComposerNodes: assign result to panelData");
        C1393010mFE.LIZ(this.LJII, Boolean.TRUE);
        BuildersKt__Builders_commonKt.launch$default(this.LJJII, null, null, new BeautySource$initComposerNodes$2(this, arrayList, null), 3, null);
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
        C413780G4f.LJ(new IFetchEffectChannelListener() { // from class: X.0mER
            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new BeautySource$sendRequest$1$onSuccess$1(effectChannelResponse, panel, interfaceC1392940mF7, this, null), 3, null);
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
            public final void onFail(ExceptionResult exceptionResult) {
                String msg;
                String str = panel;
                if (exceptionResult == null || (msg = exceptionResult.getMsg()) == null) {
                    msg = "request fail";
                }
                C1389700m9t.LIZIZ(1, str, msg);
                InterfaceC1392940mF7 interfaceC1392940mF72 = interfaceC1392940mF7;
                Exception exception = null;
                if (interfaceC1392940mF72 != null) {
                    if (exceptionResult != null) {
                        exception = exceptionResult.getException();
                    }
                    interfaceC1392940mF72.onFail(new Exception(exception));
                }
                if (exceptionResult != null) {
                    BeautyLog beautyLog = BeautyLog.LIZ;
                    Exception exception2 = exceptionResult.getException();
                    beautyLog.getClass();
                    BeautyLog.LIZ(exception2);
                }
                C1359460lN7.LIZ.LIZ("beautify", "", "");
            }
        }, (C0GDR) this.LJIIL.getValue(), panel);
    }

    public static final void LJJLIIIJJIZ(BeautySource beautySource, List<ComposerBeauty> list) {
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
            beautySource.LJJJJL(composerBeauty);
            beautySource.LJJIJIL(composerBeauty);
        } else {
            if (!(!list.isEmpty())) {
                return;
            }
            list.get(0).setSelected(true);
            beautySource.LJJJJL(list.get(0));
            beautySource.LJJIJIL(list.get(0));
        }
    }

    @Override // X.InterfaceC1393240mFb
    public final synchronized void LJJJJ(boolean z, BeautyCategoryGender gender) {
        int detectFemaleCount;
        Intrinsics.checkNotNullParameter(gender, "gender");
        if (this.LIZIZ.isConvertKey()) {
            Keva keva = C1392610mEa.LIZ;
            C1392610mEa.LIZ(this.LJJIIJ);
        }
        if (!this.LJIJ.LIZJ(this.LIZIZ, this.LJJIIJ)) {
            return;
        }
        if (z && gender == BeautyCategoryGender.FEMALE && (detectFemaleCount = this.LIZ.getDetectFemaleCount()) < 3) {
            this.LIZ.saveDetectFemaleCount(detectFemaleCount + 1);
        }
        if (!this.LJJIIJZLJL && this.LJJIII == gender && this.LJJIFFI) {
            return;
        }
        this.LJJIIJZLJL = false;
        LJJJI(gender);
        Keva keva2 = C1392610mEa.LIZ;
        C1392610mEa.LJ(this.LJJIII.getFlag());
        BeautyLog beautyLog = BeautyLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("curGender:");
        sb.append(this.LJJIII.getFlag());
        String strRelease = StringBuilderCache.release(sb);
        beautyLog.getClass();
        BeautyLog.LIZIZ(strRelease);
        LJJLIIIJ(gender);
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJJJJLI(ComposerBeauty composerBeauty, boolean z) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        if (C1393170mFU.LJFF(composerBeauty) && !LJIJJ(composerBeauty) && composerBeauty.getEnable()) {
            ComposerBeauty composerBeautyLIZIZ = C1393170mFU.LIZIZ(composerBeauty, this.LJFF);
            if (composerBeautyLIZIZ != null) {
                composerBeautyLIZIZ.setShowDot(!z);
            }
            composerBeauty.setShowDot(false);
            return;
        }
        if (!C1393170mFU.LJII(composerBeauty) && !LJIJJ(composerBeauty) && composerBeauty.getEnable()) {
            ComposerBeauty composerBeautyLIZIZ2 = C1393170mFU.LIZIZ(composerBeauty, this.LJFF);
            if (composerBeautyLIZIZ2 != null) {
                composerBeautyLIZIZ2.setShowDot(false);
            }
            composerBeauty.setShowDot(!z);
            return;
        }
        ComposerBeauty composerBeautyLIZIZ3 = C1393170mFU.LIZIZ(composerBeauty, this.LJFF);
        if (composerBeautyLIZIZ3 != null) {
            composerBeautyLIZIZ3.setShowDot(false);
        }
        composerBeauty.setShowDot(false);
    }

    public final List<BeautyComposerInfo> LJJLJLI(ComposerBeauty composerBeauty, C1392130mDo c1392130mDo) {
        boolean zLIZLLL;
        ArrayList arrayList = new ArrayList();
        if (Intrinsics.areEqual(c1392130mDo.LIZIZ, composerBeauty.getEffect().getUnzipPath()) && !LJIJJ(composerBeauty) && this.LJIILJJIL.LJ(composerBeauty, false) && C1393170mFU.LJI(composerBeauty)) {
            if (C1393170mFU.LJIIIZ(composerBeauty)) {
                zLIZLLL = composerBeauty.getSelected();
            } else {
                zLIZLLL = LIZLLL(composerBeauty);
            }
            if (zLIZLLL) {
                List<BeautyComposerInfo> listLJJJZ = LJJJZ(composerBeauty, false, false);
                if (!listLJJJZ.isEmpty()) {
                    composerBeauty.setAdd2Nodes(true);
                    C1393510mG2.LIZ(this, new C1393890mGe(listLJJJZ));
                    arrayList.addAll(listLJJJZ);
                    LJJLIIIJLLLLLLLZ(composerBeauty);
                    this.LIZ.LJIIJJI(composerBeauty.needFaceDetect());
                }
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJIIIIZZ(ComposerBeauty composerBeauty, InterfaceC1394070mGw interfaceC1394070mGw) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        if (this.LJIILJJIL.LJ(composerBeauty, false) && C1393170mFU.LJI(composerBeauty)) {
            if (!C1393170mFU.LJIIIZ(composerBeauty) || composerBeauty.getSelected()) {
                List listLJJJZ = LJJJZ(composerBeauty, false, false);
                if (C1393170mFU.LJIIIZ(composerBeauty)) {
                    List<ComposerBeauty> listLJ = C1393170mFU.LJ(composerBeauty, this.LJFF);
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
                            C1393270mFe c1393270mFeLJJLI = LJJLI();
                            c1393270mFeLJJLI.getClass();
                            synchronized (c1393270mFeLJJLI) {
                                c1393270mFeLJJLI.LIZJ.remove(c1393710mGM);
                            }
                            c1393270mFeLJJLI.LIZLLL();
                            arrayList.addAll(LJJJZ(composerBeauty4, false, false));
                            LikeSetConcurrentArrayList<ComposerBeauty> value = this.LJIIZILJ.getValue();
                            if (value != null) {
                                value.remove(composerBeauty4);
                            }
                        }
                        composerBeauty.setAdd2Nodes(true);
                        LJFF(new C1393710mGM(composerBeauty.getEffect().getEffectId(), 1));
                        interfaceC1394070mGw.LJ(arrayList, listLJJJZ);
                        C1393510mG2.LIZ(this, new C1393820mGX(arrayList, listLJJJZ));
                        LJJLIIIJLLLLLLLZ(composerBeauty);
                        this.LIZ.LJIIJJI(composerBeauty.needFaceDetect());
                        return;
                    }
                    return;
                }
                composerBeauty.setAdd2Nodes(true);
                LJFF(new C1393710mGM(composerBeauty.getEffect().getEffectId(), 1));
                interfaceC1394070mGw.LJFF(listLJJJZ);
                C1393510mG2.LIZ(this, new C1393890mGe(listLJJJZ));
                LJJLIIIJLLLLLLLZ(composerBeauty);
                this.LIZ.LJIIJJI(composerBeauty.needFaceDetect());
            }
        }
    }

    @Override // X.InterfaceC1393240mFb
    public final void LJII(ComposerBeauty composerBeauty, String str, float f) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        this.LIZ.LJIILLIIL(composerBeauty, this.LJJIII, str, f);
    }

    @Override // X.InterfaceC1393240mFb
    public final float LJJJJJ(ComposerBeauty composerBeauty, String str, float f) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        return this.LIZ.LJIILL(composerBeauty, this.LJJIII, str, f);
    }

    public static final void LJJJLZIJ(ComposerBeauty composerBeauty, BeautySource beautySource, List<ComposerBeauty> list) {
        if (!beautySource.LJJJZ(composerBeauty, false, false).isEmpty()) {
            ((ArrayList) list).add(composerBeauty);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.dependence.beauty.data.BeautyComposerInfo> LJJJZ(com.ss.android.ugc.aweme.beauty.ComposerBeauty r11, boolean r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.beauty.manager.BeautySource.LJJJZ(com.ss.android.ugc.aweme.beauty.ComposerBeauty, boolean, boolean):java.util.List");
    }

    @Override // X.InterfaceC1393240mFb
    public final C0TM6 LJIILLIIL(boolean z, boolean z2, boolean z3, Function1<? super C0TM6, Unit> function1) {
        if (z3) {
            ((ArrayList) this.LJIJI).clear();
        }
        if (z && this.LIZIZ.getBeautyMobAddConfig()) {
            BuildersKt__Builders_commonKt.launch$default(this.LJJII, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new BeautySource$getUsedBeautyInfo$1(this, function1, null), 2, null);
        }
        return LJJL().LIZ();
    }

    /* JADX WARN: Type inference failed for: r0v39, types: [X.0mFC] */
    public BeautySource(InterfaceC1393400mFr beautyStatusManager, BeautyFilterConfig beautyFilterConfig, Gson gson, Function0<? extends C0GDR> effectPlatformProvider) {
        Map<String, Integer> renamedArrayMap;
        Intrinsics.checkNotNullParameter(beautyStatusManager, "beautyStatusManager");
        Intrinsics.checkNotNullParameter(beautyFilterConfig, "beautyFilterConfig");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(effectPlatformProvider, "effectPlatformProvider");
        this.LIZ = beautyStatusManager;
        this.LIZIZ = beautyFilterConfig;
        this.LIZJ = gson;
        this.LJ = new BeautySourceHelper();
        this.LJFF = new ArrayList();
        this.LJI = new SafeMutableLiveData<>();
        this.LJII = new SafeMutableLiveData<>();
        this.LJIIIIZZ = new SafeMutableLiveData<>();
        this.LJIIIZ = new LikeSetArrayList<>();
        this.LJIIJ = new C694510R5y<>();
        this.LJIIJJI = new LinkedHashMap();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS860S0100000_29(effectPlatformProvider, (Function0<Unit>) 771));
        this.LJIIL = lazy;
        this.LJIILIIL = new SafeMutableLiveData<>();
        this.LJIILJJIL = new BeautyDownloadManager((C0GDR) lazy.getValue());
        SafeMutableLiveData<Map<String, Integer>> safeMutableLiveData = new SafeMutableLiveData<>();
        if (beautyFilterConfig.getBeautyDownloadToThread()) {
            renamedArrayMap = new ConcurrentHashMap<>();
        } else {
            renamedArrayMap = new RenamedArrayMap<>();
        }
        safeMutableLiveData.setValue(renamedArrayMap);
        this.LJIILLIIL = safeMutableLiveData;
        this.LJIIZILJ = new SafeMutableLiveData<>();
        this.LJIJ = new C1392920mF5();
        this.LJIJI = new ArrayList();
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(599));
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(600));
        this.LJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 770));
        this.LJJ = new C1393560mG7();
        this.LJJI = new C1393290mFg();
        this.LJJIFFI = true;
        this.LJJII = C1393630mGE.LIZ();
        this.LJJIII = BeautyCategoryGender.FEMALE;
        this.LJJIIJ = new ArrayList();
        C1393270mFe c1393270mFeLJJLI = LJJLI();
        BeautyCategoryGender beautyCategoryGender = this.LJJIII;
        c1393270mFeLJJLI.getClass();
        Intrinsics.checkNotNullParameter(beautyCategoryGender, "<set-?>");
        c1393270mFeLJJLI.LIZLLL = beautyCategoryGender;
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C0MDR.LIZ, null, new AnonymousClass1(null), 2, null);
        this.LJJIIJZLJL = true;
        this.LJJIIZ = new SafeMutableLiveData<>();
        this.LJJIIZI = new C1FSY<C1392130mDo, Void>() { // from class: X.0mFC
            @Override // X.C1FSY
            public final void LIZ(Object obj) {
                C1392130mDo param = (C1392130mDo) obj;
                Intrinsics.checkNotNullParameter(param, "param");
                this.LIZ.LJJLIL(param.LIZ);
            }

            @Override // X.C1FSY
            public final void LIZIZ(C1392130mDo c1392130mDo) {
                C1392130mDo param = c1392130mDo;
                Intrinsics.checkNotNullParameter(param, "param");
                this.LIZ.LJJLIL(param.LIZ);
            }

            @Override // X.C1FSY
            public final void onSuccess(Object obj) {
                C1392130mDo beautyDownload = (C1392130mDo) obj;
                Intrinsics.checkNotNullParameter(beautyDownload, "beautyDownload");
                this.LIZ.LJJLIL(beautyDownload.LIZ);
                ArrayList arrayList = new ArrayList();
                List<BeautyCategory> list = this.LIZ.LJFF;
                BeautySource beautySource = this.LIZ;
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    for (ComposerBeauty composerBeauty : ((BeautyCategory) it.next()).getBeautyList()) {
                        if (composerBeauty.isCollectionType()) {
                            List<ComposerBeauty> childList = composerBeauty.getChildList();
                            if (childList != null) {
                                for (ComposerBeauty composerBeauty2 : childList) {
                                    arrayList.addAll(beautySource.LJJLJLI(composerBeauty2, beautyDownload));
                                    if (Intrinsics.areEqual(composerBeauty2.getEffect().getUnzipPath(), beautyDownload.LIZ.getEffect().getUnzipPath())) {
                                        C1393010mFE.LIZ(beautySource.LJIILIIL, composerBeauty2);
                                    }
                                }
                            }
                        } else {
                            arrayList.addAll(beautySource.LJJLJLI(composerBeauty, beautyDownload));
                            if (Intrinsics.areEqual(composerBeauty.getEffect().getUnzipPath(), beautyDownload.LIZ.getEffect().getUnzipPath())) {
                                C1393010mFE.LIZ(beautySource.LJIILIIL, composerBeauty);
                            }
                        }
                    }
                }
                C1393010mFE.LIZ(this.LIZ.LJJIIZ, arrayList);
            }
        };
    }

    public final ComposerBeauty LJJJLL(Effect effect, String str, boolean z, String str2, String str3, String str4, BeautyCategoryExtra beautyCategoryExtra) {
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
                    ComposerBeauty composerBeautyLJJJLL = LJJJLL((Effect) it.next(), str, z, effect.getEffectId(), effect.getName(), effect.getResourceId(), beautyCategoryExtra);
                    if (composerBeautyLJJJLL != null) {
                        arrayList.add(composerBeautyLJJJLL);
                    }
                }
            }
            ComposerBeauty composerBeauty = new ComposerBeauty(effect, new ComposerBeautyExtra("0", "0", null, null, null, null, null, null, null, null, null, null, null, null, 0, false, null, null, false, false, 0, null, null, null), new ComposerBeautyExtraBeautify(null, null), str, z, true, null, null, null, arrayList, false, false, false, 0, 0, true, false, false, -1, 0, 1, beautyCategoryExtra, false);
            if (!C2314321Fbf.LIZIZ.LIZJ()) {
                composerBeauty.setDownloadState(this.LJIILJJIL.LIZJ(composerBeauty, false));
                return composerBeauty;
            }
            composerBeauty.setDownloadStateLazy(new ALambdaS554S0200000_29(this, composerBeauty, 76));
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
                                Function1<ComposerBeautyExtraBeautify, Unit> getChildrenInitBeautyValueVBlock = this.LIZIZ.getGetChildrenInitBeautyValueVBlock();
                                if (getChildrenInitBeautyValueVBlock != null) {
                                    getChildrenInitBeautyValueVBlock.invoke(composerBeautyExtraBeautify);
                                }
                                ComposerBeauty composerBeauty2 = new ComposerBeauty(effect, composerBeautyExtra, composerBeautyExtraBeautify, str, z, false, str2, str3, str4, null, false, false, false, 0, 0, true, false, false, -1, 0, 1, beautyCategoryExtra, false);
                                if (!C2314321Fbf.LIZIZ.LIZJ()) {
                                    composerBeauty2.setDownloadState(this.LJIILJJIL.LIZJ(composerBeauty2, false));
                                    return composerBeauty2;
                                }
                                composerBeauty2.setDownloadStateLazy(new ALambdaS554S0200000_29(this, composerBeauty2, 77));
                                return composerBeauty2;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.bea.man.bea2", "pacom6beaexbea2", "java/lang/Exception", ProfileManager.VERSION);
                            BeautyLog.LIZ.e(O.C("parseComposerBeautyExtraBeautify , ", Log.getStackTraceString(e)));
                        }
                    }
                    return null;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.bea.man.bea2", "pacom6beaex", "java/lang/Exception", ProfileManager.VERSION);
                BeautyLog.LIZ.e(O.C("parseComposerBeautyExtra ,", Log.getStackTraceString(e2)));
            }
        }
        return null;
    }
}
