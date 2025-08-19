package com.bytedance.xbridge.cn.gen;

import X.AbstractC1202360hHj;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes20.dex */
public class xbridge3_Creator_search_openAISearchKeyboard {
    public static IDLXBridgeMethod create() {
        return new AbstractC1202360hHj() { // from class: X.0hHh
            public static C1202310hHe LIZ(InterfaceC1202350hHi interfaceC1202350hHi) {
                String enterGroupId;
                String wordsSource;
                Number wordsNum;
                String searchPosition;
                String logPb;
                String imprId;
                String patternStr;
                String replaceStr;
                C1202310hHe c1202310hHe = new C1202310hHe();
                c1202310hHe.LIZIZ = interfaceC1202350hHi.getMode();
                c1202310hHe.LIZ = interfaceC1202350hHi.getPlaceholder();
                c1202310hHe.LIZLLL = interfaceC1202350hHi.getClientServerExtra();
                c1202310hHe.LJ = interfaceC1202350hHi.getDisableFunctions();
                c1202310hHe.LJFF = interfaceC1202350hHi.getQuery();
                c1202310hHe.LJI = interfaceC1202350hHi.getSource();
                String trendingName = null;
                if (Intrinsics.areEqual(interfaceC1202350hHi.getMode(), "pattern")) {
                    C1202420hHp c1202420hHp = new C1202420hHp();
                    c1202310hHe.LIZJ = c1202420hHp;
                    InterfaceC1202380hHl patternExtra = interfaceC1202350hHi.getPatternExtra();
                    if (patternExtra != null) {
                        patternStr = patternExtra.getPatternStr();
                    } else {
                        patternStr = null;
                    }
                    c1202420hHp.LIZ = patternStr;
                    C1202420hHp c1202420hHp2 = c1202310hHe.LIZJ;
                    if (c1202420hHp2 != null) {
                        InterfaceC1202380hHl patternExtra2 = interfaceC1202350hHi.getPatternExtra();
                        if (patternExtra2 != null) {
                            replaceStr = patternExtra2.getReplaceStr();
                        } else {
                            replaceStr = null;
                        }
                        c1202420hHp2.LIZIZ = replaceStr;
                    }
                }
                if (Intrinsics.areEqual(interfaceC1202350hHi.getMode(), "entrance")) {
                    c1202310hHe.LJII = interfaceC1202350hHi.getTitle();
                    List<InterfaceC1202390hHm> queries = interfaceC1202350hHi.getQueries();
                    if (queries != null && (!queries.isEmpty())) {
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it = queries.iterator();
                        while (it.hasNext()) {
                            String text = ((InterfaceC1202390hHm) it.next()).getText();
                            if (text != null) {
                                arrayList.add(text);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(new C0CVW((String) it2.next()));
                        }
                        ArrayList arrayList3 = new ArrayList();
                        CollectionsKt.toCollection(arrayList2, arrayList3);
                        c1202310hHe.LJIIIIZZ = arrayList3;
                    }
                    C1202330hHg c1202330hHg = new C1202330hHg();
                    c1202310hHe.LJIIIZ = c1202330hHg;
                    InterfaceC1202370hHk logExtra = interfaceC1202350hHi.getLogExtra();
                    if (logExtra != null) {
                        enterGroupId = logExtra.getEnterGroupId();
                    } else {
                        enterGroupId = null;
                    }
                    c1202330hHg.LIZ = enterGroupId;
                    C1202330hHg c1202330hHg2 = c1202310hHe.LJIIIZ;
                    if (c1202330hHg2 != null) {
                        InterfaceC1202370hHk logExtra2 = interfaceC1202350hHi.getLogExtra();
                        if (logExtra2 != null) {
                            imprId = logExtra2.getImprId();
                        } else {
                            imprId = null;
                        }
                        c1202330hHg2.LIZIZ = imprId;
                    }
                    C1202330hHg c1202330hHg3 = c1202310hHe.LJIIIZ;
                    if (c1202330hHg3 != null) {
                        InterfaceC1202370hHk logExtra3 = interfaceC1202350hHi.getLogExtra();
                        if (logExtra3 != null) {
                            logPb = logExtra3.getLogPb();
                        } else {
                            logPb = null;
                        }
                        c1202330hHg3.LIZJ = logPb;
                    }
                    C1202330hHg c1202330hHg4 = c1202310hHe.LJIIIZ;
                    if (c1202330hHg4 != null) {
                        InterfaceC1202370hHk logExtra4 = interfaceC1202350hHi.getLogExtra();
                        if (logExtra4 != null) {
                            searchPosition = logExtra4.getSearchPosition();
                        } else {
                            searchPosition = null;
                        }
                        c1202330hHg4.LIZLLL = searchPosition;
                    }
                    C1202330hHg c1202330hHg5 = c1202310hHe.LJIIIZ;
                    if (c1202330hHg5 != null) {
                        InterfaceC1202370hHk logExtra5 = interfaceC1202350hHi.getLogExtra();
                        if (logExtra5 != null) {
                            wordsNum = logExtra5.getWordsNum();
                        } else {
                            wordsNum = null;
                        }
                        c1202330hHg5.LJ = wordsNum;
                    }
                    C1202330hHg c1202330hHg6 = c1202310hHe.LJIIIZ;
                    if (c1202330hHg6 != null) {
                        InterfaceC1202370hHk logExtra6 = interfaceC1202350hHi.getLogExtra();
                        if (logExtra6 != null) {
                            wordsSource = logExtra6.getWordsSource();
                        } else {
                            wordsSource = null;
                        }
                        c1202330hHg6.LJFF = wordsSource;
                    }
                    C1202330hHg c1202330hHg7 = c1202310hHe.LJIIIZ;
                    if (c1202330hHg7 != null) {
                        InterfaceC1202370hHk logExtra7 = interfaceC1202350hHi.getLogExtra();
                        if (logExtra7 != null) {
                            trendingName = logExtra7.getTrendingName();
                        }
                        c1202330hHg7.LJI = trendingName;
                    }
                }
                return c1202310hHe;
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                FragmentActivity fragmentActivity;
                MutableLiveData<C1202310hHe> mutableLiveData;
                InterfaceC1203140hIz interfaceC1203140hIz;
                InterfaceC1202350hHi params = (InterfaceC1202350hHi) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    Activity ownerActivity = bridgeContext.getOwnerActivity();
                    if ((ownerActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) ownerActivity) != null) {
                        C1202310hHe c1202310hHeLIZ = LIZ(params);
                        if (C942103fU.LIZ) {
                            C1203050hIq c1203050hIqLIZ = C1201920hH1.LIZ(fragmentActivity);
                            if (c1203050hIqLIZ != null && (interfaceC1203140hIz = c1203050hIqLIZ.b) != null) {
                                interfaceC1203140hIz.LJLIL(c1202310hHeLIZ);
                            }
                        } else {
                            SearchAiViewModel searchAiViewModel = (SearchAiViewModel) ViewModelProviders.of(fragmentActivity).get(SearchAiViewModel.class);
                            if (searchAiViewModel != null && (mutableLiveData = searchAiViewModel.o) != null) {
                                mutableLiveData.setValue(c1202310hHeLIZ);
                            }
                        }
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1202440hHr.class)), null, 2, null);
                        return;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "activity is null", null, 4, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.br.id.ope141", "h", "java/lang/Exception", ProfileManager.VERSION);
                    CachalotALog.LIZJ("XSearchPredictSearchMethod", "", e);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "exception occur";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                }
            }
        };
    }
}
