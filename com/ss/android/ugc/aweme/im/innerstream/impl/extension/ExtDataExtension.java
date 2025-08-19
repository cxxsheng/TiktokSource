package com.ss.android.ugc.aweme.im.innerstream.impl.extension;

import X.AbstractC2264551Dda;
import X.C01G4;
import X.C0IFE;
import X.C0M0H;
import X.C0M32;
import X.C0M38;
import X.C2132608Gz;
import X.C2264421DdN;
import X.C2264501DdV;
import X.C2264531DdY;
import X.C2264541DdZ;
import X.C2264571Ddc;
import X.C2264581Ddd;
import X.C2264721Ddr;
import X.C319450CXk;
import X.C545870LMg;
import X.C775670UOc;
import X.C775680UOd;
import X.InterfaceC2264641Ddj;
import Y.ACListenerS552S0100000_28;
import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension;
import com.ss.android.ugc.aweme.detail.model.FilterList;
import com.ss.android.ugc.aweme.detail.model.VerificationFilter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.innerstream.impl.extension.DeleteCheckException;
import com.ss.android.ugc.aweme.im.innerstream.impl.extension.EmptyException;
import com.ss.android.ugc.aweme.im.innerstream.impl.extension.NoInterceptException;
import com.ss.android.ugc.aweme.im.innerstream.impl.extension.step.AwemeRequestStep;
import com.ss.android.ugc.aweme.im.innerstream.impl.extension.step.LoadStatus;
import com.ss.android.ugc.aweme.im.innerstream.impl.extension.step.NormalIMAwemeProviderStep;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import com.ss.android.ugc.aweme.im.service.experiment.ImFeedReplaceSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes44.dex */
public final class ExtDataExtension extends DetailFeedDataExtension<FeedParam, List<? extends Aweme>> {
    public static final C2264721Ddr Companion = new Object() { // from class: X.1Ddr
    };
    public C2264541DdZ handler;
    public C2264501DdV stepContext;
    public InterfaceC2264641Ddj view;

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public C0M38 dataOperationInterceptor() {
        return new C0M38() { // from class: X.1DdW
            @Override // X.C0M38
            public final boolean LIZ(int i, String sourceKey, List awemeList) {
                Intrinsics.checkNotNullParameter(awemeList, "awemeList");
                Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
                return false;
            }

            @Override // X.C0M38
            public final boolean LIZJ(int i, String sourceKey, List awemeList) {
                Intrinsics.checkNotNullParameter(awemeList, "awemeList");
                Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
                return false;
            }

            @Override // X.C0M38
            public final boolean LIZIZ(C0LO6 param, String sourceKey) {
                Aweme forwardItem;
                String aid;
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
                IMModuleTag iMModuleTag = IMModuleTag.FEED;
                IMLog2.LJIIJ(iMModuleTag, "handleDelete", null);
                if (!(param instanceof C0LO7)) {
                    IMLog2.LIZJ(iMModuleTag, "only support delete by aid");
                    return false;
                }
                String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) ((C0LO7) param).LIZIZ);
                if (str == null) {
                    IMLog2.LIZJ(iMModuleTag, "no aid found");
                    return false;
                }
                C2264501DdV c2264501DdV = this.LIZ.stepContext;
                if (c2264501DdV == null) {
                    return false;
                }
                int size = c2264501DdV.LIZJ.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    if (!C1737140vCH.LIZJ(c2264501DdV.LIZJ.get(i)) && c2264501DdV.LIZJ.get(i).isForwardAweme()) {
                        forwardItem = c2264501DdV.LIZJ.get(i).getForwardItem();
                    } else {
                        forwardItem = c2264501DdV.LIZJ.get(i);
                    }
                    if (forwardItem != null) {
                        aid = forwardItem.getAid();
                    } else {
                        aid = null;
                    }
                    if (TextUtils.equals(aid, str)) {
                        String aid2 = c2264501DdV.LIZJ.get(i).getAid();
                        if (i >= 0) {
                            return this.LIZ.deleteItem(i, aid2, true);
                        }
                    } else {
                        i++;
                    }
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        C2264541DdZ c2264541DdZ = this.handler;
        if (c2264541DdZ != null) {
            return c2264541DdZ.LIZJ.LIZLLL();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        C2264541DdZ c2264541DdZ = this.handler;
        if (c2264541DdZ != null) {
            return c2264541DdZ.LIZJ.LIZJ();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        C2264501DdV c2264501DdV = this.stepContext;
        if (c2264501DdV != null) {
            return c2264501DdV.LIZJ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadLatest() {
        C2264541DdZ c2264541DdZ = this.handler;
        if (c2264541DdZ != null) {
            c2264541DdZ.LIZ(LoadStatus.LOAD_OLD);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadMore() {
        C2264541DdZ c2264541DdZ = this.handler;
        if (c2264541DdZ != null) {
            c2264541DdZ.LIZ(LoadStatus.LOAD_MORE);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void refresh() {
        C2264541DdZ c2264541DdZ = this.handler;
        if (c2264541DdZ != null) {
            c2264541DdZ.LIZ(LoadStatus.REFRESH);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public C0M0H getDetailDataConfig() {
        C0M0H c0m0h = new C0M0H();
        C775670UOc c775670UOc = C775680UOd.LIZ;
        int i = C775680UOd.LIZJ;
        c0m0h.LIZ = i;
        c0m0h.LIZIZ = i + 1;
        c0m0h.LJ = false;
        c0m0h.LIZJ = true;
        return c0m0h;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingLatest() {
        C2264541DdZ c2264541DdZ = this.handler;
        if (c2264541DdZ == null || c2264541DdZ.LIZIZ != LoadStatus.LOAD_OLD || !c2264541DdZ.LIZ.LJI) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingMore() {
        C2264541DdZ c2264541DdZ = this.handler;
        if (c2264541DdZ == null || c2264541DdZ.LIZIZ != LoadStatus.LOAD_MORE || !c2264541DdZ.LIZ.LJI) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isRefreshing() {
        C2264541DdZ c2264541DdZ = this.handler;
        if (c2264541DdZ != null) {
            if (c2264541DdZ.LIZIZ == LoadStatus.REFRESH && c2264541DdZ.LIZ.LJI) {
                return true;
            }
            if (c2264541DdZ.LIZIZ == LoadStatus.INIT && c2264541DdZ.LIZ.LJI) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void onDestroy() {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        C2264501DdV c2264501DdV;
        IIMAwemeIdProvider iIMAwemeIdProvider;
        List<Aweme> list;
        IIMAwemeIdProvider iIMAwemeIdProvider2;
        super.onDestroy();
        this.view = null;
        C2264501DdV c2264501DdV2 = this.stepContext;
        if (c2264501DdV2 != null && (iIMAwemeIdProvider2 = c2264501DdV2.LIZLLL) != null) {
            iIMAwemeIdProvider2.unregister();
        }
        C2264501DdV c2264501DdV3 = this.stepContext;
        if (c2264501DdV3 != null && (list = c2264501DdV3.LIZJ) != null) {
            list.clear();
        }
        IMModuleTag iMModuleTag = IMModuleTag.FEED;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("wwwwww onDestroy, isFinishing = ");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            boolValueOf = Boolean.valueOf(activity.isFinishing());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", isConfigurationChange = ");
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            boolValueOf2 = Boolean.valueOf(activity2.isChangingConfigurations());
        } else {
            boolValueOf2 = null;
        }
        sb.append(boolValueOf2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (getActivity().isFinishing() && (c2264501DdV = this.stepContext) != null && (iIMAwemeIdProvider = c2264501DdV.LIZLLL) != null && Intrinsics.areEqual(C0M32.LIZ, iIMAwemeIdProvider)) {
            C0M32.LIZ = null;
        }
        C2264541DdZ c2264541DdZ = this.handler;
        if (c2264541DdZ != null) {
            c2264541DdZ.LIZJ.LIZIZ();
        }
        EventBusWrapper.unregister(this);
    }

    public final AbstractC2264551Dda<C2132608Gz, Object, C319450CXk> provideCallback(C2264501DdV _stepContext) {
        Intrinsics.checkNotNullParameter(_stepContext, "_stepContext");
        return new AbstractC2264551Dda<C2132608Gz, Object, C319450CXk>() { // from class: com.ss.android.ugc.aweme.im.innerstream.impl.extension.ExtDataExtension.provideCallback.1
            {
                super(this.LJI);
            }

            @Override // X.AbstractC2264521DdX
            public final void LJIILIIL(C2264571Ddc<C2132608Gz> inputData) {
                long j;
                Intrinsics.checkNotNullParameter(inputData, "inputData");
                super.LJIILIIL(inputData);
                C2132608Gz c2132608Gz = inputData.LIZ;
                if (c2132608Gz != null) {
                    j = c2132608Gz.LIZ;
                } else {
                    j = 0;
                }
                final ALambdaS573S0200000_48 aLambdaS573S0200000_48 = new ALambdaS573S0200000_48(this, c2132608Gz, 27);
                if (j > 0) {
                    Task.delay(j).continueWith(new Continuation() { // from class: X.02gb
                        @Override // bolts.Continuation
                        public final Object then(Task task) {
                            aLambdaS573S0200000_48.invoke();
                            return Unit.INSTANCE;
                        }
                    }, Task.UI_THREAD_EXECUTOR);
                } else {
                    aLambdaS573S0200000_48.invoke();
                }
            }

            @Override // X.AbstractC2264521DdX
            public final boolean LJII(C319450CXk params, boolean z) {
                Integer num;
                Intrinsics.checkNotNullParameter(params, "params");
                if (z && (num = params.LIZ) != null) {
                    int iIntValue = num.intValue();
                    InterfaceC2264641Ddj interfaceC2264641Ddj = this.LJ.LJFF;
                    if (interfaceC2264641Ddj != null) {
                        return interfaceC2264641Ddj.E71(new C545870LMg(iIntValue, iIntValue + 1));
                    }
                    return false;
                }
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x0081  */
            @Override // X.AbstractC2264521DdX
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJIILJJIL(java.lang.Exception r8, com.ss.android.ugc.aweme.im.innerstream.impl.extension.step.LoadStatus r9) {
                /*
                    Method dump skipped, instructions count: 241
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.innerstream.impl.extension.ExtDataExtension.AnonymousClass1.LJIILJJIL(java.lang.Exception, com.ss.android.ugc.aweme.im.innerstream.impl.extension.step.LoadStatus):void");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        EventBusWrapper.register(this);
        this.view = view;
        IIMAwemeIdProvider iIMAwemeIdProvider = C0M32.LIZ;
        if (iIMAwemeIdProvider == null) {
            IMLog2.LJIIJ(IMModuleTag.FEED, "provide is null, no data", null);
            return false;
        }
        if (C01G4.LIZ(6)) {
            C0IFE.LIZ(getActivity());
        }
        final C2264501DdV c2264501DdV = new C2264501DdV(iIMAwemeIdProvider.LJIIJJI(), getActivity(), new ArrayList(), iIMAwemeIdProvider, getFeedContext(), view);
        this.stepContext = c2264501DdV;
        AbstractC2264551Dda<Object, Object, C319450CXk> abstractC2264551Dda = new AbstractC2264551Dda<Object, Object, C319450CXk>(c2264501DdV) { // from class: X.1DdT
            public long LJI;

            @Override // X.AbstractC2264521DdX
            public final void LJIIIIZZ() {
                EventBusWrapper.unregister(this);
            }

            @Override // X.AbstractC2264521DdX
            public final void LJIIJJI() {
                EventBusWrapper.register(this);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c2264501DdV);
                Intrinsics.checkNotNullParameter(c2264501DdV, "stepContext");
            }

            @Override // X.AbstractC2264521DdX
            public final void LJIILIIL(C2264571Ddc<Object> inputData) {
                Intrinsics.checkNotNullParameter(inputData, "inputData");
                super.LJIILIIL(inputData);
                if (System.currentTimeMillis() - this.LJI < 500) {
                    LJIJI(new DeleteCheckException("delete time is too near"), inputData.LIZIZ);
                } else {
                    LJIJ(inputData);
                }
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onIMMessageRecalled(C0LRC event) {
                String string;
                Long currentShowIndex;
                Intrinsics.checkNotNullParameter(event, "event");
                String strValueOf = String.valueOf(event.LIZIZ);
                IIMAwemeIdProvider iIMAwemeIdProvider2 = this.LJ.LIZLLL;
                if (iIMAwemeIdProvider2 != null && (currentShowIndex = iIMAwemeIdProvider2.getCurrentShowIndex()) != null) {
                    string = currentShowIndex.toString();
                } else {
                    string = null;
                }
                if (Intrinsics.areEqual(string, strValueOf)) {
                    IIMAwemeIdProvider iIMAwemeIdProvider3 = this.LJ.LIZLLL;
                    if (iIMAwemeIdProvider3 != null) {
                        long j = event.LIZIZ;
                        Long currentShowIndex2 = iIMAwemeIdProvider3.getCurrentShowIndex();
                        if (currentShowIndex2 != null && j == currentShowIndex2.longValue()) {
                            InterfaceC2264641Ddj interfaceC2264641Ddj = this.LJ.LJFF;
                            if (interfaceC2264641Ddj != null) {
                                interfaceC2264641Ddj.lV0();
                            }
                            Activity activityP = this.LJ.LJ.getActivityP();
                            if (activityP != null) {
                                DmtDialog.Builder builder = new DmtDialog.Builder(activityP);
                                builder.setTitle("消息已被撤回");
                                builder.setPositiveButton("确认", new ACListenerS552S0100000_28(activityP, 7));
                                builder.create().showDmtDialog().setCancelable(false);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                List<Aweme> list = this.LJ.LIZJ;
                if (list != null) {
                    Iterator<Aweme> it = list.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        if (TextUtils.equals(it.next().getAid(), strValueOf)) {
                            if (i >= 0) {
                                LIZ(new C319450CXk(Integer.valueOf(i), strValueOf, false), true);
                                return;
                            }
                            return;
                        }
                        i++;
                    }
                }
            }

            @Override // X.AbstractC2264521DdX
            public final boolean LJII(C319450CXk params, boolean z) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.LJI = System.currentTimeMillis();
                Integer num = params.LIZ;
                if (num != null) {
                    num.intValue();
                    this.LJ.LIZJ.remove(params.LIZ.intValue());
                    return true;
                }
                return false;
            }
        };
        C2264531DdY<Object, C2264421DdN, C319450CXk> c2264531DdY = new C2264531DdY<Object, C2264421DdN, C319450CXk>(c2264501DdV) { // from class: X.1Ddi
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                new AbstractC2264551Dda<FROM, TO, DURPARM>(CollectionsKt__CollectionsKt.listOf((Object[]) new NormalIMAwemeProviderStep[]{new NormalIMAwemeProviderStep(c2264501DdV), new C2264491DdU(c2264501DdV)}), c2264501DdV) { // from class: X.1DdY
                    public final List<AbstractC2264551Dda<FROM, TO, DURPARM>> LJI;
                    public AbstractC2264551Dda<FROM, TO, DURPARM> LJII;

                    @Override // X.AbstractC2264521DdX
                    public final boolean LJIIIZ() {
                        AbstractC2264551Dda<FROM, TO, DURPARM> abstractC2264551Dda2 = this.LJII;
                        if (abstractC2264551Dda2 != null) {
                            return abstractC2264551Dda2.LIZJ();
                        }
                        return false;
                    }

                    @Override // X.AbstractC2264521DdX
                    public final boolean LJIIJ() {
                        AbstractC2264551Dda<FROM, TO, DURPARM> abstractC2264551Dda2 = this.LJII;
                        if (abstractC2264551Dda2 != null) {
                            return abstractC2264551Dda2.LIZLLL();
                        }
                        return false;
                    }

                    @Override // X.AbstractC2264521DdX
                    public final void LJIIIIZZ() {
                        Iterator<AbstractC2264551Dda<FROM, TO, DURPARM>> it = this.LJI.iterator();
                        while (it.hasNext()) {
                            it.next().LIZIZ();
                        }
                    }

                    @Override // X.AbstractC2264521DdX
                    public final void LJIIJJI() {
                        Iterator<AbstractC2264551Dda<FROM, TO, DURPARM>> it = this.LJI.iterator();
                        while (it.hasNext()) {
                            it.next().LJ();
                        }
                    }

                    @Override // X.AbstractC2264521DdX
                    public final void LJIILIIL(C2264571Ddc<FROM> inputData) {
                        Intrinsics.checkNotNullParameter(inputData, "inputData");
                        super.LJIILIIL(inputData);
                        this.LJII = null;
                        Iterator<AbstractC2264551Dda<FROM, TO, DURPARM>> it = this.LJI.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            AbstractC2264551Dda<FROM, TO, DURPARM> next = it.next();
                            if (next.LJIJJ(inputData)) {
                                this.LJII = next;
                                break;
                            }
                        }
                        AbstractC2264551Dda<FROM, TO, DURPARM> abstractC2264551Dda2 = this.LJII;
                        if (abstractC2264551Dda2 != null) {
                            abstractC2264551Dda2.LJIILIIL(inputData);
                        } else {
                            LJIJI(new NoInterceptException("dealStep is null"), inputData.LIZIZ);
                        }
                    }

                    @Override // X.AbstractC2264521DdX
                    public final boolean LJII(C319450CXk c319450CXk, boolean z) {
                        AbstractC2264551Dda<FROM, TO, DURPARM> abstractC2264551Dda2 = this.LJII;
                        if (abstractC2264551Dda2 != null) {
                            return abstractC2264551Dda2.LIZ(c319450CXk, z);
                        }
                        return false;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(c2264501DdV);
                        Intrinsics.checkNotNullParameter(list, "list");
                        Intrinsics.checkNotNullParameter(c2264501DdV, "stepContext");
                        this.LJI = list;
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((AbstractC2264551Dda) it.next()).LJFF = this;
                        }
                    }

                    @Override // X.AbstractC2264521DdX
                    public final void LJIILJJIL(Exception e, LoadStatus loadStatus) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
                        super.LJIILJJIL(e, loadStatus);
                        this.LJII = null;
                        Iterator<AbstractC2264551Dda<FROM, TO, DURPARM>> it = this.LJI.iterator();
                        if (it.hasNext()) {
                            AbstractC2264551Dda<FROM, TO, DURPARM> next = it.next();
                            next.getClass();
                            this.LJII = next;
                        }
                        AbstractC2264551Dda<FROM, TO, DURPARM> abstractC2264551Dda2 = this.LJII;
                        if (abstractC2264551Dda2 != null) {
                            abstractC2264551Dda2.LJFF(e, loadStatus);
                        } else {
                            LJIJI(new NoInterceptException("dealStep is null"), loadStatus);
                        }
                    }
                };
                Intrinsics.checkNotNullParameter(c2264501DdV, "stepContext");
            }
        };
        abstractC2264551Dda.LIZ = c2264531DdY;
        c2264531DdY.LIZIZ = abstractC2264551Dda;
        AbstractC2264551Dda<C2264421DdN, C2264421DdN, C319450CXk> abstractC2264551Dda2 = new AbstractC2264551Dda<C2264421DdN, C2264421DdN, C319450CXk>(c2264501DdV) { // from class: X.1DdR
            public boolean LJI;
            public boolean LJII;

            @Override // X.AbstractC2264521DdX
            public final boolean LJIIIZ() {
                return this.LJI;
            }

            @Override // X.AbstractC2264521DdX
            public final boolean LJIIJ() {
                return this.LJII;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c2264501DdV);
                Intrinsics.checkNotNullParameter(c2264501DdV, "stepContext");
                this.LJI = true;
                this.LJII = true;
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
            @Override // X.AbstractC2264521DdX
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJIILIIL(X.C2264571Ddc<X.C2264421DdN> r4) {
                /*
                    r3 = this;
                    java.lang.String r0 = "inputData"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    T r0 = r4.LIZ
                    X.1DdN r0 = (X.C2264421DdN) r0
                    boolean r0 = r0.LIZLLL
                    r2 = 0
                    if (r0 != 0) goto L23
                    com.ss.android.ugc.aweme.im.innerstream.impl.extension.step.LoadStatus r1 = r4.LIZIZ
                    com.ss.android.ugc.aweme.im.innerstream.impl.extension.step.LoadStatus r0 = com.ss.android.ugc.aweme.im.innerstream.impl.extension.step.LoadStatus.LOAD_MORE
                    if (r1 != r0) goto L1a
                    r3.LJI = r2
                L16:
                    super.LJIILIIL(r4)
                    return
                L1a:
                    com.ss.android.ugc.aweme.im.innerstream.impl.extension.step.LoadStatus r1 = r4.LIZIZ
                    com.ss.android.ugc.aweme.im.innerstream.impl.extension.step.LoadStatus r0 = com.ss.android.ugc.aweme.im.innerstream.impl.extension.step.LoadStatus.LOAD_OLD
                    if (r1 != r0) goto L23
                    r3.LJII = r2
                    goto L16
                L23:
                    r0 = 1
                    r3.LJI = r0
                    r3.LJII = r0
                    goto L16
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2264461DdR.LJIILIIL(X.1Ddc):void");
            }

            @Override // X.AbstractC2264521DdX
            public final void LJIILL(C2264571Ddc<C2264421DdN> inputData) {
                Intrinsics.checkNotNullParameter(inputData, "inputData");
                if (inputData.LIZ.LIZ.isEmpty()) {
                    LJIJI(new EmptyException("no data loadmore"), inputData.LIZIZ);
                } else {
                    LJIJ(inputData);
                }
            }

            @Override // X.AbstractC2264521DdX
            public final void LJIILLIIL(C2264571Ddc<C2264421DdN> inputData) {
                Intrinsics.checkNotNullParameter(inputData, "inputData");
                if (inputData.LIZ.LIZ.isEmpty()) {
                    LJIJI(new EmptyException("no data loadold"), inputData.LIZIZ);
                } else {
                    LJIJ(inputData);
                }
            }

            @Override // X.AbstractC2264521DdX
            public final void LJIIZILJ(C2264571Ddc<C2264421DdN> inputData) {
                Intrinsics.checkNotNullParameter(inputData, "inputData");
                if (inputData.LIZ.LIZ.isEmpty()) {
                    this.LJ.LIZJ.clear();
                    LJIJI(new EmptyException("no data refresh"), inputData.LIZIZ);
                } else {
                    LJIJ(inputData);
                }
            }

            @Override // X.AbstractC2264521DdX
            public final void LJIIL(C2264571Ddc<C2264421DdN> inputData) {
                Intrinsics.checkNotNullParameter(inputData, "inputData");
                if (inputData.LIZ.LIZ.isEmpty()) {
                    LJI("init: nothing");
                    this.LJ.LIZJ.clear();
                    LJIJI(new EmptyException("no data init"), inputData.LIZIZ);
                    return;
                }
                if (inputData.LIZ.LIZJ.isEmpty()) {
                    LJI("onIMRegisterResult cached all");
                    C2264421DdN c2264421DdN = inputData.LIZ;
                    C2264411DdM.LIZLLL(c2264421DdN.LIZ, c2264421DdN.LIZIZ);
                    C2264501DdV c2264501DdV2 = this.LJ;
                    C2264411DdM.LJFF(c2264501DdV2.LIZLLL, c2264501DdV2.LJ, inputData.LIZ.LIZIZ);
                    this.LJ.LIZJ.addAll(inputData.LIZ.LIZIZ);
                    LJIJ(inputData);
                    return;
                }
                if (!inputData.LIZ.LIZIZ.isEmpty()) {
                    CrashlyticsWrapper.log("onIMRegisterResult cached partial");
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(inputData.LIZ.LIZIZ);
                    C2264421DdN c2264421DdN2 = inputData.LIZ;
                    C2264411DdM.LIZJ(c2264421DdN2.LIZ, c2264421DdN2.LIZIZ, arrayList, null);
                    C2264411DdM.LIZLLL(inputData.LIZ.LIZ, arrayList);
                    C2264501DdV c2264501DdV3 = this.LJ;
                    C2264411DdM.LJFF(c2264501DdV3.LIZLLL, c2264501DdV3.LJ, arrayList);
                    List<Aweme> list = this.LJ.LIZJ;
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        Aweme aweme = (Aweme) next;
                        if ((aweme != null && aweme.getAwemeType() == 6000) || !aweme.isFakeResponse()) {
                            arrayList2.add(next);
                        }
                    }
                    list.addAll(arrayList2);
                }
                LJIJ(inputData);
            }
        };
        c2264531DdY.LIZ = abstractC2264551Dda2;
        abstractC2264551Dda2.LIZIZ = c2264531DdY;
        AwemeRequestStep awemeRequestStep = new AwemeRequestStep(c2264501DdV);
        abstractC2264551Dda2.LIZ = awemeRequestStep;
        awemeRequestStep.LIZIZ = abstractC2264551Dda2;
        AbstractC2264551Dda<C2264581Ddd, C2132608Gz, C319450CXk> abstractC2264551Dda3 = new AbstractC2264551Dda<C2264581Ddd, C2132608Gz, C319450CXk>(c2264501DdV) { // from class: X.1DdQ
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c2264501DdV);
                Intrinsics.checkNotNullParameter(c2264501DdV, "stepContext");
            }

            @Override // X.AbstractC2264521DdX
            public final void LJIILL(C2264571Ddc<C2264581Ddd> inputData) {
                Intrinsics.checkNotNullParameter(inputData, "inputData");
                Collection<? extends Aweme> arrayList = inputData.LIZ.LIZ;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                this.LJ.LIZJ.addAll(arrayList);
                LJIJ(new C2264571Ddc(new C2132608Gz(0L, this.LJ.LIZJ), inputData.LIZIZ));
            }

            @Override // X.AbstractC2264521DdX
            public final void LJIILLIIL(C2264571Ddc<C2264581Ddd> inputData) {
                Intrinsics.checkNotNullParameter(inputData, "inputData");
                Collection<? extends Aweme> arrayList = inputData.LIZ.LIZ;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                this.LJ.LIZJ.addAll(0, arrayList);
                LJIJ(new C2264571Ddc(new C2132608Gz(0L, this.LJ.LIZJ), inputData.LIZIZ));
            }

            @Override // X.AbstractC2264521DdX
            public final void LJIIZILJ(C2264571Ddc<C2264581Ddd> inputData) {
                Intrinsics.checkNotNullParameter(inputData, "inputData");
                List arrayList = inputData.LIZ.LIZ;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                C2264501DdV c2264501DdV2 = this.LJ;
                C2264411DdM.LJFF(c2264501DdV2.LIZLLL, c2264501DdV2.LJ, arrayList);
                this.LJ.LIZJ.addAll(arrayList);
                LJIJ(new C2264571Ddc(new C2132608Gz(0L, this.LJ.LIZJ), inputData.LIZIZ));
            }

            @Override // X.AbstractC2264521DdX
            public final void LJIIL(C2264571Ddc<C2264581Ddd> inputData) {
                Set linkedHashSet;
                long j;
                List<Aweme> list;
                Intrinsics.checkNotNullParameter(inputData, "inputData");
                C2264421DdN c2264421DdN = inputData.LIZ.LIZLLL;
                if (c2264421DdN == null || (linkedHashSet = c2264421DdN.LJ) == null) {
                    linkedHashSet = new LinkedHashSet();
                }
                List arrayList = inputData.LIZ.LIZ;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                C2264501DdV c2264501DdV2 = this.LJ;
                C2264411DdM.LJFF(c2264501DdV2.LIZLLL, c2264501DdV2.LJ, arrayList);
                C2264421DdN c2264421DdN2 = inputData.LIZ.LIZLLL;
                if (c2264421DdN2 != null && (list = c2264421DdN2.LIZIZ) != null && (!list.isEmpty())) {
                    boolean z = false;
                    boolean z2 = false;
                    int i = 0;
                    for (Object obj : arrayList) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        Aweme aweme = (Aweme) obj;
                        if (linkedHashSet.contains(Integer.valueOf(i))) {
                            this.LJ.LIZJ.add(i, aweme);
                            z2 = true;
                        } else if (((Boolean) ImFeedReplaceSetting.LIZ.getValue()).booleanValue() && aweme.getAwemeType() != 6000 && aweme.isFakeResponse() && C2264411DdM.LIZ(aweme.getAid(), this.LJ.LIZJ.get(i).getAid())) {
                            IMModuleTag iMModuleTag = IMModuleTag.FEED;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("replace aid:");
                            sb.append(aweme.getAid());
                            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                            this.LJ.LIZJ.set(i, aweme);
                        }
                        if (C1737140vCH.LIZJ(aweme) && i >= 0 && i < this.LJ.LIZJ.size() && C2264411DdM.LIZ(aweme.getAid(), this.LJ.LIZJ.get(i).getAid())) {
                            z = true;
                        }
                        i = i2;
                    }
                    IMLog2.LIZJ(IMModuleTag.FEED, "init merge");
                    if (z && z2) {
                        j = 50;
                    }
                    LJIJ(new C2264571Ddc(new C2132608Gz(j, this.LJ.LIZJ), inputData.LIZIZ));
                }
                this.LJ.LIZJ.addAll(arrayList);
                IMLog2.LIZJ(IMModuleTag.FEED, "init add all");
                j = 0;
                LJIJ(new C2264571Ddc(new C2132608Gz(j, this.LJ.LIZJ), inputData.LIZIZ));
            }

            @Override // X.AbstractC2264521DdX
            public final void LJIILIIL(C2264571Ddc<C2264581Ddd> inputData) {
                List<C1731730v3Y> arrayList;
                List arrayList2;
                Aweme forwardItem;
                Aweme forwardItem2;
                Object next;
                Object next2;
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(inputData, "inputData");
                C2264421DdN c2264421DdN = inputData.LIZ.LIZLLL;
                if (c2264421DdN == null || (arrayList = c2264421DdN.LIZ) == null) {
                    arrayList = new ArrayList<>();
                }
                C2264421DdN c2264421DdN2 = inputData.LIZ.LIZLLL;
                if (c2264421DdN2 == null || (arrayList2 = c2264421DdN2.LIZIZ) == null) {
                    arrayList2 = new ArrayList();
                }
                List<Aweme> arrayList3 = inputData.LIZ.LIZ;
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                }
                List arrayList4 = inputData.LIZ.LIZIZ;
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                }
                List<VerificationFilter> list = inputData.LIZ.LIZJ;
                C2264411DdM.LIZJ(arrayList, arrayList2, arrayList3, list);
                C2264411DdM.LIZLLL(arrayList, arrayList3);
                IIMAwemeIdProvider iIMAwemeIdProvider2 = this.LJ.LIZLLL;
                for (Aweme forwardItem3 : arrayList3) {
                    if (forwardItem3.isFakeResponse()) {
                        if (C0IRJ.LIZIZ) {
                            if (forwardItem3.isForwardAweme()) {
                                forwardItem2 = forwardItem3.getForwardItem();
                                if (forwardItem2 != null) {
                                }
                            } else {
                                forwardItem2 = forwardItem3;
                            }
                            Iterator it = arrayList4.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (Intrinsics.areEqual(((FilterList) next).getAwemeId(), forwardItem2.getAid())) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            FilterList filterList = (FilterList) next;
                            if (filterList == null || (numValueOf = filterList.getReason()) == null) {
                                if (list != null) {
                                    Iterator<T> it2 = list.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            next2 = it2.next();
                                            if (Intrinsics.areEqual(((VerificationFilter) next2).LIZ(), forwardItem2.getAid())) {
                                                break;
                                            }
                                        } else {
                                            next2 = null;
                                            break;
                                        }
                                    }
                                    VerificationFilter verificationFilter = (VerificationFilter) next2;
                                    if (verificationFilter == null || (numValueOf = Integer.valueOf(verificationFilter.LIZIZ())) == null) {
                                    }
                                }
                            }
                            int iIntValue = numValueOf.intValue();
                            if (iIMAwemeIdProvider2 != null) {
                                iIMAwemeIdProvider2.LJIILL(iIntValue, forwardItem2);
                                if (!forwardItem3.isForwardAweme() ? (aid = forwardItem3.getAid()) == null : !((forwardItem = forwardItem3.getForwardItem()) != null && (aid = forwardItem.getAid()) != null)) {
                                    String aid = "";
                                }
                                iIMAwemeIdProvider2.LIZJ(aid);
                            }
                        }
                        if (iIMAwemeIdProvider2 != null) {
                            if (!forwardItem3.isForwardAweme()) {
                                String aid2 = "";
                                iIMAwemeIdProvider2.LIZJ(aid2);
                            } else {
                                iIMAwemeIdProvider2.LIZJ(aid2);
                            }
                        }
                    } else if (iIMAwemeIdProvider2 != null) {
                        if (forwardItem3.isForwardAweme()) {
                            forwardItem3 = forwardItem3.getForwardItem();
                        }
                        iIMAwemeIdProvider2.LLIIIZ(forwardItem3);
                    }
                }
                C2264421DdN c2264421DdN3 = inputData.LIZ.LIZLLL;
                if (c2264421DdN3 != null) {
                    c2264421DdN3.LIZ = arrayList;
                }
                super.LJIILIIL(new C2264571Ddc(new C2264581Ddd(arrayList3, arrayList4, list, c2264421DdN3), inputData.LIZIZ));
            }
        };
        awemeRequestStep.LIZ = abstractC2264551Dda3;
        abstractC2264551Dda3.LIZIZ = awemeRequestStep;
        AbstractC2264551Dda<C2132608Gz, Object, C319450CXk> next = provideCallback(c2264501DdV);
        Intrinsics.checkNotNullParameter(next, "next");
        abstractC2264551Dda3.LIZ = next;
        next.LIZIZ = abstractC2264551Dda3;
        C2264541DdZ c2264541DdZ = new C2264541DdZ(next, c2264501DdV);
        this.handler = c2264541DdZ;
        c2264541DdZ.LIZJ.LJ();
        C2264541DdZ c2264541DdZ2 = this.handler;
        if (c2264541DdZ2 != null) {
            c2264541DdZ2.LIZ(LoadStatus.INIT);
        }
        if (C775680UOd.LIZJ <= 0) {
            view.Sn(false);
        }
        return super.onInit(view);
    }

    public final boolean deleteItem(int i, String str, boolean z) {
        C2264541DdZ c2264541DdZ = this.handler;
        if (c2264541DdZ != null) {
            return c2264541DdZ.LIZJ.LIZ(new C319450CXk(Integer.valueOf(i), str, z), true);
        }
        return false;
    }
}
