package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.agent;

import X.C0ADN;
import X.C1197070h9C;
import X.C1200420hEb;
import X.C1200500hEj;
import X.C1201570hGS;
import X.C1201590hGU;
import X.C1202560hI3;
import X.C1203530hJc;
import X.C1203690hJs;
import X.C384280EvH;
import X.C438901gW;
import X.C517580KBl;
import X.C840390WrC;
import X.C840420WrF;
import X.InterfaceC1197080h9D;
import X.InterfaceC1202450hHs;
import X.InterfaceC535040Krr;
import X.InterfaceC840380WrB;
import Y.ACallableS4S1100000_8;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.LogPbBean;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.assistpanel.AssistantPanel;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.SearchAiBottomAgent;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.panel.AiIdeaPanel$resultAdapter$1;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.core.StateType;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.idea.AiIdeaPanelStateValue;
import com.ss.android.ugc.aweme.search.component.ui.event.Type;
import com.ss.android.ugc.aweme.search.component.ui.input.agent.ActionStrategy;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import defpackage.d2;
import defpackage.e2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchAiAgentModule implements InterfaceC1202450hHs {
    public final FragmentActivity LIZ;
    public SearchAiBottomAgent LIZIZ;
    public final Lazy LIZJ;
    public C840390WrC LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public final SearchAiViewModel LIZLLL() {
        return (SearchAiViewModel) this.LJ.getValue();
    }

    @Override // X.InterfaceC1202450hHs
    public final SearchAiBottomAgent LIZ(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (this.LIZIZ == null) {
            this.LIZIZ = new SearchAiBottomAgent(this.LIZ, recyclerView);
        }
        SearchAiBottomAgent searchAiBottomAgent = this.LIZIZ;
        Intrinsics.checkNotNull(searchAiBottomAgent);
        return searchAiBottomAgent;
    }

    public final void LJFF(boolean z) {
        MutableLiveData<Boolean> mutableLiveData;
        SearchAiViewModel searchAiViewModelLIZ = C517580KBl.LIZ(this.LIZ);
        if (searchAiViewModelLIZ != null && (mutableLiveData = searchAiViewModelLIZ.j) != null) {
            mutableLiveData.setValue(Boolean.valueOf(!z));
        }
    }

    public SearchAiAgentModule(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 670));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 672));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 671));
    }

    public static List LIZJ(String str) {
        List<C0ADN> listLIZIZ;
        SearchJson.LIZ.getClass();
        C438901gW c438901gW = (C438901gW) SearchJson.LIZJ(str, C438901gW.class);
        if (c438901gW != null && (listLIZIZ = c438901gW.LIZIZ()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
            int i = 0;
            for (Object obj : listLIZIZ) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C0ADN c0adn = (C0ADN) obj;
                arrayList.add(new C840420WrF(Integer.valueOf(i), c0adn.LIZ(), c0adn.LIZIZ(), c438901gW.LIZ()));
                i = i2;
            }
            return arrayList;
        }
        return null;
    }

    @Override // X.InterfaceC1202450hHs
    public final void LIZIZ(boolean z) {
        C1203530hJc c1203530hJcLIZ;
        List<d2> list;
        AssistantPanel assistantPanel;
        String groupId;
        C1202560hI3 c1202560hI3;
        EnterMobParams enterMobParams;
        SearchAiBottomAgent searchAiBottomAgent = this.LIZIZ;
        if (searchAiBottomAgent != null && (c1203530hJcLIZ = searchAiBottomAgent.LIZ()) != null && (list = c1203530hJcLIZ.c) != null && !list.isEmpty()) {
            LJFF(false);
            if (z) {
                SearchAiViewModel searchAiViewModelLIZLLL = LIZLLL();
                if (searchAiViewModelLIZLLL == null || (c1202560hI3 = searchAiViewModelLIZLLL.a) == null || (enterMobParams = c1202560hI3.LIZ) == null || (groupId = enterMobParams.getGroupId()) == null) {
                    groupId = "";
                }
                InterfaceC1197080h9D interfaceC1197080h9DLIZIZ = C1197070h9C.LIZIZ("/aweme/v1/search/gpt/aisearch/get_feed_rs", groupId);
                if ((interfaceC1197080h9DLIZIZ instanceof InterfaceC1197080h9D) && interfaceC1197080h9DLIZIZ != null) {
                    interfaceC1197080h9DLIZIZ.LIZJ(new InterfaceC535040Krr<String>() { // from class: X.0h9c
                        @Override // X.InterfaceC535040Krr
                        public final void onError(Exception e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            Lazy lazy = SearchTool.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("SearchStreamModelCallback onError: ");
                            sb.append(e.getMessage());
                            SearchTool.LIZJ(StringBuilderCache.release(sb));
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("SearchStreamModelCallback onError: ");
                            sb2.append(e.getMessage());
                            SearchTool.LJIIL("SearchCommonCustomCrash", new Exception(StringBuilderCache.release(sb2)));
                            this.LIZ.LJFF(true);
                        }

                        @Override // X.InterfaceC535040Krr
                        public void onEvent(String str, String str2, String str3) {
                            Task.callInBackground(new ACallableS4S1100000_8(this.LIZ, str3, 9));
                        }
                    }, true);
                    return;
                } else {
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new SearchAiAgentModule$showIdeaPanel$1(this, groupId, C1200420hEb.LIZ(groupId), null), 3, null);
                    return;
                }
            }
            C840390WrC c840390WrC = this.LIZLLL;
            if (c840390WrC == null || (assistantPanel = (AssistantPanel) this.LIZJ.getValue()) == null) {
                return;
            }
            assistantPanel.LIZLLL(c840390WrC);
            return;
        }
        C1200500hEj.LJI("agentManager?.bottomAgentAdapter isNullOrEmpty");
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0hJd] */
    public final void LJ(final List<C840420WrF> list) {
        AssistantPanel assistantPanel;
        Fragment fragment;
        C1201570hGS c1201570hGS;
        MutableLiveData<C1201590hGU> mutableLiveData;
        if (list.isEmpty()) {
            LJFF(true);
            return;
        }
        if (this.LIZLLL == null) {
            FragmentActivity fragmentActivity = this.LIZ;
            final d2 d2Var = new d2(C1203690hJs.LIZ, C1203690hJs.LIZIZ, C1203690hJs.LIZJ, C1203690hJs.LIZLLL, new e2(Integer.valueOf(ActionStrategy.ActionType.Inspiration.getActionType()), null, null), false, C1203690hJs.LJ);
            SearchAiViewModel searchAiViewModelLIZLLL = LIZLLL();
            if (searchAiViewModelLIZLLL != null && (fragment = searchAiViewModelLIZLLL.b) != null && (c1201570hGS = (C1201570hGS) this.LJFF.getValue()) != null && (mutableLiveData = c1201570hGS.a) != null) {
                mutableLiveData.observe(fragment, new C384280EvH(new ALambdaS910S0100000_26(this, 337)));
            }
            C840390WrC c840390WrC = new C840390WrC(fragmentActivity, new InterfaceC840380WrB() { // from class: X.0hJd
                public int LIZ;

                @Override // X.InterfaceC840380WrB
                public final void onClickClose() throws JSONException {
                    AssistantPanel assistantPanel2 = (AssistantPanel) this.LIZIZ.LIZJ.getValue();
                    if (assistantPanel2 != null) {
                        assistantPanel2.LIZIZ();
                    }
                    JSONObject jSONObject = new JSONObject();
                    List<C840420WrF> list2 = list;
                    jSONObject.put("button_type", "click_close");
                    jSONObject.put("words_num", list2.size());
                    LJI("trending_click", jSONObject);
                }

                @Override // X.InterfaceC840380WrB
                public final void LIZ() throws JSONException {
                    InterfaceC1202680hIF interfaceC1202680hIFYk1;
                    InterfaceC1203810hK4 interfaceC1203810hK4LIZ;
                    C1206890hP2 c1206890hP2;
                    AbstractC1206910hP4 abstractC1206910hP4;
                    InterfaceC1202680hIF interfaceC1202680hIFYk12;
                    InterfaceC1203810hK4 interfaceC1203810hK4LIZ2;
                    InterfaceC1202680hIF interfaceC1202680hIFYk13;
                    InterfaceC1204170hKe interfaceC1204170hKeLIZJ;
                    InterfaceC1204290hKq inputEditBar;
                    this.LIZIZ.LJFF(false);
                    SearchAiViewModel searchAiViewModelLIZLLL2 = this.LIZIZ.LIZLLL();
                    if (searchAiViewModelLIZLLL2 != null && (interfaceC1202680hIFYk13 = searchAiViewModelLIZLLL2.Yk1()) != null && (interfaceC1204170hKeLIZJ = interfaceC1202680hIFYk13.LIZJ()) != null && (inputEditBar = interfaceC1204170hKeLIZJ.getInputEditBar()) != null) {
                        inputEditBar.LIZ();
                    }
                    SearchAiViewModel searchAiViewModelLIZLLL3 = this.LIZIZ.LIZLLL();
                    if (searchAiViewModelLIZLLL3 != null && (interfaceC1202680hIFYk12 = searchAiViewModelLIZLLL3.Yk1()) != null && (interfaceC1203810hK4LIZ2 = interfaceC1202680hIFYk12.LIZ()) != null) {
                        interfaceC1203810hK4LIZ2.LJJIJLIJ(false);
                    }
                    SearchAiViewModel searchAiViewModelLIZLLL4 = this.LIZIZ.LIZLLL();
                    if (searchAiViewModelLIZLLL4 != null && (interfaceC1202680hIFYk1 = searchAiViewModelLIZLLL4.Yk1()) != null && (interfaceC1203810hK4LIZ = interfaceC1202680hIFYk1.LIZ()) != null && (c1206890hP2 = (C1206890hP2) interfaceC1203810hK4LIZ.LLZLI(C1206890hP2.class)) != null && (abstractC1206910hP4 = (AbstractC1206910hP4) c1206890hP2.LIZ(StateType.IDEA_PANEL)) != null) {
                        C775600UNv c775600UNv = new C775600UNv();
                        c775600UNv.LIZ = AiIdeaPanelStateValue.EXPAND;
                        abstractC1206910hP4.LIZIZ(c775600UNv);
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("words_num", list.size());
                    LJI("trending_show", jSONObject);
                    this.LIZ++;
                }

                @Override // X.InterfaceC840380WrB
                public final void LIZJ() {
                    int size;
                    InterfaceC1202680hIF interfaceC1202680hIFYk1;
                    InterfaceC1204170hKe interfaceC1204170hKeLIZJ;
                    InterfaceC1204290hKq inputEditBar;
                    this.LIZIZ.LJFF(true);
                    SearchAiViewModel searchAiViewModelLIZLLL2 = this.LIZIZ.LIZLLL();
                    if (searchAiViewModelLIZLLL2 != null && (interfaceC1202680hIFYk1 = searchAiViewModelLIZLLL2.Yk1()) != null && (interfaceC1204170hKeLIZJ = interfaceC1202680hIFYk1.LIZJ()) != null && (inputEditBar = interfaceC1204170hKeLIZJ.getInputEditBar()) != null) {
                        inputEditBar.LIZIZ();
                    }
                    C840390WrC c840390WrC2 = this.LIZIZ.LIZLLL;
                    if (c840390WrC2 != null) {
                        size = c840390WrC2.LIZLLL.c.size();
                    } else {
                        size = 0;
                    }
                    if (size > 0) {
                        SearchAiBottomAgent searchAiBottomAgent = this.LIZIZ.LIZIZ;
                        if (searchAiBottomAgent != null) {
                            d2 agent = d2Var;
                            Intrinsics.checkNotNullParameter(agent, "agent");
                            if (!((ArrayList) searchAiBottomAgent.LIZ().c).contains(agent)) {
                                C1203530hJc c1203530hJcLIZ = searchAiBottomAgent.LIZ();
                                c1203530hJcLIZ.getClass();
                                ((ArrayList) c1203530hJcLIZ.c).add(0, agent);
                                c1203530hJcLIZ.notifyItemInserted(0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    SearchAiBottomAgent searchAiBottomAgent2 = this.LIZIZ.LIZIZ;
                    if (searchAiBottomAgent2 == null) {
                        return;
                    }
                    d2 agent2 = d2Var;
                    Intrinsics.checkNotNullParameter(agent2, "agent");
                    if (!((ArrayList) searchAiBottomAgent2.LIZ().c).contains(agent2)) {
                        return;
                    }
                    C1203530hJc c1203530hJcLIZ2 = searchAiBottomAgent2.LIZ();
                    c1203530hJcLIZ2.getClass();
                    int iIndexOf = ((ArrayList) c1203530hJcLIZ2.c).indexOf(agent2);
                    ((ArrayList) c1203530hJcLIZ2.c).remove(agent2);
                    c1203530hJcLIZ2.notifyItemRemoved(iIndexOf);
                }

                /* JADX WARN: Removed duplicated region for block: B:38:0x007f  */
                /* JADX WARN: Removed duplicated region for block: B:41:0x008a A[RETURN] */
                @Override // X.InterfaceC840380WrB
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final int LJ() {
                    /*
                        r7 = this;
                        com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.agent.SearchAiAgentModule r0 = r7.LIZIZ
                        com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel r0 = r0.LIZLLL()
                        r6 = 0
                        if (r0 == 0) goto L8b
                        X.0hIF r0 = r0.Yk1()
                        if (r0 == 0) goto L8b
                        X.0Ys0 r0 = r0.LJIILIIL()
                        if (r0 == 0) goto L8b
                        android.view.View r5 = r0.LJJIJL()
                        if (r5 == 0) goto L8b
                        com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.agent.SearchAiAgentModule r0 = r7.LIZIZ
                        com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel r0 = r0.LIZLLL()
                        r4 = 0
                        if (r0 == 0) goto L7f
                        X.0hIF r0 = r0.Yk1()
                        if (r0 == 0) goto L7f
                        X.0Ys0 r0 = r0.LJIILIIL()
                        if (r0 == 0) goto L7f
                        java.util.List r0 = r0.LLZZZZ()
                        if (r0 == 0) goto L7f
                        java.util.List r0 = kotlin.collections.CollectionsKt.reversed(r0)
                        if (r0 == 0) goto L7f
                        java.util.Iterator r3 = r0.iterator()
                    L40:
                        boolean r0 = r3.hasNext()
                        if (r0 == 0) goto L70
                        java.lang.Object r2 = r3.next()
                        r0 = r2
                        com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard r0 = (com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard) r0
                        com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = r0.getModel()
                        com.ss.ugc.android.cachalot.core.model.RenderInfoItem r0 = r0.getRenderInfoItem()
                        if (r0 == 0) goto L6f
                        com.google.gson.JsonObject r1 = r0.LIZ()
                        if (r1 == 0) goto L6f
                        java.lang.String r0 = "type"
                        com.google.gson.JsonElement r0 = r1.get(r0)
                        if (r0 == 0) goto L6f
                        int r1 = r0.getAsInt()
                        r0 = 666981(0xa2d65, float:9.3464E-40)
                        if (r1 != r0) goto L6f
                        goto L40
                    L6f:
                        r4 = r2
                    L70:
                        com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard r4 = (com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard) r4
                        if (r4 == 0) goto L7f
                        android.view.View r0 = r4.getView()
                        if (r0 == 0) goto L7f
                        int r1 = r0.getBottom()
                        goto L83
                    L7f:
                        int r1 = r5.getHeight()
                    L83:
                        int r0 = r5.getHeight()
                        int r0 = r0 - r1
                        if (r0 < 0) goto L8b
                        return r0
                    L8b:
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1203540hJd.LJ():int");
                }

                @Override // X.InterfaceC840380WrB
                public final void LJFF(C840420WrF itemData) throws JSONException {
                    Intrinsics.checkNotNullParameter(itemData, "itemData");
                    LJI("trending_words_show", LJII(itemData));
                }

                public static JSONObject LJII(C840420WrF c840420WrF) throws JSONException {
                    int i;
                    Object objFirstOrNull;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("words_content", c840420WrF.LIZIZ);
                    jSONObject.put("words_position", c840420WrF.LIZ);
                    if (c840420WrF.LIZJ == null) {
                        i = 0;
                    } else {
                        i = 1;
                    }
                    jSONObject.put("has_pic", i);
                    UrlModel urlModel = c840420WrF.LIZJ;
                    if (urlModel != null) {
                        List<String> urlList = urlModel.getUrlList();
                        if (urlList != null) {
                            objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList);
                        } else {
                            objFirstOrNull = null;
                        }
                        jSONObject.put("raw_pic", objFirstOrNull);
                    }
                    return jSONObject;
                }

                @Override // X.InterfaceC840380WrB
                public final void LIZLLL(float f) {
                    InterfaceC1202680hIF interfaceC1202680hIFYk1;
                    InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL;
                    View viewLJJIJL;
                    InterfaceC1202680hIF interfaceC1202680hIFYk12;
                    InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL2;
                    View viewLJJIJL2;
                    SearchAiViewModel searchAiViewModelLIZLLL2 = this.LIZIZ.LIZLLL();
                    if (searchAiViewModelLIZLLL2 != null && (interfaceC1202680hIFYk12 = searchAiViewModelLIZLLL2.Yk1()) != null && (interfaceC891850Ys0LJIILIIL2 = interfaceC1202680hIFYk12.LJIILIIL()) != null && (viewLJJIJL2 = interfaceC891850Ys0LJIILIIL2.LJJIJL()) != null) {
                        viewLJJIJL2.getTranslationY();
                    }
                    SearchAiViewModel searchAiViewModelLIZLLL3 = this.LIZIZ.LIZLLL();
                    if (searchAiViewModelLIZLLL3 != null && (interfaceC1202680hIFYk1 = searchAiViewModelLIZLLL3.Yk1()) != null && (interfaceC891850Ys0LJIILIIL = interfaceC1202680hIFYk1.LJIILIIL()) != null && (viewLJJIJL = interfaceC891850Ys0LJIILIIL.LJJIJL()) != null) {
                        viewLJJIJL.setTranslationY(f);
                    }
                }

                @Override // X.InterfaceC840380WrB
                public final void LIZIZ(C840420WrF itemData) throws JSONException {
                    boolean z;
                    String str;
                    Type type;
                    C1200360hEV c1200360hEV;
                    Intrinsics.checkNotNullParameter(itemData, "itemData");
                    if (itemData.LIZJ == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C1201570hGS c1201570hGS2 = (C1201570hGS) this.LIZIZ.LJFF.getValue();
                    if (c1201570hGS2 != null) {
                        String str2 = itemData.LIZIZ;
                        if (z) {
                            str = "ai_video_recom_text";
                        } else {
                            str = "ai_video_recom_pic";
                        }
                        if (z) {
                            type = Type.Text;
                        } else {
                            type = Type.Image;
                        }
                        if (z) {
                            c1200360hEV = null;
                        } else {
                            c1200360hEV = new C1200360hEV(null, itemData.LIZJ, 1);
                        }
                        c1201570hGS2.Yk1(new C1197360h9f(str2, str, type, null, null, c1200360hEV, null, null, false, null, false, null, 4056), false, true);
                    }
                    LJI("trending_words_click", LJII(itemData));
                    C840390WrC c840390WrC2 = this.LIZIZ.LIZLLL;
                    if (c840390WrC2 != null) {
                        c840390WrC2.LIZLLL.LLLLJI(itemData);
                    }
                    AssistantPanel assistantPanel2 = (AssistantPanel) this.LIZIZ.LIZJ.getValue();
                    if (assistantPanel2 != null) {
                        assistantPanel2.LIZIZ();
                    }
                }

                public final void LJI(String str, JSONObject jSONObject) throws JSONException {
                    String enterFrom;
                    String json;
                    C1202560hI3 c1202560hI3;
                    EnterMobParams enterMobParams;
                    String groupId;
                    LogPbBean logPbBean;
                    C1202560hI3 c1202560hI32;
                    EnterMobParams enterMobParams2;
                    JSONObject jSONObject2 = new JSONObject();
                    ExtensionsKt.putAll(jSONObject2, C897670Z3i.LIZIZ("a1128.b91781.c785752", this.LIZIZ.LIZLLL()));
                    SearchAiViewModel searchAiViewModelLIZLLL2 = this.LIZIZ.LIZLLL();
                    String str2 = "";
                    if (searchAiViewModelLIZLLL2 == null || (c1202560hI32 = searchAiViewModelLIZLLL2.a) == null || (enterMobParams2 = c1202560hI32.LIZ) == null || (enterFrom = enterMobParams2.getEnterFrom()) == null) {
                        enterFrom = "";
                    }
                    jSONObject2.put("enter_from", enterFrom);
                    C840420WrF c840420WrF = (C840420WrF) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                    if (c840420WrF != null && (logPbBean = c840420WrF.LIZLLL) != null) {
                        json = GsonProtectorUtils.toJson(C898070Z4w.LIZ, logPbBean);
                    } else {
                        json = null;
                    }
                    jSONObject2.put("log_pb", json);
                    jSONObject2.put("rounds_rank", this.LIZ);
                    jSONObject2.put("words_source", "ai_video_recom");
                    SearchAiViewModel searchAiViewModelLIZLLL3 = this.LIZIZ.LIZLLL();
                    if (searchAiViewModelLIZLLL3 != null && (c1202560hI3 = searchAiViewModelLIZLLL3.a) != null && (enterMobParams = c1202560hI3.LIZ) != null && (groupId = enterMobParams.getGroupId()) != null) {
                        str2 = groupId;
                    }
                    jSONObject2.put("enter_group_id", str2);
                    jSONObject2.put("search_position", "ai_chat");
                    C1027510cji.LIZJ(jSONObject2, jSONObject);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject2, "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.agent.SearchAiAgentModule", "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.agent.SearchAiAgentModule$realShowIdeaPanel$2", "mobPanel", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
                }
            });
            this.LIZLLL = c840390WrC;
            AiIdeaPanel$resultAdapter$1 aiIdeaPanel$resultAdapter$1 = c840390WrC.LIZLLL;
            aiIdeaPanel$resultAdapter$1.getClass();
            aiIdeaPanel$resultAdapter$1.b.clear();
            aiIdeaPanel$resultAdapter$1.b.addAll(list);
            aiIdeaPanel$resultAdapter$1.c.clear();
            aiIdeaPanel$resultAdapter$1.LLLLIL();
            C840390WrC c840390WrC2 = this.LIZLLL;
            if (c840390WrC2 != null && (assistantPanel = (AssistantPanel) this.LIZJ.getValue()) != null) {
                assistantPanel.LIZLLL(c840390WrC2);
            }
        }
    }
}
