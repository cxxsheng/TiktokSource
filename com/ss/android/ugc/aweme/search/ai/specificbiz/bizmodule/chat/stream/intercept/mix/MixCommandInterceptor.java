package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.intercept.mix;

import X.C1200500hEj;
import X.C1205140hMD;
import X.C1207510hQ2;
import X.C1208930hSK;
import X.C1208940hSL;
import X.C1208990hSQ;
import X.C1209000hSR;
import X.C897690Z3k;
import X.C898510Z6o;
import X.C901180ZGv;
import X.InterfaceC1203340hJJ;
import X.InterfaceC1203780hK1;
import X.InterfaceC1204910hLq;
import X.InterfaceC1208950hSM;
import X.InterfaceC1208980hSP;
import X.InterfaceC1209230hSo;
import X.InterfaceC1215020hc9;
import Y.AObserverS256S0100000_26;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.FoldableData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.intercept.InterceptResult;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.intercept.mix.MixCommandInterceptor;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.intercept.mix.StreamInterceptState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.utils.AnswerUtilsKt;
import com.ss.android.ugc.aweme.search.ai.specificbiz.utils.SearchAiKeepLiveStructGenerate;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class MixCommandInterceptor implements InterfaceC1204910hLq {
    public final FragmentActivity LIZ;
    public final Fragment LIZIZ;
    public final AiCardClientDataHolder LIZJ;
    public final FoldableData LIZLLL;
    public final C897690Z3k LJ;
    public final SearchAiStreamControlManageVM LJFF;
    public final InterfaceC1208950hSM LJI;
    public final InterfaceC1203340hJJ LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final C901180ZGv LJIIL;
    public StreamInterceptState LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public InterfaceC1209230hSo LJIIZILJ;
    public boolean LJIJ;
    public final Lazy LJIJI;
    public final C1208940hSL LJIJJ;
    public C1208990hSQ LJIJJLI;
    public C1209000hSR LJIL;
    public final AObserverS256S0100000_26 LJJ;
    public final AObserverS256S0100000_26 LJJI;
    public final AObserverS256S0100000_26 LJJIFFI;
    public final C1208930hSK LJJII;

    @Override // X.InterfaceC1204910hLq
    public final boolean LIZ() {
        return false;
    }

    @Override // X.InterfaceC1204910hLq
    public final void LIZIZ() {
    }

    public final String LJII() {
        C1207510hQ2 c1207510hQ2 = this.LIZJ.g;
        if (c1207510hQ2 != null) {
            return c1207510hQ2.LIZIZ;
        }
        return null;
    }

    public final void LJIIIIZZ() {
        boolean zLLLLLLZ;
        String strLJII = LJII();
        if (strLJII != null && strLJII.length() != 0 && this.LJIJ) {
            if (this.LJIIJ) {
                zLLLLLLZ = this.LJI.LLLLLLZ();
            } else {
                zLLLLLLZ = this.LJIILLIIL;
            }
            if (!zLLLLLLZ && strLJII != null) {
                this.LJI.LJLLI(strLJII, this.LJIJJ);
            }
        }
    }

    public final void LJIIIZ() {
        this.LJFF.dl1().Yk1(Integer.valueOf(this.LIZJ.a)).removeObserver(this.LJJI);
        this.LJFF.e.removeObserver(this.LJJ);
    }

    @Override // X.InterfaceC1204910hLq
    public final void LIZJ(InterfaceC1209230hSo streamHandle) {
        Intrinsics.checkNotNullParameter(streamHandle, "streamHandle");
        this.LJIIZILJ = streamHandle;
    }

    @Override // X.InterfaceC1204910hLq
    public final InterceptResult LJ(AiStreamCommand command) {
        FeedStructModel feedStructModel;
        RenderInfoItem renderInfoItem;
        FeedStructModel struct;
        CopyOnWriteArrayList<FeedStructModel> children;
        Intrinsics.checkNotNullParameter(command, "command");
        C898510Z6o containerInfo = command.getContainerInfo();
        String cardTypeName = null;
        if (containerInfo != null && (struct = containerInfo.getStruct()) != null && (children = struct.getChildren()) != null) {
            feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.firstOrNull((List) children);
        } else {
            feedStructModel = null;
        }
        if (!AnswerUtilsKt.LJIIJJI(feedStructModel)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("coreIntercept: cmd=NewCard, PassThrough, isFold=true ");
        if (feedStructModel != null && (renderInfoItem = feedStructModel.getRenderInfoItem()) != null) {
            cardTypeName = renderInfoItem.getCardTypeName();
        }
        sb.append(cardTypeName);
        C1200500hEj.LIZIZ("MixCommandInterceptor", StringBuilderCache.release(sb));
        return InterceptResult.PassThrough;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0080  */
    @Override // X.InterfaceC1204910hLq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.intercept.InterceptResult LJFF(com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand r5) {
        /*
            r4 = this;
            java.lang.String r0 = "command"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.intercept.mix.StreamInterceptState r1 = r4.LJIILIIL
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.intercept.mix.StreamInterceptState r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.intercept.mix.StreamInterceptState.AllStop
            if (r1 != r0) goto Le
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.intercept.InterceptResult r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.intercept.InterceptResult.Pending
            return r0
        Le:
            X.0Z6o r0 = r5.getContainerInfo()
            r2 = 0
            if (r0 == 0) goto L90
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = r0.getStruct()
            if (r0 == 0) goto L90
            java.util.concurrent.CopyOnWriteArrayList r0 = r0.getChildren()
            if (r0 == 0) goto L90
            java.lang.Object r3 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r3 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r3
        L27:
            java.lang.String r1 = r5.getCmd()
            java.lang.String r0 = "NewCard"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L8b
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "preIntercept: cmd=NewCard, "
            r1.append(r0)
            X.0Z3k r0 = r4.LJ
            java.lang.String r0 = r0.b
            r1.append(r0)
            r0 = 32
            r1.append(r0)
            if (r3 == 0) goto L8e
            com.ss.ugc.android.cachalot.core.model.RenderInfoItem r0 = r3.getRenderInfoItem()
            if (r0 == 0) goto L8e
            java.lang.String r0 = r0.getCardTypeName()
        L54:
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "MixCommandInterceptor"
            X.C1200500hEj.LIZIZ(r0, r1)
            java.lang.String r1 = com.ss.android.ugc.aweme.search.ai.specificbiz.utils.AnswerUtilsKt.LJFF(r3)
            if (r1 == 0) goto L8b
            X.0Z3k r0 = r4.LJ
            java.lang.String r0 = r0.b
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L80
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.SwitchButtonTabConfig r0 = r5.getTabConfig()
            if (r0 == 0) goto L7a
            java.lang.String r2 = r0.getSwitcherButtonFoldId()
        L7a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 == 0) goto L8b
        L80:
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommandArgs r1 = r5.getArgs()
            if (r1 == 0) goto L8b
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setRenderNextAfterFinished(r0)
        L8b:
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.intercept.InterceptResult r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.intercept.InterceptResult.PassThrough
            return r0
        L8e:
            r0 = r2
            goto L54
        L90:
            r3 = r2
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.intercept.mix.MixCommandInterceptor.LJFF(com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand):com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.intercept.InterceptResult");
    }

    @Override // X.InterfaceC1204910hLq
    public final InterceptResult LIZLLL(AiStreamCommand command) {
        boolean z;
        FeedStructModel feedStructModel;
        RenderInfoItem renderInfoItem;
        RenderInfoItem renderInfoItem2;
        RenderInfoItem renderInfoItem3;
        FeedStructModel struct;
        CopyOnWriteArrayList<FeedStructModel> children;
        FeedStructModel struct2;
        CopyOnWriteArrayList<FeedStructModel> children2;
        String cardTypeName;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(command, "command");
        StreamInterceptState streamInterceptState = this.LJIILIIL;
        String cardTypeName2 = null;
        if (streamInterceptState == StreamInterceptState.AllPass) {
            LJIIJ(command, null);
            return InterceptResult.PassThrough;
        }
        if (streamInterceptState == StreamInterceptState.AllStop) {
            return InterceptResult.Pending;
        }
        if (Intrinsics.areEqual(command.getCmd(), "NewCard")) {
            C898510Z6o containerInfo = command.getContainerInfo();
            if (containerInfo != null && (struct2 = containerInfo.getStruct()) != null && (children2 = struct2.getChildren()) != null) {
                Iterator<FeedStructModel> it = children2.iterator();
                z = true;
                while (it.hasNext()) {
                    FeedStructModel next = it.next();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("postIntercept: cmd=NewCard, children = ");
                    RenderInfoItem renderInfoItem4 = next.getRenderInfoItem();
                    if (renderInfoItem4 != null) {
                        cardTypeName = renderInfoItem4.getCardTypeName();
                    } else {
                        cardTypeName = null;
                    }
                    sb.append(cardTypeName);
                    C1200500hEj.LIZIZ("MixCommandInterceptor", StringBuilderCache.release(sb));
                    RenderInfoItem renderInfoItem5 = next.getRenderInfoItem();
                    if (renderInfoItem5 != null && (strLIZIZ = renderInfoItem5.LIZIZ()) != null && strLIZIZ.length() != 0) {
                        z = false;
                    }
                }
            } else {
                z = true;
            }
            C898510Z6o containerInfo2 = command.getContainerInfo();
            if (containerInfo2 != null && (struct = containerInfo2.getStruct()) != null && (children = struct.getChildren()) != null) {
                feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.firstOrNull((List) children);
            } else {
                feedStructModel = null;
            }
            if (z) {
                C1200500hEj.LIZIZ("MixCommandInterceptor", "postIntercept: cmd=NewCard, PassThrough, renderId=null");
                return InterceptResult.PassThrough;
            }
            if (AnswerUtilsKt.LJIIJJI(feedStructModel)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("postIntercept: cmd=NewCard, PassThrough, isFold=true ");
                if (feedStructModel != null && (renderInfoItem3 = feedStructModel.getRenderInfoItem()) != null) {
                    cardTypeName2 = renderInfoItem3.getCardTypeName();
                }
                sb2.append(cardTypeName2);
                C1200500hEj.LIZIZ("MixCommandInterceptor", StringBuilderCache.release(sb2));
                return InterceptResult.PassThrough;
            }
            if (this.LJIILJJIL) {
                this.LJIILJJIL = false;
                LJIIJ(command, new ALambdaS910S0100000_26(this, 280));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("postIntercept: cmd=NewCard, PassThrough canInsert ");
                if (feedStructModel != null && (renderInfoItem2 = feedStructModel.getRenderInfoItem()) != null) {
                    cardTypeName2 = renderInfoItem2.getCardTypeName();
                }
                sb3.append(cardTypeName2);
                C1200500hEj.LIZIZ("MixCommandInterceptor", StringBuilderCache.release(sb3));
                return InterceptResult.PassThrough;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("postIntercept: cmd=NewCard, Pending ");
            if (feedStructModel != null && (renderInfoItem = feedStructModel.getRenderInfoItem()) != null) {
                cardTypeName2 = renderInfoItem.getCardTypeName();
            }
            sb4.append(cardTypeName2);
            C1200500hEj.LIZIZ("MixCommandInterceptor", StringBuilderCache.release(sb4));
            return InterceptResult.Pending;
        }
        return InterceptResult.PassThrough;
    }

    public final void LJIIJ(AiStreamCommand aiStreamCommand, Function1<? super Boolean, Unit> function1) {
        FeedStructModel feedStructModel;
        FeedStructModel struct;
        CopyOnWriteArrayList<FeedStructModel> children;
        C898510Z6o containerInfo = aiStreamCommand.getContainerInfo();
        String id = null;
        if (containerInfo != null && (struct = containerInfo.getStruct()) != null && (children = struct.getChildren()) != null) {
            feedStructModel = children.get(0);
        } else {
            feedStructModel = null;
        }
        String strLJFF = AnswerUtilsKt.LJFF(feedStructModel);
        if (strLJFF != null && this.LJ.a.getValue() != null) {
            if (!Intrinsics.areEqual(strLJFF, this.LJ.a.getValue())) {
                AnswerUtilsKt.LJIILJJIL(feedStructModel, true);
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("postIntercept: updateIsFold true :");
                if (feedStructModel != null) {
                    id = feedStructModel.getId();
                }
                sb.append(id);
                C1200500hEj.LIZIZ("MixCommandInterceptor", StringBuilderCache.release(sb));
                return;
            }
            if (!AnswerUtilsKt.LJIIJJI(feedStructModel)) {
                return;
            }
            AnswerUtilsKt.LJIILJJIL(feedStructModel, false);
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("postIntercept: updateIsFold true :");
            if (feedStructModel != null) {
                id = feedStructModel.getId();
            }
            sb2.append(id);
            C1200500hEj.LIZIZ("MixCommandInterceptor", StringBuilderCache.release(sb2));
        }
    }

    @Override // X.InterfaceC1204910hLq
    public final void LJI(ResetScene scene, Map<String, ? extends Object> map) {
        boolean z;
        StreamInterceptState streamInterceptState;
        Object obj;
        StreamInterceptState streamInterceptState2;
        InterfaceC1208980hSP interfaceC1208980hSP;
        MutableLiveData mutableLiveDataLLJJL;
        Intrinsics.checkNotNullParameter(scene, "scene");
        boolean zIsFold = this.LIZLLL.isFold();
        boolean zIsScrollPause = this.LIZLLL.isScrollPause();
        if (zIsFold || zIsScrollPause) {
            this.LJIJ = false;
            this.LJIILJJIL = true;
            this.LJIILLIIL = false;
            String strLJII = LJII();
            if (strLJII != null && strLJII.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            Boolean bool = null;
            if ((true ^ z) && strLJII != null) {
                this.LJI.LJLLI(strLJII, this.LJIJJ);
                this.LJI.LLILZ(strLJII, this.LJIJJ);
            }
            this.LJFF.dl1().Yk1(Integer.valueOf(this.LIZJ.a)).removeObserver(this.LJJI);
            this.LJFF.e.removeObserver(this.LJJ);
            this.LJFF.dl1().Yk1(Integer.valueOf(this.LIZJ.a)).observeForever(this.LJJI);
            this.LJFF.e.observeForever(this.LJJ, false);
            InterfaceC1203780hK1 interfaceC1203780hK1LJ = this.LJII.LJ();
            if (interfaceC1203780hK1LJ != null && (mutableLiveDataLLJJL = interfaceC1203780hK1LJ.LLJJL()) != null) {
                mutableLiveDataLLJJL.removeObserver(this.LJJIFFI);
                mutableLiveDataLLJJL.observeForever(this.LJJIFFI);
            }
            if (this.LJIIIZ && (interfaceC1208980hSP = (InterfaceC1208980hSP) this.LJIJI.getValue()) != null) {
                interfaceC1208980hSP.LIZIZ(this.LIZJ.a, this.LJJII);
            }
            if (scene == ResetScene.INIT) {
                this.LJIILL = !zIsFold;
                if (zIsFold) {
                    streamInterceptState2 = StreamInterceptState.Control;
                } else {
                    streamInterceptState2 = StreamInterceptState.AllPass;
                }
                this.LJIILIIL = streamInterceptState2;
            } else {
                if (this.LJIIIIZZ) {
                    if (this.LJIILL) {
                        this.LJIILIIL = StreamInterceptState.AllPass;
                    } else {
                        this.LJIILIIL = StreamInterceptState.Control;
                    }
                } else {
                    this.LJIILL = !zIsFold;
                    if (zIsFold) {
                        streamInterceptState = StreamInterceptState.Control;
                    } else {
                        streamInterceptState = StreamInterceptState.AllPass;
                    }
                    this.LJIILIIL = streamInterceptState;
                }
                if (map != null) {
                    obj = map.get("ai_search_deepmode");
                } else {
                    obj = null;
                }
                if (obj instanceof Boolean) {
                    bool = (Boolean) obj;
                }
                InterfaceC1208950hSM interfaceC1208950hSM = this.LJI;
                String strLJII2 = LJII();
                if (strLJII2 == null) {
                    strLJII2 = "";
                }
                interfaceC1208950hSM.LLILIL(bool, strLJII2);
            }
            if (zIsFold && this.LJIJJLI == null) {
                this.LJIJJLI = new C1208990hSQ(this);
            }
            if (zIsScrollPause && this.LJIL == null) {
                this.LJIL = new C1209000hSR(this);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0hSL] */
    public MixCommandInterceptor(FragmentActivity activity, Fragment fragment, AiCardClientDataHolder dataHolder, FoldableData foldableData, C897690Z3k canvasSwitchVM, SearchAiStreamControlManageVM streamControlManageVM, InterfaceC1208950hSM topOneCardApi, C1205140hMD commonAbility, boolean z, boolean z2, boolean z3, boolean z4, C901180ZGv c901180ZGv) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        Intrinsics.checkNotNullParameter(foldableData, "foldableData");
        Intrinsics.checkNotNullParameter(canvasSwitchVM, "canvasSwitchVM");
        Intrinsics.checkNotNullParameter(streamControlManageVM, "streamControlManageVM");
        Intrinsics.checkNotNullParameter(topOneCardApi, "topOneCardApi");
        Intrinsics.checkNotNullParameter(commonAbility, "commonAbility");
        this.LIZ = activity;
        this.LIZIZ = fragment;
        this.LIZJ = dataHolder;
        this.LIZLLL = foldableData;
        this.LJ = canvasSwitchVM;
        this.LJFF = streamControlManageVM;
        this.LJI = topOneCardApi;
        this.LJII = commonAbility;
        this.LJIIIIZZ = z;
        this.LJIIIZ = z2;
        this.LJIIJ = z3;
        this.LJIIJJI = z4;
        this.LJIIL = c901180ZGv;
        this.LJIILIIL = StreamInterceptState.Control;
        this.LJIILJJIL = true;
        this.LJIILL = true;
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 531));
        this.LJIJJ = new InterfaceC1215020hc9() { // from class: X.0hSL
            @Override // X.InterfaceC1215020hc9
            public final void onPause() {
                C1209000hSR c1209000hSR = this.LIZ.LJIL;
                if (c1209000hSR != null) {
                    MixCommandInterceptor mixCommandInterceptor = c1209000hSR.LIZ;
                    mixCommandInterceptor.LJIILIIL = StreamInterceptState.AllStop;
                    InterfaceC1209230hSo interfaceC1209230hSo = mixCommandInterceptor.LJIIZILJ;
                    if (interfaceC1209230hSo != null) {
                        interfaceC1209230hSo.LIZ(false);
                    }
                    C1200500hEj.LIZIZ("MixCommandInterceptor", "onPause");
                }
            }

            @Override // X.InterfaceC1215020hc9
            public final void onResume() {
                StreamInterceptState streamInterceptState;
                C1209000hSR c1209000hSR = this.LIZ.LJIL;
                if (c1209000hSR != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onResume: isExpanded=");
                    sb.append(c1209000hSR.LIZ.LJIILL);
                    C1200500hEj.LIZIZ("MixCommandInterceptor", StringBuilderCache.release(sb));
                    MixCommandInterceptor mixCommandInterceptor = c1209000hSR.LIZ;
                    if (mixCommandInterceptor.LJIILL) {
                        streamInterceptState = StreamInterceptState.AllPass;
                    } else {
                        streamInterceptState = StreamInterceptState.Control;
                    }
                    mixCommandInterceptor.LJIILIIL = streamInterceptState;
                    InterfaceC1209230hSo interfaceC1209230hSo = mixCommandInterceptor.LJIIZILJ;
                    if (interfaceC1209230hSo != null) {
                        interfaceC1209230hSo.LIZ(true);
                    }
                    InterfaceC1209230hSo interfaceC1209230hSo2 = c1209000hSR.LIZ.LJIIZILJ;
                    if (interfaceC1209230hSo2 != null) {
                        interfaceC1209230hSo2.LIZIZ();
                    }
                }
            }

            @Override // X.InterfaceC1215020hc9
            public final void LIZ() {
                C898510Z6o c898510Z6oH;
                C1208990hSQ c1208990hSQ = this.LIZ.LJIJJLI;
                if (c1208990hSQ != null) {
                    MixCommandInterceptor mixCommandInterceptor = c1208990hSQ.LIZ;
                    if (!mixCommandInterceptor.LJIILL) {
                        mixCommandInterceptor.LJIILL = true;
                        mixCommandInterceptor.LJIILIIL = StreamInterceptState.AllPass;
                        mixCommandInterceptor.LJIIIIZZ();
                        C1200500hEj.LIZIZ("MixCommandInterceptor", "onExpand");
                        if (c1208990hSQ.LIZ.LIZJ.LJI().isEmpty()) {
                            C1200500hEj.LIZIZ("MixCommandInterceptor", "onExpand: pendingCmd empty");
                            return;
                        }
                        MixCommandInterceptor mixCommandInterceptor2 = c1208990hSQ.LIZ;
                        if (mixCommandInterceptor2.LJIJ) {
                            InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880YlbLJII = mixCommandInterceptor2.LJII.LJII();
                            C897600Z3b config = null;
                            if (interfaceC887880YlbLJII != null && (c898510Z6oH = interfaceC887880YlbLJII.h()) != null) {
                                InterfaceC1205100hM9 interfaceC1205100hM9LIZIZ = c1208990hSQ.LIZ.LJII.LIZIZ();
                                if (interfaceC1205100hM9LIZIZ != null) {
                                    config = interfaceC1205100hM9LIZIZ.getConfig();
                                }
                                SearchAiKeepLiveStructGenerate searchAiKeepLiveStructGenerate = SearchAiKeepLiveStructGenerate.LIZIZ;
                                MixCommandInterceptor mixCommandInterceptor3 = c1208990hSQ.LIZ;
                                AiCardClientDataHolder dataHolder2 = mixCommandInterceptor3.LIZJ;
                                InterfaceC1203340hJJ interfaceC1203340hJJ = mixCommandInterceptor3.LJII;
                                searchAiKeepLiveStructGenerate.getClass();
                                Intrinsics.checkNotNullParameter(dataHolder2, "dataHolder");
                                int size = dataHolder2.LJI().size();
                                if (size <= 0) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("handleOldRoundPendingCmd: token=");
                                    sb.append(dataHolder2.a);
                                    sb.append(", currentPendingCount=0");
                                    C1200500hEj.LIZIZ("KeepLiveStructGenerate", StringBuilderCache.release(sb));
                                    return;
                                }
                                int i = 0;
                                do {
                                    i++;
                                    if (dataHolder2.LJI().isEmpty()) {
                                        return;
                                    } else {
                                        searchAiKeepLiveStructGenerate.LJ(dataHolder2.LJI().remove(0), dataHolder2, c898510Z6oH, interfaceC1203340hJJ, config, true);
                                    }
                                } while (i < size);
                                return;
                            }
                            C1200500hEj.LIZIZ("MixCommandInterceptor", "onExpand: rootResult == null");
                            return;
                        }
                        InterfaceC1209230hSo interfaceC1209230hSo = mixCommandInterceptor2.LJIIZILJ;
                        if (interfaceC1209230hSo == null) {
                            return;
                        }
                        interfaceC1209230hSo.LIZIZ();
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1215020hc9
            public final void LIZJ(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                MixCommandInterceptor mixCommandInterceptor = this.LIZ;
                mixCommandInterceptor.LJIILLIIL = true;
                if (mixCommandInterceptor.LJIJJLI != null && (view instanceof InterfaceC1209740hTd)) {
                    ((InterfaceC1209740hTd) view).setFixedHeightEnable(true);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1215020hc9
            public final void LIZLLL(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                MixCommandInterceptor mixCommandInterceptor = this.LIZ;
                mixCommandInterceptor.LJIILLIIL = false;
                if (mixCommandInterceptor.LJIJJLI != null && (view instanceof InterfaceC1209740hTd)) {
                    ((InterfaceC1209740hTd) view).setFixedHeightEnable(false);
                }
            }

            @Override // X.InterfaceC1215020hc9
            public final void LIZIZ(int i, boolean z5) {
                InterfaceC1209230hSo interfaceC1209230hSo;
                C1208990hSQ c1208990hSQ = this.LIZ.LJIJJLI;
                if (c1208990hSQ != null) {
                    MixCommandInterceptor mixCommandInterceptor = c1208990hSQ.LIZ;
                    if (mixCommandInterceptor.LJIILIIL == StreamInterceptState.Control && mixCommandInterceptor.LJIILJJIL != z5) {
                        mixCommandInterceptor.LJIILJJIL = z5;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onInsertCard: isInsertCard=");
                        sb.append(z5);
                        sb.append(", leaveHeight=");
                        sb.append(i);
                        sb.append("，pendingCmdSize=");
                        sb.append(c1208990hSQ.LIZ.LIZJ.LJI().size());
                        C1200500hEj.LIZIZ("MixCommandInterceptor", StringBuilderCache.release(sb));
                        if (z5 && (interfaceC1209230hSo = c1208990hSQ.LIZ.LJIIZILJ) != null) {
                            interfaceC1209230hSo.LIZIZ();
                        }
                    }
                }
            }
        };
        this.LJJ = new AObserverS256S0100000_26(this, 43);
        this.LJJI = new AObserverS256S0100000_26(this, 45);
        this.LJJIFFI = new AObserverS256S0100000_26(this, 44);
        this.LJJII = new C1208930hSK(this);
        LJI(ResetScene.INIT, null);
    }
}
